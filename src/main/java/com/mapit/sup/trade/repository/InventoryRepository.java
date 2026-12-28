package com.mapit.sup.trade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.trade.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long>, JpaSpecificationExecutor<Inventory> {

	@Query("SELECT i FROM Inventory i " + "WHERE (:districtId IS NULL OR i.warehouseId IN "
			+ "       (SELECT w.id FROM com.mapit.sup.trade.entity.Warehouse w WHERE w.districtDemographyId = :districtId)) "
			+ "AND   (:blockId IS NULL OR i.warehouseId IN "
			+ "       (SELECT w.id FROM com.mapit.sup.trade.entity.Warehouse w WHERE w.blockDemographyId = :blockId)) "
			+ "AND   (:categoryId IS NULL OR i.categoryId = :categoryId) "
			+ "AND   (:subCategoryId IS NULL OR i.subCategoryId = :subCategoryId)")
	Page<Inventory> filter(@Param("districtId") Integer districtId, @Param("blockId") Integer blockId,
			@Param("categoryId") Long categoryId, @Param("subCategoryId") Long subCategoryId, Pageable pageable);

	Optional<Inventory> findById(Long id);

	Inventory findByProductMasterId(Long id);

	// DELETE THIS OR FIX IT WITH PARAM
	@Query("SELECT i FROM Inventory i WHERE i.productMappingId = :mappingId AND i.warehouseId = :warehouseId")
	List<Inventory> findByMappingAndWarehouse(@Param("mappingId") Long mappingId,
			@Param("warehouseId") Long warehouseId);

	// BEST METHOD — let Spring create query itself
	List<Inventory> findByProductMappingIdAndWarehouseId(Long productMappingId, Long warehouseId);

	// *****************************************************
	//@Query("SELECT i.quantityTotal FROM Inventory i WHERE i.id = :id")
	@Query("SELECT i.quantityAvailable FROM Inventory i WHERE i.id = :id")
	Long findTotalQuantityById(@Param("id") Long Id);

	@Query("SELECT i FROM Inventory i WHERE i.productMappingId = :mappingId AND i.warehouseId = :warehouseId AND i.id = :inventoryId")
	List<Inventory> findByMappingAndWarehouseAndInventory(@Param("mappingId") Long mappingId,
			@Param("warehouseId") Long warehouseId, @Param("inventoryId") Long inventoryId);

	// *****************************************************

	Inventory findByProductMappingId(Long productMappingId);

	boolean existsByProductMappingId(Long productMappingId);

//	 @Modifying
//	 @Query("UPDATE Inventory i SET i.quantityTotal = :total, i.quantityReserved = :reserved WHERE i.id = :id")
//	 int updateQuantities(
//	         @Param("id") Long id,
//	         @Param("total") Double total,
//	         @Param("reserved") Double reserved
//	 );

	/**
	 * Do not use this method, rather use increaseInventoryQuantity or decreaseInventoryQuantity
	 * @param id
	 * @param quantity
	 * @return
	 */
	@Deprecated
	@Modifying
	@Query("UPDATE Inventory i SET i.quantityAvailable = :quantity WHERE i.id = :id")
	int updateQuantityAvailableById(@Param("id") Long id, @Param("quantity") Double quantity);

	@Modifying
	@Transactional
	@Query("UPDATE Inventory i SET i.quantityAvailable = i.quantityAvailable + :quantity WHERE i.id = :inventoryId")
	int increaseInventoryQuantity(@Param("inventoryId") Long inventoryId, @Param("quantity") Double quantity);

	@Modifying
	@Transactional
	@Query("UPDATE Inventory i SET i.quantityAvailable = i.quantityAvailable - :quantity WHERE i.id = :inventoryId")
	int decreaseInventoryQuantity(@Param("inventoryId") Long inventoryId, @Param("quantity") Double quantity);

//	 List<Inventory> findByProductMasterIdAndWarehouseIdAndId(Long productId, Long warehouseId, Long inventoryId);

	List<Inventory> findByProductMappingIdAndWarehouseIdAndId(Long productMappingId, Long warehouseId,
			Long inventoryId);
	
	//**************select min and max qty***********************
	@Query("SELECT i.minQuantity FROM Inventory i WHERE i.id = :id") 
	Long findminQuantityById(@Param("id") Long Id);
	
	@Query("SELECT i.maxQuantity FROM Inventory i WHERE i.id = :id")  
	Long findmaxQuantityById(@Param("id") Long Id);
	//*********************************************************************
	
	
	@Query(value =
		       "SELECT i.* FROM tbl_inventory i " +
		       "LEFT JOIN trade_category c ON i.category_id = c.id " +
		       "LEFT JOIN trade_category s ON i.sub_category_id = s.id " +
		       "LEFT JOIN tbl_warehouse w ON i.warehouse_id = w.id " + 
		       "LEFT JOIN trade_product_master pm ON i.product_master_id = pm.id " + 
		       "WHERE i.supplier_id = :supplierId " +
		       "AND (:categoryId IS NULL OR i.category_id = :categoryId) " +
		       "AND (:subCategoryId IS NULL OR i.sub_category_id = :subCategoryId) " +
		       "AND (:search IS NULL OR " +
		       "LOWER(w.name) LIKE LOWER(CONCAT('%', :search, '%')) " +
		       "OR LOWER(c.name) LIKE LOWER(CONCAT('%', :search, '%')) " +
		       "OR LOWER(pm.product_name) LIKE LOWER(CONCAT('%', :search, '%')) " +
		       "OR LOWER(s.name) LIKE LOWER(CONCAT('%', :search, '%')))",
		       nativeQuery = true)
	List<Inventory> filterInventoryForSHG( 
			 @Param("supplierId")String supplierId,
			 @Param("categoryId")Long categoryId, 
			 @Param("subCategoryId")Long subCategoryId,
			 @Param("search")String search);

	
	@Query("""
		       SELECT i
		       FROM Inventory i
		       LEFT JOIN FETCH i.financialYear
		       WHERE i.id = :id
		       """)
		Optional<Inventory> findByIdWithFinancialYear(@Param("id") Long id);
}
