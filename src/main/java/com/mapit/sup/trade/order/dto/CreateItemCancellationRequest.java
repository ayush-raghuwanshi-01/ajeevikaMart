package com.mapit.sup.trade.order.dto;

/**
 * 
     * @author Manoj Sethiya
 */
public class CreateItemCancellationRequest {
	private Long orderItemId;
	private String reason;
	private String cancelledBy; // buyer / seller / admin / system

	public Long getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(Long orderItemId) {
		this.orderItemId = orderItemId;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	public String getCancelledBy() {
		return cancelledBy;
	}

	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}

	// getters & setters
}
