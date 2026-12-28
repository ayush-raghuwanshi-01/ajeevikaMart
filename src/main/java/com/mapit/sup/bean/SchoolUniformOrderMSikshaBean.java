package com.mapit.sup.bean;

import java.util.Date;

public class SchoolUniformOrderMSikshaBean {
	private Long index;
	private Long sessionId;
	private String schoolName;
	private String shgName;
	private String orderId;
	private Date orderDate;
	private Long schCode;
	private Long TotalCount;
	private Long MaleCount;
	private Long femaleCount;
		private Long totalOrderQty;
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	public Long getSessionId() {
		return sessionId;
	}
	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}
	public String getSchoolName() {
		return schoolName;
	}
	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}
	public String getShgName() {
		return shgName;
	}
	public void setShgName(String shgName) {
		this.shgName = shgName;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public Date getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}
	public Long getSchCode() {
		return schCode;
	}
	public void setSchCode(Long schCode) {
		this.schCode = schCode;
	}
	public Long getTotalCount() {
		return TotalCount;
	}
	public void setTotalCount(Long totalCount) {
		TotalCount = totalCount;
	}
	public Long getMaleCount() {
		return MaleCount;
	}
	public void setMaleCount(Long maleCount) {
		MaleCount = maleCount;
	}
	public Long getFemaleCount() {
		return femaleCount;
	}
	public void setFemaleCount(Long femaleCount) {
		this.femaleCount = femaleCount;
	}
	public Long getTotalOrderQty() {
		return totalOrderQty;
	}
	public void setTotalOrderQty(Long totalOrderQty) {
		this.totalOrderQty = totalOrderQty;
	}

}
