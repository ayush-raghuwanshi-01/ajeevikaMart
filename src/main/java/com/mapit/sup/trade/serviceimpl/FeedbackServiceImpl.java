package com.mapit.sup.trade.serviceimpl;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.entity.SrlmSHG;
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.SrlmSHGRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.trade.dto.FeedbackRequestDTO;
import com.mapit.sup.trade.entity.Inventory;
import com.mapit.sup.trade.entity.Order;
import com.mapit.sup.trade.entity.OrderItem;
import com.mapit.sup.trade.entity.ProductFeedback;
import com.mapit.sup.trade.repository.InventoryRepository;
import com.mapit.sup.trade.repository.OrderItemRepository;
import com.mapit.sup.trade.repository.OrderRepository;
import com.mapit.sup.trade.repository.ProductFeedbackRepository;
import com.mapit.sup.trade.service.FeedbackService;

@Service
public class FeedbackServiceImpl implements FeedbackService {

	@Autowired
	private ProductFeedbackRepository feedbackRepository;

	@Value("${feedback.images.upload-dir}")
	private String feedbackImageProperties;

	@Autowired
	UserRepository userRepo;

	@Autowired
	InventoryRepository InventoryRepo;

	@Autowired
	OrderItemRepository orderItemRepo;

	@Autowired
	OrderRepository orderRepo;

	@Autowired
	SrlmSHGRepository srlmSHGRepo;

	@Override
	public Long submitFeedback(Long userId, FeedbackRequestDTO dto) throws Exception {

		// Rating validation
		if (dto.getRating() == null || dto.getRating() < 1 || dto.getRating() > 5) {
			throw new IllegalArgumentException("Rating must be between 1 and 5");
		}

		MultipartFile[] images = dto.getImages();
		if (images != null) {

			if (images.length > 5) {
				throw new IllegalArgumentException("Maximum 5 images allowed");
			}

			for (MultipartFile file : images) {
				if (file.getSize() > (2 * 1024 * 1024)) { // 2MB
					throw new IllegalArgumentException(
							"Image '" + file.getOriginalFilename() + "' size must be less than 2MB");
				}

			}
		}

		// User
		Optional<Users> o = userRepo.findById(userId);
		Users user = null;
		if(o.isPresent()) {
			user = o.get();
		}
		if (user == null) {
			throw new IllegalArgumentException("User not found");
		}

		OrderItem orderItem = orderItemRepo.findById(dto.getOrderItemId()).orElse(null);
		if (orderItem == null) {
			throw new IllegalArgumentException("Order item not found");
		}

		Order order = orderItem.getOrder();
		if (order == null) {
			throw new IllegalArgumentException("Order not found for order item");
		}

		Long inventoryId = orderItem.getInventoryId();
//		Inventory inventory = InventoryRepo.findOne(inventoryId);
		Inventory inventory = InventoryRepo.findById(inventoryId).orElse(null);
		if (inventory == null) {
			throw new IllegalArgumentException("Inventory not found for order item");
		}

        Long sellerId = order.getSellerId(); // preferred
        if (sellerId == null) {
        	sellerId = orderItem.getSellerId();
        }
        
        if(sellerId == null) {
            throw new IllegalArgumentException("Seller not found in order");
        }
     
        //SrlmSHG srlmSHG = srlmSHGRepo.findById(sellerId).orElse(null);
        SrlmSHG srlmSHG = srlmSHGRepo.findByShgGroupCode(String.valueOf(sellerId));
          
        
        if (srlmSHG == null) {
            throw new IllegalArgumentException("Seller not foundss");
        }

		ProductFeedback feedback = feedbackRepository
				.findByUser_IdAndOrderItem_OrderItemId(userId, dto.getOrderItemId()).orElse(new ProductFeedback());

		feedback.setUser(user);
		feedback.setOrder(order);
		feedback.setOrderItem(orderItem);
		feedback.setInventory(inventory);
        feedback.setSrlmSHG(srlmSHG);
		feedback.setRating(dto.getRating());
		feedback.setDescription(dto.getDescription());

		String uploadDir = feedbackImageProperties;
//        File dir = new File(uploadDir);
//        if (!dir.exists()) dir.mkdirs();

		File dir = new File(uploadDir);
		if (!dir.exists()) {
			boolean created = dir.mkdirs();
			if (!created) {
				System.err.println("ERROR: Could not create directory for feedback images: " + uploadDir);
				throw new IOException("Could not create directory: " + uploadDir);
			}
		}

		String[] imageNames = { feedback.getImage_1(), feedback.getImage_2(), feedback.getImage_3(),
				feedback.getImage_4(), feedback.getImage_5() };

		if (images != null) {
			for (int i = 0; i < images.length; i++) {
				MultipartFile file = images[i];
				if (!file.isEmpty()) {
					// Agar purani image exist karti hai, to delete karn he
					String oldImageName = imageNames[i];
					if (oldImageName != null) {
						File oldFile = new File(dir, oldImageName);
						if (oldFile.exists()) {
							boolean deleted = oldFile.delete();
							if (!deleted) {
								System.out.println("Warning: Could not delete old image file " + oldImageName);
							}
						}
					}

					// Nayi image save karo
//					String ext = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf('.'));
//					String fileName = "feedback_" + UUID.randomUUID() + ext;
//					file.transferTo(new File(dir, fileName));
//					imageNames[i] = fileName;
					
					// Nayi image save karo (inventory jaisa)
					String originalName = file.getOriginalFilename();
					String ext = ".jpg";
					if (originalName != null && originalName.contains(".")) {
					    ext = originalName.substring(originalName.lastIndexOf('.'));
					}

					// slot based name : image1.jpg ... image5.jpg
					String fileName = "image" + (i + 1) + ext;

					// dir already File hai, usi ko Path me convert
					Path target = dir.toPath().resolve(fileName);

					try {
					    Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
					} catch (IOException e) {
					    throw new RuntimeException("Failed to save feedback image " + fileName, e);
					}

					// DB me sirf file name rakh raha (jaise abhi hai)
					imageNames[i] = fileName;

					
				}
			}
		}

		feedback.setImage_1(imageNames[0]);
		feedback.setImage_2(imageNames[1]);
		feedback.setImage_3(imageNames[2]);
		feedback.setImage_4(imageNames[3]);
		feedback.setImage_5(imageNames[4]);

		ProductFeedback saved = feedbackRepository.save(feedback);
		return saved.getId();
	}

	@Override
	public FeedbackRequestDTO getFeedback(Long userId, Long orderItemId) {

		ProductFeedback feedback = feedbackRepository.findByUser_IdAndOrderItem_OrderItemId(userId, orderItemId)
				.orElse(null);

		if (feedback == null) {
			return null;
		}

		FeedbackRequestDTO dto = new FeedbackRequestDTO();

		dto.setId(feedback.getId());
		dto.setUserId(feedback.getUser().getId());
		dto.setOrderId(feedback.getOrder().getOrderId());
		dto.setOrderItemId(feedback.getOrderItem().getOrderItemId());
		dto.setProductId(feedback.getInventory().getProductMasterId());

		dto.setRating(feedback.getRating());
		dto.setDescription(feedback.getDescription());
		dto.setCreatedAt(feedback.getCreatedAt());

		// images list
		List<String> images = new ArrayList<>();
		if (feedback.getImage_1() != null)
			images.add("feedback-images/" + feedback.getImage_1());
		if (feedback.getImage_2() != null)
			images.add("feedback-images/" + feedback.getImage_2());
		if (feedback.getImage_3() != null)
			images.add("feedback-images/" + feedback.getImage_3());
		if (feedback.getImage_4() != null)
			images.add("feedback-images/" + feedback.getImage_4());
		if (feedback.getImage_5() != null)
			images.add("feedback-images/" + feedback.getImage_5());

		dto.setImages1(images);

		return dto;
	}

	@Override
	public List<FeedbackRequestDTO> getReviewsByProductMasterId(Long productMasterId) {
		List<ProductFeedback> feedbacks = feedbackRepository.findByProductMasterId(productMasterId);

		List<FeedbackRequestDTO> list = new ArrayList<>();

		for (ProductFeedback f : feedbacks) {
			FeedbackRequestDTO dto = new FeedbackRequestDTO();

			dto.setId(f.getId());
			dto.setProductId(f.getInventory().getId()); // Inventory id, you can also set productMasterId separately if
														// needed
			dto.setUserName(f.getUser().getName());
			dto.setRating(f.getRating() != null ? f.getRating() : 0);
			dto.setDescription(f.getDescription());

			List<String> images = new ArrayList<>();
			if (f.getImage_1() != null && !f.getImage_1().isEmpty())
				images.add("/feedback-images/" + f.getImage_1());
			if (f.getImage_2() != null && !f.getImage_2().isEmpty())
				images.add("/feedback-images/" + f.getImage_2());
			if (f.getImage_3() != null && !f.getImage_3().isEmpty())
				images.add("/feedback-images/" + f.getImage_3());
			if (f.getImage_4() != null && !f.getImage_4().isEmpty())
				images.add("/feedback-images/" + f.getImage_4());
			if (f.getImage_5() != null && !f.getImage_5().isEmpty())
				images.add("/feedback-images/" + f.getImage_5());
			dto.setImages1(images);

			dto.setCreatedAt(f.getCreatedAt());

			list.add(dto);
		}

		return list;
	}

	@Override
	public Map<String, Object> getReviewsWithSummary(Long productMasterId) {

		List<FeedbackRequestDTO> reviews = getReviewsByProductMasterId(productMasterId);

		double avgRating = reviews.stream().filter(r -> r.getRating() != null).mapToInt(FeedbackRequestDTO::getRating)
				.average().orElse(0.0);

		Map<String, Object> response = new LinkedHashMap<>();

		response.put("avgRating", Math.round(avgRating * 10.0) / 10.0);
		response.put("totalReviews", reviews.size());
		response.put("reviews", reviews);

		return response;
	}

	@Override
	public List<FeedbackRequestDTO> getReviewsByInventoryId(Long inventoryId) {
		List<ProductFeedback> feedbacks = feedbackRepository.findByInventory_Id(inventoryId);
		List<FeedbackRequestDTO> list = new ArrayList<>();

		for (ProductFeedback f : feedbacks) {
			FeedbackRequestDTO dto = new FeedbackRequestDTO();
			dto.setId(f.getId());
			dto.setProductId(f.getInventory() != null ? f.getInventory().getId() : null);
			dto.setUserName(f.getUser() != null ? f.getUser().getName() : "Verified Buyer");
			dto.setRating(f.getRating() != null ? f.getRating() : 0);
			dto.setDescription(f.getDescription());

			List<String> images = new ArrayList<>();
			if (f.getImage_1() != null && !f.getImage_1().isEmpty())
				images.add("/feedback-images/" + f.getImage_1());
			if (f.getImage_2() != null && !f.getImage_2().isEmpty())
				images.add("/feedback-images/" + f.getImage_2());
			if (f.getImage_3() != null && !f.getImage_3().isEmpty())
				images.add("/feedback-images/" + f.getImage_3());
			if (f.getImage_4() != null && !f.getImage_4().isEmpty())
				images.add("/feedback-images/" + f.getImage_4());
			if (f.getImage_5() != null && !f.getImage_5().isEmpty())
				images.add("/feedback-images/" + f.getImage_5());
			dto.setImages1(images);
			dto.setCreatedAt(f.getCreatedAt());
			list.add(dto);
		}
		return list;
	}

	@Override
	public Map<String, Object> getReviewsWithSummaryByInventoryId(Long inventoryId) {
		List<FeedbackRequestDTO> reviews = getReviewsByInventoryId(inventoryId);

		double avgRating = reviews.stream().filter(r -> r.getRating() != null).mapToInt(FeedbackRequestDTO::getRating)
				.average().orElse(0.0);

		Map<String, Object> response = new LinkedHashMap<>();
		response.put("avgRating", Math.round(avgRating * 10.0) / 10.0);
		response.put("totalReviews", reviews.size());
		response.put("reviews", reviews);
		return response;
	}

}
