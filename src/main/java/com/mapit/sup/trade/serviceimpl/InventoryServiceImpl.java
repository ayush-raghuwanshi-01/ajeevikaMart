package com.mapit.sup.trade.serviceimpl;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.entity.SHGRegistrationDetails;
import com.mapit.sup.entity.SrlmSHG;
import com.mapit.sup.repository.ShgRegistrationDetailsRepository;
import com.mapit.sup.repository.SrlmSHGRepository;
import com.mapit.sup.trade.bean.ProductSupplierAttributeBean;
import com.mapit.sup.trade.dto.ApiPage;
import com.mapit.sup.trade.dto.InventoryDTO;
import com.mapit.sup.trade.dto.InventoryHistoryDTO;
import com.mapit.sup.trade.dto.InventoryListRowDTO;
import com.mapit.sup.trade.dto.InventoryWithReceiptDTO;
import com.mapit.sup.trade.dto.ReceiptRequestDto;
import com.mapit.sup.trade.dto.ReceiptResponseDto;
import com.mapit.sup.trade.service.ReceiptService;
import com.mapit.sup.trade.entity.Category;
import com.mapit.sup.trade.entity.FinancialYear;
import com.mapit.sup.trade.entity.Inventory;
import com.mapit.sup.trade.entity.InventoryHistory;
import com.mapit.sup.trade.entity.InventorySnapshot;
import com.mapit.sup.trade.entity.OrderItem;
import com.mapit.sup.trade.entity.ProductMaster;
import com.mapit.sup.trade.entity.ProductSupplierAttribute;
import com.mapit.sup.trade.entity.Unit;
import com.mapit.sup.trade.entity.Warehouse;
import com.mapit.sup.trade.mapper.InventoryMapper;
import com.mapit.sup.trade.repository.CategoryRepository;
import com.mapit.sup.trade.repository.FinancialYearRepository;
import com.mapit.sup.trade.repository.InventoryHistoryRepository;
import com.mapit.sup.trade.repository.InventoryRepository;
import com.mapit.sup.trade.repository.InventorySnapshotRepository;
import com.mapit.sup.trade.repository.ProductFeedbackRepository;
import com.mapit.sup.trade.repository.ProductMasterRepository;
import com.mapit.sup.trade.repository.ProductSupplierAttributeRepository;
import com.mapit.sup.trade.repository.ProductSupplierMappingRepository;
import com.mapit.sup.trade.repository.UnitRepository;
import com.mapit.sup.trade.repository.WarehouseRepository;
import com.mapit.sup.trade.service.InventoryService;
import com.mapit.sup.trade.exception.LinkValidationException;
import com.mapit.sup.util.EcommerceLinkValidator;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class InventoryServiceImpl implements InventoryService {

	public static final Logger logger = LoggerFactory.getLogger(InventoryServiceImpl.class);

	@Value("${inventory.image.base-dir}")
	private String inventoryImageBaseDir; // env-wise configurable

	@Autowired
	private CategoryRepository categoryRepository;

	@Autowired
	private ProductMasterRepository productMasterRepository;

	@Autowired
	private InventoryRepository inventoryRepository;

	@Autowired
	private InventoryHistoryRepository inventoryHistoryRepository;

	@Autowired
	private InventorySnapshotRepository inventorySnapshotRepository;

	@Autowired
	private FinancialYearRepository financialYearRepository;

	@Autowired
	private CategoryRepository catRepo;

	@Autowired
	private ProductMasterRepository pmRepo;

	@Autowired
	private SrlmSHGRepository shgRepo;

	@Autowired
	private UnitRepository unitRepo;

	@Autowired
	private WarehouseRepository wareRepo;

	@Autowired
	private ProductFeedbackRepository productFeedbackRepository;
	
	@Autowired
	private ProductSupplierAttributeRepository productSupplierAttributeRepository;
	
	@Autowired
	private ShgRegistrationDetailsRepository shgRepository;
	
	@Autowired
	private WarehouseRepository warehouseRepository;
	
	
	@Autowired
	private ProductSupplierMappingRepository productSupplierMappingRepository;

	@Autowired
	private ReceiptService receiptService;
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	// MIN QTY, MAX QTY, TOTAL QTY VALIDATIONS
	private void validateQuantities(InventoryDTO dto) {

		if (dto == null) {
			throw new IllegalArgumentException("Inventory data is required");
		}

		if (dto.getQuantityTotal() == null || dto.getQuantityTotal() < 0) {
			throw new IllegalArgumentException("Invalid total quantity");
		}
		if (dto.getQuantityTotal() > MAX_INVENTORY_QTY) {
			throw new IllegalArgumentException("Total quantity is too large");
		}
		if (dto.getMinQuantity() == null || dto.getMinQuantity() < 1) {
			throw new IllegalArgumentException("Invalid min quantity");
		}
		if (dto.getMaxQuantity() == null || dto.getMaxQuantity() < dto.getMinQuantity()) {
			throw new IllegalArgumentException("Invalid max quantity");
		}
		if (dto.getMaxQuantity() > dto.getQuantityTotal()) {
			throw new IllegalArgumentException("Max quantity cannot exceed total quantity");
		}
	}

	private static final Set<String> ALLOWED_DIMENSION_UNITS = Set.of("CM", "M");
	private static final Set<String> ALLOWED_WEIGHT_UNITS = Set.of("G", "KG");
	/** tbl_inventory.discount_amount / gst_*_amount are DOUBLE(10,2). */
	private static final double MAX_MONEY_AMOUNT = 99999999.99d;
	private static final double MAX_SALE_PRICE = 100000d;
	private static final double MAX_INVENTORY_QTY = 2147483647d;

	// ---- E-commerce links (null = leave unchanged, blank = clear) ----
	private void validateEcommerceLinks(InventoryDTO dto) {
		String error = EcommerceLinkValidator.validate(dto.getFlipkartProductLink(),
				dto.getAmazonProductLink(), dto.getOtherEcommerceLink());
		if (error != null) {
			throw new LinkValidationException(error);
		}
	}

	private String linkOrNull(String link) {
		return (link == null || link.trim().isEmpty()) ? null : link.trim();
	}

	private void applyEcommerceLinks(Inventory e, InventoryDTO dto) {
		if (dto.getFlipkartProductLink() != null) {
			e.setFlipkartProductLink(linkOrNull(dto.getFlipkartProductLink()));
		}
		if (dto.getAmazonProductLink() != null) {
			e.setAmazonProductLink(linkOrNull(dto.getAmazonProductLink()));
		}
		if (dto.getOtherEcommerceLink() != null) {
			e.setOtherEcommerceLink(linkOrNull(dto.getOtherEcommerceLink()));
		}
	}

	private void validatePackageDetails(InventoryDTO dto) {
		if (dto == null) {
			throw new IllegalArgumentException("Inventory data is required");
		}

		if (dto.getPackageLength() == null || dto.getPackageLength() <= 0) {
			throw new IllegalArgumentException("Package length is required and must be greater than 0");
		}
		if (dto.getPackageWidth() == null || dto.getPackageWidth() <= 0) {
			throw new IllegalArgumentException("Package width is required and must be greater than 0");
		}
		if (dto.getPackageHeight() == null || dto.getPackageHeight() <= 0) {
			throw new IllegalArgumentException("Package height is required and must be greater than 0");
		}
		if (dto.getPackageWeight() == null || dto.getPackageWeight() <= 0) {
			throw new IllegalArgumentException("Package weight is required and must be greater than 0");
		}

		String dimensionUnit = dto.getDimensionUnit() == null
				? null
				: dto.getDimensionUnit().trim().toUpperCase();
		if (dimensionUnit == null || !ALLOWED_DIMENSION_UNITS.contains(dimensionUnit)) {
			throw new IllegalArgumentException("Dimension unit must be CM or M");
		}

		String weightUnit = dto.getWeightUnit() == null
				? null
				: dto.getWeightUnit().trim().toUpperCase();
		if (weightUnit == null || !ALLOWED_WEIGHT_UNITS.contains(weightUnit)) {
			throw new IllegalArgumentException("Weight unit must be G or KG");
		}

		dto.setDimensionUnit(dimensionUnit);
		dto.setWeightUnit(weightUnit);
	}

	private void validateMoneyAmounts(InventoryDTO dto) {
		if (dto == null) {
			throw new IllegalArgumentException("Inventory data is required");
		}
		requireMoneyInRange(dto.getMrp(), "MRP");
		requireMoneyInRange(dto.getSalePrice(), "Sale price");
		if (dto.getSalePrice() != null && dto.getSalePrice() > MAX_SALE_PRICE) {
			throw new IllegalArgumentException("Sale price cannot exceed " + (long) MAX_SALE_PRICE);
		}
		requireMoneyInRange(dto.getDiscountAmount(), "Discount amount");
		requireMoneyInRange(dto.getGstCgstAmount(), "CGST amount");
		requireMoneyInRange(dto.getGstSgstAmount(), "SGST amount");
		requireMoneyInRange(dto.getGstIgstAmount(), "IGST amount");
		requireMoneyInRange(dto.getGstTotalAmount(), "Total GST amount");
		if (dto.getMsp() != null) {
			requireMoneyInRange(dto.getMsp(), "MSP");
		}
	}

	private void requireMoneyInRange(Double value, String label) {
		if (value == null) {
			return;
		}
		if (!Double.isFinite(value) || value < 0 || value > MAX_MONEY_AMOUNT) {
			throw new IllegalArgumentException(
					label + " must be between 0 and " + MAX_MONEY_AMOUNT);
		}
	}

	@Override
	public InventoryDTO upsert(InventoryDTO dto, String actor) {

		if (dto.getSalePrice() != null && dto.getSalePrice() < 0) {
			throw new IllegalArgumentException("Sale price cannot be negative");
		}

		validateQuantities(dto);
		validateMoneyAmounts(dto);
		validateEcommerceLinks(dto);

//		Inventory e = dto.getId() != null ? inventoryRepository.findOne(dto.getId()) : null;
		Inventory e = dto.getId() != null ? inventoryRepository.findById(dto.getId()).orElse(null) : null;
		if (e == null) {
			e = new Inventory();
			validatePackageDetails(dto);
		}

		Double prev = e.getQuantityTotal() == null ? 0d : e.getQuantityTotal();

		// map fields
		e.setWarehouseId(dto.getWarehouseId());
		e.setProductMasterId(dto.getProductMasterId());
		e.setProductMappingId(dto.getProductMappingId());
		e.setCategoryId(dto.getCategoryId());
		e.setSubCategoryId(dto.getSubCategoryId());
		e.setSupplierId(dto.getSupplierId());
		e.setSupplierEntityType(dto.getSupplierEntityType());
		e.setUomId(dto.getUomId());
		e.setBatchNo(dto.getBatchNo());
		e.setHsnCode(dto.getHsnCode());
		e.setGstSgstPercent(dto.getGstSgstPercent() != null ? dto.getGstSgstPercent() : 0d);
		e.setGstCgstPercent(dto.getGstCgstPercent() != null ? dto.getGstCgstPercent() : 0d);
		e.setGstIgstPercent(dto.getGstIgstPercent() != null ? dto.getGstIgstPercent() : 0d);

		e.setMrp(dto.getMrp() != null ? dto.getMrp() : 0d);

		e.setMsp(dto.getMsp() != null ? dto.getMsp() : 0d);

		// e.setSalePrice(dto.getSalePrice());
		e.setDiscountPercent(dto.getDiscountPercent() != null ? dto.getDiscountPercent() : 0d);

		// e.setQuantityTotal(dto.getQuantityTotal());
		e.setQuantityAvailable(dto.getQuantityTotal());
		e.setMinQuantity(dto.getMinQuantity());
		e.setMaxQuantity(dto.getMaxQuantity());
		e.setQuantityReserved(dto.getQuantityReserved() == null ? 0d : dto.getQuantityReserved());
		e.setIsEnabled((byte) 1);
		e.setIsOutOfStock((byte) ((dto.getQuantityTotal() != null && dto.getQuantityTotal() > 0) ? 0 : 1));

		e.setImageUrl1(dto.getImageUrl1());
		e.setImageUrl2(dto.getImageUrl2());
		e.setImageUrl3(dto.getImageUrl3());
		e.setImageUrl4(dto.getImageUrl4());
		e.setImageUrl5(dto.getImageUrl5());

		applyEcommerceLinks(e, dto);

		if (dto.getPackageLength() != null) {
			e.setPackageLength(dto.getPackageLength());
		}
		if (dto.getPackageWidth() != null) {
			e.setPackageWidth(dto.getPackageWidth());
		}
		if (dto.getPackageHeight() != null) {
			e.setPackageHeight(dto.getPackageHeight());
		}
		if (dto.getPackageWeight() != null) {
			e.setPackageWeight(dto.getPackageWeight());
		}
		if (dto.getDimensionUnit() != null) {
			e.setDimensionUnit(dto.getDimensionUnit().trim().toUpperCase());
		}
		if (dto.getWeightUnit() != null) {
			e.setWeightUnit(dto.getWeightUnit().trim().toUpperCase());
		}

		Date now = new Date();
		if (e.getId() == null) {
			e.setCreatedBy(actor);
			e.setCreatedDate(now);
		} else {
			e.setModifiedBy(actor);
			e.setModifiedDate(now);
		}

		// **Fetch current financial year based on current date**
//	    LocalDate td = LocalDate.now();
//	    FinancialYear currentFy = financialYearRepository.findByDate(td);
//
//	    if (currentFy == null) {
//	        throw new RuntimeException("No financial year found for current date: " + td);
//	    }
//
//	    e.setFinancialYear(currentFy);
		LocalDate td = LocalDate.now();
		Date currentDate = java.sql.Date.valueOf(td); // convert LocalDate to java.sql.Date

		FinancialYear currentFy = financialYearRepository.findByDate(currentDate);
		if (currentFy == null) {
			throw new RuntimeException("No financial year found for current date: " + td);
		}

		e.setFinancialYear(currentFy);

// ---------------- gst amt. save logic ---------------------//

//		
//		// MSP
//		BigDecimal msp = BigDecimal.valueOf(
//		        e.getMsp() != null ? e.getMsp() : 0d
//		);
//
//		BigDecimal discountPercent = BigDecimal.valueOf(
//		        e.getDiscountPercent() != null ? e.getDiscountPercent() : 0d
//		);
//
//		// Discount amount = CEILING( msp * discount% / 100 )
//		BigDecimal discountAmt = msp
//		        .multiply(discountPercent)
//		        .divide(BigDecimal.valueOf(100), 4, RoundingMode.CEILING)
//		        .setScale(2, RoundingMode.CEILING);
//
//		e.setDiscountAmount(discountAmt.doubleValue());
//
//		// Base amount after discount
//		BigDecimal baseAmount = msp.subtract(discountAmt);
//
//		// GST %
//		BigDecimal cgstPercent = BigDecimal.valueOf(
//		        e.getGstCgstPercent() != null ? e.getGstCgstPercent() : 0d
//		);
//
//		BigDecimal sgstPercent = BigDecimal.valueOf(
//		        e.getGstSgstPercent() != null ? e.getGstSgstPercent() : 0d
//		);
//
//		BigDecimal igstPercent = BigDecimal.valueOf(
//		        e.getGstIgstPercent() != null ? e.getGstIgstPercent() : 0d
//		);
//
//		// GST amounts (CEILING)
//		BigDecimal cgstAmt = baseAmount
//		        .multiply(cgstPercent)
//		        .divide(BigDecimal.valueOf(100), 4, RoundingMode.CEILING)
//		        .setScale(2, RoundingMode.CEILING);
//
//		BigDecimal sgstAmt = baseAmount
//		        .multiply(sgstPercent)
//		        .divide(BigDecimal.valueOf(100), 4, RoundingMode.CEILING)
//		        .setScale(2, RoundingMode.CEILING);
//
//		BigDecimal igstAmt = baseAmount
//		        .multiply(igstPercent)
//		        .divide(BigDecimal.valueOf(100), 4, RoundingMode.CEILING)
//		        .setScale(2, RoundingMode.CEILING);
//
//		// Total GST
//		BigDecimal totalGstAmt = cgstAmt
//		        .add(sgstAmt)
//		        //.add(igstAmt)
//		        .setScale(2, RoundingMode.CEILING);
//
//		e.setGstCgstAmount(cgstAmt != null ? cgstAmt.doubleValue() : 0d);
//		e.setGstSgstAmount(sgstAmt != null ? sgstAmt.doubleValue() : 0d);
//		e.setGstIgstAmount(igstAmt != null ? igstAmt.doubleValue() : 0d);
//		e.setGstTotalAmount(totalGstAmt != null ? totalGstAmt.doubleValue() : 0d);
//
//
//		// Sale price = base + GST (CEILING)
//		BigDecimal salePrice = baseAmount
//		        .add(totalGstAmt)
//		        .setScale(2, RoundingMode.CEILING);
//
//		e.setSalePrice(salePrice != null ? salePrice.doubleValue() : 0d);

		// ---------- PRICE & GST (FROM UI ONLY) ----------

		e.setDiscountPercent(dto.getDiscountPercent() != null ? dto.getDiscountPercent() : 0d);
		e.setDiscountAmount(dto.getDiscountAmount() != null ? dto.getDiscountAmount() : 0d);

		e.setGstCgstPercent(dto.getGstCgstPercent() != null ? dto.getGstCgstPercent() : 0d);
		e.setGstSgstPercent(dto.getGstSgstPercent() != null ? dto.getGstSgstPercent() : 0d);
		e.setGstIgstPercent(dto.getGstIgstPercent() != null ? dto.getGstIgstPercent() : 0d);

		e.setGstCgstAmount(dto.getGstCgstAmount() != null ? dto.getGstCgstAmount() : 0d);
		e.setGstSgstAmount(dto.getGstSgstAmount() != null ? dto.getGstSgstAmount() : 0d);
		e.setGstIgstAmount(dto.getGstIgstAmount() != null ? dto.getGstIgstAmount() : 0d);
		e.setGstTotalAmount(dto.getGstTotalAmount() != null ? dto.getGstTotalAmount() : 0d);

		e.setSalePrice(dto.getSalePrice() != null ? dto.getSalePrice() : 0d);

		// save inventory
		e = inventoryRepository.save(e);

		// write history
		InventoryHistory h = new InventoryHistory();
		h.setInventoryId(e.getId());
		h.setChangeType(dto.getId() == null ? "CREATE" : "UPDATE");
		h.setPrevQty(prev);
		Double newQty = e.getQuantityTotal() == null ? 0d : e.getQuantityTotal();
		h.setNewQty(newQty);
		h.setChangeQty(newQty - prev);
		h.setCreatedBy(actor);
		h.setCreatedDate(now);
		inventoryHistoryRepository.save(h);

		// snapshot (midnight date for uniqueness)
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);
		Date today = cal.getTime();

		InventorySnapshot snap = new InventorySnapshot();
		snap.setInventoryId(e.getId());
		snap.setSnapshotDate(today);
		Double qt = e.getQuantityTotal() == null ? 0d : e.getQuantityTotal();
		Double qr = e.getQuantityReserved() == null ? 0d : e.getQuantityReserved();
		snap.setQuantityTotal(qt);
		snap.setQuantityReserved(qr);
		snap.setQuantityAvailable(qt - qr);
		snap.setCreatedDate(now);
		inventorySnapshotRepository.save(snap);

		return InventoryMapper.toDTO(e);
	}

	@Override
	@org.springframework.transaction.annotation.Transactional(rollbackFor = Exception.class)
	public InventoryWithReceiptDTO createWithReceipt(InventoryDTO dto, String actor) {
		InventoryDTO saved = upsert(dto, actor);

		Double receivedQty = dto.getQuantityTotal() != null ? dto.getQuantityTotal()
				: (saved.getQuantityAvailable() != null ? saved.getQuantityAvailable() : 0d);

		ReceiptRequestDto receiptRequest = buildReceiptRequest(saved, dto, receivedQty);
		List<ReceiptResponseDto> receipts = receiptService.addReceipt(receiptRequest);
		Long receiptNo = extractReceiptNo(receipts);
		if (receiptNo == null) {
			throw new RuntimeException("Receipt number not returned after inventory create");
		}

		return new InventoryWithReceiptDTO(saved, receiptNo, receipts);
	}

	private ReceiptRequestDto buildReceiptRequest(InventoryDTO saved, InventoryDTO request, Double receivedQuantity) {
		ReceiptRequestDto r = new ReceiptRequestDto();
		r.setWarehouseId(saved.getWarehouseId() != null ? saved.getWarehouseId() : request.getWarehouseId());
		r.setProductMasterId(
				saved.getProductMasterId() != null ? saved.getProductMasterId() : request.getProductMasterId());
		r.setProductMappingId(
				saved.getProductMappingId() != null ? saved.getProductMappingId() : request.getProductMappingId());
		r.setCategoryId(saved.getCategoryId() != null ? saved.getCategoryId() : request.getCategoryId());
		r.setSubCategoryId(saved.getSubCategoryId() != null ? saved.getSubCategoryId() : request.getSubCategoryId());
		r.setSupplierId(saved.getSupplierId() != null ? saved.getSupplierId() : request.getSupplierId());
		r.setSupplierEntityType(
				saved.getSupplierEntityType() != null ? saved.getSupplierEntityType() : request.getSupplierEntityType());
		r.setUomId(saved.getUomId() != null ? saved.getUomId() : request.getUomId());
		r.setBatchNo(saved.getBatchNo() != null ? saved.getBatchNo() : request.getBatchNo());
		r.setHsnCode(saved.getHsnCode() != null ? saved.getHsnCode() : request.getHsnCode());
		r.setMrp(request.getMrp() != null ? request.getMrp() : saved.getMrp());
		r.setMsp(request.getMsp() != null ? request.getMsp() : saved.getMsp());
		r.setSalePrice(request.getSalePrice() != null ? request.getSalePrice() : saved.getSalePrice());
		r.setSgstPercent(request.getGstSgstPercent() != null ? request.getGstSgstPercent() : saved.getGstSgstPercent());
		r.setCgstPercent(request.getGstCgstPercent() != null ? request.getGstCgstPercent() : saved.getGstCgstPercent());
		r.setReceivedQuantity(receivedQuantity);
		return r;
	}

	private Long extractReceiptNo(List<ReceiptResponseDto> receipts) {
		if (receipts == null || receipts.isEmpty()) {
			return null;
		}
		return receipts.get(0).getReceiptNo();
	}

	@Override
	@org.springframework.transaction.annotation.Transactional(readOnly = true)
	public ApiPage<InventoryListRowDTO> list(String compQuery,Integer districtId, Integer blockId, Long categoryId, Long subCategoryId,
			int page, int size) {

		ApiPage<InventoryListRowDTO> out = new ApiPage<InventoryListRowDTO>();
		try {
			Sort sort =  Sort.by(Direction.DESC, "id");
			Pageable pageable = PageRequest.of(page, size, sort);

			Page<Inventory> pg = filter(compQuery, districtId, blockId, categoryId, subCategoryId, pageable);
			
			// for avg. rating
			List<Long> inventoryIds = pg.getContent().stream().map(Inventory::getId).collect(Collectors.toList());

			Map<Long, Object[]> ratingMap = new HashMap<>();

			if (!inventoryIds.isEmpty()) {
				List<Object[]> ratingData = productFeedbackRepository.findRatingsByInventoryIds(inventoryIds); // [[10,
																												// 4.0,
																												// 3],
																												// [20,
																												// 3.0,
																												// 2]]

				for (Object[] row : ratingData) {
					Long inventoryId = (Long) row[0];
					Double avg = (Double) row[1];
					Long count = (Long) row[2];

					ratingMap.put(inventoryId, new Object[] { avg, count });
				}
			}

			out.content = pg.getContent().stream().map(e -> {
				InventoryListRowDTO d = new InventoryListRowDTO();
				d.id = e.getId();
				//d.warehouseName = String.valueOf(e.getWarehouseId());
				if (e.getWarehouseId() != null) {
				    warehouseRepository.findById(e.getWarehouseId())
				        .ifPresent(w -> {
				        	d.warehouseName = w.getName();
				        	if (w.getOffice() != null) {
				        		d.warehouseNameHindi = w.getOffice().getOfficeNameHi();
				        	}
				        });
				} else {
				    d.warehouseName = "-";
				}
				d.productMasterId = e.getProductMasterId();
				d.categoryId = e.getCategoryId();
				d.subCategoryId = e.getSubCategoryId();
				// quantity_available is the sellable stock (updated on order); do not subtract reserved again
				Double available = e.getQuantityAvailable() == null ? 0 : e.getQuantityAvailable();
				d.quantityAvailable = available < 0 ? 0 : available;
				d.minQuantity = e.getMinQuantity();
				d.maxQuantity = e.getMaxQuantity();
				d.salePrice = e.getSalePrice();
				d.sgst = e.getGstSgstPercent();
				d.cgst = e.getGstCgstPercent();
				d.igst = e.getGstIgstPercent();

				Double discountedMSP = calculateDiscountedMSP(e.getMsp(), e.getDiscountPercent());
				d.discountedMSP = discountedMSP;
				d.msp = e.getMsp();
				d.discountPercent = e.getDiscountPercent();
				d.discountAmount = e.getDiscountAmount();
				d.gstCgstAmount = e.getGstCgstAmount();
				d.gstSgstAmount = e.getGstSgstAmount();
				d.gstIgstAmount = e.getGstIgstAmount();
				d.gstTotalAmount = e.getGstTotalAmount();

				// -------- DTO level derived pricing --------
				Double mrp = e.getMrp() == null ? 0d : e.getMrp();
				Double gstTotal = e.getGstTotalAmount() == null ? 0d : e.getGstTotalAmount();
				Double discountAmount = e.getDiscountAmount() == null ? 0d : e.getDiscountAmount();

				// MRP + GST (original price before discount)
				Double mrpWithGst = mrp + gstTotal;

				// Discount flag
				boolean hasDiscount = discountAmount > 0;

				// set into DTO
				d.mrp = e.getMrp();
				d.mrpWithGst = BigDecimal.valueOf(mrpWithGst)
			            .setScale(2, RoundingMode.HALF_UP)
			            .doubleValue();
				d.hasDiscount = hasDiscount;

				// Populate details for UI

				// select productName from product master where id = e.getProductMasterId();
				ProductMaster pm = productMasterRepository.findById(e.getProductMasterId()).orElse(null);
				if (pm != null) {
					if (pm.getProductName() != null) {
						d.productName = pm.getProductName();
					}
					d.hindiName = pm.getProductNameHindi();
					d.isEnabled = pm.getIsEnabled();
				}

				// select categoryName from trade_category where id = e.getCategoryId();
				if(e.getCategoryId() != null) {
					Optional<Category> c = categoryRepository.findById(e.getCategoryId());
					if (c.isPresent()) {
						if (c.get().getCategoryName() != null) {
							d.categoryName = c.get().getCategoryName();
						}
						d.categoryNameHindi = c.get().getCategoryNameHindi();
					}
				}
				//System.out.print("e-->"+e);
				String imagePath = e.getImageUrl1();
				 System.out.println("imagePath: "+ imagePath);
				d.sellingPrice = e.getSalePrice();
				d.imagePath = imagePath != null ? imagePath : "images/products/" + "Product1.jpg";
				d.inventoryId = e.getId();

				logger.info("Inventory ID: {} | Raw imagePath from DB: {}", e.getId(), imagePath);
				logger.info("Inventory ID: {} | Final imagePath set in DTO: {}", e.getId(), d.imagePath);
				
				d.supplierId = e.getSupplierId();
				d.flipkartProductLink = e.getFlipkartProductLink();
				d.amazonProductLink = e.getAmazonProductLink();
				d.otherEcommerceLink = e.getOtherEcommerceLink();

				Object[] rating = ratingMap.get(e.getId());

				if (rating != null) {
					d.avgRating = (Double) rating[0];
					d.totalReviews = (Long) rating[1];
				} else {
					d.avgRating = 0.0;
					d.totalReviews = 0L;
				}

				return d;
			}).collect(Collectors.toList());

			// Batch-enrich SHG group name + district from srlm_shg_master (avoid N+1)
			Set<String> supplierIds = out.content.stream()
					.map(d -> d.supplierId)
					.filter(id -> id != null && !id.isEmpty())
					.collect(Collectors.toSet());
			if (!supplierIds.isEmpty()) {
				Map<String, SrlmSHG> shgMap = shgRepo.findByShgGroupCodeIn(supplierIds).stream()
						.filter(s -> s.getShgGroupCode() != null)
						.collect(Collectors.toMap(SrlmSHG::getShgGroupCode, s -> s, (a, b) -> a));
				for (InventoryListRowDTO d : out.content) {
					if (d.supplierId == null) {
						continue;
					}
					SrlmSHG shg = shgMap.get(d.supplierId);
					if (shg != null) {
						d.shgGroupName = shg.getGroupName();
						d.districtName = shg.getDistrictName();
					}
				}
			}

			out.totalElements = pg.getTotalElements();
			out.totalPages = pg.getTotalPages();
			out.page = page;
			out.size = size;
			out.message = "Data fetched successfully";
			out.status = true;

			return out;
		} catch (Exception e2) {
			e2.printStackTrace();
			out.status = false;
			out.message = "Data Fetch Failed";
			return out;
		}
	}

	
	@Override
	@org.springframework.transaction.annotation.Transactional(readOnly = true)
	public InventoryDTO get(Long id) {

	    logger.info("========== START InventoryService.get ==========");
	    logger.info("Fetching inventory details for inventoryId={}", id);

	    try {

	      //  Inventory inv = inventoryRepository.findById(id).orElse(null);
	    	Inventory inv = inventoryRepository.findByIdWithFinancialYear(id).orElse(null);

	        if (inv == null) {
	            logger.error("Inventory not found for inventoryId={}", id);
	            throw new RuntimeException("Inventory not found: " + id);
	        }

	        logger.info(
	                "Inventory found. inventoryId={}, productMappingId={}, productMasterId={}, warehouseId={}, supplierId={}",
	                inv.getId(),
	                inv.getProductMappingId(),
	                inv.getProductMasterId(),
	                inv.getWarehouseId(),
	                inv.getSupplierId());

	        logger.info("Converting Inventory entity to DTO");
	        InventoryDTO dto = InventoryMapper.toDTOData(inv);
	        logger.info("InventoryDTO created successfully");

	        Double discountedMSP =
	                calculateDiscountedMSP(dto.getMsp(), dto.getDiscountPercent());

	        dto.setDiscountedMSP(discountedMSP);

	        logger.info("Discounted MSP calculated: {}", discountedMSP);

	        Double mrp = dto.getMrp() == null ? 0d : dto.getMrp();
	        Double gstTotal = dto.getGstTotalAmount() == null ? 0d : dto.getGstTotalAmount();
	        Double discountAmount = dto.getDiscountAmount() == null ? 0d : dto.getDiscountAmount();

	        Double mrpWithGst = mrp + gstTotal;
	        boolean hasDiscount = discountAmount > 0;

	        dto.mrpWithGst = BigDecimal.valueOf(mrpWithGst).setScale(2, RoundingMode.HALF_UP).doubleValue();
	        dto.hasDiscount = hasDiscount;

	        logger.info(
	                "Pricing calculated. MRP={}, GST={}, DiscountAmount={}, MRPWithGST={}, HasDiscount={}",
	                mrp,
	                gstTotal,
	                discountAmount,
	                mrpWithGst,
	                hasDiscount);

	        logger.info("Fetching ratings for inventoryId={}", inv.getId());

	        List<Object[]> list =
	                productFeedbackRepository.findRatingByInventoryId(inv.getId());

	        logger.info("Ratings query executed. Records found={}", list.size());

	        logger.info("Fetching attributes for productMappingId={}",
	                inv.getProductMappingId());

	        List<ProductSupplierAttribute> atr =
	                productSupplierAttributeRepository
	                        .findByProductSupplierMappingId(inv.getProductMappingId());

	        logger.info("Attributes fetched. Count={}", atr.size());

	        List<ProductSupplierAttributeBean> attributeList = new ArrayList<>();

	        for (ProductSupplierAttribute a : atr) {

	            ProductSupplierAttributeBean bean =
	                    new ProductSupplierAttributeBean();

	            bean.setAttributeName(a.getAttributeName());
	            bean.setAttributeValue(a.getAttributeValue());

	            attributeList.add(bean);
	        }

	        dto.setAttributes(attributeList);

	        logger.info("Attribute mapping completed. DTO attribute count={}",
	                attributeList.size());

	        if (inv.getUomId() != null) {

	            logger.info("Fetching UOM details. uomId={}", inv.getUomId());

	            unitRepo.findById(inv.getUomId()).ifPresent(unit -> {
	                dto.setUnitName(unit.getName());
	                logger.info("UOM found. unitName={}", unit.getName());
	            });
	        }

	        if (inv.getCategoryId() != null) {

	            logger.info("Fetching category details. categoryId={}",
	                    inv.getCategoryId());

	            categoryRepository.findById(inv.getCategoryId()).ifPresent(cat -> {
	                dto.setCategoryName(cat.getCategoryName());
	                dto.setCategoryNameHindi(cat.getCategoryNameHindi());
	                logger.info("Category found. categoryName={}",
	                        cat.getCategoryName());
	            });
	        }

	        if (inv.getSubCategoryId() != null) {

	            logger.info("Fetching sub-category details. subCategoryId={}",
	                    inv.getSubCategoryId());

	            categoryRepository.findById(inv.getSubCategoryId()).ifPresent(sub -> {
	                dto.setSubCategoryName(sub.getCategoryName());
	                dto.setSubCategoryNameHindi(sub.getCategoryNameHindi());
	                logger.info("Sub-category found. subCategoryName={}",
	                        sub.getCategoryName());
	            });
	        }

	        if (inv.getSupplierId() != null) {

	            logger.info("Fetching supplier details. supplierId={}",
	                    inv.getSupplierId());

	            // Prefer srlm_shg_master for storefront SHG name + district (single source of truth)
	            SrlmSHG srlmShg = shgRepo.findByShgGroupCode(inv.getSupplierId());
	            if (srlmShg != null) {
	                dto.setShgGroupName(srlmShg.getGroupName());
	                dto.setDistrictName(srlmShg.getDistrictName());
	                dto.setSupplierName(srlmShg.getGroupName());
	                logger.info("SHG master found. shgGroupName={}, districtName={}",
	                        srlmShg.getGroupName(), srlmShg.getDistrictName());
	            } else {
	                SHGRegistrationDetails shg =
	                        shgRepository.findByShgGroupCode(inv.getSupplierId());
	                if (shg != null) {
	                    dto.setSupplierName(shg.getShgGroupName());
	                    dto.setShgGroupName(shg.getShgGroupName());
	                    logger.info("Supplier found via registration. supplierName={}",
	                            shg.getShgGroupName());
	                } else {
	                    logger.warn("Supplier not found for supplierId={}",
	                            inv.getSupplierId());
	                }
	            }
	        }

	        if (inv.getWarehouseId() != null) {

	            logger.info("Fetching warehouse details. warehouseId={}",
	                    inv.getWarehouseId());

	            warehouseRepository.findById(inv.getWarehouseId()).ifPresent(w -> {

	                dto.setWareHouseName(w.getName());
	                dto.setWareHouseNameHindi(w.getOffice() != null ? w.getOffice().getOfficeNameHi() : null);
	                dto.setWarehouseAddress(w.getAddress());
	                dto.setWarehouseCity(w.getCity());
	                dto.setWarehousePincode(w.getPincode());
	                dto.setWarehouseContactPerson(w.getContactPerson());
	                dto.setWarehouseContactMobile(w.getContactMobile());

	                logger.info("Warehouse found. warehouseName={}",
	                        w.getName());
	            });
	        }

	        if (inv.getProductMasterId() != null) {

	            logger.info("Fetching product master details. productMasterId={}",
	                    inv.getProductMasterId());

	            pmRepo.findById(inv.getProductMasterId())
	                    .ifPresent(pm -> {

	                        dto.setProductName(pm.getProductName());
	                        dto.setHindiName(pm.getProductNameHindi());

	                        logger.info("Product master found. productName={}",
	                                pm.getProductName());
	                    });
	        }

	        if (inv.getProductMappingId() != null) {

	            logger.info("Fetching product mapping details. productMappingId={}",
	                    inv.getProductMappingId());

	            productSupplierMappingRepository
	                    .findById(inv.getProductMappingId())
	                    .ifPresent(mapping -> {

	                        dto.setDescription(mapping.getDescription());

	                        logger.info("Product mapping found. Description fetched successfully");
	                    });
	        }

	        if (!list.isEmpty()) {

	            Object[] row = list.get(0);

	            Double avg =
	                    row[0] != null ? ((Number) row[0]).doubleValue() : 0.0;

	            Long count =
	                    row[1] != null ? ((Number) row[1]).longValue() : 0L;

	            dto.setAvgRating(avg);
	            dto.setTotalReviews(count);

	            logger.info(
	                    "Ratings calculated. avgRating={}, totalReviews={}",
	                    avg,
	                    count);

	        } else {

	            dto.setAvgRating(0.0);
	            dto.setTotalReviews(0L);

	            logger.info("No ratings found for inventoryId={}",
	                    inv.getId());
	        }

	        logger.info(
	                "Inventory response prepared successfully for inventoryId={}",
	                id);

	        logger.info("========== END InventoryService.get ==========");

	        return dto;

	    } catch (Exception ex) {
	    	ex.printStackTrace();
	        logger.error(
	                "Error while fetching inventory details for inventoryId={}",
	                id,
	                ex,
	                ex.getMessage());

	        throw ex;
	    }
	}

	@Override
	public List<InventoryHistoryDTO> history(Long inventoryId) {
		return inventoryHistoryRepository.findByInventoryIdOrderByCreatedDateDesc(inventoryId).stream().map(h -> {
			InventoryHistoryDTO d = new InventoryHistoryDTO();
			d.id = h.getId();
			d.inventoryId = h.getInventoryId();
			d.changeType = h.getChangeType();
			d.changeQty = h.getChangeQty();
			d.prevQty = h.getPrevQty();
			d.newQty = h.getNewQty();
			d.referenceType = h.getReferenceType();
			d.referenceId = h.getReferenceId();
			d.remark = h.getRemark();
			d.createdDate = h.getCreatedDate();
			return d;
		}).collect(Collectors.toList());
	}

	// ---------- IMAGE SAVE LOGIC ----------
//	@Override
//	public InventoryDTO saveImages(Long inventoryId, List<MultipartFile> files, String actor) {
//
//		System.out.println(
//				"saveImages() called for inventoryId=" + inventoryId + " files=" + (files == null ? 0 : files.size()));
//
//		Inventory inventory = inventoryRepository.findOne(inventoryId);
//		if (inventory == null) {
//			throw new IllegalArgumentException("Invalid inventory ID: " + inventoryId);
//		}
//
//		if (files == null || files.isEmpty()) {
//			// nothing to do
//			return InventoryMapper.toDTO(inventory);
//		}
//
//		// Directory: <baseDir>/<inventoryId>/
//		Path dir = Paths.get(inventoryImageBaseDir, String.valueOf(inventoryId));
//		try {
//			Files.createDirectories(dir);
//			System.out.println("Images dir = " + dir.toAbsolutePath());
//		} catch (IOException e) {
//			throw new RuntimeException("Failed to create directory for images: " + dir, e);
//		}
//
//		int idx = 0;
//		for (MultipartFile file : files) {
//			if (file == null || file.isEmpty())
//				continue;
//			idx++;
//			if (idx > 5)
//				break; // max 5 images
//
//			String originalName = file.getOriginalFilename();
//			String ext = ".jpg";
//			if (originalName != null && originalName.contains(".")) {
//				ext = originalName.substring(originalName.lastIndexOf('.'));
//			}
//
//			String fileName = "image" + idx + ext;
//			Path target = dir.resolve(fileName);
//
//			try (InputStream in = file.getInputStream()) {
//				Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
//				System.out.println("Saved image: " + target.toAbsolutePath());
//			} catch (IOException e) {
//				throw new RuntimeException("Failed to save image " + fileName, e);
//			}
//
//			String url = "/images/inventory/" + inventoryId + "/" + fileName;
//
//			switch (idx) {
//			case 1:
//				inventory.setImageUrl1(url);
//				break;
//			case 2:
//				inventory.setImageUrl2(url);
//				break;
//			case 3:
//				inventory.setImageUrl3(url);
//				break;
//			case 4:
//				inventory.setImageUrl4(url);
//				break;
//			case 5:
//				inventory.setImageUrl5(url);
//				break;
//			default:
//				break;
//			}
//		}
//
//		// optional: last modified update
//		inventory.setModifiedBy(actor);
//		inventory.setModifiedDate(new Date());
//
//		inventory = inventoryRepository.save(inventory);
//
//		System.out.println("Image URLs saved for inventory " + inventoryId + " => " + inventory.getImageUrl1() + ", "
//				+ inventory.getImageUrl2());
//
//		return InventoryMapper.toDTO(inventory);
//	}

	@Override
	public InventoryDTO saveImages(Long inventoryId, List<MultipartFile> files, List<Integer> indexes, String actor)
			throws IOException {

		Inventory inventory = inventoryRepository.findById(inventoryId)
				.orElseThrow(() -> new EntityNotFoundException("Inventory not found: " + inventoryId));

		Path dir = Paths.get(inventoryImageBaseDir, String.valueOf(inventoryId));
		Files.createDirectories(dir);

		for (int i = 0; i < files.size(); i++) {

			MultipartFile file = files.get(i);
			Integer idx = indexes.get(i); // 🔥 real slot number

			if (file == null || file.isEmpty())
				continue;
			if (idx < 1 || idx > 5)
				continue;

			String ext = ".jpg";
			String originalName = file.getOriginalFilename();
			if (originalName != null && originalName.contains(".")) {
				ext = originalName.substring(originalName.lastIndexOf('.'));
			}

			String fileName = "image" + idx + ext;
			Path target = dir.resolve(fileName);

			Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

			String url = "/images/inventory/" + inventoryId + "/" + fileName;

			switch (idx) {
			case 1:
				inventory.setImageUrl1(url);
				break;
			case 2:
				inventory.setImageUrl2(url);
				break;
			case 3:
				inventory.setImageUrl3(url);
				break;
			case 4:
				inventory.setImageUrl4(url);
				break;
			case 5:
				inventory.setImageUrl5(url);
				break;
			}
		}

		inventory.setModifiedBy(actor);
		inventory.setModifiedDate(new Date());

		return InventoryMapper.toDTO(inventoryRepository.save(inventory));
	}

	@Override
	public void reduceInventoryAfterOrder2(List<OrderItem> orderItems) {

		if (orderItems == null || orderItems.isEmpty()) {
			throw new IllegalArgumentException("Order items list is null or empty");
		}
		logger.info("Reducing inventory for {} order items", orderItems.size());
		try {
			for (OrderItem item : orderItems) {

				if (item == null) {
					throw new IllegalStateException("OrderItem is null");
				}

				if (item.getQuantity() == null || item.getQuantity() <= 0) {
					throw new IllegalStateException("Invalid quantity for orderItemId=" + item.getOrderItemId());
				}
				if (item.getProductMappingId() == null || item.getWarehouseId() == null
						|| item.getInventoryId() == null) {

					throw new IllegalStateException(
							"Missing inventory identifiers for orderItemId=" + item.getOrderItemId());
				}
				logger.info(
						"Reducing inventory | orderItemId={}, productMappingId={}, warehouseId={}, inventoryId={}, qty={}",
						item.getOrderItemId(), item.getProductMappingId(), item.getWarehouseId(), item.getInventoryId(),
						item.getQuantity());

				// Load inventory
				List<Inventory> invList = inventoryRepository.findByProductMappingIdAndWarehouseIdAndId(
						item.getProductMappingId(), item.getWarehouseId(), item.getInventoryId());

				if (invList == null || invList.isEmpty()) {
					throw new RuntimeException("Inventory not found for product mapping Id="
							+ item.getProductMappingId() + ", warehouseId=" + item.getWarehouseId() + ", inventory id= "
							+ item.getInventoryId());
				}

				// Reduce quantity
				for (Inventory inv : invList) {
					Double availableQty = inv.getQuantityAvailable() == null ? 0d : inv.getQuantityAvailable();

					if (availableQty < item.getQuantity()) {
						throw new IllegalStateException("Insufficient inventory | inventoryId=" + inv.getId()
								+ ", available=" + availableQty + ", required=" + item.getQuantity());
					}

					Double updatedQty = availableQty - item.getQuantity();
					inv.setQuantityAvailable(updatedQty);

					inventoryRepository.save(inv);
					logger.info("Inventory updated | inventoryId={}, oldQty={}, newQty={}", inv.getId(), availableQty,
							updatedQty);
				}
			}
		} catch (Exception e) {
			throw e;
		}

	}

	@Override
	@Transactional
	public void findByMappingAndWarehouseAndInventory(Long productMappingId, Long inventoryId, Long warehouseId,
			Double quantity) {

		logger.info("Product mapping id: {}, warehouseid: {}, inventoryid: {}", productMappingId, warehouseId,
				inventoryId);

		// Now returns List<Inventory>, not single Inventory
		List<Inventory> inventoryList = inventoryRepository.findByMappingAndWarehouseAndInventory(productMappingId,
				inventoryId, warehouseId);

		if (inventoryList == null || inventoryList.isEmpty()) {
			return; // No inventory → nothing to release
		}

		double qtyToRelease = quantity == null ? 0d : quantity;

		for (Inventory inv : inventoryList) {

			double reserved = inv.getQuantityReserved() == null ? 0d : inv.getQuantityReserved();

			if (reserved >= qtyToRelease) {
				inv.setQuantityReserved(reserved - qtyToRelease);
			} else {
				inv.setQuantityReserved(0d); // cannot go negative
			}

			inventoryRepository.save(inv);
		}
	}

	@Override
	@org.springframework.transaction.annotation.Transactional(rollbackFor = Exception.class)
	public InventoryWithReceiptDTO updateByProductMappingWithImages(InventoryDTO dto, String actor,
			boolean createReceipt) {

		if (dto.getProductMappingId() == null) {
			throw new RuntimeException("productMappingId is required");
		}

		Inventory inventory = inventoryRepository.findByProductMappingId(dto.getProductMappingId());

		if (inventory == null) {
			throw new RuntimeException("Inventory not found for productMappingId : " + dto.getProductMappingId());
		}

		validateMoneyAmounts(dto);
		validateEcommerceLinks(dto);
		if (dto.getQuantityAvailable() != null
				&& (dto.getQuantityAvailable() < 1 || dto.getQuantityAvailable() > MAX_INVENTORY_QTY
						|| dto.getQuantityAvailable() != Math.rint(dto.getQuantityAvailable()))) {
			throw new IllegalArgumentException("Available quantity must be a whole number within allowed range");
		}

		inventory.setMrp(dto.getMrp() != null ? dto.getMrp() : 0d);
		inventory.setMsp(dto.getMsp() != null ? dto.getMsp() : 0d);
		inventory.setSalePrice(dto.getSalePrice() != null ? dto.getSalePrice() : 0d);
		inventory.setQuantityAvailable(dto.getQuantityAvailable() != null ? dto.getQuantityAvailable() : 0d);
		inventory.setDiscountPercent(dto.getDiscountPercent() != null ? dto.getDiscountPercent() : 0d);

		inventory.setGstCgstPercent(dto.getGstCgstPercent() != null ? dto.getGstCgstPercent() : 0d);
		inventory.setGstIgstPercent(dto.getGstIgstPercent() != null ? dto.getGstIgstPercent() : 0d);
		inventory.setGstSgstPercent(dto.getGstSgstPercent() != null ? dto.getGstSgstPercent() : 0d);

//		
//		BigDecimal msp = inventory.getMsp() != null
//		        ? BigDecimal.valueOf(inventory.getMsp())
//		        : BigDecimal.ZERO;
//
//		BigDecimal discountPercent = inventory.getDiscountPercent() != null
//		        ? BigDecimal.valueOf(inventory.getDiscountPercent())
//		        : BigDecimal.ZERO;
//
//		// discountAmt = (msp * discountPercent) / 100
//		BigDecimal discountAmt = msp
//		        .multiply(discountPercent)
//		        .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
//
//		inventory.setDiscountAmount(discountAmt.doubleValue());
//
//		// Base amount
//		BigDecimal baseAmount = msp.subtract(discountAmt);
//
//		// GST %
//		BigDecimal cgstPercent = inventory.getGstCgstPercent() != null
//		        ? BigDecimal.valueOf(inventory.getGstCgstPercent())
//		        : BigDecimal.ZERO;
//
//		BigDecimal sgstPercent = inventory.getGstSgstPercent() != null
//		        ? BigDecimal.valueOf(inventory.getGstSgstPercent())
//		        : BigDecimal.ZERO;
//
//		BigDecimal igstPercent = inventory.getGstIgstPercent() != null
//		        ? BigDecimal.valueOf(inventory.getGstIgstPercent())
//		        : BigDecimal.ZERO;
//
//		// GST amounts (same formula)
//		BigDecimal cgstAmt = baseAmount
//		        .multiply(cgstPercent)
//		        .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
//
//		BigDecimal sgstAmt = baseAmount
//		        .multiply(sgstPercent)
//		        .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
//
//		BigDecimal igstAmt = baseAmount
//		        .multiply(igstPercent)
//		        .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);
//
//		// total GST
////		BigDecimal totalGstAmt = cgstAmt.add(sgstAmt).add(igstAmt);
//		BigDecimal totalGstAmt = cgstAmt.add(sgstAmt);
//
//		// Round GST values (2 decimal – same place as Math.ceil earlier)
//		cgstAmt = cgstAmt.setScale(2, RoundingMode.HALF_UP);
//		sgstAmt = sgstAmt.setScale(2, RoundingMode.HALF_UP);
//		igstAmt = igstAmt.setScale(2, RoundingMode.HALF_UP);
//		totalGstAmt = totalGstAmt.setScale(2, RoundingMode.HALF_UP);
//
//		inventory.setGstCgstAmount(cgstAmt.doubleValue());
//		inventory.setGstSgstAmount(sgstAmt.doubleValue());
//		inventory.setGstIgstAmount(igstAmt.doubleValue());
//		inventory.setGstTotalAmount(totalGstAmt.doubleValue());
//
//		// Sale price = base + GST
//		BigDecimal salePrice = baseAmount.add(totalGstAmt)
//		        .setScale(2, RoundingMode.HALF_UP);
//
//		inventory.setSalePrice(salePrice.doubleValue());

		inventory.setDiscountAmount(dto.getDiscountAmount() != null ? dto.getDiscountAmount() : 0d);
		inventory.setGstCgstAmount(dto.getGstCgstAmount() != null ? dto.getGstCgstAmount() : 0d);
		inventory.setGstSgstAmount(dto.getGstSgstAmount() != null ? dto.getGstSgstAmount() : 0d);
		inventory.setGstIgstAmount(dto.getGstIgstAmount() != null ? dto.getGstIgstAmount() : 0d);
		inventory.setGstTotalAmount(dto.getGstTotalAmount() != null ? dto.getGstTotalAmount() : 0d);

		validatePackageDetails(dto);
		inventory.setPackageLength(dto.getPackageLength());
		inventory.setPackageWidth(dto.getPackageWidth());
		inventory.setPackageHeight(dto.getPackageHeight());
		inventory.setPackageWeight(dto.getPackageWeight());
		inventory.setDimensionUnit(dto.getDimensionUnit());
		inventory.setWeightUnit(dto.getWeightUnit());

		applyEcommerceLinks(inventory, dto);

		MultipartFile[] images = { dto.getImage1(), dto.getImage2(), dto.getImage3(), dto.getImage4(),
				dto.getImage5() };

		Path dir = Paths.get(inventoryImageBaseDir, String.valueOf(inventory.getId()));

		try {
			Files.createDirectories(dir);
		} catch (IOException e) {
			throw new RuntimeException("Unable to create image directory", e);
		}

		for (int i = 0; i < images.length; i++) {

			MultipartFile file = images[i];
			if (file == null || file.isEmpty())
				continue;

			String originalName = file.getOriginalFilename();
			String ext = ".jpg";
			if (originalName != null && originalName.contains(".")) {
				ext = originalName.substring(originalName.lastIndexOf('.'));
			}

			String fileName = "image" + (i + 1) + ext;
			Path target = dir.resolve(fileName);

			try (InputStream in = file.getInputStream()) {
				Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
			} catch (IOException e) {
				throw new RuntimeException("Failed to save " + fileName, e);
			}

			String url = "/images/inventory/" + inventory.getId() + "/" + fileName;

			switch (i + 1) {
			case 1:
				inventory.setImageUrl1(url);
				break;
			case 2:
				inventory.setImageUrl2(url);
				break;
			case 3:
				inventory.setImageUrl3(url);
				break;
			case 4:
				inventory.setImageUrl4(url);
				break;
			case 5:
				inventory.setImageUrl5(url);
				break;
			}
		}

		inventory.setModifiedBy(actor);
		inventory.setModifiedDate(new Date());

		try {
			inventory = inventoryRepository.save(inventory);
		} catch (Exception e) {
			logger.error("Failed to save inventory for productMappingId={}", dto.getProductMappingId(), e);
			throw new RuntimeException("Failed to update inventory: " + e.getMessage(), e);
		}

		InventoryDTO savedDto = InventoryMapper.toDTO(inventory);

		if (!createReceipt) {
			return new InventoryWithReceiptDTO(savedDto, null, null);
		}

		Double receivedQty = dto.getQuantityAvailable() != null ? dto.getQuantityAvailable()
				: savedDto.getQuantityAvailable();
		ReceiptRequestDto receiptRequest = buildReceiptRequest(savedDto, dto, receivedQty);
		List<ReceiptResponseDto> receipts = receiptService.addReceipt(receiptRequest);
		Long receiptNo = extractReceiptNo(receipts);
		if (receiptNo == null) {
			throw new RuntimeException("Receipt number not returned after inventory update");
		}

		return new InventoryWithReceiptDTO(savedDto, receiptNo, receipts);
	}

	public boolean isProductMappingExist(Long pmsId) {
		return inventoryRepository.existsByProductMappingId(pmsId);
	}

	@Override
	public InventoryDTO getByProductMappingId(Long pmsId) {
		if (pmsId == null) {
			throw new IllegalArgumentException("productMappingId is required");
		}

		Inventory inventory = inventoryRepository.findByProductMappingId(pmsId);
		if (inventory == null) {
			return null;
		}

		InventoryDTO dto = InventoryMapper.toDTO(inventory);

		String supplierIdStr = dto.getSupplierId();
		Long supplierId = null;
		if (supplierIdStr != null && !supplierIdStr.isEmpty()) {
			try {
				supplierId = Long.parseLong(supplierIdStr);
			} catch (NumberFormatException e) {
				supplierId = null;
			}
		}

		Category category = (dto.getCategoryId() != null) ? catRepo.findById(dto.getCategoryId()).get() : null;
		Category subCategory = (dto.getSubCategoryId() != null) ? catRepo.findById(dto.getSubCategoryId()).get() : null;
		ProductMaster productMaster = (dto.getProductMasterId() != null) ? pmRepo.findById(dto.getProductMasterId()).orElse(null)
				: null;
		SrlmSHG srlmShg = (supplierId != null) ? shgRepo.findById(supplierId).orElse(null) : null;
		Unit unit = (dto.getUomId() != null) ? unitRepo.findById(dto.getUomId()).orElse(null) : null;
		Warehouse wareHouse = (dto.getWarehouseId() != null) ? wareRepo.findById(dto.getWarehouseId()).orElse(null) : null;

		dto.setCategoryName(category != null ? category.getCategoryName() : "NA");
		dto.setCategoryNameHindi(category != null ? category.getCategoryNameHindi() : null);
		dto.setSubCategoryName(subCategory != null ? subCategory.getCategoryName() : "NA");
		dto.setSubCategoryNameHindi(subCategory != null ? subCategory.getCategoryNameHindi() : null);
		dto.setProductName(productMaster != null ? productMaster.getProductName() : "NA");
		dto.setHindiName(productMaster != null ? productMaster.getProductNameHindi() : null);
		dto.setSupplierName(srlmShg != null ? srlmShg.getGroupName() : "NA");
		dto.setUnitName(unit != null ? unit.getName() : "NA");
		dto.setWareHouseName(wareHouse != null ? wareHouse.getName() : "NA");
		dto.setWareHouseNameHindi(wareHouse != null && wareHouse.getOffice() != null
				? wareHouse.getOffice().getOfficeNameHi()
				: null);

		Double discountedMSP = calculateDiscountedMSP(dto.getMsp(), dto.getDiscountPercent());
		dto.setDiscountedMSP(discountedMSP);

		return dto;
	}

	@Override
	public InventoryDTO updateQuantityAvailable(Long inventoryId, Double quantity, String actor) {

		if (quantity < 0) {
			throw new IllegalArgumentException("Quantity cannot be negative");
		}

		Inventory inventory = inventoryRepository.findById(inventoryId)
				.orElseThrow(() -> new RuntimeException("Inventory not found"));

		inventory.setQuantityAvailable(inventory.getQuantityAvailable() + quantity);
		inventory.setModifiedBy(actor);
		inventory.setModifiedDate(new Date());

		Inventory saved = inventoryRepository.save(inventory);

		return mapToDto(saved);
	}

	private InventoryDTO mapToDto(Inventory inventory) {
		InventoryDTO dto = new InventoryDTO();
		dto.setId(inventory.getId());
		dto.setQuantityAvailable(inventory.getQuantityAvailable());
		return dto;
	}

	public static Double calculateDiscountedMSP(Double mspDouble, Double discountPercentDouble) {
		if (mspDouble == null)
			return null;

		BigDecimal msp = BigDecimal.valueOf(mspDouble);
		BigDecimal discountPercent = discountPercentDouble != null ? BigDecimal.valueOf(discountPercentDouble)
				: BigDecimal.ZERO;

		if (discountPercent.compareTo(BigDecimal.ZERO) <= 0) {
			return msp.setScale(2, RoundingMode.HALF_UP).doubleValue();
		}

		BigDecimal discountAmount = msp.multiply(discountPercent).divide(BigDecimal.valueOf(100), 4,
				RoundingMode.HALF_UP);

		BigDecimal discountedMSP = msp.subtract(discountAmount).setScale(2, RoundingMode.HALF_UP);

		return discountedMSP.doubleValue();
	}

	@org.springframework.transaction.annotation.Transactional(readOnly = true)
	public List<InventoryDTO> getInventoryByShgCode(String supplierId, Long categoryId, Long subCategoryId, String search) {
		List<Inventory> list = inventoryRepository.filterInventoryForSHG(
	            supplierId, categoryId, subCategoryId, search);
		
		List<InventoryDTO> dtoList = new ArrayList<>();

		for (Inventory i : list) {

			InventoryDTO dto = new InventoryDTO();

			// Basic fields
			dto.setId(i.getId());
			dto.setWarehouseId(i.getWarehouseId());
			dto.setProductMasterId(i.getProductMasterId());
			dto.setProductMappingId(i.getProductMappingId());
			dto.setCategoryId(i.getCategoryId());
			dto.setSubCategoryId(i.getSubCategoryId());
			dto.setSupplierId(i.getSupplierId());
			dto.setSupplierEntityType(i.getSupplierEntityType());
			dto.setUomId(i.getUomId());
			dto.setBatchNo(i.getBatchNo());
			dto.setHsnCode(i.getHsnCode());
			
			
			Optional<ProductMaster> p = pmRepo.findById(i.getProductMasterId());
			if(p.isPresent()) {
				dto.setProductName(p.get().getProductName());
				dto.setHindiName(p.get().getProductNameHindi());
			}
			if (i.getCategoryId() != null) {
				categoryRepository.findById(i.getCategoryId()).ifPresent(cat -> {
					dto.setCategoryName(cat.getCategoryName());
					dto.setCategoryNameHindi(cat.getCategoryNameHindi());
				});
			}
			if (i.getSubCategoryId() != null) {
				categoryRepository.findById(i.getSubCategoryId()).ifPresent(sub -> {
					dto.setSubCategoryName(sub.getCategoryName());
					dto.setSubCategoryNameHindi(sub.getCategoryNameHindi());
				});
			}
			if (i.getWarehouseId() != null) {
				warehouseRepository.findById(i.getWarehouseId()).ifPresent(w -> {
					dto.setWareHouseName(w.getName());
					dto.setWareHouseNameHindi(w.getOffice() != null ? w.getOffice().getOfficeNameHi() : null);
				});
			}
			// Pricing
			dto.setMrp(i.getMrp());
			dto.setMsp(i.getMsp());
			dto.setSalePrice(i.getSalePrice());
			dto.setDiscountPercent(i.getDiscountPercent());
			dto.setDiscountAmount(i.getDiscountAmount());

			// GST
			dto.setGstCgstPercent(i.getGstCgstPercent());
			dto.setGstSgstPercent(i.getGstSgstPercent());
			dto.setGstIgstPercent(i.getGstIgstPercent());
			dto.setGstCgstAmount(i.getGstCgstAmount());
			dto.setGstSgstAmount(i.getGstSgstAmount());
			dto.setGstIgstAmount(i.getGstIgstAmount());
			dto.setGstTotalAmount(i.getGstTotalAmount());

			// Quantity
			dto.setQuantityAvailable(i.getQuantityAvailable());
			//dto.setQuantityReserved(i.getQuantityReserved());

			// Compute available manually (safe)
			//Double total = i.getQuantityTotal() == null ? 0d : i.getQuantityTotal();
			//Double reserved = i.getQuantityReserved() == null ? 0d : i.getQuantityReserved();
			//dto.setQuantityAvailable(total);

			dto.setMinQuantity(i.getMinQuantity());
			dto.setMaxQuantity(i.getMaxQuantity());

			// Images
			dto.setImageUrl1(i.getImageUrl1());
			dto.setImageUrl2(i.getImageUrl2());
			dto.setImageUrl3(i.getImageUrl3());
			dto.setImageUrl4(i.getImageUrl4());
			dto.setImageUrl5(i.getImageUrl5());

			// Financial Year (IMPORTANT – prevents lazy serialization issue)
			if (i.getFinancialYear() != null) {
				dto.setFinancialYearId(i.getFinancialYear().getId());
			}

			// Derived fields
			if (i.getMrp() != null && i.getGstTotalAmount() != null) {
				dto.setMrpWithGst(i.getMrp() + i.getGstTotalAmount());
			}

			dto.setHasDiscount(i.getDiscountPercent() != null);

			dtoList.add(dto);
		}
		return dtoList;

	}
//************************************************************************
	
	@Override
	public Page<Inventory> filter(String compQuery, Integer districtId, Integer blockId,
	        Long categoryId, Long subCategoryId, Pageable pageable) {

	    String whereClause = " WHERE 1=1 ";

	    if (districtId != null)
	        whereClause += "AND i.warehouse_id IN (SELECT id FROM tbl_warehouse WHERE district_demography_id = " + districtId + ") ";

	    if (blockId != null)
	        whereClause += "AND i.warehouse_id IN (SELECT id FROM tbl_warehouse WHERE block_demography_id = " + blockId + ") ";

	    if (categoryId != null)
	        whereClause += "AND i.category_id = " + categoryId + " ";

	    if (subCategoryId != null)
	        whereClause += "AND i.sub_category_id = " + subCategoryId + " ";

	    if (compQuery != null && !compQuery.isBlank())
	        whereClause += compQuery;

	    String sql      = "SELECT\r\n"
	    		+ "i.id,\r\n"
	    		+ "i.warehouse_id,\r\n"
	    		+ "i.product_master_id,\r\n"
	    		+ "i.category_id,\r\n"
	    		+ "i.sub_category_id,\r\n"
	    		+ "i.supplier_id,\r\n"
	    		+ "i.mrp,\r\n"
	    		+ "i.msp,\r\n"
	    		+ "i.sale_price,\r\n"
	    		+ "i.discount_percent,\r\n"
	    		+ "i.discount_amount,\r\n"
	    		+ "i.gst_cgst_percent,\r\n"
	    		+ "i.gst_sgst_percent,\r\n"
	    		+ "i.gst_igst_percent,\r\n"
	    		+ "i.gst_cgst_amount,\r\n"
	    		+ "i.gst_sgst_amount,\r\n"
	    		+ "i.gst_igst_amount,\r\n"
	    		+ "i.gst_total_amount,\r\n"
	    		+ "i.quantity_available,\r\n"
	    		+ "i.minimum_quantity,\r\n"
	    		+ "i.maximum_quantity,\r\n"
	    		+ "i.is_enabled,\r\n"
	    		+ "i.image_url_1 AS imageUrl1,\r\n"
	    		+ "i.image_url_2 AS imageUrl2,\r\n"
	    		+ "i.image_url_3 AS imageUrl3,\r\n"
	    		+ "i.flipkart_product_link,\r\n"
	    		+ "i.amazon_product_link,\r\n"
	    		+ "i.other_ecommerce_link\r\n"
	    		+ "FROM tbl_inventory i " + whereClause + " ORDER BY i.id DESC ";
	    String countSql = "SELECT COUNT(1) FROM tbl_inventory i " + whereClause;

	    String pagedSql = sql + " LIMIT " + pageable.getPageSize() + " OFFSET " + pageable.getOffset();

	    logger.info("Filter SQL: {}", pagedSql);

	    List<Inventory> results = new ArrayList<>();
	    int total = 0;

	    try {
	        results = jdbcTemplate.query(pagedSql, new BeanPropertyRowMapper<>(Inventory.class));
	    	
	    } catch (Exception e) {
	        logger.error("Error fetching inventory: " + pagedSql, e);
	    }

	    try {
	        total = jdbcTemplate.queryForObject(countSql, Integer.class);
	    } catch (Exception e) {
	        logger.error("Error fetching count: " + countSql, e);
	    }

	    return new PageImpl<>(results, pageable, total);
	}
//*************************************************************************


}
