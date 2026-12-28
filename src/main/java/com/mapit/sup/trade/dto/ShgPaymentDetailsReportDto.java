package com.mapit.sup.trade.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ShgPaymentDetailsReportDto {

    private Long orderId;
    private String orderNumber;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime orderDate;

    private Long orderStatusId;
    private String paymentStatus;
    private BigDecimal totalAmount;
    private Boolean isCancelled;

    private Long orderItemId;
    private String productSku;
    private String productName;
    private Long quantity;
    private BigDecimal unitPrice;
    private BigDecimal itemTotal;

    private String productCode;
    private String masterProductName;
    private String hindiName;

    private Long psmId;
    private BigDecimal priceMsp;
    private BigDecimal priceMrp;
    private String supplierEntityType;

    private String shgGroupCode;
    private String shgGroupName;
    private String shgMobile;
    private Long stateId;
    private Long districtId;
    private Long blockId;
    private Long warehouseId;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    private LocalDate deliveryDate;

    private Boolean isSanctioned;
    private Integer memberCount;
    private Integer invalidMemberCount;
    private BigDecimal payableAmount;
    private Boolean eligibleForSanction = Boolean.FALSE;
    private List<String> validationErrors = new ArrayList<>();
    private List<ShgMemberBankDetailsDto> memberBankDetailsDtoList = new ArrayList<>();

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public Long getOrderStatusId() {
        return orderStatusId;
    }

    public void setOrderStatusId(Long orderStatusId) {
        this.orderStatusId = orderStatusId;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Boolean getCancelled() {
        return isCancelled;
    }

    public void setCancelled(Boolean cancelled) {
        isCancelled = cancelled;
    }

    public Long getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(Long orderItemId) {
        this.orderItemId = orderItemId;
    }

    public String getProductSku() {
        return productSku;
    }

    public void setProductSku(String productSku) {
        this.productSku = productSku;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getQuantity() {
        return quantity;
    }

    public void setQuantity(Long quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getItemTotal() {
        return itemTotal;
    }

    public void setItemTotal(BigDecimal itemTotal) {
        this.itemTotal = itemTotal;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getMasterProductName() {
        return masterProductName;
    }

    public void setMasterProductName(String masterProductName) {
        this.masterProductName = masterProductName;
    }

    public String getHindiName() {
        return hindiName;
    }

    public void setHindiName(String hindiName) {
        this.hindiName = hindiName;
    }

    public Long getPsmId() {
        return psmId;
    }

    public void setPsmId(Long psmId) {
        this.psmId = psmId;
    }

    public BigDecimal getPriceMsp() {
        return priceMsp;
    }

    public void setPriceMsp(BigDecimal priceMsp) {
        this.priceMsp = priceMsp;
    }

    public BigDecimal getPriceMrp() {
        return priceMrp;
    }

    public void setPriceMrp(BigDecimal priceMrp) {
        this.priceMrp = priceMrp;
    }

    public String getSupplierEntityType() {
        return supplierEntityType;
    }

    public void setSupplierEntityType(String supplierEntityType) {
        this.supplierEntityType = supplierEntityType;
    }

    public String getShgGroupCode() {
        return shgGroupCode;
    }

    public void setShgGroupCode(String shgGroupCode) {
        this.shgGroupCode = shgGroupCode;
    }

    public String getShgGroupName() {
        return shgGroupName;
    }

    public void setShgGroupName(String shgGroupName) {
        this.shgGroupName = shgGroupName;
    }

    public String getShgMobile() {
        return shgMobile;
    }

    public void setShgMobile(String shgMobile) {
        this.shgMobile = shgMobile;
    }

    public Long getStateId() {
        return stateId;
    }

    public void setStateId(Long stateId) {
        this.stateId = stateId;
    }

    public Long getDistrictId() {
        return districtId;
    }

    public void setDistrictId(Long districtId) {
        this.districtId = districtId;
    }

    public Long getBlockId() {
        return blockId;
    }

    public void setBlockId(Long blockId) {
        this.blockId = blockId;
    }

    public Long getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
    }

    public LocalDate getDeliveryDate() { return deliveryDate; }

    public void setDeliveryDate(LocalDate deliveryDate) { this.deliveryDate = deliveryDate; }

    public Boolean getSanctioned() {
        return isSanctioned;
    }

    public void setSanctioned(Boolean sanctioned) {
        isSanctioned = sanctioned;
    }

    public Integer getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(Integer memberCount) {
        this.memberCount = memberCount;
    }

    public Integer getInvalidMemberCount() {
        return invalidMemberCount;
    }

    public void setInvalidMemberCount(Integer invalidMemberCount) {
        this.invalidMemberCount = invalidMemberCount;
    }

    public BigDecimal getPayableAmount() {
        return payableAmount;
    }

    public void setPayableAmount(BigDecimal payableAmount) {
        this.payableAmount = payableAmount;
    }

    public Boolean getEligibleForSanction() {
        return eligibleForSanction;
    }

    public void setEligibleForSanction(Boolean eligibleForSanction) {
        this.eligibleForSanction = eligibleForSanction;
    }

    public List<String> getValidationErrors() {
        return validationErrors;
    }

    public void setValidationErrors(List<String> validationErrors) {
        this.validationErrors = validationErrors;
    }

    public List<ShgMemberBankDetailsDto> getMemberBankDetailsDtoList() {
        return memberBankDetailsDtoList;
    }

    public void setMemberBankDetailsDtoList(List<ShgMemberBankDetailsDto> memberBankDetailsDtoList) {
        this.memberBankDetailsDtoList = memberBankDetailsDtoList;
    }
}
