package com.mapit.sup.service.impl;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DepartmentBean;
import com.mapit.sup.bean.LocationBean;
import com.mapit.sup.bean.OfficeBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.SRLMBankDetailsBean;
import com.mapit.sup.bean.SULMBankBranchDetailsBean;
import com.mapit.sup.bean.ShgBean;
import com.mapit.sup.bean.ShgMasterRegistrationDetailsBean;
import com.mapit.sup.bean.SrlmFpoBean;
import com.mapit.sup.bean.SrlmPgBean;
import com.mapit.sup.bean.SrlmSHGMemberBean;
import com.mapit.sup.bean.SrlmShgBean;
import com.mapit.sup.bean.UpdateMemberDetailsBean;
import com.mapit.sup.bean.UserBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.dao.SHGDAO;
import com.mapit.sup.dto.GstDetailsDto;
import com.mapit.sup.entity.FPOMasterEntity;
import com.mapit.sup.entity.PGMasterEntity;
import com.mapit.sup.entity.SHGRegistrationDetails;
import com.mapit.sup.entity.SHGStitchingConsent;
import com.mapit.sup.entity.SRLMBankDetails;
import com.mapit.sup.entity.ShgGstDetails;
import com.mapit.sup.entity.SrlmBankData;
import com.mapit.sup.entity.SrlmSHG;
import com.mapit.sup.entity.SrlmShgMember;
import com.mapit.sup.entity.Users;
import com.mapit.sup.json.DemoGraphyJson;
import com.mapit.sup.repository.DepartmentRepository;
import com.mapit.sup.repository.SHGStitchingConsentRepository;
import com.mapit.sup.repository.SRLMBankDetailsRepository;
import com.mapit.sup.repository.ShgGstDetailsRepository;
import com.mapit.sup.repository.ShgRegistrationDetailsRepository;
import com.mapit.sup.repository.SrlmBankDataRepository;
import com.mapit.sup.repository.SrlmFpoRepository;
import com.mapit.sup.repository.SrlmPgRepository;
import com.mapit.sup.repository.SrlmSHGRepository;
import com.mapit.sup.repository.SrlmShgMemberRepository;
/*import com.mapit.sup.repository.SulmLinkageRepository;*/
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.DemographyService;
import com.mapit.sup.service.NotificationService;
import com.mapit.sup.service.SHGService;
import com.mapit.sup.trade.dto.ShgActivityReport;
import com.mapit.sup.trade.dto.ShgDashboardSummaryDto;
import com.mapit.sup.trade.dto.ShgProductSaleDto;
import com.mapit.sup.trade.entity.FinancialYear;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.repository.FinancialYearRepository;
import com.mapit.sup.trade.repository.NrlmFetchRepository;
import com.mapit.sup.trade.repository.OrderRepository;
import com.mapit.sup.trade.repository.projection.NrlmShgMasterProjection;
import com.mapit.sup.trade.repository.projection.NrlmShgMemberProjection;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.util.SUPUtil;
import com.mapit.sup.util.ShgRegistrationStatusUtil;
import com.mapit.sup.util.ShgRegistrationStatusUtil.Status;
import com.mapit.sup.util.ShgTaxValidationUtil;

import jakarta.transaction.Transactional;
@Service
public class SHGServiceImpl implements SHGService {

	public static final Logger logger = LoggerFactory.getLogger(SHGServiceImpl.class);
	
	
	  @Autowired
	    private NrlmFetchRepository nrlmFetchRepository;

	  @Autowired
	  private  SrlmBankDataRepository srlmBankDataRepository;

	/*
	 * @Autowired SulmLinkageRepository sulmLinkageRepository;
	 */

	/*
	 * @Autowired SulmShgBeneficiaryRepository sulmShgBeneficiaryRepository;
	 */

	@Autowired
	DepartmentRepository departmentRepository;

	/*
	 * @Autowired SulmShgRepository sulmShgRepository;
	 */
	


	@Autowired
	private SRLMBankDetailsRepository sRLMBankDetailsRepository;
	@Autowired
	private FinancialYearRepository financialYearRepository;

	@Autowired
	ConvertService convertService;
	
	@Autowired
	OrderRepository orderRepository;

	@Autowired
	SrlmSHGRepository srlmShgRepository;

	@Autowired
	SrlmPgRepository srlmPgRepository;

	@Autowired
	SrlmFpoRepository srlmFpoRepository;

	@Autowired
	SrlmShgMemberRepository srlmShgMemberRepository;

	@Autowired
	CommonService commonService;

	@Autowired
	DemographyService demographyService;

	@Autowired
	SHGDAO shgDAO;

	@Autowired
	CommonDAO commonDAO;
	
	@Autowired
    private ShgRegistrationDetailsRepository shgRegistrationDetailsRepository;
	/*
	 * @Autowired WchSHGRepository wchSHGRepository;
	 */
	/*
	 * @Autowired WchSHGMemberRepository wchSHGMemberRepository;
	 */
	/*
	 * @Autowired WcdShgCountRepository wcdShgCountRepository;
	 */
	/*
	 * @Autowired WcdShgMemberCountRepository wcdShgMemberCountRepository;
	 */
	@Autowired
	NotificationService notificationService;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;
	/*
	 * @Autowired WchSHGRepository wcdShgRepository;
	 */
	@Autowired
	SRLMBankDetailsRepository SRLMBankDetailsRepository;
	/*
	 * @Autowired SULMBankDetailsRepository SULMBankDetailsRepository;
	 */
	@Autowired
	UserRepository userRepository;

	@Autowired
	SHGStitchingConsentRepository shgStitchingConsentRepository;
	
	@Autowired
	private ShgGstDetailsRepository shgGstDetailsRepository;
	
	   
    
    @Value("${gst.api.url}")
    private String gstApiUrl;

    @Value("${gst.apikey}")
    private String apiKey;

    private final RestTemplate restTemplate;

//    public SHGServiceImpl(@Qualifier("gstRestTemplate") RestTemplate restTemplate) {
//        this.restTemplate = restTemplate;
//    }
    
    public SHGServiceImpl( RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

	@Override
	public ShgBean fetchShg(Long departmentId, String shgGroupCode) {

		logger.info(
				"Calling fetch SHG Menthod with departmentId= " + departmentId + "And shgGroupCode= " + shgGroupCode);

		ShgBean shgBean = new ShgBean();
		DepartmentBean department = CommonData.getInstance().departmentBean.get(departmentId);

		if (department.getShortCode() != null
				&& department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {

			SrlmShgBean srlmShgBean = getSrlmSHGBean(shgGroupCode);
			if (srlmShgBean != null) {
				shgBean.setIsData("Yes");
				shgBean.setShgContactNo(srlmShgBean.getMobileNo());
				shgBean.setDepShortCode(Constants.DEPARTMENT_CODE_SRLM);
				shgBean.setSrlm(srlmShgBean);
			} else {
				shgBean.setErrorMessage("Invalid SHG Group Code, Please enter correct SHG Group Code.");
				shgBean.setIsData("NA");
			}

		} else {
			shgBean.setErrorMessage("Invalid request, please ensure you have entered correct details.");
			shgBean.setIsData("NA");

		}

		return shgBean;
	}

	@Override
	public ShgBean fetchShg(Long departmentId, String shgGroupCode, Long sessionId) {

	    logger.info("Calling fetch SHG Menthod with departmentId= " + departmentId
	            + " And shgGroupCode= " + shgGroupCode + " And sessionId= " + sessionId);

	    ShgBean shgBean = new ShgBean();
	    DepartmentBean department = CommonData.getInstance().departmentBean.get(departmentId);

	    if (department != null
	            && department.getShortCode() != null
	            && department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {

	        SrlmShgBean srlmShgBean = getSrlmSHGBean(shgGroupCode, sessionId);

	        if (srlmShgBean != null) {
	            srlmShgBean.setSessionId(sessionId);

	            shgBean.setIsData("Yes");
	            shgBean.setShgContactNo(srlmShgBean.getMobileNo());
	            shgBean.setDepShortCode(Constants.DEPARTMENT_CODE_SRLM);
	            shgBean.setSrlm(srlmShgBean);
	        } else {
	            shgBean.setErrorMessage("Invalid SHG Group Code, Please enter correct SHG Group Code.");
	            shgBean.setIsData("NA");
	        }

	    } else {
	        shgBean.setErrorMessage("Invalid request, please ensure you have entered correct details.");
	        shgBean.setIsData("NA");
	    }

	    shgBean.setSessionId(sessionId);
	    return shgBean;
	}

	@Override
	public SrlmShgBean getSrlmSHGBean(String shgGroupCode, Long sessionId) {

	    SrlmShgBean srlmShgBean = null;
	    int size = 0;

	    SrlmSHG srlmShg = srlmShgRepository.findByShgGroupCode(shgGroupCode);
	    if (srlmShg != null) {

	        srlmShgBean = convertService.srlmShgEntityToBean(srlmShg);
	        srlmShgBean.setListSrlmSHGMember(fetchSrlmSHGMemberByShgGroupCode(shgGroupCode));

	        if (srlmShgBean.getListSrlmSHGMember() != null) {
	            size = srlmShgBean.getListSrlmSHGMember().size();
	        } else {
	            size = 0;
	        }
	        srlmShgBean.setSize(size);
	    }

	    return srlmShgBean;
	}

//*****************************update shg registrationdetsils(original)************************************************
/*	@Override
	@Transactional(rollbackOn = Exception.class)
	public String updateSHG(ShgBean bean) {
		logger.info("Calling updateSHG Menthod with ShgBean= ");

		/*
		 * if (bean.getDepShortCode() != null &&
		 * bean.getDepShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
		 * try { SulmSHG entity = sulmShgRepository.findOne(bean.getSulm().getId()); if
		 * (entity != null) { entity.setNewShgContactNo(bean.getNewMobileNumber()); //
		 * entity.setBankCode(bean.getSulm().getBankCode()); // entity.setBranchCode(
		 * bean.getSulm().getBranchCode()); //
		 * entity.setShgAccountNo(bean.getSulm().getShgAccountNo()); //
		 * entity.setAccountOpnDate(bean.getSulm().getAccountOpnDate());
		 * entity.setStichingCapacity(bean.getSulm().getStichingCapacity());
		 * entity.setPerMemberCapacity(bean.getSulm().getPerMemberCapacity());
		 * entity.setIsInterestedForStiching(bean.getSulm().getIsInterestedForStiching()
		 * );
		 * 
		 * entity.setShgOwnerName((bean.getSulm().getShgOwnerName()));
		 * entity.setShgOwnerDesignation(bean.getSulm().getShgOwnerDesignation());
		 * 
		 * entity.setRequestDate(new Date()); entity = sulmShgRepository.save(entity);
		 * 
		 * if (entity != null) { SHGStitchingConsent shgStitchingConsent =
		 * shgStitchingConsentRepository
		 * .findByShgGroupCodeAndSessionId(bean.getSulm().getShgGroupCode(),
		 * bean.getSessionId()); if (shgStitchingConsent == null) { shgStitchingConsent
		 * = new SHGStitchingConsent();
		 * shgStitchingConsent.setSessionId(bean.getSessionId());
		 * shgStitchingConsent.setShgGroupCode(bean.getSulm().getShgGroupCode()); }
		 * shgStitchingConsent.setIsApproved("N");
		 * shgStitchingConsent.setIsInterestedForStiching(bean.getSulm().
		 * getIsInterestedForStiching());
		 * shgStitchingConsent.setMobileNo(entity.getShgContactNo());
		 * shgStitchingConsent.setNewMobileNo(bean.getNewMobileNumber());
		 * shgStitchingConsent.setRequestDate(new Date());
		 * shgStitchingConsent.setStichingCapacity(bean.getSulm().getStichingCapacity())
		 * ; shgStitchingConsent =
		 * shgStitchingConsentRepository.save(shgStitchingConsent); } } } catch
		 * (Exception e) { logger.error(Constants.ERROR_SAVING_DATA, e); return
		 * Constants.DEFAULT_ERROR_RESPONSE; } }
		 */

/*		if (bean.getDepShortCode() != null && bean.getDepShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
			try {
				SrlmSHG entity = srlmShgRepository.findOne(bean.getSrlm().getId());
				if (entity != null) {
					// entity.setBankCode(bean.getSrlm().getBankCode());
					entity.setNewMobileNo(bean.getNewMobileNumber());
					// entity.setBankBranchCode( bean.getSrlm().getBankBranchCode());
					// entity.setBankAccountNo(bean.getSrlm().getBankAccountNo());
					// entity.setOpDateOfAccount(bean.getSrlm().getOpDateOfAccount());
					entity.setStichingCapacity(bean.getSrlm().getStichingCapacity());
					entity.setPerMemberCapacity(bean.getSrlm().getPerMemberCapacity());
					entity.setIsInterestedForStiching(bean.getSrlm().getIsInterestedForStiching());

					entity.setShgOwnerName((bean.getSrlm().getShgOwnerName()));
					entity.setShgOwnerDesignation(bean.getSrlm().getShgOwnerDesignation());

					entity.setRequestDate(new Date());
					srlmShgRepository.save(entity);

					if (entity != null) {
						SHGStitchingConsent shgStitchingConsent = shgStitchingConsentRepository
								.findByShgGroupCodeAndSessionId(bean.getSrlm().getShgGroupCode(), bean.getSessionId());
						if (shgStitchingConsent == null) {
							shgStitchingConsent = new SHGStitchingConsent();
							shgStitchingConsent.setSessionId(bean.getSessionId());
							shgStitchingConsent.setShgGroupCode(bean.getSrlm().getShgGroupCode());
						}
						shgStitchingConsent.setIsApproved("N");
						shgStitchingConsent.setIsInterestedForStiching(bean.getSrlm().getIsInterestedForStiching());
						shgStitchingConsent.setMobileNo(entity.getMobileNo());
						shgStitchingConsent.setNewMobileNo(bean.getNewMobileNumber());
						shgStitchingConsent.setRequestDate(new Date());
						shgStitchingConsent.setStichingCapacity(bean.getSrlm().getStichingCapacity());
						shgStitchingConsent = shgStitchingConsentRepository.save(shgStitchingConsent);
					}
				}
			} catch (Exception e) {
				logger.error(Constants.ERROR_SAVING_DATA, e);
				return Constants.DEFAULT_ERROR_RESPONSE;
			}
		}*/
		

 
  

		/*
		 * if (bean.getDepShortCode() != null &&
		 * bean.getDepShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) { try
		 * { WcdSHG entity = wchSHGRepository.findOne(bean.getWcd().getId()); if (entity
		 * != null) { entity.setNewShgContactNo(bean.getNewMobileNumber()); //
		 * entity.setBankCode(bean.getSrlm().getBankCode()); //
		 * entity.setNewMobileNo(bean.getNewMobileNumber()); //
		 * entity.setBankBranchCode( bean.getSrlm().getBankBranchCode()); //
		 * entity.setBankAccountNo(bean.getSrlm().getBankAccountNo()); //
		 * entity.setOpDateOfAccount(bean.getSrlm().getOpDateOfAccount());
		 * entity.setIsInterestedForStiching(bean.getWcd().getIsInterestedForStiching())
		 * ; if (bean.getWcd().getIsInterestedForStiching() == 0) {
		 * entity.setPerMemberCapacity(0l); entity.setStichingCapacity(0l); //
		 * entity.setIsApproved("N"); } else {
		 * entity.setStichingCapacity(bean.getWcd().getStichingCapacity());
		 * entity.setPerMemberCapacity(bean.getWcd().getPerMemberCapacity()); //
		 * entity.setIsApproved("Y"); }
		 * entity.setShgOwnerName((bean.getWcd().getShgOwnerName()));
		 * entity.setShgOwnerDesignation(bean.getWcd().getShgOwnerDesignation());
		 * entity.setRequestDate(new Date()); wchSHGRepository.save(entity);
		 * 
		 * if (entity != null) { SHGStitchingConsent shgStitchingConsent =
		 * shgStitchingConsentRepository
		 * .findByShgGroupCodeAndSessionId(bean.getWcd().getShgGroupCode(),
		 * bean.getSessionId()); if (shgStitchingConsent == null) { shgStitchingConsent
		 * = new SHGStitchingConsent();
		 * shgStitchingConsent.setSessionId(bean.getSessionId());
		 * shgStitchingConsent.setShgGroupCode(bean.getWcd().getShgGroupCode()); }
		 * shgStitchingConsent.setIsApproved("N");
		 * shgStitchingConsent.setIsInterestedForStiching(bean.getWcd().
		 * getIsInterestedForStiching());
		 * shgStitchingConsent.setMobileNo(entity.getShgContactNo());
		 * shgStitchingConsent.setNewMobileNo(bean.getNewMobileNumber());
		 * shgStitchingConsent.setRequestDate(new Date());
		 * shgStitchingConsent.setStichingCapacity(bean.getWcd().getStichingCapacity());
		 * shgStitchingConsent =
		 * shgStitchingConsentRepository.save(shgStitchingConsent); }
		 * 
		 * } } catch (Exception e) { logger.error(Constants.ERROR_SAVING_DATA, e);
		 * return Constants.DEFAULT_ERROR_RESPONSE; } }
		 */
/*		return null;
	}*/
//***************************************update shg registration details (test)****************************************
/*
 * @Override
 * 
 * @Transactional(rollbackOn = Exception.class) public String updateSHG(ShgBean
 * bean) { logger.info("Calling updateSHG Method with ShgBean={}", bean);
 * 
 * //if (bean.getDepShortCode() != null &&
 * bean.getDepShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
 * String groupCode = bean.getSrlm().getShgGroupCode(); String mobileNo =
 * bean.getMobileNo();
 * 
 * // PRE-CHECK BEFORE TRY BLOCK SHGRegistrationDetails existing =
 * shgRegistrationDetailsRepository.findByShgGroupCode(groupCode); if (existing
 * != null) {
 * 
 * logger.warn("SHG with group code {} and mobile {} is already registered",
 * groupCode, mobileNo); return "SHG already registered!";
 * 
 * } try { Optional<SrlmSHG> o =
 * srlmShgRepository.findById(bean.getSrlm().getId()); SrlmSHG entity = null;
 * if(o.isPresent()) { entity = o.get();
 * 
 * // --- Update SRLM master table ---
 * 
 * entity.setMobileNo(bean.getMobileNo());
 * entity.setNewMobileNo(bean.getNewMobileNumber());
 * 
 * if(bean.getShgOwnerName() != null) {
 * entity.setShgOwnerName(bean.getShgOwnerName()); }
 * if(bean.getShgOwnerDesignation() != null) {
 * entity.setShgOwnerDesignation(bean.getShgOwnerDesignation()); }
 * entity.setRequestDate(new Date()); entity = srlmShgRepository.save(entity);
 * 
 * // --- Update or Insert into SHGRegistrationDetails ---
 * SHGRegistrationDetails shgDetails =
 * shgRegistrationDetailsRepository.findByShgGroupCode(entity.getShgGroupCode())
 * ; if (shgDetails == null) { shgDetails = new SHGRegistrationDetails();
 * shgDetails.setShgGroupCode(entity.getShgGroupCode()); }
 * 
 * shgDetails.setShgGroupName(entity.getGroupName());
 * shgDetails.setMobileHolderName(entity.getShgOwnerName());
 * shgDetails.setMobileHolderDesignation(entity.getShgOwnerDesignation());
 * shgDetails.setAltMobileNo(entity.getNewMobileNo());
 * shgDetails.setMobileNo(bean.getMobileNo());
 * 
 * // Location info shgDetails.setDistrictId(entity.getDistrictDemographyId() !=
 * null ? entity.getDistrictDemographyId().intValue() : null);
 * shgDetails.setBlockId(entity.getBlockDemographyId() != null ?
 * entity.getBlockDemographyId().intValue() : null); shgDetails.setStateId(1);
 * 
 * // Bank info if (StringUtils.isNumeric(entity.getBankCode())) {
 * shgDetails.setBankId(Integer.valueOf(entity.getBankCode())); }
 * 
 * // Audit info Timestamp now = Timestamp.valueOf(LocalDateTime.now());
 * shgDetails.setRegistrationDate(now.toString());
 * shgDetails.setModifiedDate(Timestamp.valueOf(LocalDateTime.now()));
 * shgDetails.setIsApprovedByBlock(0); shgDetails.setIsApprovedByDistrict(0);
 * shgDetails.setIsApprovedByState(0);
 * shgDetails.setCreatedBy(entity.getCreatedBy());
 * 
 * // --- Fetch Current Financial Year --- Date currentDate = new Date();
 * FinancialYear fy = financialYearRepository.findByDate(currentDate);
 * 
 * if (fy != null) { shgDetails.setFyId(fy.getId().intValue()); } else {
 * logger.warn("No Financial Year found for date: {}", currentDate); }
 * 
 * shgRegistrationDetailsRepository.save(shgDetails);
 * logger.info("SHGRegistrationDetails saved/updated for group code: {}",
 * entity.getShgGroupCode()); } } catch (Exception e) {
 * logger.error("Some error occured while saving the data", e); return
 * Constants.DEFAULT_ERROR_RESPONSE; }
 * 
 * 
 * return null; }
 * 
 */
//**********************************************************************************************************************


	@Override
	public String updateMemberDetails(UpdateMemberDetailsBean UpdateMemberDetailsBean) {
		if ("SRLM".equals(UpdateMemberDetailsBean.getDepShortCode())) {
			Optional<SrlmShgMember> o = srlmShgMemberRepository.findById(Long.parseLong(UpdateMemberDetailsBean.getId()));
			if (o.isPresent()) {
				o.get().setIsAdhar("Y");
				srlmShgMemberRepository.save(o.get());
				return null;

			}
		}
		return null;
	}

	/*
	 * @Override public int getWCDSHGsInformationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) { int rowCounts
	 * = 0; try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = shgDAO.getWCDSHGsInformationCounts(pageable, userProfileBean,
	 * DemographyBeanList, requestMap); } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching Merchant List " + e); } return
	 * rowCounts; }
	 */

	/*
	 * @Override public List<WCDShgBean> getWCDSHGsInformation(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) {
	 * List<WCDShgBean> beanList = new ArrayList<>(); try { // ProfileBean
	 * userProfileBean = commonService.getLoggedInUserDetails(user); // fetch Search
	 * List // DemoGraphyJson json = demographyService.getDemoGraphyNextLevel( //
	 * userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().
	 * getDemography()); List<DemographyBean> DemographyBeanList = new
	 * ArrayList<DemographyBean>();// .getAaData(); beanList =
	 * shgDAO.getWCDSHGsInformation(pageable, userProfileBean, DemographyBeanList,
	 * requestMap); } catch (Exception e) {
	 * logger.error("Exception Occured inside getWCDSHGsInformation:::: " + e); }
	 * return beanList; }
	 */
//***************************view all shg original*****************************************
/*	@Override
	public List<SrlmShgBean> getSRLMSHGsInformation(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<SrlmShgBean> beanList = new ArrayList<>();
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
			// userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().getDemography());
			List<DemographyBean> demographyBeanList = new ArrayList<DemographyBean>();// .getAaData();
			beanList = shgDAO.getSRLMSHGsInformation(pageable, userProfileBean, demographyBeanList, requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM SHGs Information :::" + e);
		}
		return beanList;
	}*/
//********************************************************************************************	
	//*******************view all shg******************************
	@Override
	public List<SrlmShgBean> getSRLMSHGsInformation(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<SrlmShgBean> beanList = new ArrayList<>();
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
			// userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().getDemography());
			List<DemographyBean> demographyBeanList = new ArrayList<DemographyBean>();// .getAaData();
			beanList = shgDAO.getSRLMSHGsInformation(pageable, userProfileBean, demographyBeanList, requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM SHGs Information :::" + e);
		}
		return beanList;
	}
	//************************************************************
	//*******************view all shg new******************************
		@Override
		public List<ShgMasterRegistrationDetailsBean> getSRLMSHGsInformationData(Pageable pageable, ProfileBean userProfileBean,
				Map<String, String> requestMap) {
			List<ShgMasterRegistrationDetailsBean> beanList = new ArrayList<>();
			try {
				// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
				// fetch Search List
				// DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
				// userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().getDemography());
				List<DemographyBean> demographyBeanList = new ArrayList<DemographyBean>();// .getAaData();
				beanList = shgDAO.getSRLMSHGsInformationData(pageable, userProfileBean, demographyBeanList, requestMap);
			} catch (Exception e) {
				logger.error("Exception Occured while fetching SRLM SHGs Information :::" + e);
			}
			return beanList;
		}
		//************************************************************
		
		// add new service
		@Override
		public int getSRLMSHGsInformationDataCount(
		        Pageable pageable,
		        ProfileBean userProfileBean,
		        Map<String, String> requestMap) {

		    int rowCounts = 0;

		    try {

		        List<DemographyBean> demographyBeanList =
		                new ArrayList<DemographyBean>();

		        rowCounts =
		                shgDAO.getSRLMSHGsInformationDataCount(
		                        pageable,
		                        userProfileBean,
		                        demographyBeanList,
		                        requestMap
		                );

		    } catch (Exception e) {

		        logger.error(
		                "Exception Occured while fetching SRLM SHGs Information Count ::: "
		                        + e,
		                e
		        );
		    }

		    return rowCounts;
		}

	@Override
	public int getSRLMSHGsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		int rowCounts = 0;
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json =
			// demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
			rowCounts = shgDAO.getSRLMSHGsInformationCounts(pageable, userProfileBean, DemographyBeanList, requestMap);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching Merchant List " + e);
		}
		return rowCounts;
	}

	/*
	 * @Override public List<SulmShgBean> getSULMSHGsInformation(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) {
	 * List<SulmShgBean> beanList = new ArrayList<>(); try { // ProfileBean
	 * userProfileBean = commonService.getLoggedInUserDetails(user); // fetch Search
	 * List // DemoGraphyJson json = demographyService.getDemoGraphyNextLevel( //
	 * userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().
	 * getDemography()); List<DemographyBean> DemographyBeanList = new
	 * ArrayList<>();// json.getAaData(); beanList =
	 * shgDAO.getSULMSHGsInformation(pageable, userProfileBean, DemographyBeanList,
	 * requestMap); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching SULM SHGs Information " + e);
	 * // e.printStackTrace(); } return beanList; }
	 */

	/*
	 * @Override public int getSULMSHGsInformationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) { int rowCounts
	 * = 0; try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = shgDAO.getSULMSHGsInformationCounts(pageable, userProfileBean,
	 * DemographyBeanList, requestMap); } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching Merchant List " + e); } return
	 * rowCounts; }
	 */

	@Override
	public List<SrlmSHGMemberBean> fetchSrlmSHGMemberByShgGroupCode(String shgGroupCode) {
		List<SrlmSHGMemberBean> listSrlmShgMemberBean = new ArrayList<>();
		try {
			if (shgGroupCode != null) {
				List<SrlmShgMember> listSrlmShgMember = srlmShgMemberRepository.findByShgGroupCode(shgGroupCode);
				if (listSrlmShgMemberBean != null) {
					for (SrlmShgMember srlmShgMember : listSrlmShgMember) {

						//listSrlmShgMemberBean.add(convertService.srlmShgMemberEntityToBean(srlmShgMember));

//						Long memBankCode =
//								(srlmShgMember.getMemBankCode()!=null)
//										? Long.valueOf(srlmShgMember.getMemBankCode()): null;
//
//						Long memBranchCode = (srlmShgMember.getMemBranchCode()!=null)
//								? Long.valueOf(srlmShgMember.getMemBranchCode()) : null;
						
						Long memBankCode = null;
						if (srlmShgMember.getMemBankCode() != null) {
						    memBankCode = (long) Double.parseDouble(srlmShgMember.getMemBankCode());
						}

						Long memBranchCode = null;
						if (srlmShgMember.getMemBranchCode() != null) {
						    memBranchCode = (long) Double.parseDouble(srlmShgMember.getMemBranchCode());
						}

						SrlmBankData srlmBankData =srlmBankDataRepository.findByBankCode(memBankCode);
						logger.info("memBankCode->",memBankCode);
						logger.info("srlmBankData->",srlmBankData);

						
						
							List<Object []> result	= srlmBankDataRepository.findBranchDetailsByCode(memBranchCode);
						SULMBankBranchDetailsBean bankBranchDetailsBean = mapBankBranchDetailsObjectToBean(result);

					//	listSrlmShgMemberBean.add(convertService.srlmShgMemberEntityToBean(srlmShgMember,srlmBankData,bankBranchDetailsBean));
						SrlmSHGMemberBean bean =
						        convertService.srlmShgMemberEntityToBean(srlmShgMember);

						if (srlmBankData != null) {
						    bean.setBankName(srlmBankData.getBankName());
						}

						if (bankBranchDetailsBean != null) {
						    bean.setBranchName(bankBranchDetailsBean.getBranchName());
						    bean.setIfscCode(bankBranchDetailsBean.getIfsc_Code());
						}

						listSrlmShgMemberBean.add(bean);

					}

				}
			}
		} catch (Exception e) {
			logger.error("Exception Occured while fetching Srlm SHG Member By ShgGroupCode " + e);
		}
		return listSrlmShgMemberBean;
	}

	//Helper Method
	SULMBankBranchDetailsBean mapBankBranchDetailsObjectToBean(List<Object[]> result){

		SULMBankBranchDetailsBean bean = new SULMBankBranchDetailsBean();

		if (result != null && !result.isEmpty()) {

			Object[] o = result.get(0);  // first row only

			bean.setIfsc_Code((String) o[0]);
			bean.setBranchName((String) o[1]);
		}

		return bean;
	}

	/*
	 * @Override public List<WcdSHGMemberBean>
	 * fetchWcdSHGMemberByShgGroupCode(String shgGroupCode) { List<WcdSHGMemberBean>
	 * listSrlmShgMemberBean = new ArrayList<>(); try { if (shgGroupCode != null) {
	 * WcdSHG wcdshg = wchSHGRepository.findByShgGroupCode1(shgGroupCode);
	 * List<WcdSHGMember> listSrlmShgMember = wchSHGMemberRepository
	 * .findByShgGroupCode(wcdshg.getShgGroupCode()); if (listSrlmShgMemberBean !=
	 * null) { for (WcdSHGMember srlmShgMember : listSrlmShgMember) {
	 * listSrlmShgMemberBean.add(convertService.wcdShgMemberEntityToBean(
	 * srlmShgMember));
	 * 
	 * }
	 * 
	 * } } } catch (Exception e) { logger.
	 * error("Exception Occured while fetching Srlm SHG Member By ShgGroupCode " +
	 * e); } return listSrlmShgMemberBean; }
	 */

	/*
	 * @Override public List<SulmShgBeneficiaryDetailsBean>
	 * fetchSulmSHGMemberByShgGroupCode(String shgGroupCode) {
	 * List<SulmShgBeneficiaryDetailsBean> listSulmShgBeneficiaryDetailsBean = new
	 * ArrayList<>(); try { if (shgGroupCode != null) { List<SulmShgMemberLinkage>
	 * listSulmShgMemberLinkage = sulmLinkageRepository
	 * .findByShgGroupCode(shgGroupCode); if (listSulmShgMemberLinkage != null) {
	 * for (SulmShgMemberLinkage sulmShgMemberLinkage : listSulmShgMemberLinkage) {
	 * listSulmShgBeneficiaryDetailsBean
	 * .add(convertService.sulmShgBeneficiaryDetailsEntityToBean(
	 * sulmShgBeneficiaryRepository
	 * .findByBeneficiaryCode(sulmShgMemberLinkage.getBeneficiaryCode()))); } } } }
	 * catch (Exception e) { e.printStackTrace(); logger.
	 * error("Exception Occured while fetching Sulm SHG Member By ShgGroupCode " +
	 * e); } return listSulmShgBeneficiaryDetailsBean; }
	 */

	@Override
	public List<String> getAllSHGByNameOrCode(ProfileBean userProfileBean, String query, Long sessionId) {

		List<String> beanList = null;
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
					userProfileBean.getOffice().getSubDepartment(), userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = json.getAaData();

			if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
				// beanList = shgDAO.getSRLMSHGsByNameOrCode(userProfileBean,
				// DemographyBeanList,query) ;
			} else if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
				// beanList = shgDAO.getSULMSHGsByNameOrCode(userProfileBean,
				// DemographyBeanList,query) ;
			} else if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
				// beanList = shgDAO.getWCDSHGsByNameOrCode(userProfileBean,
				// DemographyBeanList,query) ;
			}
			beanList = shgDAO.getSHGsByNameOrCode(userProfileBean, DemographyBeanList, query, sessionId);
		} catch (Exception e) {
			logger.error(
					"Exception Occured while fetching SRLM SHGs Information inside getAllSHGByNameOrCode method:::: "
							+ e);
			logger.error(e.getMessage());
		}
		return beanList;
	}
///*****************************************************************************************************
/*	@Transactional
	@Override
	public String updateSHG(Map<String, String> requestMap, ProfileBean userProfileBean) {

		String shgCode = requestMap.get("shgCode");
		String approveRemark = requestMap.get("approveRemark");
		String decision = requestMap.get("decision");
		Long sessionId = 0L;
		if (requestMap.get("sessionId") != null)
			sessionId = Long.parseLong(requestMap.get("sessionId"));

		try {
			if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
				// update for SRLM
				SrlmSHG shg = srlmShgRepository.findByShgGroupCode(shgCode);
				if (shg.getBankAccountNo().length() < Constants.ACCOUNT_NO_MIN_LENGTH
						|| shg.getBankAccountNo() == null) {
					return "Please Provide Bank Information Before Approving SHG";
				}
				if (shg.getBankCode() != null) {
					SRLMBankDetails bank = SRLMBankDetailsRepository.findByBankCodeAndBranchCode(shg.getBankCode(),
							shg.getBankBranchCode());

					if (null != bank && null != bank.getIfscCode()) {
						char[] str = bank.getIfscCode().toCharArray();
						int count = 0;
						int num = 0;
						for (int i = 0; i < bank.getIfscCode().length(); i++) {
							if (Character.isLetter(str[i])) {
								count++;
							} else if (Character.isDigit(str[i])) {
								num++;
							}
						}
						if (count + num < Constants.IFSC_NO_MIN_LENGTH) {
							return "Please Provide  Bank Information Before Approving SHG";

						}
					} else {
						return "Invalid Bank Details or IFSC Code";
					}
				}
				shg.setApprovedBy(userProfileBean.getUser().getId());
				shg.setApprovedDate(new Date());
				shg.setIsApproved(decision);
				shg.setApproveRemark(approveRemark);
				srlmShgRepository.save(shg);
			} /*
				 * else if (userProfileBean != null &&
				 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
				 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) { WcdSHG wcd =
				 * wchSHGRepository.findByShgGroupCode(shgCode); if (wcd.getIfscCode() == null
				 * || wcd.getAccountNo() == null || wcd.getAccountNo().length() <
				 * Constants.ACCOUNT_NO_MIN_LENGTH) { return
				 * "Please Provide Bank Information Before Approving SHG"; } if
				 * (wcd.getIfscCode() != null && null != wcd.getIfscCode()) { char[] str =
				 * wcd.getIfscCode().toCharArray(); int count = 0; int num = 0; for (int i = 0;
				 * i < wcd.getIfscCode().length(); i++) { if (Character.isLetter(str[i])) {
				 * count++; } else if (Character.isDigit(str[i])) { num++; } } if (count + num <
				 * Constants.IFSC_NO_MIN_LENGTH) { return
				 * "Please Provide  Bank Information Before Approving SHG";
				 * 
				 * } } else {
				 * 
				 * return "Invalid Bank Details or IFSC Code";
				 * 
				 * }
				 * 
				 * wcd.setApprovedBy(userProfileBean.getUser().getId()); wcd.setApprovedDate(new
				 * Date()); wcd.setIsApproved(decision); wcd.setApproveRemark(approveRemark);
				 * wchSHGRepository.save(wcd); }
				 */
/*			if (sessionId > 0) {
				SHGStitchingConsent shgStitchingConsent = shgStitchingConsentRepository
						.findByShgGroupCodeAndSessionId(shgCode, sessionId);
				shgStitchingConsent.setApprovedBy(userProfileBean.getUser().getId());
				shgStitchingConsent.setApprovedDate(new Date());
				shgStitchingConsent.setIsApproved(decision);
				shgStitchingConsent.setApproveRemark(approveRemark);

				shgStitchingConsentRepository.save(shgStitchingConsent);
			}
		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM SHGs Information inisde updateSHG method :::: " + e);
			return Constants.DEFAULT_ERROR_RESPONSE;
		}
		return null;
	}*/
//*********************************************************************************************************
	//*****************************approval flow test********************************************************************
		@Transactional
		@Override
		public String updateSHG(Map<String, String> requestMap, ProfileBean userProfileBean) {

		    String shgCode = requestMap.get("shgCode");
		    String approveRemark = requestMap.get("approveRemark");
		    String decision = requestMap.get("decision");

		    try {
		        if (userProfileBean == null || userProfileBean.getOffice() == null) {
		            return "User session expired or office information missing.";
		        }

		        UserBean user = userProfileBean.getUser();
		        OfficeBean office = userProfileBean.getOffice();
		        DemographyBean demography = office.getDemography(); 
		        Long demographyTypeId = demography.getDemoGraphyTypeId(); 
		        Long userId = user.getId();
		        Timestamp now = new Timestamp(System.currentTimeMillis());

		        // 1️ Fetch SHG entities
		        SHGRegistrationDetails shg = shgRegistrationDetailsRepository.findByShgGroupCode(shgCode);
		        SrlmSHG srlmShg = srlmShgRepository.findByShgGroupCode(shgCode);

		        if (shg == null || srlmShg == null) {
		            return "SHG not found with code: " + shgCode;
		        }

		        // 2️ Determine approval flag - 0 is default, 1 is approved, 2 is reject
		        boolean isApproved = "Y".equalsIgnoreCase(decision);
		        Integer approvalFlag = isApproved ? 1 : 2;

		        //  Mapping: 6 = Block, 3 = District, 1 = State
		        if (demographyTypeId == 6L) { // Block
		            shg.setIsApprovedByBlock(approvalFlag);		            
		            shg.setApprovedByBlockUserId(userId.toString());
		            shg.setApprovedByBlockDate(now);
		            shg.setRemarkByBlock(approveRemark);

		        } else if (demographyTypeId == 3L) { // District
		            shg.setIsApprovedByDistrict(approvalFlag);
		            shg.setApprovedByDistrictUserId(userId.toString());
		            shg.setApprovedByDistrictDate(now);
		            shg.setRemarkByDistrict(approveRemark);

		        } else if (demographyTypeId == 1L) { // State
		            shg.setIsApprovedByState(approvalFlag);
		            shg.setApprovedByStateUserId(userId.toString());
		            shg.setApprovedByStateDate(now);
		            shg.setRemarkByState(approveRemark);
		        }

		        // 3️ Audit fields for SHGRegistrationDetails
		        shg.setModifiedBy(userId.toString());
		        shg.setModifiedDate(now);
		        shgRegistrationDetailsRepository.save(shg);

		        // Reject SMS at any level (block / district / state)
		        if (!isApproved) {
		            try {
		                String mobile = shg.getMobileNo();
		                String shgName = StringUtils.isNotBlank(shg.getShgGroupName())
		                        ? shg.getShgGroupName()
		                        : (StringUtils.isNotBlank(shg.getMobileHolderName())
		                                ? shg.getMobileHolderName()
		                                : (shgCode != null ? shgCode : ""));
		                String levelLabel = "Block";
		                if (demographyTypeId != null && demographyTypeId == 3L) {
		                    levelLabel = "District";
		                } else if (demographyTypeId != null && demographyTypeId == 1L) {
		                    levelLabel = "State";
		                }
		                if (StringUtils.isNotBlank(mobile)) {
		                    sendSmsMessageNotifications.sendSmsMessage(
		                            SmsEvent.SHG_REGISTRATION_REJECTED,
		                            "en",
		                            mobile,
		                            Arrays.asList(shgName, levelLabel));
		                }
		            } catch (Exception smsEx) {
		                logger.error("Failed to send SHG_REGISTRATION_REJECTED SMS for shgCode={}", shgCode, smsEx);
		            }
		        }

		        // 4️ If all three levels approved, update master is_approved = 'Y'
		        if (Integer.valueOf(1).equals(shg.getIsApprovedByBlock()) &&
		            Integer.valueOf(1).equals(shg.getIsApprovedByDistrict()) &&
		            Integer.valueOf(1).equals(shg.getIsApprovedByState())) {

		            srlmShg.setIsApproved("Y");
		            srlmShgRepository.save(srlmShg);
		        }

		        return null;

		    } catch (Exception e) {
		        logger.error("Exception Occurred while updating SHG: {}", e.getMessage(), e);
		        return "There was an error while updating the SHG: " + e.getMessage();
		    }
		}


		
		
	//*******************************************************************************************************************

	@Override
	public SrlmShgBean getSrlmSHGBean(String shgGroupCode) {

		SrlmShgBean srlmShgBean = null;
		int size = 0;
		SrlmSHG srlmShg = srlmShgRepository.findByShgGroupCode(shgGroupCode);
		if (srlmShg != null) {
			srlmShgBean = convertService.srlmShgEntityToBean(srlmShg);
			srlmShgBean.setListSrlmSHGMember(fetchSrlmSHGMemberByShgGroupCode(shgGroupCode));
			size = srlmShgBean.getListSrlmSHGMember().size();
			srlmShgBean.setSize(size);
		}

		return srlmShgBean;
	}

	@Override
	public SrlmShgBean getSrlmSHGBeanWithOutMember(String shgGroupCode) {

		SrlmShgBean srlmShgBean = null;
		int size = 0;
		SrlmSHG srlmShg = srlmShgRepository.findByShgGroupCode(shgGroupCode);
		if (srlmShg != null) {
			srlmShgBean = convertService.srlmShgEntityToBean(srlmShg); //
			srlmShgBean.setListSrlmSHGMember(fetchSrlmSHGMemberByShgGroupCode(shgGroupCode)); // size=
																								// srlmShgBean.getListSrlmSHGMember().size();
																								// //
			srlmShgBean.setSize(size);
		}

		return srlmShgBean;
	}



	/*
	 * @Override public SulmShgBean getSulmSHGBean(String shgGroupCode, Long
	 * sessionId) {
	 * 
	 * SulmShgBean sulmShgBean = null; int size = 0; SulmSHG sulmShg =
	 * sulmShgRepository.findByShgGroupCode(shgGroupCode); if (sulmShg != null) {
	 * SHGStitchingConsent shgStitchingConsent = shgStitchingConsentRepository
	 * .findByShgGroupCodeAndSessionId(shgGroupCode, sessionId); if
	 * (shgStitchingConsent != null) {
	 * sulmShg.setApprovedDate(shgStitchingConsent.getApprovedDate());
	 * sulmShg.setIsApproved(shgStitchingConsent.getIsApproved());
	 * sulmShg.setIsInterestedForStiching(shgStitchingConsent.
	 * getIsInterestedForStiching());
	 * sulmShg.setRequestDate(shgStitchingConsent.getRequestDate());
	 * sulmShg.setStichingCapacity(shgStitchingConsent.getStichingCapacity());
	 * sulmShg.setSessionId(shgStitchingConsent.getSessionId());
	 * sulmShg.setShgContactNo(shgStitchingConsent.getMobileNo());
	 * sulmShg.setNewShgContactNo(shgStitchingConsent.getNewMobileNo()); }
	 * 
	 * sulmShgBean = convertService.sulmShgEntityToBean(sulmShg); //
	 * sulmShgBean.setSulmShgBeneficiaryDetailsBeanList(
	 * fetchSulmSHGMemberByShgGroupCode(shgGroupCode)); //
	 * sulmShgBean.setIsData("Yes");
	 * sulmShgBean.setSulmShgBeneficiaryDetailsBeanList(
	 * fetchSulmSHGMemberByShgGroupCode(shgGroupCode)); size =
	 * sulmShgBean.getSulmShgBeneficiaryDetailsBeanList().size();
	 * sulmShgBean.setMemberSize(size); }
	 * 
	 * return sulmShgBean; }
	 */
	/*
	 * @Override public SulmShgBean getSulmSHGBeanWithOutMember(String shgGroupCode)
	 * {
	 * 
	 * SulmShgBean sulmShgBean = null; int size = 0; SulmSHG sulmShg =
	 * sulmShgRepository.findByShgGroupCode(shgGroupCode); if (sulmShg != null) {
	 * sulmShgBean = convertService.sulmShgEntityToBean(sulmShg); //
	 * sulmShgBean.setSulmShgBeneficiaryDetailsBeanList(
	 * fetchSulmSHGMemberByShgGroupCode(shgGroupCode)); //
	 * sulmShgBean.setIsData("Yes"); //
	 * sulmShgBean.setSulmShgBeneficiaryDetailsBeanList(
	 * fetchSulmSHGMemberByShgGroupCode(shgGroupCode)); // size=
	 * sulmShgBean.getSulmShgBeneficiaryDetailsBeanList().size(); //
	 * sulmShgBean.setMemberSize(size); }
	 * 
	 * return sulmShgBean; }
	 */
	/*
	 * @Override public WCDShgBean getWCDSHGBeanWithOutMember(String shgGroupCode) {
	 * 
	 * WCDShgBean wcdShgBean = null; int size = 0; WcdSHG wcdShg =
	 * wchSHGRepository.findByShgGroupCode1(shgGroupCode); if (wcdShg != null) {
	 * wcdShgBean = convertService.WCDShgEntityToBean(wcdShg); //
	 * wcdShgBean.setListWcdSHGMemberBean(fetchWcdSHGMemberByShgGroupCode(
	 * shgGroupCode)); // size= wcdShgBean.getListWcdSHGMemberBean().size(); //
	 * wcdShgBean.setMemberSize(size); }
	 * 
	 * return wcdShgBean; }
	 */

	/*
	 * @Override public WCDShgBean getWCDSHGBean(String shgGroupCode, Long
	 * sessionId) {
	 * 
	 * WCDShgBean wcdShgBean = null; int size = 0; WcdSHG wcdShg =
	 * wchSHGRepository.findByShgGroupCode1(shgGroupCode); if (wcdShg != null) {
	 * SHGStitchingConsent shgStitchingConsent = shgStitchingConsentRepository
	 * .findByShgGroupCodeAndSessionId(shgGroupCode, sessionId); if
	 * (shgStitchingConsent != null) {
	 * wcdShg.setApprovedDate(shgStitchingConsent.getApprovedDate());
	 * wcdShg.setIsApproved(shgStitchingConsent.getIsApproved());
	 * wcdShg.setIsInterestedForStiching(shgStitchingConsent.
	 * getIsInterestedForStiching());
	 * wcdShg.setRequestDate(shgStitchingConsent.getRequestDate());
	 * wcdShg.setStichingCapacity(shgStitchingConsent.getStichingCapacity());
	 * wcdShg.setSessionId(shgStitchingConsent.getSessionId());
	 * wcdShg.setShgContactNo(shgStitchingConsent.getMobileNo());
	 * wcdShg.setNewShgContactNo(shgStitchingConsent.getNewMobileNo()); }
	 * 
	 * wcdShgBean = convertService.WCDShgEntityToBean(wcdShg);
	 * wcdShgBean.setListWcdSHGMemberBean(fetchWcdSHGMemberByShgGroupCode(
	 * shgGroupCode)); size = wcdShgBean.getListWcdSHGMemberBean().size();
	 * wcdShgBean.setMemberSize(size); }
	 * 
	 * return wcdShgBean; }
	 */

	/*
	 * @Override public Map<String, String> getSrlmOrderDetailByGroupCode(String
	 * shgGroupCode) { //shgDAO.getSrlmOrderDetailByGroupCode(shgGroupCode); return
	 * shgDAO.getSrlmOrderDetailByGroupCode(shgGroupCode); }
	 *
	 * @Override public Map<String, String> getSulmOrderDetailByGroupCode(String
	 * shgGroupCode) { // TODO Auto-generated method stub return
	 * shgDAO.getSulmOrderDetailByGroupCode(shgGroupCode); }
	 */

	/*
	 * @Override public Map<String, String> getWCDOrderDetailByGroupCode(Long
	 * subDepartmentId, String shgGroupCode, Long sessionId) { // TODO
	 * Auto-generated method stub return
	 * shgDAO.getWCDOrderDetailByGroupCode(subDepartmentId, shgGroupCode,
	 * sessionId); }
	 */
	@Override
	public Map<String, String> fetchSHGRegisteredMobileNo(Long departmentId, String shgCode) {

		Map<String, String> responseMap = null;
		if (departmentId != null && shgCode != null) {
			DepartmentBean department = CommonData.getInstance().departmentBean.get(departmentId);
			if (department.getShortCode() != null
					&& department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
				responseMap = shgDAO.getSRLMMobileNoBySHGCode(shgCode);

			} else if (department.getShortCode() != null
					&& department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
				// responseMap = shgDAO.getSULMMobileNoBySHGCode(shgCode);
			}
		}
		return responseMap;
	}
//	 @Override
//	 public Map<String, String> fetchSHGData(Long departmentId, String shgCode, Long sessionId) {
//	     Map<String, String> responseMap = new HashMap<String, String>();
//	     if(departmentId!=null && shgCode!=null) {
//	         DepartmentBean department =CommonData.getInstance().departmentBean.get(departmentId);
//	         if( department.getShortCode()!= null && department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
//	             SrlmSHG srlmShg = srlmShgRepository.findByShgGroupCode(shgCode);
//
//	             if(srlmShg!=null) {
//			             responseMap.put("mobileNo", srlmShg.getMobileNo());
//			             responseMap.put("newMobileNo", srlmShg.getNewMobileNo());
//			             responseMap.put("shgOwnerName", srlmShg.getShgOwnerName());
//			             responseMap.put("shgOwnerDesignation", srlmShg.getShgOwnerDesignation());
//			             responseMap.put("isApproved", srlmShg.getIsApproved());
//			             if(StringUtils.isNotBlank(srlmShg.getMobileNo())) {
//
//		                     String tempMobileNumber  = "*******"+StringUtils.substring(srlmShg.getMobileNo(), 7);
//		                     responseMap.put("mobileExists", tempMobileNumber);
//
//		                 }
//	             }
//
//
//	         }else if( department.getShortCode()!= null && department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
//	             SulmSHG sulmShg = sulmShgRepository.findByShgGroupCode(shgCode);
//	             if(sulmShg!=null) {
//			             responseMap.put("newMobileNo", sulmShg.getNewShgContactNo());
//			             responseMap.put("mobileNo", sulmShg.getShgContactNo());
//			             responseMap.put("shgOwnerName", sulmShg.getShgOwnerName());
//			             responseMap.put("shgOwnerDesignation", sulmShg.getShgOwnerDesignation());
//			             responseMap.put("isApproved", sulmShg.getIsApproved());
//			             if(StringUtils.isNotBlank(sulmShg.getShgContactNo())) {
//
//		                     String tempMobileNumber  = "*******"+StringUtils.substring(sulmShg.getShgContactNo(), 7);
//		                     responseMap.put("mobileExists", tempMobileNumber);
//
//		                 }
//	             }
//
//	         }
//	         else if( department.getShortCode()!= null && department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
//	             WcdSHG sulmShg = wchSHGRepository.findByShgGroupCode1(shgCode);
//	             if(sulmShg!=null) {
//			             responseMap.put("newMobileNo", sulmShg.getNewShgContactNo());
//			             responseMap.put("mobileNo", sulmShg.getShgContactNo());
//			             responseMap.put("shgOwnerName", sulmShg.getShgOwnerName());
//			             responseMap.put("shgOwnerDesignation", sulmShg.getShgOwnerDesignation());
//			             responseMap.put("isApproved", sulmShg.getIsApproved());
//			             if(StringUtils.isNotBlank(sulmShg.getShgContactNo())) {
//
//		                     String tempMobileNumber  = "*******"+StringUtils.substring(sulmShg.getShgContactNo(), 7);
//		                     responseMap.put("mobileExists", tempMobileNumber);
//
//		                 }
//	             }
//
//	         }
//
//	     }
//	     return responseMap;
//	 }

	@Override
	public Map<String, String> fetchSHGData(Long departmentId, String shgCode, Long sessionId) {
		Map<String, String> responseMap = new HashMap<String, String>();
		if (departmentId != null && shgCode != null) {
			DepartmentBean department = CommonData.getInstance().departmentBean.get(departmentId);

			if (department.getShortCode() != null
					&& department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
				SrlmSHG srlmShg = srlmShgRepository.findByShgGroupCode(shgCode);
				responseMap.put("shgOwnerName", srlmShg.getShgOwnerName());
				responseMap.put("shgOwnerDesignation", srlmShg.getShgOwnerDesignation());

				SHGStitchingConsent shgStitchingConsent = shgStitchingConsentRepository
						.findByShgGroupCodeAndSessionId(shgCode, sessionId);
				responseMap.put("sessionId", sessionId.toString());
				if (shgStitchingConsent != null) {
					responseMap.put("mobileNo", shgStitchingConsent.getMobileNo());
					responseMap.put("newMobileNo", shgStitchingConsent.getNewMobileNo());
					responseMap.put("isApproved", shgStitchingConsent.getIsApproved());
					if (StringUtils.isNotBlank(shgStitchingConsent.getMobileNo())) {

						String tempMobileNumber = "*******"
								+ StringUtils.substring(shgStitchingConsent.getMobileNo(), 7);
						responseMap.put("mobileExists", tempMobileNumber);

					}
				}

			} /*
				 * else if (department.getShortCode() != null &&
				 * department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
				 * SulmSHG sulmShg = sulmShgRepository.findByShgGroupCode(shgCode);
				 * responseMap.put("shgOwnerName", sulmShg.getShgOwnerName());
				 * responseMap.put("shgOwnerDesignation", sulmShg.getShgOwnerDesignation());
				 * 
				 * SHGStitchingConsent shgStitchingConsent = shgStitchingConsentRepository
				 * .findByShgGroupCodeAndSessionId(shgCode, sessionId);
				 * responseMap.put("sessionId", sessionId.toString()); if (shgStitchingConsent
				 * != null) { responseMap.put("mobileNo", shgStitchingConsent.getMobileNo());
				 * responseMap.put("newMobileNo", shgStitchingConsent.getNewMobileNo());
				 * responseMap.put("isApproved", shgStitchingConsent.getIsApproved()); if
				 * (StringUtils.isNotBlank(shgStitchingConsent.getMobileNo())) {
				 * 
				 * String tempMobileNumber = "*******" +
				 * StringUtils.substring(shgStitchingConsent.getMobileNo(), 7);
				 * responseMap.put("mobileExists", tempMobileNumber);
				 * 
				 * } }
				 * 
				 * }
				 */
			/*
			 * else if (department.getShortCode() != null &&
			 * department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
			 * WcdSHG wcdShg = wchSHGRepository.findByShgGroupCode1(shgCode);
			 * responseMap.put("shgOwnerName", wcdShg.getShgOwnerName());
			 * responseMap.put("shgOwnerDesignation", wcdShg.getShgOwnerDesignation());
			 * 
			 * SHGStitchingConsent shgStitchingConsent = shgStitchingConsentRepository
			 * .findByShgGroupCodeAndSessionId(shgCode, sessionId);
			 * responseMap.put("sessionId", sessionId.toString()); if (shgStitchingConsent
			 * != null) { responseMap.put("mobileNo", shgStitchingConsent.getMobileNo());
			 * responseMap.put("newMobileNo", shgStitchingConsent.getNewMobileNo());
			 * responseMap.put("isApproved", shgStitchingConsent.getIsApproved()); if
			 * (StringUtils.isNotBlank(shgStitchingConsent.getMobileNo())) {
			 * 
			 * String tempMobileNumber = "*******" +
			 * StringUtils.substring(shgStitchingConsent.getMobileNo(), 7);
			 * responseMap.put("mobileExists", tempMobileNumber);
			 * 
			 * } }
			 * 
			 * }
			 */

		}
		return responseMap;
	}

//    @Override
//    public ShgBean fetchExistingShgMobile(Long departmentId, String shgCode, String newMobileNumber) {
//        logger.info("Calling fetch SHG Menthod with departmentId= "+departmentId+"And shgGroupCode= "+shgCode);
//
//        ShgBean shgBean = new ShgBean();
//
//        boolean validFlag = true;
//        DepartmentBean department =CommonData.getInstance().departmentBean.get(departmentId);
//
//        if( department.getShortCode()!= null && department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
//
//            // SrlmShgBean srlmShgBean = getSrlmSHGBean(shgCode);
//
//            String sql = "select count(1) as cnt from "+Constants.tbl_srlm_shg_master+" where  shg_group_code !='"+shgCode+"' and (new_mobile_no ='"+newMobileNumber+"' or mobile_no ='" +newMobileNumber+"')";
//
//            int count = 0;
//
//            count = commonDAO.getCountTblDataWithSqlForUpdate(sql);
//            if(count>0) {
//                validFlag = false;
//
//            }
//
//
//        } else if( department.getShortCode()!= null && department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
//            String sql = "select count(1) as cnt from "+Constants.tbl_sulm_shg_master+" where  shg_group_code !='"+shgCode+"' and (shg_contact_no ='"+newMobileNumber+"' or new_shg_contact_no ='" +newMobileNumber+"')";
//
//            int count = 0;
//
//            count = commonDAO.getCountTblDataWithSqlForUpdate(sql);
//            if(count>0) {
//                validFlag = false;
//
//            }
//
//
//
//        }
//        else if( department.getShortCode()!= null && department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
//            String sql = "select count(1) as cnt from "+Constants.tbl_wcd_shg_master+" where  (shg_group_code !='"+shgCode+"' and shg_contact_no !='"+shgCode+"' ) and (shg_contact_no ='"+newMobileNumber+"' or new_shg_contact_no ='" +newMobileNumber+"')";
//
//            int count = 0;
//
//            count = commonDAO.getCountTblDataWithSqlForUpdate(sql);
//            if(count>0) {
//                validFlag = false;
//
//            }
//
//
//
//        }
//
//        shgBean.setShgMobileValid(validFlag);
//
//        return shgBean;
//    }

	@Override
	public ShgBean fetchExistingShgMobile(Long departmentId, String shgCode, String newMobileNumber, Long sessionId) {
		logger.info("Calling fetch SHG Menthod with departmentId= " + departmentId + "And shgGroupCode= " + shgCode
				+ "And sessionId= " + sessionId);

		ShgBean shgBean = new ShgBean();

		boolean validFlag = true;
		DepartmentBean department = CommonData.getInstance().departmentBean.get(departmentId);

		String sql = "select count(1) as cnt from " + Constants.tbl_shg_stitching_consent + " where  shg_group_code !='"
				+ shgCode + "' and shg_group_code =" + sessionId + " and (new_mobile_no ='" + newMobileNumber
				+ "' or mobile_no ='" + newMobileNumber + "')";

		int count = 0;

		count = commonDAO.getCountTblDataWithSqlForUpdate(sql);
		if (count > 0) {
			validFlag = false;
		}

		shgBean.setShgMobileValid(validFlag);

		return shgBean;
	}

	/*
	 * @Override public SulmSHG fetchSulmShgByMobile(String mobile) {
	 * 
	 * if (StringUtils.isNotBlank(mobile)) {
	 * 
	 * }
	 * 
	 * return null; }
	 */

	@Override
	public void updateShgData(Long departmentId, String shgCode, String newMobileNumber, String shgOwnerName,
			String shgOwnerDesignation) {
		logger.info("Calling updateShgData with departmentId= " + departmentId + "And shgGroupCode= " + shgCode);

		DepartmentBean department = CommonData.getInstance().departmentBean.get(departmentId);

		if (department.getShortCode() != null
				&& department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {

			SrlmSHG srlmShg = srlmShgRepository.findByShgGroupCode(shgCode);
			srlmShg.setNewMobileNo(newMobileNumber);
			srlmShg.setShgOwnerName(shgOwnerName);
			srlmShg.setShgOwnerDesignation(shgOwnerDesignation);
			srlmShgRepository.save(srlmShg);

		} /*
			 * else if (department.getShortCode() != null &&
			 * department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
			 * 
			 * SulmSHG sulmShg = sulmShgRepository.findByShgGroupCode(shgCode);
			 * sulmShg.setNewShgContactNo(newMobileNumber);
			 * sulmShg.setShgOwnerName(shgOwnerName);
			 * sulmShg.setShgOwnerDesignation(shgOwnerDesignation);
			 * sulmShgRepository.save(sulmShg);
			 * 
			 * }
			 */

	}
//@Override
//	public SulmShgBean getSULMSHGsInformationEdit(String shgCode) {
//
//    	SulmShgBean sulmShgBean =null;
//		try {
//			SulmSHG sulmSHg=sulmShgRepository.findByShgGroupCode(shgCode);
//		}catch (Exception e) {
//			e.printStackTrace();
//			logger.error("Exception Occured while fetching Merchant List " + e);
//		}
//	return sulmShgBean;
//	}

	/*
	 * @Override
	 * 
	 * @Transactional(rollbackOn = Exception.class) public String
	 * updateShgProfileData(SulmShgBean bean) {
	 * logger.info("Calling updateSHG Menthod with ShgBean= ");
	 * 
	 * if (bean != null) { try { SulmSHG entity =
	 * sulmShgRepository.findOne(bean.getId()); if (entity != null) {
	 * entity.setShgOwnerName((bean.getShgOwnerName()));
	 * entity.setShgOwnerDesignation(bean.getShgOwnerDesignation());
	 * entity.setShgName(bean.getShgName());
	 * entity.setShgGroupCode(bean.getShgGroupCode());
	 * entity.setShgContactNo(bean.getShgContactNo());
	 * entity.setNewShgContactNo(bean.getNewMobileNo());
	 * entity.setShgAddress(bean.getShgAddress()); if (bean.getBankCodeN() != null
	 * && bean.getChangeBank() == 3) { entity.setBankCode(bean.getBankCodeN());
	 * entity.setBranchCode(bean.getBranchCodeN());
	 * entity.setShgAccountNo(bean.getShgAccountNoNew()); }
	 * entity.setStichingCapacity(bean.getStichingCapacity());
	 * entity.setPerMemberCapacity(bean.getPerMemberCapacity());
	 * entity.setIsInterestedForStiching(bean.getIsInterestedForStiching());
	 * entity.setDistrictDemographyId(bean.getChangeDistrict());
	 * entity.setLocalbodyDemographyId(bean.getChangeLocalBody());
	 * entity.setDemographyid(bean.getChangeLocalBody());
	 * sulmShgRepository.save(entity); } } catch (Exception e) {
	 * logger.error(Constants.ERROR_SAVING_DATA, e); return
	 * Constants.DEFAULT_ERROR_RESPONSE; } }
	 * 
	 * return null; }
	 */

	@Override
	@Transactional(rollbackOn = Exception.class)
	public String updateSRLMShgProfileData(SrlmShgBean bean, ProfileBean userProfileBean) {
		logger.info("Calling updateSHG Menthod with ShgBean= ");

		if (bean != null) {
			try {
				if (StringUtils.isNotBlank(bean.getIfscCodeN())) {
					List<SRLMBankDetails> srlmBankDetails = SRLMBankDetailsRepository
							.findByIfscCode(bean.getIfscCodeN());
					if (srlmBankDetails.size() <= 0) {
						return "Please Enter Valid IFSC Code";
					}
				}
				if (bean.getListSrlmSHGMember() != null) {

					for (SrlmSHGMemberBean bean1 : bean.getListSrlmSHGMember()) {
						SrlmShgMember shgMember = srlmShgMemberRepository.findByShgMemberCode(bean1.getShgMemberCode());
						shgMember.setIsTrainingCompleted(bean1.getIsTrainingCompleted());
						shgMember.setIsMemberCapableOfStitching(bean1.getIsMemberCapableOfStitching());

						srlmShgMemberRepository.save(shgMember);
					}
				}
				Optional<SrlmSHG> o = srlmShgRepository.findById(bean.getId());
				if (o.isPresent()) {
					SrlmSHG entity = o.get();
					entity.setShgOwnerName((bean.getShgOwnerName()));
					entity.setShgOwnerDesignation(bean.getShgOwnerDesignation());
					entity.setGroupName(bean.getGroupName());
					entity.setShgGroupCode(bean.getShgGroupCode());
					entity.setMobileNo(bean.getMobileNo());
					entity.setNewMobileNo(bean.getNewMobileNo());
					// entity.setShgAddress(bean.getShgAddress());
					if (bean.getBankCodeN() != null && bean.getChangeBank() == 3) {
						entity.setBankCode(bean.getBankCodeN());
						entity.setBankBranchCode(bean.getBranchCodeN());
						entity.setBankAccountNo(bean.getShgAccountNoNew());
					}
					entity.setStichingCapacity(bean.getStichingCapacity());
					entity.setPerMemberCapacity(bean.getPerMemberCapacity());
					entity.setIsInterestedForStiching(bean.getIsInterestedForStiching());
					entity.setBlockDemographyId(bean.getChangeBlock());
					entity.setDistrictDemographyId(bean.getChangeDistrict());
					entity.setDemographyid(bean.getChangeBlock());
					// entity.setPayVendorId(bean.getPayVendorId());
					srlmShgRepository.save(entity);
				}
			} catch (Exception e) {
				logger.error(Constants.ERROR_SAVING_DATA, e);
				return Constants.DEFAULT_ERROR_RESPONSE;
			}
		}

		return null;
	}

	
//*********************************************************************************************
	/*
	 * @Override
	 * 
	 * @Transactional(rollbackOn = Exception.class) public String
	 * updateWCDShgProfileData(WCDShgBean bean) {
	 * logger.info("Calling updateSHG Menthod with ShgBean= ");
	 * 
	 * if (bean != null) { try { WcdSHG entity =
	 * wcdShgRepository.findOne(bean.getId()); if (entity != null) {
	 * 
	 * entity.setShgName(bean.getShgName());
	 * entity.setShgContactNo(bean.getShgContactNo());
	 * entity.setShgOwnerName(bean.getShgOwnerName());
	 * entity.setShgOwnerDesignation(bean.getShgOwnerDesignation());
	 * entity.setUnionName(bean.getUnionName());
	 * entity.setSanghMitraName(bean.getSanghMitraName());
	 * entity.setSanghMitraContactNo(bean.getSanghMitraContactNo());
	 * entity.setUnionDesignation(bean.getUnionDesignation());
	 * entity.setUnionAuthPerson(bean.getUnionAuthPerson());
	 * entity.setUnionAuthMobile(bean.getUnionAuthMobile()); LocationBean location =
	 * SUPUtil
	 * .getLocationParentDemography(bean.getLocation().getVillage().getDemoGraphyId(
	 * )); entity.setStateDemographyId( (null != location.getState()) ?
	 * location.getState().getDemoGraphyId() : 0); entity.setDistrictDemographyId(
	 * (null != location.getDistrict()) ? location.getDistrict().getDemoGraphyId() :
	 * 0); entity.setLocalbodyDemographyId( (null != location.getLocalBody()) ?
	 * location.getLocalBody().getDemoGraphyId() : 0); entity.setBlockDemographyId(
	 * (null != location.getBlock()) ? location.getBlock().getDemoGraphyId() : 0);
	 * entity.setPanchayatDemographyId( (null != location.getPanchayat()) ?
	 * location.getPanchayat().getDemoGraphyId() : 0);
	 * entity.setVillageDemographyId( (null != location.getVillage()) ?
	 * location.getVillage().getDemoGraphyId() : 0); entity.setDemographyid( (null
	 * != location.getVillage()) ? location.getVillage().getDemoGraphyId() : 0);
	 * entity.setShgAddress(bean.getShgContactNo()); if (bean.getBankNameN() != null
	 * && bean.getChangeBank() == 3) { WcdSHG wcdShg =
	 * wcdShgRepository.findByAccountNoAndIfscCode(bean.getShgAccountNoNew(),
	 * bean.getIfscNameNew());
	 * 
	 * if (wcdShg != null && wcdShg.getShgGroupCode() != null) { if
	 * (!StringUtils.equals(bean.getShgGroupCode(), wcdShg.getShgGroupCode())) {
	 * return "Bank Account is already registered with other SHG"; } }
	 * entity.setBankName(bean.getBankNameN());
	 * entity.setBranchName(bean.getBranchNameN());
	 * entity.setAccountNo(bean.getShgAccountNoNew());
	 * entity.setIfscCode(bean.getIfscNameNew()); }
	 * entity.setStichingCapacity(bean.getStichingCapacity());
	 * entity.setPerMemberCapacity(bean.getPerMemberCapacity());
	 * entity.setIsInterestedForStiching(bean.getIsInterestedForStiching());
	 * wcdShgRepository.save(entity); if (bean.getAddMember() == 5) { int index =
	 * bean.getListWcdSHGMemberBean().size(); for (WcdSHGMemberBean bean1 :
	 * bean.getListWcdSHGMemberBeanEdit()) { index++; int a =
	 * bean.getListWcdSHGMemberBean().size(); // Into WEB_REG_PT_PERSON_DTLS table
	 * WcdSHGMember wcdSHGMember = new WcdSHGMember();
	 * wcdSHGMember.setShgGroupCode(entity.getShgGroupCode());
	 * wcdSHGMember.setShgMemberCode(entity.getShgGroupCode() + "-" + index);
	 * wcdSHGMember.setMemberName(bean1.getMemberName());
	 * wcdSHGMember.setMemberMobile(bean1.getMemberMobile());
	 * wcdSHGMember.setDob(SUPUtil.convertDateToStringWithFormat(bean1.getMemberdob(
	 * ), Constants.MYSQL_DATE_FORMAT));
	 * wcdSHGMember.setShgJoiningDate(SUPUtil.convertDateToStringWithFormat(
	 * bean1.getShgJoiningDate(), Constants.MYSQL_DATE_FORMAT));
	 * wcdSHGMember.setGender(bean1.getGender());
	 * wcdSHGMember.setEducation(bean1.getEducation()); // ptRegPersonDetail =
	 * addWCDShgMemberDetails(bean1, bean, ptRegPersonDetail);
	 * wchSHGMemberRepository.save(wcdSHGMember); } } } } catch (Exception e) {
	 * logger.error(Constants.ERROR_SAVING_DATA, e); return
	 * Constants.DEFAULT_ERROR_RESPONSE; } }
	 * 
	 * return null; }
	 */
	@Override
	public String fetchShgLocationByShgType(LocationBean location, String shgType, String shgAddress) {
		String shgLocation = Constants.EMPTY_STRING;
		if (null != location && StringUtils.isNotBlank(shgType)) {

			if (StringUtils.equals(shgType, Constants.DEPARTMENT_CODE_SULM)
					|| StringUtils.equals(shgType, Constants.DEPARTMENT_CODE_WCD)) {
				if (StringUtils.isNotBlank(shgAddress)) {
					shgLocation = shgAddress + Constants.COMMA;
				}
			}

			if (StringUtils.equals(shgType, Constants.DEPARTMENT_CODE_SULM)) {
				if (null != location.getLocalBody()
						&& StringUtils.isNotBlank(location.getLocalBody().getDemoGraphyNameEnglish())) {
					shgLocation = shgLocation + location.getLocalBody().getDemoGraphyNameEnglish() + Constants.COMMA;
				}
			}

			if (StringUtils.equals(shgType, Constants.DEPARTMENT_CODE_SRLM)) {
				if (null != location.getBlock()
						&& StringUtils.isNotBlank(location.getBlock().getDemoGraphyNameEnglish())) {
					shgLocation = shgLocation + location.getBlock().getDemoGraphyNameEnglish() + Constants.COMMA;
				}
			}

			if (null != location.getDistrict()
					&& StringUtils.isNotBlank(location.getDistrict().getDemoGraphyNameEnglish())) {
				shgLocation = shgLocation + location.getDistrict().getDemoGraphyNameEnglish() + Constants.COMMA;
			}

			if (null != location.getState() && StringUtils.isNotBlank(location.getState().getDemoGraphyNameEnglish())) {
				shgLocation = shgLocation + location.getState().getDemoGraphyNameEnglish();
			}
		}
		return shgLocation;
	}

	/*
	 * @Transactional
	 * 
	 * @Override public String addWCDShg(WCDShgBean bean, ProfileBean
	 * userProfileBean) { try { WcdSHG entity =
	 * convertService.convertWcdBeanToEntity(bean); if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) { // update for SRLM
	 * 
	 * // entity.setApprovedBy(userProfileBean.getUser().getId()); //
	 * entity.setApprovedDate(new Date()); entity.setOnboardingDate(new Date());
	 * entity.setRequestDate(new Date()); entity.setIsApproved("N"); //
	 * if(bean.getIsInterestedForStiching()==0) { // entity.setIsApproved("N"); // }
	 * // if(bean.getIsInterestedForStiching()==1) { // entity.setIsApproved("Y");
	 * // } entity.setApproveRemark(null); } wchSHGRepository.save(entity); if
	 * (bean.getListWcdSHGMemberBean() != null &&
	 * bean.getListWcdSHGMemberBean().size() > 0) { int index = 0; for
	 * (WcdSHGMemberBean bean1 : bean.getListWcdSHGMemberBean()) { index++; // Into
	 * WEB_REG_PT_PERSON_DTLS table WcdSHGMember wcdSHGMember = new WcdSHGMember();
	 * wcdSHGMember.setShgGroupCode(entity.getShgGroupCode());
	 * wcdSHGMember.setShgMemberCode(entity.getShgGroupCode() + "-" + index);
	 * wcdSHGMember.setMemberName(bean1.getMemberName());
	 * wcdSHGMember.setMemberMobile(bean1.getMemberMobile()); wcdSHGMember.setDob(
	 * SUPUtil.convertDateToStringWithFormat(bean1.getMemberdob(),
	 * Constants.MYSQL_DATE_FORMAT));
	 * wcdSHGMember.setShgJoiningDate(SUPUtil.convertDateToStringWithFormat(bean1.
	 * getShgJoiningDate(), Constants.MYSQL_DATE_FORMAT));
	 * wcdSHGMember.setGender(bean1.getGender());
	 * wcdSHGMember.setEducation(bean1.getEducation()); // ptRegPersonDetail =
	 * addWCDShgMemberDetails(bean1 , bean,ptRegPersonDetail ) ;
	 * wchSHGMemberRepository.save(wcdSHGMember); } } String message =
	 * " मध्य प्रदेश महिला एवं वित्त विकास निगम द्वारा पूर्व में संचालित तेजस्विनी कार्यक्रम के अंतर्गत पंजीकृत स्व सहायता समूह को स्व सहायता पोर्टल पर नामांकित किया गया है! "
	 * + "आपका समूह कोड -" + entity.getShgGroupCode() + " हैं !" +
	 * "अगर आप गणवेश सिलाई हेतु अपने समूह की सहमती प्रदान करना चाहती हैं तो कृपया दी गयी लिंक |http://shgjivika.gov.in| पर अपने  समूह कोड अथवा मोबाइल नंबर से पंजीयन करें|"
	 * ;
	 * 
	 * notificationService.sendAddWCDUserNotification(entity.getShgContactNo(),
	 * message); return null; } catch (Exception e) {
	 * logger.error("An exception occurred.", e); return
	 * Constants.DEFAULT_ERROR_RESPONSE; }
	 * 
	 * }
	 */
	/*
	 * public WcdSHGMember addWCDShgMemberDetails(WcdSHGMemberBean wcdSHGMemberBean,
	 * WCDShgBean bean ,WcdSHGMember entity ) { try {
	 * if(bean.getListWcdSHGMemberBean()!=null) {
	 * entity.setMemberName(wcdSHGMemberBean.getMemberName());
	 * entity.setMemberMobile(wcdSHGMemberBean.getMemberMobile());
	 * entity.setDob(wcdSHGMemberBean.getMemberdob());
	 * entity.setGender(wcdSHGMemberBean.getGender());
	 * entity.setEducation(wcdSHGMemberBean.getEducation()); } } catch (Exception e)
	 * { logger.error("An exception occurred.", e); } return entity; }
	 */

//	public String fetchMemberCode() {
//		WcdShgMemberCount memberCount = wcdShgMemberCountRepository.findOne(1L);
//		if (memberCount == null) {
//			memberCount = new WcdShgMemberCount(1L, 0L);
//			wcdShgMemberCountRepository.save(memberCount);
//		}
//		long count = memberCount.getLastCount() + 1;
//		return count + "";
//	}

	@Override
	public SrlmPgBean getSrlmPgBean(String pgGroupCode) {
		PGMasterEntity pGMasterEntity = srlmPgRepository.findByPgGroupCode(pgGroupCode);
		SrlmPgBean srlmPgBean = null;
		if (pGMasterEntity != null) {
			srlmPgBean = convertService.convertPgMasterEntityToSrlmPgBean(pGMasterEntity);
//			srlmPgBean.setListSrlmPgMember(fetchSrlmPgMemberByPgGroupCode(pgGroupCode));
//			srlmPgBean.setSize(srlmPgBean.getListSrlmPgMember().size());
		}
		return srlmPgBean;
	}

	@Override
	public SrlmFpoBean getSrlmFpoBean(String fpoGroupCode) {
		FPOMasterEntity fPOMasterEntity = srlmFpoRepository.findByFpoGroupCode(fpoGroupCode);
		SrlmFpoBean srlmFpoBean = null;
		if (fPOMasterEntity != null) {
			srlmFpoBean = convertService.convertFpoMasterEntityToSrlmFpoBean(fPOMasterEntity);
//			srlmPgBean.setListSrlmPgMember(fetchSrlmPgMemberByPgGroupCode(pgGroupCode));
//			srlmPgBean.setSize(srlmPgBean.getListSrlmPgMember().size());
		}
		return srlmFpoBean;
	}

	@Transactional
	@Override
	public String addSrlmShg(SrlmShgBean bean, ProfileBean userProfileBean) {
		logger.info("Calling addSHG Menthod= ");

		if (bean != null) {
			try {
				if (StringUtils.isNotBlank(bean.getIfscCodeN())) {
					List<SRLMBankDetails> srlmBankDetails = SRLMBankDetailsRepository
							.findByIfscCode(bean.getIfscCodeN());
					if (srlmBankDetails.size() <= 0) {
						return "Please Enter Valid IFSC Code";
					}
				}
				SrlmSHG entity = new SrlmSHG();

				entity.setShgOwnerName(bean.getShgOwnerName());
				entity.setShgOwnerDesignation(bean.getShgOwnerDesignation());
				entity.setGroupName(bean.getGroupName());
				entity.setShgGroupCode(bean.getShgGroupCode());
				entity.setMobileNo(bean.getMobileNo());
				entity.setNewMobileNo(bean.getNewMobileNo());
				if (bean.getBankCodeN() != null) {
					entity.setBankCode(bean.getBankCodeN());
					entity.setBankBranchCode(bean.getBranchCodeN());
					entity.setBankAccountNo(bean.getShgAccountNoNew());
				}
				entity.setStichingCapacity(bean.getStichingCapacity());
				entity.setPerMemberCapacity(bean.getPerMemberCapacity());
				entity.setIsInterestedForStiching(bean.getIsInterestedForStiching());

				LocationBean location = SUPUtil
						.getLocationParentDemography(bean.getLocation().getBlock().getDemoGraphyId());
				entity.setStateDemographyId((null != location.getState()) ? location.getState().getDemoGraphyId() : 0);
				entity.setDistrictDemographyId(
						(null != location.getDistrict()) ? location.getDistrict().getDemoGraphyId() : 0);
				entity.setBlockDemographyId((null != location.getBlock()) ? location.getBlock().getDemoGraphyId() : 0);
				entity.setDemographyid((null != location.getBlock()) ? location.getBlock().getDemoGraphyId() : 0);

				entity.setGroupFormationDate(bean.getStrgroupFormationDate());
				entity.setMeetingFrequency("W");
				entity.setShgActive("Y");
				entity.setCompStatus("Y");
				entity.setIsApproved("N");
				entity = srlmShgRepository.save(entity);

				if (bean.getListSrlmSHGMember() != null) {

					for (SrlmSHGMemberBean bean1 : bean.getListSrlmSHGMember()) {
						SrlmShgMember shgMember = new SrlmShgMember();
						shgMember.setDob(bean1.getDob());
						shgMember.setEducation(bean1.getEducation());
						shgMember.setGender(bean1.getGender());
						shgMember.setMemberName(bean1.getMemberName());
						shgMember.setBelongingName(bean1.getMemberName());
						shgMember.setShgGroupCode(entity.getShgGroupCode());
						shgMember.setShgJoiningDate(bean1.getShgJoiningDate());
						shgMember.setSocialCategory(bean1.getSocialCategory());
						shgMember.setLeader(bean1.getLeader());
						shgMember.setShgMemberCode(bean1.getShgMemberCode());
						srlmShgMemberRepository.save(shgMember);
					}
				}
				// String message = " मध्य प्रदेश महिला एवं वित्त विकास निगम द्वारा पूर्व में
				// संचालित तेजस्विनी कार्यक्रम के अंतर्गत पंजीकृत स्व सहायता समूह को स्व सहायता
				// पोर्टल पर नामांकित किया गया है! "
				// + "आपका समूह कोड -" + entity.getShgGroupCode() + " हैं !"
				// + "अगर आप गणवेश सिलाई हेतु अपने समूह की सहमती प्रदान करना चाहती हैं तो कृपया
				// दी गयी लिंक |http://shgjivika.gov.in| पर अपने समूह कोड अथवा मोबाइल नंबर से
				// पंजीयन करें|";
				// notificationService.sendAddWCDUserNotification(entity.getMobileNo(),
				// message);
				return null;
			} catch (Exception e) {
				logger.error(Constants.ERROR_SAVING_DATA, e);
				return Constants.DEFAULT_ERROR_RESPONSE;
			}
		} else {
			return "Some fields are missing";
		}
	}

	@Override
	public String validateSrlmShgGroupCode(String shgGroupCode) {
		boolean validFlag = true;
		String validStr = null;
		try {
			if (shgGroupCode != null) {

				// SrlmShgBean srlmShgBean = getSrlmSHGBean(shgCode);

				String sql = "select count(1) as cnt from " + Constants.tbl_srlm_shg_master
						+ " where  shg_group_code ='" + shgGroupCode + "' ";

				int count = 0;

				count = commonDAO.getCountTblDataWithSqlForUpdate(sql);
				if (count > 0) {
					validFlag = false;
				}
			}

			if (!validFlag) {
				validStr = "SHG Group Code already exist.";
			}
		} catch (Exception e) {
			return Constants.DEFAULT_ERROR_RESPONSE;
		}
		return validStr;
	}

	@Override
	public String validateSrlmShgMemberGroupCode(String shgMemberGroupCode) {
		boolean validFlag = true;
		String validStr = null;
		try {
			if (shgMemberGroupCode != null) {

				// SrlmShgBean srlmShgBean = getSrlmSHGBean(shgCode);

				String sql = "select count(1) as cnt from " + Constants.tbl_srlm_shg_member
						+ " where  shg_member_code ='" + shgMemberGroupCode + "' ";

				int count = 0;

				count = commonDAO.getCountTblDataWithSqlForUpdate(sql);
				if (count > 0) {
					validFlag = false;
				}
			}

			if (!validFlag) {
				validStr = "SHG Member Code already exist.";
			}
		} catch (Exception e) {
			return Constants.DEFAULT_ERROR_RESPONSE;
		}
		return validStr;
	}

	@Transactional
	@Override
	public String addSrlmPg(SrlmPgBean bean, ProfileBean userProfileBean) {
		logger.info("Calling add/edit PG Menthod= ");

		if (bean != null) {
			try {
				PGMasterEntity entity = srlmPgRepository.findByPgGroupCode(bean.getPgGroupCode());
				if (entity != null) {

				} else {
					entity = new PGMasterEntity();
					entity.setPgGroupCode(bean.getPgGroupCode());
				}

				entity.setPgName(bean.getPgName());

				entity.setPgContactNo(bean.getPgContactNo());

				LocationBean location = SUPUtil
						.getLocationParentDemography(bean.getLocation().getVillage().getDemoGraphyId());
				entity.setStateDemographyId((null != location.getState()) ? location.getState().getDemoGraphyId() : 0);
				entity.setDistrictDemographyId(
						(null != location.getDistrict()) ? location.getDistrict().getDemoGraphyId() : 0);
				entity.setBlockDemographyId((null != location.getBlock()) ? location.getBlock().getDemoGraphyId() : 0);
				entity.setVillageDemographyId(
						(null != location.getVillage()) ? location.getVillage().getDemoGraphyId() : 0);
				entity.setDemographyid((null != location.getVillage()) ? location.getVillage().getDemoGraphyId() : 0);
				// entity.setStateDemographyId(Constants.DEMOGRAPHY_TYPEID_STATE);
				entity.setPgActive("Y");
				entity.setIsApproved("Y");
				entity.setApprovedBy(userProfileBean.getUser().getId());
				entity.setApprovedDate(new Date());
				entity = srlmPgRepository.save(entity);
				return null;
			} catch (Exception e) {
				logger.error(Constants.ERROR_SAVING_DATA, e);
				return Constants.DEFAULT_ERROR_RESPONSE;
			}
		} else {
			return "Some fields are missing";
		}
	}

	@Override
	public String validateSrlmPgGroupCode(String pgGroupCode) {
		boolean validFlag = true;
		String validStr = null;
		try {
			if (pgGroupCode != null) {

				// SrlmShgBean srlmShgBean = getSrlmSHGBean(shgCode);

				String sql = "select count(1) as cnt from " + Constants.tbl_pg_master + " where  pg_group_code ='"
						+ pgGroupCode + "' ";

				int count = 0;

				count = commonDAO.getCountTblDataWithSqlForUpdate(sql);
				if (count > 0) {
					validFlag = false;
				}
			}

			if (!validFlag) {
				validStr = "PG Group Code already exist.";
			}
		} catch (Exception e) {
			return Constants.DEFAULT_ERROR_RESPONSE;
		}
		return validStr;
	}

	@Override
	public List<SrlmPgBean> getSRLMPGsInformation(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<SrlmPgBean> beanList = new ArrayList<>();
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
			// userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// .getAaData();
			beanList = shgDAO.getSRLMPGsInformation(pageable, userProfileBean, DemographyBeanList, requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM PGs Information :::" + e);
		}
		return beanList;
	}

	@Override
	public int getSRLMPGsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		int rowCounts = 0;
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json =
			// demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
			rowCounts = shgDAO.getSRLMPGsInformationCounts(pageable, userProfileBean, DemographyBeanList, requestMap);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching Merchant List " + e);
		}
		return rowCounts;
	}

	@Transactional
	@Override
	public String addSrlmFpo(SrlmFpoBean bean, ProfileBean userProfileBean) {
		logger.info("Calling addFpo Menthod= ");

		if (bean != null) {
			try {
				FPOMasterEntity entity = srlmFpoRepository.findByFpoGroupCode(bean.getFpoGroupCode());
				if (entity != null) {

				} else {
					entity = new FPOMasterEntity();
					entity.setFpoGroupCode(bean.getFpoGroupCode());
				}

				entity.setFpo(bean.getFpoName());
				entity.setFpoContactNo(bean.getFpoContactNo());

				LocationBean location = SUPUtil
						.getLocationParentDemography(bean.getLocation().getBlock().getDemoGraphyId());
				entity.setStateDemographyId((null != location.getState()) ? location.getState().getDemoGraphyId() : 0);
				entity.setDistrictDemographyId(
						(null != location.getDistrict()) ? location.getDistrict().getDemoGraphyId() : 0);
				entity.setBlockDemographyId((null != location.getBlock()) ? location.getBlock().getDemoGraphyId() : 0);
				entity.setDemographyid((null != location.getVillage()) ? location.getVillage().getDemoGraphyId() : 0);
				entity.setDemographyid((null != location.getBlock()) ? location.getBlock().getDemoGraphyId() : 0);
				// entity.setStateDemographyId(Constants.DEMOGRAPHY_TYPEID_STATE);
				entity.setFpoActive("Y");
				entity.setIsApproved("Y");
				entity.setApprovedBy(userProfileBean.getUser().getId());
				entity.setApprovedDate(new Date());
				entity = srlmFpoRepository.save(entity);
				return null;
			} catch (Exception e) {
				logger.error(Constants.ERROR_SAVING_DATA, e);
				return Constants.DEFAULT_ERROR_RESPONSE;
			}
		} else {
			return "Some fields are missing";
		}
	}

	@Override
	public String validateSrlmFpoGroupCode(String fpoGroupCode) {
		boolean validFlag = true;
		String validStr = null;
		try {
			if (fpoGroupCode != null) {

				// SrlmShgBean srlmShgBean = getSrlmSHGBean(shgCode);

				String sql = "select count(1) as cnt from " + Constants.tbl_fpo_master + " where  fpo_group_code ='"
						+ fpoGroupCode + "' ";

				int count = 0;

				count = commonDAO.getCountTblDataWithSqlForUpdate(sql);
				if (count > 0) {
					validFlag = false;
				}
			}

			if (!validFlag) {
				validStr = "FPO Group Code already exist.";
			}
		} catch (Exception e) {
			return Constants.DEFAULT_ERROR_RESPONSE;
		}
		return validStr;
	}

	@Override
	public List<SrlmFpoBean> getSRLMFPOsInformation(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<SrlmFpoBean> beanList = new ArrayList<>();
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
			// userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// .getAaData();
			beanList = shgDAO.getSRLMFPOsInformation(pageable, userProfileBean, DemographyBeanList, requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM FPOs Information :::" + e);
		}
		return beanList;
	}

	@Override
	public int getSRLMFPOsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		int rowCounts = 0;
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json =
			// demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
			rowCounts = shgDAO.getSRLMFPOsInformationCounts(pageable, userProfileBean, DemographyBeanList, requestMap);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching Merchant List " + e);
		}
		return rowCounts;
	}

	
	// shg edit page 
	
	@Override
	public ShgMasterRegistrationDetailsBean getShgDetailsForEditPage(String shgGroupCode) {
	    logger.info("Fetching SHG details for group code: {}", shgGroupCode);

	    ShgMasterRegistrationDetailsBean bean = new ShgMasterRegistrationDetailsBean();

	    try {
	        SHGRegistrationDetails details = shgRegistrationDetailsRepository.findByShgGroupCode(shgGroupCode);

	        if (details == null) {
	            logger.warn("No SHG record found for group code: {}", shgGroupCode);
	            return bean; // return empty bean
	        }

	        bean.setShgGroupCode(details.getShgGroupCode());
	        bean.setShgGroupNameRegistration(details.getShgGroupName());
	        bean.setRegMobileNo(details.getMobileNo());
	        bean.setAltMobileNo(details.getAltMobileNo());
	        bean.setMobileHolderName(details.getMobileHolderName());
	        bean.setMobileHolderDesignation(details.getMobileHolderDesignation());

	    } catch (Exception e) {
	        logger.error("Error while fetching SHG details for code {}: {}", shgGroupCode, e.getMessage(), e);
	    }

	    return bean;
	}
	@Override
	public String updateShgDetailsForEditPage(ShgMasterRegistrationDetailsBean bean) {
	    logger.info("Updating SHG details for group code: {}", bean.getShgGroupCode());
	    String response = "Failed";

	    try {
	    	
	    	Users user = userRepository.findByUsernameAndStatus("SHG" + bean.getShgGroupCode(),
					Constants.STATUS_ACTIVE);
	    	
			if (user == null) {
				logger.warn("No active SHG user found for code {}", bean.getShgGroupCode());
				return "User Not Found";
			}

			if (bean.getRegMobileNo() != null) {
				user.setMobileNo(bean.getRegMobileNo());
				userRepository.save(user);
			}
			
	        SHGRegistrationDetails shgDetails =
	                shgRegistrationDetailsRepository.findByShgGroupCode(bean.getShgGroupCode());

	        if (shgDetails == null) {
	            logger.warn("No SHG record found for code {}.", 
	            		bean.getShgGroupCode());

	            shgDetails = new SHGRegistrationDetails();
	            shgDetails.setShgGroupCode(bean.getShgGroupCode());
	        }

	        // Map editable fields
	        shgDetails.setMobileHolderName(bean.getMobileHolderName());
	        shgDetails.setMobileHolderDesignation(bean.getMobileHolderDesignation());
	        shgDetails.setAltMobileNo(bean.getAltMobileNo());
	        shgDetails.setMobileNo(bean.getRegMobileNo());
	
	        SHGRegistrationDetails saved = shgRegistrationDetailsRepository.save(shgDetails);

	        if (saved != null) {
	            response = "Success";
	            
	            logger.info("SHG details successfully updated for group code: {}", bean.getShgGroupCode());
	        }

	    } catch (Exception e) {
	        logger.error("Error updating SHG details for code {}: {}", 
	        		bean.getShgGroupCode(), e.getMessage(), e);
	        response = "Error: " + e.getMessage();
	    }

	    return response;
	}
/*
 *//***************rakesh MIS******************************************
	@Override
	public Page<SHGRegistrationReportDto> getFullSHGRegistrationReport(String name, Integer dist, Integer status,
			Pageable pageable) {

		List<Object[]> rows = srlmShgRepository.getAdvancedShgReportRaw(name, dist, status, pageable.getPageSize(),
				pageable.getOffset());

		long totalCount = srlmShgRepository.countAdvancedShgReport(name, dist, status);

		List<SHGRegistrationReportDto> dtos = rows.stream()
				.map(row -> new SHGRegistrationReportDto(Objects.toString(row[0], ""), Objects.toString(row[1], ""),
						Objects.toString(row[2], ""), Objects.toString(row[3], ""), Objects.toString(row[4], ""),
						Objects.toString(row[5], ""), Objects.toString(row[6], ""), Objects.toString(row[7], ""),
						Objects.toString(row[8], "Not Assigned"), Objects.toString(row[9], ""),
						row[10] != null ? ((Number) row[10]).intValue() : 0,
						row[11] != null ? ((Number) row[11]).intValue() : 0,
						row[12] != null ? ((Number) row[12]).doubleValue() : 0.0, Objects.toString(row[13], "N/A")))
				.collect(Collectors.toList());

		return new PageImpl<>(dtos, pageable, totalCount);
	}
*/
//*********************rakesh code*************************************
	
	//==============================
		@Override
		public ShgDashboardSummaryDto getCombinedDashboardSummary() {
		    
		    ShgDashboardSummaryDto summary = new ShgDashboardSummaryDto();

		    BigDecimal totalSale = orderRepository.getTotalSale(); 
		    summary.setTotalSale(totalSale != null ? totalSale : BigDecimal.ZERO);

		   Long activeShgs = orderRepository.getActiveShgCount();
		    summary.setActiveShgCount(activeShgs != null ? activeShgs : 0L);

		    Long totalProducts = orderRepository.getTotalProductCount();
		    summary.setTotalProductCount(totalProducts != null ? totalProducts : 0L);

		    List<Object[]> distributionData = orderRepository.getCategoryDistribution();
		    
		    List<ShgDashboardSummaryDto.CategoryDistributionDto> distributionList = distributionData.stream()
		        .map(row -> {
		            String categoryName = (String) row[0];
		            Long productCount = 0L;
		            
		            if (row[1] instanceof Number) {
		                productCount = ((Number) row[1]).longValue();
		            }
		            
		            return new ShgDashboardSummaryDto.CategoryDistributionDto(categoryName, productCount); 
		        })
		        .collect(Collectors.toList());
		        
		    summary.setCategoryDistribution(distributionList);

		    return summary;
		}
		
		@Override
		public long getTotalShgCount() {

			try {
				return srlmShgRepository.countDistinctShgGroupCodes();
			} catch (Exception e) {
				e.printStackTrace();
				return 0L;
			}
		}
		
		// ===============SHG Onboarding & Active SHG Report============shg
			// dashboard==================
			@Override
			public ShgActivityReport getShgOnboardingAndActivityReport() {

				Object rawResult = srlmShgRepository.getShgActivityCounts();
				Object[] counts = null;

				if (rawResult instanceof Object[]) {

					counts = (Object[]) rawResult;
				} else if (rawResult instanceof List && !((List<?>) rawResult).isEmpty()) {

					counts = (Object[]) ((List<?>) rawResult).get(0);
				}

				if (counts != null && counts.length >= 3) {

					System.out.println("--- MAPPING SHG COUNTS ---");
					System.out.println("Raw Counts: " + Arrays.toString(counts));

					Long total = 0L;
					Long active = 0L;
					Long inactive = 0L;

					if (counts[0] instanceof Number)
						total = ((Number) counts[0]).longValue();
					if (counts[1] instanceof Number)
						active = ((Number) counts[1]).longValue();
					if (counts[2] instanceof Number)
						inactive = ((Number) counts[2]).longValue();

					Long[] finalCounts = new Long[] { total, active, inactive };

					return new ShgActivityReport(finalCounts);

				}

				return new ShgActivityReport(new Long[] { 0L, 0L, 0L });
			}
			
			
			@Override
			public ShgActivityReport getShgOnboardingAndActivityReport(Long districtId, Long blockId) {

				Object rawResult = srlmShgRepository.getShgActivityCountsFiltered(districtId, blockId);
				Object[] counts = null;

				if (rawResult instanceof Object[]) {

					counts = (Object[]) rawResult;
				} else if (rawResult instanceof List && !((List<?>) rawResult).isEmpty()) {

					counts = (Object[]) ((List<?>) rawResult).get(0);
				}

				if (counts != null && counts.length >= 3) {

					System.out.println("--- MAPPING SHG COUNTS ---");
					System.out.println("Raw Counts: " + Arrays.toString(counts));

					Long total = 0L;
					Long active = 0L;
					Long inactive = 0L;

					if (counts[0] instanceof Number)
						total = ((Number) counts[0]).longValue();
					if (counts[1] instanceof Number)
						active = ((Number) counts[1]).longValue();
					if (counts[2] instanceof Number)
						inactive = ((Number) counts[2]).longValue();

					Long[] finalCounts = new Long[] { total, active, inactive };

					return new ShgActivityReport(finalCounts);

				}

				return new ShgActivityReport(new Long[] { 0L, 0L, 0L });
			}
			
  
			@Override
			public List<ShgProductSaleDto> getShgWiseProductSaleReport() {

				List<Object[]> rawData = srlmShgRepository.getShgWiseProductSaleReport();

				List<ShgProductSaleDto> reportList = rawData.stream().map(row -> {
					try {

						return new ShgProductSaleDto(row);
					} catch (Exception e) {
						System.err.println("Error mapping SHG product sale report row: " + e.getMessage());
						return null;
					}
				})

						.filter(report -> report != null).collect(Collectors.toList());

				return reportList;
			}


	
			public long getTotalShgCount(String userType, Long demoId) {

			    if (userType == null || userType.isBlank()) {
			        userType = "STATE";
			    } else {
			        userType = userType.trim().toUpperCase();
			    }

			    return shgRegistrationDetailsRepository.countShgByUserType(userType, demoId);
			}
			
			
			@Override
			public ShgBean fetchShgFromNrlm(Long departmentId, String shgGroupCode) {

			    logger.info("Calling fetchShgFromNrlm with departmentId={} shgGroupCode={}", departmentId, shgGroupCode);

			    ShgBean shgBean = new ShgBean();
			    DepartmentBean department = CommonData.getInstance().departmentBean.get(departmentId);

			    if (department == null
			            || department.getShortCode() == null
			            || !department.getShortCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
			        shgBean.setErrorMessage("Invalid request, please ensure you have entered correct details.");
			        shgBean.setIsData("NA");
			        return shgBean;
			    }

			    SHGRegistrationDetails existing = shgRegistrationDetailsRepository.findByShgGroupCode(shgGroupCode);
			    String fetchBlockMessage = ShgRegistrationStatusUtil.getFetchBlockMessage(
			            ShgRegistrationStatusUtil.resolve(existing));
			    if (fetchBlockMessage != null) {
			        shgBean.setErrorMessage(fetchBlockMessage);
			        shgBean.setIsData("NA");
			        return shgBean;
			    }

			    NrlmShgMasterProjection master = nrlmFetchRepository.findShgMasterByCode(shgGroupCode);
			    if (master == null) {
			        shgBean.setErrorMessage("Invalid SHG Group Code, Please enter correct SHG Group Code.");
			        shgBean.setIsData("NA");
			        return shgBean;
			    }

			    logger.info(
			            "NRLM master data fetched | shgCode={} | stateId={} | districtId={} | blockId={} | localbodyId={} | districtName={} | blockName={} | bankCode={} | bankName={} | branchCode={} | branchName={} | ifscCode={} | mobileNo={}",
			            master.getShgCode(),
			            master.getStateDemographyId(),
			            master.getDistrictDemographyId(),
			            master.getBlockDemographyId(),
			            master.getLocalbodyDemographyId(),
			            master.getDistrictName(),
			            master.getBlockName(),
			            master.getBankCode(),
			            master.getBankName(),
			            master.getBankBranchCode(),
			            master.getBranchName(),
			            master.getIfscCode(),
			            master.getMobileNo()
			    );

			    List<NrlmShgMemberProjection> memberRows = nrlmFetchRepository.findMembersByShgCode(shgGroupCode);
//                System.err.println("Row------------"+memberRows);
			    SrlmShgBean srlmBean = new SrlmShgBean();

			    // =========================
			    // BASIC SHG DETAILS
			    // =========================
			    srlmBean.setShgGroupCode(master.getShgCode());
			    srlmBean.setEntityCode(master.getGuid());
			    srlmBean.setGroupName(master.getShgName());
			    srlmBean.setShgName(master.getShgName());
			    srlmBean.setStrgroupFormationDate(master.getFormationDate());
			    srlmBean.setGroupFormationDate(null);
			    srlmBean.setBankAccountNo(master.getBankAccountNo());
			    srlmBean.setOpDateOfAccount(master.getOpDateOfAccount());
			    srlmBean.setMeetingFrequency(master.getMeetingFrequency());
			    srlmBean.setUsualAmountOfSaving(master.getUsualAmountOfSaving());
			    srlmBean.setCooptionDate(master.getCooptionDate());
			    srlmBean.setShgActive(master.getShgActive());
			    srlmBean.setCompStatus(master.getCompStatus());
			    srlmBean.setMobileNo(master.getMobileNo());
			    srlmBean.setNewMobileNo(master.getNewMobileNo());
			    srlmBean.setShgNameAcUpdated(master.getShgNameAcUpdated());
			    srlmBean.setIsApproved(master.getIsApproved());
			    srlmBean.setApproveRemark(master.getApproveRemark());
			    srlmBean.setShgOwnerName(master.getShgOwnerName());
			    srlmBean.setShgOwnerDesignation(master.getShgOwnerDesignation());
			    srlmBean.setBankCodeN(master.getBankCode());
			    srlmBean.setBranchCodeN(master.getBankBranchCode());
			    srlmBean.setPayVendorId(master.getPayVendorId());

			    if (master.getIsInterestedForStiching() != null) {
			        srlmBean.setIsInterestedForStiching(master.getIsInterestedForStiching().longValue());
			    }
			    if (master.getStichingCapacity() != null) {
			        srlmBean.setStichingCapacity(master.getStichingCapacity().longValue());
			    }
			    if (master.getPerMemberCapacity() != null) {
			        srlmBean.setPerMemberCapacity(master.getPerMemberCapacity().longValue());
			    }

			    // =========================
			    // DIRECT LOCATION FIELDS
			    // =========================
			    srlmBean.setStateDemographyId(master.getStateDemographyId());
			    srlmBean.setDistrictDemographyId(master.getDistrictDemographyId());
			    srlmBean.setBlockDemographyId(master.getBlockDemographyId());
			    srlmBean.setLocalbodyDemographyId(master.getLocalbodyDemographyId());

			    srlmBean.setDistrictName(master.getDistrictName());
			    srlmBean.setBlockName(master.getBlockName());

				/*
				 * // ========================= // LOCATION OBJECT MAPPING //
				 * ========================= try { LocationBean locationBean = new
				 * LocationBean();
				 * 
				 * DemoGraphyBean stateBean = new DemoGraphyBean();
				 * stateBean.setDemoGraphyId(master.getStateDemographyId());
				 * stateBean.setDemoGraphyNameEnglish("Madhya Pradesh");
				 * locationBean.setState(stateBean);
				 * 
				 * DemoGraphyBean districtBean = new DemoGraphyBean();
				 * districtBean.setDemoGraphyId(master.getDistrictDemographyId());
				 * districtBean.setDemoGraphyNameEnglish(master.getDistrictName());
				 * locationBean.setDistrict(districtBean);
				 * 
				 * DemoGraphyBean blockBean = new DemoGraphyBean();
				 * blockBean.setDemoGraphyId(master.getBlockDemographyId());
				 * blockBean.setDemoGraphyNameEnglish(master.getBlockName());
				 * locationBean.setBlock(blockBean);
				 * 
				 * if (master.getLocalbodyDemographyId() != null) { DemoGraphyBean localBodyBean
				 * = new DemoGraphyBean();
				 * localBodyBean.setDemoGraphyId(master.getLocalbodyDemographyId());
				 * localBodyBean.setDemoGraphyNameEnglish(null);
				 * locationBean.setLocalBody(localBodyBean); }
				 * 
				 * srlmBean.setLocation(locationBean);
				 * 
				 * } catch (Exception e) {
				 * logger.error("Error while mapping location bean for SHG {}", shgGroupCode,
				 * e); }
				 */

			    // =========================
			    // BANK DETAILS MAPPING
			    // =========================
			    try {
			        SRLMBankDetailsBean bankDetailsBean = new SRLMBankDetailsBean();
			        bankDetailsBean.setBankCode(master.getBankCode());
			        bankDetailsBean.setBankName(master.getBankName());
			        bankDetailsBean.setBranchCode(master.getBankBranchCode());
			        bankDetailsBean.setBranchName(master.getBranchName());
			        bankDetailsBean.setIfscCode(master.getIfscCode());
			        bankDetailsBean.setDistrictName(master.getDistrictName());
			        bankDetailsBean.setAddress(null);

			        srlmBean.setSrlmBankDetailsBean(bankDetailsBean);

			        // optional direct fields for frontend fallback
			        srlmBean.setBankName(master.getBankName());
			        srlmBean.setBranchName(master.getBranchName());
			        srlmBean.setIfscCode(master.getIfscCode());

			    } catch (Exception e) {
			        logger.error("Error while mapping bank details bean for SHG {}", shgGroupCode, e);
			    }

			    // =========================
			    // MEMBER DETAILS MAPPING
			    // =========================
			    List<SrlmSHGMemberBean> members = new ArrayList<>();
			    for (NrlmShgMemberProjection row : memberRows) {
			        SrlmSHGMemberBean member = new SrlmSHGMemberBean();
			        member.setId(row.getMemberRecordId());
			        member.setShgGroupCode(row.getShgCode());
			        member.setEntityCode(row.getGuid());
			        member.setShgMemberCode(row.getMemberCode());
			        member.setMemberName(row.getMemberName());
			        member.setBelongingName(row.getFatherHusband());
			        member.setAddress(row.getFullAddress());
			        member.setBankName(row.getBankName());
			        member.setBranchName(row.getBranchName());
			        member.setIfscCode(row.getIfscCode());
			        member.setMobileNo(row.getPhoneNo());
			        member.setGender(row.getGender());
			        member.setSocialCategory(row.getSocialCategory());
			        member.setReligion(row.getReligion());
			        member.setLeader(row.getDesignation());
			        member.setDob(row.getDob());
			        member.setMemBankCode(row.getBankCode());
			        member.setMemBranchCode(row.getBankBranchCode());
			        member.setAcNo(row.getAccountNo());
			        member.setShgJoiningDate(row.getJoiningDate());
			        member.setEducation(row.getEducation());
			        member.setIsAdhar(row.getIsAdhar());
			        member.setIsSamagra(null);
			        member.setIsTrainingCompleted(null);
			        member.setIsMemberCapableOfStitching(null);
			        member.setBankName(row.getBankName());
			        members.add(member);
			    }

			    srlmBean.setListSrlmSHGMember(members);
			    srlmBean.setSize((long) members.size());

			    // =========================
			    // FINAL SHG BEAN RESPONSE
			    // =========================
			    shgBean.setIsData("Yes");
			    shgBean.setDepShortCode(Constants.DEPARTMENT_CODE_SRLM);
			    shgBean.setShgContactNo(master.getMobileNo());
			    shgBean.setSrlm(srlmBean);

			    return shgBean;
			}

		    // ===================== UPDATED EXISTING METHOD START =====================
		  
		    @Override
		    @Transactional(rollbackOn = Exception.class)
		    public String updateSHG(ShgBean bean) {
		        logger.info("Calling updateSHG with bean={}", bean);

		        if (bean == null || bean.getSrlm() == null) {
		            return "Invalid request data!";
		        }

		        String groupCode = bean.getSrlm().getShgGroupCode();
		        if (StringUtils.isBlank(groupCode)) {
		            return "SHG Group Code is required!";
		        }

		        String taxValidationError = ShgTaxValidationUtil.validateGstAndPanOptional(
		                bean.getGstNo(), bean.getPanNo());
		        if (taxValidationError != null) {
		            return taxValidationError;
		        }

		        String normalizedGst = ShgTaxValidationUtil.normalizeGstin(bean.getGstNo());
		        String normalizedPan = ShgTaxValidationUtil.normalizePan(bean.getPanNo());
		        
		     // =========================================================================
		        // NEW LOGIC: DUPLICATE GST VALIDATION START
		        // =========================================================================
		        if (StringUtils.isNotBlank(normalizedGst)) {
		            List<SHGRegistrationDetails> existingGstRecords = shgRegistrationDetailsRepository.findByGstNo(normalizedGst);
		            
		            if (existingGstRecords != null && !existingGstRecords.isEmpty()) {
		                for (SHGRegistrationDetails recordWithSameGst : existingGstRecords) {
		                    
		                	// Bypass validation if the same SHG is updating its own record
		                    if (recordWithSameGst.getShgGroupCode().equals(groupCode)) {
		                        continue;
		                    }

		                 // Record found for another SHG. Check its approval status.
		                    Status gstShgStatus = ShgRegistrationStatusUtil.resolve(recordWithSameGst);
		                    
		                 // If the existing SHG's status is not REJECTED (i.e., it is Pending or Approved), block the registration
		                    if (!gstShgStatus.isRejected()) {
		                        logger.warn("GSTIN {} is already in use by another SHG ({})", 
		                                normalizedGst, recordWithSameGst.getShgGroupCode());
		                        return "This GST Number is already registered with another SHG.";
		                    }
		                }
		            }
		        }
		        // =========================================================================
		        // DUPLICATE GST VALIDATION END
		        // =========================================================================

		        SHGRegistrationDetails existingReg = shgRegistrationDetailsRepository.findByShgGroupCode(groupCode);
		        Status regStatus = ShgRegistrationStatusUtil.resolve(existingReg);

		        if (regStatus == Status.APPROVED) {
		            logger.warn("SHG with group code {} is already approved", groupCode);
		            return "SHG is already approved.";
		        }

		        boolean isUpdate = existingReg != null;
		        if (!isUpdate && srlmShgRepository.existsByShgGroupCode(groupCode)) {
		            logger.warn("Legacy master already exists for SHG {}", groupCode);
		            return "SHG already registered!";
		        }

		        NrlmShgMasterProjection master = nrlmFetchRepository.findShgMasterByCode(groupCode);
		        if (master == null) {
		            return "SHG source data not found!";
		        }

		        List<NrlmShgMemberProjection> memberRows = nrlmFetchRepository.findMembersByShgCode(groupCode);

		        try {
		            SrlmSHG masterEntity = isUpdate
		                    ? srlmShgRepository.findByShgGroupCode(groupCode)
		                    : new SrlmSHG();
		            if (masterEntity == null) {
		                masterEntity = new SrlmSHG();
		            }

		            populateSrlmMasterFromNrlm(masterEntity, master, bean, isUpdate);
		            SrlmSHG savedMaster = srlmShgRepository.save(masterEntity);

		            if (isUpdate) {
		                List<SrlmShgMember> oldMembers = srlmShgMemberRepository.findByShgGroupCode(groupCode);
		                if (!oldMembers.isEmpty()) {
		                    srlmShgMemberRepository.deleteAll(oldMembers);
		                }
		            }

		            List<SrlmShgMember> memberEntities = buildSrlmMembersFromNrlm(memberRows);
		            if (!memberEntities.isEmpty()) {
		                srlmShgMemberRepository.saveAll(memberEntities);
		            }

		            SHGRegistrationDetails shgDetails = isUpdate ? existingReg : new SHGRegistrationDetails();
		            applyRegistrationDetails(shgDetails, savedMaster, normalizedGst, normalizedPan, isUpdate, regStatus);
		            //shgRegistrationDetailsRepository.save(shgDetails);
		            SHGRegistrationDetails savedShgDetails = shgRegistrationDetailsRepository.save(shgDetails);

		         // =========== NEW: GST DETAILS SAVE  LOGIC ===========
		            if (bean.getFetchedGstDetails() != null && StringUtils.isNotBlank(bean.getFetchedGstDetails().getGstNumber())) {
		                
		                GstDetailsDto gstDto = bean.getFetchedGstDetails();
		                
		                
		                ShgGstDetails gstEntity = isUpdate ? shgGstDetailsRepository.findByShgRegistrationId(savedShgDetails.getId()) : new ShgGstDetails();
		                
		                if (gstEntity == null) {
		                    gstEntity = new ShgGstDetails();
		                }

		               
		                gstEntity.setShgRegistrationId(savedShgDetails.getId()); // Foreign Key mapping
		                gstEntity.setGstNumber(gstDto.getGstNumber());
		                gstEntity.setConstitutionOfBusiness(gstDto.getConstitutionOfBusiness());
		                gstEntity.setLegalName(gstDto.getLegalName());
		                gstEntity.setTradeName(gstDto.getTradeName());
		                gstEntity.setLastUpdatedDate(gstDto.getLastUpdatedDate());
		                gstEntity.setRegistrationDate(gstDto.getRegistrationDate());
		                gstEntity.setBuildingName(gstDto.getBuildingName());
		                gstEntity.setBuildingNumber(gstDto.getBuildingNumber());
		                gstEntity.setDistrict(gstDto.getDistrict());
		                gstEntity.setLocation(gstDto.getLocation());
		                gstEntity.setPincode(gstDto.getPincode());
		                gstEntity.setState(gstDto.getState());

		                shgGstDetailsRepository.save(gstEntity);
		            }
		            // ============================================================
		            logger.info("SHG registration {} completed successfully for {}",
		                    isUpdate ? "update" : "insert", groupCode);
		            return null;

		        } catch (Exception e) {
		            logger.error("Error occurred while saving SHG data", e);
		            return Constants.DEFAULT_ERROR_RESPONSE;
		        }
		    }

		    private void populateSrlmMasterFromNrlm(SrlmSHG masterEntity, NrlmShgMasterProjection master,
		            ShgBean bean, boolean isUpdate) {
		        masterEntity.setShgGroupCode(master.getShgCode());
		        masterEntity.setEntityCode(master.getGuid());
		        masterEntity.setGroupName(master.getShgName());
		        masterEntity.setGroupFormationDate(master.getFormationDate());
		        masterEntity.setBankCode(master.getBankCode());
		        masterEntity.setBankBranchCode(master.getBankBranchCode());
		        masterEntity.setBankAccountNo(master.getBankAccountNo());
		        masterEntity.setOpDateOfAccount(master.getOpDateOfAccount());
		        masterEntity.setMeetingFrequency(master.getMeetingFrequency());
		        masterEntity.setUsualAmountOfSaving(master.getUsualAmountOfSaving());
		        masterEntity.setCooptionDate(master.getCooptionDate());
		        masterEntity.setShgActive("Y");
		        masterEntity.setCompStatus("Y");
		        masterEntity.setIsInterestedForStiching(
		                master.getIsInterestedForStiching() != null ? master.getIsInterestedForStiching().longValue() : 0L
		        );
		        masterEntity.setStichingCapacity(
		                master.getStichingCapacity() != null ? master.getStichingCapacity().longValue() : null
		        );
		        masterEntity.setDemographyid(master.getDemographyid());
		        masterEntity.setPerMemberCapacity(
		                master.getPerMemberCapacity() != null ? master.getPerMemberCapacity().longValue() : null
		        );
		        masterEntity.setMobileNo(
		                StringUtils.isNotBlank(bean.getMobileNo()) ? bean.getMobileNo() : master.getMobileNo()
		        );
		        masterEntity.setNewMobileNo(bean.getNewMobileNumber());
		        masterEntity.setShgNameAcUpdated(master.getShgNameAcUpdated());
		        masterEntity.setStateDemographyId(master.getStateDemographyId());
		        masterEntity.setDistrictDemographyId(master.getDistrictDemographyId());
		        masterEntity.setBlockDemographyId(master.getBlockDemographyId());
		        masterEntity.setLocalbodyDemographyId(master.getLocalbodyDemographyId());
		        masterEntity.setIsApproved("y");
		        masterEntity.setApproveRemark(master.getApproveRemark());
		        masterEntity.setShgOwnerName(
		                StringUtils.isNotBlank(bean.getShgOwnerName()) ? bean.getShgOwnerName() : master.getShgOwnerName()
		        );
		        masterEntity.setShgOwnerDesignation(
		                StringUtils.isNotBlank(bean.getShgOwnerDesignation())
		                        ? bean.getShgOwnerDesignation()
		                        : master.getShgOwnerDesignation()
		        );
		        masterEntity.setDistrictLgdCode(master.getDistrictLgdCode());
		        masterEntity.setDistrictName(master.getDistrictName());
		        masterEntity.setBlockLgdCode(master.getBlockLgdCode());
		        masterEntity.setBlockName(master.getBlockName());
		        masterEntity.setRequestDate(new Date());
		        masterEntity.setFlag(0);
		        masterEntity.setBankAccountNoNew(master.getBankAccountNoNew());
		        masterEntity.setPayVendorId(master.getPayVendorId());

		        if (!isUpdate) {
		            masterEntity.setCreatedBy(StringUtils.isNotBlank(master.getCreatedBy()) ? master.getCreatedBy() : "SYSTEM");
		            masterEntity.setCreatedDate(new Date());
		        }
		    }

		    private List<SrlmShgMember> buildSrlmMembersFromNrlm(List<NrlmShgMemberProjection> memberRows) {
		        List<SrlmShgMember> memberEntities = new ArrayList<>();
		        for (NrlmShgMemberProjection row : memberRows) {
		            SrlmShgMember member = new SrlmShgMember();
		            member.setShgGroupCode(row.getShgCode());
		            member.setEntityCode(row.getGuid());
		            member.setShgMemberCode(row.getMemberCode());
		            member.setMemberName(row.getMemberName());
		            member.setBelongingName(row.getFatherHusband());
		            member.setGender(row.getGender());
		            member.setSocialCategory(row.getSocialCategory());
		            member.setReligion(row.getReligion());
		            member.setLeader(StringUtils.isNotBlank(row.getDesignation()) ? row.getDesignation() : "Member");
		            member.setDob(row.getDob());
		            member.setMemBankCode(row.getBankCode());
		            member.setMemBranchCode(row.getBankBranchCode());
		            member.setAcNo(row.getAccountNo());
		            member.setShgJoiningDate(row.getJoiningDate());
		            member.setEducation(row.getEducation());
		            member.setShgNameAcUpdated(null);
		            member.setIsAdhar(row.getIsAdhar());
		            member.setIsSamagra(null);
		            member.setDemographyid(0L);
		            member.setStateDemographyId(0L);
		            member.setDistrictDemographyId(row.getDistrictId() != null ? row.getDistrictId() : 0L);
		            member.setBlockDemographyId(row.getBlockId() != null ? row.getBlockId() : 0L);
		            member.setLocalbodyDemographyId(0L);
		            member.setIsTrainingCompleted(null);
		            member.setIsMemberCapableOfStitching(null);
		            member.setPreviousIncome(null);
		            member.setMemActivationStatus(1);
		            member.setFlag(0);
		            memberEntities.add(member);
		        }
		        return memberEntities;
		    }

		    private void applyRegistrationDetails(SHGRegistrationDetails shgDetails, SrlmSHG savedMaster,
		            String normalizedGst, String normalizedPan, boolean isUpdate, Status regStatus) {
		        Timestamp now = Timestamp.valueOf(LocalDateTime.now());

		        shgDetails.setShgGroupCode(savedMaster.getShgGroupCode());
		        shgDetails.setShgGroupName(savedMaster.getGroupName());
		        shgDetails.setMobileHolderName(savedMaster.getShgOwnerName());
		        shgDetails.setMobileHolderDesignation(savedMaster.getShgOwnerDesignation());
		        shgDetails.setAltMobileNo(savedMaster.getNewMobileNo());
		        shgDetails.setMobileNo(savedMaster.getMobileNo());
		        shgDetails.setDistrictId(
		                savedMaster.getDistrictDemographyId() != null ? savedMaster.getDistrictDemographyId().intValue() : null);
		        shgDetails.setBlockId(
		                savedMaster.getBlockDemographyId() != null ? savedMaster.getBlockDemographyId().intValue() : null);
		        shgDetails.setStateId(
		                savedMaster.getStateDemographyId() != null ? savedMaster.getStateDemographyId().intValue() : 1);

		        if (StringUtils.isNumeric(savedMaster.getBankCode())) {
		            shgDetails.setBankId(Integer.valueOf(savedMaster.getBankCode()));
		        }

		        shgDetails.setRegistrationDate(now.toString());
		        shgDetails.setModifiedDate(now);
		        shgDetails.setGstNo(normalizedGst);
		        shgDetails.setPanNo(normalizedPan);

		        if (!isUpdate) {
		            shgDetails.setCreatedDate(now);
		            shgDetails.setCreatedBy(savedMaster.getCreatedBy());
		            shgDetails.setIsApprovedByBlock(0);
		            shgDetails.setIsApprovedByDistrict(0);
		            shgDetails.setIsApprovedByState(0);
		        } else if (regStatus.isRejected()) {
		            shgDetails.setIsApprovedByBlock(0);
		            shgDetails.setIsApprovedByDistrict(0);
		            shgDetails.setIsApprovedByState(0);
		            shgDetails.setRemarkByBlock(null);
		            shgDetails.setRemarkByDistrict(null);
		            shgDetails.setRemarkByState(null);
		            shgDetails.setApprovedByBlockDate(null);
		            shgDetails.setApprovedByDistrictDate(null);
		            shgDetails.setApprovedByStateDate(null);
		            shgDetails.setApprovedByBlockUserId(null);
		            shgDetails.setApprovedByDistrictUserId(null);
		            shgDetails.setApprovedByStateUserId(null);
		        }

		        if (!isUpdate) {
		            FinancialYear fy = financialYearRepository.findByDate(new Date());
		            if (fy != null) {
		                shgDetails.setFyId(fy.getId().intValue());
		            }
		        }
		    }
		 
		    public String fetchGstDataFromGov(String gstinNumber) {
		        try {
		         
		            HttpHeaders headers = new HttpHeaders();
		            headers.setContentType(MediaType.APPLICATION_JSON);
		            headers.set("ApiKey", apiKey); 

		            
		            Map<String, String> requestBody = new HashMap<>();
		            requestBody.put("gstin", gstinNumber);

		            
		            HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(requestBody, headers);

//		           System.out.println("gstApiUrl :"+gstApiUrl);
//		           System.out.println("requestEntity :"+requestEntity);
//		           System.out.println("String.class :"+String.class);
		           
		           
		            ResponseEntity<String> response = restTemplate.exchange(
		                    gstApiUrl,
		                    HttpMethod.POST, 
		                    requestEntity,
		                    String.class
		            );

		            return response.getBody();

		        } catch (Exception e) {
		            // Error handling-
		        	System.out.println("message ->"+e.getMessage());
		        	System.out.println("message error ->"+e);
		            throw new RuntimeException("External API fetch error: " + e.getMessage());
		        }
		    }
		    
}




















































































































