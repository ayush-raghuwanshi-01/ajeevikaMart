package com.mapit.sup.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;

//import org.hibernate.annotations.Where;
import org.hibernate.annotations.SQLRestriction;

//@Where(clause = "shg_active='Y'")
@SQLRestriction("shg_active='Y'")
@Entity
@Table(name = "srlm_shg_master")
public class SrlmSHG extends Auditable implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name = "shg_group_code")
	private String shgGroupCode;

	@Column(name = "entity_code")
	private String entityCode;

	@Column(name = "group_name")
	private String groupName;

	@Column(name = "group_formation_date")
	private String groupFormationDate;

	@Column(name = "bank_code")

	private String bankCode;

	@Column(name = "bank_branch_code")
	private String bankBranchCode;

	@Column(name = "bank_account_no")
	private String bankAccountNo;

	@Column(name = "op_date_of_account")
	private String opDateOfAccount;

	@Column(name = "meeting_frequency")
	private String meetingFrequency;

	@Column(name = "usual_amount_of_saving")
	private String usualAmountOfSaving;

	@Column(name = "cooption_date")
	private String cooptionDate;

	@Column(name = "shg_active")
	private String shgActive;

	@Column(name = "comp_status")
	private String compStatus;

	@Column(name = "shg_name_ac_updated")
	private String shgNameAcUpdated;

	@Column(name = "is_interested_for_stiching")
	private Long isInterestedForStiching;

	@Column(name = "stiching_capacity")
	private Long stichingCapacity;

	@Column(name = "demographyid")
	private Long demographyid;

	@Column(name = "district_lgd_code")
	private Long districtLgdCode;

	@Column(name = "per_member_capacity")
	private Long perMemberCapacity;

	@Column(name = "mobile_no")
	private String mobileNo;

	@Column(name = "new_mobile_no")
	private String newMobileNo;

	@Column(name = "district_demography_id")
	private Long districtDemographyId;

	@Column(name = "block_demography_id")
	private Long blockDemographyId;

    @Column(name = "district_name")
    private String districtName;

    @Column(name = "block_lgd_code")
    private Long blockLgdCode;

    @Column(name = "block_name")
    private String blockName;

    @Column(name = "flag")
    private Integer flag;

    @Column(name = "bank_account_no_new")
    private String bankAccountNoNew;
	
	@Column(name = "is_approved")
	private String isApproved;

	@Column(name = "localbody_demography_id")
	private Long localbodyDemographyId;

	@Column(name = "approved_by")
	private Long approvedBy;

	@Column(name = "approved_date")
	@Temporal(TemporalType.TIMESTAMP)
	private Date approvedDate;

	@Column(name = "request_date")
	@Temporal(TemporalType.TIMESTAMP)
	private Date requestDate;

	@Column(name = "approve_remark")
	private String approveRemark;

	@Column(name = "shg_owner_name")
	private String shgOwnerName;

	@Column(name = "shg_owner_designation")
	private String shgOwnerDesignation;

	@Column(name = "state_demography_id")
	private Long stateDemographyId;

	@Transient
	private Long sessionId;

	@Column(name = "pay_vendor_id")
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

	public String getGroupFormationDate() {
		return groupFormationDate;
	}

	public void setGroupFormationDate(String groupFormationDate) {
		this.groupFormationDate = groupFormationDate;
	}
	
	public String getDistrictName() {
		return districtName;
	}

	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}

	public Long getBlockLgdCode() {
		return blockLgdCode;
	}

	public void setBlockLgdCode(Long blockLgdCode) {
		this.blockLgdCode = blockLgdCode;
	}

	public String getBlockName() {
		return blockName;
	}

	public void setBlockName(String blockName) {
		this.blockName = blockName;
	}

	public Integer getFlag() {
		return flag;
	}

	public void setFlag(Integer flag) {
		this.flag = flag;
	}

	public String getBankAccountNoNew() {
		return bankAccountNoNew;
	}

	public void setBankAccountNoNew(String bankAccountNoNew) {
		this.bankAccountNoNew = bankAccountNoNew;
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

	public Long getDemographyid() {
		return demographyid;
	}

	public void setDemographyid(Long demographyid) {
		this.demographyid = demographyid;
	}

	public Long getPerMemberCapacity() {
		return perMemberCapacity;
	}

	public void setPerMemberCapacity(Long perMemberCapacity) {
		this.perMemberCapacity = perMemberCapacity;
	}

	public String getNewMobileNo() {
		return newMobileNo;
	}

	public void setNewMobileNo(String newMobileNo) {
		this.newMobileNo = newMobileNo;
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
	
	public Long getDistrictLgdCode() {
		return districtLgdCode;
	}

	public void setDistrictLgdCode(Long districtLgdCode) {
		this.districtLgdCode = districtLgdCode;
	}

	public void setLocalbodyDemographyId(Long localbodyDemographyId) {
		this.localbodyDemographyId = localbodyDemographyId;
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

	public Date getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(Date requestDate) {
		this.requestDate = requestDate;
	}

	public String getApproveRemark() {
		return approveRemark;
	}

	public void setApproveRemark(String approveRemark) {
		this.approveRemark = approveRemark;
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

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public Long getStateDemographyId() {
		return stateDemographyId;
	}

	public void setStateDemographyId(Long stateDemographyId) {
		this.stateDemographyId = stateDemographyId;
	}

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}

	public String getPayVendorId() {
		return payVendorId;
	}

	public void setPayVendorId(String payVendorId) {
		this.payVendorId = payVendorId;
	}

	@Override
	public String toString() {
		return "SrlmSHG [id=" + id + ", shgGroupCode=" + shgGroupCode + ", entityCode=" + entityCode + ", groupName="
				+ groupName + ", groupFormationDate=" + groupFormationDate + ", bankCode=" + bankCode
				+ ", bankBranchCode=" + bankBranchCode + ", bankAccountNo=" + bankAccountNo + ", opDateOfAccount="
				+ opDateOfAccount + ", meetingFrequency=" + meetingFrequency + ", usualAmountOfSaving="
				+ usualAmountOfSaving + ", cooptionDate=" + cooptionDate + ", shgActive=" + shgActive + ", compStatus="
				+ compStatus + ", shgNameAcUpdated=" + shgNameAcUpdated + ", isInterestedForStiching="
				+ isInterestedForStiching + ", stichingCapacity=" + stichingCapacity + ", demographyid=" + demographyid
				+ ", perMemberCapacity=" + perMemberCapacity + ", mobileNo=" + mobileNo + ", newMobileNo=" + newMobileNo
				+ ", districtDemographyId=" + districtDemographyId + ", blockDemographyId=" + blockDemographyId
				+ ", isApproved=" + isApproved + ", localbodyDemographyId=" + localbodyDemographyId + ", approvedBy="
				+ approvedBy + ", approvedDate=" + approvedDate + ", requestDate=" + requestDate + ", approveRemark="
				+ approveRemark + ", shgOwnerName=" + shgOwnerName + ", shgOwnerDesignation=" + shgOwnerDesignation
				+ ", stateDemographyId=" + stateDemographyId + ", sessionId=" + sessionId + ", payVendorId="
				+ payVendorId + "]";
	}

}
