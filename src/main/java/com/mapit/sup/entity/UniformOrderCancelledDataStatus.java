package com.mapit.sup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "uniform_order_cancelled_data_status_1") // Replace 'YourTableName' with the actual table name
public class UniformOrderCancelledDataStatus {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;

	@Column(name = "order_id")
	private String orderId;

	@Column(name = "sch_code")
	private Long schCode;

	@Column(name = "shg_group_code")
	private String shgGroupCode;

	@Column(name = "total_order_qty")
	private Integer totalOrderQty;

	@Column(name = "total_order_amount")
	private Integer totalOrderAmount;

	@Column(name = "order_status")
	private Long orderStatus;

	@Column(name = "is_urban")
	private Integer isUrban;

	@Column(name = "district_demography_name")
	private String districtDemographyName;

	@Column(name = "block_demography_name")
	private String blockDemographyName;

	@Column(name = "localbody_demography_name")
	private String localbodyDemographyName;

	@Column(name = "educationblock_demography_name")
	private String educationblockDemographyName;

	@Column(name = "cancelled_status_1")
	private String cancelledStatus1;

	@Column(name = "cancelled_status_2")
	private int cancelledStatus2;

	@Column(name = "session_id")
	private Long sessionId;

	// Getters and Setters

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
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

	public Integer getTotalOrderQty() {
		return totalOrderQty;
	}

	public void setTotalOrderQty(Integer totalOrderQty) {
		this.totalOrderQty = totalOrderQty;
	}

	public Integer getTotalOrderAmount() {
		return totalOrderAmount;
	}

	public void setTotalOrderAmount(Integer totalOrderAmount) {
		this.totalOrderAmount = totalOrderAmount;
	}

	public Long getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(Long orderStatus) {
		this.orderStatus = orderStatus;
	}

	public Integer getIsUrban() {
		return isUrban;
	}

	public void setIsUrban(Integer isUrban) {
		this.isUrban = isUrban;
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

	public String getLocalbodyDemographyName() {
		return localbodyDemographyName;
	}

	public void setLocalbodyDemographyName(String localbodyDemographyName) {
		this.localbodyDemographyName = localbodyDemographyName;
	}

	public String getEducationblockDemographyName() {
		return educationblockDemographyName;
	}

	public void setEducationblockDemographyName(String educationblockDemographyName) {
		this.educationblockDemographyName = educationblockDemographyName;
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

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}
}
