package com.mapit.sup.bean;

import java.math.BigDecimal;

public class InitiateDraftOrderFileBean {
	
	private Long fileId ;
    private String file_name; 
    private Long index;
	private String res_file_name; 
    private Long no_of_records; 
    private Long resp_no_of_records;
    private Long file_status; 
    private String file_status_desc; 
    private String file_error; 
    private Long signed_by_id; 
    private String signed_by; 
    private String signed_date; 
    private String sftp_date; 
    private String resp_sftp_date;
    private String unsigned_file_path;
    private String signed_file_path;
	private String header_account_debit;
    private String header_bank_name;
    private Long header_credit_count;
    private String header_debit_amount;
    private String header_debit_narration;
    private String header_debit_refrence;
    private String header_district;
    private String header_email; 
    private String header_ifsc_code_debit;
    private String header_state; 
    private String header_trans_date;
   // private Long stateDemographyId;
   // private Long districtDemographyId;
   // private Long blockDemographyId;
   // private Long localbodyDemographyId;
   //private Long educationblockDemographyId;
   // private Long demographyId;
    private LocationBean location;
	private String createdDate;
	private String modifiedDate;
	private String createdBy;
	private String modifiedBy;
	private Long subDepartmentId;
	private SubDepartmentBean subDepartmentBean;
	private Long createdById;
	private String isPermissionApprovePaymentFile;
	private String isPermissionToDownloadPaymentFile;
	
	private BigDecimal headerReleaseAmountInRs;
	
	private String successTxnAmount;
	private String failedTxnAmount;
	private String totalCountDetails;
	private String totalAmountDetails;
	
    private String successTxnCount;
	    
	private String failedTxnCount;
	
	public Long getFileId() {
		return fileId;
	}
	public void setFileId(Long fileId) {
		this.fileId = fileId;
	}
	public String getFile_name() {
		return file_name;
	}
	public void setFile_name(String file_name) {
		this.file_name = file_name;
	}
	public String getRes_file_name() {
		return res_file_name;
	}
	public void setRes_file_name(String res_file_name) {
		this.res_file_name = res_file_name;
	}
	public Long getNo_of_records() {
		return no_of_records;
	}
	public void setNo_of_records(Long no_of_records) {
		this.no_of_records = no_of_records;
	}
	public Long getResp_no_of_records() {
		return resp_no_of_records;
	}
	public void setResp_no_of_records(Long resp_no_of_records) {
		this.resp_no_of_records = resp_no_of_records;
	}
	public Long getFile_status() {
		return file_status;
	}
	public void setFile_status(Long file_status) {
		this.file_status = file_status;
	}
	public String getFile_status_desc() {
		return file_status_desc;
	}
	public void setFile_status_desc(String file_status_desc) {
		this.file_status_desc = file_status_desc;
	}
	public String getFile_error() {
		return file_error;
	}
	public void setFile_error(String file_error) {
		this.file_error = file_error;
	}
	public Long getSigned_by_id() {
		return signed_by_id;
	}
	public void setSigned_by_id(Long signed_by_id) {
		this.signed_by_id = signed_by_id;
	}
	public String getSigned_by() {
		return signed_by;
	}
	public void setSigned_by(String signed_by) {
		this.signed_by = signed_by;
	}
	public String getSigned_date() {
		return signed_date;
	}
	public void setSigned_date(String signed_date) {
		this.signed_date = signed_date;
	}
	public String getSftp_date() {
		return sftp_date;
	}
	public void setSftp_date(String sftp_date) {
		this.sftp_date = sftp_date;
	}
	public String getResp_sftp_date() {
		return resp_sftp_date;
	}
	public void setResp_sftp_date(String resp_sftp_date) {
		this.resp_sftp_date = resp_sftp_date;
	}
	public String getUnsigned_file_path() {
		return unsigned_file_path;
	}
	public void setUnsigned_file_path(String unsigned_file_path) {
		this.unsigned_file_path = unsigned_file_path;
	}
	public String getSigned_file_path() {
		return signed_file_path;
	}
	public void setSigned_file_path(String signed_file_path) {
		this.signed_file_path = signed_file_path;
	}
	public String getHeader_account_debit() {
		return header_account_debit;
	}
	public void setHeader_account_debit(String header_account_debit) {
		this.header_account_debit = header_account_debit;
	}
	public String getHeader_bank_name() {
		return header_bank_name;
	}
	public void setHeader_bank_name(String header_bank_name) {
		this.header_bank_name = header_bank_name;
	}
	public Long getHeader_credit_count() {
		return header_credit_count;
	}
	public void setHeader_credit_count(Long header_credit_count) {
		this.header_credit_count = header_credit_count;
	}
	public String getHeader_debit_amount() {
		return header_debit_amount;
	}
	public void setHeader_debit_amount(String header_debit_amount) {
		this.header_debit_amount = header_debit_amount;
	}
	public String getHeader_debit_narration() {
		return header_debit_narration;
	}
	public void setHeader_debit_narration(String header_debit_narration) {
		this.header_debit_narration = header_debit_narration;
	}
	public String getHeader_debit_refrence() {
		return header_debit_refrence;
	}
	public void setHeader_debit_refrence(String header_debit_refrence) {
		this.header_debit_refrence = header_debit_refrence;
	}
	public String getHeader_district() {
		return header_district;
	}
	public void setHeader_district(String header_district) {
		this.header_district = header_district;
	}
	public String getHeader_email() {
		return header_email;
	}
	public void setHeader_email(String header_email) {
		this.header_email = header_email;
	}
	public String getHeader_ifsc_code_debit() {
		return header_ifsc_code_debit;
	}
	public void setHeader_ifsc_code_debit(String header_ifsc_code_debit) {
		this.header_ifsc_code_debit = header_ifsc_code_debit;
	}
	public String getHeader_state() {
		return header_state;
	}
	public void setHeader_state(String header_state) {
		this.header_state = header_state;
	}
	public String getHeader_trans_date() {
		return header_trans_date;
	}
	public void setHeader_trans_date(String header_trans_date) {
		this.header_trans_date = header_trans_date;
	}
	
	public LocationBean getLocation() {
		return location;
	}
	public void setLocation(LocationBean location) {
		this.location = location;
	}
	
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getModifiedBy() {
		return modifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getModifiedDate() {
		return modifiedDate;
	}
	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
	public Long getSubDepartmentId() {
		return subDepartmentId;
	}
	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
	}
	public Long getCreatedById() {
		return createdById;
	}
	public void setCreatedById(Long createdById) {
		this.createdById = createdById;
	}
	public SubDepartmentBean getSubDepartmentBean() {
		return subDepartmentBean;
	}
	public void setSubDepartmentBean(SubDepartmentBean subDepartmentBean) {
		this.subDepartmentBean = subDepartmentBean;
	}
	public String getIsPermissionApprovePaymentFile() {
		return isPermissionApprovePaymentFile;
	}
	public void setIsPermissionApprovePaymentFile(String isPermissionApprovePaymentFile) {
		this.isPermissionApprovePaymentFile = isPermissionApprovePaymentFile;
	}
	public String getIsPermissionToDownloadPaymentFile() {
		return isPermissionToDownloadPaymentFile;
	}
	public void setIsPermissionToDownloadPaymentFile(String isPermissionToDownloadPaymentFile) {
		this.isPermissionToDownloadPaymentFile = isPermissionToDownloadPaymentFile;
	}
	public BigDecimal getHeaderReleaseAmountInRs() {
		return headerReleaseAmountInRs;
	}
	public void setHeaderReleaseAmountInRs(BigDecimal headerReleaseAmountInRs) {
		this.headerReleaseAmountInRs = headerReleaseAmountInRs;
	}
	public String getSuccessTxnAmount() {
		return successTxnAmount;
	}
	public void setSuccessTxnAmount(String successTxnAmount) {
		this.successTxnAmount = successTxnAmount;
	}
	public String getFailedTxnAmount() {
		return failedTxnAmount;
	}
	public void setFailedTxnAmount(String failedTxnAmount) {
		this.failedTxnAmount = failedTxnAmount;
	}
	public String getTotalCountDetails() {
		return totalCountDetails;
	}
	public void setTotalCountDetails(String totalCountDetails) {
		this.totalCountDetails = totalCountDetails;
	}
	public String getTotalAmountDetails() {
		return totalAmountDetails;
	}
	public void setTotalAmountDetails(String totalAmountDetails) {
		this.totalAmountDetails = totalAmountDetails;
	}
	public String getSuccessTxnCount() {
		return successTxnCount;
	}
	public void setSuccessTxnCount(String successTxnCount) {
		this.successTxnCount = successTxnCount;
	}
	public String getFailedTxnCount() {
		return failedTxnCount;
	}
	public void setFailedTxnCount(String failedTxnCount) {
		this.failedTxnCount = failedTxnCount;
	}
	
	
}
