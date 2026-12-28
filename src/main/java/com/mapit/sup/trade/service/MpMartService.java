package com.mapit.sup.trade.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.bean.SrlmSHGMemberBean;
import com.mapit.sup.json.ResponseDataTableJson;
import com.mapit.sup.srlmOnWheels.dto.ApprovalRequestDto;
import com.mapit.sup.srlmOnWheels.dto.DistrictServiceRequestListDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceApprovalRequestDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceProviderDTO;
import com.mapit.sup.trade.bean.ActivityListBean;
import com.mapit.sup.trade.bean.ListBean;
import com.mapit.sup.trade.bean.ProductMappingBean;
import com.mapit.sup.trade.bean.ProductSHGMemberMappingBean;
import com.mapit.sup.trade.bean.ProductSupplierMappingBean;
import com.mapit.sup.trade.bean.RequirementBean;
import com.mapit.sup.trade.bean.ShgSrlmMemberActivityBean;

import jakarta.servlet.http.HttpServletRequest;

public interface MpMartService {

	List<String> getAllSHGByNameOrCodeForProductMapping(ProfileBean userProfileBean, String query, String entityType);
	int getSRLMSHGsProductListCount(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	int getSRLMSHGsProdReqListCount(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	int getSRLMSHGsPendingReqListCount(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	int getSrlmMemberActivityListCount(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	List<ProductSupplierMappingBean> getSRLMSHGsProductList(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	List<RequirementBean> getSRLMSHGsProdReqList(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	List<RequirementBean> getSRLMSHGsPendingReqList(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	List<ShgSrlmMemberActivityBean> getSrlmMemberActivityList(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	String updateSHGProductList(Map<String,String> requestMap, ProfileBean userProfileBean);
	String updateRequirementList(Map<String,String> requestMap, ProfileBean userProfileBean);
	ProductMappingBean getSHGProductDetails(Long productId);
	ProductMappingBean getSHGProductDetailsForEdit(String productId);
	List<RequirementBean> getRequirementDetailsProduct(Long productId);
	List<ProductSHGMemberMappingBean> fetchSrlmSHGMemberByShgGroupCodeProduct(Long shgGroupCode,Long proId);
	String deleteUser(Long activityId,Long memberCode);
	String addPreviousMemberIncome(SrlmSHGMemberBean bean);
	List<String> getAllSHGByNameOrCodeForProductMapping(String query);
	ListBean getAllActivities(Pageable pageable, String searchBoxVal, String status);
	ResponseObject addActivity(HttpServletRequest request, ActivityListBean assetBean) throws Exception;
	ActivityListBean getActivity(String id);
	ResponseObject editActivity(HttpServletRequest request, ActivityListBean productBean) throws Exception;
	ResponseDataTableJson getMpMartMis1(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	public int getCounts(ProfileBean userProfileBean, String sqlStatement);
	
	List<ProductSupplierMappingBean> getMySHGProductList(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);

	int getMySHGProductListCount(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	
	Long checkIfProductExist(ProductMappingBean pb);
	List<ServiceProviderDTO> getServiceProviderList(
	        Pageable pageable,
	        String search,
	        ProfileBean userProfileBean);

	int getServiceProviderCount(String search, ProfileBean userProfileBean);
	public ResponseObject updateServiceProviderApproval(
	        ApprovalRequestDto req);
	
	Map<String, Object> fetchApprovedServices(
	        String searchBoxVal,
	        Integer iDisplayStart,
	        Integer iDisplayLength,
	        ProfileBean userProfileBean);
	
	void updateServiceApproval(
	        ServiceApprovalRequestDTO request);
	
	ResponseObject saveDistrictServiceRequest(ProfileBean profileBean);
	public ResponseObject approveDistrictServiceRequest(Long requestId,
	        ProfileBean profileBean);
	
	public ResponseObject getMyRequest(ProfileBean profileBean);
//	ResponseEntity<?> fetchDistrictServiceRequests(HttpServletRequest request);
	
	public ResponseEntity<DistrictServiceRequestListDto> fetchDistrictServiceRequests(
	        HttpServletRequest request);
}
