package com.mapit.sup.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "uniform_order_cancelled_data")
public class UniformOrderCancellationData implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id")
	private Long id;

	@Column(name = "order_id")
	private String orderId;

	@Column(name = "sch_code")
	private Long schCode;

	@Column(name = "shg_group_code")
	private String shgGroupCode;

	@Column(name = "total_order_qty")
	private Long totalOrderQty;

	@Column(name = "total_order_amount")
	private Long totalOrderamount;

	@Column(name = "order_status")
	private Long orderStatus;

	@Column(name = "is_urban")
	private Long isUrban;

	@Column(name = "district_demography_name")
	private String districtDemographyName;

	@Column(name = "block_demography_name")
	private String blockDemographyName;

	@Column(name = "localbody_demography_name")
	private String localBodyDemographyName;

	@Column(name = "educationblock_demography_name")
	private String educationBlockDemographyName;

	@Column(name = "cancelled_status_1")
	private String cancelledStatus1;

	@Column(name = "cancelled_status_2")
	private int cancelledStatus2;

	@Column(name = "session_id")
	private Long sessionId;

	@Column(name = "ip")
	private String ip;

	@Column(name = "modified_by")
	private String modifiedBy;

	@Column(name = "modified_date")
	private Timestamp modifiedDate;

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

	public String getShgGroupCode() {
		return shgGroupCode;
	}

	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}

	public Long getTotalOrderQty() {
		return totalOrderQty;
	}

	public void setTotalOrderQty(Long totalOrderQty) {
		this.totalOrderQty = totalOrderQty;
	}

	public Long getTotalOrderamount() {
		return totalOrderamount;
	}

	public void setTotalOrderamount(Long totalOrderamount) {
		this.totalOrderamount = totalOrderamount;
	}

	public Long getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(Long orderStatus) {
		this.orderStatus = orderStatus;
	}

	public String getDistrictDemographyName() {
		return districtDemographyName;
	}

	public void setDistrictDemographyName(String districtDemographyName) {
		this.districtDemographyName = districtDemographyName;
	}

	public String getBlockDemographyName() {
		return blockDemographyName;
	}

	public void setBlockDemographyName(String blockDemographyName) {
		this.blockDemographyName = blockDemographyName;
	}

	public String getLocalBodyDemographyName() {
		return localBodyDemographyName;
	}

	public void setLocalBodyDemographyName(String localBodyDemographyName) {
		this.localBodyDemographyName = localBodyDemographyName;
	}

	public String getEducationBlockDemographyName() {
		return educationBlockDemographyName;
	}

	public void setEducationBlockDemographyName(String educationBlockDemographyName) {
		this.educationBlockDemographyName = educationBlockDemographyName;
	}

	public Long getIsUrban() {
		return isUrban;
	}

	public void setIsUrban(Long isUrban) {
		this.isUrban = isUrban;
	}

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public Timestamp getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(Timestamp modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getCancelledStatus1() {
		return cancelledStatus1;
	}

	public void setCancelledStatus1(String cancelledStatus1) {
		this.cancelledStatus1 = cancelledStatus1;
	}

	public int getCancelledStatus2() {
		return cancelledStatus2;
	}

	public void setCancelledStatus2(int cancelledStatus2) {
		this.cancelledStatus2 = cancelledStatus2;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
