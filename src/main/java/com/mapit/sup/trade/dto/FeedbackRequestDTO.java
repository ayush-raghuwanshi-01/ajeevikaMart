package com.mapit.sup.trade.dto;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public class FeedbackRequestDTO {
    private Long orderId;
    private Long orderItemId;
    private Long productId;
    private Long sellerId;
    private Integer rating;
    private String description;
    private MultipartFile[] images;
    private String[] imagesPath;
    
    private String UserName;
 
    private Double avgRating;
    private Long totalReviews;

    
    public String[] getImagesPath() {
		return imagesPath;
	}
	public void setImagesPath(String[] imagesPath) {
		this.imagesPath = imagesPath;
	}
	public Double getAvgRating() {
        return avgRating;
    }
    public void setAvgRating(Double avgRating) {
        this.avgRating = avgRating;
    }
    public Long getTotalReviews() {
        return totalReviews;
    }
    public void setTotalReviews(Long totalReviews) {
        this.totalReviews = totalReviews;
    }
    
    public String getUserName() {
		return UserName;
	}
	public void setUserName(String userName) {
		UserName = userName;
	}
	public Long getSellerId() {
		return sellerId;
	}
	public void setSellerId(Long sellerId) {
		this.sellerId = sellerId;
	}
	//get api used
    private List<String> images1;
    private  Long userId;
    private Long id;
	private LocalDateTime createdAt;
    
	
	
    public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}


    public List<String> getImages1() {
		return images1;
	}
	public void setImages1(List<String> images1) {
		this.images1 = images1;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}


    
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public Long getOrderItemId() {
		return orderItemId;
	}
	public void setOrderItemId(Long orderItemId) {
		this.orderItemId = orderItemId;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public Integer getRating() {
		return rating;
	}
	public void setRating(Integer rating) {
		this.rating = rating;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public MultipartFile[] getImages() {
		return images;
	}
	public void setImages(MultipartFile[] images) {
		this.images = images;
	}


    }
