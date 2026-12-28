package com.mapit.sup.trade.order.dto;

import java.time.LocalDateTime;

public class ItemCancellationResponseDTO {
	private Long cancellationId;
	private Long itemCancelId;
	private String status;
	private boolean refundable;
	private LocalDateTime createdAt;

	public Long getCancellationId() {
		return cancellationId;
	}

	public void setCancellationId(Long cancellationId) {
		this.cancellationId = cancellationId;
	}

	public Long getItemCancelId() {
		return itemCancelId;
	}

	public void setItemCancelId(Long itemCancelId) {
		this.itemCancelId = itemCancelId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public boolean isRefundable() {
		return refundable;
	}

	public void setRefundable(boolean refundable) {
		this.refundable = refundable;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	// getters & setters

}
