package com.mapit.sup.srlmOnWheels.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class ServiceProviderAssignmentResponseDTO {

    private Long assignmentId;
    private Long requestId;
    private String assignmentStatus; 
    private String remarks;
    private LocalDateTime responseDate;
    private String verificationCode;
    private Long serviceId;
    private String serviceName;
    private String requestDescription;
    private LocalDate preferredDate;
    private LocalTime preferredStartTime;
    private LocalTime preferredEndTime;
    private String serviceAddress;
    private String pincode;
    private String requestStatus; 
    private String customerName;
    private String customerMobile;
    private LocalDateTime createdDate;
    private Long providerId;
    private String cancellationReason;
    private LocalDateTime cancelledDate;

    
    public ServiceProviderAssignmentResponseDTO(
            Long assignmentId,
            Long requestId,
            Integer assignmentStatusId,
            String remarks,
            LocalDateTime responseDate,
            String verificationCode,
            Long serviceId,
            String serviceName,
            String requestDescription,
            LocalDate preferredDate,
            LocalTime preferredStartTime,
            LocalTime preferredEndTime,
            String serviceAddress,
            String pincode,
            Integer requestStatusId, 
            String customerName,
            String customerMobile,
            LocalDateTime createdDate,
            Long providerId,
            String cancellationReason,
            LocalDateTime cancelledDate) {

        this.assignmentId = assignmentId;
        this.requestId = requestId;
        
       
        this.assignmentStatus = getStatusNameFromId(assignmentStatusId);
        
        this.remarks = remarks;
        this.responseDate = responseDate;
        this.verificationCode = verificationCode;
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.requestDescription = requestDescription;
        this.preferredDate = preferredDate;
        this.preferredStartTime = preferredStartTime;
        this.preferredEndTime = preferredEndTime;
        this.serviceAddress = serviceAddress;
        this.pincode = pincode;
        
      
        this.requestStatus = getStatusNameFromId(requestStatusId);
        
        this.customerName = customerName;
        this.customerMobile = customerMobile;
        this.createdDate = createdDate;
        this.providerId = providerId;
        this.cancellationReason = cancellationReason;
        this.cancelledDate = cancelledDate;
    }

    private String getStatusNameFromId(Integer statusId) {
        if (statusId == null) return "PENDING";
        return switch (statusId) {
            case 1 -> "PENDING";
            case 2 -> "ACCEPTED";
            case 3 -> "REJECTED";
            case 4 -> "IN_PROGRESS";
            case 5 -> "COMPLETED";
            case 6 -> "EXPIRED";
            case 7 -> "CANCELLED";
            default -> "PENDING";
        };
    }


    public String getAssignmentStatus() { return assignmentStatus; }
    public void setAssignmentStatus(String assignmentStatus) { this.assignmentStatus = assignmentStatus; }
    public String getRequestStatus() { return requestStatus; }
    public void setRequestStatus(String requestStatus) { this.requestStatus = requestStatus; }
   
	public Long getAssignmentId() {
		return assignmentId;
	}

	public void setAssignmentId(Long assignmentId) {
		this.assignmentId = assignmentId;
	}

	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public LocalDateTime getResponseDate() {
		return responseDate;
	}

	public void setResponseDate(LocalDateTime responseDate) {
		this.responseDate = responseDate;
	}

	public String getVerificationCode() {
		return verificationCode;
	}

	public void setVerificationCode(String verificationCode) {
		this.verificationCode = verificationCode;
	}

	public Long getServiceId() {
		return serviceId;
	}

	public void setServiceId(Long serviceId) {
		this.serviceId = serviceId;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getRequestDescription() {
		return requestDescription;
	}

	public void setRequestDescription(String requestDescription) {
		this.requestDescription = requestDescription;
	}

	public LocalDate getPreferredDate() {
		return preferredDate;
	}

	public void setPreferredDate(LocalDate preferredDate) {
		this.preferredDate = preferredDate;
	}

	public LocalTime getPreferredStartTime() {
		return preferredStartTime;
	}

	public void setPreferredStartTime(LocalTime preferredStartTime) {
		this.preferredStartTime = preferredStartTime;
	}

	public LocalTime getPreferredEndTime() {
		return preferredEndTime;
	}

	public void setPreferredEndTime(LocalTime preferredEndTime) {
		this.preferredEndTime = preferredEndTime;
	}

	public String getServiceAddress() {
		return serviceAddress;
	}

	public void setServiceAddress(String serviceAddress) {
		this.serviceAddress = serviceAddress;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerMobile() {
		return customerMobile;
	}

	public void setCustomerMobile(String customerMobile) {
		this.customerMobile = customerMobile;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public Long getProviderId() {
		return providerId;
	}

	public void setProviderId(Long providerId) {
		this.providerId = providerId;
	}

	public String getCancellationReason() {
		return cancellationReason;
	}

	public void setCancellationReason(String cancellationReason) {
		this.cancellationReason = cancellationReason;
	}

	public LocalDateTime getCancelledDate() {
		return cancelledDate;
	}

	public void setCancelledDate(LocalDateTime cancelledDate) {
		this.cancelledDate = cancelledDate;
	}



}
