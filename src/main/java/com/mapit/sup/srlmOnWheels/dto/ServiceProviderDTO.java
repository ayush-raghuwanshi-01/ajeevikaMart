package com.mapit.sup.srlmOnWheels.dto;



import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceProviderDTO {

    private Long id;
    private Long userId;
    private String firstName;
    private String middleName;
    private String lastName;
    private String mobileNo;
    private String emailId;
    private String gender;
    private String dob;
    private String status;
    private String beneficiary;

    private String serviceName;
    private Long serviceId;
    private Double serviceCost;
    private Double gstPercent;
    private String serviceDescription;

    private String shgMemberCode;
    private Double rating;
    private Integer totalJobsCompleted;
 // ================= PERMANENT ADDRESS =================

    private String permanentHomeAddress;
    private String permanentDistrictName;
    private String permanentPincode;
    private String permanentStateName;
    
    private String pincode;
    private String postOfficeName;
    private Long presentStateId;
    private String presentStateName;
    private Long presentDistrictId;
    private String presentDistrictName;
    private String fullAddress;

    private String createdBy;

    
    private String gstinNo;
    private Boolean isMobileVerified;
    private Boolean isEmailVerified;
    private Boolean isShg;
    private String idProofPath;
    private Boolean isAvailable;

    private Boolean isApproved;
    private String approveBy;
    private String approveDate;

    private String samagraId;
  
    private String education;
    private String ekycStatus;
    
    // Financial Year
    private Long financialYearId;
    private String financialYear;
    private String fromDate;
    private String toDate;
    
    private String approvalStatus; //"PENDING" / "APPROVED" / "REJECTED"

    // REJECT REMARK
    private String rejectRemark;
    
    
    
    
    public String getMiddleName() {
		return middleName;
	}
	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}
	public String getSamagraId() {
		return samagraId;
	}
	public void setSamagraId(String samagraId) {
		this.samagraId = samagraId;
	}
	public String getEducation() {
		return education;
	}
	public void setEducation(String education) {
		this.education = education;
	}
	public String getEkycStatus() {
		return ekycStatus;
	}
	public void setEkycStatus(String ekycStatus) {
		this.ekycStatus = ekycStatus;
	}
	public String getApprovalStatus() {
		return approvalStatus;
	}
	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}
	public String getRejectRemark() {
		return rejectRemark;
	}
	public void setRejectRemark(String rejectRemark) {
		this.rejectRemark = rejectRemark;
	}
	public String getPermanentHomeAddress() {
		return permanentHomeAddress;
	}
	public void setPermanentHomeAddress(String permanentHomeAddress) {
		this.permanentHomeAddress = permanentHomeAddress;
	}
	public String getPermanentDistrictName() {
		return permanentDistrictName;
	}
	public void setPermanentDistrictName(String permanentDistrictName) {
		this.permanentDistrictName = permanentDistrictName;
	}
	public String getPermanentPincode() {
		return permanentPincode;
	}
	public void setPermanentPincode(String permanentPincode) {
		this.permanentPincode = permanentPincode;
	}
	public String getPermanentStateName() {
		return permanentStateName;
	}
	public void setPermanentStateName(String permanentStateName) {
		this.permanentStateName = permanentStateName;
	}
	public String getGstinNo() {
		return gstinNo;
	}
	public void setGstinNo(String gstinNo) {
		this.gstinNo = gstinNo;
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
	public Boolean getIsShg() {
		return isShg;
	}
	public void setIsShg(Boolean isShg) {
		this.isShg = isShg;
	}
	public String getIdProofPath() {
		return idProofPath;
	}
	public void setIdProofPath(String idProofPath) {
		this.idProofPath = idProofPath;
	}
	public Boolean getIsAvailable() {
		return isAvailable;
	}
	public void setIsAvailable(Boolean isAvailable) {
		this.isAvailable = isAvailable;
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
	public String getApproveDate() {
		return approveDate;
	}
	public void setApproveDate(String approveDate) {
		this.approveDate = approveDate;
	}
	public Long getFinancialYearId() {
		return financialYearId;
	}
	public void setFinancialYearId(Long financialYearId) {
		this.financialYearId = financialYearId;
	}
	public String getFinancialYear() {
		return financialYear;
	}
	public void setFinancialYear(String financialYear) {
		this.financialYear = financialYear;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	//
    private String createdDate;
    private String modifiedDate;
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
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getBeneficiary() {
		return beneficiary;
	}
	public void setBeneficiary(String beneficiary) {
		this.beneficiary = beneficiary;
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
	public String getServiceDescription() {
		return serviceDescription;
	}
	public void setServiceDescription(String serviceDescription) {
		this.serviceDescription = serviceDescription;
	}
	public String getShgMemberCode() {
		return shgMemberCode;
	}
	public void setShgMemberCode(String shgMemberCode) {
		this.shgMemberCode = shgMemberCode;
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
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getModifiedDate() {
		return modifiedDate;
	}
	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

   
    
    
}
