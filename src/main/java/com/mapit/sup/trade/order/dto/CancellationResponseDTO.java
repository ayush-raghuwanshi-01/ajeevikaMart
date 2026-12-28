package com.mapit.sup.trade.order.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

//@Data
public class CancellationResponseDTO {
	private Long cancellationId;
	private String status;
	private Boolean refundable;
	
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime createdAt;


	public CancellationResponseDTO(Long cancellationId, String status, Boolean refundable,
			LocalDateTime createdAt) {
		super();
		this.cancellationId = cancellationId;
		this.status = status;
		this.refundable = refundable;
		this.createdAt = createdAt;
	}

	public Long getCancellationId() {
		return cancellationId;
	}

	public void setCancellationId(Long cancellationId) {
		this.cancellationId = cancellationId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Boolean getRefundable() {
		return refundable;
	}

	public void setRefundable(Boolean refundable) {
		this.refundable = refundable;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "CancellationResponseDTO [cancellationId=" + cancellationId + ", status=" + status + ", refundable="
				+ refundable + ", createdAt=" + createdAt + "]";
	}

}
