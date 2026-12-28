package com.mapit.sup.bean;

public class RequestOrderBean {

	private Long sessionId;
	private int  isUrban;// Rural-0 && Urban-1
	private String district;
	private Long orderStatus;

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}

 

	public int getIsUrban() {
		return isUrban;
	}

	public void setIsUrban(int isUrban) {
		this.isUrban = isUrban;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public Long getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(Long orderStatus) {
		this.orderStatus = orderStatus;
	}

	 
	 

}
