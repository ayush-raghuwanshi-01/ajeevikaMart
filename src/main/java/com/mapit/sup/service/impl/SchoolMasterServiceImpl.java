package com.mapit.sup.service.impl;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.SchoolMasterBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.dao.SchoolMasterDAO;
import com.mapit.sup.entity.SchoolMaster;
import com.mapit.sup.repository.SchoolMasterRepository;
import com.mapit.sup.repository.SchoolSessionMasterConfigRepository;
/*import com.mapit.sup.repository.UniformSizeMasterRepository;*/
import com.mapit.sup.repository.UserDepartmentRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.DemographyService;
import com.mapit.sup.service.SchoolMasterService;

@Service
public class SchoolMasterServiceImpl implements SchoolMasterService {

	public static final Logger logger = LoggerFactory.getLogger(SchoolMasterServiceImpl.class);
	
	@Autowired
	SchoolMasterDAO schoolMasterDAO ;
	
	@Autowired
	@Lazy
	CommonService commonService ;
	
	@Autowired
	DemographyService demographyService ;
	
	@Autowired
	UserDepartmentRepository userDepartmentRepository;
	
	@Autowired
    SchoolMasterRepository schoolMasterRepository;
	
	/*
	 * @Autowired SchoolClassSizeDetailsRepository schoolClassSizeDetailsRepository;
	 */
	
	/*@Autowired
	 SchoolClassDetailsRepository schoolClassDetailsRepository; */
	
	/*
	 * @Autowired UniformSizeMasterRepository uniformSizeMasterRepository;
	 */
	
	@Autowired
	SchoolSessionMasterConfigRepository schoolSessionMasterConfigRepository;
	
	/*
	 * @Autowired SchoolSessionDetailConfigRepository
	 * schoolSessionDetailConfigRepository;
	 */
	

	/*
	 * @Override public int getfetchSchoolBucketByLocationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) { int rowCounts
	 * = 0; try { //ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); //fetch Search List
	 * //DemoGraphyJson json =
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();//json.getAaData();
	 * rowCounts = schoolMasterDAO.getfetchSchoolBucketByLocationCounts(pageable,
	 * userProfileBean, DemographyBeanList,requestMap) ; }catch (Exception e) {
	 * e.printStackTrace();
	 * logger.error("Exception Occured while fetching Merchant List " + e); } return
	 * rowCounts; }
	 */

	/*
	 * @Override public List<SchoolMasterBean>
	 * getfetchSchoolBucketByLocation(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap) { List<SchoolMasterBean>
	 * beanList = new ArrayList<>(); try { //ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); //fetch Search List
	 * //DemoGraphyJson json =
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();//json.getAaData();
	 * beanList = schoolMasterDAO.getfetchSchoolBucketByLocation(pageable,
	 * userProfileBean, DemographyBeanList,requestMap) ; }catch (Exception e) {
	 * e.printStackTrace();
	 * logger.error("Exception Occured while fetching Merchant List " + e); } return
	 * beanList; }
	 */

	
	
	
	/*
	 * @Override public List<SchoolMasterBean> getSchoolInformation(Pageable
	 * pageable,ProfileBean userProfileBean,Map<String,String> requestMap) {
	 * List<SchoolMasterBean> beanList = new ArrayList<>();
	 * 
	 * try { //ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); //fetch Search List
	 * //DemoGraphyJson json =
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();//json.getAaData();
	 * beanList = schoolMasterDAO.getSchoolMasterList(pageable, userProfileBean,
	 * DemographyBeanList,requestMap) ; }catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching Merchant List " + e); } return
	 * beanList; }
	 */
	
	/*
	 * @Override public int getSchoolInformationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) { int rowCounts
	 * = 0; try { //ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); //fetch Search List
	 * //DemoGraphyJson json =
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();//json.getAaData();
	 * rowCounts = schoolMasterDAO.getSchoolMasterListCounts(pageable,
	 * userProfileBean, DemographyBeanList,requestMap) ; }catch (Exception e) {
	 * e.printStackTrace();
	 * logger.error("Exception Occured while fetching Merchant List " + e); } return
	 * rowCounts; }
	 */

	/*
	 * @Override public List<SchoolClassDetailsBean>
	 * getschoolClassDetailsBySchoolCode(Long schoolCode, Long sessionId) {
	 * List<SchoolClassDetailsBean> beanList = new ArrayList<>(); Long ssnId =
	 * Constants.LONG_ZERO; if(null != sessionId) { ssnId = sessionId; } else {
	 * //String defaultSessionId = fetchDefaultSessionId(); ssnId = Long.valueOf(0);
	 * }
	 * 
	 * List<SchoolClassDetails> schoolClassDetails =
	 * schoolClassDetailsRepository.findBySchoolCodeAndSessionId(schoolCode, ssnId);
	 * long index =0; for (SchoolClassDetails row : schoolClassDetails) {
	 * SchoolClassDetailsBean
	 * bean=convertService.convertSchoolClassDetailsEntityToBean(row);
	 * bean.setIndex(index); beanList.add(bean); }
	 * 
	 * 
	 * 
	 * Collections.sort(beanList, new Comparator<SchoolClassDetailsBean>() {
	 * 
	 * @Override public int compare(SchoolClassDetailsBean u1,
	 * SchoolClassDetailsBean u2) { return
	 * u1.getClassTypeId().compareTo(u2.getClassTypeId()); } });
	 * 
	 * return beanList; }
	 */
	
	
	
	/*
	 * @Override public List<SchoolClassDetailsBean>
	 * getschoolClassDetailsBySchoolCodeForOrder(Long schoolCode, Long sessionId) {
	 * List<SchoolClassDetailsBean> beanList = new ArrayList<>();
	 * 
	 * //List<SchoolClassDetails> schoolClassDetails =
	 * schoolClassDetailsRepository.findBySchoolCodeForOrder(schoolCode);
	 * List<SchoolClassDetails> schoolClassDetails =
	 * schoolClassDetailsRepository.findBySchoolCodeForOrderWithSession(schoolCode,
	 * sessionId); long index =0; for (SchoolClassDetails row : schoolClassDetails)
	 * { SchoolClassDetailsBean
	 * bean=convertService.convertSchoolClassDetailsEntityToBean(row);
	 * bean.setIndex(index); beanList.add(bean); } return beanList; }
	 */

	/*
	 * @Override public SchoolMasterBean
	 * getSchoolInformationBySchoolCode(ProfileBean
	 * userProfileBean,Map<String,String> requestMap) {
	 * 
	 * SchoolMasterBean schoolMasterBean =null; try { schoolMasterBean =
	 * schoolMasterDAO.getSchoolInformationBySchoolCode(userProfileBean, requestMap)
	 * ; }catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching Merchant List " + e); } return
	 * schoolMasterBean; }
	 */
	/*
	 * @Override public SchoolMasterBean
	 * getSchoolInformationBySchoolCodeForOrder(ProfileBean userProfileBean, Long
	 * schoolCode, Long sessionId) {
	 * 
	 * SchoolMasterBean schoolMasterBean =null; try { schoolMasterBean =
	 * schoolMasterDAO.getSchoolInformationBySchoolCodeForOrder(userProfileBean,
	 * schoolCode, sessionId) ; }catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching Merchant List " + e); } return
	 * schoolMasterBean; }
	 */
	/*
	 * @Override public List<UniformSizeMasterBean> fetchUniformSizeList() {
	 * 
	 * List<UniformSizeMasterBean> beanList = new ArrayList<>();
	 * 
	 * List<UniformSizeMaster> uniformSizeMasterList =
	 * uniformSizeMasterRepository.findByIsActive(Constants.ENABLED); Integer index
	 * =0; for (UniformSizeMaster entity : uniformSizeMasterList) {
	 * UniformSizeMasterBean
	 * bean=convertService.convertUniformSizeMasterDetailsEntityToBean(entity);
	 * bean.setIndex(index++); beanList.add(bean); } return beanList; }
	 */

	/*
	 * @Override public String addUniformSizeDetails(SchoolClassSizeDetailsBean
	 * bean) throws SUPBusinessException { try {
	 * 
	 * if(null !=bean) {
	 * 
	 * SchoolClassSizeDetails sizeDetails = new SchoolClassSizeDetails(); if(null !=
	 * bean.getId()) { sizeDetails =
	 * schoolClassSizeDetailsRepository.findOne(bean.getId()); } user =
	 * SUPUtil.getUserDetail(); sizeDetails =
	 * convertService.convertSchoolClassSizeDetailsBeanToEntity(sizeDetails, bean);
	 * schoolClassSizeDetailsRepository.save(sizeDetails); } return null;
	 * 
	 * } catch (Exception e) {
	 * logger.error("An exception occurred inside addUniformSizeDetails method", e);
	 * throw new SUPBusinessException(e.getMessage()); }
	 * 
	 * }
	 */

	/*
	 * @Override public List<SchoolClassSizeDetailsBean>
	 * fetchViewUniformSizeDetails(Long schoolCode) {
	 * 
	 * List<SchoolClassSizeDetailsBean> beanList = new
	 * ArrayList<SchoolClassSizeDetailsBean>();
	 * 
	 * try { if(schoolCode!=null) { List<SchoolClassSizeDetails> sizeDetailList =
	 * schoolClassSizeDetailsRepository.findBySchCode(schoolCode); int index = 0;
	 * for(SchoolClassSizeDetails sizeDetails : sizeDetailList) {
	 * SchoolClassSizeDetailsBean sizeBean =
	 * convertService.convertSchoolClassSizeDetailsEntityToBean(sizeDetails);
	 * sizeBean.setIndex(index++); beanList.add(sizeBean); } }
	 * 
	 * } catch (Exception e) { logger.
	 * error("An exception occurred inside fetchViewUniformSizeDetails method", e);
	 * } return beanList; }
	 */

    @Override
    public String addSchoolAuthInfo(SchoolMasterBean bean) {
        try {

            if(null !=bean && null != bean.getSchoolId()) {

                Optional<SchoolMaster> schoolMaster = schoolMasterRepository.findById(bean.getSchoolId());
                if(schoolMaster.isPresent() && null != schoolMaster.get().getSchoolId()) {
                    schoolMaster.get().setAuthorizedPerson(bean.getAuthorizedPerson());
                    schoolMaster.get().setAuthorizedMobile(bean.getAuthorizedMobile());
                    schoolMaster.get().setAuthorizedDesignation(bean.getAuthorizedDesignation());
                    schoolMasterRepository.save(schoolMaster.get());
                }
            }


        } catch (Exception e) {
            logger.error("An exception occurred inside addSchoolAuthInfo method", e);
        }

        return Constants.VOID;

    }

	/*
	 * @Override public SchoolClassDetailsBean fetchSchoolClassDetailsById(Long
	 * classId) { SchoolClassDetailsBean bean = new SchoolClassDetailsBean();
	 * if(null != classId) { SchoolClassDetails schoolClass =
	 * schoolClassDetailsRepository.findOne(classId); if(null != schoolClass && null
	 * != schoolClass.getClassId()) { bean =
	 * convertService.convertSchoolClassDetailsEntityToBean(schoolClass); } } return
	 * bean; }
	 */
    
	/*
	 * @Override public boolean fetchUniformClassSizeExists(SchoolClassDetailsBean
	 * bean) { boolean existFlag = false; try {
	 * 
	 * Long count = bean.getTotalCount(); Long existingCount = Constants.LONG_ZERO;
	 * 
	 * existingCount =
	 * schoolClassSizeDetailsRepository.findTotalSeatCount(bean.getSchoolCode(),
	 * bean.getClassId(), bean.getGender()); if(count < existingCount) { existFlag =
	 * true; }
	 * 
	 * } catch (Exception e) { logger.
	 * error("An exception occurred inside fetchUniformClassSizeExists method", e);
	 * } return existFlag; }
	 */

	/*
	 * @Override public String updateSchoolClassData(SchoolClassDetailsBean bean) {
	 * 
	 * if(null != bean && null != bean.getClassId()) {
	 * 
	 * SchoolClassDetails classDetails =
	 * schoolClassDetailsRepository.findOne(bean.getClassId());
	 * classDetails.setMaleCount(bean.getMaleCount());
	 * classDetails.setFemaleCount(bean.getFemaleCount());
	 * classDetails.setTotalCount(bean.getTotalCount());
	 * classDetails.setSessionId(bean.getSessionId());
	 * schoolClassDetailsRepository.save(classDetails);
	 * 
	 * } return null; }
	 */
	/*
	 * @Override public SchoolClassSizeDetailsBean fetchUniformSizeDetailsById(Long
	 * uniformId) {
	 * 
	 * SchoolClassSizeDetailsBean bean = new SchoolClassSizeDetailsBean();
	 * 
	 * if(null != uniformId) { SchoolClassSizeDetails classSizeDetails =
	 * schoolClassSizeDetailsRepository.findOne(uniformId); bean =
	 * convertService.convertSchoolClassSizeDetailsEntityToBean(classSizeDetails); }
	 * return bean; }
	 */

	/*
	 * @Override public String deleteUniformSizeDetails(Long sizeId) {
	 * 
	 * if(null != sizeId) {
	 * 
	 * //SchoolClassSizeDetails classSizeDetails =
	 * schoolClassSizeDetailsRepository.findOne(sizeId);
	 * schoolClassSizeDetailsRepository.delete(sizeId); }
	 * 
	 * return null; }
	 */

	/*
	 * @Override
	 * 
	 * @Transactional(rollbackOn = Exception.class) public String
	 * finalizeSchoolInformation(SchoolMasterBean bean, ProfileBean userProfileBean)
	 * { SchoolMaster school = new SchoolMaster(); try { school =
	 * schoolMasterRepository.findBySchCode(bean.getSchCode());
	 * school.setSchoolDataFinalized(Constants.TRUE);
	 * school.setAuthorizedDesignation(bean.getAuthorizedDesignation());
	 * school.setAuthorizedMobile(bean.getAuthorizedMobile());
	 * school.setAuthorizedPerson(bean.getAuthorizedPerson());
	 * school.setModifiedBy(userProfileBean.getUser().getUsername());
	 * school.setModifiedDate(Constants.TODAY); schoolMasterRepository.save(school);
	 * 
	 * 
	 * List<SchoolClassDetailsBean> classList = bean.getSchoolClassDetails();
	 * 
	 * Long boyCount = Constants.LONG_ZERO; Long girlCount = Constants.LONG_ZERO;
	 * Long totalCount = Constants.LONG_ZERO;
	 * 
	 * if(null != classList && classList.size()>0) {
	 * 
	 * for(SchoolClassDetailsBean classBean : classList) {
	 * 
	 * if(null != classBean.getMaleCount() && classBean.getMaleCount()>0) { boyCount
	 * += classBean.getMaleCount(); }
	 * 
	 * if(null != classBean.getFemaleCount() && classBean.getFemaleCount()>0) {
	 * girlCount += classBean.getFemaleCount(); } }
	 * 
	 * school.setMaleCount(boyCount); bean.setMaleCount(boyCount);
	 * school.setFemaleCount(girlCount); bean.setFemaleCount(girlCount); totalCount
	 * = boyCount + girlCount; bean.setTotalCount(totalCount);
	 * school.setTotalCount(totalCount);
	 * school.setModifiedBy(userProfileBean.getUser().getUsername());
	 * school.setModifiedDate(Constants.TODAY); schoolMasterRepository.save(school);
	 * 
	 * }
	 * 
	 * SchoolSessionDetailConfig schSsnDtlConfig =
	 * schoolSessionDetailConfigRepository.findBySchCodeAndSessionId(bean.getSchCode
	 * (), bean.getSessionId()); if(null == schSsnDtlConfig) { throw new
	 * RuntimeException("There is some error while processing your request. Please try again later."
	 * ); } schSsnDtlConfig.setMaleCount(bean.getMaleCount());
	 * schSsnDtlConfig.setFemaleCount(bean.getFemaleCount());
	 * schSsnDtlConfig.setOrderPlacedStatus(bean.getOrderStatus2020());
	 * schSsnDtlConfig.setSchCode(bean.getSchCode());
	 * schSsnDtlConfig.setSchoolDataFinalized(Constants.SCHOOL_DATA_FINALIZED);
	 * schSsnDtlConfig.setSessionId(bean.getSessionId());
	 * schSsnDtlConfig.setTotalCount(bean.getTotalCount());
	 * schSsnDtlConfig.setModifiedBy(userProfileBean.getUser().getUsername());
	 * schSsnDtlConfig.setModifiedDate(Constants.TODAY);
	 * schoolSessionDetailConfigRepository.save(schSsnDtlConfig); } catch (Exception
	 * e) { logger.error(e.getMessage()); throw new
	 * RuntimeException("There is some error while processing your request. Please try again later."
	 * ); }
	 * 
	 * return null; }
	 */
	@Override
	public String fetchDefaultSessionId() {
		return schoolSessionMasterConfigRepository.fetchDefaultSessionId();
	}

 
}
	 
	 


