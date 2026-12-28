package com.mapit.sup.ws;

import java.util.List;

public class MshikshaSchoolCountResponseBean {
	
	private String statusCode;
	private String statusDesc;
	private String orderId;
	private List<SchoolCountForMshikshaBean> data;
	private String orderStatus;
	
	public String getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}
	public String getStatusDesc() {
		return statusDesc;
	}
	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public List<SchoolCountForMshikshaBean> getData() {
		return data;
	}
	public void setData(List<SchoolCountForMshikshaBean> data) {
		this.data = data;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}


}
