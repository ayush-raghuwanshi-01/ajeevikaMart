package com.mapit.sup.trade.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "tbl_cart", indexes = { @Index(name = "idx_user_id", columnList = "user_id"),
		@Index(name = "idx_product_variant_id", columnList = "product_variant_id") })
public class CartEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "user_id", nullable = false)
	private Long userId;

	@Column(name = "product_id", nullable = false)
	private Long productId;

	@Column(name = "product_variant_id", nullable = false)
	private Long productVariantId;

	@Column(name = "supplier_id", nullable = false)
	private Long supplierId;

	@Column(name = "sku", nullable = false, length = 100)
	private String sku;

	@Column(name = "product_name", nullable = false, length = 255)
	private String productName;

	@Column(name = "warehouse_id")
	private Long warehouseId;

	@Column(name = "inventory_id")
	private Long inventoryId;

	@Column(name = "product_mapping_id")
	private Long productMappingId;

	public Long getInventoryId() {
		return inventoryId;
	}

	public void setInventoryId(Long inventoryId) {
		this.inventoryId = inventoryId;
	}

	public Long getProductMappingId() {
		return productMappingId;
	}

	public void setProductMappingId(Long productMappingId) {
		this.productMappingId = productMappingId;
	}

	@Column(name = "batch_no", length = 100)
	private String batchNo;

	@Column(name = "expiry_date")
	private LocalDate expiryDate;

//	@Column(name = "inventory_reservation_id")
//	private Long inventoryReservationId;

	@Column(name = "quantity", nullable = false)
	private Integer quantity;

	@Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
	private BigDecimal unitPrice;

	@Column(name = "total_price", nullable = false, precision = 10, scale = 2)
	private BigDecimal totalPrice;

	@Column(name = "is_active")
	private Boolean isActive = true;

	@Column(name = "status")
	private String status;

//	@Column(name = "created_date", nullable = false)
//	private LocalDateTime createdDate;
//
//	@Column(name = "modified_date")
//	private LocalDateTime modifiedDate;
	@Column(name = "created_date")
	@Temporal(TemporalType.TIMESTAMP)
	private Date createdDate;

	@Column(name = "modified_date")
	@Temporal(TemporalType.TIMESTAMP)
	private Date modifiedDate;

	// Getters and Setters

	public Long getId() {
		return id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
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

	@Override
	public String toString() {
		return "CartEntity [id=" + id + ", userId=" + userId + ", productId=" + productId + ", productVariantId="
				+ productVariantId + ", supplierId=" + supplierId + ", sku=" + sku + ", productName=" + productName
				+ ", warehouseId=" + warehouseId + ", inventoryId=" + inventoryId + ", batchNo=" + batchNo
				+ ", expiryDate=" + expiryDate + ", quantity=" + quantity + ", unitPrice=" + unitPrice + ", totalPrice="
				+ totalPrice + ", isActive=" + isActive + ", createdDate=" + createdDate + ", modifiedDate="
				+ modifiedDate + "]";
	}

}
