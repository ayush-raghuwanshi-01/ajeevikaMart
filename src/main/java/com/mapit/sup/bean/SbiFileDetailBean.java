package com.mapit.sup.bean;

import java.math.BigDecimal;

/****************************************************************
@author: Narendra Maravi
String   : 24-SEP-2020
Class  : SbiFileDetailBean.java
******************************************************************/
public class SbiFileDetailBean {

	private Long id;
	
	private Long index;

	private String accountCredit;


	private String createdBy;

	private String createdDate;

	private String creditAmount;
	
	private BigDecimal creditAmountInRs;

	private String creditBankIin;

	private String creditPaymentReference;

	private String creditReference;

	private String creditRemarks;

	private String creditStatusCode;

	private String creditTranString;

	//private Long demographyId;
	//private Long stateDemographyId;
	
	//private Long districtDemographyId;

	//private Long educationblockDemographyId;
	
	//private Long localbodyDemographyId;
	
	private LocationBean location;

	private String fileDetailStatus;
	
	private String fileDetailStatusDesc;

	private Long fileId;

	private String ifscCodeCredit;

	

	private String modifiedBy;

	private String modifiedDate;

	private String name;

	private String npciUserId;

	private String npciUserName;

	private String orderId;
	
	private SchoolUniformOrderBean orderBean;

	private String paymentMode;

	private String schemeCode;


	private Long subDepartmentId;
	private SubDepartmentBean subDepartmentBean;
	
	private Long schcode;
	
	private String shgGroupCode;
	
	private String releasePaymentType;
	
	private Long sessionId;
	
	private String payVendorId;
	

	public Long getId() {
		return this.id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAccountCredit() {
		return this.accountCredit;
	}

	public void setAccountCredit(String accountCredit) {
		this.accountCredit = accountCredit;
	}

		public String getCreatedBy() {
		return this.createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreditAmount() {
		return this.creditAmount;
	}

	public void setCreditAmount(String creditAmount) {
		this.creditAmount = creditAmount;
	}

	public String getCreditBankIin() {
		return this.creditBankIin;
	}

	public void setCreditBankIin(String creditBankIin) {
		this.creditBankIin = creditBankIin;
	}

	public String getCreditPaymentReference() {
		return this.creditPaymentReference;
	}

	public void setCreditPaymentReference(String creditPaymentReference) {
		this.creditPaymentReference = creditPaymentReference;
	}

	public String getCreditReference() {
		return this.creditReference;
	}

	public void setCreditReference(String creditReference) {
		this.creditReference = creditReference;
	}

	public String getCreditRemarks() {
		return this.creditRemarks;
	}

	public void setCreditRemarks(String creditRemarks) {
		this.creditRemarks = creditRemarks;
	}

	public String getCreditStatusCode() {
		return this.creditStatusCode;
	}

	public void setCreditStatusCode(String creditStatusCode) {
		this.creditStatusCode = creditStatusCode;
	}

	public String getCreditTranString() {
		return this.creditTranString;
	}

	public void setCreditTranString(String creditTranString) {
		this.creditTranString = creditTranString;
	}


	public String getFileDetailStatus() {
		return this.fileDetailStatus;
	}

	public void setFileDetailStatus(String fileDetailStatus) {
		this.fileDetailStatus = fileDetailStatus;
	}

	public Long getFileId() {
		return this.fileId;
	}

	public void setFileId(Long fileId) {
		this.fileId = fileId;
	}

	public String getIfscCodeCredit() {
		return this.ifscCodeCredit;
	}

	public void setIfscCodeCredit(String ifscCodeCredit) {
		this.ifscCodeCredit = ifscCodeCredit;
	}


	public String getModifiedBy() {
		return this.modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNpciUserId() {
		return this.npciUserId;
	}

	public void setNpciUserId(String npciUserId) {
		this.npciUserId = npciUserId;
	}

	public String getNpciUserName() {
		return this.npciUserName;
	}

	public void setNpciUserName(String npciUserName) {
		this.npciUserName = npciUserName;
	}

	

	public String getPaymentMode() {
		return this.paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getSchemeCode() {
		return this.schemeCode;
	}

	public void setSchemeCode(String schemeCode) {
		this.schemeCode = schemeCode;
	}


	public Long getSubDepartmentId() {
		return this.subDepartmentId;
	}

	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public SchoolUniformOrderBean getOrderBean() {
		return orderBean;
	}

	public void setOrderBean(SchoolUniformOrderBean orderBean) {
		this.orderBean = orderBean;
	}

	

	public String getShgGroupCode() {
		return shgGroupCode;
	}

	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}

	public String getReleasePaymentType() {
		return releasePaymentType;
	}

	public void setReleasePaymentType(String releasePaymentType) {
		this.releasePaymentType = releasePaymentType;
	}

	public Long getIndex() {
		return index;
	}

	public void setIndex(Long index) {
		this.index = index;
	}

	public SubDepartmentBean getSubDepartmentBean() {
		return subDepartmentBean;
	}

	public void setSubDepartmentBean(SubDepartmentBean subDepartmentBean) {
		this.subDepartmentBean = subDepartmentBean;
	}

	public LocationBean getLocation() {
		return location;
	}

	public void setLocation(LocationBean location) {
		this.location = location;
	}

	public Long getSchcode() {
		return schcode;
	}

	public void setSchcode(Long schcode) {
		this.schcode = schcode;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public BigDecimal getCreditAmountInRs() {
		return creditAmountInRs;
	}

	public void setCreditAmountInRs(BigDecimal creditAmountInRs) {
		this.creditAmountInRs = creditAmountInRs;
	}

	public String getFileDetailStatusDesc() {
		return fileDetailStatusDesc;
	}

	public void setFileDetailStatusDesc(String fileDetailStatusDesc) {
		this.fileDetailStatusDesc = fileDetailStatusDesc;
	}

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}

	public String getPayVendorId() {
		return payVendorId;
	}

	public void setPayVendorId(String payVendorId) {
		this.payVendorId = payVendorId;
	}

	

}