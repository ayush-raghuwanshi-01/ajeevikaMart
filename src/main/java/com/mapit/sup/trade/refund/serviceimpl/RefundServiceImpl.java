package com.mapit.sup.trade.refund.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.trade.entity.Order;
import com.mapit.sup.trade.entity.Refund;
import com.mapit.sup.trade.order.entity.OrderCancellation;
import com.mapit.sup.trade.order.entity.OrderItemCancellation;
import com.mapit.sup.trade.refund.dto.RefundRequestDTO;
import com.mapit.sup.trade.refund.dto.RefundResponseDTO;
import com.mapit.sup.trade.refund.service.RefundService;
import com.mapit.sup.trade.repository.OrderCancellationRepository;
import com.mapit.sup.trade.repository.OrderItemCancellationRepository;
import com.mapit.sup.trade.repository.OrderRepository;
import com.mapit.sup.trade.repository.RefundRepository;

/**
 * 
 * @author Manoj Sethiya
 */
@Service
@Transactional
public class RefundServiceImpl implements RefundService {

	private static final Logger logger = LoggerFactory.getLogger(RefundServiceImpl.class);

	private final RefundRepository refundRepository;
	private final OrderRepository orderRepository;
	private final OrderItemCancellationRepository orderItemCancellationRepository;

	public RefundServiceImpl(RefundRepository refundRepository, OrderRepository orderRepository,
			OrderCancellationRepository orderCancellationRepository,
			OrderItemCancellationRepository orderItemCancellationRepository) {
		super();
		this.refundRepository = refundRepository;
		this.orderRepository = orderRepository;
		this.orderItemCancellationRepository = orderItemCancellationRepository;
	}

	@Override
	public RefundResponseDTO initiateRefund(RefundRequestDTO req) {

		if (req == null) {
			throw new IllegalArgumentException("Refund request cannot be null");
		}
		if (req.getOrderId() == null) {
			throw new IllegalArgumentException("OrderId is required for refund");
		}
		if (req.getReferenceId() == null) {
			throw new IllegalArgumentException("ReferenceId is required for refund");
		}

		logger.info("Initiating refund for orderId={}, referenceId={}", req.getOrderId(), req.getReferenceId());

		// Validate order
		Optional<Order> oorder = orderRepository.findById(req.getOrderId());
		if (oorder.isEmpty()) {
			logger.error("Order not found for refund, orderId={}", req.getOrderId());
			throw new RuntimeException("Order not found with id: " + req.getOrderId());
		}

		// Fetch item-level cancellation
		Optional<OrderItemCancellation> oitemCancellation = orderItemCancellationRepository.findById(req.getReferenceId());

		if (oitemCancellation.isEmpty()) {
			logger.error("Item cancellation not found, referenceId={}", req.getReferenceId());
			throw new RuntimeException("Item cancellation not found with id: " + req.getReferenceId());
		}

		// Parent cancellation
		OrderItemCancellation itemCancellation = oitemCancellation.get();
		OrderCancellation cancellation = itemCancellation.getOrderCancellation();// will be used later
		if (cancellation == null) {
			logger.warn("OrderCancellation missing for itemCancelId={}", itemCancellation.getItemCancelId());
		}

		// Prevent duplicate refund
		boolean exists = refundRepository.existsByReferenceTypeAndReferenceId("order_item_cancellation",
				itemCancellation.getItemCancelId());

		if (exists) {
			logger.warn("Refund already initiated for itemCancelId={}", itemCancellation.getItemCancelId());

			RefundResponseDTO response = new RefundResponseDTO();
			response.setRefundStatus("Refund already initiated for this item cancellation");
			return response;
		}
		// Create refund
		Refund refund = new Refund();
		refund.setOrder(oorder.get());
		refund.setReferenceType("order_item_cancellation");
		refund.setReferenceId(itemCancellation.getItemCancelId());
		refund.setRefundSource(req.getRefundSource());
		refund.setRefundMethod(req.getRefundMethod());
		refund.setRefundAmount(req.getRefundAmount());
		refund.setRefundStatus("initiated");
		refund.setTransactionReference(req.getTransactionReference());
		refund.setRefundDate(LocalDateTime.now());
		refund.setCreatedAt(LocalDateTime.now());

		Refund saved = refundRepository.save(refund);

		logger.info("Refund initiated successfully, refundId={}, orderId={}", saved.getRefundId(), oorder.get().getOrderId());

		return RefundResponseDTO.fromEntity(saved);
	}

	@Override
	public List<RefundResponseDTO> getRefundsForOrder(Long orderId) {
		if (orderId == null) {
			throw new IllegalArgumentException("OrderId cannot be null");
		}

		logger.info("Fetching refunds for orderId={}", orderId);
		return refundRepository.findRefundsByOrderId(orderId).stream().map(RefundResponseDTO::fromEntity)
				.collect(Collectors.toList());
	}

	@Override
	public List<RefundResponseDTO> getRefundsForCancellation(Long cancellationId) {
		if (cancellationId == null) {
			throw new IllegalArgumentException("CancellationId cannot be null");
		}

		logger.info("Fetching refunds for cancellationId={}", cancellationId);

		return refundRepository.findByReferenceTypeAndReferenceId("order_cancellation", cancellationId).stream()
				.map(RefundResponseDTO::fromEntity).collect(Collectors.toList());
	}

	@Override
	public List<RefundResponseDTO> getPartialRefunds() {
		logger.info("Fetching partial refunds");
		return refundRepository.findPartialCancellationRefunds().stream().map(RefundResponseDTO::fromEntity)
				.collect(Collectors.toList());
	}

	@Override
	public List<RefundResponseDTO> getFullRefunds() {
		logger.info("Fetching full refunds");
		return refundRepository.findFullCancellationRefunds().stream().map(RefundResponseDTO::fromEntity)
				.collect(Collectors.toList());
	}

}
