package com.mapit.sup.trade.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.CustomerAddressDto;
import com.mapit.sup.trade.dto.CustomerAddressResponseDto;
import com.mapit.sup.trade.service.CustomerAddressService;

@RequestMapping("/api/customerAddress")
@RestController
public class CustomerAddressController {

	@Autowired
	CustomerAddressService customerAddressService;
	
	@GetMapping("/getCustomerAddresses")
	public ResponseEntity<ApiResponse<List<CustomerAddressResponseDto>>> getAddresses(
			@RequestParam Long userId) {
		List<CustomerAddressResponseDto> list = customerAddressService.getAddressesByUserId(userId);
		return ResponseEntity.ok(ApiResponse.ok("Addresses fetched successfully", list));
	}
	
	@PostMapping("/addCustomerAddress")
	public ResponseEntity<ApiResponse<CustomerAddressDto>> saveNewAddress(
			@RequestBody CustomerAddressDto cutoAddress) {
		CustomerAddressDto saved = customerAddressService.saveNewAddress(cutoAddress);
		return ResponseEntity.ok(ApiResponse.ok("Address added successfully", saved));
	}
	
	@PutMapping("/deleteCustomerAddress/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteCustomerAddress(@PathVariable Long id) {
		// return customerAddressService.deleteCustomerAddress(id);
		String result = customerAddressService.deleteCustomerAddress(id);
		if ("Address not found".equalsIgnoreCase(result)) {
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, "Address not found", null));
		}
		// old: "address inactivated successfully"
		return ResponseEntity.ok(new ApiResponse<>(true, "Address deleted successfully", null));
	}
	
}
