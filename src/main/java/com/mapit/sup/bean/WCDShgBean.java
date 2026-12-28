package com.mapit.sup.bean;

import java.util.Date;
import java.util.List;
import java.util.Map;

public class WCDShgBean {
	private Long id;
	private String shgGroupCode;
	private String shgName;
	private String shgAuthPersonName;
	private String shgAuthPersonMobile;
	private String shgAddress;
	private String shgContactNo;
	private String newShgContactNo;
	private String bankName;
	//private String bankCode;
	//private String branchCode;
	private String shgAccountNo;
	private String branchName;
	private String ifscCode;

	private String branchAddress;
	private String shgType;
	private Long stateDemographyId;
	private String onboardingDate;
	private String requestDate;
	private String isApproved;
	private Long approvedBy;
	private Date approvedDate;
	private String shgOwnerName;
	private Long isInterestedForStiching;
	private String isPermissionToApprove;
	private String isPermissionToModify;
	private Long index;
    private String approveRemark;
	private String isDeleted;
	private Long stichingCapacity;
	private LocationBean location;
	private UserBean approvedByUser;
    private Date approveDate;
    private String strApproveDate;
    private Long subDepartmentId;
    private SubDepartmentBean subDepartmentBean;
	private String shgOwnerDesignation;
	private List<WcdSHGMemberBean> listWcdSHGMemberBean;
	private List<WcdSHGMemberBean> listWcdSHGMemberBeanEdit;
	private Long perMemberCapacity;
	private String unionName;
	private String sanghMitraName;
	private String sanghMitraContactNo ;
	private String unionDesignation;
	private String unionAuthPerson;
	private String unionAuthMobile;
	private Long memberSize;
	
	private String shgLocation;
	private String bankNameN;
	private String branchNameN;
	private String shgAccountNoNew;
	private String ifscNameNew;
	private Long  changeBank;
	private Long addMember;
	private Map<String,String> shgOrderDetails;
	private Long sessionId;
	private String sessionStr;
	private OrderConfigurationBean orderConfigBean;
	private String payVendorId;
	   
	public Map<String, String> getShgOrderDetails() {
		return shgOrderDetails;
	}
	public void setShgOrderDetails(Map<String, String> shgOrderDetails) {
		this.shgOrderDetails = shgOrderDetails;
	}
	public void setMemberSize(Long memberSize) {
		this.memberSize = memberSize;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getShgGroupCode() {
		return shgGroupCode;
	}
	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}
	public String getShgName() {
		return shgName;
	}
	public void setShgName(String shgName) {
		this.shgName = shgName;
	}
	public String getShgAuthPersonName() {
		return shgAuthPersonName;
	}
	public void setShgAuthPersonName(String shgAuthPersonName) {
		this.shgAuthPersonName = shgAuthPersonName;
	}
	public String getShgAuthPersonMobile() {
		return shgAuthPersonMobile;
	}
	public void setShgAuthPersonMobile(String shgAuthPersonMobile) {
		this.shgAuthPersonMobile = shgAuthPersonMobile;
	}
	public String getShgAddress() {
		return shgAddress;
	}
	public void setShgAddress(String shgAddress) {
		this.shgAddress = shgAddress;
	}
	public String getShgContactNo() {
		return shgContactNo;
	}
	public void setShgContactNo(String shgContactNo) {
		this.shgContactNo = shgContactNo;
	}
	public String getNewShgContactNo() {
		return newShgContactNo;
	}
	public void setNewShgContactNo(String newShgContactNo) {
		this.newShgContactNo = newShgContactNo;
	}
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getIfscCode() {
		return ifscCode;
	}
	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	
	public String getBranchAddress() {
		return branchAddress;
	}
	public void setBranchAddress(String branchAddress) {
		this.branchAddress = branchAddress;
	}
	public Long getAddMember() {
		return addMember;
	}
	public void setAddMember(Long addMember) {
		this.addMember = addMember;
	}
	public String getShgType() {
		return shgType;
	}
	public Long getChangeBank() {
		return changeBank;
	}
	public void setChangeBank(Long changeBank) {
		this.changeBank = changeBank;
	}
	public void setShgType(String shgType) {
		this.shgType = shgType;
	}
	public Long getStateDemographyId() {
		return stateDemographyId;
	}
	public void setStateDemographyId(Long stateDemographyId) {
		this.stateDemographyId = stateDemographyId;
	}
	public String getOnboardingDate() {
		return onboardingDate;
	}
	public void setOnboardingDate(String onboardingDate) {
		this.onboardingDate = onboardingDate;
	}
	public String getRequestDate() {
		return requestDate;
	}
	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}
	public String getIsApproved() {
		return isApproved;
	}
	public void setIsApproved(String isApproved) {
		this.isApproved = isApproved;
	}
	public Long getApprovedBy() {
		return approvedBy;
	}
	public void setApprovedBy(Long approvedBy) {
		this.approvedBy = approvedBy;
	}
	public Date getApprovedDate() {
		return approvedDate;
	}
	public void setApprovedDate(Date approvedDate) {
		this.approvedDate = approvedDate;
	}
	public String getShgOwnerName() {
		return shgOwnerName;
	}
	public void setShgOwnerName(String shgOwnerName) {
		this.shgOwnerName = shgOwnerName;
	}
	public String getShgOwnerDesignation() {
		return shgOwnerDesignation;
	}
	public void setShgOwnerDesignation(String shgOwnerDesignation) {
		this.shgOwnerDesignation = shgOwnerDesignation;
	}
	public List<WcdSHGMemberBean> getListWcdSHGMemberBean() {
		return listWcdSHGMemberBean;
	}
	public void setListWcdSHGMemberBean(List<WcdSHGMemberBean> listWcdSHGMemberBean) {
		this.listWcdSHGMemberBean = listWcdSHGMemberBean;
	}
	public Long getIsInterestedForStiching() {
		return isInterestedForStiching;
	}
	public void setIsInterestedForStiching(Long isInterestedForStiching) {
		this.isInterestedForStiching = isInterestedForStiching;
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
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	public SubDepartmentBean getSubDepartmentBean() {
		return subDepartmentBean;
	}
	public void setSubDepartmentBean(SubDepartmentBean subDepartmentBean) {
		this.subDepartmentBean = subDepartmentBean;
	}
	public String getIsDeleted() {
		return isDeleted;
	}
	public void setIsDeleted(String isDeleted) {
		this.isDeleted = isDeleted;
	}
	public Long getStichingCapacity() {
		return stichingCapacity;
	}
	public void setStichingCapacity(Long stichingCapacity) {
		this.stichingCapacity = stichingCapacity;
	}
	public LocationBean getLocation() {
		return location;
	}
	public void setLocation(LocationBean location) {
		this.location = location;
	}
	public UserBean getApprovedByUser() {
		return approvedByUser;
	}
	public void setApprovedByUser(UserBean approvedByUser) {
		this.approvedByUser = approvedByUser;
	}
	public Date getApproveDate() {
		return approveDate;
	}
	public void setApproveDate(Date approveDate) {
		this.approveDate = approveDate;
	}
	public String getStrApproveDate() {
		return strApproveDate;
	}
	public void setStrApproveDate(String strApproveDate) {
		this.strApproveDate = strApproveDate;
	}
	public Long getSubDepartmentId() {
		return subDepartmentId;
	}
	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
	}
	public String getApproveRemark() {
		return approveRemark;
	}
	public Long getPerMemberCapacity() {
		return perMemberCapacity;
	}
	public void setPerMemberCapacity(Long perMemberCapacity) {
		this.perMemberCapacity = perMemberCapacity;
	}
	public void setApproveRemark(String approveRemark) {
		this.approveRemark = approveRemark;
	}
	/*public String getBankCode() {
		return bankCode;
	}
	public void setBankCode(String bankCode) {
		this.bankCode = bankCode;
	}
	public String getBranchCode() {
		return branchCode;
	}
	public void setBranchCode(String branchCode) {
		this.branchCode = branchCode;
	}*/
	public String getShgAccountNo() {
		return shgAccountNo;
	}
	public void setShgAccountNo(String shgAccountNo) {
		this.shgAccountNo = shgAccountNo;
	}
	public String getUnionName() {
		return unionName;
	}
	public void setUnionName(String unionName) {
		this.unionName = unionName;
	}
	public String getSanghMitraName() {
		return sanghMitraName;
	}
	public void setSanghMitraName(String sanghMitraName) {
		this.sanghMitraName = sanghMitraName;
	}
	public String getSanghMitraContactNo() {
		return sanghMitraContactNo;
	}
	public void setSanghMitraContactNo(String sanghMitraContactNo) {
		this.sanghMitraContactNo = sanghMitraContactNo;
	}
	public String getUnionDesignation() {
		return unionDesignation;
	}
	public void setUnionDesignation(String unionDesignation) {
		this.unionDesignation = unionDesignation;
	}
	public String getUnionAuthPerson() {
		return unionAuthPerson;
	}
	public void setUnionAuthPerson(String unionAuthPerson) {
		this.unionAuthPerson = unionAuthPerson;
	}
	public String getUnionAuthMobile() {
		return unionAuthMobile;
	}
	public void setUnionAuthMobile(String unionAuthMobile) {
		this.unionAuthMobile = unionAuthMobile;
	}
	public Long getMemberSize() {
		return memberSize;
	}
	public void setMemberSize(long memberSize) {
		this.memberSize = memberSize;
	}
	public String getShgLocation() {
		return shgLocation;
	}
	public void setShgLocation(String shgLocation) {
		this.shgLocation = shgLocation;
	}
	
	public String getShgAccountNoNew() {
		return shgAccountNoNew;
	}
	public void setShgAccountNoNew(String shgAccountNoNew) {
		this.shgAccountNoNew = shgAccountNoNew;
	}
	
	public String getBankNameN() {
		return bankNameN;
	}
	public void setBankNameN(String bankNameN) {
		this.bankNameN = bankNameN;
	}
	public String getBranchNameN() {
		return branchNameN;
	}
	public void setBranchNameN(String branchNameN) {
		this.branchNameN = branchNameN;
	}
	public String getIfscNameNew() {
		return ifscNameNew;
	}
	public void setIfscNameNew(String ifscNameNew) {
		this.ifscNameNew = ifscNameNew;
	}
	public List<WcdSHGMemberBean> getListWcdSHGMemberBeanEdit() {
		return listWcdSHGMemberBeanEdit;
	}
	public void setListWcdSHGMemberBeanEdit(List<WcdSHGMemberBean> listWcdSHGMemberBeanEdit) {
		this.listWcdSHGMemberBeanEdit = listWcdSHGMemberBeanEdit;
	}
	public OrderConfigurationBean getOrderConfigBean() {
		return orderConfigBean;
	}
	public void setOrderConfigBean(OrderConfigurationBean orderConfigBean) {
		this.orderConfigBean = orderConfigBean;
	}
	public Long getSessionId() {
		return sessionId;
	}
	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}
	public String getSessionStr() {
		return sessionStr;
	}
	public void setSessionStr(String sessionStr) {
		this.sessionStr = sessionStr;
	}
	public String getPayVendorId() {
		return payVendorId;
	}
	public void setPayVendorId(String payVendorId) {
		this.payVendorId = payVendorId;
	}
	
}
