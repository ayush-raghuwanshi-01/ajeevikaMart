package com.mapit.sup.srlmOnWheels.dto;


public class CancelServiceRequestDTO {

    private Long requestId;

    private String cancellationReason;

	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public String getCancellationReason() {
		return cancellationReason;
	}

	public void setCancellationReason(String cancellationReason) {
		this.cancellationReason = cancellationReason;
	}

    
    

}