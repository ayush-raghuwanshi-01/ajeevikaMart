package com.mapit.sup.trade.dto;

import java.util.ArrayList;
import java.util.List;

public class InventoryProductDTO {
    public Long inventoryId;

    public Long productMasterId;
    public String productName;
    public String hindiName;

    public Long categoryId;
    public String categoryName;
    public String categoryNameHindi;

    public Long subCategoryId;
    public String subCategoryName;
    public String subCategoryNameHindi;

    public Double salePrice;
    public Double quantityAvailable;

    public String supplierId;
    /** SHG group name from srlm_shg_master (storefront display). */
    public String shgGroupName;
    /** District from srlm_shg_master (storefront display). */
    public String districtName;

    public String imageUrl1;
    public String imageUrl2;
    public String imageUrl3;
    public String imageUrl4;
    public String imageUrl5;

    public List<String> images = new ArrayList<String>();
    
    public Double msp;
    public Double discountPercent;
    
    public Double mrp;
    public Double discountAmount;
    public Double gstCgstAmount;
    public Double gstSgstAmount;
    public Double gstIgstAmount;
    public Double gstTotalAmount;
    public Double mrpWithGst;   // derived = MRP + GST
    public Boolean hasDiscount;
    
    public Double avgRating;
    public Long totalReviews;

    public String flipkartProductLink;
    public String amazonProductLink;
    public String otherEcommerceLink;

}
