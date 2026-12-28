package com.mapit.sup.trade.bean;

import java.util.Date;

import com.mapit.sup.util.SUPUtil;

public class CartInfoBean {

	private Long id;
	private ProductMasterBean product;
	private ProductSupplierMappingBean productMappingBean;
	private CustomerBean customer;
	private Date updateDate;
	private String updateDateStr;
	private Integer quantity;
	private String description;
	private String shgCode;
	private String shgMobile;
	private String shgLocation;
	private String shgName;
	private UnitBean unitBean;
	private String txnStatus;
	private RequirementBean tradeRequirement;
	private String img1;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public ProductMasterBean getProduct() {
		return product;
	}
	public void setProduct(ProductMasterBean product) {
		this.product = product;
	}
	public CustomerBean getCustomer() {
		return customer;
	}
	public void setCustomer(CustomerBean customer) {
		this.customer = customer;
	}
	public Date getUpdateDate() {
		return updateDate;
	}
	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
		this.updateDateStr = SUPUtil.convertDateToString(updateDate);
	}
	public String getShgCode() {
		return shgCode;
	}
	public void setShgCode(String shgCode) {
		this.shgCode = shgCode;
	}
	public String getShgMobile() {
		return shgMobile;
	}
	public void setShgMobile(String shgMobile) {
		this.shgMobile = shgMobile;
	}
	public String getShgLocation() {
		return shgLocation;
	}
	public void setShgLocation(String shgLocation) {
		this.shgLocation = shgLocation;
	}
	public String getShgName() {
		return shgName;
	}
	public void setShgName(String shgName) {
		this.shgName = shgName;
	}
	public ProductSupplierMappingBean getProductMappingBean() {
		return productMappingBean;
	}
	public void setProductMappingBean(ProductSupplierMappingBean productMappingBean) {
		this.productMappingBean = productMappingBean;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public UnitBean getUnitBean() {
		return unitBean;
	}
	public void setUnitBean(UnitBean unitBean) {
		this.unitBean = unitBean;
	}
	public String getTxnStatus() {
		return txnStatus;
	}
	public void setTxnStatus(String txnStatus) {
		this.txnStatus = txnStatus;
	}
	public RequirementBean getTradeRequirement() {
		return tradeRequirement;
	}
	public void setTradeRequirement(RequirementBean tradeRequirement) {
		this.tradeRequirement = tradeRequirement;
	}
	public String getUpdateDateStr() {
		return updateDateStr;
	}
	public void setUpdateDateStr(String updateDateStr) {
		this.updateDateStr = updateDateStr;
	}
	public String getImg1() {
		return img1;
	}
	public void setImg1(String img1) {
		this.img1 = img1;
	}
	
	
}
