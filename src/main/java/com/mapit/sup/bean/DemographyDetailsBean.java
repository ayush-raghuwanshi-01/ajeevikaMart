package com.mapit.sup.bean;

public class DemographyDetailsBean {
	
	private Long demograpgyTypeId;
	
	private String demographyTypeName;
	
	//available only for district level users
	private String districtName;

	/** Org/geo/warehouse/SHG name for admin sidebar branding */
	private String orgDisplayName;

	public Long getDemograpgyTypeId() {
		return demograpgyTypeId;
	}

	public void setDemograpgyTypeId(Long demograpgyTypeId) {
		this.demograpgyTypeId = demograpgyTypeId;
	}

	public String getDemographyTypeName() {
		return demographyTypeName;
	}

	public void setDemographyTypeName(String demographyTypeName) {
		this.demographyTypeName = demographyTypeName;
	}

	public String getDistrictName() {
		return districtName;
	}

	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}

	public String getOrgDisplayName() {
		return orgDisplayName;
	}

	public void setOrgDisplayName(String orgDisplayName) {
		this.orgDisplayName = orgDisplayName;
	}

}
