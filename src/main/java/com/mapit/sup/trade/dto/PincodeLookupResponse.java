package com.mapit.sup.trade.dto;

import java.util.ArrayList;
import java.util.List;

public class PincodeLookupResponse {
	private String status;
	private String message;
	private Long pincode;
	private String state;
	private String district;
	private String city;
	private Integer districtId;

	private List<PostOfficeDto> postOffices = new ArrayList<>();

	
	public Integer getDistrictId() {
		return districtId;
	}

	public void setDistrictId(Integer districtId) {
		this.districtId = districtId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Long getPincode() {
		return pincode;
	}

	public void setPincode(Long pinStr) {
		this.pincode = pinStr;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public List<PostOfficeDto> getPostOffices() { return postOffices; }
    public void setPostOffices(List<PostOfficeDto> postOffices) { this.postOffices = postOffices; }

}
