package com.mapit.sup.trade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.order.entity.OrderItemCancellation;

/**
 * 
     * @author Manoj Sethiya
 */
@Repository
public interface OrderItemCancellationRepository extends JpaRepository<OrderItemCancellation, Long> {

//	OrderItemCancellation findByOrderItemIdAndCancellationId(Long orderItemId, Long cancellationId);
	
	// Traverse relations: orderItem.orderItemId and orderCancellation.cancellationId
    OrderItemCancellation findByOrderItemOrderItemIdAndOrderCancellationCancellationId(
            Long orderItemId, Long cancellationId);

    // OR if you want to fetch all items for a given cancellation
    List<OrderItemCancellation> findByOrderCancellationCancellationId(Long cancellationId);
    Optional<OrderItemCancellation> findByOrderItem_OrderItemId(Long orderItemId);
}
