package com.mapit.sup.trade.bean;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.mapit.sup.entity.Users;

public class CustomerBean {

	private Long id;
	private Users users;
	private String username;
	private Long districtDemographyId;
	private Long stateDemographyId;
	private String firstName;
	private String lastName;
	private String gender;
	private Date dob;
	private String gstinNo;

	@JsonProperty("email")
	private String emailId;

	@JsonProperty("mobile")
	private String mobileNo;
	private String password;
	private String customerType;
	private String status;
	private Boolean isEmailVerified;
	private Boolean isMobileVerified;
	private Boolean isApproved;
	private Date approveDate;
	private String approveBy;
	private Boolean isMobileFound;
	private Boolean isEmailFound;

	private Address address;

//    // Present Address
//    @JsonProperty("mobile")
//    private Long presentStateId;
//    
//    @JsonProperty("city")
//    private Long presentDistrictId;
//    
//    @JsonProperty("city")
//    private String presentCity;
//    
//    @JsonProperty("pinCode")
//    private String presentPinCode;
//    
//    @JsonProperty("fullAddress")
//    private String presentFullAddress;
//
//    // Permanent Address
//    private Long permanentStateId;
//    private Long permanentDistrictId;
//    private String permanentCity;
//    private String permanentPinCode;
//    
//    private String permanentFullAddress;

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	private String formData;
	private String otp;
	private Long index;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Users getUsers() {
		return users;
	}

	public void setUsers(Users users) {
		this.users = users;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Long getDistrictDemographyId() {
		return districtDemographyId;
	}

	public void setDistrictDemographyId(Long districtDemographyId) {
		this.districtDemographyId = districtDemographyId;
	}

	public Long getStateDemographyId() {
		return stateDemographyId;
	}

	public void setStateDemographyId(Long stateDemographyId) {
		this.stateDemographyId = stateDemographyId;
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

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getGstinNo() {
		return gstinNo;
	}

	public void setGstinNo(String gstinNo) {
		this.gstinNo = gstinNo;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getCustomerType() {
		return customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Boolean getIsEmailVerified() {
		return isEmailVerified;
	}

	public void setIsEmailVerified(Boolean isEmailVerified) {
		this.isEmailVerified = isEmailVerified;
	}

	public Boolean getIsMobileVerified() {
		return isMobileVerified;
	}

	public void setIsMobileVerified(Boolean isMobileVerified) {
		this.isMobileVerified = isMobileVerified;
	}

	public Boolean getIsApproved() {
		return isApproved;
	}

	public void setIsApproved(Boolean isApproved) {
		this.isApproved = isApproved;
	}

	public Date getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(Date approveDate) {
		this.approveDate = approveDate;
	}

	public String getApproveBy() {
		return approveBy;
	}

	public void setApproveBy(String approveBy) {
		this.approveBy = approveBy;
	}

	public Boolean getIsMobileFound() {
		return isMobileFound;
	}

	public void setIsMobileFound(Boolean isMobileFound) {
		this.isMobileFound = isMobileFound;
	}

	public Boolean getIsEmailFound() {
		return isEmailFound;
	}

	public void setIsEmailFound(Boolean isEmailFound) {
		this.isEmailFound = isEmailFound;
	}

	public String getFormData() {
		return formData;
	}

	public void setFormData(String formData) {
		this.formData = formData;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public Long getIndex() {
		return index;
	}

	public void setIndex(Long index) {
		this.index = index;
	}

}