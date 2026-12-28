package com.mapit.sup.trade.dto;

public class ReceiptRequestDto {

    //private Long id;
   // private Long receiptNo;
    private Long warehouseId;
    private Long productMasterId;
    private Long productMappingId;
    private Long categoryId;
    private Long subCategoryId;
    private String supplierId;
    private String supplierEntityType;
    private Long uomId;
    private String batchNo;
    private String hsnCode;

    private Double mrp;
    private Double msp;
    private Double salePrice;
    private Double sgstPercent  ;   //percentage
    private Double cgstPercent  ;  //percentage


    private Double receivedQuantity;  //totalQuantity

//    private Long financialYearId;



    //getter and setters

    public ReceiptRequestDto() {
    }



//    public Long getReceiptNo() {
//        return receiptNo;
//    }
//
//    public void setReceiptNo(Long receiptNo) {
//        this.receiptNo = receiptNo;
//    }

//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public Long getId() {
//        return id;
//    }

    public Long getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
    }

    public Long getProductMasterId() {
        return productMasterId;
    }

    public void setProductMasterId(Long productMasterId) {
        this.productMasterId = productMasterId;
    }

    public Long getProductMappingId() {
        return productMappingId;
    }

    public void setProductMappingId(Long productMappingId) {
        this.productMappingId = productMappingId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getSubCategoryId() {
        return subCategoryId;
    }

    public void setSubCategoryId(Long subCategoryId) {
        this.subCategoryId = subCategoryId;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public String getSupplierEntityType() {
        return supplierEntityType;
    }

    public void setSupplierEntityType(String supplierEntityType) {
        this.supplierEntityType = supplierEntityType;
    }

    public Long getUomId() {
        return uomId;
    }

    public void setUomId(Long uomId) {
        this.uomId = uomId;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getHsnCode() {
        return hsnCode;
    }

    public void setHsnCode(String hsnCode) {
        this.hsnCode = hsnCode;
    }

    public Double getMrp() {
        return mrp;
    }

    public void setMrp(Double mrp) {
        this.mrp = mrp;
    }

    public Double getMsp() {
        return msp;
    }

    public void setMsp(Double msp) {
        this.msp = msp;
    }

    public Double getSgstPercent() {
        return sgstPercent;
    }

    public void setSgstPercent(Double sgstPercent) {
        this.sgstPercent = sgstPercent;
    }

    public Double getCgstPercent() {
        return cgstPercent;
    }

    public void setCgstPercent(Double cgstPercent) {
        this.cgstPercent = cgstPercent;
    }

    public Double getSalePrice() {
        return salePrice;
    }

    public void setSalePrice(Double salePrice) {
        this.salePrice = salePrice;
    }

    public Double getReceivedQuantity() {
        return receivedQuantity;
    }

    public void setReceivedQuantity(Double receivedQuantity) {
        this.receivedQuantity = receivedQuantity;
    }

//    public Long getFinancialYearId() {
//        return financialYearId;
//    }
//
//    public void setFinancialYearId(Long financialYearId) {
//        this.financialYearId = financialYearId;
//    }
}
