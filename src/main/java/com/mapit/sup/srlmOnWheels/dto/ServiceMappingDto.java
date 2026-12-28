package com.mapit.sup.srlmOnWheels.dto;

import java.util.Date;

public class ServiceMappingDto {

	
	private Long providerServiceId;
	    private Long serviceId;

	    private Long categoryId;

	    private Long subcategoryId;

	    private String serviceDescription;

	    private Double serviceCost;

	    private Double gstPercent;

	    private String documentPath;

	    private Double subscriptionAmount;

	    private String serviceName;
	    
	    private Double rating;
	    private Integer totalJobsCompleted;

	    private Boolean isEnable;

	    private Date activationStartDate;
	    private Date activationEndDate;

	    
	    
	

		public Double getRating() {
			return rating;
		}

		public void setRating(Double rating) {
			this.rating = rating;
		}

		public Integer getTotalJobsCompleted() {
			return totalJobsCompleted;
		}

		public Long getProviderServiceId() {
			return providerServiceId;
		}

		public void setProviderServiceId(Long providerServiceId) {
			this.providerServiceId = providerServiceId;
		}

		public void setTotalJobsCompleted(Integer totalJobsCompleted) {
			this.totalJobsCompleted = totalJobsCompleted;
		}

		public Boolean getIsEnable() {
			return isEnable;
		}

		public void setIsEnable(Boolean isEnable) {
			this.isEnable = isEnable;
		}

		public Date getActivationStartDate() {
			return activationStartDate;
		}

		public void setActivationStartDate(Date activationStartDate) {
			this.activationStartDate = activationStartDate;
		}

		public Date getActivationEndDate() {
			return activationEndDate;
		}

		public void setActivationEndDate(Date activationEndDate) {
			this.activationEndDate = activationEndDate;
		}

		public String getServiceName() {
	        return serviceName;
	    }

	    public void setServiceName(String serviceName) {
	        this.serviceName = serviceName;
	    }
	    
		public Long getServiceId() {
			return serviceId;
		}

		public void setServiceId(Long serviceId) {
			this.serviceId = serviceId;
		}

		public Long getCategoryId() {
			return categoryId;
		}

		public void setCategoryId(Long categoryId) {
			this.categoryId = categoryId;
		}

		public Long getSubcategoryId() {
			return subcategoryId;
		}

		public void setSubcategoryId(Long subcategoryId) {
			this.subcategoryId = subcategoryId;
		}

		public String getServiceDescription() {
			return serviceDescription;
		}

		public void setServiceDescription(String serviceDescription) {
			this.serviceDescription = serviceDescription;
		}

		public Double getServiceCost() {
			return serviceCost;
		}

		public void setServiceCost(Double serviceCost) {
			this.serviceCost = serviceCost;
		}

		public Double getGstPercent() {
			return gstPercent;
		}

		public void setGstPercent(Double gstPercent) {
			this.gstPercent = gstPercent;
		}

		public String getDocumentPath() {
			return documentPath;
		}

		public void setDocumentPath(String documentPath) {
			this.documentPath = documentPath;
		}

		public Double getSubscriptionAmount() {
			return subscriptionAmount;
		}

		public void setSubscriptionAmount(Double subscriptionAmount) {
			this.subscriptionAmount = subscriptionAmount;
		}

	    // getters setters
	    
	    
	}
