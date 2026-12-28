package com.mapit.sup.bean;

import java.time.LocalDateTime;

public class OrderDeleteDetailsBean {

	

	String orderId;

	Long schCode;

	LocalDateTime isDeleted;

	String paymentStatus;

	String ipAddress;

	String remark;

	String deletedBy;

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public Long getSchCode() {
		return schCode;
	}

	public void setSchCode(Long schCode) {
		this.schCode = schCode;
	}

	public LocalDateTime getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(LocalDateTime isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getDeletedBy() {
		return deletedBy;
	}

	public void setDeletedBy(String deletedBy) {
		this.deletedBy = deletedBy;
	}


}
