package com.mapit.sup.srlmOnWheels.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceRequestAssignmentDto {

//    id, request_id, provider_id, status, remarks, response_date , verification_code

    private Long requestId;
    private Long providerId;
    private String status;
    private String remarks ;
    private String verificationCode;
    private String message;
    
    private Long assignmentId;
    private String providerName;
    private LocalDateTime responseDate;
    
    
    

    public Long getAssignmentId() {
		return assignmentId;
	}

	public void setAssignmentId(Long assignmentId) {
		this.assignmentId = assignmentId;
	}

	public String getProviderName() {
		return providerName;
	}

	public void setProviderName(String providerName) {
		this.providerName = providerName;
	}

	public LocalDateTime getResponseDate() {
		return responseDate;
	}

	public void setResponseDate(LocalDateTime responseDate) {
		this.responseDate = responseDate;
	}


	

    public ServiceRequestAssignmentDto() {
    }

    


    public ServiceRequestAssignmentDto(Long requestId, Long providerId, String status, String remarks,
			String verificationCode, String message, Long assignmentId, String providerName,
			LocalDateTime responseDate) {
		super();
		this.requestId = requestId;
		this.providerId = providerId;
		this.status = status;
		this.remarks = remarks;
		this.verificationCode = verificationCode;
		this.message = message;
		this.assignmentId = assignmentId;
		this.providerName = providerName;
		this.responseDate = responseDate;
	}

	public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }


    public Long getProviderId() {
        return providerId;
    }

    public void setProviderId(Long providerId) {
        this.providerId = providerId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getVerificationCode() {
        return verificationCode;
    }

    public void setVerificationCode(String verificationCode) {
        this.verificationCode = verificationCode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
