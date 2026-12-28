package com.mapit.sup.trade.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.refund.dto.RefundRequestDTO;
import com.mapit.sup.trade.refund.dto.RefundResponseDTO;
import com.mapit.sup.trade.refund.service.RefundService;

/**
 * 
 * @author Manoj Sethiya
 */
@RestController
@RequestMapping("/api/refunds")
public class RefundController {

	private static final Logger logger = LoggerFactory.getLogger(RefundController.class);

	private final RefundService refundService;

	public RefundController(RefundService refundService) {
		this.refundService = refundService;
	}

	@PostMapping("/initiate")
	public ResponseEntity<ApiResponse<RefundResponseDTO>> initiateRefund(@RequestBody RefundRequestDTO request) {
		if (request == null || request.getOrderId() == null) {
			throw new IllegalArgumentException("OrderId is required for refund initiation");
		}

		logger.info("Initiating refund for orderId={}", request.getOrderId());
//		try {
		// check if refund already initiated earlier for this order
		List<RefundResponseDTO> refunds = refundService.getRefundsForOrder(request.getOrderId());
		if (refunds != null && !refunds.isEmpty()) {
			return ResponseEntity.status(HttpStatus.OK)
					.body(new ApiResponse<>(false, "Refund already initiated for this order", null));
		}

		RefundResponseDTO refundResponse = refundService.initiateRefund(request);
		logger.info("Refund initiated successfully for orderId={}, refundId={}", request.getOrderId(),
				refundResponse != null ? refundResponse.getRefundId() : null);

		return ResponseEntity.ok(new ApiResponse<>(true, "Refund initiated successfully", refundResponse));

//		} catch (Exception e) {
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//					.body(new ApiResponse<>(false, "Failed to initiate refund: " + e.getMessage(), null));
//		}
	}

//	@PostMapping("/initiate")
//	public ResponseEntity<RefundResponseDTO> initiateRefund(@RequestBody RefundRequestDTO request) {
//		return ResponseEntity.ok(refundService.initiateRefund(request));
//	}

	@GetMapping("/order/{orderId}")
	public ResponseEntity<ApiResponse<List<RefundResponseDTO>>> getRefundsForOrder(@PathVariable Long orderId) {
		if (orderId == null) {
			throw new IllegalArgumentException("OrderId cannot be null");
		}
		logger.info("Fetching refunds for orderId={}", orderId);
		return ResponseEntity.ok(ApiResponse.ok("Refunds fetched successfully", refundService.getRefundsForOrder(orderId)));
	}

	@GetMapping("/cancellation/{cancellationId}")
	public ResponseEntity<ApiResponse<List<RefundResponseDTO>>> getRefundsForCancellation(
			@PathVariable Long cancellationId) {
		if (cancellationId == null) {
			throw new IllegalArgumentException("CancellationId cannot be null");
		}
		logger.info("Fetching refunds for cancellationId={}", cancellationId);
		return ResponseEntity
				.ok(ApiResponse.ok("Refunds fetched successfully", refundService.getRefundsForCancellation(cancellationId)));
	}

	@GetMapping("/partial")
	public ResponseEntity<ApiResponse<List<RefundResponseDTO>>> getPartialRefunds() {
		logger.info("Fetching partial refunds");
		return ResponseEntity.ok(ApiResponse.ok("Partial refunds fetched successfully", refundService.getPartialRefunds()));
	}

	@GetMapping("/full")
	public ResponseEntity<ApiResponse<List<RefundResponseDTO>>> getFullRefunds() {
		logger.info("Fetching full refunds");
		return ResponseEntity.ok(ApiResponse.ok("Full refunds fetched successfully", refundService.getFullRefunds()));
	}
}
