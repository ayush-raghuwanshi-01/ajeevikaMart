package com.mapit.sup.trade.dto;

import java.time.LocalDateTime;

public class OrderSummaryReportDTO {

    private Long orderItemId;
    private Long orderId;
    private String orderNumber;
    private LocalDateTime orderDate;
    private String customerName;
    private Integer district;
    private String productName;
    private String hindiName;
    private Integer quantity;
    private Double itemAmount;
    private Integer paymentMode;
    private String itemStatus;
    private String refundStatus;
    private String cancelledReasonreturnReason;
    private String otherReason;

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

    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Integer getDistrict() {
        return district;
    }
    public void setDistrict(Integer district) {
        this.district = district;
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

    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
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

    public Double getItemAmount() {
        return itemAmount;
    }

    public void setItemAmount(Double itemAmount) {
        this.itemAmount = itemAmount;
    }

    public Integer getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(Integer paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getOtherReason() {
        return otherReason;
    }

    public void setOtherReason(String otherReason) {
        this.otherReason = otherReason;
    }

    public String getItemStatus() {
        return itemStatus;
    }

    public void setItemStatus(String itemStatus) {
        this.itemStatus = itemStatus;
    }

    public String getRefundStatus() {
        return refundStatus;
    }
    public void setRefundStatus(String refundStatus) {
        this.refundStatus = refundStatus;
    }

    public String getCancelledReasonreturnReason() {
        return cancelledReasonreturnReason;
    }
    public void setCancelledReasonreturnReason(String cancelledReasonreturnReason) {
        this.cancelledReasonreturnReason = cancelledReasonreturnReason;
    }

}
