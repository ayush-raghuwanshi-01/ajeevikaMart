package com.mapit.sup.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.mapit.sup.dao.SchoolMasterDAO;
import com.mapit.sup.entity.SchoolMaster;
import com.mapit.sup.service.SchoolMasterService;
import com.mapit.sup.ws.SchoolCountForMshikshaBean;
import com.mapit.sup.ws.SchoolOrderMShikshaBean;

@Service
public class SchoolMasterDAOImpl implements SchoolMasterDAO {

	public static final Logger logger = LoggerFactory.getLogger(SchoolMasterDAOImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	@Lazy
	SchoolMasterService schoolMasterService;//FIXME - remove me

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	private static String TBL_COLUNM_TBL_SCHOOL_MASTER = "A.id,A.data_district_name,A.data_block_name,A.jsk_code,A.jsk_name,A.school_name,A.sch_code,data_localbody,A.data_zone_panchayat,A.data_village_ward,A.rural_urban,A.category,A.demography_id,A.state_demography_id,A.district_demography_id,A.block_demography_id,A.localbody_demography_id,A.educationblock_demography_id,A.is_urban,SD.order_placed_status as order_status_2020,A.authorized_person,A.authorized_designation,A.authorized_mobile,SD.school_data_finalized,A.latitude,A.longitude,SD.total_count,SD.male_count,SD.female_count,SD.session_id";

	private static final RowMapper<SchoolMaster> SchoolMasterROWMAPPER = new RowMapper<SchoolMaster>() {
		@Override
		public SchoolMaster mapRow(ResultSet rowSet, int rowNum) throws SQLException {
			SchoolMaster entity = new SchoolMaster();
			entity.setSchoolId(rowSet.getLong("id"));
			entity.setDataDistrictName(rowSet.getString("data_district_name"));
			entity.setDataBlockName(rowSet.getString("data_block_name"));
			entity.setJskCode(rowSet.getLong("jsk_code"));
			entity.setJskName(rowSet.getString("jsk_name"));
			entity.setSchoolName(rowSet.getString("school_name"));
			entity.setSchCode(rowSet.getLong("sch_code"));
			entity.setDataLocalbody(rowSet.getString("data_localbody"));
			entity.setDataZonePanchayat(rowSet.getString("data_zone_panchayat"));
			entity.setDataVillageWard(rowSet.getString("data_village_ward"));
			entity.setRuralUrban(rowSet.getString("rural_urban"));
			entity.setCategory(rowSet.getString("category"));
			entity.setDemographyId(rowSet.getLong("demography_id"));
			entity.setStateDemographyId(rowSet.getLong("state_demography_id"));
			entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
			entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
			entity.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
			entity.setIsUrban(rowSet.getLong("is_urban"));
			entity.setOrderStatus2020(rowSet.getString("order_status_2020"));
			entity.setAuthorizedPerson(rowSet.getString("authorized_person"));
			entity.setAuthorizedDesignation(rowSet.getString("authorized_designation"));
			entity.setAuthorizedMobile(rowSet.getString("authorized_mobile"));
			entity.setSchoolDataFinalized(rowSet.getBoolean("school_data_finalized"));
			entity.setLatitude(rowSet.getDouble("latitude"));
			entity.setLongitude(rowSet.getDouble("longitude"));
			entity.setTotalCount(rowSet.getLong("total_count"));
			entity.setFemaleCount(rowSet.getLong("female_count"));
			entity.setMaleCount(rowSet.getLong("male_count"));
			entity.setSessionId(rowSet.getLong("session_id"));
			return entity;
		}
	};

	/*
	 * @Override public int getfetchSchoolBucketByLocationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) {
	 * 
	 * int size = pageable.getPageSize(); int page = pageable.getPageNumber(); int
	 * offset = (page == 0) ? page : ((size * page) - 1); Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize()); int rowCounts = 0;
	 * String compQuery =
	 * " WHERE SD.school_data_finalized = 1 and SD.total_count>0  and SD.order_placed_status='N' and educationblock_demography_id in (SELECT educationblock_demography_id FROM school_uniform_color WHERE color_type IN(2,3) GROUP BY educationblock_demography_id HAVING COUNT(1)>=2) "
	 * ;
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.is_urban = 0 "; } else if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND  A.is_urban = 1 "; } else if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * "  AND A.is_urban = 0 "; }
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery +=
	 * " AND( A.school_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.data_zone_panchayat like  '%" + searchBoxVal.trim() +
	 * "%' OR A.data_village_ward like  '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban= " + isUrban; }
	 * 
	 * String orderStatus2020 = requestMap.get("orderStatus2020"); if
	 * (orderStatus2020 != null && !orderStatus2020.equals("")) { compQuery +=
	 * " AND SD.order_placed_status= '" + orderStatus2020 + "'"; }
	 * 
	 * String schoolDataFinalized = requestMap.get("schoolDataFinalized"); if
	 * (schoolDataFinalized != null && !schoolDataFinalized.equals("")) { int
	 * isSchoolDataFinalized = (schoolDataFinalized.equalsIgnoreCase("Y")) ? 1 : 0;
	 * compQuery += " AND A.school_data_finalized= " + isSchoolDataFinalized; }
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
	 * // requestMap.put("educationBlock", educationBlock); String educationBlock =
	 * requestMap.get("educationBlock"); if (educationBlock != null &&
	 * !educationBlock.equals("")) { compQuery +=
	 * " AND A.educationblock_demography_id = " + educationBlock; }
	 * 
	 * String shgGroupCode = requestMap.get("shgGroupCode"); if (shgGroupCode !=
	 * null && !shgGroupCode.equals("")) {
	 * 
	 * }
	 * 
	 * String latitude = requestMap.get("latitude"); if (latitude != null &&
	 * !latitude.equals("")) {
	 * 
	 * }
	 * 
	 * String longitude = requestMap.get("longitude"); if (longitude != null &&
	 * !longitude.equals("")) {
	 * 
	 * }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if
	 * (StringUtils.isNotBlank(sessionId)) { compQuery += " AND SD.session_id = " +
	 * sessionId; } else {
	 * 
	 * String defaultSessionId = schoolMasterService.fetchDefaultSessionId();
	 * 
	 * if (StringUtils.isNotBlank(defaultSessionId)) { compQuery +=
	 * " AND SD.session_id = " + defaultSessionId + " "; } }
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " + Constants.tbl_school_master +
	 * "  AS A " + " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.demography_id " + " LEFT JOIN " +
	 * Constants.tbl_school_session_detail_config +
	 * " AS SD ON SD.sch_code = A.sch_code " + " " + compQuery +
	 * "  ORDER BY D.demographytypeid,D.demography_name_eng ";
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * try { // entityList = jdbcTemplate.query(sql); rowCounts =
	 * jdbcTemplate.queryForObject(sql, Integer.class); } catch
	 * (CannotAcquireLockException e) { logger.error("Unable to acquire the lock :["
	 * + sql + "]", e); } catch (DataAccessException e) {
	 * logger.error("Unable to access the table :[ " + sql + "] due to [" +
	 * e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * return rowCounts; }
	 */

	/*
	 * @Override public List<SchoolMasterBean>
	 * getfetchSchoolBucketByLocation(Pageable pageable, ProfileBean
	 * userProfileBean, List<DemographyBean> DemographyBeanList, Map<String, String>
	 * requestMap) {
	 * 
	 * int size = pageable.getPageSize(); int page = pageable.getPageNumber(); int
	 * offset = (page == 0) ? page : ((size * page) - 1); Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize()); String compQuery =
	 * " WHERE SD.school_data_finalized = 1 and SD.total_count>0 and educationblock_demography_id in (SELECT educationblock_demography_id FROM school_uniform_color WHERE color_type IN(2,3) GROUP BY educationblock_demography_id HAVING COUNT(1)>=2) "
	 * ;
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.is_urban = 0 "; } else if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND  A.is_urban = 1 "; } else if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * "  AND A.is_urban = 0 "; }
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery +=
	 * " AND( A.school_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.data_zone_panchayat like  '%" + searchBoxVal.trim() +
	 * "%' OR A.data_village_ward like  '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban= " + isUrban; }
	 * 
	 * String orderStatus2020 = requestMap.get("orderStatus2020"); if
	 * (orderStatus2020 != null && !orderStatus2020.equals("")) { compQuery +=
	 * " AND SD.order_placed_status = '" + orderStatus2020 + "'"; }
	 * 
	 * String schoolDataFinalized = requestMap.get("schoolDataFinalized"); if
	 * (schoolDataFinalized != null && !schoolDataFinalized.equals("")) { int
	 * isSchoolDataFinalized = (schoolDataFinalized.equalsIgnoreCase("Y")) ? 1 : 0;
	 * compQuery += " AND A.school_data_finalized= " + isSchoolDataFinalized; }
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
	 * // requestMap.put("educationBlock", educationBlock); String educationBlock =
	 * requestMap.get("educationBlock"); if (educationBlock != null &&
	 * !educationBlock.equals("")) { compQuery +=
	 * " AND A.educationblock_demography_id = " + educationBlock; }
	 * 
	 * String shgGroupCode = requestMap.get("shgGroupCode"); if (shgGroupCode !=
	 * null && !shgGroupCode.equals("")) {
	 * 
	 * }
	 * 
	 * String latitude = requestMap.get("latitude"); if (latitude != null &&
	 * !latitude.equals("")) {
	 * 
	 * }
	 * 
	 * String longitude = requestMap.get("longitude"); if (longitude != null &&
	 * !longitude.equals("")) {
	 * 
	 * }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if
	 * (StringUtils.isNotBlank(sessionId)) { compQuery += " AND SD.session_id = " +
	 * sessionId; } else {
	 * 
	 * // String defaultSessionId = schoolMasterService.fetchDefaultSessionId();
	 * 
	 * // if(StringUtils.isNotBlank(defaultSessionId)) { compQuery +=
	 * " AND SD.session_id = '0' "; // +defaultSessionId ; // } }
	 * 
	 * String sql = "SELECT " + TBL_COLUNM_TBL_SCHOOL_MASTER + " FROM " +
	 * Constants.tbl_school_master + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + " LEFT JOIN " +
	 * Constants.tbl_school_session_detail_config +
	 * " AS SD ON SD.sch_code = A.sch_code " + compQuery +
	 * "  ORDER BY D.demography_name_eng, B.demography_name_eng LIMIT ?,? ";
	 * 
	 * logger.debug("getfetchSchoolBucketByLocation SQL- " + sql);
	 * 
	 * List<SchoolMasterBean> list = new ArrayList<SchoolMasterBean>();
	 * List<SchoolMaster> entityList = new ArrayList<SchoolMaster>(); try {
	 * entityList = jdbcTemplate.query(sql, new Object[] { offset, size },
	 * SchoolMasterROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * for (SchoolMaster row : entityList) { SchoolMasterBean bean =
	 * convertService.convertSchoolMasterEntityToBean(row);
	 * 
	 * double distance = 0D;
	 * 
	 * if (latitude != null && longitude != null && bean.getLatitude() != null &&
	 * bean.getLatitude() != null) { distance =
	 * SUPUtil.distance(Double.parseDouble(latitude), Double.parseDouble(longitude),
	 * bean.getLatitude(), bean.getLatitude(), "K"); }
	 * bean.setDistanceFromCenter(distance);
	 * 
	 * 
	 * List<SchoolClassDetailsBean> schoolClassDetailsList =
	 * schoolMasterService.getschoolClassDetailsBySchoolCode(bean.getSchCode());
	 * bean.setSchoolClassDetails(schoolClassDetailsList); Long TotalCount =0L; Long
	 * MaleCount=0L; Long FemaleCount=0L; for (SchoolClassDetailsBean rowClass :
	 * schoolClassDetailsList) { TotalCount = TotalCount +
	 * rowClass.getTotalCount().intValue(); MaleCount=MaleCount +
	 * rowClass.getMaleCount().intValue(); FemaleCount=FemaleCount +
	 * rowClass.getFemaleCount().intValue(); }
	 * 
	 * index = index + 1; bean.setIndex(index); // bean.setTotalCount(TotalCount);
	 * // bean.setMaleCount(MaleCount); // bean.setFemaleCount(FemaleCount);
	 * 
	 * // Set School Order place permission Permission String
	 * isPermissionToPlaceOrder = "N"; if (userProfileBean != null &&
	 * ((bean.getIsUrban() == 1 &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) || (bean.getIsUrban() == 0
	 * && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) ||
	 * (bean.getIsUrban() == 0 && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD))) &&
	 * bean.getOrderStatus2020().equalsIgnoreCase("N") &&
	 * bean.getSchoolDataFinalized() == true &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) { isPermissionToPlaceOrder = "Y"; }
	 * bean.setIsPermissionToPlaceOrder(isPermissionToPlaceOrder);
	 * 
	 * String isPermissionToFinalizeSchool = "N";
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED) &&
	 * !bean.getSchoolDataFinalized() && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToFinalizeSchool = "Y"; }
	 * 
	 * bean.setIsPermissionToFinalizeSchool(isPermissionToFinalizeSchool);
	 * list.add(bean); } return list; }
	 */
	/*
	 * @Override public List<SchoolMasterBean> getSchoolMasterList(Pageable
	 * pageable, ProfileBean userProfileBean, List<DemographyBean>
	 * DemographyBeanList, Map<String, String> requestMap) {
	 * 
	 * int size = pageable.getPageSize(); int page = pageable.getPageNumber(); int
	 * offset = (page == 0) ? page : ((size * page) - 1); Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize()); String compQuery =
	 * " WHERE 1 ";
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
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * " AND A.is_urban = 0 "; } else if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * " AND  A.is_urban = 1 "; } else if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * "  AND A.is_urban = 0 "; }
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery +=
	 * " AND( A.school_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.data_zone_panchayat like  '%" + searchBoxVal.trim() +
	 * "%' OR A.data_village_ward like  '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban"); if (ruralurban != null &&
	 * !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban= " + isUrban; }
	 * 
	 * String orderStatus2020 = requestMap.get("orderStatus2020"); if
	 * (orderStatus2020 != null && !orderStatus2020.equals("")) { compQuery +=
	 * " AND SD.order_placed_status = '" + orderStatus2020 + "'"; }
	 * 
	 * String schoolDataFinalized = requestMap.get("schoolDataFinalized"); if
	 * (schoolDataFinalized != null && !schoolDataFinalized.equals("")) { int
	 * isSchoolDataFinalized = (schoolDataFinalized.equalsIgnoreCase("Y")) ? 1 : 0;
	 * compQuery += " AND SD.school_data_finalized= " + isSchoolDataFinalized; }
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
	 * // requestMap.put("educationBlock", educationBlock); String educationBlock =
	 * requestMap.get("educationBlock"); if (educationBlock != null &&
	 * !educationBlock.equals("")) { compQuery +=
	 * " AND A.educationblock_demography_id = " + educationBlock; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if
	 * (StringUtils.isNotBlank(sessionId)) { compQuery += " AND SD.session_id = " +
	 * sessionId; } else {
	 * 
	 * String defaultSessionId = schoolMasterService.fetchDefaultSessionId();
	 * 
	 * if (StringUtils.isNotBlank(defaultSessionId)) { compQuery +=
	 * " AND SD.session_id = " + defaultSessionId + " "; } }
	 * 
	 * String sql = "SELECT " + TBL_COLUNM_TBL_SCHOOL_MASTER + " FROM " +
	 * Constants.tbl_school_master + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demography_id" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + " LEFT JOIN " +
	 * Constants.tbl_school_session_detail_config +
	 * " AS SD ON SD.sch_code = A.sch_code " + compQuery +
	 * "  ORDER BY D.demography_name_eng, B.demography_name_eng LIMIT ?,? ";
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Department User SQL- " + sql);
	 * 
	 * List<SchoolMasterBean> list = new ArrayList<SchoolMasterBean>();
	 * List<SchoolMaster> entityList = new ArrayList<SchoolMaster>(); try {
	 * entityList = jdbcTemplate.query(sql, new Object[] { offset, size },
	 * SchoolMasterROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * for (SchoolMaster row : entityList) { SchoolMasterBean bean =
	 * convertService.convertSchoolMasterEntityToBean(row);
	 * 
	 * 
	 * List<SchoolClassDetailsBean> schoolClassDetailsList =
	 * schoolMasterService.getschoolClassDetailsBySchoolCode(bean.getSchCode());
	 * bean.setSchoolClassDetails(schoolClassDetailsList); Long TotalCount =0L; Long
	 * MaleCount=0L; Long FemaleCount=0L; for (SchoolClassDetailsBean rowClass :
	 * schoolClassDetailsList) { TotalCount = TotalCount +
	 * rowClass.getTotalCount().intValue(); MaleCount=MaleCount +
	 * rowClass.getMaleCount().intValue(); FemaleCount=FemaleCount +
	 * rowClass.getFemaleCount().intValue(); }
	 * 
	 * index = index + 1;
	 * 
	 * // bean.setTotalCount(TotalCount); // bean.setMaleCount(MaleCount); //
	 * bean.setFemaleCount(FemaleCount);
	 * 
	 * // Set School Order place permission Permission String
	 * isPermissionToPlaceOrder = "N"; if (userProfileBean != null &&
	 * ((bean.getIsUrban() == 1 &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) || (bean.getIsUrban() == 0
	 * && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) ||
	 * (bean.getIsUrban() == 0 && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD))) &&
	 * bean.getOrderStatus2020().equalsIgnoreCase("N") &&
	 * bean.getSchoolDataFinalized() == true &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) { isPermissionToPlaceOrder = "Y"; }
	 * bean.setIsPermissionToPlaceOrder(isPermissionToPlaceOrder);
	 * 
	 * String isPermissionToFinalizeSchool = "N";
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED) &&
	 * !bean.getSchoolDataFinalized() && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToFinalizeSchool = "Y"; }
	 * 
	 * bean.setIsPermissionToFinalizeSchool(isPermissionToFinalizeSchool);
	 * list.add(bean); bean.setIndex(index); } return list; }
	 */

	/*
	 * @Override public int getSchoolMasterListCounts(Pageable pageable, ProfileBean
	 * userProfileBean, List<DemographyBean> demographyBeanList, Map<String, String>
	 * requestMap) {
	 * 
	 * int rowCounts = 0; String compQuery = " WHERE 1 ";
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
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) { compQuery +=
	 * "  AND A.is_urban = 0 "; } else if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) { compQuery +=
	 * "  AND A.is_urban = 1 "; } else if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) { compQuery +=
	 * "  AND A.is_urban = 0 "; }
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.equals("")) { compQuery +=
	 * " AND( A.school_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.sch_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.data_zone_panchayat like  '%" + searchBoxVal.trim() +
	 * "%' OR A.data_village_ward like  '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String ruralurban = requestMap.get("ruralurban".trim()); if (ruralurban !=
	 * null && !ruralurban.equals("")) { int isUrban =
	 * (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0; compQuery +=
	 * " AND A.is_urban= " + isUrban; }
	 * 
	 * String orderStatus2020 = requestMap.get("orderStatus2020"); if
	 * (orderStatus2020 != null && !orderStatus2020.equals("")) { compQuery +=
	 * " AND SD.order_placed_status= '" + orderStatus2020 + "'"; }
	 * 
	 * String schoolDataFinalized = requestMap.get("schoolDataFinalized"); if
	 * (schoolDataFinalized != null && !schoolDataFinalized.equals("")) { int
	 * isSchoolDataFinalized = (schoolDataFinalized.equalsIgnoreCase("Y")) ? 1 : 0;
	 * compQuery += " AND SD.school_data_finalized= " + isSchoolDataFinalized; }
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
	 * String educationBlock = requestMap.get("educationBlock"); if (educationBlock
	 * != null && !educationBlock.equals("")) { compQuery +=
	 * " AND A.educationblock_demography_id = " + educationBlock; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if
	 * (StringUtils.isNotBlank(sessionId)) { compQuery += " AND SD.session_id = " +
	 * sessionId; } else {
	 * 
	 * String defaultSessionId = schoolMasterService.fetchDefaultSessionId();
	 * 
	 * if (StringUtils.isNotBlank(defaultSessionId)) { compQuery +=
	 * " AND SD.session_id =  " + defaultSessionId + " "; } }
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " + Constants.tbl_school_master +
	 * "  AS A " + " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.demography_id " + " LEFT JOIN " +
	 * Constants.tbl_school_session_detail_config +
	 * " AS SD ON SD.sch_code = A.sch_code " + " " + compQuery +
	 * "  ORDER BY D.demographytypeid,D.demography_name_eng ";
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * try { // entityList = jdbcTemplate.query(sql); rowCounts =
	 * jdbcTemplate.queryForObject(sql, Integer.class); } catch
	 * (CannotAcquireLockException e) { logger.error("Unable to acquire the lock :["
	 * + sql + "]", e); } catch (DataAccessException e) {
	 * logger.error("Unable to access the table :[ " + sql + "] due to [" +
	 * e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * return rowCounts; }
	 */

	/*
	 * @Override public SchoolMasterBean
	 * getSchoolInformationBySchoolCode(ProfileBean userProfileBean, Map<String,
	 * String> requestMap) {
	 * 
	 * String sql = "SELECT " + TBL_COLUNM_TBL_SCHOOL_MASTER + " FROM " +
	 * Constants.tbl_school_master + "  AS A " + " LEFT JOIN " +
	 * Constants.tbl_school_session_detail_config +
	 * " AS SD ON SD.sch_code = A.sch_code " +
	 * " WHERE A.sch_code=? AND SD.session_id=? LIMIT 0, 1";
	 * logger.debug("Fetch Department User SQL- " + sql); DemographyBean
	 * parentDemography = new DemographyBean(); if (null != userProfileBean) {
	 * parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId()); }
	 * 
	 * List<SchoolMasterBean> list = new ArrayList<SchoolMasterBean>();
	 * List<SchoolMaster> entityList = new ArrayList<SchoolMaster>(); try { String
	 * schoolCode = requestMap.get("schCode"); String sessionId =
	 * requestMap.get("sessionId"); Long ssnId = Constants.LONG_ZERO; if
	 * (StringUtils.isNotBlank(sessionId)) { ssnId = Long.valueOf(sessionId); } else
	 * { sessionId = schoolMasterService.fetchDefaultSessionId(); ssnId =
	 * Long.valueOf(sessionId); }
	 * 
	 * entityList = jdbcTemplate.query(sql, new Object[] { Long.valueOf(schoolCode),
	 * ssnId }, SchoolMasterROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } long index = 0; for (SchoolMaster
	 * row : entityList) {
	 * 
	 * row.setSessionId(Long.valueOf(requestMap.get("sessionId"))); SchoolMasterBean
	 * bean = convertService.convertSchoolMasterEntityToBean(row);
	 * List<SchoolClassDetailsBean> schoolClassDetailsList = schoolMasterService
	 * .getschoolClassDetailsBySchoolCode(bean.getSchCode(),
	 * Long.valueOf(requestMap.get("sessionId")));
	 * bean.setSchoolClassDetails(schoolClassDetailsList);
	 * bean.setSchoolClassSize(schoolMasterService.fetchViewUniformSizeDetails(bean.
	 * getSchCode())); Long TotalCount = 0L; Long MaleCount = 0L; Long FemaleCount =
	 * 0L;
	 * 
	 * for (SchoolClassDetailsBean rowClass : schoolClassDetailsList) { TotalCount =
	 * TotalCount + rowClass.getTotalCount().intValue(); MaleCount = MaleCount +
	 * rowClass.getMaleCount().intValue(); FemaleCount = FemaleCount +
	 * rowClass.getFemaleCount().intValue(); }
	 * 
	 * bean.setTotalCount(TotalCount); bean.setMaleCount(MaleCount);
	 * bean.setFemaleCount(FemaleCount);
	 * 
	 * if (null != parentDemography) { String isPermissionToPlaceOrder = "N"; if
	 * (userProfileBean != null && ((bean.getIsUrban() == 1 &&
	 * userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) ||
	 * (bean.getIsUrban() == 0 && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) ||
	 * (bean.getIsUrban() == 0 && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD))) &&
	 * bean.getOrderStatus2020().equalsIgnoreCase("N") &&
	 * bean.getSchoolDataFinalized() == true &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) { isPermissionToPlaceOrder = "Y"; }
	 * bean.setIsPermissionToPlaceOrder(isPermissionToPlaceOrder);
	 * 
	 * String isPermissionToFinalizeSchool = "N";
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED) &&
	 * !bean.getSchoolDataFinalized() && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToFinalizeSchool = "Y"; }
	 * 
	 * bean.setIsPermissionToFinalizeSchool(isPermissionToFinalizeSchool); } index =
	 * index + 1; bean.setIndex(index); list.add(bean); } return list.get(0); }
	 */
	/*
	 * @Override public SchoolMasterBean
	 * getSchoolInformationBySchoolCodeForOrder(ProfileBean userProfileBean, Long
	 * schoolCode, Long sessionId) {
	 * 
	 * String sql = "SELECT " + TBL_COLUNM_TBL_SCHOOL_MASTER + " FROM " +
	 * Constants.tbl_school_master + "  AS A " + " LEFT JOIN " +
	 * Constants.tbl_school_session_detail_config +
	 * " AS SD ON SD.sch_code = A.sch_code " +
	 * " WHERE  A.sch_code=? AND SD.session_id=? AND SD.order_placed_status='N' AND SD.total_count>0  LIMIT 0, 1"
	 * ; logger.debug("Fetch SchoolInformationBySchoolCodeForOrder SQL- " + sql);
	 * DemographyBean parentDemography = new DemographyBean(); if (null !=
	 * userProfileBean) { parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId()); }
	 * 
	 * List<SchoolMasterBean> list = new ArrayList<SchoolMasterBean>();
	 * List<SchoolMaster> entityList = new ArrayList<SchoolMaster>(); try {
	 * entityList = jdbcTemplate.query(sql, new Object[] { schoolCode, sessionId },
	 * SchoolMasterROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } long index = 0; for (SchoolMaster
	 * row : entityList) {
	 * 
	 * SchoolMasterBean bean = convertService.convertSchoolMasterEntityToBean(row);
	 * List<SchoolClassDetailsBean> schoolClassDetailsList = schoolMasterService
	 * .getschoolClassDetailsBySchoolCodeForOrder(bean.getSchCode(),
	 * bean.getSessionId()); bean.setSchoolClassDetails(schoolClassDetailsList);
	 * bean.setSchoolClassSize(schoolMasterService.fetchViewUniformSizeDetails(bean.
	 * getSchCode())); Long TotalCount = 0L; Long MaleCount = 0L; Long FemaleCount =
	 * 0L;
	 * 
	 * for (SchoolClassDetailsBean rowClass : schoolClassDetailsList) { TotalCount =
	 * TotalCount + rowClass.getTotalCount().intValue(); MaleCount = MaleCount +
	 * rowClass.getMaleCount().intValue(); FemaleCount = FemaleCount +
	 * rowClass.getFemaleCount().intValue(); }
	 * 
	 * bean.setTotalCount(TotalCount); bean.setMaleCount(MaleCount);
	 * bean.setFemaleCount(FemaleCount);
	 * 
	 * if (null != parentDemography) { String isPermissionToPlaceOrder = "N"; if
	 * (userProfileBean != null && ((bean.getIsUrban() == 1 &&
	 * userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) ||
	 * (bean.getIsUrban() == 0 && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) ||
	 * (bean.getIsUrban() == 0 && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD))) &&
	 * bean.getOrderStatus2020().equalsIgnoreCase("N") &&
	 * bean.getSchoolDataFinalized() == true &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) { isPermissionToPlaceOrder = "Y"; }
	 * bean.setIsPermissionToPlaceOrder(isPermissionToPlaceOrder);
	 * 
	 * String isPermissionToFinalizeSchool = "N";
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED) &&
	 * !bean.getSchoolDataFinalized() && ((parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))) {
	 * isPermissionToFinalizeSchool = "Y"; }
	 * 
	 * bean.setIsPermissionToFinalizeSchool(isPermissionToFinalizeSchool); } index =
	 * index + 1; bean.setIndex(index); list.add(bean); } return list.get(0); }
	 */
	/*
	 * @Override public List<SchoolOrderMShikshaBean> getSchoolOrderMShiksha(Long
	 * schoolCode, Long sessionId) {
	 * 
	 * String sql =
	 * "SELECT a.session_id as CurrentYear, a.school_name, a.order_id, a.order_date, a.shg_name,a.mobile_no, a.total_order_qty as Total_Order_Qty,\r\n"
	 * +
	 * "a.boy_student_count as TotalBoys,a.girl_student_count as TotalGirls, a.total_count Total,\r\n"
	 * + "(\r\n" + "SELECT GROUP_CONCAT(class_type_id SEPARATOR ',')\r\n" +
	 * "   FROM tbl_school_order_class_details\r\n" +
	 * "   WHERE school_code = ? AND session_id = ?\r\n" +
	 * ") as classes FROM tbl_school_uniform_order AS a\r\n" +
	 * "INNER JOIN tbl_school_order_class_details AS b\r\n" +
	 * "ON a.sch_code = b.school_code\r\n" +
	 * "WHERE a.sch_code = ? AND  a.session_id = ? AND b.class_type_id IN (1,2,3,4,5,6, 7, 8)\r\n"
	 * + "group by a.sch_code;"; logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * System.out.println("Fetch Department User SQL- " + sql);
	 * List<SchoolOrderMShikshaBean> entityList = new
	 * ArrayList<SchoolOrderMShikshaBean>(); try { entityList =
	 * jdbcTemplate.query(sql, new Object[] { schoolCode, sessionId, schoolCode,
	 * sessionId }, SchoolOrderMSikshaROWMAPPER); } catch
	 * (CannotAcquireLockException e) { logger.error("Unable to acquire the lock :["
	 * + sql + "]", e); } catch (DataAccessException e) {
	 * logger.error("Unable to access the table :[ " + sql + "] due to [" +
	 * e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * return entityList; }
	 */

	private static final RowMapper<SchoolOrderMShikshaBean> SchoolOrderMSikshaROWMAPPER = new RowMapper<SchoolOrderMShikshaBean>() {
		@Override
		public SchoolOrderMShikshaBean mapRow(ResultSet rowSet, int rowNum) throws SQLException {
			SchoolOrderMShikshaBean dto = new SchoolOrderMShikshaBean();
			dto.setCurrentYear(rowSet.getString("currentYear"));
			dto.setSchoolName(rowSet.getString("school_name"));
			dto.setOrderId(rowSet.getString("order_id"));
			dto.setOrderDate(rowSet.getString("order_date"));
			dto.setShgName(rowSet.getString("shg_name"));
			dto.setMobile(rowSet.getString("mobile_no"));
			dto.setTotalOrderQty(rowSet.getInt("Total_Order_Qty"));
			dto.setTotalBoys(rowSet.getInt("TotalBoys"));
			dto.setTotalGirls(rowSet.getInt("TotalGirls"));
			dto.setTotal(rowSet.getInt("Total"));
			dto.setClasses(rowSet.getString("classes"));

			return dto;
		}
	};

	/*
	 * @Override public List<SchoolCountForMshikshaBean> getSchoolCountMShiksha(Long
	 * schoolCode, Long sessionId) {
	 * 
	 * 
	 * String sql ="SELECT a.session_id as CurrentYear, \r\n" +
	 * "c.school_code, a.school_name, a.order_id, a.order_date, a.shg_name, a.total_order_qty as Total_Order_Qty,\r\n"
	 * + "a.total_count Total,c.class_type_id,\r\n" + "c.total_count,\r\n" +
	 * "c.male_count,\r\n" + "c.female_count,\r\n" + "\r\n" +
	 * "(SELECT GROUP_CONCAT(class_type_id SEPARATOR ',')\r\n" +
	 * "   FROM tbl_school_order_class_details\r\n" +
	 * "   WHERE school_code = ? AND session_id = ?\r\n" +
	 * ") as classes FROM tbl_school_uniform_order AS a\r\n" +
	 * "INNER JOIN tbl_school_order_class_details AS b\r\n" +
	 * "ON a.sch_code = b.school_code\r\n" +
	 * "left join tbl_school_class_details as c on a.sch_code=c.school_code \r\n" +
	 * "WHERE a.sch_code = ? AND  a.session_id = ? AND b.class_type_id IN (1,2,3,4,5,6, 7, 8)\r\n"
	 * + "group by c.class_type_id\r\n" + "order by c.class_type_id;";
	 * 
	 * String sql =
	 * "SELECT c.session_id AS CurrentYear, a.sch_code, a.school_name, a.order_id, a.order_date, a.shg_name, a.total_order_qty AS Total_Order_Qty,a.total_count as total, c.class_type_id,c.total_count,c.male_count, c.female_count,\r\n"
	 * +
	 * "       (SELECT GROUP_CONCAT(class_type_id SEPARATOR ',') FROM tbl_school_order_class_details\r\n"
	 * +
	 * "        WHERE school_code = a.sch_code AND session_id = c.session_id) AS classes FROM tbl_school_uniform_order AS a\r\n"
	 * +
	 * "INNER JOIN tbl_school_order_class_details AS b ON a.sch_code = b.school_code\r\n"
	 * +
	 * "LEFT JOIN tbl_school_class_details AS c ON a.sch_code = c.school_code \r\n"
	 * +
	 * "WHERE a.sch_code = ?  AND c.session_id = ?  AND c.class_type_id IN (1, 2, 3, 4, 5, 6, 7, 8)\r\n"
	 * + "  AND a.session_id = c.session_id \r\n" + "  GROUP BY c.class_type_id\r\n"
	 * + "ORDER BY c.class_type_id"; logger.debug("Fetch Department User SQL- " +
	 * sql);
	 * 
	 * System.out.println("Fetch Department User SQL- " + sql);
	 * List<SchoolCountForMshikshaBean> entityList = new
	 * ArrayList<SchoolCountForMshikshaBean>(); try { entityList =
	 * jdbcTemplate.query(sql, new Object[] { schoolCode, sessionId },
	 * SchoolCountrMSikshaROWMAPPER); } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * return entityList; }
	 */
	private static final RowMapper<SchoolCountForMshikshaBean> SchoolCountrMSikshaROWMAPPER = new RowMapper<SchoolCountForMshikshaBean>() {
		@Override
		public SchoolCountForMshikshaBean mapRow(ResultSet rowSet, int rowNum) throws SQLException {
			SchoolCountForMshikshaBean dto = new SchoolCountForMshikshaBean();

			dto.setCurrentYear(rowSet.getString("currentYear"));
			dto.setSchoolName(rowSet.getString("school_name"));
			dto.setOrderId(rowSet.getString("order_id"));
			dto.setOrderDate(rowSet.getString("order_date"));
			dto.setShgName(rowSet.getString("shg_name"));
			dto.setTotalOrderQty(rowSet.getInt("Total_Order_Qty"));
			// dto.setTotalBoys(rowSet.getInt("TotalBoys"));
			// dto.setTotalGirls(rowSet.getInt("TotalGirls"));
			dto.setTotal(rowSet.getInt("Total"));
			// dto.setClasses(rowSet.getString("classes"));

			dto.setClassTypeId(rowSet.getInt("class_type_id"));
			dto.setTotalCount(rowSet.getInt("total_count"));
			dto.setBoysCount(rowSet.getInt("male_count"));
			dto.setGirlsCount(rowSet.getInt("female_count"));
			return dto;
		}
	};

}
