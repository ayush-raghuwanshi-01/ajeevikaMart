package com.mapit.sup.trade.bean;

import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.trade.entity.Category;

public class ProductMasterBean {

	private Long id;
	private String productCode;
	private Category category;
	private String productName;
	private String productNameHindi;
	private String defaultImage;
	private String metaTitle;
	private String metaDescription;
	private String metaKeywords;
	private String isEnabled;
	private String defaultAmount;
	private String isSHG;
	private Long index;
	private Long categoryId;
	private Long subCategoryId;
	private MultipartFile img1;
	private String isNewArrival;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getProductCode() {
		return productCode;
	}
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}
	public Category getCategory() {
		return category;
	}
	public void setCategory(Category category) {
		this.category = category;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getDefaultImage() {
		return defaultImage;
	}
	public void setDefaultImage(String defaultImage) {
		this.defaultImage = defaultImage;
	}
	public String getMetaTitle() {
		return metaTitle;
	}
	public void setMetaTitle(String metaTitle) {
		this.metaTitle = metaTitle;
	}
	public String getMetaDescription() {
		return metaDescription;
	}
	public void setMetaDescription(String metaDescription) {
		this.metaDescription = metaDescription;
	}
	public String getMetaKeywords() {
		return metaKeywords;
	}
	public void setMetaKeywords(String metaKeywords) {
		this.metaKeywords = metaKeywords;
	}
	public String getIsEnabled() {
		return isEnabled;
	}
	public void setIsEnabled(String isEnabled) {
		this.isEnabled = isEnabled;
	}
	public String getDefaultAmount() {
		return defaultAmount;
	}
	public void setDefaultAmount(String defaultAmount) {
		this.defaultAmount = defaultAmount;
	}
	public String getIsSHG() {
		return isSHG;
	}
	public void setIsSHG(String isSHG) {
		this.isSHG = isSHG;
	}

	public String getProductNameHindi() {
		return productNameHindi;
	}
	public void setProductNameHindi(String productNameHindi) {
		this.productNameHindi = productNameHindi;
	}
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	public Long getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}
	public MultipartFile getImg1() {
		return img1;
	}
	public void setImg1(MultipartFile img1) {
		this.img1 = img1;
	}
	public Long getSubCategoryId() {
		return subCategoryId;
	}
	public void setSubCategoryId(Long subCategoryId) {
		this.subCategoryId = subCategoryId;
	}
	public String getIsNewArrival() {
		return isNewArrival;
	}
	public void setIsNewArrival(String isNewArrival) {
		this.isNewArrival = isNewArrival;
	}

	
	
}
