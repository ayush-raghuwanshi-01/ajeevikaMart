package com.mapit.sup.trade.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import com.mapit.sup.entity.Auditable;

@Entity
@Table(name="trade_category")
public class Category extends Auditable implements Serializable {
	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	
	@Column(name="name")
	private String categoryName;
	
	@Column(name="name_hindi")
	private String categoryNameHindi;
	
	@Column(name="description")
	private String description;
	
	@Column(name="meta_title")
	private String metaTitle;
	
	@Column(name="meta_description")
	private String metaDescription;
	
	@Column(name="meta_keywords")
	private String metaKeywords;
	
	@Column(name="parent_id")
	private Long parentId;
	
	@Column(name="is_enabled")
	private String isEnabled;
	
	@Column(name="is_featured")
	private Integer isFeatured;
	
	@Column(name="default_image")
	private String defaultImage;
	@Column(name="is_shg")
	private String isSHG;
	
	@Column(name = "order_by")
	private int orderBy;

	@Column(name = "hsn_code", length = 20)
	private String hsnCode;

	@Column(name = "sgst", precision = 13, scale = 2)
	private BigDecimal sgst;

	@Column(name = "cgst", precision = 13, scale = 2)
	private BigDecimal cgst;

	@Column(name = "igst", precision = 13, scale = 2)
	private BigDecimal igst;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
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

	public int getOrderBy() {
		return orderBy;
	}

	public void setOrderBy(int orderBy) {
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
