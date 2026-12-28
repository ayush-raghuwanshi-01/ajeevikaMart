package com.mapit.sup.trade.dto;

import java.math.BigDecimal;
import java.util.Date;

public class UniPayPaymentTxnDto {

	private Long id;
	private Long requestId;
	private String orderId;

	private String applicationNumber;
	private String applicationRefNumber;

	private String customerId;
	private String customerName;
	private String email;
	private String mobile;

	private BigDecimal amount;

	private String appCode;
	private String respTxnId;
	private String respRefTxnId;

	private String status;
	private String statusDesc;

	private BigDecimal pgAmount;
	private BigDecimal pgTxnCharge;

	private String paymentMode;
	private String otherParameters;

	private String financialYear;

	private Date createdOn;
	private Date updatedOn;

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

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getOtherParameters() {
		return otherParameters;
	}

	public void setOtherParameters(String otherParameters) {
		this.otherParameters = otherParameters;
	}

	public String getFinancialYear() {
		return financialYear;
	}

	public void setFinancialYear(String financialYear) {
		this.financialYear = financialYear;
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

}
