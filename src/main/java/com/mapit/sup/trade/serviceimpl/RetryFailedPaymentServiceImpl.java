package com.mapit.sup.trade.serviceimpl;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.trade.dto.CreateRetrySanctionOrderRequest;
import com.mapit.sup.trade.dto.CreateRetrySanctionOrderResponse;
import com.mapit.sup.trade.dto.FailedRetryPaymentDto;
import com.mapit.sup.trade.entity.SanctionOrderMaster;
import com.mapit.sup.trade.entity.SanctionOrderMemberDetail;
import com.mapit.sup.trade.exception.RetryPaymentException;
import com.mapit.sup.trade.repository.SanctionOrderMasterRepository;
import com.mapit.sup.trade.repository.SanctionOrderMemberDetailRepository;
import com.mapit.sup.trade.service.RetryFailedPaymentService;

@Service
public class RetryFailedPaymentServiceImpl implements RetryFailedPaymentService {
    private static final int FAILED_PAYMENT_STATUS_ID = 110;
    private static final int RETRY_SO_TYPE = 2;

    private final SanctionOrderMasterRepository masterRepository;
    private final SanctionOrderMemberDetailRepository detailRepository;
    private final JdbcTemplate jdbcTemplate;

    public RetryFailedPaymentServiceImpl(SanctionOrderMasterRepository masterRepository,
            SanctionOrderMemberDetailRepository detailRepository,
            JdbcTemplate jdbcTemplate) {
        this.masterRepository = masterRepository;
        this.detailRepository = detailRepository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    @Transactional(readOnly = true)
    public List<FailedRetryPaymentDto> getEligibleFailedPayments() {
        return detailRepository.findRetryEligibleFailedDetails().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    @Transactional
    public CreateRetrySanctionOrderResponse createRetrySanctionOrder(
            CreateRetrySanctionOrderRequest request) {
        List<Long> detailIds = sanitizeDetailIds(request.getDetailIds());
        Long originalSoNo = request.getOriginalSanctionOrderNumber();

        SanctionOrderMaster originalMaster = masterRepository
                .findBySanctionOrderNumberForUpdate(originalSoNo)
                .orElseThrow(() -> new RetryPaymentException(
                        "Original sanction order " + originalSoNo + " was not found"));

        List<SanctionOrderMemberDetail> originals = detailRepository.findAllByIdForUpdate(detailIds);
        if (originals.size() != detailIds.size()) {
            throw new RetryPaymentException("One or more selected failed-payment records were not found");
        }
        originals.forEach(detail -> validateRetryEligibility(detail, originalSoNo));

        int retrySequence = Math.toIntExact(
                masterRepository.countByOriginalSanctionOrderNumber(originalSoNo) + 1L);
        long retrySoNo = generateSanctionOrderNumber();
        String username = currentUsername();
        LocalDateTime now = LocalDateTime.now();

        SanctionOrderMaster retryMaster = buildRetryMaster(
                originalMaster, retrySoNo, originalSoNo, retrySequence, originals, username, now);
        retryMaster = masterRepository.save(retryMaster);

        List<SanctionOrderMemberDetail> retryDetails = new ArrayList<>();
        for (SanctionOrderMemberDetail original : originals) {
            retryDetails.add(buildRetryDetail(original, retryMaster, retrySoNo, username, now));

            original.setRetryCount(1);
            original.setRetryStatus("RETRIED");
            original.setRetriedInSoNumber(retrySoNo);
            original.setModifiedBy(username);
            original.setModifiedAt(now);
        }

        detailRepository.saveAll(retryDetails);
        detailRepository.saveAll(originals);
        detailRepository.flush();

        return new CreateRetrySanctionOrderResponse(
                originalSoNo,
                retrySoNo,
                retrySequence,
                retryDetails.size(),
                retryMaster.getTotalAmount(),
                "CREATED",
                "Retry sanction order created successfully. Push the new SO to UniPay from Sanction Orders.");
    }

    private SanctionOrderMaster buildRetryMaster(SanctionOrderMaster source, long retrySoNo,
            long originalSoNo, int retrySequence, List<SanctionOrderMemberDetail> details,
            String username, LocalDateTime now) {
        SanctionOrderMaster target = new SanctionOrderMaster();
        target.setSanctionOrderNumber(retrySoNo);
        target.setOriginalSanctionOrderNumber(originalSoNo);
        target.setRetrySequence(retrySequence);
        target.setWarehouseId(source.getWarehouseId());
        target.setSchemeId(source.getSchemeId());
        target.setPaymentMode(source.getPaymentMode());
        target.setSoType(RETRY_SO_TYPE);
        target.setFrequencyValue(source.getFrequencyValue());
        target.setPaymentYear(source.getPaymentYear());
        target.setCategoryId(source.getCategoryId());
        target.setSubCategoryId(source.getSubCategoryId());
        target.setDistrictId(source.getDistrictId());
        target.setStateId(source.getStateId());
        target.setBlockId(source.getBlockId());
        target.setTotalOrderItems((int) details.stream()
                .map(SanctionOrderMemberDetail::getOrderItemId).distinct().count());
        target.setTotalBeneficiaries(details.size());
        target.setTotalAmount(details.stream()
                .map(SanctionOrderMemberDetail::getIndividualAmount)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add));
        target.setLocalStatus("CREATED");
        target.setPushStatus("PENDING");
        target.setPaymentStatus("PENDING");
        target.setRemarks("Retry SO for original SO " + originalSoNo);
        target.setCreatedBy(username);
        target.setCreatedAt(now);
        target.setIsActive(Boolean.TRUE);
        return target;
    }

    private SanctionOrderMemberDetail buildRetryDetail(SanctionOrderMemberDetail source,
            SanctionOrderMaster retryMaster, long retrySoNo, String username, LocalDateTime now) {
        SanctionOrderMemberDetail target = new SanctionOrderMemberDetail();
        target.setSanctionOrderMaster(retryMaster);
        target.setSanctionOrderNumber(retrySoNo);
        target.setPortalReferenceNo("SO" + retrySoNo + "R1D" + source.getId());
        target.setOriginalDetailId(source.getId());
        target.setOriginalPortalReferenceNo(source.getPortalReferenceNo());
        target.setRetryCount(1);
        target.setRetryStatus("RETRY_CREATED");

        target.setBeneficiaryId(source.getBeneficiaryId());
        target.setShgMemberCode(source.getShgMemberCode());
        target.setShgMemberName(source.getShgMemberName());
        target.setPaymentReceiverNameEn(source.getPaymentReceiverNameEn());
        target.setGender(source.getGender());
        target.setSocialCategory(source.getSocialCategory());
        target.setAccountNumber(source.getAccountNumber());
        target.setBankName(source.getBankName());
        target.setBranchName(source.getBranchName());
        target.setIfscCode(source.getIfscCode());
        target.setIndividualAmount(source.getIndividualAmount());
        target.setAddress(source.getAddress());
        target.setEmailId(source.getEmailId());
        target.setMobileNo(source.getMobileNo());
        target.setOrderItemId(source.getOrderItemId());
        target.setOrderId(source.getOrderId());
        target.setOrderNo(source.getOrderNo());
        target.setSanctionOrderStatusId(source.getSanctionOrderStatusId());
        target.setShgCode(source.getShgCode());
        target.setShgName(source.getShgName());
        target.setShgMobile(source.getShgMobile());
        target.setPsmId(source.getPsmId());
        target.setProductName(source.getProductName());
        target.setWarehouseId(source.getWarehouseId());
        target.setStateId(source.getStateId());
        target.setDistrictId(source.getDistrictId());
        target.setBlockId(source.getBlockId());
        target.setPaymentMode(source.getPaymentMode());
        target.setSchemeId(source.getSchemeId());
        target.setSoType(RETRY_SO_TYPE);
        target.setFrequencyValue(source.getFrequencyValue());
        target.setPaymentYear(source.getPaymentYear());

        target.setPaymentStatusId(null);
        target.setIsPaymentFailed(Boolean.FALSE);
        target.setFailureReason(null);
        target.setUnipayReferenceNo(null);
        target.setBankTransactionNo(null);
        target.setResponseDate(null);
        target.setLastSyncAt(null);
        target.setValidationMessage(null);
        target.setCreatedBy(username);
        target.setDateCreated(now);
        target.setIsActive(Boolean.TRUE);
        return target;
    }

    private void validateRetryEligibility(SanctionOrderMemberDetail detail, Long originalSoNo) {
        if (!Objects.equals(detail.getSanctionOrderNumber(), originalSoNo)) {
            throw new RetryPaymentException("All selected beneficiaries must belong to the same original SO");
        }
        if (!Objects.equals(detail.getPaymentStatusId(), FAILED_PAYMENT_STATUS_ID)
                || !Boolean.TRUE.equals(detail.getIsPaymentFailed())) {
            throw new RetryPaymentException("Only UniPay failed beneficiaries (status 110) can be retried");
        }
        if (!Boolean.TRUE.equals(detail.getIsActive())) {
            throw new RetryPaymentException("An inactive beneficiary record cannot be retried");
        }
        if (valueOrZero(detail.getRetryCount()) >= 1
                || detail.getRetriedInSoNumber() != null
                || detail.getOriginalDetailId() != null) {
            throw new RetryPaymentException(
                    "Payment for " + detail.getShgMemberName() + " has already been retried");
        }
        if (detailRepository.existsByOriginalDetailId(detail.getId())) {
            throw new RetryPaymentException(
                    "A retry sanction order already exists for " + detail.getShgMemberName());
        }
    }

    private List<Long> sanitizeDetailIds(List<Long> detailIds) {
        if (detailIds == null || detailIds.isEmpty()) {
            throw new RetryPaymentException("Select at least one failed beneficiary");
        }
        List<Long> sanitized = detailIds.stream()
                .filter(Objects::nonNull)
                .filter(id -> id > 0)
                .distinct()
                .sorted(Comparator.naturalOrder())
                .toList();
        if (sanitized.isEmpty() || sanitized.size() != detailIds.size()) {
            throw new RetryPaymentException("Invalid or duplicate beneficiary selection");
        }
        return sanitized;
    }

    private long generateSanctionOrderNumber() {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement statement = connection.prepareStatement(
                    "INSERT INTO sanction_order_number_sequence VALUES (NULL)",
                    Statement.RETURN_GENERATED_KEYS);
            return statement;
        }, keyHolder);
        Number key = keyHolder.getKey();
        if (key == null) {
            throw new RetryPaymentException("Unable to generate a new sanction order number");
        }
        return key.longValue();
    }

    private FailedRetryPaymentDto toDto(SanctionOrderMemberDetail detail) {
        FailedRetryPaymentDto dto = new FailedRetryPaymentDto();
        dto.setDetailId(detail.getId());
        dto.setOriginalSanctionOrderNumber(detail.getSanctionOrderNumber());
        dto.setPortalReferenceNo(detail.getPortalReferenceNo());
        dto.setBeneficiaryId(detail.getBeneficiaryId());
        dto.setShgMemberCode(detail.getShgMemberCode());
        dto.setShgMemberName(detail.getShgMemberName());
        dto.setMaskedAccountNumber(maskAccount(detail.getAccountNumber()));
        dto.setIfscCode(detail.getIfscCode());
        dto.setOrderNo(detail.getOrderNo());
        dto.setProductName(detail.getProductName());
        dto.setHindiName(hindiNameFor(detail.getProductName(), detail.getPsmId()));
        dto.setAmount(detail.getIndividualAmount());
        dto.setPaymentStatusId(detail.getPaymentStatusId());
        dto.setFailureReason(detail.getFailureReason());
        dto.setLastSyncAt(detail.getLastSyncAt());
        return dto;
    }

    private String hindiNameFor(String productName, Long psmId) {
        try {
            if (productName != null && !productName.isBlank()) {
                String byName = jdbcTemplate.query(
                        "SELECT hindi_name FROM trade_product_master WHERE TRIM(product_name) = TRIM(?) LIMIT 1",
                        rs -> rs.next() ? rs.getString(1) : null,
                        productName);
                if (byName != null && !byName.isBlank()) {
                    return byName;
                }
            }
            if (psmId == null) {
                return null;
            }
            return jdbcTemplate.query(
                    "SELECT pm.hindi_name FROM trade_product_supplier_mapping m "
                            + "JOIN trade_product_master pm ON pm.id = m.product_master_id "
                            + "WHERE m.id = ? AND TRIM(pm.product_name) = TRIM(?)",
                    rs -> rs.next() ? rs.getString(1) : null,
                    psmId,
                    productName == null ? "" : productName);
        } catch (Exception e) {
            return null;
        }
    }

    private String maskAccount(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) {
            return "-";
        }
        String value = accountNumber.trim();
        if (value.length() <= 4) {
            return value;
        }
        return "*".repeat(value.length() - 4) + value.substring(value.length() - 4);
    }

    private int valueOrZero(Integer value) {
        return value == null ? 0 : value;
    }

    private String currentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()
                && authentication.getName() != null && !authentication.getName().isBlank()) {
            return authentication.getName();
        }
        return "system";
    }
}
