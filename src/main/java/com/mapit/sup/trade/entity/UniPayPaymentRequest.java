package com.mapit.sup.trade.entity;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name="tbl_unipay_payment_request")
public class UniPayPaymentRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="order_id", nullable=false)
    private Long orderId;

    @Column(name="order_number")
    private String orderNumber;

    @Column(name="application_number", nullable=false)
    private String applicationNumber;

    @Column(name="application_ref_number", nullable=false, unique=true)
    private String applicationRefNumber;

    @Column(name="customer_id")
    private String customerId;

    @Column(name="customer_name")
    private String customerName;

    @Column(name="email")
    private String email;

    @Column(name="mobile")
    private String mobile;

    @Column(name="amount", nullable=false)
    private BigDecimal amount;

    @Lob
    @Column(name="enc_request")
    private String encRequest;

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

    @Lob
    @Column(name = "plain_request")
    private String plainRequest;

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

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	public String getApplicationNumber() {
		return applicationNumber;
	}

	public void setApplicationNumber(String applicationNumber) {
		this.applicationNumber = applicationNumber;
	}

	public String getApplicationRefNumber() {
		return applicationRefNumber;
	}

	public void setApplicationRefNumber(String applicationRefNumber) {
		this.applicationRefNumber = applicationRefNumber;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public String getEncRequest() {
		return encRequest;
	}

	public void setEncRequest(String encRequest) {
		this.encRequest = encRequest;
	}

	public String getServiceKey() {
		return serviceKey;
	}

	public void setServiceKey(String serviceKey) {
		this.serviceKey = serviceKey;
	}

	public String getSocietyCode() {
		return societyCode;
	}

	public void setSocietyCode(String societyCode) {
		this.societyCode = societyCode;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	public Date getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(Date updatedOn) {
		this.updatedOn = updatedOn;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getResponseStatus() {
		return responseStatus;
	}

	public void setResponseStatus(String responseStatus) {
		this.responseStatus = responseStatus;
	}

	public String getFinancialYear() {
		return financialYear;
	}

	public void setFinancialYear(String financialYear) {
		this.financialYear = financialYear;
	}

	public Date getResponseReceivedOn() {
		return responseReceivedOn;
	}

	public void setResponseReceivedOn(Date responseReceivedOn) {
		this.responseReceivedOn = responseReceivedOn;
	}

	public Date getLastStatusQueryOn() {
		return lastStatusQueryOn;
	}

	public void setLastStatusQueryOn(Date lastStatusQueryOn) {
		this.lastStatusQueryOn = lastStatusQueryOn;
	}

	public String getLastStatusQueryRaw() {
		return lastStatusQueryRaw;
	}

	public void setLastStatusQueryRaw(String lastStatusQueryRaw) {
		this.lastStatusQueryRaw = lastStatusQueryRaw;
	}
	public String getPlainRequest() {
		return plainRequest;
	}

	public void setPlainRequest(String plainRequest) {
		this.plainRequest = plainRequest;
	}

}
