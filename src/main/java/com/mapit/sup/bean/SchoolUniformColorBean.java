package com.mapit.sup.bean;

import java.util.List;

public class SchoolUniformColorBean {
	private Long id;
	private Long stateDemographyId;
	private Long districtDemographyId;
	private Long blockDemographyId;
	private Long educationBlockDemographyId;
	private Long colorCode;
	private LocationBean location;
	private String colorDesc;
	private List<SchoolUniformColorBean> listMstUniformColor;
	private String image;
	private Long colorType;
	private String colorName;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getStateDemographyId() {
		return stateDemographyId;
	}
	public void setStateDemographyId(Long stateDemographyId) {
		this.stateDemographyId = stateDemographyId;
	}
	public Long getDistrictDemographyId() {
		return districtDemographyId;
	}
	public void setDistrictDemographyId(Long districtDemographyId) {
		this.districtDemographyId = districtDemographyId;
	}
	public Long getBlockDemographyId() {
		return blockDemographyId;
	}
	public void setBlockDemographyId(Long blockDemographyId) {
		this.blockDemographyId = blockDemographyId;
	}
	public Long getEducationBlockDemographyId() {
		return educationBlockDemographyId;
	}
	public void setEducationBlockDemographyId(Long educationBlockDemographyId) {
		this.educationBlockDemographyId = educationBlockDemographyId;
	}
	public Long getColorCode() {
		return colorCode;
	}
	public void setColorCode(Long colorCode) {
		this.colorCode = colorCode;
	}
	public LocationBean getLocation() {
		return location;
	}
	public void setLocation(LocationBean location) {
		this.location = location;
	}
	
	
	
	public List<SchoolUniformColorBean> getListMstUniformColor() {
		return listMstUniformColor;
	}
	public void setListMstUniformColor(List<SchoolUniformColorBean> listMstUniformColor) {
		this.listMstUniformColor = listMstUniformColor;
	}
	public Long getColorType() {
		return colorType;
	}
	public void setColorType(Long colorType) {
		this.colorType = colorType;
	}
	public String getColorDesc() {
		return colorDesc;
	}
	public void setColorDesc(String colorDesc) {
		this.colorDesc = colorDesc;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public String getColorName() {
		return colorName;
	}
	public void setColorName(String colorName) {
		this.colorName = colorName;
	}

}
