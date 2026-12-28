package com.mapit.sup.trade.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * 
     * @author Manoj Sethiya
 */
@Entity
@Table(name = "tbl_refunds")
public class Refund {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "refund_id")
	private Long refundId;

	@ManyToOne
	@JoinColumn(name = "order_id", nullable = false)
	private Order order;

	@Column(name = "reference_type", nullable = false)
	private String referenceType;
	// values: order_cancellation, order_return

	@Column(name = "reference_id", nullable = false)
	private Long referenceId;

	@Column(name = "refund_source")
	private String refundSource;
	// cancel, return, adjustment, loyalty

	@Column(name = "refund_method")
	private String refundMethod;
	// wallet, bank, source_payment

	@Column(name = "refund_amount", nullable = false)
	private BigDecimal refundAmount;

	@Column(name = "refund_status")
	private String refundStatus;
	// initiated, processing, completed, failed

	@Column(name = "transaction_reference")
	private String transactionReference;

	@Column(name = "refund_date")
	private LocalDateTime refundDate;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	public Long getRefundId() {
		return refundId;
	}

	public void setRefundId(Long refundId) {
		this.refundId = refundId;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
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

	public String getRefundSource() {
		return refundSource;
	}

	public void setRefundSource(String refundSource) {
		this.refundSource = refundSource;
	}

	public String getRefundMethod() {
		return refundMethod;
	}

	public void setRefundMethod(String refundMethod) {
		this.refundMethod = refundMethod;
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

	public String getTransactionReference() {
		return transactionReference;
	}

	public void setTransactionReference(String transactionReference) {
		this.transactionReference = transactionReference;
	}

	public LocalDateTime getRefundDate() {
		return refundDate;
	}

	public void setRefundDate(LocalDateTime refundDate) {
		this.refundDate = refundDate;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	@Override
	public String toString() {
		return "Refund [refundId=" + refundId + ", order=" + order + ", referenceType=" + referenceType
				+ ", referenceId=" + referenceId + ", refundSource=" + refundSource + ", refundMethod=" + refundMethod
				+ ", refundAmount=" + refundAmount + ", refundStatus=" + refundStatus + ", transactionReference="
				+ transactionReference + ", refundDate=" + refundDate + ", createdAt=" + createdAt + ", updatedAt="
				+ updatedAt + "]";
	}

	// Getters & Setters
}
