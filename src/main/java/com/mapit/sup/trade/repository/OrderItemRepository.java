package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.OrderItem;
import com.mapit.sup.trade.entity.OrderItemStatus;

/**
 *
 */
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
	
	
	@Query(value = "SELECT oi.* FROM tbl_order_items oi "
			+ "INNER JOIN tbl_orders o ON o.order_id = oi.order_id "
			+ "WHERE oi.warehouse_id = :warehouseId "
			+ "ORDER BY o.order_date DESC, o.order_id DESC, oi.order_item_id ASC",
			nativeQuery = true)
	List<OrderItem> findAllByWarehouseId(@Param("warehouseId") Long warehouseId);

	// select sum(quantity) as product_delivered
	// from tbl_order_items
	// where item_status_id=6;
	@Query("SELECT COALESCE(SUM(oi.quantity), 0) " + "FROM OrderItem oi " + "WHERE oi.itemStatus.statusId = :statusId")
	Long totalProductsDelivered(@Param("statusId") Long statusId);

	OrderItem findByOrderItemId(Long orderItemId);

	List<OrderItem> findByOrder_OrderId(Long orderId);

	@Modifying
	@Query(
	    "UPDATE OrderItem oi " +
	    "   SET oi.itemStatus = :itemStatus, " +
	    "       oi.updatedAt = CURRENT_TIMESTAMP " +
	    " WHERE oi.order.orderId = :orderId"
	)
	void updateOrderItemsOnPaymentSuccess(
	    @Param("orderId") Long orderId,
	    @Param("itemStatus") OrderItemStatus itemStatus
	);

	/*
	 * @Query(value =
	 * "SELECT som.order_item_id, som.shg_member_code, som.member_name, som.gender, som.social_category, som.account_number, som.bank_name, som.branch_name, som.ifsc_code, som.mobile_no, som.email_id, som.address "
	 * + "FROM srlm_shg_member som " + "WHERE som.order_item_id IN (:orderItemIds)",
	 * nativeQuery = true) List<Object[]>
	 * findShgMembersBankDetailsByOrderItemIds(@Param("orderItemIds") List<Long>
	 * orderItemIds);
	 */
	
	@Query(value = """
            SELECT 
                oi.order_item_id,
                sm.shg_member_code,
                sm.member_name,
                sm.gender,
                sm.social_category,
                sm.ac_no,
                bank.Bank_Name,
                branch.Branch_Name,
                branch.IFSC_Code
            FROM tbl_order_items oi 
            LEFT JOIN trade_product_shg_member_mapping psmm 
                ON oi.product_mapping_id = psmm.product_id
            LEFT JOIN srlm_shg_member sm 
                ON psmm.member_id = sm.shg_member_code
            LEFT JOIN srlm_shg_master smst 
                ON smst.shg_group_code = sm.shg_group_code
            LEFT JOIN data_srlm_bank_master bank 
                ON sm.mem_bank_code = bank.Bank_Code
            LEFT JOIN data_srlm_bank_branch_details branch 
                ON sm.mem_branch_code = branch.Branch_Code
            WHERE oi.order_item_id IN (:orderItemIds)
            """, nativeQuery = true)
	List<Object[]> findShgMembersBankDetailsByOrderItemIds(
			@Param("orderItemIds") List<Long> orderItemIds);

    @Query(value =
            "SELECT " +
            "o.order_id AS orderId, " +
            "o.order_number AS orderNumber, " +
            "o.order_date AS orderDate, " +
            "o.order_status_id AS orderStatusId, " +
            "o.payment_status AS paymentStatus, " +
            "o.total_amount AS totalAmount, " +
            "o.is_cancelled AS isCancelled, " +
            "oi.order_item_id AS orderItemId, " +
            "oi.product_sku AS productSku, " +
            "oi.product_name AS productName, " +
            "oi.quantity AS quantity, " +
            "oi.unit_price AS unitPrice, " +
            "oi.total_price AS itemTotal, " +
            "pm.product_code AS productCode, " +
            "pm.product_name AS masterProductName, " +
            "pm.hindi_name AS hindiName, " +
            "psm.price_msp AS priceMsp, " +
            "psm.price_mrp AS priceMrp, " +
            "psm.supplier_entity_type AS supplierEntityType, " +
            "shg.shg_group_code AS shgGroupCode, " +
            "shg.shg_group_name AS shgGroupName, " +
            "shg.mobile_no AS shgMobile, " +
            "shg.state_id AS stateId, " +
            "shg.district_id AS districtId, " +
            "shg.block_id AS blockId, " +
            "psm.id AS psmId, " +
            "oi.is_sanctioned AS isSanctioned, " +
            "oi.warehouse_id AS warehouseId, " +
            "oi.delivery_date AS deliveryDate " +
            "FROM tbl_order_items oi " +
            "INNER JOIN tbl_orders o ON o.order_id = oi.order_id " +
            "LEFT JOIN trade_product_master pm ON oi.product_id = pm.id " +
            "LEFT JOIN trade_product_supplier_mapping psm ON pm.id = psm.product_master_id AND oi.seller_id = psm.supplier_id " +
            "LEFT JOIN tbl_shg_registration_details shg ON psm.supplier_id = shg.shg_group_code " +
            "WHERE oi.is_sanctioned = 0 AND oi.item_status_id = 6 " +
            "AND (:warehouseId IS NULL OR oi.warehouse_id = :warehouseId) " +
            "ORDER BY o.order_date DESC, oi.order_item_id ASC",
            nativeQuery = true)
    List<Object[]> fetchShgPaymentReport(@Param("warehouseId") Long warehouseId);
    

    @Query(value =
            "SELECT " +
            "o.order_id AS orderId, " +
            "o.order_number AS orderNumber, " +
            "o.order_date AS orderDate, " +
            "o.order_status_id AS orderStatusId, " +
            "o.payment_status AS paymentStatus, " +
            "o.total_amount AS totalAmount, " +
            "o.is_cancelled AS isCancelled, " +
            "oi.order_item_id AS orderItemId, " +
            "oi.product_sku AS productSku, " +
            "oi.product_name AS productName, " +
            "oi.quantity AS quantity, " +
            "oi.unit_price AS unitPrice, " +
            "oi.total_price AS itemTotal, " +
            "pm.product_code AS productCode, " +
            "pm.product_name AS masterProductName, " +
            "pm.hindi_name AS hindiName, " +
            "psm.price_msp AS priceMsp, " +
            "psm.price_mrp AS priceMrp, " +
            "psm.supplier_entity_type AS supplierEntityType, " +
            "shg.shg_group_code AS shgGroupCode, " +
            "shg.shg_group_name AS shgGroupName, " +
            "shg.mobile_no AS shgMobile, " +
            "shg.state_id AS stateId, " +
            "shg.district_id AS districtId, " +
            "shg.block_id AS blockId, " +
            "psm.id AS psmId, " +
            "oi.is_sanctioned AS isSanctioned, " +
            "oi.warehouse_id AS warehouseId, " +
            "oi.delivery_date AS deliveryDate " +
            "FROM tbl_order_items oi " +
            "INNER JOIN tbl_orders o ON o.order_id = oi.order_id " +
            "LEFT JOIN trade_product_master pm ON oi.product_id = pm.id " +
            "LEFT JOIN trade_product_supplier_mapping psm ON pm.id = psm.product_master_id AND oi.seller_id = psm.supplier_id " +
            "LEFT JOIN tbl_shg_registration_details shg ON psm.supplier_id = shg.shg_group_code " +
            "WHERE oi.order_item_id IN (:orderItemIds) " +
            "ORDER BY o.order_date DESC, oi.order_item_id ASC",
            nativeQuery = true)
    List<Object[]> fetchShgPaymentReportByOrderItemId(@Param("orderItemIds") List<Long> orderItemIds);

    
    
    @Modifying
    @Query(value = "UPDATE tbl_order_items SET is_sanctioned = 1 WHERE order_item_id = :orderItemId AND is_sanctioned = 0 AND item_status_id = 6", nativeQuery = true)
    int markAsSanctionedIfEligible(@Param("orderItemId") Long orderItemId);

    @Modifying
    @Query(value = "UPDATE tbl_order_items SET is_sanctioned = 0 WHERE order_item_id IN (:orderItemIds)", nativeQuery = true)
    int releaseSanctionFlag(@Param("orderItemIds") List<Long> orderItemIds);
}
