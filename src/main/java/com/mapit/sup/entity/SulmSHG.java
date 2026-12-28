/*
 * package com.mapit.sup.entity;
 * 
 * import java.io.Serializable; import java.util.Date;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table; import
 * javax.persistence.Temporal; import jakarta.persistence.TemporalType; import
 * javax.persistence.Transient;
 * 
 * import org.hibernate.annotations.Where;
 * 
 * 
 * 
 * 
 * @Where(clause = "is_deleted=0")
 * 
 * @Entity
 * 
 * @Table(name="sulm_shg_master") public class SulmSHG extends Auditable
 * implements Serializable {
 * 
 * private static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy=GenerationType.AUTO)
 * 
 * @Column(name="id") private Long id;
 * 
 * @Column(name="shg_group_code") private String shgGroupCode;
 * 
 * @Column(name="shg_name") private String shgName;
 * 
 * @Column(name="shg_dof") private Date shgDof;
 * 
 * @Column(name="shg_address") private String shgAddress;
 * 
 * @Column(name="shg_account_no") private String shgAccountNo;
 * 
 * @Column(name="shg_contact_no") private String shgContactNo;
 * 
 * @Column(name="shg_type") private String shgType;
 * 
 * @Column(name="branch_code") private Long branchCode;
 * 
 * @Column(name="bank_code") private Long bankCode;
 * 
 * @Column(name="account_opn_date") private Date accountOpnDate;
 * 
 * @Column(name="formed_under") private String formedUnder;
 * 
 * @Column(name="created_by") private String createdBy;
 * 
 * @Column(name="doe") private Date doe;
 * 
 * @Column(name="ulb_code") private Long ulbCode;
 * 
 * @Column(name="state_code") private Long stateCode;
 * 
 * @Column(name="district_code") private Long districtCode;
 * 
 * @Column(name="shg_rf_received") private String shgRfReceived;
 * 
 * @Column(name="is_deleted") private Long isDeleted;
 * 
 * @Column(name="shg_activity_code") private Long shgActivityCode;
 * 
 * @Column(name="shg_rf_eligible") private String shgRfEligible;
 * 
 * @Column(name="shg_name_ac_updated") private String shgNameAcUpdated;
 * 
 * @Column(name="is_interested_for_stiching") private Long
 * isInterestedForStiching;
 * 
 * @Column(name="stiching_capacity") private Long stichingCapacity;
 * 
 * @Column(name="demographyid") private Long demographyid;
 * 
 * @Column(name="per_member_capacity") private Long perMemberCapacity;
 * 
 * @Column(name="state_demography_id") private Long stateDemographyId;
 * 
 * @Column(name="district_demography_id") private Long districtDemographyId;
 * 
 * @Column(name="localbody_demography_id") private Long localbodyDemographyId;
 * 
 * @Column(name="block_demography_id") private Long blockDemographyId;
 * 
 * @Column(name="new_shg_contact_no") private String newShgContactNo;
 * 
 * @Column(name="is_approved") private String isApproved;
 * 
 * @Column(name="approved_by") private Long approvedBy;
 * 
 * @Column(name="approved_date")
 * 
 * @Temporal(TemporalType.TIMESTAMP) private Date approvedDate;
 * 
 * @Column(name="request_date")
 * 
 * @Temporal(TemporalType.TIMESTAMP) private Date requestDate;
 * 
 * 
 * @Column(name="approve_remark") private String approveRemark;
 * 
 * @Column(name="shg_owner_name") private String shgOwnerName;
 * 
 * @Column(name="shg_owner_designation") private String shgOwnerDesignation;
 * 
 * @Transient private Long sessionId;
 * 
 * @Column(name="pay_vendor_id") private String payVendorId;
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public String getShgGroupCode() { return shgGroupCode; }
 * 
 * public void setShgGroupCode(String shgGroupCode) { this.shgGroupCode =
 * shgGroupCode; }
 * 
 * public String getShgName() { return shgName; }
 * 
 * public void setShgName(String shgName) { this.shgName = shgName; }
 * 
 * public Date getShgDof() { return shgDof; }
 * 
 * public void setShgDof(Date shgDof) { this.shgDof = shgDof; }
 * 
 * public String getShgAddress() { return shgAddress; }
 * 
 * public void setShgAddress(String shgAddress) { this.shgAddress = shgAddress;
 * }
 * 
 * public String getShgAccountNo() { return shgAccountNo; }
 * 
 * public void setShgAccountNo(String shgAccountNo) { this.shgAccountNo =
 * shgAccountNo; }
 * 
 * public String getShgContactNo() { return shgContactNo; }
 * 
 * public void setShgContactNo(String shgContactNo) { this.shgContactNo =
 * shgContactNo; }
 * 
 * public String getShgType() { return shgType; }
 * 
 * public void setShgType(String shgType) { this.shgType = shgType; }
 * 
 * public Long getBranchCode() { return branchCode; }
 * 
 * public void setBranchCode(Long branchCode) { this.branchCode = branchCode; }
 * 
 * public Long getBankCode() { return bankCode; }
 * 
 * public void setBankCode(Long bankCode) { this.bankCode = bankCode; }
 * 
 * public Date getAccountOpnDate() { return accountOpnDate; }
 * 
 * public void setAccountOpnDate(Date accountOpnDate) { this.accountOpnDate =
 * accountOpnDate; }
 * 
 * public String getFormedUnder() { return formedUnder; }
 * 
 * public void setFormedUnder(String formedUnder) { this.formedUnder =
 * formedUnder; }
 * 
 * 
 * 
 * public Date getDoe() { return doe; }
 * 
 * public void setDoe(Date doe) { this.doe = doe; }
 * 
 * public Long getUlbCode() { return ulbCode; }
 * 
 * public void setUlbCode(Long ulbCode) { this.ulbCode = ulbCode; }
 * 
 * 
 * public String getShgRfReceived() { return shgRfReceived; }
 * 
 * public void setShgRfReceived(String shgRfReceived) { this.shgRfReceived =
 * shgRfReceived; }
 * 
 * public Long getIsDeleted() { return isDeleted; }
 * 
 * public void setIsDeleted(Long isDeleted) { this.isDeleted = isDeleted; }
 * 
 * public Long getShgActivityCode() { return shgActivityCode; }
 * 
 * public void setShgActivityCode(Long shgActivityCode) { this.shgActivityCode =
 * shgActivityCode; }
 * 
 * public String getShgRfEligible() { return shgRfEligible; }
 * 
 * public void setShgRfEligible(String shgRfEligible) { this.shgRfEligible =
 * shgRfEligible; }
 * 
 * public String getShgNameAcUpdated() { return shgNameAcUpdated; }
 * 
 * public void setShgNameAcUpdated(String shgNameAcUpdated) {
 * this.shgNameAcUpdated = shgNameAcUpdated; }
 * 
 * public Long getIsInterestedForStiching() { return isInterestedForStiching; }
 * 
 * public void setIsInterestedForStiching(Long isInterestedForStiching) {
 * this.isInterestedForStiching = isInterestedForStiching; }
 * 
 * public Long getStichingCapacity() { return stichingCapacity; }
 * 
 * public void setStichingCapacity(Long stichingCapacity) {
 * this.stichingCapacity = stichingCapacity; }
 * 
 * public Long getDemographyid() { return demographyid; }
 * 
 * public void setDemographyid(Long demographyid) { this.demographyid =
 * demographyid; }
 * 
 * public String getCreatedBy() { return createdBy; }
 * 
 * public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
 * 
 * public Long getStateCode() { return stateCode; }
 * 
 * public void setStateCode(Long stateCode) { this.stateCode = stateCode; }
 * 
 * public Long getDistrictCode() { return districtCode; }
 * 
 * public void setDistrictCode(Long districtCode) { this.districtCode =
 * districtCode; }
 * 
 * public Long getPerMemberCapacity() { return perMemberCapacity; }
 * 
 * public void setPerMemberCapacity(Long perMemberCapacity) {
 * this.perMemberCapacity = perMemberCapacity; } public Long
 * getDistrictDemographyId() { return districtDemographyId; }
 * 
 * public void setDistrictDemographyId(Long districtDemographyId) {
 * this.districtDemographyId = districtDemographyId; }
 * 
 * public Long getLocalbodyDemographyId() { return localbodyDemographyId; }
 * 
 * public void setLocalbodyDemographyId(Long localbodyDemographyId) {
 * this.localbodyDemographyId = localbodyDemographyId; }
 * 
 * public Long getBlockDemographyId() { return blockDemographyId; }
 * 
 * public void setBlockDemographyId(Long blockDemographyId) {
 * this.blockDemographyId = blockDemographyId; } public String
 * getNewShgContactNo() { return newShgContactNo; }
 * 
 * public void setNewShgContactNo(String newShgContactNo) { this.newShgContactNo
 * = newShgContactNo; }
 * 
 * public String getIsApproved() { return isApproved; }
 * 
 * public void setIsApproved(String isApproved) { this.isApproved = isApproved;
 * }
 * 
 * public Long getApprovedBy() { return approvedBy; }
 * 
 * public void setApprovedBy(Long approvedBy) { this.approvedBy = approvedBy; }
 * 
 * public Date getApprovedDate() { return approvedDate; }
 * 
 * public void setApprovedDate(Date approvedDate) { this.approvedDate =
 * approvedDate; }
 * 
 * public Long getStateDemographyId() { return stateDemographyId; }
 * 
 * public void setStateDemographyId(Long stateDemographyId) {
 * this.stateDemographyId = stateDemographyId; }
 * 
 * public Date getRequestDate() { return requestDate; }
 * 
 * public void setRequestDate(Date requestDate) { this.requestDate =
 * requestDate; }
 * 
 * public String getApproveRemark() { return approveRemark; }
 * 
 * public void setApproveRemark(String approveRemark) { this.approveRemark =
 * approveRemark; }
 * 
 * public String getShgOwnerName() { return shgOwnerName; }
 * 
 * public void setShgOwnerName(String shgOwnerName) { this.shgOwnerName =
 * shgOwnerName; }
 * 
 * public String getShgOwnerDesignation() { return shgOwnerDesignation; }
 * 
 * public void setShgOwnerDesignation(String shgOwnerDesignation) {
 * this.shgOwnerDesignation = shgOwnerDesignation; }
 * 
 * public Long getSessionId() { return sessionId; }
 * 
 * public void setSessionId(Long sessionId) { this.sessionId = sessionId; }
 * 
 * public String getPayVendorId() { return payVendorId; }
 * 
 * public void setPayVendorId(String payVendorId) { this.payVendorId =
 * payVendorId; }
 * 
 * @Override public String toString() { return "SulmSHG [id=" + id +
 * ", shgGroupCode=" + shgGroupCode + ", shgName=" + shgName + ", shgDof=" +
 * shgDof + ", shgAddress=" + shgAddress + ", shgAccountNo=" + shgAccountNo +
 * ", shgContactNo=" + shgContactNo + ", shgType=" + shgType + ", branchCode=" +
 * branchCode + ", bankCode=" + bankCode + ", accountOpnDate=" + accountOpnDate
 * + ", formedUnder=" + formedUnder + ", createdBy=" + createdBy + ", doe=" +
 * doe + ", ulbCode=" + ulbCode + ", stateCode=" + stateCode + ", districtCode="
 * + districtCode + ", shgRfReceived=" + shgRfReceived + ", isDeleted=" +
 * isDeleted + ", shgActivityCode=" + shgActivityCode + ", shgRfEligible=" +
 * shgRfEligible + ", shgNameAcUpdated=" + shgNameAcUpdated +
 * ", isInterestedForStiching=" + isInterestedForStiching +
 * ", stichingCapacity=" + stichingCapacity + ", demographyid=" + demographyid +
 * ", perMemberCapacity=" + perMemberCapacity + ", stateDemographyId=" +
 * stateDemographyId + ", districtDemographyId=" + districtDemographyId +
 * ", localbodyDemographyId=" + localbodyDemographyId + ", blockDemographyId=" +
 * blockDemographyId + ", newShgContactNo=" + newShgContactNo + ", isApproved="
 * + isApproved + ", approvedBy=" + approvedBy + ", approvedDate=" +
 * approvedDate + ", requestDate=" + requestDate + ", approveRemark=" +
 * approveRemark + ", shgOwnerName=" + shgOwnerName + ", shgOwnerDesignation=" +
 * shgOwnerDesignation + ", sessionId=" + sessionId + ", payVendorId=" +
 * payVendorId + "]"; }
 * 
 * 
 * }
 */