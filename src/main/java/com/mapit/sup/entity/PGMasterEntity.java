package com.mapit.sup.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



//@Where(clause = "pg_active='Y'")
@Entity
@Table(name="pg_master")
public class PGMasterEntity extends Auditable implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "id")
	private Long id;
	
	@Column(name="pg_group_code")
	private String pgGroupCode;
	
	@Column(name="pg_name")
	private String pgName;
	
	@Column(name="pg_address")
	private String pgAddress;
	
	@Column(name="pg_contact_no")
	private String pgContactNo;
	
	@Column(name="state_demography_id")
	private Long stateDemographyId;
	
	@Column(name="district_demography_id")
	private Long districtDemographyId;
	
	@Column(name="block_demography_id")
	private Long blockDemographyId;
	
	@Column(name="village_demography_id")
	private Long villageDemographyId;
	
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
	
	@Column(name="pg_active")
	private String pgActive;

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

	public String getPgActive() {
		return pgActive;
	}

	public void setPgActive(String pgActive) {
		this.pgActive = pgActive;
	}

	public Long getVillageDemographyId() {
		return villageDemographyId;
	}

	public void setVillageDemographyId(Long villageDemographyId) {
		this.villageDemographyId = villageDemographyId;
	}
	
	
	

}
