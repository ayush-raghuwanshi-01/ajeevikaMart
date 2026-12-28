package com.mapit.sup.dao;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DemographyDepartmentHierarchyBean;
import com.mapit.sup.bean.OfficeBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.UserDepartmentBean;
import com.mapit.sup.entity.Users;



public interface CommonDAO {

	List<Users> getUserList();
	public List<UserDepartmentBean> getUserDepartmentList(Pageable pageable,ProfileBean userProfileBean , List<DemographyBean> DemographyBeanList,Map<String, String> requestMap );
	public List<DemographyDepartmentHierarchyBean> getDemographyDepartmentHierarchyList(Long subDepartmentId);
	public List<OfficeBean> getOfficeByDemographyAndSunDepartment(Long demoGraphyId, Long subDepartmentId);
	int getMyDepartmentUserRowCount(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);
 
 	
	public List<Map<String, String>> getTableDataBySqlAndColumnNames(String sqlStatement, String columnNames);
	public int getCountTblDataWithSqlForUpdate(String sqlStatement) ;
	public boolean updateDashBoardMatrixReport(String updateSql);
	public boolean insertDashBoardMatrixReport(String insertMap);
 
 
	 
 
}
