package com.mapit.sup.trade.serviceimpl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.MessageDigest;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.trade.dto.CreateSanctionOrderResponse;
import com.mapit.sup.trade.dto.ShgMemberBankDetailsDto;
import com.mapit.sup.trade.dto.ShgPaymentDetailsReportDto;
import com.mapit.sup.trade.entity.SanctionOrderMaster;
import com.mapit.sup.trade.entity.SanctionOrderMemberDetail;
import com.mapit.sup.trade.entity.UnipayApiLog;
import com.mapit.sup.trade.repository.OrderItemRepository;
import com.mapit.sup.trade.repository.SanctionOrderMasterRepository;
import com.mapit.sup.trade.repository.SanctionOrderMemberDetailRepository;
import com.mapit.sup.trade.repository.UnipayApiLogRepository;
import com.mapit.sup.trade.service.ShgPaymentDetailsService;
import com.mapit.sup.util.SanctionOrderAmountUtil;
import com.mapit.sup.util.SanctionOrderValidationUtil;

@Service
public class ShgPaymentDetailsServiceImpl implements ShgPaymentDetailsService {

	@Value("${unipay.portalId}")
	private String unipayPortalId;

	@Value("${unipay.schemeId}")
	private String unipaySchemeId;

	private static final Integer DEFAULT_PAYMENT_MODE = 1;
	private static final Integer DEFAULT_SO_TYPE = 1;
	private static final Integer DEFAULT_FREQUENCY_VALUE = 1;
	private static final String DEFAULT_CATEGORY_ID = "1";
	private static final String DEFAULT_SUB_CATEGORY_ID = "1";
	private static final Long DEFAULT_DEMOGRAPHY_ID = 20L;
	private static final String DEFAULT_DESCRIPTION = "Aajiveekamart Payment Disbursment";
	private static final DateTimeFormatter UNIPAY_DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	private final OrderItemRepository orderItemRepository;
	private final SanctionOrderMasterRepository sanctionOrderMasterRepository;
	private final SanctionOrderMemberDetailRepository sanctionOrderMemberDetailRepository;
	private final UnipayApiLogRepository unipayApiLogRepository;
	private final JdbcTemplate jdbcTemplate;

	public ShgPaymentDetailsServiceImpl(OrderItemRepository orderItemRepository,
			SanctionOrderMasterRepository sanctionOrderMasterRepository,
			SanctionOrderMemberDetailRepository sanctionOrderMemberDetailRepository,
			UnipayApiLogRepository unipayApiLogRepository, JdbcTemplate jdbcTemplate) {
		this.orderItemRepository = orderItemRepository;
		this.sanctionOrderMasterRepository = sanctionOrderMasterRepository;
		this.sanctionOrderMemberDetailRepository = sanctionOrderMemberDetailRepository;
		this.unipayApiLogRepository = unipayApiLogRepository;
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public List<ShgPaymentDetailsReportDto> getShgPaymentDetailsReport(Long warehouseId) {
		List<Object[]> reportRows = orderItemRepository.fetchShgPaymentReport(warehouseId);
		if (reportRows == null || reportRows.isEmpty()) {
			return new ArrayList<>();
		}
		List<Long> orderItemIds = extractOrderItemIds(reportRows);
		Map<Long, List<ShgMemberBankDetailsDto>> memberMap = fetchAndGroupMembers(orderItemIds);
		return buildReportList(reportRows, memberMap);
	}

	@Override
	public List<ShgPaymentDetailsReportDto> getShgPaymentDetailsByOrderItemId(List<Long> orderItemIds) {
		List<Long> distinctIds = sanitizeOrderItemIds(orderItemIds);
		List<Object[]> reportRows = orderItemRepository.fetchShgPaymentReportByOrderItemId(distinctIds);
		if (reportRows == null || reportRows.isEmpty()) {
			return new ArrayList<>();
		}
		Map<Long, List<ShgMemberBankDetailsDto>> memberMap = fetchAndGroupMembers(distinctIds);
		return buildReportList(reportRows, memberMap);
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public CreateSanctionOrderResponse createSanctionOrder(List<Long> orderItemIds) {
		List<Long> distinctIds = sanitizeOrderItemIds(orderItemIds);
		List<ShgPaymentDetailsReportDto> selectedItems = getShgPaymentDetailsByOrderItemId(distinctIds);

		if (selectedItems.isEmpty()) {
			throw new IllegalArgumentException("No eligible records found for selected order items");
		}
		if (selectedItems.size() != distinctIds.size()) {
			throw new IllegalStateException("One or more selected items were not found or are no longer eligible");
		}

		List<String> allErrors = new ArrayList<>();
		List<Long> lockedOrderItemIds = new ArrayList<>();
		String currentUser = resolveCurrentUsername();

		Long sanctionOrderNumber = generateSanctionOrderNo().longValue();
		LocalDate sanctionDate = LocalDate.now();

		BigDecimal grandTotal = BigDecimal.ZERO;
		int totalBeneficiaries = 0;
		int totalOrderItems = 0;

		Integer paymentMode = DEFAULT_PAYMENT_MODE;
		Long schemeId = resolveConfiguredSchemeId();
		Integer soType = DEFAULT_SO_TYPE;
		Integer frequencyValue = DEFAULT_FREQUENCY_VALUE;
		Integer paymentYear = sanctionDate.getYear();
		String categoryId = DEFAULT_CATEGORY_ID;
		String subCategoryId = DEFAULT_SUB_CATEGORY_ID;

		List<SanctionOrderMemberDetail> memberEntities = new ArrayList<>();
		List<String> usedPortalReferences = new ArrayList<>();

		for (ShgPaymentDetailsReportDto dto : selectedItems) {
			applyRowValidation(dto);
			if (!Boolean.TRUE.equals(dto.getEligibleForSanction())) {
				allErrors.add(
						"Order Item " + dto.getOrderItemId() + " : " + String.join(", ", dto.getValidationErrors()));
				continue;
			}

			int updated = orderItemRepository.markAsSanctionedIfEligible(dto.getOrderItemId());
			if (updated != 1) {
				throw new IllegalStateException("Order Item " + dto.getOrderItemId()
						+ " is already sanctioned by another user or not eligible now");
			}
			lockedOrderItemIds.add(dto.getOrderItemId());

			BigDecimal totalAmount = calculatePayableAmount(dto);
			List<ShgMemberBankDetailsDto> validMembers = dto.getMemberBankDetailsDtoList().stream()
					.filter(ShgMemberBankDetailsDto::isValid).collect(Collectors.toList());

			List<BigDecimal> splitAmounts = SanctionOrderAmountUtil.splitEqually(totalAmount, validMembers.size());

			totalOrderItems++;
			totalBeneficiaries += validMembers.size();
			grandTotal = grandTotal.add(totalAmount);

			for (int i = 0; i < validMembers.size(); i++) {
				ShgMemberBankDetailsDto member = validMembers.get(i);
				String portalReferenceNo = buildPortalReferenceNo(sanctionOrderNumber, dto.getOrderItemId(),
						member.getShgMemberCode());

				if (!usedPortalReferences.add(portalReferenceNo)) {
					throw new IllegalStateException("Duplicate portal reference generated: " + portalReferenceNo);
				}
				if (sanctionOrderMemberDetailRepository.existsByPortalReferenceNo(portalReferenceNo)) {
					throw new IllegalStateException(
							"Portal reference already exists in database: " + portalReferenceNo);
				}

				Long demographyId = resolveDemographyId(dto.getPsmId());

				SanctionOrderMemberDetail entity = new SanctionOrderMemberDetail();
				entity.setSanctionOrderNumber(sanctionOrderNumber);
				entity.setPortalReferenceNo(portalReferenceNo);
				entity.setBeneficiaryId(defaultString(member.getShgMemberCode(), portalReferenceNo));
				entity.setShgMemberCode(member.getShgMemberCode());
				entity.setShgMemberName(SanctionOrderValidationUtil.sanitizeName(member.getMemberName()));
				entity.setPaymentReceiverNameEn(SanctionOrderValidationUtil.sanitizeName(member.getMemberName()));
				entity.setGender(member.getGender());
				entity.setSocialCategory(member.getSocialCategory());
				entity.setAccountNumber(member.getAccountNumber().trim());
				entity.setBankName(member.getBankName());
				entity.setBranchName(member.getBranchName());
				entity.setIfscCode(SanctionOrderValidationUtil.normalizeIfsc(member.getIfscCode()));
				entity.setIndividualAmount(splitAmounts.get(i));
				entity.setAddress(member.getAddress());
				entity.setEmailId(member.getEmailId());
				entity.setMobileNo(member.getMobileNo());
				entity.setOrderItemId(dto.getOrderItemId());
				entity.setOrderId(dto.getOrderId());
				entity.setOrderNo(dto.getOrderNumber());
				entity.setSanctionOrderStatusId(20L);
				entity.setShgCode(dto.getShgGroupCode());
				entity.setShgMobile(dto.getShgMobile());
				entity.setShgName(dto.getShgGroupName());
				entity.setPsmId(demographyId);
				entity.setProductName(dto.getProductName());
				entity.setWarehouseId(dto.getWarehouseId());
				entity.setStateId(dto.getStateId());
				entity.setDistrictId(dto.getDistrictId());
				entity.setBlockId(dto.getBlockId());
				entity.setPaymentMode(paymentMode);
				entity.setSchemeId(schemeId);
				entity.setSoType(soType);
				entity.setFrequencyValue(frequencyValue);
				entity.setPaymentYear(paymentYear);
				entity.setCreatedBy(currentUser);
				entity.setValidationMessage("VALID");
				memberEntities.add(entity);
			}
		}

		if (!allErrors.isEmpty()) {
			releaseOrderItemsSafely(lockedOrderItemIds);
			throw new IllegalArgumentException(String.join(" | ", allErrors));
		}
		if (memberEntities.isEmpty()) {
			throw new IllegalStateException("No valid member records found for sanction order creation");
		}

		SanctionOrderMaster master = new SanctionOrderMaster();
		master.setSanctionOrderNumber(sanctionOrderNumber);
		master.setWarehouseId(selectedItems.get(0).getWarehouseId());
		master.setSchemeId(schemeId);
		master.setPaymentMode(paymentMode);
		master.setSoType(soType);
		master.setFrequencyValue(frequencyValue);
		master.setPaymentYear(paymentYear);
		master.setCategoryId(categoryId);
		master.setSubCategoryId(subCategoryId);
		master.setDistrictId(selectedItems.get(0).getDistrictId());
		master.setStateId(selectedItems.get(0).getStateId());
		master.setBlockId(selectedItems.get(0).getBlockId());
		master.setTotalOrderItems(totalOrderItems);
		master.setTotalBeneficiaries(totalBeneficiaries);
		master.setTotalAmount(grandTotal.setScale(2, RoundingMode.HALF_UP));
		master.setLocalStatus("CREATED");
		master.setPushStatus("PENDING");
		master.setPaymentStatus("PENDING");
		master.setUnipayStatus("NOT_PUSHED");
		master.setLastValidationMessage("Sanction order created locally and ready for Unipay push");
		master.setRemarks(DEFAULT_DESCRIPTION);
		master.setCreatedBy(currentUser);

		String canonicalXml = buildPlainXmlForStorage(sanctionOrderNumber, sanctionDate, memberEntities, paymentMode,
				schemeId, categoryId, subCategoryId);

		master.setPlainRequestXml(canonicalXml);
		master.setRequestXml(canonicalXml);
		master.setEncryptedRequestPayload(null);
		master.setRequestChecksum(sha256Hex(canonicalXml));

		SanctionOrderMaster savedMaster = sanctionOrderMasterRepository.save(master);
		for (SanctionOrderMemberDetail detail : memberEntities) {
			detail.setSanctionOrderMaster(savedMaster);
		}
		sanctionOrderMemberDetailRepository.saveAll(memberEntities);

		saveCreationLog(savedMaster, canonicalXml, currentUser);

		CreateSanctionOrderResponse response = new CreateSanctionOrderResponse();
		response.setSuccess(true);
		response.setSanctionOrderNumber(sanctionOrderNumber);
		response.setOrderItemsCount(totalOrderItems);
		response.setMembersCount(totalBeneficiaries);
		response.setTotalAmount(grandTotal.setScale(2, RoundingMode.HALF_UP));
		response.setMessage("Sanction order created successfully");
		return response;
	}

	private void applyRowValidation(ShgPaymentDetailsReportDto dto) {
		List<String> errors = new ArrayList<>(SanctionOrderValidationUtil.validateOrderItem(dto));
		List<ShgMemberBankDetailsDto> members = dto.getMemberBankDetailsDtoList() == null ? new ArrayList<>()
				: dto.getMemberBankDetailsDtoList();

		Set<String> accountNos = new HashSet<>();
		int invalidMembers = 0;
		for (ShgMemberBankDetailsDto member : members) {
			List<String> memberErrors = SanctionOrderValidationUtil.validateMember(member);
			String accountNo = member.getAccountNumber() == null ? null : member.getAccountNumber().trim();
			if (accountNo != null && !accountNo.isBlank() && !accountNos.add(accountNo)) {
				memberErrors.add("Duplicate account number in same sanction order item");
			}
			member.setValid(memberErrors.isEmpty());
			member.setValidationErrors(memberErrors);
			if (!member.isValid()) {
				invalidMembers++;
			}
		}

		dto.setMemberCount(members.size());
		dto.setInvalidMemberCount(invalidMembers);
		dto.setPayableAmount(calculatePayableAmount(dto));
		if (invalidMembers > 0) {
			errors.add("One or more member bank records are invalid");
		}
		dto.setValidationErrors(errors);
		dto.setEligibleForSanction(errors.isEmpty());
	}

	private BigDecimal calculatePayableAmount(ShgPaymentDetailsReportDto dto) {
		BigDecimal qty = toBigDecimal(dto.getQuantity());
		BigDecimal itemAmount = toBigDecimal(dto.getPriceMrp());
		return qty.multiply(itemAmount).setScale(2, RoundingMode.HALF_UP);
	}

	private Integer generateSanctionOrderNo() {
		KeyHolder keyHolder = new GeneratedKeyHolder();
		jdbcTemplate.update(connection -> {
			PreparedStatement ps = connection.prepareStatement(
					"INSERT INTO sanction_order_number_sequence VALUES (NULL)", Statement.RETURN_GENERATED_KEYS);
			return ps;
		}, keyHolder);
		return Objects.requireNonNull(keyHolder.getKey()).intValue();
	}

	private List<Long> sanitizeOrderItemIds(List<Long> orderItemIds) {
		if (orderItemIds == null || orderItemIds.isEmpty()) {
			throw new IllegalArgumentException("No order item selected");
		}
		return orderItemIds.stream().filter(Objects::nonNull).distinct().collect(Collectors.toList());
	}

	private List<Long> extractOrderItemIds(List<Object[]> rows) {
		List<Long> itemIds = new ArrayList<>();
		for (Object[] row : rows) {
			itemIds.add(toLong(row[7]));
		}
		return itemIds;
	}

	private Map<Long, List<ShgMemberBankDetailsDto>> fetchAndGroupMembers(List<Long> itemIds) {
		List<Object[]> memberRows = orderItemRepository.findShgMembersBankDetailsByOrderItemIds(itemIds);
		Map<Long, List<ShgMemberBankDetailsDto>> memberMap = new HashMap<>();

		for (Object[] m : memberRows) {
			Long itemId = toLong(m[0]);
			ShgMemberBankDetailsDto dto = mapMemberRowToDto(m);
			memberMap.computeIfAbsent(itemId, key -> new ArrayList<>()).add(dto);
		}
		return memberMap;
	}

	private List<ShgPaymentDetailsReportDto> buildReportList(List<Object[]> reportRows,
			Map<Long, List<ShgMemberBankDetailsDto>> memberMap) {
		List<ShgPaymentDetailsReportDto> result = new ArrayList<>();

		for (Object[] row : reportRows) {
			Long itemId = toLong(row[7]);
			ShgPaymentDetailsReportDto dto = mapReportRowToDto(row);
			dto.setMemberBankDetailsDtoList(memberMap.getOrDefault(itemId, Collections.emptyList()));
			applyRowValidation(dto);
			result.add(dto);
		}
		return result;
	}

	private ShgMemberBankDetailsDto mapMemberRowToDto(Object[] m) {
		ShgMemberBankDetailsDto dto = new ShgMemberBankDetailsDto(toStr(m[1]), toStr(m[2]), toStr(m[3]), toStr(m[4]),
				toStr(m[5]), toStr(m[6]), toStr(m[7]), toStr(m[8]));
		if (m.length > 9) {
			dto.setMobileNo(toStr(m[9]));
		}
		if (m.length > 10) {
			dto.setEmailId(toStr(m[10]));
		}
		if (m.length > 11) {
			dto.setAddress(toStr(m[11]));
		}
		return dto;
	}

	private ShgPaymentDetailsReportDto mapReportRowToDto(Object[] r) {
		ShgPaymentDetailsReportDto dto = new ShgPaymentDetailsReportDto();

		dto.setOrderId(toLong(r[0]));
		dto.setOrderNumber(toStr(r[1]));
		dto.setOrderDate((LocalDateTime) r[2]);
		dto.setOrderStatusId(toLong(r[3]));
		dto.setPaymentStatus(toStr(r[4]));
		dto.setTotalAmount(toBigDecimal(r[5]));
		dto.setCancelled(toBoolean(r[6]));
		dto.setOrderItemId(toLong(r[7]));
		dto.setProductSku(toStr(r[8]));
		dto.setProductName(toStr(r[9]));
		dto.setQuantity(toLong(r[10]));
		dto.setUnitPrice(toBigDecimal(r[11]));
		dto.setItemTotal(toBigDecimal(r[12]));
		dto.setProductCode(toStr(r[13]));
		dto.setMasterProductName(toStr(r[14]));
		dto.setHindiName(toStr(r[15]));
		dto.setPriceMsp(toBigDecimal(r[16]));
		dto.setPriceMrp(toBigDecimal(r[17]));
		dto.setSupplierEntityType(toStr(r[18]));
		dto.setShgGroupCode(toStr(r[19]));
		dto.setShgGroupName(toStr(r[20]));
		dto.setShgMobile(toStr(r[21]));
		dto.setStateId(toLong(r[22]));
		dto.setDistrictId(toLong(r[23]));
		dto.setBlockId(toLong(r[24]));
		dto.setPsmId(toLong(r[25]));
		dto.setSanctioned(toBoolean(r[26]));
		dto.setWarehouseId(toLong(r[27]));
		if (r.length > 28) {
			dto.setDeliveryDate(toLocalDate(r[28]));
		}
		return dto;
	}

	private LocalDate toLocalDate(Object val) {
		if (val == null) return null;
		if (val instanceof LocalDate) return (LocalDate) val;
		if (val instanceof java.sql.Date) return ((java.sql.Date) val).toLocalDate();
		if (val instanceof java.sql.Timestamp) return ((java.sql.Timestamp) val).toLocalDateTime().toLocalDate();
		if (val instanceof LocalDateTime) return ((LocalDateTime) val).toLocalDate();
		return null;
	}

	private String buildPortalReferenceNo(Long sanctionOrderNumber, Long orderItemId, String memberCode) {
		String raw = "SO" + sanctionOrderNumber + "OI" + orderItemId + "M" + defaultString(memberCode, "NA");
		String compact = raw.replaceAll("[^A-Za-z0-9]", "");
		return compact.length() > 50 ? compact.substring(0, 50) : compact;
	}

	private String buildPlainXmlForStorage(Long sanctionOrderNumber, LocalDate sanctionDate,
			List<SanctionOrderMemberDetail> memberEntities, Integer paymentMode, Long schemeId, String categoryId,
			String subCategoryId) {
		StringBuilder xml = new StringBuilder();
		xml.append("<ROOT Descriptions=\"Aajiveekamart Disbursement\">");

		String formattedSanctionDate = sanctionDate.format(UNIPAY_DATE_FORMAT);
		Integer year = sanctionDate.getYear();

		for (SanctionOrderMemberDetail detail : memberEntities) {
			Long demographyId = resolveDemographyId(detail.getPsmId());

			xml.append("<ROWS ").append("Portal_ID=\"").append(escapeXml(unipayPortalId)).append("\" ")
					.append("Sanction_Order_ID=\"").append(sanctionOrderNumber).append("\" ")
					.append("Portal_ReferenceNo=\"").append(escapeXml(detail.getPortalReferenceNo())).append("\" ")
					.append("Status_ID=\"20\" ").append("Scheme_ID=\"").append(schemeId).append("\" ")
					.append("Category_ID=\"").append(escapeXml(categoryId)).append("\" ").append("Sub_Category_ID=\"")
					.append(escapeXml(subCategoryId)).append("\" ").append("Sanction_Date=\"")
					.append(formattedSanctionDate).append("\" ").append("Payment_Receiver_Name_En=\"")
					.append(escapeXml(detail.getPaymentReceiverNameEn())).append("\" ").append("Credit_Account_No=\"")
					.append(escapeXml(detail.getAccountNumber())).append("\" ").append("Credit_IFSC=\"")
					.append(escapeXml(detail.getIfscCode())).append("\" ").append("Amount=\"")
					.append(detail.getIndividualAmount().setScale(2, RoundingMode.HALF_UP).toPlainString())
					.append("\" ").append("Address=\"").append(escapeXml(nullSafe(detail.getAddress()))).append("\" ")
					.append("EmailID=\"").append(escapeXml(nullSafe(detail.getEmailId()))).append("\" ")
					.append("MobileNo=\"").append(escapeXml(nullSafe(detail.getMobileNo()))).append("\" ")
					.append("PaymentMode=\"").append(paymentMode).append("\" ").append("Descriptions=\"")
					.append(escapeXml(DEFAULT_DESCRIPTION)).append("\" ");

			if (detail.getDistrictId() != null && detail.getDistrictId() > 0) {
				xml.append("District_ID=\"").append(detail.getDistrictId()).append("\" ");
			}

			xml.append("Demography_ID=\"").append(demographyId).append("\" ").append("SOType=\"")
					.append(DEFAULT_SO_TYPE).append("\" ").append("FrequencyValue=\"").append(DEFAULT_FREQUENCY_VALUE)
					.append("\" ").append("Year=\"").append(year).append("\" ").append("Beneficiary_ID=\"")
					.append(escapeXml(detail.getBeneficiaryId())).append("\" ").append("/>");
		}

		xml.append("</ROOT>");
		return xml.toString();
	}

	private void saveCreationLog(SanctionOrderMaster master, String xml, String createdBy) {
		UnipayApiLog log = new UnipayApiLog();
		log.setSanctionOrderNumber(master.getSanctionOrderNumber());
		log.setApiName("LOCAL_SANCTION_CREATE");
		log.setHttpMethod("LOCAL");
		log.setEndpoint("LOCAL_DB");
		log.setRequestPayload(xml);
		log.setEncryptedRequestPayload(null);
		log.setResponsePayload("Sanction order created locally and pending Unipay push");
		log.setResponseCode("200");
		log.setIsSuccess(Boolean.TRUE);
		log.setRemarks("Initial sanction order creation");
		log.setCreatedBy(createdBy);
		unipayApiLogRepository.save(log);
	}

	private void releaseOrderItemsSafely(List<Long> orderItemIds) {
		if (orderItemIds == null || orderItemIds.isEmpty()) {
			return;
		}
		orderItemRepository.releaseSanctionFlag(orderItemIds);
	}

	private String resolveCurrentUsername() {
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			if (authentication != null && authentication.getName() != null && !authentication.getName().isBlank()) {
				return authentication.getName();
			}
		} catch (Exception ignored) {
		}
		return "system";
	}

	private String sha256Hex(String value) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			byte[] bytes = digest.digest(value.getBytes());
			StringBuilder sb = new StringBuilder();
			for (byte b : bytes) {
				sb.append(String.format("%02x", b));
			}
			return sb.toString();
		} catch (Exception e) {
			return null;
		}
	}

	private String defaultString(String value, String fallback) {
		return value == null || value.trim().isEmpty() ? fallback : value.trim();
	}

	private String nullSafe(String value) {
		return value == null ? "" : value;
	}

	private String escapeXml(String input) {
		return input == null ? ""
				: input.replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;").replace(">", "&gt;");
	}

	private BigDecimal toBigDecimal(Object value) {
		if (value == null)
			return BigDecimal.ZERO;
		if (value instanceof BigDecimal bigDecimal)
			return bigDecimal;
		if (value instanceof Number number)
			return BigDecimal.valueOf(number.doubleValue());
		return new BigDecimal(value.toString());
	}

	private Long toLong(Object val) {
		if (val == null)
			return null;
		if (val instanceof Long l)
			return l;
		if (val instanceof Number number)
			return number.longValue();
		return Long.valueOf(val.toString());
	}

	private Boolean toBoolean(Object val) {
		if (val == null)
			return Boolean.FALSE;
		if (val instanceof Boolean b)
			return b;
		if (val instanceof Number n)
			return n.intValue() == 1;
		return Boolean.parseBoolean(val.toString());
	}

	private String toStr(Object val) {
		return val == null ? null : val.toString();
	}
	private Long resolveConfiguredSchemeId() {
	    try {
	        Long schemeId = Long.valueOf(unipaySchemeId);
	        if (schemeId <= 0) {
	            throw new IllegalArgumentException("unipay.schemeId must be greater than 0");
	        }
	        return schemeId;
	    } catch (Exception e) {
	        throw new IllegalStateException("Invalid unipay.schemeId configured: " + unipaySchemeId, e);
	    }
	}

	private Long resolveDemographyId(Long psmId) {
	    return 20L;
	}
}
