package com.mapit.sup.trade.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name = "unipay_api_log")
public class UnipayApiLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sanction_order_number")
    private Long sanctionOrderNumber;

    @Column(name = "api_name", length = 100)
    private String apiName;

    @Column(name = "http_method", length = 20)
    private String httpMethod;

    @Column(name = "endpoint", length = 500)
    private String endpoint;

    @Column(name = "api_url", length = 500)
    private String apiUrl;

    @Column(name = "portal_reference_no", length = 50)
    private String portalReferenceNo;
    
    @Lob
    @Column(name = "request_payload")
    private String requestPayload;

    @Lob
    @Column(name = "encrypted_request_payload")
    private String encryptedRequestPayload;

    @Lob
    @Column(name = "response_payload")
    private String responsePayload;

    @Column(name = "response_code", length = 20)
    private String responseCode;

    @Column(name = "api_status", length = 30)
    private String apiStatus;

    @Column(name = "is_success")
    private Boolean isSuccess;

    @Column(name = "remarks", length = 1000)
    private String remarks;

    @Column(name = "created_by", length = 100)
    private String createdBy;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public Long getSanctionOrderNumber() {
        return sanctionOrderNumber;
    }

    public void setSanctionOrderNumber(Long sanctionOrderNumber) {
        this.sanctionOrderNumber = sanctionOrderNumber;
    }

    public String getApiName() {
        return apiName;
    }

    public String getPortalReferenceNo() {
		return portalReferenceNo;
	}

	public void setPortalReferenceNo(String portalReferenceNo) {
		this.portalReferenceNo = portalReferenceNo;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setApiName(String apiName) {
        this.apiName = apiName;
    }

    public String getHttpMethod() {
        return httpMethod;
    }

    public void setHttpMethod(String httpMethod) {
        this.httpMethod = httpMethod;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getApiUrl() {
        return apiUrl;
    }

    public void setApiUrl(String apiUrl) {
        this.apiUrl = apiUrl;
    }

    public String getRequestPayload() {
        return requestPayload;
    }

    public void setRequestPayload(String requestPayload) {
        this.requestPayload = requestPayload;
    }

    public String getEncryptedRequestPayload() {
        return encryptedRequestPayload;
    }

    public void setEncryptedRequestPayload(String encryptedRequestPayload) {
        this.encryptedRequestPayload = encryptedRequestPayload;
    }

    public String getResponsePayload() {
        return responsePayload;
    }

    public void setResponsePayload(String responsePayload) {
        this.responsePayload = responsePayload;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getApiStatus() {
        return apiStatus;
    }

    public void setApiStatus(String apiStatus) {
        this.apiStatus = apiStatus;
    }

    public Boolean getIsSuccess() {
        return isSuccess;
    }

    public void setIsSuccess(Boolean isSuccess) {
        this.isSuccess = isSuccess;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}