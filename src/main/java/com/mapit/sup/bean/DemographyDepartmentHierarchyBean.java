package com.mapit.sup.bean;

public class DemographyDepartmentHierarchyBean {

	private Long id ;
	private Long demographytypeId;
	private Long level;
	private Long subDepartmentId ;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getDemographytypeId() {
		return demographytypeId;
	}
	public void setDemographytypeId(Long demographytypeId) {
		this.demographytypeId = demographytypeId;
	}
	public Long getLevel() {
		return level;
	}
	public void setLevel(Long level) {
		this.level = level;
	}
	public Long getSubDepartmentId() {
		return subDepartmentId;
	}
	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
	}
	
}
