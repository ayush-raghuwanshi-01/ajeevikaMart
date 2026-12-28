package com.mapit.sup.trade.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.ReceiptRequestDto;
import com.mapit.sup.trade.dto.ReceiptResponseDto;
import com.mapit.sup.trade.repository.WarehouseRepository;
import com.mapit.sup.trade.service.ReceiptService;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/receipt")
public class ReceiptController {

	private static final Logger logger = LoggerFactory.getLogger(ReceiptController.class);

	private static final String ROLE_WAREHOUSE = "ROLE_WAREHOUSE";

	@Autowired
	private ReceiptService receiptService;

	@Autowired
	private CommonService commonService;

	@Autowired
	private WarehouseRepository warehouseRepository;

	@PostMapping("/addReceipt")
	public ResponseEntity<ApiResponse<List<ReceiptResponseDto>>> addReceipt(
			@RequestBody ReceiptRequestDto receiptRequestDto) {
		List<ReceiptResponseDto> list = receiptService.addReceipt(receiptRequestDto);
		return ResponseEntity.ok(ApiResponse.ok("Receipt generated successfully", list));
	}

	@GetMapping("/getAllReceipt")
	public ResponseEntity<ApiResponse<List<ReceiptResponseDto>>> getAllReceipt(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();

		Long warehouseId = null;
		Boolean isWarehouseUser = false;

		if (user != null) {
			try {
				ProfileBean profileBean = commonService.getLoggedInUserDetails(user, request);
				String role = profileBean.getUser().getRole().getRoleCode();
				if (ROLE_WAREHOUSE.equals(role)) {
					isWarehouseUser = true;
					Long officeId = profileBean.getOffice().getOfficeId();
					warehouseId = warehouseRepository.findWarehouseIdbyOfficeId(officeId);

					if (warehouseId == null) {
						throw new RuntimeException("Warehouse not mapped to this office");
					}

					logger.info("Warehouse id is: {}", warehouseId);
				}

			} catch (Exception e) {
				logger.warn("Could not resolve user profile, proceeding as guest: {}", e.getMessage());
			}
		} else {
			logger.info("No authenticated user — returning full inventory");
		}

		List<ReceiptResponseDto> list = receiptService.getAllReceiptReport(warehouseId, isWarehouseUser);
		return ResponseEntity.ok(ApiResponse.ok("Receipts fetched successfully", list));
	}

	@GetMapping("/getReceipt/{receiptNo}")
	public ResponseEntity<ApiResponse<List<ReceiptResponseDto>>> getReceiptByReceiptNo(
			@PathVariable Long receiptNo) {
		List<ReceiptResponseDto> list = receiptService.getReceiptByReceiptNo(receiptNo);
		return ResponseEntity.ok(ApiResponse.ok("Receipt fetched successfully", list));
	}

	@GetMapping("/getReceipt")
	public ResponseEntity<ApiResponse<List<ReceiptResponseDto>>> getReceiptByPsmId(
			@RequestParam Long psmId, @RequestParam Long warehouseId) {
		List<ReceiptResponseDto> list = receiptService.getReceiptByPsmId(psmId, warehouseId);
		return ResponseEntity.ok(ApiResponse.ok("Receipt history fetched successfully", list));
	}
}
