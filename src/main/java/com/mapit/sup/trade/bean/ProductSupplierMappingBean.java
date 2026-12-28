package com.mapit.sup.trade.bean;



import com.mapit.sup.entity.UserDepartment;
import com.mapit.sup.trade.entity.Unit;

public class ProductSupplierMappingBean {
	

private Long id;
private Long index;
private ProductMasterBean productMasterBean;

private Unit unit;
private UnitBean unitBean;
private String shgCode;
private String shgname;
private String shgDistrict;
private String shgblock;
private String addedBy;
private String createdDate;
private String productName;
private String productNameHindi;
private String categoryName;
private String categoryNameHindi;
private UserDepartment userDepartment;
private String isEnable;
private Long subDepartmentId;

private String statusCode;
private String statusLabel;

private Double qunatity;

private Double priceMRP;
private Double priceMSP;
private Long totalMember;
private String description;

private String keywords;

private Boolean isEnabled;

private String image1;

private String image2;

private String image3;

private String image4;


private String image5;

private String notificationMobileNo;
private String supplierId;
private Long supplierEntityType;

private String remarkByBlock;
private String remarkByDistrict;
private String remarkByState;

/** Display fields for SHG my-list: rejector + level-specific remark (status 1/3/5 only). */
private String rejectedBy;
private String rejectRemark;

	public void setStatusLabel(String statusLabel) {
		this.statusLabel = statusLabel;
	}

	public String getStatusLabel() {
		return statusLabel;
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

public String getRejectedBy() {
	return rejectedBy;
}

public void setRejectedBy(String rejectedBy) {
	this.rejectedBy = rejectedBy;
}

public String getRejectRemark() {
	return rejectRemark;
}

public void setRejectRemark(String rejectRemark) {
	this.rejectRemark = rejectRemark;
}


public String getAddedBy() {
	return addedBy;
}


public void setAddedBy(String addedBy) {
	this.addedBy = addedBy;
}


public Long getId() {
	return id;
}


public void setId(Long id) {
	this.id = id;
}


public ProductMasterBean getProductMasterBean() {
	return productMasterBean;
}


public void setProductMasterBean(ProductMasterBean productMasterBean) {
	this.productMasterBean = productMasterBean;
}


public Unit getUnit() {
	return unit;
}


public void setUnit(Unit unit) {
	this.unit = unit;
}


public UserDepartment getUserDepartment() {
	return userDepartment;
}


public void setUserDepartment(UserDepartment userDepartment) {
	this.userDepartment = userDepartment;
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


public Long getIndex() {
	return index;
}


public void setIndex(Long index) {
	this.index = index;
}


public String getStatusCode() {
	return statusCode;
}


public void setStatusCode(String statusCode) {
	this.statusCode = statusCode;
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


public String getShgCode() {
	return shgCode;
}


public void setShgCode(String shgCode) {
	this.shgCode = shgCode;
}


public String getShgname() {
	return shgname;
}


public void setShgname(String shgname) {
	this.shgname = shgname;
}


public String getShgDistrict() {
	return shgDistrict;
}


public void setShgDistrict(String shgDistrict) {
	this.shgDistrict = shgDistrict;
}


public String getShgblock() {
	return shgblock;
}


public void setShgblock(String shgblock) {
	this.shgblock = shgblock;
}


public String getCreatedDate() {
	return createdDate;
}


public void setCreatedDate(String createdDate) {
	this.createdDate = createdDate;
}


public String getCategoryName() {
	return categoryName;
}


public void setCategoryName(String categoryName) {
	this.categoryName = categoryName;
}

public String getCategoryNameHindi() {
	return categoryNameHindi;
}

public void setCategoryNameHindi(String categoryNameHindi) {
	this.categoryNameHindi = categoryNameHindi;
}

public String getProductName() {
	return productName;
}


public void setProductName(String productName) {
	this.productName = productName;
}

public String getProductNameHindi() {
	return productNameHindi;
}

public void setProductNameHindi(String productNameHindi) {
	this.productNameHindi = productNameHindi;
}


public String getIsEnable() {
	return isEnable;
}


public void setIsEnable(String isEnable) {
	this.isEnable = isEnable;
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


public Long getTotalMember() {
	return totalMember;
}


public void setTotalMember(Long totalMember) {
	this.totalMember = totalMember;
}


public UnitBean getUnitBean() {
	return unitBean;
}


public void setUnitBean(UnitBean unitBean) {
	this.unitBean = unitBean;
}


public String getNotificationMobileNo() {
	return notificationMobileNo;
}


public void setNotificationMobileNo(String notificationMobileNo) {
	this.notificationMobileNo = notificationMobileNo;
}


public String getSupplierId() {
	return supplierId;
}


public void setSupplierId(String supplierId) {
	this.supplierId = supplierId;
}


public Long getSupplierEntityType() {
	return supplierEntityType;
}


public void setSupplierEntityType(Long supplierEntityType) {
	this.supplierEntityType = supplierEntityType;
}	

}
