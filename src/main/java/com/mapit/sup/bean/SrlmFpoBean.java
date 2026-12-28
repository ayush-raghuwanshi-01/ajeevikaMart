package com.mapit.sup.bean;

public class SrlmFpoBean {
	private Long id;
	private String fpoGroupCode;
	private String fpoName;
	private String fpoAddress;
	private String fpoContactNo;
	private Long demographyId;
	private String isApproved;
	private Long approvedBy;
	private String fpoActive;
	private LocationBean location;
	private Long subDepartmentId;
	private SubDepartmentBean subDepartmentBean;
	private UserBean approvedByUser;
	private String approvedDate;
	private String isPermissionToApprove;
	private String isPermissionToModify;
	
	private Long index;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	

	public Long getDemographyId() {
		return demographyId;
	}

	public void setDemographyId(Long demographyId) {
		this.demographyId = demographyId;
	}

	public String getIsApproved() {
		return isApproved;
	}

	public void setIsApproved(String isApproved) {
		this.isApproved = isApproved;
	}

	public LocationBean getLocation() {
		return location;
	}

	public void setLocation(LocationBean location) {
		this.location = location;
	}

	public Long getIndex() {
		return index;
	}

	public void setIndex(Long index) {
		this.index = index;
	}

	public Long getSubDepartmentId() {
		return subDepartmentId;
	}

	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
	}

	public SubDepartmentBean getSubDepartmentBean() {
		return subDepartmentBean;
	}

	public void setSubDepartmentBean(SubDepartmentBean subDepartmentBean) {
		this.subDepartmentBean = subDepartmentBean;
	}

	public String getFpoGroupCode() {
		return fpoGroupCode;
	}

	public void setFpoGroupCode(String fpoGroupCode) {
		this.fpoGroupCode = fpoGroupCode;
	}

	public String getFpoName() {
		return fpoName;
	}

	public void setFpoName(String fpoName) {
		this.fpoName = fpoName;
	}

	public String getFpoAddress() {
		return fpoAddress;
	}

	public void setFpoAddress(String fpoAddress) {
		this.fpoAddress = fpoAddress;
	}

	public String getFpoContactNo() {
		return fpoContactNo;
	}

	public void setFpoContactNo(String fpoContactNo) {
		this.fpoContactNo = fpoContactNo;
	}

	public String getFpoActive() {
		return fpoActive;
	}

	public void setFpoActive(String fpoActive) {
		this.fpoActive = fpoActive;
	}

	public Long getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(Long approvedBy) {
		this.approvedBy = approvedBy;
	}

	public UserBean getApprovedByUser() {
		return approvedByUser;
	}

	public void setApprovedByUser(UserBean approvedByUser) {
		this.approvedByUser = approvedByUser;
	}

	public String getApprovedDate() {
		return approvedDate;
	}

	public void setApprovedDate(String approvedDate) {
		this.approvedDate = approvedDate;
	}

	public String getIsPermissionToApprove() {
		return isPermissionToApprove;
	}

	public void setIsPermissionToApprove(String isPermissionToApprove) {
		this.isPermissionToApprove = isPermissionToApprove;
	}

	public String getIsPermissionToModify() {
		return isPermissionToModify;
	}

	public void setIsPermissionToModify(String isPermissionToModify) {
		this.isPermissionToModify = isPermissionToModify;
	}
	
	
	
}
