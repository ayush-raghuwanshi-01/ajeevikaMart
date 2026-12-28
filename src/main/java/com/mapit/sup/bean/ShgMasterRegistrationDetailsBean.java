package com.mapit.sup.bean;

import java.io.Serializable;
import java.sql.Timestamp;

public class ShgMasterRegistrationDetailsBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	// ===================== SHG_MASTER (selected) =====================
    private String shgGroupCode;
    private String groupName;
    private String groupFormationDate;
    private String bankCode;
    private String bankBranchCode;
    private String bankAccountNo;
    private String opDateOfAccount;
    private String shgActive;
    private Long demographyid;
    private Long districtDemographyId;
    private Long blockDemographyId;
    private Long localbodyDemographyId;
    private String shgOwnerName;
    private String shgOwnerDesignation;
    private String isApproved;
    private Long index;
    
 // block/District approval officer details
 	private String blockOfficerName;
 	private String blockOfficerDesignation;
 	private String blockOfficerContactNumber;
 	private String districtOfficerName;
 	private String districtOfficerDesignation;
 	private String districtOfficerContactNumber;
   
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	// ===================== SHG_REGISTRATION_DETAILS =====================
    private Integer registrationId;
    private String regShgGroupCode;
    private String shgGroupNameRegistration;
    private String regMobileNo;
    private String altMobileNo;
    private String mobileHolderName;
    private String mobileHolderDesignation;
    private Boolean isWorkWithSrlmonwheels;
    private Integer bankId;
    private String bankName;
	private Integer stateId;
    private Integer districtId;
    private String districtName;
    private Integer blockId;
    private String blockName;
	private String registrationDate;
    private Integer isApprovedByBlock;
    private Integer isApprovedByDistrict;
    private Integer isApprovedByState;
    private Timestamp approvedByBlockDate;
    private Timestamp approvedByDistrictDate;
    private Timestamp approvedByStateDate;
    private String approvedByBlockUserId;
    private String approvedByDistrictUserId;
    private String approvedByStateUserId;
    private String createdDate;
    private String createdBy;
    private Timestamp modifiedDate;
    private String modifiedBy;
    private Integer fyId;
    private String flag1;
    private String flag2;
    private String flag3;
    private String remarkByState;
    private String remarkByDistrict;
    private String remarkByBlock;
    //private ShgMasterRegistrationDetailsBean registrationDetails;

    
	// ===================== DEMOGRAPHY =====================
    private Long demographyId;
    private Long demographyTypeId;
    private Long parentDemographyId;
    private String demographyNameEng;
    private String demographyNameHi;
    private String lgdCode;
    private String latitude;
    private String longitude;
	public String getShgGroupCode() {
		return shgGroupCode;
	}
	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	public String getGroupFormationDate() {
		return groupFormationDate;
	}
	public void setGroupFormationDate(String groupFormationDate) {
		this.groupFormationDate = groupFormationDate;
	}
	public String getBankCode() {
		return bankCode;
	}
	public void setBankCode(String bankCode) {
		this.bankCode = bankCode;
	}
	public String getBankBranchCode() {
		return bankBranchCode;
	}
	public void setBankBranchCode(String bankBranchCode) {
		this.bankBranchCode = bankBranchCode;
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
	public String getShgActive() {
		return shgActive;
	}
	public void setShgActive(String shgActive) {
		this.shgActive = shgActive;
	}
	public Long getDemographyid() {
		return demographyid;
	}
	public void setDemographyid(Long demographyid) {
		this.demographyid = demographyid;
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
	public Integer getRegistrationId() {
		return registrationId;
	}
	public void setRegistrationId(Integer registrationId) {
		this.registrationId = registrationId;
	}
	public String getRegShgGroupCode() {
		return regShgGroupCode;
	}
	public void setRegShgGroupCode(String regShgGroupCode) {
		this.regShgGroupCode = regShgGroupCode;
	}
	public String getShgGroupNameRegistration() {
		return shgGroupNameRegistration;
	}
	public void setShgGroupNameRegistration(String shgGroupNameRegistration) {
		this.shgGroupNameRegistration = shgGroupNameRegistration;
	}
	public String getRegMobileNo() {
		return regMobileNo;
	}
	public void setRegMobileNo(String regMobileNo) {
		this.regMobileNo = regMobileNo;
	}
	public String getAltMobileNo() {
		return altMobileNo;
	}
	public void setAltMobileNo(String altMobileNo) {
		this.altMobileNo = altMobileNo;
	}
	public String getMobileHolderName() {
		return mobileHolderName;
	}
	public void setMobileHolderName(String mobileHolderName) {
		this.mobileHolderName = mobileHolderName;
	}
	public String getMobileHolderDesignation() {
		return mobileHolderDesignation;
	}
	public void setMobileHolderDesignation(String mobileHolderDesignation) {
		this.mobileHolderDesignation = mobileHolderDesignation;
	}
	public Boolean getIsWorkWithSrlmonwheels() {
		return isWorkWithSrlmonwheels;
	}
	public void setIsWorkWithSrlmonwheels(Boolean isWorkWithSrlmonwheels) {
		this.isWorkWithSrlmonwheels = isWorkWithSrlmonwheels;
	}
	public Integer getBankId() {
		return bankId;
	}
	public void setBankId(Integer bankId) {
		this.bankId = bankId;
	}
	public Integer getStateId() {
		return stateId;
	}
	public void setStateId(Integer stateId) {
		this.stateId = stateId;
	}
	public Integer getDistrictId() {
		return districtId;
	}
	public void setDistrictId(Integer districtId) {
		this.districtId = districtId;
	}
	public Integer getBlockId() {
		return blockId;
	}
	public void setBlockId(Integer blockId) {
		this.blockId = blockId;
	}
	public String getRegistrationDate() {
		return registrationDate;
	}
	public void setRegistrationDate(String registrationDate) {
		this.registrationDate = registrationDate;
	}
	public Integer getIsApprovedByBlock() {
		return isApprovedByBlock;
	}
	public void setIsApprovedByBlock(Integer isApprovedByBlock) {
		this.isApprovedByBlock = isApprovedByBlock;
	}
	public Integer getIsApprovedByDistrict() {
		return isApprovedByDistrict;
	}
	public void setIsApprovedByDistrict(Integer isApprovedByDistrict) {
		this.isApprovedByDistrict = isApprovedByDistrict;
	}
	public Integer getIsApprovedByState() {
		return isApprovedByState;
	}
	public void setIsApprovedByState(Integer isApprovedByState) {
		this.isApprovedByState = isApprovedByState;
	}
	public Timestamp getApprovedByBlockDate() {
		return approvedByBlockDate;
	}
	public void setApprovedByBlockDate(Timestamp approvedByBlockDate) {
		this.approvedByBlockDate = approvedByBlockDate;
	}
	public Timestamp getApprovedByDistrictDate() {
		return approvedByDistrictDate;
	}
	public void setApprovedByDistrictDate(Timestamp approvedByDistrictDate) {
		this.approvedByDistrictDate = approvedByDistrictDate;
	}
	public Timestamp getApprovedByStateDate() {
		return approvedByStateDate;
	}
	public void setApprovedByStateDate(Timestamp approvedByStateDate) {
		this.approvedByStateDate = approvedByStateDate;
	}
	public String getApprovedByBlockUserId() {
		return approvedByBlockUserId;
	}
	public void setApprovedByBlockUserId(String approvedByBlockUserId) {
		this.approvedByBlockUserId = approvedByBlockUserId;
	}
	public String getApprovedByDistrictUserId() {
		return approvedByDistrictUserId;
	}
	public void setApprovedByDistrictUserId(String approvedByDistrictUserId) {
		this.approvedByDistrictUserId = approvedByDistrictUserId;
	}
	public String getApprovedByStateUserId() {
		return approvedByStateUserId;
	}
	public void setApprovedByStateUserId(String approvedByStateUserId) {
		this.approvedByStateUserId = approvedByStateUserId;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public Timestamp getModifiedDate() {
		return modifiedDate;
	}
	public void setModifiedDate(Timestamp modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public Integer getFyId() {
		return fyId;
	}
	public void setFyId(Integer fyId) {
		this.fyId = fyId;
	}
	public String getFlag1() {
		return flag1;
	}
	public void setFlag1(String flag1) {
		this.flag1 = flag1;
	}
	public String getFlag2() {
		return flag2;
	}
	public void setFlag2(String flag2) {
		this.flag2 = flag2;
	}
	public String getFlag3() {
		return flag3;
	}
	public void setFlag3(String flag3) {
		this.flag3 = flag3;
	}
	public String getRemarkByState() {
		return remarkByState;
	}
	public void setRemarkByState(String remarkByState) {
		this.remarkByState = remarkByState;
	}
	public String getRemarkByDistrict() {
		return remarkByDistrict;
	}
	public void setRemarkByDistrict(String remarkByDistrict) {
		this.remarkByDistrict = remarkByDistrict;
	}
	public String getRemarkByBlock() {
		return remarkByBlock;
	}
	public void setRemarkByBlock(String remarkByBlock) {
		this.remarkByBlock = remarkByBlock;
	}
	public Long getDemographyId() {
		return demographyId;
	}
	public void setDemographyId(Long demographyId) {
		this.demographyId = demographyId;
	}
	public Long getDemographyTypeId() {
		return demographyTypeId;
	}
	public void setDemographyTypeId(Long demographyTypeId) {
		this.demographyTypeId = demographyTypeId;
	}
	public Long getParentDemographyId() {
		return parentDemographyId;
	}
	public void setParentDemographyId(Long parentDemographyId) {
		this.parentDemographyId = parentDemographyId;
	}
	public String getDemographyNameEng() {
		return demographyNameEng;
	}
	public void setDemographyNameEng(String demographyNameEng) {
		this.demographyNameEng = demographyNameEng;
	}
	public String getDemographyNameHi() {
		return demographyNameHi;
	}
	public void setDemographyNameHi(String demographyNameHi) {
		this.demographyNameHi = demographyNameHi;
	}
	public String getLgdCode() {
		return lgdCode;
	}
	public void setLgdCode(String lgdCode) {
		this.lgdCode = lgdCode;
	}
	public String getLatitude() {
		return latitude;
	}
	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}
	public String getLongitude() {
		return longitude;
	}
	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}
	
	public String getIsApproved() {
		return isApproved;
	}
	public void setIsApproved(String isApproved) {
		this.isApproved = isApproved;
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
	 public String getBankName() {
			return bankName;
	}
	public void setBankName(String bankName) {
			this.bankName = bankName;
	}

//	public ShgMasterRegistrationDetailsBean getRegistrationDetails() {
//		return registrationDetails;
//	}
//	public void setRegistrationDetails(ShgMasterRegistrationDetailsBean registrationDetails) {
//		this.registrationDetails = registrationDetails;
//	}
//	=============================================================================================
	


	public String getBlockOfficerName() {
		return blockOfficerName;
	}

	public void setBlockOfficerName(String blockOfficerName) {
		this.blockOfficerName = blockOfficerName;
	}

	public String getBlockOfficerDesignation() {
		return blockOfficerDesignation;
	}

	public void setBlockOfficerDesignation(String blockOfficerDesignation) {
		this.blockOfficerDesignation = blockOfficerDesignation;
	}

	public String getBlockOfficerContactNumber() {
		return blockOfficerContactNumber;
	}

	public void setBlockOfficerContactNumber(String blockOfficerContactNumber) {
		this.blockOfficerContactNumber = blockOfficerContactNumber;
	}

	public String getDistrictOfficerName() {
		return districtOfficerName;
	}

	public void setDistrictOfficerName(String districtOfficerName) {
		this.districtOfficerName = districtOfficerName;
	}

	public String getDistrictOfficerDesignation() {
		return districtOfficerDesignation;
	}

	public void setDistrictOfficerDesignation(String districtOfficerDesignation) {
		this.districtOfficerDesignation = districtOfficerDesignation;
	}

	public String getDistrictOfficerContactNumber() {
		return districtOfficerContactNumber;
	}

	public void setDistrictOfficerContactNumber(String districtOfficerContactNumber) {
		this.districtOfficerContactNumber = districtOfficerContactNumber;
	}
}
