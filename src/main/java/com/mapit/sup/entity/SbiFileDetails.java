/*
 * package com.mapit.sup.entity;
 * 
 * import java.io.Serializable; import java.util.Date;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table; import
 * javax.persistence.Temporal; import jakarta.persistence.TemporalType;
 * 
 * 
 * 
 * @Entity
 * 
 * @Table(name="sbi_file_details") public class SbiFileDetails implements
 * Serializable { private static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy=GenerationType.AUTO)
 * 
 * @Column(name = "id") private Long id;
 * 
 * @Column(name="account_credit") private String accountCredit;
 * 
 * @Column(name="block_demography_id") private Long blockDemographyId;
 * 
 * @Column(name="created_by") private String createdBy;
 * 
 * @Temporal(TemporalType.TIMESTAMP)
 * 
 * @Column(name="created_date") private Date createdDate;
 * 
 * @Column(name="credit_amount") private String creditAmount;
 * 
 * @Column(name="credit_bank_iin") private String creditBankIin;
 * 
 * @Column(name="credit_payment_reference") private String
 * creditPaymentReference;
 * 
 * @Column(name="credit_reference") private String creditReference;
 * 
 * @Column(name="credit_remarks") private String creditRemarks;
 * 
 * @Column(name="credit_status_code") private String creditStatusCode;
 * 
 * @Column(name="credit_tran_date") private String creditTranDate;
 * 
 * @Column(name="demography_id") private Long demographyId;
 * 
 * @Column(name="district_demography_id") private Long districtDemographyId;
 * 
 * @Column(name="educationblock_demography_id") private Long
 * educationblockDemographyId;
 * 
 * @Column(name="file_detail_status") private String fileDetailStatus;
 * 
 * @Column(name="file_id") private Long fileId;
 * 
 * @Column(name="ifsc_code_credit") private String ifscCodeCredit;
 * 
 * @Column(name="localbody_demography_id") private Long localbodyDemographyId;
 * 
 * @Column(name="modified_by") private String modifiedBy;
 * 
 * @Temporal(TemporalType.TIMESTAMP)
 * 
 * @Column(name="modified_date") private Date modifiedDate;
 * 
 * private String name;
 * 
 * @Column(name="npci_user_id") private String npciUserId;
 * 
 * @Column(name="npci_user_name") private String npciUserName;
 * 
 * @Column(name="order_id") private String orderId;
 * 
 * @Column(name="payment_mode") private String paymentMode;
 * 
 * @Column(name="scheme_code") private String schemeCode;
 * 
 * @Column(name="state_demography_id") private Long stateDemographyId;
 * 
 * @Column(name="sub_department_id") private Long subDepartmentId;
 * 
 * @Column(name="sch_code") private Long schcode;
 * 
 * @Column(name="shg_group_code") private String shgGroupCode;
 * 
 * @Column(name="release_payment_type") private String releasePaymentType;
 * 
 * @Column(name="fail_counter") private Integer failCounter;
 * 
 * @Column(name="is_urban") private Long isUrban;
 * 
 * @Column(name="total_order_qty") private Long totalOrderQty;
 * 
 * @Column(name="session_id") private Long sessionId;
 * 
 * @Column(name="pay_vendor_id") private String payVendorId;
 * 
 * public SbiFileDetails() { }
 * 
 * public SbiFileDetails(Long id) { this.id = id; }
 * 
 * public Long getId() { return this.id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public String getAccountCredit() { return this.accountCredit; }
 * 
 * public void setAccountCredit(String accountCredit) { this.accountCredit =
 * accountCredit; }
 * 
 * public Long getBlockDemographyId() { return this.blockDemographyId; }
 * 
 * public void setBlockDemographyId(Long blockDemographyId) {
 * this.blockDemographyId = blockDemographyId; }
 * 
 * public String getCreatedBy() { return this.createdBy; }
 * 
 * public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
 * 
 * public Date getCreatedDate() { return this.createdDate; }
 * 
 * public void setCreatedDate(Date createdDate) { this.createdDate =
 * createdDate; }
 * 
 * public String getCreditAmount() { return this.creditAmount; }
 * 
 * public void setCreditAmount(String creditAmount) { this.creditAmount =
 * creditAmount; }
 * 
 * public String getCreditBankIin() { return this.creditBankIin; }
 * 
 * public void setCreditBankIin(String creditBankIin) { this.creditBankIin =
 * creditBankIin; }
 * 
 * public String getCreditPaymentReference() { return
 * this.creditPaymentReference; }
 * 
 * public void setCreditPaymentReference(String creditPaymentReference) {
 * this.creditPaymentReference = creditPaymentReference; }
 * 
 * public String getCreditReference() { return this.creditReference; }
 * 
 * public void setCreditReference(String creditReference) { this.creditReference
 * = creditReference; }
 * 
 * public String getCreditRemarks() { return this.creditRemarks; }
 * 
 * public void setCreditRemarks(String creditRemarks) { this.creditRemarks =
 * creditRemarks; }
 * 
 * public String getCreditStatusCode() { return this.creditStatusCode; }
 * 
 * public void setCreditStatusCode(String creditStatusCode) {
 * this.creditStatusCode = creditStatusCode; }
 * 
 * public String getCreditTranDate() { return this.creditTranDate; }
 * 
 * public void setCreditTranDate(String creditTranDate) { this.creditTranDate =
 * creditTranDate; }
 * 
 * public Long getDemographyId() { return this.demographyId; }
 * 
 * public void setDemographyId(Long demographyId) { this.demographyId =
 * demographyId; }
 * 
 * public Long getDistrictDemographyId() { return this.districtDemographyId; }
 * 
 * public void setDistrictDemographyId(Long districtDemographyId) {
 * this.districtDemographyId = districtDemographyId; }
 * 
 * public Long getEducationblockDemographyId() { return
 * this.educationblockDemographyId; }
 * 
 * public void setEducationblockDemographyId(Long educationblockDemographyId) {
 * this.educationblockDemographyId = educationblockDemographyId; }
 * 
 * public String getFileDetailStatus() { return this.fileDetailStatus; }
 * 
 * public void setFileDetailStatus(String fileDetailStatus) {
 * this.fileDetailStatus = fileDetailStatus; }
 * 
 * public Long getFileId() { return this.fileId; }
 * 
 * public void setFileId(Long fileId) { this.fileId = fileId; }
 * 
 * public String getIfscCodeCredit() { return this.ifscCodeCredit; }
 * 
 * public void setIfscCodeCredit(String ifscCodeCredit) { this.ifscCodeCredit =
 * ifscCodeCredit; }
 * 
 * public Long getLocalbodyDemographyId() { return this.localbodyDemographyId; }
 * 
 * public void setLocalbodyDemographyId(Long localbodyDemographyId) {
 * this.localbodyDemographyId = localbodyDemographyId; }
 * 
 * public String getModifiedBy() { return this.modifiedBy; }
 * 
 * public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy;
 * }
 * 
 * public Date getModifiedDate() { return this.modifiedDate; }
 * 
 * public void setModifiedDate(Date modifiedDate) { this.modifiedDate =
 * modifiedDate; }
 * 
 * public String getName() { return this.name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public String getNpciUserId() { return this.npciUserId; }
 * 
 * public void setNpciUserId(String npciUserId) { this.npciUserId = npciUserId;
 * }
 * 
 * public String getNpciUserName() { return this.npciUserName; }
 * 
 * public void setNpciUserName(String npciUserName) { this.npciUserName =
 * npciUserName; }
 * 
 * public String getPaymentMode() { return this.paymentMode; }
 * 
 * public void setPaymentMode(String paymentMode) { this.paymentMode =
 * paymentMode; }
 * 
 * public String getSchemeCode() { return this.schemeCode; }
 * 
 * public void setSchemeCode(String schemeCode) { this.schemeCode = schemeCode;
 * }
 * 
 * public Long getStateDemographyId() { return this.stateDemographyId; }
 * 
 * public void setStateDemographyId(Long stateDemographyId) {
 * this.stateDemographyId = stateDemographyId; }
 * 
 * public Long getSubDepartmentId() { return this.subDepartmentId; }
 * 
 * public void setSubDepartmentId(Long subDepartmentId) { this.subDepartmentId =
 * subDepartmentId; }
 * 
 * public Long getSchcode() { return schcode; }
 * 
 * public void setSchcode(Long schcode) { this.schcode = schcode; }
 * 
 * public String getShgGroupCode() { return shgGroupCode; }
 * 
 * public void setShgGroupCode(String shgGroupCode) { this.shgGroupCode =
 * shgGroupCode; }
 * 
 * public String getReleasePaymentType() { return releasePaymentType; }
 * 
 * public void setReleasePaymentType(String releasePaymentType) {
 * this.releasePaymentType = releasePaymentType; }
 * 
 * public void setOrderId(String orderId) { this.orderId = orderId; }
 * 
 * public String getOrderId() { return orderId; }
 * 
 * public Integer getFailCounter() { return failCounter; }
 * 
 * public void setFailCounter(Integer failCounter) { this.failCounter =
 * failCounter; }
 * 
 * public Long getIsUrban() { return isUrban; }
 * 
 * public void setIsUrban(Long isUrban) { this.isUrban = isUrban; }
 * 
 * public Long getTotalOrderQty() { return totalOrderQty; }
 * 
 * public void setTotalOrderQty(Long totalOrderQty) { this.totalOrderQty =
 * totalOrderQty; }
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
 * }
 */