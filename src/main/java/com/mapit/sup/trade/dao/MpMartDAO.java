package com.mapit.sup.trade.dao;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.srlmOnWheels.dto.ServiceProviderDTO;
import com.mapit.sup.trade.bean.CustomerBean;
import com.mapit.sup.trade.bean.ProductSupplierMappingBean;
import com.mapit.sup.trade.bean.RequirementBean;
import com.mapit.sup.trade.bean.ShgSrlmMemberActivityBean;

public interface MpMartDAO {

	List<String> getSRLMSHGsByNameOrCode(ProfileBean userProfileBean, List<DemographyBean> demographyBeanList, String query, String entityType);
	int getSRLMSHGsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);
	int getCustomerListCount(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);
	int getSRLMSHGsReqCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);
	int getSRLMSHGsPendingReqCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);
	int getSrlmMemberActivityListCount(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);

	List<ProductSupplierMappingBean> getSRLMSHGsProductInformation(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> DemographyBeanList, Map<String, String> requestMap);
	List<RequirementBean> getSRLMSHGsRequirementInformation(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> DemographyBeanList, Map<String, String> requestMap);
	List<RequirementBean> getSRLMSHGsPendingInformation(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> DemographyBeanList, Map<String, String> requestMap);
	List<ShgSrlmMemberActivityBean> getSrlmMemberActivityList(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> DemographyBeanList, Map<String, String> requestMap);
	List<CustomerBean> getCustomerList(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> DemographyBeanList, Map<String, String> requestMap);
	List<String> getSRLMSHGsByNameOrCode(String query);
	List<ProductSupplierMappingBean> getMySHGProductInformation(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> DemographyBeanList, Map<String, String> requestMap);
	int getMySHGInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap);
	
	public List<ServiceProviderDTO> getServiceProviderList(
	        Pageable pageable,
	        String search,
	        ProfileBean userProfileBean);
	
	public int getServiceProviderCount(
	        String search,
	        ProfileBean userProfileBean);
}
