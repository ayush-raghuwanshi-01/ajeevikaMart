package com.mapit.sup.trade.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

public class CartItemDTO {

    // ===== CART FIELDS =====
		public Long id;
	    public Long userId;
	    public Long inventoryId;
	    public Long productId;
	    public Long productVariantId;
	    public Long supplierId;

	    public String sku;
	    public String productName;
	    public String hindiName;
	    
	    public Long warehouseId;
	    public Long productMappingId;
	    public String batchNo;
	    public LocalDate expiryDate;
	    
	    
	    public Integer quantity;

	    public BigDecimal unitPrice;
	    public BigDecimal totalPrice;
	    public Boolean isActive = true;
	    public String status;
	    public Date createdDate;
	    public Date modifiedDate;


    // ===== INVENTORY PRICE / TAX FIELDS =====
    public Double msp;
    public Double mrp;
    public Double discountAmount;

    public Double gstCgstAmount;
    public Double gstSgstAmount;
    public Double gstIgstAmount;
    public Double gstTotalAmount;
    public double salePrice;

    
    public Double getMrp() {
		return mrp;
	}
	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}
	public String imagePath;
    
    public String getImagePath() {
		return imagePath;
	}
	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
	public Long getid() {
		return id;
	}
	public void setid(Long id) {
		this.id = id;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public Long getInventoryId() {
		return inventoryId;
	}
	public void setInventoryId(Long inventoryId) {
		this.inventoryId = inventoryId;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public Long getProductVariantId() {
		return productVariantId;
	}
	public void setProductVariantId(Long productVariantId) {
		this.productVariantId = productVariantId;
	}
	public Long getSupplierId() {
		return supplierId;
	}
	public void setSupplierId(Long supplierId) {
		this.supplierId = supplierId;
	}
	public String getSku() {
		return sku;
	}
	public void setSku(String sku) {
		this.sku = sku;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public Long getWarehouseId() {
		return warehouseId;
	}
	public void setWarehouseId(Long warehouseId) {
		this.warehouseId = warehouseId;
	}
	public Long getProductMappingId() {
		return productMappingId;
	}
	public void setProductMappingId(Long productMappingId) {
		this.productMappingId = productMappingId;
	}
	public String getBatchNo() {
		return batchNo;
	}
	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}
	public LocalDate getExpiryDate() {
		return expiryDate;
	}
	public void setExpiryDate(LocalDate expiryDate) {
		this.expiryDate = expiryDate;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public BigDecimal getUnitPrice() {
		return unitPrice;
	}
	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}
	public BigDecimal getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(BigDecimal totalPrice) {
		this.totalPrice = totalPrice;
	}
	public Boolean getIsActive() {
		return isActive;
	}
	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	public Date getModifiedDate() {
		return modifiedDate;
	}
	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public Double getMsp() {
		return msp;
	}
	public void setMsp(Double msp) {
		this.msp = msp;
	}
	public Double getDiscountAmount() {
		return discountAmount;
	}
	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}
	public Double getGstCgstAmount() {
		return gstCgstAmount;
	}
	public void setGstCgstAmount(Double gstCgstAmount) {
		this.gstCgstAmount = gstCgstAmount;
	}
	public Double getGstSgstAmount() {
		return gstSgstAmount;
	}
	public void setGstSgstAmount(Double gstSgstAmount) {
		this.gstSgstAmount = gstSgstAmount;
	}
	public Double getGstIgstAmount() {
		return gstIgstAmount;
	}
	public void setGstIgstAmount(Double gstIgstAmount) {
		this.gstIgstAmount = gstIgstAmount;
	}
	public Double getGstTotalAmount() {
		return gstTotalAmount;
	}
	public void setGstTotalAmount(Double gstTotalAmount) {
		this.gstTotalAmount = gstTotalAmount;
	}
	public double getsalePrice() {
		return salePrice;
	}
	public void setsalePrice(double sellPrice) {
		this.salePrice = sellPrice;
	}
    
    
    
}
