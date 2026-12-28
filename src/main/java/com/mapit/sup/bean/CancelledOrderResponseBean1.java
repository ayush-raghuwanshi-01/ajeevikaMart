package com.mapit.sup.bean;

import java.util.List;

public class CancelledOrderResponseBean1 {
	private Long index;
	private Long id;
	private String shgGroupCode;
	private Integer isUrban;
	private String districtDemographyName;
	private String blockDemographyName;
	private String localbodyDemographyName;
	private String educationblockDemographyName;
	private String cancelledStatus1;
	private Boolean cancelledStatus2;
	private Long sessionId;

	List<CancelledOrdersBean> orderIds;

	public List<CancelledOrdersBean> getOrderIds() {
		return orderIds;
	}

	public void setOrderIds(List<CancelledOrdersBean> orderIds) {
		this.orderIds = orderIds;
	}

	public Long getIndex() {
		return index;
	}

	public void setIndex(Long index) {
		this.index = index;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getShgGroupCode() {
		return shgGroupCode;
	}

	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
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

	public Boolean getCancelledStatus2() {
		return cancelledStatus2;
	}

	public void setCancelledStatus2(Boolean cancelledStatus2) {
		this.cancelledStatus2 = cancelledStatus2;
	}

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}

}
