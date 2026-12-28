package com.mapit.sup.trade.dto;


import java.math.BigDecimal; 

public class ShgDashboardSummaryCountsDto {
    
    private BigDecimal totalSale; 
    private Long totalConfirmedCount;
    private Long totalCancelledCount;
    private Long totalReturnedCount;

    // Getters and Setters
    
    public BigDecimal getTotalSale() {
        return totalSale;
    }

    public void setTotalSale(BigDecimal totalSale) {
        this.totalSale = totalSale;
    }

	public Long getTotalConfirmedCount() {
		return totalConfirmedCount;
	}

	public void setTotalConfirmedCount(Long totalConfirmedCount) {
		this.totalConfirmedCount = totalConfirmedCount;
	}

	public Long getTotalCancelledCount() {
		return totalCancelledCount;
	}

	public void setTotalCancelledCount(Long totalCancelledCount) {
		this.totalCancelledCount = totalCancelledCount;
	}

	public Long getTotalReturnedCount() {
		return totalReturnedCount;
	}

	public void setTotalReturnedCount(Long totalReturnedCount) {
		this.totalReturnedCount = totalReturnedCount;
	}
    
   
}