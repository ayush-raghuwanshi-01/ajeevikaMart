package com.mapit.sup.trade.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class shgUserReportDTO {
	

    private static final long serialVersionUID = 1L;

    // --- Location / Demography ---
    private String districtDemographyId;
    private String districtName;
    private String blockDemographyId;
    private String blockName;

    // --- Registration / SHG Details ---
    private String stateId;
    private String regShgGroupCode;
    private String regShgGroupName;
    private String regMobileNo;
    private String altMobileNo;
    private String contactPerson;
    private String registrationDate;

    private String isApprovedByBlock;
    private String isApprovedByDistrict;
    private String isApprovedByState;

    private String onBoardingDate;
    private String approvedByStateUserId;

    private int totalProductsPublished;
    private int totalOrdersReceived;
    private String warehouseName;
    private double totalRevenue;

    private String top3Products;      


}



