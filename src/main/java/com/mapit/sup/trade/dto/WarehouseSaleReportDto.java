package com.mapit.sup.trade.dto;

import java.math.BigDecimal;

public class WarehouseSaleReportDto {
	private String warehouseName;
    private String productName;
    private Long saleQuantity;
    private BigDecimal saleValue; // Revenue is often stored as BigDecimal

    // Default Constructor
    public WarehouseSaleReportDto() {}

    // Constructor to map the Object array result from the Native Query
    public WarehouseSaleReportDto(Object[] row) {
        if (row != null && row.length >= 4) {
            // Index 0: wh.name (String)
            this.warehouseName = (String) row[0];
            
            // Index 1: pm.product_name (String)
            this.productName = (String) row[1];
            
            // Index 2: SUM(oi.quantity) (BigInteger/Long)
            // Using Number for robust casting
            if (row[2] instanceof Number) {
                this.saleQuantity = ((Number) row[2]).longValue();
            }
            
            // Index 3: SUM(oi.total_price) (BigDecimal)
            // Assuming total_price is of type DECIMAL/NUMERIC in DB
            if (row[3] instanceof BigDecimal) {
                this.saleValue = (BigDecimal) row[3];
            }
        }
    }

    // Getters and Setters (जरूरी हैं लेकिन यहाँ संक्षिप्तता के लिए छोड़े गए हैं)
    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getSaleQuantity() {
        return saleQuantity;
    }

    public void setSaleQuantity(Long saleQuantity) {
        this.saleQuantity = saleQuantity;
    }

    public BigDecimal getSaleValue() {
        return saleValue;
    }

    public void setSaleValue(BigDecimal saleValue) {
        this.saleValue = saleValue;
    }
}
