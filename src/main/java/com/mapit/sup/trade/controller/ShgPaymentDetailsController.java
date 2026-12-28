package com.mapit.sup.trade.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.CreateSanctionOrderResponse;
import com.mapit.sup.trade.dto.ShgPaymentDetailsReportDto;
import com.mapit.sup.trade.repository.WarehouseRepository;
import com.mapit.sup.trade.service.ShgPaymentDetailsService;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/shgPaymentDetails")
public class ShgPaymentDetailsController {

	private static final Logger logger = LoggerFactory.getLogger(ShgPaymentDetailsController.class);

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private CommonService commonService;

	@Autowired
	private WarehouseRepository warehouseRepository;

	private final ShgPaymentDetailsService shgPaymentDetailsService;

	public ShgPaymentDetailsController(ShgPaymentDetailsService shgPaymentDetailsService) {
		this.shgPaymentDetailsService = shgPaymentDetailsService;
	}

	@GetMapping("/getShgMembersPaymentDetails")
	public ResponseEntity<ApiResponse<?>> getShgPaymentDetailsReport(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();

		Long warehouseId = null;

		if (user != null) {
			try {
				ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
				if (userProfileBean != null
						&& userProfileBean.getUser() != null
						&& userProfileBean.getUser().getRole() != null) {

					String role = userProfileBean.getUser().getRole().getRoleCode();

					logger.info("Logged in user role: {}", role);

					if (role.contains(Constants.ROLE_WAREHOUSE)) {
						warehouseId = warehouseRepository.findWarehouseIdbyOfficeId(
								userProfileBean.getOffice().getOfficeId());
						logger.info("Warehouse id is: {}", warehouseId);
					}
				}
			} catch (Exception e) {
				logger.warn("Could not resolve user profile, proceeding as guest: {}", e.getMessage());
			}
		}

		try {
			Object report = shgPaymentDetailsService.getShgPaymentDetailsReport(warehouseId);
			return ResponseEntity.ok(ApiResponse.ok("SHG payment details fetched successfully", report));
		} catch (DataAccessException e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail(e.getMessage()));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail(e.getMessage()));
		}
	}

	@GetMapping("/getShgPaymentDetailsByOrderItemId")
	public ResponseEntity<ApiResponse<List<ShgPaymentDetailsReportDto>>> getShgPaymentDetailsByOrderItemId(
			@RequestParam List<Long> orderItemIds) {
		if (orderItemIds == null || orderItemIds.isEmpty()) {
			return ResponseEntity.badRequest().body(ApiResponse.fail("orderItemIds required"));
		}
		try {
			List<ShgPaymentDetailsReportDto> result = shgPaymentDetailsService
					.getShgPaymentDetailsByOrderItemId(orderItemIds);
			return ResponseEntity.ok(ApiResponse.ok("SHG payment details fetched successfully", result));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail(e.getMessage()));
		}
	}

	@PostMapping("/createSanctionOrder")
	public ResponseEntity<ApiResponse<CreateSanctionOrderResponse>> createSanctionOrder(
			@RequestParam List<Long> orderItemIds) {
		if (orderItemIds == null || orderItemIds.isEmpty()) {
			return ResponseEntity.badRequest().body(ApiResponse.fail("No record selected"));
		}
		try {
			CreateSanctionOrderResponse result = shgPaymentDetailsService.createSanctionOrder(orderItemIds);
			if (result.isSuccess()) {
				return ResponseEntity.ok(ApiResponse.ok("Sanction order created successfully", result));
			}
			return ResponseEntity.badRequest()
					.body(ApiResponse.fail(
							result.getMessage() != null ? result.getMessage() : "Failed to create sanction order",
							result));
		} catch (IllegalStateException | IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(ApiResponse.fail(e.getMessage()));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail(e.getMessage()));
		}
	}
}
