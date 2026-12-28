package com.mapit.sup.trade.bean;

import java.util.Map;

public class CategoryWiseProductBean {
	
	private ProductMasterBean productMasterBean;
	private UnitBean unitBean;
	private Long id;
	private Double qunatity;
	private Double price;
	private String description;
	private String keywords;
	private Boolean isEnabled;
	private Map<String, String> attributes;
	private String image1;
	private String image2;
	private String image3;
	private String image4;
	private String image5;
	private String selleyType;
	private String shgCode;
	private String mobile;
	private String location;
	private String name;
	private String newArrivalImg;
	private Boolean isNewArrival;
	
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
	public UnitBean getUnitBean() {
		return unitBean;
	}
	public void setUnitBean(UnitBean unitBean) {
		this.unitBean = unitBean;
	}
	public Double getQunatity() {
		return qunatity;
	}
	public void setQunatity(Double qunatity) {
		this.qunatity = qunatity;
	}
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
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
	public Map<String, String> getAttributes() {
		return attributes;
	}
	public void setAttributes(Map<String, String> attributes) {
		this.attributes = attributes;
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
	public String getSelleyType() {
		return selleyType;
	}
	public void setSelleyType(String selleyType) {
		this.selleyType = selleyType;
	}
	public String getShgCode() {
		return shgCode;
	}
	public void setShgCode(String shgCode) {
		this.shgCode = shgCode;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getNewArrivalImg() {
		return newArrivalImg;
	}
	public void setNewArrivalImg(String newArrivalImg) {
		this.newArrivalImg = newArrivalImg;
	}
	public Boolean getIsNewArrival() {
		return isNewArrival;
	}
	public void setIsNewArrival(Boolean isNewArrival) {
		this.isNewArrival = isNewArrival;
	}
	
}
