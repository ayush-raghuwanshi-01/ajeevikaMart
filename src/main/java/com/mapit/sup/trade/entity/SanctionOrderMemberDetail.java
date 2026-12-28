package com.mapit.sup.trade.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
@Table(name = "sanction_order_member_detail")
public class SanctionOrderMemberDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sanction_order_master_id")
    private SanctionOrderMaster sanctionOrderMaster;

    private Long sanctionOrderNumber;
    private String portalReferenceNo;
    private String beneficiaryId;
    private String shgMemberCode;
    private String shgMemberName;
    private String paymentReceiverNameEn;
    private String gender;
    private String socialCategory;
    private String accountNumber;
    private String bankName;
    private String branchName;
    private String ifscCode;
    private BigDecimal individualAmount;
    private String address;
    private String emailId;
    private String mobileNo;
    private Long orderItemId;
    private Long orderId;
    private String orderNo;
    private Long sanctionOrderStatusId;
    private String shgCode;
    private String shgName;
    private String shgMobile;
    private Long psmId;
    private String productName;
    private Long warehouseId;
    private Long stateId;
    private Long districtId;
    private Long blockId;
    private Integer paymentMode;
    private Long schemeId;
    private Integer soType;
    @Column(name = "original_detail_id")
    private Long originalDetailId;

    @Column(name = "original_portal_reference_no", length = 50)
    private String originalPortalReferenceNo;

    @Column(name = "retry_count", nullable = false)
    private Integer retryCount;

    @Column(name = "retry_status", length = 30)
    private String retryStatus;

    @Column(name = "retried_in_so_number")
    private Long retriedInSoNumber;
    private Integer frequencyValue;
    private Integer paymentYear;
    private String unipayReferenceNo;
    private String bankTransactionNo;
    private Integer paymentStatusId;
    private Boolean isPaymentFailed;
    private String failureReason;
    private String responseDate;
    private LocalDateTime lastSyncAt;
    private LocalDateTime dateCreated;
    private String createdBy;
    private String modifiedBy;
    private LocalDateTime modifiedAt;
    private Boolean isActive;
    private String validationMessage;

    @PrePersist
    public void prePersist() {
        if (dateCreated == null) {
            dateCreated = LocalDateTime.now();
        }
        if (isPaymentFailed == null) {
            isPaymentFailed = Boolean.FALSE;
        }
        if (isActive == null) {
            isActive = Boolean.TRUE;
        }
        if (retryCount == null) {
            retryCount = 0;
        }
    }

    @PreUpdate
    public void preUpdate() {
        modifiedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SanctionOrderMaster getSanctionOrderMaster() {
        return sanctionOrderMaster;
    }

    public void setSanctionOrderMaster(SanctionOrderMaster sanctionOrderMaster) {
        this.sanctionOrderMaster = sanctionOrderMaster;
    }

    public Long getSanctionOrderNumber() {
        return sanctionOrderNumber;
    }

    public void setSanctionOrderNumber(Long sanctionOrderNumber) {
        this.sanctionOrderNumber = sanctionOrderNumber;
    }

    public String getPortalReferenceNo() {
        return portalReferenceNo;
    }

    public void setPortalReferenceNo(String portalReferenceNo) {
        this.portalReferenceNo = portalReferenceNo;
    }

    public String getBeneficiaryId() {
        return beneficiaryId;
    }

    public void setBeneficiaryId(String beneficiaryId) {
        this.beneficiaryId = beneficiaryId;
    }

    public String getShgMemberCode() {
        return shgMemberCode;
    }

    public void setShgMemberCode(String shgMemberCode) {
        this.shgMemberCode = shgMemberCode;
    }

    public String getShgMemberName() {
        return shgMemberName;
    }

    public void setShgMemberName(String shgMemberName) {
        this.shgMemberName = shgMemberName;
    }

    public String getPaymentReceiverNameEn() {
        return paymentReceiverNameEn;
    }

    public void setPaymentReceiverNameEn(String paymentReceiverNameEn) {
        this.paymentReceiverNameEn = paymentReceiverNameEn;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getSocialCategory() {
        return socialCategory;
    }

    public void setSocialCategory(String socialCategory) {
        this.socialCategory = socialCategory;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public BigDecimal getIndividualAmount() {
        return individualAmount;
    }

    public void setIndividualAmount(BigDecimal individualAmount) {
        this.individualAmount = individualAmount;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public Long getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(Long orderItemId) {
        this.orderItemId = orderItemId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public Long getSanctionOrderStatusId() {
        return sanctionOrderStatusId;
    }

    public void setSanctionOrderStatusId(Long sanctionOrderStatusId) {
        this.sanctionOrderStatusId = sanctionOrderStatusId;
    }

    public String getShgCode() {
        return shgCode;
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

    public String getShgMobile() {
        return shgMobile;
    }

    public void setShgMobile(String shgMobile) {
        this.shgMobile = shgMobile;
    }

    public Long getPsmId() {
        return psmId;
    }

    public void setPsmId(Long psmId) {
        this.psmId = psmId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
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

    public Integer getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(Integer paymentMode) {
        this.paymentMode = paymentMode;
    }

    public Long getSchemeId() {
        return schemeId;
    }

    public void setSchemeId(Long schemeId) {
        this.schemeId = schemeId;
    }

    public Integer getSoType() {
        return soType;
    }

    public void setSoType(Integer soType) {
        this.soType = soType;
    }

    public Long getOriginalDetailId() {
        return originalDetailId;
    }

    public void setOriginalDetailId(Long originalDetailId) {
        this.originalDetailId = originalDetailId;
    }

    public String getOriginalPortalReferenceNo() {
        return originalPortalReferenceNo;
    }

    public void setOriginalPortalReferenceNo(String originalPortalReferenceNo) {
        this.originalPortalReferenceNo = originalPortalReferenceNo;
    }

    public Integer getRetryCount() {
        return retryCount;
    }

    public void setRetryCount(Integer retryCount) {
        this.retryCount = retryCount;
    }

    public String getRetryStatus() {
        return retryStatus;
    }

    public void setRetryStatus(String retryStatus) {
        this.retryStatus = retryStatus;
    }

    public Long getRetriedInSoNumber() {
        return retriedInSoNumber;
    }

    public void setRetriedInSoNumber(Long retriedInSoNumber) {
        this.retriedInSoNumber = retriedInSoNumber;
    }

    public Integer getFrequencyValue() {
        return frequencyValue;
    }

    public void setFrequencyValue(Integer frequencyValue) {
        this.frequencyValue = frequencyValue;
    }

    public Integer getPaymentYear() {
        return paymentYear;
    }

    public void setPaymentYear(Integer paymentYear) {
        this.paymentYear = paymentYear;
    }

    public String getUnipayReferenceNo() {
        return unipayReferenceNo;
    }

    public void setUnipayReferenceNo(String unipayReferenceNo) {
        this.unipayReferenceNo = unipayReferenceNo;
    }

    public String getBankTransactionNo() {
        return bankTransactionNo;
    }

    public void setBankTransactionNo(String bankTransactionNo) {
        this.bankTransactionNo = bankTransactionNo;
    }

    public Integer getPaymentStatusId() {
        return paymentStatusId;
    }

    public void setPaymentStatusId(Integer paymentStatusId) {
        this.paymentStatusId = paymentStatusId;
    }

    public Boolean getIsPaymentFailed() {
        return isPaymentFailed;
    }

    public void setIsPaymentFailed(Boolean paymentFailed) {
        isPaymentFailed = paymentFailed;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }

    public String getResponseDate() {
        return responseDate;
    }

    public void setResponseDate(String responseDate) {
        this.responseDate = responseDate;
    }

    public LocalDateTime getLastSyncAt() {
        return lastSyncAt;
    }

    public void setLastSyncAt(LocalDateTime lastSyncAt) {
        this.lastSyncAt = lastSyncAt;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(String modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public LocalDateTime getModifiedAt() {
        return modifiedAt;
    }

    public void setModifiedAt(LocalDateTime modifiedAt) {
        this.modifiedAt = modifiedAt;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }

    public String getValidationMessage() {
        return validationMessage;
    }

    public void setValidationMessage(String validationMessage) {
        this.validationMessage = validationMessage;
    }
}



