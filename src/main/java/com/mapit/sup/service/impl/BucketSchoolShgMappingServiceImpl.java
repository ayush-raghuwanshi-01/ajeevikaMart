package com.mapit.sup.service.impl;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.BucketSchoolShgMapping;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.SchoolClassDetailsBean;
import com.mapit.sup.bean.SchoolMasterBean;
import com.mapit.sup.bean.SrlmShgBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.service.BucketSchoolShgMappingService;
import com.mapit.sup.service.SHGService;
import com.mapit.sup.service.SchoolMasterService;
import com.mapit.sup.util.SchoolShgMappingUtil;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class BucketSchoolShgMappingServiceImpl implements BucketSchoolShgMappingService {
	
	public static final Logger logger = LoggerFactory.getLogger(BucketSchoolShgMappingServiceImpl.class);
	
	@Autowired
	SchoolMasterService schoolMasterService;
	@Autowired 
	SHGService shgService;

	/*
	 * @Override public String addSchool(HttpServletRequest request,ProfileBean
	 * userProfileBean,SchoolMasterBean schoolMaster) { SchoolMasterBean schoolNew=
	 * findSchoolBySchCode(request,schoolMaster) ;
	 * 
	 * BucketSchoolShgMapping myBucket = fetchBucketSchoolShgMapping(request);
	 * if(schoolNew ==null) {
	 * 
	 * int noOfSchoolsInBucket=0; if(null != myBucket && null !=
	 * myBucket.getBucketMappedSchoolMaster()) {
	 * if(myBucket.getBucketMappedSchoolMaster().size()>0) { noOfSchoolsInBucket =
	 * myBucket.getBucketMappedSchoolMaster().size(); } }
	 * 
	 * 
	 * if(null == schoolMaster.getSessionId()) {
	 * //schoolMaster.setSessionId(Long.valueOf(schoolMasterService.
	 * fetchDefaultSessionId())); return "Please Select Session Before Proceeding."
	 * ; }
	 * 
	 * SchoolMasterBean schoolMasterbean =
	 * schoolMasterService.getSchoolInformationBySchoolCodeForOrder(userProfileBean,
	 * schoolMaster.getSchCode(), schoolMaster.getSessionId());
	 * if(noOfSchoolsInBucket == 0) { Long maxOrderLimit=Constants.LONG_ZERO; Long
	 * totalOrderUniformCount=Constants.LONG_ZERO; totalOrderUniformCount =
	 * schoolMasterbean.getTotalCount(); for (SchoolMasterBean schoolBean :
	 * myBucket.getBucketMappedSchoolMaster()) { Long product =
	 * schoolBean.getTotalCount(); totalOrderUniformCount = totalOrderUniformCount +
	 * product; } totalOrderUniformCount = totalOrderUniformCount*2;
	 * if(myBucket.getBucketSulnShgBean()!=null){
	 * maxOrderLimit=myBucket.getBucketSulnShgBean().getOrderConfigBean().
	 * getMaxOrderQty(); } else if(myBucket.getBucketSrlnShgBean()!=null){
	 * maxOrderLimit=myBucket.getBucketSrlnShgBean().getOrderConfigBean().
	 * getMaxOrderQty(); } else if(myBucket.getBucketWcdShgBean()!=null){
	 * maxOrderLimit=myBucket.getBucketWcdShgBean().getOrderConfigBean().
	 * getMaxOrderQty(); }
	 * 
	 * if((noOfSchoolsInBucket==0 && totalOrderUniformCount>maxOrderLimit)){ return
	 * "This functionality is currently not available" ; } } if(noOfSchoolsInBucket
	 * > 0) { Long maxOrderLimit=Constants.LONG_ZERO; Long
	 * totalOrderUniformCount=Constants.LONG_ZERO; totalOrderUniformCount =
	 * schoolMasterbean.getTotalCount(); for (SchoolMasterBean schoolBean :
	 * myBucket.getBucketMappedSchoolMaster()) { Long product =
	 * schoolBean.getTotalCount(); totalOrderUniformCount = totalOrderUniformCount +
	 * product; } totalOrderUniformCount = totalOrderUniformCount*2;
	 * if(myBucket.getBucketSulnShgBean()!=null){
	 * maxOrderLimit=myBucket.getBucketSulnShgBean().getOrderConfigBean().
	 * getMaxOrderQty(); } else if(myBucket.getBucketSrlnShgBean()!=null){
	 * maxOrderLimit=myBucket.getBucketSrlnShgBean().getOrderConfigBean().
	 * getMaxOrderQty(); } else if(myBucket.getBucketWcdShgBean()!=null){
	 * maxOrderLimit=myBucket.getBucketWcdShgBean().getOrderConfigBean().
	 * getMaxOrderQty(); } if((noOfSchoolsInBucket>0 &&
	 * totalOrderUniformCount>maxOrderLimit)){ return
	 * "You Cannot add this school - "+ schoolMaster.getSchCode()
	 * +", As Total Order Quantity is greater than Maximum Order Limit for this SHG."
	 * ; } } if(schoolMasterbean.getOrderStatus2020()!=null &&
	 * !schoolMasterbean.getOrderStatus2020().equalsIgnoreCase("Y")) {
	 * 
	 * myBucket.getBucketMappedSchoolMaster().add(schoolMasterbean); }else { return
	 * "school code - "+
	 * schoolMaster.getSchCode()+", Uniform stitching order for already placed " ; }
	 * 
	 * 
	 * } return null; }
	 */
	/*@Override
	
	 * public String removeSchool(HttpServletRequest request,SchoolMasterBean
	 * schoolMaster) { SchoolMasterBean line=
	 * findSchoolBySchCode(request,schoolMaster) ; BucketSchoolShgMapping myBucket =
	 * fetchBucketSchoolShgMapping(request); if (line != null) {
	 * myBucket.getBucketMappedSchoolMaster().remove(line); } return null; }
	 */

	/*
	 * @Override public SchoolMasterBean findSchoolBySchCode(HttpServletRequest
	 * request,SchoolMasterBean schoolMaster) {
	 * 
	 * BucketSchoolShgMapping myBucket = fetchBucketSchoolShgMapping(request);
	 * 
	 * for (SchoolMasterBean line : myBucket.getBucketMappedSchoolMaster()) {
	 * if(line.getSchCode().longValue()== schoolMaster.getSchCode().longValue()) {
	 * return line; } } return null; }
	 */


	@Override
	public String updateSrlmShg(HttpServletRequest request,ProfileBean userProfileBean,SrlmShgBean srlmShgBean) {
		SrlmShgBean shg= shgService.getSrlmSHGBean(srlmShgBean.getShgGroupCode(), srlmShgBean.getSessionId());
	//	Map<String,String> orderDetails = shgService.getWCDOrderDetailByGroupCode(2L,srlmShgBean.getShgGroupCode(), srlmShgBean.getSessionId());
	//	shg.setShgOrderDetails(orderDetails);
		shg.setShgLocation(shgService.fetchShgLocationByShgType(shg.getLocation(),Constants.DEPARTMENT_CODE_SRLM, null));
		BucketSchoolShgMapping myBucket = fetchBucketSchoolShgMapping(request);
		myBucket.setSessionId(srlmShgBean.getSessionId());
		myBucket.setBucketSrlnShgBean(shg);
		return null;
	}
	/*
	 * @Override public String updateWCDShg(HttpServletRequest request,ProfileBean
	 * userProfileBean,WCDShgBean wcdShgBean) { WCDShgBean shg=
	 * shgService.getWCDSHGBean(wcdShgBean.getShgGroupCode(),
	 * wcdShgBean.getSessionId()); Map<String,String> orderDetails =
	 * shgService.getWCDOrderDetailByGroupCode(4L,wcdShgBean.getShgGroupCode(),
	 * wcdShgBean.getSessionId()); shg.setShgOrderDetails(orderDetails);
	 * shg.setShgLocation(shgService.fetchShgLocationByShgType(shg.getLocation(),
	 * Constants.DEPARTMENT_CODE_WCD,null)); BucketSchoolShgMapping myBucket =
	 * fetchBucketSchoolShgMapping(request);
	 * myBucket.setSessionId(wcdShgBean.getSessionId());
	 * myBucket.setBucketWcdShgBean(shg); return null; }
	 */

	/*
	 * @Override public String updateSulmShg(HttpServletRequest request,ProfileBean
	 * userProfileBean,SulmShgBean sulmShgBean) { SulmShgBean shg=
	 * shgService.getSulmSHGBean(sulmShgBean.getShgGroupCode(),
	 * sulmShgBean.getSessionId()); Map<String,String> orderDetails =
	 * shgService.getWCDOrderDetailByGroupCode(3L,sulmShgBean.getShgGroupCode(),
	 * sulmShgBean.getSessionId()); shg.setShgOrderDetails(orderDetails);
	 * shg.setShgLocation(shgService.fetchShgLocationByShgType(shg.getLocation(),
	 * Constants.DEPARTMENT_CODE_SULM, shg.getShgAddress())); BucketSchoolShgMapping
	 * myBucket = fetchBucketSchoolShgMapping(request);
	 * myBucket.setSessionId(sulmShgBean.getSessionId());
	 * myBucket.setBucketSulnShgBean(shg); return null; }
	 */

	@Override
	public BucketSchoolShgMapping fetchBucketSchoolShgMapping(HttpServletRequest request) {
		    BucketSchoolShgMapping myBucket = SchoolShgMappingUtil.getBucketInSession(request);
		return myBucket;
	}
	
	@Override
	public String removeBucketInSession(HttpServletRequest request) {
		     SchoolShgMappingUtil.removeBucketInSession(request);
		return "";
	}

	@Override
	public String checkUncheckSchoolOrderClass(Long classId, String chkFlag, HttpServletRequest httpServletRequest) {

		try {
			if(null != classId && StringUtils.isNotBlank(chkFlag)) {

				BucketSchoolShgMapping sessionBucket = fetchBucketSchoolShgMapping(httpServletRequest);

				if(null != sessionBucket) {
					if(null != sessionBucket.getBucketMappedSchoolMaster() && sessionBucket.getBucketMappedSchoolMaster().size()>0) {
						for(SchoolMasterBean schBean : sessionBucket.getBucketMappedSchoolMaster()) {
							if(null != schBean && null != schBean.getSchoolClassDetails() && schBean.getSchoolClassDetails().size()>0) {
								for(SchoolClassDetailsBean classBean : schBean.getSchoolClassDetails()) {
									if(null != classBean && null != classBean.getClassId()) {

										if(classId.equals(classBean.getClassId())) {
											classBean.setIsChecked(chkFlag);
										}
									}
								}
							}
						}
					}
				}
				httpServletRequest.getSession().setAttribute("mySchoolShgMappingBucket", sessionBucket);
			}
		} catch (Exception e) {
			logger.error(e.getMessage());
			return Constants.DEFAULT_ERROR_RESPONSE;
		}

		return null;
	}
	/********************* Multi Session Starts ***********************/
	
	@Override
	public String setSessionInBucket(HttpServletRequest request, ProfileBean userProfileBean, Long sessionId) {

		try {
			
			SchoolShgMappingUtil.removeBucketInSession(request);
			BucketSchoolShgMapping myBucket = fetchBucketSchoolShgMapping(request);
			if(null != myBucket) {
				myBucket = new BucketSchoolShgMapping();
			}
			if(null != sessionId) {
				myBucket.setSessionId(sessionId);
			} else {
				return "Please select session in order to proceed.";
			}

		} catch (Exception e) {
			logger.error(e.getMessage());
			return Constants.DEFAULT_ERROR_RESPONSE;
		}

		return null;
	}
 
}
