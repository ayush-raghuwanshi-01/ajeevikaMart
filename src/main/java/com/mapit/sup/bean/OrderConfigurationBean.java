package com.mapit.sup.bean;

import java.math.BigDecimal;
/***********************************
@author: Narendra Maravi
String   : 14-JUL-2020
Class  : OrderConfigurationBean.java
*************************************/
public class OrderConfigurationBean {

    private Long id;

    private Long subDepartmentId;

    private BigDecimal advancePaymentPer;

    private BigDecimal intermediatePaymentPer;
    
    private BigDecimal maxOrderLimit;
    
    private BigDecimal minOrderLimit;
    
    private Long maxOrderQty;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getSubDepartmentId() {
		return subDepartmentId;
	}

	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
	}

	public BigDecimal getAdvancePaymentPer() {
		return advancePaymentPer;
	}

	public void setAdvancePaymentPer(BigDecimal advancePaymentPer) {
		this.advancePaymentPer = advancePaymentPer;
	}

	public BigDecimal getIntermediatePaymentPer() {
		return intermediatePaymentPer;
	}

	public void setIntermediatePaymentPer(BigDecimal intermediatePaymentPer) {
		this.intermediatePaymentPer = intermediatePaymentPer;
	}

	public BigDecimal getMaxOrderLimit() {
		return maxOrderLimit;
	}

	public void setMaxOrderLimit(BigDecimal maxOrderLimit) {
		this.maxOrderLimit = maxOrderLimit;
	}

	public BigDecimal getMinOrderLimit() {
		return minOrderLimit;
	}

	public void setMinOrderLimit(BigDecimal minOrderLimit) {
		this.minOrderLimit = minOrderLimit;
	}

	public Long getMaxOrderQty() {
		return maxOrderQty;
	}

	public void setMaxOrderQty(Long maxOrderQty) {
		this.maxOrderQty = maxOrderQty;
	}

}
