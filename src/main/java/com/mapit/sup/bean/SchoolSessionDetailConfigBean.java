package com.mapit.sup.bean;

import java.util.Date;

/********************************************
@author		: Narendra Maravi
String   	: 07-DEC-2020
Class  		: SchoolSessionDetailConfigBean.java
*********************************************/
public class SchoolSessionDetailConfigBean {

	private Long id;

	private Long schCode;

	private Long sessionId;

	private String orderPlacedStatus;

	private Long schoolDataFinalized;

	private Long totalCount;

	private Long maleCount;

	private Long femaleCount;

	private String createdBy;

	private Date createdDate;

	private String createdDateStr;

	private String modifiedBy;

	private Date modifiedDate;

	private String modifiedDateStr;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getSchCode() {
		return schCode;
	}

	public void setSchCode(Long schCode) {
		this.schCode = schCode;
	}

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}

	public String getOrderPlacedStatus() {
		return orderPlacedStatus;
	}

	public void setOrderPlacedStatus(String orderPlacedStatus) {
		this.orderPlacedStatus = orderPlacedStatus;
	}

	public Long getSchoolDataFinalized() {
		return schoolDataFinalized;
	}

	public void setSchoolDataFinalized(Long schoolDataFinalized) {
		this.schoolDataFinalized = schoolDataFinalized;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getCreatedDateStr() {
		return createdDateStr;
	}

	public void setCreatedDateStr(String createdDateStr) {
		this.createdDateStr = createdDateStr;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public Date getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getModifiedDateStr() {
		return modifiedDateStr;
	}

	public void setModifiedDateStr(String modifiedDateStr) {
		this.modifiedDateStr = modifiedDateStr;
	}

	public Long getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}

	public Long getMaleCount() {
		return maleCount;
	}

	public void setMaleCount(Long maleCount) {
		this.maleCount = maleCount;
	}

	public Long getFemaleCount() {
		return femaleCount;
	}

	public void setFemaleCount(Long femaleCount) {
		this.femaleCount = femaleCount;
	}


}
