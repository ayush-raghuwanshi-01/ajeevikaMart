package com.mapit.sup.trade.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "sanction_order_master")
public class SanctionOrderMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sanction_order_number", nullable = false, unique = true)
    private Long sanctionOrderNumber;

    private Long warehouseId;
    private Long schemeId;
    private Integer paymentMode;
    private Integer soType;
    @Column(name = "original_sanction_order_number")
    private Long originalSanctionOrderNumber;

    @Column(name = "retry_sequence", nullable = false)
    private Integer retrySequence;
    private Integer frequencyValue;
    private Integer paymentYear;
    private String categoryId;
    private String subCategoryId;
    private Long districtId;
    private Long stateId;
    private Long blockId;
    private Integer totalOrderItems;
    private Integer totalBeneficiaries;
    private BigDecimal totalAmount;
    private String localStatus;
    private String pushStatus;
    private String paymentStatus;

    private String requestXml;
    private String unipayMessage;
    private String responseJson;
    private String remarks;
    
    @Column(length = 200)
    private String unipayStatus;

    @Column(length = 1000)
    private String lastValidationMessage;

    @Lob
    private String plainRequestXml;

    @Lob
    private String encryptedRequestPayload;

    private String requestChecksum;

    @Lob
    private String unipayAckJson;

    @Lob
    private String unipayStatusJson;

    @Lob
    private String unipayResponseJson;

    private LocalDateTime pushedAt;
    private LocalDateTime lastStatusSyncAt;
    private LocalDateTime lastResponseSyncAt;
    private String createdBy;
    private LocalDateTime createdAt;
    private String modifiedBy;
    private LocalDateTime modifiedAt;
    private Boolean isActive;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (isActive == null) {
            isActive = Boolean.TRUE;
        }
        if (retrySequence == null) {
            retrySequence = 0;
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

    public Long getSanctionOrderNumber() {
        return sanctionOrderNumber;
    }

    public void setSanctionOrderNumber(Long sanctionOrderNumber) {
        this.sanctionOrderNumber = sanctionOrderNumber;
    }

    public Long getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
    }

    public Long getSchemeId() {
        return schemeId;
    }

    public void setSchemeId(Long schemeId) {
        this.schemeId = schemeId;
    }

    public Integer getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(Integer paymentMode) {
        this.paymentMode = paymentMode;
    }

    public Integer getSoType() {
        return soType;
    }

    public void setSoType(Integer soType) {
        this.soType = soType;
    }

    public Long getOriginalSanctionOrderNumber() {
        return originalSanctionOrderNumber;
    }

    public void setOriginalSanctionOrderNumber(Long originalSanctionOrderNumber) {
        this.originalSanctionOrderNumber = originalSanctionOrderNumber;
    }

    public Integer getRetrySequence() {
        return retrySequence;
    }

    public void setRetrySequence(Integer retrySequence) {
        this.retrySequence = retrySequence;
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

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getSubCategoryId() {
        return subCategoryId;
    }

    public void setSubCategoryId(String subCategoryId) {
        this.subCategoryId = subCategoryId;
    }

    public Long getDistrictId() {
        return districtId;
    }

    public void setDistrictId(Long districtId) {
        this.districtId = districtId;
    }

    public Long getStateId() {
        return stateId;
    }

    public void setStateId(Long stateId) {
        this.stateId = stateId;
    }

    public Long getBlockId() {
        return blockId;
    }

    public void setBlockId(Long blockId) {
        this.blockId = blockId;
    }

    public Integer getTotalOrderItems() {
        return totalOrderItems;
    }

    public void setTotalOrderItems(Integer totalOrderItems) {
        this.totalOrderItems = totalOrderItems;
    }

    public Integer getTotalBeneficiaries() {
        return totalBeneficiaries;
    }

    public void setTotalBeneficiaries(Integer totalBeneficiaries) {
        this.totalBeneficiaries = totalBeneficiaries;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getLocalStatus() {
        return localStatus;
    }

    public void setLocalStatus(String localStatus) {
        this.localStatus = localStatus;
    }

    public String getPushStatus() {
        return pushStatus;
    }

    public void setPushStatus(String pushStatus) {
        this.pushStatus = pushStatus;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getUnipayStatus() {
        return unipayStatus;
    }

    public void setUnipayStatus(String unipayStatus) {
        this.unipayStatus = unipayStatus;
    }

    public String getLastValidationMessage() {
        return lastValidationMessage;
    }

    public void setLastValidationMessage(String lastValidationMessage) {
        this.lastValidationMessage = lastValidationMessage;
    }

    public String getPlainRequestXml() {
        return plainRequestXml;
    }

    public void setPlainRequestXml(String plainRequestXml) {
        this.plainRequestXml = plainRequestXml;
    }

    public String getEncryptedRequestPayload() {
        return encryptedRequestPayload;
    }

    public void setEncryptedRequestPayload(String encryptedRequestPayload) {
        this.encryptedRequestPayload = encryptedRequestPayload;
    }

    public String getRequestChecksum() {
        return requestChecksum;
    }

    public void setRequestChecksum(String requestChecksum) {
        this.requestChecksum = requestChecksum;
    }

    public String getUnipayAckJson() {
        return unipayAckJson;
    }

    public void setUnipayAckJson(String unipayAckJson) {
        this.unipayAckJson = unipayAckJson;
    }

    public String getUnipayStatusJson() {
        return unipayStatusJson;
    }

    public void setUnipayStatusJson(String unipayStatusJson) {
        this.unipayStatusJson = unipayStatusJson;
    }

    public String getUnipayResponseJson() {
        return unipayResponseJson;
    }

    public void setUnipayResponseJson(String unipayResponseJson) {
        this.unipayResponseJson = unipayResponseJson;
    }

    public LocalDateTime getPushedAt() {
        return pushedAt;
    }

    public void setPushedAt(LocalDateTime pushedAt) {
        this.pushedAt = pushedAt;
    }

    public LocalDateTime getLastStatusSyncAt() {
        return lastStatusSyncAt;
    }

    public void setLastStatusSyncAt(LocalDateTime lastStatusSyncAt) {
        this.lastStatusSyncAt = lastStatusSyncAt;
    }

    public LocalDateTime getLastResponseSyncAt() {
        return lastResponseSyncAt;
    }

    public void setLastResponseSyncAt(LocalDateTime lastResponseSyncAt) {
        this.lastResponseSyncAt = lastResponseSyncAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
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

	public String getRequestXml() {
		return requestXml;
	}

	public void setRequestXml(String requestXml) {
		this.requestXml = requestXml;
	}

	public String getUnipayMessage() {
		return unipayMessage;
	}

	public void setUnipayMessage(String unipayMessage) {
		this.unipayMessage = unipayMessage;
	}

	public String getResponseJson() {
		return responseJson;
	}

	public void setResponseJson(String responseJson) {
		this.responseJson = responseJson;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
    
}



