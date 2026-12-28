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
 * import org.springframework.data.annotation.CreatedBy; import
 * org.springframework.data.annotation.CreatedDate; import
 * org.springframework.data.annotation.LastModifiedBy; import
 * org.springframework.data.annotation.LastModifiedDate;
 * 
 * @Entity
 * 
 * @Table(name = "sbi_file_master") public class SBIFileMaster extends Auditable
 * implements Serializable {
 * 
 * private static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy=GenerationType.AUTO)
 * 
 * @Column(name = "id") private Long fileId ;
 * 
 * @Column(name = "file_name") private String file_name;
 * 
 * @Column(name = "res_file_name") private String res_file_name;
 * 
 * @Column(name = "no_of_records") private Long no_of_records;
 * 
 * @Column(name = "resp_no_of_records") private Long resp_no_of_records;
 * 
 * @Column(name = "file_status") private Long file_status;
 * 
 * @Column(name = "file_error") private String file_error;
 * 
 * @Column(name = "signed_by_id") private Long signed_by_id;
 * 
 * @Column(name = "signed_by") private String signed_by;
 * 
 * @Column(name = "signed_date") private Date signed_date;
 * 
 * @Column(name = "sftp_date") private Date sftp_date;
 * 
 * @Column(name = "resp_sftp_date") private Date resp_sftp_date;
 * 
 * @Column(name = "unsigned_file_path") private String unsigned_file_path;
 * 
 * @Column(name = "signed_file_path") private String signed_file_path;
 * 
 * @Column(name = "header_account_debit") private String header_account_debit;
 * 
 * @Column(name = "header_bank_name") private String header_bank_name;
 * 
 * @Column(name = "header_credit_count") private Long header_credit_count;
 * 
 * @Column(name = "header_debit_amount") private String header_debit_amount;
 * 
 * @Column(name = "header_debit_narration") private String
 * header_debit_narration;
 * 
 * @Column(name = "header_debit_refrence") private String header_debit_refrence;
 * 
 * @Column(name = "header_district") private String header_district;
 * 
 * @Column(name = "header_email") private String header_email;
 * 
 * @Column(name = "header_ifsc_code_debit") private String
 * header_ifsc_code_debit;
 * 
 * @Column(name = "header_state") private String header_state;
 * 
 * @Column(name = "header_trans_date") private String header_trans_date;
 * 
 * @Column(name = "state_demography_id") private Long stateDemographyId;
 * 
 * @Column(name = "district_demography_id") private Long districtDemographyId;
 * 
 * @Column(name = "block_demography_id") private Long blockDemographyId;
 * 
 * @Column(name = "localbody_demography_id") private Long localbodyDemographyId;
 * 
 * @Column(name = "educationblock_demography_id") private Long
 * educationblockDemographyId;
 * 
 * 
 * @Column(name = "sub_department_id") private Long subDepartmentId;
 * 
 * @Column(name = "created_by_id") private Long createdById;
 * 
 * 
 * @Column(name = "demography_id") private Long demographyId;
 * 
 * @Column(name = "created_date", nullable = false, updatable = false)
 * 
 * @CreatedDate
 * 
 * @Temporal(TemporalType.TIMESTAMP) private Date createdDate;
 * 
 * @Column(name = "modified_date")
 * 
 * @LastModifiedDate
 * 
 * @Temporal(TemporalType.TIMESTAMP) private Date modifiedDate;
 * 
 * @Column(name = "created_by")
 * 
 * @CreatedBy private String createdBy;
 * 
 * @Column(name = "modified_by")
 * 
 * @LastModifiedBy private String modifiedBy;
 * 
 * @Column(name = "total_count_details") private String totalCountDetails;
 * 
 * @Column(name = "total_amount_details") private String totalAmountDetails;
 * 
 * @Column(name = "success_txn_count") private String successTxnCount;
 * 
 * @Column(name = "success_txn_amount") private String successTxnAmount;
 * 
 * @Column(name = "failed_txn_count") private String failedTxnCount;
 * 
 * @Column(name = "failed_txn_amount") private String failedTxnAmount;
 * 
 * @Column(name = "session_id") private Long sessionId;
 * 
 * 
 * public Long getFileId() { return fileId; }
 * 
 * public void setFileId(Long fileId) { this.fileId = fileId; }
 * 
 * public String getFile_name() { return file_name; }
 * 
 * public void setFile_name(String file_name) { this.file_name = file_name; }
 * 
 * public String getRes_file_name() { return res_file_name; }
 * 
 * public void setRes_file_name(String res_file_name) { this.res_file_name =
 * res_file_name; }
 * 
 * public Long getNo_of_records() { return no_of_records; }
 * 
 * public void setNo_of_records(Long no_of_records) { this.no_of_records =
 * no_of_records; }
 * 
 * public Long getResp_no_of_records() { return resp_no_of_records; }
 * 
 * public void setResp_no_of_records(Long resp_no_of_records) {
 * this.resp_no_of_records = resp_no_of_records; }
 * 
 * public Long getFile_status() { return file_status; }
 * 
 * public void setFile_status(Long file_status) { this.file_status =
 * file_status; }
 * 
 * public String getFile_error() { return file_error; }
 * 
 * public void setFile_error(String file_error) { this.file_error = file_error;
 * }
 * 
 * public Long getSigned_by_id() { return signed_by_id; }
 * 
 * public void setSigned_by_id(Long signed_by_id) { this.signed_by_id =
 * signed_by_id; }
 * 
 * public String getSigned_by() { return signed_by; }
 * 
 * public void setSigned_by(String signed_by) { this.signed_by = signed_by; }
 * 
 * public Date getSigned_date() { return signed_date; }
 * 
 * public void setSigned_date(Date signed_date) { this.signed_date =
 * signed_date; }
 * 
 * public Date getSftp_date() { return sftp_date; }
 * 
 * public void setSftp_date(Date sftp_date) { this.sftp_date = sftp_date; }
 * 
 * public Date getResp_sftp_date() { return resp_sftp_date; }
 * 
 * public void setResp_sftp_date(Date resp_sftp_date) { this.resp_sftp_date =
 * resp_sftp_date; }
 * 
 * public String getUnsigned_file_path() { return unsigned_file_path; }
 * 
 * public void setUnsigned_file_path(String unsigned_file_path) {
 * this.unsigned_file_path = unsigned_file_path; }
 * 
 * public String getSigned_file_path() { return signed_file_path; }
 * 
 * public void setSigned_file_path(String signed_file_path) {
 * this.signed_file_path = signed_file_path; }
 * 
 * public String getHeader_account_debit() { return header_account_debit; }
 * 
 * public void setHeader_account_debit(String header_account_debit) {
 * this.header_account_debit = header_account_debit; }
 * 
 * public String getHeader_bank_name() { return header_bank_name; }
 * 
 * public void setHeader_bank_name(String header_bank_name) {
 * this.header_bank_name = header_bank_name; }
 * 
 * public Long getHeader_credit_count() { return header_credit_count; }
 * 
 * public void setHeader_credit_count(Long header_credit_count) {
 * this.header_credit_count = header_credit_count; }
 * 
 * public String getHeader_debit_narration() { return header_debit_narration; }
 * 
 * public void setHeader_debit_narration(String header_debit_narration) {
 * this.header_debit_narration = header_debit_narration; }
 * 
 * public String getHeader_debit_refrence() { return header_debit_refrence; }
 * 
 * public void setHeader_debit_refrence(String header_debit_refrence) {
 * this.header_debit_refrence = header_debit_refrence; }
 * 
 * public String getHeader_district() { return header_district; }
 * 
 * public void setHeader_district(String header_district) { this.header_district
 * = header_district; }
 * 
 * public String getHeader_email() { return header_email; }
 * 
 * public void setHeader_email(String header_email) { this.header_email =
 * header_email; }
 * 
 * public String getHeader_ifsc_code_debit() { return header_ifsc_code_debit; }
 * 
 * public void setHeader_ifsc_code_debit(String header_ifsc_code_debit) {
 * this.header_ifsc_code_debit = header_ifsc_code_debit; }
 * 
 * public String getHeader_state() { return header_state; }
 * 
 * public void setHeader_state(String header_state) { this.header_state =
 * header_state; }
 * 
 * public String getHeader_trans_date() { return header_trans_date; }
 * 
 * public void setHeader_trans_date(String header_trans_date) {
 * this.header_trans_date = header_trans_date; }
 * 
 * public Long getStateDemographyId() { return stateDemographyId; }
 * 
 * public void setStateDemographyId(Long stateDemographyId) {
 * this.stateDemographyId = stateDemographyId; }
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
 * public Long getLocalbodyDemographyId() { return localbodyDemographyId; }
 * 
 * public void setLocalbodyDemographyId(Long localbodyDemographyId) {
 * this.localbodyDemographyId = localbodyDemographyId; }
 * 
 * public Long getEducationblockDemographyId() { return
 * educationblockDemographyId; }
 * 
 * public void setEducationblockDemographyId(Long educationblockDemographyId) {
 * this.educationblockDemographyId = educationblockDemographyId; }
 * 
 * public Long getDemographyId() { return demographyId; }
 * 
 * public void setDemographyId(Long demographyId) { this.demographyId =
 * demographyId; }
 * 
 * public Date getCreatedDate() { return createdDate; }
 * 
 * public void setCreatedDate(Date createdDate) { this.createdDate =
 * createdDate; }
 * 
 * public Date getModifiedDate() { return modifiedDate; }
 * 
 * public void setModifiedDate(Date modifiedDate) { this.modifiedDate =
 * modifiedDate; }
 * 
 * public String getCreatedBy() { return createdBy; }
 * 
 * public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
 * 
 * public String getModifiedBy() { return modifiedBy; }
 * 
 * public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy;
 * }
 * 
 * public String getHeader_debit_amount() { return header_debit_amount; }
 * 
 * public void setHeader_debit_amount(String header_debit_amount) {
 * this.header_debit_amount = header_debit_amount; }
 * 
 * public Long getSubDepartmentId() { return subDepartmentId; }
 * 
 * public void setSubDepartmentId(Long subDepartmentId) { this.subDepartmentId =
 * subDepartmentId; }
 * 
 * public Long getCreatedById() { return createdById; }
 * 
 * public void setCreatedById(Long createdById) { this.createdById =
 * createdById; }
 * 
 * public String getTotalCountDetails() { return totalCountDetails; }
 * 
 * public void setTotalCountDetails(String totalCountDetails) {
 * this.totalCountDetails = totalCountDetails; }
 * 
 * public String getTotalAmountDetails() { return totalAmountDetails; }
 * 
 * public void setTotalAmountDetails(String totalAmountDetails) {
 * this.totalAmountDetails = totalAmountDetails; }
 * 
 * public String getSuccessTxnCount() { return successTxnCount; }
 * 
 * public void setSuccessTxnCount(String successTxnCount) { this.successTxnCount
 * = successTxnCount; }
 * 
 * public String getSuccessTxnAmount() { return successTxnAmount; }
 * 
 * public void setSuccessTxnAmount(String successTxnAmount) {
 * this.successTxnAmount = successTxnAmount; }
 * 
 * public String getFailedTxnCount() { return failedTxnCount; }
 * 
 * public void setFailedTxnCount(String failedTxnCount) { this.failedTxnCount =
 * failedTxnCount; }
 * 
 * public String getFailedTxnAmount() { return failedTxnAmount; }
 * 
 * public void setFailedTxnAmount(String failedTxnAmount) { this.failedTxnAmount
 * = failedTxnAmount; }
 * 
 * public Long getSessionId() { return sessionId; }
 * 
 * public void setSessionId(Long sessionId) { this.sessionId = sessionId; }
 * 
 * 
 * 
 * 
 * }
 */