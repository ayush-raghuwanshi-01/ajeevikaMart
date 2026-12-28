package com.mapit.sup.trade.dto;

import java.math.BigDecimal;

public class TotalSaleSummary {
    
    private String financialYear;
    private BigDecimal totalSalesAmount;
    
    // Constructor for JPQL/Criteria API Result
    public TotalSaleSummary(String financialYear, BigDecimal totalSalesAmount) {
        this.financialYear = financialYear;
        this.totalSalesAmount = totalSalesAmount;
    }
    
    // Getters and Setters
    public String getFinancialYear() {
        return financialYear;
    }

    public void setFinancialYear(String financialYear) {
        this.financialYear = financialYear;
    }

    public BigDecimal getTotalSalesAmount() {
        return totalSalesAmount;
    }

    public void setTotalSalesAmount(BigDecimal totalSalesAmount) {
        this.totalSalesAmount = totalSalesAmount;
    }
}