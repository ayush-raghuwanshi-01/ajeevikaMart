package com.mapit.sup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mst_office")
public class Office {
	
	@Id
//	@GeneratedValue(strategy=GenerationType.AUTO)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "office_id")
	private Long officeId;
	
	@Column(name = "office_type_id")
	private Long officeTypeId;
	
	@Column(name = "sub_department_id")
	private Long subDepartmentId;
	
	@Column(name = "office_name_eng")
	private String officeNameEng;
	
	@Column(name = "office_name_hi")
	private String officeNameHi;
	
	@Column(name = "demography_id")
	private Long demographyId;
	
	@Column(name = "state_demography_id")
	private Long stateDemographyId;
	
	@Column(name = "district_demography_id")
	private Long districtDemographyId;
	
	@Column(name = "block_demography_id")
	private Long blockDemographyId;
	
	@Column(name = "localbody_demography_id")
	private Long localbodyDemographyId;
	
	@Column(name = "educationblock_demography_id")
	private Long educationblockDemographyId;
	
	
	@Column(name = "is_active")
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

	public Long getLocalbodyDemographyId() {
		return localbodyDemographyId;
	}

	public void setLocalbodyDemographyId(Long localbodyDemographyId) {
		this.localbodyDemographyId = localbodyDemographyId;
	}

	public Long getEducationblockDemographyId() {
		return educationblockDemographyId;
	}

	public void setEducationblockDemographyId(Long educationblockDemographyId) {
		this.educationblockDemographyId = educationblockDemographyId;
	}
	
	
	

}
