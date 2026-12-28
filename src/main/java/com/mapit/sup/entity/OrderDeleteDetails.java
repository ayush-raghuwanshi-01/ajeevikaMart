package com.mapit.sup.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
@Entity
@Table(name="shg_tbl_unmapping_log")
public class OrderDeleteDetails  {
	
	/**
	 * Author Ashish Tiwari
	 */
	private static final long serialVersionUID = 1L;
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
	private Long id;
	
	
	@Column(name="order_id")
	private String orderId;
	
	
	@Column(name="sch_code")
	private Long schCode;
	
	// @JsonFormat(shape = Shape.STRING , pattern = "dd-MM-YYYY")
	 @Temporal(TemporalType.TIMESTAMP)
	@Column(name="is_deleted")
	private Date isDeleted;
	
	@Column(name="deleted_by")
	private String deletedBy;
	
	@Column(name="payment_status")
	private String paymentStatus;
	
	@Column(name="ip_address")
	private String ipAddress;
	
	@Column(name="remark")
	private String remark;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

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

	public Date getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Date isDeleted) {
		this.isDeleted = isDeleted;
	}

	public String getDeletedBy() {
		return deletedBy;
	}

	public void setDeletedBy(String deletedBy) {
		this.deletedBy = deletedBy;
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

}