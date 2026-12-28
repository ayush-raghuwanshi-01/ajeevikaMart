/*
 * package com.mapit.sup.entity;
 * 
 * import java.io.Serializable; import java.util.Date;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table; import
 * javax.persistence.Transient;
 * 
 * 
 * 
 * @Entity
 * 
 * @Table(name="wcd_shg_master") public class WcdSHG extends Auditable
 * implements Serializable{
 * 
 * private static final long serialVersionUID = 1L;
 * 
 * 
 * @Id
 * 
 * @GeneratedValue(strategy=GenerationType.AUTO)
 * 
 * @Column(name = "id") private Long id;
 * 
 * @Column(name="shg_group_code") private String shgGroupCode;
 * 
 * @Column(name="shg_name") private String shgName;
 * 
 * @Column(name="shg_auth_person_name") private String shgAuthPersonName;
 * 
 * @Column(name="shg_auth_person_mobile") private String shgAuthPersonMobile;
 * 
 * @Column(name="shg_address") private String shgAddress;
 * 
 * @Column(name="shg_contact_no") private String shgContactNo;
 * 
 * @Column(name="new_shg_contact_no") private String newShgContactNo;
 * 
 * @Column(name="bank_name") private String bankName;
 * 
 * @Column(name="branch_name") private String branchName;
 * 
 * @Column(name="ifsc_code") private String ifscCode;
 * 
 * @Column(name="account_no") private String accountNo;
 * 
 * @Column(name="branch_address") private String branchAddress;
 * 
 * @Column(name="shg_type") private String shgType;
 * 
 * @Column(name="is_deleted") private String isDeleted;
 * 
 * @Column(name="state_demography_id") private Long stateDemographyId;
 * 
 * @Column(name="localbody_demography_id") private Long localbodyDemographyId;
 * 
 * @Column(name="district_demography_id") private Long districtDemographyId;
 * 
 * @Column(name="block_demography_id") private Long blockDemographyId;
 * 
 * @Column(name="panchayat_demography_id") private Long panchayatDemographyId;
 * 
 * @Column(name="village_demography_id") private Long villageDemographyId;
 * 
 * @Column(name="demographyid") private Long demographyid;
 * 
 * @Column(name="is_interested_for_stiching") private Long
 * isInterestedForStiching;
 * 
 * @Column(name="stiching_capacity") private Long stichingCapacity;
 * 
 * @Column(name="per_member_capacity") private Long perMemberCapacity;
 * 
 * @Column(name="onboarding_date") private Date onboardingDate;
 * 
 * @Column(name="request_date") private Date requestDate;
 * 
 * @Column(name="is_approved") private String isApproved;
 * 
 * @Column(name="approved_by") private Long approvedBy;
 * 
 * @Column(name="approved_date") private Date approvedDate;
 * 
 * @Column(name="approve_remark") private String approveRemark;
 * 
 * @Column(name="shg_owner_name") private String shgOwnerName;
 * 
 * @Column(name="shg_owner_designation") private String shgOwnerDesignation;
 * 
 * 
 * @Column(name="union_name") private String unionName;
 * 
 * @Column(name="sangh_mitra_name") private String sanghMitraName;
 * 
 * @Column(name="sangh_mitra_mobile_number") private String sanghMitraContactNo
 * ;
 * 
 * @Column(name="union_designation") private String unionDesignation;
 * 
 * @Column(name="union_auth_person") private String unionAuthPerson;
 * 
 * @Column(name="union_auth_mobile") private String unionAuthMobile;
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
 * public String getShgAuthPersonName() { return shgAuthPersonName; }
 * 
 * public void setShgAuthPersonName(String shgAuthPersonName) {
 * this.shgAuthPersonName = shgAuthPersonName; }
 * 
 * public String getShgAuthPersonMobile() { return shgAuthPersonMobile; }
 * 
 * public void setShgAuthPersonMobile(String shgAuthPersonMobile) {
 * this.shgAuthPersonMobile = shgAuthPersonMobile; }
 * 
 * public String getShgAddress() { return shgAddress; }
 * 
 * public void setShgAddress(String shgAddress) { this.shgAddress = shgAddress;
 * }
 * 
 * public String getShgContactNo() { return shgContactNo; }
 * 
 * public void setShgContactNo(String shgContactNo) { this.shgContactNo =
 * shgContactNo; }
 * 
 * public String getNewShgContactNo() { return newShgContactNo; }
 * 
 * public void setNewShgContactNo(String newShgContactNo) { this.newShgContactNo
 * = newShgContactNo; }
 * 
 * public String getBankName() { return bankName; }
 * 
 * public void setBankName(String bankName) { this.bankName = bankName; }
 * 
 * public String getBranchName() { return branchName; }
 * 
 * public void setBranchName(String branchName) { this.branchName = branchName;
 * }
 * 
 * public String getIfscCode() { return ifscCode; }
 * 
 * public void setIfscCode(String ifscCode) { this.ifscCode = ifscCode; }
 * 
 * public String getAccountNo() { return accountNo; }
 * 
 * public void setAccountNo(String accountNo) { this.accountNo = accountNo; }
 * 
 * public String getBranchAddress() { return branchAddress; }
 * 
 * public void setBranchAddress(String branchAddress) { this.branchAddress =
 * branchAddress; }
 * 
 * public String getShgType() { return shgType; }
 * 
 * public void setShgType(String shgType) { this.shgType = shgType; }
 * 
 * public String getIsDeleted() { return isDeleted; }
 * 
 * public void setIsDeleted(String isDeleted) { this.isDeleted = isDeleted; }
 * 
 * public Long getStateDemographyId() { return stateDemographyId; }
 * 
 * public void setStateDemographyId(Long stateDemographyId) {
 * this.stateDemographyId = stateDemographyId; }
 * 
 * public Long getLocalbodyDemographyId() { return localbodyDemographyId; }
 * 
 * public void setLocalbodyDemographyId(Long localbodyDemographyId) {
 * this.localbodyDemographyId = localbodyDemographyId; }
 * 
 * public Long getDistrictDemographyId() { return districtDemographyId; }
 * 
 * public void setDistrictDemographyId(Long districtDemographyId) {
 * this.districtDemographyId = districtDemographyId; }
 * 
 * public Long getBlockDemographyId() { return blockDemographyId; }
 * 
 * public void setBlockDemographyId(Long blockDemographyId) {
 * this.blockDemographyId = blockDemographyId; }
 * 
 * public Long getPanchayatDemographyId() { return panchayatDemographyId; }
 * 
 * public void setPanchayatDemographyId(Long panchayatDemographyId) {
 * this.panchayatDemographyId = panchayatDemographyId; }
 * 
 * public Long getVillageDemographyId() { return villageDemographyId; }
 * 
 * public void setVillageDemographyId(Long villageDemographyId) {
 * this.villageDemographyId = villageDemographyId; }
 * 
 * public Long getDemographyid() { return demographyid; }
 * 
 * public void setDemographyid(Long demographyid) { this.demographyid =
 * demographyid; }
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
 * public Long getPerMemberCapacity() { return perMemberCapacity; }
 * 
 * public void setPerMemberCapacity(Long perMemberCapacity) {
 * this.perMemberCapacity = perMemberCapacity; }
 * 
 * public Date getOnboardingDate() { return onboardingDate; }
 * 
 * public void setOnboardingDate(Date onboardingDate) { this.onboardingDate =
 * onboardingDate; }
 * 
 * public Date getRequestDate() { return requestDate; }
 * 
 * public void setRequestDate(Date requestDate) { this.requestDate =
 * requestDate; }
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
 * public String getUnionName() { return unionName; }
 * 
 * public void setUnionName(String unionName) { this.unionName = unionName; }
 * 
 * public String getSanghMitraName() { return sanghMitraName; }
 * 
 * public void setSanghMitraName(String sanghMitraName) { this.sanghMitraName =
 * sanghMitraName; }
 * 
 * public String getSanghMitraContactNo() { return sanghMitraContactNo; }
 * 
 * public void setSanghMitraContactNo(String sanghMitraContactNo) {
 * this.sanghMitraContactNo = sanghMitraContactNo; }
 * 
 * public String getUnionDesignation() { return unionDesignation; }
 * 
 * public void setUnionDesignation(String unionDesignation) {
 * this.unionDesignation = unionDesignation; }
 * 
 * public String getUnionAuthPerson() { return unionAuthPerson; }
 * 
 * public void setUnionAuthPerson(String unionAuthPerson) { this.unionAuthPerson
 * = unionAuthPerson; }
 * 
 * public String getUnionAuthMobile() { return unionAuthMobile; }
 * 
 * public void setUnionAuthMobile(String unionAuthMobile) { this.unionAuthMobile
 * = unionAuthMobile; }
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
 * 
 * }
 */