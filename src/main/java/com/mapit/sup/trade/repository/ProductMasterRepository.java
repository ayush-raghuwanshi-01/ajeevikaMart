package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.dto.DistrictProductCountDto;
import com.mapit.sup.trade.entity.Category;
import com.mapit.sup.trade.entity.ProductMaster;

@Repository
public interface ProductMasterRepository extends JpaRepository<ProductMaster, Long> {

	@Query("SELECT COUNT (DISTINCT pm.productName) FROM ProductMaster pm")
	Long countUniqueProducts();
	

	List<ProductMaster> findByCategoryIdAndIsEnabledOrderByProductNameAsc(Long parentId, String status);

	List<ProductMaster> findByCategory(Category category);
	List<ProductMaster> findByCategoryAndIsSHG(Category category,String isSHG);
	
	@Query( "select o from ProductMaster o where category.id in :ids" )
	List<ProductMaster> findByCategoryIds(@Param("ids") List<Long> categoryIdList);
	Page<ProductMaster> findByProductNameContainingAndIsEnabled(Pageable pageable, String name, String status);
	@Query("from ProductMaster s where (s.productName like %:name% )")		 
	public Page<ProductMaster> findByProductName(Pageable pageable, @Param("name") String name);
	
	//************************rakesh******************************************
	
		List<ProductMaster> findByCategory_Id(Long categoryId);
		
//		@Query(value = "SELECT c.name AS category_name, COUNT(oi.order_id) AS total_orders, ROUND( (COUNT(oi.order_id) / (SELECT COUNT(*) FROM tbl_order_items)) * 100, 2) AS percentage	FROM tbl_order_items oi JOIN trade_product_master pm ON oi.product_id = pm.id JOIN trade_category c ON pm.category_id = c.id GROUP BY c.name ORDER BY total_orders DESC", nativeQuery = true)
//		List<Object[]> findTopCategoriesByTotalSalesNative();
		@Query(value = "SELECT c.name AS category_name, " +
		        "COUNT(oi.order_item_id) AS total_orders, " +
		        "ROUND((COUNT(oi.order_item_id) / " +
		        "(SELECT COUNT(*) FROM tbl_order_items)) * 100, 2) AS percentage " +
		        "FROM tbl_order_items oi " +
		        "JOIN trade_product_master pm ON oi.product_id = pm.id " +
		        "JOIN trade_category c ON pm.category_id = c.id " +
		        "WHERE oi.item_status_id in (2,6)" + //2 confirm , 6 delivered
		        "GROUP BY c.name " +
		        "ORDER BY total_orders DESC",
		        nativeQuery = true)
		List<Object[]> findTopCategoriesByTotalSalesNative();  // over all top category data (no user specific)
		

		
		
	/*	@Query(value = "SELECT " +
	            "    d.demography_name_eng AS district_name, " +
	            "    COUNT(tpsm.product_id) AS total_product_count " +
	            "FROM " +
	            "    tbl_shg_registration_details AS shg " +
	            "LEFT JOIN " +
	            "    demography d ON shg.district_id = d.demographyid AND d.demographytypeid = 3 " +
	            "LEFT JOIN " +
	            "    trade_product_shg_member_mapping tpsm ON shg.shg_group_code = tpsm.shg_group_code " +
	            "GROUP BY " +
	            "    d.demography_name_eng " +
	            "ORDER BY " +
	            "    total_product_count DESC", 
	    nativeQuery = true)
	List<DistrictProductCountDto> getProductCountByDistrict();
	*/	
		@Query(value = 
			    "SELECT " +
			    "    CASE " +
			    "        WHEN :blockId IS NULL THEN d.demography_name_eng " +
			    "        ELSE dm.demography_name_eng " +
			    "    END AS district_name, " +
			    "    CASE " +
			    "        WHEN :blockId IS NULL THEN d.demography_name_hi " +
			    "        ELSE dm.demography_name_hi " +
			    "    END AS district_name_hi, " +
			    "    COUNT(tpsm.product_master_id) AS total_product_count " +
			    "FROM tbl_shg_registration_details shg " +
			    "LEFT JOIN demography d ON shg.district_id = d.demographyid " +
			    "LEFT JOIN demography dm ON shg.block_id = dm.demographyid " +
			    "LEFT JOIN trade_product_supplier_mapping tpsm ON shg.shg_group_code = tpsm.supplier_id " +
			    "WHERE " +
			    "   (:districtId IS NOT NULL AND d.demographyid = :districtId OR :districtId IS NULL) AND " +
			    "   (:blockId IS NOT NULL AND dm.demographyid = :blockId OR :blockId IS NULL) " +
			    "GROUP BY district_name, district_name_hi " +
			    "ORDER BY total_product_count DESC",
			    nativeQuery = true
			)
			List<DistrictProductCountDto> getProductCountByDistrict(
			        @Param("districtId") Long districtId,
			        @Param("blockId") Long blockId
			);


		
//		@Query(value = "SELECT c.name AS category_name, COUNT(t_oi.order_id) AS total_orders, "
//	            + "ROUND( (COUNT(t_oi.order_id) /  (SELECT COUNT(oi.order_id)  FROM tbl_order_items oi JOIN tbl_orders o ON oi.order_id = o.order_id "
//	            + "  WHERE o.seller_id = :shgCode) ) * 100, 2) AS percentage "
//	            
//	            + "FROM tbl_order_items t_oi JOIN tbl_orders t_o ON t_oi.order_id = t_o.order_id JOIN trade_product_master pm ON t_oi.product_id = pm.id "
//	            + "JOIN trade_category c ON pm.category_id = c.id  WHERE t_o.seller_id = :shgCode " 
//	            + "GROUP BY c.name ORDER BY total_orders DESC", nativeQuery = true)
//		List<Object[]>  findShgTopCategoriesByTotalSalesNative(@Param("shgCode") Long sHGCODE);
//
		@Query(value =
		        "SELECT c.name AS category_name, " +
		        "c.name_hindi AS category_name_hindi, " +
		        "COUNT(t_oi.order_item_id) AS total_orders, " +

		        "ROUND( (COUNT(t_oi.order_item_id) / " +
		        "(SELECT COUNT(*) FROM tbl_order_items WHERE seller_id = :shgCode) " +
		        ") * 100, 2) AS percentage " +

		        "FROM tbl_order_items t_oi " +
		        "JOIN trade_product_master pm ON t_oi.product_id = pm.id and t_oi.item_status_id in (2,6)" +
		        "JOIN trade_category c ON pm.category_id = c.id " +

		        "WHERE t_oi.seller_id = :shgCode " +

		        "GROUP BY c.name, c.name_hindi " +
		        "ORDER BY total_orders DESC",
		        nativeQuery = true)
		List<Object[]> findShgTopCategoriesByTotalSalesNative(@Param("shgCode") Long sHGCODE);
		
		@Query(value = "SELECT d.demography_name_eng AS district_name, " +
	            "    d.demography_name_hi AS district_name_hi, " +
	            "    COUNT(tpsm.product_master_id) AS total_product_count " +
	            "FROM tbl_shg_registration_details AS shg " +
	            "LEFT JOIN  demography d ON shg.district_id = d.demographyid AND d.demographytypeid = 3 " +
	            "LEFT JOIN  trade_product_supplier_mapping tpsm ON shg.shg_group_code = tpsm.supplier_id " +
	            "WHERE   tpsm.supplier_id = :shgCode " + 
	            "GROUP BY  d.demography_name_eng, d.demography_name_hi " +
	            "ORDER BY  total_product_count DESC", nativeQuery = true)
	     List<DistrictProductCountDto> getShgProductCountByDistrict(@Param("shgCode") Long sHGCODE);
		
	
	//*******************************************
	@Query("select o from ProductMaster o where o.category.id = :categoryId")
	List<ProductMaster> findByCategoryId(@Param("categoryId") Long categoryId);
   //**********************************************

	@Query(value = "SELECT COUNT(*) FROM trade_product_supplier_mapping psm "
			+ "INNER JOIN trade_product_master pm ON pm.id = psm.product_master_id "
			+ "WHERE pm.category_id IN (:categoryIds)", nativeQuery = true)
	long countMappedProductsByCategoryIds(@Param("categoryIds") List<Long> categoryIds);

//	ProductMaster findById(Long productMasterId);


}
