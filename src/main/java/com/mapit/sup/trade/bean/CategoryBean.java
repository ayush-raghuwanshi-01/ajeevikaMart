package com.mapit.sup.trade.bean;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public class CategoryBean {
	private Long id;
	private Integer type;
	private String categoryName;
	private String description;
	private String metaTitle;
	private String metaDescription;
	private String metaKeywords;
	private Long parentId;
	private String isEnabled;
	private List<?> childList;
	private Integer isFeatured;
	private String defaultImage;
	private String categoryNameHindi;
	private Long index;
	private String isSHG;
	private MultipartFile img1;
	private String imgStr1;
	private String categorySubCategory;
	private Integer orderBy;
	private String hsnCode;
	private BigDecimal sgst;
	private BigDecimal cgst;
	private BigDecimal igst;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Integer getType() {
		return type;
	}
	public void setType(Integer type) {
		this.type = type;
	}

	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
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
	public Long getParentId() {
		return parentId;
	}
	public void setParentId(Long parentId) {
		this.parentId = parentId;
	}
	public String getIsEnabled() {
		return isEnabled;
	}
	public void setIsEnabled(String isEnabled) {
		this.isEnabled = isEnabled;
	}
	public List<?> getChildList() {
		return childList;
	}
	public void setChildList(List<?> childList) {
		this.childList = childList;
	}
	public Integer getIsFeatured() {
		return isFeatured;
	}
	public void setIsFeatured(Integer isFeatured) {
		this.isFeatured = isFeatured;
	}
	public String getDefaultImage() {
		return defaultImage;
	}
	public void setDefaultImage(String defaultImage) {
		this.defaultImage = defaultImage;
	}
	public String getIsSHG() {
		return isSHG;
	}
	public void setIsSHG(String isSHG) {
		this.isSHG = isSHG;
	}
	public String getCategoryNameHindi() {
		return categoryNameHindi;
	}
	public void setCategoryNameHindi(String categoryNameHindi) {
		this.categoryNameHindi = categoryNameHindi;
	}
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	public MultipartFile getImg1() {
		return img1;
	}
	public void setImg1(MultipartFile img1) {
		this.img1 = img1;
	}
	public String getImgStr1() {
		return imgStr1;
	}
	public void setImgStr1(String imgStr1) {
		this.imgStr1 = imgStr1;
	}
	public String getCategorySubCategory() {
		return categorySubCategory;
	}
	public void setCategorySubCategory(String categorySubCategory) {
		this.categorySubCategory = categorySubCategory;
	}
	public Integer getOrderBy() {
		return orderBy;
	}
	public void setOrderBy(Integer orderBy) {
		this.orderBy = orderBy;
	}
	public String getHsnCode() {
		return hsnCode;
	}
	public void setHsnCode(String hsnCode) {
		this.hsnCode = hsnCode;
	}
	public BigDecimal getSgst() {
		return sgst;
	}
	public void setSgst(BigDecimal sgst) {
		this.sgst = sgst;
	}
	public BigDecimal getCgst() {
		return cgst;
	}
	public void setCgst(BigDecimal cgst) {
		this.cgst = cgst;
	}
	public BigDecimal getIgst() {
		return igst;
	}
	public void setIgst(BigDecimal igst) {
		this.igst = igst;
	}
	
	
}
