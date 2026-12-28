package com.mapit.sup.trade.dto;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.trade.bean.ProductSupplierAttributeBean;

public class InventoryDTO {
	public Long id;
	public Long warehouseId;
	public Long productMasterId;
	public Long productMappingId;
	public Long categoryId;
	public Long subCategoryId;
	public String supplierId;
	public String supplierEntityType;
	public Long uomId;
	public String batchNo;
	public String hsnCode;
	public Double gstSgstPercent;
	public Double gstCgstPercent;
	public Double gstIgstPercent;
	public Double mrp;
	//public Double msp;
	//public Double salePrice;
	public Double discountPercent;
	public Double quantityTotal;
	
	public Long minQuantity;
	public Long maxQuantity;
	public String flipkartProductLink;
	public String amazonProductLink;
	public String otherEcommerceLink;
	
	public Double quantityReserved;
	public Double quantityAvailable; // derived
	public String imageUrl1;
    public String imageUrl2;
    public String imageUrl3;
    public String imageUrl4;
    public String imageUrl5;

    
    public MultipartFile image1;
    public MultipartFile image2;
    public MultipartFile image3;
    public MultipartFile image4;
    public MultipartFile image5;
    
    
    
    public String categoryName;
    public String categoryNameHindi;
    public String subCategoryName;
    public String subCategoryNameHindi;
    public String productName;
    public String hindiName;
    public String supplierName;
    /** SHG group name from srlm_shg_master (storefront display). */
    public String shgGroupName;
    /** District from srlm_shg_master (storefront display). */
    public String districtName;
    public String unitName;
    public String wareHouseName;
    public String wareHouseNameHindi;
    /** Warehouse address for storefront visit-and-buy display. */
    public String warehouseAddress;
    public String warehouseCity;
    public String warehousePincode;
    public String warehouseContactPerson;
    public String warehouseContactMobile;

    public Long financialYearId;
    

    private Double discountedMSP;
    public Double msp;
    public Double discountAmount;
    
    
   // public Double discountAmount;
    public Double gstCgstAmount;
    public Double gstSgstAmount;
    public Double gstIgstAmount;
    public Double gstTotalAmount;
    public Double salePrice;
    public Double mrpWithGst;   // derived = MRP + GST
    public Boolean hasDiscount;

    public Double packageLength;
    public Double packageWidth;
    public Double packageHeight;
    public Double packageWeight;
    public String dimensionUnit;
    public String weightUnit;

    public Double avgRating;
    public Long totalReviews;
    
    public String financialYear;
    
    private String description;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFinancialYear() {
		return financialYear;
	}

	public void setFinancialYear(String financialYear) {
		this.financialYear = financialYear;
	}

	private List<ProductSupplierAttributeBean> attributes;
 

	public List<ProductSupplierAttributeBean> getAttributes() {
        return attributes;
    }

    public void setAttributes(List<ProductSupplierAttributeBean> attributes) {
        this.attributes = attributes;
    }    

    public Double getAvgRating() {
		return avgRating;
	}

	public void setAvgRating(Double avgRating) {
		this.avgRating = avgRating;
	}

	public Long getTotalReviews() {
		return totalReviews;
	}

	public void setTotalReviews(Long totalReviews) {
		this.totalReviews = totalReviews;
	}

	public Double getMrpWithGst() {
		return mrpWithGst;
	}

	public void setMrpWithGst(Double mrpWithGst) {
		this.mrpWithGst = mrpWithGst;
	}

	public Boolean getHasDiscount() {
		return hasDiscount;
	}

	public void setHasDiscount(Boolean hasDiscount) {
		this.hasDiscount = hasDiscount;
	}

	public Double getGstCgstAmount() {
		return gstCgstAmount;
	}

	public void setGstCgstAmount(Double gstCgstAmount) {
		this.gstCgstAmount = gstCgstAmount;
	}

	public Double getGstSgstAmount() {
		return gstSgstAmount;
	}

	public void setGstSgstAmount(Double gstSgstAmount) {
		this.gstSgstAmount = gstSgstAmount;
	}

	public Double getGstIgstAmount() {
		return gstIgstAmount;
	}

	public void setGstIgstAmount(Double gstIgstAmount) {
		this.gstIgstAmount = gstIgstAmount;
	}

	public Double getGstTotalAmount() {
		return gstTotalAmount;
	}

	public void setGstTotalAmount(Double gstTotalAmount) {
		this.gstTotalAmount = gstTotalAmount;
	}

	public Double getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(Double discountAmount) {
		this.discountAmount = discountAmount;
	}

	public Double getDiscountedMSP() {
        return discountedMSP;
    }
    
    public void setDiscountedMSP(Double discountedMSP) {
        this.discountedMSP = discountedMSP;
    }
    
	public Long getFinancialYearId() {
		return financialYearId;
	}

	public void setFinancialYearId(Long financialYearId) {
		this.financialYearId = financialYearId;
	}


    
    
	public Long getMinQuantity() {
		return minQuantity;
	}

	public void setMinQuantity(Long minQuantity) {
		this.minQuantity = minQuantity;
	}

	public Long getMaxQuantity() {
		return maxQuantity;
	}

	public void setMaxQuantity(Long maxQuantity) {
		this.maxQuantity = maxQuantity;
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

	public String getSubCategoryName() {
		return subCategoryName;
	}

	public void setSubCategoryName(String subCategoryName) {
		this.subCategoryName = subCategoryName;
	}

	public String getSubCategoryNameHindi() {
		return subCategoryNameHindi;
	}

	public void setSubCategoryNameHindi(String subCategoryNameHindi) {
		this.subCategoryNameHindi = subCategoryNameHindi;
	}

	public String getHindiName() {
		return hindiName;
	}

	public void setHindiName(String hindiName) {
		this.hindiName = hindiName;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getShgGroupName() {
		return shgGroupName;
	}

	public void setShgGroupName(String shgGroupName) {
		this.shgGroupName = shgGroupName;
	}

	public String getDistrictName() {
		return districtName;
	}

	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}

	public String getUnitName() {
		return unitName;
	}

	public void setUnitName(String unitName) {
		this.unitName = unitName;
	}

	public String getWareHouseName() {
		return wareHouseName;
	}

	public void setWareHouseName(String wareHouseName) {
		this.wareHouseName = wareHouseName;
	}

	public String getWareHouseNameHindi() {
		return wareHouseNameHindi;
	}

	public void setWareHouseNameHindi(String wareHouseNameHindi) {
		this.wareHouseNameHindi = wareHouseNameHindi;
	}

	public String getWarehouseAddress() {
		return warehouseAddress;
	}

	public void setWarehouseAddress(String warehouseAddress) {
		this.warehouseAddress = warehouseAddress;
	}

	public String getWarehouseCity() {
		return warehouseCity;
	}

	public void setWarehouseCity(String warehouseCity) {
		this.warehouseCity = warehouseCity;
	}

	public String getWarehousePincode() {
		return warehousePincode;
	}

	public void setWarehousePincode(String warehousePincode) {
		this.warehousePincode = warehousePincode;
	}

	public String getWarehouseContactPerson() {
		return warehouseContactPerson;
	}

	public void setWarehouseContactPerson(String warehouseContactPerson) {
		this.warehouseContactPerson = warehouseContactPerson;
	}

	public String getWarehouseContactMobile() {
		return warehouseContactMobile;
	}

	public void setWarehouseContactMobile(String warehouseContactMobile) {
		this.warehouseContactMobile = warehouseContactMobile;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getWarehouseId() {
		return warehouseId;
	}

	public void setWarehouseId(Long warehouseId) {
		this.warehouseId = warehouseId;
	}

	public Long getProductMasterId() {
		return productMasterId;
	}

	public void setProductMasterId(Long productMasterId) {
		this.productMasterId = productMasterId;
	}

	public Long getProductMappingId() {
		return productMappingId;
	}

	public void setProductMappingId(Long productMappingId) {
		this.productMappingId = productMappingId;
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

	public String getSupplierId() {
		return supplierId;
	}

	public void setSupplierId(String supplierId) {
		this.supplierId = supplierId;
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

	public String getBatchNo() {
		return batchNo;
	}

	public void setBatchNo(String batchNo) {
		this.batchNo = batchNo;
	}

	public String getHsnCode() {
		return hsnCode;
	}

	public void setHsnCode(String hsnCode) {
		this.hsnCode = hsnCode;
	}

	public Double getGstSgstPercent() {
		return gstSgstPercent;
	}

	public void setGstSgstPercent(Double gstSgstPercent) {
		this.gstSgstPercent = gstSgstPercent;
	}

	public Double getGstCgstPercent() {
		return gstCgstPercent;
	}

	public void setGstCgstPercent(Double gstCgstPercent) {
		this.gstCgstPercent = gstCgstPercent;
	}

	public Double getGstIgstPercent() {
		return gstIgstPercent;
	}

	public void setGstIgstPercent(Double gstIgstPercent) {
		this.gstIgstPercent = gstIgstPercent;
	}

	public Double getMrp() {
		return mrp;
	}

	public void setMrp(Double mrp) {
		this.mrp = mrp;
	}

	public Double getMsp() {
		return msp;
	}

	public void setMsp(Double msp) {
		this.msp = msp;
	}

	public Double getSalePrice() {
		return salePrice;
	}

	public void setSalePrice(Double salePrice) {
		this.salePrice = salePrice;
	}

	public Double getDiscountPercent() {
		return discountPercent;
	}

	public void setDiscountPercent(Double discountPercent) {
		this.discountPercent = discountPercent;
	}

	public Double getQuantityTotal() {
		return quantityTotal;
	}

	public void setQuantityTotal(Double quantityTotal) {
		this.quantityTotal = quantityTotal;
	}

	public Double getQuantityReserved() {
		return quantityReserved;
	}

	public void setQuantityReserved(Double quantityReserved) {
		this.quantityReserved = quantityReserved;
	}

	public Double getQuantityAvailable() {
		return quantityAvailable;
	}

	public void setQuantityAvailable(Double quantityAvailable) {
		this.quantityAvailable = quantityAvailable;
	}

	public String getImageUrl1() {
		return imageUrl1;
	}

	public void setImageUrl1(String imageUrl1) {
		this.imageUrl1 = imageUrl1;
	}

	public String getImageUrl2() {
		return imageUrl2;
	}

	public void setImageUrl2(String imageUrl2) {
		this.imageUrl2 = imageUrl2;
	}

	public String getImageUrl3() {
		return imageUrl3;
	}

	public void setImageUrl3(String imageUrl3) {
		this.imageUrl3 = imageUrl3;
	}

	public String getImageUrl4() {
		return imageUrl4;
	}

	public void setImageUrl4(String imageUrl4) {
		this.imageUrl4 = imageUrl4;
	}

	public String getImageUrl5() {
		return imageUrl5;
	}

	public void setImageUrl5(String imageUrl5) {
		this.imageUrl5 = imageUrl5;
	}

	public MultipartFile getImage1() {
		return image1;
	}

	public void setImage1(MultipartFile image1) {
		this.image1 = image1;
	}

	public MultipartFile getImage2() {
		return image2;
	}

	public void setImage2(MultipartFile image2) {
		this.image2 = image2;
	}

	public MultipartFile getImage3() {
		return image3;
	}

	public void setImage3(MultipartFile image3) {
		this.image3 = image3;
	}

	public MultipartFile getImage4() {
		return image4;
	}

	public void setImage4(MultipartFile image4) {
		this.image4 = image4;
	}

	public MultipartFile getImage5() {
		return image5;
	}

	public void setImage5(MultipartFile image5) {
		this.image5 = image5;
	}

	public Double getPackageLength() {
		return packageLength;
	}

	public void setPackageLength(Double packageLength) {
		this.packageLength = packageLength;
	}

	public Double getPackageWidth() {
		return packageWidth;
	}

	public void setPackageWidth(Double packageWidth) {
		this.packageWidth = packageWidth;
	}

	public Double getPackageHeight() {
		return packageHeight;
	}

	public void setPackageHeight(Double packageHeight) {
		this.packageHeight = packageHeight;
	}

	public Double getPackageWeight() {
		return packageWeight;
	}

	public void setPackageWeight(Double packageWeight) {
		this.packageWeight = packageWeight;
	}

	public String getDimensionUnit() {
		return dimensionUnit;
	}

	public void setDimensionUnit(String dimensionUnit) {
		this.dimensionUnit = dimensionUnit;
	}

	public String getWeightUnit() {
		return weightUnit;
	}

	public void setWeightUnit(String weightUnit) {
		this.weightUnit = weightUnit;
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
