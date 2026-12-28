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
@Table(name="tbl_unipay_payment_txn")
public class UniPayPaymentTxn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="request_id", nullable=false)
    private Long requestId;

    @Column(name="order_id", nullable=false)
    private String orderId;  

    @Column(name="application_number", nullable=false)
    private String applicationNumber;

    @Column(name="application_ref_number", nullable=false)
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

    @Column(name="app_code")
    private String appCode;

    @Column(name="resp_txn_id")
    private String respTxnId;

    @Column(name="resp_ref_txn_id")
    private String respRefTxnId;

    @Column(name="status")
    private String status;

    @Column(name="status_desc")
    private String statusDesc;

    @Column(name="pg_amount")
    private BigDecimal pgAmount;

    @Column(name="pg_txn_charge")
    private BigDecimal pgTxnCharge;

    @Column(name="other_parameters")
    private String otherParameters;

    @Column(name="payment_mode")
    private String paymentMode;
    
    @Column(name = "financial_year")
    private String financialYear;

    @Lob
    @Column(name="raw_response")
    private String rawResponse;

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

	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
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

	public String getAppCode() {
		return appCode;
	}

	public void setAppCode(String appCode) {
		this.appCode = appCode;
	}

	public String getRespTxnId() {
		return respTxnId;
	}

	public void setRespTxnId(String respTxnId) {
		this.respTxnId = respTxnId;
	}

	public String getRespRefTxnId() {
		return respRefTxnId;
	}

	public void setRespRefTxnId(String respRefTxnId) {
		this.respRefTxnId = respRefTxnId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}

	public BigDecimal getPgAmount() {
		return pgAmount;
	}

	public void setPgAmount(BigDecimal pgAmount) {
		this.pgAmount = pgAmount;
	}

	public BigDecimal getPgTxnCharge() {
		return pgTxnCharge;
	}

	public void setPgTxnCharge(BigDecimal pgTxnCharge) {
		this.pgTxnCharge = pgTxnCharge;
	}

	public String getOtherParameters() {
		return otherParameters;
	}

	public void setOtherParameters(String otherParameters) {
		this.otherParameters = otherParameters;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getRawResponse() {
		return rawResponse;
	}

	public void setRawResponse(String rawResponse) {
		this.rawResponse = rawResponse;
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

	public String getFinancialYear() {
		return financialYear;
	}

	public void setFinancialYear(String financialYear) {
		this.financialYear = financialYear;
	}

	@Override
	public String toString() {
		return "UniPayPaymentTxn [id=" + id + ", requestId=" + requestId + ", orderId=" + orderId
				+ ", applicationNumber=" + applicationNumber + ", applicationRefNumber=" + applicationRefNumber
				+ ", customerId=" + customerId + ", customerName=" + customerName + ", email=" + email + ", mobile="
				+ mobile + ", amount=" + amount + ", encRequest=" + encRequest + ", appCode=" + appCode + ", respTxnId="
				+ respTxnId + ", respRefTxnId=" + respRefTxnId + ", status=" + status + ", statusDesc=" + statusDesc
				+ ", pgAmount=" + pgAmount + ", pgTxnCharge=" + pgTxnCharge + ", otherParameters=" + otherParameters
				+ ", paymentMode=" + paymentMode + ", financialYear=" + financialYear + ", rawResponse=" + rawResponse
				+ ", createdOn=" + createdOn + ", updatedOn=" + updatedOn + ", createdBy=" + createdBy + ", updatedBy="
				+ updatedBy + "]";
	}
	

}
