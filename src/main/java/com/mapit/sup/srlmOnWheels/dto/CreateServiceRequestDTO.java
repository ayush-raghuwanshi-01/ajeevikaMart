package com.mapit.sup.srlmOnWheels.dto;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class CreateServiceRequestDTO {

  
    private Long serviceId;
    private String requestDescription;
    private LocalDate preferredDate;
    private LocalTime preferredStartTime;
    private LocalTime preferredEndTime;
    private String serviceAddress;
    private String pincode;
    private Long selectedProviderId;
    
    
    
    // this fields additionally for fetching service requests for customer's request
    private Long requestId;
    private String serviceName;
    private String status;
    private String cancellationReason;
    private LocalDateTime cancelledDate;
    private LocalDateTime createdDate;
    private List<ServiceRequestAssignmentDto> assignments;
    
    
    

	public Long getRequestId() {
		return requestId;
	}
	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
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
	public LocalDateTime getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}
	public List<ServiceRequestAssignmentDto> getAssignments() {
		return assignments;
	}
	public void setAssignments(List<ServiceRequestAssignmentDto> assignments) {
		this.assignments = assignments;
	}
	public Long getSelectedProviderId() {
		return selectedProviderId;
	}
	public void setSelectedProviderId(Long selectedProviderId) {
		this.selectedProviderId = selectedProviderId;
	}
	public Long getServiceId() {
		return serviceId;
	}
	public void setServiceId(Long serviceId) {
		this.serviceId = serviceId;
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

    // getters setters
    
    
    
    
}
