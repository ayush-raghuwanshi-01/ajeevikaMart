//package com.mapit.sup.trade.entity;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "tbl_cart")
//public class CartItem {
//
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
//
//	@Column(name = "user_id", nullable = false)
//	private Long userId;
//
//	@Column(name = "product_id", nullable = false)
//	private Long productId;
//
//	@Column(name = "inventory_id", nullable = false)
//	private Long inventoryId;
//
//	@Column(name = "supplier_id", nullable = false)
//	private String supplierId;
//
//	@Column(name = "quantity", nullable = false)
//	private Integer quantity;
//
//	@Column(name = "unit_price", nullable = false)
//	private BigDecimal unitPrice;
//
//	@Column(name = "total_price", nullable = false)
//	private BigDecimal totalPrice;
//
//	@Column(name = "is_active")
//	private Boolean isActive = true;
//
//	@Column(name = "created_date")
//	private LocalDateTime createdDate;
//
//	@Column(name = "modified_date")
//	private LocalDateTime modifiedDate;
//
//	@Column(name = "sku")
//	private String sku;
//
//	@Column(name = "product_name")
//	private String productName;
//
//	@Column(name = "seller_id")
//	private Long sellerId;
//
//	@Column(name = "warehouse_id")
//	private Long warehouseId;
//
//	@Column(name = "batch_no")
//	private String batchNo;
//
//	@Column(name = "expiry_date")
//	private LocalDateTime expiryDate;
//
////	@Column(name = "inventory_reservation_id")
////	private Long inventoryReservationId;
//
//	@Column(name = "product_variant_id")
//	private Long productVariantId;
//
//	// getter and setter
//	public Long getProductVariantId() {
//		return productVariantId;
//	}
//
//	public void setProductVariantId(Long productVariantId) {
//		this.productVariantId = productVariantId;
//	}
//
//	// Getters and setters
//	public Long getId() {
//		return id;
//	}
//
//	public void setId(Long id) {
//		this.id = id;
//	}
//
//	public Long getUserId() {
//		return userId;
//	}
//
//	public void setUserId(Long userId) {
//		this.userId = userId;
//	}
//
//	public Long getProductId() {
//		return productId;
//	}
//
//	public void setProductId(Long productId) {
//		this.productId = productId;
//	}
//
//	public Long getInventoryId() {
//		return inventoryId;
//	}
//
//	public void setInventoryId(Long inventoryId) {
//		this.inventoryId = inventoryId;
//	}
//
//	public String getSupplierId() {
//		return supplierId;
//	}
//
//	public void setSupplierId(String supplierId) {
//		this.supplierId = supplierId;
//	}
//
//	public Integer getQuantity() {
//		return quantity;
//	}
//
//	public void setQuantity(Integer quantity) {
//		this.quantity = quantity;
//	}
//
//	public BigDecimal getUnitPrice() {
//		return unitPrice;
//	}
//
//	public void setUnitPrice(BigDecimal unitPrice) {
//		this.unitPrice = unitPrice;
//	}
//
//	public BigDecimal getTotalPrice() {
//		return totalPrice;
//	}
//
//	public void setTotalPrice(BigDecimal totalPrice) {
//		this.totalPrice = totalPrice;
//	}
//
//	public Boolean getIsActive() {
//		return isActive;
//	}
//
//	public void setIsActive(Boolean isActive) {
//		this.isActive = isActive;
//	}
//
//	public LocalDateTime getCreatedDate() {
//		return createdDate;
//	}
//
//	public void setCreatedDate(LocalDateTime createdDate) {
//		this.createdDate = createdDate;
//	}
//
//	public LocalDateTime getModifiedDate() {
//		return modifiedDate;
//	}
//
//	public void setModifiedDate(LocalDateTime modifiedDate) {
//		this.modifiedDate = modifiedDate;
//	}
//
//	public String getSku() {
//		return sku;
//	}
//
//	public void setSku(String sku) {
//		this.sku = sku;
//	}
//
//	public String getProductName() {
//		return productName;
//	}
//
//	public void setProductName(String productName) {
//		this.productName = productName;
//	}
//
//	public Long getSellerId() {
//		return sellerId;
//	}
//
//	public void setSellerId(Long sellerId) {
//		this.sellerId = sellerId;
//	}
//
//	public Long getWarehouseId() {
//		return warehouseId;
//	}
//
//	public void setWarehouseId(Long warehouseId) {
//		this.warehouseId = warehouseId;
//	}
//
//	public String getBatchNo() {
//		return batchNo;
//	}
//
//	public void setBatchNo(String batchNo) {
//		this.batchNo = batchNo;
//	}
//
//	public LocalDateTime getExpiryDate() {
//		return expiryDate;
//	}
//
//	public void setExpiryDate(LocalDateTime expiryDate) {
//		this.expiryDate = expiryDate;
//	}
//
//}
