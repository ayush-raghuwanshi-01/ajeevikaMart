package com.mapit.sup.entity;

import java.io.Serializable;

public class UploadResponseDTO implements Serializable {
	private String orderId;
	private String fileName;
	private String paymentStatus;
	private int isPaymentByDistrict;

	public UploadResponseDTO(String orderId, String fileName, String paymentStatus) {
		super();
		this.orderId = orderId;
		this.fileName = fileName;
		this.paymentStatus = paymentStatus;
		this.isPaymentByDistrict = isPaymentByDistrict;
	}

	
	public int getIsPaymentByDistrict() {
		return isPaymentByDistrict;
	}


	public void setIsPaymentByDistrict(int isPaymentByDistrict) {
		this.isPaymentByDistrict = isPaymentByDistrict;
	}


	public UploadResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

}
