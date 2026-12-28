package com.mapit.sup.trade.dto;

import java.math.BigDecimal;

public class InvoiceItemDTO {

    private Long invoiceItemId;
    private Long orderItemId;
    private Long productId;
    private String productName;
    private String hindiName;
    private String productSku;
    private String hsnCode;

    private BigDecimal qty;
    private BigDecimal unitPrice;

    private BigDecimal grossAmount;
    private BigDecimal discountAmount;
    private BigDecimal taxableValue;

    private BigDecimal igstPercent;
    private BigDecimal igstAmount;

    private BigDecimal cgstPercent;
    private BigDecimal cgstAmount;

    private BigDecimal sgstPercent;
    private BigDecimal sgstAmount;

    private BigDecimal totalAmount;
    
    private Long itemStatusId;
    private String itemStatusName;

    

	

	public Long getItemStatusId() {
		return itemStatusId;
	}

	public void setItemStatusId(Long itemStatusId) {
		this.itemStatusId = itemStatusId;
	}

	public String getItemStatusName() {
		return itemStatusName;
	}

	public void setItemStatusName(String itemStatusName) {
		this.itemStatusName = itemStatusName;
	}

	public Long getInvoiceItemId() {
		return invoiceItemId;
	}

	public void setInvoiceItemId(Long invoiceItemId) {
		this.invoiceItemId = invoiceItemId;
	}

	public Long getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(Long orderItemId) {
		this.orderItemId = orderItemId;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getHindiName() {
		return hindiName;
	}

	public void setHindiName(String hindiName) {
		this.hindiName = hindiName;
	}

	public String getProductSku() {
		return productSku;
	}

	public void setProductSku(String productSku) {
		this.productSku = productSku;
	}

	public String getHsnCode() {
		return hsnCode;
	}

	public void setHsnCode(String hsnCode) {
		this.hsnCode = hsnCode;
	}

	public BigDecimal getQty() {
		return qty;
	}

	public void setQty(BigDecimal qty) {
		this.qty = qty;
	}

	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

	public BigDecimal getGrossAmount() {
		return grossAmount;
	}

	public void setGrossAmount(BigDecimal grossAmount) {
		this.grossAmount = grossAmount;
	}

	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(BigDecimal discountAmount) {
		this.discountAmount = discountAmount;
	}

	public BigDecimal getTaxableValue() {
		return taxableValue;
	}

	public void setTaxableValue(BigDecimal taxableValue) {
		this.taxableValue = taxableValue;
	}

	public BigDecimal getIgstPercent() {
		return igstPercent;
	}

	public void setIgstPercent(BigDecimal igstPercent) {
		this.igstPercent = igstPercent;
	}

	public BigDecimal getIgstAmount() {
		return igstAmount;
	}

	public void setIgstAmount(BigDecimal igstAmount) {
		this.igstAmount = igstAmount;
	}

	public BigDecimal getCgstPercent() {
		return cgstPercent;
	}

	public void setCgstPercent(BigDecimal cgstPercent) {
		this.cgstPercent = cgstPercent;
	}

	public BigDecimal getCgstAmount() {
		return cgstAmount;
	}

	public void setCgstAmount(BigDecimal cgstAmount) {
		this.cgstAmount = cgstAmount;
	}

	public BigDecimal getSgstPercent() {
		return sgstPercent;
	}

	public void setSgstPercent(BigDecimal sgstPercent) {
		this.sgstPercent = sgstPercent;
	}

	public BigDecimal getSgstAmount() {
		return sgstAmount;
	}

	public void setSgstAmount(BigDecimal sgstAmount) {
		this.sgstAmount = sgstAmount;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

    
}
