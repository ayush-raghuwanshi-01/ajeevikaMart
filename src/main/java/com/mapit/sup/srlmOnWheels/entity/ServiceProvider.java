package com.mapit.sup.srlmOnWheels.entity;

import com.mapit.sup.trade.entity.FinancialYear;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tbl_service_providers")
public class ServiceProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String gstinNo;
    private String status;
    private Boolean isMobileVerified;
    private Boolean isEmailVerified;
    private String beneficiary;
    private String shgMemberCode;
    private Boolean isShg;
    private Boolean isAvailable;
    private Integer totalJobsCompleted;


    //  PRESENT ADDRESS

    private String pincode;
    private String postOfficeName;
    private Long presentStateId;
    private String presentStateName;
    private Long presentDistrictId;
    private String presentDistrictName;
    private String fullAddress;

    //  PERMANENT ADDRESS
    @Column(name = "approval_status_id")
    private Integer approvalStatusId = 1; // Default PENDING
    private String createdBy;

    @CreationTimestamp
    private LocalDateTime createdDate;

    private String modifiedBy;

    @UpdateTimestamp
    private LocalDateTime modifiedDate;

    //APPROVAL FIELD
    private Boolean isApproved;
    private String approveBy;
    private LocalDateTime approveDate;

    //Financial year
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "financial_year_id")
    private FinancialYear financialYear;

//    private String approvalStatus;
    private String mobileNo;
    private String rejectRemark;
    
    public String getMobileNo() {
		return mobileNo;
	}


    public Integer getApprovalStatusId() {
        return approvalStatusId;
    }

    public void setApprovalStatusId(Integer approvalStatusId) {
        this.approvalStatusId = approvalStatusId;
    }
	public String getRejectRemark() {
		return rejectRemark;
	}



	public void setRejectRemark(String rejectRemark) {
		this.rejectRemark = rejectRemark;
	}



	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}





	public ServiceProvider() {}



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



	public String getGstinNo() {
		return gstinNo;
	}



	public void setGstinNo(String gstinNo) {
		this.gstinNo = gstinNo;
	}



	public String getStatus() {
		return status;
	}



	public void setStatus(String status) {
		this.status = status;
	}



	public Boolean getIsMobileVerified() {
		return isMobileVerified;
	}



	public void setIsMobileVerified(Boolean isMobileVerified) {
		this.isMobileVerified = isMobileVerified;
	}



	public Boolean getIsEmailVerified() {
		return isEmailVerified;
	}



	public void setIsEmailVerified(Boolean isEmailVerified) {
		this.isEmailVerified = isEmailVerified;
	}



	public String getBeneficiary() {
		return beneficiary;
	}



	public void setBeneficiary(String beneficiary) {
		this.beneficiary = beneficiary;
	}



	public String getShgMemberCode() {
		return shgMemberCode;
	}



	public void setShgMemberCode(String shgMemberCode) {
		this.shgMemberCode = shgMemberCode;
	}



	public Boolean getIsShg() {
		return isShg;
	}



	public void setIsShg(Boolean isShg) {
		this.isShg = isShg;
	}



	public Boolean getIsAvailable() {
		return isAvailable;
	}



	public void setIsAvailable(Boolean isAvailable) {
		this.isAvailable = isAvailable;
	}



	public Integer getTotalJobsCompleted() {
		return totalJobsCompleted;
	}



	public void setTotalJobsCompleted(Integer totalJobsCompleted) {
		this.totalJobsCompleted = totalJobsCompleted;
	}



	public String getPincode() {
		return pincode;
	}



	public void setPincode(String pincode) {
		this.pincode = pincode;
	}



	public String getPostOfficeName() {
		return postOfficeName;
	}



	public void setPostOfficeName(String postOfficeName) {
		this.postOfficeName = postOfficeName;
	}



	public Long getPresentStateId() {
		return presentStateId;
	}



	public void setPresentStateId(Long presentStateId) {
		this.presentStateId = presentStateId;
	}



	public String getPresentStateName() {
		return presentStateName;
	}



	public void setPresentStateName(String presentStateName) {
		this.presentStateName = presentStateName;
	}



	public Long getPresentDistrictId() {
		return presentDistrictId;
	}



	public void setPresentDistrictId(Long presentDistrictId) {
		this.presentDistrictId = presentDistrictId;
	}



	public String getPresentDistrictName() {
		return presentDistrictName;
	}



	public void setPresentDistrictName(String presentDistrictName) {
		this.presentDistrictName = presentDistrictName;
	}



	public String getFullAddress() {
		return fullAddress;
	}



	public void setFullAddress(String fullAddress) {
		this.fullAddress = fullAddress;
	}



	public String getCreatedBy() {
		return createdBy;
	}



	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}



	public LocalDateTime getCreatedDate() {
		return createdDate;
	}



	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}



	public String getModifiedBy() {
		return modifiedBy;
	}



	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}



	public LocalDateTime getModifiedDate() {
		return modifiedDate;
	}



	public void setModifiedDate(LocalDateTime modifiedDate) {
		this.modifiedDate = modifiedDate;
	}



	public Boolean getIsApproved() {
		return isApproved;
	}



	public void setIsApproved(Boolean isApproved) {
		this.isApproved = isApproved;
	}



	public String getApproveBy() {
		return approveBy;
	}



	public void setApproveBy(String approveBy) {
		this.approveBy = approveBy;
	}



	public LocalDateTime getApproveDate() {
		return approveDate;
	}



	public void setApproveDate(LocalDateTime approveDate) {
		this.approveDate = approveDate;
	}



	public FinancialYear getFinancialYear() {
		return financialYear;
	}



	public void setFinancialYear(FinancialYear financialYear) {
		this.financialYear = financialYear;
	}

   
}