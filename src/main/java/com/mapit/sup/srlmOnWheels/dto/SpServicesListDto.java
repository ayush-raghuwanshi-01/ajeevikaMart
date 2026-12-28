package com.mapit.sup.srlmOnWheels.dto;

import java.util.Date;

public class SpServicesListDto {


	    private Long serviceProviderServiceId;
	    private Long serviceId;
	    private String serviceName;
	    private String categoryName;
	    private String categoryNameHi;
	    private String subcategoryName;
	    private String subcategoryNameHi;
	    private Integer approvalStatusId;
	    private String approvalStatusName;
	    private Boolean isEnable;
	    private Date activationStartDate;
	    private Date activationEndDate;
	    private Double subscriptionAmount;
	    private Long serviceProviderId;
	    private String rejectRemark;
	    
	    public Long getServiceProviderId() {
			return serviceProviderId;
		}


		public String getRejectRemark() {
			return rejectRemark;
		}


		public void setRejectRemark(String rejectRemark) {
			this.rejectRemark = rejectRemark;
		}


		public void setServiceProviderId(Long serviceProviderId) {
			this.serviceProviderId = serviceProviderId;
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


		public Double getSubscriptionAmount() {
			return subscriptionAmount;
		}


		public void setSubscriptionAmount(Double subscriptionAmount) {
			this.subscriptionAmount = subscriptionAmount;
		}


		public SpServicesListDto() {
	    }

	    
	    public Long getServiceProviderServiceId() {
	        return serviceProviderServiceId;
	    }

	    public void setServiceProviderServiceId(Long serviceProviderServiceId) {
	        this.serviceProviderServiceId = serviceProviderServiceId;
	    }

	    public Long getServiceId() {
	        return serviceId;
	    }

	    public void setServiceId(Long serviceId) {
	        this.serviceId = serviceId;
	    }

	    public String getServiceName() {
	        return serviceName;
	    }

	    public void setServiceName(String serviceName) {
	        this.serviceName = serviceName;
	    }

	    public String getCategoryName() {
	        return categoryName;
	    }

	    public void setCategoryName(String categoryName) {
	        this.categoryName = categoryName;
	    }

	    public String getCategoryNameHi() {
	        return categoryNameHi;
	    }

	    public void setCategoryNameHi(String categoryNameHi) {
	        this.categoryNameHi = categoryNameHi;
	    }

	    public String getSubcategoryName() {
	        return subcategoryName;
	    }

	    public void setSubcategoryName(String subcategoryName) {
	        this.subcategoryName = subcategoryName;
	    }

	    public String getSubcategoryNameHi() {
	        return subcategoryNameHi;
	    }

	    public void setSubcategoryNameHi(String subcategoryNameHi) {
	        this.subcategoryNameHi = subcategoryNameHi;
	    }

	    public Integer getApprovalStatusId() {
	        return approvalStatusId;
	    }

	    public void setApprovalStatusId(Integer approvalStatusId) {
	        this.approvalStatusId = approvalStatusId;
	    }

	    public String getApprovalStatusName() {
	        return approvalStatusName;
	    }

	    public void setApprovalStatusName(String approvalStatusName) {
	        this.approvalStatusName = approvalStatusName;
	    }

	    public Boolean getIsEnable() {
	        return isEnable;
	    }

	    public void setIsEnable(Boolean isEnable) {
	        this.isEnable = isEnable;
	    }
	}