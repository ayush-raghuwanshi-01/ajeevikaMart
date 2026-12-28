package com.mapit.sup.trade.dto;

public class SHGProductDetailDTO {
	 @Override
	public String toString() {
		return "SHGProductDetailDTO [pmsId=" + pmsId + ", productMasterId=" + productMasterId + ", productName="
				+ productName + ", productNameHindi=" + productNameHindi + ", unitName=" + unitName + ", categoryName="
				+ categoryName + ", categoryNameHindi=" + categoryNameHindi + ", description=" + description
				+ ", priceMSP=" + priceMSP + ", priceMRP=" + priceMRP + ", quantity=" + quantity + ", image1=" + image1
				+ ", image2=" + image2 + ", isNewArrival=" + isNewArrival + ", fromDate=" + fromDate + ", toDate="
				+ toDate + ", fromDateStr=" + fromDateStr + ", toDateStr=" + toDateStr + ", newArrivalFlag="
				+ newArrivalFlag + ", supplierEntityType=" + supplierEntityType + ", uomId=" + uomId + ", shgGroupCode="
				+ shgGroupCode + ", groupName=" + groupName + ", mobileNo=" + mobileNo + ", newMobileNo=" + newMobileNo
				+ ", stateDemographyId=" + stateDemographyId + ", districtDemographyId=" + districtDemographyId
				+ ", blockDemographyId=" + blockDemographyId + ", localbodyDemographyId=" + localbodyDemographyId
				+ ", districtName=" + districtName + ", blockName=" + blockName + ", bankAccountNo=" + bankAccountNo
				+ ", bankCode=" + bankCode + ", bankBranchCode=" + bankBranchCode + ", payVendorId=" + payVendorId
				+ ", isApproved=" + isApproved + ", approveRemark=" + approveRemark + ", shgOwnerName=" + shgOwnerName
				+ ", shgOwnerDesignation=" + shgOwnerDesignation + "]";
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
	public String getSubCategoryName() {
		return subCategoryName;
	}
	public void setSubCategoryName(String subCategoryName) {
		this.subCategoryName = subCategoryName;
	}
	private String flipkartProductLink;
	private String amazonProductLink;
	private String otherEcommerceLink;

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

	private Long pmsId;
	    private Long productMasterId;
	    private String productName;
	    private String productNameHindi;
	    private String unitName;
	    private String categoryName;
	    private String categoryNameHindi;
	    private String description;
	    private Double priceMSP;
	    private Double priceMRP;
	    private Double quantity;
	    private String image1;
	    private String image2;
	    private String image3;
		private String image4;
	    private String image5;
	    private Long categoryId;
	    private Long subCategoryId;
	    private String subCategoryName;
	    
	
	    
	    
	    private String isNewArrival;
	    private String fromDate;
	    private String toDate;
	    private String fromDateStr;     
	    private String toDateStr;       
	   
		private String newArrivalFlag;

	    private String supplierEntityType; // 1:PG,2:FPO,3:SHG
	    private Long uomId;

	    // SHG master (srlm_shg_master)
	    private String shgGroupCode;
	    private String groupName;
	    private String mobileNo;
	    private String newMobileNo;

	    // ⚙️ changed to Long
	    private Long stateDemographyId;
	    private Long districtDemographyId;
	    private Long blockDemographyId;
	    private Long localbodyDemographyId;

	    private String districtName;
	    private String blockName;
	    private String bankAccountNo;
	    private String bankCode;
	    private String bankBranchCode;
	    private String payVendorId;
	    private String isApproved;
	    private String approveRemark;
	    private String shgOwnerName;
	    private String shgOwnerDesignation;
	    
		public Long getPmsId() {
			return pmsId;
		}
		public void setPmsId(Long pmsId) {
			this.pmsId = pmsId;
		}
		public Long getProductMasterId() {
			return productMasterId;
		}
		public void setProductMasterId(Long productMasterId) {
			this.productMasterId = productMasterId;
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
		public String getUnitName() {
			return unitName;
		}
		public void setUnitName(String unitName) {
			this.unitName = unitName;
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
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public Double getPriceMSP() {
			return priceMSP;
		}
		public void setPriceMSP(Double priceMSP) {
			this.priceMSP = priceMSP;
		}
		public Double getPriceMRP() {
			return priceMRP;
		}
		public void setPriceMRP(Double priceMRP) {
			this.priceMRP = priceMRP;
		}
		public Double getQuantity() {
			return quantity;
		}
		public void setQuantity(Double quantity) {
			this.quantity = quantity;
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
		public String getIsNewArrival() {
			return isNewArrival;
		}
		public void setIsNewArrival(String isNewArrival) {
			this.isNewArrival = isNewArrival;
		}
		public String getFromDate() {
			return fromDate;
		}
		public void setFromDate(String fromDate) {
			this.fromDate = fromDate;
		}
		public String getToDate() {
			return toDate;
		}
		public void setToDate(String toDate) {
			this.toDate = toDate;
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
		public String getShgGroupCode() {
			return shgGroupCode;
		}
		public void setShgGroupCode(String shgGroupCode) {
			this.shgGroupCode = shgGroupCode;
		}
		public String getGroupName() {
			return groupName;
		}
		public void setGroupName(String groupName) {
			this.groupName = groupName;
		}
		public String getMobileNo() {
			return mobileNo;
		}
		public void setMobileNo(String mobileNo) {
			this.mobileNo = mobileNo;
		}
		public String getNewMobileNo() {
			return newMobileNo;
		}
		public void setNewMobileNo(String newMobileNo) {
			this.newMobileNo = newMobileNo;
		}
		public Long getStateDemographyId() {
			return stateDemographyId;
		}
		public void setStateDemographyId(Long stateDemographyId) {
			this.stateDemographyId = stateDemographyId;
		}
		public Long getDistrictDemographyId() {
			return districtDemographyId;
		}
		public void setDistrictDemographyId(Long districtDemographyId) {
			this.districtDemographyId = districtDemographyId;
		}
		public Long getBlockDemographyId() {
			return blockDemographyId;
		}
		public void setBlockDemographyId(Long blockDemographyId) {
			this.blockDemographyId = blockDemographyId;
		}
		public Long getLocalbodyDemographyId() {
			return localbodyDemographyId;
		}
		public void setLocalbodyDemographyId(Long localbodyDemographyId) {
			this.localbodyDemographyId = localbodyDemographyId;
		}
		public String getDistrictName() {
			return districtName;
		}
		public void setDistrictName(String districtName) {
			this.districtName = districtName;
		}
		public String getBlockName() {
			return blockName;
		}
		public void setBlockName(String blockName) {
			this.blockName = blockName;
		}
		public String getBankAccountNo() {
			return bankAccountNo;
		}
		public void setBankAccountNo(String bankAccountNo) {
			this.bankAccountNo = bankAccountNo;
		}
		public String getBankCode() {
			return bankCode;
		}
		public void setBankCode(String bankCode) {
			this.bankCode = bankCode;
		}
		public String getBankBranchCode() {
			return bankBranchCode;
		}
		public void setBankBranchCode(String bankBranchCode) {
			this.bankBranchCode = bankBranchCode;
		}
		public String getPayVendorId() {
			return payVendorId;
		}
		public void setPayVendorId(String payVendorId) {
			this.payVendorId = payVendorId;
		}
		public String getIsApproved() {
			return isApproved;
		}
		public void setIsApproved(String isApproved) {
			this.isApproved = isApproved;
		}
		public String getApproveRemark() {
			return approveRemark;
		}
		public void setApproveRemark(String approveRemark) {
			this.approveRemark = approveRemark;
		}
		public String getShgOwnerName() {
			return shgOwnerName;
		}
		public void setShgOwnerName(String shgOwnerName) {
			this.shgOwnerName = shgOwnerName;
		}
		public String getShgOwnerDesignation() {
			return shgOwnerDesignation;
		}
		public void setShgOwnerDesignation(String shgOwnerDesignation) {
			this.shgOwnerDesignation = shgOwnerDesignation;
		}
		 public String getFromDateStr() {
				return fromDateStr;
			}
			public void setFromDateStr(String fromDateStr) {
				this.fromDateStr = fromDateStr;
			}
			public String getToDateStr() {
				return toDateStr;
			}
			public void setToDateStr(String toDateStr) {
				this.toDateStr = toDateStr;
			}
			public String getNewArrivalFlag() {
				return newArrivalFlag;
			}
			public void setNewArrivalFlag(String newArrivalFlag) {
				this.newArrivalFlag = newArrivalFlag;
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
	    
}
