package com.mapit.sup.trade.repository; // Use your correct repository package

import com.mapit.sup.trade.entity.OrderStatusHistory; // Use your correct entity package
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderStatusHistoryRepository extends JpaRepository<OrderStatusHistory, Long> {

    /**
     * Finds all status history entries for a given Order ID.
     * Maps to: SELECT * FROM tbl_order_status_history WHERE order_id = ? ORDER BY changed_at ASC
     * * @param orderId The primary key ID (Long) of the Order entity.
     * @return A list of OrderStatusHistory entries, ordered by changedAt ascending.
     */
    List<OrderStatusHistory> findByHistoryIdOrderByChangedAtAsc(Long orderId);
    
    // NOTE: This assumes Order entity has a field named 'historyId' which is its primary key.
    // If Order's primary key is named 'orderId', the method signature should be:
    // List<OrderStatusHistory> findByOrder_OrderIdOrderByChangedAtAsc(Long orderId);
}