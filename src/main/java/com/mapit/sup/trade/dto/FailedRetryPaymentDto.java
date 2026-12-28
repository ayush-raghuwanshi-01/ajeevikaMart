package com.mapit.sup.trade.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class FailedRetryPaymentDto {
    private Long detailId;
    private Long originalSanctionOrderNumber;
    private String portalReferenceNo;
    private String beneficiaryId;
    private String shgMemberCode;
    private String shgMemberName;
    private String maskedAccountNumber;
    private String ifscCode;
    private String orderNo;
    private String productName;
    private String hindiName;
    private BigDecimal amount;
    private Integer paymentStatusId;
    private String failureReason;
    private LocalDateTime lastSyncAt;

    public Long getDetailId() { return detailId; }
    public void setDetailId(Long detailId) { this.detailId = detailId; }
    public Long getOriginalSanctionOrderNumber() { return originalSanctionOrderNumber; }
    public void setOriginalSanctionOrderNumber(Long value) { this.originalSanctionOrderNumber = value; }
    public String getPortalReferenceNo() { return portalReferenceNo; }
    public void setPortalReferenceNo(String portalReferenceNo) { this.portalReferenceNo = portalReferenceNo; }
    public String getBeneficiaryId() { return beneficiaryId; }
    public void setBeneficiaryId(String beneficiaryId) { this.beneficiaryId = beneficiaryId; }
    public String getShgMemberCode() { return shgMemberCode; }
    public void setShgMemberCode(String shgMemberCode) { this.shgMemberCode = shgMemberCode; }
    public String getShgMemberName() { return shgMemberName; }
    public void setShgMemberName(String shgMemberName) { this.shgMemberName = shgMemberName; }
    public String getMaskedAccountNumber() { return maskedAccountNumber; }
    public void setMaskedAccountNumber(String maskedAccountNumber) { this.maskedAccountNumber = maskedAccountNumber; }
    public String getIfscCode() { return ifscCode; }
    public void setIfscCode(String ifscCode) { this.ifscCode = ifscCode; }
    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public String getHindiName() { return hindiName; }
    public void setHindiName(String hindiName) { this.hindiName = hindiName; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public Integer getPaymentStatusId() { return paymentStatusId; }
    public void setPaymentStatusId(Integer paymentStatusId) { this.paymentStatusId = paymentStatusId; }
    public String getFailureReason() { return failureReason; }
    public void setFailureReason(String failureReason) { this.failureReason = failureReason; }
    public LocalDateTime getLastSyncAt() { return lastSyncAt; }
    public void setLastSyncAt(LocalDateTime lastSyncAt) { this.lastSyncAt = lastSyncAt; }
}
