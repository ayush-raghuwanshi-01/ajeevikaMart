package com.mapit.sup.bean;


public class OfficeBean {
	

	private Long officeId;
	
	private Long officeTypeId;
	
    private String officeNameEng;
	
	private String officeNameHi;
	
	private Long demographyId;
	
	private Long subDepartmentId;
	
	private SubDepartmentBean subDepartment;
	
	private LocationBean location;
	private DemographyBean demography;
	
	private Long isActive;

	
	public Long getOfficeId() {
		return officeId;
	}

	public void setOfficeId(Long officeId) {
		this.officeId = officeId;
	}

	public Long getOfficeTypeId() {
		return officeTypeId;
	}

	public void setOfficeTypeId(Long officeTypeId) {
		this.officeTypeId = officeTypeId;
	}

	public Long getSubDepartmentId() {
		return subDepartmentId;
	}

	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
	}

	public String getOfficeNameEng() {
		return officeNameEng;
	}

	public void setOfficeNameEng(String officeNameEng) {
		this.officeNameEng = officeNameEng;
	}

	public String getOfficeNameHi() {
		return officeNameHi;
	}

	public void setOfficeNameHi(String officeNameHi) {
		this.officeNameHi = officeNameHi;
	}

	public Long getDemographyId() {
		return demographyId;
	}

	public void setDemographyId(Long demographyId) {
		this.demographyId = demographyId;
	}

	public Long getIsActive() {
		return isActive;
	}

	public void setIsActive(Long isActive) {
		this.isActive = isActive;
	}

	public SubDepartmentBean getSubDepartment() {
		return subDepartment;
	}

	

	public LocationBean getLocation() {
		return location;
	}

	public void setLocation(LocationBean location) {
		this.location = location;
	}

	public DemographyBean getDemography() {
		return demography;
	}

	public void setDemography(DemographyBean demography) {
		this.demography = demography;
	}

	public void setSubDepartment(SubDepartmentBean subDepartment) {
		this.subDepartment = subDepartment;
	}

}
