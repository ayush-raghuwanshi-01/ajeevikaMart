package com.mapit.sup.trade.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShgRegistrationReportDTO {
	
	private String shgId;
    private String shgName;
    private String district;
    private String block;
    private LocalDate registrationDate;
    private String contactPerson;
    private String mobileNumber;
    private String status;
    private LocalDate onboardingCompletionDate;
    private Integer totalProductPublished;
    private Integer totalOrderReceived;
    private BigDecimal totalRevenue;

}
