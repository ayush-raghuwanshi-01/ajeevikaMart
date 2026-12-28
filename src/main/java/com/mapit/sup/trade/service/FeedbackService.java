package com.mapit.sup.trade.service;

import java.util.List;
import java.util.Map;

import com.mapit.sup.trade.dto.FeedbackRequestDTO;

public interface FeedbackService {

	Long submitFeedback(Long userId, FeedbackRequestDTO dto) throws Exception;
	FeedbackRequestDTO getFeedback(Long userId, Long orderItemId);


	  public List<FeedbackRequestDTO> getReviewsByProductMasterId(Long productMasterId);
	 public Map<String, Object> getReviewsWithSummary(Long productMasterId);

	 List<FeedbackRequestDTO> getReviewsByInventoryId(Long inventoryId);
	 Map<String, Object> getReviewsWithSummaryByInventoryId(Long inventoryId);
}
