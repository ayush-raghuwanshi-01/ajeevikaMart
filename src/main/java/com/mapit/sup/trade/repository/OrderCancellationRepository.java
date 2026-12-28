package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.order.entity.OrderCancellation;

/**
 * 
     * @author Manoj Sethiya
 */
@Repository
public interface OrderCancellationRepository extends JpaRepository<OrderCancellation, Long> {

//	List<OrderCancellation> findByOrderOrderId(Long orderId);
	
	@Query("SELECT c FROM OrderCancellation c WHERE c.order.orderId = :orderId")
	List<OrderCancellation> findCancellationsByOrderId(@Param("orderId") Long orderId);

	OrderCancellation findFirstByOrderOrderIdAndCancellationStatus(Long orderId, String string);

}
