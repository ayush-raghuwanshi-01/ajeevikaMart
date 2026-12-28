package com.mapit.sup.trade.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.Order;


@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
	List<Order> findByUserId(Long userId);

	List<Order> findByUserIdOrderByOrderDateDesc(Long userId);
	
	Order findByOrderId(Long orderId);
	
	@Query("SELECT o FROM Order o JOIN FETCH o.items WHERE o.orderId = :orderId")
	Order findByOrderIdWithItems(@Param("orderId") Long orderId);
	
	Order findByOrderIdAndPaymentTransactionIdAndPaymentStatus(
	        Long orderId,
	        Long paymentTransactionId,
	        String paymentStatus
	);

	
	 // Fetch orders with items and their statuses
    @Query("SELECT DISTINCT o FROM Order o " +
           "LEFT JOIN FETCH o.items i " +
           "LEFT JOIN FETCH i.itemStatus " +
           "WHERE o.userId = :userId")
    List<Order> findOrdersWithItemStatus(@Param("userId") Long userId);
    
    @Modifying
    @Query("UPDATE Order o "+
        " SET o.paymentStatus = :status, " +
         "    o.paymentTransactionId = :txnId, " +
          "   o.updatedAt = CURRENT_TIMESTAMP " +
      " WHERE o.orderId = :orderId ")
    void updatePaymentStatus(
        @Param("orderId") Long orderId,
        @Param("status") String status,
        @Param("txnId") Long txnId
    );
    
    //==============admin dashboard wise ======================================================
  	Long countByOrderStatus_StatusId(Long statusId);
  	
  	
  /*	@Query("SELECT SUM(o.totalAmount) FROM Order o WHERE o.orderStatus.statusId = :statusId")
      BigDecimal sumTotalSaleAmountByStatusId(@Param("statusId") Long statusId);*/

  	@Query("SELECT o FROM Order o WHERE o.orderStatus.statusId = :statusId") 
  	List<Order> findByStatusId(@Param("statusId") Long statusId);
  	
  	
  /*	@Query(value = " SELECT action_name, total_count FROM ( SELECT 'Add to Cart' AS action_name, (SELECT COUNT(*) FROM tbl_cart) AS total_count UNION ALL SELECT 'Order Placed', (SELECT COUNT(*) FROM tbl_orders WHERE order_status_id = 2) UNION ALL SELECT 'Cancel Order', (SELECT COUNT(*) FROM tbl_orders WHERE order_status_id = 6) UNION ALL SELECT 'Return Order', (SELECT COUNT(*) FROM tbl_orders WHERE order_status_id = 7)  UNION ALL  SELECT 'Abandoned Order', (SELECT COUNT(*) FROM tbl_orders WHERE order_status_id = 1) ) AS result", nativeQuery = true)
  	    List<Object[]> getConversionStats(); */
  	
  	   
  	 // 1. Total Orders (Status 2) - WITHOUT S_No
  	    @Query(value = "SELECT o.order_number, o.total_amount AS amount, NULL AS reason " +
  	                   "FROM tbl_orders o " +
  	                   "WHERE o.order_status_id = 2 " +
  	                   "ORDER BY o.created_at DESC", 
  	           nativeQuery = true)
  	    List<Object[]> findTotalOrderDetailsWithoutSNo();
  	    
  	    // 2. Cancelled Orders (Status 6) - WITHOUT S_No
  	    @Query(value = "SELECT o.order_number, o.total_amount AS amount, o.cancelled_reason AS reason " +
  	                   "FROM tbl_orders o " +
  	                   "WHERE o.order_status_id = 6 " +
  	                   "ORDER BY o.updated_at DESC", 
  	           nativeQuery = true)
  	    List<Object[]> findCancelledOrderDetailsWithoutSNo();

  	    // 3. Returned Orders (Status 7) - WITHOUT S_No
  	    @Query(value = "SELECT t1.order_number, t1.total_amount AS amount, t1.cancelled_reason AS reason " +
  	                   "FROM tbl_orders t1 " +
  	                   "WHERE t1.order_status_id = 7 " +
  	                   "ORDER BY t1.updated_at DESC", 
  	           nativeQuery = true)
  	    List<Object[]> findReturnedOrderDetailsWithoutSNo();
  	


  	    
   //======================== shg dashboard=============================
  	    
  	    @Query(value = "SELECT SUM(oi.total_price) FROM tbl_order_items oi", nativeQuery = true)
  	    BigDecimal getTotalSale();
  	    // Note: SUM ?? ????? BigDecimal ?? ??? ??? ???? ???? ???? ???

  	    // 2. Active SHGs (?????? SHGs)
  	    @Query(value = "SELECT COUNT(shg.id) FROM srlm_shg_master shg WHERE shg.shg_active = 'Y'", nativeQuery = true)
  	    Long getActiveShgCount();

  	    // 3. Total Products (??? ??????)
  	    @Query(value = "SELECT COUNT(pm.id) FROM trade_product_master pm", nativeQuery = true)
  	    Long getTotalProductCount();

  	    // 4. Category Distribution (?????? ?????)
  	    // ?? ???????? ?????? ??? ???????? ?? ?????? ???? ????? (Category Name, Count)
  	    @Query(value = "SELECT " +
  	            "c.name, " +
  	            "COUNT(pm.id) " +
  	            "FROM trade_product_master pm " +
  	            "JOIN trade_category c ON pm.category_id = c.id " +
  	            "GROUP BY c.name " +
  	            "ORDER BY COUNT(pm.id) DESC", nativeQuery = true)
  	    List<Object[]> getCategoryDistribution();
//  	    

  	    Long countByOrderStatusAndSellerId(int orderStatus, Long sellerId);
  	    
  	    /**
  	     * 1. Total Sale 
  	     */
  		@Query(value = "SELECT SUM(oi.total_price) FROM tbl_order_items oi JOIN tbl_orders o ON oi.order_id = o.order_id WHERE o.seller_id = :shgId", nativeQuery = true)
  	    BigDecimal getTotalSaleByShg(@Param("shgId") Long shgId);
  	   
  	    /**
  	     * 2. Total Products 
  	     */
  	    @Query(value = "SELECT COUNT(pm.id) " +
  	                   "FROM trade_product_master pm " +
  	                   "WHERE pm.shg_id = :shgId", // <-- SHG ID ?????? ???????
  	                   nativeQuery = true)
  	    Long getTotalProductCountByShg(@Param("shgId") Long shgId);

  	    // ----------------------------shg sale total-------------------------------------------------

//  	    @Query("SELECT SUM(o.totalAmount) FROM Order o WHERE o.orderStatus.statusId = :statusId  AND o.sellerId = :sellerId") // ?? JPQL ???????? ?? ??? ??
//  	     BigDecimal sumSHGTotalSaleAmountByStatusId(  @Param("statusId") Long statusId, @Param("sellerId") Long sellerId);

  	  @Query(value = 
  		   " SELECT COALESCE(SUM(total_price),0) "+
  		   " FROM tbl_order_items "+
  		   " WHERE seller_id = :sellerId "+
  		   " AND item_status_id IN (2,6) ",//2 confirm , 6 delivered
  		 nativeQuery = true)
  		BigDecimal getTotalSaleAmount(@Param("sellerId") String sellerId);
  	    
  	    
//  	    @Query(value = "SELECT action_name, total_count FROM (SELECT 'Add to Cart' AS action_name, (SELECT COUNT(*) FROM tbl_cart WHERE supplier_id = :shgCode) AS total_count UNION ALL SELECT 'Order Placed',(SELECT COUNT(*) FROM tbl_orders WHERE order_status_id = 2 AND seller_id = :shgCode)UNION ALL SELECT 'Cancel Order',(SELECT COUNT(*) FROM tbl_orders WHERE order_status_id = 6 AND seller_id = :shgCode) UNION ALL SELECT 'Return Order', (SELECT COUNT(*) FROM tbl_orders WHERE order_status_id = 7 AND seller_id = :shgCode)UNION ALL SELECT 'Abandoned Order',(SELECT COUNT(*) FROM tbl_orders WHERE order_status_id = 1 AND seller_id = :shgCode) ) AS result", nativeQuery = true)
//  	    List<Object[]> getShgConversionStats(@Param("shgCode") Long sHGCODE);
  	@Query(value =
  	        "SELECT action_name, total_count FROM ( " +

  	        "SELECT 'Add to Cart' AS action_name, " +
  	        "(SELECT COUNT(*) FROM tbl_cart WHERE supplier_id = :shgCode) AS total_count " +

  	        "UNION ALL " +

  	        "SELECT 'Order Placed', " +
  	        "(SELECT COUNT(*) FROM tbl_order_items " +
  	        "WHERE item_status_id IN (2,6) " +//2 confirm , 6 delivered
  	        "AND seller_id = :shgCode) AS total_count " +

  	        "UNION ALL " +

  	        "SELECT 'Cancel Order', " +
  	        "(SELECT COUNT(*) FROM tbl_order_items " +
  	        "WHERE item_status_id = 9 " +
  	        "AND seller_id = :shgCode) AS total_count " +

  	        "UNION ALL " +

  	        "SELECT 'Return Order', " +
  	        "(SELECT COUNT(*) FROM tbl_order_items " +
  	        "WHERE item_status_id = 8 " +
  	        "AND seller_id = :shgCode) AS total_count " +

  	        "UNION ALL " +

  	        "SELECT 'Abandoned Order', " +
  	        "(SELECT COUNT(*) FROM tbl_order_items " +
  	        "WHERE item_status_id = 1 " +
  	        "AND seller_id = :shgCode) AS total_count " +

  	        ") AS result",
  	        nativeQuery = true)
  	List<Object[]> getConversionStats(@Param("shgCode") String shgCode);
		List<Order> findByUserIdAndOrderStatus_StatusIdNotOrderByOrderDateDesc(Long userId, long l); 
  	    
    

@Query(value =
			"SELECT " +

					// ---------- ORDER ----------
					"o.order_id AS orderId, " +
					"o.order_number AS orderNumber, " +
					"o.order_date AS orderDate, " +
					"o.order_status_id AS orderStatusId, " +
					"o.payment_status AS paymentStatus, " +
					"o.total_amount AS totalAmount, " +
					"o.is_cancelled AS isCancelled, " +

					// ---------- ITEM ----------
					"oi.order_item_id AS orderItemId, " +
					"oi.product_sku AS productSku, " +
					"oi.product_name AS itemProductName, " +
					"oi.quantity AS quantity, " +
					"oi.unit_price AS unitPrice, " +
					"oi.total_price AS itemTotal, " +

					// ---------- PRODUCT ----------
					"pm.product_code AS productCode, " +
					"pm.product_name AS masterProductName, " +
					"pm.hindi_name AS hindiName, " +

					// ---------- SUPPLIER ----------
					"psm.price_msp AS priceMsp, " +
					"psm.price_mrp AS priceMrp, " +
					"psm.supplier_entity_type AS supplierEntityType, " +

					// ---------- SHG ----------
					"shg.shg_group_code AS shgGroupCode, " +
					"shg.shg_group_name AS shgGroupName, " +
					"shg.mobile_no AS shgMobile, " +
					"shg.state_id AS stateId, " +
					"shg.district_id AS districtId, " +
					"shg.block_id AS blockId, " +

					// ---------- MEMBER ----------
					"sm.shg_member_code AS shgMemberCode, " +
					"sm.member_name AS memberName, " +
					"sm.gender AS gender, " +
					"sm.social_category AS socialCategory " +

					"FROM tbl_orders o " +

					"INNER JOIN tbl_order_items oi ON o.order_id = oi.order_id " +

					"LEFT JOIN trade_product_master pm ON oi.product_id = pm.id " +

					"LEFT JOIN trade_product_supplier_mapping psm " +
					"ON pm.id = psm.product_master_id AND oi.seller_id = psm.supplier_id " +

					"LEFT JOIN tbl_shg_registration_details shg " +
					"ON psm.supplier_id = shg.shg_group_code " +

					"LEFT JOIN trade_product_shg_member_mapping psmm " +
					"ON pm.id = psmm.product_id AND shg.shg_group_code = psmm.shg_group_code " +

					"LEFT JOIN srlm_shg_member sm " +
					"ON psmm.member_id = sm.shg_member_code " +
					"AND psmm.shg_group_code = sm.shg_group_code " +

				//	"WHERE o.order_date >= DATE_SUB(NOW(), INTERVAL 7 DAY) " +

					"ORDER BY o.order_date DESC, o.order_id ASC",
			nativeQuery = true)
	List<Object[]> getShgPaymentDetailsReport();


}

