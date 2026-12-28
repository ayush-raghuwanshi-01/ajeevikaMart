package com.mapit.sup.trade.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.mapit.sup.entity.Auditable;

@Entity
@Table(name="trade_product_master")
public class ProductMaster extends Auditable implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	
	@Column(name="product_code")
	private String productCode;
	
	@ManyToOne
	@JoinColumn(name = "category_id", referencedColumnName = "id")
	private Category category;
	
	@Column(name="product_name")
	private String productName;
	
	@Column(name="hindi_name")
	private String productNameHindi;
	
	
	
	@Column(name="meta_title")
	private String metaTitle;
	
	@Column(name="default_amount")
	private String defaultAmount;
	
	@Column(name="meta_description")
	private String metaDescription;
	
	@Column(name="meta_keywords")
	private String metaKeywords;
	
	@Column(name="is_enabled")
	private String isEnabled;
	@Column(name="is_shg")
	private String isSHG;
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
	
	
}
