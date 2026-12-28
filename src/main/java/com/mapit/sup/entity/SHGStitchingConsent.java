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


@Entity
@Table(name="shg_stitching_consent")
public class SHGStitchingConsent extends Auditable implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="id")
	private Long id;
	
	@Column(name="shg_group_code")
	private String shgGroupCode;
	
	@Column(name="mobile_no")
	private String mobileNo;

	@Column(name="new_mobile_no")
	private String newMobileNo;
	
	@Column(name="is_approved")
	private String isApproved;
	
	@Column(name="approved_by")
	private Long approvedBy;
	
	@Column(name="session_id")
	private Long sessionId;
	
	@Column(name="is_interested_for_stiching")
	private Long isInterestedForStiching;
	
	@Column(name="stiching_capacity")
	private Long stichingCapacity;
	
	/*
	 * @Column(name="per_member_capacity") private Long perMemberCapacity;
	 */
	
	@Column(name="approved_date")
	@Temporal(TemporalType.TIMESTAMP)
	private Date approvedDate;
	
	@Column(name="request_date")
	@Temporal(TemporalType.TIMESTAMP)
	private Date requestDate;
	
	@Column(name="approve_remark")
	private String approveRemark;
	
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
	
	public String getNewMobileNo() {
		return newMobileNo;
	}

	public void setNewMobileNo(String newMobileNo) {
		this.newMobileNo = newMobileNo;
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

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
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

	 

}
