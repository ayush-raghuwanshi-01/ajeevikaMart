package com.mapit.sup.dao.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.CannotAcquireLockException;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DemographyDepartmentHierarchyBean;
import com.mapit.sup.bean.OfficeBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.bean.UserDepartmentBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.entity.Office;
import com.mapit.sup.entity.UserDepartment;
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.DesignationRepository;
import com.mapit.sup.repository.OfficeRepository;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.util.SUPUtil;

@Repository
public class CommonDAOImpl implements CommonDAO {
	public static final Logger logger = LoggerFactory.getLogger(CommonDAOImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	ConvertService convertService;

	@Autowired
	DesignationRepository designationRepository;

	@Autowired
	OfficeRepository officeRepository;

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	/*
	 * public void setDataSource(DataSource dataSource) { this.dataSource =
	 * dataSource; this.jdbcTemplate = new JdbcTemplate(dataSource); }
	 */

	public int getCountTblDataWithSqlForUpdate(String sqlStatement) {
		int rowset = 0;

		String query = sqlStatement;
		logger.debug("sqlStatement = " + query);

		try {
			// rowset = jdbcTemplate.update(query);
			rowset = jdbcTemplate.queryForObject(query, Integer.class);

		} catch (CannotAcquireLockException e) {
			logger.info("Unable to acquire the lock :[" + e.getMessage() + "]");
		} catch (DataAccessException e) {
			logger.info("Unable to access the table :[" + e.getMessage() + "]", e);
		}
		return rowset;
	}

	@Override
	public List<Map<String, String>> getTableDataBySqlAndColumnNames(String sqlStatement, String columnNames) {

		String[] selectColumnsArr = columnNames.split(",");
		List<String> selectColumnsList = Arrays.asList(selectColumnsArr);

		List<Map<String, String>> base = new ArrayList();

		logger.debug("Sql Statement for getTableDataBySqlAndColumnNames :[" + sqlStatement + "]");

		String keyColumn = "";
		try {

			SqlRowSet rowset = jdbcTemplate.queryForRowSet(sqlStatement);

			while (rowset.next()) {
				Map map = new LinkedHashMap();
				for (String column : selectColumnsList) {
					keyColumn = column;
					// System.out.println("column name"+keyColumn);
					try {
						if (keyColumn.equalsIgnoreCase("sub_department_id")) {
							SubDepartmentBean subDepartmentBean = CommonData.getInstance().subDepartmentBean
									.get(Long.parseLong(rowset.getString(column.trim())));
							map.put("sub_department_name", subDepartmentBean.getSubDepartmentNameEnglish());
							map.put("sub_department_code", subDepartmentBean.getSubDepartmentCode());
						}
					} catch (Exception e) {
						logger.error("Error fetching sub department :[" + e.getMessage() + "]");
					}

					if (keyColumn.contains("amount") || keyColumn.contains("_amt")) {
						BigDecimal amountVal = rowset.getString(column.trim()) != null
								? new BigDecimal(rowset.getString(column.trim()))
								: new BigDecimal(0);// rowset.getString(column.trim())!=null?rowset.getString(column.trim()):"0";

						map.put(keyColumn, amountVal.toPlainString());

					} else {
						System.out.println(keyColumn + " , " + column.trim());
						map.put(keyColumn,
								rowset.getString(column.trim()) != null ? rowset.getString(column.trim()) : "");
					}

				}
				base.add(map);
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + e.getMessage() + "]");
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[" + e.getMessage() + "]", e);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return base;
	}

	@Override
	public boolean updateDashBoardMatrixReport(String updateQuery) {
		boolean returnCheck = false;
		try {
			logger.debug("updating report query | query:" + updateQuery);
			int check = jdbcTemplate.update(updateQuery);
			if (check >= 1) {
				returnCheck = true;
			}
		} catch (Exception exp) {
			logger.error("Exception while updating existing marker:" + exp);
		}
		return returnCheck;
	}

	@Override
	public boolean insertDashBoardMatrixReport(String insertQuery) {
		boolean returnCheck = false;
		try {
			logger.debug("Insert report query | query:" + insertQuery);
			int check = jdbcTemplate.update(insertQuery);
			if (check >= 1) {
				returnCheck = true;
			}
		} catch (Exception exp) {
			logger.error("Exception while updating existing marker:" + exp);
		}
		return returnCheck;
	}

	@Override
	public List<Users> getUserList() {
		String sql = "select * from " + Constants.tbl_user_department;
		List<Users> list = new ArrayList<Users>();
		try {
			list = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class));
		} catch (Exception e) {
			System.out.println("Error Occured while fetching User list " + e);
		}
		return null;
	}

	@Override
	public int getMyDepartmentUserRowCount(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

		int rowCounts = 0;
		String compQuery = " WHERE 1 ";
		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { compQuery +=
		 * " AND D.demographyid IN ("+ demoGraphyInString +") "; }
		 */

		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery += SUPUtil.demoGraphyQuery(parentDemography);

		String searchBoxVal = requestMap.get("searchBoxVal");

		if (searchBoxVal != null && !searchBoxVal.trim().isEmpty()) {
		    compQuery += " AND usr.username LIKE '%" 
		            + searchBoxVal.trim() + "%' ";
		}
		String status = requestMap.get("status".trim());
		if (status != null && !status.equals("")) {
			compQuery += " AND  usr.status ='" + status + "' ";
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

		String departmentApproveStatus = requestMap.get("departmentApproveStatus");
		if (departmentApproveStatus != null && !departmentApproveStatus.equals("")) {

			if (departmentApproveStatus.equalsIgnoreCase("nAn")) {
				compQuery += " AND U.approve_certificate = 'N'  AND U.certificate is null AND D.demographytypeid=3 ";
			} else if (departmentApproveStatus.equalsIgnoreCase("yAn")) {
				compQuery += " AND U.approve_certificate = 'N' AND U.certificate is not null AND D.demographytypeid=3 ";
			} else {
				compQuery += " AND U.approve_certificate = '" + departmentApproveStatus + "' ";
			}

		}
		String bankApproveStatus = requestMap.get("bankApproveStatus");
		if (bankApproveStatus != null && !bankApproveStatus.equals("")) {
			compQuery += " AND U.sign_status = " + bankApproveStatus;
		}

		String sql = "SELECT  COUNT(1) as cnt " + " FROM " + Constants.tbl_user_department + "  AS U " + " INNER JOIN  "
				+ Constants.tbl_users + " AS usr ON usr.id = U.user_id " + " INNER JOIN " + Constants.mst_office
				+ " AS A ON U.office_id = A.office_id " + " INNER JOIN " + Constants.demography
				+ " AS D ON D.demographyid = A.demography_id " + " " + compQuery + "  AND A.sub_department_id=? ";
		logger.debug("Fetch Department User SQL- " + sql);

		try {
			// entityList = jdbcTemplate.query(sql);
			rowCounts = jdbcTemplate.queryForObject(sql,
					new Object[] { userProfileBean.getOffice().getSubDepartment().getSubDepartmentId() },
					Integer.class);

		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}

		return rowCounts;
	}

	/*
	 * @Override public int getUniformColorRowCount(Pageable pageable, ProfileBean
	 * userProfileBean, List<DemographyBean> demographyBeanList, Map<String, String>
	 * requestMap) {
	 * 
	 * int rowCounts = 0; String compQuery = "  WHERE A.demographytypeid =13 ";
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { compQuery +=
	 * " AND D.demographyid IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId()); //
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * if (parentDemography != null && parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
	 * 
	 * } else if (parentDemography != null &&
	 * parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) { compQuery +=
	 * " AND dist.demographyid = " + parentDemography.getDemoGraphyId(); } else if
	 * (parentDemography != null && parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK) {
	 * compQuery += " AND A.demographyid = " + parentDemography.getDemoGraphyId(); }
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal".trim()); if (searchBoxVal
	 * != null && !searchBoxVal.equals("")) { compQuery +=
	 * " AND (ms_color.name like  '%" + searchBoxVal.trim() +
	 * "%' or ms_color.descriptioncolor_desc like  '%" + searchBoxVal.trim() +
	 * "%' or ps_color.name like  '%" + searchBoxVal.trim() +
	 * "%' or ps_color.descriptioncolor_desc like  '%" + searchBoxVal.trim() +
	 * "%') "; }
	 * 
	 * String psUniformColor = requestMap.get("psUniformColor".trim()); if
	 * (psUniformColor != null && !psUniformColor.equals("") &&
	 * psUniformColor.equalsIgnoreCase("Pending")) { compQuery +=
	 * " AND  ps_color.color_type is NULL "; }
	 * 
	 * if (psUniformColor != null && !psUniformColor.equals("") &&
	 * psUniformColor.equalsIgnoreCase("Done")) { compQuery +=
	 * " AND  ps_color.color_type is NOT NULL "; }
	 * 
	 * String msUniformColor = requestMap.get("msUniformColor".trim());
	 * 
	 * if (msUniformColor != null && !msUniformColor.equals("") &&
	 * msUniformColor.equalsIgnoreCase("Pending")) { compQuery +=
	 * " AND  ms_color.color_type is NULL "; }
	 * 
	 * if (msUniformColor != null && !msUniformColor.equals("") &&
	 * msUniformColor.equalsIgnoreCase("Done")) { compQuery +=
	 * " AND  ms_color.color_type is NOT NULL "; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND dist.demographyid = " + district;
	 * }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND  block.demographyid = " + block; } //
	 * requestMap.put("educationBlock", educationBlock); String educationBlock =
	 * requestMap.get("educationBlock"); if (educationBlock != null &&
	 * !educationBlock.equals("")) { compQuery += " AND  A.demographyid = " +
	 * educationBlock; }
	 * 
	 * 
	 * String sql =
	 * "SELECT mstcolor.image AS image, A.color_code,D.demography_name_eng,A.district_demography_name,A.block_demography_name,mstcolor.name AS name,mstcolor.description AS color_desc,A.color_type "
	 * + " FROM " + Constants.school_uniform_color + "  AS A " +
	 * " LEFT JOIN mst_uniform_color AS mstcolor ON (A.color_type=mstcolor.type AND A.color_code=mstcolor.id) "
	 * + " INNER JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.educationblock_demography_id " + " "+ compQuery
	 * + " LIMIT "+offset+","+size+" "; String columns
	 * ="image,color_code,demography_name_eng,district_demography_name,block_demography_name,name,color_desc,color_type";
	 * 
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM demography AS A" +
	 * " LEFT JOIN demography AS block ON A.parentdemographyid = block.demographyid "
	 * +
	 * " LEFT JOIN demography AS dist ON block.parentdemographyid = dist.demographyid "
	 * +
	 * " LEFT JOIN (SELECT educationblock_demography_id,color_code, color_type,NAME,description,image FROM school_uniform_color a,mst_uniform_color b WHERE a.color_type =b.type AND b.id =a.color_code) AS ps_color ON ps_color.educationblock_demography_id = A.demographyid AND ps_color.color_type=2 "
	 * +
	 * " LEFT JOIN (SELECT educationblock_demography_id,color_code, color_type,NAME,description,image FROM school_uniform_color a,mst_uniform_color b WHERE a.color_type =b.type AND b.id =a.color_code) AS ms_color ON ms_color.educationblock_demography_id = A.demographyid AND ms_color.color_type=3 "
	 * + compQuery +
	 * " ORDER BY dist.demography_name_eng,block.demography_name_eng,A.demography_name_eng  "
	 * ;
	 * 
	 * 
	 * String sql = "SELECT  COUNT(1) as cnt " + " FROM " +
	 * Constants.school_uniform_color + "  AS A " + " INNER JOIN " +
	 * Constants.demography +
	 * " AS D ON D.demographyid = A.educationblock_demography_id " + " "+ compQuery
	 * + "  AND A.state_demography_id=? " ;
	 * 
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * try { // entityList = jdbcTemplate.query(sql); rowCounts =
	 * jdbcTemplate.queryForObject(sql, Integer.class);
	 * 
	 * } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * return rowCounts; }
	 */
	@Override
	public List<UserDepartmentBean> getUserDepartmentList(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> DemographyBeanList, Map<String, String> requestMap) {

		int size = pageable.getPageSize();
		int page = pageable.getPageNumber();
		int offset = (page == 0) ? page : ((size * page) - 1);
		Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

		String compQuery = " WHERE 1 ";
		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { compQuery +=
		 * " AND D.demographyid IN ("+ demoGraphyInString +") "; }
		 */

		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery += SUPUtil.demoGraphyQuery(parentDemography);

		String searchBoxVal = requestMap.get("searchBoxVal");
		
	
		if (searchBoxVal != null && !searchBoxVal.trim().isEmpty()) {

		    compQuery += " AND usr.username LIKE '%"
		            + searchBoxVal.trim() + "%' ";
		}

		String status = requestMap.get("status".trim());
		if (status != null && !status.equals("")) {
			compQuery += " AND  usr.status ='" + status + "' ";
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

		String departmentApproveStatus = requestMap.get("departmentApproveStatus");
		if (departmentApproveStatus != null && !departmentApproveStatus.equals("")) {

			if (departmentApproveStatus.equalsIgnoreCase("nAn")) {
				compQuery += " AND U.approve_certificate = 'N'  AND U.certificate is null AND D.demographytypeid=3 ";
			} else if (departmentApproveStatus.equalsIgnoreCase("yAn")) {
				compQuery += " AND U.approve_certificate = 'N' AND U.certificate is not null AND D.demographytypeid=3 ";
			} else {
				compQuery += " AND U.approve_certificate = '" + departmentApproveStatus + "' ";
			}

		}

		String bankApproveStatus = requestMap.get("bankApproveStatus");
		if (bankApproveStatus != null && !bankApproveStatus.equals("")) {
			compQuery += " AND U.sign_status = " + bankApproveStatus;
		}

		String sql = "SELECT U.sed_id,U.user_id,U.designation,U.office_id,U.approve_certificate,U.approve_date,U.certificate,U.sign_status,U.is_finance_user"
				+ " FROM " + Constants.tbl_user_department + "  AS U " + " INNER JOIN  " + Constants.tbl_users
				+ " AS usr ON usr.id = U.user_id " + " INNER JOIN " + Constants.mst_office
				+ " AS A ON U.office_id = A.office_id " + " INNER JOIN " + Constants.demography
				+ " AS D ON D.demographyid = A.demography_id " + " " + compQuery
				+ "  AND A.sub_department_id=? ORDER BY D.demographytypeid,D.demography_name_eng LIMIT ?,? ";
		logger.debug("Fetch Department User SQL- " + sql);

		List<UserDepartment> list = new ArrayList<UserDepartment>();
		
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql,
					new Object[] { userProfileBean.getOffice().getSubDepartment().getSubDepartmentId(), offset, size });

			while (rowSet.next()) {

				UserDepartment userDepartment = new UserDepartment();
				userDepartment.setId(rowSet.getLong("sed_id"));
				userDepartment.setOfficeId(rowSet.getLong("office_id"));
				userDepartment.setDesignation(rowSet.getString("designation"));
				userDepartment.setUserId(rowSet.getLong("user_id"));
				userDepartment.setApproveCertificate(rowSet.getString("approve_certificate"));
				userDepartment.setApproveDate(rowSet.getDate("approve_date"));
				userDepartment.setCertificate(rowSet.getString("certificate"));
				userDepartment.setSignStatus(rowSet.getLong("sign_status"));
				userDepartment.setIsFinanceUser(rowSet.getLong("is_finance_user"));
				// UserDepartmentBean
				// bean=convertService.convertUserDepartmentEntityToBean(userDepartment);
				list.add(userDepartment);
				
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching Merchant List " + e);
		}

		List<UserDepartmentBean> beanList = new ArrayList<UserDepartmentBean>();

		for (UserDepartment row : list) {
			UserDepartmentBean bean = convertService.convertUserDepartmentEntityToBean(row);
			index = index + 1;
			String isPermissionToApproveDigitalSing = "N";
			DemographyBean parentDemographyBean = CommonData.getInstance().demography
					.get(bean.getOffice().getDemography().getDemoGraphyId());

			if (parentDemographyBean != null && (((bean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& (userProfileBean.getUserDepartment().getIsFinanceUser().longValue() == Constants.LONG_ONE)
					&& (parentDemographyBean.getDemographyTypeBean().getDemograpgyTypeId()
							.longValue() == Constants.DEMOGRAPHY_TYPEID_STATE
							|| parentDemographyBean.getDemographyTypeBean().getDemograpgyTypeId()
									.longValue() == Constants.DEMOGRAPHY_TYPEID_DISTRICT)))) {
				isPermissionToApproveDigitalSing = "Y";
			}
			bean.setIsPermissionToApproveDigitalSing(isPermissionToApproveDigitalSing);
			bean.setIndex(index);

			beanList.add(bean);
		}

		return beanList;
	}

	/*
	 * @Override public List<Map> getUniformColorList(Pageable pageable,ProfileBean
	 * userProfileBean , List<DemographyBean> DemographyBeanList,Map<String, String>
	 * requestMap ) {
	 * 
	 * 
	 * int size = pageable.getPageSize(); int page = pageable.getPageNumber(); int
	 * offset = (page == 0) ? page : ((size * page) - 1); Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize());
	 * 
	 * 
	 * String compQuery = "  WHERE A.demographytypeid =13 " ; String
	 * demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { compQuery +=
	 * " AND D.demographyid IN ("+ demoGraphyInString +") "; }
	 * 
	 * DemographyBean parentDemography =
	 * CommonData.getInstance().demography.get(userProfileBean.getOffice().
	 * getDemography().getDemoGraphyId()); // compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * 
	 * if (parentDemography!=null &&
	 * parentDemography.getDemographyTypeBean().getDemograpgyTypeId()
	 * ==Constants.DEMOGRAPHY_TYPEID_DISTRICT ) { compQuery +=
	 * " AND dist.demographyid = " +parentDemography.getDemoGraphyId(); }else if (
	 * parentDemography!=null &&
	 * parentDemography.getDemographyTypeBean().getDemograpgyTypeId()
	 * ==Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK ) {
	 * 
	 * 
	 * LocationBean location
	 * =SUPUtil.getLocationParentDemography(parentDemography.getDemoGraphyId());
	 * compQuery += " AND dist.demographyid = "
	 * +location.getDistrict().getDemoGraphyId(); }
	 * 
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal".trim()); if (
	 * searchBoxVal != null && !searchBoxVal.equals("")) { compQuery +=
	 * " AND (ms_color.name like  '%"+ searchBoxVal.trim()
	 * +"%' or ms_color.descriptioncolor_desc like  '%"+ searchBoxVal.trim()
	 * +"%' or ps_color.name like  '%"+ searchBoxVal.trim()
	 * +"%' or ps_color.descriptioncolor_desc like  '%"+ searchBoxVal.trim()
	 * +"%') "; }
	 * 
	 * String psUniformColor = requestMap.get("psUniformColor".trim()); if (
	 * psUniformColor != null && !psUniformColor.equals("") &&
	 * psUniformColor.equalsIgnoreCase("Pending") ) { compQuery +=
	 * " AND  ps_color.color_type is NULL "; }
	 * 
	 * if ( psUniformColor != null && !psUniformColor.equals("") &&
	 * psUniformColor.equalsIgnoreCase("Done") ) { compQuery +=
	 * " AND  ps_color.color_type is NOT NULL "; }
	 * 
	 * String msUniformColor = requestMap.get("msUniformColor".trim());
	 * 
	 * if ( msUniformColor != null && !msUniformColor.equals("") &&
	 * msUniformColor.equalsIgnoreCase("Pending") ) { compQuery +=
	 * " AND  ms_color.color_type is NULL "; }
	 * 
	 * if ( msUniformColor != null && !msUniformColor.equals("") &&
	 * msUniformColor.equalsIgnoreCase("Done") ) { compQuery +=
	 * " AND  ms_color.color_type is NOT NULL "; }
	 * 
	 * 
	 * 
	 * String district = requestMap.get("district"); if ( district != null &&
	 * !district.equals("")) { compQuery += " AND dist.demographyid = " +district ;
	 * }
	 * 
	 * String block = requestMap.get("block"); if ( block != null &&
	 * !block.equals("")) { compQuery += " AND  block.demographyid = " +block ; }
	 * 
	 * String educationBlock = requestMap.get("educationBlock"); if ( educationBlock
	 * != null && !educationBlock.equals("")) { //compQuery +=
	 * " AND  A.demographyid = " +educationBlock ; }
	 * 
	 * String columns=
	 * "District,Block,Educational_Block,ps_image,Primery_school_Color_Code," +
	 * "primary_school_color_description,ms_image,Middle_school_color_code,middle_school_color_description";
	 * 
	 * String sql =
	 * " SELECT dist.demography_name_eng AS District,block.demography_name_eng AS Block,"
	 * + "A.demography_name_eng AS Educational_Block,"+
	 * " ps_color.image as ps_image,ps_color.name AS Primery_school_Color_Code," +
	 * " ps_color.description AS primary_school_color_description," +
	 * " ms_color.image as ms_image,ms_color.name AS Middle_school_color_code," +
	 * " ms_color.description AS middle_school_color_description " +
	 * " FROM demography AS A " +
	 * " LEFT JOIN demography AS block ON A.parentdemographyid = block.demographyid "
	 * +
	 * " LEFT JOIN demography AS dist ON block.parentdemographyid = dist.demographyid "
	 * +
	 * " LEFT JOIN (SELECT educationblock_demography_id as ps_educationblock_demography_id,color_code, color_type,`name`,description,image FROM school_uniform_color c,mst_uniform_color b WHERE c.color_type =b.type AND b.id =c.color_code) AS ps_color ON (ps_color.ps_educationblock_demography_id = A.demographyid AND ps_color.color_type=2) "
	 * +
	 * " LEFT JOIN (SELECT educationblock_demography_id as ms_educationblock_demography_id,color_code, color_type,`name`,description,image FROM school_uniform_color d,mst_uniform_color e WHERE d.color_type =e.type AND e.id =d.color_code) AS ms_color ON (ms_color.ms_educationblock_demography_id = A.demographyid AND ms_color.color_type=3) "
	 * + compQuery +
	 * " ORDER BY dist.demography_name_eng,block.demography_name_eng,A.demography_name_eng  LIMIT "
	 * + offset +","+ size ;
	 * 
	 * 
	 * 
	 * List<Map> list = getTableDataBySqlAndColumnNamesUniformColor(sql,columns);
	 * 
	 * List<UserDepartmentBean> beanList = new ArrayList<UserDepartmentBean>();
	 * index = index+1; for (UserDepartment row : list) { UserDepartmentBean
	 * bean=convertService.convertUserDepartmentEntityToBean(row);
	 * bean.setIndex(index); beanList.add(bean); }
	 * 
	 * return list; }
	 */
	public List<Map> getTableDataBySqlAndColumnNamesUniformColor(String sqlStatement, String columnNames) {

		String[] selectColumnsArr = columnNames.split(",");
		List<String> selectColumnsList = Arrays.asList(selectColumnsArr);

		List<Map> base = new ArrayList();

		logger.info("Sql Statement for getTableDataBySqlAndColumnNames :[" + sqlStatement + "]");

		String keyColumn = "";
		try {

			SqlRowSet rowset = jdbcTemplate.queryForRowSet(sqlStatement);
			int i = 1;
			while (rowset.next()) {
				Map map = new LinkedHashMap();
				for (String column : selectColumnsList) {
					keyColumn = column;
					if (keyColumn.contains("amount")) {
						BigDecimal amountVal = new BigDecimal(
								rowset.getString(column.trim()) != null ? rowset.getString(column.trim()) : "");
						map.put(keyColumn, amountVal);

					} else {
						map.put(keyColumn,
								rowset.getString(column.trim()) != null ? rowset.getString(column.trim()) : "");
					}
				}
				map.put("index", "" + i);
				base.add(map);
				i++;
			}
		} catch (CannotAcquireLockException e) {
			logger.info("Unable to acquire the lock :[" + e.getMessage() + "]");
		} catch (DataAccessException e) {
			logger.info("Unable to access the table :[" + e.getMessage() + "]", e);
		}
		return base;
	}

	@Override
	public List<DemographyDepartmentHierarchyBean> getDemographyDepartmentHierarchyList(Long subDepartmentId) {

		String sql = "SELECT id,demographytypeid,level,sub_department_id " + " FROM "
				+ Constants.tbl_demography_department_hierarchy + "  AS O "
				+ " WHERE O.sub_department_id=? ORDER BY O.level ";
		List<DemographyDepartmentHierarchyBean> list = null;
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql, new Object[] { subDepartmentId });
			list = new ArrayList<DemographyDepartmentHierarchyBean>();
			Long index = 0L;
			while (rowSet.next()) {
				index = index + 1;
				DemographyDepartmentHierarchyBean bean = new DemographyDepartmentHierarchyBean();
				bean.setId(rowSet.getLong("id"));
				bean.setDemographytypeId(rowSet.getLong("demographytypeid"));
				bean.setLevel(rowSet.getLong("level"));
				bean.setSubDepartmentId(rowSet.getLong("sub_department_id"));
				list.add(bean);
			}
		} catch (Exception e) {
			// e.printStackTrace();
			logger.error("Exception Occured while Demography Department Hierarchy Bean " + e);
		}
		return list;
	}

	@Override
	public List<OfficeBean> getOfficeByDemographyAndSunDepartment(Long demoGraphyId, Long subDepartmentId) {
		String sql = "SELECT office_id,office_type_id,sub_department_id,office_name_eng,office_name_hi,demography_id,is_active "
				+ " FROM " + Constants.mst_office + "  AS O "
				+ " WHERE O.sub_department_id=? AND O.demography_id = ? ORDER BY O.office_name_eng DESC ";
		List<OfficeBean> listBean = new ArrayList<OfficeBean>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql, new Object[] { subDepartmentId, demoGraphyId });
			Long index = 0L;
			while (rowSet.next()) {
				index = index + 1;
				Office bean = new Office();
				bean.setOfficeId(rowSet.getLong("office_id"));
				bean.setDemographyId(rowSet.getLong("demography_id"));
				bean.setOfficeNameEng(rowSet.getString("office_name_eng"));
				bean.setOfficeNameHi(rowSet.getString("office_name_hi"));
				bean.setOfficeTypeId(rowSet.getLong("office_type_id"));
				bean.setSubDepartmentId(rowSet.getLong("sub_department_id"));
				listBean.add(convertService.convertOfficeEntityToBean(bean));
			}
		} catch (Exception e) {
			// e.printStackTrace();
			logger.error("Exception Occured while Demography Department Hierarchy Bean " + e);
		}
		return listBean;
	}

	/*
	 * @Override public Map<Long, String> getIntermediatePaymentStatus() {
	 * Map<Long,String> oderDetails= new HashMap<Long, String>();
	 * 
	 * String sql = "SELECT id,status FROM "+Constants.
	 * mst_intermediate_payment_status+" WHERE 1 " ;
	 * logger.debug("Fetch Mst Order Status SQL- "+sql); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql); while (rowSet.next()) {
	 * oderDetails.put(rowSet.getLong("id"), rowSet.getString("status")); } }catch
	 * (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :["+ sql + "]",e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ "+ sql
	 * + "] due to ["+ e.getMessage() + "]",e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ "+ sql +
	 * "] due to ["+ e.getMessage() + "]",e); } return oderDetails;
	 * 
	 * }
	 */
	/*
	 * @Override public Map<Long, String> getMstOrderStatus() { Map<Long,String>
	 * oderDetails= new HashMap<Long, String>();
	 * 
	 * String sql =
	 * "SELECT id,order_status FROM "+Constants.mst_order_status+" WHERE 1 " ;
	 * logger.debug("Fetch Mst Order Status SQL- "+sql); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql); while (rowSet.next()) {
	 * oderDetails.put(rowSet.getLong("id"), rowSet.getString("order_status")); }
	 * }catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :["+ sql + "]",e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ "+ sql
	 * + "] due to ["+ e.getMessage() + "]",e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ "+ sql +
	 * "] due to ["+ e.getMessage() + "]",e); } return oderDetails;
	 * 
	 * }
	 */
	/*
	 * @Override public Map<Long, String> getMstUniformColor(String id1) {
	 * Map<Long,String> uniformColor= new HashMap<Long, String>();
	 * 
	 * String sql = "SELECT id,name FROM "+Constants.mst_uniform_color+" ";
	 * if(id1!=null) { sql=sql+" WHERE type="+id1+""; }
	 * 
	 * logger.debug("Fetch Mst Order Status SQL- "+sql); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql); while (rowSet.next()) {
	 * uniformColor.put(rowSet.getLong("id"), rowSet.getString("name")); } }catch
	 * (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :["+ sql + "]",e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ "+ sql
	 * + "] due to ["+ e.getMessage() + "]",e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ "+ sql +
	 * "] due to ["+ e.getMessage() + "]",e); } return uniformColor;
	 * 
	 * }
	 */
//	@Override
//	public Map<Long, String> getMstPrimaryUniformColor() {
//		Map<Long,String> primaryUniformColor= new HashMap<Long, String>();
//
//		String sql = "SELECT primary_id,primary_name FROM "+Constants.mst_uniform_color+" WHERE 1 " ;
//		logger.debug("Fetch Mst Order Status SQL- "+sql);
//		try {
//			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
//			while (rowSet.next()) {
//				primaryUniformColor.put(rowSet.getLong("primary_id"), rowSet.getString("primary_name"));
//			}
//		}catch (CannotAcquireLockException e) {
//			logger.error("Unable to acquire the lock :["+ sql + "]",e);
//		} catch (DataAccessException e) {
//			logger.error("Unable to access the table :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
//		} catch (Exception e) {
//			logger.error("Exception Occured while fetching Record   :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
//		}
//		return primaryUniformColor;
//
//	}
	/*
	 * @Override public Map<Long, String> getMstUniformColorDescription(Long id1) {
	 * Map<Long,String> uniformColor= new HashMap<Long, String>();
	 * 
	 * String sql = "SELECT name FROM "+Constants.mst_uniform_color+" WHERE id=id1 "
	 * ; logger.debug("Fetch Mst Order Status SQL- "+sql); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql); while (rowSet.next()) {
	 * uniformColor.put(rowSet.getLong("id"), rowSet.getString("name")); } }catch
	 * (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :["+ sql + "]",e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ "+ sql
	 * + "] due to ["+ e.getMessage() + "]",e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ "+ sql +
	 * "] due to ["+ e.getMessage() + "]",e); } return uniformColor;
	 * 
	 * }
	 */
	/*
	 * @Override public Integer getDebitCounter(String date) {
	 * logger.info("Enter: getDebitCounter."); Integer counter = null; try{ String
	 * query = "SELECT counter FROM debit_counter WHERE date ='"+date+"' LIMIT 1";
	 * SqlRowSet rowset=null; rowset = jdbcTemplate.queryForRowSet(query);
	 * while(rowset.next()){ counter = rowset.getInt("counter"); }
	 * 
	 * if(null != counter && counter >= 1) { counter = counter+1; String queryUpd =
	 * "UPDATE debit_counter SET date='"+date+"' , counter ='"
	 * +counter+"'  where date='"+date+"' "; jdbcTemplate.update(queryUpd);
	 * 
	 * } else {
	 * 
	 * counter = 1; String queryIns =
	 * "INSERT INTO debit_counter (date,counter) VALUES (?,?)";
	 * jdbcTemplate.update(queryIns, new Object[] {date, counter});
	 * 
	 * } logger.info("Exit: getDebitCounter."); return counter; }catch (Exception e)
	 * { logger.error("Exception while getting debit counter",e); return counter; }
	 * }
	 * 
	 * @Override public Integer getPFMSDebitCounter(String date) {
	 * logger.info("Enter: getDebitCounter."); Integer counter = null; try{ String
	 * query =
	 * "SELECT counter FROM debit_counter_pfms WHERE date ='"+date+"' LIMIT 1";
	 * SqlRowSet rowset=null; rowset = jdbcTemplate.queryForRowSet(query);
	 * while(rowset.next()){ counter = rowset.getInt("counter"); }
	 * 
	 * if(null != counter && counter >= 1) { counter = counter+1; String queryUpd =
	 * "UPDATE debit_counter_pfms SET date='"+date+"' , counter ='"
	 * +counter+"'  where date='"+date+"' "; jdbcTemplate.update(queryUpd);
	 * 
	 * } else {
	 * 
	 * counter = 1; String queryIns =
	 * "INSERT INTO debit_counter_pfms (date,counter) VALUES (?,?)";
	 * jdbcTemplate.update(queryIns, new Object[] {date, counter});
	 * 
	 * } logger.info("Exit: getDebitCounter."); return counter; }catch (Exception e)
	 * { logger.error("Exception while getting debit counter",e); return counter; }
	 * }
	 * 
	 */ /*
		 * @Override public Integer getCreditCounter(String date) {
		 * logger.info("Enter: getCreditCounter."); Integer counter = null; try{ String
		 * query = "SELECT counter FROM credit_counter WHERE date ='"+date+"' LIMIT 1";
		 * SqlRowSet rowset=null; rowset = jdbcTemplate.queryForRowSet(query);
		 * while(rowset.next()){ counter = rowset.getInt("counter"); }
		 * 
		 * if(null != counter && counter >= 1) { counter = counter+1; String queryUpd =
		 * "UPDATE credit_counter SET date='"+date+"' , counter ='"
		 * +counter+"'  where date='"+date+"' "; jdbcTemplate.update(queryUpd);
		 * 
		 * } else {
		 * 
		 * counter = 1; String queryIns =
		 * "INSERT INTO credit_counter (date,counter) VALUES (?,?)";
		 * jdbcTemplate.update(queryIns, new Object[] {date, counter});
		 * 
		 * } logger.info("Exit: getCreditCounter."); return counter; }catch (Exception
		 * e) { logger.error("Exception while getting credit counter",e); return
		 * counter; } }
		 * 
		 * @Override public Integer getPFMSCreditCounter(String date) {
		 * logger.info("Enter: getCreditCounter."); Integer counter = null; try{ String
		 * query =
		 * "SELECT counter FROM credit_counter_pfms WHERE date ='"+date+"' LIMIT 1";
		 * SqlRowSet rowset=null; rowset = jdbcTemplate.queryForRowSet(query);
		 * while(rowset.next()){ counter = rowset.getInt("counter"); }
		 * 
		 * if(null != counter && counter >= 1) { counter = counter+1; String queryUpd =
		 * "UPDATE credit_counter_pfms SET date='"+date+"' , counter ='"
		 * +counter+"'  where date='"+date+"' "; jdbcTemplate.update(queryUpd);
		 * 
		 * } else {
		 * 
		 * counter = 1; String queryIns =
		 * "INSERT INTO credit_counter_pfms (date,counter) VALUES (?,?)";
		 * jdbcTemplate.update(queryIns, new Object[] {date, counter});
		 * 
		 * } logger.info("Exit: getCreditCounter."); return counter; }catch (Exception
		 * e) { logger.error("Exception while getting credit counter",e); return
		 * counter; } }
		 */

	/*
	 * @Override public Map<Long, String> getMstSBIFileStatus() { Map<Long,String>
	 * oderDetails= new HashMap<Long, String>();
	 * 
	 * String sql =
	 * "SELECT id,file_status FROM "+Constants.mst_file_status+" WHERE 1 " ;
	 * logger.debug("Fetch Mst Payment file Status SQL- "+sql); try { SqlRowSet
	 * rowSet = jdbcTemplate.queryForRowSet(sql); while (rowSet.next()) {
	 * oderDetails.put(rowSet.getLong("id"), rowSet.getString("file_status")); }
	 * }catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :["+ sql + "]",e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ "+ sql
	 * + "] due to ["+ e.getMessage() + "]",e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ "+ sql +
	 * "] due to ["+ e.getMessage() + "]",e); } return oderDetails; }
	 */
	/*
	 * @Override public Map<Long, String> getMstCerificateSignStatus() {
	 * 
	 * Map<Long,String> oderDetails= new HashMap<Long, String>(); String sql =
	 * "SELECT id,status FROM mst_sign_staus WHERE 1 " ;
	 * logger.debug("Fetch Mst mst_sign_staus - "+sql); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql); while (rowSet.next()) {
	 * oderDetails.put(rowSet.getLong("id"), rowSet.getString("status")); } }catch
	 * (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :["+ sql + "]",e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ "+ sql
	 * + "] due to ["+ e.getMessage() + "]",e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ "+ sql +
	 * "] due to ["+ e.getMessage() + "]",e); } return oderDetails;
	 * 
	 * }
	 */

}
