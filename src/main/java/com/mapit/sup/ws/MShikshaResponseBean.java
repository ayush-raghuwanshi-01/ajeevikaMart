package com.mapit.sup.ws;

import java.util.List;

public class MShikshaResponseBean {


	private String statusCode;
	private String statusDesc;
	private String orderId;
	private List<SchoolOrderMShikshaBean> data;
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

	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	public List<SchoolOrderMShikshaBean> getData() {
		return data;
	}
	public void setData(List<SchoolOrderMShikshaBean> data) {
		this.data = data;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}


}
