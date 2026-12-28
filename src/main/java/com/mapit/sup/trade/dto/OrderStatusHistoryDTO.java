package com.mapit.sup.trade.dto; // Use your correct DTO package

import java.time.LocalDateTime;

public class OrderStatusHistoryDTO {

    private Long historyId;
    private Long orderId;
    private Long fromStatusId; // Using Long to match potential OrderStatus IDs
    private Long toStatusId;   // Using Long to match potential OrderStatus IDs
    private LocalDateTime changedAt;
    private Long changedBy;
    private Boolean systemGenerated;
    
    // Note: The 'notes' column from the database schema was missing in your Entity,
    // so it's omitted here too to match your current implementation.

    // Default Constructor
    public OrderStatusHistoryDTO() {
    }

    // --- Getters and Setters ---

    public Long getHistoryId() {
        return historyId;
    }

    public void setHistoryId(Long historyId) {
        this.historyId = historyId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Long getFromStatusId() {
        return fromStatusId;
    }

    public void setFromStatusId(Long fromStatusId) {
        this.fromStatusId = fromStatusId;
    }

    public Long getToStatusId() {
        return toStatusId;
    }

    public void setToStatusId(Long toStatusId) {
        this.toStatusId = toStatusId;
    }

    public LocalDateTime getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(LocalDateTime changedAt) {
        this.changedAt = changedAt;
    }

    public Long getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(Long changedBy) {
        this.changedBy = changedBy;
    }

    public Boolean getSystemGenerated() {
        return systemGenerated;
    }

    public void setSystemGenerated(Boolean systemGenerated) {
        this.systemGenerated = systemGenerated;
    }
}