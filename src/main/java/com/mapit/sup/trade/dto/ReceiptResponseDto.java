package com.mapit.sup.trade.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

public class ReceiptResponseDto {
    //all field required to showString getShgCode();
    private Long receiptNo;
    private String shgCode;  //<-supplierId
    private String shgName;
    private String shgBlock;
    private String shgDistrict;

    private String productName;
    private String productNameHindi;
    private String categoryName;
    private String categoryNameHindi;
    private String subCategoryName;
    private String subCategoryNameHindi;

    private String warehouseName;
    private String warehouseNameHindi;
    private String unit;

    // Money & quantity → BigDecimal (future safe)
    private BigDecimal itemRate;
    private BigDecimal receiveQuantity;
    private BigDecimal itemAmount;
    private BigDecimal totalAmount;

    private String hsnCode;

    private BigDecimal sgstPercent;
    private BigDecimal cgstPercent;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDateTime dateRecieved;

    private Long warehouseId;

    private List<String> shgMembersName;

    private Long productMappingId; // product_supplier_mapping_id

    private String gstNo; 

    public String getGstNo() {
        return gstNo;
    }

    public void setGstNo(String gstNo) {
        this.gstNo = gstNo;
    }

    //getter and setters


    public Long getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(Long receiptNo) {
        this.receiptNo = receiptNo;
    }

    public String getShgCode() {
        return shgCode;
    }


    public LocalDateTime getDateRecieved() {
        return dateRecieved;
    }

    public void setDateRecieved(LocalDateTime dateRecieved) {
        this.dateRecieved = dateRecieved;
    }

    public void setShgCode(String shgCode) {
        this.shgCode = shgCode;
    }

    public String getShgName() {
        return shgName;
    }

    public void setShgName(String shgName) {
        this.shgName = shgName;
    }

    public String getShgBlock() {
        return shgBlock;
    }

    public void setShgBlock(String shgBlock) {
        this.shgBlock = shgBlock;
    }

    public String getShgDistrict() {
        return shgDistrict;
    }

    public void setShgDistrict(String shgDistrict) {
        this.shgDistrict = shgDistrict;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductNameHindi() {
        return productNameHindi;
    }

    public void setProductNameHindi(String productNameHindi) {
        this.productNameHindi = productNameHindi;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryNameHindi() {
        return categoryNameHindi;
    }

    public void setCategoryNameHindi(String categoryNameHindi) {
        this.categoryNameHindi = categoryNameHindi;
    }

    public String getSubCategoryName() {
        return subCategoryName;
    }

    public void setSubCategoryName(String subCategoryName) {
        this.subCategoryName = subCategoryName;
    }

    public String getSubCategoryNameHindi() {
        return subCategoryNameHindi;
    }

    public void setSubCategoryNameHindi(String subCategoryNameHindi) {
        this.subCategoryNameHindi = subCategoryNameHindi;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getWarehouseNameHindi() {
        return warehouseNameHindi;
    }

    public void setWarehouseNameHindi(String warehouseNameHindi) {
        this.warehouseNameHindi = warehouseNameHindi;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getItemRate() {
        return itemRate;
    }

    public void setItemRate(BigDecimal itemRate) {
        this.itemRate = itemRate;
    }

    public BigDecimal getReceiveQuantity() {
        return receiveQuantity;
    }

    public void setReceiveQuantity(BigDecimal receiveQuantity) {
        this.receiveQuantity = receiveQuantity;
    }

    public BigDecimal getItemAmount() {
        return itemAmount;
    }

    public void setItemAmount(BigDecimal itemAmount) {
        this.itemAmount = itemAmount;
    }

    public List<String> getShgMembersName() {
        return shgMembersName;
    }

    public void setShgMembersName(List<String> shgMembersName) {
        this.shgMembersName = shgMembersName;
    }

    public String getHsnCode() {
        return hsnCode;
    }

    public void setHsnCode(String hsnCode) {
        this.hsnCode = hsnCode;
    }

    public BigDecimal getSgstPercent() {
        return sgstPercent;
    }

    public void setSgstPercent(BigDecimal sgstPercent) {
        this.sgstPercent = sgstPercent;
    }

    public BigDecimal getCgstPercent() {
        return cgstPercent;
    }

    public void setCgstPercent(BigDecimal cgstPercent) {
        this.cgstPercent = cgstPercent;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
    }

    public Long getProductMappingId() {
        return productMappingId;
    }

    public void setProductMappingId(Long productMappingId) {
        this.productMappingId = productMappingId;
    }
}
