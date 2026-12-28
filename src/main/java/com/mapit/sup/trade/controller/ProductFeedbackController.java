package com.mapit.sup.trade.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.FeedbackRequestDTO;
import com.mapit.sup.trade.entity.ProductFeedback;
import com.mapit.sup.trade.repository.ProductFeedbackRepository;
import com.mapit.sup.trade.service.FeedbackService;
import com.mapit.sup.util.SUPUtil;

@RestController
@RequestMapping("/feedback")
public class ProductFeedbackController {

	@Autowired
	private FeedbackService feedbackService;

	@Autowired
	ProductFeedbackRepository feedbackRepository;

	@Autowired
	private UserRepository userRepository;
	
	@Value("${feedback.images.upload-dir}")
	private String feedbackBaseUrl;

	@PostMapping("/submitFeedback")
	public ResponseEntity<ApiResponse<FeedbackRequestDTO>> submitFeedback(
			@ModelAttribute FeedbackRequestDTO dto) {
		User user = SUPUtil.getUserDetail();
		Long userId1 = null;

		if (user != null && user.getUsername() != null) {
			Users user1 = userRepository.findByUsername(user.getUsername());
			if (user1 != null) {
				userId1 = user1.getId();
			}
		}

		try {
			Long feedbackId = feedbackService.submitFeedback(userId1, dto);
			Optional<ProductFeedback> o = feedbackRepository.findById(feedbackId);

			FeedbackRequestDTO response = new FeedbackRequestDTO();
			if (o.isPresent()) {
				ProductFeedback saved = o.get();
				response.setId(saved.getId());
				response.setUserId(userId1);
				response.setCreatedAt(saved.getCreatedAt());
				response.setRating(saved.getRating());
				response.setDescription(saved.getDescription());
				List<String> imageUrls = new ArrayList<>();
				if (saved.getImage_1() != null) {
					imageUrls.add("feedback-images/" + saved.getImage_1());
				}
				if (saved.getImage_2() != null) {
					imageUrls.add("feedback-images/" + saved.getImage_2());
				}
				response.setImages1(imageUrls);
			}

			return ResponseEntity.ok(ApiResponse.ok("Feedback submitted successfully", response));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(ApiResponse.fail(e.getMessage()));
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).body(ApiResponse.fail("Server error"));
		}
	}

	@GetMapping("/order-item/{orderItemId}")
	public ResponseEntity<ApiResponse<FeedbackRequestDTO>> getFeedback(@PathVariable Long orderItemId) {
	    User user = SUPUtil.getUserDetail();
	    Long userId1 = null;

	    if (user != null && user.getUsername() != null) {
	        Users user1 = userRepository.findByUsername(user.getUsername());
	        if (user1 != null) {
	            userId1 = user1.getId();
	        }
	    }

	    FeedbackRequestDTO feedbackDto = feedbackService.getFeedback(userId1, orderItemId);
	    if (feedbackDto != null) {
	        return ResponseEntity.ok(ApiResponse.ok("Feedback fetched successfully", feedbackDto));
	    }
	    return ResponseEntity.ok(ApiResponse.ok("No feedback submitted yet for this order item", null));
	}

	@GetMapping("/product/review/{productMasterId}")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getProductReviews(@PathVariable Long productMasterId) {
		return ResponseEntity.ok(ApiResponse.ok("Reviews fetched successfully",
				feedbackService.getReviewsWithSummary(productMasterId)));
	}

	@GetMapping("/inventory/review/{inventoryId}")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getInventoryReviews(@PathVariable Long inventoryId) {
		return ResponseEntity.ok(ApiResponse.ok("Reviews fetched successfully",
				feedbackService.getReviewsWithSummaryByInventoryId(inventoryId)));
	}

}
