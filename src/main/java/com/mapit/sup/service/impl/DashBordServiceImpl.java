package com.mapit.sup.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DemographyTypeBean;
import com.mapit.sup.bean.DepartmentBean;
import com.mapit.sup.bean.LocationBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.SchoolMasterBean;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.dao.DashBordReportDAO;
import com.mapit.sup.json.DashBoardDataJson;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.DashBordService;
import com.mapit.sup.service.SchoolMasterService;
import com.mapit.sup.util.SUPUtil;

@Service
public class DashBordServiceImpl implements DashBordService {

	public static final Logger logger = LoggerFactory.getLogger(DashBordServiceImpl.class);

	@Autowired
	CommonDAO commonDAO;

	@Autowired
	DashBordReportDAO dashBordReportDAO;

	@Autowired
	@Lazy
	SchoolMasterService schoolMasterService;

	@Autowired
	CommonService commonService;

	/*
	 * @Override public List<Map<String, String>> getSulmSHG() { String columnNames
	 * =
	 * "shg_group_code,shg_name,shg_dof,shg_address,shg_contact_no,new_shg_contact_no,shg_type,formed_under,created_by,doe,shg_activity_code,"
	 * +
	 * "shg_rf_received,shg_rf_eligible,shg_name_ac_updated,is_interested_for_stiching,stiching_capacity,state_demography_id,localbody_demography_id,"
	 * +
	 * "district_demography_id,block_demography_id,demographyid,per_member_capacity,is_approved,approved_by,approved_date,request_date,new_mobile_no,"
	 * + "approve_remark,shg_owner_name,shg_owner_designation," +
	 * "demographytype,demography_name_eng,state,district,block,localbody"; String
	 * sqlStatement =
	 * "SELECT shg_group_code,shg_name,shg_dof,shg_address,shg_contact_no,new_shg_contact_no,shg_type,formed_under,created_by,doe,"
	 * +
	 * " shg_activity_code,shg_rf_received,shg_rf_eligible,shg_name_ac_updated,is_interested_for_stiching,stiching_capacity,"
	 * +
	 * " state_demography_id,localbody_demography_id,district_demography_id,block_demography_id,A.demographyid as demographyid,per_member_capacity,"
	 * +
	 * "is_approved,approved_by,approved_date,request_date,new_mobile_no,approve_remark,shg_owner_name,shg_owner_designation,"
	 * +
	 * "demoT.demographytype as demographytype,demo.demography_name_eng as demography_name_eng,state_demo.demography_name_eng AS state,"
	 * +
	 * "district_demo.demography_name_eng AS district,block_demo.`demography_name_eng` AS block,localbody_demo.demography_name_eng AS localbody"
	 * + " FROM " + Constants.tbl_sulm_shg_master + "  AS A " +
	 * " LEFT JOIN demography  AS demo ON demo.demographyid=A.demographyid " +
	 * " LEFT JOIN demographytype as demoT ON demoT.demographytypeid =demo.demographytypeid "
	 * +
	 * " LEFT JOIN demography  AS state_demo ON state_demo.demographyid=A.state_demography_id "
	 * +
	 * " LEFT JOIN demography  AS district_demo ON district_demo.demographyid=A.district_demography_id "
	 * +
	 * " LEFT JOIN demography  AS block_demo ON block_demo.demographyid=A.block_demography_id "
	 * +
	 * " LEFT JOIN demography  AS localbody_demo ON localbody_demo.demographyid=A.localbody_demography_id "
	 * ;
	 * 
	 * 
	 * List<Map<String, String>> rcData =
	 * commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames); return
	 * rcData; }
	 */

	@Override
	public List<Map<String, String>> getWCDSHG() {
		String columnNames = "shg_group_code,shg_name,shg_auth_person_name,shg_auth_person_mobile,shg_address,new_shg_contact_no,is_interested_for_stiching,stiching_capacity,demographyid,per_member_capacity,state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,is_approved,approved_by,approved_date,request_date,approve_remark,shg_owner_name,shg_owner_designation,demographytype,demography_name_eng,state,district,block,localbody";

		String sqlStatement = "SELECT shg_group_code,shg_name,shg_auth_person_name,shg_auth_person_mobile,shg_address,new_shg_contact_no,is_interested_for_stiching,stiching_capacity,A.demographyid AS demographyid,per_member_capacity,state_demography_id,is_approved,approved_by,approved_date,request_date,approve_remark,shg_owner_name,"
				+ "district_demography_id,block_demography_id,localbody_demography_id,is_approved,approved_by,approved_date,request_date,approve_remark,shg_owner_name,"
				+ "shg_owner_designation,"
				+ "demoT.demographytype AS demographytype,demo.demography_name_eng AS demography_name_eng,state_demo.demography_name_eng AS state,"
				+ "district_demo.demography_name_eng AS district,block_demo.`demography_name_eng` AS block,localbody_demo.demography_name_eng AS localbody "
				+ " FROM wcd_shg_master   AS A " + " LEFT JOIN demography  AS demo ON demo.demographyid=A.demographyid "
				+ " LEFT JOIN demographytype AS demoT ON demoT.demographytypeid =demo.demographytypeid "
				+ " LEFT JOIN demography  AS state_demo ON state_demo.demographyid=A.state_demography_id "
				+ " LEFT JOIN demography  AS district_demo ON district_demo.demographyid=A.district_demography_id "
				+ " LEFT JOIN demography  AS block_demo ON block_demo.demographyid=A.block_demography_id "
				+ " LEFT JOIN demography  AS localbody_demo ON localbody_demo.demographyid=A.localbody_demography_id ";
		List<Map<String, String>> rcData = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames);
		return rcData;
	}

	@Override
	public List<Map<String, String>> getSrlmSHG() {
		String columnNames = "shg_group_code,group_name,group_formation_date,meeting_frequency,usual_amount_of_saving,cooption_date,shg_active,comp_status,"
				+ "is_interested_for_stiching,stiching_capacity,demographyid,per_member_capacity,mobile_no,new_mobile_no,shg_name_ac_updated,state_demography_id,"
				+ "district_demography_id,block_demography_id,localbody_demography_id,is_approved,approved_by,approved_date,request_date,approve_remark,shg_owner_name,"
				+ "shg_owner_designation,demographytype,demography_name_eng,state,district,block,localbody";
		String sqlStatement = "SELECT   shg_group_code,group_name,group_formation_date,meeting_frequency,usual_amount_of_saving,cooption_date,shg_active,comp_status,"
				+ "is_interested_for_stiching,stiching_capacity,A.demographyid as demographyid,per_member_capacity,mobile_no,new_mobile_no,shg_name_ac_updated,state_demography_id,"
				+ "district_demography_id,block_demography_id,localbody_demography_id,is_approved,approved_by,approved_date,request_date,approve_remark,shg_owner_name,"
				+ "shg_owner_designation, "
				+ "demoT.demographytype as demographytype,demo.demography_name_eng as demography_name_eng,state_demo.demography_name_eng AS state,"
				+ "district_demo.demography_name_eng AS district,block_demo.`demography_name_eng` AS block,localbody_demo.demography_name_eng AS localbody"
				+ " FROM " + Constants.tbl_srlm_shg_master + "  AS A "
				+ " LEFT JOIN demography  AS demo ON demo.demographyid=A.demographyid "
				+ " LEFT JOIN demographytype as demoT ON demoT.demographytypeid =demo.demographytypeid "
				+ " LEFT JOIN demography  AS state_demo ON state_demo.demographyid=A.state_demography_id "
				+ " LEFT JOIN demography  AS district_demo ON district_demo.demographyid=A.district_demography_id "
				+ " LEFT JOIN demography  AS block_demo ON block_demo.demographyid=A.block_demography_id "
				+ " LEFT JOIN demography  AS localbody_demo ON localbody_demo.demographyid=A.localbody_demography_id ";
		List<Map<String, String>> rcData = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames);
		return rcData;
	}

	/*
	 * @Override public List<Map<String, String>> getSchool(String sessionId) {
	 * String columnNames =
	 * "jsk_code,jsk_name,school_name,sch_code,data_zone_panchayat,data_village_ward,category,demography_id,state_demography_id,district_demography_id,"
	 * +
	 * "localbody_demography_id,educationblock_demography_id,is_urban,block_demography_id,order_status_2020,authorized_person,authorized_designation,"
	 * + "authorized_mobile,school_data_finalized," +
	 * "demographytype,demography_name_eng,state,district,block,localbody,education_block";
	 * String sqlStatement =
	 * "SELECT  A.jsk_code,A.jsk_name,A.school_name,A.sch_code,A.data_zone_panchayat,A.data_village_ward,A.category,A.demography_id,A.state_demography_id,A.district_demography_id,"
	 * +
	 * "A.localbody_demography_id,A.educationblock_demography_id,A.is_urban,A.block_demography_id,SD.order_placed_status as order_status_2020,A.authorized_person,A.authorized_designation,"
	 * + "A.authorized_mobile,SD.school_data_finalized," +
	 * "demoT.demographytype as demographytype,demo.demography_name_eng as demography_name_eng,state_demo.demography_name_eng AS state,"
	 * +
	 * "district_demo.demography_name_eng AS district,block_demo.`demography_name_eng` AS block,localbody_demo.demography_name_eng AS localbody,"
	 * + "edu_demo.demography_name_eng AS education_block " + " FROM " +
	 * Constants.tbl_school_master + "  AS A " + " LEFT JOIN " +
	 * Constants.tbl_school_session_detail_config +
	 * " AS SD ON SD.sch_code = A.sch_code " +
	 * " LEFT JOIN demography  AS demo ON demo.demographyid=A.demography_id " +
	 * " LEFT JOIN demographytype as demoT ON demoT.demographytypeid =demo.demographytypeid "
	 * +
	 * " LEFT JOIN demography  AS state_demo ON state_demo.demographyid=A.state_demography_id "
	 * +
	 * " LEFT JOIN demography  AS district_demo ON district_demo.demographyid=A.district_demography_id "
	 * +
	 * " LEFT JOIN demography  AS block_demo ON block_demo.demographyid=A.block_demography_id "
	 * +
	 * " LEFT JOIN demography  AS localbody_demo ON localbody_demo.demographyid=A.localbody_demography_id "
	 * +
	 * " LEFT JOIN demography  AS edu_demo ON edu_demo.demographyid=A.educationblock_demography_id "
	 * + " WHERE SD.session_id = " + sessionId + " "; List<Map<String, String>>
	 * rcData = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement,
	 * columnNames); return rcData; }
	 */
	/*
	 * @Override public List<Map<String, String>> getSchoolClassDetails(String
	 * sessionId) { String columnNames =
	 * "school_code,class_type_id,total_count,male_count,female_count"; String
	 * sqlStatement = "SELECT  " + columnNames + " FROM " +
	 * Constants.tbl_school_class_details + "  AS A where session_id = " + sessionId
	 * + "  "; List<Map<String, String>> rcData =
	 * commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames); return
	 * rcData; }
	 */

	/*
	 * @Override public List<Map<String, String>> getUniformOrder(String sessionId)
	 * { String columnNames = "order_id," +
	 * "sch_code,school_name,boy_student_count,girl_student_count,total_count,total_order_qty,unit_price,"
	 * + "sub_department_id,shg_group_code,shg_name,mobile_no," +
	 * "is_urban,order_status,order_status_desc,intermediate_payment_status,intermediate_payment_status_desc,"
	 * +
	 * "order_date,payment_initiate_date,payment_date,payment_ack_date,delivery_date,"
	 * + "delivery_date,delivered_qty,rejected_qty," +
	 * "f_payment_initiate_date,f_payment_date,f_payment_ack_date,intermediate_payment_initiate_date,intermediate_payment_date,intermediate_payment_ack_date,"
	 * +
	 * "initial_release_amount,intermediate_release_amount,final_release_amount,paid_amount,"
	 * + "state,district,localbody,block,education_block,demography_name_eng";
	 * 
	 * String sqlStatement = "SELECT  order_id," +
	 * "sch_code,school_name,boy_student_count,girl_student_count,total_count,total_order_qty,unit_price,"
	 * + "sub_department_id,shg_group_code,shg_name,mobile_no," // +
	 * "A.demography_id as //
	 * demographyid,state_demography_id,district_demography_id,block_demography_id,
	 * localbody_demography_id,educationblock_demography_id," +
	 * " (CASE WHEN A.is_urban='1' THEN 'Urban' ELSE 'Rural' END) as is_urban ," +
	 * "A.order_status as order_status,status.order_status as order_status_desc,intermediate_payment_status,int_pay_status.status as intermediate_payment_status_desc,"
	 * +
	 * "state_demo.demography_name_eng AS state,district_demo.demography_name_eng AS district,localbody_demo.demography_name_eng AS localbody, "
	 * +
	 * "block_demo.demography_name_eng AS block,edu_demo.demography_name_eng AS education_block ,demoT.demographytype as demographytype,demo.demography_name_eng as demography_name_eng,"
	 * + "order_date,payment_initiate_date,payment_date,payment_ack_date," +
	 * "delivery_date,delivered_qty,rejected_qty," +
	 * "f_payment_initiate_date,f_payment_date,f_payment_ack_date,intermediate_payment_initiate_date,intermediate_payment_date,intermediate_payment_ack_date,"
	 * +
	 * "initial_release_amount,intermediate_release_amount,final_release_amount,paid_amount "
	 * + " FROM " + Constants.tbl_school_uniform_order + "  AS A " + //
	 * " LEFT JOIN " + Constants.mst_order_status + " As status ON status.id = //
	 * A.order_status "+ // " LEFT JOIN mst_intermediate_payment_status as
	 * int_pay_status ON // int_pay_status.id =A.intermediate_payment_status"+
	 * " LEFT JOIN demography  AS demo ON demo.demographyid=A.demography_id " +
	 * " LEFT JOIN demographytype as demoT ON demoT.demographytypeid =demo.demographytypeid "
	 * +
	 * " LEFT JOIN demography  AS state_demo ON state_demo.demographyid=A.state_demography_id "
	 * +
	 * " LEFT JOIN demography  AS district_demo ON district_demo.demographyid=A.district_demography_id "
	 * +
	 * " LEFT JOIN demography  AS block_demo ON block_demo.demographyid=A.block_demography_id "
	 * +
	 * " LEFT JOIN demography  AS localbody_demo ON localbody_demo.demographyid=A.localbody_demography_id "
	 * +
	 * " LEFT JOIN demography  AS edu_demo ON edu_demo.demographyid=A.educationblock_demography_id "
	 * + " WHERE A.session_id = " + sessionId + "  "; List<Map<String, String>>
	 * rcData = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement,
	 * columnNames); return rcData; }
	 */

	@Override
	public List<DemographyTypeBean> getDemographyType() {
		return CommonData.getInstance().listDemographyTypeBean;
	}

	@Override
	public List<DemographyBean> getDemography() {
		return CommonData.getInstance().listDemographyBean;
	}

	@Override
	public List<DepartmentBean> getDepatment() {
		return CommonData.getInstance().listDepartmentBean;
	}

	@Override
	public List<SubDepartmentBean> getSubDepartment() {
		return CommonData.getInstance().listSubDepartmentBean;
	}

	@Override
	public List<Map<String, String>> getDepartmentUsers() {
		String columnNames = "NAME, email_id,mobile_no,office_name_eng,sub_department_code,sub_department_name_eng,demographytype,demography_name_eng,state,district,block,localbody,education_block";
		String sqlStatement = "SELECT u.name AS NAME, email_id,mobile_no,o.office_name_eng,s.sub_department_code,s.sub_department_name_eng,demoT.demographytype,demo.demography_name_eng, "
				+ " state_demo.demography_name_eng AS state,district_demo.demography_name_eng AS district,block_demo.`demography_name_eng` AS block,localbody_demo.demography_name_eng AS localbody,edu_demo.demography_name_eng AS education_block "
				+ " FROM tbl_department_user AS d " + " LEFT JOIN `users` AS u ON d.user_id =u.id "
				+ " LEFT JOIN `mst_office` AS o ON o.office_id=d.office_id "
				+ " LEFT JOIN `mst_sub_department` AS s ON s.sub_department_id = o.sub_department_id "
				+ " LEFT JOIN demography  AS demo ON demo.`demographyid`=o.demography_id "
				+ " LEFT JOIN `demographytype` demoT ON demoT.demographytypeid =demo.demographytypeid "
				+ " LEFT JOIN demography  AS state_demo ON state_demo.`demographyid`=o.state_demography_id "
				+ " LEFT JOIN demography  AS district_demo ON district_demo.demographyid=o.district_demography_id "
				+ " LEFT JOIN demography  AS block_demo ON block_demo.demographyid=o.block_demography_id "
				+ " LEFT JOIN demography  AS localbody_demo ON localbody_demo.demographyid=o.localbody_demography_id "
				+ " LEFT JOIN demography  AS edu_demo ON edu_demo.demographyid=o.educationblock_demography_id "
				+ " WHERE u.id>=206 ";
		List<Map<String, String>> rcData = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames);
		return rcData;
	}

	/*
	 * @Override public String generateMatrixReport(Long dateIndex) {
	 * 
	 * try { List<SchoolSessionMasterConfigBean> ssnMstList =
	 * commonService.fetchSessionDetails(); Calendar calendar =
	 * Calendar.getInstance(); DateFormat dateFormat = new
	 * SimpleDateFormat("yyyyMMdd"); DateFormat dateFormatMysql = new
	 * SimpleDateFormat("yyyy-MM-dd"); Date currentDate =
	 * dateFormat.parse(dateFormat.format(calendar.getTime()));
	 * logger.debug("Start GenerateMatrixReport");
	 * 
	 * for (SchoolSessionMasterConfigBean sessionMstConfig : ssnMstList) { if (null
	 * != sessionMstConfig && null != sessionMstConfig.getId()) {
	 * 
	 * // Calculate Sulm Data
	 * 
	 * List<DashBoardMatrixReport> calculateSulmData = dashBordReportDAO
	 * .calculateSulmData(sessionMstConfig.getId());
	 * 
	 * 
	 * for (DashBoardMatrixReport row : calculateSulmData) {
	 * dashBordReportDAO.updateInsertReportData(row, sessionMstConfig.getId()); }
	 * 
	 * 
	 * // Calculate SRLM DATA List<DashBoardMatrixReport> calculateSrlmData =
	 * dashBordReportDAO .calculateSrlmData(sessionMstConfig.getId()); if
	 * (calculateSrlmData != null) for (DashBoardMatrixReport row :
	 * calculateSrlmData) { dashBordReportDAO.updateInsertReportData(row,
	 * sessionMstConfig.getId()); }
	 * 
	 * // Calculate SRLM DATA List<DashBoardMatrixReport> calculateWCDData =
	 * dashBordReportDAO .calculateWCDData(sessionMstConfig.getId()); if
	 * (calculateWCDData != null) for (DashBoardMatrixReport row : calculateWCDData)
	 * { dashBordReportDAO.updateInsertReportData(row, sessionMstConfig.getId()); }
	 * 
	 * // Calculate School Data
	 * 
	 * List<DashBoardMatrixReport> calculateSchoolData = dashBordReportDAO
	 * .calculateSchoolData(sessionMstConfig.getId()); if (calculateSchoolData !=
	 * null) for (DashBoardMatrixReport row : calculateSchoolData) {
	 * dashBordReportDAO.updateInsertReportData(row, sessionMstConfig.getId()); }
	 * 
	 * 
	 * // Calculate Order Data List<DashBoardMatrixReport> calculateUniformOrderData
	 * = dashBordReportDAO .calculateUniformOrderData(sessionMstConfig.getId()); if
	 * (calculateUniformOrderData != null) for (DashBoardMatrixReport row :
	 * calculateUniformOrderData) { dashBordReportDAO.updateInsertReportData(row,
	 * sessionMstConfig.getId()); }
	 * 
	 * // Calculate payment data List<DashBoardMatrixReport>
	 * calculateFilePaymentdata = dashBordReportDAO
	 * .calculateFilePaymentdata(sessionMstConfig.getId()); if
	 * (calculateFilePaymentdata != null) for (DashBoardMatrixReport row :
	 * calculateFilePaymentdata) { dashBordReportDAO.updateInsertReportData(row,
	 * sessionMstConfig.getId()); }
	 * 
	 * } }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); }
	 * 
	 * return "Processed"; }
	 */
	
	@Override
	public DashBoardDataJson getDashBoardData(ProfileBean userProfileBean, Map<String, String> requestMap) {
		DashBoardDataJson dashBoardDataJson = new DashBoardDataJson();

		List<SchoolMasterBean> beanList = new ArrayList<>();
		List<Map<String, String>> rcData = null;
		List<Map<String, String>> rcDataTotal = null;
		String columnNames = "is_urban,district,localbody,block,educationblock,"
				+ "sulm_stiching_capacity,sulm_total_shg,sulm_is_interested_for_stiching,sulm_approved_shg,"
				+ "school_total,boys,girls,school_data_finalized," + "school_total_order_2020";
		String groupByColumn = "district_demography_id,localbody_demography_id,block_demography_id,educationblock_demography_id,is_urban ORDER BY district,localbody,block,educationblock";
		String columnNamesTotal = "";
		String selectColumn = " (CASE WHEN is_urban='1' THEN 'Urban' ELSE 'Rural' END) as is_urban,district,localbody,block,educationblock,"
				+ " COALESCE(SUM(school_total), 0) AS school_total,COALESCE(SUM(school_data_finalized), 0) AS school_data_finalized,COALESCE(SUM(school_total_order_2020), 0) AS school_total_order_2020,COALESCE(SUM(boys), 0) AS boys,COALESCE(SUM(girls), 0) AS girls,"
				+ " COALESCE(SUM(sulm_stiching_capacity), 0) AS sulm_stiching_capacity,COALESCE(SUM(srlm_total_shg), 0) AS srlm_total_shg,COALESCE(SUM(srlm_is_interested_for_stiching), 0) AS srlm_is_interested_for_stiching ,COALESCE(SUM(srlm_approved_shg), 0) AS srlm_approved_shg,"
				+ " COALESCE(SUM(srlm_stiching_capacity), 0) AS srlm_stiching_capacity,COALESCE(SUM(sulm_total_shg), 0) AS sulm_total_shg,COALESCE(SUM(sulm_is_interested_for_stiching), 0) AS sulm_is_interested_for_stiching, COALESCE(SUM(sulm_approved_shg), 0) AS sulm_approved_shg,"
				+ " COALESCE(SUM(wcd_stiching_capacity), 0) AS wcd_stiching_capacity,COALESCE(SUM(wcd_total_shg), 0) AS wcd_total_shg,COALESCE(SUM(wcd_is_interested_for_stiching), 0) AS wcd_is_interested_for_stiching ,COALESCE(SUM(wcd_approved_shg), 0) AS wcd_approved_shg,"
				+ " COALESCE(SUM(sulm_work_order_created_total), 0) AS sulm_work_order_created_total,COALESCE(SUM(sulm_work_order_created_total_qty), 0) AS sulm_work_order_created_total_qty, COALESCE(SUM(sulm_work_order_created_total_amt), 0) AS sulm_work_order_created_total_amt,"
				+ " COALESCE(SUM(srlm_work_order_created_total), 0) AS srlm_work_order_created_total,COALESCE(SUM(srlm_work_order_created_total_qty), 0) AS srlm_work_order_created_total_qty, COALESCE(SUM(srlm_work_order_created_total_amt), 0) AS srlm_work_order_created_total_amt,"
				+ " COALESCE(SUM(wcd_work_order_created_total), 0) AS wcd_work_order_created_total,COALESCE(SUM(wcd_work_order_created_total_qty), 0) AS wcd_work_order_created_total_qty, COALESCE(SUM(wcd_work_order_created_total_amt), 0) AS wcd_work_order_created_total_amt,"
				+

				" COALESCE(SUM(sulm_advance_payment_approve_total), 0) AS sulm_advance_payment_approve_total,COALESCE(SUM(sulm_advance_payment_approve_total_qty), 0) AS sulm_advance_payment_approve_total_qty, COALESCE(SUM(sulm_advance_payment_approve_total_amt), 0) AS sulm_advance_payment_approve_total_amt,COALESCE(SUM(sulm_advance_payment_approve_total_amt), 0) AS sulm_advance_payment_approve_total_amt,"
				+ " COALESCE(SUM(srlm_advance_payment_approve_total), 0) AS srlm_advance_payment_approve_total,COALESCE(SUM(srlm_advance_payment_approve_total_qty), 0) AS srlm_advance_payment_approve_total_qty, COALESCE(SUM(srlm_advance_payment_approve_total_amt), 0) AS srlm_advance_payment_approve_total_amt,COALESCE(SUM(srlm_advance_payment_approve_total_amt), 0) AS srlm_advance_payment_approve_total_amt,"
				+ " COALESCE(SUM(wcd_advance_payment_approve_total), 0) AS wcd_advance_payment_approve_total,COALESCE(SUM(wcd_advance_payment_approve_total_qty), 0) AS wcd_advance_payment_approve_total_qty, COALESCE(SUM(wcd_advance_payment_approve_total_amt), 0) AS wcd_advance_payment_approve_total_amt,COALESCE(SUM(wcd_advance_payment_approve_total_amt), 0) AS wcd_advance_payment_approve_total_amt,"
				+

				" COALESCE(SUM(sulm_advance_payment_issued_total), 0) AS sulm_advance_payment_issued_total,COALESCE(SUM(sulm_advance_payment_issued_total_qty), 0) AS sulm_advance_payment_issued_total_qty, COALESCE(SUM(sulm_advance_payment_issued_total_amt), 0) AS sulm_advance_payment_issued_total_amt,COALESCE(SUM(sulm_advance_payment_issued_total_amt), 0) AS sulm_advance_payment_issued_total_amt,"
				+ " COALESCE(SUM(srlm_advance_payment_issued_total), 0) AS srlm_advance_payment_issued_total,COALESCE(SUM(srlm_advance_payment_issued_total_qty), 0) AS srlm_advance_payment_issued_total_qty, COALESCE(SUM(srlm_advance_payment_issued_total_amt), 0) AS srlm_advance_payment_issued_total_amt,COALESCE(SUM(srlm_advance_payment_issued_total_amt), 0) AS srlm_advance_payment_issued_total_amt,"
				+ " COALESCE(SUM(wcd_advance_payment_issued_total), 0) AS wcd_advance_payment_issued_total,COALESCE(SUM(wcd_advance_payment_issued_total_qty), 0) AS wcd_advance_payment_issued_total_qty, COALESCE(SUM(wcd_advance_payment_issued_total_amt), 0) AS wcd_advance_payment_issued_total_amt,COALESCE(SUM(wcd_advance_payment_issued_total_amt), 0) AS wcd_advance_payment_issued_total_amt,"
				+

				" COALESCE(SUM(sulm_till_advance_payment_approve_total), 0) AS sulm_till_advance_payment_approve_total,COALESCE(SUM(sulm_till_advance_payment_approve_total_qty), 0) AS sulm_till_advance_payment_approve_total_qty, COALESCE(SUM(sulm_till_advance_payment_approve_total_amt), 0) AS sulm_till_advance_payment_approve_total_amt,"
				+ " COALESCE(SUM(srlm_till_advance_payment_approve_total), 0) AS srlm_till_advance_payment_approve_total,COALESCE(SUM(srlm_till_advance_payment_approve_total_qty), 0) AS srlm_till_advance_payment_approve_total_qty, COALESCE(SUM(srlm_till_advance_payment_approve_total_amt), 0) AS srlm_till_advance_payment_approve_total_amt,"
				+ " COALESCE(SUM(wcd_till_advance_payment_approve_total), 0) AS wcd_till_advance_payment_approve_total,COALESCE(SUM(wcd_till_advance_payment_approve_total_qty), 0) AS wcd_till_advance_payment_approve_total_qty, COALESCE(SUM(wcd_till_advance_payment_approve_total_amt), 0) AS wcd_till_advance_payment_approve_total_amt,"
				+

				" COALESCE(SUM(sulm_till_advance_payment_issued_total), 0) AS sulm_till_advance_payment_issued_total,COALESCE(SUM(sulm_till_advance_payment_issued_total_qty), 0) AS sulm_till_advance_payment_issued_total_qty, COALESCE(SUM(sulm_till_advance_payment_issued_total_amt), 0) AS sulm_till_advance_payment_issued_total_amt,"
				+ " COALESCE(SUM(srlm_till_advance_payment_issued_total), 0) AS srlm_till_advance_payment_issued_total,COALESCE(SUM(srlm_till_advance_payment_issued_total_qty), 0) AS srlm_till_advance_payment_issued_total_qty, COALESCE(SUM(srlm_till_advance_payment_issued_total_amt), 0) AS srlm_till_advance_payment_issued_total_amt,"
				+ " COALESCE(SUM(wcd_till_advance_payment_issued_total), 0) AS wcd_till_advance_payment_issued_total,COALESCE(SUM(wcd_till_advance_payment_issued_total_qty), 0) AS wcd_till_advance_payment_issued_total_qty, COALESCE(SUM(wcd_till_advance_payment_issued_total_amt), 0) AS wcd_till_advance_payment_issued_total_amt,"
				+

				" COALESCE(SUM(sulm_intermediate_payment_approve_total), 0) AS sulm_intermediate_payment_approve_total,COALESCE(SUM(sulm_intermediate_payment_approve_total_qty), 0) AS sulm_intermediate_payment_approve_total_qty, COALESCE(SUM(sulm_intermediate_payment_approve_total_amt), 0) AS sulm_intermediate_payment_approve_total_amt,COALESCE(SUM(sulm_intermediate_payment_approve_total_amt), 0) AS sulm_intermediate_payment_approve_total_amt,"
				+ " COALESCE(SUM(srlm_intermediate_payment_approve_total), 0) AS srlm_intermediate_payment_approve_total,COALESCE(SUM(srlm_intermediate_payment_approve_total_qty), 0) AS srlm_intermediate_payment_approve_total_qty, COALESCE(SUM(srlm_intermediate_payment_approve_total_amt), 0) AS srlm_intermediate_payment_approve_total_amt,COALESCE(SUM(srlm_intermediate_payment_approve_total_amt), 0) AS srlm_intermediate_payment_approve_total_amt,"
				+ " COALESCE(SUM(wcd_intermediate_payment_approve_total), 0) AS wcd_intermediate_payment_approve_total,COALESCE(SUM(wcd_intermediate_payment_approve_total_qty), 0) AS wcd_intermediate_payment_approve_total_qty, COALESCE(SUM(wcd_intermediate_payment_approve_total_amt), 0) AS wcd_intermediate_payment_approve_total_amt,COALESCE(SUM(wcd_intermediate_payment_approve_total_amt), 0) AS wcd_intermediate_payment_approve_total_amt,"
				+

				" COALESCE(SUM(sulm_intermediate_payment_issued_total), 0) AS sulm_intermediate_payment_issued_total,COALESCE(SUM(sulm_intermediate_payment_issued_total_qty), 0) AS sulm_intermediate_payment_issued_total_qty, COALESCE(SUM(sulm_intermediate_payment_issued_total_amt), 0) AS sulm_intermediate_payment_issued_total_amt,COALESCE(SUM(sulm_intermediate_payment_issued_total_amt), 0) AS sulm_intermediate_payment_issued_total_amt,"
				+ " COALESCE(SUM(srlm_intermediate_payment_issued_total), 0) AS srlm_intermediate_payment_issued_total,COALESCE(SUM(srlm_intermediate_payment_issued_total_qty), 0) AS srlm_intermediate_payment_issued_total_qty, COALESCE(SUM(srlm_intermediate_payment_issued_total_amt), 0) AS srlm_intermediate_payment_issued_total_amt,COALESCE(SUM(srlm_intermediate_payment_issued_total_amt), 0) AS srlm_intermediate_payment_issued_total_amt,"
				+ " COALESCE(SUM(wcd_intermediate_payment_issued_total), 0) AS wcd_intermediate_payment_issued_total,COALESCE(SUM(wcd_intermediate_payment_issued_total_qty), 0) AS wcd_intermediate_payment_issued_total_qty, COALESCE(SUM(wcd_intermediate_payment_issued_total_amt), 0) AS wcd_intermediate_payment_issued_total_amt,COALESCE(SUM(wcd_intermediate_payment_issued_total_amt), 0) AS wcd_intermediate_payment_issued_total_amt,"
				+

				" COALESCE(SUM(sulm_till_intermediate_payment_approve_total), 0) AS sulm_till_intermediate_payment_approve_total,COALESCE(SUM(sulm_till_intermediate_payment_approve_total_qty), 0) AS sulm_till_intermediate_payment_approve_total_qty, COALESCE(SUM(sulm_till_intermediate_payment_approve_total_amt), 0) AS sulm_till_intermediate_payment_approve_total_amt,"
				+ " COALESCE(SUM(srlm_till_intermediate_payment_approve_total), 0) AS srlm_till_intermediate_payment_approve_total,COALESCE(SUM(srlm_till_intermediate_payment_approve_total_qty), 0) AS srlm_till_intermediate_payment_approve_total_qty, COALESCE(SUM(srlm_till_intermediate_payment_approve_total_amt), 0) AS srlm_till_intermediate_payment_approve_total_amt,"
				+ " COALESCE(SUM(wcd_till_intermediate_payment_approve_total), 0) AS wcd_till_intermediate_payment_approve_total,COALESCE(SUM(wcd_till_intermediate_payment_approve_total_qty), 0) AS wcd_till_intermediate_payment_approve_total_qty, COALESCE(SUM(wcd_till_intermediate_payment_approve_total_amt), 0) AS wcd_till_intermediate_payment_approve_total_amt,"
				+

				" COALESCE(SUM(sulm_till_intermediate_payment_issued_total), 0) AS sulm_till_intermediate_payment_issued_total,COALESCE(SUM(sulm_till_intermediate_payment_issued_total_qty), 0) AS sulm_till_intermediate_payment_issued_total_qty, COALESCE(SUM(sulm_till_intermediate_payment_issued_total_amt), 0) AS sulm_till_intermediate_payment_issued_total_amt,"
				+ " COALESCE(SUM(srlm_till_intermediate_payment_issued_total), 0) AS srlm_till_intermediate_payment_issued_total,COALESCE(SUM(srlm_till_intermediate_payment_issued_total_qty), 0) AS srlm_till_intermediate_payment_issued_total_qty, COALESCE(SUM(srlm_till_intermediate_payment_issued_total_amt), 0) AS srlm_till_intermediate_payment_issued_total_amt,"
				+ " COALESCE(SUM(wcd_till_intermediate_payment_issued_total), 0) AS wcd_till_intermediate_payment_issued_total,COALESCE(SUM(wcd_till_intermediate_payment_issued_total_qty), 0) AS wcd_till_intermediate_payment_issued_total_qty, COALESCE(SUM(wcd_till_intermediate_payment_issued_total_amt), 0) AS wcd_till_intermediate_payment_issued_total_amt,"
				+

				" COALESCE(SUM(sulm_final_payment_approve_total), 0) AS sulm_final_payment_approve_total,COALESCE(SUM(sulm_final_payment_approve_total_qty), 0) AS sulm_final_payment_approve_total_qty, COALESCE(SUM(sulm_final_payment_approve_total_amt), 0) AS sulm_final_payment_approve_total_amt,COALESCE(SUM(sulm_final_payment_approve_total_amt), 0) AS sulm_final_payment_approve_total_amt,"
				+ " COALESCE(SUM(srlm_final_payment_approve_total), 0) AS srlm_final_payment_approve_total,COALESCE(SUM(srlm_final_payment_approve_total_qty), 0) AS srlm_final_payment_approve_total_qty, COALESCE(SUM(srlm_final_payment_approve_total_amt), 0) AS srlm_final_payment_approve_total_amt,COALESCE(SUM(srlm_final_payment_approve_total_amt), 0) AS srlm_final_payment_approve_total_amt,"
				+ " COALESCE(SUM(wcd_final_payment_approve_total), 0) AS wcd_final_payment_approve_total,COALESCE(SUM(wcd_final_payment_approve_total_qty), 0) AS wcd_final_payment_approve_total_qty, COALESCE(SUM(wcd_final_payment_approve_total_amt), 0) AS wcd_final_payment_approve_total_amt,COALESCE(SUM(wcd_final_payment_approve_total_amt), 0) AS wcd_final_payment_approve_total_amt,"
				+

				" COALESCE(SUM(sulm_final_payment_issued_total), 0) AS sulm_final_payment_issued_total,COALESCE(SUM(sulm_final_payment_issued_total_qty), 0) AS sulm_final_payment_issued_total_qty, COALESCE(SUM(sulm_final_payment_issued_total_amt), 0) AS sulm_final_payment_issued_total_amt,COALESCE(SUM(sulm_final_payment_issued_total_amt), 0) AS sulm_final_payment_issued_total_amt,"
				+ " COALESCE(SUM(srlm_final_payment_issued_total), 0) AS srlm_final_payment_issued_total,COALESCE(SUM(srlm_final_payment_issued_total_qty), 0) AS srlm_final_payment_issued_total_qty, COALESCE(SUM(srlm_final_payment_issued_total_amt), 0) AS srlm_final_payment_issued_total_amt,COALESCE(SUM(srlm_final_payment_issued_total_amt), 0) AS srlm_final_payment_issued_total_amt,"
				+ " COALESCE(SUM(wcd_final_payment_issued_total), 0) AS wcd_final_payment_issued_total,COALESCE(SUM(wcd_final_payment_issued_total_qty), 0) AS wcd_final_payment_issued_total_qty, COALESCE(SUM(wcd_final_payment_issued_total_amt), 0) AS wcd_final_payment_issued_total_amt,COALESCE(SUM(wcd_final_payment_issued_total_amt), 0) AS wcd_final_payment_issued_total_amt,"
				+

				" COALESCE(SUM(sulm_till_final_payment_approve_total), 0) AS sulm_till_final_payment_approve_total,COALESCE(SUM(sulm_till_final_payment_approve_total_qty), 0) AS sulm_till_final_payment_approve_total_qty, COALESCE(SUM(sulm_till_final_payment_approve_total_amt), 0) AS sulm_till_final_payment_approve_total_amt,"
				+ " COALESCE(SUM(srlm_till_final_payment_approve_total), 0) AS srlm_till_final_payment_approve_total,COALESCE(SUM(srlm_till_final_payment_approve_total_qty), 0) AS srlm_till_final_payment_approve_total_qty, COALESCE(SUM(srlm_till_final_payment_approve_total_amt), 0) AS srlm_till_final_payment_approve_total_amt,"
				+ " COALESCE(SUM(wcd_till_final_payment_approve_total), 0) AS wcd_till_final_payment_approve_total,COALESCE(SUM(wcd_till_final_payment_approve_total_qty), 0) AS wcd_till_final_payment_approve_total_qty, COALESCE(SUM(wcd_till_final_payment_approve_total_amt), 0) AS wcd_till_final_payment_approve_total_amt,"
				+

				" COALESCE(SUM(sulm_till_final_payment_issued_total), 0) AS sulm_till_final_payment_issued_total,COALESCE(SUM(sulm_till_final_payment_issued_total_qty), 0) AS sulm_till_final_payment_issued_total_qty, COALESCE(SUM(sulm_till_final_payment_issued_total_amt), 0) AS sulm_till_final_payment_issued_total_amt,"
				+ " COALESCE(SUM(srlm_till_final_payment_issued_total), 0) AS srlm_till_final_payment_issued_total,COALESCE(SUM(srlm_till_final_payment_issued_total_qty), 0) AS srlm_till_final_payment_issued_total_qty, COALESCE(SUM(srlm_till_final_payment_issued_total_amt), 0) AS srlm_till_final_payment_issued_total_amt,"
				+ " COALESCE(SUM(wcd_till_final_payment_issued_total), 0) AS wcd_till_final_payment_issued_total,COALESCE(SUM(wcd_till_final_payment_issued_total_qty), 0) AS wcd_till_final_payment_issued_total_qty, COALESCE(SUM(wcd_till_final_payment_issued_total_amt), 0) AS wcd_till_final_payment_issued_total_amt,"
				+

				" COALESCE(SUM(wcd_advance_payment_inprocess), 0) AS wcd_advance_payment_inprocess,COALESCE(SUM(wcd_advance_payment_inprocess_total_amt), 0) AS wcd_advance_payment_inprocess_total_amt, COALESCE(SUM(wcd_advance_payment_success), 0) AS wcd_advance_payment_success,COALESCE(SUM(wcd_advance_payment_success_total_amt), 0) AS wcd_advance_payment_success_total_amt,COALESCE(SUM(wcd_advance_payment_failed), 0) AS wcd_advance_payment_failed,COALESCE(SUM(wcd_advance_payment_failed_total_amt), 0) AS wcd_advance_payment_failed_total_amt,"
				+ " COALESCE(SUM(sulm_advance_payment_inprocess), 0) AS sulm_advance_payment_inprocess,COALESCE(SUM(sulm_advance_payment_inprocess_total_amt), 0) AS sulm_advance_payment_inprocess_total_amt, COALESCE(SUM(sulm_advance_payment_success), 0) AS sulm_advance_payment_success,COALESCE(SUM(sulm_advance_payment_success_total_amt), 0) AS sulm_advance_payment_success_total_amt,COALESCE(SUM(sulm_advance_payment_failed), 0) AS sulm_advance_payment_failed,COALESCE(SUM(sulm_advance_payment_failed_total_amt), 0) AS sulm_advance_payment_failed_total_amt,"
				+ " COALESCE(SUM(srlm_advance_payment_inprocess), 0) AS srlm_advance_payment_inprocess,COALESCE(SUM(srlm_advance_payment_inprocess_total_amt), 0) AS srlm_advance_payment_inprocess_total_amt, COALESCE(SUM(srlm_advance_payment_success), 0) AS srlm_advance_payment_success,COALESCE(SUM(srlm_advance_payment_success_total_amt), 0) AS srlm_advance_payment_success_total_amt,COALESCE(SUM(srlm_advance_payment_failed), 0) AS srlm_advance_payment_failed,COALESCE(SUM(srlm_advance_payment_failed_total_amt), 0) AS srlm_advance_payment_failed_total_amt,"
				+

				" COALESCE(SUM(wcd_intermediate_payment_inprocess), 0) AS wcd_intermediate_payment_inprocess,COALESCE(SUM(wcd_intermediate_payment_inprocess_total_amt), 0) AS wcd_intermediate_payment_inprocess_total_amt, COALESCE(SUM(wcd_intermediate_payment_success), 0) AS wcd_intermediate_payment_success,COALESCE(SUM(wcd_intermediate_payment_success_total_amt), 0) AS wcd_intermediate_payment_success_total_amt,COALESCE(SUM(wcd_intermediate_payment_failed), 0) AS wcd_intermediate_payment_failed,COALESCE(SUM(wcd_intermediate_payment_failed_total_amt), 0) AS wcd_intermediate_payment_failed_total_amt,"
				+ " COALESCE(SUM(sulm_intermediate_payment_inprocess), 0) AS sulm_intermediate_payment_inprocess,COALESCE(SUM(sulm_intermediate_payment_inprocess_total_amt), 0) AS sulm_intermediate_payment_inprocess_total_amt, COALESCE(SUM(sulm_intermediate_payment_success), 0) AS sulm_intermediate_payment_success,COALESCE(SUM(sulm_intermediate_payment_success_total_amt), 0) AS sulm_intermediate_payment_success_total_amt,COALESCE(SUM(sulm_intermediate_payment_failed), 0) AS sulm_intermediate_payment_failed,COALESCE(SUM(sulm_intermediate_payment_failed_total_amt), 0) AS sulm_intermediate_payment_failed_total_amt,"
				+ " COALESCE(SUM(srlm_intermediate_payment_inprocess), 0) AS srlm_intermediate_payment_inprocess,COALESCE(SUM(srlm_intermediate_payment_inprocess_total_amt), 0) AS srlm_intermediate_payment_inprocess_total_amt, COALESCE(SUM(srlm_intermediate_payment_success), 0) AS srlm_intermediate_payment_success,COALESCE(SUM(srlm_intermediate_payment_success_total_amt), 0) AS srlm_intermediate_payment_success_total_amt,COALESCE(SUM(srlm_intermediate_payment_failed), 0) AS srlm_intermediate_payment_failed,COALESCE(SUM(srlm_intermediate_payment_failed_total_amt), 0) AS srlm_intermediate_payment_failed_total_amt,"
				+

				" COALESCE(SUM(wcd_final_payment_inprocess), 0) AS wcd_final_payment_inprocess,COALESCE(SUM(wcd_final_payment_inprocess_total_amt), 0) AS wcd_final_payment_inprocess_total_amt, COALESCE(SUM(wcd_final_payment_success), 0) AS wcd_final_payment_success,COALESCE(SUM(wcd_final_payment_success_total_amt), 0) AS wcd_final_payment_success_total_amt,COALESCE(SUM(wcd_final_payment_failed), 0) AS wcd_final_payment_failed,COALESCE(SUM(wcd_final_payment_failed_total_amt), 0) AS wcd_final_payment_failed_total_amt,"
				+ " COALESCE(SUM(sulm_final_payment_inprocess), 0) AS sulm_final_payment_inprocess,COALESCE(SUM(sulm_final_payment_inprocess_total_amt), 0) AS sulm_final_payment_inprocess_total_amt, COALESCE(SUM(sulm_final_payment_success), 0) AS sulm_final_payment_success,COALESCE(SUM(sulm_final_payment_success_total_amt), 0) AS sulm_final_payment_success_total_amt,COALESCE(SUM(sulm_final_payment_failed), 0) AS sulm_final_payment_failed,COALESCE(SUM(sulm_final_payment_failed_total_amt), 0) AS sulm_final_payment_failed_total_amt,"
				+ " COALESCE(SUM(srlm_final_payment_inprocess), 0) AS srlm_final_payment_inprocess,COALESCE(SUM(srlm_final_payment_inprocess_total_amt), 0) AS srlm_final_payment_inprocess_total_amt, COALESCE(SUM(srlm_final_payment_success), 0) AS srlm_final_payment_success,COALESCE(SUM(srlm_final_payment_success_total_amt), 0) AS srlm_final_payment_success_total_amt,COALESCE(SUM(srlm_final_payment_failed), 0) AS srlm_final_payment_failed,COALESCE(SUM(srlm_final_payment_failed_total_amt), 0) AS srlm_final_payment_failed_total_amt,"
				+

				" COALESCE(SUM(wcd_till_advance_payment_inprocess), 0) AS wcd_till_advance_payment_inprocess,COALESCE(SUM(wcd_till_advance_payment_inprocess_total_amt), 0) AS wcd_till_advance_payment_inprocess_total_amt, COALESCE(SUM(wcd_till_advance_payment_success), 0) AS wcd_till_advance_payment_success,COALESCE(SUM(wcd_till_advance_payment_success_total_amt), 0) AS wcd_till_advance_payment_success_total_amt,COALESCE(SUM(wcd_till_advance_payment_failed), 0) AS wcd_till_advance_payment_failed,COALESCE(SUM(wcd_till_advance_payment_failed_total_amt), 0) AS wcd_till_advance_payment_failed_total_amt,"
				+ " COALESCE(SUM(sulm_till_advance_payment_inprocess), 0) AS sulm_till_advance_payment_inprocess,COALESCE(SUM(sulm_till_advance_payment_inprocess_total_amt), 0) AS sulm_till_advance_payment_inprocess_total_amt, COALESCE(SUM(sulm_till_advance_payment_success), 0) AS sulm_till_advance_payment_success,COALESCE(SUM(sulm_till_advance_payment_success_total_amt), 0) AS sulm_till_advance_payment_success_total_amt,COALESCE(SUM(sulm_till_advance_payment_failed), 0) AS sulm_till_advance_payment_failed,COALESCE(SUM(sulm_till_advance_payment_failed_total_amt), 0) AS sulm_till_advance_payment_failed_total_amt,"
				+ " COALESCE(SUM(srlm_till_advance_payment_inprocess), 0) AS srlm_till_advance_payment_inprocess,COALESCE(SUM(srlm_till_advance_payment_inprocess_total_amt), 0) AS srlm_till_advance_payment_inprocess_total_amt, COALESCE(SUM(srlm_till_advance_payment_success), 0) AS srlm_till_advance_payment_success,COALESCE(SUM(srlm_till_advance_payment_success_total_amt), 0) AS srlm_till_advance_payment_success_total_amt,COALESCE(SUM(srlm_till_advance_payment_failed), 0) AS srlm_till_advance_payment_failed,COALESCE(SUM(srlm_till_advance_payment_failed_total_amt), 0) AS srlm_till_advance_payment_failed_total_amt,"
				+

				" COALESCE(SUM(wcd_till_intermediate_payment_inprocess), 0) AS wcd_till_intermediate_payment_inprocess,COALESCE(SUM(wcd_till_intermediate_payment_inprocess_total_amt), 0) AS wcd_till_intermediate_payment_inprocess_total_amt, COALESCE(SUM(wcd_till_intermediate_payment_success), 0) AS wcd_till_intermediate_payment_success,COALESCE(SUM(wcd_till_intermediate_payment_success_total_amt), 0) AS wcd_till_intermediate_payment_success_total_amt,COALESCE(SUM(wcd_till_intermediate_payment_failed), 0) AS wcd_till_intermediate_payment_failed,COALESCE(SUM(wcd_till_intermediate_payment_failed_total_amt), 0) AS wcd_till_intermediate_payment_failed_total_amt,"
				+ " COALESCE(SUM(sulm_till_intermediate_payment_inprocess), 0) AS sulm_till_intermediate_payment_till_inprocess,COALESCE(SUM(sulm_till_intermediate_payment_inprocess_total_amt), 0) AS sulm_till_intermediate_payment_inprocess_total_amt, COALESCE(SUM(sulm_till_intermediate_payment_success), 0) AS sulm_till_intermediate_payment_success,COALESCE(SUM(sulm_till_intermediate_payment_success_total_amt), 0) AS sulm_till_intermediate_payment_success_total_amt,COALESCE(SUM(sulm_till_intermediate_payment_failed), 0) AS sulm_till_intermediate_payment_failed,COALESCE(SUM(sulm_till_intermediate_payment_failed_total_amt), 0) AS sulm_till_intermediate_payment_failed_total_amt,"
				+ " COALESCE(SUM(srlm_till_intermediate_payment_inprocess), 0) AS srlm_till_intermediate_payment_inprocess,COALESCE(SUM(srlm_till_intermediate_payment_inprocess_total_amt), 0) AS srlm_till_intermediate_payment_inprocess_total_amt, COALESCE(SUM(srlm_till_intermediate_payment_success), 0) AS srlm_till_intermediate_payment_success,COALESCE(SUM(srlm_till_intermediate_payment_success_total_amt), 0) AS srlm_till_intermediate_payment_success_total_amt,COALESCE(SUM(srlm_till_intermediate_payment_failed), 0) AS srlm_till_intermediate_payment_failed,COALESCE(SUM(srlm_till_intermediate_payment_failed_total_amt), 0) AS srlm_till_intermediate_payment_failed_total_amt,"
				+

				" COALESCE(SUM(wcd_till_final_payment_inprocess), 0) AS wcd_till_final_payment_inprocess,COALESCE(SUM(wcd_till_final_payment_inprocess_total_amt), 0) AS wcd_till_final_payment_inprocess_total_amt, COALESCE(SUM(wcd_till_final_payment_success), 0) AS wcd_till_final_payment_success,COALESCE(SUM(wcd_till_final_payment_success_total_amt), 0) AS wcd_till_final_payment_success_total_amt,COALESCE(SUM(wcd_till_final_payment_failed), 0) AS wcd_till_final_payment_failed,COALESCE(SUM(wcd_till_final_payment_failed_total_amt), 0) AS wcd_till_final_payment_failed_total_amt,"
				+ " COALESCE(SUM(sulm_till_final_payment_inprocess), 0) AS sulm_till_final_payment_inprocess,COALESCE(SUM(sulm_till_final_payment_inprocess_total_amt), 0) AS sulm_till_final_payment_inprocess_total_amt, COALESCE(SUM(sulm_till_final_payment_success), 0) AS sulm_till_final_payment_success,COALESCE(SUM(sulm_till_final_payment_success_total_amt), 0) AS sulm_till_final_payment_success_total_amt,COALESCE(SUM(sulm_till_final_payment_failed), 0) AS sulm_till_final_payment_failed,COALESCE(SUM(sulm_till_final_payment_failed_total_amt), 0) AS sulm_till_final_payment_failed_total_amt,"
				+ " COALESCE(SUM(srlm_till_final_payment_inprocess), 0) AS srlm_till_final_payment_inprocess,COALESCE(SUM(srlm_till_final_payment_inprocess_total_amt), 0) AS srlm_till_final_payment_inprocess_total_amt, COALESCE(SUM(srlm_till_final_payment_success), 0) AS srlm_till_final_payment_success,COALESCE(SUM(srlm_till_final_payment_success_total_amt), 0) AS srlm_till_final_payment_success_total_amt,COALESCE(SUM(srlm_till_final_payment_failed), 0) AS srlm_till_final_payment_failed,COALESCE(SUM(srlm_till_final_payment_failed_total_amt), 0) AS srlm_till_final_payment_failed_total_amt,"
				+

				" COALESCE(SUM(sulm_delivered_qty), 0) AS sulm_delivered_qty,COALESCE(SUM(sulm_rejected_qty), 0) AS sulm_rejected_qty, COALESCE(SUM(sulm_short_sell), 0) AS sulm_short_sell,COALESCE(SUM(sulm_delvered_order), 0) AS sulm_delvered_order,COALESCE(SUM(sulm_partial_delvered_order), 0) AS sulm_partial_delvered_order,"
				+ " COALESCE(SUM(srlm_delivered_qty), 0) AS srlm_delivered_qty,COALESCE(SUM(srlm_rejected_qty), 0) AS srlm_rejected_qty, COALESCE(SUM(srlm_short_sell), 0) AS srlm_short_sell,COALESCE(SUM(srlm_delvered_order), 0) AS srlm_delvered_order,COALESCE(SUM(srlm_partial_delvered_order), 0) AS srlm_partial_delvered_order,"
				+ " COALESCE(SUM(wcd_delivered_qty), 0) AS wcd_delivered_qty,COALESCE(SUM(wcd_rejected_qty), 0) AS wcd_rejected_qty, COALESCE(SUM(wcd_short_sell), 0) AS wcd_short_sell,COALESCE(SUM(wcd_delvered_order), 0) AS wcd_delvered_order,COALESCE(SUM(wcd_partial_delvered_order), 0) AS wcd_partial_delvered_order,"
				+

				" COALESCE(SUM(sulm_delvered_stitched_order), 0) AS sulm_delvered_stitched_order,COALESCE(SUM(sulm_partial_delvered_stitched_order), 0) AS sulm_partial_delvered_stitched_order,COALESCE(SUM(sulm_stitched_qty), 0) AS sulm_stitched_qty,COALESCE(SUM(sulm_ready_to_delivered_order), 0) AS sulm_ready_to_delivered_order,COALESCE(SUM(sulm_partial_ready_to_delivered_order), 0) AS sulm_partial_ready_to_delivered_order,COALESCE(SUM(sulm_ready_to_delivered_qty), 0) AS sulm_ready_to_delivered_qty,COALESCE(SUM(sulm_ready_to_rejected_qty), 0) AS sulm_ready_to_rejected_qty,"
				+ " COALESCE(SUM(srlm_delvered_stitched_order), 0) AS srlm_delvered_stitched_order,COALESCE(SUM(srlm_partial_delvered_stitched_order), 0) AS srlm_partial_delvered_stitched_order,COALESCE(SUM(srlm_stitched_qty), 0) AS srlm_stitched_qty,COALESCE(SUM(srlm_ready_to_delivered_order), 0) AS srlm_ready_to_delivered_order,COALESCE(SUM(srlm_partial_ready_to_delivered_order), 0) AS srlm_partial_ready_to_delivered_order, COALESCE(SUM(srlm_ready_to_delivered_qty), 0) AS srlm_ready_to_delivered_qty,COALESCE(SUM(srlm_ready_to_rejected_qty), 0) AS srlm_ready_to_rejected_qty,"
				+ " COALESCE(SUM(wcd_delvered_stitched_order), 0) AS wcd_delvered_stitched_order,COALESCE(SUM(wcd_partial_delvered_stitched_order), 0) AS wcd_partial_delvered_stitched_order,COALESCE(SUM(wcd_stitched_qty), 0) AS wcd_stitched_qty,COALESCE(SUM(wcd_ready_to_delivered_order), 0) AS wcd_ready_to_delivered_order,COALESCE(SUM(wcd_partial_ready_to_delivered_order), 0) AS wcd_partial_ready_to_delivered_order, COALESCE(SUM(wcd_ready_to_delivered_qty), 0) AS wcd_ready_to_delivered_qty,COALESCE(SUM(wcd_ready_to_rejected_qty), 0) AS wcd_ready_to_rejected_qty"
				+

				"";

		String compQuery = "WHERE 1 ";
		String selectColumnTotal = selectColumn;

		String ruralurban = requestMap.get("ruralurban");
		if (ruralurban != null && !ruralurban.equals("")) {
			int isUrban = (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0;
			compQuery += " AND A.is_urban= " + isUrban;
		}

		String district = requestMap.get("district");
		if (district != null && !district.equals("")) {
			compQuery += " AND A.district_demography_id = " + district;
		}

		String localbody = requestMap.get("localbody");
		if (localbody != null && !localbody.equals("")) {
			compQuery += " AND A.localbody_demography_id = " + localbody;
		}

		String block = requestMap.get("block");
		if (block != null && !block.equals("")) {
			compQuery += " AND A.block_demography_id = " + block;
		}
		// requestMap.put("educationBlock", educationBlock);

		String educationBlock = requestMap.get("educationBlock");
		if (educationBlock != null && !educationBlock.equals("")) {
			compQuery += " AND A.educationblock_demography_id = " + educationBlock;
		}

		String sessionId = requestMap.get("sessionId");
		if (sessionId != null && !sessionId.equals("")) {
			compQuery += " AND A.session_id = " + sessionId + " ";
		} else {
			sessionId = schoolMasterService.fetchDefaultSessionId();
			compQuery += " AND A.session_id = " + sessionId + " ";
		}

		dashBoardDataJson.setSessionId(sessionId);

		try {
			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)
					&& parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK) {
				LocationBean location = SUPUtil.getLocationParentDemography(parentDemography.getDemoGraphyId());

				compQuery += " AND ( (A.educationblock_demography_id = " + parentDemography.getDemoGraphyId()
						+ ") OR  (A.district_demography_id = " + location.getDistrict().getDemoGraphyId()
						+ " AND A.educationblock_demography_id=0 ) )";
			} else {
				compQuery += SUPUtil.demoGraphyQuery(parentDemography);
			}
			Map<String, String> schoolDataTotal = new LinkedHashMap<>();
			Map<String, String> sulmDataTotal = null;
			Map<String, String> srlmDataTotal = null;
			Map<String, String> wcdDataTotal = null;

			Map<String, String> sulmOrderTotal = null;
			Map<String, String> srlmOrderTotal = null;
			Map<String, String> wcdOrderTotal = null;

			Map<String, String> sulmOrderApprovedChild = new LinkedHashMap<>();
			Map<String, String> sulmAdvancePaymentApprovedChild = new LinkedHashMap<>();
			Map<String, String> sulmAdvancePaymentIssueChild = new LinkedHashMap<>();
			Map<String, String> sulmAdvancePaymentStatusChild = new LinkedHashMap<>();

			Map<String, String> sulmIntermediatePaymentApprovedChild = new LinkedHashMap<>();
			Map<String, String> sulmIntermediatePaymentIssueChild = new LinkedHashMap<>();
			Map<String, String> sulmIntermediatePaymentStatusChild = new LinkedHashMap<>();

			Map<String, String> sulmFinalPaymentApprovedChild = new LinkedHashMap<>();
			Map<String, String> sulmFinalPaymentIssueChild = new LinkedHashMap<>();
			Map<String, String> sulmFinalPaymentStatusChild = new LinkedHashMap<>();
			Map<String, String> sulmDeliveryData = new LinkedHashMap<>();
			Map<String, String> sulmDeliveryDataAsPerSHG = new LinkedHashMap<>();

			Map<String, String> srlmOrderApprovedChild = new LinkedHashMap<>();
			Map<String, String> srlmAdvancePaymentApprovedChild = new LinkedHashMap<>();
			Map<String, String> srlmAdvancePaymentIssueChild = new LinkedHashMap<>();
			Map<String, String> srlmAdvancePaymentStatusChild = new LinkedHashMap<>();

			Map<String, String> srlmIntermediatePaymentApprovedChild = new LinkedHashMap<>();
			Map<String, String> srlmIntermediatePaymentIssueChild = new LinkedHashMap<>();
			Map<String, String> srlmIntermediatePaymentStatusChild = new LinkedHashMap<>();

			Map<String, String> srlmFinalPaymentApprovedChild = new LinkedHashMap<>();
			Map<String, String> srlmFinalPaymentIssueChild = new LinkedHashMap<>();
			Map<String, String> srlmFinalPaymentStatusChild = new LinkedHashMap<>();
			Map<String, String> srlmDeliveryData = new LinkedHashMap<>();
			Map<String, String> srlmDeliveryDataAsPerSHG = new LinkedHashMap<>();

			Map<String, String> wcdOrderApprovedChild = new LinkedHashMap<>();
			Map<String, String> wcdAdvancePaymentApprovedChild = new LinkedHashMap<>();
			Map<String, String> wcdAdvancePaymentIssueChild = new LinkedHashMap<>();
			Map<String, String> wcdAdvancePaymentStatusChild = new LinkedHashMap<>();

			Map<String, String> wcdIntermediatePaymentApprovedChild = new LinkedHashMap<>();
			Map<String, String> wcdIntermediatePaymentIssueChild = new LinkedHashMap<>();
			Map<String, String> wcdIntermediatePaymentStatusChild = new LinkedHashMap<>();

			Map<String, String> wcdFinalPaymentApprovedChild = new LinkedHashMap<>();
			Map<String, String> wcdFinalPaymentIssueChild = new LinkedHashMap<>();
			Map<String, String> wcdFinalPaymentStatusChild = new LinkedHashMap<>();
			Map<String, String> wcdDeliveryData = new LinkedHashMap<>();
			Map<String, String> wcdDeliveryDataAsPerSHG = new LinkedHashMap<>();

			Map<String, String> OrderSummery = new LinkedHashMap<>();

			BigDecimal workkOrderCreated = new BigDecimal(0);
			BigDecimal workkOrderCreatedSchool = new BigDecimal(0);
			BigDecimal schoolTotal = new BigDecimal(0);
			BigDecimal schoolTotalStudent = new BigDecimal(0);
			BigDecimal workkOrderCreatedUniform = new BigDecimal(0);
			BigDecimal workkOrderCreatedAmount = new BigDecimal(0);

			BigDecimal fundReleased = new BigDecimal(0);
			BigDecimal fundReleasedQty = new BigDecimal(0);
			BigDecimal fundReleasedAmount = new BigDecimal(0);
			BigDecimal paymentSucc = new BigDecimal(0);
			BigDecimal paymentSuccAmount = new BigDecimal(0);

			BigDecimal deliveredQty = new BigDecimal(0);
			BigDecimal rejectedQty = new BigDecimal(0);
			BigDecimal shortSell = new BigDecimal(0);
			BigDecimal delveredOrder = new BigDecimal(0);
			BigDecimal partialDelveredOrder = new BigDecimal(0);

			BigDecimal stitchedQty = new BigDecimal(0);
			BigDecimal delveredStitchedOrder = new BigDecimal(0);
			BigDecimal partialDelveredStitchedOrder = new BigDecimal(0);
			BigDecimal readyToDeliveredOrder = new BigDecimal(0);
			BigDecimal partialReadyToDeliveredOrder = new BigDecimal(0);
			BigDecimal readyToDeliveredQty = new BigDecimal(0);
			BigDecimal readyTorejectedQty = new BigDecimal(0);

			if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
				compQuery += " AND is_urban=1 ";
				sulmDataTotal = new LinkedHashMap();
				sulmOrderTotal = new LinkedHashMap();
				columnNames = "school_total,boys,girls,school_data_finalized,school_total_order_2020,"
						// +
						// "srlm_total_shg,srlm_is_interested_for_stiching,srlm_approved_shg,srlm_stiching_capacity,"
						+ "sulm_total_shg,sulm_is_interested_for_stiching,sulm_approved_shg,sulm_stiching_capacity,"
						// +
						// "wcd_total_shg,wcd_is_interested_for_stiching,wcd_approved_shg,wcd_stiching_capacity,"
						+ "sulm_work_order_created_total,sulm_work_order_created_total_qty,sulm_work_order_created_total_amt,"
						// +
						// "srlm_work_order_created_total,srlm_work_order_created_total_qty,srlm_work_order_created_total_amt,"
						// +
						// "wcd_work_order_created_total,wcd_work_order_created_total_qty,wcd_work_order_created_total_amt,"

						+ "sulm_advance_payment_approve_total,sulm_advance_payment_approve_total_qty,sulm_advance_payment_approve_total_amt,"
						// +
						// "sulm_till_advance_payment_approve_total,sulm_till_advance_payment_approve_total_qty,sulm_till_advance_payment_approve_total_amt,"
						// +
						// "srlm_advance_payment_approve_total,srlm_advance_payment_approve_total_qty,srlm_advance_payment_approve_total_amt,"
						// +
						// "srlm_till_advance_payment_approve_total,srlm_till_advance_payment_approve_total_qty,srlm_till_advance_payment_approve_total_amt,"
						// +
						// "wcd_advance_payment_approve_total,wcd_advance_payment_approve_total_qty,wcd_advance_payment_approve_total_amt,"
						// +
						// "wcd_till_advance_payment_approve_total,wcd_till_advance_payment_approve_total_qty,wcd_till_advance_payment_approve_total_amt,"

						+ "sulm_advance_payment_issued_total,sulm_advance_payment_issued_total_qty,sulm_advance_payment_issued_total_amt,"
						// +
						// "sulm_till_advance_payment_issued_total,sulm_till_advance_payment_issued_total_qty,sulm_till_advance_payment_issued_total_amt,"
						// +
						// "srlm_advance_payment_issued_total,srlm_advance_payment_issued_total_qty,srlm_advance_payment_issued_total_amt,"
						// +
						// "srlm_till_advance_payment_issued_total,srlm_till_advance_payment_issued_total_qty,srlm_till_advance_payment_issued_total_amt,"
						// +
						// "wcd_advance_payment_issued_total,wcd_advance_payment_issued_total_qty,wcd_advance_payment_issued_total_amt,"
						// +
						// "wcd_till_advance_payment_issued_total,wcd_till_advance_payment_issued_total_qty,wcd_till_advance_payment_issued_total_amt,"

						+ "sulm_intermediate_payment_approve_total,sulm_intermediate_payment_approve_total_qty,sulm_intermediate_payment_approve_total_amt,"
						// +
						// "sulm_till_intermediate_payment_approve_total,sulm_till_intermediate_payment_approve_total_qty,sulm_till_intermediate_payment_approve_total_amt,"
						// +
						// "srlm_intermediate_payment_approve_total,srlm_intermediate_payment_approve_total_qty,srlm_intermediate_payment_approve_total_amt,"
						// +
						// "srlm_till_intermediate_payment_approve_total,srlm_till_intermediate_payment_approve_total_qty,srlm_till_intermediate_payment_approve_total_amt,"
						// +
						// "wcd_intermediate_payment_approve_total,wcd_intermediate_payment_approve_total_qty,wcd_intermediate_payment_approve_total_amt,"
						// +
						// "wcd_till_intermediate_payment_approve_total,wcd_till_intermediate_payment_approve_total_qty,wcd_till_intermediate_payment_approve_total_amt,"

						+ "sulm_intermediate_payment_issued_total,sulm_intermediate_payment_issued_total_qty,sulm_intermediate_payment_issued_total_amt,"
						// +
						// "sulm_till_intermediate_payment_issued_total,sulm_till_intermediate_payment_issued_total_qty,sulm_till_intermediate_payment_issued_total_amt,"
						// +
						// "srlm_intermediate_payment_issued_total,srlm_intermediate_payment_issued_total_qty,srlm_intermediate_payment_issued_total_amt,"
						// +
						// "srlm_till_intermediate_payment_issued_total,srlm_till_intermediate_payment_issued_total_qty,srlm_till_intermediate_payment_issued_total_amt,"
						// +
						// "wcd_intermediate_payment_issued_total,wcd_intermediate_payment_issued_total_qty,wcd_intermediate_payment_issued_total_amt,"
						// +
						// "wcd_till_intermediate_payment_issued_total,wcd_till_intermediate_payment_issued_total_qty,wcd_till_intermediate_payment_issued_total_amt,"

						+ "sulm_final_payment_approve_total,sulm_final_payment_approve_total_qty,sulm_final_payment_approve_total_amt,"
						// +
						// "sulm_till_final_payment_approve_total,sulm_till_final_payment_approve_total_qty,sulm_till_final_payment_approve_total_amt,"
						// +
						// "srlm_final_payment_approve_total,srlm_final_payment_approve_total_qty,srlm_final_payment_approve_total_amt,"
						// +
						// "srlm_till_final_payment_approve_total,srlm_till_final_payment_approve_total_qty,srlm_till_final_payment_approve_total_amt,"
						// +
						// "wcd_final_payment_approve_total,wcd_final_payment_approve_total_qty,wcd_final_payment_approve_total_amt,"
						// +
						// "wcd_till_final_payment_approve_total,wcd_till_final_payment_approve_total_qty,wcd_till_final_payment_approve_total_amt,"

						+ "sulm_final_payment_issued_total,sulm_final_payment_issued_total_qty,sulm_final_payment_issued_total_amt,"
						// +
						// "sulm_till_final_payment_issued_total,sulm_till_final_payment_issued_total_qty,sulm_till_final_payment_issued_total_amt,"
						// +
						// "srlm_final_payment_issued_total,srlm_final_payment_issued_total_qty,srlm_final_payment_issued_total_amt,"
						// +
						// "srlm_till_final_payment_issued_total,srlm_till_final_payment_issued_total_qty,srlm_till_final_payment_issued_total_amt,"
						// +
						// "wcd_final_payment_issued_total,wcd_final_payment_issued_total_qty,wcd_final_payment_issued_total_amt,"
						// +
						// "wcd_till_final_payment_issued_total,wcd_till_final_payment_issued_total_qty,wcd_till_final_payment_issued_total_amt,"

						+ "sulm_advance_payment_inprocess,sulm_advance_payment_inprocess_total_amt,sulm_advance_payment_success,sulm_advance_payment_success_total_amt,sulm_advance_payment_failed,sulm_advance_payment_failed_total_amt,sulm_till_advance_payment_failed,sulm_till_advance_payment_failed_total_amt,"
						// +
						// "sulm_till_advance_payment_inprocess,sulm_till_advance_payment_inprocess_total_amt,sulm_till_advance_payment_success,sulm_till_advance_payment_success_total_amt,"

						// +
						// "srlm_advance_payment_inprocess,srlm_advance_payment_inprocess_total_amt,srlm_advance_payment_success,srlm_advance_payment_success_total_amt,srlm_advance_payment_failed,srlm_advance_payment_failed_total_amt,srlm_till_advance_payment_failed,srlm_till_advance_payment_failed_total_amt,"
						// +
						// "srlm_till_advance_payment_inprocess,srlm_till_advance_payment_inprocess_total_amt,srlm_till_advance_payment_success,srlm_till_advance_payment_success_total_amt,"

						// +
						// "wcd_advance_payment_inprocess,wcd_advance_payment_inprocess_total_amt,wcd_advance_payment_success,wcd_advance_payment_success_total_amt,wcd_advance_payment_failed,wcd_advance_payment_failed_total_amt,wcd_till_advance_payment_failed,wcd_till_advance_payment_failed_total_amt,"
						// +
						// "wcd_till_advance_payment_inprocess,wcd_till_advance_payment_inprocess_total_amt,wcd_till_advance_payment_success,wcd_till_advance_payment_success_total_amt,"

						+ "sulm_intermediate_payment_inprocess,sulm_intermediate_payment_inprocess_total_amt,sulm_intermediate_payment_success,sulm_intermediate_payment_success_total_amt,sulm_intermediate_payment_failed,sulm_intermediate_payment_failed_total_amt,sulm_till_intermediate_payment_failed,sulm_till_intermediate_payment_failed_total_amt,"
						// +
						// "sulm_till_intermediate_payment_inprocess,sulm_till_intermediate_payment_inprocess_total_amt,sulm_till_intermediate_payment_success,sulm_till_intermediate_payment_success_total_amt,"

						// +
						// "srlm_intermediate_payment_inprocess,srlm_intermediate_payment_inprocess_total_amt,srlm_intermediate_payment_success,srlm_intermediate_payment_success_total_amt,srlm_intermediate_payment_failed,srlm_intermediate_payment_failed_total_amt,srlm_till_intermediate_payment_failed,srlm_till_intermediate_payment_failed_total_amt,"
						// +
						// "srlm_till_intermediate_payment_inprocess,srlm_till_intermediate_payment_inprocess_total_amt,srlm_till_intermediate_payment_success,srlm_till_intermediate_payment_success_total_amt,"

						// +
						// "wcd_intermediate_payment_inprocess,wcd_intermediate_payment_inprocess_total_amt,wcd_intermediate_payment_success,wcd_intermediate_payment_success_total_amt,wcd_intermediate_payment_failed,wcd_intermediate_payment_failed_total_amt,wcd_till_intermediate_payment_failed,wcd_till_intermediate_payment_failed_total_amt,"
						// +
						// "wcd_till_intermediate_payment_inprocess,wcd_till_intermediate_payment_inprocess_total_amt,wcd_till_intermediate_payment_success,wcd_till_intermediate_payment_success_total_amt,"

						+ "sulm_final_payment_inprocess,sulm_final_payment_inprocess_total_amt,sulm_final_payment_success,sulm_final_payment_success_total_amt,sulm_final_payment_failed,sulm_final_payment_failed_total_amt,sulm_till_final_payment_failed,sulm_till_final_payment_failed_total_amt,"
						+
						// +
						// "sulm_till_final_payment_inprocess,sulm_till_final_payment_inprocess_total_amt,sulm_till_final_payment_success,sulm_till_final_payment_success_total_amt,"

						// +
						// "srlm_final_payment_inprocess,srlm_final_payment_inprocess_total_amt,srlm_final_payment_success,srlm_final_payment_success_total_amt,srlm_final_payment_failed,srlm_final_payment_failed_total_amt,srlm_till_final_payment_failed,srlm_till_final_payment_failed_total_amt,"
						// +
						// "srlm_till_final_payment_inprocess,srlm_till_final_payment_inprocess_total_amt,srlm_till_final_payment_success,srlm_till_final_payment_success_total_amt,"

						// +
						// "wcd_final_payment_inprocess,wcd_final_payment_inprocess_total_amt,wcd_final_payment_success,wcd_final_payment_success_total_amt,wcd_final_payment_failed,wcd_final_payment_failed_total_amt,wcd_till_final_payment_failed,wcd_till_final_payment_failed_total_amt,"
						// +
						// "wcd_till_final_payment_inprocess,wcd_till_final_payment_inprocess_total_amt,wcd_till_final_payment_success,wcd_till_final_payment_success_total_amt,"
						"sulm_delivered_qty,sulm_rejected_qty,sulm_delvered_order,sulm_partial_delvered_order," +
						// " srlm_delivered_qty,srlm_rejected_qty,
						// srlm_delvered_order,srlm_partial_delvered_order,"+
						// " wcd_delivered_qty,wcd_rejected_qty,
						// wcd_delvered_order,wcd_partial_delvered_order,"+
						"sulm_delvered_stitched_order,sulm_partial_delvered_stitched_order,sulm_stitched_qty,sulm_ready_to_delivered_order,sulm_partial_ready_to_delivered_order,sulm_ready_to_delivered_qty,"
						+
						// "srlm_delvered_stitched_order,srlm_partial_delvered_stitched_order,srlm_stitched_qty,srlm_ready_to_delivered_order,srlm_partial_ready_to_delivered_order,srlm_ready_to_delivered_qty,"+
						// "wcd_delvered_stitched_order,wcd_partial_delvered_stitched_order,wcd_stitched_qty,wcd_ready_to_delivered_order,wcd_partial_ready_to_delivered_order,wcd_ready_to_delivered_qty,"+

						"";

				if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
					columnNamesTotal = columnNames;
					columnNames = "district," + columnNames;
					groupByColumn = "district_demography_id ORDER BY district";
				} else if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
					columnNamesTotal = columnNames;
					columnNames = "localbody," + columnNames;
					groupByColumn = "localbody_demography_id ORDER BY localbody";
				}
			} else if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {

				srlmDataTotal = new LinkedHashMap();
				srlmOrderTotal = new LinkedHashMap();
				compQuery += " AND is_urban=0 ";
				columnNames = "school_total,boys,girls,school_data_finalized,school_total_order_2020,"
						+ "srlm_total_shg,srlm_is_interested_for_stiching,srlm_approved_shg,srlm_stiching_capacity,"
						// +
						// "sulm_total_shg,sulm_is_interested_for_stiching,sulm_approved_shg,sulm_stiching_capacity,"
						// +
						// "wcd_total_shg,wcd_is_interested_for_stiching,wcd_approved_shg,wcd_stiching_capacity,"
						// +
						// "sulm_work_order_created_total,sulm_work_order_created_total_qty,sulm_work_order_created_total_amt,"
						+ "srlm_work_order_created_total,srlm_work_order_created_total_qty,srlm_work_order_created_total_amt,"
						// +
						// "wcd_work_order_created_total,wcd_work_order_created_total_qty,wcd_work_order_created_total_amt,"

						// +"sulm_advance_payment_approve_total,sulm_advance_payment_approve_total_qty,sulm_advance_payment_approve_total_amt,"
						// +
						// "sulm_till_advance_payment_approve_total,sulm_till_advance_payment_approve_total_qty,sulm_till_advance_payment_approve_total_amt,"
						+ "srlm_advance_payment_approve_total,srlm_advance_payment_approve_total_qty,srlm_advance_payment_approve_total_amt,"
						// +
						// "srlm_till_advance_payment_approve_total,srlm_till_advance_payment_approve_total_qty,srlm_till_advance_payment_approve_total_amt,"
						// +
						// "wcd_advance_payment_approve_total,wcd_advance_payment_approve_total_qty,wcd_advance_payment_approve_total_amt,"
						// +
						// "wcd_till_advance_payment_approve_total,wcd_till_advance_payment_approve_total_qty,wcd_till_advance_payment_approve_total_amt,"

						// +
						// "sulm_advance_payment_issued_total,sulm_advance_payment_issued_total_qty,sulm_advance_payment_issued_total_amt,"
						// +
						// "sulm_till_advance_payment_issued_total,sulm_till_advance_payment_issued_total_qty,sulm_till_advance_payment_issued_total_amt,"
						+ "srlm_advance_payment_issued_total,srlm_advance_payment_issued_total_qty,srlm_advance_payment_issued_total_amt,"
						// +
						// "srlm_till_advance_payment_issued_total,srlm_till_advance_payment_issued_total_qty,srlm_till_advance_payment_issued_total_amt,"
						// +
						// "wcd_advance_payment_issued_total,wcd_advance_payment_issued_total_qty,wcd_advance_payment_issued_total_amt,"
						// +
						// "wcd_till_advance_payment_issued_total,wcd_till_advance_payment_issued_total_qty,wcd_till_advance_payment_issued_total_amt,"

						// +"sulm_intermediate_payment_approve_total,sulm_intermediate_payment_approve_total_qty,sulm_intermediate_payment_approve_total_amt,"
						// +
						// "sulm_till_intermediate_payment_approve_total,sulm_till_intermediate_payment_approve_total_qty,sulm_till_intermediate_payment_approve_total_amt,"
						+ "srlm_intermediate_payment_approve_total,srlm_intermediate_payment_approve_total_qty,srlm_intermediate_payment_approve_total_amt,"
						// +
						// "srlm_till_intermediate_payment_approve_total,srlm_till_intermediate_payment_approve_total_qty,srlm_till_intermediate_payment_approve_total_amt,"
						// +
						// "wcd_intermediate_payment_approve_total,wcd_intermediate_payment_approve_total_qty,wcd_intermediate_payment_approve_total_amt,"
						// +
						// "wcd_till_intermediate_payment_approve_total,wcd_till_intermediate_payment_approve_total_qty,wcd_till_intermediate_payment_approve_total_amt,"

						// +
						// "sulm_intermediate_payment_issued_total,sulm_intermediate_payment_issued_total_qty,sulm_intermediate_payment_issued_total_amt,"
						// +
						// "sulm_till_intermediate_payment_issued_total,sulm_till_intermediate_payment_issued_total_qty,sulm_till_intermediate_payment_issued_total_amt,"
						+ "srlm_intermediate_payment_issued_total,srlm_intermediate_payment_issued_total_qty,srlm_intermediate_payment_issued_total_amt,"
						// +
						// "srlm_till_intermediate_payment_issued_total,srlm_till_intermediate_payment_issued_total_qty,srlm_till_intermediate_payment_issued_total_amt,"
						// +
						// "wcd_intermediate_payment_issued_total,wcd_intermediate_payment_issued_total_qty,wcd_intermediate_payment_issued_total_amt,"
						// +
						// "wcd_till_intermediate_payment_issued_total,wcd_till_intermediate_payment_issued_total_qty,wcd_till_intermediate_payment_issued_total_amt,"

						// +"sulm_final_payment_approve_total,sulm_final_payment_approve_total_qty,sulm_final_payment_approve_total_amt,"
						// +
						// "sulm_till_final_payment_approve_total,sulm_till_final_payment_approve_total_qty,sulm_till_final_payment_approve_total_amt,"
						+ "srlm_final_payment_approve_total,srlm_final_payment_approve_total_qty,srlm_final_payment_approve_total_amt,"
						// +
						// "srlm_till_final_payment_approve_total,srlm_till_final_payment_approve_total_qty,srlm_till_final_payment_approve_total_amt,"
						// +
						// "wcd_final_payment_approve_total,wcd_final_payment_approve_total_qty,wcd_final_payment_approve_total_amt,"
						// +
						// "wcd_till_final_payment_approve_total,wcd_till_final_payment_approve_total_qty,wcd_till_final_payment_approve_total_amt,"

						// +
						// "sulm_final_payment_issued_total,sulm_final_payment_issued_total_qty,sulm_final_payment_issued_total_amt,"
						// +
						// "sulm_till_final_payment_issued_total,sulm_till_final_payment_issued_total_qty,sulm_till_final_payment_issued_total_amt,"
						+ "srlm_final_payment_issued_total,srlm_final_payment_issued_total_qty,srlm_final_payment_issued_total_amt,"
						// +
						// "srlm_till_final_payment_issued_total,srlm_till_final_payment_issued_total_qty,srlm_till_final_payment_issued_total_amt,"
						// +
						// "wcd_final_payment_issued_total,wcd_final_payment_issued_total_qty,wcd_final_payment_issued_total_amt,"
						// +
						// "wcd_till_final_payment_issued_total,wcd_till_final_payment_issued_total_qty,wcd_till_final_payment_issued_total_amt,"

						// +
						// "sulm_advance_payment_inprocess,sulm_advance_payment_inprocess_total_amt,sulm_advance_payment_success,sulm_advance_payment_success_total_amt,sulm_advance_payment_failed,sulm_advance_payment_failed_total_amt,sulm_till_advance_payment_failed,sulm_till_advance_payment_failed_total_amt,"
						// +
						// "sulm_till_advance_payment_inprocess,sulm_till_advance_payment_inprocess_total_amt,sulm_till_advance_payment_success,sulm_till_advance_payment_success_total_amt,"

						+ "srlm_advance_payment_inprocess,srlm_advance_payment_inprocess_total_amt,srlm_advance_payment_success,srlm_advance_payment_success_total_amt,srlm_advance_payment_failed,srlm_advance_payment_failed_total_amt,srlm_till_advance_payment_failed,srlm_till_advance_payment_failed_total_amt,"
						// +
						// "srlm_till_advance_payment_inprocess,srlm_till_advance_payment_inprocess_total_amt,srlm_till_advance_payment_success,srlm_till_advance_payment_success_total_amt,"

						// +
						// "wcd_advance_payment_inprocess,wcd_advance_payment_inprocess_total_amt,wcd_advance_payment_success,wcd_advance_payment_success_total_amt,wcd_advance_payment_failed,wcd_advance_payment_failed_total_amt,wcd_till_advance_payment_failed,wcd_till_advance_payment_failed_total_amt,"
						// +
						// "wcd_till_advance_payment_inprocess,wcd_till_advance_payment_inprocess_total_amt,wcd_till_advance_payment_success,wcd_till_advance_payment_success_total_amt,"

						// +
						// "sulm_intermediate_payment_inprocess,sulm_intermediate_payment_inprocess_total_amt,sulm_intermediate_payment_success,sulm_intermediate_payment_success_total_amt,sulm_intermediate_payment_failed,sulm_intermediate_payment_failed_total_amt,sulm_till_intermediate_payment_failed,sulm_till_intermediate_payment_failed_total_amt,"
						// +
						// "sulm_till_intermediate_payment_inprocess,sulm_till_intermediate_payment_inprocess_total_amt,sulm_till_intermediate_payment_success,sulm_till_intermediate_payment_success_total_amt,"

						+ "srlm_intermediate_payment_inprocess,srlm_intermediate_payment_inprocess_total_amt,srlm_intermediate_payment_success,srlm_intermediate_payment_success_total_amt,srlm_intermediate_payment_failed,srlm_intermediate_payment_failed_total_amt,srlm_till_intermediate_payment_failed,srlm_till_intermediate_payment_failed_total_amt,"
						// +
						// "srlm_till_intermediate_payment_inprocess,srlm_till_intermediate_payment_inprocess_total_amt,srlm_till_intermediate_payment_success,srlm_till_intermediate_payment_success_total_amt,"

						// +
						// "wcd_intermediate_payment_inprocess,wcd_intermediate_payment_inprocess_total_amt,wcd_intermediate_payment_success,wcd_intermediate_payment_success_total_amt,wcd_intermediate_payment_failed,wcd_intermediate_payment_failed_total_amt,wcd_till_intermediate_payment_failed,wcd_till_intermediate_payment_failed_total_amt,"
						// +
						// "wcd_till_intermediate_payment_inprocess,wcd_till_intermediate_payment_inprocess_total_amt,wcd_till_intermediate_payment_success,wcd_till_intermediate_payment_success_total_amt,"

						// +
						// "sulm_final_payment_inprocess,sulm_final_payment_inprocess_total_amt,sulm_final_payment_success,sulm_final_payment_success_total_amt,sulm_final_payment_failed,sulm_final_payment_failed_total_amt,sulm_till_final_payment_failed,sulm_till_final_payment_failed_total_amt,"
						// +
						// "sulm_till_final_payment_inprocess,sulm_till_final_payment_inprocess_total_amt,sulm_till_final_payment_success,sulm_till_final_payment_success_total_amt,"

						+ "srlm_final_payment_inprocess,srlm_final_payment_inprocess_total_amt,srlm_final_payment_success,srlm_final_payment_success_total_amt,srlm_final_payment_failed,srlm_final_payment_failed_total_amt,srlm_till_final_payment_failed,srlm_till_final_payment_failed_total_amt,"
						+
						// +
						// "srlm_till_final_payment_inprocess,srlm_till_final_payment_inprocess_total_amt,srlm_till_final_payment_success,srlm_till_final_payment_success_total_amt,"

						// +
						// "wcd_final_payment_inprocess,wcd_final_payment_inprocess_total_amt,wcd_final_payment_success,wcd_final_payment_success_total_amt,wcd_final_payment_failed,wcd_final_payment_failed_total_amt,wcd_till_final_payment_failed,wcd_till_final_payment_failed_total_amt,"
						// +
						// "wcd_till_final_payment_inprocess,wcd_till_final_payment_inprocess_total_amt,wcd_till_final_payment_success,wcd_till_final_payment_success_total_amt,"
						// "sulm_delivered_qty,sulm_rejected_qty,sulm_delvered_order,sulm_partial_delvered_order,"+
						"srlm_delivered_qty,srlm_rejected_qty,srlm_delvered_order,srlm_partial_delvered_order," +
						// "
						// wcd_delivered_qty,wcd_rejected_qty,wcd_delvered_order,wcd_partial_delvered_order,"+

						// "sulm_delvered_stitched_order,sulm_partial_delvered_stitched_order,sulm_stitched_qty,sulm_ready_to_delivered_order,sulm_partial_ready_to_delivered_order,sulm_ready_to_delivered_qty,"+
						"srlm_delvered_stitched_order,srlm_partial_delvered_stitched_order,srlm_stitched_qty,srlm_ready_to_delivered_order,srlm_partial_ready_to_delivered_order,srlm_ready_to_delivered_qty,"
						+
						// "wcd_delvered_stitched_order,wcd_partial_delvered_stitched_order,wcd_stitched_qty,wcd_ready_to_delivered_order,wcd_partial_ready_to_delivered_order,wcd_ready_to_delivered_qty,"+
						"";

				if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
					columnNamesTotal = columnNames;
					columnNames = "district," + columnNames;
					groupByColumn = "district_demography_id ORDER BY district";
				} else if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT
						|| parentDemography.getDemographyTypeBean()
								.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK) {
					columnNamesTotal = columnNames;
					columnNames = "block," + columnNames;
					groupByColumn = "block_demography_id ORDER BY block";
				}
			} else if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
				wcdDataTotal = new LinkedHashMap();
				wcdOrderTotal = new LinkedHashMap();

				compQuery += " AND is_urban=0 ";
				columnNames = "school_total,boys,girls,school_data_finalized,school_total_order_2020,"
						// +
						// "srlm_total_shg,srlm_is_interested_for_stiching,srlm_approved_shg,srlm_stiching_capacity,"
						// +
						// "sulm_total_shg,sulm_is_interested_for_stiching,sulm_approved_shg,sulm_stiching_capacity,"
						+ "wcd_total_shg,wcd_is_interested_for_stiching,wcd_approved_shg,wcd_stiching_capacity,"
						// +
						// "sulm_work_order_created_total,sulm_work_order_created_total_qty,sulm_work_order_created_total_amt,"
						// +
						// "srlm_work_order_created_total,srlm_work_order_created_total_qty,srlm_work_order_created_total_amt,"
						+ "wcd_work_order_created_total,wcd_work_order_created_total_qty,wcd_work_order_created_total_amt,"

						// +"sulm_advance_payment_approve_total,sulm_advance_payment_approve_total_qty,sulm_advance_payment_approve_total_amt,"
						// +
						// "sulm_till_advance_payment_approve_total,sulm_till_advance_payment_approve_total_qty,sulm_till_advance_payment_approve_total_amt,"
						// +
						// "srlm_advance_payment_approve_total,srlm_advance_payment_approve_total_qty,srlm_advance_payment_approve_total_amt,"
						// +
						// "srlm_till_advance_payment_approve_total,srlm_till_advance_payment_approve_total_qty,srlm_till_advance_payment_approve_total_amt,"
						+ "wcd_advance_payment_approve_total,wcd_advance_payment_approve_total_qty,wcd_advance_payment_approve_total_amt,"
						// +
						// "wcd_till_advance_payment_approve_total,wcd_till_advance_payment_approve_total_qty,wcd_till_advance_payment_approve_total_amt,"

						// +
						// "sulm_advance_payment_issued_total,sulm_advance_payment_issued_total_qty,sulm_advance_payment_issued_total_amt,"
						// +
						// "sulm_till_advance_payment_issued_total,sulm_till_advance_payment_issued_total_qty,sulm_till_advance_payment_issued_total_amt,"
						// +
						// "srlm_advance_payment_issued_total,srlm_advance_payment_issued_total_qty,srlm_advance_payment_issued_total_amt,"
						// +
						// "srlm_till_advance_payment_issued_total,srlm_till_advance_payment_issued_total_qty,srlm_till_advance_payment_issued_total_amt,"
						+ "wcd_advance_payment_issued_total,wcd_advance_payment_issued_total_qty,wcd_advance_payment_issued_total_amt,"
						// +
						// "wcd_till_advance_payment_issued_total,wcd_till_advance_payment_issued_total_qty,wcd_till_advance_payment_issued_total_amt,"

						// +"sulm_intermediate_payment_approve_total,sulm_intermediate_payment_approve_total_qty,sulm_intermediate_payment_approve_total_amt,"
						// +
						// "sulm_till_intermediate_payment_approve_total,sulm_till_intermediate_payment_approve_total_qty,sulm_till_intermediate_payment_approve_total_amt,"
						// +
						// "srlm_intermediate_payment_approve_total,srlm_intermediate_payment_approve_total_qty,srlm_intermediate_payment_approve_total_amt,"
						// +
						// "srlm_till_intermediate_payment_approve_total,srlm_till_intermediate_payment_approve_total_qty,srlm_till_intermediate_payment_approve_total_amt,"
						+ "wcd_intermediate_payment_approve_total,wcd_intermediate_payment_approve_total_qty,wcd_intermediate_payment_approve_total_amt,"
						// +
						// "wcd_till_intermediate_payment_approve_total,wcd_till_intermediate_payment_approve_total_qty,wcd_till_intermediate_payment_approve_total_amt,"

						// +
						// "sulm_intermediate_payment_issued_total,sulm_intermediate_payment_issued_total_qty,sulm_intermediate_payment_issued_total_amt,"
						// +
						// "sulm_till_intermediate_payment_issued_total,sulm_till_intermediate_payment_issued_total_qty,sulm_till_intermediate_payment_issued_total_amt,"
						// +
						// "srlm_intermediate_payment_issued_total,srlm_intermediate_payment_issued_total_qty,srlm_intermediate_payment_issued_total_amt,"
						// +
						// "srlm_till_intermediate_payment_issued_total,srlm_till_intermediate_payment_issued_total_qty,srlm_till_intermediate_payment_issued_total_amt,"
						+ "wcd_intermediate_payment_issued_total,wcd_intermediate_payment_issued_total_qty,wcd_intermediate_payment_issued_total_amt,"
						// +
						// "wcd_till_intermediate_payment_issued_total,wcd_till_intermediate_payment_issued_total_qty,wcd_till_intermediate_payment_issued_total_amt,"

						// +"sulm_final_payment_approve_total,sulm_final_payment_approve_total_qty,sulm_final_payment_approve_total_amt,"
						// +
						// "sulm_till_final_payment_approve_total,sulm_till_final_payment_approve_total_qty,sulm_till_final_payment_approve_total_amt,"
						// +
						// "srlm_final_payment_approve_total,srlm_final_payment_approve_total_qty,srlm_final_payment_approve_total_amt,"
						// +
						// "srlm_till_final_payment_approve_total,srlm_till_final_payment_approve_total_qty,srlm_till_final_payment_approve_total_amt,"
						+ "wcd_final_payment_approve_total,wcd_final_payment_approve_total_qty,wcd_final_payment_approve_total_amt,"
						// +
						// "wcd_till_final_payment_approve_total,wcd_till_final_payment_approve_total_qty,wcd_till_final_payment_approve_total_amt,"

						// +
						// "sulm_final_payment_issued_total,sulm_final_payment_issued_total_qty,sulm_final_payment_issued_total_amt,"
						// +
						// "sulm_till_final_payment_issued_total,sulm_till_final_payment_issued_total_qty,sulm_till_final_payment_issued_total_amt,"
						// +
						// "srlm_final_payment_issued_total,srlm_final_payment_issued_total_qty,srlm_final_payment_issued_total_amt,"
						// +
						// "srlm_till_final_payment_issued_total,srlm_till_final_payment_issued_total_qty,srlm_till_final_payment_issued_total_amt,"
						+ "wcd_final_payment_issued_total,wcd_final_payment_issued_total_qty,wcd_final_payment_issued_total_amt,"
						// +
						// "wcd_till_final_payment_issued_total,wcd_till_final_payment_issued_total_qty,wcd_till_final_payment_issued_total_amt,"

						// +
						// "sulm_advance_payment_inprocess,sulm_advance_payment_inprocess_total_amt,sulm_advance_payment_success,sulm_advance_payment_success_total_amt,sulm_advance_payment_failed,sulm_advance_payment_failed_total_amt,sulm_till_advance_payment_failed,sulm_till_advance_payment_failed_total_amt,"
						// +
						// "sulm_till_advance_payment_inprocess,sulm_till_advance_payment_inprocess_total_amt,sulm_till_advance_payment_success,sulm_till_advance_payment_success_total_amt,"

						// +
						// "srlm_advance_payment_inprocess,srlm_advance_payment_inprocess_total_amt,srlm_advance_payment_success,srlm_advance_payment_success_total_amt,srlm_advance_payment_failed,srlm_advance_payment_failed_total_amt,srlm_till_advance_payment_failed,srlm_till_advance_payment_failed_total_amt,"
						// +
						// "srlm_till_advance_payment_inprocess,srlm_till_advance_payment_inprocess_total_amt,srlm_till_advance_payment_success,srlm_till_advance_payment_success_total_amt,"

						+ "wcd_advance_payment_inprocess,wcd_advance_payment_inprocess_total_amt,wcd_advance_payment_success,wcd_advance_payment_success_total_amt,wcd_advance_payment_failed,wcd_advance_payment_failed_total_amt,wcd_till_advance_payment_failed,wcd_till_advance_payment_failed_total_amt,"
						// +
						// "wcd_till_advance_payment_inprocess,wcd_till_advance_payment_inprocess_total_amt,wcd_till_advance_payment_success,wcd_till_advance_payment_success_total_amt,"

						// +
						// "sulm_intermediate_payment_inprocess,sulm_intermediate_payment_inprocess_total_amt,sulm_intermediate_payment_success,sulm_intermediate_payment_success_total_amt,sulm_intermediate_payment_failed,sulm_intermediate_payment_failed_total_amt,sulm_till_intermediate_payment_failed,sulm_till_intermediate_payment_failed_total_amt,"
						// +
						// "sulm_till_intermediate_payment_inprocess,sulm_till_intermediate_payment_inprocess_total_amt,sulm_till_intermediate_payment_success,sulm_till_intermediate_payment_success_total_amt,"

						// +
						// "srlm_intermediate_payment_inprocess,srlm_intermediate_payment_inprocess_total_amt,srlm_intermediate_payment_success,srlm_intermediate_payment_success_total_amt,srlm_intermediate_payment_failed,srlm_intermediate_payment_failed_total_amt,srlm_till_intermediate_payment_failed,srlm_till_intermediate_payment_failed_total_amt,"
						// +
						// "srlm_till_intermediate_payment_inprocess,srlm_till_intermediate_payment_inprocess_total_amt,srlm_till_intermediate_payment_success,srlm_till_intermediate_payment_success_total_amt,"

						+ "wcd_intermediate_payment_inprocess,wcd_intermediate_payment_inprocess_total_amt,wcd_intermediate_payment_success,wcd_intermediate_payment_success_total_amt,wcd_intermediate_payment_failed,wcd_intermediate_payment_failed_total_amt,wcd_till_intermediate_payment_failed,wcd_till_intermediate_payment_failed_total_amt,"
						// +
						// "wcd_till_intermediate_payment_inprocess,wcd_till_intermediate_payment_inprocess_total_amt,wcd_till_intermediate_payment_success,wcd_till_intermediate_payment_success_total_amt,"

						// +
						// "sulm_final_payment_inprocess,sulm_final_payment_inprocess_total_amt,sulm_final_payment_success,sulm_final_payment_success_total_amt,sulm_final_payment_failed,sulm_final_payment_failed_total_amt,sulm_till_final_payment_failed,sulm_till_final_payment_failed_total_amt,"
						// +
						// "sulm_till_final_payment_inprocess,sulm_till_final_payment_inprocess_total_amt,sulm_till_final_payment_success,sulm_till_final_payment_success_total_amt,"

						// +
						// "srlm_final_payment_inprocess,srlm_final_payment_inprocess_total_amt,srlm_final_payment_success,srlm_final_payment_success_total_amt,srlm_final_payment_failed,srlm_final_payment_failed_total_amt,srlm_till_final_payment_failed,srlm_till_final_payment_failed_total_amt,"
						// +
						// "srlm_till_final_payment_inprocess,srlm_till_final_payment_inprocess_total_amt,srlm_till_final_payment_success,srlm_till_final_payment_success_total_amt,"

						+ "wcd_final_payment_inprocess,wcd_final_payment_inprocess_total_amt,wcd_final_payment_success,wcd_final_payment_success_total_amt,wcd_final_payment_failed,wcd_final_payment_failed_total_amt,wcd_till_final_payment_failed,wcd_till_final_payment_failed_total_amt,"
						+
						// +
						// "wcd_till_final_payment_inprocess,wcd_till_final_payment_inprocess_total_amt,wcd_till_final_payment_success,wcd_till_final_payment_success_total_amt,"
						// "sulm_delivered_qty,sulm_rejected_qty,sulm_delvered_order,sulm_partial_delvered_order,"+
						// "srlm_delivered_qty,srlm_rejected_qty,srlm_delvered_order,srlm_partial_delvered_order"+
						"wcd_delivered_qty,wcd_rejected_qty,wcd_delvered_order,wcd_partial_delvered_order," +

						// "sulm_delvered_stitched_order,sulm_partial_delvered_stitched_order,sulm_stitched_qty,sulm_ready_to_delivered_order,sulm_partial_ready_to_delivered_order,sulm_ready_to_delivered_qty,"+
						// "srlm_delvered_stitched_order,srlm_partial_delvered_stitched_order,srlm_stitched_qty,srlm_ready_to_delivered_order,srlm_partial_ready_to_delivered_order,srlm_ready_to_delivered_qty,"+
						"wcd_delvered_stitched_order,wcd_partial_delvered_stitched_order,wcd_stitched_qty,wcd_ready_to_delivered_order,wcd_partial_ready_to_delivered_order,wcd_ready_to_delivered_qty,"
						+ "";

				if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {

					columnNamesTotal = columnNames;
					columnNames = "district," + columnNames;
					groupByColumn = "district_demography_id ORDER BY district";
				} else if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT
						|| parentDemography.getDemographyTypeBean()
								.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK) {
					columnNamesTotal = columnNames;
					columnNames = "block," + columnNames;
					groupByColumn = "block_demography_id ORDER BY block";
				}
			} else if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) {
				sulmDataTotal = new LinkedHashMap();
				srlmDataTotal = new LinkedHashMap();
				wcdDataTotal = new LinkedHashMap();

				sulmOrderTotal = new LinkedHashMap();
				srlmOrderTotal = new LinkedHashMap();
				wcdOrderTotal = new LinkedHashMap();
				columnNames = "school_total,boys,girls,school_data_finalized,school_total_order_2020,"
						+ "srlm_total_shg,srlm_is_interested_for_stiching,srlm_approved_shg,srlm_stiching_capacity,"
						+ "sulm_total_shg,sulm_is_interested_for_stiching,sulm_approved_shg,sulm_stiching_capacity,"
						+ "wcd_total_shg,wcd_is_interested_for_stiching,wcd_approved_shg,wcd_stiching_capacity,"
						+ "sulm_work_order_created_total,sulm_work_order_created_total_qty,sulm_work_order_created_total_amt,"
						+ "srlm_work_order_created_total,srlm_work_order_created_total_qty,srlm_work_order_created_total_amt,"
						+ "wcd_work_order_created_total,wcd_work_order_created_total_qty,wcd_work_order_created_total_amt,"

						+ "sulm_advance_payment_approve_total,sulm_advance_payment_approve_total_qty,sulm_advance_payment_approve_total_amt,"
						// +
						// "sulm_till_advance_payment_approve_total,sulm_till_advance_payment_approve_total_qty,sulm_till_advance_payment_approve_total_amt,"
						+ "srlm_advance_payment_approve_total,srlm_advance_payment_approve_total_qty,srlm_advance_payment_approve_total_amt,"
						// +
						// "srlm_till_advance_payment_approve_total,srlm_till_advance_payment_approve_total_qty,srlm_till_advance_payment_approve_total_amt,"
						+ "wcd_advance_payment_approve_total,wcd_advance_payment_approve_total_qty,wcd_advance_payment_approve_total_amt,"
						// +
						// "wcd_till_advance_payment_approve_total,wcd_till_advance_payment_approve_total_qty,wcd_till_advance_payment_approve_total_amt,"

						+ "sulm_advance_payment_issued_total,sulm_advance_payment_issued_total_qty,sulm_advance_payment_issued_total_amt,"
						// +
						// "sulm_till_advance_payment_issued_total,sulm_till_advance_payment_issued_total_qty,sulm_till_advance_payment_issued_total_amt,"
						+ "srlm_advance_payment_issued_total,srlm_advance_payment_issued_total_qty,srlm_advance_payment_issued_total_amt,"
						// +
						// "srlm_till_advance_payment_issued_total,srlm_till_advance_payment_issued_total_qty,srlm_till_advance_payment_issued_total_amt,"
						+ "wcd_advance_payment_issued_total,wcd_advance_payment_issued_total_qty,wcd_advance_payment_issued_total_amt,"
						// +
						// "wcd_till_advance_payment_issued_total,wcd_till_advance_payment_issued_total_qty,wcd_till_advance_payment_issued_total_amt,"

						+ "sulm_intermediate_payment_approve_total,sulm_intermediate_payment_approve_total_qty,sulm_intermediate_payment_approve_total_amt,"
						// +
						// "sulm_till_intermediate_payment_approve_total,sulm_till_intermediate_payment_approve_total_qty,sulm_till_intermediate_payment_approve_total_amt,"
						+ "srlm_intermediate_payment_approve_total,srlm_intermediate_payment_approve_total_qty,srlm_intermediate_payment_approve_total_amt,"
						// +
						// "srlm_till_intermediate_payment_approve_total,srlm_till_intermediate_payment_approve_total_qty,srlm_till_intermediate_payment_approve_total_amt,"
						+ "wcd_intermediate_payment_approve_total,wcd_intermediate_payment_approve_total_qty,wcd_intermediate_payment_approve_total_amt,"
						// +
						// "wcd_till_intermediate_payment_approve_total,wcd_till_intermediate_payment_approve_total_qty,wcd_till_intermediate_payment_approve_total_amt,"

						+ "sulm_intermediate_payment_issued_total,sulm_intermediate_payment_issued_total_qty,sulm_intermediate_payment_issued_total_amt,"
						// +
						// "sulm_till_intermediate_payment_issued_total,sulm_till_intermediate_payment_issued_total_qty,sulm_till_intermediate_payment_issued_total_amt,"
						+ "srlm_intermediate_payment_issued_total,srlm_intermediate_payment_issued_total_qty,srlm_intermediate_payment_issued_total_amt,"
						// +
						// "srlm_till_intermediate_payment_issued_total,srlm_till_intermediate_payment_issued_total_qty,srlm_till_intermediate_payment_issued_total_amt,"
						+ "wcd_intermediate_payment_issued_total,wcd_intermediate_payment_issued_total_qty,wcd_intermediate_payment_issued_total_amt,"
						// +
						// "wcd_till_intermediate_payment_issued_total,wcd_till_intermediate_payment_issued_total_qty,wcd_till_intermediate_payment_issued_total_amt,"

						+ "sulm_final_payment_approve_total,sulm_final_payment_approve_total_qty,sulm_final_payment_approve_total_amt,"
						// +
						// "sulm_till_final_payment_approve_total,sulm_till_final_payment_approve_total_qty,sulm_till_final_payment_approve_total_amt,"
						+ "srlm_final_payment_approve_total,srlm_final_payment_approve_total_qty,srlm_final_payment_approve_total_amt,"
						// +
						// "srlm_till_final_payment_approve_total,srlm_till_final_payment_approve_total_qty,srlm_till_final_payment_approve_total_amt,"
						+ "wcd_final_payment_approve_total,wcd_final_payment_approve_total_qty,wcd_final_payment_approve_total_amt,"
						// +
						// "wcd_till_final_payment_approve_total,wcd_till_final_payment_approve_total_qty,wcd_till_final_payment_approve_total_amt,"

						+ "sulm_final_payment_issued_total,sulm_final_payment_issued_total_qty,sulm_final_payment_issued_total_amt,"
						// +
						// "sulm_till_final_payment_issued_total,sulm_till_final_payment_issued_total_qty,sulm_till_final_payment_issued_total_amt,"
						+ "srlm_final_payment_issued_total,srlm_final_payment_issued_total_qty,srlm_final_payment_issued_total_amt,"
						// +
						// "srlm_till_final_payment_issued_total,srlm_till_final_payment_issued_total_qty,srlm_till_final_payment_issued_total_amt,"
						+ "wcd_final_payment_issued_total,wcd_final_payment_issued_total_qty,wcd_final_payment_issued_total_amt,"
						// +
						// "wcd_till_final_payment_issued_total,wcd_till_final_payment_issued_total_qty,wcd_till_final_payment_issued_total_amt,"

						+ "sulm_advance_payment_inprocess,sulm_advance_payment_inprocess_total_amt,sulm_advance_payment_success,sulm_advance_payment_success_total_amt,sulm_advance_payment_failed,sulm_advance_payment_failed_total_amt,sulm_till_advance_payment_failed,sulm_till_advance_payment_failed_total_amt,"
						// +
						// "sulm_till_advance_payment_inprocess,sulm_till_advance_payment_inprocess_total_amt,sulm_till_advance_payment_success,sulm_till_advance_payment_success_total_amt,"

						+ "srlm_advance_payment_inprocess,srlm_advance_payment_inprocess_total_amt,srlm_advance_payment_success,srlm_advance_payment_success_total_amt,srlm_advance_payment_failed,srlm_advance_payment_failed_total_amt,srlm_till_advance_payment_failed,srlm_till_advance_payment_failed_total_amt,"
						// +
						// "srlm_till_advance_payment_inprocess,srlm_till_advance_payment_inprocess_total_amt,srlm_till_advance_payment_success,srlm_till_advance_payment_success_total_amt,"

						+ "wcd_advance_payment_inprocess,wcd_advance_payment_inprocess_total_amt,wcd_advance_payment_success,wcd_advance_payment_success_total_amt,wcd_advance_payment_failed,wcd_advance_payment_failed_total_amt,wcd_till_advance_payment_failed,wcd_till_advance_payment_failed_total_amt,"
						// +
						// "wcd_till_advance_payment_inprocess,wcd_till_advance_payment_inprocess_total_amt,wcd_till_advance_payment_success,wcd_till_advance_payment_success_total_amt,"

						+ "sulm_intermediate_payment_inprocess,sulm_intermediate_payment_inprocess_total_amt,sulm_intermediate_payment_success,sulm_intermediate_payment_success_total_amt,sulm_intermediate_payment_failed,sulm_intermediate_payment_failed_total_amt,sulm_till_intermediate_payment_failed,sulm_till_intermediate_payment_failed_total_amt,"
						// +
						// "sulm_till_intermediate_payment_inprocess,sulm_till_intermediate_payment_inprocess_total_amt,sulm_till_intermediate_payment_success,sulm_till_intermediate_payment_success_total_amt,"

						+ "srlm_intermediate_payment_inprocess,srlm_intermediate_payment_inprocess_total_amt,srlm_intermediate_payment_success,srlm_intermediate_payment_success_total_amt,srlm_intermediate_payment_failed,srlm_intermediate_payment_failed_total_amt,srlm_till_intermediate_payment_failed,srlm_till_intermediate_payment_failed_total_amt,"
						// +
						// "srlm_till_intermediate_payment_inprocess,srlm_till_intermediate_payment_inprocess_total_amt,srlm_till_intermediate_payment_success,srlm_till_intermediate_payment_success_total_amt,"

						+ "wcd_intermediate_payment_inprocess,wcd_intermediate_payment_inprocess_total_amt,wcd_intermediate_payment_success,wcd_intermediate_payment_success_total_amt,wcd_intermediate_payment_failed,wcd_intermediate_payment_failed_total_amt,wcd_till_intermediate_payment_failed,wcd_till_intermediate_payment_failed_total_amt,"
						// +
						// "wcd_till_intermediate_payment_inprocess,wcd_till_intermediate_payment_inprocess_total_amt,wcd_till_intermediate_payment_success,wcd_till_intermediate_payment_success_total_amt,"

						+ "sulm_final_payment_inprocess,sulm_final_payment_inprocess_total_amt,sulm_final_payment_success,sulm_final_payment_success_total_amt,sulm_final_payment_failed,sulm_final_payment_failed_total_amt,sulm_till_final_payment_failed,sulm_till_final_payment_failed_total_amt,"
						// +
						// "sulm_till_final_payment_inprocess,sulm_till_final_payment_inprocess_total_amt,sulm_till_final_payment_success,sulm_till_final_payment_success_total_amt,"

						+ "srlm_final_payment_inprocess,srlm_final_payment_inprocess_total_amt,srlm_final_payment_success,srlm_final_payment_success_total_amt,srlm_final_payment_failed,srlm_final_payment_failed_total_amt,srlm_till_final_payment_failed,srlm_till_final_payment_failed_total_amt,"
						// +
						// "srlm_till_final_payment_inprocess,srlm_till_final_payment_inprocess_total_amt,srlm_till_final_payment_success,srlm_till_final_payment_success_total_amt,"

						+ "wcd_final_payment_inprocess,wcd_final_payment_inprocess_total_amt,wcd_final_payment_success,wcd_final_payment_success_total_amt,wcd_final_payment_failed,wcd_final_payment_failed_total_amt,wcd_till_final_payment_failed,wcd_till_final_payment_failed_total_amt,"
						+
						// +
						// "wcd_till_final_payment_inprocess,wcd_till_final_payment_inprocess_total_amt,wcd_till_final_payment_success,wcd_till_final_payment_success_total_amt,"
						"sulm_delivered_qty,sulm_rejected_qty,sulm_delvered_order,sulm_partial_delvered_order,"
						+ "srlm_delivered_qty,srlm_rejected_qty,srlm_delvered_order,srlm_partial_delvered_order,"
						+ "wcd_delivered_qty,wcd_rejected_qty,wcd_delvered_order,wcd_partial_delvered_order," +

						"sulm_delvered_stitched_order,sulm_partial_delvered_stitched_order,sulm_stitched_qty,sulm_ready_to_delivered_order,sulm_partial_ready_to_delivered_order,sulm_ready_to_delivered_qty,"
						+ "srlm_delvered_stitched_order,srlm_partial_delvered_stitched_order,srlm_stitched_qty,srlm_ready_to_delivered_order,srlm_partial_ready_to_delivered_order,srlm_ready_to_delivered_qty,"
						+ "wcd_delvered_stitched_order,wcd_partial_delvered_stitched_order,wcd_stitched_qty,wcd_ready_to_delivered_order,wcd_partial_ready_to_delivered_order,wcd_ready_to_delivered_qty,"
						+

						"";

				if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
					columnNamesTotal = columnNames;
					columnNames = "is_urban,district," + columnNames;
					groupByColumn = "is_urban,district_demography_id ORDER BY district,is_urban";
				} else if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
					columnNamesTotal = columnNames;
					columnNames = "is_urban,district,educationblock," + columnNames;
					groupByColumn = "is_urban,educationblock_demography_id ORDER BY district,educationblock,is_urban";
				} else if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK) {
					columnNamesTotal = columnNames;
					columnNames = "is_urban,district,educationblock," + columnNames;
					groupByColumn = "is_urban,district,educationblock_demography_id ORDER BY is_urban,district,educationblock";
				}
			}

			String sqlStatement = "SELECT " + selectColumn + " FROM report_general_counts AS A " + compQuery
					+ "  GROUP BY " + groupByColumn;
			System.out.println("sqlStatement>>>>" + sqlStatement);
			String sqlStatementTotal = "SELECT " + selectColumnTotal + " FROM report_general_counts AS A " + compQuery;

			logger.debug("DashBoard SQL- " + sqlStatementTotal);
			System.out.println("DashBoard SQL- " + sqlStatementTotal);
			columnNames = columnNames.substring(0, columnNames.lastIndexOf(","));
			columnNamesTotal = columnNamesTotal.substring(0, columnNamesTotal.lastIndexOf(","));
			rcData = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames);
			rcDataTotal = commonDAO.getTableDataBySqlAndColumnNames(sqlStatementTotal, columnNamesTotal);

			String[] selectColumnsArr = columnNames.split(",");
			List<String> selectColumnsList = Arrays.asList(selectColumnsArr);
			List<String> updatedColumnsList = new ArrayList<>();
			for (String column : selectColumnsList) {
				if (column.equalsIgnoreCase("is_urban"))
					updatedColumnsList.add("Urban/Rural");
				if (column.equalsIgnoreCase("district"))
					updatedColumnsList.add("District");
				if (column.equalsIgnoreCase("localbody"))
					updatedColumnsList.add("Localbody");
				if (column.equalsIgnoreCase("block"))
					updatedColumnsList.add("Block");
				if (column.equalsIgnoreCase("educationblock"))
					updatedColumnsList.add("Educational Block");

				if (column.equalsIgnoreCase("school_total"))
					updatedColumnsList.add("Total Onboarded School");
				if (column.equalsIgnoreCase("school_data_finalized"))
					updatedColumnsList.add("School Data Verified");
				if (column.equalsIgnoreCase("school_total_order_2020"))
					updatedColumnsList.add("School Order Placed");
				if (column.equalsIgnoreCase("boys"))
					updatedColumnsList.add("Boys");
				if (column.equalsIgnoreCase("girls"))
					updatedColumnsList.add("Girls");

				if (column.equalsIgnoreCase("sulm_total_shg"))
					updatedColumnsList.add("Onboarded SHG (SULM)");
				if (column.equalsIgnoreCase("sulm_is_interested_for_stiching"))
					updatedColumnsList.add("Interested for stiching (SULM)");
				if (column.equalsIgnoreCase("sulm_approved_shg"))
					updatedColumnsList.add("Approved SHG (SULM)");
				if (column.equalsIgnoreCase("sulm_stiching_capacity"))
					updatedColumnsList.add("Stiching Capacity (SULM)");

				if (column.equalsIgnoreCase("srlm_total_shg"))
					updatedColumnsList.add("Onboarded SHG (SRLM)");
				if (column.equalsIgnoreCase("srlm_is_interested_for_stiching"))
					updatedColumnsList.add("Interested for stiching (SRLM)");
				if (column.equalsIgnoreCase("srlm_approved_shg"))
					updatedColumnsList.add("Approved SHG (SRLM)");
				if (column.equalsIgnoreCase("srlm_stiching_capacity"))
					updatedColumnsList.add("Stiching Capacity (SRLM)");

				if (column.equalsIgnoreCase("wcd_total_shg"))
					updatedColumnsList.add("Onboarded SHG (WCD)");
				if (column.equalsIgnoreCase("wcd_is_interested_for_stiching"))
					updatedColumnsList.add("Interested for stiching (WCD)");
				if (column.equalsIgnoreCase("wcd_approved_shg"))
					updatedColumnsList.add("Approved SHG (WCD)");
				if (column.equalsIgnoreCase("wcd_stiching_capacity"))
					updatedColumnsList.add("Stiching Capacity (WCD)");

				if (column.equalsIgnoreCase("sulm_work_order_created_total"))
					updatedColumnsList.add("Work Order Approved (SULM)");
				if (column.equalsIgnoreCase("sulm_work_order_created_total_qty"))
					updatedColumnsList.add("Work Order Approved Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_work_order_created_total_amt"))
					updatedColumnsList.add("Work Order Approved Amt(SULM)");

				if (column.equalsIgnoreCase("srlm_work_order_created_total"))
					updatedColumnsList.add("Work Order Approved (SRLM)");
				if (column.equalsIgnoreCase("srlm_work_order_created_total_qty"))
					updatedColumnsList.add("Work Order Approved Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_work_order_created_total_amt"))
					updatedColumnsList.add("Work Order Approved Amt(SRLM)");

				if (column.equalsIgnoreCase("wcd_work_order_created_total"))
					updatedColumnsList.add("Work Order Approved (WCD)");
				if (column.equalsIgnoreCase("wcd_work_order_created_total_qty"))
					updatedColumnsList.add("Work Order Approved Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_work_order_created_total_amt"))
					updatedColumnsList.add("Work Order Approved Amt(WCD)");

				if (column.equalsIgnoreCase("sulm_advance_payment_approve_total"))
					updatedColumnsList.add("Advance Payment Approved (SULM)");
				if (column.equalsIgnoreCase("sulm_advance_payment_approve_total_qty"))
					updatedColumnsList.add("Advance Payment Approved Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_advance_payment_approve_total_amt"))
					updatedColumnsList.add("Advance Payment Approved Amount(SULM)");

				if (column.equalsIgnoreCase("sulm_till_advance_payment_approve_total"))
					updatedColumnsList.add("Total Advance Pay Approved (SULM)");
				if (column.equalsIgnoreCase("sulm_till_advance_payment_approve_total_qty"))
					updatedColumnsList.add("Total Advance Pay Approved Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_till_advance_payment_approve_total_amt"))
					updatedColumnsList.add("Total Advance Pay Approved Amt(SULM)");

				if (column.equalsIgnoreCase("sulm_intermediate_payment_approve_total"))
					updatedColumnsList.add("intermediate Payment Approved (SULM)");
				if (column.equalsIgnoreCase("sulm_intermediate_payment_approve_total_qty"))
					updatedColumnsList.add("intermediate Payment Approved Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_intermediate_payment_approve_total_amt"))
					updatedColumnsList.add("intermediate Payment Approved Amount(SULM)");

				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_approve_total"))
					updatedColumnsList.add("Total intermediate Pay Approved (SULM)");
				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_approve_total_qty"))
					updatedColumnsList.add("Total intermediate Pay Approved Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_approve_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Approved Amt(SULM)");

				if (column.equalsIgnoreCase("sulm_final_payment_approve_total"))
					updatedColumnsList.add("Final Payment Approved (SULM)");
				if (column.equalsIgnoreCase("sulm_final_payment_approve_total_qty"))
					updatedColumnsList.add("Final Payment Approved Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_final_payment_approve_total_amt"))
					updatedColumnsList.add("Final Payment Approved Amount(SULM)");

				if (column.equalsIgnoreCase("sulm_till_final_payment_approve_total"))
					updatedColumnsList.add("Total final Pay Approved (SULM)");
				if (column.equalsIgnoreCase("sulm_till_final_payment_approve_total_qty"))
					updatedColumnsList.add("Total final Pay Approved Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_till_final_payment_approve_total_amt"))
					updatedColumnsList.add("Total final Pay Approved Amt(SULM)");

				if (column.equalsIgnoreCase("srlm_advance_payment_approve_total"))
					updatedColumnsList.add("Advance Payment Approved (SRLM)");
				if (column.equalsIgnoreCase("srlm_advance_payment_approve_total_qty"))
					updatedColumnsList.add("Advance Payment Approved Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_advance_payment_approve_total_amt"))
					updatedColumnsList.add("Advance Payment Approved Amount(SRLM)");

				if (column.equalsIgnoreCase("srlm_till_advance_payment_approve_total"))
					updatedColumnsList.add("Total Advance Pay Approved (SRLM)");
				if (column.equalsIgnoreCase("srlm_till_advance_payment_approve_total_qty"))
					updatedColumnsList.add("Total Advance Pay Approved Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_advance_payment_approve_total_amt"))
					updatedColumnsList.add("Total Advance Pay Approved Amt(SRLM)");

				if (column.equalsIgnoreCase("srlm_intermediate_payment_approve_total"))
					updatedColumnsList.add("Intermediate Payment Approved (SRLM)");
				if (column.equalsIgnoreCase("srlm_intermediate_payment_approve_total_qty"))
					updatedColumnsList.add("Intermediate Payment Approved Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_intermediate_payment_approve_total_amt"))
					updatedColumnsList.add("Intermediate Payment Approved Amount(SRLM)");

				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_approve_total"))
					updatedColumnsList.add("Total Intermediate Pay Approved (SRLM)");
				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_approve_total_qty"))
					updatedColumnsList.add("Total Intermediate Pay Approved Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_approve_total_amt"))
					updatedColumnsList.add("Total Intermediate Pay Approved Amt(SRLM)");

				if (column.equalsIgnoreCase("srlm_final_payment_approve_total"))
					updatedColumnsList.add("Final Payment Approved (SRLM)");
				if (column.equalsIgnoreCase("srlm_final_payment_approve_total_qty"))
					updatedColumnsList.add("Final Payment Approved Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_final_payment_approve_total_amt"))
					updatedColumnsList.add("Final Payment Approved Amount(SRLM)");

				if (column.equalsIgnoreCase("srlm_till_final_payment_approve_total"))
					updatedColumnsList.add("Total Final Pay Approved (SRLM)");
				if (column.equalsIgnoreCase("srlm_till_final_payment_approve_total_qty"))
					updatedColumnsList.add("Total Final Pay Approved Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_final_payment_approve_total_amt"))
					updatedColumnsList.add("Total Final Pay Approved Amt(SRLM)");

				if (column.equalsIgnoreCase("wcd_advance_payment_approve_total"))
					updatedColumnsList.add("Advance Payment Approved (WCD)");
				if (column.equalsIgnoreCase("wcd_advance_payment_approve_total_qty"))
					updatedColumnsList.add("Advance Payment Approved Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_advance_payment_approve_total_amt"))
					updatedColumnsList.add("Advance Payment Approved Amount(WCD)");

				if (column.equalsIgnoreCase("wcd_till_advance_payment_approve_total"))
					updatedColumnsList.add("Total Advance Pay Approved (WCD)");
				if (column.equalsIgnoreCase("wcd_till_advance_payment_approve_total_qty"))
					updatedColumnsList.add("Total Advance Pay Approved Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_till_advance_payment_approve_total_amt"))
					updatedColumnsList.add("Total Advance Pay Approved Amt(WCD)");

				if (column.equalsIgnoreCase("wcd_intermediate_payment_approve_total"))
					updatedColumnsList.add("intermediate Payment Approved (WCD)");
				if (column.equalsIgnoreCase("wcd_intermediate_payment_approve_total_qty"))
					updatedColumnsList.add("intermediate Payment Approved Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_intermediate_payment_approve_total_amt"))
					updatedColumnsList.add("intermediate Payment Approved Amount(WCD)");

				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_approve_total"))
					updatedColumnsList.add("Total intermediate Pay Approved (WCD)");
				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_approve_total_qty"))
					updatedColumnsList.add("Total intermediate Pay Approved Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_approve_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Approved Amt(WCD)");

				if (column.equalsIgnoreCase("wcd_final_payment_approve_total"))
					updatedColumnsList.add("Final Payment Approved (WCD)");
				if (column.equalsIgnoreCase("wcd_final_payment_approve_total_qty"))
					updatedColumnsList.add("Final Payment Approved Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_final_payment_approve_total_amt"))
					updatedColumnsList.add("Final Payment Approved Amount(WCD)");

				if (column.equalsIgnoreCase("wcd_till_final_payment_approve_total"))
					updatedColumnsList.add("Total final Pay Approved (WCD)");
				if (column.equalsIgnoreCase("wcd_till_final_payment_approve_total_qty"))
					updatedColumnsList.add("Total final Pay Approved Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_till_final_payment_approve_total_amt"))
					updatedColumnsList.add("Total final Pay Approved Amt(WCD)");

				if (column.equalsIgnoreCase("sulm_advance_payment_issued_total"))
					updatedColumnsList.add("Advance Payment Issued (SULM)");
				if (column.equalsIgnoreCase("sulm_advance_payment_issued_total_qty"))
					updatedColumnsList.add("Advance Payment Issued Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_advance_payment_issued_total_amt"))
					updatedColumnsList.add("Advance Payment Issued Amount(SULM)");

				if (column.equalsIgnoreCase("sulm_intermediate_payment_issued_total"))
					updatedColumnsList.add("Intermediate Payment Issued (SULM)");
				if (column.equalsIgnoreCase("sulm_intermediate_payment_issued_total_qty"))
					updatedColumnsList.add("Intermediate Payment Issued Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_intermediate_payment_issued_total_amt"))
					updatedColumnsList.add("Intermediate Payment Issued Amount(SULM)");

				if (column.equalsIgnoreCase("sulm_final_payment_issued_total"))
					updatedColumnsList.add("Final Payment Issued (SULM)");
				if (column.equalsIgnoreCase("sulm_final_payment_issued_total_qty"))
					updatedColumnsList.add("Final Payment Issued Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_final_payment_issued_total_amt"))
					updatedColumnsList.add("Final Payment Issued Amount(SULM)");

				if (column.equalsIgnoreCase("sulm_till_advance_payment_issued_total"))
					updatedColumnsList.add("Total Advance Pay Issued (SULM)");
				if (column.equalsIgnoreCase("sulm_till_advance_payment_issued_total_qty"))
					updatedColumnsList.add("Total Advance Pay Issued Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_till_advance_payment_issued_total_amt"))
					updatedColumnsList.add("Total Advance Pay Issued Amt(SULM)");

				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_issued_total"))
					updatedColumnsList.add("Total intermediate Pay Issued (SULM)");
				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_issued_total_qty"))
					updatedColumnsList.add("Total intermediate Pay Issued Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_issued_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Issued Amt(SULM)");

				if (column.equalsIgnoreCase("sulm_till_final_payment_issued_total"))
					updatedColumnsList.add("Total final Pay Issued (SULM)");
				if (column.equalsIgnoreCase("sulm_till_final_payment_issued_total_qty"))
					updatedColumnsList.add("Total final Pay Issued Qty(SULM)");
				if (column.equalsIgnoreCase("sulm_till_final_payment_issued_total_amt"))
					updatedColumnsList.add("Total final Pay Issued Amt(SULM)");

				if (column.equalsIgnoreCase("srlm_advance_payment_issued_total"))
					updatedColumnsList.add("Advance Payment Issued (SRLM)");
				if (column.equalsIgnoreCase("srlm_advance_payment_issued_total_qty"))
					updatedColumnsList.add("Advance Payment Issued Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_advance_payment_issued_total_amt"))
					updatedColumnsList.add("Advance Payment Issued Amount(SRLM)");

				if (column.equalsIgnoreCase("srlm_intermediate_payment_issued_total"))
					updatedColumnsList.add("intermediate Payment Issued (SRLM)");
				if (column.equalsIgnoreCase("srlm_intermediate_payment_issued_total_qty"))
					updatedColumnsList.add("intermediate Payment Issued Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_intermediate_payment_issued_total_amt"))
					updatedColumnsList.add("intermediate Payment Issued Amount(SRLM)");

				if (column.equalsIgnoreCase("srlm_final_payment_issued_total"))
					updatedColumnsList.add("final Payment Issued (SRLM)");
				if (column.equalsIgnoreCase("srlm_final_payment_issued_total_qty"))
					updatedColumnsList.add("final Payment Issued Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_final_payment_issued_total_amt"))
					updatedColumnsList.add("final Payment Issued Amount(SRLM)");

				if (column.equalsIgnoreCase("srlm_till_advance_payment_issued_total"))
					updatedColumnsList.add("Total Advance Pay Issued (SRLM)");
				if (column.equalsIgnoreCase("srlm_till_advance_payment_issued_total_qty"))
					updatedColumnsList.add("Total Advance Pay Issued Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_advance_payment_issued_total_amt"))
					updatedColumnsList.add("Total Advance Pay Issued Amt(SRLM)");

				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_issued_total"))
					updatedColumnsList.add("Total intermediate Pay Issued (SRLM)");
				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_issued_total_qty"))
					updatedColumnsList.add("Total intermediate Pay Issued Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_issued_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Issued Amt(SRLM)");

				if (column.equalsIgnoreCase("srlm_till_final_payment_issued_total"))
					updatedColumnsList.add("Total final Pay Issued (SRLM)");
				if (column.equalsIgnoreCase("srlm_till_final_payment_issued_total_qty"))
					updatedColumnsList.add("Total final Pay Issued Qty(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_final_payment_issued_total_amt"))
					updatedColumnsList.add("Total final Pay Issued Amt(SRLM)");

				if (column.equalsIgnoreCase("wcd_advance_payment_issued_total"))
					updatedColumnsList.add("Advance Payment Issued (WCD)");
				if (column.equalsIgnoreCase("wcd_advance_payment_issued_total_qty"))
					updatedColumnsList.add("Advance Payment Issued Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_advance_payment_issued_total_amt"))
					updatedColumnsList.add("Advance Payment Issued Amount(WCD)");

				if (column.equalsIgnoreCase("wcd_intermediate_payment_issued_total"))
					updatedColumnsList.add("Intermediate Payment Issued (WCD)");
				if (column.equalsIgnoreCase("wcd_intermediate_payment_issued_total_qty"))
					updatedColumnsList.add("Intermediate Payment Issued Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_intermediate_payment_issued_total_amt"))
					updatedColumnsList.add("Intermediate Payment Issued Amount(WCD)");

				if (column.equalsIgnoreCase("wcd_final_payment_issued_total"))
					updatedColumnsList.add("Final Payment Issued (WCD)");
				if (column.equalsIgnoreCase("wcd_final_payment_issued_total_qty"))
					updatedColumnsList.add("Final Payment Issued Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_final_payment_issued_total_amt"))
					updatedColumnsList.add("Final Payment Issued Amount(WCD)");

				if (column.equalsIgnoreCase("wcd_till_advance_payment_issued_total"))
					updatedColumnsList.add("Total Advance Pay Issued (WCD)");
				if (column.equalsIgnoreCase("wcd_till_advance_payment_issued_total_qty"))
					updatedColumnsList.add("Total Advance Pay Issued Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_till_advance_payment_issued_total_amt"))
					updatedColumnsList.add("Total Advance Pay Issued Amt(WCD)");

				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_issued_total"))
					updatedColumnsList.add("Total Intermediate Pay Issued (WCD)");
				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_issued_total_qty"))
					updatedColumnsList.add("Total Intermediate Pay Issued Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_issued_total_amt"))
					updatedColumnsList.add("Total Intermediate Pay Issued Amt(WCD)");

				if (column.equalsIgnoreCase("wcd_till_final_payment_issued_total"))
					updatedColumnsList.add("Total final Pay Issued (WCD)");
				if (column.equalsIgnoreCase("wcd_till_final_payment_issued_total_qty"))
					updatedColumnsList.add("Total final Pay Issued Qty(WCD)");
				if (column.equalsIgnoreCase("wcd_till_final_payment_issued_total_amt"))
					updatedColumnsList.add("Total final Pay Issued Amt(WCD)");

				if (column.equalsIgnoreCase("wcd_advance_payment_inprocess"))
					updatedColumnsList.add("Advance Payment Inprocess (WCD)");
				if (column.equalsIgnoreCase("wcd_advance_payment_inprocess_total_amt"))
					updatedColumnsList.add("Advance Payment Inprocess Amount(WCD)");
				if (column.equalsIgnoreCase("wcd_advance_payment_success"))
					updatedColumnsList.add("Advance Payment Success(WCD)");
				if (column.equalsIgnoreCase("wcd_advance_payment_success_total_amt"))
					updatedColumnsList.add("Advance Payment Success Amount(WCD)");
				if (column.equalsIgnoreCase("wcd_advance_payment_failed"))
					updatedColumnsList.add("Advance Payment Failed(WCD)");
				if (column.equalsIgnoreCase("wcd_advance_payment_failed_total_amt"))
					updatedColumnsList.add("Advance Payment Failed Amount(WCD)");

				if (column.equalsIgnoreCase("wcd_intermediate_payment_inprocess"))
					updatedColumnsList.add("intermediate Payment Inprocess (WCD)");
				if (column.equalsIgnoreCase("wcd_intermediate_payment_inprocess_total_amt"))
					updatedColumnsList.add("intermediate Payment Inprocess Amount(WCD)");
				if (column.equalsIgnoreCase("wcd_intermediate_payment_success"))
					updatedColumnsList.add("intermediate Payment Success(WCD)");
				if (column.equalsIgnoreCase("wcd_intermediate_payment_success_total_amt"))
					updatedColumnsList.add("intermediate Payment Success Amount(WCD)");
				if (column.equalsIgnoreCase("wcd_intermediate_payment_failed"))
					updatedColumnsList.add("intermediate Payment Failed(WCD)");
				if (column.equalsIgnoreCase("wcd_intermediate_payment_failed_total_amt"))
					updatedColumnsList.add("intermediate Payment Failed Amount(WCD)");

				if (column.equalsIgnoreCase("wcd_final_payment_inprocess"))
					updatedColumnsList.add("final Payment Inprocess (WCD)");
				if (column.equalsIgnoreCase("wcd_final_payment_inprocess_total_amt"))
					updatedColumnsList.add("final Payment Inprocess Amount(WCD)");
				if (column.equalsIgnoreCase("wcd_final_payment_success"))
					updatedColumnsList.add("final Payment Success(WCD)");
				if (column.equalsIgnoreCase("wcd_final_payment_success_total_amt"))
					updatedColumnsList.add("final Payment Success Amount(WCD)");
				if (column.equalsIgnoreCase("wcd_final_payment_failed"))
					updatedColumnsList.add("final Payment Failed(WCD)");
				if (column.equalsIgnoreCase("wcd_final_payment_failed_total_amt"))
					updatedColumnsList.add("final Payment Failed Amount(WCD)");

				if (column.equalsIgnoreCase("wcd_till_advance_payment_inprocess"))
					updatedColumnsList.add("Total Advance Pay Inprocess (WCD)");
				if (column.equalsIgnoreCase("wcd_till_advance_payment_inprocess_total_amt"))
					updatedColumnsList.add("Total Advance Pay Inprocess Amt(WCD)");
				if (column.equalsIgnoreCase("wcd_till_advance_payment_success"))
					updatedColumnsList.add("Total Advance Pay Success(WCD)");
				if (column.equalsIgnoreCase("wcd_till_advance_payment_success_total_amt"))
					updatedColumnsList.add("Total Advance Pay Success Amt(WCD)");
				if (column.equalsIgnoreCase("wcd_till_advance_payment_failed"))
					updatedColumnsList.add("Total Advance Pay Failed(WCD)");
				if (column.equalsIgnoreCase("wcd_till_advance_payment_failed_total_amt"))
					updatedColumnsList.add("Total Advance Pay Failed Amt(WCD)");

				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_inprocess"))
					updatedColumnsList.add("Total intermediate Pay Inprocess (WCD)");
				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_inprocess_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Inprocess Amt(WCD)");
				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_success"))
					updatedColumnsList.add("Total intermediate Pay Success(WCD)");
				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_success_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Success Amt(WCD)");
				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_failed"))
					updatedColumnsList.add("Total intermediate Pay Failed(WCD)");
				if (column.equalsIgnoreCase("wcd_till_intermediate_payment_failed_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Failed Amt(WCD)");

				if (column.equalsIgnoreCase("wcd_till_final_payment_inprocess"))
					updatedColumnsList.add("Total final Pay Inprocess (WCD)");
				if (column.equalsIgnoreCase("wcd_till_final_payment_inprocess_total_amt"))
					updatedColumnsList.add("Total final Pay Inprocess Amt(WCD)");
				if (column.equalsIgnoreCase("wcd_till_final_payment_success"))
					updatedColumnsList.add("Total final Pay Success(WCD)");
				if (column.equalsIgnoreCase("wcd_till_final_payment_success_total_amt"))
					updatedColumnsList.add("Total final Pay Success Amt(WCD)");
				if (column.equalsIgnoreCase("wcd_till_final_payment_failed"))
					updatedColumnsList.add("Total final Pay Failed(WCD)");
				if (column.equalsIgnoreCase("wcd_till_final_payment_failed_total_amt"))
					updatedColumnsList.add("Total final Pay Failed Amt(WCD)");

				if (column.equalsIgnoreCase("sulm_advance_payment_inprocess"))
					updatedColumnsList.add("Advance Payment Inprocess (SULM)");
				if (column.equalsIgnoreCase("sulm_advance_payment_inprocess_total_amt"))
					updatedColumnsList.add("Advance Payment Inprocess Amount(SULM)");
				if (column.equalsIgnoreCase("sulm_advance_payment_success"))
					updatedColumnsList.add("Advance Payment Success(SULM)");
				if (column.equalsIgnoreCase("sulm_advance_payment_success_total_amt"))
					updatedColumnsList.add("Advance Payment Success Amount(SULM)");
				if (column.equalsIgnoreCase("sulm_advance_payment_failed"))
					updatedColumnsList.add("Advance Payment Failed(SULM)");
				if (column.equalsIgnoreCase("sulm_advance_payment_failed_total_amt"))
					updatedColumnsList.add("Advance Payment Failed Amount(SULM)");

				if (column.equalsIgnoreCase("sulm_intermediate_payment_inprocess"))
					updatedColumnsList.add("intermediate Payment Inprocess (SULM)");
				if (column.equalsIgnoreCase("sulm_intermediate_payment_inprocess_total_amt"))
					updatedColumnsList.add("intermediate Payment Inprocess Amount(SULM)");
				if (column.equalsIgnoreCase("sulm_intermediate_payment_success"))
					updatedColumnsList.add("intermediate Payment Success(SULM)");
				if (column.equalsIgnoreCase("sulm_intermediate_payment_success_total_amt"))
					updatedColumnsList.add("intermediate Payment Success Amount(SULM)");
				if (column.equalsIgnoreCase("sulm_intermediate_payment_failed"))
					updatedColumnsList.add("intermediate Payment Failed(SULM)");
				if (column.equalsIgnoreCase("sulm_intermediate_payment_failed_total_amt"))
					updatedColumnsList.add("intermediate Payment Failed Amount(SULM)");

				if (column.equalsIgnoreCase("sulm_final_payment_inprocess"))
					updatedColumnsList.add("final Payment Inprocess (SULM)");
				if (column.equalsIgnoreCase("sulm_final_payment_inprocess_total_amt"))
					updatedColumnsList.add("final Payment Inprocess Amount(SULM)");
				if (column.equalsIgnoreCase("sulm_final_payment_success"))
					updatedColumnsList.add("final Payment Success(SULM)");
				if (column.equalsIgnoreCase("sulm_final_payment_success_total_amt"))
					updatedColumnsList.add("final Payment Success Amount(SULM)");
				if (column.equalsIgnoreCase("sulm_final_payment_failed"))
					updatedColumnsList.add("final Payment Failed(SULM)");
				if (column.equalsIgnoreCase("sulm_final_payment_failed_total_amt"))
					updatedColumnsList.add("final Payment Failed Amount(SULM)");

				if (column.equalsIgnoreCase("sulm_till_advance_payment_inprocess"))
					updatedColumnsList.add("Total Advance Pay Inprocess(SULM)");
				if (column.equalsIgnoreCase("sulm_till_advance_payment_inprocess_total_amt"))
					updatedColumnsList.add("Total Advance Pay Inprocess Amt(SULM)");
				if (column.equalsIgnoreCase("sulm_till_advance_payment_success"))
					updatedColumnsList.add("Total Advance Pay Success(SULM)");
				if (column.equalsIgnoreCase("sulm_till_advance_payment_success_total_amt"))
					updatedColumnsList.add("Total Advance Pay Success Amt(SULM)");
				if (column.equalsIgnoreCase("sulm_till_advance_payment_failed"))
					updatedColumnsList.add("Total Advance Pay Failed(SULM)");
				if (column.equalsIgnoreCase("sulm_till_advance_payment_failed_total_amt"))
					updatedColumnsList.add("Total Advance Pay Failed Amt(SULM)");

				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_inprocess"))
					updatedColumnsList.add("Total intermediate Pay Inprocess(SULM)");
				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_inprocess_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Inprocess Amt(SULM)");
				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_success"))
					updatedColumnsList.add("Total intermediate Pay Success(SULM)");
				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_success_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Success Amt(SULM)");
				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_failed"))
					updatedColumnsList.add("Total intermediate Pay Failed(SULM)");
				if (column.equalsIgnoreCase("sulm_till_intermediate_payment_failed_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Failed Amt(SULM)");

				if (column.equalsIgnoreCase("sulm_till_final_payment_inprocess"))
					updatedColumnsList.add("Total final Pay Inprocess(SULM)");
				if (column.equalsIgnoreCase("sulm_till_final_payment_inprocess_total_amt"))
					updatedColumnsList.add("Total final Pay Inprocess Amt(SULM)");
				if (column.equalsIgnoreCase("sulm_till_final_payment_success"))
					updatedColumnsList.add("Total final Pay Success(SULM)");
				if (column.equalsIgnoreCase("sulm_till_final_payment_success_total_amt"))
					updatedColumnsList.add("Total final Pay Success Amt(SULM)");
				if (column.equalsIgnoreCase("sulm_till_final_payment_failed"))
					updatedColumnsList.add("Total final Pay Failed(SULM)");
				if (column.equalsIgnoreCase("sulm_till_final_payment_failed_total_amt"))
					updatedColumnsList.add("Total final Pay Failed Amt(SULM)");

				if (column.equalsIgnoreCase("srlm_advance_payment_inprocess"))
					updatedColumnsList.add("Advance Payment Inprocess (SRLM)");
				if (column.equalsIgnoreCase("srlm_advance_payment_inprocess_total_amt"))
					updatedColumnsList.add("Advance Payment Inprocess Amount(SRLM)");
				if (column.equalsIgnoreCase("srlm_advance_payment_success"))
					updatedColumnsList.add("Advance Payment Success(SRLM)");
				if (column.equalsIgnoreCase("srlm_advance_payment_success_total_amt"))
					updatedColumnsList.add("Advance Payment Success Amount(SRLM)");
				if (column.equalsIgnoreCase("srlm_advance_payment_failed"))
					updatedColumnsList.add("Advance Payment Failed(SRLM)");
				if (column.equalsIgnoreCase("srlm_advance_payment_failed_total_amt"))
					updatedColumnsList.add("Advance Payment Failed Amount(SRLM)");

				if (column.equalsIgnoreCase("srlm_intermediate_payment_inprocess"))
					updatedColumnsList.add("intermediate Payment Inprocess (SRLM)");
				if (column.equalsIgnoreCase("srlm_intermediate_payment_inprocess_total_amt"))
					updatedColumnsList.add("intermediate Payment Inprocess Amount(SRLM)");
				if (column.equalsIgnoreCase("srlm_intermediate_payment_success"))
					updatedColumnsList.add("intermediate Payment Success(SRLM)");
				if (column.equalsIgnoreCase("srlm_intermediate_payment_success_total_amt"))
					updatedColumnsList.add("intermediate Payment Success Amount(SRLM)");
				if (column.equalsIgnoreCase("srlm_intermediate_payment_failed"))
					updatedColumnsList.add("intermediate Payment Failed(SRLM)");
				if (column.equalsIgnoreCase("srlm_intermediate_payment_failed_total_amt"))
					updatedColumnsList.add("intermediate Payment Failed Amount(SRLM)");

				if (column.equalsIgnoreCase("srlm_final_payment_inprocess"))
					updatedColumnsList.add("final Payment Inprocess (SRLM)");
				if (column.equalsIgnoreCase("srlm_final_payment_inprocess_total_amt"))
					updatedColumnsList.add("final Payment Inprocess Amount(SRLM)");
				if (column.equalsIgnoreCase("srlm_final_payment_success"))
					updatedColumnsList.add("final Payment Success(SRLM)");
				if (column.equalsIgnoreCase("srlm_final_payment_success_total_amt"))
					updatedColumnsList.add("final Payment Success Amount(SRLM)");
				if (column.equalsIgnoreCase("srlm_final_payment_failed"))
					updatedColumnsList.add("final Payment Failed(SRLM)");
				if (column.equalsIgnoreCase("srlm_final_payment_failed_total_amt"))
					updatedColumnsList.add("final Payment Failed Amount(SRLM)");

				if (column.equalsIgnoreCase("srlm_till_advance_payment_inprocess"))
					updatedColumnsList.add("Total Advance Pay Inprocess (SRLM)");
				if (column.equalsIgnoreCase("srlm_till_advance_payment_inprocess_total_amt"))
					updatedColumnsList.add("Total Advance Pay Inprocess Amount(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_advance_payment_success"))
					updatedColumnsList.add("Total Advance Pay Success(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_advance_payment_success_total_amt"))
					updatedColumnsList.add("Total Advance Pay Success Amt(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_advance_payment_failed"))
					updatedColumnsList.add("Total Advance Pay Failed(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_advance_payment_failed_total_amt"))
					updatedColumnsList.add("Total Advance Pay Failed Amt(SRLM)");

				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_inprocess"))
					updatedColumnsList.add("Total intermediate Pay Inprocess (SRLM)");
				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_inprocess_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Inprocess Amount(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_success"))
					updatedColumnsList.add("Total intermediate Pay Success(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_success_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Success Amt(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_failed"))
					updatedColumnsList.add("Total intermediate Pay Failed(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_intermediate_payment_failed_total_amt"))
					updatedColumnsList.add("Total intermediate Pay Failed Amt(SRLM)");

				if (column.equalsIgnoreCase("srlm_till_final_payment_inprocess"))
					updatedColumnsList.add("Total final Pay Inprocess (SRLM)");
				if (column.equalsIgnoreCase("srlm_till_final_payment_inprocess_total_amt"))
					updatedColumnsList.add("Total final Pay Inprocess Amount(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_final_payment_success"))
					updatedColumnsList.add("Total final Pay Success(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_final_payment_success_total_amt"))
					updatedColumnsList.add("Total final Pay Success Amt(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_final_payment_failed"))
					updatedColumnsList.add("Total final Pay Failed(SRLM)");
				if (column.equalsIgnoreCase("srlm_till_final_payment_failed_total_amt"))
					updatedColumnsList.add("Total final Pay Failed Amt(SRLM)");

				if (column.equalsIgnoreCase("sulm_delivered_qty"))
					updatedColumnsList.add("As Per RSK Delivered Qty (SULM)");
				if (column.equalsIgnoreCase("sulm_rejected_qty"))
					updatedColumnsList.add("As Per RSK Rejected Qty(SULM)");
				// if(column.equalsIgnoreCase("sulm_short_sell"))updatedColumnsList.add("As Per
				// RSK Short Sell(SULM)");
				if (column.equalsIgnoreCase("sulm_delvered_order"))
					updatedColumnsList.add("As Per RSK Delvered Order(SULM)");
				if (column.equalsIgnoreCase("sulm_partial_delvered_order"))
					updatedColumnsList.add("As Per RSK Partial Delivered Order(SULM)");

				if (column.equalsIgnoreCase("sulm_stitched_qty"))
					updatedColumnsList.add("As Per SHG Stitched Qty (SULM)");
				if (column.equalsIgnoreCase("sulm_delvered_stitched_order"))
					updatedColumnsList.add("As Per SHG Stitched Order (SULM)");
				if (column.equalsIgnoreCase("sulm_partial_delvered_stitched_order"))
					updatedColumnsList.add("As Per SHG Partial Stitched Order (SULM)");
				if (column.equalsIgnoreCase("sulm_ready_to_delivered_qty"))
					updatedColumnsList.add("As Per SHG Delivered Qty (SULM)");
				if (column.equalsIgnoreCase("sulm_ready_to_delivered_order"))
					updatedColumnsList.add("As Per SHG Delivered Order (SULM)");
				if (column.equalsIgnoreCase("sulm_partial_ready_to_delivered_order"))
					updatedColumnsList.add("As Per SHG Partial Delivered Order (SULM)");

				if (column.equalsIgnoreCase("srlm_delivered_qty"))
					updatedColumnsList.add("As Per RSK Delivered Qty (SRLM)");
				if (column.equalsIgnoreCase("srlm_rejected_qty"))
					updatedColumnsList.add("As Per RSK Rejected Qty(SRLM)");
				// if(column.equalsIgnoreCase("srlm_short_sell"))updatedColumnsList.add("As Per
				// RSK Short Sell(SRLM)");
				if (column.equalsIgnoreCase("srlm_delvered_order"))
					updatedColumnsList.add("As Per RSK Delvered Order(SRLM)");
				if (column.equalsIgnoreCase("srlm_partial_delvered_order"))
					updatedColumnsList.add("As Per RSK Partial Delivered Order(SRLM)");

				if (column.equalsIgnoreCase("srlm_stitched_qty"))
					updatedColumnsList.add("As Per SHG Stitched Qty (SRLM)");
				if (column.equalsIgnoreCase("srlm_delvered_stitched_order"))
					updatedColumnsList.add("As Per SHG Stitched Order (SRLM)");
				if (column.equalsIgnoreCase("srlm_partial_delvered_stitched_order"))
					updatedColumnsList.add("As Per SHG Partial Stitched Order (SRLM)");
				if (column.equalsIgnoreCase("srlm_ready_to_delivered_qty"))
					updatedColumnsList.add("As Per SHG Delivered Qty (SRLM)");
				if (column.equalsIgnoreCase("srlm_ready_to_delivered_order"))
					updatedColumnsList.add("As Per SHG Delivered Order (SRLM)");
				if (column.equalsIgnoreCase("srlm_partial_ready_to_delivered_order"))
					updatedColumnsList.add("As Per SHG Partial Delivered Order (SRLM)");

				if (column.equalsIgnoreCase("wcd_delivered_qty"))
					updatedColumnsList.add("As Per RSK Delivered Qty (WCD)");
				if (column.equalsIgnoreCase("wcd_rejected_qty"))
					updatedColumnsList.add("As Per RSK Rejected Qty(WCD)");
				// if(column.equalsIgnoreCase("wcd_short_sell"))updatedColumnsList.add("As Per
				// RSK Short Sell(WCD)");
				if (column.equalsIgnoreCase("wcd_delvered_order"))
					updatedColumnsList.add("As Per RSK Delvered Order(WCD)");
				if (column.equalsIgnoreCase("wcd_partial_delvered_order"))
					updatedColumnsList.add("As Per RSK Partial Delivered Order(WCD)");

				if (column.equalsIgnoreCase("wcd_stitched_qty"))
					updatedColumnsList.add("As Per SHG Stitched Qty (WCD)");
				if (column.equalsIgnoreCase("wcd_delvered_stitched_order"))
					updatedColumnsList.add("As Per SHG Stitched Order (WCD)");
				if (column.equalsIgnoreCase("wcd_partial_delvered_stitched_order"))
					updatedColumnsList.add("As Per SHG Partial Stitched Order (WCD)");
				if (column.equalsIgnoreCase("wcd_ready_to_delivered_qty"))
					updatedColumnsList.add("As Per SHG Delivered Qty WCD)");
				if (column.equalsIgnoreCase("wcd_ready_to_delivered_order"))
					updatedColumnsList.add("As Per SHG Delivered Order (WCD)");
				if (column.equalsIgnoreCase("wcd_partial_ready_to_delivered_order"))
					updatedColumnsList.add("As Per SHG Partial Delivered Order (WCD)");
			}
			Map<String, String> rcDataTotalMap = rcDataTotal.get(0);
			Map<String, String> rcDataTotalMapFinal = new LinkedHashMap();

			for (Entry<String, String> entry : rcDataTotalMap.entrySet()) // using map.entrySet() for iteration
			{

				if (entry.getKey().equalsIgnoreCase("sulm_total_shg")) {
					rcDataTotalMapFinal.put("Onboarded SHG (SULM)", entry.getValue());
					if (sulmDataTotal != null)
						sulmDataTotal.put("Onboarded", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_is_interested_for_stiching")) {
					rcDataTotalMapFinal.put("Interested for stiching (SULM)", entry.getValue());
					if (sulmDataTotal != null)
						sulmDataTotal.put("Interested for stiching", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_approved_shg")) {
					rcDataTotalMapFinal.put("Approved SHG (SULM)", entry.getValue());
					if (sulmDataTotal != null)
						sulmDataTotal.put("Approved", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_stiching_capacity")) {
					rcDataTotalMapFinal.put("Stiching Capacity (SULM)", entry.getValue());
					if (sulmDataTotal != null)
						sulmDataTotal.put("Capacity", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("school_total")) {
					rcDataTotalMapFinal.put("Total Onboarded School", entry.getValue());
					if (schoolDataTotal != null) {
						schoolDataTotal.put("Onboarded", entry.getValue());
						schoolTotal = schoolTotal.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("boys")) {
					rcDataTotalMapFinal.put("Boys", entry.getValue());
					if (schoolDataTotal != null) {
						schoolDataTotal.put("Boys", entry.getValue());
						schoolTotalStudent = schoolTotalStudent.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("girls")) {
					rcDataTotalMapFinal.put("Girls", entry.getValue());
					if (schoolDataTotal != null) {
						schoolDataTotal.put("Girls", entry.getValue());
						schoolTotalStudent = schoolTotalStudent.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("school_data_finalized")) {
					rcDataTotalMapFinal.put("School Data Verified", entry.getValue());
					if (schoolDataTotal != null)
						schoolDataTotal.put("Verified", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("school_total_order_2020")) {
					rcDataTotalMapFinal.put("School Order Placed", entry.getValue());
					if (schoolDataTotal != null) {
						schoolDataTotal.put("Order Placed", entry.getValue());
						workkOrderCreatedSchool = workkOrderCreatedSchool.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_total_shg")) {
					rcDataTotalMapFinal.put("Onboarded SHG (SRLM)", entry.getValue());
					if (srlmDataTotal != null)
						srlmDataTotal.put("Onboarded", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_is_interested_for_stiching")) {
					rcDataTotalMapFinal.put("Interested for stiching (SRLM)", entry.getValue());
					if (srlmDataTotal != null)
						srlmDataTotal.put("Interested for stiching", entry.getValue());
				}
				if (entry.getKey().equalsIgnoreCase("srlm_approved_shg")) {
					rcDataTotalMapFinal.put("Approved SHG (SRLM)", entry.getValue());
					if (srlmDataTotal != null)
						srlmDataTotal.put("Approved", entry.getValue());

				}

				if (entry.getKey().equalsIgnoreCase("srlm_stiching_capacity")) {
					rcDataTotalMapFinal.put("Stiching Capacity (SRLM)", entry.getValue());
					if (srlmDataTotal != null)
						srlmDataTotal.put("Capacity", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_total_shg")) {
					rcDataTotalMapFinal.put("Onboarded SHG (WCD)", entry.getValue());
					if (wcdDataTotal != null)
						wcdDataTotal.put("Onboarded", entry.getValue());
				}
				if (entry.getKey().equalsIgnoreCase("wcd_is_interested_for_stiching")) {
					rcDataTotalMapFinal.put("Interested for stiching (WCD)", entry.getValue());
					if (wcdDataTotal != null)
						wcdDataTotal.put("Interested for stiching", entry.getValue());
				}
				if (entry.getKey().equalsIgnoreCase("wcd_approved_shg")) {
					rcDataTotalMapFinal.put("Approved SHG (WCD)", entry.getValue());
					if (wcdDataTotal != null)
						wcdDataTotal.put("Approved", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_stiching_capacity")) {
					rcDataTotalMapFinal.put("Stiching Capacity (WCD)", entry.getValue());
					if (wcdDataTotal != null)
						wcdDataTotal.put("Capacity", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_work_order_created_total")) {
					rcDataTotalMapFinal.put("Work Order Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmOrderApprovedChild.put("Order", entry.getValue());
						workkOrderCreated = workkOrderCreated.add(new BigDecimal(entry.getValue()));
					}
				}
				if (entry.getKey().equalsIgnoreCase("sulm_work_order_created_total_qty")) {
					rcDataTotalMapFinal.put("Work Order Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmOrderApprovedChild.put("Qty", entry.getValue());
						workkOrderCreatedUniform = workkOrderCreatedUniform.add(new BigDecimal(entry.getValue()));
					}
				}
				if (entry.getKey().equalsIgnoreCase("sulm_work_order_created_total_amt")) {
					rcDataTotalMapFinal.put("Work Order Approved Amt(SULM)", entry.getValue().toString());

					if (sulmOrderTotal != null) {
						sulmOrderApprovedChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString()) + "("
								+ entry.getValue().toString() + ")");
						workkOrderCreatedAmount = workkOrderCreatedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_work_order_created_total")) {
					rcDataTotalMapFinal.put("Work Order Approved (SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmOrderApprovedChild.put("Order", entry.getValue());
						workkOrderCreated = workkOrderCreated.add(new BigDecimal(entry.getValue()));
					}
				}
				if (entry.getKey().equalsIgnoreCase("srlm_work_order_created_total_qty")) {
					rcDataTotalMapFinal.put("Work Order Approved Qty(SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmOrderApprovedChild.put("Qty", entry.getValue());
						workkOrderCreatedUniform = workkOrderCreatedUniform.add(new BigDecimal(entry.getValue()));
					}
				}
				if (entry.getKey().equalsIgnoreCase("srlm_work_order_created_total_amt")) {
					rcDataTotalMapFinal.put("Work Order Approved Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null) {
						srlmOrderApprovedChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString()) + "("
								+ entry.getValue().toString() + ")");
						workkOrderCreatedAmount = workkOrderCreatedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_work_order_created_total")) {
					rcDataTotalMapFinal.put("Work Order Approved (WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdOrderApprovedChild.put("Order", entry.getValue());
					workkOrderCreated = workkOrderCreated.add(new BigDecimal(entry.getValue()));
				}
				if (entry.getKey().equalsIgnoreCase("wcd_work_order_created_total_qty")) {
					rcDataTotalMapFinal.put("Work Order Approved Qty(WCD)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdOrderApprovedChild.put("Qty", entry.getValue());
						workkOrderCreatedUniform = workkOrderCreatedUniform.add(new BigDecimal(entry.getValue()));
					}
				}
				if (entry.getKey().equalsIgnoreCase("wcd_work_order_created_total_amt")) {
					rcDataTotalMapFinal.put("Work Order Approved Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null) {
						wcdOrderApprovedChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString()) + "("
								+ entry.getValue().toString() + ")");
						workkOrderCreatedAmount = workkOrderCreatedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_approve_total")) {
					rcDataTotalMapFinal.put("Advance Payment Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentApprovedChild.put("Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_approve_total")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentApprovedChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentApprovedChild.put("Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentApprovedChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentApprovedChild.put("Amount",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentApprovedChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_approve_total")) {
					rcDataTotalMapFinal.put("Advance Payment Approved (SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentApprovedChild.put("Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_approve_total")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved (SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentApprovedChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Qty(SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentApprovedChild.put("Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Qty(SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentApprovedChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentApprovedChild.put("Amount",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentApprovedChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_approve_total")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Amt(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentApprovedChild.put("Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_approve_total")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Amt(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentApprovedChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Qty(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentApprovedChild.put("Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Qty(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentApprovedChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentApprovedChild.put("Amount",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentApprovedChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_issued_total")) {
					rcDataTotalMapFinal.put("Advance Payment Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmAdvancePaymentIssueChild.put("Order", entry.getValue());
						fundReleased = fundReleased.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_issued_total")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentIssueChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmAdvancePaymentIssueChild.put("Qty", entry.getValue());
						fundReleasedQty = fundReleasedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentIssueChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null) {
						sulmAdvancePaymentIssueChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
						fundReleasedAmount = fundReleasedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Payment Approved Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentIssueChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_issued_total")) {
					rcDataTotalMapFinal.put("Advance Payment Approved (SULM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmAdvancePaymentIssueChild.put("Order", entry.getValue());
						fundReleased = fundReleased.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_issued_total")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved (SULM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentIssueChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Qty(SULM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmAdvancePaymentIssueChild.put("Qty", entry.getValue());
						fundReleasedQty = fundReleasedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Qty(SULM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentIssueChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Amount(SULM)", entry.getValue().toString());
					if (srlmOrderTotal != null) {
						srlmAdvancePaymentIssueChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
						fundReleasedAmount = fundReleasedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Amt(SULM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentIssueChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_issued_total")) {
					rcDataTotalMapFinal.put("Advance Payment Approved (SULM)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdAdvancePaymentIssueChild.put("Order", entry.getValue());
						fundReleased = fundReleased.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_issued_total")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved (SULM)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentIssueChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Qty(SULM)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdAdvancePaymentIssueChild.put("Qty", entry.getValue());
						fundReleasedQty = fundReleasedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Qty(SULM)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentIssueChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Approved Amount(SULM)", entry.getValue().toString());
					if (wcdOrderTotal != null) {
						wcdAdvancePaymentIssueChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
						fundReleasedAmount = fundReleasedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Approved Amt(SULM)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentIssueChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_inprocess")) {
					rcDataTotalMapFinal.put("Advance Payment Inprocess (SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentStatusChild.put("Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_inprocess")) {
					rcDataTotalMapFinal.put("Total Advance Pay Inprocess (SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentStatusChild.put("Total Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Inprocess Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentStatusChild.put("Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Inprocess Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentStatusChild.put("Total Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_success")) {
					rcDataTotalMapFinal.put("Advance Payment Success(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null) {
						srlmAdvancePaymentStatusChild.put("Success", entry.getValue().toString());
						paymentSucc = paymentSucc.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_success")) {
					rcDataTotalMapFinal.put("Total Advance Payment Success(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentStatusChild.put("Total Success", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Success Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null) {
						srlmAdvancePaymentStatusChild.put("Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						paymentSuccAmount = paymentSuccAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Success Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentStatusChild.put("Total Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_failed")) {
					rcDataTotalMapFinal.put("Advance Payment Failed(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentStatusChild.put("Current Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_failed")) {
					rcDataTotalMapFinal.put("total Advance Pay Failed(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentStatusChild.put("Total Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_advance_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Failed Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentStatusChild.put("Current Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_advance_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Failed Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmAdvancePaymentStatusChild.put("Total Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_inprocess")) {
					rcDataTotalMapFinal.put("Advance Payment Inprocess (SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentStatusChild.put("Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_inprocess")) {
					rcDataTotalMapFinal.put("Total Advance Pay Inprocess (SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentStatusChild.put("Total Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Inprocess Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentStatusChild.put("Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Inprocess Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentStatusChild.put("Total Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_success")) {
					rcDataTotalMapFinal.put("Advance Payment Success(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null) {
						sulmAdvancePaymentStatusChild.put("Success", entry.getValue().toString());
						paymentSucc = paymentSucc.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_success")) {
					rcDataTotalMapFinal.put("Total Advance Pay Success(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentStatusChild.put("Total Success", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Success Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null) {
						sulmAdvancePaymentStatusChild.put("Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						paymentSuccAmount = paymentSuccAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Success Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentStatusChild.put("Total Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_failed")) {
					rcDataTotalMapFinal.put("Advance Payment Failed(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentStatusChild.put("Current Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_failed")) {
					rcDataTotalMapFinal.put("Total Advance Pay Failed(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentStatusChild.put("Total Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_advance_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Failed Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentStatusChild.put("Current Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_advance_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Failed Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmAdvancePaymentStatusChild.put("Total Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_inprocess")) {
					rcDataTotalMapFinal.put("Advance Payment Inprocess (WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentStatusChild.put("Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_inprocess")) {
					rcDataTotalMapFinal.put("Total Advance Pay Inprocess (WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentStatusChild.put("Total Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Inprocess Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentStatusChild.put("Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Inprocess Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentStatusChild.put("Total Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_success")) {
					rcDataTotalMapFinal.put("Advance Payment Success(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null) {
						wcdAdvancePaymentStatusChild.put("Success", entry.getValue().toString());
						paymentSucc = paymentSucc.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_success")) {
					rcDataTotalMapFinal.put("Total Advance Pay Success(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentStatusChild.put("Total Success", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Success Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null) {
						wcdAdvancePaymentStatusChild.put("Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						paymentSuccAmount = paymentSuccAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Success Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentStatusChild.put("Total Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_failed")) {
					rcDataTotalMapFinal.put("Advance Payment Failed(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentStatusChild.put("Current Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_failed")) {
					rcDataTotalMapFinal.put("Total Advance Pay Failed(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentStatusChild.put("Total Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_advance_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Advance Payment Failed Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentStatusChild.put("Current Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_advance_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Total Advance Pay Failed Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdAdvancePaymentStatusChild.put("Total Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				/************************************ Intermediate Payment *******************/

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_approve_total")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentApprovedChild.put("Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_approve_total")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentApprovedChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentApprovedChild.put("Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentApprovedChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentApprovedChild.put("Amount",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentApprovedChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_approve_total")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved (SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentApprovedChild.put("Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_approve_total")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved (SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentApprovedChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Qty(SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentApprovedChild.put("Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Qty(SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentApprovedChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentApprovedChild.put("Amount",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentApprovedChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_approve_total")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Amt(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentApprovedChild.put("Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_approve_total")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Amt(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentApprovedChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Qty(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentApprovedChild.put("Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Qty(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentApprovedChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentApprovedChild.put("Amount",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentApprovedChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_issued_total")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmIntermediatePaymentIssueChild.put("Order", entry.getValue());
						fundReleased = fundReleased.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_issued_total")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentIssueChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmIntermediatePaymentIssueChild.put("Qty", entry.getValue());
						fundReleasedQty = fundReleasedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentIssueChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null) {
						sulmIntermediatePaymentIssueChild.put("Amount",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						fundReleasedAmount = fundReleasedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Payment Approved Amt(SULM)",
							entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentIssueChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_issued_total")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved (SULM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmIntermediatePaymentIssueChild.put("Order", entry.getValue());
						fundReleased = fundReleased.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_issued_total")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved (SULM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentIssueChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Qty(SULM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmIntermediatePaymentIssueChild.put("Qty", entry.getValue());
						fundReleasedQty = fundReleasedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Qty(SULM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentIssueChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Amount(SULM)", entry.getValue().toString());
					if (srlmOrderTotal != null) {
						srlmIntermediatePaymentIssueChild.put("Amount",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						fundReleasedAmount = fundReleasedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Amt(SULM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentIssueChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_issued_total")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved (SULM)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdIntermediatePaymentIssueChild.put("Order", entry.getValue());
						fundReleased = fundReleased.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_issued_total")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved (SULM)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentIssueChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Qty(SULM)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdIntermediatePaymentIssueChild.put("Qty", entry.getValue());
						fundReleasedQty = fundReleasedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Qty(SULM)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentIssueChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Approved Amount(SULM)", entry.getValue().toString());
					if (wcdOrderTotal != null) {
						wcdIntermediatePaymentIssueChild.put("Amount",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						fundReleasedAmount = fundReleasedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Approved Amt(SULM)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentIssueChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_inprocess")) {
					rcDataTotalMapFinal.put("Intermediate Payment Inprocess (SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentStatusChild.put("Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_inprocess")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Inprocess (SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentStatusChild.put("Total Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Inprocess Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentStatusChild.put("Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Inprocess Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentStatusChild.put("Total Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_success")) {
					rcDataTotalMapFinal.put("Intermediate Payment Success(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null) {
						srlmIntermediatePaymentStatusChild.put("Success", entry.getValue().toString());
						paymentSucc = paymentSucc.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_success")) {
					rcDataTotalMapFinal.put("Total Intermediate Payment Success(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentStatusChild.put("Total Success", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Success Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null) {
						srlmIntermediatePaymentStatusChild.put("Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						paymentSuccAmount = paymentSuccAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Success Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentStatusChild.put("Total Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_failed")) {
					rcDataTotalMapFinal.put("Intermediate Payment Failed(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentStatusChild.put("Current Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_failed")) {
					rcDataTotalMapFinal.put("total Intermediate Pay Failed(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentStatusChild.put("Total Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_intermediate_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Failed Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentStatusChild.put("Current Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_intermediate_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Failed Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmIntermediatePaymentStatusChild.put("Total Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_inprocess")) {
					rcDataTotalMapFinal.put("Intermediate Payment Inprocess (SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentStatusChild.put("Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_inprocess")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Inprocess (SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentStatusChild.put("Total Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Inprocess Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentStatusChild.put("Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Inprocess Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentStatusChild.put("Total Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_success")) {
					rcDataTotalMapFinal.put("Intermediate Payment Success(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null) {
						sulmIntermediatePaymentStatusChild.put("Success", entry.getValue().toString());
						paymentSucc = paymentSucc.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_success")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Success(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentStatusChild.put("Total Success", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Success Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null) {
						sulmIntermediatePaymentStatusChild.put("Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						paymentSuccAmount = paymentSuccAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Success Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentStatusChild.put("Total Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_failed")) {
					rcDataTotalMapFinal.put("Intermediate Payment Failed(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentStatusChild.put("Current Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_failed")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Failed(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentStatusChild.put("Total Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_intermediate_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Failed Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentStatusChild.put("Current Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_intermediate_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Failed Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmIntermediatePaymentStatusChild.put("Total Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_inprocess")) {
					rcDataTotalMapFinal.put("Intermediate Payment Inprocess (WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentStatusChild.put("Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_inprocess")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Inprocess (WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentStatusChild.put("Total Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Inprocess Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentStatusChild.put("Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Inprocess Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentStatusChild.put("Total Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_success")) {
					rcDataTotalMapFinal.put("Intermediate Payment Success(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null) {
						wcdIntermediatePaymentStatusChild.put("Success", entry.getValue().toString());
						paymentSucc = paymentSucc.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_success")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Success(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentStatusChild.put("Total Success", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Success Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null) {
						wcdIntermediatePaymentStatusChild.put("Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						paymentSuccAmount = paymentSuccAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Success Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentStatusChild.put("Total Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_failed")) {
					rcDataTotalMapFinal.put("Intermediate Payment Failed(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentStatusChild.put("Current Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_failed")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Failed(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentStatusChild.put("Total Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_intermediate_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Intermediate Payment Failed Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentStatusChild.put("Current Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_intermediate_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Total Intermediate Pay Failed Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdIntermediatePaymentStatusChild.put("Total Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				/**********************************
				 * Final Payment
				 ******************************/
				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_approve_total")) {
					rcDataTotalMapFinal.put("Final Payment Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmFinalPaymentApprovedChild.put("Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_approve_total")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmFinalPaymentApprovedChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Final Payment Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmFinalPaymentApprovedChild.put("Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmFinalPaymentApprovedChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Approved Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentApprovedChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentApprovedChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_approve_total")) {
					rcDataTotalMapFinal.put("Final Payment Approved (SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmFinalPaymentApprovedChild.put("Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_approve_total")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved (SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmFinalPaymentApprovedChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Final Payment Approved Qty(SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmFinalPaymentApprovedChild.put("Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Qty(SRLM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmFinalPaymentApprovedChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Approved Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentApprovedChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentApprovedChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_approve_total")) {
					rcDataTotalMapFinal.put("Final Payment Approved Amt(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdFinalPaymentApprovedChild.put("Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_approve_total")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Amt(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdFinalPaymentApprovedChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Final Payment Approved Qty(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdFinalPaymentApprovedChild.put("Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_approve_total_qty")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Qty(WCD)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdFinalPaymentApprovedChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Approved Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentApprovedChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_approve_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentApprovedChild.put("Total Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_issued_total")) {
					rcDataTotalMapFinal.put("Final Payment Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmFinalPaymentIssueChild.put("Order", entry.getValue());
						fundReleased = fundReleased.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_issued_total")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved (SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmFinalPaymentIssueChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Final Payment Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmFinalPaymentIssueChild.put("Qty", entry.getValue());
						fundReleasedQty = fundReleasedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null)
						sulmFinalPaymentIssueChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Approved Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null) {
						sulmFinalPaymentIssueChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
						fundReleasedAmount = fundReleasedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Payment Approved Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentIssueChild.put("Total Amt", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_issued_total")) {
					rcDataTotalMapFinal.put("Final Payment Approved (SULM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmFinalPaymentIssueChild.put("Order", entry.getValue());
						fundReleased = fundReleased.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_issued_total")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved (SULM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmFinalPaymentIssueChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Final Payment Approved Qty(SULM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmFinalPaymentIssueChild.put("Qty", entry.getValue());
						fundReleasedQty = fundReleasedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Qty(SULM)", entry.getValue());
					if (srlmOrderTotal != null)
						srlmFinalPaymentIssueChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Approved Amount(SULM)", entry.getValue().toString());
					if (srlmOrderTotal != null) {
						srlmFinalPaymentIssueChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
						fundReleasedAmount = fundReleasedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Amt(SULM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentIssueChild.put("Total Amt", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_issued_total")) {
					rcDataTotalMapFinal.put("Final Payment Approved (SULM)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdFinalPaymentIssueChild.put("Order", entry.getValue());
						fundReleased = fundReleased.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_issued_total")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved (SULM)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdFinalPaymentIssueChild.put("Total Order", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Final Payment Approved Qty(SULM)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdFinalPaymentIssueChild.put("Qty", entry.getValue());
						fundReleasedQty = fundReleasedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_issued_total_qty")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Qty(SULM)", entry.getValue());
					if (wcdOrderTotal != null)
						wcdFinalPaymentIssueChild.put("Total Qty", entry.getValue());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Approved Amount(SULM)", entry.getValue().toString());
					if (wcdOrderTotal != null) {
						wcdFinalPaymentIssueChild.put("Amount", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
						fundReleasedAmount = fundReleasedAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_issued_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Approved Amt(SULM)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentIssueChild.put("Total Amt", SUPUtil.convertCurrency(entry.getValue().toString())
								+ "(" + entry.getValue().toString() + ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_inprocess")) {
					rcDataTotalMapFinal.put("Final Payment Inprocess (SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentStatusChild.put("Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_inprocess")) {
					rcDataTotalMapFinal.put("Total Final Pay Inprocess (SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentStatusChild.put("Total Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Inprocess Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentStatusChild.put("Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Inprocess Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentStatusChild.put("Total Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_success")) {
					rcDataTotalMapFinal.put("Final Payment Success(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null) {
						srlmFinalPaymentStatusChild.put("Success", entry.getValue().toString());
						paymentSucc = paymentSucc.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_success")) {
					rcDataTotalMapFinal.put("Total Final Payment Success(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentStatusChild.put("Total Success", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Success Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null) {
						srlmFinalPaymentStatusChild.put("Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						paymentSuccAmount = paymentSuccAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Success Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentStatusChild.put("Total Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_failed")) {
					rcDataTotalMapFinal.put("Final Payment Failed(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentStatusChild.put("Current Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_failed")) {
					rcDataTotalMapFinal.put("total Final Pay Failed(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentStatusChild.put("Total Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("srlm_final_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Failed Amount(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentStatusChild.put("Current Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("srlm_till_final_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Failed Amt(SRLM)", entry.getValue().toString());
					if (srlmOrderTotal != null)
						srlmFinalPaymentStatusChild.put("Total Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_inprocess")) {
					rcDataTotalMapFinal.put("Final Payment Inprocess (SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentStatusChild.put("Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_inprocess")) {
					rcDataTotalMapFinal.put("Total Final Pay Inprocess (SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentStatusChild.put("Total Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Inprocess Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentStatusChild.put("Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Inprocess Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentStatusChild.put("Total Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_success")) {
					rcDataTotalMapFinal.put("Final Payment Success(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null) {
						sulmFinalPaymentStatusChild.put("Success", entry.getValue().toString());
						paymentSucc = paymentSucc.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_success")) {
					rcDataTotalMapFinal.put("Total Final Pay Success(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentStatusChild.put("Total Success", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Success Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null) {
						sulmFinalPaymentStatusChild.put("Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						paymentSuccAmount = paymentSuccAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Success Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentStatusChild.put("Total Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_failed")) {
					rcDataTotalMapFinal.put("Final Payment Failed(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentStatusChild.put("Current Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_failed")) {
					rcDataTotalMapFinal.put("Total Final Pay Failed(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentStatusChild.put("Total Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("sulm_final_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Failed Amount(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentStatusChild.put("Current Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("sulm_till_final_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Failed Amt(SULM)", entry.getValue().toString());
					if (sulmOrderTotal != null)
						sulmFinalPaymentStatusChild.put("Total Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_inprocess")) {
					rcDataTotalMapFinal.put("Final Payment Inprocess (WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentStatusChild.put("Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_inprocess")) {
					rcDataTotalMapFinal.put("Total Final Pay Inprocess (WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentStatusChild.put("Total Inprocess", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Inprocess Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentStatusChild.put("Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_inprocess_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Inprocess Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentStatusChild.put("Total Inprocess Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_success")) {
					rcDataTotalMapFinal.put("Final Payment Success(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null) {
						wcdFinalPaymentStatusChild.put("Success", entry.getValue().toString());
						paymentSucc = paymentSucc.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_success")) {
					rcDataTotalMapFinal.put("Total Final Pay Success(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentStatusChild.put("Total Success", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Success Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null) {
						wcdFinalPaymentStatusChild.put("Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
						paymentSuccAmount = paymentSuccAmount.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_success_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Success Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentStatusChild.put("Total Success Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_failed")) {
					rcDataTotalMapFinal.put("Final Payment Failed(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentStatusChild.put("Current Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_failed")) {
					rcDataTotalMapFinal.put("Total Final Pay Failed(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentStatusChild.put("Total Failed", entry.getValue().toString());
				}

				if (entry.getKey().equalsIgnoreCase("wcd_final_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Final Payment Failed Amount(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentStatusChild.put("Current Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				if (entry.getKey().equalsIgnoreCase("wcd_till_final_payment_failed_total_amt")) {
					rcDataTotalMapFinal.put("Total Final Pay Failed Amt(WCD)", entry.getValue().toString());
					if (wcdOrderTotal != null)
						wcdFinalPaymentStatusChild.put("Total Failed Amt",
								SUPUtil.convertCurrency(entry.getValue().toString()) + "(" + entry.getValue().toString()
										+ ")");
				}

				/*
				 * if(entry.getKey().equalsIgnoreCase("sulm_short_sell")) {
				 * rcDataTotalMapFinal.put("As Per RSK Short Sell(SULM)", entry.getValue());
				 * if(sulmOrderTotal!=null) { sulmDeliveryData.put("Short Sell",
				 * entry.getValue()); shortSell=shortSell.add(new BigDecimal(entry.getValue()));
				 * } }
				 */

				if (entry.getKey().equalsIgnoreCase("sulm_delvered_order")) {
					rcDataTotalMapFinal.put("As Per RSK Delivered Order(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmDeliveryData.put("Delivered Order", entry.getValue());
						delveredOrder = delveredOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_partial_delvered_order")) {
					rcDataTotalMapFinal.put("As Per RSK Partial Delivered Order(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmDeliveryData.put("Partial Delivered Order", entry.getValue());
						partialDelveredOrder = partialDelveredOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_delivered_qty")) {
					rcDataTotalMapFinal.put("As Per RSK Delivered Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmDeliveryData.put("Delivered Qty", entry.getValue());
						deliveredQty = deliveredQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_rejected_qty")) {
					rcDataTotalMapFinal.put("As Per RSK Rejected Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmDeliveryData.put("Rejected Qty", entry.getValue());
						rejectedQty = rejectedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_ready_to_delivered_order")) {
					rcDataTotalMapFinal.put("As Per SHG Delivered Order(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmDeliveryDataAsPerSHG.put("Delivered Order", entry.getValue());
						readyToDeliveredOrder = readyToDeliveredOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_partial_ready_to_delivered_order")) {
					rcDataTotalMapFinal.put("As Per SHG Partial Delivered Order(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmDeliveryDataAsPerSHG.put("Partial Delivered Order", entry.getValue());
						partialReadyToDeliveredOrder = partialReadyToDeliveredOrder
								.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_ready_to_delivered_qty")) {
					rcDataTotalMapFinal.put("As Per SHG Delivered Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmDeliveryDataAsPerSHG.put("Delivered Qty", entry.getValue());
						readyToDeliveredQty = readyToDeliveredQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_delvered_stitched_order")) {
					rcDataTotalMapFinal.put("As Per SHG Stitched Order(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmDeliveryDataAsPerSHG.put("Stitched Order", entry.getValue());
						delveredStitchedOrder = delveredStitchedOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_partial_delvered_stitched_order")) {
					rcDataTotalMapFinal.put("As Per SHG Partial Stitched Order(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmDeliveryDataAsPerSHG.put("Partial Stitched Order", entry.getValue());
						partialDelveredStitchedOrder = partialDelveredStitchedOrder
								.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("sulm_stitched_qty")) {
					rcDataTotalMapFinal.put("As Per SHG Stitched Qty(SULM)", entry.getValue());
					if (sulmOrderTotal != null) {
						sulmDeliveryDataAsPerSHG.put("Stitched Qty", entry.getValue());
						stitchedQty = stitchedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				/*
				 * if(entry.getKey().equalsIgnoreCase("srlm_short_sell")) {
				 * rcDataTotalMapFinal.put("As Per RSK Short Sell(SRLM)", entry.getValue());
				 * if(srlmOrderTotal!=null) { srlmDeliveryData.put("Short Sell",
				 * entry.getValue()); shortSell=shortSell.add(new BigDecimal(entry.getValue()));
				 * } }
				 */

				if (entry.getKey().equalsIgnoreCase("srlm_delvered_order")) {
					rcDataTotalMapFinal.put("As Per RSK Delivered Order(SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmDeliveryData.put("Delivered Order", entry.getValue());
						delveredOrder = delveredOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_partial_delvered_order")) {
					rcDataTotalMapFinal.put("As Per RSK Partial Delivered Order(SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmDeliveryData.put("Partial Delivered Order", entry.getValue());
						partialDelveredOrder = partialDelveredOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_delivered_qty")) {
					rcDataTotalMapFinal.put("As Per RSK Delivered Qty(SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmDeliveryData.put("Delivered Qty", entry.getValue());
						deliveredQty = deliveredQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_rejected_qty")) {
					rcDataTotalMapFinal.put("As Per RSK Rejected Qty(SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmDeliveryData.put("Rejected Qty", entry.getValue());
						rejectedQty = rejectedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_ready_to_delivered_order")) {
					rcDataTotalMapFinal.put("As Per SHG Delivered Order(SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmDeliveryDataAsPerSHG.put("Delivered Order", entry.getValue());
						readyToDeliveredOrder = readyToDeliveredOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_partial_ready_to_delivered_order")) {
					rcDataTotalMapFinal.put("As Per SHG Partial Delivered Order(SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmDeliveryDataAsPerSHG.put("Partial Delivered Order", entry.getValue());
						partialReadyToDeliveredOrder = partialReadyToDeliveredOrder
								.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_ready_to_delivered_qty")) {
					rcDataTotalMapFinal.put("As Per SHG Delivered Qty(SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmDeliveryDataAsPerSHG.put("Delivered Qty", entry.getValue());
						readyToDeliveredQty = readyToDeliveredQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_delvered_stitched_order")) {
					rcDataTotalMapFinal.put("Stitched Order(SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmDeliveryDataAsPerSHG.put("Stitched Order", entry.getValue());
						delveredStitchedOrder = delveredStitchedOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("srlm_partial_delvered_stitched_order")) {
					rcDataTotalMapFinal.put("As Per SHG Partial Stitched Order(SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmDeliveryDataAsPerSHG.put("Partial Stitched Order", entry.getValue());
						partialDelveredStitchedOrder = partialDelveredStitchedOrder
								.add(new BigDecimal(entry.getValue()));
					}
				}
				if (entry.getKey().equalsIgnoreCase("srlm_stitched_qty")) {
					rcDataTotalMapFinal.put("As Per SHG Stitched Qty(SRLM)", entry.getValue());
					if (srlmOrderTotal != null) {
						srlmDeliveryDataAsPerSHG.put("Stitched Qty", entry.getValue());
						stitchedQty = stitchedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				/*
				 * if(entry.getKey().equalsIgnoreCase("wcd_short_sell")) {
				 * rcDataTotalMapFinal.put("As Per RSK Short Sell(WCD)", entry.getValue());
				 * if(wcdOrderTotal!=null) { wcdDeliveryData.put("Short Sell",
				 * entry.getValue()); shortSell=shortSell.add(new BigDecimal(entry.getValue()));
				 * } }
				 */

				if (entry.getKey().equalsIgnoreCase("wcd_delvered_order")) {
					rcDataTotalMapFinal.put("As Per RSK Delivered Order(WCD)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdDeliveryData.put("Delivered Order", entry.getValue());
						delveredOrder = delveredOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_partial_delvered_order")) {
					rcDataTotalMapFinal.put("As Per RSK Partial Delivered Order(WCD)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdDeliveryData.put("Partial Delivered Order", entry.getValue());
						partialDelveredOrder = partialDelveredOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_delivered_qty")) {
					rcDataTotalMapFinal.put("As Per RSK Delivered Qty(WCD)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdDeliveryData.put("Delivered Qty", entry.getValue());
						deliveredQty = deliveredQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_rejected_qty")) {
					rcDataTotalMapFinal.put("As Per RSK Rejected Qty(WCD)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdDeliveryData.put("Rejected Qty", entry.getValue());
						rejectedQty = rejectedQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_ready_to_delivered_order")) {
					rcDataTotalMapFinal.put("As Per SHG Delivered Order(WCD)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdDeliveryDataAsPerSHG.put("Delivered Order", entry.getValue());
						readyToDeliveredOrder = readyToDeliveredOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_partial_ready_to_delivered_order")) {
					rcDataTotalMapFinal.put("As Per SHG Partial Delivered Order(WCD)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdDeliveryDataAsPerSHG.put("Partial Delivered Order", entry.getValue());
						partialReadyToDeliveredOrder = partialReadyToDeliveredOrder
								.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_ready_to_delivered_qty")) {
					rcDataTotalMapFinal.put("As Per SHG Delivered Qty(WCD)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdDeliveryDataAsPerSHG.put("Delivered Qty", entry.getValue());
						readyToDeliveredQty = readyToDeliveredQty.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_delvered_stitched_order")) {
					rcDataTotalMapFinal.put("Stitched Order(WCD)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdDeliveryDataAsPerSHG.put("Stitched Order", entry.getValue());
						delveredStitchedOrder = delveredStitchedOrder.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_partial_delvered_stitched_order")) {
					rcDataTotalMapFinal.put("As Per SHG Partial Stitched Order(WCD)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdDeliveryDataAsPerSHG.put("Partial Stitched Order", entry.getValue());
						partialDelveredStitchedOrder = partialDelveredStitchedOrder
								.add(new BigDecimal(entry.getValue()));
					}
				}

				if (entry.getKey().equalsIgnoreCase("wcd_stitched_qty")) {
					rcDataTotalMapFinal.put("As Per SHG Stitched Qty(WCD)", entry.getValue());
					if (wcdOrderTotal != null) {
						wcdDeliveryDataAsPerSHG.put("Stitched Qty", entry.getValue());
						stitchedQty = stitchedQty.add(new BigDecimal(entry.getValue()));
					}
				}

			}

			// OrderSummery.put("", schoolTotal.toString());
			// OrderSummery.put("", workkOrderCreatedSchool.toString());
			// OrderSummery.put("", schoolTotalStudent.toString());
			BigDecimal orderPercentage = new BigDecimal(0);
			if (workkOrderCreatedUniform.compareTo(new BigDecimal(0)) == 1
					&& schoolTotalStudent.compareTo(new BigDecimal(0)) == 1) {
				orderPercentage = workkOrderCreatedUniform.divide(new BigDecimal(2), 2, RoundingMode.HALF_EVEN)
						.divide(schoolTotalStudent, 2, RoundingMode.HALF_EVEN).multiply(new BigDecimal(100));
			}

			OrderSummery.put("% Progress (Order Placed )", orderPercentage.toString());
			OrderSummery.put("No. of  Order Placed", workkOrderCreated.toString());
			OrderSummery.put("No. of Student(Order Placed)",
					workkOrderCreatedUniform.divide(new BigDecimal(2), 0, RoundingMode.HALF_UP).toString());
			OrderSummery.put("Orders Placed (Total Amount)", SUPUtil.convertCurrency(workkOrderCreatedAmount.toString())
					+ "(" + workkOrderCreatedAmount.toString() + ")");
			OrderSummery.put("Total Fund Released",
					SUPUtil.convertCurrency(fundReleasedAmount.toString()) + "(" + fundReleasedAmount.toString() + ")");
			OrderSummery.put("Total Payment Success",
					SUPUtil.convertCurrency(paymentSuccAmount.toString()) + "(" + paymentSuccAmount.toString() + ")");
//COALESCE(ROUND(ROUND(COALESCE(SUM((sulm_work_order_created_total_qty+srlm_work_order_created_total_qty+wcd_work_order_created_total_qty))) / 2 ,0)/SUM(boys+girls) * 100,2),0) AS order_percentage

			Map<String, String> totalDeliveryData = new LinkedHashMap<>();
			totalDeliveryData.put("Delivered Order", delveredOrder.toString());
			totalDeliveryData.put("Partial Delivered Order", partialDelveredOrder.toString());
			totalDeliveryData.put("Delivered Qty", deliveredQty.toString());
			totalDeliveryData.put("Rejected Qty", rejectedQty.toString());
			// totalDeliveryData.put("Short Sell", shortSell.toString());

			Map<String, String> totalDeliveryDataAsPerShg = new LinkedHashMap<>();
			totalDeliveryDataAsPerShg.put("Delivered Order", readyToDeliveredOrder.toString());
			totalDeliveryDataAsPerShg.put("Partial Delivered Order", partialReadyToDeliveredOrder.toString());
			totalDeliveryDataAsPerShg.put("Delivered Qty", readyToDeliveredQty.toString());
			totalDeliveryDataAsPerShg.put("Stitched Qty", stitchedQty.toString());
			totalDeliveryDataAsPerShg.put("Stitched Order", delveredStitchedOrder.toString());
			totalDeliveryDataAsPerShg.put("Partial Stitched  Order ", partialDelveredStitchedOrder.toString());

			dashBoardDataJson.setAaData(rcData);
			dashBoardDataJson.setOrderSummery(OrderSummery);
			dashBoardDataJson.setTotalDeliveryData(totalDeliveryData);
			dashBoardDataJson.setTotalDeliveryDataAsPerShg(totalDeliveryDataAsPerShg);

			dashBoardDataJson.setAaDataTotal(rcDataTotalMapFinal);
			dashBoardDataJson.setAaColumn(updatedColumnsList);
			dashBoardDataJson.setSchoolDataTotal(schoolDataTotal);
			dashBoardDataJson.setSulmDataTotal(sulmDataTotal);
			dashBoardDataJson.setSulmOrderTotal(sulmOrderTotal);
			dashBoardDataJson.setSrlmDataTotal(srlmDataTotal);
			dashBoardDataJson.setSrlmOrderTotal(srlmOrderTotal);
			dashBoardDataJson.setWcdDataTotal(wcdDataTotal);
			dashBoardDataJson.setWcdOrderTotal(wcdOrderTotal);

			dashBoardDataJson.setSulmOrderApprovedChild(sulmOrderApprovedChild);
			dashBoardDataJson.setSrlmOrderApprovedChild(srlmOrderApprovedChild);
			dashBoardDataJson.setWcdOrderApprovedChild(wcdOrderApprovedChild);

			// dashBoardDataJson.setSulmAdvancePaymentApprovedChild(sulmAdvancePaymentApprovedChild);
			// dashBoardDataJson.setSrlmAdvancePaymentApprovedChild(srlmAdvancePaymentApprovedChild);
			// dashBoardDataJson.setWcdAdvancePaymentApprovedChild(wcdAdvancePaymentApprovedChild);

			// dashBoardDataJson.setSulmAdvancePaymentIssueChild(sulmAdvancePaymentIssueChild);
			// dashBoardDataJson.setSrlmAdvancePaymentIssueChild(srlmAdvancePaymentIssueChild);
			// dashBoardDataJson.setWcdAdvancePaymentIssueChild(wcdAdvancePaymentIssueChild);

			dashBoardDataJson.setSulmAdvancePaymentStatusChild(sulmAdvancePaymentStatusChild);
			dashBoardDataJson.setSrlmAdvancePaymentStatusChild(srlmAdvancePaymentStatusChild);
			dashBoardDataJson.setWcdAdvancePaymentStatusChild(wcdAdvancePaymentStatusChild);

			// dashBoardDataJson.setSulmIntermediatePaymentStatusChild(sulmIntermediatePaymentStatusChild);
			dashBoardDataJson.setSrlmIntermediatePaymentStatusChild(srlmIntermediatePaymentStatusChild);
			dashBoardDataJson.setWcdIntermediatePaymentStatusChild(wcdIntermediatePaymentStatusChild);

			dashBoardDataJson.setSulmFinalPaymentStatusChild(sulmFinalPaymentStatusChild);
			dashBoardDataJson.setSrlmFinalPaymentStatusChild(srlmFinalPaymentStatusChild);
			dashBoardDataJson.setWcdFinalPaymentStatusChild(wcdFinalPaymentStatusChild);

			dashBoardDataJson.setSulmDeliveryData(sulmDeliveryData);
			dashBoardDataJson.setSrlmDeliveryData(srlmDeliveryData);
			dashBoardDataJson.setWcdDeliveryData(wcdDeliveryData);

			dashBoardDataJson.setSulmDeliveryDataAsPerShg(sulmDeliveryDataAsPerSHG);
			dashBoardDataJson.setSrlmDeliveryDataAsPerShg(srlmDeliveryDataAsPerSHG);
			dashBoardDataJson.setWcdDeliveryDataAsPerShg(wcdDeliveryDataAsPerSHG);

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching Merchant List " + e);
		}

		return dashBoardDataJson;
	}  
//****************************************************************************************
	@Override
	public String updateSchoolStudentCounts() {

		String sessionId = schoolMasterService.fetchDefaultSessionId();

		String updateSql = "UPDATE tbl_school_session_detail_config AS a JOIN "
				+ " (SELECT school_code,session_id,SUM(total_count) AS total_count,SUM(male_count) AS male_count,SUM(female_count) AS female_count FROM tbl_school_class_details WHERE session_id = '"
				+ sessionId + "' "
				+ " GROUP BY school_code,session_id) AS b ON a.sch_code=b.school_code AND a.session_id=b.session_id "
				+ " SET a.total_count=b.total_count,a.male_count=b.male_count,a.female_count=b.female_count WHERE  a.session_id = '"
				+ sessionId + "'  ";

		/*
		 * String updateSql = "UPDATE  tbl_school_master AS a JOIN " +
		 * " (SELECT school_code,SUM(total_count) AS total_count,SUM(male_count) AS male_count,SUM(female_count) AS female_count FROM tbl_school_class_details "
		 * + " GROUP BY school_code)AS b ON a.sch_code=b.school_code " +
		 * " SET a.total_count=b.total_count,a.male_count=b.male_count,a.female_count=b.female_count "
		 * ;
		 */
		boolean isUpdate = dashBordReportDAO.updateDashBoardMatrixReport(updateSql);
		System.out.println("UPDATE SQL STATUS" + isUpdate + " SQL - " + updateSql);
		return null;
	}  

	@Override
	public List<Map<String, String>> getData(ProfileBean userProfileBean, String sqlStatement, String columnNames) {
		List<Map<String, String>> rcData = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames);
		return rcData;
	}

	@Override
	public int getCounts(ProfileBean userProfileBean, String sqlStatement) {
		return commonDAO.getCountTblDataWithSqlForUpdate(sqlStatement);
	} 
	//******************removing uniformDeliveryMis1 references********************************
/*	@Override
	public ResponseDataTableJson getUniformDeliveryMis1(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		ResponseDataTableJson json = new ResponseDataTableJson();

		try {

			int rowCounts = 0;
			List<Map<String, String>> bean = new ArrayList<>();

			int size = pageable.getPageSize();
			int pagesize = pageable.getPageNumber();
			int offset = (pagesize == 0) ? pagesize : ((size * pagesize) - 1);
			Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());
			String leftJoin = "";

			String columnNames = "district,localbody,block,unique_sulm_shg,unique_srlm_shg,unique_wcd_shg,school_total,school_total_order_2020,total_students,order_percentage,"
					+ "sulm_work_order_created_total,srlm_work_order_created_total,wcd_work_order_created_total,"
					+ "sulm_order_placed_uniform,srlm_order_placed_uniform,wcd_order_placed_uniform,"
					+ "order_created_total_amt,order_amount_released_,fund_release_percentage,sulm_advance_payment_success_total_amt,sulm_intermediate_payment_success_total_amt,sulm_final_payment_success_total_amt,"
					+ "srlm_advance_payment_success_total_amt,srlm_intermediate_payment_success_total_amt,srlm_final_payment_success_total_amt,"
					+ "wcd_advance_payment_success_total_amt,wcd_intermediate_payment_success_total_amt,wcd_final_payment_success_total_amt,sulm_delvered_order,sulm_partial_delvered_order,sulm_delivered_qty,srlm_delvered_order,srlm_partial_delvered_order,srlm_delivered_qty,wcd_delvered_order,wcd_partial_delvered_order,wcd_delivered_qty";

			String groupByColumn = "district_demography_id,localbody_demography_id,block_demography_id,educationblock_demography_id,is_urban ORDER BY district,localbody,block,educationblock";
			// String columnNamesTotal = "" ;

			String selectColumn = " unique_sulm_shg,unique_srlm_shg,unique_wcd_shg,"
					+ " COALESCE(SUM(school_total), 0) AS school_total,"
					+ " COALESCE(SUM(school_total_order_2020), 0) AS school_total_order_2020,"
					+ " COALESCE(SUM(boys+girls), 0) AS total_students,"
					+ " COALESCE(ROUND(SUM(school_total_order_2020)/SUM(school_total) * 100,2),0) AS order_percentage,"
					+ " COALESCE(SUM(sulm_work_order_created_total), 0) as sulm_work_order_created_total,"
					+ " COALESCE(SUM(srlm_work_order_created_total), 0) as srlm_work_order_created_total,"
					+ " COALESCE(SUM(wcd_work_order_created_total), 0) as wcd_work_order_created_total, " +
					// "ROUND(COALESCE(SUM((sulm_work_order_created_total_qty+srlm_work_order_created_total_qty+wcd_work_order_created_total_qty)))
					// / 2 ,0) AS order_placed_student, " +
					// "COALESCE(SUM((sulm_work_order_created_total_qty+srlm_work_order_created_total_qty+wcd_work_order_created_total_qty)))
					// AS order_placed_uniform, " +
					" ROUND(COALESCE(SUM((sulm_work_order_created_total_qty))),0) AS sulm_order_placed_uniform, "
					+ " ROUND(COALESCE(SUM((srlm_work_order_created_total_qty))),0) AS srlm_order_placed_uniform, "
					+ " ROUND(COALESCE(SUM((wcd_work_order_created_total_qty))),0) AS wcd_order_placed_uniform, "
					+ " COALESCE(SUM(sulm_work_order_created_total_amt+srlm_work_order_created_total_amt+wcd_work_order_created_total_amt), 0) AS order_created_total_amt, "
					+ " COALESCE(SUM(sulm_advance_payment_success_total_amt+sulm_intermediate_payment_success_total_amt+sulm_final_payment_success_total_amt+"
					+ " srlm_advance_payment_success_total_amt+srlm_intermediate_payment_success_total_amt+srlm_final_payment_success_total_amt+"
					+ " wcd_advance_payment_success_total_amt+wcd_intermediate_payment_success_total_amt+wcd_final_payment_success_total_amt), 0) AS order_amount_released_,"
					+ " COALESCE(ROUND(SUM(sulm_advance_payment_success_total_amt+sulm_intermediate_payment_success_total_amt+sulm_final_payment_success_total_amt+"
					+ " srlm_advance_payment_success_total_amt+srlm_intermediate_payment_success_total_amt+srlm_final_payment_success_total_amt+wcd_advance_payment_success_total_amt+wcd_intermediate_payment_success_total_amt+wcd_final_payment_success_total_amt)"
					+ " /SUM(sulm_work_order_created_total_amt+srlm_work_order_created_total_amt+wcd_work_order_created_total_amt) * 100,2),0) AS fund_release_percentage,"
					+ " COALESCE(SUM(sulm_advance_payment_success_total_amt), 0) AS sulm_advance_payment_success_total_amt,"
					+ " COALESCE(SUM(sulm_intermediate_payment_success_total_amt), 0) AS sulm_intermediate_payment_success_total_amt,"
					+ " COALESCE(SUM(sulm_final_payment_success_total_amt), 0) AS sulm_final_payment_success_total_amt, "
					+ " COALESCE(SUM(srlm_advance_payment_success_total_amt), 0) AS srlm_advance_payment_success_total_amt, "
					+ " COALESCE(SUM(srlm_intermediate_payment_success_total_amt), 0) AS srlm_intermediate_payment_success_total_amt, "
					+ " COALESCE(SUM(srlm_final_payment_success_total_amt), 0) AS srlm_final_payment_success_total_amt, "
					+ " COALESCE(SUM(wcd_advance_payment_success_total_amt), 0) AS wcd_advance_payment_success_total_amt,"
					+ " COALESCE(SUM(wcd_intermediate_payment_success_total_amt), 0) AS wcd_intermediate_payment_success_total_amt,"
					+ " COALESCE(SUM(wcd_final_payment_success_total_amt), 0) AS wcd_final_payment_success_total_amt, "
					+ " COALESCE(SUM(sulm_delvered_order), 0) AS sulm_delvered_order, "
					+ " COALESCE(SUM(sulm_partial_delvered_order), 0) AS sulm_partial_delvered_order, "
					+ " COALESCE(SUM(sulm_delivered_qty), 0) AS sulm_delivered_qty, "
					+ " COALESCE(SUM(srlm_delvered_order), 0) AS srlm_delvered_order, "
					+ " COALESCE(SUM(srlm_partial_delvered_order), 0) AS srlm_partial_delvered_order, "
					+ " COALESCE(SUM(srlm_delivered_qty), 0) AS srlm_delivered_qty, "
					+ " COALESCE(SUM(wcd_delvered_order), 0) AS wcd_delvered_order, "
					+ " COALESCE(SUM(wcd_partial_delvered_order), 0) AS wcd_partial_delvered_order, "
					+ " COALESCE(SUM(wcd_delivered_qty), 0) AS wcd_delivered_qty ";

			String compQuery = "  WHERE (A.district IS NOT NULL AND A.district!='') ";

			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			// compQuery += SUPUtil.demoGraphyQuery(parentDemography);

			if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)
					&& parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK) {
				LocationBean location = SUPUtil.getLocationParentDemography(parentDemography.getDemoGraphyId());
				compQuery += " AND ( (A.educationblock_demography_id = " + parentDemography.getDemoGraphyId()
						+ ") OR  (A.district_demography_id = " + location.getDistrict().getDemoGraphyId()
						+ " AND A.educationblock_demography_id=0 ) )";
			} else {
				compQuery += SUPUtil.demoGraphyQuery(parentDemography);
			}

			String searchBoxVal = requestMap.get("searchBoxVal");
			if (searchBoxVal != null && !searchBoxVal.equals("")) {
				compQuery += " AND (A.district like  '%" + searchBoxVal.trim() + "%') ";
			}

			String district = requestMap.get("district");
			if (district != null && !district.equals("")) {
				compQuery += " AND A.district_demography_id = " + district;
			}

			String block = requestMap.get("block");
			if (block != null && !block.equals("")) {
				compQuery += " AND  A.block_demography_id = " + block;
			}

			String educationBlock = requestMap.get("educationBlock");
			if (educationBlock != null && !educationBlock.equals("")) {
				compQuery += " AND  A.educationblock_demography_id = " + educationBlock;
			}

			String sessionId = requestMap.get("sessionId");
			if (StringUtils.isNotBlank(sessionId)) {
				compQuery += " AND A.session_id = " + sessionId;
			} else {
				sessionId = schoolMasterService.fetchDefaultSessionId();
				compQuery += " AND A.session_id = " + sessionId;
			}

			if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {

				if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
					selectColumn = " A.district,'NA' as localbody,'NA' as block, " + selectColumn;
					leftJoin = " LEFT JOIN report_district_wise_unique_shg AS U on (U.demography_name_eng=A.district and report_type='DISTRICT')  ";
					groupByColumn = " GROUP BY A.district_demography_id ORDER BY A.district ASC ";
				} else if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
					selectColumn = " A.district,A.localbody,'NA' as block," + selectColumn;
					leftJoin = " LEFT JOIN report_district_wise_unique_shg AS U on (U.demography_name_eng=A.localbody and report_type='LOCALBODY')  ";
					groupByColumn = " GROUP BY A.district_demography_id,A.localbody_demography_id ORDER BY A.district,A.localbody ";
				}
			} else if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {

				if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
					selectColumn = " A.district,'NA' as localbody,'NA' as block," + selectColumn;
					leftJoin = " LEFT JOIN report_district_wise_unique_shg AS U on (U.demography_name_eng=A.district and report_type='DISTRICT')  ";
					groupByColumn = " GROUP BY A.district_demography_id ORDER BY A.district ASC ";
				} else if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT
						|| parentDemography.getDemographyTypeBean()
								.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK) {
					selectColumn = " A.district,'NA' as localbody,A.block," + selectColumn;
					leftJoin = " LEFT JOIN report_district_wise_unique_shg AS U on (U.demography_name_eng=A.block and report_type='BLOCK')  ";
					groupByColumn = " GROUP BY A.district_demography_id,A.block_demography_id ORDER BY A.district,A.block ASC";
				}
			} else if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {

				if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
					selectColumn = " A.district,'NA' as localbody,'NA' as block, " + selectColumn;
					leftJoin = " LEFT JOIN report_district_wise_unique_shg AS U on (U.demography_name_eng=A.district and report_type='DISTRICT')  ";
					groupByColumn = " GROUP BY A.district_demography_id ORDER BY A.district ASC ";
				} else if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT
						|| parentDemography.getDemographyTypeBean()
								.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK) {
					selectColumn = " A.district,'NA' as localbody,A.block," + selectColumn;
					leftJoin = " LEFT JOIN report_district_wise_unique_shg AS U on (U.demography_name_eng=A.block and report_type='BLOCK')  ";
					groupByColumn = " GROUP BY A.district_demography_id,A.block_demography_id ORDER BY A.district,A.block ASC ";
				}
			} else if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) {

				if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
					selectColumn = " A.district as district,'NA' as localbody,'NA' as block," + selectColumn;
					leftJoin = " LEFT JOIN report_district_wise_unique_shg AS U on (U.demography_name_eng=A.district and report_type='DISTRICT')  ";
					groupByColumn = " GROUP BY A.district_demography_id ORDER BY A.district ASC ";
				} else if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
					selectColumn = " A.district,A.localbody,A.educationblock as block," + selectColumn;
					leftJoin = " LEFT JOIN report_district_wise_unique_shg AS U on (U.demography_name_eng=A.educationblock and report_type='EDUCATIONBLOCK')  ";
					groupByColumn = " GROUP BY A.educationblock_demography_id ORDER BY A.district,A.educationblock";
				} else if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK) {
					selectColumn = "  A.district,A.localbody , A.educationblock as block," + selectColumn;
					leftJoin = " LEFT JOIN report_district_wise_unique_shg AS U on (U.demography_name_eng=A.educationblock and report_type='EDUCATIONBLOCK')  ";
					groupByColumn = "  GROUP BY  A.educationblock_demography_id ORDER BY A.district,A.educationblock";
				}
			}

			String sqlStatement = "SELECT " + selectColumn + "  FROM report_general_counts AS A  " + leftJoin
					+ compQuery + "  " + groupByColumn;
			String sqlStatementTotal = "SELECT COUNT(1) AS cnt FROM (" + sqlStatement + " ) AS tmp ";

			sqlStatement = sqlStatement + " LIMIT " + offset + "," + size;

			System.out.println("sqlStatement>>>>" + sqlStatement);

			// String sqlStatementTotal = "SELECT COUNT(1) FROM report_general_counts AS A
			// "+ compQuery ;

			logger.debug("DashBoard SQL- " + sqlStatementTotal);
			System.out.println("DashBoard SQL- " + sqlStatementTotal);
			// columnNames=columnNames.substring(0, columnNames.lastIndexOf(","));
			// columnNamesTotal=columnNamesTotal.substring(0,
			// columnNamesTotal.lastIndexOf(","));

			rowCounts = getCounts(userProfileBean, sqlStatementTotal);
			if (rowCounts > 0) {
				bean = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames);

				for (Map<String, String> row : bean) {
					index = index + 1;
					String indexStr = index + "";
					row.put("index", indexStr);
				}
			}

			json.setiTotalDisplayRecords(rowCounts);
			json.setiTotalRecords(rowCounts);
			json.setAaData(bean);

		} catch (Exception e) {
			String errorMsg = e.getMessage();
		}
		return json;
	} */
//**********************************************************************************************
	
	//******************removing uniformDeliveryMis2 references********************************
//	@Override
//	public ResponseDataTableJson getUniformDeliveryMis2(Pageable pageable, ProfileBean userProfileBean,
//			Map<String, String> requestMap) {
//
//		ResponseDataTableJson json = new ResponseDataTableJson();
//		try {
//			int rowCounts = 0;
//			List<Map<String, String>> bean = new ArrayList<>();
//
//			int size = pageable.getPageSize();
//			int pagesize = pageable.getPageNumber();
//			int offset = (pagesize == 0) ? pagesize : ((size * pagesize) - 1);
//			Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());
//			String leftJoin = "";
//
//			String columnNames = "demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,sub_department_id,shg_group_code,shg_name,work_order_created_total,work_order_created_total_qty,work_order_created_total_amt,advance_payment_success,advance_payment_success_total_amt,intermediate_payment_success,intermediate_payment_success_total_amt,final_payment_success,final_payment_success_total_amt,delvered_order,partial_delvered_order,delivered_qty,rejected_qty,short_sell";
//
//			String groupByColumn = " GROUP BY sub_department_id,shg_group_code,state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id ORDER BY A.district_demography_id ";
//
//			String selectColumn = " sub_department_id,  shg_group_code,shg_name,"
//					+ " COUNT(order_id) AS work_order_created_total,  "
//					+ " SUM(total_order_qty) AS work_order_created_total_qty, "
//					+ " SUM(total_order_qty*unit_price) AS work_order_created_total_amt,"
//					+ " SUM(CASE WHEN (A.order_status>=7 AND A.order_status<=16) THEN 1 ELSE 0 END) AS advance_payment_success,"
//					+ " SUM(CASE WHEN (A.order_status>=7 AND A.order_status<=16) THEN (initial_release_amount) ELSE 0 END) AS advance_payment_success_total_amt,"
//					+ " SUM(CASE WHEN (A.order_status>=7 AND A.order_status<=16 AND A.intermediate_payment_status=6) THEN 1 ELSE 0 END) AS intermediate_payment_success, "
//					+ " SUM(CASE WHEN (A.order_status>=7 AND A.order_status<=16 AND A.intermediate_payment_status=6 ) THEN (A.intermediate_release_amount) ELSE 0 END) AS intermediate_payment_success_total_amt, "
//					+ " SUM(CASE WHEN (A.order_status>=14 AND A.order_status<=16) THEN 1 ELSE 0 END) AS final_payment_success, "
//					+ " SUM(CASE WHEN (A.order_status>=14 AND A.order_status<=16 ) THEN (A.final_release_amount) ELSE 0 END) AS final_payment_success_total_amt, "
//					+ " SUM(A.delivered_qty) AS delivered_qty ,"
//					+ " SUM(CASE WHEN (A.order_status>=8 AND A.order_status<=16) THEN A.rejected_qty ELSE 0 END) AS rejected_qty, "
//					+ " SUM(CASE WHEN (A.order_status>=8 AND A.order_status<=16) THEN (total_order_qty-(A.delivered_qty+A.rejected_qty)) ELSE 0 END) AS short_sell, "
//					+ " SUM(CASE WHEN (A.order_status>=8 AND A.order_status<=16) THEN 1 ELSE 0 END) AS delvered_order,"
//					+ " SUM(CASE WHEN (A.delivered_qty>0 AND A.order_status<8) THEN 1 ELSE 0 END) AS partial_delvered_order";
//
//			String compQuery = " WHERE 1 ";
//
//			/*
//			 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
//			 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
//			 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
//			 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
//			 */
//
//			DemographyBean parentDemography = CommonData.getInstance().demography
//					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
//			compQuery += SUPUtil.demoGraphyQuery(parentDemography);
//
//			String searchBoxVal = requestMap.get("searchBoxVal");
//			if (searchBoxVal != null && !searchBoxVal.equals("")) {
//				compQuery += " AND ( A.shg_group_code like  '%" + searchBoxVal.trim() + "%' OR A.shg_name like  '%"
//						+ searchBoxVal.trim() + "%' ) ";
//			}
//
//			String subDepartment = requestMap.get("subDepartment");
//			if (subDepartment != null && !subDepartment.equals("")) {
//				compQuery += " AND A.sub_department_id = " + subDepartment;
//			}
//
//			String orderstatus = requestMap.get("orderstatus");
//			if (orderstatus != null && !orderstatus.equals("")) {
//				compQuery += " AND A.order_status = " + orderstatus;
//			}
//
//			String intermediatePaymentStatus = requestMap.get("intermediatePaymentStatus");
//			if (intermediatePaymentStatus != null && !intermediatePaymentStatus.equals("")) {
//				compQuery += " AND A.intermediate_payment_status = " + intermediatePaymentStatus;
//			}
//
//			String ruralurban = requestMap.get("ruralurban");
//			if (ruralurban != null && !ruralurban.equals("")) {
//				int isUrban = (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0;
//				compQuery += " AND A.is_urban = " + isUrban;
//			}
//
//			String district = requestMap.get("district");
//			if (district != null && !district.equals("")) {
//				compQuery += " AND A.district_demography_id = " + district;
//			}
//
//			String localbody = requestMap.get("localbody");
//			if (localbody != null && !localbody.equals("")) {
//				compQuery += " AND A.localbody_demography_id = " + localbody;
//			}
//
//			String block = requestMap.get("block");
//			if (block != null && !block.equals("")) {
//				compQuery += " AND A.block_demography_id = " + block;
//			}
//
//			String sessionId = requestMap.get("sessionId");
//			if (sessionId != null && !sessionId.equals("")) {
//				compQuery += " AND A.session_id = " + sessionId;
//			} else {
//				sessionId = schoolMasterService.fetchDefaultSessionId();
//				compQuery += " AND A.session_id = " + sessionId;
//			}
//
//			if (StringUtils.equals(
//					userProfileBean.getUserDepartment().getOffice().getSubDepartment().getSubDepartmentCode(),
//					Constants.DEPARTMENT_CODE_SRLM)) {
//				compQuery += " AND A.sub_department_id = 2 ";
//			} else if (StringUtils.equals(
//					userProfileBean.getUserDepartment().getOffice().getSubDepartment().getSubDepartmentCode(),
//					Constants.DEPARTMENT_CODE_SULM)) {
//				compQuery += " AND A.sub_department_id = 3 ";
//			} else if (StringUtils.equals(
//					userProfileBean.getUserDepartment().getOffice().getSubDepartment().getSubDepartmentCode(),
//					Constants.DEPARTMENT_CODE_WCD)) {
//				compQuery += " AND A.sub_department_id = 4 ";
//			} else if (StringUtils.equals(
//					userProfileBean.getUserDepartment().getOffice().getSubDepartment().getSubDepartmentCode(),
//					Constants.DEPARTMENT_CODE_SED)) {
//				// compQuery += " AND A.sub_department_id = " ;
//			}
//
//			if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
//
//				if (parentDemography.getDemographyTypeBean()
//						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
//					selectColumn = " district_demography_id as demography_id ,  district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id, "
//							+ selectColumn;
//					groupByColumn = " GROUP BY district_demography_id,sub_department_id,shg_group_code ORDER BY A.id";
//				} else if (parentDemography.getDemographyTypeBean()
//						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
//					selectColumn = " district_demography_id as demography_id ,  district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id, "
//							+ selectColumn;
//					groupByColumn = " GROUP BY district_demography_id,localbody_demography_id,sub_department_id,shg_group_code ORDER BY A.id";
//				}
//			} else if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
//
//				if (parentDemography.getDemographyTypeBean()
//						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
//					selectColumn = " district_demography_id as demography_id , district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id, "
//							+ selectColumn;
//					groupByColumn = " GROUP BY district_demography_id,sub_department_id,shg_group_code ORDER BY A.id";
//
//				} else if (parentDemography.getDemographyTypeBean()
//						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT
//						|| parentDemography.getDemographyTypeBean()
//								.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK) {
//					selectColumn = " block_demography_id as demography_id , district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id, "
//							+ selectColumn;
//					groupByColumn = " GROUP BY district_demography_id,block_demography_id,sub_department_id,shg_group_code ORDER BY A.id";
//				}
//			} else if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
//
//				if (parentDemography.getDemographyTypeBean()
//						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
//					selectColumn = " district_demography_id as demography_id ,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id, "
//							+ selectColumn;
//					groupByColumn = " GROUP BY district_demography_id,sub_department_id,shg_group_code ORDER BY A.id";
//				} else if (parentDemography.getDemographyTypeBean()
//						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT
//						|| parentDemography.getDemographyTypeBean()
//								.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK) {
//					selectColumn = " block_demography_id as demography_id ,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id, "
//							+ selectColumn;
//					groupByColumn = " GROUP BY district_demography_id,block_demography_id,sub_department_id,shg_group_code ORDER BY A.id";
//				}
//			} else if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) {
//
//				if (parentDemography.getDemographyTypeBean()
//						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
//					selectColumn = "  district_demography_id as demography_id ,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id, "
//							+ selectColumn;
//					groupByColumn = " GROUP BY district_demography_id,sub_department_id,shg_group_code ORDER BY A.id";
//				} else if (parentDemography.getDemographyTypeBean()
//						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
//					selectColumn = " educationblock_demography_id as demography_id ,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id, "
//							+ selectColumn;
//					groupByColumn = " GROUP BY A.educationblock_demography_id,sub_department_id,shg_group_code ORDER BY A.educationblock_demography_id";
//				} else if (parentDemography.getDemographyTypeBean()
//						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK) {
//					selectColumn = " educationblock_demography_id as demography_id ,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id, "
//							+ selectColumn;
//					groupByColumn = " GROUP BY A.educationblock_demography_id,sub_department_id,shg_group_code ORDER BY A.educationblock_demography_id";
//				}
//			}
//			String sqlStatement = "SELECT " + selectColumn + "  FROM tbl_school_uniform_order AS A  "
//
//					+ compQuery + "  " + groupByColumn;
//			String sqlStatementTotal = "SELECT COUNT(1) AS cnt FROM (" + sqlStatement + " ) AS tmp ";
//			sqlStatement = sqlStatement + " LIMIT " + offset + "," + size;
//
//			System.out.println("sqlStatement>>>>" + sqlStatement);
//			System.out.println("DashBoard SQL- " + sqlStatementTotal);
//			rowCounts = getCounts(userProfileBean, sqlStatementTotal);
//			if (rowCounts > 0) {
//				bean = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames);
//
//				for (Map<String, String> row : bean) {
//					index = index + 1;
//					String indexStr = index + "";
//					row.put("index", indexStr);
//					row.put("subDepartment", CommonData.getInstance().subDepartmentBean
//							.get(Long.parseLong(row.get("sub_department_id"))).getSubDepartmentNameEnglish());
//					LocationBean location = SUPUtil
//							.getLocationParentDemography(Long.parseLong(row.get("demography_id")));
//
//					try {
//						row.put("district", location.getDistrict().getDemoGraphyNameEnglish());
//					} catch (Exception e) {
//						row.put("district", "");
//					}
//
//					try {
//						row.put("localbody", location.getLocalBody().getDemoGraphyNameEnglish());
//					} catch (Exception e) {
//						row.put("localbody", "");
//					}
//					try {
//						row.put("block", location.getBlock().getDemoGraphyNameEnglish());
//					} catch (Exception e) {
//						row.put("block", "");
//					}
//
//					try {
//						row.put("educationblock", location.getEducationBlock().getDemoGraphyNameEnglish());
//					} catch (Exception e) {
//						row.put("educationblock", "");
//					}
//				}
//			}
//			json.setiTotalDisplayRecords(rowCounts);
//			json.setiTotalRecords(rowCounts);
//			json.setAaData(bean);
//
//		} catch (Exception e) {
//			String errorMsg = e.getMessage();
//		}
//		return json;
//	} 
	
//*************************************************************************************************
//********************************removing references for classWiseUniformOrderDetails*****************
/*	@Override
	public ResponseDataTableJson orderReportDetails(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {

		ResponseDataTableJson json = new ResponseDataTableJson();
		try {
			int rowCounts = 0;
			List<Map<String, String>> bean = new ArrayList<>();

			int size = pageable.getPageSize();
			int pagesize = pageable.getPageNumber();
			int offset = (pagesize == 0) ? pagesize : ((size * pagesize) - 1);
			Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

			String compQuery = " WHERE 1 ";

			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			compQuery += SUPUtil.demoGraphyQuery(parentDemography);

			String searchBoxVal = requestMap.get("searchBoxVal");
			if (searchBoxVal != null && !searchBoxVal.equals("")) {
				compQuery += " AND ( A.school_name like  '%" + searchBoxVal.trim() + "%' OR A.sch_code like  '%"
						+ searchBoxVal.trim() + "%' ) ";
			}

			String district = requestMap.get("district");
			if (district != null && !district.equals("")) {
				compQuery += " AND A.district_demography_id = " + district;
			}

			String block = requestMap.get("block");
			if (block != null && !block.equals("")) {
				compQuery += " AND A.educationblock_demography_id = " + block;
			}

			String sessionId = requestMap.get("sessionId");
			if (sessionId != null && !sessionId.equals("")) {
				compQuery += " AND A.session_id = " + sessionId;
			} else {
				sessionId = schoolMasterService.fetchDefaultSessionId();
				compQuery += " AND A.session_id = " + sessionId;
			}

			String columnNames = "DISTRICT,LOCALBODY,EDUCATION_BLOCK,URBAN_RURAL,DISE_CODE,SCHOOL_NAME,ORDER_ID,TotalUniformOrdered,UniformOrderedBoys,UniformOrderedGirls,TotalUniformReceived,"
					+ "class1T,class2T,class3T,class4T,class5T,class6T,class7T,class8T,"
					+ "class1B,class2B,class3B,class4B,class5B,class6B,class7B,class8B,"
					+ "class1G,class2G,class3G,class4G,class5G,class6G,class7G,class8G";

			String sqlStatement = "SELECT B.demography_name_eng AS DISTRICT,E.demography_name_eng AS LOCALBODY,D.demography_name_eng AS EDUCATION_BLOCK,\r\n"
					+ "(CASE WHEN A.is_urban=1 THEN 'URBAN' ELSE 'RURAL' END) AS URBAN_RURAL,\r\n"
					+ "A.sch_code AS DISE_CODE,A.school_name AS SCHOOL_NAME,A.order_id AS ORDER_ID, A.total_count AS TotalUniformOrdered, A.boy_student_count AS UniformOrderedBoys, A.girl_student_count AS UniformOrderedGirls, FLOOR(A.delivered_qty/2) AS TotalUniformReceived \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '1' THEN C.total_count ELSE 0 END ) as class1T \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '2' THEN C.total_count ELSE 0 END ) as class2T \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '3' THEN C.total_count ELSE 0 END ) as class3T \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '4' THEN C.total_count ELSE 0 END ) as class4T \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '5' THEN C.total_count ELSE 0 END ) as class5T \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '6' THEN C.total_count ELSE 0 END ) as class6T \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '7' THEN C.total_count ELSE 0 END ) as class7T \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '8' THEN C.total_count ELSE 0 END ) as class8T \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '1' THEN C.male_count ELSE 0 END ) as class1B \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '2' THEN C.male_count ELSE 0 END ) as class2B \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '3' THEN C.male_count ELSE 0 END ) as class3B \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '4' THEN C.male_count ELSE 0 END ) as class4B \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '5' THEN C.male_count ELSE 0 END ) as class5B \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '6' THEN C.male_count ELSE 0 END ) as class6B \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '7' THEN C.male_count ELSE 0 END ) as class7B \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '8' THEN C.male_count ELSE 0 END ) as class8B \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '1' THEN C.female_count ELSE 0 END ) as class1G \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '2' THEN C.female_count ELSE 0 END ) as class2G \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '3' THEN C.female_count ELSE 0 END ) as class3G \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '4' THEN C.female_count ELSE 0 END ) as class4G \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '5' THEN C.female_count ELSE 0 END ) as class5G \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '6' THEN C.female_count ELSE 0 END ) as class6G \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '7' THEN C.female_count ELSE 0 END ) as class7G \r\n"
					+ ",SUM( CASE WHEN C.class_type_id = '8' THEN C.female_count ELSE 0 END ) as class8G "
					+ "FROM tbl_school_uniform_order  AS A \r\n"
					+ "LEFT JOIN demography AS B ON B.demographyid = A.district_demography_id   \r\n"
					+ "LEFT JOIN demography AS D ON D.demographyid = A.educationblock_demography_id \r\n"
					+ "LEFT JOIN demography AS E ON E.demographyid = A.localbody_demography_id \r\n"
					// + "LEFT JOIN tbl_school_order_class_details AS C ON C.order_id=A.order_id
					// \r\n" + compQuery
					+ " AND A.order_status <=16 GROUP BY A.order_id ORDER BY A.district_demography_id,A.localbody_demography_id,A.educationblock_demography_id,A.sch_code,C.class_type_id \r\n"
					+ " LIMIT " + offset + "," + size;
			String sqlStatementTotal = "select count(id) from ( SELECT A.id "
					+ "FROM tbl_school_uniform_order  AS A \r\n"
					+ "LEFT JOIN demography AS B ON B.demographyid = A.district_demography_id   \r\n"
					+ "LEFT JOIN demography AS D ON D.demographyid = A.educationblock_demography_id \r\n"
					+ "LEFT JOIN demography AS E ON E.demographyid = A.localbody_demography_id \r\n"
					// + "LEFT JOIN tbl_school_order_class_details AS C ON C.order_id=A.order_id
					// \r\n" + compQuery
					+ " AND A.order_status <=16 GROUP BY A.order_id \r\n"
					+ "ORDER BY A.district_demography_id,A.localbody_demography_id,A.educationblock_demography_id,A.sch_code,C.class_type_id ) tbl\r\n";

			System.out.println("sqlStatement>>>>" + sqlStatement);
			System.out.println("DashBoard SQL- " + sqlStatementTotal);
			rowCounts = getCounts(userProfileBean, sqlStatementTotal);
			if (rowCounts > 0) {
				bean = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames);

				for (Map<String, String> row : bean) {
					index = index + 1;
					String indexStr = index + "";
					row.put("index", indexStr);

				}
			}
			json.setiTotalDisplayRecords(rowCounts);
			json.setiTotalRecords(rowCounts);
			json.setAaData(bean);

		} catch (Exception e) {
			String errorMsg = e.getMessage();
			logger.error(errorMsg);
		}
		return json;
	} */
//******************************************************************************************
	/*
	 * @Override public ResponseDataTableJson paymentOrderReportDetails(Pageable
	 * pageable, ProfileBean userProfileBean, Map<String, String> requestMap) {
	 * 
	 * ResponseDataTableJson json = new ResponseDataTableJson(); try { int rowCounts
	 * =0; List<Map<String, String>> bean = new ArrayList<>();
	 * 
	 * int size = pageable.getPageSize(); int pagesize = pageable.getPageNumber();
	 * int offset = (pagesize == 0) ? pagesize : ((size * pagesize) - 1); Long index
	 * = (long) (pageable.getPageNumber() * pageable.getPageSize());
	 * 
	 * String compQuery = " WHERE 1 " ;
	 * 
	 * DemographyBean parentDemography =
	 * CommonData.getInstance().demography.get(userProfileBean.getOffice().
	 * getDemography().getDemoGraphyId()); compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if ( searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery +=
	 * " AND ( A.shg_group_code like  '%"+ searchBoxVal.trim()
	 * +"%' OR A.sch_code like  '%"+ searchBoxVal.trim()
	 * +"%' OR A.order_id like  '%"+ searchBoxVal.trim() +"%' ) "; }
	 * 
	 * String district = requestMap.get("district"); if ( district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = "
	 * +district ; }
	 * 
	 * String block = requestMap.get("block"); if ( block != null &&
	 * !block.equals("")) { compQuery += " AND A.educationblock_demography_id = "
	 * +block ; }
	 * 
	 * String filestatus = requestMap.get("filestatus"); if ( filestatus != null &&
	 * !filestatus.equals("")) { if(Integer.parseInt(filestatus) == 1) { compQuery
	 * += " AND A.file_detail_status = 'S00'" ; }else
	 * if(Integer.parseInt(filestatus) == 0){ compQuery +=
	 * " AND A.file_detail_status <> 'S00' " ; } }
	 * 
	 * String columnNames =
	 * "DISTRICT,BLOCK,LOCAL_BODY,education_block,sub_department,is_urban,order_id,created_date,sch_code,shg_group_code,credit_amount,"
	 * +
	 * "total_order_qty,credit_status_code,credit_remarks,ifsc_code_credit,NAME,file_detail_status,release_payment_type,fail_counter";
	 * 
	 * 
	 * 
	 * String sqlStatement =
	 * "SELECT D.demography_name_eng AS DISTRICT,B.demography_name_eng AS BLOCK,L.demography_name_eng AS LOCAL_BODY,E.demography_name_eng AS education_block,\r\n"
	 * + "(CASE\r\n" + "    WHEN sub_department_id =2  THEN \"SRLM\"\r\n" +
	 * "    WHEN sub_department_id =3 THEN \"SULM\"\r\n" +
	 * "    WHEN sub_department_id =4 THEN \"WCD\"\r\n" + "    ELSE \"NA\"\r\n" +
	 * "END) AS sub_department,is_urban,\r\n" +
	 * "order_id,created_date,sch_code,shg_group_code,credit_amount,total_order_qty,credit_status_code,credit_remarks,ifsc_code_credit,NAME,file_detail_status,release_payment_type,fail_counter\r\n"
	 * + "FROM sbi_file_details AS A \r\n" +
	 * "LEFT JOIN demography AS D ON A.district_demography_id=D.demographyid \r\n" +
	 * "LEFT JOIN demography AS B ON A.block_demography_id=B.demographyid \r\n" +
	 * "LEFT JOIN demography AS L ON A.localbody_demography_id=L.demographyid \r\n"
	 * +
	 * "LEFT JOIN demography AS E ON A.educationblock_demography_id=E.demographyid "
	 * + compQuery+ " LIMIT "+offset+ ","+size;
	 * 
	 * String sqlStatementTotal = "select count(id) FROM sbi_file_details AS A \r\n"
	 * + "LEFT JOIN demography AS D ON A.district_demography_id=D.demographyid \r\n"
	 * + "LEFT JOIN demography AS B ON A.block_demography_id=B.demographyid \r\n" +
	 * "LEFT JOIN demography AS L ON A.localbody_demography_id=L.demographyid \r\n"
	 * +
	 * "LEFT JOIN demography AS E ON A.educationblock_demography_id=E.demographyid "
	 * + compQuery+ " \r\n";
	 * 
	 * System.out.println("sqlStatement>>>>"+sqlStatement);
	 * System.out.println("DashBoard SQL- " + sqlStatementTotal); rowCounts=
	 * getCounts(userProfileBean,sqlStatementTotal); if(rowCounts>0) { bean =
	 * commonDAO.getTableDataBySqlAndColumnNames(sqlStatement,columnNames);
	 * 
	 * for (Map<String, String> row : bean) { index = index+1; String indexStr =
	 * index+""; row.put("index", indexStr);
	 * 
	 * } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * }catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error(errorMsg); } return json; }
	 */

}