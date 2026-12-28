package com.mapit.sup.trade.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.CancellationReasonDTO;
import com.mapit.sup.trade.dto.ReturnReasonDTO;
import com.mapit.sup.trade.order.dto.CancellationResponseDTO;
import com.mapit.sup.trade.order.dto.CreateOrderCancellationRequest;
import com.mapit.sup.trade.order.dto.PartialCancellationRequest;
import com.mapit.sup.trade.order.entity.OrderCancellation;
import com.mapit.sup.trade.order.entity.OrderItemCancellation;
import com.mapit.sup.trade.order.service.OrderCancellationService;
import com.mapit.sup.trade.repository.CancellationReasonRepository;
import com.mapit.sup.trade.repository.OrderCancellationRepository;
import com.mapit.sup.trade.repository.OrderItemCancellationRepository;
import com.mapit.sup.trade.service.CancellationReasonService;
import com.mapit.sup.trade.service.ReturnReasonService;

/**
 * 
 * @author Manoj Sethiya
 */
@RestController
@RequestMapping("/api/cancellation")
public class OrderCancellationController {

	public static final Logger logger = LoggerFactory.getLogger(OrderCancellationController.class);

	@Autowired
	private OrderCancellationService cancellationService;

	@Autowired
	private OrderCancellationRepository cancellationRepository;

	@Autowired
	private OrderItemCancellationRepository itemCancellationRepository;
	
	@Autowired
	private CancellationReasonRepository cancellationReasonRepository;

  	@Autowired
    private CancellationReasonService cancellationReasonService;

    @Autowired
    private ReturnReasonService service;
    
	@PostMapping("/full")
	public ResponseEntity<ApiResponse<CancellationResponseDTO>> cancelFullOrder(
			@RequestBody CreateOrderCancellationRequest req) {

		if (req == null) {
			logger.warn("Full order cancellation request is null");
			return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Invalid request", null));
		}

		try {
			logger.info("Full order cancellation request received");

			CancellationResponseDTO response = cancellationService.cancelFullOrder(req);

			logger.info("Full order cancelled successfully");

			return ResponseEntity.ok(new ApiResponse<>(true, "Full order cancellation successful", response));

		} catch (Exception ex) {
			logger.error("Error while cancelling full order", ex);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Failed to cancel full order", null));
		}
//		CancellationResponseDTO response = cancellationService.cancelFullOrder(req);
//		logger.info("Full order cancel response: {}", response);
//		return ResponseEntity.ok(new ApiResponse<>(true, "Full order cancellation successful", response));
	}

	@PostMapping("/partial")
	public ResponseEntity<ApiResponse<CancellationResponseDTO>> cancelPartialOrder(
			@RequestBody PartialCancellationRequest req) {

		if (req == null) {
			logger.warn("Partial cancellation request is null");
			return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Invalid request", null));
		}
		try {
			logger.info("Partial order cancellation request received");

			CancellationResponseDTO response = cancellationService.cancelOrderItems(req);

			logger.info("Partial order cancelled successfully");

			return ResponseEntity.ok(new ApiResponse<>(true, "Partial order cancellation successful", response));

		} catch (Exception ex) {
			logger.error("Error while cancelling partial order", ex);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Failed to cancel partial order", null));
		}
//		CancellationResponseDTO response = cancellationService.cancelOrderItems(req);
//
//		logger.info("Partial cancel response: {}", response);
//
//		return ResponseEntity.ok(new ApiResponse<>(true, "Partial order cancellation successful", response));
	}

	@GetMapping("/item/{orderId}/{orderItemId}")
	public ResponseEntity<ApiResponse<Long>> getItemCancellationId(@PathVariable Long orderId,
			@PathVariable Long orderItemId) {
		logger.info("Fetching item cancellation ID | orderId={}, orderItemId={}", orderId, orderItemId);

		try {
			OrderCancellation orderCancellation = cancellationRepository
					.findFirstByOrderOrderIdAndCancellationStatus(orderId, "cancelled");

			if (orderCancellation == null) {
				logger.warn("Order cancellation not found | orderId={}", orderId);
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new ApiResponse<>(false, "Order cancellation record not found", null));
			}

			OrderItemCancellation itemCancellation = itemCancellationRepository
					.findByOrderItemOrderItemIdAndOrderCancellationCancellationId(orderItemId,
							orderCancellation.getCancellationId());

			if (itemCancellation == null) {
				logger.warn("Item cancellation not found | orderItemId={}, cancellationId={}",
						orderItemId, orderCancellation.getCancellationId());

				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new ApiResponse<>(false, "Item cancellation details not found", null));
			}
			logger.info("Item cancellation ID found | itemCancelId={}",
					itemCancellation.getItemCancelId());

			Map<String, Long> responseData = new HashMap<>();
			responseData.put("itemCancelId", itemCancellation.getItemCancelId());

			return ResponseEntity.ok(new ApiResponse<>(true, "Item cancellation ID retrieved successfully",
					itemCancellation.getItemCancelId()));

		} catch (Exception e) {
			logger.error("Error fetching item cancellation ID | orderId={}, orderItemId={}",
					orderId, orderItemId, e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Internal server error: " + e.getMessage(), null));
		}
	}
	
  
	@GetMapping("/cancellation-reasons")
	public ResponseEntity<ApiResponse<List<CancellationReasonDTO>>> getAllActiveReasons() {
		List<CancellationReasonDTO> reasons = cancellationReasonService.getAllActiveReasons();
		return ResponseEntity.ok(ApiResponse.ok("Cancellation reasons fetched successfully", reasons));
	}

	@GetMapping("/return-reasons")
	public ResponseEntity<ApiResponse<List<ReturnReasonDTO>>> getReturnReasons() {
		List<ReturnReasonDTO> reasons = service.getAllReasons();
		return ResponseEntity.ok(ApiResponse.ok("Return reasons fetched successfully", reasons));
	}

}
