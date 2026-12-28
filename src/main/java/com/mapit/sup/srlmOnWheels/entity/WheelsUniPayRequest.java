package com.mapit.sup.srlmOnWheels.entity;

import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.*;

@Entity
@Table(name="tbl_wheels_unipay_request")
public class WheelsUniPayRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="sp_service_id", nullable=false)
    private Long spServiceId;

    @Column(name="application_number", nullable=false)
    private String applicationNumber;

    @Column(name="application_ref_number", nullable=false, unique=true)
    private String applicationRefNumber;

    @Column(name="sp_id")
    private String spId;

    @Column(name="sp_name")
    private String spName;

    @Column(name="email")
    private String email;

    @Column(name="mobile")
    private String mobile;

    @Column(name="amount", nullable=false)
    private BigDecimal amount;

    @Lob
    @Column(name="enc_request")
    private String encRequest;

    @Lob
    @Column(name = "plain_request")
    private String plainRequest;

    @Column(name="service_key")
    private String serviceKey;

    @Column(name="society_code")
    private String societyCode;

    @Column(name="status")
    private String status;
    
    @Column(name="response_status")
    private String responseStatus;

    @Column(name="financial_year")
    private String financialYear;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="response_received_on")
    private Date responseReceivedOn;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="last_status_query_on")
    private Date lastStatusQueryOn;

    @Lob
    @Column(name="last_status_query_raw")
    private String lastStatusQueryRaw;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="created_on")
    private Date createdOn;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="updated_on")
    private Date updatedOn;

    @Column(name="created_by")
    private String createdBy;

    @Column(name="updated_by")
    private String updatedBy;

    @PrePersist
    public void prePersist() { createdOn = updatedOn = new Date(); }

    @PreUpdate
    public void preUpdate() { updatedOn = new Date(); }

    

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSpServiceId() { return spServiceId; }
    public void setSpServiceId(Long spServiceId) { this.spServiceId = spServiceId; }
    public String getApplicationNumber() { return applicationNumber; }
    public void setApplicationNumber(String applicationNumber) { this.applicationNumber = applicationNumber; }
    public String getApplicationRefNumber() { return applicationRefNumber; }
    public void setApplicationRefNumber(String applicationRefNumber) { this.applicationRefNumber = applicationRefNumber; }
    public String getSpId() { return spId; }
    public void setSpId(String spId) { this.spId = spId; }
    public String getSpName() { return spName; }
    public void setSpName(String spName) { this.spName = spName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getEncRequest() { return encRequest; }
    public void setEncRequest(String encRequest) { this.encRequest = encRequest; }
    public String getPlainRequest() { return plainRequest; }
    public void setPlainRequest(String plainRequest) { this.plainRequest = plainRequest; }
    public String getServiceKey() { return serviceKey; }
    public void setServiceKey(String serviceKey) { this.serviceKey = serviceKey; }
    public String getSocietyCode() { return societyCode; }
    public void setSocietyCode(String societyCode) { this.societyCode = societyCode; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getResponseStatus() { return responseStatus; }
    public void setResponseStatus(String responseStatus) { this.responseStatus = responseStatus; }
    public String getFinancialYear() { return financialYear; }
    public void setFinancialYear(String financialYear) { this.financialYear = financialYear; }
    public Date getResponseReceivedOn() { return responseReceivedOn; }
    public void setResponseReceivedOn(Date responseReceivedOn) { this.responseReceivedOn = responseReceivedOn; }
    public Date getLastStatusQueryOn() { return lastStatusQueryOn; }
    public void setLastStatusQueryOn(Date lastStatusQueryOn) { this.lastStatusQueryOn = lastStatusQueryOn; }
    public String getLastStatusQueryRaw() { return lastStatusQueryRaw; }
    public void setLastStatusQueryRaw(String lastStatusQueryRaw) { this.lastStatusQueryRaw = lastStatusQueryRaw; }
    public Date getCreatedOn() { return createdOn; }
    public void setCreatedOn(Date createdOn) { this.createdOn = createdOn; }
    public Date getUpdatedOn() { return updatedOn; }
    public void setUpdatedOn(Date updatedOn) { this.updatedOn = updatedOn; }
    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }
}