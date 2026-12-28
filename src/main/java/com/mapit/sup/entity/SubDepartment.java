package com.mapit.sup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="mst_sub_department")
public class SubDepartment {
	
	
	@Id
	@Column(name="sub_department_id")
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Long subDepartmentId;
	
	@Column(name="department_id")
	private Long departmentId;
	
	@Column(name="sub_department_name_eng")
	private String subDepartmentNameEnglish;
	
	@Column(name="sub_department_name_hi")
	private String subDepartmentNameHindi;
	
	@Column(name="sub_department_code")
	private String subDepartmentCode;
	
	@Column(name="hierarchy_type")
	private String hierarchyType;
	
	
	
	

	public Long getSubDepartmentId() {
		return subDepartmentId;
	}

	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
	}

	public Long getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}

	public String getSubDepartmentNameEnglish() {
		return subDepartmentNameEnglish;
	}

	public void setSubDepartmentNameEnglish(String subDepartmentNameEnglish) {
		this.subDepartmentNameEnglish = subDepartmentNameEnglish;
	}

	public String getSubDepartmentNameHindi() {
		return subDepartmentNameHindi;
	}

	public void setSubDepartmentNameHindi(String subDepartmentNameHindi) {
		this.subDepartmentNameHindi = subDepartmentNameHindi;
	}

	public String getSubDepartmentCode() {
		return subDepartmentCode;
	}

	public void setSubDepartmentCode(String subDepartmentCode) {
		this.subDepartmentCode = subDepartmentCode;
	}

	public String getHierarchyType() {
		return hierarchyType;
	}

	public void setHierarchyType(String hierarchyType) {
		this.hierarchyType = hierarchyType;
	}

	
	

}
