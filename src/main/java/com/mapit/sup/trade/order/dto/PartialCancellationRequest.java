package com.mapit.sup.trade.order.dto;

import java.util.List;

import lombok.Data;

@Data
public class PartialCancellationRequest {

	private Long orderId;

	private List<ItemCancelDetail> items;

	private String cancelledBy;

	private String generalReason;

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public List<ItemCancelDetail> getItems() {
		return items;
	}

	public void setItems(List<ItemCancelDetail> items) {
		this.items = items;
	}

	public String getCancelledBy() {
		return cancelledBy;
	}

	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}

	public String getGeneralReason() {
		return generalReason;
	}

	public void setGeneralReason(String generalReason) {
		this.generalReason = generalReason;
	}

	@Override
	public String toString() {
		return "PartialCancellationRequest [orderId=" + orderId + ", items=" + items + ", cancelledBy=" + cancelledBy
				+ ", generalReason=" + generalReason + "]";
	}

}
