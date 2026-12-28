package com.mapit.sup.srlmOnWheels.entity;


import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "tbl_service_provider_services")
public class ServiceProviderServices {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "service_provider_id", referencedColumnName = "id")
    private ServiceProvider serviceProvider;

    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "category_id")
    private Long categoryId;

    @Column(name = "subcategory_id")
    private Long subcategoryId;

    @Column(name = "service_description", length = 500)
    private String serviceDescription;

    @Column(name = "service_cost")
    private Double serviceCost;

    @Column(name = "gst_percent")
    private Double gstPercent;

    @Column(name = "rating")
    private Double rating;

    @Column(name = "total_jobs_completed")
    private Integer totalJobsCompleted;

    @Column(name = "document_path")
    private String documentPath;

    @Column(name = "is_enable")
    private Boolean isEnable;

    @Column(name = "subscription_amount")
    private Double subscriptionAmount;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "activation_start_date")
    private Date activationStartDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "activation_end_date")
    private Date activationEndDate;


    @Column(name = "reject_remark")
    private String rejectRemark;
    @Column(name = "approval_status_id")
    private Integer approvalStatusId = 1; // Default PENDING

    public Integer getApprovalStatusId() {
        return approvalStatusId;
    }

    public void setApprovalStatusId(Integer approvalStatusId) {
        this.approvalStatusId = approvalStatusId;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ServiceProvider getServiceProvider() {
		return serviceProvider;
	}

	public void setServiceProvider(ServiceProvider serviceProvider) {
		this.serviceProvider = serviceProvider;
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

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public Integer getTotalJobsCompleted() {
		return totalJobsCompleted;
	}

	public void setTotalJobsCompleted(Integer totalJobsCompleted) {
		this.totalJobsCompleted = totalJobsCompleted;
	}

	public String getDocumentPath() {
		return documentPath;
	}

	public void setDocumentPath(String documentPath) {
		this.documentPath = documentPath;
	}

	public Boolean getIsEnable() {
		return isEnable;
	}

	public void setIsEnable(Boolean isEnable) {
		this.isEnable = isEnable;
	}

	public Double getSubscriptionAmount() {
		return subscriptionAmount;
	}

	public void setSubscriptionAmount(Double subscriptionAmount) {
		this.subscriptionAmount = subscriptionAmount;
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



	public String getRejectRemark() {
		return rejectRemark;
	}

	public void setRejectRemark(String rejectRemark) {
		this.rejectRemark = rejectRemark;
	}


    
}
