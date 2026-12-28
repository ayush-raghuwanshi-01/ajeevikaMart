package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.Refund;

/**
 * 
 * @author Manoj Sethiya
 */
@Repository
public interface RefundRepository extends JpaRepository<Refund, Long> {

	/**
	 * All refunds created for a specific cancellation (full or partial)
	 */
	List<Refund> findByReferenceTypeAndReferenceId(String referenceType, Long referenceId);

	/**
	 * All refunds created against an order
	 */
	List<Refund> findByOrderOrderId(Long orderId);

	// Explicit query for refunds by orderId
	@Query("SELECT r FROM Refund r WHERE r.order.orderId = :orderId")
	List<Refund> findRefundsByOrderId(@Param("orderId") Long orderId);

	/**
	 * Partial cancellation refunds: - where refund source = 'cancel' -
	 * reference_type = 'order_cancellation' - and refund_amount < order total
	 * (partial only)
	 *
	 * Adjust conditions as per your business logic.
	 */
	@Query("SELECT r FROM Refund r " + "WHERE r.referenceType = 'order_cancellation' "
			+ "AND r.refundSource = 'cancel' "
			+ "AND r.refundAmount < (SELECT o.totalAmount FROM Order o WHERE o.orderId = r.order.orderId)")
	List<Refund> findPartialCancellationRefunds();

	/**
	 * Full cancellation refunds: - reference_type = 'order_cancellation' -
	 * refund_amount = order total (full refund)
	 */
	@Query("SELECT r FROM Refund r " + "WHERE r.referenceType = 'order_cancellation' "
			+ "AND r.refundAmount = (SELECT o.totalAmount FROM Order o WHERE o.orderId = r.order.orderId)")
	List<Refund> findFullCancellationRefunds();

	boolean existsByReferenceTypeAndReferenceId(String string, Long cancellationId);

}
