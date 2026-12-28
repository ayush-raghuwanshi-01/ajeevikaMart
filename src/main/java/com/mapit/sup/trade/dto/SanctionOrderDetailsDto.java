package com.mapit.sup.trade.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SanctionOrderDetailsDto {

    private Long sanctionOrderNumber;
    private Integer totalOrderItems;
    private Integer totalMembers;
    private BigDecimal totalAmount;
    private String localStatus;
    private String pushStatus;
    private String paymentStatus;
    private String createdBy;
    private LocalDateTime createdAt;

    public SanctionOrderDetailsDto() {
    }

    public SanctionOrderDetailsDto(Long sanctionOrderNumber,
                                   Integer totalOrderItems,
                                   Integer totalMembers,
                                   BigDecimal totalAmount,
                                   String localStatus,
                                   String pushStatus,
                                   String paymentStatus,
                                   String createdBy,
                                   LocalDateTime createdAt) {
        this.sanctionOrderNumber = sanctionOrderNumber;
        this.totalOrderItems = totalOrderItems;
        this.totalMembers = totalMembers;
        this.totalAmount = totalAmount;
        this.localStatus = localStatus;
        this.pushStatus = pushStatus;
        this.paymentStatus = paymentStatus;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }

    public Long getSanctionOrderNumber() {
        return sanctionOrderNumber;
    }

    public void setSanctionOrderNumber(Long sanctionOrderNumber) {
        this.sanctionOrderNumber = sanctionOrderNumber;
    }

    public Integer getTotalOrderItems() {
        return totalOrderItems;
    }

    public void setTotalOrderItems(Integer totalOrderItems) {
        this.totalOrderItems = totalOrderItems;
    }

    public Integer getTotalMembers() {
        return totalMembers;
    }

    public void setTotalMembers(Integer totalMembers) {
        this.totalMembers = totalMembers;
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
}
