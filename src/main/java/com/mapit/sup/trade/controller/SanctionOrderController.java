package com.mapit.sup.trade.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.service.UnipayDisbursementService;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.CreateRetrySanctionOrderRequest;
import com.mapit.sup.trade.dto.CreateRetrySanctionOrderResponse;
import com.mapit.sup.trade.dto.FailedRetryPaymentDto;
import com.mapit.sup.trade.dto.PushSanctionOrderResponse;
import com.mapit.sup.trade.dto.SanctionOrderDetailsDto;
import com.mapit.sup.trade.dto.UnipayBeneficiaryResponseDto;
import com.mapit.sup.trade.dto.UnipaySsoRedirectResponse;
import com.mapit.sup.trade.dto.UnipaySyncStatusResponse;
import com.mapit.sup.trade.entity.SanctionOrderMemberDetail;
import com.mapit.sup.trade.service.RetryFailedPaymentService;
import com.mapit.sup.trade.service.SanctionOrderSerivce;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sanctionOrder")
public class SanctionOrderController {

	private final SanctionOrderSerivce sanctionOrderSerivce;
	private final UnipayDisbursementService unipayDisbursementService;
	private final RetryFailedPaymentService retryFailedPaymentService;

	public SanctionOrderController(SanctionOrderSerivce sanctionOrderSerivce,
			UnipayDisbursementService unipayDisbursementService,
			RetryFailedPaymentService retryFailedPaymentService) {
		this.sanctionOrderSerivce = sanctionOrderSerivce;
		this.unipayDisbursementService = unipayDisbursementService;
		this.retryFailedPaymentService = retryFailedPaymentService;
	}

	@GetMapping("/getSanctionOrders")
	public ResponseEntity<ApiResponse<List<SanctionOrderDetailsDto>>> getSanctionOrders() {
		return ResponseEntity.ok(ApiResponse.ok("Sanction orders fetched successfully",
				sanctionOrderSerivce.getSanctionOrders()));
	}

	@GetMapping("/getSanctionOrderMemberDetailBySONumber")
	public ResponseEntity<ApiResponse<List<SanctionOrderMemberDetail>>> getSanctionOrderMemberDetailBySONumber(
			@RequestParam(required = false, name = "sanctionOrderNumber") Long soNo) {
		if (soNo == null) {
			return ResponseEntity.badRequest().body(ApiResponse.fail("sanctionOrderNumber is required"));
		}
		return ResponseEntity.ok(ApiResponse.ok("Sanction order members fetched successfully",
				sanctionOrderSerivce.getSanctionOrderMemberDetailBySONumber(soNo)));
	}

	@PostMapping("/pushToUnipay")
	public ResponseEntity<ApiResponse<PushSanctionOrderResponse>> pushToUnipay(
			@RequestParam("sanctionOrderNumber") Long sanctionOrderNumber) {
		PushSanctionOrderResponse result = unipayDisbursementService.pushSanctionOrderToUnipay(sanctionOrderNumber,
				null);
		return ResponseEntity.ok(ApiResponse.ok("Push to UniPay completed", result));
	}

	@GetMapping("/buildSsoRedirectUrl")
	public ResponseEntity<ApiResponse<UnipaySsoRedirectResponse>> buildSsoRedirectUrl(
			@RequestParam("sanctionOrderNumber") Long sanctionOrderNumber) {
		UnipaySsoRedirectResponse result = unipayDisbursementService.buildUnipaySsoRedirectUrl(sanctionOrderNumber,
				null);
		return ResponseEntity.ok(ApiResponse.ok("SSO redirect URL built", result));
	}

	@PostMapping("/syncStatusFromUnipay")
	public ResponseEntity<ApiResponse<UnipaySyncStatusResponse>> syncStatusFromUnipay(
			@RequestParam("sanctionOrderNumber") Long sanctionOrderNumber) {
		UnipaySyncStatusResponse result = unipayDisbursementService
				.syncSanctionOrderStatusFromUnipay(sanctionOrderNumber, null);
		return ResponseEntity.ok(ApiResponse.ok("Status synced from UniPay", result));
	}

	@GetMapping("/getUnipayBeneficiaryResponse")
	public ResponseEntity<ApiResponse<List<UnipayBeneficiaryResponseDto>>> getUnipayBeneficiaryResponse(
			@RequestParam("sanctionOrderNumber") Long sanctionOrderNumber) {
		return ResponseEntity.ok(ApiResponse.ok("UniPay beneficiary response fetched",
				unipayDisbursementService.getUnipayBeneficiaryResponse(sanctionOrderNumber, null)));
	}

	@GetMapping("/failedPayments/eligible")
	public ResponseEntity<ApiResponse<List<FailedRetryPaymentDto>>> getEligibleFailedPayments() {
		return ResponseEntity.ok(ApiResponse.ok("Eligible failed payments fetched",
				retryFailedPaymentService.getEligibleFailedPayments()));
	}

	@PostMapping("/failedPayments/retry")
	public ResponseEntity<ApiResponse<CreateRetrySanctionOrderResponse>> createRetrySanctionOrder(
			@Valid @RequestBody CreateRetrySanctionOrderRequest request) {
		CreateRetrySanctionOrderResponse result = retryFailedPaymentService.createRetrySanctionOrder(request);
		return ResponseEntity.ok(ApiResponse.ok("Retry sanction order created", result));
	}
}
