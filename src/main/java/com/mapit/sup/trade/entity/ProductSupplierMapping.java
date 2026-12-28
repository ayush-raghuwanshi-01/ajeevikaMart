package com.mapit.sup.trade.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;

import com.mapit.sup.entity.Auditable;

@Entity
@Table(name = "trade_product_supplier_mapping")
public class ProductSupplierMapping extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@ManyToOne
	@JoinColumn(name = "product_master_id", referencedColumnName = "id")
	private ProductMaster productMaster;

	@ManyToOne
	@JoinColumn(name = "uom_id", referencedColumnName = "id")
	private Unit unit;

	@Column(name = "supplier_id")
	private String supplierId;

	@Column(name = "supplier_entity_type")
	private String supplierEntityType;

	@Column(name = "sub_department_id")
	private Long subDepartmentId;

	@Column(name = "qunatity")
	private Double qunatity;

	@Column(name = "notification_mobile_no")
	private String notificationMobileNo;

	@Column(name = "price_mrp")
	private Double priceMRP;
	@Column(name = "price_msp")
	private Double priceMSP;

	@Column(name = "description")
	private String description;

	@Column(name = "keywords")
	private String keywords;
	
	@Column(name = "product_meta_tag")
	private String ProductMetaTag;

	@Column(name = "is_enabled")
	private Boolean isEnabled;

	@Column(name = "image1")
	private String image1;

	@Column(name = "image2")
	private String image2;

	@Column(name = "image3")
	private String image3;

	@Column(name = "image4")
	private String image4;

	@Column(name = "image5")
	private String image5;

	//real db column (writes happen here)
	@Pattern(regexp = "[0-8]")
	@Column(name = "status")
	private String statusCode;  //change from status to statusCode

	//Virtual object(read-only join)
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "status", referencedColumnName = "id",
				insertable = false,updatable = false)
	private ProductSupplierMappingStatus status;

	@Column(name = "is_new_arrival")
	private Boolean isNewArrival;

	@Column(name = "from_date")
	private Date fromDate;

	@Column(name = "to_date")
	private Date toDate;

	@Column(name = "new_arrival_image")
	private String newArrivalImage;

	// added 3 new field
	@Column(name="remark_by_block")
	private String remarkByBlock;
	
	@Column(name="remark_by_district")
	private String remarkByDistrict;
	
	@Column(name="remark_by_state")
	private String remarkByState;
	
	@Column(name = "financial_year_id")
	private Integer financialYearId;

	@Column(name = "flipkart_product_link", length = 2048)
	private String flipkartProductLink;

	@Column(name = "amazon_product_link", length = 2048)
	private String amazonProductLink;

	@Column(name = "other_ecommerce_link", length = 2048)
	private String otherEcommerceLink;
	
	
	
	public Integer getFinancialYearId() {
		return financialYearId;
	}

	public void setFinancialYearId(Integer financialYearId) {
		this.financialYearId = financialYearId;
	}

	public String getRemarkByBlock() {
		return remarkByBlock;
	}

	public void setRemarkByBlock(String remarkByBlock) {
		this.remarkByBlock = remarkByBlock;
	}

	public String getRemarkByDistrict() {
		return remarkByDistrict;
	}

	public void setRemarkByDistrict(String remarkByDistrict) {
		this.remarkByDistrict = remarkByDistrict;
	}

	public String getRemarkByState() {
		return remarkByState;
	}

	public void setRemarkByState(String remarkByState) {
		this.remarkByState = remarkByState;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ProductMaster getProductMaster() {
		return productMaster;
	}

	public void setProductMaster(ProductMaster productMaster) {
		this.productMaster = productMaster;
	}

	public Unit getUnit() {
		return unit;
	}

	public void setUnit(Unit unit) {
		this.unit = unit;
	}

	public Long getSubDepartmentId() {
		return subDepartmentId;
	}

	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
	}

	public Double getQunatity() {
		return qunatity;
	}

	public void setQunatity(Double qunatity) {
		this.qunatity = qunatity;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getKeywords() {
		return keywords;
	}

	public void setKeywords(String keywords) {
		this.keywords = keywords;
	}

	public Boolean getIsEnabled() {
		return isEnabled;
	}

	public void setIsEnabled(Boolean isEnabled) {
		this.isEnabled = isEnabled;
	}

	public String getImage1() {
		return image1;
	}

	public void setImage1(String image1) {
		this.image1 = image1;
	}

	public String getImage2() {
		return image2;
	}

	public void setImage2(String image2) {
		this.image2 = image2;
	}

	public String getImage3() {
		return image3;
	}

	public void setImage3(String image3) {
		this.image3 = image3;
	}

	public String getImage4() {
		return image4;
	}

	public void setImage4(String image4) {
		this.image4 = image4;
	}

	public String getImage5() {
		return image5;
	}

	public void setImage5(String image5) {
		this.image5 = image5;
	}

	public String getSupplierId() {
		return supplierId;
	}

	public String getStatusCode() {  // change from status to statusCode
		return statusCode;
	}

	public void setStatusCode(String statusCode) {  // change from status to statusCode
		this.statusCode = statusCode;
	}

	public String getStatusLabel() {
		return status != null ? status.getStatusLabel() : null;
	}

	public ProductSupplierMappingStatus getStatus() {
		return status;
	}

//	public void setStatus(ProductSupplierMappingStatus status) {
//		this.status = status;
//	}

	public void setSupplierId(String supplierId) {
		this.supplierId = supplierId;
	}

	public Double getPriceMRP() {
		return priceMRP;
	}

	public void setPriceMRP(Double priceMRP) {
		this.priceMRP = priceMRP;
	}

	public Double getPriceMSP() {
		return priceMSP;
	}

	public void setPriceMSP(Double priceMSP) {
		this.priceMSP = priceMSP;
	}

	public String getNotificationMobileNo() {
		return notificationMobileNo;
	}

	public void setNotificationMobileNo(String notificationMobileNo) {
		this.notificationMobileNo = notificationMobileNo;
	}

	public String getSupplierEntityType() {
		return supplierEntityType;
	}

	public void setSupplierEntityType(String supplierEntityType) {
		this.supplierEntityType = supplierEntityType;
	}

	public Boolean getIsNewArrival() {
		return isNewArrival;
	}

	public void setIsNewArrival(Boolean isNewArrival) {
		this.isNewArrival = isNewArrival;
	}

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}

	public String getNewArrivalImage() {
		return newArrivalImage;
	}

	public void setNewArrivalImage(String newArrivalImage) {
		this.newArrivalImage = newArrivalImage;
	}

	public String getProductMetaTag() {
		return ProductMetaTag;
	}

	public void setProductMetaTag(String productMetaTag) {
		ProductMetaTag = productMetaTag;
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
	
	

}
