package com.mapit.sup.trade.controller;

import java.io.IOException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.trade.dto.ApiPage;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.InventoryDTO;
import com.mapit.sup.trade.dto.InventoryHistoryDTO;
import com.mapit.sup.trade.dto.InventoryListRowDTO;
import com.mapit.sup.trade.dto.InventoryWithReceiptDTO;
import com.mapit.sup.trade.dto.PageData;
import com.mapit.sup.trade.dto.WarehouseDTO;
import com.mapit.sup.trade.repository.WarehouseRepository;
import com.mapit.sup.trade.service.InventoryService;
import com.mapit.sup.trade.service.WarehouseService;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;

@Validated
@RestController
@RequestMapping("/api")
public class InventoryController {

	private static final Logger logger = LoggerFactory.getLogger(InventoryController.class);

	@Autowired
	private WarehouseService warehouseService;

	@Autowired
	private InventoryService inventoryService;
	
	@Autowired
	private CommonService commonService;
	
	@Autowired
    private WarehouseRepository warehouseRepository;

// Warehouses
	@PostMapping("/warehouses")
	public ResponseEntity<ApiResponse<WarehouseDTO>> createWarehouse(@RequestBody WarehouseDTO dto) {
		logger.info("Create warehouse request received");
		WarehouseDTO created = warehouseService.create(dto);
		return ResponseEntity.ok(ApiResponse.ok("Warehouse created successfully", created));
	}

	@GetMapping("/warehouses/{id}")
	public ResponseEntity<ApiResponse<WarehouseDTO>> getWarehouse(@PathVariable Long id) {
		logger.info("Fetch warehouse with id={}", id);
		WarehouseDTO warehouse = warehouseService.get(id);
		return ResponseEntity.ok(ApiResponse.ok("Warehouse fetched successfully", warehouse));
	}

/*	@GetMapping("/warehouses")
	public ApiPage<WarehouseDTO> listWarehouses(@RequestParam(required = false) Integer districtId,
			@RequestParam(required = false) Integer blockId, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		logger.info("List warehouses districtId={}, blockId={}, page={}, size={}", districtId, blockId, page, size);

		return warehouseService.list(districtId, blockId, page, size);
	}
*/
	
	@GetMapping("/warehouses")
	public ResponseEntity<ApiResponse<PageData<WarehouseDTO>>> listWarehouses(
	        @RequestParam(required = false) Integer districtId,
	        @RequestParam(required = false) Integer blockId,
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size,
	        HttpServletRequest request) {

	    logger.info("List warehouses districtId={}, blockId={}, page={}, size={}", districtId, blockId, page, size);

	    Long warehouseId = null;

	    User user = SUPUtil.getUserDetail();
	    if (user != null) {
	        try {
	            ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
	            if (userProfileBean != null
	                    && userProfileBean.getUser() != null
	                    && userProfileBean.getUser().getRole() != null) {
	                String role = userProfileBean.getUser().getRole().getRoleCode();
	                logger.info("Logged in user role: {}", role);
	                if (role.contains(Constants.ROLE_WAREHOUSE)) {
	                    warehouseId = warehouseRepository.findWarehouseIdbyOfficeId(
	                        userProfileBean.getOffice().getOfficeId()
	                    );
	                    logger.info("Resolved warehouseId for warehouse user: {}", warehouseId);
	                }
	            }
	        } catch (Exception e) {
	            logger.warn("Could not resolve user profile, proceeding without warehouse filter: {}", e.getMessage());
	        }
	    }

	    ApiPage<WarehouseDTO> pageResult = warehouseService.list(districtId, blockId, page, size, warehouseId);
	    String msg = pageResult != null && pageResult.message != null
	    		? pageResult.message
	    		: "Warehouses fetched successfully";
	    return ResponseEntity.ok(ApiResponse.ok(msg, PageData.from(pageResult)));
	}
	
	
// Inventory
	@PostMapping("/inventory")
	public ResponseEntity<ApiResponse<InventoryDTO>> upsertInventory(@RequestBody InventoryDTO dto,
			@RequestHeader(value = "X-Actor", required = false) String actor) {
		String resolvedActor = (actor != null && !actor.trim().isEmpty()) ? actor : "api";
		logger.info("Upsert inventory request by actor={}", resolvedActor);
		InventoryDTO saved = inventoryService.upsert(dto, resolvedActor);
		return ResponseEntity.ok(ApiResponse.ok("Inventory saved successfully", saved));
	}

	/** Create inventory + receipt atomically (same DB transaction). */
	@PostMapping("/inventory/with-receipt")
	public ResponseEntity<ApiResponse<InventoryWithReceiptDTO>> createInventoryWithReceipt(
			@RequestBody InventoryDTO dto, @RequestHeader(value = "X-Actor", required = false) String actor) {
		String resolvedActor = (actor != null && !actor.trim().isEmpty()) ? actor : "api";
		logger.info("Create inventory with receipt by actor={}", resolvedActor);
		InventoryWithReceiptDTO saved = inventoryService.createWithReceipt(dto, resolvedActor);
		return ResponseEntity.ok(ApiResponse.ok("Inventory and receipt saved successfully", saved));
	}

/*GetMapping("/inventory")
	public ApiPage<InventoryListRowDTO> listInventory(@RequestParam(required = false) Integer districtId,
			@RequestParam(required = false) Integer blockId, @RequestParam(required = false) Long categoryId,
			@RequestParam(required = false) Long subCategoryId, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {
		logger.info("List inventory districtId={}, blockId={}, categoryId={}, subCategoryId={}, page={}, size={}",
				districtId, blockId, categoryId, subCategoryId, page, size);

		return inventoryService.list(districtId, blockId, categoryId, subCategoryId, page, size);
	}*/
//******************warehouse user based inventory view**************************
	
	@GetMapping("/inventory")
	public Object listInventory(
	        @RequestParam(required = false) Integer districtId,
	        @RequestParam(required = false) Integer blockId,
	        @RequestParam(required = false) Long categoryId,
	        @RequestParam(required = false) Long subCategoryId,
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size,
	        @RequestParam(defaultValue = "false") boolean forStorefront,
	        HttpServletRequest request) {

	    logger.info("List inventory districtId={}, blockId={}, categoryId={}, subCategoryId={}, page={}, size={}, forStorefront={}",
	            districtId, blockId, categoryId, subCategoryId, page, size, forStorefront);

	    String compQuery = null;

	    User user = SUPUtil.getUserDetail();
	    if (user != null) {
	        try {
	            ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
	            if (userProfileBean != null
	                    && userProfileBean.getUser() != null
	                    && userProfileBean.getUser().getRole() != null) {

	                String role = userProfileBean.getUser().getRole().getRoleCode();
	                logger.info("Logged in user role: {}", role);

	                if (role.contains(Constants.ROLE_WAREHOUSE)) {
	                    Long warehouseId = warehouseRepository.findWarehouseIdbyOfficeId(
	                        userProfileBean.getOffice().getOfficeId()
	                    );
	                    logger.info("Warehouse id is: {}", warehouseId);
	                    compQuery = "AND i.warehouse_id = " + warehouseId;
	                }
	            }
	        } catch (Exception e) {
	            logger.warn("Could not resolve user profile, proceeding as guest: {}", e.getMessage());
	        }
	    } else {
	        logger.info("No authenticated user — returning inventory list");
	    }

	    // Homepage / Explore More: only sellable priced in-stock items
	    if (forStorefront) {
	        String storefrontFilter =
	                " AND i.is_enabled = 1"
	                + " AND i.sale_price IS NOT NULL AND i.sale_price > 0"
	                + " AND COALESCE(i.quantity_available, 0) > 0 ";
	        compQuery = (compQuery == null ? "" : compQuery) + storefrontFilter;
	    }

	    ApiPage<InventoryListRowDTO> pageResult =
	    		inventoryService.list(compQuery, districtId, blockId, categoryId, subCategoryId, page, size);

	    String msg = pageResult != null && pageResult.message != null
	    		? pageResult.message
	    		: "Data fetched successfully";
	    // Storefront and admin both use ApiResponse + PageData.
	    // forStorefront filter above must remain unchanged.
	    return ResponseEntity.ok(ApiResponse.ok(msg, PageData.from(pageResult)));
	}
//*******************************************************************************
	@GetMapping("/inventory/{id:\\d+}")
	public ResponseEntity<ApiResponse<InventoryDTO>> getInventory(@PathVariable Long id) {
		logger.info("Fetch inventory with id={}", id);
		InventoryDTO dto = inventoryService.get(id);
		return ResponseEntity.ok(ApiResponse.ok("Inventory fetched successfully", dto));
	}

	@GetMapping("/inventory/{id:\\d+}/history")
	public ResponseEntity<ApiResponse<List<InventoryHistoryDTO>>> history(@PathVariable Long id) {
		logger.info("Fetch inventory history for id={}", id);
		List<InventoryHistoryDTO> rows = inventoryService.history(id);
		return ResponseEntity.ok(ApiResponse.ok("Inventory history fetched successfully",
				rows != null ? rows : List.of()));
	}

// ------------- NEW: IMAGE UPLOAD ENDPOINT -------------
//	@PostMapping("/inventory/{id}/images")
//	public InventoryDTO uploadInventoryImages(@PathVariable Long id, @RequestParam("files") List<MultipartFile> files,
//			@RequestHeader(value = "X-Actor", required = false) String actor) {
//		if (actor == null)
//			actor = "api";
//		return inventoryService.saveImages(id, files, actor);
//	}
	@PostMapping("/inventory/{id:\\d+}/images")
	public ResponseEntity<ApiResponse<InventoryDTO>> uploadInventoryImages(@PathVariable Long id,
			@RequestParam("files") List<MultipartFile> files,
			@RequestParam("indexes") List<Integer> indexes,
			@RequestHeader(value = "X-Actor", required = false) String actor) throws IOException {
		String resolvedActor = (actor != null && !actor.trim().isEmpty()) ? actor : "api";
		if (files == null || files.isEmpty()) {
			throw new IllegalArgumentException("Image files cannot be empty");
		}

		if (indexes == null || indexes.isEmpty()) {
			throw new IllegalArgumentException("Indexes cannot be empty");
		}

		if (files.size() != indexes.size()) {
			throw new IllegalArgumentException("Files and indexes size must match");
		}

		logger.info("Upload {} images for inventoryId={} by actor={}", files.size(), id, resolvedActor);

		InventoryDTO updated = inventoryService.saveImages(id, files, indexes, resolvedActor);
		return ResponseEntity.ok(ApiResponse.ok("Images uploaded successfully", updated));
	}

	@PutMapping("/{id}/quantity")
	public ResponseEntity<ApiResponse<InventoryDTO>> updateQuantity(@PathVariable Long id,
			@RequestParam Double quantity, @RequestHeader("X-Actor") String actor) {
		if (quantity == null) {
			throw new IllegalArgumentException("Quantity cannot be null");
		}
		logger.info("Update inventory quantity inventoryId={}, quantity={}, actor={}", id, quantity, actor);
		InventoryDTO updated = inventoryService.updateQuantityAvailable(id, quantity, actor);
		return ResponseEntity.ok(ApiResponse.ok("Quantity updated successfully", updated));
	}

//	@PutMapping("/{id}/quantity-available")
//    public ResponseEntity<InventoryDTO> updateQuantityAvailable(
//            @PathVariable("id") Long inventoryId,
//            @RequestParam("quantity") Double quantityAvailable,
//            @RequestHeader("X-Actor") String actor
//    ) {
//        InventoryDTO dto =
//                inventoryService.updateQuantityAvailable(inventoryId, quantityAvailable, actor);
//        return ResponseEntity.ok(dto);
//    }

	@PostMapping(value = "/inventory/update-by-mapping/{pmsId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<ApiResponse<InventoryWithReceiptDTO>> updateByMapping(
			@PathVariable("pmsId") Long productMappingId, @ModelAttribute InventoryDTO dto,
			@RequestParam(value = "createReceipt", defaultValue = "false") boolean createReceipt) {

		logger.info("Update inventory by PMS ID={}, createReceipt={}", productMappingId, createReceipt);
		if (dto == null) {
			throw new IllegalArgumentException("Inventory data cannot be null");
		}
		dto.setProductMappingId(productMappingId);
		logger.info("Update inventory by productMappingId={}, mrp={}", productMappingId, dto.getMrp());

		InventoryWithReceiptDTO updated = inventoryService.updateByProductMappingWithImages(dto, "SYSTEM",
				createReceipt);

		String msg = createReceipt ? "Inventory and receipt updated successfully" : "Inventory updated successfully";
		return ResponseEntity.ok(ApiResponse.ok(msg, updated));
	}

	@GetMapping("/inventory/pmsId/{pmsId}")
	public ResponseEntity<ApiResponse<Boolean>> isPmsIdExist(@PathVariable Long pmsId) {
		boolean exists = inventoryService.isProductMappingExist(pmsId);
		return ResponseEntity.ok(ApiResponse.ok("PMS check completed", exists));
	}

	@GetMapping("/inventory/by-pms-id/{pmsId}")
	public ResponseEntity<ApiResponse<InventoryDTO>> getByProductMappingId(@PathVariable Long pmsId) {
		logger.info("Fetch inventory by PMS ID={}", pmsId);
		InventoryDTO dto = inventoryService.getByProductMappingId(pmsId);
		if (dto == null) {
			logger.warn("Inventory not found for PMS ID={}", pmsId);
			return ResponseEntity.status(404).body(ApiResponse.fail("Inventory not found"));
		}
		return ResponseEntity.ok(ApiResponse.ok("Inventory fetched successfully", dto));
	}
	
	
	@GetMapping("/inventory/supplierId/{supplierId}")
	public ResponseEntity<ApiResponse<List<InventoryDTO>>> getInventoryByShgCode(
			@PathVariable("supplierId") String supplierId,
			@RequestParam(value = "categoryId", required = false) Long categoryId,
			@RequestParam(value = "subCategoryId", required = false) Long subCategoryId,
			@RequestParam(value = "search", required = false) String search){
		System.out.println("I am inside getInventoryByShgCode controller");
		List<InventoryDTO> rows =
				inventoryService.getInventoryByShgCode(supplierId, categoryId, subCategoryId, search);
		return ResponseEntity.ok(ApiResponse.ok("Inventory fetched successfully",
				rows != null ? rows : List.of()));
	}

}
