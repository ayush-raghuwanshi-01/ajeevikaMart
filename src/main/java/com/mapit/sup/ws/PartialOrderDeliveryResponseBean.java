package com.mapit.sup.ws;

/********************************************
@author		: Narendra Maravi
String   	: 19-NOV-2020
Class  		: PartialOrderDeliveryBean.java
*********************************************/
public class PartialOrderDeliveryResponseBean  {
	
	private Long deliveredQty;
	
	private Long rejectedQty;
	
	private String deliveryType;

	private String deliveredBy;

	public Long getDeliveredQty() {
		return deliveredQty;
	}

	public void setDeliveredQty(Long deliveredQty) {
		this.deliveredQty = deliveredQty;
	}

	public Long getRejectedQty() {
		return rejectedQty;
	}

	public void setRejectedQty(Long rejectedQty) {
		this.rejectedQty = rejectedQty;
	}

	public String getDeliveryType() {
		return deliveryType;
	}

	public void setDeliveryType(String deliveryType) {
		this.deliveryType = deliveryType;
	}

	public String getDeliveredBy() {
		return deliveredBy;
	}

	public void setDeliveredBy(String deliveredBy) {
		this.deliveredBy = deliveredBy;
	}
	
   
}
