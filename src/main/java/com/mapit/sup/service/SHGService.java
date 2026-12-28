package com.mapit.sup.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.LocationBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ShgBean;
import com.mapit.sup.bean.ShgMasterRegistrationDetailsBean;
import com.mapit.sup.bean.SrlmFpoBean;
import com.mapit.sup.bean.SrlmPgBean;
import com.mapit.sup.bean.SrlmSHGMemberBean;
import com.mapit.sup.bean.SrlmShgBean;
import com.mapit.sup.bean.UpdateMemberDetailsBean;
import com.mapit.sup.trade.dto.ShgActivityReport;
import com.mapit.sup.trade.dto.ShgDashboardSummaryDto;
import com.mapit.sup.trade.dto.ShgProductSaleDto;

public interface SHGService {

	ShgBean fetchShg(Long departmentId, String shgGroupCode);

	List<SrlmSHGMemberBean> fetchSrlmSHGMemberByShgGroupCode(String shgGroupCode);
	/*
	 * List<WcdSHGMemberBean> fetchWcdSHGMemberByShgGroupCode(String shgGroupCode);
	 */

	/*
	 * List<SulmShgBeneficiaryDetailsBean> fetchSulmSHGMemberByShgGroupCode(String
	 * shgGroupCode);
	 */
	String updateSHG(ShgBean sulmShgBean);

	/* String updateShgProfileData(SulmShgBean sulmShgBean); */
	String updateSRLMShgProfileData(SrlmShgBean srlmShgBean, ProfileBean userProfileBean);

	/* String updateWCDShgProfileData(WCDShgBean srlmShgBean); */
	String updateMemberDetails(UpdateMemberDetailsBean UpdateMemberDetailsBean);

//*************************view shg info original***************************************
	List<SrlmShgBean> getSRLMSHGsInformation(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap);

//*****************************************************************************************
//***************************view shg info test**********************************************
	List<ShgMasterRegistrationDetailsBean> getSRLMSHGsInformationData(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap);
	
	int getSRLMSHGsInformationDataCount(
	        Pageable pageable,
	        ProfileBean userProfileBean,
	        Map<String, String> requestMap);

//*******************************************************************************************
	/*
	 * List<SulmShgBean> getSULMSHGsInformation(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap);
	 */ // List<String> getAllSHGByNameOrCode(ProfileBean userProfileBean, String
		// query);
	String updateSHG(Map<String, String> requestMap, ProfileBean userProfileBean);

	SrlmShgBean getSrlmSHGBean(String shgGroupCode);

	// SulmShgBean getSulmSHGBean(String shgGroupCode);
	/* SulmShgBean getSulmSHGBeanWithOutMember(String shgGroupCode); */
	SrlmShgBean getSrlmSHGBeanWithOutMember(String shgGroupCode);

	/* WCDShgBean getWCDSHGBeanWithOutMember(String shgGroupCode); */
	int getSRLMSHGsInformationCounts(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);

	/*
	 * int getSULMSHGsInformationCounts(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap); int
	 * getWCDSHGsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
	 * Map<String, String> requestMap);
	 */
	// Map<String, String> getSrlmOrderDetailByGroupCode(String shgGroupCode);
	// Map<String, String> getSulmOrderDetailByGroupCode(String shgGroupCode);
	Map<String, String> fetchSHGRegisteredMobileNo(Long departmentId, String shgCode);

	Map<String, String> fetchSHGData(Long departmentId, String shgCode, Long sessionId);

	void updateShgData(Long departmentId, String shgCode, String newMobileNumber, String shgOwnerName,
			String shgOwnerDesignation);

	ShgBean fetchExistingShgMobile(Long departmentId, String shgCode, String newMobileNumber, Long sessionId);
	/* SulmSHG fetchSulmShgByMobile(String mobile); */

	/*
	 * List<WCDShgBean> getWCDSHGsInformation(Pageable pageable, ProfileBean
	 * userProfileBean,Map<String, String> requestMap);
	 */
	/* String addWCDShg(WCDShgBean bean,ProfileBean userProfileBean); */
	// WCDShgBean getWCDSHGBean(String shgGroupCode);
	/*
	 * Map<String, String> getWCDOrderDetailByGroupCode(Long subDepartmentId,String
	 * shgGroupCode, Long sessionId);
	 */

	String fetchShgLocationByShgType(LocationBean location, String shgType, String shgAddress);

	SrlmPgBean getSrlmPgBean(String pgGroupCode);

	SrlmFpoBean getSrlmFpoBean(String fpoGroupCode);

	String addSrlmShg(SrlmShgBean bean, ProfileBean userProfileBean);

	String validateSrlmShgGroupCode(String shgGroupCode);

	String validateSrlmShgMemberGroupCode(String shgMemberGroupCode);

	String addSrlmPg(SrlmPgBean bean, ProfileBean userProfileBean);

	String addSrlmFpo(SrlmFpoBean bean, ProfileBean userProfileBean);

	int getSRLMPGsInformationCounts(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);

	List<SrlmPgBean> getSRLMPGsInformation(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap);

	String validateSrlmPgGroupCode(String pgGroupCode);

	int getSRLMFPOsInformationCounts(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);

	List<SrlmFpoBean> getSRLMFPOsInformation(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap);

	String validateSrlmFpoGroupCode(String fpoGroupCode);

	ShgBean fetchShg(Long departmentId, String shgCode, Long sessionId);

	List<String> getAllSHGByNameOrCode(ProfileBean userProfileBean, String query, Long sessionId);

	SrlmShgBean getSrlmSHGBean(String shgGroupCode, Long sessionId);

	ShgMasterRegistrationDetailsBean getShgDetailsForEditPage(String shgGroupCode);

	String updateShgDetailsForEditPage(ShgMasterRegistrationDetailsBean shgMasterRegistrationDetailsBean);

	/* WCDShgBean getWCDSHGBean(String shgGroupCode, Long sessionId); */

	/* SulmShgBean getSulmSHGBean(String shgGroupCode, Long sessionId); */

	// ****************rakesh code*************************
	long getTotalShgCount();

	ShgActivityReport getShgOnboardingAndActivityReport();

	ShgActivityReport getShgOnboardingAndActivityReport(Long districtId, Long blockId);

	List<ShgProductSaleDto> getShgWiseProductSaleReport();

	ShgDashboardSummaryDto getCombinedDashboardSummary();

	public long getTotalShgCount(String userType, Long demoId);

	ShgBean fetchShgFromNrlm(Long departmentId, String shgGroupCode);

	String fetchGstDataFromGov(String gstin);

}