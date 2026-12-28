package com.mapit.sup.service;

import java.util.List;
import java.util.Map;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DemographyTypeBean;
import com.mapit.sup.bean.DepartmentBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.json.DashBoardDataJson;


public interface DashBordService {

	/*
	 * List<Map<String, String>> getSulmSHG();
	 */
	/* List<Map<String, String>> getSchool(String sessionId); */

	List<Map<String, String>> getSrlmSHG();

	/* List<Map<String, String>> getUniformOrder(String sessionId); */

	List<DemographyTypeBean> getDemographyType();

	List<DemographyBean> getDemography();

	List<DepartmentBean> getDepatment();

	List<SubDepartmentBean> getSubDepartment();

	/* List<Map<String, String>> getSchoolClassDetails(String sessionId); */

	/* String generateMatrixReport(Long dateIndex); */
	
	String updateSchoolStudentCounts();

	DashBoardDataJson getDashBoardData(ProfileBean userProfileBean, Map<String, String> requestMap);
	
	public List<Map<String, String>> getData(ProfileBean userProfileBean, String sqlStatement,String columnNames);

	List<Map<String, String>> getDepartmentUsers();

	List<Map<String, String>> getWCDSHG();

	int getCounts(ProfileBean userProfileBean, String sqlStatement);
	
//******************removing uniformDeliveryMis1 references********************************
	//ResponseDataTableJson getUniformDeliveryMis1(Pageable pageable,ProfileBean userProfileBean, Map<String, String> requestMap);
//******************************************************************************************
	
	
	//******************removing uniformDeliveryMis2 references********************************
	//ResponseDataTableJson getUniformDeliveryMis2(Pageable pageable, ProfileBean userProfileBean,Map<String, String> requestMap);
  //*******************************************************************************************
	
	
	//********************removing references for classWiseUniformOrderDetails************
/*	ResponseDataTableJson orderReportDetails(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap);*/
    //*******************************************************************************************
	/*
	 * ResponseDataTableJson paymentOrderReportDetails(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap);
	 */

}
