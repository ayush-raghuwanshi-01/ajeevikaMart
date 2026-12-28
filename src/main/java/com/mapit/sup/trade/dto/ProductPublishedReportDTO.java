package com.mapit.sup.trade.dto;

import java.math.BigDecimal;
import java.sql.Date;

public class ProductPublishedReportDTO {
	private Long productId;
    private String productName;
    private String hindiName;
    private String shgName;
    private String district;
    private String block;
    private String category;
    private String categoryHindi;
    private BigDecimal mrp;
    private BigDecimal sellingPrice;
    private Date listingDate;
    private String statusText;
    private String memberType;
   
  
	public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getHindiName() { return hindiName; }
    public void setHindiName(String hindiName) { this.hindiName = hindiName; }

    public String getShgName() { return shgName; }
    public void setShgName(String shgName) { this.shgName = shgName; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getCategoryHindi() { return categoryHindi; }
    public void setCategoryHindi(String categoryHindi) { this.categoryHindi = categoryHindi; }

    public BigDecimal getMrp() { return mrp; }
    public void setMrp(BigDecimal mrp) { this.mrp = mrp; }

    public BigDecimal getSellingPrice() { return sellingPrice; }
    public void setSellingPrice(BigDecimal sellingPrice) { this.sellingPrice = sellingPrice; }

    public Date getListingDate() { return listingDate; }
    public void setListingDate(Date listingDate) { this.listingDate = listingDate; }

    public String getStatusText() { return statusText; }
    public void setStatusText(String statusText) { this.statusText = statusText; }
    
    public String getMemberType() {
  		return memberType;
  	}
  	public void setMemberType(String memberType) {
  		this.memberType = memberType;
  	}

}
