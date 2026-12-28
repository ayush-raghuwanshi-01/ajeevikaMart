package com.mapit.sup.bean;

/********************************************
@author		: Narendra Maravi
String   	: 19-NOV-2020
Class  		: PartialOrderDeliveryBean.java
*********************************************/
public class PartialOrderDeliveryBean  {
	
	private Integer index;

    private Long id;

	private String orderId;
    
	private Long deliveredQty;
	
	private Long rejectedQty;
	
	private String deliveryType;

	private Long deliveredBy;
	
	private String deliveredByName;

	private String deliveredByMobile;

    public PartialOrderDeliveryBean() {
    }

    public PartialOrderDeliveryBean(Long id) {
        this.id = id;
    }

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

	public Long getDeliveredBy() {
		return deliveredBy;
	}

	public void setDeliveredBy(Long deliveredBy) {
		this.deliveredBy = deliveredBy;
	}

	public String getDeliveredByName() {
		return deliveredByName;
	}

	public void setDeliveredByName(String deliveredByName) {
		this.deliveredByName = deliveredByName;
	}

	public String getDeliveredByMobile() {
		return deliveredByMobile;
	}

	public void setDeliveredByMobile(String deliveredByMobile) {
		this.deliveredByMobile = deliveredByMobile;
	}

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

}
