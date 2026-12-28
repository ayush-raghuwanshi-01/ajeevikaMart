package com.mapit.sup.bean;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.srlmOnWheels.dto.SamagraDetailsDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceMappingDto;

public class ServiceProviderRequestBean {

    //  USER CREDENTIALS 
//   private String username;
    private String password;

    //  BASIC INFO
    
    private String mobileNo;
 



    //  DEMOGRAPHY
//    private Long districtDemographyId;
//    private Long stateDemographyId;

 

    //  FILE UPLOAD (ID Proof / Document)
//    private MultipartFile file;

    //  SHG (optional but useful)
    private Boolean isShg;
  //  private String shgGroupCode;

    private String beneficiary;
    private String shgMemberCode;


    //  PRESENT ADDRESS
    private String pincode;
    private String postOfficeName;
    private Long presentStateId;
    private String presentStateName;
    private Long presentDistrictId;
    private String presentDistrictName;
  //  private String presentCity;
    private String fullAddress;

   

    private SamagraDetailsDto samagraDetails;

    private List<ServiceMappingDto> services;

//	public String getUsername() {
//		return username;
//	}
//
//	public void setUsername(String username) {
//		this.username = username;
//	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

//	public Long getDistrictDemographyId() {
//		return districtDemographyId;
//	}
//
//	public void setDistrictDemographyId(Long districtDemographyId) {
//		this.districtDemographyId = districtDemographyId;
//	}
//
//	public Long getStateDemographyId() {
//		return stateDemographyId;
//	}
//
//	public void setStateDemographyId(Long stateDemographyId) {
//		this.stateDemographyId = stateDemographyId;
//	}

//	public MultipartFile getFile() {
//		return file;
//	}
//
//	public void setFile(MultipartFile file) {
//		this.file = file;
//	}

	public Boolean getIsShg() {
		return isShg;
	}

	public void setIsShg(Boolean isShg) {
		this.isShg = isShg;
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

	public SamagraDetailsDto getSamagraDetails() {
		return samagraDetails;
	}

	public void setSamagraDetails(SamagraDetailsDto samagraDetails) {
		this.samagraDetails = samagraDetails;
	}

	public List<ServiceMappingDto> getServices() {
		return services;
	}

	public void setServices(List<ServiceMappingDto> services) {
		this.services = services;
	}
    
    
}
