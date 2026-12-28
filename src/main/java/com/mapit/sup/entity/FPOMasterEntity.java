package com.mapit.sup.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



//@Where(clause = "fpo_active='Y'")
@Entity
@Table(name="fpo_master")
public class FPOMasterEntity extends Auditable implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "id")
	private Long id;
	
	@Column(name="fpo_group_code")
	private String fpoGroupCode;
	
	@Column(name="fpo_name")
	private String fpo;
	
	@Column(name="fpo_address")
	private String fpoAddress;
	
	@Column(name="fpo_contact_no")
	private String fpoContactNo;
	
	@Column(name="state_demography_id")
	private Long stateDemographyId;
	
	@Column(name="district_demography_id")
	private Long districtDemographyId;
	
	@Column(name="block_demography_id")
	private Long blockDemographyId;
	
	@Column(name="demographyid")
	private Long demographyid;
	
	@Column(name="onboarding_date")
	private Date onboardingDate;
	
	@Column(name="request_date")
	private Date requestDate;
	
	@Column(name="is_approved")
	private String isApproved;
	
	@Column(name="approved_by")
	private Long approvedBy;
	
	@Column(name="approved_date")
	private Date approvedDate;
	
	@Column(name="fpo_active")
	private String fpoActive;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFpoGroupCode() {
		return fpoGroupCode;
	}

	public void setFpoGroupCode(String fpoGroupCode) {
		this.fpoGroupCode = fpoGroupCode;
	}

	public String getFpo() {
		return fpo;
	}

	public void setFpo(String fpo) {
		this.fpo = fpo;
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

	public Long getDemographyid() {
		return demographyid;
	}

	public void setDemographyid(Long demographyid) {
		this.demographyid = demographyid;
	}

	public Date getOnboardingDate() {
		return onboardingDate;
	}

	public void setOnboardingDate(Date onboardingDate) {
		this.onboardingDate = onboardingDate;
	}

	public Date getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(Date requestDate) {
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

	public String getFpoActive() {
		return fpoActive;
	}

	public void setFpoActive(String fpoActive) {
		this.fpoActive = fpoActive;
	}

}
