package com.mapit.sup.srlmOnWheels.dto;

import java.util.List;

public class ServiceProviderProfileUpdateRequest {

    private String mobileNo;
    private String pincode;
    private String postOfficeName;
   private Long presentStateId;
    private String presentStateName;
    private Long presentDistrictId;
    private String presentDistrictName;
    private List<ServiceUpdateDto> services;

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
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

	public List<ServiceUpdateDto> getServices() {
		return services;
	}

	public void setServices(List<ServiceUpdateDto> services) {
		this.services = services;
	}
    
}