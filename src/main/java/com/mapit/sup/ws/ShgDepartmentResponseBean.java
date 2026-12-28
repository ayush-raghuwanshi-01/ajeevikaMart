package com.mapit.sup.ws;

public class ShgDepartmentResponseBean {
	
	private String subDepartmentName;
	private String subDepartmentCode ;
	private DepartmentResponseBean department ;
	public String getSubDepartmentName() {
		return subDepartmentName;
	}
	public void setSubDepartmentName(String subDepartmentName) {
		this.subDepartmentName = subDepartmentName;
	}
	public String getSubDepartmentCode() {
		return subDepartmentCode;
	}
	public void setSubDepartmentCode(String subDepartmentCode) {
		this.subDepartmentCode = subDepartmentCode;
	}
	public DepartmentResponseBean getDepartment() {
		return department;
	}
	public void setDepartment(DepartmentResponseBean department) {
		this.department = department;
	}

}
