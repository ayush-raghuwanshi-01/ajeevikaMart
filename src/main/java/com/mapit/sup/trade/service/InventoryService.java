package com.mapit.sup.trade.service;

import java.io.IOException;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.trade.dto.ApiPage;
import com.mapit.sup.trade.dto.InventoryDTO;
import com.mapit.sup.trade.dto.InventoryHistoryDTO;
import com.mapit.sup.trade.dto.InventoryListRowDTO;
import com.mapit.sup.trade.dto.InventoryWithReceiptDTO;
import com.mapit.sup.trade.entity.Inventory;
import com.mapit.sup.trade.entity.OrderItem;

public interface InventoryService {

	InventoryDTO upsert(InventoryDTO dto, String actor);

	/** Create inventory + receipt in one DB transaction (both succeed or both roll back). */
	InventoryWithReceiptDTO createWithReceipt(InventoryDTO dto, String actor);

	ApiPage<InventoryListRowDTO> list( String compQuery, Integer districtId, Integer blockId, Long categoryId, Long subCategoryId,
			int page, int size);

	InventoryDTO get(Long id);

	List<InventoryHistoryDTO> history(Long inventoryId);

	//InventoryDTO saveImages(Long inventoryId, List<MultipartFile> files, String actor);
	public InventoryDTO saveImages(
		    Long inventoryId,
		    List<MultipartFile> files,
		    List<Integer> indexes,
		    String actor
		) throws IOException;
//	/**
//	 * Reserves inventory for a list of items. Should throw exception if any item
//	 * has insufficient stock.
//	 * @return 
//	 */
////	Long reserveInventory(List<InventoryReservationRequest> reservations);
//
//	/**
//	 * Releases previously reserved inventory back.
//	 */
	//void releaseReservedInventory(Long productVariantId, Long warehouseId, Double quantity);

//	void reduceInventoryAfterOrder(List<InventoryReservationRequest> items);
	
	//***************************
	
    void findByMappingAndWarehouseAndInventory(Long productMappingId,Long inventoryId, Long warehouseId, Double quantity);
    
//    public void releaseReservedInventory(Long productMappingId, Long warehouseId, Long InventoryId, Double quantity);
	
	//*****************************
    /**
     * Update inventory by PMS; when {@code createReceipt} is true, also create receipt
     * in the same DB transaction.
     */
    InventoryWithReceiptDTO updateByProductMappingWithImages(
            InventoryDTO dto,
            String actor,
            boolean createReceipt);

    boolean isProductMappingExist(Long pmsId);
    InventoryDTO getByProductMappingId(Long pmsId);
    
//    InventoryDTO updateQuantityAvailable(Long inventoryId, Double quantityAvailable, String actor);
    InventoryDTO updateQuantityAvailable(Long inventoryId, Double quantity, String actor);

	void reduceInventoryAfterOrder2(List<OrderItem> orderItems);

	List<InventoryDTO> getInventoryByShgCode(String supplierId, Long categoryId, Long subCategoryId, String search);

	Page<Inventory> filter(String compQuery, Integer districtId,Integer blockId, Long categoryId, Long subCategoryId,Pageable pageable);
}