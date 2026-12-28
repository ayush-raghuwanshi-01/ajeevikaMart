package com.mapit.sup.trade.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductCatlogReportDTO {
	
	 private String productId;
	    private String productName;
	    private String categoryName;
	    private String shgGroupCode;
	    private String shgName;
	    private String shgDistrict;
	    private String mappingStatus;
	    private String dataSubmittedDate;
	    private String warehouseName;
	    private String listingDate;
	    private String price;
	    private String productStatus;
	    private String submissionDate;
	    private String verifiedDate;
	    private String approveRejectDate;
	    private String timeTaken;

}
