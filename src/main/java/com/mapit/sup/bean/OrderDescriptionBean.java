package com.mapit.sup.bean;

import java.math.BigDecimal;

import org.springframework.web.multipart.MultipartFile;
/***********************************
@author: Saba Ali Bohra
String   : 14-JUL-2020
Class  : OrderDescriptionBean.java
 *************************************/
public class OrderDescriptionBean {

	private Long id;

	private String orderId;

	private String agencyName;

	private BigDecimal perMtrSuitingCost;

	private BigDecimal perMtrShirtingCost;

	private BigDecimal suitingQuantity;

	private BigDecimal shirtingQuantity;

	private MultipartFile report;
	
    private BigDecimal extraMaterialCost;
    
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

	public String getAgencyName() {
		return agencyName;
	}

	public void setAgencyName(String agencyName) {
		this.agencyName = agencyName;
	}

	public BigDecimal getPerMtrSuitingCost() {
		return perMtrSuitingCost;
	}

	public void setPerMtrSuitingCost(BigDecimal perMtrSuitingCost) {
		this.perMtrSuitingCost = perMtrSuitingCost;
	}

	public BigDecimal getPerMtrShirtingCost() {
		return perMtrShirtingCost;
	}

	public void setPerMtrShirtingCost(BigDecimal perMtrShirtingCost) {
		this.perMtrShirtingCost = perMtrShirtingCost;
	}

	public BigDecimal getSuitingQuantity() {
		return suitingQuantity;
	}

	public void setSuitingQuantity(BigDecimal suitingQuantity) {
		this.suitingQuantity = suitingQuantity;
	}

	public BigDecimal getShirtingQuantity() {
		return shirtingQuantity;
	}

	public void setShirtingQuantity(BigDecimal shirtingQuantity) {
		this.shirtingQuantity = shirtingQuantity;
	}

	public MultipartFile getReport() {
		return report;
	}

	public void setReport(MultipartFile report) {
		this.report = report;
	}

	public BigDecimal getExtraMaterialCost() {
		return extraMaterialCost;
	}

	public void setExtraMaterialCost(BigDecimal extraMaterialCost) {
		this.extraMaterialCost = extraMaterialCost;
	}



}
