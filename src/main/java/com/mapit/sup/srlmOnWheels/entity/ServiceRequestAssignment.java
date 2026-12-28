	package com.mapit.sup.srlmOnWheels.entity;
	
	import jakarta.persistence.*;
	import org.hibernate.annotations.UpdateTimestamp;
	
	import java.time.LocalDateTime;
	
	@Entity
	@Table(name = "tbl_service_request_assignment")
	public class ServiceRequestAssignment {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	
	    @Column(name = "request_id")
	    private Long requestId;
	
	    @Column(name = "provider_id")
	    private Long providerId;
	    
	    @Column(name = "customer_id")
	    private Long customerId;
	    
	    @Column(name = "status_id")
	    private Integer statusId = 1; // Default PENDING (1)

	    @Column(name = "remarks")
	    private String remarks;
	
	    @UpdateTimestamp
	    @Column(name = "response_date")
	    private LocalDateTime responseDate;
	
	
	    @Column(name = "verification_code")
	    private String verificationCode;
	
	    // Constructors
	    public ServiceRequestAssignment() {}
	
	    public ServiceRequestAssignment(Long id, Long requestId, Long providerId, Long customerId, Integer statusId,
				String remarks, LocalDateTime responseDate, String verificationCode) {
			super();
			this.id = id;
			this.requestId = requestId;
			this.providerId = providerId;
			this.customerId = customerId;
			this.statusId = statusId;
			this.remarks = remarks;
			this.responseDate = responseDate;
			this.verificationCode = verificationCode;
		}
	
	
		public Integer getStatusId() { return statusId; }
	    public void setStatusId(Integer statusId) { this.statusId = statusId; }
	    public Long getId() {
	        return id;
	    }
	
	    public Long getCustomerId() {
			return customerId;
		}
	
		public void setCustomerId(Long customerId) {
			this.customerId = customerId;
		}
	
		public void setId(Long id) {
	        this.id = id;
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
	}
