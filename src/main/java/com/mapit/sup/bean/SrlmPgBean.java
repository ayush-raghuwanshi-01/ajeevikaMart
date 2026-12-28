package com.mapit.sup.bean;

public class SrlmPgBean {
	private Long id;
	private String pgGroupCode;
	private String pgName;
	private String pgAddress;
	private String pgContactNo;
	private Long demographyId;
	private String isApproved;
	private Long approvedBy;
	private UserBean approvedByUser;
	private String approvedDate;
	private String pgActive;
	private LocationBean location;
	private Long subDepartmentId;
	private SubDepartmentBean subDepartmentBean;
	private String isPermissionToApprove;
	private String isPermissionToModify;
	
	private Long index;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPgGroupCode() {
		return pgGroupCode;
	}

	public void setPgGroupCode(String pgGroupCode) {
		this.pgGroupCode = pgGroupCode;
	}

	public String getPgName() {
		return pgName;
	}

	public void setPgName(String pgName) {
		this.pgName = pgName;
	}

	public String getPgAddress() {
		return pgAddress;
	}

	public void setPgAddress(String pgAddress) {
		this.pgAddress = pgAddress;
	}

	public String getPgContactNo() {
		return pgContactNo;
	}

	public void setPgContactNo(String pgContactNo) {
		this.pgContactNo = pgContactNo;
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

	public String getPgActive() {
		return pgActive;
	}

	public void setPgActive(String pgActive) {
		this.pgActive = pgActive;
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

	public Long getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(Long approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getApprovedDate() {
		return approvedDate;
	}

	public void setApprovedDate(String approvedDate) {
		this.approvedDate = approvedDate;
	}

	public UserBean getApprovedByUser() {
		return approvedByUser;
	}

	public void setApprovedByUser(UserBean approvedByUser) {
		this.approvedByUser = approvedByUser;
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
