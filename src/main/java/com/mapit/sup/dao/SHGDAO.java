package com.mapit.sup.dao;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ShgMasterRegistrationDetailsBean;
import com.mapit.sup.bean.SrlmFpoBean;
import com.mapit.sup.bean.SrlmPgBean;
import com.mapit.sup.bean.SrlmShgBean;


public interface SHGDAO {

	List<SrlmShgBean> getSRLMSHGsInformation(Pageable pageable,	ProfileBean userProfileBean, List<DemographyBean> demographyBeanList, Map<String, String> requestMap) ;
	List<ShgMasterRegistrationDetailsBean> getSRLMSHGsInformationData(Pageable pageable,	ProfileBean userProfileBean, List<DemographyBean> demographyBeanList, Map<String, String> requestMap);
	// add 
	int getSRLMSHGsInformationDataCount(
	        Pageable pageable,
	        ProfileBean userProfileBean,
	        List<DemographyBean> demographyBeanList,
	        Map<String, String> requestMap);
	/*
	 * List<SulmShgBean> getSULMSHGsInformation(Pageable pageable, ProfileBean
	 * userProfileBean, List<DemographyBean> demographyBeanList, Map<String, String>
	 * requestMap) ;
	 */	List<String> getSRLMSHGsByNameOrCode(ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
			String query);

	/*
	 * List<String> getSULMSHGsByNameOrCode(ProfileBean userProfileBean,
	 * List<DemographyBean> demographyBeanList, String query);
	 */
	/*
	 * List<String> getWCDSHGsByNameOrCode(ProfileBean userProfileBean,
	 * List<DemographyBean> demographyBeanList, String query);
	 */
	int getSRLMSHGsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);

	/*
	 * int getSULMSHGsInformationCounts(Pageable pageable, ProfileBean
	 * userProfileBean, List<DemographyBean> demographyBeanList, Map<String, String>
	 * requestMap);
	 */
	//Map<String, String> getSrlmOrderDetailByGroupCode(String shgGroupCode);
	//Map<String, String> getSulmOrderDetailByGroupCode(String shgGroupCode);
	Map<String, String> getSRLMMobileNoBySHGCode(String shgCode);
	/* Map<String, String> getSULMMobileNoBySHGCode(String shgCode); */

	/*
	 * int getWCDSHGsInformationCounts(Pageable pageable, ProfileBean
	 * userProfileBean,List<DemographyBean> demographyBeanList, Map<String, String>
	 * requestMap);
	 */
	/*
	 * List<WCDShgBean> getWCDSHGsInformation(Pageable pageable, ProfileBean
	 * userProfileBean,List<DemographyBean> demographyBeanList, Map<String, String>
	 * requestMap); Map<String, String> getWCDOrderDetailByGroupCode(Long
	 * subDepartmentId,String shgGroupCode, Long sessionId);
	 */
	int getSRLMPGsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);
	List<SrlmPgBean> getSRLMPGsInformation(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);
	List<SrlmFpoBean> getSRLMFPOsInformation(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);
	int getSRLMFPOsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);
	//List<String> getSHGsByNameOrCode(ProfileBean userProfileBean, List<DemographyBean> DemographyBeanList,
	//		String query);
	List<String> getSHGsByNameOrCode(ProfileBean userProfileBean, List<DemographyBean> demographyBeanList, String query,
			Long sessionId);

}
