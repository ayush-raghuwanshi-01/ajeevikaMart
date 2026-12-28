package com.mapit.sup.trade.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.FaqRequestDTO;
import com.mapit.sup.trade.entity.Faq_master;
import com.mapit.sup.trade.service.FaqService;
import com.mapit.sup.trade.service.HomeService;

@RequestMapping("/home")
@RestController
public class HomeController {
	@Autowired
	HomeService homeService;
	@Autowired
	private FaqService faqService;

	@ResponseBody
	@GetMapping("/homeDetails")
	public ResponseEntity<ApiResponse<Map<String, Long>>> getHomeDetails() {
		return ResponseEntity.ok(ApiResponse.ok("Home details fetched successfully", homeService.getHomeDetails()));
	}

	// CREATE
	@PostMapping("/faqs")
	public ResponseEntity<ApiResponse<Faq_master>> createFaq(@RequestBody FaqRequestDTO dto) {
		return ResponseEntity.ok(ApiResponse.ok("FAQ created successfully", faqService.createFaq(dto)));
	}

	@GetMapping("/faqsall")
	public ResponseEntity<ApiResponse<List<FaqRequestDTO>>> getFaqsadmin() {
		return ResponseEntity.ok(ApiResponse.ok("FAQs fetched successfully", faqService.getFaqsadmin()));
	}
	
	@GetMapping("/faqs")
	public ResponseEntity<ApiResponse<List<FaqRequestDTO>>> getFaqs() {
		return ResponseEntity.ok(ApiResponse.ok("FAQs fetched successfully", faqService.getFaqs()));
	}

	@PutMapping("/faqs/{id}")
	public ResponseEntity<ApiResponse<Faq_master>> updateFaq(@PathVariable Long id, @RequestBody FaqRequestDTO dto) {
		return ResponseEntity.ok(ApiResponse.ok("FAQ updated successfully", faqService.updateFaq(id, dto)));
	}

	@DeleteMapping("/faqs/{id}")
	public ResponseEntity<ApiResponse<Object>> deleteFaq(@PathVariable Long id) {
		faqService.deleteFaq(id);
		return ResponseEntity.ok(ApiResponse.ok("FAQ deleted successfully", null));
	}
}
