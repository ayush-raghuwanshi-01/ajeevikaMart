package com.mapit.sup.ws;

import java.util.List;
import java.util.Map;

public class ResponseBean {

	private String statusCode;
	private String statusDesc;
	private String orderId;
	private List<SchoolOrderResponseBean> data;
	private List<PartialOrderDeliveryBeanMShiksha> responseData;
	private String orderStatus;
	private Map<String, String> deliveryData;

	public List<PartialOrderDeliveryBeanMShiksha> getResponseData() {
		return responseData;
	}

	public void setResponseData(List<PartialOrderDeliveryBeanMShiksha> responseData) {
		this.responseData = responseData;
	}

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

	public Map<String, String> getDeliveryData() {
		return deliveryData;
	}

	public void setDeliveryData(Map<String, String> deliveryData) {
		this.deliveryData = deliveryData;
	}

	public List<SchoolOrderResponseBean> getData() {
		return data;
	}

	public void setData(List<SchoolOrderResponseBean> data) {
		this.data = data;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

}
