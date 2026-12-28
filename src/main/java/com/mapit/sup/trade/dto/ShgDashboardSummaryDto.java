package com.mapit.sup.trade.dto;


import java.math.BigDecimal;
import java.util.List;


public class ShgDashboardSummaryDto {
    
   
    private BigDecimal totalSale;

  
    private Long activeShgCount;

  
    private Long totalProductCount;

   
    private List<CategoryDistributionDto> categoryDistribution;

    // --- Inner DTO for Category Distribution ---
    
    public static class CategoryDistributionDto {
        private String categoryName;
        private Long productCount;

        // Constructor
        public CategoryDistributionDto(String categoryName, Long productCount) {
            this.categoryName = categoryName;
            this.productCount = productCount;
        }

        // Getters and Setters
        public String getCategoryName() {
            return categoryName;
        }

        public void setCategoryName(String categoryName) {
            this.categoryName = categoryName;
        }

        public Long getProductCount() {
            return productCount;
        }

        public void setProductCount(Long productCount) {
            this.productCount = productCount;
        }
    }
    
    // --- Main DTO Getters and Setters ---

    public BigDecimal getTotalSale() {
        return totalSale;
    }

    public void setTotalSale(BigDecimal totalSale) {
        this.totalSale = totalSale;
    }

    public Long getActiveShgCount() {
        return activeShgCount;
    }

    public void setActiveShgCount(Long activeShgCount) {
        this.activeShgCount = activeShgCount;
    }

    public Long getTotalProductCount() {
        return totalProductCount;
    }

    public void setTotalProductCount(Long totalProductCount) {
        this.totalProductCount = totalProductCount;
    }

    public List<CategoryDistributionDto> getCategoryDistribution() {
        return categoryDistribution;
    }

    public void setCategoryDistribution(List<CategoryDistributionDto> categoryDistribution) {
        this.categoryDistribution = categoryDistribution;
    }
}