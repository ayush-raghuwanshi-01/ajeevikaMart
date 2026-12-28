package com.mapit.sup.trade.bean;

import java.util.Date;

import com.mapit.sup.util.SUPUtil;

public class RequirementBean {

	private Long id;
	private CustomerBean customerBean;
	private ProductSupplierMappingBean productSupplierMappingBean;
	private Double price;
	private Double quantity;
	private UnitBean unitBean;
	private String description;
	private String isEnabled;
	private Long index;
	private String customerName;
	private String customerMob;
	private String customerEmail;
	private String shgGroupCode;
	private String shgName;
	private String district;
	private String block;
	private String unit;
	private String productName;
	private String requestDate;
	private String status;
	private Long demoType;
	private Double productMrp;
	private Date modifiedDate;
	private String modifiedDateStr;
	private Long cartInfoId;
	public Long getCartInfoId() {
		return cartInfoId;
	}
	public void setCartInfoId(Long cartInfoId) {
		this.cartInfoId = cartInfoId;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public CustomerBean getCustomerBean() {
		return customerBean;
	}
	public void setCustomerBean(CustomerBean customerBean) {
		this.customerBean = customerBean;
	}
	public ProductSupplierMappingBean getProductSupplierMappingBean() {
		return productSupplierMappingBean;
	}
	public void setProductSupplierMappingBean(ProductSupplierMappingBean productSupplierMappingBean) {
		this.productSupplierMappingBean = productSupplierMappingBean;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public Double getQuantity() {
		return quantity;
	}
	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}
	public UnitBean getUnitBean() {
		return unitBean;
	}
	public void setUnitBean(UnitBean unitBean) {
		this.unitBean = unitBean;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getIsEnabled() {
		return isEnabled;
	}
	public void setIsEnabled(String isEnabled) {
		this.isEnabled = isEnabled;
	}
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerMob() {
		return customerMob;
	}
	public void setCustomerMob(String customerMob) {
		this.customerMob = customerMob;
	}
	public String getCustomerEmail() {
		return customerEmail;
	}
	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}
	public String getShgGroupCode() {
		return shgGroupCode;
	}
	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}
	public String getShgName() {
		return shgName;
	}
	public void setShgName(String shgName) {
		this.shgName = shgName;
	}
	public String getUnit() {
		return unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getDistrict() {
		return district;
	}
	public void setDistrict(String district) {
		this.district = district;
	}
	public String getBlock() {
		return block;
	}
	public void setBlock(String block) {
		this.block = block;
	}
	public String getRequestDate() {
		return requestDate;
	}
	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Long getDemoType() {
		return demoType;
	}
	public void setDemoType(Long demoType) {
		this.demoType = demoType;
	}
	public Double getProductMrp() {
		return productMrp;
	}
	public void setProductMrp(Double productMrp) {
		this.productMrp = productMrp;
	}
	public Date getModifiedDate() {
		return modifiedDate;
	}
	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
		this.modifiedDateStr = SUPUtil.convertDateToString(modifiedDate);
	}
	public String getModifiedDateStr() {
		return modifiedDateStr;
	}
	public void setModifiedDateStr(String modifiedDateStr) {
		this.modifiedDateStr = modifiedDateStr;
	}



}
