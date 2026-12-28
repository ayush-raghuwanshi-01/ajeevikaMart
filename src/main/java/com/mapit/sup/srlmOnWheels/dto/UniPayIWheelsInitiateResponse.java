package com.mapit.sup.srlmOnWheels.dto;

public class UniPayIWheelsInitiateResponse {
	private String actionUrl;
	private String encRequest;
	private String serviceKey;
	private String applicationRefNumber;

	private String serviceProviderServiceId;
	private boolean status;
	private String message;
	
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getServiceProviderServiceId() {
		return serviceProviderServiceId;
	}
	public void setServiceProviderServiceId(String serviceProviderServiceId) {
		this.serviceProviderServiceId = serviceProviderServiceId;
	}
	public String getActionUrl() {
		return actionUrl;
	}
	public void setActionUrl(String actionUrl) {
		this.actionUrl = actionUrl;
	}
	public String getEncRequest() {
		return encRequest;
	}
	public void setEncRequest(String encRequest) {
		this.encRequest = encRequest;
	}
	public String getServiceKey() {
		return serviceKey;
	}
	public void setServiceKey(String serviceKey) {
		this.serviceKey = serviceKey;
	}
	public String getApplicationRefNumber() {
		return applicationRefNumber;
	}
	public void setApplicationRefNumber(String applicationRefNumber) {
		this.applicationRefNumber = applicationRefNumber;
	}

}
