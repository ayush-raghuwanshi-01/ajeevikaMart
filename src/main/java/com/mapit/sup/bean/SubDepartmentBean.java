package com.mapit.sup.bean;



public class SubDepartmentBean {
	
	private Long   subDepartmentId;
	private String subDepartmentNameEnglish;
	private String subDepartmentNameHindi;
	private String subDepartmentCode ;
	private String hierarchyType ;
	private DepartmentBean department ;

	public Long getSubDepartmentId() {
		return subDepartmentId;
	}

	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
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

	public DepartmentBean getDepartment() {
		return department;
	}

	public void setDepartment(DepartmentBean department) {
		this.department = department;
	}
}
