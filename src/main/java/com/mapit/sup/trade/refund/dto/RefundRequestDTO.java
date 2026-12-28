package com.mapit.sup.trade.refund.dto;

import java.math.BigDecimal;

/**
 * 
     * @author Manoj Sethiya
 */
public class RefundRequestDTO {

	private Long orderId;
	private Long referenceId; // cancellation_id
	private String refundSource; // cancel / return / loyalty
	private String refundMethod; // wallet / bank / source_payment
	private BigDecimal refundAmount;
	private String transactionReference;

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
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

	public String getTransactionReference() {
		return transactionReference;
	}

	public void setTransactionReference(String transactionReference) {
		this.transactionReference = transactionReference;
	}

	@Override
	public String toString() {
		return "RefundRequestDTO [orderId=" + orderId + ", referenceId=" + referenceId + ", refundSource="
				+ refundSource + ", refundMethod=" + refundMethod + ", refundAmount=" + refundAmount
				+ ", transactionReference=" + transactionReference + "]";
	}

}
