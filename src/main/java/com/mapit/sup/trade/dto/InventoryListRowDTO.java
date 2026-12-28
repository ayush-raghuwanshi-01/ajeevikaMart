package com.mapit.sup.trade.dto;

public class InventoryListRowDTO {
	public Long id;
	public String warehouseName;
	public String warehouseNameHindi;
	public Long productMasterId;
	public Long categoryId;
	public Long subCategoryId;
	public Double quantityAvailable;
	//public Double salePrice;
	
	//Fields for UI
	public String productName;
	public String hindiName;
	public String categoryName;
	public String categoryNameHindi;
	public Double sellingPrice;
	public String imagePath;
	public Long inventoryId;
	public String supplierId;
	/** SHG group name from srlm_shg_master (storefront display). */
	public String shgGroupName;
	/** District from srlm_shg_master (storefront display). */
	public String districtName;
	public Double sgst;
	public Double cgst;
	public Double igst;
	
	public String isEnabled;
	public Long minQuantity;
	public Long maxQuantity;
	
	public Double discountedMSP;
	
	public Double discountPercent;
	public Double msp;
	
	public Double discountAmount;
	public Double gstCgstAmount;
	public Double gstSgstAmount;
	public Double gstIgstAmount;
	public Double gstTotalAmount;
	public Double salePrice;
	   
	public Double mrp;
	public Double mrpWithGst;   // derived (MRP + GST)
	public Boolean hasDiscount;
	
	public Double avgRating;
	public Long totalReviews;

	public String flipkartProductLink;
	public String amazonProductLink;
	public String otherEcommerceLink;

}
