package com.mapit.sup.trade.dto;

import java.math.BigDecimal;

public class ShgProductSaleDto {
	private String shgName;
	private String productName;
	private Long totalQuantity;
	private BigDecimal totalRevenue;

	public ShgProductSaleDto() {
	}

	public ShgProductSaleDto(Object[] row) {
		if (row != null && row.length >= 4) {
			this.shgName = (String) row[0];

			this.productName = (String) row[1];

			if (row[2] instanceof Number) {
				this.totalQuantity = ((Number) row[2]).longValue();
			} else {
				this.totalQuantity = 0L;
			}

			if (row[3] instanceof BigDecimal) {
				this.totalRevenue = (BigDecimal) row[3];
			} else {
				this.totalRevenue = BigDecimal.ZERO;
			}
		}
	}

	public String getShgName() {
		return shgName;
	}

	public void setShgName(String shgName) {
		this.shgName = shgName;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Long getTotalQuantity() {
		return totalQuantity;
	}

	public void setTotalQuantity(Long totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	public BigDecimal getTotalRevenue() {
		return totalRevenue;
	}

	public void setTotalRevenue(BigDecimal totalRevenue) {
		this.totalRevenue = totalRevenue;
	}
}
