package com.mapit.sup.bean;

import java.util.Date;
import java.util.List;
import java.util.Map;

public class SrlmShgBean {
private Long id;
private Long index;
	
	private Long  changeBank;
	private String shgGroupCode;
	private String entityCode;
	private String shgName;
	private String groupName;
	private Date groupFormationDate;
	private String strgroupFormationDate;
	private String opDateOfAccount;
	private String meetingFrequency;
	private String usualAmountOfSaving;
	private String cooptionDate;
	private String shgActive;
	private String compStatus;
	private String shgNameAcUpdated;
	private String mobileNo;
	private String newMobileNo;
	private String bankAccountNo1;
	private String bankAccountNo;
	private SRLMBankDetailsBean srlmBankDetailsBean;
	
	private Long isInterestedForStiching;
	private Long stichingCapacity;
	private Long perMemberCapacity;
	private String isApproved;
	private Long approvedBy;
	private UserBean approvedByUser;
	private Date approveDate;
	private String strApproveDate;
	private String requestDate;
	private LocationBean location;
	private List<SrlmSHGMemberBean> listSrlmSHGMember;

	private Long subDepartmentId;
	private SubDepartmentBean subDepartmentBean;
    private Long size;
    private String approveRemark;
    private String bankCodeN;
	private String branchCodeN;
    private String isPermissionToApprove;
    private String isPermissionToModify;
    private String shgAccountNoNew;
    private String shgOwnerName;
    private String shgOwnerDesignation;
    private String bankName;
    private Long bankCode;
    private Long branchCode;
    private String branchName;
    private String ifscCode;
    private String ifscCodeN;
    private Long changeDistrict;
	private Long changeBlock;
    private Map<String,String> shgOrderDetails;
    private String shgLocation;
    private Long sessionId;
    private String sessionStr;
    private OrderConfigurationBean orderConfigBean;
	private String payVendorId;
	private Long stateDemographyId;
	private Long districtDemographyId;
	private Long blockDemographyId;
	private Long localbodyDemographyId;

	private String districtName;
	private String blockName;
    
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


	public String getEntityCode() {
		return entityCode;
	}


	public void setEntityCode(String entityCode) {
		this.entityCode = entityCode;
	}


	public String getGroupName() {
		return groupName;
	}


	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}


	public Date getGroupFormationDate() {
		return groupFormationDate;
	}


	public void setGroupFormationDate(Date groupFormationDate) {
		this.groupFormationDate = groupFormationDate;
	}



	public String getBankAccountNo() {
		return bankAccountNo;
	}


	public void setBankAccountNo(String bankAccountNo) {
		this.bankAccountNo = bankAccountNo;
	}


	public String getOpDateOfAccount() {
		return opDateOfAccount;
	}


	public void setOpDateOfAccount(String opDateOfAccount) {
		this.opDateOfAccount = opDateOfAccount;
	}


	public String getMeetingFrequency() {
		return meetingFrequency;
	}


	public void setMeetingFrequency(String meetingFrequency) {
		this.meetingFrequency = meetingFrequency;
	}


	public String getUsualAmountOfSaving() {
		return usualAmountOfSaving;
	}


	public void setUsualAmountOfSaving(String usualAmountOfSaving) {
		this.usualAmountOfSaving = usualAmountOfSaving;
	}


	public String getCooptionDate() {
		return cooptionDate;
	}


	public void setCooptionDate(String cooptionDate) {
		this.cooptionDate = cooptionDate;
	}


	public String getShgActive() {
		return shgActive;
	}


	public void setShgActive(String shgActive) {
		this.shgActive = shgActive;
	}


	public String getCompStatus() {
		return compStatus;
	}


	public String getBankName() {
		return bankName;
	}


	public void setBankName(String bankName) {
		this.bankName = bankName;
	}


	public void setCompStatus(String compStatus) {
		this.compStatus = compStatus;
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


	public Long getPerMemberCapacity() {
		return perMemberCapacity;
	}


	public void setPerMemberCapacity(Long perMemberCapacity) {
		this.perMemberCapacity = perMemberCapacity;
	}


	public List<SrlmSHGMemberBean> getListSrlmSHGMember() {
		return listSrlmSHGMember;
	}


	public void setListSrlmSHGMember(List<SrlmSHGMemberBean> listSrlmSHGMember) {
		this.listSrlmSHGMember = listSrlmSHGMember;
	}

	public LocationBean getLocation() {
		return location;
	}


	public void setLocation(LocationBean location) {
		this.location = location;
	}


	public String getMobileNo() {
		return mobileNo;
	}


	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}


	public String getStrgroupFormationDate() {
		return strgroupFormationDate;
	}


	public void setStrgroupFormationDate(String strgroupFormationDate) {
		this.strgroupFormationDate = strgroupFormationDate;
	}

	public SRLMBankDetailsBean getSrlmBankDetailsBean() {
		return srlmBankDetailsBean;
	}


	public void setSrlmBankDetailsBean(SRLMBankDetailsBean srlmBankDetailsBean) {
		this.srlmBankDetailsBean = srlmBankDetailsBean;
	}

	public String getBankAccountNo1() {
		return bankAccountNo1;
	}


	public void setBankAccountNo1(String bankAccountNo1) {
		this.bankAccountNo1 = bankAccountNo1;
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


	public Long getApprovedBy() {
		return approvedBy;
	}


	public void setApprovedBy(Long approvedBy) {
		this.approvedBy = approvedBy;
	}


	public String getStrApproveDate() {
		return strApproveDate;
	}


	public void setStrApproveDate(String strApproveDate) {
		this.strApproveDate = strApproveDate;
	}


	public void setApproveDate(Date approveDate) {
		this.approveDate = approveDate;
	}


	public Date getApproveDate() {
		return approveDate;
	}


	public long getSize() {
		return size;
	}


	public void setSize(long size) {
		this.size = size;
	}

	public UserBean getApprovedByUser() {
		return approvedByUser;
	}


	public void setApprovedByUser(UserBean approvedByUser) {
		this.approvedByUser = approvedByUser;
	}


	public void setSize(Long size) {
		this.size = size;
	}


    public String getShgName() {
        return shgName;
    }


    public void setShgName(String shgName) {
        this.shgName = shgName;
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


	public String getBankCodeN() {
		return bankCodeN;
	}


	public void setBankCodeN(String bankCodeN) {
		this.bankCodeN = bankCodeN;
	}


	public String getBranchCodeN() {
		return branchCodeN;
	}


	public void setBranchCodeN(String branchCodeN) {
		this.branchCodeN = branchCodeN;
	}


	public Long getChangeBank() {
		return changeBank;
	}


	public void setChangeBank(Long changeBank) {
		this.changeBank = changeBank;
	}


	public String getShgAccountNoNew() {
		return shgAccountNoNew;
	}


	public void setShgAccountNoNew(String shgAccountNoNew) {
		this.shgAccountNoNew = shgAccountNoNew;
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


	public String getBranchName() {
		return branchName;
	}


	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}


	public String getIfscCode() {
		return ifscCode;
	}


	public Long getChangeDistrict() {
		return changeDistrict;
	}


	public void setChangeDistrict(Long changeDistrict) {
		this.changeDistrict = changeDistrict;
	}


	public Long getChangeBlock() {
		return changeBlock;
	}


	public void setChangeBlock(Long changeBlock) {
		this.changeBlock = changeBlock;
	}


	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}


	public String getShgLocation() {
		return shgLocation;
	}


	public void setShgLocation(String shgLocation) {
		this.shgLocation = shgLocation;
	}


	public String getIfscCodeN() {
		return ifscCodeN;
	}


	public void setIfscCodeN(String ifscCodeN) {
		this.ifscCodeN = ifscCodeN;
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


	public String getDistrictName() {
		return districtName;
	}


	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}


	public String getBlockName() {
		return blockName;
	}


	public void setBlockName(String blockName) {
		this.blockName = blockName;
	}

    


}
