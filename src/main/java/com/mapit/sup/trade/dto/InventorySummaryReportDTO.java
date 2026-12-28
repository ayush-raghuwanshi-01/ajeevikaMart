package com.mapit.sup.trade.dto;

public class InventorySummaryReportDTO {
	
	private String warehouseName;
    private Long productId;
    private String productName;
    private String hindiName;
    private String warehouseNameHindi;
    private String shgName;
    private Integer stockIn;
    private Integer stockOut;

    public String getWarehouseName() {
        return warehouseName;
    }
    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public Long getProductId() {
        return productId;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getHindiName() {
        return hindiName;
    }
    public void setHindiName(String hindiName) {
        this.hindiName = hindiName;
    }

    public String getWarehouseNameHindi() {
        return warehouseNameHindi;
    }
    public void setWarehouseNameHindi(String warehouseNameHindi) {
        this.warehouseNameHindi = warehouseNameHindi;
    }

    public String getShgName() {
        return shgName;
    }
    public void setShgName(String shgName) {
        this.shgName = shgName;
    }

    public Integer getStockIn() {
        return stockIn;
    }
    public void setStockIn(Integer stockIn) {
        this.stockIn = stockIn;
    }

    public Integer getStockOut() {
        return stockOut;
    }
    public void setStockOut(Integer stockOut) {
        this.stockOut = stockOut;
    }

}
