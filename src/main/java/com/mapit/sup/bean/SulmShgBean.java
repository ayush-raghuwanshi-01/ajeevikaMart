package com.mapit.sup.bean;

import java.util.Date;
import java.util.List;
import java.util.Map;

public class SulmShgBean {

	private Long id;
	private Long index;
	private String shgGroupCode;
	private String shgName;
	private Date shgDof;
	private String strsShgDof;
	private String shgAddress;
    private String shgAccountNo;
	private String shgContactNo;
	private String newMobileNo;
	private String shgType;
	private String strAccountOpnDate;
	private String formedUnder;
	private String createdBy;
	private String strDoe;
	private String shgRfReceived;
	private Long isDeleted;
	private Long shgActivityCode;
	private String shgRfEligible;
	private String shgNameAcUpdated;

	private Long isInterestedForStiching;
	private Long stichingCapacity;
	private Long perMemberCapacity;
	private LocationBean location;
	private Long memberSize;
	private String isApproved;
	private Long approvedBy;
	private UserBean approvedByUser;
    private String approveDate;
    private String requestDate;
    
    private String bankName;
    private String branchName;
    private String ifscCode;
    private Long branchCode;
    List<SulmShgMemberLinkageBean> sulmShgMemberLinkageBean;
	List<SulmShgBeneficiaryDetailsBean> sulmShgBeneficiaryDetailsBeanList;
	
	private Long subDepartmentId;
	private SubDepartmentBean subDepartmentBean;
	private String approveRemark; 
	private String isPermissionToApprove;
	private String isPermissionToModify;
	private Long bankCode;
	private String shgOwnerName;
	private String shgOwnerDesignation;
	private Long bankCodeN;
	private Long branchCodeN;
	private Long changeDistrict;
	private Long changeLocalBody;
	private String shgAccountNoNew;
	private Map<String,String> shgOrderDetails;
    private Long changeBank; 
    
    private String shgLocation;
    private Long sessionId;
    private String sessionStr;
    private OrderConfigurationBean orderConfigBean;
	private String payVendorId;
    
    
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

	public Date getShgDof() {
		return shgDof;
	}

	public void setShgDof(Date shgDof) {
		this.shgDof = shgDof;
	}

	public String getStrsShgDof() {
		return strsShgDof;
	}

	public void setStrsShgDof(String strsShgDof) {
		this.strsShgDof = strsShgDof;
	}

	public String getShgAddress() {
		return shgAddress;
	}

	public void setShgAddress(String shgAddress) {
		this.shgAddress = shgAddress;
	}

	public String getShgAccountNo() {
		return shgAccountNo;
	}

	public void setShgAccountNo(String shgAccountNo) {
		this.shgAccountNo = shgAccountNo;
	}

	public String getShgContactNo() {
		return shgContactNo;
	}

	public void setShgContactNo(String shgContactNo) {
		this.shgContactNo = shgContactNo;
	}

	public String getShgType() {
		return shgType;
	}

	public void setShgType(String shgType) {
		this.shgType = shgType;
	}



	public String getStrAccountOpnDate() {
		return strAccountOpnDate;
	}

	public void setStrAccountOpnDate(String strAccountOpnDate) {
		this.strAccountOpnDate = strAccountOpnDate;
	}

	public String getFormedUnder() {
		return formedUnder;
	}

	public void setFormedUnder(String formedUnder) {
		this.formedUnder = formedUnder;
	}

	/*public Date getDoe() {
		return doe;
	}

	public void setDoe(Date doe) {
		this.doe = doe;
	}*/

	public String getStrDoe() {
		return strDoe;
	}

	public void setStrDoe(String strDoe) {
		this.strDoe = strDoe;
	}

	public String getShgRfReceived() {
		return shgRfReceived;
	}

	public void setShgRfReceived(String shgRfReceived) {
		this.shgRfReceived = shgRfReceived;
	}

	public Long getIsDeleted() {
		return isDeleted;
	}

	public void setIsDeleted(Long isDeleted) {
		this.isDeleted = isDeleted;
	}

	public Long getShgActivityCode() {
		return shgActivityCode;
	}

	public void setShgActivityCode(Long shgActivityCode) {
		this.shgActivityCode = shgActivityCode;
	}

	public String getShgRfEligible() {
		return shgRfEligible;
	}

	public void setShgRfEligible(String shgRfEligible) {
		this.shgRfEligible = shgRfEligible;
	}

	public String getShgNameAcUpdated() {
		return shgNameAcUpdated;
	}

	public void setShgNameAcUpdated(String shgNameAcUpdated) {
		this.shgNameAcUpdated = shgNameAcUpdated;
	}

	public Long getIsInterestedForStiching() {
		return isInterestedForStiching;
	}

	public void setIsInterestedForStiching(Long isInterestedForStiching) {
		this.isInterestedForStiching = isInterestedForStiching;
	}

	public Long getStichingCapacity() {
		return stichingCapacity;
	}

	public void setStichingCapacity(Long stichingCapacity) {
		this.stichingCapacity = stichingCapacity;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public List<SulmShgMemberLinkageBean> getSulmShgMemberLinkageBean() {
		return sulmShgMemberLinkageBean;
	}

	public void setSulmShgMemberLinkageBean(List<SulmShgMemberLinkageBean> sulmShgMemberLinkageBean) {
		this.sulmShgMemberLinkageBean = sulmShgMemberLinkageBean;
	}

	public Long getPerMemberCapacity() {
		return perMemberCapacity;
	}

	public void setPerMemberCapacity(Long perMemberCapacity) {
		this.perMemberCapacity = perMemberCapacity;
	}

	public List<SulmShgBeneficiaryDetailsBean> getSulmShgBeneficiaryDetailsBeanList() {
		return sulmShgBeneficiaryDetailsBeanList;
	}

	public void setSulmShgBeneficiaryDetailsBeanList(
			List<SulmShgBeneficiaryDetailsBean> sulmShgBeneficiaryDetailsBeanList) {
		this.sulmShgBeneficiaryDetailsBeanList = sulmShgBeneficiaryDetailsBeanList;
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

	public String getIsApproved() {
		return isApproved;
	}

	public void setIsApproved(String isApproved) {
		this.isApproved = isApproved;
	}

	public long getMemberSize() {
		return memberSize;
	}

	public void setMemberSize(long memberSize) {
		this.memberSize = memberSize;
	}

	public Long getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(Long approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(String approveDate) {
		this.approveDate = approveDate;
	}

	public void setMemberSize(Long memberSize) {
		this.memberSize = memberSize;
	}

	public UserBean getApprovedByUser() {
		return approvedByUser;
	}

	public void setApprovedByUser(UserBean approvedByUser) {
		this.approvedByUser = approvedByUser;
	}

	public String getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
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

	public String getNewMobileNo() {
		return newMobileNo;
	}

	public void setNewMobileNo(String newMobileNo) {
		this.newMobileNo = newMobileNo;
	}

	public String getApproveRemark() {
		return approveRemark;
	}

	public void setApproveRemark(String approveRemark) {
		this.approveRemark = approveRemark;
	}

	public String getIsPermissionToApprove() {
		return isPermissionToApprove;
	}

	public void setIsPermissionToApprove(String isPermissionToApprove) {
		this.isPermissionToApprove = isPermissionToApprove;
	}

	public Map<String, String> getShgOrderDetails() {
		return shgOrderDetails;
	}

	public void setShgOrderDetails(Map<String, String> shgOrderDetails) {
		this.shgOrderDetails = shgOrderDetails;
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

	public String getIsPermissionToModify() {
		return isPermissionToModify;
	}

	public void setIsPermissionToModify(String isPermissionToModify) {
		this.isPermissionToModify = isPermissionToModify;
	}

	public Long getBankCode() {
		return bankCode;
	}

	public void setBankCode(Long bankCode) {
		this.bankCode = bankCode;
	}

	public Long getBranchCode() {
		return branchCode;
	}

	public void setBranchCode(Long branchCode) {
		this.branchCode = branchCode;
	}

	public Long getBankCodeN() {
		return bankCodeN;
	}

	public void setBankCodeN(Long bankCodeN) {
		this.bankCodeN = bankCodeN;
	}

	public Long getBranchCodeN() {
		return branchCodeN;
	}

	public void setBranchCodeN(Long branchCodeN) {
		this.branchCodeN = branchCodeN;
	}

	public String getShgAccountNoNew() {
		return shgAccountNoNew;
	}

	public void setShgAccountNoNew(String shgAccountNoNew) {
		this.shgAccountNoNew = shgAccountNoNew;
	}

	public Long getChangeBank() {
		return changeBank;
	}

	public void setChangeBank(Long changeBank) {
		this.changeBank = changeBank;
	}

	public Long getChangeDistrict() {
		return changeDistrict;
	}

	public void setChangeDistrict(Long changeDistrict) {
		this.changeDistrict = changeDistrict;
	}

	public Long getChangeLocalBody() {
		return changeLocalBody;
	}

	public void setChangeLocalBody(Long changeLocalBody) {
		this.changeLocalBody = changeLocalBody;
	}

	public String getShgLocation() {
		return shgLocation;
	}

	public void setShgLocation(String shgLocation) {
		this.shgLocation = shgLocation;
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

	/*public Date getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(Date approveDate) {
		this.approveDate = approveDate;
	}*/

	
}
