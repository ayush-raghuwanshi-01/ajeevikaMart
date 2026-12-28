package com.mapit.sup.trade.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.order.dto.InvoiceResponseDTO;
import com.mapit.sup.trade.service.InvoiceService;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

	@Autowired
	private InvoiceService invoiceService;

//	@GetMapping("/{orderId}")
//	public InvoiceResponseDTO getInvoice(@PathVariable Long orderId) {
//		InvoiceResponseDTO dto = invoiceService.getInvoice(orderId);
//		return dto;
//	}
	
	@GetMapping("/{orderId}")
	public ResponseEntity<ApiResponse<InvoiceResponseDTO>> getInvoice(@PathVariable Long orderId) {
		InvoiceResponseDTO dto = invoiceService.getInvoice(orderId);
		return ResponseEntity.ok(new ApiResponse<>(true, "Invoice fetched successfully", dto));
	}

}
