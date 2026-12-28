package com.mapit.sup.trade.order.dto;

import lombok.Data;

/**
 * 
     * @author Manoj Sethiya
 */
@Data
public class CreateOrderCancellationRequest {
	private Long orderId;
	private String reason;
	private String cancelledBy;
	
	private Long reasonId;
	private String otherReason;

	
	
	public Long getReasonId() {
		return reasonId;
	}

	public void setReasonId(Long reasonId) {
		this.reasonId = reasonId;
	}

	public String getOtherReason() {
		return otherReason;
	}

	public void setOtherReason(String otherReason) {
		this.otherReason = otherReason;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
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

	@Override
	public String toString() {
		return "CreateOrderCancellationRequest [orderId=" + orderId + ", reason=" + reason + ", cancelledBy="
				+ cancelledBy + "]";
	}

}
