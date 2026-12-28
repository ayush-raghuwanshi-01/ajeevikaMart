package com.mapit.sup.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.mapit.sup.bean.ProjectedAdvancePaymentBean;
import com.mapit.sup.dao.UniformOrderDAO;
import com.mapit.sup.entity.SchoolOrderSizeDetail;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.SchoolMasterService;

@Repository
public class UniformOrderDAOImpl implements UniformOrderDAO {

	public static final Logger logger = LoggerFactory.getLogger(UniformOrderDAOImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private ConvertService convertService;

	@Autowired
	private SchoolMasterService schoolMasterService;

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	private static String TBL_COLUNM_TBL_UNIFORM_ORDER = "A.id,A.order_id,A.order_date,A.sch_code,A.sub_department_id,A.shg_group_code,A.demography_id,A.state_demography_id,A.district_demography_id,A.block_demography_id,A.localbody_demography_id,A.educationblock_demography_id,A.user_id,A.order_status,A.boy_student_count,A.girl_student_count,A.total_count,A.unit_price,A.dispatch_date,A.payment_initiate_date,A.created_date,A.created_by,A.modified_date,A.modified_by,A.delivery_date,A.payment_date,A.payment_ack_date,A.delivered_qty,A.delivered_by,A.paid_amount,A.school_name,A.shg_name,A.created_by_name,A.created_by_mobileno,A.rejected_qty,A.f_payment_initiate_date,A.f_payment_date,A.f_payment_ack_date,A.stitched_qty,A.delivered_by_name,A.delivered_by_mobile,A.ready_to_delivery_date,A.ready_to_delivered_qty,A.ready_to_rejected_qty,A.ready_to_delivered_by,A.ready_to_delivered_by_name,A.ready_to_delivered_by_mobile,A.file_id\r\n"
			+ ",A.is_urban,A.total_order_qty,A.initial_release_amount,A.final_release_amount,A.adv_pmt_sms_sent,A.fail_counter,A.file_error,A.advance_payment_per,A.intermediate_payment_per,A.intermediate_payment_initiate_date,A.intermediate_payment_date,A.intermediate_payment_ack_date,A.intermediate_release_amount,A.intermediate_payment_status,A.adv_pmt_app_by_userid,A.adv_pmt_app_by_name,A.adv_pmt_app_by_mobileno,A.pmt_ord_iss_by_userid,A.pmt_ord_iss_by_name,A.pmt_ord_iss_by_mobileno,A.session_id";

	private static String TBL_COLUNM_TBL_UPLOAD_PDF_ADAVNCE_PAYMENT_FLAG = "A.id,A.order_id,A.order_date,A.sch_code,A.sub_department_id,A.shg_group_code,A.demography_id,A.state_demography_id,A.district_demography_id,A.block_demography_id,A.localbody_demography_id,A.educationblock_demography_id,A.user_id,A.order_status,A.boy_student_count,A.girl_student_count,A.total_count,A.unit_price,A.dispatch_date,A.payment_initiate_date,A.created_date,A.created_by,A.modified_date,A.modified_by,A.delivery_date,A.payment_date,A.payment_ack_date,A.delivered_qty,A.delivered_by,A.paid_amount,A.school_name,A.shg_name,A.created_by_name,A.created_by_mobileno,A.rejected_qty,A.f_payment_initiate_date,A.f_payment_date,A.f_payment_ack_date,A.stitched_qty,A.delivered_by_name,A.delivered_by_mobile,A.ready_to_delivery_date,A.ready_to_delivered_qty,A.ready_to_rejected_qty,A.ready_to_delivered_by,A.ready_to_delivered_by_name,A.ready_to_delivered_by_mobile,A.file_id\r\n"
			+ ",A.is_urban,A.total_order_qty,A.initial_release_amount,A.final_release_amount,A.adv_pmt_sms_sent,A.fail_counter,A.file_error,A.advance_payment_per,A.intermediate_payment_per,A.intermediate_payment_initiate_date,A.intermediate_payment_date,A.intermediate_payment_ack_date,A.intermediate_release_amount,A.intermediate_payment_status,A.adv_pmt_app_by_userid,A.adv_pmt_app_by_name,A.adv_pmt_app_by_mobileno,A.pmt_ord_iss_by_userid,A.pmt_ord_iss_by_name,A.pmt_ord_iss_by_mobileno,A.session_id,A.file_name,A.advance_payement_status,A.is_payment_by_district,a.controller_finance_status,A.approver_flag";

	private static String TBL_COLUNM_TBL_UNIFORM_ORDER_CLASS = "A.id,A.order_id,A.class_id,A.school_code,A.class_type_id,A.total_count,A.male_count,A.female_count,A.created_date,A.created_by,A.modified_date,A.modified_by";

	private static String TBL_COLUNM_TBL_UNIFORM_ORDER_SIZE = "A.id,A.order_id,A.sch_code,A.class_id,A.gender,A.count,A.size_id,A.created_date,A.created_by,A.modified_date,A.modified_by";

	private static String TBL_SBI_FILE_MASTER = "A.id,  A.file_name,  A.res_file_name,  A.no_of_records,  A.resp_no_of_records,  A.file_status,  A.file_error,  A.signed_by_id,  A.signed_by,  A.signed_date,  A.sftp_date,  A.resp_sftp_date,  A.unsigned_file_path,  A.signed_file_path,  A.created_date,  A.modified_date,  A.created_by,  A.modified_by,  A.header_account_debit,  A.header_bank_name,  A.header_credit_count,  A.header_debit_amount,  A.header_debit_narration,  A.header_debit_refrence,  A.header_district,  A.header_email,  A.header_ifsc_code_debit,  A.header_state,  A.header_trans_date,  A.state_demography_id,  A.district_demography_id,  A.block_demography_id,  A.localbody_demography_id,  A.educationblock_demography_id,  A.demography_id,A.sub_department_id,A.created_by_id,file_details.total_count_details,file_details.total_amount_details,file_details.success_txn_amount,file_details.failed_txn_amount,file_details.success_txn_count,file_details.failed_txn_count";

	private static String TBL_SBI_FILE_DETAIL = "A.id, A.file_id, A.order_id, A.credit_amount, A.credit_reference, A.account_credit, A.scheme_code, A.credit_status_code, A.credit_payment_reference, A.credit_tran_date, A.credit_bank_iin, A.credit_remarks, A.ifsc_code_credit, A.name, A.payment_mode, A.npci_user_id, A.npci_user_name, A.file_detail_status, A.state_demography_id, A.district_demography_id, A.block_demography_id, A.localbody_demography_id, A.educationblock_demography_id, A.demography_id, A.sub_department_id, A.sch_code, A.shg_group_code, A.release_payment_type, A.created_by, A.created_date, A.modified_by, A.modified_date, A.session_id,A.pay_vendor_id";

	/*
	 * private static String TBL_INITIATE_DRAFT_ORDER_FILE =
	 * "A.id,  A.file_name, A.no_of_records,  A.file_status,  A.created_date,  A.modified_date,  A.created_by,  A.modified_by,  A.state_demography_id,  A.district_demography_id,  A.block_demography_id,  A.localbody_demography_id,  A.educationblock_demography_id,  A.demography_id,A.sub_department_id,A.created_by_id"
	 * ;
	 */
	private static String TBL_PROJECTED_ADVANCE_PAYMENT_PFMS = "district_demography_id, shg_group_code,pay_vendor_id,  name, payment_success, bank_account,  ifsc_code_credit,  block_demography_id,  localbody_demography_id, educationblock_demography_id,  block_demography_id, demography_id, is_urban, transaction_key ,session_id ";

	private static final RowMapper<ProjectedAdvancePaymentBean> PROJECTED_ADVANCE_PAYMENT_ROWMAPPER = new RowMapper<ProjectedAdvancePaymentBean>() {
		@Override
		public ProjectedAdvancePaymentBean mapRow(ResultSet rowSet, int rowNum) throws SQLException {
			ProjectedAdvancePaymentBean bean = new ProjectedAdvancePaymentBean();

			bean.setDistrictDemographyName(rowSet.getString("district_demography_name"));
			bean.setShgGroupCode(rowSet.getString("shg_group_code"));
			bean.setPayVendorId(rowSet.getString("pay_vendor_id"));
			bean.setName(rowSet.getString("name"));
			bean.setPaymentSuccess(rowSet.getInt("payment_success"));
			bean.setBankAccount(rowSet.getString("bank_account"));
			bean.setIfscCodeCredit(rowSet.getString("ifsc_code_credit"));
			bean.setBlockDemographyName(rowSet.getString("block_demography_name"));
			bean.setLocalDemographyName(rowSet.getString("localbody_demography_name"));
			bean.setEducationblockDemographyName(rowSet.getString("educationblock_demography_name"));
			// bean.setBlockDemographyId(rowSet.getInt("demography_id"));
			bean.setIsUrban(rowSet.getInt("is_urban") == 0 ? "Rural" : "Urban");
			bean.setTransactionKey(rowSet.getString("transaction_key"));
			bean.setSessionId(rowSet.getInt("session_id") == 4 ? 2023_24 : 2022_23);
			// bean.setDemographyId(rowSet.getInt("demography_id"));
			return bean;
		}
	};

	/*
	 * private static final RowMapper<SbiFileDetails> SBI_FILE_DETAIL_ROWMAPPER =
	 * new RowMapper<SbiFileDetails>() {
	 * 
	 * @Override public SbiFileDetails mapRow(ResultSet rowSet, int rowNum) throws
	 * SQLException { SbiFileDetails entity = new SbiFileDetails();
	 * entity.setId(rowSet.getLong("id"));
	 * entity.setFileId(rowSet.getLong("file_id"));
	 * entity.setOrderId(rowSet.getString("order_id"));
	 * entity.setCreditAmount(rowSet.getString("credit_amount"));
	 * entity.setCreditReference(rowSet.getString("credit_reference"));
	 * entity.setAccountCredit(rowSet.getString("account_credit"));
	 * entity.setSchemeCode(rowSet.getString("scheme_code"));
	 * entity.setCreditStatusCode(rowSet.getString("credit_status_code"));
	 * entity.setCreditPaymentReference(rowSet.getString("credit_payment_reference")
	 * ); entity.setCreditTranDate(rowSet.getString("credit_tran_date"));
	 * entity.setCreditBankIin(rowSet.getString("credit_bank_iin"));
	 * entity.setCreditRemarks(rowSet.getString("credit_remarks"));
	 * entity.setIfscCodeCredit(rowSet.getString("ifsc_code_credit"));
	 * entity.setName(rowSet.getString("name"));
	 * entity.setPaymentMode(rowSet.getString("payment_mode"));
	 * entity.setNpciUserId(rowSet.getString("npci_user_id"));
	 * entity.setNpciUserName(rowSet.getString("npci_user_name"));
	 * entity.setFileDetailStatus(rowSet.getString("file_detail_status"));
	 * entity.setStateDemographyId(rowSet.getLong("state_demography_id"));
	 * entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
	 * entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
	 * entity.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
	 * entity.setEducationblockDemographyId(rowSet.getLong(
	 * "educationblock_demography_id"));
	 * entity.setDemographyId(rowSet.getLong("demography_id"));
	 * entity.setSubDepartmentId(rowSet.getLong("sub_department_id"));
	 * entity.setSchcode(rowSet.getLong("sch_code"));
	 * entity.setShgGroupCode(rowSet.getString("shg_group_code"));
	 * entity.setReleasePaymentType(rowSet.getString("release_payment_type"));
	 * entity.setCreatedBy(rowSet.getString("created_by"));
	 * entity.setCreatedDate(rowSet.getDate("created_date"));
	 * entity.setModifiedBy(rowSet.getString("modified_by"));
	 * entity.setModifiedDate(rowSet.getDate("modified_date"));
	 * entity.setSessionId(rowSet.getLong("session_id"));
	 * entity.setPayVendorId(rowSet.getString("pay_vendor_id")); return entity; } };
	 */
	/*
	 * private static final RowMapper<SBIFileMaster> SBI_FILE_MASTER_ROWMAPPER = new
	 * RowMapper<SBIFileMaster>() {
	 * 
	 * @Override public SBIFileMaster mapRow(ResultSet rowSet, int rowNum) throws
	 * SQLException { SBIFileMaster entity = new SBIFileMaster();
	 * 
	 * entity.setFileId(rowSet.getLong("id"));
	 * entity.setFile_name(rowSet.getString("file_name"));
	 * entity.setRes_file_name(rowSet.getString("file_name"));
	 * entity.setNo_of_records(rowSet.getLong("no_of_records"));
	 * entity.setResp_no_of_records(rowSet.getLong("resp_no_of_records"));
	 * entity.setFile_status(rowSet.getLong("file_status"));
	 * entity.setFile_error(rowSet.getString("file_error"));
	 * entity.setSigned_by_id(rowSet.getLong("signed_by_id"));
	 * entity.setSigned_by(rowSet.getString("signed_by"));
	 * entity.setSigned_date(rowSet.getDate("signed_date"));
	 * entity.setSftp_date(rowSet.getDate("signed_date"));
	 * entity.setResp_sftp_date(rowSet.getDate("resp_sftp_date"));
	 * entity.setUnsigned_file_path(rowSet.getString("unsigned_file_path"));
	 * entity.setSigned_file_path(rowSet.getString("signed_file_path"));
	 * entity.setCreatedDate(rowSet.getDate("created_date"));
	 * entity.setModifiedDate(rowSet.getDate("modified_date"));
	 * entity.setCreatedBy(rowSet.getString("created_by"));
	 * entity.setModifiedBy(rowSet.getString("modified_by"));
	 * entity.setHeader_account_debit(rowSet.getString("header_account_debit"));
	 * entity.setHeader_bank_name(rowSet.getString("header_bank_name"));
	 * entity.setHeader_credit_count(rowSet.getLong("header_credit_count"));
	 * entity.setHeader_debit_amount(rowSet.getString("header_debit_amount"));
	 * entity.setHeader_debit_narration(rowSet.getString("header_debit_narration"));
	 * entity.setHeader_debit_refrence(rowSet.getString("header_debit_refrence"));
	 * entity.setHeader_district(rowSet.getString("header_debit_refrence"));
	 * entity.setHeader_email(rowSet.getString("header_email"));
	 * entity.setHeader_ifsc_code_debit(rowSet.getString("header_ifsc_code_debit"));
	 * entity.setHeader_state(rowSet.getString("header_state"));
	 * entity.setHeader_trans_date(rowSet.getString("header_trans_date"));
	 * entity.setDemographyId(rowSet.getLong("demography_id"));
	 * entity.setStateDemographyId(rowSet.getLong("state_demography_id"));
	 * entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
	 * entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
	 * entity.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
	 * entity.setEducationblockDemographyId(rowSet.getLong(
	 * "educationblock_demography_id"));
	 * entity.setSubDepartmentId(rowSet.getLong("sub_department_id"));
	 * entity.setCreatedById(rowSet.getLong("created_by_id"));
	 * 
	 * entity.setTotalCountDetails(rowSet.getString("total_count_details"));
	 * entity.setTotalAmountDetails(rowSet.getString("total_amount_details"));
	 * entity.setSuccessTxnAmount(rowSet.getString("success_txn_amount"));
	 * entity.setFailedTxnAmount(rowSet.getString("failed_txn_amount"));
	 * entity.setSuccessTxnCount(rowSet.getString("success_txn_count"));
	 * entity.setFailedTxnCount(rowSet.getString("failed_txn_count")); return
	 * entity; } };
	 */
	/*
	 * private static final RowMapper<InitiateDraftOrderFile>
	 * INITIATE_DRAFT_ORDER_FILE_ROWMAPPER = new RowMapper<InitiateDraftOrderFile>()
	 * {
	 * 
	 * @Override public InitiateDraftOrderFile mapRow(ResultSet rowSet, int rowNum)
	 * throws SQLException { InitiateDraftOrderFile entity = new
	 * InitiateDraftOrderFile();
	 * 
	 * entity.setFileId(rowSet.getLong("id"));
	 * entity.setFile_name(rowSet.getString("file_name"));
	 * entity.setNo_of_records(rowSet.getLong("no_of_records"));
	 * entity.setFile_status(rowSet.getLong("file_status"));
	 * entity.setCreatedDate(rowSet.getDate("created_date"));
	 * entity.setModifiedDate(rowSet.getDate("modified_date"));
	 * entity.setCreatedBy(rowSet.getString("created_by"));
	 * entity.setModifiedBy(rowSet.getString("modified_by"));
	 * entity.setDemographyId(rowSet.getLong("demography_id"));
	 * entity.setStateDemographyId(rowSet.getLong("state_demography_id"));
	 * entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
	 * entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
	 * entity.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
	 * entity.setEducationblockDemographyId(rowSet.getLong(
	 * "educationblock_demography_id"));
	 * entity.setSubDepartmentId(rowSet.getLong("sub_department_id"));
	 * entity.setCreatedById(rowSet.getLong("created_by_id"));
	 * 
	 * return entity; } };
	 */
//	private static final RowMapper<SchoolUniformOrder> UniformOrderROWMAPPER = new RowMapper<SchoolUniformOrder>() {
//		@Override
//		public SchoolUniformOrder mapRow(ResultSet rowSet, int rowNum) throws SQLException {
//			SchoolUniformOrder entity = new SchoolUniformOrder();
//
//			entity.setId(rowSet.getLong("id"));
//			entity.setOrderId(rowSet.getString("order_id"));
//			entity.setOrderDate(rowSet.getDate("order_date"));
//			entity.setSchCode(rowSet.getLong("sch_code"));
//			entity.setShgGroupCode(rowSet.getString("shg_group_code"));
//			entity.setSubDepartmentId(rowSet.getLong("sub_department_id"));
//			entity.setBoyStudentCount(rowSet.getLong("boy_student_count"));
//			entity.setGirlStudentCount(rowSet.getLong("girl_student_count"));
//			entity.setTotalCount(rowSet.getLong("total_count"));
//			entity.setTotalCount(rowSet.getLong("total_count"));
//			entity.setUnitPrice(rowSet.getBigDecimal("unit_price"));
//			entity.setSessionId(rowSet.getLong("session_id"));
//			entity.setDeliveredBy(rowSet.getLong("delivered_by"));
//			entity.setDeliveredQty(rowSet.getLong("delivered_qty"));
//			entity.setRejectedQty(rowSet.getLong("rejected_qty"));
//			entity.setDeliveryDate(rowSet.getDate("delivery_date"));
//			entity.setDeliveredByName(rowSet.getString("delivered_by_name"));
//			entity.setDeliveredByMobile(rowSet.getString("delivered_by_mobile"));
//			entity.setStitchedQty(rowSet.getLong("stitched_qty"));
//			entity.setReadyToDeliveredBy(rowSet.getLong("ready_to_delivered_by"));
//			entity.setReadyToDeliveredQty(rowSet.getLong("ready_to_delivered_qty"));
//			entity.setReadyToRejectedQty(rowSet.getLong("ready_to_rejected_qty"));
//			entity.setReadyToDeliveryDate(rowSet.getDate("ready_to_delivery_date"));
//			entity.setReadyToDeliveredByName(rowSet.getString("ready_to_delivered_by_name"));
//			entity.setReadyToDeliveredByMobile(rowSet.getString("ready_to_delivered_by_mobile"));
//
//			entity.setDispatchDate(rowSet.getDate("dispatch_date"));
//			entity.setOrderStatus(rowSet.getLong("order_status"));
//			entity.setPaidAmount(rowSet.getBigDecimal("paid_amount"));
//			entity.setPaymentAckDate(rowSet.getDate("payment_ack_date"));
//			entity.setPaymentDate(rowSet.getDate("payment_date"));
//			entity.setPaymentInitiateDate(rowSet.getDate("payment_initiate_date"));
//
//			entity.setDemographyId(rowSet.getLong("demography_id"));
//			entity.setStateDemographyId(rowSet.getLong("state_demography_id"));
//			entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
//			entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
//			entity.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
//			entity.setEducationblockDemographyId(rowSet.getLong("educationblock_demography_id"));
//
//			entity.setUserId(rowSet.getLong("user_id"));
//			entity.setCreatedBy(rowSet.getString("created_by"));
//			entity.setCreatedDate(rowSet.getDate("created_date"));
//			entity.setModifiedBy(rowSet.getString("modified_by"));
//			entity.setModifiedDate(rowSet.getDate("modified_date"));
//			entity.setSchoolName(rowSet.getString("school_name"));
//			entity.setShgName(rowSet.getString("shg_name"));
//			entity.setCreatedByName(rowSet.getString("created_by_name"));
//			entity.setCreatedByMobileno(rowSet.getString("created_by_mobileno"));
//
//			entity.setfPaymentInitiateDate(rowSet.getDate("f_payment_initiate_date"));
//			entity.setfPaymentDate(rowSet.getDate("f_payment_date"));
//			entity.setfPaymentAckDate(rowSet.getDate("f_payment_ack_date"));
//
//			entity.setIsUrban(rowSet.getLong("is_urban"));
//			entity.setTotalOrderQty(rowSet.getLong("total_order_qty"));
//			entity.setInitialReleaseAmount(rowSet.getBigDecimal("initial_release_amount"));
//			entity.setFinalReleaseAmount(rowSet.getBigDecimal("final_release_amount"));
//
//			entity.setAdvPmtSmsSent(rowSet.getLong("adv_pmt_sms_sent"));
//			entity.setFailCounter(rowSet.getInt("fail_counter"));
//			entity.setFileError(rowSet.getString("file_error"));
//			entity.setAdvancePaymentPer(rowSet.getBigDecimal("advance_payment_per"));
//			entity.setIntermediatePaymentPer(rowSet.getBigDecimal("intermediate_payment_per"));
//
//			entity.setIntermediatePaymentInitiateDate(rowSet.getDate("intermediate_payment_initiate_date"));
//			entity.setIntermediatePaymentDate(rowSet.getDate("intermediate_payment_date"));
//			entity.setIntermediatePaymentAckDate(rowSet.getDate("intermediate_payment_ack_date"));
//			entity.setIntermediateReleaseAmount(rowSet.getBigDecimal("intermediate_release_amount"));
//			entity.setIntermediatePaymentStatus(rowSet.getLong("intermediate_payment_status"));
//
//			entity.setAdvPmtAppByUserId(rowSet.getLong("adv_pmt_app_by_userid"));
//			entity.setAdvPmtAppByName(rowSet.getString("adv_pmt_app_by_name"));
//			entity.setAdvPmtAppByMobileNo(rowSet.getString("adv_pmt_app_by_mobileno"));
//
//			entity.setPmtOrdIssByUserId(rowSet.getLong("pmt_ord_iss_by_userid"));
//			entity.setPmtOrdIssByName(rowSet.getString("pmt_ord_iss_by_name"));
//			entity.setPmtOrdIssByMobileNo(rowSet.getString("pmt_ord_iss_by_mobileno"));
//
//			entity.setFinalReleaseAmount(rowSet.getBigDecimal("final_release_amount"));
//			entity.setfPaymentDate(rowSet.getDate("f_payment_date"));
//			entity.setfPaymentAckDate(rowSet.getDate("f_payment_ack_date"));
//			entity.setPayVendorId(rowSet.getString("pay_vendor_id"));
//
//			return entity;
//		}
//	};
	/*
	 * private static final RowMapper<UploadPDFResponseAdvancePaymentFlag>
	 * UpdatedPaymentStatusFlagROWMAPPER = new
	 * RowMapper<UploadPDFResponseAdvancePaymentFlag>() {
	 * 
	 * @Override public UploadPDFResponseAdvancePaymentFlag mapRow(ResultSet rowSet,
	 * int rowNum) throws SQLException { UploadPDFResponseAdvancePaymentFlag entity
	 * = new UploadPDFResponseAdvancePaymentFlag();
	 * 
	 * entity.setId(rowSet.getLong("id"));
	 * entity.setOrderId(rowSet.getString("order_id"));
	 * entity.setOrderDate(rowSet.getDate("order_date"));
	 * entity.setSchCode(rowSet.getLong("sch_code"));
	 * entity.setShgGroupCode(rowSet.getString("shg_group_code"));
	 * entity.setSubDepartmentId(rowSet.getLong("sub_department_id"));
	 * entity.setBoyStudentCount(rowSet.getLong("boy_student_count"));
	 * entity.setGirlStudentCount(rowSet.getLong("girl_student_count"));
	 * entity.setTotalCount(rowSet.getLong("total_count"));
	 * entity.setTotalCount(rowSet.getLong("total_count"));
	 * entity.setUnitPrice(rowSet.getBigDecimal("unit_price"));
	 * entity.setSessionId(rowSet.getLong("session_id"));
	 * entity.setDeliveredBy(rowSet.getLong("delivered_by"));
	 * entity.setDeliveredQty(rowSet.getLong("delivered_qty"));
	 * entity.setRejectedQty(rowSet.getLong("rejected_qty"));
	 * entity.setDeliveryDate(rowSet.getDate("delivery_date"));
	 * entity.setDeliveredByName(rowSet.getString("delivered_by_name"));
	 * entity.setDeliveredByMobile(rowSet.getString("delivered_by_mobile"));
	 * entity.setStitchedQty(rowSet.getLong("stitched_qty"));
	 * entity.setReadyToDeliveredBy(rowSet.getLong("ready_to_delivered_by"));
	 * entity.setReadyToDeliveredQty(rowSet.getLong("ready_to_delivered_qty"));
	 * entity.setReadyToRejectedQty(rowSet.getLong("ready_to_rejected_qty"));
	 * entity.setReadyToDeliveryDate(rowSet.getDate("ready_to_delivery_date"));
	 * entity.setReadyToDeliveredByName(rowSet.getString(
	 * "ready_to_delivered_by_name"));
	 * entity.setReadyToDeliveredByMobile(rowSet.getString(
	 * "ready_to_delivered_by_mobile"));
	 * 
	 * entity.setDispatchDate(rowSet.getDate("dispatch_date"));
	 * entity.setOrderStatus(rowSet.getLong("order_status"));
	 * entity.setPaidAmount(rowSet.getBigDecimal("paid_amount"));
	 * entity.setPaymentAckDate(rowSet.getDate("payment_ack_date"));
	 * entity.setPaymentDate(rowSet.getDate("payment_date"));
	 * entity.setPaymentInitiateDate(rowSet.getDate("payment_initiate_date"));
	 * 
	 * entity.setDemographyId(rowSet.getLong("demography_id"));
	 * entity.setStateDemographyId(rowSet.getLong("state_demography_id"));
	 * entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
	 * entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
	 * entity.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
	 * entity.setEducationblockDemographyId(rowSet.getLong(
	 * "educationblock_demography_id"));
	 * 
	 * entity.setUserId(rowSet.getLong("user_id"));
	 * entity.setCreatedBy(rowSet.getString("created_by"));
	 * entity.setCreatedDate(rowSet.getDate("created_date"));
	 * entity.setModifiedBy(rowSet.getString("modified_by"));
	 * entity.setModifiedDate(rowSet.getDate("modified_date"));
	 * entity.setSchoolName(rowSet.getString("school_name"));
	 * entity.setShgName(rowSet.getString("shg_name"));
	 * entity.setCreatedByName(rowSet.getString("created_by_name"));
	 * entity.setCreatedByMobileno(rowSet.getString("created_by_mobileno"));
	 * 
	 * entity.setfPaymentInitiateDate(rowSet.getDate("f_payment_initiate_date"));
	 * entity.setfPaymentDate(rowSet.getDate("f_payment_date"));
	 * entity.setfPaymentAckDate(rowSet.getDate("f_payment_ack_date"));
	 * 
	 * entity.setIsUrban(rowSet.getLong("is_urban"));
	 * entity.setTotalOrderQty(rowSet.getLong("total_order_qty"));
	 * entity.setInitialReleaseAmount(rowSet.getBigDecimal("initial_release_amount")
	 * );
	 * entity.setFinalReleaseAmount(rowSet.getBigDecimal("final_release_amount"));
	 * 
	 * entity.setAdvPmtSmsSent(rowSet.getLong("adv_pmt_sms_sent"));
	 * entity.setFailCounter(rowSet.getInt("fail_counter"));
	 * entity.setFileError(rowSet.getString("file_error"));
	 * entity.setAdvancePaymentPer(rowSet.getBigDecimal("advance_payment_per"));
	 * entity.setIntermediatePaymentPer(rowSet.getBigDecimal(
	 * "intermediate_payment_per"));
	 * 
	 * entity.setIntermediatePaymentInitiateDate(rowSet.getDate(
	 * "intermediate_payment_initiate_date"));
	 * entity.setIntermediatePaymentDate(rowSet.getDate("intermediate_payment_date")
	 * ); entity.setIntermediatePaymentAckDate(rowSet.getDate(
	 * "intermediate_payment_ack_date"));
	 * entity.setIntermediateReleaseAmount(rowSet.getBigDecimal(
	 * "intermediate_release_amount"));
	 * entity.setIntermediatePaymentStatus(rowSet.getLong(
	 * "intermediate_payment_status"));
	 * 
	 * entity.setAdvPmtAppByUserId(rowSet.getLong("adv_pmt_app_by_userid"));
	 * entity.setAdvPmtAppByName(rowSet.getString("adv_pmt_app_by_name"));
	 * entity.setAdvPmtAppByMobileNo(rowSet.getString("adv_pmt_app_by_mobileno"));
	 * 
	 * entity.setPmtOrdIssByUserId(rowSet.getLong("pmt_ord_iss_by_userid"));
	 * entity.setPmtOrdIssByName(rowSet.getString("pmt_ord_iss_by_name"));
	 * entity.setPmtOrdIssByMobileNo(rowSet.getString("pmt_ord_iss_by_mobileno"));
	 * 
	 * entity.setFinalReleaseAmount(rowSet.getBigDecimal("final_release_amount"));
	 * entity.setfPaymentDate(rowSet.getDate("f_payment_date"));
	 * entity.setfPaymentAckDate(rowSet.getDate("f_payment_ack_date")); //
	 * entity.setPayVendorId(rowSet.getString("pay_vendor_id"));
	 * entity.setFileName(rowSet.getString("file_name"));
	 * entity.setAdvancePaymentStatus(rowSet.getString("advance_payement_status"));
	 * entity.setIsPaymentByDistrict(rowSet.getInt("is_payment_by_district"));
	 * entity.setControllerFinanceStatus(rowSet.getString(
	 * "controller_finance_status"));
	 * entity.setCheckerRemark(rowSet.getString("checker_remark"));
	 * entity.setApproveRemark(rowSet.getString("approver_remark"));
	 * entity.setIsApprovedByFinance(rowSet.getString("is_approved_by_finance"));
	 * entity.setApproverFlag(rowSet.getBoolean("approver_flag"));
	 * 
	 * return entity; } };
	 */

	/*
	 * private static final RowMapper<SchoolUniformOrderDraft>
	 * UniformOrderDraftROWMAPPER = new RowMapper<SchoolUniformOrderDraft>() {
	 * 
	 * @Override public SchoolUniformOrderDraft mapRow(ResultSet rowSet, int rowNum)
	 * throws SQLException { SchoolUniformOrderDraft entity = new
	 * SchoolUniformOrderDraft();
	 * 
	 * entity.setId(rowSet.getLong("id"));
	 * entity.setOrderId(rowSet.getString("order_id"));
	 * entity.setOrderDate(rowSet.getDate("order_date"));
	 * entity.setSchCode(rowSet.getLong("sch_code"));
	 * entity.setShgGroupCode(rowSet.getString("shg_group_code"));
	 * entity.setSubDepartmentId(rowSet.getLong("sub_department_id"));
	 * entity.setBoyStudentCount(rowSet.getLong("boy_student_count"));
	 * entity.setGirlStudentCount(rowSet.getLong("girl_student_count"));
	 * entity.setTotalCount(rowSet.getLong("total_count"));
	 * entity.setTotalCount(rowSet.getLong("total_count"));
	 * entity.setUnitPrice(rowSet.getBigDecimal("unit_price"));
	 * 
	 * entity.setDeliveredBy(rowSet.getLong("delivered_by"));
	 * entity.setDeliveredQty(rowSet.getLong("delivered_qty"));
	 * entity.setRejectedQty(rowSet.getLong("rejected_qty"));
	 * entity.setDeliveryDate(rowSet.getDate("delivery_date"));
	 * entity.setDeliveredByName(rowSet.getString("delivered_by_name"));
	 * entity.setDeliveredByMobile(rowSet.getString("delivered_by_mobile"));
	 * entity.setStitchedQty(rowSet.getLong("stitched_qty"));
	 * entity.setReadyToDeliveredBy(rowSet.getLong("ready_to_delivered_by"));
	 * entity.setReadyToDeliveredQty(rowSet.getLong("ready_to_delivered_qty"));
	 * entity.setReadyToRejectedQty(rowSet.getLong("ready_to_rejected_qty"));
	 * entity.setReadyToDeliveryDate(rowSet.getDate("ready_to_delivery_date"));
	 * entity.setReadyToDeliveredByName(rowSet.getString(
	 * "ready_to_delivered_by_name"));
	 * entity.setReadyToDeliveredByMobile(rowSet.getString(
	 * "ready_to_delivered_by_mobile"));
	 * 
	 * entity.setDispatchDate(rowSet.getDate("dispatch_date"));
	 * entity.setOrderStatus(rowSet.getLong("order_status"));
	 * entity.setPaidAmount(rowSet.getBigDecimal("paid_amount"));
	 * entity.setPaymentAckDate(rowSet.getDate("payment_ack_date"));
	 * entity.setPaymentDate(rowSet.getDate("payment_date"));
	 * entity.setPaymentInitiateDate(rowSet.getDate("payment_initiate_date"));
	 * 
	 * entity.setDemographyId(rowSet.getLong("demography_id"));
	 * entity.setStateDemographyId(rowSet.getLong("state_demography_id"));
	 * entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
	 * entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
	 * entity.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
	 * entity.setEducationblockDemographyId(rowSet.getLong(
	 * "educationblock_demography_id"));
	 * 
	 * entity.setUserId(rowSet.getLong("user_id"));
	 * entity.setCreatedBy(rowSet.getString("created_by"));
	 * entity.setCreatedDate(rowSet.getDate("created_date"));
	 * entity.setModifiedBy(rowSet.getString("modified_by"));
	 * entity.setModifiedDate(rowSet.getDate("modified_date"));
	 * entity.setSchoolName(rowSet.getString("school_name"));
	 * entity.setShgName(rowSet.getString("shg_name"));
	 * entity.setCreatedByName(rowSet.getString("created_by_name"));
	 * entity.setCreatedByMobileno(rowSet.getString("created_by_mobileno"));
	 * 
	 * entity.setfPaymentInitiateDate(rowSet.getDate("f_payment_initiate_date"));
	 * entity.setfPaymentDate(rowSet.getDate("f_payment_date"));
	 * entity.setfPaymentAckDate(rowSet.getDate("f_payment_ack_date"));
	 * 
	 * entity.setIsUrban(rowSet.getLong("is_urban"));
	 * entity.setTotalOrderQty(rowSet.getLong("total_order_qty"));
	 * entity.setInitialReleaseAmount(rowSet.getBigDecimal("initial_release_amount")
	 * );
	 * entity.setFinalReleaseAmount(rowSet.getBigDecimal("final_release_amount"));
	 * 
	 * entity.setAdvPmtSmsSent(rowSet.getLong("adv_pmt_sms_sent"));
	 * entity.setFailCounter(rowSet.getInt("fail_counter"));
	 * entity.setFileError(rowSet.getString("file_error"));
	 * entity.setAdvancePaymentPer(rowSet.getBigDecimal("advance_payment_per"));
	 * entity.setIntermediatePaymentPer(rowSet.getBigDecimal(
	 * "intermediate_payment_per"));
	 * 
	 * entity.setIntermediatePaymentInitiateDate(rowSet.getDate(
	 * "intermediate_payment_initiate_date"));
	 * entity.setIntermediatePaymentDate(rowSet.getDate("intermediate_payment_date")
	 * ); entity.setIntermediatePaymentAckDate(rowSet.getDate(
	 * "intermediate_payment_ack_date"));
	 * entity.setIntermediateReleaseAmount(rowSet.getBigDecimal(
	 * "intermediate_release_amount"));
	 * entity.setIntermediatePaymentStatus(rowSet.getLong(
	 * "intermediate_payment_status"));
	 * 
	 * entity.setAdvPmtAppByUserId(rowSet.getLong("adv_pmt_app_by_userid"));
	 * entity.setAdvPmtAppByName(rowSet.getString("adv_pmt_app_by_name"));
	 * entity.setAdvPmtAppByMobileNo(rowSet.getString("adv_pmt_app_by_mobileno"));
	 * 
	 * entity.setPmtOrdIssByUserId(rowSet.getLong("pmt_ord_iss_by_userid"));
	 * entity.setPmtOrdIssByName(rowSet.getString("pmt_ord_iss_by_name"));
	 * entity.setPmtOrdIssByMobileNo(rowSet.getString("pmt_ord_iss_by_mobileno"));
	 * 
	 * entity.setFinalReleaseAmount(rowSet.getBigDecimal("final_release_amount"));
	 * entity.setfPaymentDate(rowSet.getDate("f_payment_date"));
	 * entity.setfPaymentAckDate(rowSet.getDate("f_payment_ack_date"));
	 * entity.setFileId(rowSet.getLong("file_id")); return entity; } };
	 */

	private static final RowMapper<SchoolOrderSizeDetail> UniformOrderSIZEROWMAPPER = new RowMapper<SchoolOrderSizeDetail>() {
		@Override
		public SchoolOrderSizeDetail mapRow(ResultSet rowSet, int rowNum) throws SQLException {
			SchoolOrderSizeDetail entity = new SchoolOrderSizeDetail();

			return entity;
		}
	};

	/*
	 * private static final RowMapper<SchoolOrderClassDetail>
	 * UniformOrderCLASSROWMAPPER = new RowMapper<SchoolOrderClassDetail>() {
	 * 
	 * @Override public SchoolOrderClassDetail mapRow(ResultSet rowSet, int rowNum)
	 * throws SQLException { SchoolOrderClassDetail entity = new
	 * SchoolOrderClassDetail();
	 * 
	 * return entity; } };
	 */

	/*
	 * @Override public int getOrderInformationCounts(Pageable pageable, ProfileBean
	 * userProfileBean, List<DemographyBean> demographyBeanList, Map<String, String>
	 * requestMap) { int rowCounts = 0; String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && !orderstatus.equals("")) { compQuery += " AND A.order_status = " +
	 * orderstatus; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0 "; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * String paymentType = requestMap.get("paymentType"); if (paymentType != null
	 * && !paymentType.equals("") && paymentType.equals("Advance")) { compQuery +=
	 * " AND A.order_status = " + Constants.ORDER_STATUS_WORK_ORDER_PLACED; } else
	 * if (paymentType != null && !paymentType.equals("") &&
	 * paymentType.equals("Intermediate")) { compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +
	 * " and intermediate_payment_per > 0 and A.intermediate_payment_status='" +
	 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED + "' "; } else if (paymentType
	 * != null && !paymentType.equals("") && paymentType.equals("Final")) {
	 * compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery + "    ";
	 * // ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng String
	 * payVendorId = requestMap.get("payVendorId"); if (payVendorId != null &&
	 * !payVendorId.equals("") && payVendorId.equals("1")) {
	 * 
	 * sql = "SELECT COUNT(1) as cnt " + " FROM tbl_school_uniform_order  AS A  " +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id " + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id  "
	 * + " LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code " +
	 * " LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code " +
	 * compQuery + " AND  " + "        CASE sub_department_id " +
	 * "        WHEN 2 THEN sr.pay_vendor_id !='' " +
	 * "        WHEN 3 THEN su.pay_vendor_id  !='' " +
	 * "        ELSE ''  END  ORDER BY A.id DESC ";
	 * 
	 * } else {
	 * 
	 * sql = "SELECT COUNT(1) as cnt FROM " + Constants.tbl_school_uniform_order +
	 * "  AS A " + " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id" + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id "
	 * + compQuery + "  ORDER BY A.id DESC "; }
	 * 
	 * String projectedAdvancePayment = requestMap.get("projectedAdvancePayment");
	 * 
	 * if (projectedAdvancePayment != null &&
	 * projectedAdvancePayment.equals("Issued")) {
	 * 
	 * sql = "SELECT COUNT(1) as cnt " + " FROM tbl_school_uniform_order  AS A  " +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id " + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id  "
	 * + " LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code " +
	 * " JOIN projected_advance_payment_pfms_2023_24 as pap on pap.shg_group_code=A.shg_group_code"
	 * + " LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code " +
	 * compQuery + " AND  " + "        CASE sub_department_id " +
	 * "        WHEN 2 THEN sr.pay_vendor_id !='' " +
	 * "        WHEN 3 THEN su.pay_vendor_id  !='' " +
	 * "        ELSE ''  END  ORDER BY A.id DESC ";
	 * 
	 * } if (projectedAdvancePayment != null &&
	 * projectedAdvancePayment.equals("notIssued")) { sql =
	 * "SELECT COUNT(A.shg_group_code)\r\n" + "FROM (\r\n" +
	 * "    SELECT order_id,shg_group_code,demography_id,district_demography_id,session_id\r\n"
	 * + "    FROM tbl_school_uniform_order\r\n" + ") A\r\n" + "LEFT JOIN (\r\n" +
	 * "    SELECT DISTINCT shg_group_code\r\n" +
	 * "    FROM projected_advance_payment_pfms_2023_24\r\n" + ") pap\r\n" +
	 * "ON A.shg_group_code = pap.shg_group_code\r\n" +
	 * "LEFT JOIN demography AS B ON B.demographyid = A.demography_id  \r\n" +
	 * "LEFT JOIN demography AS D ON D.demographyid = A.district_demography_id   \r\n"
	 * + "LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code  \r\n"
	 * + "LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code \r\n" +
	 * compQuery + " and pap.shg_group_code IS NULL";
	 * 
	 * }
	 * 
	 * logger.debug("Fetch order details count SQL- " + sql); try { // entityList =
	 * jdbcTemplate.query(sql); rowCounts = jdbcTemplate.queryForObject(sql,
	 * Integer.class); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return rowCounts; }
	 */
	/*
	 * @Override public int getOrderCancelCounts(Pageable pageable, ProfileBean
	 * userProfileBean, List<DemographyBean> demographyBeanList, Map<String, String>
	 * requestMap) { int rowCounts = 0; String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && orderstatus.equals("")) { compQuery += " AND A.order_status = 1" +
	 * orderstatus; } else if (orderstatus != null && orderstatus.equals("1")) {
	 * compQuery += " AND A.order_status = 1"; } else if (orderstatus != null &&
	 * orderstatus.equals("3")) { compQuery += " AND A.order_status = 3"; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0 "; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery + "    ";
	 * 
	 * // ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng
	 * 
	 * String sql = "";
	 * 
	 * if (orderstatus.equals("3")) { sql =
	 * "SELECT COUNT(1) FROM tbl_school_uniform_order as A" + compQuery +
	 * " AND A.delivered_qty = 0 AND A.district_demography_id IN (34, 52, 32, 61)";
	 * } else { sql = "SELECT COUNT(1) AS cnt FROM " +
	 * Constants.tbl_school_uniform_order + " AS A " + "LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id " +
	 * "LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * " ORDER BY A.id DESC"; }
	 * 
	 * logger.debug("Fetch order details count SQL- " + sql); try { // entityList =
	 * jdbcTemplate.query(sql); rowCounts = jdbcTemplate.queryForObject(sql,
	 * Integer.class); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return rowCounts; }
	 */
	/*
	 * @Override public int getOrderDraftInformationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) { int rowCounts = 0; String compQuery =
	 * " WHERE 1 ";
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && !orderstatus.equals("")) { compQuery += " AND A.order_status = " +
	 * orderstatus; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0 "; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * String paymentType = requestMap.get("paymentType"); if (paymentType != null
	 * && !paymentType.equals("") && paymentType.equals("Advance")) { compQuery +=
	 * " AND A.order_status = " + Constants.ORDER_STATUS_WORK_ORDER_PLACED; } else
	 * if (paymentType != null && !paymentType.equals("") &&
	 * paymentType.equals("Intermediate")) { compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +
	 * " and intermediate_payment_per > 0 and A.intermediate_payment_status='" +
	 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED + "' "; } else if (paymentType
	 * != null && !paymentType.equals("") && paymentType.equals("Final")) {
	 * compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_school_uniform_order_draft + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery + "    ";
	 * // ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng
	 * logger.debug("Fetch order details count SQL- " + sql); try { // entityList =
	 * jdbcTemplate.query(sql); rowCounts = jdbcTemplate.queryForObject(sql,
	 * Integer.class); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return rowCounts; }
	 */

	/*
	 * @Override public List<SchoolUniformOrderBean> getOrderInformation(Pageable
	 * pageable, ProfileBean userProfileBean, List<DemographyBean>
	 * demographyBeanList, Map<String, String> requestMap) { int size =
	 * pageable.getPageSize(); int page = pageable.getPageNumber(); int offset =
	 * (page == 0) ? page : ((size * page) - 1); Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize());
	 * 
	 * String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && !orderstatus.equals("")) { compQuery += " AND A.order_status = " +
	 * orderstatus; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0"; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * String paymentType = requestMap.get("paymentType"); if (paymentType != null
	 * && !paymentType.equals("") && paymentType.equals("Advance")) { compQuery +=
	 * " AND A.order_status = " + Constants.ORDER_STATUS_WORK_ORDER_PLACED; } else
	 * if (paymentType != null && !paymentType.equals("") &&
	 * paymentType.equals("Intermediate")) { compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +
	 * " and intermediate_payment_per > 0 and A.intermediate_payment_status='" +
	 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED + "' "; } else if (paymentType
	 * != null && !paymentType.equals("") && paymentType.equals("Final")) {
	 * compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * 
	 * String sql = "SELECT "+ TBL_COLUNM_TBL_UNIFORM_ORDER +" FROM " +
	 * Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id "+ compQuery +
	 * "  ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng DESC LIMIT ?,? "
	 * ;
	 * 
	 * 
	 * String payVendorId = requestMap.get("payVendorId"); String sql = ""; if
	 * (payVendorId != null && !payVendorId.equals("") && payVendorId.equals("1")) {
	 * 
	 * sql = "SELECT  " + TBL_COLUNM_TBL_UNIFORM_ORDER +
	 * " ,CASE sub_department_id\r\n" + "        WHEN 2 THEN sr.pay_vendor_id " +
	 * "        WHEN 3 THEN su.pay_vendor_id " + "        ELSE '' " +
	 * " END pay_vendor_id " + " FROM tbl_school_uniform_order  AS A  " +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id " + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id  "
	 * + " LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code " +
	 * " LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code " +
	 * compQuery + " AND " + "    CASE sub_department_id\r\n" +
	 * " WHEN 2 THEN sr.pay_vendor_id !=''  " +
	 * " WHEN 3 THEN su.pay_vendor_id  !='' " +
	 * " ELSE ''  END  ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * } else {
	 * 
	 * sql = "SELECT " + TBL_COLUNM_TBL_UNIFORM_ORDER + ",'' AS pay_vendor_id FROM "
	 * + Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * "  ORDER BY A.id DESC LIMIT ?,? "; } String projectedAdvancePayment =
	 * requestMap.get("projectedAdvancePayment");
	 * 
	 * if (projectedAdvancePayment != null &&
	 * projectedAdvancePayment.equals("Issued")) { sql = "SELECT  " +
	 * TBL_COLUNM_TBL_UNIFORM_ORDER + " ,CASE sub_department_id\r\n" +
	 * "        WHEN 2 THEN sr.pay_vendor_id " +
	 * "        WHEN 3 THEN su.pay_vendor_id " + "        ELSE '' " +
	 * " END pay_vendor_id " + " FROM tbl_school_uniform_order  AS A  " +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id " + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id  "
	 * + " LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code " +
	 * " LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code " +
	 * "JOIN projected_advance_payment_pfms_2023_24 as pap on pap.shg_group_code=A.shg_group_code"
	 * + compQuery + " AND " + "    CASE sub_department_id\r\n" +
	 * " WHEN 2 THEN sr.pay_vendor_id !=''  " +
	 * " WHEN 3 THEN su.pay_vendor_id  !='' " +
	 * " ELSE ''  END  ORDER BY A.id DESC LIMIT ?,? "; } if (projectedAdvancePayment
	 * != null && projectedAdvancePayment.equals("notIssued")) { sql =
	 * "SELECT A.id,A.order_id,A.order_date,A.sch_code,A.sub_department_id,A.shg_group_code,A.demography_id,A.state_demography_id,A.district_demography_id,A.block_demography_id,A.localbody_demography_id,A.educationblock_demography_id,A.user_id,A.order_status,A.boy_student_count,A.girl_student_count,A.total_count,A.unit_price,A.dispatch_date,A.payment_initiate_date,A.created_date,A.created_by,A.modified_date,A.modified_by,A.delivery_date,A.payment_date,A.payment_ack_date,A.delivered_qty,A.delivered_by,A.paid_amount,A.school_name,A.shg_name,A.created_by_name,A.created_by_mobileno,A.rejected_qty,A.f_payment_initiate_date,A.f_payment_date,A.f_payment_ack_date,A.stitched_qty,A.delivered_by_name,A.delivered_by_mobile,A.ready_to_delivery_date,A.ready_to_delivered_qty,A.ready_to_rejected_qty,A.ready_to_delivered_by,A.ready_to_delivered_by_name,A.ready_to_delivered_by_mobile,A.file_id,A.is_urban,A.total_order_qty,A.initial_release_amount,A.final_release_amount,A.adv_pmt_sms_sent,A.fail_counter,A.file_error,A.advance_payment_per,A.intermediate_payment_per,A.intermediate_payment_initiate_date,A.intermediate_payment_date,A.intermediate_payment_ack_date,A.intermediate_release_amount,A.intermediate_payment_status,A.adv_pmt_app_by_userid,A.adv_pmt_app_by_name,A.adv_pmt_app_by_mobileno,A.pmt_ord_iss_by_userid,A.pmt_ord_iss_by_name,A.pmt_ord_iss_by_mobileno,A.session_id ,CASE sub_department_id WHEN 2 THEN sr.pay_vendor_id WHEN 3 THEN su.pay_vendor_id    ELSE ''  END pay_vendor_id  \r\n"
	 * + "FROM (\r\n" +
	 * "SELECT id,order_id,order_date,sch_code,sub_department_id,shg_group_code,demography_id,state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,user_id,order_status,boy_student_count,girl_student_count,total_count,unit_price,dispatch_date,payment_initiate_date,created_date,created_by,modified_date,modified_by,delivery_date,payment_date,payment_ack_date,delivered_qty,delivered_by,paid_amount,school_name,shg_name,created_by_name,created_by_mobileno,rejected_qty,f_payment_initiate_date,f_payment_date,f_payment_ack_date,stitched_qty,delivered_by_name,delivered_by_mobile,ready_to_delivery_date,ready_to_delivered_qty,ready_to_rejected_qty,ready_to_delivered_by,ready_to_delivered_by_name,ready_to_delivered_by_mobile,file_id,is_urban,total_order_qty,initial_release_amount,final_release_amount,adv_pmt_sms_sent,fail_counter,file_error,advance_payment_per,intermediate_payment_per,intermediate_payment_initiate_date,intermediate_payment_date,intermediate_payment_ack_date,intermediate_release_amount,intermediate_payment_status,adv_pmt_app_by_userid,adv_pmt_app_by_name,adv_pmt_app_by_mobileno,pmt_ord_iss_by_userid,pmt_ord_iss_by_name,pmt_ord_iss_by_mobileno,session_id \r\n"
	 * + "FROM tbl_school_uniform_order \r\n" + ") A \r\n" + "LEFT JOIN (\r\n" +
	 * "    SELECT DISTINCT shg_group_code\r\n" +
	 * "    FROM projected_advance_payment_pfms_2023_24\r\n" + ") pap\r\n" +
	 * "ON A.shg_group_code = pap.shg_group_code  \r\n" +
	 * "LEFT JOIN demography AS B ON B.demographyid = A.demography_id  \r\n" +
	 * "LEFT JOIN demography AS D ON D.demographyid = A.district_demography_id   \r\n"
	 * + "LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code  \r\n"
	 * + "LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code \r\n"
	 * 
	 * + compQuery +
	 * " and  pap.shg_group_code IS NULL ORDER BY A.id DESC LIMIT ?,? "; }
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Uniform Order SQL- " + sql);
	 * 
	 * List<SchoolUniformOrderBean> list = new ArrayList<SchoolUniformOrderBean>();
	 * List<SchoolUniformOrder> entityList = new ArrayList<SchoolUniformOrder>();
	 * try { entityList = jdbcTemplate.query(sql, new Object[] { offset, size },
	 * UniformOrderROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } String
	 * isPermissionToMarkAsDelivered = "N"; String isPermissionToGenerateFile = "N";
	 * String isPermissionToMarkDeliveredQtyBRC = "N";
	 * 
	 * for (SchoolUniformOrder row : entityList) { isPermissionToMarkAsDelivered =
	 * "N"; isPermissionToGenerateFile = "N"; isPermissionToMarkDeliveredQtyBRC =
	 * "N"; SchoolUniformOrderBean bean =
	 * convertService.convertSchoolUniformOrderEntityToBean(row);
	 * 
	 * if (null != row.getIntermediateReleaseAmount() &&
	 * row.getIntermediateReleaseAmount().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); } else
	 * { if (row.getIntermediatePaymentPer().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) { bean.setIntermediateReleaseAmount(new
	 * BigDecimal(row.getTotalOrderQty()).multiply(
	 * row.getUnitPrice().multiply(row.getIntermediatePaymentPer().divide(new
	 * BigDecimal(100))))); } else {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); }
	 * 
	 * }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToMarkAsDelivered = "N"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; } // isPermissionToMarkDeliveredQtyBRC if
	 * (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK ||
	 * parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT ||
	 * parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_LOCALBODY))) { isPermissionToMarkDeliveredQtyBRC
	 * = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * 
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) ||
	 * userProfileBean.getUser().getUsername().equalsIgnoreCase(
	 * "srlm_controllerfinance") && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * // retry payment code String isPermissionToRetryFailedPayment = "N"; String
	 * isSRLM = "N"; if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM) &&
	 * userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi")
	 * && parentDemography != null && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))) {
	 * isPermissionToRetryFailedPayment = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToMarkAsDelivered = "N"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)
	 * 
	 * && parentDemography != null &&
	 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() .longValue()
	 * == Constants.DEMOGRAPHY_TYPEID_DISTRICT) && (null !=
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission() &&
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission().
	 * equalsIgnoreCase("Y")) ||
	 * (userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi"))
	 * ) { isPermissionToRetryFailedPayment = "Y"; isPermissionToMarkAsDelivered =
	 * "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) {
	 * 
	 * isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography !=
	 * null) { isSRLM = "Y"; } bean.setIsSRLM(isSRLM);
	 * bean.setIsPermissionToRetryFailedPayment(isPermissionToRetryFailedPayment);
	 * // end retry payment code
	 * bean.setIsPermissionToMarkAsDelivered(isPermissionToMarkAsDelivered);
	 * bean.setIsPermissionToGenerateFile(isPermissionToGenerateFile);
	 * bean.setIsPermissionToMarkDeliveredQtyBRC(isPermissionToMarkDeliveredQtyBRC);
	 * index = index + 1; bean.setIndex(index); list.add(bean); } return list; }
	 */

	/*
	 * @Override public List<SchoolUniformOrderBean> getOrderCancel(Pageable
	 * pageable, ProfileBean userProfileBean, List<DemographyBean>
	 * demographyBeanList, Map<String, String> requestMap) { int size =
	 * pageable.getPageSize(); int page = pageable.getPageNumber(); int offset =
	 * (page == 0) ? page : ((size * page) - 1); Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize());
	 * 
	 * String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && orderstatus.equals("")) { compQuery += " AND A.order_status = 1" +
	 * orderstatus; } else if (orderstatus != null && orderstatus.equals("1")) {
	 * compQuery += " AND A.order_status = 1"; } else if (orderstatus != null &&
	 * orderstatus.equals("3")) { compQuery += " AND A.order_status = 3"; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0"; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * 
	 * String sql = "SELECT "+ TBL_COLUNM_TBL_UNIFORM_ORDER +" FROM " +
	 * Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id "+ compQuery +
	 * "  ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng DESC LIMIT ?,? "
	 * ;
	 * 
	 * 
	 * String sql = ""; if (orderstatus.equals("3")) { sql =
	 * "SELECT  A.id,A.order_id,A.order_date,A.sch_code,A.sub_department_id,A.shg_group_code,A.demography_id,A.state_demography_id,A.district_demography_id,A.block_demography_id,A.localbody_demography_id,A.educationblock_demography_id,A.user_id,A.order_status,A.boy_student_count,A.girl_student_count,A.total_count,A.unit_price,A.dispatch_date,A.payment_initiate_date,A.created_date,A.created_by,A.modified_date,A.modified_by,A.delivery_date,A.payment_date,A.payment_ack_date,A.delivered_qty,A.delivered_by,A.paid_amount,A.school_name,A.shg_name,A.created_by_name,A.created_by_mobileno,A.rejected_qty,A.f_payment_initiate_date,A.f_payment_date,A.f_payment_ack_date,A.stitched_qty,A.delivered_by_name,A.delivered_by_mobile,A.ready_to_delivery_date,A.ready_to_delivered_qty,A.ready_to_rejected_qty,A.ready_to_delivered_by,A.ready_to_delivered_by_name,A.ready_to_delivered_by_mobile,A.file_id\r\n"
	 * +
	 * ",A.is_urban,A.total_order_qty,A.initial_release_amount,A.final_release_amount,A.adv_pmt_sms_sent,A.fail_counter,A.file_error,A.advance_payment_per,A.intermediate_payment_per,A.intermediate_payment_initiate_date,A.intermediate_payment_date,A.intermediate_payment_ack_date,A.intermediate_release_amount,A.intermediate_payment_status,A.adv_pmt_app_by_userid,A.adv_pmt_app_by_name,A.adv_pmt_app_by_mobileno,A.pmt_ord_iss_by_userid,A.pmt_ord_iss_by_name,A.pmt_ord_iss_by_mobileno,A.session_id ,CASE sub_department_id\r\n"
	 * +
	 * " WHEN 2 THEN sr.pay_vendor_id   WHEN 3 THEN su.pay_vendor_id ELSE ''  END pay_vendor_id  FROM tbl_school_uniform_order  AS A   LEFT JOIN demography AS B ON B.demographyid = A.demography_id  LEFT JOIN demography AS D ON D.demographyid = A.district_demography_id   LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code  LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code"
	 * + compQuery +
	 * " AND sub_department_id  AND A.delivered_qty = 0 AND A.district_demography_id IN (34, 52, 32, 61)\r\n"
	 * + "  ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * } else {
	 * 
	 * sql =
	 * "SELECT  A.id,A.order_id,A.order_date,A.sch_code,A.sub_department_id,A.shg_group_code,A.demography_id,A.state_demography_id,A.district_demography_id,A.block_demography_id,A.localbody_demography_id,A.educationblock_demography_id,A.user_id,A.order_status,A.boy_student_count,A.girl_student_count,A.total_count,A.unit_price,A.dispatch_date,A.payment_initiate_date,A.created_date,A.created_by,A.modified_date,A.modified_by,A.delivery_date,A.payment_date,A.payment_ack_date,A.delivered_qty,A.delivered_by,A.paid_amount,A.school_name,A.shg_name,A.created_by_name,A.created_by_mobileno,A.rejected_qty,A.f_payment_initiate_date,A.f_payment_date,A.f_payment_ack_date,A.stitched_qty,A.delivered_by_name,A.delivered_by_mobile,A.ready_to_delivery_date,A.ready_to_delivered_qty,A.ready_to_rejected_qty,A.ready_to_delivered_by,A.ready_to_delivered_by_name,A.ready_to_delivered_by_mobile,A.file_id\r\n"
	 * +
	 * ",A.is_urban,A.total_order_qty,A.initial_release_amount,A.final_release_amount,A.adv_pmt_sms_sent,A.fail_counter,A.file_error,A.advance_payment_per,A.intermediate_payment_per,A.intermediate_payment_initiate_date,A.intermediate_payment_date,A.intermediate_payment_ack_date,A.intermediate_release_amount,A.intermediate_payment_status,A.adv_pmt_app_by_userid,A.adv_pmt_app_by_name,A.adv_pmt_app_by_mobileno,A.pmt_ord_iss_by_userid,A.pmt_ord_iss_by_name,A.pmt_ord_iss_by_mobileno,A.session_id ,CASE sub_department_id\r\n"
	 * +
	 * " WHEN 2 THEN sr.pay_vendor_id   WHEN 3 THEN su.pay_vendor_id ELSE ''  END pay_vendor_id  FROM tbl_school_uniform_order  AS A   LEFT JOIN demography AS B ON B.demographyid = A.demography_id  LEFT JOIN demography AS D ON D.demographyid = A.district_demography_id   LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code  LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code"
	 * + compQuery + " AND sub_department_id\r\n" +
	 * "  ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * }
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Uniform Order SQL- " + sql);
	 * 
	 * List<SchoolUniformOrderBean> list = new ArrayList<SchoolUniformOrderBean>();
	 * List<SchoolUniformOrder> entityList = new ArrayList<SchoolUniformOrder>();
	 * try { entityList = jdbcTemplate.query(sql, new Object[] { offset, size },
	 * UniformOrderROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } String
	 * isPermissionToMarkAsDelivered = "N"; String isPermissionToGenerateFile = "N";
	 * 
	 * for (SchoolUniformOrder row : entityList) { isPermissionToMarkAsDelivered =
	 * "N"; isPermissionToGenerateFile = "N"; SchoolUniformOrderBean bean =
	 * convertService.convertSchoolUniformOrderEntityToBean(row);
	 * 
	 * if (null != row.getIntermediateReleaseAmount() &&
	 * row.getIntermediateReleaseAmount().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); } else
	 * { if (row.getIntermediatePaymentPer().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) { bean.setIntermediateReleaseAmount(new
	 * BigDecimal(row.getTotalOrderQty()).multiply(
	 * row.getUnitPrice().multiply(row.getIntermediatePaymentPer().divide(new
	 * BigDecimal(100))))); } else {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); }
	 * 
	 * }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToMarkAsDelivered = "N"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) || (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_PAYMENT_FILE_SIGNED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * 
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) ||
	 * userProfileBean.getUser().getUsername().equalsIgnoreCase(
	 * "srlm_controllerfinance") && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * // retry payment code String isPermissionToRetryFailedPayment = "N"; String
	 * isSRLM = "N"; if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM) &&
	 * userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi")
	 * && parentDemography != null && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))) {
	 * isPermissionToRetryFailedPayment = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToMarkAsDelivered = "N"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)
	 * 
	 * && parentDemography != null &&
	 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() .longValue()
	 * == Constants.DEMOGRAPHY_TYPEID_DISTRICT) && (null !=
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission() &&
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission().
	 * equalsIgnoreCase("Y")) ||
	 * (userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi"))
	 * ) { isPermissionToRetryFailedPayment = "Y"; isPermissionToMarkAsDelivered =
	 * "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) {
	 * 
	 * isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography !=
	 * null) { isSRLM = "Y"; } bean.setIsSRLM(isSRLM);
	 * bean.setIsPermissionToRetryFailedPayment(isPermissionToRetryFailedPayment);
	 * // end retry payment code
	 * bean.setIsPermissionToMarkAsDelivered(isPermissionToMarkAsDelivered);
	 * bean.setIsPermissionToGenerateFile(isPermissionToGenerateFile); index = index
	 * + 1; bean.setIndex(index); list.add(bean); } return list; }
	 */

	/*
	 * @Override public List<SchoolUniformOrderBean>
	 * getOrderDraftInformation(Pageable pageable, ProfileBean userProfileBean,
	 * List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {
	 * int size = pageable.getPageSize(); int page = pageable.getPageNumber(); int
	 * offset = (page == 0) ? page : ((size * page) - 1); Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize());
	 * 
	 * String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && !orderstatus.equals("")) { compQuery += " AND A.order_status = " +
	 * orderstatus; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0"; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * String paymentType = requestMap.get("paymentType"); if (paymentType != null
	 * && !paymentType.equals("") && paymentType.equals("Advance")) { compQuery +=
	 * " AND A.order_status = " + Constants.ORDER_STATUS_WORK_ORDER_PLACED; } else
	 * if (paymentType != null && !paymentType.equals("") &&
	 * paymentType.equals("Intermediate")) { compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +
	 * " and intermediate_payment_per > 0 and A.intermediate_payment_status='" +
	 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED + "' "; } else if (paymentType
	 * != null && !paymentType.equals("") && paymentType.equals("Final")) {
	 * compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * 
	 * String sql = "SELECT "+ TBL_COLUNM_TBL_UNIFORM_ORDER +" FROM " +
	 * Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id "+ compQuery +
	 * "  ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng DESC LIMIT ?,? "
	 * ;
	 * 
	 * 
	 * String sql = "SELECT " + TBL_COLUNM_TBL_UNIFORM_ORDER + " FROM " +
	 * Constants.tbl_school_uniform_order_draft + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * "  ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Uniform Order SQL- " + sql);
	 * 
	 * List<SchoolUniformOrderBean> list = new ArrayList<SchoolUniformOrderBean>();
	 * List<SchoolUniformOrderDraft> entityList = new
	 * ArrayList<SchoolUniformOrderDraft>(); try { entityList =
	 * jdbcTemplate.query(sql, new Object[] { offset, size },
	 * UniformOrderDraftROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * for (SchoolUniformOrderDraft row : entityList) { SchoolUniformOrderBean bean
	 * = convertService.convertSchoolUniformOrderDraftEntityToBean(row);
	 * 
	 * index = index + 1; bean.setIndex(index); list.add(bean); } return list; }
	 */

	/*
	 * @Override public int getPaymentFileInformationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) { int rowCounts = 0; String compQuery =
	 * " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * // DemographyBean parentDemography = //
	 * CommonData.getInstance().demography.get(userProfileBean.getOffice().
	 * getDemography().getDemoGraphyId()); // compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) { if
	 * ((parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE)) { compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography); } else { // compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography); compQuery +=
	 * " AND  A.created_by_id=" + userProfileBean.getUser().getId(); } }
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.id like  '%" +
	 * searchBoxVal.trim() + "%' OR A.file_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.res_file_name like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String orderstatus = requestMap.get("status"); if (orderstatus != null &&
	 * !orderstatus.equals("")) { compQuery += " AND A.file_status = " +
	 * orderstatus; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * 
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " + Constants.tbl_sbi_file_master +
	 * "  AS A " + " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id" + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id "
	 * + compQuery + "  ORDER BY D.demography_name_eng, B.demography_name_eng  ";
	 * logger.debug("Fetch order details count SQL- " + sql); try { // entityList =
	 * jdbcTemplate.query(sql); rowCounts = jdbcTemplate.queryForObject(sql,
	 * Integer.class); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return rowCounts; }
	 */
	/*
	 * @Override public int getPaymentFiledetailsByIdCounts(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap, Long fileId) { int rowCounts = 0; String
	 * compQuery = " WHERE file_id= " + fileId;
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * // DemographyBean parentDemography = //
	 * CommonData.getInstance().demography.get(userProfileBean.getOffice().
	 * getDemography().getDemoGraphyId()); // compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * // DemographyBean parentDemography = //
	 * CommonData.getInstance().demography.get(userProfileBean.getOffice().
	 * getDemography().getDemoGraphyId());
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { // compQuery +=
	 * " AND( A.shg_group_code like '%"+ searchBoxVal.trim() +"%' ) "; compQuery +=
	 * " AND ( A.order_id like  '%" + searchBoxVal.trim() +
	 * "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String orderstatus = requestMap.get("status"); if (orderstatus != null &&
	 * !orderstatus.equals("")) { compQuery += " AND A.file_status = " +
	 * orderstatus; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " + Constants.tbl_sbi_file_detail +
	 * "  AS A " + " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id" + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id "
	 * + " LEFT JOIN " + "mst_sub_department" +
	 * " AS C ON C.sub_department_id = A.sub_department_id " + compQuery +
	 * "  ORDER BY D.demography_name_eng, B.demography_name_eng  ";
	 * logger.debug("Fetch order details count SQL- " + sql); try { // entityList =
	 * jdbcTemplate.query(sql); rowCounts = jdbcTemplate.queryForObject(sql,
	 * Integer.class); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return rowCounts; }
	 */
	/*
	 * @Override public List<SBIFileMasterBean> getPaymentFileInformation(Pageable
	 * pageable, ProfileBean userProfileBean, List<DemographyBean>
	 * demographyBeanList, Map<String, String> requestMap) { int size =
	 * pageable.getPageSize(); int page = pageable.getPageNumber(); int offset =
	 * (page == 0) ? page : ((size * page) - 1); Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize());
	 * 
	 * String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * List<SBIFileMasterBean> list = new ArrayList<SBIFileMasterBean>(); //
	 * List<SBIFileMaster> entityList = new ArrayList<SBIFileMaster>();
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) { if
	 * ((parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE)) { compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography); } else { // compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography); compQuery +=
	 * " AND  A.created_by_id=" + userProfileBean.getUser().getId(); } }
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.id like  '%" +
	 * searchBoxVal.trim() + "%' OR A.file_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.res_file_name like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String orderstatus = requestMap.get("status"); if (orderstatus != null &&
	 * !orderstatus.equals("")) { compQuery += " AND A.file_status = " +
	 * orderstatus; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * 
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * 
	 * String sql = "SELECT " + TBL_SBI_FILE_MASTER + " FROM " +
	 * Constants.tbl_sbi_file_master + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " +
	 * "LEFT JOIN (SELECT file_id,COUNT(1) AS total_count_details,SUM(`credit_amount`) AS total_amount_details, SUM(CASE WHEN(file_detail_status='S00') THEN credit_amount ELSE 0 END ) AS success_txn_amount,  SUM(CASE WHEN(file_detail_status!='S00') THEN credit_amount ELSE 0 END ) AS failed_txn_amount,SUM(CASE WHEN(file_detail_status='S00') THEN 1 ELSE 0 END ) AS success_txn_count,  SUM(CASE WHEN(file_detail_status!='S00') THEN 1 ELSE 0 END ) AS failed_txn_count  FROM sbi_file_details WHERE 1 GROUP BY file_id) AS file_details ON   file_details.file_id = A.id"
	 * + compQuery + "   ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * // String sql =
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Uniform Order SQL- " + sql);
	 * 
	 * try { entityList = jdbcTemplate.query(sql, new Object[] { offset, size },
	 * SBI_FILE_MASTER_ROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * String isPermissionApprovePaymentFile = "N"; String
	 * isPermissionToDownloadPaymentFile = "N";
	 * 
	 * for (SBIFileMaster row : entityList) {
	 * 
	 * isPermissionApprovePaymentFile = "N"; isPermissionToDownloadPaymentFile =
	 * "N";
	 * 
	 * SBIFileMasterBean bean =
	 * convertService.convertSBIFileMasterEntityToBean(row);
	 * 
	 * if (userProfileBean != null && (bean.getFile_status().intValue() ==
	 * Constants.FILE_STATUS_PAYMENT_FILE_CREATED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) { isPermissionApprovePaymentFile = "Y";
	 * }
	 * 
	 * if (userProfileBean != null && (bean.getFile_status().intValue() >
	 * Constants.FILE_STATUS_PAYMENT_FILE_CREATED)) {
	 * isPermissionToDownloadPaymentFile = "Y"; }
	 * bean.setIsPermissionApprovePaymentFile(isPermissionApprovePaymentFile);
	 * bean.setIsPermissionToDownloadPaymentFile(isPermissionToDownloadPaymentFile);
	 * index = index + 1; bean.setIndex(index); list.add(bean); } return list; }
	 */

	/*
	 * @Override public List<SbiFileDetailBean>
	 * getPaymentFiledetailsByIdList(Pageable pageable, ProfileBean userProfileBean,
	 * List<DemographyBean> demographyBeanList, Map<String, String> requestMap, Long
	 * fileId) { int size = pageable.getPageSize(); int page =
	 * pageable.getPageNumber(); int offset = (page == 0) ? page : ((size * page) -
	 * 1); Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());
	 * 
	 * String compQuery = " WHERE file_id= " + fileId;
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { // compQuery +=
	 * " AND( A.shg_group_code like '%"+ searchBoxVal.trim() +"%' ) "; compQuery +=
	 * " AND( A.order_id like  '%" + searchBoxVal.trim() +
	 * "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String orderstatus = requestMap.get("status"); if (orderstatus != null &&
	 * !orderstatus.equals("")) { compQuery += " AND A.file_status = " +
	 * orderstatus; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sql = "SELECT " + TBL_SBI_FILE_DETAIL + " FROM " +
	 * Constants.tbl_sbi_file_detail + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + " LEFT JOIN " +
	 * "mst_sub_department" + " AS C ON C.sub_department_id = A.sub_department_id "
	 * + compQuery + "   ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Uniform Order SQL- " + sql);
	 * 
	 * List<SbiFileDetailBean> list = new ArrayList<SbiFileDetailBean>();
	 * List<SbiFileDetails> entityList = new ArrayList<SbiFileDetails>(); try {
	 * entityList = jdbcTemplate.query(sql, new Object[] { offset, size },
	 * SBI_FILE_DETAIL_ROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * // String isPermissionApprovePaymentFile = "N"; // String
	 * isPermissionToDownloadPaymentFile= "N";
	 * 
	 * for (SbiFileDetails row : entityList) {
	 * 
	 * // isPermissionApprovePaymentFile = "N"; //
	 * isPermissionToDownloadPaymentFile= "N";
	 * 
	 * SbiFileDetailBean bean =
	 * convertService.convertSbiFileDetailsBeanEntityToBean(row);
	 * 
	 * // bean.setIsPermissionApprovePaymentFile(isPermissionApprovePaymentFile); //
	 * bean.setIsPermissionToDownloadPaymentFile(isPermissionToDownloadPaymentFile);
	 * index = index + 1; bean.setIndex(index); list.add(bean); } return list; }
	 */
	/*
	 * @Override public int getPaymentDetailsCounts(Pageable pageable, ProfileBean
	 * userProfileBean, List<DemographyBean> demographyBeanList, Map<String, String>
	 * requestMap) { int rowCounts = 0; String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.file_id like  '%" +
	 * searchBoxVal.trim() + "%' OR A.file_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.res_file_name like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String orderstatus = requestMap.get("status"); if (orderstatus != null &&
	 * !orderstatus.equals("")) { compQuery += " AND A.file_status = " +
	 * orderstatus; }
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " + Constants.tbl_sbi_file_detail +
	 * "  AS A " + " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id" + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id "
	 * + compQuery + "  ORDER BY D.demography_name_eng, B.demography_name_eng  ";
	 * logger.debug("Fetch order details count SQL- " + sql); try { // entityList =
	 * jdbcTemplate.query(sql); rowCounts = jdbcTemplate.queryForObject(sql,
	 * Integer.class); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return rowCounts; }
	 */
	/*
	 * @Override public List<SbiFileDetailBean> getPaymentDetails(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) { int size = pageable.getPageSize(); int page
	 * = pageable.getPageNumber(); int offset = (page == 0) ? page : ((size * page)
	 * - 1); Long index = (long) (pageable.getPageNumber() *
	 * pageable.getPageSize());
	 * 
	 * String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * List<SbiFileDetailBean> list = new ArrayList<SbiFileDetailBean>();
	 * List<SbiFileDetails> entityList = new ArrayList<SbiFileDetails>();
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.id like  '%" +
	 * searchBoxVal.trim() + "%' OR A.file_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.res_file_name like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String orderstatus = requestMap.get("status"); if (orderstatus != null &&
	 * !orderstatus.equals("")) { compQuery += " AND A.file_status = " +
	 * orderstatus; }
	 * 
	 * 
	 * String session = requestMap.get("sessionId"); if ( session != null &&
	 * !session.equals("")) { Long sessionLId = Long.parseLong(session); compQuery
	 * += " AND A.session_id = " +sessionLId ; }else { return list; }
	 * 
	 * 
	 * String sql = "SELECT " + TBL_SBI_FILE_DETAIL + " FROM " +
	 * Constants.tbl_sbi_file_detail + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * "  ORDER BY D.demography_name_eng, B.demography_name_eng LIMIT ?,? ";
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Uniform Order SQL- " + sql);
	 * 
	 * try { entityList = jdbcTemplate.query(sql, new Object[] { offset, size },
	 * SBI_FILE_DETAIL_ROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } // String
	 * isPermissionToMarkAsDelivered = "N"; for (SbiFileDetails row : entityList) {
	 * // isPermissionToMarkAsDelivered = "N"; SbiFileDetailBean bean =
	 * convertService.convertSbiFileDetailsBeanEntityToBean(row); index = index + 1;
	 * bean.setIndex(index); list.add(bean); } return list; }
	 */
	/*
	 * @Override public int getDraftOrderFileInformationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) { int rowCounts = 0; String compQuery =
	 * " WHERE 1 ";
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * 
	 * if (userProfileBean != null &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) ||
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM) ||
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) &&
	 * (userProfileBean.getOffice().getDemography().getDemographyTypeBean().
	 * getDemographyTypeName() .equalsIgnoreCase(Constants.DISTRICT))) { if
	 * ((parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE)) { compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography); } else { compQuery +=
	 * " AND  A.created_by_id=" + userProfileBean.getUser().getId(); } compQuery +=
	 * " AND  A.sub_department_id=" +
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentId(); }
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.id like  '%" +
	 * searchBoxVal.trim() + "%' OR A.file_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.res_file_name like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String orderstatus = requestMap.get("status"); if (orderstatus != null &&
	 * !orderstatus.equals("")) { compQuery += " AND A.file_status = " +
	 * orderstatus; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_initiate_draft_order_file + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * "  ORDER BY D.demography_name_eng, B.demography_name_eng  ";
	 * logger.debug("Fetch order details count SQL- " + sql); try { // entityList =
	 * jdbcTemplate.query(sql); rowCounts = jdbcTemplate.queryForObject(sql,
	 * Integer.class); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return rowCounts; }
	 */

	/*
	 * @Override public List<InitiateDraftOrderFileBean>
	 * getDraftOrderFileInformation(Pageable pageable, ProfileBean userProfileBean,
	 * List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {
	 * int size = pageable.getPageSize(); int page = pageable.getPageNumber(); int
	 * offset = (page == 0) ? page : ((size * page) - 1); Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize());
	 * 
	 * String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * 
	 * if (userProfileBean != null &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) ||
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM) ||
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) &&
	 * (userProfileBean.getOffice().getDemography().getDemographyTypeBean().
	 * getDemographyTypeName() .equalsIgnoreCase(Constants.DISTRICT))) { if
	 * ((parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE)) { compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography); } else { // compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography); compQuery +=
	 * " AND  A.created_by_id=" + userProfileBean.getUser().getId(); } compQuery +=
	 * " AND  A.sub_department_id=" +
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentId(); }
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.id like  '%" +
	 * searchBoxVal.trim() + "%' OR A.file_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.res_file_name like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String orderstatus = requestMap.get("status"); if (orderstatus != null &&
	 * !orderstatus.equals("")) { compQuery += " AND A.file_status = " +
	 * orderstatus; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sql = "SELECT " + TBL_INITIATE_DRAFT_ORDER_FILE + " FROM " +
	 * Constants.tbl_initiate_draft_order_file + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * "   ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Uniform Order SQL- " + sql);
	 * 
	 * List<InitiateDraftOrderFileBean> list = new
	 * ArrayList<InitiateDraftOrderFileBean>(); List<InitiateDraftOrderFile>
	 * entityList = new ArrayList<InitiateDraftOrderFile>(); try { entityList =
	 * jdbcTemplate.query(sql, new Object[] { offset, size },
	 * INITIATE_DRAFT_ORDER_FILE_ROWMAPPER); } catch (CannotAcquireLockException e)
	 * { logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * String isPermissionApprovePaymentFile = "N"; String
	 * isPermissionToDownloadPaymentFile = "N";
	 * 
	 * for (InitiateDraftOrderFile row : entityList) {
	 * 
	 * isPermissionApprovePaymentFile = "N"; isPermissionToDownloadPaymentFile =
	 * "N";
	 * 
	 * InitiateDraftOrderFileBean bean =
	 * convertService.convertInitiateDraftOrderFileEntityToBean(row);
	 * 
	 * if (userProfileBean != null && (bean.getFile_status().intValue() ==
	 * Constants.FILE_STATUS_PAYMENT_FILE_CREATED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) { isPermissionApprovePaymentFile = "Y";
	 * }
	 * 
	 * if (userProfileBean != null && (bean.getFile_status().intValue() >
	 * Constants.FILE_STATUS_PAYMENT_FILE_CREATED)) {
	 * isPermissionToDownloadPaymentFile = "Y"; }
	 * bean.setIsPermissionApprovePaymentFile(isPermissionApprovePaymentFile);
	 * bean.setIsPermissionToDownloadPaymentFile(isPermissionToDownloadPaymentFile);
	 * index = index + 1; bean.setIndex(index); list.add(bean); } return list; }
	 */
	/*
	 * @Override public List<SchoolUniformOrderBean>
	 * getInitiateOrderDraftInformation(ProfileBean userProfileBean, Map<String,
	 * String> requestMap) {
	 * 
	 * String compQuery = " WHERE 1 ";
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String fileId = requestMap.get("fileId"); if (fileId != null &&
	 * !fileId.equals("")) { compQuery += " AND A.file_id = " + fileId; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * String sql = "SELECT " + TBL_COLUNM_TBL_UNIFORM_ORDER + " FROM " +
	 * Constants.tbl_school_uniform_order_draft + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * "  ORDER BY A.id DESC ";
	 * 
	 * logger.debug("Fetch getInitiateOrderDraftInformation SQL- " + sql);
	 * 
	 * System.out.println("Fetch getInitiateOrderDraftInformation SQL- " + sql);
	 * 
	 * List<SchoolUniformOrderBean> list = new ArrayList<SchoolUniformOrderBean>();
	 * List<SchoolUniformOrderDraft> entityList = new
	 * ArrayList<SchoolUniformOrderDraft>(); try { entityList =
	 * jdbcTemplate.query(sql, new Object[] {}, UniformOrderDraftROWMAPPER); } catch
	 * (CannotAcquireLockException e) { logger.error("Unable to acquire the lock :["
	 * + sql + "]", e); } catch (DataAccessException e) {
	 * logger.error("Unable to access the table :[ " + sql + "] due to [" +
	 * e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } Long index = 0L; for
	 * (SchoolUniformOrderDraft row : entityList) { SchoolUniformOrderBean bean =
	 * convertService.convertSchoolUniformOrderDraftEntityToBean(row);
	 * 
	 * index = index + 1; bean.setIndex(index); list.add(bean); } return list; }
	 */

	/*
	 * // This method is for Projected Advance Payment PFMS
	 * 
	 * @Override public List<ProjectedAdvancePaymentBean>
	 * getProjectedAdvancePaymentPFMS(Pageable pageable, ProfileBean
	 * userProfileBean, List<DemographyBean> demographyBeanList, Map<String, String>
	 * requestMap) {
	 * 
	 * int size = pageable.getPageSize(); int page = pageable.getPageNumber(); int
	 * offset = (page == 0) ? page : ((size * page) - 1);
	 * 
	 * 
	 * int size = pageable.getPageSize(); int page = pageable.getPageNumber(); int
	 * offset = size * page; Long index = (long) (pageable.getPageNumber() *
	 * pageable.getPageSize());
	 * 
	 * String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 *
	 *
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * 
	 * 
	 * String sql = "SELECT "+ TBL_COLUNM_TBL_UNIFORM_ORDER +" FROM " +
	 * Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id "+ compQuery +
	 * "  ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng DESC LIMIT ?,? "
	 * ;
	 * 
	 * 
	 * String payVendorId = requestMap.get("payVendorId"); String sql = "";
	 * 
	 * if (payVendorId != null && !payVendorId.equals("") &&
	 * payVendorId.equals("1")) {
	 * 
	 * 
	 * 
	 * sql = "SELECT  "+ TBL_COLUNM_TBL_UNIFORM_ORDER
	 * +" ,CASE sub_department_id\r\n" + "        WHEN 2 THEN sr.pay_vendor_id " +
	 * "        WHEN 3 THEN su.pay_vendor_id " + "        ELSE '' " +
	 * " END pay_vendor_id " + " FROM tbl_school_uniform_order  AS A  " +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id " + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id  "
	 * + " LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code " +
	 * " LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code " +
	 * compQuery + " AND " + "    CASE sub_department_id\r\n" +
	 * " WHEN 2 THEN sr.pay_vendor_id !=''  " +
	 * " WHEN 3 THEN su.pay_vendor_id  !='' " +
	 * " ELSE ''  END  ORDER BY A.id DESC LIMIT ?,? " ;
	 * 
	 * 
	 * 
	 * sql =
	 * "SELECT shg_group_code,pay_vendor_id,name,credit_amount,demography_id,bank_account,ifsc_code_credit,is_urban,r2.demography_name_eng as district_demography_name,r3.demography_name_eng as block_demography_name,r4.demography_name_eng as localbody_demography_name,r5.demography_name_eng as educationblock_demography_name FROM vendorid_orderlist_final as t1 LEFT JOIN demography r1 on t1.demography_id=r1.demographyid LEFT JOIN demography r2 on t1.district_demography_id=r2.demographyid and r2.demographytypeid=3 LEFT JOIN demography r3 on t1.block_demography_id=r3.demographyid and r3.demographytypeid=6 LEFT JOIN demography r4 on t1.localbody_demography_id=r4.demographyid and r4.demographytypeid=7 LEFT JOIN demography r5 on t1.educationblock_demography_id=r5.demographyid and r5.demographytypeid=13 ORDER BY shg_group_code DESC LIMIT ?,?"
	 * ;
	 * 
	 * 
	 * sql = "SELECT t1.id,\r\n" + "	   t1.shg_group_code,\r\n" +
	 * "       t1.pay_vendor_id,\r\n" + "       t1.name,\r\n" +
	 * "       t1.payment_success,\r\n" + "       t1.bank_account,\r\n" +
	 * "       t1.ifsc_code_credit,\r\n" + "       t1.is_urban,\r\n" +
	 * "       t1.`transaction_key`,\r\n" + "       t1.session_id,\r\n" +
	 * "       r2.demography_name_eng as district_demography_name,\r\n" +
	 * "       r3.demography_name_eng as block_demography_name,\r\n" +
	 * "       r4.demography_name_eng as localbody_demography_name,\r\n" +
	 * "       r5.demography_name_eng as educationblock_demography_name \r\n" +
	 * "FROM `projected_advance_payment_pfms_2023_24` as t1\r\n" +
	 * "LEFT JOIN demography r1 ON t1.demography_id = r1.demographyid\r\n" +
	 * "LEFT JOIN demography r2 ON t1.district_demography_id = r2.demographyid AND r2.demographytypeid = 3\r\n"
	 * +
	 * "LEFT JOIN demography r3 ON t1.block_demography_id = r3.demographyid AND r3.demographytypeid = 6\r\n"
	 * +
	 * "LEFT JOIN demography r4 ON t1.localbody_demography_id = r4.demographyid AND r4.demographytypeid = 7\r\n"
	 * +
	 * "LEFT JOIN demography r5 on t1.educationblock_demography_id=r5.demographyid and r5.demographytypeid=13 \r\n"
	 * + "ORDER BY t1.id asc LIMIT ?,? ";
	 * 
	 * 
	 * sql = "SELECT"+
	 * "vof.shg_group_code"+" vof.pay_vendor_id"+" vof.name,vof.credit_amount"
	 * +"dg.demography_name_eng"+"vof.bank_account"+"vof.ifsc_code_credit"+ "FROM
	 * vendorid_orderlist_final as vof LEFT JOIN demography as dg+
	 * "ON vof.demography_id = dg.demographyid";
	 * 
	 * 
	 * 
	 * } else {
	 *
	 * sql = "SELECT " + TBL_COLUNM_TBL_UNIFORM_ORDER + ",'' AS pay_vendor_id FROM "
	 * + Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * "  ORDER BY A.id DESC LIMIT ?,? "; }
	 * 
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Uniform Order SQL- " + sql);
	 * 
	 * List<ProjectedAdvancePaymentBean> list = new
	 * ArrayList<ProjectedAdvancePaymentBean>(); List<ProjectedAdvancePaymentBean>
	 * beanList = new ArrayList<ProjectedAdvancePaymentBean>(); try { beanList =
	 * jdbcTemplate.query(sql, new Object[] { offset, size },
	 * PROJECTED_ADVANCE_PAYMENT_ROWMAPPER); } catch (CannotAcquireLockException e)
	 * { logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } for (ProjectedAdvancePaymentBean
	 * bean : beanList) {
	 * 
	 * index = index + 1; bean.setIndex(index); list.add(bean); //
	 * ProjectedAdvancePaymentBean bean = //
	 * convertService.convertProjectedAdvancePaymentEntityToBean();
	 * 
	 * 
	 * if (null != row.getIntermediateReleaseAmount() &&
	 * row.getIntermediateReleaseAmount().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); } else
	 * { if (row.getIntermediatePaymentPer().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) { bean.setIntermediateReleaseAmount(new
	 * BigDecimal(row.getTotalOrderQty()).multiply(
	 * row.getUnitPrice().multiply(row.getIntermediatePaymentPer().divide(new
	 * BigDecimal(100))))); } else {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); } }
	 *
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToMarkAsDelivered = "N"; }
	 *
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 *
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 *
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToGenerateFile = "Y"; }
	 *
	 * // retry payment code String isPermissionToRetryFailedPayment = "N"; String
	 * isSRLM = "N"; if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM) &&
	 * userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi")
	 * && parentDemography != null && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))) {
	 * isPermissionToRetryFailedPayment = "Y"; }
	 *
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)
	 *
	 * && parentDemography != null &&
	 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() .longValue()
	 * == Constants.DEMOGRAPHY_TYPEID_DISTRICT) && (null !=
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission() &&
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission().
	 * equalsIgnoreCase("Y")) ||
	 * (userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi"))
	 * ) { isPermissionToRetryFailedPayment = "Y"; isPermissionToMarkAsDelivered =
	 * "Y"; }
	 *
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 *
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) {
	 *
	 * isPermissionToMarkAsDelivered = "Y"; }
	 *
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 *
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography !=
	 * null) { isSRLM = "Y"; }
	 * 
	 * 
	 * } return list; }
	 */

	/*
	 * @Override public int getProjectedAdvancePaymentPFMSCounts(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) { // TODO Auto-generated method stub int
	 * rowCounts = 0; String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && !orderstatus.equals("")) { compQuery += " AND A.order_status = " +
	 * orderstatus; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0 "; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * String paymentType = requestMap.get("paymentType"); if (paymentType != null
	 * && !paymentType.equals("") && paymentType.equals("Advance")) { compQuery +=
	 * " AND A.order_status = " + Constants.ORDER_STATUS_WORK_ORDER_PLACED; } else
	 * if (paymentType != null && !paymentType.equals("") &&
	 * paymentType.equals("Intermediate")) { compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +
	 * " and intermediate_payment_per > 0 and A.intermediate_payment_status='" +
	 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED + "' "; } else if (paymentType
	 * != null && !paymentType.equals("") && paymentType.equals("Final")) {
	 * compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery + "    ";
	 * // ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng String
	 * payVendorId = requestMap.get("payVendorId"); if (payVendorId != null &&
	 * !payVendorId.equals("") && payVendorId.equals("1")) {
	 * 
	 * 
	 * sql = "SELECT COUNT(1) as cnt " + " FROM tbl_school_uniform_order  AS A  " +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id " + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id  "
	 * + " LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code " +
	 * " LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code " +
	 * compQuery + " AND  " + "        CASE sub_department_id " +
	 * "        WHEN 2 THEN sr.pay_vendor_id !='' " +
	 * "        WHEN 3 THEN su.pay_vendor_id  !='' " +
	 * "        ELSE ''  END  ORDER BY A.id DESC ";
	 * 
	 * 
	 * // sql =
	 * "Select COUNT(1) as cnt from `projected_advance_payment_pfms_2023_24`";
	 * 
	 * } else {
	 * 
	 * sql = "SELECT COUNT(1) as cnt FROM " + Constants.tbl_school_uniform_order +
	 * "  AS A " + " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id" + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id "
	 * + compQuery + "  ORDER BY A.id DESC "; }
	 * 
	 * logger.debug("Fetch order details count SQL- " + sql); try { // entityList =
	 * jdbcTemplate.query(sql); rowCounts = jdbcTemplate.queryForObject(sql,
	 * Integer.class); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return rowCounts; }
	 * 
	 * 
	 * @Override public int getOrderInformationCountsForMaker(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) { int rowCounts = 0; String compQuery = " ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && !orderstatus.equals("")) { compQuery += " AND A.order_status = " +
	 * orderstatus; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0 "; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * String paymentType = requestMap.get("paymentType"); if (paymentType != null
	 * && !paymentType.equals("") && paymentType.equals("Advance")) { compQuery +=
	 * " AND A.order_status = " + Constants.ORDER_STATUS_WORK_ORDER_PLACED; } else
	 * if (paymentType != null && !paymentType.equals("") &&
	 * paymentType.equals("Intermediate")) { compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +
	 * " and intermediate_payment_per > 0 and A.intermediate_payment_status='" +
	 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED + "' "; } else if (paymentType
	 * != null && !paymentType.equals("") && paymentType.equals("Final")) {
	 * compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery + "    ";
	 * // ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng String
	 * payVendorId = requestMap.get("payVendorId"); if (payVendorId != null &&
	 * !payVendorId.equals("") && payVendorId.equals("1")) {
	 * 
	 * sql = "SELECT COUNT(1) as cnt " + " FROM tbl_school_uniform_order  AS A  " +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id " + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id  "
	 * + " LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code " +
	 * " LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code " +
	 * compQuery + " AND  " + "        CASE sub_department_id " +
	 * "        WHEN 2 THEN sr.pay_vendor_id !='' " +
	 * "        WHEN 3 THEN su.pay_vendor_id  !='' " +
	 * "        ELSE ''  END  ORDER BY A.id DESC ";
	 * 
	 * } else {
	 * 
	 * sql = "SELECT COUNT(1) as cnt FROM " + Constants.tbl_school_uniform_order +
	 * "  AS A " + " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id" + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id "
	 * + " LEFT JOIN " +
	 * " tbl_upload_pdf_advance_payment_flag AS test ON A.order_id = test.order_id"
	 * +
	 * " WHERE test.is_payment_by_district = 2 OR test.is_payment_by_district IS NULL"
	 * + compQuery + "  ORDER BY A.id DESC ";
	 * 
	 * }
	 * 
	 * logger.debug("Fetch order details count SQL- " + sql); try { // entityList =
	 * jdbcTemplate.query(sql); rowCounts = jdbcTemplate.queryForObject(sql,
	 * Integer.class); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return rowCounts; }
	 * 
	 * @Override public List<SchoolUniformOrderBean>
	 * getOrderInformationForMaker(Pageable pageable, ProfileBean userProfileBean,
	 * List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {
	 * int size = pageable.getPageSize(); int page = pageable.getPageNumber(); int
	 * offset = (page == 0) ? page : ((size * page) - 1); Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize());
	 * 
	 * String compQuery = " ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && !orderstatus.equals("")) { compQuery += " AND A.order_status = " +
	 * orderstatus; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0"; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * String paymentType = requestMap.get("paymentType"); if (paymentType != null
	 * && !paymentType.equals("") && paymentType.equals("Advance")) { compQuery +=
	 * " AND A.order_status = " + Constants.ORDER_STATUS_WORK_ORDER_PLACED; } else
	 * if (paymentType != null && !paymentType.equals("") &&
	 * paymentType.equals("Intermediate")) { compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +
	 * " and intermediate_payment_per > 0 and A.intermediate_payment_status='" +
	 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED + "' "; } else if (paymentType
	 * != null && !paymentType.equals("") && paymentType.equals("Final")) {
	 * compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * 
	 * String sql = "SELECT "+ TBL_COLUNM_TBL_UNIFORM_ORDER +" FROM " +
	 * Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id "+ compQuery +
	 * "  ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng DESC LIMIT ?,? "
	 * ;
	 * 
	 * 
	 * String payVendorId = requestMap.get("payVendorId"); String sql = ""; if
	 * (payVendorId != null && !payVendorId.equals("") && payVendorId.equals("1")) {
	 * 
	 * sql = "SELECT  " + TBL_COLUNM_TBL_UNIFORM_ORDER +
	 * " ,CASE sub_department_id\r\n" + "        WHEN 2 THEN sr.pay_vendor_id " +
	 * "        WHEN 3 THEN su.pay_vendor_id " + "        ELSE '' " +
	 * " END pay_vendor_id " + " FROM tbl_school_uniform_order  AS A  " +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demography_id " + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id  "
	 * + " LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code " +
	 * " LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code " +
	 * compQuery + " AND " + "    CASE sub_department_id\r\n" +
	 * " WHEN 2 THEN sr.pay_vendor_id !=''  " +
	 * " WHEN 3 THEN su.pay_vendor_id  !='' " +
	 * " ELSE ''  END  ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * } else {
	 * 
	 * sql = "SELECT " + TBL_COLUNM_TBL_UNIFORM_ORDER + ",'' AS pay_vendor_id FROM "
	 * + Constants.tbl_school_uniform_order + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + " LEFT JOIN " +
	 * " tbl_upload_pdf_advance_payment_flag AS test ON A.order_id = test.order_id"
	 * +
	 * " WHERE test.is_payment_by_district = 2 OR test.is_payment_by_district IS NULL"
	 * + compQuery + "  ORDER BY A.id DESC LIMIT ?,? "; }
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Uniform Order SQL- " + sql);
	 * 
	 * List<SchoolUniformOrderBean> list = new ArrayList<SchoolUniformOrderBean>();
	 * List<SchoolUniformOrder> entityList = new ArrayList<SchoolUniformOrder>();
	 * try { entityList = jdbcTemplate.query(sql, new Object[] { offset, size },
	 * UniformOrderROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } String
	 * isPermissionToMarkAsDelivered = "N"; String isPermissionToGenerateFile = "N";
	 * 
	 * for (SchoolUniformOrder row : entityList) { isPermissionToMarkAsDelivered =
	 * "N"; isPermissionToGenerateFile = "N"; SchoolUniformOrderBean bean =
	 * convertService.convertSchoolUniformOrderEntityToBean(row);
	 * 
	 * if (null != row.getIntermediateReleaseAmount() &&
	 * row.getIntermediateReleaseAmount().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); } else
	 * { if (row.getIntermediatePaymentPer().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) { bean.setIntermediateReleaseAmount(new
	 * BigDecimal(row.getTotalOrderQty()).multiply(
	 * row.getUnitPrice().multiply(row.getIntermediatePaymentPer().divide(new
	 * BigDecimal(100))))); } else {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); }
	 * 
	 * }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToMarkAsDelivered = "N"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * 
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) ||
	 * userProfileBean.getUser().getUsername().equalsIgnoreCase(
	 * "srlm_controllerfinance") && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * // retry payment code String isPermissionToRetryFailedPayment = "N"; String
	 * isSRLM = "N"; if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM) &&
	 * userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi")
	 * && parentDemography != null && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))) {
	 * isPermissionToRetryFailedPayment = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToMarkAsDelivered = "N"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)
	 * 
	 * && parentDemography != null &&
	 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() .longValue()
	 * == Constants.DEMOGRAPHY_TYPEID_DISTRICT) && (null !=
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission() &&
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission().
	 * equalsIgnoreCase("Y")) ||
	 * (userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi"))
	 * ) { isPermissionToRetryFailedPayment = "Y"; isPermissionToMarkAsDelivered =
	 * "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) {
	 * 
	 * isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography !=
	 * null) { isSRLM = "Y"; } bean.setIsSRLM(isSRLM);
	 * bean.setIsPermissionToRetryFailedPayment(isPermissionToRetryFailedPayment);
	 * // end retry payment code
	 * bean.setIsPermissionToMarkAsDelivered(isPermissionToMarkAsDelivered);
	 * bean.setIsPermissionToGenerateFile(isPermissionToGenerateFile); index = index
	 * + 1; bean.setIndex(index); list.add(bean); } return list; }
	 */

	/*
	 * @Override public int getUpdatedPaymentStatusCounts(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) { int rowCounts = 0; String compQuery =
	 * " WHERE 1 ";
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && !orderstatus.equals("")) { compQuery += " AND A.order_status = " +
	 * orderstatus; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0 "; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * String paymentType = requestMap.get("paymentType"); if (paymentType != null
	 * && !paymentType.equals("") && paymentType.equals("Advance")) { compQuery +=
	 * " AND A.order_status = " + Constants.ORDER_STATUS_WORK_ORDER_PLACED; } else
	 * if (paymentType != null && !paymentType.equals("") &&
	 * paymentType.equals("Intermediate")) { compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +
	 * " and intermediate_payment_per > 0 and A.intermediate_payment_status='" +
	 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED + "' "; } else if (paymentType
	 * != null && !paymentType.equals("") && paymentType.equals("Final")) {
	 * compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_upload_pdf_advance_payment_flag + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery + "    ";
	 * // ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng String
	 * payVendorId = requestMap.get("payVendorId"); if (payVendorId != null &&
	 * !payVendorId.equals("") && payVendorId.equals("1")) {
	 *
	 * sql = "SELECT COUNT(1) as cnt " +
	 * " FROM tbl_upload_pdf_advance_payment_flag  AS A  " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id " +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id  " +
	 * " LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code " +
	 * " LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code " +
	 * compQuery + " AND  " + "        CASE sub_department_id " +
	 * "        WHEN 2 THEN sr.pay_vendor_id !='' " +
	 * "        WHEN 3 THEN su.pay_vendor_id  !='' " +
	 * "        ELSE ''  END  ORDER BY A.id DESC ";
	 *
	 * } else {
	 * 
	 * 
	 * sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_upload_pdf_advance_payment_flag + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demography`id = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * "  ORDER BY A.id DESC ";
	 * 
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_upload_pdf_advance_payment_flag + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * " and (A.controller_finance_status IS NULL OR A.controller_finance_status = '')"
	 * + "  ORDER BY A.id DESC "; // }
	 * 
	 * logger.debug("Fetch order details count SQL- " + sql); try { // entityList =
	 * jdbcTemplate.query(sql); rowCounts = jdbcTemplate.queryForObject(sql,
	 * Integer.class); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return rowCounts; }
	 */

	/*
	 * @Override public List<UploadPDFResponseAdvancePaymentFlagBean>
	 * getUpdatedPaymentStatus(Pageable pageable, ProfileBean userProfileBean,
	 * List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {
	 * int size = pageable.getPageSize(); int page = pageable.getPageNumber(); int
	 * offset = size * page; Long index = (long) (pageable.getPageNumber() *
	 * pageable.getPageSize()); String compQuery = " WHERE 1 ";
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && !orderstatus.equals("")) { compQuery += " AND A.order_status = " +
	 * orderstatus; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0"; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * String paymentType = requestMap.get("paymentType"); if (paymentType != null
	 * && !paymentType.equals("") && paymentType.equals("Advance")) { compQuery +=
	 * " AND A.order_status = " + Constants.ORDER_STATUS_WORK_ORDER_PLACED; } else
	 * if (paymentType != null && !paymentType.equals("") &&
	 * paymentType.equals("Intermediate")) { compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +
	 * " and intermediate_payment_per > 0 and A.intermediate_payment_status='" +
	 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED + "' "; } else if (paymentType
	 * != null && !paymentType.equals("") && paymentType.equals("Final")) {
	 * compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * String payVendorId = requestMap.get("payVendorId"); String sql = ""; if
	 * (payVendorId != null && !payVendorId.equals("") && payVendorId.equals("1")) {
	 * 
	 * sql =
	 * " SELECT A.id,A.order_id,A.order_date,A.sch_code,A.sub_department_id,A.shg_group_code,A.demography_id,A.state_demography_id,A.district_demography_id,A.block_demography_id,A.localbody_demography_id,A.educationblock_demography_id,A.user_id,A.order_status,A.boy_student_count,A.girl_student_count,A.total_count,A.unit_price,A.dispatch_date,A.payment_initiate_date,A.created_date,A.created_by,A.modified_date,A.modified_by,A.delivery_date,A.payment_date,A.payment_ack_date,A.delivered_qty,A.delivered_by,A.paid_amount,A.school_name,A.shg_name,A.created_by_name,A.created_by_mobileno,A.rejected_qty,A.f_payment_initiate_date,A.f_payment_date,A.f_payment_ack_date,A.stitched_qty,A.delivered_by_name,A.delivered_by_mobile,A.ready_to_delivery_date,A.ready_to_delivered_qty,A.ready_to_rejected_qty,A.ready_to_delivered_by,A.ready_to_delivered_by_name,A.ready_to_delivered_by_mobile,A.file_id\r\n"
	 * +
	 * ",A.is_urban,A.total_order_qty,A.initial_release_amount,A.final_release_amount,A.adv_pmt_sms_sent,A.fail_counter,A.file_error,A.advance_payment_per,A.intermediate_payment_per,A.intermediate_payment_initiate_date,A.intermediate_payment_date,A.intermediate_payment_ack_date,A.intermediate_release_amount,A.intermediate_payment_status,A.adv_pmt_app_by_userid,A.adv_pmt_app_by_name,A.adv_pmt_app_by_mobileno,A.pmt_ord_iss_by_userid,A.pmt_ord_iss_by_name,A.pmt_ord_iss_by_mobileno,A.advance_payement_status,A.is_payment_by_district,A.session_id,'' AS pay_vendor_id \r\n"
	 * + "\r\n" + "FROM tbl_upload_pdf_advance_payment_flag  AS A  \r\n" +
	 * "LEFT JOIN demography AS B ON B.demographyid = A.demography_id \r\n" +
	 * "LEFT JOIN demography AS D ON D.demographyid = A.district_demography_id  \r\n"
	 * + "WHERE 1  AND A.session_id = 3  ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * } else {
	 * 
	 * 
	 * sql = "SELECT  x.*,y.file_name,y.advance_payement_status\r\n" +
	 * "FROM tbl_upload_pdf_advance_payment_flag AS y,\r\n" +
	 * "    tbl_school_uniform_order AS x\r\n" + "\r\n" +
	 * "WHERE y.shg_group_code = x.shg_group_code\r\n" +
	 * "and y.order_id = x.order_id\r\n" +
	 * "LEFT JOIN demography AS B ON B.demographyid = A.demography_id \r\n" +
	 * "LEFT JOIN demography AS D ON D.demographyid = A.district_demography_id  \r\n"
	 * + "WHERE 1  AND A.session_id = 3  ORDER BY x.id DESC LIMIT ?,? ";
	 * 
	 * 
	 * 
	 * sql = "SELECT " + TBL_COLUNM_TBL_UPLOAD_PDF_ADAVNCE_PAYMENT_FLAG + " FROM " +
	 * Constants.tbl_upload_pdf_advance_payment_flag + " AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + " LEFT JOIN " +
	 * "mst_sub_department" + " AS C ON C.sub_department_id = A.sub_department_id "
	 * + compQuery + "   ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * sql = "SELECT\r\n" + "    A.id,\r\n" + "    A.order_id,\r\n" +
	 * "    A.order_date,\r\n" + "    A.sch_code,\r\n" + "    A.school_name,\r\n" +
	 * "    A.sub_department_id,\r\n" + "    A.shg_group_code,\r\n" +
	 * "    A.shg_name,\r\n" + "    A.mobile_no,\r\n" + "    A.demography_id,\r\n" +
	 * "    A.state_demography_id,\r\n" + "    A.district_demography_id,\r\n" +
	 * "    A.block_demography_id,\r\n" + "    A.localbody_demography_id,\r\n" +
	 * "    A.educationblock_demography_id,\r\n" + "    A.is_urban,\r\n" +
	 * "    A.order_status,\r\n" + "    A.boy_student_count,\r\n" +
	 * "    A.girl_student_count,\r\n" + "    A.total_count,\r\n" +
	 * "    A.total_order_qty,\r\n" + "    A.unit_price,\r\n" + "    A.user_id,\r\n"
	 * + "    A.created_by_userid,\r\n" + "    A.created_by_name,\r\n" +
	 * "    A.created_by_mobileno,\r\n" + "    A.dispatch_date,\r\n" +
	 * "    A.payment_initiate_date,\r\n" + "    A.payment_date,\r\n" +
	 * "    A.payment_ack_date,\r\n" + "    A.delivery_date,\r\n" +
	 * "    A.delivered_qty,\r\n" + "    A.rejected_qty,\r\n" +
	 * "    A.delivered_by,\r\n" + "    A.delivered_by_name,\r\n" +
	 * "    A.delivered_by_mobile,\r\n" + "    A.stitched_qty,\r\n" +
	 * "    A.ready_to_delivery_date,\r\n" + "    A.ready_to_delivered_qty,\r\n" +
	 * "    A.ready_to_rejected_qty,\r\n" + "    A.ready_to_delivered_by,\r\n" +
	 * "    A.ready_to_delivered_by_name,\r\n" +
	 * "    A.ready_to_delivered_by_mobile,\r\n" +
	 * "    A.f_payment_initiate_date,\r\n" + "    A.f_payment_date,\r\n" +
	 * "    A.f_payment_ack_date,\r\n" + "    A.paid_amount,\r\n" +
	 * "    A.created_date,\r\n" + "    A.created_by,\r\n" +
	 * "    A.modified_date,\r\n" + "    A.modified_by,\r\n" + "    A.file_id,\r\n"
	 * + "    A.initial_release_amount,\r\n" + "    A.final_release_amount,\r\n" +
	 * "    A.adv_pmt_sms_sent,\r\n" + "    A.fail_counter,\r\n" +
	 * "    A.file_error,\r\n" + "    A.advance_payment_per,\r\n" +
	 * "    A.intermediate_payment_per,\r\n" +
	 * "    A.intermediate_payment_initiate_date,\r\n" +
	 * "    A.intermediate_payment_date,\r\n" +
	 * "    A.intermediate_payment_ack_date,\r\n" +
	 * "    A.intermediate_release_amount,\r\n" + "    A.adv_pmt_app_by_userid,\r\n"
	 * + "    A.adv_pmt_app_by_name,\r\n" + "    A.adv_pmt_app_by_mobileno,\r\n" +
	 * "    A.pmt_ord_iss_by_userid,\r\n" + "    A.pmt_ord_iss_by_name,\r\n" +
	 * "    A.pmt_ord_iss_by_mobileno,\r\n" +
	 * "    A.intermediate_payment_status,\r\n" +
	 * "    A.intr_pmt_app_by_userid,\r\n" + "    A.intr_pmt_app_by_name,\r\n" +
	 * "    A.intr_pmt_app_by_mobile,\r\n" + "    A.intr_pmt_ord_iss_by_userid,\r\n"
	 * + "    A.intr_pmt_ord_iss_by_name,\r\n" +
	 * "    A.intr_pmt_ord_iss_by_mobile,\r\n" +
	 * "    A.final_pmt_app_by_userid,\r\n" + "    A.final_pmt_app_by_name,\r\n" +
	 * "    A.final_pmt_app_by_mobile,\r\n" +
	 * "    A.final_pmt_ord_iss_by_userid,\r\n" +
	 * "    A.final_pmt_ord_iss_by_name,\r\n" +
	 * "    A.final_pmt_ord_iss_by_mobile,\r\n" + "    A.payment_process_flag,\r\n"
	 * + "    A.min_order_limit,\r\n" + "    A.max_order_limit,\r\n" +
	 * "    A.session_id,\r\n" + "    A.delivered_update_id,\r\n" +
	 * "    A.pay_vendor_id,\r\n" + "    A.file_name,\r\n" +
	 * "    A.upload_date,\r\n" + "    A.advance_payement_status,\r\n" +
	 * "    A.controller_finance_status,\r\n" + "    a.checker_remark ,\r\n" +
	 * "    a.approver_remark ,\r\n" + "    A.is_payment_by_district,\r\n" +
	 * "   A.is_approved_by_finance,\r\n" + "    A.approver_flag\r\n" + "FROM\r\n" +
	 * "    tbl_upload_pdf_advance_payment_flag AS A\r\n" + "JOIN\r\n" +
	 * "    demography AS B\r\n" + "ON\r\n" +
	 * "    A.district_demography_id = B.demographyid\r\n" + compQuery +
	 * "  AND  (A.controller_finance_status IS NULL OR A.controller_finance_status = '')  LIMIT ?,?"
	 * ;
	 * 
	 * }
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Uniform Order SQL- " + sql);
	 * 
	 * List<UploadPDFResponseAdvancePaymentFlagBean> list = new
	 * ArrayList<UploadPDFResponseAdvancePaymentFlagBean>();
	 * List<UploadPDFResponseAdvancePaymentFlag> entityList = new
	 * ArrayList<UploadPDFResponseAdvancePaymentFlag>(); try { entityList =
	 * jdbcTemplate.query(sql, new Object[] { offset, size },
	 * UpdatedPaymentStatusFlagROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } String
	 * isPermissionToMarkAsDelivered = "N"; String isPermissionToGenerateFile = "N";
	 * 
	 * for (UploadPDFResponseAdvancePaymentFlag row : entityList) {
	 * isPermissionToMarkAsDelivered = "N"; isPermissionToGenerateFile = "N";
	 * UploadPDFResponseAdvancePaymentFlagBean bean = convertService
	 * .convertUploadPDFResponseAdvancePaymentFlagEntityToBean(row);
	 * 
	 * 
	 * if (null != row.getIntermediateReleaseAmount() &&
	 * row.getIntermediateReleaseAmount().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); } else
	 * { if (row.getIntermediatePaymentPer().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) { bean.setIntermediateReleaseAmount(new
	 * BigDecimal(row.getTotalOrderQty()).multiply(
	 * row.getUnitPrice().multiply(row.getIntermediatePaymentPer().divide(new
	 * BigDecimal(100))))); } else {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); }
	 *
	 * }
	 * 
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToMarkAsDelivered = "N"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * 
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) ||
	 * userProfileBean.getUser().getUsername().equalsIgnoreCase(
	 * "srlm_controllerfinance") && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * // retry payment code String isPermissionToRetryFailedPayment = "N"; String
	 * isSRLM = "N"; if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM) &&
	 * userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi")
	 * && parentDemography != null && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))) {
	 * isPermissionToRetryFailedPayment = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToMarkAsDelivered = "N"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)
	 * 
	 * && parentDemography != null &&
	 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() .longValue()
	 * == Constants.DEMOGRAPHY_TYPEID_DISTRICT) && (null !=
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission() &&
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission().
	 * equalsIgnoreCase("Y")) ||
	 * (userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi"))
	 * ) { isPermissionToRetryFailedPayment = "Y"; isPermissionToMarkAsDelivered =
	 * "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) {
	 * 
	 * isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography !=
	 * null) { isSRLM = "Y"; } bean.setIsSRLM(isSRLM);
	 * bean.setIsPermissionToRetryFailedPayment(isPermissionToRetryFailedPayment);
	 * // end retry payment code
	 * bean.setIsPermissionToMarkAsDelivered(isPermissionToMarkAsDelivered);
	 * bean.setIsPermissionToGenerateFile(isPermissionToGenerateFile); index = index
	 * + 1; bean.setIndex(index); list.add(bean); } return list; }
	 */

	/*
	 * @Override public int getUpdatedPaymentStatusCountsApproval(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) { int rowCounts = 0; String compQuery =
	 * " WHERE 1 ";
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && !orderstatus.equals("")) { compQuery += " AND A.order_status = " +
	 * orderstatus; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0 "; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * String approverFlag = requestMap.get("approverFlag"); if (approverFlag !=
	 * null && !approverFlag.equals("")) { int temp =
	 * (approverFlag.equalsIgnoreCase("true")) ? 1 : 0; compQuery +=
	 * " AND A.approver_flag = " + temp; }
	 * 
	 * String paymentType = requestMap.get("paymentType"); if (paymentType != null
	 * && !paymentType.equals("") && paymentType.equals("Advance")) { compQuery +=
	 * " AND A.order_status = " + Constants.ORDER_STATUS_WORK_ORDER_PLACED; } else
	 * if (paymentType != null && !paymentType.equals("") &&
	 * paymentType.equals("Intermediate")) { compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +
	 * " and intermediate_payment_per > 0 and A.intermediate_payment_status='" +
	 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED + "' "; } else if (paymentType
	 * != null && !paymentType.equals("") && paymentType.equals("Final")) {
	 * compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_upload_pdf_advance_payment_flag + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery + "    ";
	 * // ORDER BY A.order_date,D.demography_name_eng, B.demography_name_eng String
	 * payVendorId = requestMap.get("payVendorId"); if (payVendorId != null &&
	 * !payVendorId.equals("") && payVendorId.equals("1")) {
	 *
	 * sql = "SELECT COUNT(1) as cnt " +
	 * " FROM tbl_upload_pdf_advance_payment_flag  AS A  " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id " +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id  " +
	 * " LEFT JOIN srlm_shg_master sr ON sr.shg_group_code=A.shg_group_code " +
	 * " LEFT JOIN sulm_shg_master su ON su.shg_group_code=A.shg_group_code " +
	 * compQuery + " AND  " + "        CASE sub_department_id " +
	 * "        WHEN 2 THEN sr.pay_vendor_id !='' " +
	 * "        WHEN 3 THEN su.pay_vendor_id  !='' " +
	 * "        ELSE ''  END  ORDER BY A.id DESC ";
	 *
	 * } else {
	 * 
	 * 
	 * sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_upload_pdf_advance_payment_flag + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demography`id = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * "  ORDER BY A.id DESC ";
	 * 
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " +
	 * Constants.tbl_upload_pdf_advance_payment_flag + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + compQuery +
	 * " and (A.controller_finance_status = 'Approved') " + "  ORDER BY A.id DESC ";
	 * // }
	 * 
	 * logger.debug("Fetch order details count SQL- " + sql); try { // entityList =
	 * jdbcTemplate.query(sql); rowCounts = jdbcTemplate.queryForObject(sql,
	 * Integer.class); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return rowCounts; }
	 */

	/*
	 * @Override public List<UploadPDFResponseAdvancePaymentFlagBean>
	 * getUpdatedPaymentStatusApproval(Pageable pageable, ProfileBean
	 * userProfileBean, List<DemographyBean> demographyBeanList, Map<String, String>
	 * requestMap) { int size = pageable.getPageSize(); int page =
	 * pageable.getPageNumber(); int offset = size * page; Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize()); String compQuery =
	 * " WHERE 1 ";
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery += " AND( A.order_id like  '%"
	 * + searchBoxVal.trim() + "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String subDepartment = requestMap.get("subDepartment"); if (subDepartment !=
	 * null && !subDepartment.equals("")) { compQuery +=
	 * " AND A.sub_department_id = " + subDepartment; }
	 * 
	 * String orderstatus = requestMap.get("orderstatus"); if (orderstatus != null
	 * && !orderstatus.equals("")) { compQuery += " AND A.order_status = " +
	 * orderstatus; }
	 * 
	 * String intermediatePaymentStatus =
	 * requestMap.get("intermediatePaymentStatus"); if (intermediatePaymentStatus !=
	 * null && !intermediatePaymentStatus.equals("")) { compQuery +=
	 * " AND A.intermediate_payment_status = " + intermediatePaymentStatus; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban = " + isUrban; }
	 * 
	 * String approverFlag = requestMap.get("approverFlag"); if (approverFlag !=
	 * null && !approverFlag.equals("")) { int temp =
	 * (approverFlag.equalsIgnoreCase("true")) ? 1 : 0; compQuery +=
	 * " AND A.approver_flag = " + temp; }
	 * 
	 * String isPaymentFailedRetry = requestMap.get("isPaymentFailedRetry"); if
	 * (isPaymentFailedRetry != null && !isPaymentFailedRetry.equals("")) { if
	 * (isPaymentFailedRetry.equalsIgnoreCase("Y")) { compQuery +=
	 * " AND A.fail_counter >= 1"; } else if
	 * (isPaymentFailedRetry.equalsIgnoreCase("N")) { compQuery +=
	 * " AND A.fail_counter = 0"; } }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { compQuery += " AND A.session_id = " + sessionId; }
	 * else { sessionId = schoolMasterService.fetchDefaultSessionId(); compQuery +=
	 * " AND A.session_id = " + sessionId; }
	 * 
	 * String deliveredStatus = requestMap.get("deliveredStatus"); if
	 * (deliveredStatus != null && !deliveredStatus.equals("")) { if
	 * (Integer.parseInt(deliveredStatus) == 0) { compQuery +=
	 * " AND A.total_order_qty = A.delivered_qty"; } else if
	 * (Integer.parseInt(deliveredStatus) == 1) { compQuery +=
	 * " AND A.total_order_qty > A.delivered_qty"; } }
	 * 
	 * String paymentType = requestMap.get("paymentType"); if (paymentType != null
	 * && !paymentType.equals("") && paymentType.equals("Advance")) { compQuery +=
	 * " AND A.order_status = " + Constants.ORDER_STATUS_WORK_ORDER_PLACED; } else
	 * if (paymentType != null && !paymentType.equals("") &&
	 * paymentType.equals("Intermediate")) { compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +
	 * " and intermediate_payment_per > 0 and A.intermediate_payment_status='" +
	 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED + "' "; } else if (paymentType
	 * != null && !paymentType.equals("") && paymentType.equals("Final")) {
	 * compQuery += " AND A.order_status = " +
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED; }
	 * 
	 * if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.sub_department_id = 2 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND A.sub_department_id = 3 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * " AND A.sub_department_id = 4 "; } else if (StringUtils.equals(
	 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
	 * getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) { // compQuery +=
	 * " AND A.sub_department_id = " ; }
	 * 
	 * String payVendorId = requestMap.get("payVendorId"); String sql = ""; if
	 * (payVendorId != null && !payVendorId.equals("") && payVendorId.equals("1")) {
	 * 
	 * sql =
	 * " SELECT A.id,A.order_id,A.order_date,A.sch_code,A.sub_department_id,A.shg_group_code,A.demography_id,A.state_demography_id,A.district_demography_id,A.block_demography_id,A.localbody_demography_id,A.educationblock_demography_id,A.user_id,A.order_status,A.boy_student_count,A.girl_student_count,A.total_count,A.unit_price,A.dispatch_date,A.payment_initiate_date,A.created_date,A.created_by,A.modified_date,A.modified_by,A.delivery_date,A.payment_date,A.payment_ack_date,A.delivered_qty,A.delivered_by,A.paid_amount,A.school_name,A.shg_name,A.created_by_name,A.created_by_mobileno,A.rejected_qty,A.f_payment_initiate_date,A.f_payment_date,A.f_payment_ack_date,A.stitched_qty,A.delivered_by_name,A.delivered_by_mobile,A.ready_to_delivery_date,A.ready_to_delivered_qty,A.ready_to_rejected_qty,A.ready_to_delivered_by,A.ready_to_delivered_by_name,A.ready_to_delivered_by_mobile,A.file_id\r\n"
	 * +
	 * ",A.is_urban,A.total_order_qty,A.initial_release_amount,A.final_release_amount,A.adv_pmt_sms_sent,A.fail_counter,A.file_error,A.advance_payment_per,A.intermediate_payment_per,A.intermediate_payment_initiate_date,A.intermediate_payment_date,A.intermediate_payment_ack_date,A.intermediate_release_amount,A.intermediate_payment_status,A.adv_pmt_app_by_userid,A.adv_pmt_app_by_name,A.adv_pmt_app_by_mobileno,A.pmt_ord_iss_by_userid,A.pmt_ord_iss_by_name,A.pmt_ord_iss_by_mobileno,A.advance_payement_status,A.is_payment_by_district,A.session_id,A.controller_finance_status'' AS pay_vendor_id \r\n"
	 * + "\r\n" + "FROM tbl_upload_pdf_advance_payment_flag  AS A  \r\n" +
	 * "LEFT JOIN demography AS B ON B.demographyid = A.demography_id \r\n" +
	 * "LEFT JOIN demography AS D ON D.demographyid = A.district_demography_id  \r\n"
	 * + "WHERE 1  AND A.session_id = 3  ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * } else {
	 * 
	 * 
	 * sql = "SELECT  x.*,y.file_name,y.advance_payement_status\r\n" +
	 * "FROM tbl_upload_pdf_advance_payment_flag AS y,\r\n" +
	 * "    tbl_school_uniform_order AS x\r\n" + "\r\n" +
	 * "WHERE y.shg_group_code = x.shg_group_code\r\n" +
	 * "and y.order_id = x.order_id\r\n" +
	 * "LEFT JOIN demography AS B ON B.demographyid = A.demography_id \r\n" +
	 * "LEFT JOIN demography AS D ON D.demographyid = A.district_demography_id  \r\n"
	 * + "WHERE 1  AND A.session_id = 3  ORDER BY x.id DESC LIMIT ?,? ";
	 * 
	 * 
	 * 
	 * sql = "SELECT " + TBL_COLUNM_TBL_UPLOAD_PDF_ADAVNCE_PAYMENT_FLAG + " FROM " +
	 * Constants.tbl_upload_pdf_advance_payment_flag + " AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + " LEFT JOIN " +
	 * "mst_sub_department" + " AS C ON C.sub_department_id = A.sub_department_id "
	 * + compQuery + "   ORDER BY A.id DESC LIMIT ?,? ";
	 * 
	 * sql = "SELECT\r\n" + "    A.id,\r\n" + "    A.order_id,\r\n" +
	 * "    A.order_date,\r\n" + "    A.sch_code,\r\n" + "    A.school_name,\r\n" +
	 * "    A.sub_department_id,\r\n" + "    A.shg_group_code,\r\n" +
	 * "    A.shg_name,\r\n" + "    A.mobile_no,\r\n" + "    A.demography_id,\r\n" +
	 * "    A.state_demography_id,\r\n" + "    A.district_demography_id,\r\n" +
	 * "    A.block_demography_id,\r\n" + "    A.localbody_demography_id,\r\n" +
	 * "    A.educationblock_demography_id,\r\n" + "    A.is_urban,\r\n" +
	 * "    A.order_status,\r\n" + "    A.boy_student_count,\r\n" +
	 * "    A.girl_student_count,\r\n" + "    A.total_count,\r\n" +
	 * "    A.total_order_qty,\r\n" + "    A.unit_price,\r\n" + "    A.user_id,\r\n"
	 * + "    A.created_by_userid,\r\n" + "    A.created_by_name,\r\n" +
	 * "    A.created_by_mobileno,\r\n" + "    A.dispatch_date,\r\n" +
	 * "    A.payment_initiate_date,\r\n" + "    A.payment_date,\r\n" +
	 * "    A.payment_ack_date,\r\n" + "    A.delivery_date,\r\n" +
	 * "    A.delivered_qty,\r\n" + "    A.rejected_qty,\r\n" +
	 * "    A.delivered_by,\r\n" + "    A.delivered_by_name,\r\n" +
	 * "    A.delivered_by_mobile,\r\n" + "    A.stitched_qty,\r\n" +
	 * "    A.ready_to_delivery_date,\r\n" + "    A.ready_to_delivered_qty,\r\n" +
	 * "    A.ready_to_rejected_qty,\r\n" + "    A.ready_to_delivered_by,\r\n" +
	 * "    A.ready_to_delivered_by_name,\r\n" +
	 * "    A.ready_to_delivered_by_mobile,\r\n" +
	 * "    A.f_payment_initiate_date,\r\n" + "    A.f_payment_date,\r\n" +
	 * "    A.f_payment_ack_date,\r\n" + "    A.paid_amount,\r\n" +
	 * "    A.created_date,\r\n" + "    A.created_by,\r\n" +
	 * "    A.modified_date,\r\n" + "    A.modified_by,\r\n" + "    A.file_id,\r\n"
	 * + "    A.initial_release_amount,\r\n" + "    A.final_release_amount,\r\n" +
	 * "    A.adv_pmt_sms_sent,\r\n" + "    A.fail_counter,\r\n" +
	 * "    A.file_error,\r\n" + "    A.advance_payment_per,\r\n" +
	 * "    A.intermediate_payment_per,\r\n" +
	 * "    A.intermediate_payment_initiate_date,\r\n" +
	 * "    A.intermediate_payment_date,\r\n" +
	 * "    A.intermediate_payment_ack_date,\r\n" +
	 * "    A.intermediate_release_amount,\r\n" + "    A.adv_pmt_app_by_userid,\r\n"
	 * + "    A.adv_pmt_app_by_name,\r\n" + "    A.adv_pmt_app_by_mobileno,\r\n" +
	 * "    A.pmt_ord_iss_by_userid,\r\n" + "    A.pmt_ord_iss_by_name,\r\n" +
	 * "    A.pmt_ord_iss_by_mobileno,\r\n" +
	 * "    A.intermediate_payment_status,\r\n" +
	 * "    A.intr_pmt_app_by_userid,\r\n" + "    A.intr_pmt_app_by_name,\r\n" +
	 * "    A.intr_pmt_app_by_mobile,\r\n" + "    A.intr_pmt_ord_iss_by_userid,\r\n"
	 * + "    A.intr_pmt_ord_iss_by_name,\r\n" +
	 * "    A.intr_pmt_ord_iss_by_mobile,\r\n" +
	 * "    A.final_pmt_app_by_userid,\r\n" + "    A.final_pmt_app_by_name,\r\n" +
	 * "    A.final_pmt_app_by_mobile,\r\n" +
	 * "    A.final_pmt_ord_iss_by_userid,\r\n" +
	 * "    A.final_pmt_ord_iss_by_name,\r\n" +
	 * "    A.final_pmt_ord_iss_by_mobile,\r\n" + "    A.payment_process_flag,\r\n"
	 * + "    A.min_order_limit,\r\n" + "    A.max_order_limit,\r\n" +
	 * "    A.session_id,\r\n" + "    A.delivered_update_id,\r\n" +
	 * "    A.pay_vendor_id,\r\n" + "    A.file_name,\r\n" +
	 * "    A.upload_date,\r\n" + "    A.advance_payement_status,\r\n" +
	 * "    A.controller_finance_status,\r\n" + "    A.checker_remark,\r\n" +
	 * "    A.approver_remark,\r\n" + "    A.is_payment_by_district,\r\n" +
	 * "    A.approver_flag,\r\n" + "    A.is_approved_by_finance\r\n" + "FROM\r\n"
	 * + "    tbl_upload_pdf_advance_payment_flag AS A\r\n" + "JOIN\r\n" +
	 * "    demography AS B\r\n" + "ON\r\n" +
	 * "    A.district_demography_id = B.demographyid\r\n"
	 * 
	 * + compQuery + " AND"
	 * 
	 * + " (UPPER(A.controller_finance_status) = UPPER('approved')) LIMIT ?,?";
	 * 
	 * }
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Uniform Order SQL- " + sql);
	 * 
	 * List<UploadPDFResponseAdvancePaymentFlagBean> list = new
	 * ArrayList<UploadPDFResponseAdvancePaymentFlagBean>();
	 * List<UploadPDFResponseAdvancePaymentFlag> entityList = new
	 * ArrayList<UploadPDFResponseAdvancePaymentFlag>(); try { entityList =
	 * jdbcTemplate.query(sql, new Object[] { offset, size },
	 * UpdatedPaymentStatusFlagROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } String
	 * isPermissionToMarkAsDelivered = "N"; String isPermissionToGenerateFile = "N";
	 * 
	 * for (UploadPDFResponseAdvancePaymentFlag row : entityList) {
	 * isPermissionToMarkAsDelivered = "N"; isPermissionToGenerateFile = "N";
	 * UploadPDFResponseAdvancePaymentFlagBean bean = convertService
	 * .convertUploadPDFResponseAdvancePaymentFlagEntityToBean(row);
	 * 
	 * 
	 * if (null != row.getIntermediateReleaseAmount() &&
	 * row.getIntermediateReleaseAmount().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); } else
	 * { if (row.getIntermediatePaymentPer().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) { bean.setIntermediateReleaseAmount(new
	 * BigDecimal(row.getTotalOrderQty()).multiply(
	 * row.getUnitPrice().multiply(row.getIntermediatePaymentPer().divide(new
	 * BigDecimal(100))))); } else {
	 * bean.setIntermediateReleaseAmount(row.getIntermediateReleaseAmount()); }
	 *
	 * }
	 * 
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToMarkAsDelivered = "N"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * 
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) ||
	 * userProfileBean.getUser().getUsername().equalsIgnoreCase(
	 * "srlm_controllerfinance") && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * // retry payment code String isPermissionToRetryFailedPayment = "N"; String
	 * isSRLM = "N"; if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM) &&
	 * userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi")
	 * && parentDemography != null && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))) {
	 * isPermissionToRetryFailedPayment = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToMarkAsDelivered = "N"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
	 * isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null && (bean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToGenerateFile = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)
	 * 
	 * && parentDemography != null &&
	 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() .longValue()
	 * == Constants.DEMOGRAPHY_TYPEID_DISTRICT) && (null !=
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission() &&
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission().
	 * equalsIgnoreCase("Y")) ||
	 * (userProfileBean.getUser().getUsername().equalsIgnoreCase("sulm_mp_urvashi"))
	 * ) { isPermissionToRetryFailedPayment = "Y"; isPermissionToMarkAsDelivered =
	 * "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) {
	 * 
	 * isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToRetryFailedPayment =
	 * "Y"; isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) && parentDemography !=
	 * null) { isSRLM = "Y"; } bean.setIsSRLM(isSRLM);
	 * bean.setIsPermissionToRetryFailedPayment(isPermissionToRetryFailedPayment);
	 * // end retry payment code
	 * bean.setIsPermissionToMarkAsDelivered(isPermissionToMarkAsDelivered);
	 * bean.setIsPermissionToGenerateFile(isPermissionToGenerateFile); index = index
	 * + 1; bean.setIndex(index); list.add(bean); } return list; }
	 */
}
