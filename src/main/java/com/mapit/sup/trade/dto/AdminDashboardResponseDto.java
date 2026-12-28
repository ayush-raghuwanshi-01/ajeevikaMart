package com.mapit.sup.trade.dto;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

public class AdminDashboardResponseDto {
	private List<CategorySalesDTO> topCategories;
    // फील्ड का टाइप List<ConversionDTO> से बदलकर HashMap<String, Long> किया गया है
    private HashMap<String, Long> conversionStats;
    private long totalShg;
    private BigDecimal totalSaleAmount;
    private List<DistrictProductCountDto> districtProductCounts;
    
    
    
	public AdminDashboardResponseDto() {
		super();
	}
	
	public AdminDashboardResponseDto(List<CategorySalesDTO> topCategories, HashMap<String, Long> conversionStats, // Constructor updated
			long totalShg, BigDecimal totalSaleAmount, List<DistrictProductCountDto> districtProductCounts) {
		super();
		this.topCategories = topCategories;
		this.conversionStats = conversionStats; // Field assignment updated
		this.totalShg = totalShg;
		this.totalSaleAmount = totalSaleAmount;
		this.districtProductCounts = districtProductCounts;
	}

	public List<CategorySalesDTO> getTopCategories() {
		return topCategories;
	}
	public void setTopCategories(List<CategorySalesDTO> topCategories) {
		this.topCategories = topCategories;
	}
    // Getter का रिटर्न टाइप List<ConversionDTO> से बदलकर HashMap<String, Long> किया गया है
	public HashMap<String, Long> getConversionStats() {
		return conversionStats;
	}
    // Setter का पैरामीटर और लॉजिक दोनों HashMap<String, Long> के लिए अपडेट किया गया है
	public void setConversionStats(HashMap<String, Long> conversionStats) { 
		this.conversionStats = conversionStats;
	}
	public long getTotalShg() {
		return totalShg;
	}
	public void setTotalShg(long totalShg) {
		this.totalShg = totalShg;
	}
	public BigDecimal getTotalSaleAmount() {
		return totalSaleAmount;
	}
	public void setTotalSaleAmount(BigDecimal totalSaleAmount) {
		this.totalSaleAmount = totalSaleAmount;
	}

	public List<DistrictProductCountDto> getDistrictProductCounts() {
		return districtProductCounts;
	}

	public void setDistrictProductCounts(List<DistrictProductCountDto> districtProductCounts) {
		this.districtProductCounts = districtProductCounts;
	} 
	private String message;

	public String getMessage() {
	    return message;
	}

	public void setMessage(String message) {
	    this.message = message;
	}
    
    
    
    
}