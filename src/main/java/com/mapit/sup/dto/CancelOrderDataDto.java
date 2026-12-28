package com.mapit.sup.dto;

public class CancelOrderDataDto {
	
	private String orderId;
	
	private Long schCode;

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public Long getSchCode() {
		return schCode;
	}

	public void setSchCode(Long schCode) {
		this.schCode = schCode;
	}
}
