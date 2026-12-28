package com.mapit.sup.trade.entity;

import java.io.Serializable;

import com.mapit.sup.entity.Auditable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_inventory")
public class Inventory extends Auditable implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "warehouse_id", nullable = false)
	private Long warehouseId;

	@Column(name = "product_mapping_id")
	private Long productMappingId;

	@Column(name = "product_master_id")
	private Long productMasterId;

	@Column(name = "category_id")
	private Long categoryId;

	@Column(name = "sub_category_id")
	private Long subCategoryId;

	@Column(name = "supplier_id", length = 255)
	private String supplierId;

	@Column(name = "supplier_entity_type", length = 1)
	private String supplierEntityType; // S=SHG, V=Vendor etc.

	@Column(name = "uom_id")
	private Long uomId;

	@Column(name = "batch_no", length = 255)
	private String batchNo;

	@Column(name = "hsn_code", length = 100)
	private String hsnCode;

	@Column(name = "gst_sgst_percent")
	private Double gstSgstPercent;

	@Column(name = "gst_cgst_percent")
	private Double gstCgstPercent;
	@Column(name = "gst_igst_percent")
	private Double gstIgstPercent;

	@Column(name = "mrp")
	private Double mrp;
	
	private Double msp;
	@Column(name = "sale_price")
	private Double salePrice;

	@Column(name = "discount_percent")
	private Double discountPercent;

	@Column(name = "quantity_total")
	private Double quantityTotal = 0d;
	
	@Column(name = "minimum_quantity")
	public Long minQuantity;
	
	@Column(name = "maximum_quantity")
	public Long maxQuantity;

	@Column(name = "quantity_reserved")
	private Double quantityReserved = 0d;

	@Column(name = "quantity_available")// insertable = false, updatable = false)
	private Double quantityAvailable;

	@Column(name = "is_enabled")
	private Byte isEnabled = 1;

	@Column(name = "is_out_of_stock")
	private Byte isOutOfStock = 0;

	@Column(name = "created_by", length = 255)
	private String createdBy;

//	@Temporal(TemporalType.TIMESTAMP)
//	@Column(name = "created_date", nullable = false)
//	private Date createdDate;

	@Column(name = "modified_by", length = 255)
	private String modifiedBy;

//	@Temporal(TemporalType.TIMESTAMP)
//	@Column(name = "modified_date")
//	private Date modifiedDate;
	
	@Column(name = "image_url_1")
	private String imageUrl1;

	@Column(name = "image_url_2")
	private String imageUrl2;

	@Column(name = "image_url_3")
	private String imageUrl3;

	@Column(name = "image_url_4")
	private String imageUrl4;

	@Column(name = "image_url_5")
	private String imageUrl5;
	
    @ManyToOne//(fetch = FetchType.LAZY)
    @JoinColumn(name = "financial_year_id")
    private FinancialYear financialYear;
    
    @Column(name = "gst_cgst_amount")
    private Double gstCgstAmount;

    @Column(name = "gst_sgst_amount")
    private Double gstSgstAmount;

    @Column(name = "gst_igst_amount")
    private Double gstIgstAmount;

    @Column(name = "gst_total_amount")
    private Double gstTotalAmount;

    @Column(name = "discount_amount")
    private Double discountAmount;

    @Column(name = "package_length")
    private Double packageLength;

    @Column(name = "package_width")
    private Double packageWidth;

    @Column(name = "package_height")
    private Double packageHeight;

    @Column(name = "package_weight")
    private Double packageWeight;

    @Column(name = "dimension_unit", length = 10)
    private String dimensionUnit;

    @Column(name = "weight_unit", length = 10)
    private String weightUnit;

	@Column(name = "flipkart_product_link", length = 2048)
	private String flipkartProductLink;

	@Column(name = "amazon_product_link", length = 2048)
	private String amazonProductLink;

	@Column(name = "other_ecommerce_link", length = 2048)
	private String otherEcommerceLink;
    
    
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


	public FinancialYear getFinancialYear() {
		return financialYear;
	}

	public void setFinancialYear(FinancialYear financialYear) {
		this.financialYear = financialYear;
	}

	public Inventory() {
	}

//	@PostLoad
//	@PostPersist
//	@PostUpdate
//	private void computeAvailable() {
//		Double total = quantityTotal == null ? 0d : quantityTotal;
//		Double reserved = quantityReserved == null ? 0d : quantityReserved;
//		this.quantityAvailable = total - reserved;
//	}

	
	
	public Long getMinQuantity() {
		return minQuantity;
	}

	public void setMinQuantity(Long minQuantity) {
		this.minQuantity = minQuantity;
	}

	public Long getMaxQuantity() {
		return maxQuantity;
	}

	public void setMaxQuantity(Long maxQuantity) {
		this.maxQuantity = maxQuantity;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Long getProductMasterId() {
		return productMasterId;
	}

	public void setProductMasterId(Long productMasterId) {
		this.productMasterId = productMasterId;
	}

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public Long getSubCategoryId() {
		return subCategoryId;
	}

	public void setSubCategoryId(Long subCategoryId) {
		this.subCategoryId = subCategoryId;
	}

	public String getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(String supplierId) {
		this.supplierId = supplierId;
	}

	public String getSupplierEntityType() {
		return supplierEntityType;
	}

	public void setSupplierEntityType(String supplierEntityType) {
		this.supplierEntityType = supplierEntityType;
	}

	public Long getUomId() {
		return uomId;
	}

	public void setUomId(Long uomId) {
		this.uomId = uomId;
	}

	public String getBatchNo() {
		return batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getHsnCode() {
		return hsnCode;
	}

	public void setHsnCode(String hsnCode) {
		this.hsnCode = hsnCode;
	}

	public Double getGstSgstPercent() {
		return gstSgstPercent;
	}

	public void setGstSgstPercent(Double gstSgstPercent) {
		this.gstSgstPercent = gstSgstPercent;
	}

	public Double getGstCgstPercent() {
		return gstCgstPercent;
	}

	public void setGstCgstPercent(Double gstCgstPercent) {
		this.gstCgstPercent = gstCgstPercent;
	}

	public Double getGstIgstPercent() {
		return gstIgstPercent;
	}

	public void setGstIgstPercent(Double gstIgstPercent) {
		this.gstIgstPercent = gstIgstPercent;
	}

	public Double getMrp() {
		return mrp;
	}

	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}

	public Double getMsp() {
		return msp;
	}

	public void setMsp(Double msp) {
		this.msp = msp;
	}

	public Double getSalePrice() {
		return salePrice;
	}

	public void setSalePrice(Double salePrice) {
		this.salePrice = salePrice;
	}

	public Double getDiscountPercent() {
		return discountPercent;
	}

	public void setDiscountPercent(Double discountPercent) {
		this.discountPercent = discountPercent;
	}

	public Double getQuantityTotal() {
		return quantityTotal;
	}

	public void setQuantityTotal(Double quantityTotal) {
		this.quantityTotal = quantityTotal;
	}

	public Double getQuantityReserved() {
		return quantityReserved;
	}

	public void setQuantityReserved(Double quantityReserved) {
		this.quantityReserved = quantityReserved;
	}

	public Double getQuantityAvailable() {
		return quantityAvailable;
	}

	public void setQuantityAvailable(Double quantityAvailable) {
		this.quantityAvailable = quantityAvailable;
	}

	public Byte getIsEnabled() {
		return isEnabled;
	}

	public void setIsEnabled(Byte isEnabled) {
		this.isEnabled = isEnabled;
	}

	public Byte getIsOutOfStock() {
		return isOutOfStock;
	}

	public void setIsOutOfStock(Byte isOutOfStock) {
		this.isOutOfStock = isOutOfStock;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

//	public Date getCreatedDate() {
//		return createdDate;
//	}
//
//	public void setCreatedDate(Date createdDate) {
//		this.createdDate = createdDate;
//	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

//	public Date getModifiedDate() {
//		return modifiedDate;
//	}
//
//	public void setModifiedDate(Date modifiedDate) {
//		this.modifiedDate = modifiedDate;
//	}

	public String getImageUrl1() {
		return imageUrl1;
	}

	public void setImageUrl1(String imageUrl1) {
		this.imageUrl1 = imageUrl1;
	}

	public String getImageUrl2() {
		return imageUrl2;
	}

	public void setImageUrl2(String imageUrl2) {
		this.imageUrl2 = imageUrl2;
	}

	public String getImageUrl3() {
		return imageUrl3;
	}

	public void setImageUrl3(String imageUrl3) {
		this.imageUrl3 = imageUrl3;
	}

	public String getImageUrl4() {
		return imageUrl4;
	}

	public void setImageUrl4(String imageUrl4) {
		this.imageUrl4 = imageUrl4;
	}

	public String getImageUrl5() {
		return imageUrl5;
	}

	public void setImageUrl5(String imageUrl5) {
		this.imageUrl5 = imageUrl5;
	}

	public Double getPackageLength() {
		return packageLength;
	}

	public void setPackageLength(Double packageLength) {
		this.packageLength = packageLength;
	}

	public Double getPackageWidth() {
		return packageWidth;
	}

	public void setPackageWidth(Double packageWidth) {
		this.packageWidth = packageWidth;
	}

	public Double getPackageHeight() {
		return packageHeight;
	}

	public void setPackageHeight(Double packageHeight) {
		this.packageHeight = packageHeight;
	}

	public Double getPackageWeight() {
		return packageWeight;
	}

	public void setPackageWeight(Double packageWeight) {
		this.packageWeight = packageWeight;
	}

	public String getDimensionUnit() {
		return dimensionUnit;
	}

	public void setDimensionUnit(String dimensionUnit) {
		this.dimensionUnit = dimensionUnit;
	}

	public String getWeightUnit() {
		return weightUnit;
	}

	public void setWeightUnit(String weightUnit) {
		this.weightUnit = weightUnit;
	}

	public String getFlipkartProductLink() {
		return flipkartProductLink;
	}

	public void setFlipkartProductLink(String flipkartProductLink) {
		this.flipkartProductLink = flipkartProductLink;
	}

	public String getAmazonProductLink() {
		return amazonProductLink;
	}

	public void setAmazonProductLink(String amazonProductLink) {
		this.amazonProductLink = amazonProductLink;
	}

	public String getOtherEcommerceLink() {
		return otherEcommerceLink;
	}

	public void setOtherEcommerceLink(String otherEcommerceLink) {
		this.otherEcommerceLink = otherEcommerceLink;
	}

	@Override
	public String toString() {
		return "Inventory [id=" + id + ", warehouseId=" + warehouseId + ", productMappingId=" + productMappingId
				+ ", productMasterId=" + productMasterId + ", categoryId=" + categoryId + ", subCategoryId="
				+ subCategoryId + ", supplierId=" + supplierId + ", supplierEntityType=" + supplierEntityType
				+ ", uomId=" + uomId + ", batchNo=" + batchNo + ", hsnCode=" + hsnCode + ", gstSgstPercent="
				+ gstSgstPercent + ", gstCgstPercent=" + gstCgstPercent + ", gstIgstPercent=" + gstIgstPercent
				+ ", mrp=" + mrp + ", msp=" + msp + ", salePrice=" + salePrice + ", discountPercent=" + discountPercent
				+ ", quantityTotal=" + quantityTotal + ", minQuantity=" + minQuantity + ",maxQuantity=" + maxQuantity + ", quantityReserved=" + quantityReserved + ", quantityAvailable="
				+ quantityAvailable + ", isEnabled=" + isEnabled + ", isOutOfStock=" + isOutOfStock + ", createdBy="
				+ createdBy  + ", modifiedBy=" + modifiedBy  + ", imageUrl1=" + imageUrl1 + ", imageUrl2=" + imageUrl2 + ", imageUrl3=" + imageUrl3
				+ ", imageUrl4=" + imageUrl4 + ", imageUrl5=" + imageUrl5 + "]";
	}
	

}