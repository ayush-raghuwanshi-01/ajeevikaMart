package com.mapit.sup.srlmOnWheels.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "tbl_service_request")
public class ServiceRequest {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "service_id", nullable = false)
    private Long serviceId;

    @Column(name = "request_description", length = 500)
    private String requestDescription;

    @Column(name = "preferred_date")
    private LocalDate preferredDate;

    @Column(name = "preferred_start_time")
    private LocalTime preferredStartTime;

    @Column(name = "preferred_end_time")
    private LocalTime preferredEndTime;


    @Column(name = "service_address", columnDefinition = "TEXT")
    private String serviceAddress;

    @Column(name = "pincode", length = 10)
    private String pincode;

    @Column(name = "status_id")
    private Integer statusId = 1; // Default PENDING (1)

    public Integer getStatusId() { return statusId; }
    public void setStatusId(Integer statusId) { this.statusId = statusId; }
    
    @Column(name = "cancellation_reason")
    private String cancellationReason;

    @Column(name = "cancelled_date")
    private LocalDateTime cancelledDate;

    @CreationTimestamp
    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @UpdateTimestamp
    @Column(name = "modified_date")
    private LocalDateTime modifiedDate;

    // Default Constructor
    public ServiceRequest() {
    }

 
    public ServiceRequest(Long id, Long userId, Long serviceId, String requestDescription, LocalDate preferredDate,
			LocalTime preferredStartTime, LocalTime preferredEndTime, String serviceAddress, String pincode,
			Integer statusId, String cancellationReason, LocalDateTime cancelledDate, LocalDateTime createdDate,
			LocalDateTime modifiedDate) {
		super();
		this.id = id;
		this.userId = userId;
		this.serviceId = serviceId;
		this.requestDescription = requestDescription;
		this.preferredDate = preferredDate;
		this.preferredStartTime = preferredStartTime;
		this.preferredEndTime = preferredEndTime;
		this.serviceAddress = serviceAddress;
		this.pincode = pincode;
		this.statusId = statusId;
		this.cancellationReason = cancellationReason;
		this.cancelledDate = cancelledDate;
		this.createdDate = createdDate;
		this.modifiedDate = modifiedDate;
	}

    public Long getId() {
        return id;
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

	public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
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



    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(LocalDateTime modifiedDate) {
        this.modifiedDate = modifiedDate;
    }
}
