package com.mapit.sup.trade.refund.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.mapit.sup.trade.entity.Refund;

/**
 * 
     * @author Manoj Sethiya
 */
public class RefundResponseDTO {

	private Long refundId;
	private Long orderId;
	private String referenceType;
	private Long referenceId;
	private BigDecimal refundAmount;
	private String refundStatus;
	private String refundMethod;
	private String refundSource;
	private LocalDateTime refundDate;

	public static RefundResponseDTO fromEntity(Refund r) {
		RefundResponseDTO dto = new RefundResponseDTO();
		dto.setRefundId(r.getRefundId());
		dto.setOrderId(r.getOrder().getOrderId());
		dto.setReferenceType(r.getReferenceType());
		dto.setReferenceId(r.getReferenceId());
		dto.setRefundAmount(r.getRefundAmount());
		dto.setRefundStatus(r.getRefundStatus());
		dto.setRefundMethod(r.getRefundMethod());
		dto.setRefundSource(r.getRefundSource());
		dto.setRefundDate(r.getRefundDate());
		return dto;
	}

	public Long getRefundId() {
		return refundId;
	}

	public void setRefundId(Long refundId) {
		this.refundId = refundId;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getReferenceType() {
		return referenceType;
	}

	public void setReferenceType(String referenceType) {
		this.referenceType = referenceType;
	}

	public Long getReferenceId() {
		return referenceId;
	}

	public void setReferenceId(Long referenceId) {
		this.referenceId = referenceId;
	}

	public BigDecimal getRefundAmount() {
		return refundAmount;
	}

	public void setRefundAmount(BigDecimal refundAmount) {
		this.refundAmount = refundAmount;
	}

	public String getRefundStatus() {
		return refundStatus;
	}

	public void setRefundStatus(String refundStatus) {
		this.refundStatus = refundStatus;
	}

	public String getRefundMethod() {
		return refundMethod;
	}

	public void setRefundMethod(String refundMethod) {
		this.refundMethod = refundMethod;
	}

	public String getRefundSource() {
		return refundSource;
	}

	public void setRefundSource(String refundSource) {
		this.refundSource = refundSource;
	}

	public LocalDateTime getRefundDate() {
		return refundDate;
	}

	public void setRefundDate(LocalDateTime refundDate) {
		this.refundDate = refundDate;
	}

	// Getters & Setters
}
