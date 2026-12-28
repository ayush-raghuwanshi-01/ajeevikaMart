package com.mapit.sup.bean;

public class GenerateSupplyOrderBean {
	
	private Long id;
	private String orderId;
	private String serverDateTime;
	private String documentType;
	private String signatureName;
	private String reason;
	private String location;
	private String unsignedBase64;
	private String signedBase64;
	private Long fileCreatorId;
	private String unsignedBase64PDF;
	private String signedBase64PDF;
	
	private String errorMessage;
	private String successMessage;
	private String number;
	String value;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getServerDateTime() {
		return serverDateTime;
	}
	public void setServerDateTime(String serverDateTime) {
		this.serverDateTime = serverDateTime;
	}
	public String getDocumentType() {
		return documentType;
	}
	public void setDocumentType(String documentType) {
		this.documentType = documentType;
	}
	public String getSignatureName() {
		return signatureName;
	}
	public void setSignatureName(String signatureName) {
		this.signatureName = signatureName;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getUnsignedBase64() {
		return unsignedBase64;
	}
	public void setUnsignedBase64(String unsignedBase64) {
		this.unsignedBase64 = unsignedBase64;
	}
	public String getSignedBase64() {
		return signedBase64;
	}
	public void setSignedBase64(String signedBase64) {
		this.signedBase64 = signedBase64;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public String getSuccessMessage() {
		return successMessage;
	}
	public void setSuccessMessage(String successMessage) {
		this.successMessage = successMessage;
	}
	public String getNumber() {
		return number;
	}
	public void setNumber(String number) {
		this.number = number;
	}
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	public String getUnsignedBase64PDF() {
		return unsignedBase64PDF;
	}
	public void setUnsignedBase64PDF(String unsignedBase64PDF) {
		this.unsignedBase64PDF = unsignedBase64PDF;
	}
	public String getSignedBase64PDF() {
		return signedBase64PDF;
	}
	public void setSignedBase64PDF(String signedBase64PDF) {
		this.signedBase64PDF = signedBase64PDF;
	}
	public Long getFileCreatorId() {
		return fileCreatorId;
	}
	public void setFileCreatorId(Long fileCreatorId) {
		this.fileCreatorId = fileCreatorId;
	}

}
