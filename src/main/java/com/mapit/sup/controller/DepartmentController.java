package com.mapit.sup.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mapit.sup.bean.BucketSchoolShgMapping;
import com.mapit.sup.bean.CancelledOrderResponseBean;
import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.OfficeBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.bean.SRLMBankDetailsBean;
import com.mapit.sup.bean.SchoolClassDetailsBean;
import com.mapit.sup.bean.SchoolMasterBean;
import com.mapit.sup.bean.ShgMasterRegistrationDetailsBean;
import com.mapit.sup.bean.SrlmFpoBean;
import com.mapit.sup.bean.SrlmPgBean;
import com.mapit.sup.bean.SrlmSHGMemberBean;
import com.mapit.sup.bean.SrlmShgBean;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.bean.UserDepartmentBean;
import com.mapit.sup.bean.WCDShgBean;
import com.mapit.sup.bean.WcdSHGMemberBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.dto.SRLMBankDetailsDto;
import com.mapit.sup.entity.DepartmentFeature;
import com.mapit.sup.entity.Role;
import com.mapit.sup.entity.SRLMBankDetails;
/*import com.mapit.sup.entity.SULMBankBranchDetails;*/
/*import com.mapit.sup.entity.SULMBankMaster;*/
import com.mapit.sup.entity.SchoolSessionMasterConfig;
import com.mapit.sup.entity.SrlmBankData;
import com.mapit.sup.entity.Users;
import com.mapit.sup.excelCreater.ConvertExcel;
import com.mapit.sup.json.CancelledOrderJson;
import com.mapit.sup.json.DashBoardDataJson;
import com.mapit.sup.json.DemoGraphyJson;
import com.mapit.sup.json.SRLMFPOsJson;
import com.mapit.sup.json.SRLMPGsJson;
import com.mapit.sup.json.SRLMSHGsJson;
import com.mapit.sup.json.UserDepartmentJson;
import com.mapit.sup.repository.SRLMBankDetailsRepository;
/*import com.mapit.sup.repository.SULMMasterBankRepository;*/
import com.mapit.sup.repository.SchoolSessionMasterConfigRepository;
import com.mapit.sup.repository.SrlmBankDataRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.response.Response;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.service.BucketSchoolShgMappingService;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.DashBordService;
import com.mapit.sup.service.DemographyService;
import com.mapit.sup.service.DepartmentFeatureService;
import com.mapit.sup.service.DepartmentService;
import com.mapit.sup.service.OrderdeleteDetailsService;
import com.mapit.sup.service.PayVendorIdRecordSRLMService;
import com.mapit.sup.service.PayVendorIdRecordSULMService;
/*import com.mapit.sup.service.SBIPaymentService;*/
import com.mapit.sup.service.SHGService;
import com.mapit.sup.service.SHGStitchingConsentService;
import com.mapit.sup.service.SRLMBankDetailsSevice;
/*import com.mapit.sup.service.SULMBankBranchDetailsService;*/
import com.mapit.sup.service.SchoolMasterService;
import com.mapit.sup.service.SchoolSessionMasterConfigService;
import com.mapit.sup.service.SrlmBankDataService;
/*import com.mapit.sup.service.SulmBankDataService;*/
import com.mapit.sup.service.UniformOrderCancellationDataService;
import com.mapit.sup.service.UniformOrderCancelledDataStatusService;
import com.mapit.sup.service.UniformOrderService;
import com.mapit.sup.service.UploadPDFResponseAdvancePaymentFlagService;
import com.mapit.sup.service.UploadPDFResponseAdvancePaymentService;
import com.mapit.sup.service.UserDepartmentService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/department")
@CrossOrigin(origins = "*", maxAge = 3600)
public class DepartmentController {
	public static final Logger logger = LoggerFactory.getLogger(DepartmentController.class);
	private RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();
	// private static final String UPLOAD_DIR = "D:\\ResponsePdfFile"; // Change
	// this to your desired directory
	@Value("${applicationDeploymentServerName}")
	private String applicationDeploymentServerName;
	@Value("${document.root}")
	private String documentsPath;

	@Value("${school.docs}")
	private String reportPath;
	@Value("${pfms.vendorid.file.path}")
	private String vendorIdPath;

	@Value("${pfms.response.file.path}")
	private String responseFilePath;

	@Value("${pfms.digiGovPdf.file.path}")
	private String digiGovPdfFilePath;

	@Autowired
	private CommonService commonService;
	@Autowired
	UserRepository userRepository;
	@Autowired
	private DepartmentService departmentService;
	@Autowired
	private DepartmentFeatureService departmentFeatureService;

	@Autowired
	private UserService userService;

	@Autowired
	private UserDepartmentService departmentUserService;

	@Autowired
	private SchoolMasterService schoolMasterService;

	@Autowired
	private SchoolSessionMasterConfigService configService;

	@Autowired
	private SchoolSessionMasterConfigRepository schoolSessionMasterConfigRepository;

	@Autowired
	private OrderdeleteDetailsService orderdeleteDetailsService;

	@Autowired
	DemographyService demographyService;

	@Autowired
	SHGService sHGService;

	@Autowired
	BucketSchoolShgMappingService bucketSchoolShgService;

	@Autowired
	UniformOrderService uniformOrderService;

	@Autowired
	DashBordService dashBordService;

	/*
	 * @Autowired SBIPaymentService sBIPaymentService;
	 */

	/*
	 * @Autowired OrderDescriptionRepository orderDescriptionRepository;
	 */

	@Autowired
	private PayVendorIdRecordSRLMService srlmService;

	@Autowired
	private PayVendorIdRecordSULMService sulmService;

	/*
	 * @Autowired private SulmBankDataService sulmBankDataService;
	 * 
	 * @Autowired private SULMMasterBankRepository sulmBankDataRepository;
	 */
	@Autowired
	private SRLMBankDetailsRepository srlmBankDetailsRepository;

	/*
	 * @Autowired private SULMBankBranchDetailsService sULMBankdetailsSevice;
	 */

	@Autowired
	private SrlmBankDataService srlmBankDataService;

	@Autowired
	private SrlmBankDataRepository srlmBankDataRepository;

	@Autowired
	private SRLMBankDetailsSevice sRLMBankDetailsSevice;

	/*
	 * @Autowired private SULMBankBranchDetailsService sULMBankDetailsSevice;
	 */

//	@Autowired
//	private OrderdeleteDetailsService orderdeleteDetailsService;

	@Autowired
	private UploadPDFResponseAdvancePaymentService uploadPDFResponseAdvancePaymentService;

	@Autowired
	private UniformOrderCancelledDataStatusService uniformOrderCancelledDataStatusService;

	Response response = new Response();
	@Autowired
	UploadPDFResponseAdvancePaymentFlagService service;

	@Autowired
	ConvertExcel convertExcel;

	@Autowired
	private UniformOrderCancellationDataService uniformOrderCancellationDataService;

	@Value("${sbi.payment.unsigned.file.path}")
	private String unsignedFilePath;

	@Value("${sbi.payment.signed.file.path}")
	private String signedFilePath;

	@Value("${pfms.payment.file.path}")
	private String pfmsFilePath;

	public String getApplicationDeploymentServerName() {
		return applicationDeploymentServerName;
	}

	public void setApplicationDeploymentServerName(String applicationDeploymentServerName) {
		this.applicationDeploymentServerName = applicationDeploymentServerName;
	}

	@RequestMapping(value = "/map", method = RequestMethod.GET)
	public ModelAndView map(HttpServletRequest request, Model model) {
		ModelAndView modelAndView = new ModelAndView("department/map1");
		return modelAndView;
	}

	@RequestMapping(value = "/home", method = RequestMethod.GET)
	public ModelAndView viewHome(HttpServletRequest request, Model model) {

		User user = SUPUtil.getUserDetail();

		Locale locale = (Locale) request.getSession().getAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME);

		String language = request.getParameter("lang");

		if (null == locale) {
			request.getSession().setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME, new Locale("en"));
		} else if (!StringUtils.isEmpty(language) && language.equals(Constants.LOCALE_HI)) {

			request.getSession().setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME, new Locale("hi"));
		} else if (!StringUtils.isEmpty(language) && language.equals(Constants.LOCALE_EN)) {
			request.getSession().setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME, new Locale("en"));
		}

		Locale updatedLocale = (Locale) request.getSession()
				.getAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME);
		model.addAttribute("language", updatedLocale.toString());
		model.addAttribute("key", "1234567891234567");

		ModelAndView modelAndView = new ModelAndView("department/departmentHome");

		if (user != null) {
			logger.info("User - {}, Role - {} - Displaying home page", user.getUsername(), user.getAuthorities());
			Users userEntity = userService.findByUserName(user.getUsername());
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);

			userProfileBean.getOffice().getDemography().getDemographyTypeBean().getDemograpgyTypeId();
			if (null != userProfileBean.getOffice().getDemography().getDemographyTypeBean().getDemograpgyTypeId()) {
				Long id = userProfileBean.getOffice().getDemography().getDemographyTypeBean().getDemograpgyTypeId();
				modelAndView.addObject("loggedInUserDemographyTypeId", id);
			}
			String[] parts = userEntity.getUsername().split("_");
			String value = parts[0];
			if (value.equals("school")) {
				modelAndView.addObject("loggedInUserName", value);
			} else if (value.startsWith("SED")) {
				modelAndView.addObject("loggedInUserName", "school");
			} else {
				modelAndView.addObject("loggedInUserName", userEntity.getUsername());
			}
			String roleName = "";

			Set<Role> roles = userEntity.getRoles();
			if (roles != null && !roles.isEmpty()) {
				List<Role> roleList = new ArrayList<Role>(roles);
				roleName = roleList.get(0).getRoleName();
			}

			List<DepartmentFeature> adminFeatureList = departmentFeatureService.findAllByDepartmentId(userProfileBean,
					userEntity);

			modelAndView.addObject("roleName", roleName);
			modelAndView.addObject("adminFeatureList", adminFeatureList);

		}
		return modelAndView;
	}

	@RequestMapping(value = "/dashboard", method = RequestMethod.GET)
	public ModelAndView viewDashboard(HttpServletRequest request) {

		System.out.println("Inside viewDashboard().........");

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying dashboard", user.getUsername(), user.getAuthorities());

		ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());

		String isPermissionToDownLoadReport = "N";
		if (userProfileBean != null && parentDemography != null && (parentDemography.getDemographyTypeBean()
				.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
			isPermissionToDownLoadReport = "Y";
		}
		ModelAndView modelAndView = new ModelAndView("department/dashboard");
		modelAndView.addObject("isPermissionToDownLoadReport", isPermissionToDownLoadReport);
		if (user != null) {
			logger.info("User - {}, Role - {} - Displaying home page", user.getUsername(), user.getAuthorities());
			Users userEntity = userService.findByUserName(user.getUsername());

			String[] parts = userEntity.getUsername().split("_");
			String value = parts[0];
			if (value.equals("srlm")) {
				modelAndView.addObject("loggedInUserName", value);
			}
		}
		return modelAndView;
	}

	@RequestMapping(value = "/welcome", method = RequestMethod.GET)
	public ModelAndView viewWelcome(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying welcome", user.getUsername(), user.getAuthorities());

		ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		String isPermissionToDownLoadReport = "N";
		if (userProfileBean != null && parentDemography != null && (parentDemography.getDemographyTypeBean()
				.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
			isPermissionToDownLoadReport = "Y";
		}

		ModelAndView modelAndView = new ModelAndView("department/dashboard");
		modelAndView.addObject("isPermissionToDownLoadReport", isPermissionToDownLoadReport);
		return modelAndView;

	}

//****************removing view school reference*************************************
/*	@RequestMapping(value = "/viewSchool", method = RequestMethod.GET)
	public ModelAndView viewSchool(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/viewSchool");
		return modelAndView;

	} */
//*************************************************************************************
//	@RequestMapping(value = "/viewSHG", method = RequestMethod.GET)
//	public ModelAndView viewSHG(HttpServletRequest request) {
//
//		User user = SUPUtil.getUserDetail();
//		logger.info("User - {}, Role - {} - Displaying viewSHG page", user.getUsername(), user.getAuthorities());
//
//		ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
//		DemographyBean parentDemography = CommonData.getInstance().demography
//				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
//		String isPermissionToModify = "N";
//		String isPermissionAddWCDSHG = "N";
//
//		ModelAndView modelAndView = new ModelAndView("department/dashboard");
//
//		if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//				.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
//			modelAndView = new ModelAndView("department/viewSRLMSHG");
//
//			if (userProfileBean != null
//					&& userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
//					&& parentDemography != null && ((parentDemography.getDemographyTypeBean()
//							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
//				isPermissionToModify = "Y";
//			}
//
//			if (userProfileBean != null
//					&& userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
//					&& parentDemography != null && (parentDemography.getDemographyTypeBean()
//							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
//				isPermissionAddWCDSHG = "Y";
//			}
//			modelAndView.addObject("isPermissionAddWCDSHG", isPermissionAddWCDSHG);
//			modelAndView.addObject("isPermissionToModify", isPermissionToModify);
//		} else if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//				.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
//			modelAndView = new ModelAndView("department/viewSULMSHG");
//		} else if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//				.equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
//			modelAndView = new ModelAndView("department/viewWCDSHG");
//			if (userProfileBean != null
//					&& userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)
//					&& parentDemography != null && ((parentDemography.getDemographyTypeBean()
//							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))) {
//				isPermissionToModify = "Y";
//			}
//			modelAndView.addObject("isPermissionToModify", isPermissionToModify);
//			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD))
//					&& ((parentDemography.getDemographyTypeBean()
//							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT)
//							|| (parentDemography.getDemographyTypeBean()
//									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))))) {
//				isPermissionAddWCDSHG = "Y";
//			}
//			modelAndView.addObject("isPermissionAddWCDSHG", isPermissionAddWCDSHG);
//		}
//
//		/*
//		 * else if( userProfileBean!= null &&
//		 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().
//		 * equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) { modelAndView = new
//		 * ModelAndView("department/viewSchoolSHG"); }
//		 */
//		return modelAndView;
//	}
	
	
	//****************************viewshg test **********************************************************

	@GetMapping("/viewSHG")
	public ResponseEntity<?> viewSHG(HttpServletRequest request) {

	     User user = SUPUtil.getUserDetail();
	    logger.info("User - {}, Role - {} - Displaying viewSHG page", user.getUsername(), user.getAuthorities());

	    ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
	    DemographyBean parentDemography = CommonData.getInstance().demography
	            .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());

	    String isPermissionToModify = "N";
	    String isPermissionAddWCDSHG = "N";

	    Map<String, Object> response = new LinkedHashMap<>();
	    response.put("userName", user.getUsername());
	    response.put("role", user.getAuthorities().toString());
	    response.put("department", "SRLM");

	    if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	            .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {

	        // ✅ District-level users get permission to modify
	        if (parentDemography != null && parentDemography.getDemographyTypeBean()
	                .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
	            isPermissionToModify = "Y";
	        }

	        // ✅ State-level users get permission to add
	        if (parentDemography != null && parentDemography.getDemographyTypeBean()
	                .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
	            isPermissionAddWCDSHG = "Y";
	        }
	    }

	    response.put("isPermissionAddWCDSHG", isPermissionAddWCDSHG);
	    response.put("isPermissionToModify", isPermissionToModify);

	    
	    Map<String, String> requestMap = new HashMap<>();
	    requestMap.put("searchBoxVal", request.getParameter("searchBoxVal"));
	    requestMap.put("district", request.getParameter("district"));
	    requestMap.put("block", request.getParameter("block"));
	    requestMap.put("localbody", request.getParameter("localbody"));
	    requestMap.put("isApproved", request.getParameter("isApproved"));

	    // ✅ Call Service/DAO method with Pageable (default first 1000 records)
	    Pageable pageable = PageRequest.of(0, 1000);//PageRequest.of(0, 1000);
	    
	    List<SrlmShgBean> shgList = sHGService.getSRLMSHGsInformation(pageable, userProfileBean, requestMap);
	    response.put("shgList", shgList);
	    
	    return ResponseEntity.ok(response);
	}



	//*****************************************************************************************************
	//****************************viewshg test v2**********************************************************

//		@GetMapping("/viewSHGData")
//		public ResponseEntity<?> viewSHGData(HttpServletRequest request) {
//
//		     User user = SUPUtil.getUserDetail();
//		    logger.info("User - {}, Role - {} - Displaying viewSHG page", user.getUsername(), user.getAuthorities());
//
//		    ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
//		    DemographyBean parentDemography = CommonData.getInstance().demography
//		            .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
//
//		    String isPermissionToModify = "N";
//		    String isPermissionAddWCDSHG = "N";
//
//		    Map<String, Object> response = new LinkedHashMap<>();
//		    response.put("userName", user.getUsername());
//		    response.put("role", user.getAuthorities().toString());
//		    response.put("department", "SRLM");
//
//		    boolean isBlock = parentDemography != null && parentDemography.getDemographyTypeBean()
//	                .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK;
//		    boolean isState = parentDemography != null && parentDemography.getDemographyTypeBean()
//	                .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE;
//		    boolean isDistrict = parentDemography != null && parentDemography.getDemographyTypeBean()
//	                .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT;
//		    
//		    //MP = state
//		    if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
//		            .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
//
//		        // ✅ District-level users get permission to modify
//		        if (parentDemography != null && parentDemography.getDemographyTypeBean()
//		                .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
//		            isPermissionToModify = "Y";
//		        }
//
//		        // ✅ State-level users get permission to add
//		        if (parentDemography != null && parentDemography.getDemographyTypeBean()
//		                .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
//		            isPermissionAddWCDSHG = "Y";
//		        }
//		     
//		        // ✅ BLOCK-level users get permission to add
//		        if (parentDemography != null && parentDemography.getDemographyTypeBean()
//		                .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK) {
//		            isPermissionAddWCDSHG = "Y";
//		        }
//		    }
//
//		    response.put("isPermissionAddWCDSHG", isPermissionAddWCDSHG);
//		    response.put("isPermissionToModify", isPermissionToModify);
//
//		    
//		    Map<String, String> requestMap = new HashMap<>();
//		    requestMap.put("searchBoxVal", request.getParameter("searchBoxVal"));
//		    requestMap.put("district", request.getParameter("district"));
//		    requestMap.put("block", request.getParameter("block"));
//		    requestMap.put("localbody", request.getParameter("localbody"));
//		    requestMap.put("isApproved", request.getParameter("isApproved"));
//		    requestMap.put("isBlock", isBlock ? "Y" : "N");
//		    requestMap.put("isState", isState ? "Y" : "N");
//		    requestMap.put("isDistrict", isDistrict ? "Y" : "N");
//
//		    // ✅ Call Service/DAO method with Pageable (default first 1000 records)
//		    Pageable pageable = PageRequest.of(0, 1000);
//		    List<ShgMasterRegistrationDetailsBean> shgList = sHGService.getSRLMSHGsInformationData(pageable, userProfileBean, requestMap);
//		    response.put("shgList", shgList);
//		    
//		    return ResponseEntity.ok(response);
//		}

		// add new controller 
		
		@GetMapping("/viewSHGData")
		public ResponseEntity<?> viewSHGData(HttpServletRequest request) {

		    User user = SUPUtil.getUserDetail();

		    logger.info(
		            "User - {}, Role - {} - Displaying viewSHG page",
		            user.getUsername(),
		            user.getAuthorities()
		    );

		    ProfileBean userProfileBean =
		            commonService.getLoggedInUserDetails(user, request);

		    DemographyBean parentDemography =
		            CommonData.getInstance().demography
		                    .get(userProfileBean.getOffice()
		                            .getDemography()
		                            .getDemoGraphyId());

		    String isPermissionToModify = "N";
		    String isPermissionAddWCDSHG = "N";

		    Map<String, Object> response = new LinkedHashMap<>();

		    response.put("userName", user.getUsername());
		    response.put("role", user.getAuthorities().toString());
		    response.put("department", "SRLM");

		    // ================= DEMOGRAPHY LEVEL =================

		    boolean isBlock = parentDemography != null
		            && parentDemography.getDemographyTypeBean()
		                    .getDemograpgyTypeId()
		                    == Constants.DEMOGRAPHY_TYPEID_BLOCK;

		    boolean isState = parentDemography != null
		            && parentDemography.getDemographyTypeBean()
		                    .getDemograpgyTypeId()
		                    == Constants.DEMOGRAPHY_TYPEID_STATE;

		    boolean isDistrict = parentDemography != null
		            && parentDemography.getDemographyTypeBean()
		                    .getDemograpgyTypeId()
		                    == Constants.DEMOGRAPHY_TYPEID_DISTRICT;

		    // ================= PERMISSION =================

		    if (userProfileBean != null
		            && userProfileBean.getOffice() != null
		            && userProfileBean.getOffice().getSubDepartment() != null
		            && userProfileBean.getOffice()
		                    .getSubDepartment()
		                    .getSubDepartmentCode()
		                    .equalsIgnoreCase(
		                            Constants.DEPARTMENT_CODE_SRLM)) {

		        // District-level user can modify
		        if (isDistrict) {
		            isPermissionToModify = "Y";
		        }

		        // State-level user can add
		        if (isState) {
		            isPermissionAddWCDSHG = "Y";
		        }

		        // Block-level user can add
		        if (isBlock) {
		            isPermissionAddWCDSHG = "Y";
		        }
		    }

		    response.put(
		            "isPermissionAddWCDSHG",
		            isPermissionAddWCDSHG
		    );

		    response.put(
		            "isPermissionToModify",
		            isPermissionToModify
		    );

		    // =====================================================
		    // REQUEST FILTERS
		    // =====================================================

		    Map<String, String> requestMap =
		            new LinkedHashMap<String, String>();

		    String searchBoxVal =
		            request.getParameter("searchBoxVal");

		    String district =
		            request.getParameter("district");

		    String block =
		            request.getParameter("block");

		    String localbody =
		            request.getParameter("localbody");

		    String isApproved =
		            request.getParameter("isApproved");
		    String status =
		            request.getParameter("status");

		    requestMap.put(
		            "searchBoxVal",
		            searchBoxVal
		    );

		    requestMap.put(
		            "district",
		            district
		    );

		    requestMap.put(
		            "block",
		            block
		    );

		    requestMap.put(
		            "localbody",
		            localbody
		    );

		    requestMap.put(
		            "isApproved",
		            isApproved
		    );
		    requestMap.put(
		            "status",
		            status
		    );

		    requestMap.put(
		            "isBlock",
		            isBlock ? "Y" : "N"
		    );

		    requestMap.put(
		            "isState",
		            isState ? "Y" : "N"
		    );

		    requestMap.put(
		            "isDistrict",
		            isDistrict ? "Y" : "N"
		    );

		    // =====================================================
		    // PAGINATION
		    // =====================================================

		    Integer pageNumber = 0;

		    String displayLength =
		            request.getParameter("iDisplayLength");

		    Integer pageDisplayLength = 10;

		    if (displayLength != null
		            && !displayLength.trim().isEmpty()) {

		        try {

		            pageDisplayLength =
		                    Integer.valueOf(displayLength);

		        } catch (NumberFormatException e) {

		            pageDisplayLength = 10;
		        }
		    }

		    if (pageDisplayLength <= 0) {
		        pageDisplayLength = 10;
		    }

		    String displayStart =
		            request.getParameter("iDisplayStart");

		    if (displayStart != null
		            && !displayStart.trim().isEmpty()) {

		        try {

		            pageNumber =
		                    Integer.valueOf(displayStart)
		                            / pageDisplayLength;

		        } catch (NumberFormatException e) {

		            pageNumber = 0;
		        }
		    }

		    // =====================================================
		    // SORTING
		    // =====================================================

		    String sSortCol =
		            request.getParameter("iSortCol_0");

		    String sSortDir =
		            request.getParameter("sSortDir_0");

		    String sColName = null;

		    if (sSortCol != null
		            && !sSortCol.trim().isEmpty()) {

		        sColName =
		                request.getParameter(
		                        "mDataProp_" + sSortCol
		                );
		    }

		    Sort sort;

		    if (sColName != null
		            && !sColName.trim().isEmpty()) {

		        if ("asc".equalsIgnoreCase(sSortDir)) {

		            sort = Sort.by(
		                    Sort.Direction.ASC,
		                    sColName
		            );

		        } else {

		            sort = Sort.by(
		                    Sort.Direction.DESC,
		                    sColName
		            );
		        }

		    } else {

		        // Default sorting
		        sort = Sort.by(
		                Sort.Direction.DESC,
		                "id"
		        );
		    }

		    Pageable pageable =
		            PageRequest.of(
		                    pageNumber,
		                    pageDisplayLength,
		                    sort
		            );

		    // =====================================================
		    // FETCH DATA
		    // =====================================================

		    int rowCounts = 0;

		    List<ShgMasterRegistrationDetailsBean> shgList =
		            new ArrayList<ShgMasterRegistrationDetailsBean>();

		    try {

		        if (userProfileBean != null) {

		            // First get total count
		            rowCounts =
		                    sHGService
		                            .getSRLMSHGsInformationDataCount(
		                                    pageable,
		                                    userProfileBean,
		                                    requestMap
		                            );

		            // Fetch only current page
		            if (rowCounts > 0) {

		                shgList =
		                        sHGService
		                                .getSRLMSHGsInformationData(
		                                        pageable,
		                                        userProfileBean,
		                                        requestMap
		                                );
		            }
		        }

		    } catch (Exception e) {

		        logger.error(
		                "User - "
		                        + user.getUsername()
		                        + ", Role - "
		                        + user.getAuthorities()
		                        + " - Exception while fetching SRLM SHG data",
		                e
		        );
		    }

		    // =====================================================
		    // RESPONSE (PageData fields + permission metadata)
		    // =====================================================

		    int totalPages = pageDisplayLength > 0
		            ? (int) ((rowCounts + pageDisplayLength - 1) / pageDisplayLength)
		            : (rowCounts > 0 ? 1 : 0);

		    response.put("content", shgList);
		    response.put("totalElements", rowCounts);
		    response.put("totalPages", totalPages);
		    response.put("page", pageNumber);
		    response.put("size", pageDisplayLength);
		    // dual-read aliases for older clients
		    response.put("aaData", shgList);
		    response.put("shgList", shgList);
		    response.put("iTotalRecords", rowCounts);
		    response.put("iTotalDisplayRecords", rowCounts);

		    return ResponseEntity.ok(ApiResponse.ok("SHG data fetched successfully", response));
		}
		
		


		//*****************************************************************************************************

	
	
//*********************removing shgSchoolMapping reference**************************************
/*	@RequestMapping(value = "/shgSchoolMapping", method = RequestMethod.GET)
	public ModelAndView shgSchoolMapping(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying shgSchool Mapping page ", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/shgSchoolMapping");
		return modelAndView;

	} */
//************************************************************************************************
	@RequestMapping(value = "/viewMyDepartmentUser", method = RequestMethod.GET)
	public ModelAndView viewMyDepartmentUser(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSHG page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/viewMyDepartmentUser");

		String isPermissionAddDepartmentUser = "N";
		String isPermissionToApproveDigitalSing = "N";

		if (user != null) {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)))
					|| ((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
							&& ((parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT)
									|| (parentDemography.getDemographyTypeBean()
											.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)))
					|| ((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
							&& ((parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT)
									|| (parentDemography.getDemographyTypeBean()
											.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)))
					|| ((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD))
							&& ((parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)))))

			{
				isPermissionAddDepartmentUser = "Y";
			}

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& (userProfileBean.getUserDepartment().getIsFinanceUser().longValue() == Constants.LONG_ONE)
					&& (parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))

			)) {
				isPermissionToApproveDigitalSing = "Y";
			}

		}
		modelAndView.addObject("isPermissionAddDepartmentUser", isPermissionAddDepartmentUser);
		modelAndView.addObject("isPermissionToApproveDigitalSing", isPermissionToApproveDigitalSing);
		return modelAndView;
	}

//**********************removing view uniform order reference******************************
	
/*	@RequestMapping(value = "/viewUniformOrder", method = RequestMethod.GET)
	public ModelAndView viewUniformOrder(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		String isSRLM = "N";
		if (user != null) {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)))

			)) {
				isSRLM = "Y";
			}

		}
		ModelAndView modelAndView = new ModelAndView("department/viewUniformOrder");
		String isPermissionGenerateBulkFile = "N";
		// if(user!=null){

		/*
		 * ProfileBean userProfileBean =
		 * commonService.getLoggedInUserDetails(user,request); DemographyBean
		 * parentDemography =
		 * CommonData.getInstance().demography.get(userProfileBean.getOffice().
		 * getDemography().getDemoGraphyId()); if( parentDemography!=null && ( (
		 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().
		 * equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) && (
		 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId()
		 * ==Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK )) ) ) ) {
		 * isPermissionGenerateBulkFile= "Y"; }
		 *
		 *
		 * if( parentDemography!=null && ( (
		 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().
		 * equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) && (
		 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId()
		 * ==Constants.DEMOGRAPHY_TYPEID_STATE )) ) ) ) { isPermissionGenerateBulkFile=
		 * "Y"; }
		 *
		 *
		 * String errormsg =
		 * SUPUtil.isPermissionToCreateAndApproveWorkOrder(userProfileBean) ;
		 *
		 */
		// }
		// modelAndView.addObject("isPermissionGenerateBulkFile",isPermissionGenerateBulkFile);
/*		modelAndView.addObject("isSRLM", isSRLM);
		return modelAndView;
	} */
//*********************************************************************************************

//**************************removing view uniform order draft reference************************
/*	@RequestMapping(value = "/viewUniformOrderDraft", method = RequestMethod.GET)
	public ModelAndView viewUniformOrderDraft(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewUniformOrderDraft Page", user.getUsername(),
				user.getAuthorities());
		String isSRLM = "N";
		String isPermissionApproveOrder = "N";
		if (user != null) {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)))

			)) {
				isSRLM = "Y";
			}

			if (parentDemography != null && ((parentDemography.getDemographyTypeBean()
					.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT
					|| parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))

			) {
				isPermissionApproveOrder = "Y";
			}

		}

		ModelAndView modelAndView = new ModelAndView("department/viewUniformOrderDraft");
		modelAndView.addObject("isSRLM", isSRLM);
		modelAndView.addObject("isPermissionApproveOrder", isPermissionApproveOrder);
		return modelAndView;
	} */
//**********************************************************************************************

//********************removing initiateAdvancePayment reference***********************************
/*	@RequestMapping(value = "/initiateAdvancePayment", method = RequestMethod.GET)
	public ModelAndView initiateAdvancePayment(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/initiateAdvancePayment");
		String isPermissionGenerateBulkFile = "N";
		if (user != null) {

			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE
							|| parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			String errormsg = SUPUtil.isPermissionToCreateAndApproveWorkOrder(userProfileBean);

		}
		modelAndView.addObject("isPermissionGenerateBulkFile", isPermissionGenerateBulkFile);
		return modelAndView;
	} */

	//***************************************************************************************************
	
//***********************removing initiateAdvancePaymentPFMS reference***********************************
/*	@RequestMapping(value = "/initiateAdvancePaymentPFMS", method = RequestMethod.GET)
	public ModelAndView initiateAdvancePaymentPFMS(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/initiateAdvancePaymentPFMS");
		String isPermissionGenerateBulkFile = "N";
		if (user != null) {

			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE
							|| parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			String errormsg = SUPUtil.isPermissionToCreateAndApproveWorkOrder(userProfileBean);

		}
		modelAndView.addObject("isPermissionGenerateBulkFile", isPermissionGenerateBulkFile);
		return modelAndView;
	} */
//********************************************************************************************************
	@RequestMapping(value = "/orderCancellation", method = RequestMethod.GET)
	public ModelAndView orderCancellation(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/orderCancellation");
		String isPermissionGenerateBulkFile = "N";
		if (user != null) {

			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE
							|| parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			String errormsg = SUPUtil.isPermissionToCreateAndApproveWorkOrder(userProfileBean);

		}
		modelAndView.addObject("isPermissionGenerateBulkFile", isPermissionGenerateBulkFile);
		return modelAndView;
	}

	@RequestMapping(value = "/cancelOrder", method = RequestMethod.GET)
	public ModelAndView cancelOrder(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/cancelOrder");
		String isPermissionGenerateBulkFile = "N";
		if (user != null) {

			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE
							|| parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			String errormsg = SUPUtil.isPermissionToCreateAndApproveWorkOrder(userProfileBean);

		}
		modelAndView.addObject("isPermissionGenerateBulkFile", isPermissionGenerateBulkFile);
		return modelAndView;
	}

// Vishal
//*********************removing initiateFinalPaymentPFMS reference**********************************
	
/*	@RequestMapping(value = "/initiateFinalPaymentPFMS", method = RequestMethod.GET)
	public ModelAndView initiateFinalPaymentPFMS(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/initiateFinalPaymentPFMS");
		String isPermissionGenerateBulkFile = "N";
		if (user != null) {

			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE
							|| parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			String errormsg = SUPUtil.isPermissionToCreateAndApproveWorkOrder(userProfileBean);

			modelAndView.addObject("declaration", userProfileBean.getDeclaration());
		}

		modelAndView.addObject("isPermissionGenerateBulkFile", isPermissionGenerateBulkFile);
		return modelAndView;
	} */
//*********************************************************************************************
	/*
	 * @RequestMapping(value = "/unmapping", method = RequestMethod.GET) public
	 * ModelAndView unmapping() { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Displaying viewSchool Page",
	 * user.getUsername(), user.getAuthorities()); ModelAndView modelAndView = new
	 * ModelAndView("department/unmapping");
	 *
	 *
	 * String isPermissionGenerateBulkFile = "N"; if (user != null) {
	 *
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); DemographyBean parentDemography =
	 * CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId()); if
	 * (parentDemography != null &&
	 * (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))))) {
	 * isPermissionGenerateBulkFile = "Y"; }
	 *
	 * if (parentDemography != null &&
	 * (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
	 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))))) {
	 * isPermissionGenerateBulkFile = "Y"; }
	 *
	 * String errormsg =
	 * SUPUtil.isPermissionToCreateAndApproveWorkOrder(userProfileBean);
	 *
	 * } modelAndView.addObject("isPermissionGenerateBulkFile",
	 * isPermissionGenerateBulkFile);
	 *
	 * return modelAndView; }
	 */

	@RequestMapping(value = "/bankmaster", method = RequestMethod.GET)
	public ModelAndView bankmaster() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/bankmaster");

		return modelAndView;
	}

	@RequestMapping(value = "/sessionMaster", method = RequestMethod.GET)
	public ModelAndView sessionMaster() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/sessionMaster");

		return modelAndView;
	}

	@RequestMapping(value = "/viewSHGsrlm", method = RequestMethod.GET)
	public ModelAndView viewSHGsrlm() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/viewSHGsrlm");

		return modelAndView;
	}
//***************removing SULM reference*********************************************************
/*	@RequestMapping(value = "/viewSHGsulm", method = RequestMethod.GET)
	public ModelAndView viewSHGsulm() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/viewSHGsulm");

		return modelAndView;
	} */
//************************************************************************************************
	@RequestMapping(value = "/initiateIntermediatePayment", method = RequestMethod.GET)
	public ModelAndView initiateIntermediatePayment(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/initiateIntermediatePayment");
		String isPermissionGenerateBulkFile = "N";
		if (user != null) {

			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			String errormsg = SUPUtil.isPermissionToCreateAndApproveWorkOrder(userProfileBean);

		}
		modelAndView.addObject("isPermissionGenerateBulkFile", isPermissionGenerateBulkFile);
		return modelAndView;
	}

//**************************removing initiateFinalPayment**************************************	
/*	@RequestMapping(value = "/initiateFinalPayment", method = RequestMethod.GET)
	public ModelAndView initiateFinalPayment(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/initiateFinalPayment");
		String isPermissionGenerateBulkFile = "N";
		if (user != null) {

			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))))) {
				isPermissionGenerateBulkFile = "Y";
			}

			String errormsg = SUPUtil.isPermissionToCreateAndApproveWorkOrder(userProfileBean);

			modelAndView.addObject("declaration", userProfileBean.getDeclaration());
		}

		modelAndView.addObject("isPermissionGenerateBulkFile", isPermissionGenerateBulkFile);
		return modelAndView;
	} */
//************************************************************************************
	
//****************removing 	UniformColor reference*************************************
/*	@RequestMapping(value = "/viewUniformColor", method = RequestMethod.GET)

	public ModelAndView viewUniformColor(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/viewUniformColor");
		return modelAndView;

	}*/
//*************************************************************************************

//************removing payment file reference******************************************
/*	@RequestMapping(value = "/viewPaymentFile", method = RequestMethod.GET)
	public ModelAndView viewPaymentFile(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying view Payment File status Page", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/viewPaymentFile");
		return modelAndView;

	} */
//***********************************************************************************

//***************removing payment file PFMS******************************************
/*	@RequestMapping(value = "/viewPaymentFilePFMS", method = RequestMethod.GET)
	public ModelAndView viewPaymentFilePFMS(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying view Payment File status Page", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/viewPaymentFilePFMS");
		return modelAndView;

	}*/
//***********************************************************************************

//*********************removing unmapping reference************************************
/*	@RequestMapping(value = "/unmapping", method = RequestMethod.GET)
	public ModelAndView unmapping() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/unmapping");

		return modelAndView;
	} */
//**************************************************************************************
	/*
	 * @RequestMapping(value = "/paymentFileDetail/{id}", method =
	 * RequestMethod.GET)
	 * 
	 * public ModelAndView paymentFileDetail(@PathVariable String id,
	 * HttpServletRequest request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Displaying Payment File Detail Page",
	 * user.getUsername(), user.getAuthorities()); ModelAndView modelAndView = new
	 * ModelAndView("department/paymentFileDetail"); // String reqParam =
	 * (!StringUtils.isEmpty(request.getParameter("reqParam")) //
	 * )?request.getParameter("reqParam") :null; // if(reqParam!=null)reqParam =
	 * SUPUtil.decryptParam(reqParam); String isPermissionApprovePaymentFile = "N";
	 * if (user != null) {
	 * 
	 * boolean isValidToprocessPayment = true; ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); String fileId =
	 * SUPUtil.decryptParam(id); if (null != fileId && NumberUtils.isNumber(fileId))
	 * { SBIFileMasterBean sbiFileMasterBean =
	 * commonService.fetchFileMasterByFileId(Long.valueOf(fileId)); Long
	 * fileCreatedBy = sbiFileMasterBean.getCreatedById(); ProfileBean
	 * creatorProfileBean = new ProfileBean(); if (null != fileCreatedBy) {
	 * creatorProfileBean = commonService.getuserProfile(fileCreatedBy); } String
	 * permission = SUPUtil.isPermissionToIssuePaymentOrder(userProfileBean,
	 * creatorProfileBean); if (permission != null) { isValidToprocessPayment =
	 * false; }
	 * 
	 * if (isValidToprocessPayment) { isPermissionApprovePaymentFile = "Y"; } } }
	 * modelAndView.addObject("isPermissionApprovePaymentFile",
	 * isPermissionApprovePaymentFile); return modelAndView; }
	 */

	/*
	 * @RequestMapping(value = "/paymentFileDetailPFMS/{id}", method =
	 * RequestMethod.GET) public ModelAndView paymentFileDetailPFMS(@PathVariable
	 * String id, HttpServletRequest request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Displaying Payment File Detail Page",
	 * user.getUsername(), user.getAuthorities()); ModelAndView modelAndView = new
	 * ModelAndView("department/paymentFileDetailPFMS");
	 * 
	 * String isPermissionApprovePaymentFile = "N"; if (user != null) {
	 * 
	 * boolean isValidToprocessPayment = true; ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); String fileId =
	 * SUPUtil.decryptParam(id); if (null != fileId && NumberUtils.isNumber(fileId))
	 * { SBIFileMasterBean sbiFileMasterBean =
	 * commonService.fetchFileMasterByFileId(Long.valueOf(fileId)); Long
	 * fileCreatedBy = sbiFileMasterBean.getCreatedById(); ProfileBean
	 * creatorProfileBean = new ProfileBean(); if (null != fileCreatedBy) {
	 * creatorProfileBean = commonService.getuserProfile(fileCreatedBy); }
	 * 
	 * String permission = SUPUtil.isPermissionToIssuePaymentOrder(userProfileBean,
	 * creatorProfileBean); if(permission!=null) { isValidToprocessPayment =false; }
	 *
	 *
	 * if(isValidToprocessPayment) { isPermissionApprovePaymentFile= "Y"; }
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId()); if
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED) &&
	 * parentDemography.getDemographyTypeBean().getDemograpgyTypeId() .longValue()
	 * == Constants.DEMOGRAPHY_TYPEID_STATE &&
	 * userProfileBean.getUserDepartment().getIsFinanceUser() != null &&
	 * userProfileBean.getUserDepartment().getIsFinanceUser().longValue() == 2L) {
	 * 
	 * isPermissionApprovePaymentFile = "Y"; } } }
	 * modelAndView.addObject("isPermissionApprovePaymentFile",
	 * isPermissionApprovePaymentFile); return modelAndView; }
	 */

	@RequestMapping(value = "/paymentFileDetailsForView/{id}", method = RequestMethod.GET)
	public ModelAndView paymentFileDetailsForView(@PathVariable String id, HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Payment File Detail Page", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/paymentFileDetailsForView");
		// String reqParam = (!StringUtils.isEmpty(request.getParameter("reqParam"))
		// )?request.getParameter("reqParam") :null;
		// if(reqParam!=null)reqParam = SUPUtil.decryptParam(reqParam);
		/*
		 * String isPermissionApprovePaymentFile= "N"; if(user!=null){
		 *
		 * boolean isValidToprocessPayment =true; ProfileBean userProfileBean =
		 * commonService.getLoggedInUserDetails(user,request);
		 *
		 * if(null != id && NumberUtils.isNumber(id)) { SBIFileMasterBean
		 * sbiFileMasterBean = commonService.fetchFileMasterByFileId(Long.valueOf(id));
		 * Long fileCreatedBy = sbiFileMasterBean.getCreatedById(); ProfileBean
		 * creatorProfileBean = new ProfileBean(); if(null != fileCreatedBy) {
		 * creatorProfileBean = commonService.getuserProfile(fileCreatedBy); } String
		 * permission = SUPUtil.isPermissionToIssuePaymentOrder(userProfileBean,
		 * creatorProfileBean);
		 *
		 * if(permission!=null) { isValidToprocessPayment =false; }
		 * if(isValidToprocessPayment) { isPermissionApprovePaymentFile= "Y"; } } }
		 * modelAndView.addObject("isPermissionApprovePaymentFile",
		 * isPermissionApprovePaymentFile);
		 */ return modelAndView;
	}

	/*
	 * @RequestMapping(value = "/fetchPaymentFileDetailByFileId/{id}", method =
	 * RequestMethod.GET, produces = "application/json;charset=UTF-8") public String
	 * fetchPaymentFileDetailByFileId(@PathVariable String id, HttpServletRequest
	 * request) { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Displaying Payment File Detail Page",
	 * user.getUsername(), user.getAuthorities());
	 * 
	 * Long fileId = Long.parseLong(SUPUtil.decryptParam(id));
	 * 
	 * PaymentFileDeatailJson json = null;
	 * 
	 * if (user != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); json =
	 * uniformOrderService.getPaymentFileDetailByFileId(userProfileBean, fileId); }
	 * 
	 * Gson gson = new GsonBuilder().setPrettyPrinting().create(); String
	 * jsonResponse = gson.toJson(json); return jsonResponse;
	 * 
	 * }
	 */
	/*
	 * @RequestMapping(value = "/fetchPaymentFileDetailByFileIdPFMS/{id}", method =
	 * RequestMethod.GET, produces = "application/json;charset=UTF-8") public String
	 * fetchPaymentFileDetailByFileIdPFMS(@PathVariable String id,
	 * HttpServletRequest request) { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Displaying Payment File Detail Page",
	 * user.getUsername(), user.getAuthorities());
	 * 
	 * Long fileId = Long.parseLong(SUPUtil.decryptParam(id));
	 * 
	 * PaymentFileDeatailJson json = null;
	 * 
	 * if (user != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); json =
	 * uniformOrderService.getPFMSPaymentFileDetailByFileId(userProfileBean,
	 * fileId); }
	 * 
	 * Gson gson = new GsonBuilder().setPrettyPrinting().create(); String
	 * jsonResponse = gson.toJson(json); return jsonResponse;
	 * 
	 * }
	 */

	/*
	 * @RequestMapping(value = "/fetchPaymentFileDetail", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchPaymentFileDetail(HttpServletRequest
	 * request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching Fetch Payment File Detail ",
	 * user.getUsername(), user.getAuthorities()); PaymentFileDeatailJson json = new
	 * PaymentFileDeatailJson(); // String sessionId = "1"; try { String
	 * searchBoxVal = request.getParameter("searchBoxVal"); String status =
	 * request.getParameter("status"); String reqParam =
	 * request.getParameter("reqParam"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String educationBlock =
	 * request.getParameter("educationblock"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("status",
	 * status); requestMap.put("reqParam", reqParam); requestMap.put("district",
	 * district); requestMap.put("localbody", localbody); requestMap.put("block",
	 * block); requestMap.put("educationBlock", educationBlock); //
	 * requestMap.put("session", sessionId); String sSortCol =
	 * request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SbiFileDetailBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts =
	 * uniformOrderService.getPaymentFileDetailCounts(pageable, userProfileBean,
	 * requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getPaymentFileDetail(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */
	/*
	 * @RequestMapping(value = "/fetchPaymentFileInformation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchPaymentFileInformation(HttpServletRequest
	 * request) throws Exception { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching Payment File Information",
	 * user.getUsername(), user.getAuthorities()); PaymentFileJson json = new
	 * PaymentFileJson(); String sessionId = "1";
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * status = request.getParameter("status"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String educationBlock =
	 * request.getParameter("educationblock"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("status",
	 * status); requestMap.put("district", district); requestMap.put("localbody",
	 * localbody); requestMap.put("block", block); requestMap.put("educationBlock",
	 * educationBlock); requestMap.put("session", sessionId); String sSortCol =
	 * request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SBIFileMasterBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) { rowCounts =
	 * uniformOrderService.getPaymentFileInformationCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getPaymentFileInformation(pageable, userProfileBean,
	 * requestMap); } }
	 * 
	 * } json.setiTotalDisplayRecords(rowCounts); json.setiTotalRecords(rowCounts);
	 * json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	/*
	 * @RequestMapping(value = "/fetchPaymentFileInformationPFMS", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String
	 * fetchPaymentFileInformationPFMS(HttpServletRequest request) throws Exception
	 * { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching Payment File Information",
	 * user.getUsername(), user.getAuthorities()); PaymentFileJson json = new
	 * PaymentFileJson();
	 * 
	 * try {
	 * 
	 * // String sessionId = "3";
	 * 
	 * String sessionId = request.getParameter("sessionId"); String searchBoxVal =
	 * request.getParameter("searchBoxVal");
	 * 
	 * String status = request.getParameter("status"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String educationBlock =
	 * request.getParameter("educationblock"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("status",
	 * status); requestMap.put("district", district); requestMap.put("localbody",
	 * localbody); requestMap.put("block", block); requestMap.put("educationBlock",
	 * educationBlock); requestMap.put("sessionId", sessionId); String sSortCol =
	 * request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SBIFileMasterBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) { rowCounts =
	 * uniformOrderService.getPaymentFileInformationCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getPaymentFileInformation(pageable, userProfileBean,
	 * requestMap); } }
	 * 
	 * } json.setiTotalDisplayRecords(rowCounts); json.setiTotalRecords(rowCounts);
	 * json.setAaData(bean);
	 * 
	 * } catch (Exception e) {
	 * 
	 * String errorMsg = e.getMessage(); logger.error("User - " + user.getUsername()
	 * + ", Role - " + user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	/*
	 * @RequestMapping(value = "/fetchPaymentFileDetailByFileIdForView/{id}", method
	 * = RequestMethod.GET) public String
	 * fetchPaymentFileDetailByFileIdForView(@PathVariable String id,
	 * HttpServletRequest request) throws Exception { user =
	 * SUPUtil.getUserDetail(); Long fileId =
	 * Long.parseLong(SUPUtil.decryptParam(id));
	 * logger.info("User - {}, Role - {} - Fetching Payment File Information",
	 * user.getUsername(), user.getAuthorities()); PaymentFileForViewJson json = new
	 * PaymentFileForViewJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * status = request.getParameter("status"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String educationBlock =
	 * request.getParameter("educationblock"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("status",
	 * status); requestMap.put("district", district); requestMap.put("localbody",
	 * localbody); requestMap.put("block", block); requestMap.put("educationBlock",
	 * educationBlock); String sSortCol = request.getParameter("iSortCol_0"); String
	 * sSortDir = request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol); String iDisplayLength =
	 * request.getParameter("iDisplayLength"); String page =
	 * request.getParameter("page"); // Fetch the page number from client Integer
	 * pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SbiFileDetailBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) { rowCounts =
	 * uniformOrderService.getPaymentFiledetailsByIdCounts(pageable,
	 * userProfileBean, requestMap, fileId); if (rowCounts > 0) { bean =
	 * uniformOrderService.getPaymentFiledetailsByIdList(pageable, userProfileBean,
	 * requestMap, fileId); } }
	 * 
	 * } json.setiTotalDisplayRecords(rowCounts); json.setiTotalRecords(rowCounts);
	 * json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	@RequestMapping(value = "/officersInfoXlsExport", method = RequestMethod.POST)
	public void searchBox(HttpServletRequest request, HttpServletResponse response) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetching User Details for Edit Profile", user.getUsername(),
				user.getAuthorities());

	}

	@RequestMapping(value = "/fetchDepartmentUserDetail", method = RequestMethod.GET)
	public ProfileBean fetchDepartmentUserDetail(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetching User Details for Edit Profile", user.getUsername(),
				user.getAuthorities());
		return commonService.getLoggedInUserDetails(user, request);
	}

	/*
	 * @RequestMapping(value = "/fetchUniformColorList", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchUniformColorList(HttpServletRequest request)
	 * throws Exception { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My Department User List",
	 * user.getUsername(), user.getAuthorities()); UniformColorJson jsonResponse =
	 * new UniformColorJson();
	 * 
	 * try {
	 * 
	 * String searchBoxVal = request.getParameter("searchBoxVal"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String educationBlock =
	 * request.getParameter("educationBlock"); String psUniformColor =
	 * request.getParameter("psUniformColor"); String msUniformColor =
	 * request.getParameter("msUniformColor");
	 * 
	 * int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("district",
	 * district); requestMap.put("localbody", localbody); requestMap.put("block",
	 * block); requestMap.put("educationBlock", educationBlock);
	 * requestMap.put("psUniformColor", psUniformColor);
	 * requestMap.put("msUniformColor", msUniformColor);
	 * 
	 * String sSortCol = request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String iDisplayLength =
	 * request.getParameter("iDisplayLength"); String page =
	 * request.getParameter("page"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0; // Fetch Page
	 * display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<Map> bean = new ArrayList<>(); if (user != null) { ProfileBean
	 * userProfileBean = commonService.getLoggedInUserDetails(user, request);
	 * 
	 * rowCounts = commonService.getUniformColorRowCount(pageable, userProfileBean,
	 * requestMap); if (rowCounts > 0) { bean =
	 * commonService.getUniformColorRow(pageable, userProfileBean, requestMap); } }
	 * jsonResponse.setiTotalDisplayRecords(rowCounts);
	 * jsonResponse.setiTotalRecords(rowCounts); jsonResponse.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String responseJson =
	 * gson.toJson(jsonResponse); return responseJson; }
	 */

	@RequestMapping(value = "/fetchMyDepartmentUser", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<com.mapit.sup.trade.dto.PageData<UserDepartmentBean>>> fetchMyDepartmentUser(
			HttpServletRequest request) throws Exception {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Fetching My Department User List", user.getUsername(),
				user.getAuthorities());

		try {
			String searchBoxVal = request.getParameter("searchBoxVal");
			String status = request.getParameter("status");
			String district = request.getParameter("district");
			String localbody = request.getParameter("localbody");
			String block = request.getParameter("block");
			String educationBlock = request.getParameter("educationblock");
			String departmentApproveStatus = request.getParameter("departmentApproveStatus");
			String bankApproveStatus = request.getParameter("bankApproveStatus");

			int rowCounts = 0;

			Map<String, String> requestMap = new LinkedHashMap<String, String>();
			requestMap.put("searchBoxVal", searchBoxVal);
			requestMap.put("status", status);
			requestMap.put("district", district);
			requestMap.put("localbody", localbody);
			requestMap.put("block", block);
			requestMap.put("educationBlock", educationBlock);
			requestMap.put("departmentApproveStatus", departmentApproveStatus);
			requestMap.put("bankApproveStatus", bankApproveStatus);

			String sSortCol = request.getParameter("iSortCol_0");
			String sSortDir = request.getParameter("sSortDir_0");
			String sColName = request.getParameter("mDataProp_" + sSortCol);

			Integer pageNumber = 0;
			Integer pageDisplayLength = Integer.valueOf(request.getParameter("iDisplayLength"));

			if (null != request.getParameter("iDisplayStart")) {
				pageNumber = (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
			}

			Sort sort = null;
			if (sColName != null) {
				if (StringUtils.equals("asc", sSortDir)) {
					sort = Sort.by(Direction.ASC, sColName);
				} else {
					sort = Sort.by(Direction.DESC, sColName);
				}
			} else {
				sort = Sort.by(Direction.DESC, "id");
			}

			Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
			List<UserDepartmentBean> bean = new ArrayList<>();
			if (user != null) {
				ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);

				rowCounts = departmentUserService.getMyDepartmentUserRowCount(pageable, userProfileBean, requestMap);
				if (rowCounts > 0) {
					bean = departmentUserService.getMyDepartmentUser(pageable, userProfileBean, requestMap);
				}
			}
			return ResponseEntity.ok(ApiResponse.ok("Department users fetched successfully",
					com.mapit.sup.trade.dto.PageData.of(bean, rowCounts, pageNumber, pageDisplayLength)));
		} catch (Exception e) {
			String errorMsg = e.getMessage();
			logger.error("User - " + user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
			return ResponseEntity.ok(ApiResponse.fail("Failed to fetch department users"));
		}
	}

	/*
	 * @RequestMapping(value = "/fetchSchoolInformation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchSchoolInformation(HttpServletRequest
	 * request) throws Exception { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities()); SchoolMasterJson json = new
	 * SchoolMasterJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * status = request.getParameter("status"); String ruralurban =
	 * request.getParameter("ruralurban"); String orderStatus2020 =
	 * request.getParameter("orderStatus2020"); String schoolDataFinalized =
	 * request.getParameter("schoolDataFinalized"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String educationBlock =
	 * request.getParameter("educationblock"); String sessionId =
	 * request.getParameter("sessionId"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("status",
	 * status); requestMap.put("ruralurban", ruralurban);
	 * requestMap.put("orderStatus2020", orderStatus2020);
	 * requestMap.put("schoolDataFinalized", schoolDataFinalized);
	 * requestMap.put("district", district); requestMap.put("localbody", localbody);
	 * requestMap.put("block", block); requestMap.put("educationBlock",
	 * educationBlock); requestMap.put("sessionId", sessionId); String sSortCol =
	 * request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SchoolMasterBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts =
	 * schoolMasterService.getSchoolInformationCounts(pageable, userProfileBean,
	 * requestMap); if (rowCounts > 0) { bean =
	 * schoolMasterService.getSchoolInformation(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */
	/*
	 * @RequestMapping(value = "/fetchSchoolBucketByLocation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchSchoolBucketByLocation(HttpServletRequest
	 * request) throws Exception { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities()); SchoolMasterJson json = new
	 * SchoolMasterJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * district = request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String educationBlock =
	 * request.getParameter("educationblock");
	 * 
	 * String shgGroupCode = request.getParameter("shgGroupCode"); String latitude =
	 * request.getParameter("latitude"); String longitude =
	 * request.getParameter("longitude");
	 * 
	 * String sessionId = request.getParameter("sessionId");
	 * 
	 * int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal);
	 * requestMap.put("orderStatus2020", "N"); requestMap.put("schoolDataFinalized",
	 * "Y"); requestMap.put("district", district); requestMap.put("localbody",
	 * localbody); requestMap.put("block", block); requestMap.put("educationBlock",
	 * educationBlock);
	 * 
	 * requestMap.put("shgGroupCode", shgGroupCode); requestMap.put("latitude",
	 * latitude); requestMap.put("longitude", longitude);
	 * 
	 * if (StringUtils.isNotBlank(sessionId)) { requestMap.put("sessionId",
	 * sessionId); } else { // requestMap.put("sessionId",
	 * schoolMasterService.fetchDefaultSessionId()); requestMap.put("sessionId",
	 * "0");
	 * 
	 * }
	 * 
	 * String sSortCol = request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0; String
	 * iDisplayLength = (null != request.getParameter("iDisplayLength")) ?
	 * request.getParameter("iDisplayLength") : "500000";
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(iDisplayLength);
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SchoolMasterBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts =
	 * schoolMasterService.getfetchSchoolBucketByLocationCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * schoolMasterService.getfetchSchoolBucketByLocation(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	/*
	 * @RequestMapping(value = "/fetchOrderInformation", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchOrderInformation(HttpServletRequest request)
	 * throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities()); SchoolUniformOrderJson json = new
	 * SchoolUniformOrderJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * orderstatus = request.getParameter("orderstatus"); String
	 * intermediatePaymentStatus =
	 * request.getParameter("intermediatePaymentStatus"); String ruralurban =
	 * request.getParameter("ruralurban"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String subDepartment =
	 * request.getParameter("subDepartment"); String sessionId =
	 * request.getParameter("sessionId"); String deliveredStatus =
	 * request.getParameter("deliveredStatus"); String projectedAdvanePayment =
	 * request.getParameter("projectedAdvancePayment"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("orderstatus",
	 * orderstatus); requestMap.put("intermediatePaymentStatus",
	 * intermediatePaymentStatus); requestMap.put("ruralurban", ruralurban);
	 * requestMap.put("district", district); requestMap.put("localbody", localbody);
	 * requestMap.put("subDepartment", subDepartment); requestMap.put("block",
	 * block); requestMap.put("sessionId", sessionId);
	 * requestMap.put("deliveredStatus", deliveredStatus);
	 * requestMap.put("projectedAdvancePayment", projectedAdvanePayment); String
	 * sSortCol = request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SchoolUniformOrderBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts = uniformOrderService.getOrderInformationCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getOrderInformation(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 * 
	 * ASHISH UPDATE PAYMENT STATUS FOR MAKER
	 * 
	 * @RequestMapping(value = "/fetchOrderInformationMaker", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchOrderInformationMaker(HttpServletRequest
	 * request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities()); SchoolUniformOrderJson json = new
	 * SchoolUniformOrderJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * orderstatus = request.getParameter("orderstatus"); String
	 * intermediatePaymentStatus =
	 * request.getParameter("intermediatePaymentStatus"); String ruralurban =
	 * request.getParameter("ruralurban"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String subDepartment =
	 * request.getParameter("subDepartment"); String sessionId =
	 * request.getParameter("sessionId"); String deliveredStatus =
	 * request.getParameter("deliveredStatus"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("orderstatus",
	 * orderstatus); requestMap.put("intermediatePaymentStatus",
	 * intermediatePaymentStatus); requestMap.put("ruralurban", ruralurban);
	 * requestMap.put("district", district); requestMap.put("localbody", localbody);
	 * requestMap.put("subDepartment", subDepartment); requestMap.put("block",
	 * block); requestMap.put("sessionId", sessionId);
	 * requestMap.put("deliveredStatus", deliveredStatus); String sSortCol =
	 * request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SchoolUniformOrderBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts =
	 * uniformOrderService.getOrderInformationCountssMaker(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getOrderInformationnMaker(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	/*
	 * @RequestMapping(value = "/fetchDraftOrderInformation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchDraftOrderInformation(HttpServletRequest
	 * request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching fetchDraftOrderInformation ",
	 * user.getUsername(), user.getAuthorities()); SchoolUniformOrderJson json = new
	 * SchoolUniformOrderJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * orderstatus = request.getParameter("orderstatus"); String
	 * intermediatePaymentStatus =
	 * request.getParameter("intermediatePaymentStatus"); String ruralurban =
	 * request.getParameter("ruralurban"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String subDepartment =
	 * request.getParameter("subDepartment"); String sessionId =
	 * request.getParameter("sessionId"); String deliveredStatus =
	 * request.getParameter("deliveredStatus"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("orderstatus",
	 * orderstatus); requestMap.put("intermediatePaymentStatus",
	 * intermediatePaymentStatus); requestMap.put("ruralurban", ruralurban);
	 * requestMap.put("district", district); requestMap.put("localbody", localbody);
	 * requestMap.put("subDepartment", subDepartment); requestMap.put("block",
	 * block); requestMap.put("sessionId", sessionId);
	 * requestMap.put("deliveredStatus", deliveredStatus); String sSortCol =
	 * request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SchoolUniformOrderBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts =
	 * uniformOrderService.getOrderDraftInformationCounts(pageable, userProfileBean,
	 * requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getOrderDraftInformation(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	/*
	 * @RequestMapping(value = "/fetchInitiateAdvancePayment", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchInitiateAdvancePayment(HttpServletRequest
	 * request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities()); SchoolUniformOrderJson json = new
	 * SchoolUniformOrderJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * orderstatus = request.getParameter("orderstatus"); String ruralurban =
	 * request.getParameter("ruralurban"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String subDepartment =
	 * request.getParameter("subDepartment"); String isPaymentFailedRetry =
	 * request.getParameter("isPaymentFailedRetry"); // Only for Session 1 Advance
	 * Payment can be initiate String sessionId = "1";//
	 * request.getParameter("sessionId"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("paymentType",
	 * "Advance"); requestMap.put("isPaymentFailedRetry", isPaymentFailedRetry);
	 * requestMap.put("orderstatus", orderstatus); requestMap.put("ruralurban",
	 * ruralurban); requestMap.put("district", district);
	 * requestMap.put("localbody", localbody); requestMap.put("subDepartment",
	 * subDepartment); requestMap.put("block", block); requestMap.put("sessionId",
	 * sessionId); String sSortCol = request.getParameter("iSortCol_0"); String
	 * sSortDir = request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SchoolUniformOrderBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts = uniformOrderService.getOrderInformationCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getOrderInformation(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */
	/*
	 * @RequestMapping(value = "/projectedAdvancePayment", method =
	 * RequestMethod.GET) public ModelAndView projectedAdvancePayment() { user =
	 * SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Displaying viewSchool Page",
	 * user.getUsername(), user.getAuthorities()); ModelAndView modelAndView = new
	 * ModelAndView("department/projectedAdvancePayment");
	 * 
	 * return modelAndView; }
	 */

	/*
	 * @RequestMapping(value = "/updatePaymentStatus", method = RequestMethod.GET)
	 * public ModelAndView updatePaymentStatus() { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Displaying viewSchool Page",
	 * user.getUsername(), user.getAuthorities()); ModelAndView modelAndView = new
	 * ModelAndView("department/updatePaymentStatus");
	 * 
	 * return modelAndView; }
	 */

	/*
	 * @RequestMapping(value = "/fetchInitiateAdvancePaymentPFMS", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String
	 * fetchInitiateAdvancePaymentPFMS(HttpServletRequest request) throws Exception
	 * {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities()); SchoolUniformOrderJson json = new
	 * SchoolUniformOrderJson();
	 * 
	 * try {
	 * 
	 * String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * orderstatus = request.getParameter("orderstatus"); String ruralurban =
	 * request.getParameter("ruralurban"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String subDepartment =
	 * request.getParameter("subDepartment"); String isPaymentFailedRetry =
	 * request.getParameter("isPaymentFailedRetry"); String projectedAdvancePayment
	 * = request.getParameter("projectedAdvancePayment"); // Only for Session 1
	 * Advance Payment can be initiate String sessionId =
	 * request.getParameter("sessionId"); // String sessionId="4"; int rowCounts =
	 * 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("paymentType",
	 * "Advance"); requestMap.put("isPaymentFailedRetry", isPaymentFailedRetry);
	 * requestMap.put("orderstatus", orderstatus); requestMap.put("ruralurban",
	 * ruralurban); requestMap.put("district", district);
	 * requestMap.put("localbody", localbody); requestMap.put("subDepartment",
	 * subDepartment); requestMap.put("block", block); requestMap.put("sessionId",
	 * sessionId); requestMap.put("payVendorId", "1");
	 * requestMap.put("projectedAdvancePayment", projectedAdvancePayment); String
	 * sSortCol = request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength")); //
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SchoolUniformOrderBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts = uniformOrderService.getOrderInformationCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getOrderInformation(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */
	/*
	 * @RequestMapping(value = "/fetchOrderCancel", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchOrderCancel(HttpServletRequest request)
	 * throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities()); SchoolUniformOrderJson json = new
	 * SchoolUniformOrderJson();
	 * 
	 * try {
	 * 
	 * String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * orderstatus = request.getParameter("orderstatus"); String ruralurban =
	 * request.getParameter("ruralurban"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String subDepartment =
	 * request.getParameter("subDepartment"); String isPaymentFailedRetry =
	 * request.getParameter("isPaymentFailedRetry"); String projectedAdvancePayment
	 * = request.getParameter("projectedAdvancePayment"); // Only for Session 1
	 * Advance Payment can be initiate String sessionId =
	 * request.getParameter("sessionId"); // String sessionId="4"; int rowCounts =
	 * 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("paymentType",
	 * "Advance"); requestMap.put("isPaymentFailedRetry", isPaymentFailedRetry);
	 * requestMap.put("orderstatus", orderstatus); requestMap.put("ruralurban",
	 * ruralurban); requestMap.put("district", district);
	 * requestMap.put("localbody", localbody); requestMap.put("subDepartment",
	 * subDepartment); requestMap.put("block", block); requestMap.put("sessionId",
	 * sessionId); requestMap.put("payVendorId", "1");
	 * requestMap.put("projectedAdvancePayment", projectedAdvancePayment); String
	 * sSortCol = request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength")); //
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SchoolUniformOrderBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts = uniformOrderService.getOrderCancelCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getOrderCancel(pageable, userProfileBean, requestMap); }
	 * } json.setiTotalDisplayRecords(rowCounts); json.setiTotalRecords(rowCounts);
	 * json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */
	/*
	 * @RequestMapping(value = "/fetchProjectedAdvancePayment", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchProjectedAdvancePayment(HttpServletRequest
	 * request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities()); // SchoolUniformOrderJson json =
	 * new SchoolUniformOrderJson(); ResponseBeanProjectedAdvancePayment response =
	 * new ResponseBeanProjectedAdvancePayment();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); // String
	 * orderstatus = request.getParameter("orderstatus"); String ruralurban =
	 * request.getParameter("ruralurban"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String subDepartment =
	 * request.getParameter("subDepartment"); // String isPaymentFailedRetry =
	 * request.getParameter("isPaymentFailedRetry"); // Only for Session 1 Advance
	 * Payment can be initiate // String sessionId = "3"; String sessionId =
	 * request.getParameter("sessionId"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); //
	 * requestMap.put("paymentType", "Advance"); //
	 * requestMap.put("isPaymentFailedRetry", isPaymentFailedRetry); //
	 * requestMap.put("orderstatus", orderstatus); requestMap.put("ruralurban",
	 * ruralurban); requestMap.put("district", district);
	 * requestMap.put("localbody", localbody); // requestMap.put("subDepartment",
	 * subDepartment); requestMap.put("block", block); requestMap.put("sessionId",
	 * sessionId); requestMap.put("payVendorId", "1"); String sSortCol =
	 * request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength")); // Integer
	 * pageDisplayLength = Integer.valueOf(10);
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName);
	 * 
	 * } else { sort = Sort.by(Direction.DESC, sColName); }
	 * 
	 * } else { sort = Sort.by(Direction.DESC, "id"); // default
	 * sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<ProjectedAdvancePaymentBean> bean = new ArrayList<>(); if (user != null)
	 * { ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts =
	 * uniformOrderService.getProjectedAdvancePaymentPFMSCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getOrderInformationProjected(pageable, userProfileBean,
	 * requestMap); } } response.setiTotalDisplayRecords(rowCounts);
	 * response.setiTotalRecords(rowCounts); response.setResponseData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(response); return jsonResponse; }
	 * 
	 * @RequestMapping(value = "/fetchInitiateFinalPaymentPFMS", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchInitiateFinalPaymentPFMS(HttpServletRequest
	 * request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities()); SchoolUniformOrderJson json = new
	 * SchoolUniformOrderJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * orderstatus = request.getParameter("orderstatus"); String ruralurban =
	 * request.getParameter("ruralurban"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String subDepartment =
	 * request.getParameter("subDepartment"); String isPaymentFailedRetry =
	 * request.getParameter("isPaymentFailedRetry"); String sessionId =
	 * request.getParameter("sessionId"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("paymentType",
	 * "Final"); requestMap.put("isPaymentFailedRetry", isPaymentFailedRetry);
	 * requestMap.put("orderstatus", orderstatus); requestMap.put("ruralurban",
	 * ruralurban); requestMap.put("district", district);
	 * requestMap.put("localbody", localbody); requestMap.put("subDepartment",
	 * subDepartment); requestMap.put("block", block); requestMap.put("sessionId",
	 * sessionId); requestMap.put("payVendorId", "1"); String sSortCol =
	 * request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SchoolUniformOrderBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts = uniformOrderService.getOrderInformationCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getOrderInformation(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	/*
	 * @RequestMapping(value = "/fetchInitiateIntermediatePayment", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String
	 * fetchInitiateIntermediatePayment(HttpServletRequest request) throws Exception
	 * {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities()); SchoolUniformOrderJson json = new
	 * SchoolUniformOrderJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * orderstatus = request.getParameter("orderstatus"); String ruralurban =
	 * request.getParameter("ruralurban"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String subDepartment =
	 * request.getParameter("subDepartment"); String isPaymentFailedRetry =
	 * request.getParameter("isPaymentFailedRetry"); String sessionId =
	 * request.getParameter("sessionId"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("paymentType",
	 * Constants.RELEASE_PAYMENT_TYPE_INTERMEDIATE);
	 * requestMap.put("isPaymentFailedRetry", isPaymentFailedRetry);
	 * requestMap.put("orderstatus", orderstatus); requestMap.put("ruralurban",
	 * ruralurban); requestMap.put("district", district);
	 * requestMap.put("localbody", localbody); requestMap.put("subDepartment",
	 * subDepartment); requestMap.put("block", block); requestMap.put("sessionId",
	 * sessionId); String sSortCol = request.getParameter("iSortCol_0"); String
	 * sSortDir = request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SchoolUniformOrderBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts = uniformOrderService.getOrderInformationCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getOrderInformation(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 * 
	 * @RequestMapping(value = "/fetchInitiateFinalPayment", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchInitiateFinalPayment(HttpServletRequest
	 * request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities()); SchoolUniformOrderJson json = new
	 * SchoolUniformOrderJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * orderstatus = request.getParameter("orderstatus"); String ruralurban =
	 * request.getParameter("ruralurban"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String subDepartment =
	 * request.getParameter("subDepartment"); String isPaymentFailedRetry =
	 * request.getParameter("isPaymentFailedRetry"); String sessionId =
	 * request.getParameter("sessionId"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("paymentType",
	 * "Final"); requestMap.put("isPaymentFailedRetry", isPaymentFailedRetry);
	 * requestMap.put("orderstatus", orderstatus); requestMap.put("ruralurban",
	 * ruralurban); requestMap.put("district", district);
	 * requestMap.put("localbody", localbody); requestMap.put("subDepartment",
	 * subDepartment); requestMap.put("block", block); requestMap.put("sessionId",
	 * sessionId); String sSortCol = request.getParameter("iSortCol_0"); String
	 * sSortDir = request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SchoolUniformOrderBean> bean = new ArrayList<>(); if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); rowCounts = uniformOrderService.getOrderInformationCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getOrderInformation(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */
	/*
	 * @RequestMapping(value = "fetchSchoolClassInformation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchSchoolClassInformation(HttpServletRequest
	 * request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - fetch SRLMSHGs Member Information",
	 * user.getUsername(), user.getAuthorities()); List<SchoolClassDetailsBean> json
	 * = null; try { Long SchCode = Long.parseLong(request.getParameter("SchCode"));
	 * Long sessionId = Long.parseLong(request.getParameter("sessionId")); json =
	 * schoolMasterService.getschoolClassDetailsBySchoolCode(SchCode, sessionId); }
	 * catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	/*
	 * @RequestMapping(value = "fetchFileDetailsByOrderId", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchFileDetailsByOrderId(HttpServletRequest
	 * request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - fetch SRLMSHGs Member Information",
	 * user.getUsername(), user.getAuthorities()); List<SbiFileDetailBean> json =
	 * null; try { String orderId = request.getParameter("OrderId"); json =
	 * uniformOrderService.getFileDetailsByOrderId(orderId); } catch (Exception e) {
	 * String errorMsg = e.getMessage(); logger.error("User - {}, Role - {} - {}",
	 * user.getUsername(), user.getAuthorities(), errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	@RequestMapping(value = "fetchCertificateDetails", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<UserDepartmentBean>> fetchCertificateDetails(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetch Certificate Details", user.getUsername(), user.getAuthorities());
		try {
			String username = request.getParameter("userName");
			Users user1 = userRepository.findByUsernameAndStatus(username, Constants.STATUS_ACTIVE);
			if (user1 == null) {
				return ResponseEntity.ok(ApiResponse.fail("User not found"));
			}
			UserDepartmentBean details = departmentUserService.getCertificateDetailsByUserId(user1.getId());
			return ResponseEntity.ok(ApiResponse.ok("Certificate details fetched successfully", details));
		} catch (Exception e) {
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), e.getMessage());
			return ResponseEntity.ok(ApiResponse.fail("Error while fetching certificate details"));
		}
	}

	@RequestMapping(value = "fetchSRLMSHGsMemberInformation", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<SrlmSHGMemberBean>>> fetchSRLMSHGsMemberInformation(
			HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetch SRLMSHGs Member Information", user.getUsername(),
				user.getAuthorities());
		try {
			String shgGroupCode = request.getParameter("shgGroupCode");
			List<SrlmSHGMemberBean> members = sHGService.fetchSrlmSHGMemberByShgGroupCode(shgGroupCode);
			return ResponseEntity.ok(ApiResponse.ok("SHG member information fetched successfully",
					members != null ? members : List.of()));
		} catch (Exception e) {
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), e.getMessage());
			return ResponseEntity.ok(ApiResponse.fail("Error while fetching SHG member information"));
		}
	}

	/*
	 * @RequestMapping(value = "fetchWCDSHGsMemberInformation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchWCDSHGsMemberInformation(HttpServletRequest
	 * request) { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - fetch SRLMSHGs Member Information",
	 * user.getUsername(), user.getAuthorities()); List<WcdSHGMemberBean> json =
	 * null; try { String shgGroupCode = request.getParameter("shgGroupCode"); json
	 * = sHGService.fetchWcdSHGMemberByShgGroupCode(shgGroupCode); } catch
	 * (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */
	/*
	 * @RequestMapping(value = "/viewSHG/fetchSRLMSHGsInformation", method =
	 * RequestMethod.GET)
	 *
	 * @ResponseBody public String fetchSRLMSHGsInformationSchool(HttpServletRequest
	 * request) throws Exception { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My Department User List",
	 * user.getUsername(), user.getAuthorities()); SRLMSHGsJson jsonResponse = new
	 * SRLMSHGsJson();
	 *
	 * try {
	 *
	 * String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * isStitchingUniform = request.getParameter("isStitchingUniform"); String
	 * isApproved = request.getParameter("isApproved"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); int rowCounts =0;
	 *
	 * Map<String,String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal);
	 * requestMap.put("isStitchingUniform", isStitchingUniform);
	 * requestMap.put("isApproved", isApproved); requestMap.put("district",
	 * district); requestMap.put("localbody", localbody); requestMap.put("block",
	 * block);
	 *
	 *
	 * String sSortCol = request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 *
	 * // Fetch the page number from client Integer pageNumber = 0;
	 *
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 *
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 *
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SrlmShgBean> bean = new ArrayList<>(); if(user!=null){ ProfileBean
	 * userProfileBean = commonService.getLoggedInUserDetails(user,request);
	 * rowCounts =
	 * sHGService.getSRLMSHGsInformationCounts(pageable,userProfileBean,requestMap);
	 * if(rowCounts>0) { bean =
	 * sHGService.getSRLMSHGsInformation(pageable,userProfileBean,requestMap); } }
	 * jsonResponse.setiTotalDisplayRecords(rowCounts);
	 * jsonResponse.setiTotalRecords(rowCounts); jsonResponse.setAaData(bean);
	 * }catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String responseJson =
	 * gson.toJson(jsonResponse); return responseJson; }
	 */

	/*
	 * @RequestMapping(value = "/fetchWCDSHGsInformation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchWCDSHGsInformation(HttpServletRequest
	 * request) throws Exception { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My Department User List",
	 * user.getUsername(), user.getAuthorities()); WCDShgJson jsonResponse = new
	 * WCDShgJson();
	 * 
	 * try {
	 * 
	 * String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * isStitchingUniform = request.getParameter("isStitchingUniform"); String
	 * isApproved = request.getParameter("isApproved"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String sessionId =
	 * request.getParameter("sessionId"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal);
	 * requestMap.put("isStitchingUniform", isStitchingUniform);
	 * requestMap.put("isApproved", isApproved); requestMap.put("district",
	 * district); requestMap.put("localbody", localbody); requestMap.put("block",
	 * block); requestMap.put("sessionId", sessionId);
	 * 
	 * String sSortCol = request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<WCDShgBean> bean = new ArrayList<>(); if (user != null) { ProfileBean
	 * userProfileBean = commonService.getLoggedInUserDetails(user, request);
	 * rowCounts = sHGService.getWCDSHGsInformationCounts(pageable, userProfileBean,
	 * requestMap); if (rowCounts > 0) { bean =
	 * sHGService.getWCDSHGsInformation(pageable, userProfileBean, requestMap); } }
	 * jsonResponse.setiTotalDisplayRecords(rowCounts);
	 * jsonResponse.setiTotalRecords(rowCounts); jsonResponse.setAaData(bean); }
	 * catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String responseJson =
	 * gson.toJson(jsonResponse); return responseJson; }
	 */
	@RequestMapping(value = "/fetchSRLMSHGsInformation", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<com.mapit.sup.trade.dto.PageData<SrlmShgBean>>> fetchSRLMSHGsInformation(
			HttpServletRequest request) throws Exception {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Fetching My Department User List", user.getUsername(),
				user.getAuthorities());

		int rowCounts = 0;
		Integer pageNumber = 0;
		Integer pageDisplayLength = 10;
		List<SrlmShgBean> bean = new ArrayList<>();

		try {

			String searchBoxVal = request.getParameter("searchBoxVal");
			String isStitchingUniform = request.getParameter("isStitchingUniform");
			String isApproved = request.getParameter("isApproved");
			String order_status = request.getParameter("order_status");
			String district = request.getParameter("district");
			String localbody = request.getParameter("localbody");
			String block = request.getParameter("block");
			String sessionId = request.getParameter("sessionId");
			String isSPFMSVendorId = request.getParameter("isSPFMSVendorId");

			Map<String, String> requestMap = new LinkedHashMap<String, String>();
			requestMap.put("searchBoxVal", searchBoxVal);
			requestMap.put("isStitchingUniform", isStitchingUniform);
			requestMap.put("isApproved", isApproved);
			requestMap.put("order_status", order_status);
			requestMap.put("district", district);
			requestMap.put("localbody", localbody);
			requestMap.put("block", block);
			requestMap.put("sessionId", sessionId);
			requestMap.put("isSPFMSVendorId", isSPFMSVendorId);

			String sSortCol = request.getParameter("iSortCol_0");
			String sSortDir = request.getParameter("sSortDir_0");
			String sColName = request.getParameter("mDataProp_" + sSortCol);

			pageDisplayLength = Integer.valueOf(request.getParameter("iDisplayLength"));

			if (null != request.getParameter("iDisplayStart")) {
				pageNumber = (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
			}

			Sort sort = null;
			if (sColName != null) {
				if (StringUtils.equals("asc", sSortDir)) {
					sort = Sort.by(Direction.ASC, sColName);
				} else {
					sort = Sort.by(Direction.DESC, sColName);
				}
			} else {
				sort = Sort.by(Direction.DESC, "id"); // default sorting
			}
			Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
			if (user != null) {
				ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
				rowCounts = sHGService.getSRLMSHGsInformationCounts(pageable, userProfileBean, requestMap);
				if (rowCounts > 0) {
					bean = sHGService.getSRLMSHGsInformation(pageable, userProfileBean, requestMap);
				}
			}
		} catch (Exception e) {
			String errorMsg = e.getMessage();
			logger.error("User - " + user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
		}
		return ResponseEntity.ok(ApiResponse.ok("SHG information fetched successfully",
				com.mapit.sup.trade.dto.PageData.of(bean != null ? bean : List.of(), rowCounts, pageNumber,
						pageDisplayLength)));
	}

	/*
	 * @RequestMapping(value = "/fetchSULMSHGsInformation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchSULMSHGsInformation(HttpServletRequest
	 * request) throws Exception { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My Department User List",
	 * user.getUsername(), user.getAuthorities()); SULMSHGsJson jsonResponse = new
	 * SULMSHGsJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * isStitchingUniform = request.getParameter("isStitchingUniform"); String
	 * isApproved = request.getParameter("isApproved"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String sessionId =
	 * request.getParameter("sessionId"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal);
	 * requestMap.put("isStitchingUniform", isStitchingUniform);
	 * requestMap.put("isApproved", isApproved); requestMap.put("district",
	 * district); requestMap.put("localbody", localbody); requestMap.put("block",
	 * block); requestMap.put("sessionId", sessionId);
	 * 
	 * String sSortCol = request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName);
	 * 
	 * } else { sort = Sort.by(Direction.DESC, sColName); } } else
	 * { sort = Sort.by(Direction.DESC, "id"); // default sorting }
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SulmShgBean> bean = new ArrayList<>(); if (user != null) { ProfileBean
	 * userProfileBean = commonService.getLoggedInUserDetails(user, request);
	 * rowCounts = sHGService.getSULMSHGsInformationCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * sHGService.getSULMSHGsInformation(pageable, userProfileBean, requestMap); } }
	 * jsonResponse.setiTotalDisplayRecords(rowCounts);
	 * jsonResponse.setiTotalRecords(rowCounts); jsonResponse.setAaData(bean); }
	 * catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String responseJson =
	 * gson.toJson(jsonResponse); return responseJson; }
	 */
	/*
	 * @RequestMapping(value = "fetchSULMSHGsMemberInformation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchSULMSHGsMemberInformation(HttpServletRequest
	 * request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - fetch SRLMSHGs Member Information",
	 * user.getUsername(), user.getAuthorities());
	 * List<SulmShgBeneficiaryDetailsBean> json = null; try { String shgGroupCode =
	 * request.getParameter("shgGroupCode"); json =
	 * sHGService.fetchSulmSHGMemberByShgGroupCode(shgGroupCode); } catch (Exception
	 * e) { String errorMsg = e.getMessage();
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	@RequestMapping(value = "/addDepartmentUser", method = RequestMethod.GET)
	public ModelAndView viewDepartmentUser(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Add Department User Form", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/addDepartmentUser");
		return modelAndView;

	}
//********************removing WCDSHG reference***************************************
/*	@RequestMapping(value = "/addWCDShg", method = RequestMethod.GET)
	public ModelAndView addWCDShg(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Add WCD Shg User Form", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/addWCDShg");
		return modelAndView;

	} */
//************************************************************************************
	
//********************* removing Uniform color reference **************************************
/*	@RequestMapping(value = "/uniformColor", method = RequestMethod.GET)
	public ModelAndView uniformColor(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Add Department User Form", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/uniformColor");
		return modelAndView;

	} */
//*********************************************************************************************

	//********************removing Unifor color reference**************************************
/*	@RequestMapping(value = "/addUniformColor", method = RequestMethod.GET)
	public ModelAndView addUniformColor(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Add Department User Form", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/addDepartmentUser");
		return modelAndView;

	} */
//**********************************************************************************************
	@RequestMapping(value = "/addDepartmentUser", method = RequestMethod.POST)
	public ResponseEntity<ApiResponse<Object>> addDepartmentUser(@RequestBody UserDepartmentBean userDepartmentBean,
			HttpServletRequest request) throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Adding ULB User data", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();
		ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
		String errorMsg = departmentUserService.addDepartmentUser(userProfileBean, userDepartmentBean);

		if (errorMsg != null) {
			response.setErrorMessage(errorMsg);
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
		} else {
			response.setSuccessMessage("User added successfully!");
			logger.info("User - {}, Role - {} - ULB User added successfully!", user.getUsername(),
					user.getAuthorities());
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	/*
	 * @RequestMapping(value = "/addUniformColor", method = RequestMethod.POST)
	 * public ResponseObject addUniformColor(@RequestBody SchoolUniformColorBean
	 * bean, HttpServletRequest request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Adding ULB User data",
	 * user.getUsername(), user.getAuthorities()); ResponseObject response = new
	 * ResponseObject(); ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); String errorMsg =
	 * commonService.addUniformColor(userProfileBean, bean);
	 * 
	 * if (errorMsg != null) { response.setErrorMessage(errorMsg);
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), errorMsg); } else {
	 * response.setSuccessMessage("Uniform color added successfully!");
	 * logger.info("User - {}, Role - {} - ULB User added successfully!",
	 * user.getUsername(), user.getAuthorities()); } return response; }
	 */
	@RequestMapping(value = "fetchDepartmentDemoGraphyNextLevel", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DemographyBean>>> fetchDepartmentDemoGraphyNextLevel(
			HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetchDepartmentDemoGraphyNextLevel", user.getUsername(),
				user.getAuthorities());
		DemoGraphyJson json = null;
		try {
			String demographyStr = request.getParameter("demography");
			String subDepartmentIdStr = request.getParameter("subDepartmentId");

			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			Long demographyId = 0L;
			Long subDepartmentId = 0L;
			if (demographyStr == null || StringUtils.isEmpty(demographyStr)) {
				demographyId = userProfileBean.getOffice().getDemography().getDemoGraphyId();
			} else {
				demographyId = Long.parseLong(demographyStr);
			}

			if (subDepartmentIdStr == null || StringUtils.isEmpty(subDepartmentIdStr)) {
				subDepartmentId = userProfileBean.getOffice().getSubDepartment().getSubDepartmentId();
			} else {
				subDepartmentId = Long.parseLong(subDepartmentIdStr);
			}

			SubDepartmentBean subDepartment = CommonData.getInstance().subDepartmentBean.get(subDepartmentId);
			DemographyBean demographyBean = CommonData.getInstance().demography.get(demographyId);

			json = demographyService.getDemoGraphyNextLevel(subDepartment, demographyBean);
		} catch (Exception e) {
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), e.getMessage());
			return ResponseEntity.ok(ApiResponse.fail("Error while fetching demography"));
		}
		return envelopeDemoGraphy(json, "Demography fetched successfully");
	}

	@RequestMapping(value = "fetchDepartmentDemoGraphyCurrentLevel", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DemographyBean>>> fetchDepartmentDemoGraphyCurrentLevel(
			HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetchDepartmentDemoGraphyCurrentLevel", user.getUsername(),
				user.getAuthorities());
		DemoGraphyJson json = null;
		try {
			String demographyStr = request.getParameter("demography");
			String subDepartmentIdStr = request.getParameter("subDepartmentId");

			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			Long demographyId = 0L;
			Long subDepartmentId = 0L;
			if (demographyStr == null || StringUtils.isEmpty(demographyStr)) {
				demographyId = userProfileBean.getOffice().getDemography().getDemoGraphyId();
			} else {
				demographyId = Long.parseLong(demographyStr);
			}

			if (subDepartmentIdStr == null || StringUtils.isEmpty(subDepartmentIdStr)) {
				subDepartmentId = userProfileBean.getOffice().getSubDepartment().getSubDepartmentId();
			} else {
				subDepartmentId = Long.parseLong(subDepartmentIdStr);
			}
			SubDepartmentBean subDepartment = CommonData.getInstance().subDepartmentBean.get(subDepartmentId);
			DemographyBean demographyBean = CommonData.getInstance().demography.get(demographyId);
			json = demographyService.getDemoGraphyCurrentLevel(subDepartment, demographyBean);
		} catch (Exception e) {
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), e.getMessage());
			return ResponseEntity.ok(ApiResponse.fail("Error while fetching demography"));
		}
		return envelopeDemoGraphy(json, "Demography fetched successfully");
	}

	@RequestMapping(value = "fetchDepartmentOffice", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<OfficeBean>>> fetchDepartmentOffice(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		if (user != null)
			logger.info("User - {}, Role - {} - Fetching fetchDepartmentOffice", user.getUsername(),
					user.getAuthorities());
		
		List<OfficeBean> officeBean = new ArrayList<OfficeBean>();
		try {
			String demographyStr = request.getParameter("demography");
			String subDepartmentIdStr = request.getParameter("subDepartmentId");

			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			Long demographyId = 0L;
			Long subDepartmentId = 0L;
			if (demographyStr == null || StringUtils.isEmpty(demographyStr)) {
				demographyId = userProfileBean.getOffice().getDemography().getDemoGraphyId();
			} else {
				demographyId = Long.parseLong(demographyStr);
			}

			if (subDepartmentIdStr == null || StringUtils.isEmpty(subDepartmentIdStr)) {
				subDepartmentId = userProfileBean.getOffice().getSubDepartment().getSubDepartmentId();
			} else {
				subDepartmentId = Long.parseLong(subDepartmentIdStr);
			}

			SubDepartmentBean subDepartment = CommonData.getInstance().subDepartmentBean.get(subDepartmentId);
			DemographyBean demographyBean = CommonData.getInstance().demography.get(demographyId);

			officeBean = commonService.getofficeByDemographyAndDepartment(demographyBean.getDemoGraphyId(),
					subDepartment.getSubDepartmentId());

		} catch (Exception e) {
			// TODO: handle exception
		}
		return ResponseEntity.ok(ApiResponse.ok("Offices fetched successfully",
				officeBean != null ? officeBean : List.of()));
	}

	@RequestMapping(value = "fetchSHGByNameOrCode", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<String>>> fetchSupplierByNameOrCode(
			@RequestParam(value = "query") String query, @RequestParam(value = "sessionId") Long sessionId,
			HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		if (user != null)
			logger.info("User - {}, Role - {} - Fetching fetchSHGByNameOrCode", user.getUsername(),
					user.getAuthorities());
		ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
		List<String> shgList = sHGService.getAllSHGByNameOrCode(userProfileBean, query, sessionId);
		return ResponseEntity.ok(ApiResponse.ok("SHG suggestions fetched successfully",
				shgList != null ? shgList : List.of()));
	}

	@RequestMapping(value = { "/checkIfscWithBank/{ifsc}/{bankName}" }, method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<Boolean>> checkIfscWithBank(@PathVariable String ifsc,
			@PathVariable String bankName, HttpServletRequest request) {
		boolean ok = commonService.checkIfscWithBank(ifsc, bankName);
		return ResponseEntity.ok(ApiResponse.ok(ok ? "IFSC matched" : "IFSC did not match", ok));
	}

	@RequestMapping(value = "fetchIfscByNameOrCode", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<String>>> fetchIfscByNameOrCode(
			@RequestParam(value = "query") String query, @RequestParam(value = "bank") String bank) {
		User user = SUPUtil.getUserDetail();
		if (user != null)
			logger.info("User - {}, Role - {} - Fetching fetchIfscByNameOrCode", user.getUsername(),
					user.getAuthorities());
		List<String> supplierList = commonService.getIfscByBankName(query, bank);
		return ResponseEntity.ok(ApiResponse.ok("IFSC suggestions fetched successfully",
				supplierList != null ? supplierList : List.of()));
	}

	/***************************************
	 * SchoolShgBucket
	 *************************************************/
	@RequestMapping(value = "fetchSchoolShgBucketData", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<BucketSchoolShgMapping>> fetchSchoolShgBucketData(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData", user.getUsername(), user.getAuthorities());
		try {
			BucketSchoolShgMapping json = bucketSchoolShgService.fetchBucketSchoolShgMapping(request);
			return ResponseEntity.ok(ApiResponse.ok("School SHG bucket fetched successfully", json));
		} catch (Exception e) {
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), e.getMessage());
			return ResponseEntity.ok(ApiResponse.fail("Error while fetching school SHG bucket"));
		}
	}

	@RequestMapping(value = "fetchDashBoardData", method = RequestMethod.GET)
	@ResponseBody
	public String fetchDashBoardData(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetch fetchDashBoardData", user.getUsername(), user.getAuthorities());

		// String id = SUPUtil.decryptParam("");

		String district = request.getParameter("district");
		String localbody = request.getParameter("localbody");
		String block = request.getParameter("block");
		String educationBlock = request.getParameter("educationBlock");
		String sessionId = request.getParameter("sessionId");
		int rowCounts = 0;

		Map<String, String> requestMap = new LinkedHashMap<String, String>();
		requestMap.put("district", district);
		requestMap.put("localbody", localbody);
		requestMap.put("block", block);
		requestMap.put("educationBlock", educationBlock);
		requestMap.put("sessionId", sessionId);

		DashBoardDataJson json = null;
		try {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			json = dashBordService.getDashBoardData(userProfileBean, requestMap);
		} catch (Exception e) {
			String errorMsg = e.getMessage();
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
		}

		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonResponse = gson.toJson(json);
		return jsonResponse;
	}

	/*
	 * @RequestMapping(value = "addSchoolInSchoolShgBucket", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public ResponseObject
	 * addSchoolInSchoolShgBucket(HttpServletRequest request) { user =
	 * SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData",
	 * user.getUsername(), user.getAuthorities()); String SchCodeStr =
	 * SUPUtil.decryptParam(request.getParameter("SchCode")); String sessionId =
	 * request.getParameter("sessionId"); ResponseObject response = new
	 * ResponseObject(); try { Long SchCode = Long.parseLong(SchCodeStr);
	 * SchoolMasterBean bean = new SchoolMasterBean(); bean.setSchCode(SchCode);
	 * Long ssnId = Long.parseLong(sessionId); if (null != ssnId) {
	 * bean.setSessionId(ssnId); } String errorMsg = null; if (user != null) {
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); errorMsg = bucketSchoolShgService.addSchool(request,
	 * userProfileBean, bean); } if (errorMsg != null) {
	 * response.setErrorMessage(errorMsg); logger.error("User - {}, Role - {} - {}",
	 * user.getUsername(), user.getAuthorities(), errorMsg); } else {
	 * response.setSuccessMessage("School selected successfully!");
	 * logger.info("User - {}, Role - {} - School selected successfully!",
	 * user.getUsername(), user.getAuthorities()); } } catch (Exception e) { String
	 * errorMsgEx = e.getMessage(); logger.error("User - {}, Role - {} - {}",
	 * user.getUsername(), user.getAuthorities(), errorMsgEx); } return response; }
	 */
	/*
	 * @RequestMapping(value = "removeSchoolInSchoolShgBucket", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public ResponseObject
	 * removeSchoolInSchoolShgBucket(HttpServletRequest request) { user =
	 * SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData",
	 * user.getUsername(), user.getAuthorities()); String SchCodeStr =
	 * SUPUtil.decryptParam(request.getParameter("SchCode"));
	 * 
	 * ResponseObject response = new ResponseObject(); try { Long SchCode =
	 * Long.parseLong(SchCodeStr); SchoolMasterBean bean = new SchoolMasterBean();
	 * bean.setSchCode(SchCode); String errorMsg =
	 * bucketSchoolShgService.removeSchool(request, bean);
	 * 
	 * if (errorMsg != null) { response.setErrorMessage(errorMsg);
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), errorMsg); } else {
	 * response.setSuccessMessage("School removed successfully!");
	 * logger.info("User - {}, Role - {} - School removed successfully!",
	 * user.getUsername(), user.getAuthorities()); } } catch (Exception e) { String
	 * errorMsgEx = e.getMessage(); logger.error("User - {}, Role - {} - {}",
	 * user.getUsername(), user.getAuthorities(), errorMsgEx); } return response; }
	 */
	@RequestMapping(value = "updateShg", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<Object>> updateShg(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		// String shgCode = SUPUtil.decryptParam(request.getParameter("shgCode"));
		String shgCode = request.getParameter("shgCode");
		String approveRemark = request.getParameter("approveRemark");

		String decision = request.getParameter("decision");

		String sessionId = request.getParameter("sessionId");

		Map<String, String> requestMap = new LinkedHashMap<String, String>();
		requestMap.put("shgCode", shgCode);
		requestMap.put("approveRemark", approveRemark);
		requestMap.put("decision", decision);
		requestMap.put("sessionId", sessionId);

		// {shgCode
		logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();
		try {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			String errorMsg = sHGService.updateSHG(requestMap, userProfileBean);

			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
			}

			Map<String, String> responseMap = new HashMap<String, String>();
			responseMap.put("ApprovedBy", userProfileBean.getUser().getName());
			responseMap.put("ApprovedDate", SUPUtil.convertDateToString(new Date()));
			responseMap.put("IsApproved", decision);
			response.setResponseMap(responseMap);

			response.setSuccessMessage("SHG profile updated successfully.");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}

		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	/*
	 * @RequestMapping(value = "FailedPaymentStatus", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public ResponseObject FailedPaymentStatus(HttpServletRequest
	 * request) {
	 * 
	 * User user = SUPUtil.getUserDetail(); // String shgCode =
	 * SUPUtil.decryptParam(request.getParameter("shgCode")); String orderId =
	 * request.getParameter("orderId"); Map<String, String> requestMap = new
	 * LinkedHashMap<String, String>(); requestMap.put("orderId", orderId);
	 * 
	 * logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData",
	 * user.getUsername(), user.getAuthorities()); ResponseObject response = new
	 * ResponseObject(); try { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); String errorMsg =
	 * uniformOrderService.retryFailedPayment(requestMap, userProfileBean);
	 * 
	 * if (errorMsg != null) { logger.error(errorMsg);
	 * response.setErrorMessage(errorMsg); // Map<String,String> responseMap= new
	 * HashMap<String, String>(); // responseMap.put("error", errorMsg); return
	 * response; }
	 * 
	 * Map<String, String> responseMap = new HashMap<String, String>();
	 * response.setResponseMap(responseMap);
	 * 
	 * response.setSuccessMessage("SHG profile updated successfully."); } catch
	 * (Exception e) { response.setErrorMessage(e.getMessage()); }
	 * 
	 * return response; }
	 */
	@RequestMapping(value = "generateotp", method = RequestMethod.GET)
	@ResponseBody
	public ResponseObject generateotp(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();
		try {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);

			if (userProfileBean.getUser().getMobileNo() != null) {
				commonService.generateAndSendOTPMobile(userProfileBean.getUser().getMobileNo());
			} else {
				response.setErrorMessage("Please Update Your Mobile Number Before Retrying the Payment Status");
				return response;
			}

		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}

		return null;
	}

	@RequestMapping(value = "confirmOtp", method = RequestMethod.GET)
	@ResponseBody
	public ResponseObject confirmOtp(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		String otp = request.getParameter("otp");
		Map<String, String> requestMap = new LinkedHashMap<String, String>();
		requestMap.put("otp", otp);
		logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();
		try {

			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);

			String otpError = commonService.validateMobileOtp(
					userProfileBean.getUser().getMobileNo(), otp);
			if (otpError == null) {
				response.setId(1L);
				response.setSuccessMessage("OTP Entered Validated Successfully");
				return response;
			}
			response.setId(0L);
			response.setErrorMessage(otpError);
			return response;

		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}

		return null;
	}

	@RequestMapping(value = "addShgInBucket", method = RequestMethod.GET)
	@ResponseBody
	public ResponseObject addShgInSulmBucket(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData", user.getUsername(), user.getAuthorities());
		String ShgCodeStr = SUPUtil.decryptParam(request.getParameter("ShgCode"));
		ResponseObject response = new ResponseObject();
		try {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			String errorMsg = "";

			String ssnId = request.getParameter("sessionId");
			Long sessionId = null;
			if (StringUtils.isNotBlank(ssnId)) {
				sessionId = Long.valueOf(ssnId);
			}

			if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
				SrlmShgBean shgBean = new SrlmShgBean();

				String groupCode = SUPUtil.getBetweenStrings(ShgCodeStr, "[", "]");
				shgBean.setShgGroupCode(groupCode);
				shgBean.setSessionId(sessionId);
				errorMsg = bucketSchoolShgService.updateSrlmShg(request, userProfileBean, shgBean);

			}

			if (errorMsg != null) {
				response.setErrorMessage(errorMsg);
				logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
			} else {
				response.setSuccessMessage("SHG selected successfully.");
				logger.info("User - {}, Role - {} - SHG selected successfully.", user.getUsername(),
						user.getAuthorities());
			}
		} catch (Exception e) {
			String errorMsgEx = e.getMessage();
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsgEx);
		}
		return response;
	}

	// @RequestMapping(value = { "/confirmOrder" }, method = RequestMethod.POST)
	/*
	 * @RequestMapping(value = "/confirmOrder", method = RequestMethod.POST) public
	 * ResponseObject confirmOrder(@RequestBody String classType, HttpServletRequest
	 * request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * 
	 * String remoteAddr = request.getHeader("X-Forwarded-For"); if (remoteAddr ==
	 * null || "".equals(remoteAddr)) { remoteAddr = request.getRemoteAddr(); }
	 * 
	 * logger.
	 * info("confirmOrder Remote Address {} , User - {}, Role - {} - fetch fetchSchoolShgBucketData"
	 * , remoteAddr, user.getUsername(), user.getAuthorities());
	 * 
	 * ResponseObject response = new ResponseObject(); ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); String errorMsg; boolean
	 * valid = true;
	 * 
	 * errorMsg = SUPUtil.isPermissionToCreateAndApproveWorkOrder(userProfileBean);
	 * 
	 * if (errorMsg != null) { valid = false; response.setErrorMessage(errorMsg); }
	 * 
	 * try { if (valid) { BucketSchoolShgMapping myBucket =
	 * bucketSchoolShgService.fetchBucketSchoolShgMapping(request); if
	 * (myBucket.getBucketSrlnShgBean() == null && myBucket.getBucketSulnShgBean()
	 * == null && myBucket.getBucketWcdShgBean() == null) { errorMsg =
	 * "Please fill SHG Data and try once again!! "; } else { if
	 * (classType.equals("1")) { for (SchoolMasterBean smb :
	 * myBucket.getBucketMappedSchoolMaster()) { for (SchoolClassDetailsBean
	 * orderClass : smb.getSchoolClassDetails()) { if (null != orderClass && null !=
	 * orderClass.getClassId()) { orderClass.setIsChecked("Y"); } } } }
	 * 
	 * Long sessionId = myBucket.getSessionId();
	 * 
	 * if (null == sessionId) {
	 * response.setErrorMessage("Please Select Session ID Before Placing Order."); }
	 * else { // response = //
	 * uniformOrderService.confirmOrderDraft(response,userProfileBean,myBucket);
	 * response = uniformOrderService.confirmOrder(response, userProfileBean,
	 * myBucket); }
	 * 
	 * } if (response.getErrorMessage() != null) {
	 * response.setErrorMessage(response.getErrorMessage());
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), response.getErrorMessage()); } else if
	 * (response.getSuccessMessage() != null) { //
	 * response.setSuccessMessage("Order Placed Successfully!");
	 * bucketSchoolShgService.removeBucketInSession(request);
	 * logger.info("User - {}, Role - {} - Order Placed Successfully!",
	 * user.getUsername(), user.getAuthorities()); } } } catch (Exception e) {
	 * String errorMsgEx = e.getMessage(); logger.error("User - {}, Role - {} - {}",
	 * user.getUsername(), user.getAuthorities(), errorMsgEx); } return response; }
	 */
	/***************************************
	 * End SchoolShgBucket
	 *************************************************/

	/***************
	 * Uniform Order Modification Starts
	 ******************************/

	/*
	 * @RequestMapping(value = "updateUniformOrder", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public ResponseBean updateUniformOrder(HttpServletRequest
	 * request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * 
	 * String orderId = request.getParameter("orderId"); String deliveredQty =
	 * request.getParameter("deliveredQty"); String rejectQty =
	 * request.getParameter("rejectQty"); String deliveryType =
	 * request.getParameter("deliveryType"); String stitchedQty =
	 * request.getParameter("stitchedQty");
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("orderId", orderId); requestMap.put("deliveredQty",
	 * deliveredQty); requestMap.put("rejectQty", rejectQty);
	 * requestMap.put("deliveryType", deliveryType); requestMap.put("stitchedQty",
	 * stitchedQty);
	 * 
	 * // {shgCode
	 * logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData",
	 * user.getUsername(), user.getAuthorities()); ResponseBean responseBean = new
	 * ResponseBean(); try { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); // String errorMsg = //
	 * uniformOrderService.updateUniformOrder(requestMap,userProfileBean);
	 * 
	 * responseBean =
	 * uniformOrderService.updateUniformOrderReadyToDeliveredCounts(requestMap,
	 * userProfileBean);
	 * 
	 * 
	 * if (null != responseBean && null != responseBean.getStatusCode() &&
	 * !StringUtils.equalsIgnoreCase("200",responseBean.getStatusCode())) {
	 *
	 * response.setErrorMessage(responseBean.getStatusDesc());
	 * logger.error(responseBean.getStatusDesc()); return response; }
	 * response.setSuccessMessage(responseBean.getStatusDesc());
	 *
	 * Map<String,String> responseMap= new HashMap<String, String>();
	 * responseMap.put("deliveredQty", deliveredQty); responseMap.put("rejectQty",
	 * rejectQty); responseMap.put("isModified", Constants.Y);
	 * responseMap.put("orderStatus", responseBean.getOrderStatus());
	 * response.setResponseMap(responseMap);
	 * 
	 * } catch (Exception e) { responseBean.setStatusCode("205");
	 * responseBean.setStatusDesc("Other Reason Failure"); }
	 * 
	 * return responseBean; }
	 */

	/*
	 * @RequestMapping(value = "/fetchPartialDeliveryDataByOrderId", method =
	 * RequestMethod.GET) public List<PartialOrderReadyToDeliveryBean>
	 * fetchPartialDeliveryDataByOrderId(HttpServletRequest request,
	 * HttpServletResponse response) throws Exception {
	 * 
	 * String orderId = request.getParameter("id"); orderId =
	 * SUPUtil.decryptParam(orderId); return
	 * uniformOrderService.fetchPartialReadyToDeliveryDataByOrderId(orderId);
	 * 
	 * }
	 */
	/***********************
	 * Update Uniform Delivery by BRC for Session 2020-21
	 ********************/
	/*
	 * @RequestMapping(value = "updateUniformDeliveryByBrc", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public ResponseBean
	 * updateUniformDeliveryByBrc(HttpServletRequest request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * 
	 * String orderId = request.getParameter("orderId"); String deliverQty =
	 * request.getParameter("deliverQty"); String totalQty =
	 * request.getParameter("totalQty"); String rejectQty =
	 * request.getParameter("rejectQty"); String remark =
	 * request.getParameter("remark");
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("orderId", orderId); requestMap.put("deliverQty", deliverQty);
	 * requestMap.put("rejectQty", rejectQty); requestMap.put("totalQty", totalQty);
	 * requestMap.put("remark", remark);
	 * 
	 * // {shgCode
	 * logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData",
	 * user.getUsername(), user.getAuthorities()); ResponseBean responseBean = new
	 * ResponseBean(); try { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); responseBean =
	 * uniformOrderService.updateUniformDeliveryByBrc(requestMap, userProfileBean);
	 * } catch (Exception e) { responseBean.setStatusCode("205");
	 * responseBean.setStatusDesc("Other Reason Failure"); }
	 * 
	 * return responseBean; }
	 */

	/*************** Uniform Order Modification Ends ******************************/

	/*************** Uniform Size Starts ******************************/
//**************removing addClassWiseUniformSize references****************************************

/*	@RequestMapping(value = "/addClassWiseUniformSize/{id}", method = RequestMethod.GET)
	public ModelAndView addClassWiseUniformSize(@PathVariable String id, HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying addClassWiseUniformSize page", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/addClassWiseUniformSize");
		return modelAndView;
	} */
//*************************************************************************************************
	
	@RequestMapping(value = "/editShgDetails/{id}", method = RequestMethod.GET)
	public ModelAndView editShgDetails(@PathVariable String id, HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying edit page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/editSULMShgForm");
		return modelAndView;
	}

	@RequestMapping(value = "/editSRLMShgDetails/{id}", method = RequestMethod.GET)
	public ModelAndView editSRLMShgDetails(@PathVariable String id, HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying edit page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/editSRLMShgForm");
		return modelAndView;
	}
//*******************************************************************************************
/*	@RequestMapping(value = "/editWCDShgDetails/{id}", method = RequestMethod.GET)
	public ModelAndView editWCDShgDetails(@PathVariable String id, HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying edit page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/editWCDShgForm");
		return modelAndView;
	} */
//*******************************************************************************************
	/*
	 * @RequestMapping(value = "fetchClassDetailsBySchCode/{schCode}", method =
	 * RequestMethod.GET) public List<SchoolClassDetailsBean>
	 * fetchClassDetailsBySchCode(@PathVariable String schCode, HttpServletRequest
	 * request) {
	 * 
	 * // String schoolCode = SUPUtil.decryptParam(schCode);
	 * 
	 * String schoolCode = SUPUtil.decryptParam(schCode);
	 * 
	 * String schArr[] = schoolCode.split("#~#");
	 * 
	 * String schCodeFinal = schArr[0]; logger.info("value of schCodeFinal:::::" +
	 * schCodeFinal); String sessionId = schArr[1];
	 * logger.info("value of sessionId:::::" + sessionId);
	 * 
	 * return schoolMasterService.getschoolClassDetailsBySchoolCode(Long.valueOf(
	 * schCodeFinal), Long.valueOf(sessionId)); }
	 */

	/*
	 * @RequestMapping(value = "fetchSchoolInfoBySchCode/{schCode}", method =
	 * RequestMethod.GET) public SchoolMasterBean
	 * fetchSchoolDetailsBySchCode(@PathVariable String schCode, HttpServletRequest
	 * request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * 
	 * String schoolCode = SUPUtil.decryptParam(schCode);
	 * 
	 * String schArr[] = schoolCode.split("#~#");
	 * 
	 * String schCodeFinal = schArr[0]; logger.info("value of schCodeFinal:::::" +
	 * schCodeFinal); String sessionId = schArr[1];
	 * logger.info("value of sessionId:::::" + sessionId);
	 * 
	 * Map<String, String> requestMap = new HashMap<String, String>();
	 * 
	 * requestMap.put("schCode", schCodeFinal);
	 * 
	 * requestMap.put("sessionId", sessionId);
	 * 
	 * SchoolMasterBean bean = null;
	 * 
	 * try { if (user != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); bean =
	 * schoolMasterService.getSchoolInformationBySchoolCode(userProfileBean,
	 * requestMap); if (null != bean & null !=
	 * bean.getIsPermissionToFinalizeSchool()) {
	 * 
	 * String finalize = bean.getIsPermissionToFinalizeSchool(); if
	 * (StringUtils.isNotBlank(finalize)) { if (StringUtils.equals(Constants.N,
	 * finalize)) { bean.setSchoolDataFinalized(Constants.TRUE); } }
	 * 
	 * } } } catch (Exception e) { // TODO: handle exception } return bean; }
	 */

	/*
	 * @RequestMapping(value = "fetchSULMSHGsInformationForEdit/{shgCode}", method =
	 * RequestMethod.GET) public SulmShgBean
	 * fetchSULMSHGsInformationForEdit(@PathVariable String shgCode,
	 * HttpServletRequest request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * 
	 * String encCode = SUPUtil.decryptParam(shgCode); SulmShgBean bean = null;
	 * String[] arrOfStr = encCode.split("#~#", 2); String SulmshgCode =
	 * arrOfStr[0]; Long sessionId = Long.parseLong(arrOfStr[1]);
	 * 
	 * try { if (user != null) { // ProfileBean userProfileBean = //
	 * commonService.getLoggedInUserDetails(user,request); bean =
	 * sHGService.getSulmSHGBean(SulmshgCode, sessionId); // if(null != bean & null
	 * != bean.getIsPermissionToFinalizeSchool()) { // // String finalize =
	 * bean.getIsPermissionToFinalizeSchool(); //
	 * if(StringUtils.isNotBlank(finalize)) { // if(StringUtils.equals(Constants.N,
	 * finalize)) { // bean.setSchoolDataFinalized(Constants.TRUE); // } // } // //
	 * } } } catch (Exception e) { // TODO: handle exception } return bean; }
	 */
	@RequestMapping(value = "fetchSRLMSHGsInformationForEdit/{shgCode}", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<SrlmShgBean>> fetchSRLMSHGsInformationForEdit(@PathVariable String shgCode,
			HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		String encCode = SUPUtil.decryptParam(shgCode);
		SrlmShgBean bean = null;
		String[] arrOfStr = encCode.split("#~#", 2);
		String SRLMshgCode = arrOfStr[0];
		Long sessionId = Long.parseLong(arrOfStr[1]);

		try {
			if (user != null) {
				// ProfileBean userProfileBean =
				// commonService.getLoggedInUserDetails(user,request);
				bean = sHGService.getSrlmSHGBean(SRLMshgCode, sessionId);
//	            if(null != bean & null != bean.getIsPermissionToFinalizeSchool()) {
//
//	                String finalize = bean.getIsPermissionToFinalizeSchool();
//	                if(StringUtils.isNotBlank(finalize)) {
//	                    if(StringUtils.equals(Constants.N, finalize)) {
//	                        bean.setSchoolDataFinalized(Constants.TRUE);
//	                    }
//	                }
//
//	            }
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		if (bean == null) {
			return ResponseEntity.ok(ApiResponse.fail("SHG details not found"));
		}
		return ResponseEntity.ok(ApiResponse.ok("SHG details fetched successfully", bean));
	}

	/*
	 * @RequestMapping(value = "fetchWCDSHGsInformationForEdit/{shgCode}", method =
	 * RequestMethod.GET) public WCDShgBean
	 * fetchWCDSHGsInformationForEdit(@PathVariable String shgCode,
	 * HttpServletRequest request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * 
	 * String encCode = SUPUtil.decryptParam(shgCode); WCDShgBean bean = null;
	 * String[] arrOfStr = encCode.split("#~#", 2); String WCDshgCode = arrOfStr[0];
	 * Long sessionId = Long.parseLong(arrOfStr[1]);
	 * 
	 * try { if (user != null) { // ProfileBean userProfileBean = //
	 * commonService.getLoggedInUserDetails(user,request); bean =
	 * sHGService.getWCDSHGBean(WCDshgCode, sessionId); // if(null != bean & null !=
	 * bean.getIsPermissionToFinalizeSchool()) { // // String finalize =
	 * bean.getIsPermissionToFinalizeSchool(); //
	 * if(StringUtils.isNotBlank(finalize)) { // if(StringUtils.equals(Constants.N,
	 * finalize)) { // bean.setSchoolDataFinalized(Constants.TRUE); // } // } // //
	 * } } } catch (Exception e) { // TODO: handle exception } return bean; }
	 */

	@RequestMapping(value = "fetchSchCode/{schCode}", method = RequestMethod.GET)
	public String fetchSchCode(@PathVariable String schCode, HttpServletRequest request) {

		String schoolCode = SUPUtil.decryptParam(schCode);

		String schArr[] = schoolCode.split("#~#");

		String schCodeFinal = schArr[0];

		return schCodeFinal;
	}

	/*
	 * @RequestMapping(value = "/addUniformSizeDetails", method =
	 * RequestMethod.POST) public ResponseObject addUniformSizeDetails(@RequestBody
	 * SchoolClassSizeDetailsBean bean, HttpServletRequest request) throws Exception
	 * {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Inside addUniformSizeDetails method",
	 * user.getUsername(), user.getAuthorities()); ResponseObject response = new
	 * ResponseObject(); String errorMsg =
	 * schoolMasterService.addUniformSizeDetails(bean);
	 * 
	 * if (errorMsg != null) { response.setErrorMessage(errorMsg);
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), errorMsg); } else {
	 * response.setSuccessMessage("Uniform Size Details Added successfully!");
	 * logger.info("User - {}, Role - {} - Uniform Size Details added successfully!"
	 * , user.getUsername(), user.getAuthorities()); } return response; }
	 */

	@RequestMapping(value = "/addSchoolAuthInfo", method = RequestMethod.POST)
	public ResponseObject addSchoolAuthInfo(@RequestBody SchoolMasterBean bean, HttpServletRequest request)
			throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Inside addSchoolAuthInfo method", user.getUsername(),
				user.getAuthorities());
		ResponseObject response = new ResponseObject();
		String errorMsg = schoolMasterService.addSchoolAuthInfo(bean);

		if (errorMsg != null) {
			response.setErrorMessage(errorMsg);
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
		} else {
			response.setSuccessMessage("School Information Data Saved Successfully!");
			logger.info("User - {}, Role - {} - School Information Data Saved Successfully!", user.getUsername(),
					user.getAuthorities());
		}
		return response;
	}
	/*
	 * @RequestMapping(value = "fetchSchoolClassDetailsById/{id}", method =
	 * RequestMethod.GET) public SchoolClassDetailsBean
	 * fetchSchoolClassDetailsById(@PathVariable String id, HttpServletRequest
	 * request) throws SUPBusinessException { Long classId =
	 * Long.valueOf(SUPUtil.decryptParam(id)); return
	 * schoolMasterService.fetchSchoolClassDetailsById(classId); }
	 */

	/*
	 * @RequestMapping(value = "fetchUniformClassSizeExists", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public boolean fetchUniformClassSizeExists(HttpServletRequest
	 * request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Inside fetchUniformClassSizeExists",
	 * user.getUsername(), user.getAuthorities()); boolean existFlag = false; try {
	 * String schCode = request.getParameter("schCode"); String classId =
	 * request.getParameter("classId"); String gender =
	 * request.getParameter("gender"); String count = request.getParameter("count");
	 * 
	 * SchoolClassDetailsBean bean = new SchoolClassDetailsBean();
	 * bean.setSchoolCode(Long.valueOf(schCode));
	 * bean.setClassId(Long.valueOf(classId)); bean.setGender(gender);
	 * bean.setTotalCount(Long.valueOf(count));
	 * 
	 * if (StringUtils.isNotBlank(gender) && StringUtils.isNotBlank(count)) {
	 * existFlag = schoolMasterService.fetchUniformClassSizeExists(bean); } } catch
	 * (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - {}, Role - {} - {} - Inside fetchUniformClassSizeExists"
	 * , user.getUsername(), user.getAuthorities(), errorMsg); } return existFlag; }
	 */

	/*
	 * @RequestMapping(value = "/updateSchoolClassData", method =
	 * RequestMethod.POST) public ResponseObject updateSchoolClassData(@RequestBody
	 * SchoolClassDetailsBean bean, HttpServletRequest request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Inside updateSchoolClassData method",
	 * user.getUsername(), user.getAuthorities()); ResponseObject response = new
	 * ResponseObject(); String errorMsg =
	 * schoolMasterService.updateSchoolClassData(bean);
	 * 
	 * if (errorMsg != null) { response.setErrorMessage(errorMsg);
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), errorMsg); } else {
	 * response.setSuccessMessage("School Class Data Saved Successfully!");
	 * logger.info("User - {}, Role - {} - School Class Data Saved Successfully!",
	 * user.getUsername(), user.getAuthorities()); } return response; }
	 */

	/*
	 * @RequestMapping(value = "/finalizeSchoolInformation", method =
	 * RequestMethod.POST) public ResponseObject
	 * finalizeSchoolInformation(@RequestBody SchoolMasterBean bean,
	 * HttpServletRequest request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Inside finalizeSchoolInformation method",
	 * user.getUsername(), user.getAuthorities()); ResponseObject response = new
	 * ResponseObject(); ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); String errorMsg =
	 * schoolMasterService.finalizeSchoolInformation(bean, userProfileBean);
	 * 
	 * if (errorMsg != null) { response.setErrorMessage(errorMsg);
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), errorMsg); } else {
	 * response.setSuccessMessage("School information verified successfully!");
	 * logger.
	 * info("User - {}, Role - {} - School information verified successfully!",
	 * user.getUsername(), user.getAuthorities()); } return response; }
	 */

	/*
	 * @RequestMapping(value = "deleteUniformSizeDetails/{id}", method =
	 * RequestMethod.GET) public ResponseObject
	 * deleteUniformSizeDetails(@PathVariable String id, HttpServletRequest request)
	 * {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Inside deleteUniformSizeDetails method",
	 * user.getUsername(), user.getAuthorities()); ResponseObject response = new
	 * ResponseObject(); Long sizeId = Long.valueOf(SUPUtil.decryptParam(id));
	 * String errorMsg = schoolMasterService.deleteUniformSizeDetails(sizeId);
	 * 
	 * if (errorMsg != null) { response.setErrorMessage(errorMsg);
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), errorMsg); } else {
	 * response.setSuccessMessage("Uniform Size Details Deleted Successfully!");
	 * logger.
	 * info("User - {}, Role - {} - Uniform Size Details Deleted Successfully!",
	 * user.getUsername(), user.getAuthorities()); } return response; }
	 */

	/*************** Uniform Size Ends ******************************/

	/*
	 * @RequestMapping(value = "/RegisterSHGUniformStitching", method =
	 * RequestMethod.POST)
	 * 
	 * public ResponseObject newUserSignup(@RequestBody SulmShgBean sulmShgBean,
	 * HttpServletRequest httpServletRequest) {
	 * 
	 * String remoteAddr = httpServletRequest.getHeader("X-Forwarded-For"); if
	 * (remoteAddr == null || "".equals(remoteAddr)) { remoteAddr =
	 * httpServletRequest.getRemoteAddr(); }
	 * 
	 * // logger.info("New Registration request for SHG group school uniform
	 * stitching // Remote Address"+ remoteAddr +" SHG Code - "
	 * +sulmShgBean.getShgGroupCode() + //
	 * "Mobile No - "+shgBean.getNewMobileNumber() ); ResponseObject response = new
	 * ResponseObject(); // HttpSession session = httpServletRequest.getSession();
	 * // String contextPath = ""; try { String errorMsg =
	 * sHGService.updateShgProfileData(sulmShgBean);
	 * 
	 * if (errorMsg != null) { logger.error(errorMsg);
	 * response.setErrorMessage(errorMsg); return response; } //
	 * logger.info("Email - " + userBean.getFactoryAddress().getEmail() +" //
	 * successfully registered in the system."); response.
	 * setSuccessMessage("Your Profile is updated  successfully for stitching school uniform"
	 * ); } catch (Exception e) { response.setErrorMessage(e.getMessage()); }
	 * 
	 * return response; }
	 */
	/*
	 * @RequestMapping(value = "/checkAccountNoRegistered", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public ResponseObject checkAccNoRegistered(@RequestParam(value
	 * = "accNo", required = true) String accNo) { ResponseObject responseObject =
	 * new ResponseObject(); long userId =
	 * commonService.isUserByEmailIdExists(accNo); responseObject.setId(userId);
	 * return responseObject; }
	 */

	/*
	 * @RequestMapping(value = "/checkAccountNoRegisteredWCD", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public ResponseObject
	 * checkAccountNoRegisteredWCD(HttpServletRequest request) { String accNo =
	 * request.getParameter("accNo"); String ifscNo =
	 * request.getParameter("ifscCode"); ResponseObject responseObject = new
	 * ResponseObject(); long userId = commonService.isUserAccountNOExists(accNo,
	 * ifscNo); responseObject.setId(userId); return responseObject; }
	 */

	/*
	 * @RequestMapping(value = "/checkUpdatedMobileNoExists", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public ResponseObject
	 * checkUpdatedMobileNoExists(@RequestParam(value = "mbNo", required = true)
	 * String mbNo) { ResponseObject responseObject = new ResponseObject(); long
	 * userId = commonService.ismobileNoExists(mbNo); responseObject.setId(userId);
	 * return responseObject; }
	 */

	/*
	 * @RequestMapping(value = "/checkUpdatedMobileNoExistsInWCD", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public ResponseObject
	 * checkUpdatedMobileNoExistsInWCD(@RequestParam(value = "mbNo", required =
	 * true) String mbNo) { ResponseObject responseObject = new ResponseObject();
	 * long userId = commonService.ismobileNoExistsInWCD(mbNo);
	 * responseObject.setId(userId); return responseObject; }
	 */

	@RequestMapping(value = "/checkUpdatedMobileNoExistsSRLM", method = RequestMethod.GET)
	@ResponseBody
	public ResponseObject checkUpdatedMobileNoExistsSRLM(@RequestParam(value = "mbNo", required = true) String mbNo) {
		ResponseObject responseObject = new ResponseObject();
		long userId = commonService.ismobileNoExistsSRLM(mbNo);
		responseObject.setId(userId);
		return responseObject;
	}

	@RequestMapping(value = "/checkAccountNoRegisteredSRLM", method = RequestMethod.GET)
	@ResponseBody
	public ResponseObject checkAccNoRegisteredSRLM(@RequestParam(value = "accNo", required = true) String accNo) {
		ResponseObject responseObject = new ResponseObject();
		long userId = commonService.isUserByEmailIdExistsSRLM(accNo);
		responseObject.setId(userId);
		return responseObject;
	}

	@RequestMapping(value = "/checkAccountNoExistsForSRLM", method = RequestMethod.GET)
	@ResponseBody
	public ResponseObject checkAccountNoExistsForSRLM(HttpServletRequest request) {
		String accNo = request.getParameter("accNo");
		String ifscCode = request.getParameter("ifscCode");
		String shgCode = request.getParameter("shgCode");
		ResponseObject responseObject = new ResponseObject();
		try {
			long userId = commonService.isAccountNoExistsForSRLM(shgCode, accNo, ifscCode);
			responseObject.setId(userId);
		} catch (Exception e) {
			responseObject.setId(1L);
			responseObject.setErrorMessage(e.getMessage());
		}

		return responseObject;
	}

	/*
	 * @RequestMapping(value = "/checkAccountNoExistsForWCD", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public ResponseObject
	 * checkAccountNoExistsForWCD(HttpServletRequest request) { String accNo =
	 * request.getParameter("accNo"); String ifscCode =
	 * request.getParameter("ifscCode"); String shgCode =
	 * request.getParameter("shgCode"); ResponseObject responseObject = new
	 * ResponseObject(); long userId =
	 * commonService.isAccountNoExistsForWCD(shgCode, accNo, ifscCode);
	 * responseObject.setId(userId); return responseObject; }
	 */

	@RequestMapping(value = "/UpdateSRLMSHGUniformStitching", method = RequestMethod.POST)

	public ResponseObject UpdateSRLMSHGUniformStitching(@RequestBody SrlmShgBean srlmShgBean,
			HttpServletRequest httpServletRequest) {

		String remoteAddr = httpServletRequest.getHeader("X-Forwarded-For");
		if (remoteAddr == null || "".equals(remoteAddr)) {
			remoteAddr = httpServletRequest.getRemoteAddr();
		}

		User user = SUPUtil.getUserDetail();
		if (user != null)
			logger.info("User - {}, Role - {} - Fetching UpdateSRLMSHGUniformStitching", user.getUsername(),
					user.getAuthorities());
		
		
		logger.info("User - {}, Role - {} - Inside finalizeSchoolInformation method", user.getUsername(),
				user.getAuthorities());
		ResponseObject response = new ResponseObject();
		ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, httpServletRequest);

		// logger.info("New Registration request for SHG group school uniform stitching
		// Remote Address"+ remoteAddr +" SHG Code - " +sulmShgBean.getShgGroupCode() +
		// "Mobile No - "+shgBean.getNewMobileNumber() );
		// ResponseObject response = new ResponseObject();
		// HttpSession session = httpServletRequest.getSession();
		// String contextPath = "";
		try {
			String errorMsg = sHGService.updateSRLMShgProfileData(srlmShgBean, userProfileBean);

			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return response;
			}
			// logger.info("Email - " + userBean.getFactoryAddress().getEmail() +"
			// successfully registered in the system.");
			response.setSuccessMessage("Your Profile is updated  successfully for stitching school uniform");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}

		return response;
	}

	/*
	 * @RequestMapping(value = "/EditWcdShg", method = RequestMethod.POST)
	 * 
	 * public ResponseObject EditWcdShg(@RequestBody WCDShgBean wcdShgBean,
	 * HttpServletRequest httpServletRequest) {
	 * 
	 * String remoteAddr = httpServletRequest.getHeader("X-Forwarded-For"); if
	 * (remoteAddr == null || "".equals(remoteAddr)) { remoteAddr =
	 * httpServletRequest.getRemoteAddr(); }
	 * 
	 * // logger.info("New Registration request for SHG group school uniform
	 * stitching // Remote Address"+ remoteAddr +" SHG Code - "
	 * +sulmShgBean.getShgGroupCode() + //
	 * "Mobile No - "+shgBean.getNewMobileNumber() ); ResponseObject response = new
	 * ResponseObject(); // HttpSession session = httpServletRequest.getSession();
	 * // String contextPath = ""; try { String errorMsg =
	 * sHGService.updateWCDShgProfileData(wcdShgBean);
	 * 
	 * if (errorMsg != null) { logger.error(errorMsg);
	 * response.setErrorMessage(errorMsg); return response; } //
	 * logger.info("Email - " + userBean.getFactoryAddress().getEmail() +" //
	 * successfully registered in the system."); response.
	 * setSuccessMessage("Your Profile is updated  successfully for stitching school uniform"
	 * ); } catch (Exception e) { response.setErrorMessage(e.getMessage()); }
	 * 
	 * return response; }
	 */

	/*
	 * @RequestMapping(value = "fetchBanks", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public List<SULMBankMasterBean> fetchStates(HttpServletRequest
	 * request) { // logger.info("Request received for state query"); return
	 * commonService.fetchBanks(); }
	 */

	@RequestMapping(value = "fetchWcdBanks", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<String>>> fetchWcdBanks(HttpServletRequest request) {
		List<String> banks = commonService.fetchWcdBanks();
		return ResponseEntity.ok(ApiResponse.ok("Banks fetched successfully", banks));
	}

	@RequestMapping(value = "fetchBranchesByIfsc", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<String>>> fetchBranchesByIfsc(@RequestParam("ifsc") String ifsc) {
		List<String> branches = commonService.fetchBranchesByIfsc(ifsc);
		return ResponseEntity.ok(ApiResponse.ok("Branches fetched successfully", branches));
	}

	@RequestMapping(value = "fetchDistrictDemography", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DemographyBean>>> fetchDistrictDemography(HttpServletRequest request) {
		DemoGraphyJson json = null;
		DemographyBean demographyBean = new DemographyBean();
		try {
			json = commonService.getDemoGraphyByTypeId(3l, demographyBean);
		} catch (Exception e) {
			return ResponseEntity.ok(ApiResponse.fail("Error while fetching data"));
		}
		return envelopeDemoGraphy(json, "Districts fetched successfully");
	}

	@RequestMapping(value = "fetchLocalBodyByDistrict/{districtId}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DemographyBean>>> fetchLocalBodyByDistrict(@PathVariable Long districtId,
			HttpServletRequest request) {
		DemographyBean demographyBean = new DemographyBean();
		DemoGraphyJson json = commonService.getLocalBodyByTypeIdDistrict(7l, demographyBean, districtId);
		return envelopeDemoGraphy(json, "Local bodies fetched successfully");
	}

	@RequestMapping(value = "fetchBlockByDistrictSRLM/{districtId}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DemographyBean>>> fetchBlockByDistrictSRLM(@PathVariable Long districtId,
			HttpServletRequest request) {
		DemographyBean demographyBean = new DemographyBean();
		DemoGraphyJson json = commonService.getBlockByTypeIdDistrict(6l, demographyBean, districtId);
		return envelopeDemoGraphy(json, "Blocks fetched successfully");
	}

	@RequestMapping(value = "fetchBlockByDistrict/{districtId}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DemographyBean>>> fetchblockByDistrict(@PathVariable Long districtId,
			HttpServletRequest request) {
		DemographyBean demographyBean = new DemographyBean();
		DemoGraphyJson json = commonService.getBlockByTypeIdDistrict(6l, demographyBean, districtId);
		return envelopeDemoGraphy(json, "Blocks fetched successfully");
	}

	private static ResponseEntity<ApiResponse<List<DemographyBean>>> envelopeDemoGraphy(DemoGraphyJson json,
			String defaultMessage) {
		if (json == null) {
			return ResponseEntity.ok(ApiResponse.fail("Error while fetching demography"));
		}
		List<DemographyBean> rows = json.getAaData() != null ? json.getAaData() : List.of();
		String msg = json.getMessage() != null && !json.getMessage().isBlank() ? json.getMessage() : defaultMessage;
		return ResponseEntity.ok(ApiResponse.ok(msg, rows));
	}

	@RequestMapping(value = "fetchPanchayatByBlock/{blockId}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DemographyBean>>> fetchPanchayatByBlock(@PathVariable Long blockId,
			HttpServletRequest request) {
		DemographyBean demographyBean = new DemographyBean();
		DemoGraphyJson json = commonService.getPanchayatByTypeIdBlock(9l, demographyBean, blockId);
		return envelopeDemoGraphy(json, "Panchayats fetched successfully");
	}

	@RequestMapping(value = "fetchVillageByPanchayat/{panchayatId}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DemographyBean>>> loadVillageByPanchayatChangeWCD(
			@PathVariable Long panchayatId, HttpServletRequest request) {
		DemographyBean demographyBean = new DemographyBean();
		DemoGraphyJson json = commonService.getVillageByTypeIdPanchayat(10l, demographyBean, panchayatId);
		return envelopeDemoGraphy(json, "Villages fetched successfully");
	}

	/*
	 * @RequestMapping(value = "fetchBranchByBanks/{bankCode}", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public List<SULMBankBranchDetailsBean>
	 * fetchBranchByBanks(@PathVariable Long bankCode, HttpServletRequest request) {
	 * return commonService.fetchBranchByBank(bankCode); }
	 */

	/*
	 * @RequestMapping(value = "fetchBranchByBanksWcd/{bankCode}", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public List<SULMBankBranchDetailsBean>
	 * fetchBranchByBanksWcd(@PathVariable Long bankCode, HttpServletRequest
	 * request) { return commonService.fetchBranchByBank(bankCode); }
	 */

	@RequestMapping(value = "fetchSRLMBranchByBanks/{bankCode}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<SRLMBankDetailsBean>>> fetchSRLMBranchByBanks(
			@PathVariable String bankCode, HttpServletRequest request) {
		List<SRLMBankDetailsBean> branches = commonService.fetchSRLMBranchByBank(bankCode);
		return ResponseEntity.ok(ApiResponse.ok("Branches fetched successfully",
				branches != null ? branches : List.of()));
	}

	/*
	 * @RequestMapping(value = "fetchIfscByBranch/{id}", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public SULMBankBranchDetailsBean
	 * fetchIfscByBranch(@PathVariable Long id, HttpServletRequest request) { return
	 * commonService.fetchIfscByBranch(id); }
	 * 
	 * @RequestMapping(value = "fetchIfscByBranchWcd/{id}", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public SULMBankBranchDetailsBean
	 * fetchIfscByBranchWcd(@PathVariable Long id, HttpServletRequest request) {
	 * return commonService.fetchIfscByBranch(id); }
	 */

	@RequestMapping(value = "fetchBranchByIfscWcd/{id}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<Map<String, String>>> fetchBranchByIfscWcd(@PathVariable String id,
			HttpServletRequest request) {
		Map<String, String> branch = commonService.fetchBranchByIfscWcd(id);
		return ResponseEntity.ok(ApiResponse.ok("Branch fetched successfully", branch));
	}

	@RequestMapping(value = "fetchSRLMIfscByBranch/{id}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<SRLMBankDetailsBean>> fetchSRLMIfscByBranch(@PathVariable String id,
			HttpServletRequest request) {
		SRLMBankDetailsBean details = commonService.fetchSRLMIfscByBranch(id);
		return ResponseEntity.ok(ApiResponse.ok("IFSC branch details fetched successfully", details));
	}

	@RequestMapping(value = "/getAllBanks", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
	@ResponseBody
	public ResponseEntity<ApiResponse<List<SRLMBankDetailsBean>>> getAllBanks() {
		List<SRLMBankDetailsBean> banks = commonService.fetchSRLMBank();
		return ResponseEntity.ok(ApiResponse.ok("Banks fetched successfully", banks != null ? banks : List.of()));
	}

	@RequestMapping(value = "initPTRegistrationlists", method = RequestMethod.GET)
	public WCDShgBean initPTRegistrationlists(HttpServletRequest request) {

		WCDShgBean bean = new WCDShgBean();
		List<WcdSHGMemberBean> personDetailsList = new ArrayList<WcdSHGMemberBean>();
		WcdSHGMemberBean ptRegPrsnDtlbean = new WcdSHGMemberBean();
		ptRegPrsnDtlbean.setId(null);
		// ptRegPrsnDtlbean.setAnnualGrossTurnOver(Long.valueOf("0"));
		ptRegPrsnDtlbean.setEducation(null);

		ptRegPrsnDtlbean.setGender(null);
		ptRegPrsnDtlbean.setMemberdob(null);
		ptRegPrsnDtlbean.setMemberMobile(null);
		ptRegPrsnDtlbean.setMemberName(null);
		ptRegPrsnDtlbean.setShgJoiningDate(null);

		personDetailsList.add(ptRegPrsnDtlbean);
		bean.setListWcdSHGMemberBean(personDetailsList);

		return bean;
	}

	@RequestMapping(value = "initeditWcdlists", method = RequestMethod.GET)
	public WCDShgBean initeditWcdlists(HttpServletRequest request) {

		WCDShgBean bean = new WCDShgBean();
		List<WcdSHGMemberBean> personDetailsList = new ArrayList<WcdSHGMemberBean>();
		WcdSHGMemberBean ptRegPrsnDtlbean = new WcdSHGMemberBean();
		ptRegPrsnDtlbean.setId(null);
		// ptRegPrsnDtlbean.setAnnualGrossTurnOver(Long.valueOf("0"));
		ptRegPrsnDtlbean.setEducation(null);

		ptRegPrsnDtlbean.setGender(null);
		ptRegPrsnDtlbean.setMemberdob(null);
		ptRegPrsnDtlbean.setMemberMobile(null);
		ptRegPrsnDtlbean.setMemberName(null);
		ptRegPrsnDtlbean.setShgJoiningDate(null);

		personDetailsList.add(ptRegPrsnDtlbean);
		bean.setListWcdSHGMemberBeanEdit(personDetailsList);

		return bean;
	}

	/*
	 * @RequestMapping(value = "addWCDShg", method = RequestMethod.POST) public
	 * ResponseObject addWCDShg(@RequestBody WCDShgBean bean, HttpServletRequest
	 * httpServletRequest) throws Exception {
	 * 
	 * logger.info("add WCD"); User user = SUPUtil.getUserDetail(); ResponseObject
	 * response = new ResponseObject(); try { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, httpServletRequest); String
	 * errorMsg = sHGService.addWCDShg(bean, userProfileBean);
	 * 
	 * if (errorMsg != null) { logger.error(errorMsg);
	 * response.setErrorMessage(errorMsg); return response; } //
	 * logger.info("Email - " + userBean.getFactoryAddress().getEmail() +" //
	 * successfully registered in the system.");
	 * 
	 * // text: getCurrentLocale()=='en'?"Your request to register SHG group for //
	 * stitching school uniform has been received successfully, You will be notify
	 * // on SMS for more details.":"शाला गणवेश प्रदाय हेतु SHG समूह को पंजीकृत करने
	 * का // आपका अनुरोध सफलतापूर्वक प्राप्त हुआ है, आपको अधिक जानकारी एसएमएस के
	 * माध्यम से // प्रदान की जाएगी। ।|", response.setSuccessMessage(
	 * "Your request to register SHG group for stitching school uniform has been processed successfully, SHG group will be notify on SMS."
	 * ); } catch (Exception e) { response.setErrorMessage(e.getMessage()); }
	 * 
	 * return response; }
	 */

	/*
	 * // Added by Narendra for Getting Unsigned XML
	 * 
	 * @RequestMapping(value = "fetchUnsignedXml", method = RequestMethod.POST)
	 * public GenerateSupplyOrderBean fetchUnsignedXml(@RequestBody
	 * GenerateSupplyOrderBean bean, HttpServletRequest request, HttpServletResponse
	 * response) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail(); GenerateSupplyOrderBean responseObject = new
	 * GenerateSupplyOrderBean(); Long fileId = bean.getId(); String Path =
	 * unsignedFilePath + Constants.SLASH; //
	 * responseObject.setErrorMessage(Constants.DEFAULT_ERROR_RESPONSE); String
	 * unsignedBase64PDF = bean.getUnsignedBase64PDF();//
	 * request.getParameter("unsignedBase64"); responseObject.setId(fileId);
	 * responseObject.setUnsignedBase64PDF(unsignedBase64PDF);
	 * 
	 * try { boolean isValidToprocessPayment = true; if (user != null) { ProfileBean
	 * userProfileBean = commonService.getLoggedInUserDetails(user, request);
	 * 
	 * if (!userProfileBean.getDeclaration()) { responseObject
	 * .setErrorMessage("Your declaration not submited, Please first submit your declaration."
	 * ); return responseObject; } // Generate XML Base64 SBIFileMasterBean
	 * sbiFileMasterBean = commonService.fetchFileMasterByFileId(fileId); Long
	 * fileCreatedBy = sbiFileMasterBean.getCreatedById(); ProfileBean
	 * creatorProfileBean = new ProfileBean(); if (null != fileCreatedBy) {
	 * creatorProfileBean = commonService.getuserProfile(fileCreatedBy); } String
	 * permission = SUPUtil.isPermissionToIssuePaymentOrder(userProfileBean,
	 * creatorProfileBean);
	 * 
	 * if (permission != null) { isValidToprocessPayment = false;
	 * responseObject.setErrorMessage(permission); }
	 * 
	 * if (isValidToprocessPayment && null != fileId && fileId > 0 &&
	 * (userProfileBean.getOffice() != null) && userProfileBean.getDeclaration()) {
	 * // StringUtils.isNotBlank(fileId)
	 * 
	 * responseObject =
	 * sBIPaymentService.generatePaymentXmlUnsignedBase64(userProfileBean,
	 * responseObject);
	 * 
	 * // Genarete PDF base64 if (responseObject.getErrorMessage() == null) { String
	 * pdfFileName = Path + responseObject.getNumber() + ".pdf"; try { OutputStream
	 * file = new FileOutputStream(new File(pdfFileName)); Document document = new
	 * Document();
	 * 
	 * PdfWriter writer = PdfWriter.getInstance(document, file); StringBuilder
	 * htmlString = new StringBuilder(); // String ReplaceStr=
	 * responseObject.getUnsignedBase64PDF(); //
	 * ReplaceStr.replaceAll('XXXXXXXXXXXXXXXXXXX', responseObject.getNumber()+"");
	 * 
	 * htmlString.append(new String(responseObject.getUnsignedBase64PDF()));
	 * document.open(); String html =
	 * ReplaceSubstring.replaceInvalidStringFromHtml(htmlString.toString()); html =
	 * StringUtils.replace(html, "XXXXXXXXXXXXXXXXXXX", responseObject.getNumber());
	 * html = StringUtils.replace(html, "SANCTIONED PAYMENT ORDER",
	 * "ISSUED PAYMENT ORDER"); html = StringUtils.replace(html,
	 * "Amount to be Released", "Amount Released"); html = StringUtils.replace(html,
	 * "Success!", ""); html = StringUtils.replace(html,
	 * "Payment Processing file generated successfully!", ""); html =
	 * StringUtils.replace(html, "Issue Payment Order", "");
	 * 
	 * String fontPath = "ARIALUNI.TTF"; ITextRenderer renderer = new
	 * ITextRenderer(); OutputStream outputStream = new FileOutputStream(new
	 * File(pdfFileName)); try { ITextFontResolver resolver =
	 * renderer.getFontResolver(); resolver.addFont(fontPath, BaseFont.IDENTITY_H,
	 * BaseFont.EMBEDDED); renderer.setDocumentFromString(html); renderer.layout();
	 * renderer.createPDF(outputStream, false); } catch (Exception ex) {
	 * ex.printStackTrace(); } finally { renderer.finishPDF(); }
	 * 
	 * 
	 * InputStream is = new ByteArrayInputStream(htmlString.toString().getBytes());
	 * XMLWorkerHelper.getInstance().parseXHtml(writer, document, is);
	 * document.close(); file.close();
	 * 
	 * String imgString =
	 * SUPUtil.getPDFString(Files.readAllBytes(Paths.get(pdfFileName)));
	 * 
	 * responseObject.setUnsignedBase64PDF(imgString);
	 * 
	 * responseObject.setId(Long.valueOf(fileId));
	 * responseObject.setServerDateTime(SUPUtil.convertDateToString(new Date()));
	 * responseObject.setDocumentType("XML");
	 * responseObject.setReason("Uniform Stitching work order");
	 * responseObject.setSignatureName("Signature Name");
	 * responseObject.setLocation("Bhopal"); //
	 * responseObject.setSuccessMessage("Unsigned XML File Downloaded //
	 * Successfully!!"); } catch (Exception e) { e.printStackTrace(); //
	 * responseObject.setUnsignedBase64PDF(""); if (responseObject.getErrorMessage()
	 * != null || !StringUtils.isEmpty(responseObject.getErrorMessage())) {
	 * responseObject.setErrorMessage(Constants.DEFAULT_ERROR_RESPONSE); } } }
	 * 
	 * } else { if (responseObject.getErrorMessage() == null ||
	 * StringUtils.isEmpty(responseObject.getErrorMessage())) {
	 * responseObject.setErrorMessage(Constants.DEFAULT_ERROR_RESPONSE); } } } }
	 * catch (Exception e) { e.printStackTrace();
	 * responseObject.setErrorMessage(Constants.DEFAULT_ERROR_RESPONSE); } return
	 * responseObject; }
	 */
	/*
	 * @RequestMapping(value = "/getXml", method = RequestMethod.GET) public void
	 * downloadXmlFile(HttpServletRequest request, HttpServletResponse response)
	 * throws Exception {
	 * 
	 * String fileId = request.getParameter("fileId"); fileId =
	 * SUPUtil.decryptParam(fileId); String fileName =
	 * commonService.fetchFileNameByFileId(Constants.COLUMN_NAME_FILE_NAME,
	 * Long.valueOf(fileId)); String path = signedFilePath + File.separator; if
	 * (fileName != null) { String filePath = path + fileName +
	 * Constants.FILE_EXTENSION_PDF; File file = new File(filePath); InputStream is
	 * = new FileInputStream(file); // MIME type of the file
	 * response.setContentType("application/octet-stream"); // Response header
	 * response.setHeader("Content-Disposition", "attachment; filename=\"" +
	 * file.getName() + "\""); // Read from the file and write into the response
	 * OutputStream os = response.getOutputStream(); byte[] buffer = new byte[1024];
	 * int len; while ((len = is.read(buffer)) != -1) { os.write(buffer, 0, len); }
	 * os.flush(); os.close(); is.close(); } else { return; } }
	 */
	/*
	 * @RequestMapping(value = "/getDownloadPaymentCsv", method = RequestMethod.GET)
	 * public void getDownloadPaymentCsv(HttpServletRequest request,
	 * HttpServletResponse response) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail(); logger.info("User - " + user.getUsername() +
	 * ", Role - " + user.getAuthorities() + " - Unlock Work");
	 * 
	 * try { if (user != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request);
	 * 
	 * String fileId = request.getParameter("fileId"); fileId =
	 * SUPUtil.decryptParam(fileId); String fileName =
	 * commonService.fetchFileNameByFileId(Constants.COLUMN_NAME_FILE_NAME,
	 * Long.valueOf(fileId)); if (fileName == null || StringUtils.isEmpty(fileName))
	 * { fileName = sBIPaymentService.generatePFMSPaymentFile(userProfileBean,
	 * Long.parseLong(fileId)); } String path = pfmsFilePath + File.separator; if
	 * (fileName != null) { String filePath = path + fileName +
	 * Constants.FILE_EXTENSION_CSV; File file = new File(filePath); InputStream is
	 * = new FileInputStream(file); // MIME type of the file
	 * response.setContentType("application/octet-stream"); // Response header
	 * response.setHeader("Content-Disposition", "attachment; filename=\"" +
	 * file.getName() + "\""); // Read from the file and write into the response
	 * OutputStream os = response.getOutputStream(); byte[] buffer = new byte[1024];
	 * int len; while ((len = is.read(buffer)) != -1) { os.write(buffer, 0, len); }
	 * os.flush(); os.close(); is.close(); } else { return; }
	 * 
	 * }
	 * 
	 * } catch (Exception e) {
	 * 
	 * } }
	 */
	/*
	 * @RequestMapping(value = "/uploadSignedPaymentFile", method =
	 * RequestMethod.POST) public ResponseObject
	 * uploadSignedPaymentFile(@RequestBody GenerateSupplyOrderBean dataBody,
	 * HttpServletRequest request, HttpServletResponse response) throws Exception {
	 * 
	 * logger.info("Inside uploadSignedPaymentFile Method");
	 * 
	 * ResponseObject responseObject = new ResponseObject(); user =
	 * SUPUtil.getUserDetail(); logger.info("User - " + user.getUsername() +
	 * ", Role - " + user.getAuthorities() + " - Unlock Work");
	 * 
	 * String filePrefix = dataBody.getNumber(); String errorMsg = null;
	 * 
	 * boolean valid = true;
	 * 
	 * try { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request);
	 * 
	 * SBIFileMasterBean sbiFileMasterBean =
	 * commonService.fetchFileMasterByFileId(dataBody.getId());
	 * 
	 * Long fileCreatedBy = sbiFileMasterBean.getCreatedById();
	 * 
	 * ProfileBean creatorProfileBean = commonService.getuserProfile(fileCreatedBy);
	 * 
	 * String permiSsionErrorResponse =
	 * SUPUtil.isPermissionToIssuePaymentOrder(userProfileBean, creatorProfileBean);
	 * 
	 * if (permiSsionErrorResponse != null) { valid = false;
	 * responseObject.setErrorMessage(permiSsionErrorResponse); }
	 * 
	 * String userCertificate =
	 * userProfileBean.getUserDepartment().getCertificate();// getCertificate();
	 * 
	 * if (valid && StringUtils.isNotBlank(userCertificate) &&
	 * StringUtils.isNotBlank(dataBody.getSignedBase64())) { valid =
	 * CertificateUtil.isValidDsc(userCertificate, dataBody.getSignedBase64()); if
	 * (!valid) {
	 * responseObject.setErrorMessage("Digital signature validation error."); } }
	 * else { valid = false; responseObject.
	 * setErrorMessage("Your Digital signature does not matched with your profile data."
	 * ); }
	 * 
	 * if (valid) {
	 * 
	 * if (dataBody.getSignedBase64() != null &&
	 * !StringUtils.isEmpty(dataBody.getSignedBase64())) {
	 * 
	 * Path path = Paths.get(signedFilePath);//
	 * Paths.get(documentRootPath+signedDocPath); String signedDocPathxml =
	 * path.toString() + File.separator + filePrefix + ".xml";
	 * 
	 * if (!Files.exists(path)) { Files.createDirectories(path); }
	 * 
	 * byte[] decoder = null; FileOutputStream fos = new FileOutputStream(new
	 * File(signedDocPathxml)); decoder =
	 * Base64.getDecoder().decode(dataBody.getSignedBase64()); fos.write(decoder); }
	 * 
	 * if (dataBody.getSignedBase64PDF() != null &&
	 * !StringUtils.isEmpty(dataBody.getSignedBase64PDF())) {
	 * 
	 * String signedDocPathPDF = signedFilePath + File.separator + filePrefix +
	 * ".pdf"; Path path = Paths.get(signedFilePath); if (!Files.exists(path)) {
	 * Files.createDirectories(path); } try (FileOutputStream fos = new
	 * FileOutputStream(new File(signedDocPathPDF));) { byte[] decoder =
	 * Base64.getDecoder().decode(dataBody.getSignedBase64PDF());
	 * fos.write(decoder); errorMsg =
	 * sBIPaymentService.updatePaymentFileSignedStatus(userProfileBean, dataBody);
	 * 
	 * } catch (Exception e) { errorMsg = e.getMessage();
	 * responseObject.setErrorMessage(errorMsg); }
	 * 
	 * if (errorMsg != null) { responseObject
	 * .setErrorMessage("Unable to sign payment file right now. Please try after sometime."
	 * ); } else {
	 * responseObject.setSuccessMessage("Documents Signed successfully."); }
	 * 
	 * } } else { if (responseObject.getErrorMessage() == null ||
	 * StringUtils.isEmpty(responseObject.getErrorMessage())) {
	 * responseObject.setErrorMessage(
	 * "Digital signature of logged in user does not match with the digital signature used to sign the payment file."
	 * ); }
	 * 
	 * }
	 * 
	 * } catch (Exception e) { errorMsg = e.getMessage();
	 * responseObject.setErrorMessage(Constants.DEFAULT_ERROR_RESPONSE);
	 * logger.error("An Exception Occured inside uploadSignedPaymentFile Method" +
	 * e); }
	 * 
	 * return responseObject;
	 * 
	 * }
	 */

	/*
	 * @RequestMapping(value = "fetchPaymentFileMasterByFileId/{id}", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public SBIFileMasterBean
	 * fetchPaymentFileMasterByFileId(@PathVariable String id, HttpServletRequest
	 * request) { SBIFileMasterBean bean = new SBIFileMasterBean(); String fileId =
	 * SUPUtil.decryptParam(id);
	 * 
	 * String fileName =
	 * commonService.fetchFileNameByFileId(Constants.COLUMN_NAME_FILE_NAME,
	 * Long.valueOf(fileId));
	 * 
	 * int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", fileName); String sSortCol =
	 * request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 1;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength = 1;
	 * 
	 * Sort sort = null;
	 * 
	 * if (sColName != null) { if (StringUtils.equals("asc", sSortDir)) { sort = new
	 * Sort(new Sort.Order(Direction.ASC, sColName)); } else { sort = new Sort(new
	 * Sort.Order(Direction.DESC, sColName)); } } else { sort = new Sort(new
	 * Sort.Order(Direction.DESC, "id"));// default sorting }
	 * 
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<SBIFileMasterBean> beanList = new ArrayList<>(); user =
	 * SUPUtil.getUserDetail(); if (user != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); beanList =
	 * uniformOrderService.getPaymentFileInformation(pageable, userProfileBean,
	 * requestMap); if (null != beanList && beanList.size() > 0) { for
	 * (SBIFileMasterBean masterBean : beanList) { if
	 * (masterBean.getFileId().compareTo(Long.valueOf(fileId)) == Constants.EQUAL) {
	 * bean = masterBean; break; } } } }
	 * 
	 * return bean; }
	 */

	/*
	 * @RequestMapping(value = "/generateSBIPaymentFile", method =
	 * RequestMethod.POST) public ResponseObject
	 * generateSBIPaymentFile(@RequestParam(value = "workids", required = true)
	 * String orderIds,
	 * 
	 * @RequestParam(value = "paymentType", required = true) String paymentType,
	 * HttpServletRequest httpServletRequest) {
	 * 
	 * User user = SUPUtil.getUserDetail(); logger.info("User - " + user.getUsername() +
	 * ", Role - " + user.getAuthorities() + " - Unlock Work");
	 * 
	 * ResponseObject response = new ResponseObject();
	 * 
	 * try { if (user != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, httpServletRequest); String[]
	 * orderIdArr = orderIds.split(","); String errorMsg = null; // response = //
	 * sBIPaymentService.generateSBIPaymentFile(userProfileBean,orderIdArr);
	 * response = sBIPaymentService.createPaymentFileData(userProfileBean,
	 * orderIdArr, paymentType); if (response.getErrorMessage() != null) {
	 * response.setErrorMessage(errorMsg); logger.error( "User - " +
	 * user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
	 * } else {
	 * response.setSuccessMessage("Payment Processing file generated successfully!"
	 * ); logger.info("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() +
	 * " - Payment Processing file generated successfully!"); } } } catch (Exception
	 * e) { String errorMsg = e.getMessage(); response.setErrorMessage(errorMsg);
	 * logger.error("An Exception Occured inside uploadSignedPaymentFile Method"); }
	 * return response; }
	 */
	/*
	 * @RequestMapping(value = "/generatePFMSPaymentFile", method =
	 * RequestMethod.POST) public ResponseObject
	 * generatePFMSPaymentFile(@RequestParam(value = "workids", required = true)
	 * String orderIds,
	 * 
	 * @RequestParam(value = "paymentType", required = true) String paymentType,
	 * HttpServletRequest httpServletRequest) {
	 * 
	 * User user = SUPUtil.getUserDetail(); logger.info("User - " + user.getUsername() +
	 * ", Role - " + user.getAuthorities() + " - Unlock Work");
	 * 
	 * ResponseObject response = new ResponseObject();
	 * 
	 * try { if (user != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, httpServletRequest); String[]
	 * orderIdArr = orderIds.split(","); String errorMsg = null; // response = //
	 * sBIPaymentService.generateSBIPaymentFile(userProfileBean,orderIdArr);
	 * response = sBIPaymentService.createPFMSPaymentFileData(userProfileBean,
	 * orderIdArr, paymentType); if (response.getErrorMessage() != null) {
	 * response.setErrorMessage(errorMsg); logger.error( "User - " +
	 * user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
	 * } else { response.
	 * setSuccessMessage("PFMS Payment Processing file generated successfully!");
	 * logger.info("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() +
	 * " - PFMS Payment Processing file generated successfully!"); } } } catch
	 * (Exception e) { String errorMsg = e.getMessage();
	 * response.setErrorMessage(errorMsg);
	 * logger.error("An Exception Occured inside uploadSignedPaymentFile Method"); }
	 * return response; }
	 */
	/*
	 * @RequestMapping(value = "fetchUniformColor/{id}", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public List<MstColorBean> fetchUniformColor(@PathVariable
	 * String id, HttpServletRequest request) { //
	 * logger.info("Request received for state query"); return
	 * commonService.fetchUniformColor(id); }
	 */

	/*
	 * @RequestMapping(value = "fetchUniformImageDesc/{id}", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public MstColorBean fetchUniformImageDesc(@PathVariable String
	 * id, HttpServletRequest request) { //
	 * logger.info("Request received for state query"); return
	 * commonService.fetchUniformImageDesc(id); }
	 */
//	 @RequestMapping(value = "fetchPrimaryUniformColor", method = RequestMethod.GET)
//		@ResponseBody
//		public Map<Long,String> fetchPrimaryUniformColor() {
//			//logger.info("Request received for state query");
//			return commonService.fetchPrimaryUniformColor();
//		}

	@RequestMapping(value = "/fetchMstOrderList", method = RequestMethod.GET)
	public Map<Long, String> getMstOrder() {
		logger.info("Fectching All getMstOrder");
		Map<Long, String> mstList = commonService.getMstOrderList();
		return mstList;

	}

	@RequestMapping(value = "fetchDescription/{id}", method = RequestMethod.GET)
	public Map<Long, String> fetchDescription(@PathVariable String id) {
		// logger.info("Request received for state query");
		return null;
	}

	@RequestMapping(value = "approveCertificate", method = RequestMethod.GET)
	@ResponseBody
	public ResponseObject approveCertificate(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		// String shgCode = SUPUtil.decryptParam(request.getParameter("shgCode"));
		String shgCode = request.getParameter("username");
		String approveRemark = request.getParameter("approveRemark");

		String decision = request.getParameter("decision");

		Map<String, String> requestMap = new LinkedHashMap<String, String>();
		requestMap.put("username", shgCode);
		requestMap.put("approveRemark", approveRemark);
		requestMap.put("decision", decision);

		// {shgCode
		logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();
		try {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			String errorMsg = commonService.approveCertificate(requestMap, userProfileBean);

			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return response;
			}

			Map<String, String> responseMap = new HashMap<String, String>();
			// responseMap.put("ApprovedBy", userProfileBean.getUser().getName());
			responseMap.put("ApprovedDate", SUPUtil.convertDateToString(new Date()));
			responseMap.put("IsApproved", decision);
			response.setResponseMap(responseMap);

			response.setSuccessMessage("Department User profile updated successfully.");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}

		return response;
	}

	@RequestMapping(value = "activeInactiveUser", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<Object>> activeInactiveUser(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		String username = request.getParameter("username");
		String status = request.getParameter("status");

		String decision = request.getParameter("decision");

		Map<String, String> requestMap = new LinkedHashMap<String, String>();
		requestMap.put("username", username);
		requestMap.put("status", status);
		requestMap.put("decision", decision);

		logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();
		try {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			String errorMsg = commonService.activeInactiveStatus(requestMap, userProfileBean);

			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
			}

			Map<String, String> responseMap = new HashMap<String, String>();
			responseMap.put("ApprovedDate", SUPUtil.convertDateToString(new Date()));
			responseMap.put("IsApproved", decision);
			response.setResponseMap(responseMap);
			response.setObject(responseMap);

			response.setSuccessMessage(" User profile updated successfully.");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}

		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	@RequestMapping(value = "/checkMobileNoExistsUser", method = RequestMethod.GET)
	@ResponseBody
	public ResponseObject checkMobileNoExistsUser(@RequestParam(value = "mbNo", required = true) String mbNo) {
		ResponseObject responseObject = new ResponseObject();
		long userId = commonService.isUsermobileNoExists(mbNo);
		responseObject.setId(userId);
		return responseObject;
	}

	@RequestMapping(value = "fetchBranchByIfscSRLM/{id}", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<Map<String, String>>> fetchBranchByIfscSRLM(@PathVariable String id,
			HttpServletRequest request) {
		Map<String, String> branch = commonService.fetchBranchByIfscSRLM(id);
		return ResponseEntity.ok(ApiResponse.ok("Branch fetched successfully", branch));
	}

	@RequestMapping(value = "fetchIfscByNameOrCodeSRLM", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<String>>> fetchIfscByNameOrCodeSRLM(
			@RequestParam(value = "query") String query, @RequestParam(value = "bank") String bank) {
		User user = SUPUtil.getUserDetail();
		if (user != null)
			logger.info("User - {}, Role - {} - Fetching fetchIfscByNameOrCodeSRLM", user.getUsername(),
					user.getAuthorities());
		List<String> supplierList = commonService.getIfscByBankNameSRLM(query, bank);
		return ResponseEntity.ok(ApiResponse.ok("IFSC suggestions fetched successfully",
				supplierList != null ? supplierList : List.of()));
	}

	/*
	 * @RequestMapping(value = "fetchIfscByNameOrCodeSULM", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public List<String>
	 * fetchIfscByNameOrCodeSULM(@RequestParam(value = "query") String query,
	 * 
	 * @RequestParam(value = "bank") String bank) { User user = SUPUtil.getUserDetail();
	 * if (user != null)
	 * logger.info("User - {}, Role - {} - Fetching fetchSupplierByNameOrCode",
	 * user.getUsername(), user.getAuthorities());
	 * 
	 * List<String> supplierList = commonService.getIfscByBankNameSULM(query, bank);
	 * 
	 * return supplierList; }
	 */

	/*
	 * @RequestMapping(value = "fetchBranchByIfscSULM/{id}", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public Map<Long, String> fetchBranchByIfscSULM(@PathVariable
	 * String id, HttpServletRequest request) { return
	 * commonService.fetchBranchByIfscSULM(id); }
	 */

	@RequestMapping(value = "checkUncheckSchoolOrderClass", method = RequestMethod.POST)
	public ResponseObject checkUncheckSchoolOrderClass(@RequestBody SchoolClassDetailsBean classBean,
			HttpServletRequest httpServletRequest) throws Exception {

		logger.info("Inside  checkUncheckSchoolOrderClass method");
		User user = SUPUtil.getUserDetail();
		ResponseObject response = new ResponseObject();
		try {
			String errorMsg = bucketSchoolShgService.checkUncheckSchoolOrderClass(classBean.getClassId(),
					classBean.getIsChecked(), httpServletRequest);

			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return response;
			}
			response.setSuccessMessage("Class Selected Successfully.");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}

		return response;
	}

	/********************* Multi Session Starts ***********************/

	/*
	 * @RequestMapping(value = "fetchSessionDetails", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public List<SchoolSessionMasterConfigBean>
	 * fetchSessionDetails(HttpServletRequest request) { return
	 * commonService.fetchSessionDetails(); }
	 * 
	 * @RequestMapping(value = "setSessionInBucket", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public ResponseObject setSessionInBucket(HttpServletRequest
	 * request) { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData",
	 * user.getUsername(), user.getAuthorities()); String sessionId =
	 * request.getParameter("sessionId"); ResponseObject response = new
	 * ResponseObject(); try { String errorMsg = null; Long ssnId = null; if
	 * (StringUtils.isNotBlank(sessionId)) { ssnId = Long.parseLong(sessionId);
	 * response.setSession(sessionId); } else { errorMsg =
	 * "Please select session in order to proceed."; }
	 * 
	 * if (user != null && errorMsg == null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); errorMsg =
	 * bucketSchoolShgService.setSessionInBucket(request, userProfileBean, ssnId); }
	 * if (errorMsg != null) { response.setErrorMessage(errorMsg);
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), errorMsg); } else {
	 * response.setSuccessMessage("Session selected successfully!");
	 * logger.info("User - {}, Role - {} - Session selected successfully!",
	 * user.getUsername(), user.getAuthorities()); } } catch (Exception e) { String
	 * errorMsgEx = e.getMessage(); logger.error("User - {}, Role - {} - {}",
	 * user.getUsername(), user.getAuthorities(), errorMsgEx); } return response; }
	 */
	/********************* Multi Session Ends *************************/
	@RequestMapping(value = "/orderDescriptionDetails", method = RequestMethod.GET)
	public ModelAndView orderEarningDetails(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying shgSchool Mapping page ", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/orderDescriptionDetails");
		return modelAndView;

	}

	/*
	 * @RequestMapping(value = "fetchOrderIdForAddingDesc", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public List<String>
	 * fetchOrderIdForAddingDesc(@RequestParam(value = "query") String query,
	 * HttpServletRequest request) { User user = SUPUtil.getUserDetail(); if (user !=
	 * null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); List<String> orderList =
	 * uniformOrderService.getOrderIdForDescription(userProfileBean, query); return
	 * orderList; } return null;
	 * 
	 * }
	 */

	/*
	 * @RequestMapping(value = "/addOrderDescription", method = RequestMethod.POST)
	 * 
	 * @ResponseBody public ResponseObject addOrderDescription(OrderDescriptionBean
	 * orderDescriptionBean, HttpServletRequest request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - raise requirement", user.getUsername(),
	 * user.getAuthorities()); ResponseObject response = new ResponseObject();
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); // Long indentorId=userProfileBean.getId(); String errorMsg =
	 * uniformOrderService.addOrderDescription(orderDescriptionBean,
	 * userProfileBean);
	 * 
	 * if (errorMsg != null) { response.setErrorMessage(errorMsg);
	 * logger.error("User - {}, Role - {} - {}", user.getUsername(),
	 * user.getAuthorities(), errorMsg); } else {
	 * response.setSuccessMessage("Requirement added successfully!"); logger.info(
	 * "User - {}, Role - {} - Your request for a new indent requirement has been submitted successfully !"
	 * , user.getUsername(), user.getAuthorities()); } return response; }
	 */

	/*
	 * @RequestMapping(value = "fetchOrderDescriptionDetailsById/{id}", method =
	 * RequestMethod.GET) public OrderDescriptionBean
	 * fetchOrderDescriptionDetailsById(@PathVariable String id, HttpServletRequest
	 * request) throws SUPBusinessException {
	 * 
	 * String fileId = SUPUtil.decryptParam(id); OrderDescriptionBean bean = null;
	 * // json= uniformOrderService.fetchOrderDescriptionDetailsById(fileId); try {
	 * if (user != null) { // ProfileBean userProfileBean = //
	 * commonService.getLoggedInUserDetails(user,request); bean =
	 * uniformOrderService.fetchOrderDescriptionDetailsById(fileId);
	 * 
	 * } } catch (Exception e) { // TODO: handle exception } return bean; }
	 */
	
//*************************removing order description details reference********************************
/*	@RequestMapping(value = "/viewOrderDescriptionDetails/{id}", method = RequestMethod.GET)
	public ModelAndView viewOrderDescriptionDetails(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying shgSchool Mapping page ", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/viewOrderDescriptionDetails");
		return modelAndView;

	} */
//************************************************************************************************
	/*
	 * @RequestMapping(value = "/downloadDeptLetter/{id}", method =
	 * RequestMethod.GET) public void downloadDeptLetter(@PathVariable String id,
	 * HttpServletRequest request, HttpServletResponse response) throws Exception {
	 * 
	 * String docId = "";
	 * logger.info("downloadDeptLetter Call from Indentor Controller "); try { docId
	 * = SUPUtil.decryptParam(id); logger.info("downloaddeptLetter Decrypted Id= " +
	 * docId);
	 * 
	 * } catch (Exception e) { logger.
	 * error("Error in downloadEwayBill in Invoice download errror message = " + e);
	 * } OrderDescription od =
	 * orderDescriptionRepository.findOne(Long.parseLong(docId)); String fileName =
	 * documentsPath + File.separator + reportPath + File.separator +
	 * od.getLabReport();
	 * 
	 * if (fileName != null) { try { File file = new File(fileName); InputStream is
	 * = new FileInputStream(file);
	 * 
	 * // MIME type of the file response.setContentType("application/octet-stream");
	 * // Response header response.setHeader("Content-Disposition",
	 * "attachment; filename=\"" + file.getName() + "\""); // Read from the file and
	 * write into the response OutputStream os = response.getOutputStream(); byte[]
	 * buffer = new byte[1024]; int len; while ((len = is.read(buffer)) != -1) {
	 * os.write(buffer, 0, len); } os.flush(); os.close(); is.close(); } catch
	 * (Exception e) { logger.
	 * error("Error in downloadEwayBill in Invoice download errror message = " + e);
	 * redirectStrategy.sendRedirect(request, response, "/404"); } } }
	 */
	
//******************removing uniformDeliveryMis1 references********************************
/*	@RequestMapping(value = "/uniformDeliveryMis1", method = RequestMethod.GET)
	public ModelAndView uniformDeliveryMis1(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying view uniformDeliveryMis1 Page", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/uniformDeliveryMis1");
		return modelAndView;
	}*/
//****************************************************************************************
//******************removing uniformDeliveryMis1 references********************************
	
/*	@RequestMapping(value = "/fetchUniformDeliveryMis1", method = RequestMethod.GET)
	@ResponseBody
	public String fetchUniformDeliveryMis1(HttpServletRequest request) throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Fetching Fetch Payment File Detail ", user.getUsername(),
				user.getAuthorities());
		ResponseDataTableJson json = new ResponseDataTableJson();

		try {
			String searchBoxVal = request.getParameter("searchBoxVal");
			String status = request.getParameter("status");
			String district = request.getParameter("district");
			String localbody = request.getParameter("localbody");
			String block = request.getParameter("block");
			String educationBlock = request.getParameter("educationblock");
			String sessionId = request.getParameter("sessionId");

			Map<String, String> requestMap = new LinkedHashMap<String, String>();
			requestMap.put("searchBoxVal", searchBoxVal);
			requestMap.put("status", status);
			requestMap.put("district", district);
			requestMap.put("localbody", localbody);
			requestMap.put("block", block);
			requestMap.put("educationBlock", educationBlock);
			requestMap.put("sessionId", sessionId);

			String sSortCol = request.getParameter("iSortCol_0");
			String sSortDir = request.getParameter("sSortDir_0");
			String sColName = request.getParameter("mDataProp_" + sSortCol);

			// Fetch the page number from client
			Integer pageNumber = 0;

			// Fetch Page display length
			Integer pageDisplayLength = Integer.valueOf(request.getParameter("iDisplayLength"));

			if (null != request.getParameter("iDisplayStart")) {
				pageNumber = (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
			}

			Sort sort = null;
			if (sColName != null) {
				if (StringUtils.equals("asc", sSortDir)) {
					sort = Sort.by(Direction.ASC, sColName);
				} else {
					sort = Sort.by(Direction.DESC, sColName);
				}
			} else {
				sort = Sort.by(Direction.DESC, "id"); // default sorting
			}

			Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
			if (user != null) {
				ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
				json = dashBordService.getUniformDeliveryMis1(pageable, userProfileBean, requestMap);
			}

		} catch (Exception e) {
			String errorMsg = e.getMessage();
			logger.error("User - " + user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
		}
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonResponse = gson.toJson(json);
		return jsonResponse;
	} */
//*******************************************************************************************

	//******************removing uniformDeliveryMis2 references********************************
/*	@RequestMapping(value = "/uniformDeliveryMis2", method = RequestMethod.GET)
	public ModelAndView uniformDeliveryMis2(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying view uniformDeliveryMis1 Page", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/uniformDeliveryMis2");
		return modelAndView;
	} */

	//****************************************************************************
	
	//******************removing uniformDeliveryMis1 references********************************
/*	@RequestMapping(value = "/fetchUniformDeliveryMis2", method = RequestMethod.GET)
	@ResponseBody
	public String fetchUniformDeliveryMis2(HttpServletRequest request) throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Fetching Fetch Payment File Detail ", user.getUsername(),
				user.getAuthorities());
		ResponseDataTableJson json = new ResponseDataTableJson();

		try {
			String searchBoxVal = request.getParameter("searchBoxVal");
			String status = request.getParameter("status");
			String district = request.getParameter("district");
			String localbody = request.getParameter("localbody");
			String block = request.getParameter("block");
			String educationBlock = request.getParameter("educationblock");
			String subDepartment = request.getParameter("subDepartment");
			String sessionId = request.getParameter("sessionId");

			Map<String, String> requestMap = new LinkedHashMap<String, String>();
			requestMap.put("searchBoxVal", searchBoxVal);
			requestMap.put("status", status);
			requestMap.put("district", district);
			requestMap.put("localbody", localbody);
			requestMap.put("block", block);
			requestMap.put("educationBlock", educationBlock);
			requestMap.put("subDepartment", subDepartment);
			requestMap.put("sessionId", sessionId);

			String sSortCol = request.getParameter("iSortCol_0");
			String sSortDir = request.getParameter("sSortDir_0");
			String sColName = request.getParameter("mDataProp_" + sSortCol);

			// Fetch the page number from client
			Integer pageNumber = 0;

			// Fetch Page display length
			Integer pageDisplayLength = Integer.valueOf(request.getParameter("iDisplayLength"));

			if (null != request.getParameter("iDisplayStart")) {
				pageNumber = (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
			}

			Sort sort = null;
			if (sColName != null) {
				if (StringUtils.equals("asc", sSortDir)) {
					sort = Sort.by(Direction.ASC, sColName);
				} else {
					sort = Sort.by(Direction.DESC, sColName);
				}
			} else {
				sort = Sort.by(Direction.DESC, "id"); // default sorting
			}

			Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
			if (user != null) {
				ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
				json = dashBordService.getUniformDeliveryMis2(pageable, userProfileBean, requestMap);
			}

		} catch (Exception e) {
			String errorMsg = e.getMessage();
			logger.error("User - " + user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
		}
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonResponse = gson.toJson(json);
		return jsonResponse;
	} */
//*****************************************************************************************
	@RequestMapping(value = "/initSrlmShg", method = RequestMethod.GET)
	public SrlmShgBean initSrlmShg(HttpServletRequest request) {
		SrlmShgBean bean = new SrlmShgBean();
		List<SrlmSHGMemberBean> srlmSHGMemberBeanList = new ArrayList<SrlmSHGMemberBean>();
		SrlmSHGMemberBean srlmSHGMemberBean = new SrlmSHGMemberBean();
		srlmSHGMemberBean.setId(null);
		srlmSHGMemberBean.setEducation(null);
		srlmSHGMemberBean.setGender(null);
		srlmSHGMemberBean.setMemberName(null);
		srlmSHGMemberBean.setShgJoiningDate(null);
		srlmSHGMemberBean.setDob(null);
		srlmSHGMemberBeanList.add(srlmSHGMemberBean);
		bean.setListSrlmSHGMember(srlmSHGMemberBeanList);
		bean.setSize(1);

		return bean;
	}

	@RequestMapping(value = "/addSrlmSHG", method = RequestMethod.GET)
	public ModelAndView addSHG(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("department/addSrlmSHG");
		return modelAndView;
	}

	@RequestMapping(value = "/addSrlmSHG", method = RequestMethod.POST)
	public ResponseObject addSrlmSHG(@RequestBody SrlmShgBean bean, HttpServletRequest request) throws Exception {
		// logger.info("----------------------addSrlmSHG
		// ShgOwnerName-----------------"+bean.getShgOwnerName());
		User user = SUPUtil.getUserDetail();
		ResponseObject response = new ResponseObject();
		try {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			String errorMsg = sHGService.addSrlmShg(bean, userProfileBean);

			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return response;
			}

			response.setSuccessMessage(
					"Your request to register SHG group for stitching school uniform has been processed successfully");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}
		return response;
	}

	@RequestMapping(value = "/validateSrlmShgGroupCode", method = RequestMethod.GET)
	public ResponseObject validateSrlmShgGroupCode(HttpServletRequest request) {
		ResponseObject response = new ResponseObject();
		String shgGroupCode = request.getParameter("shgGroupCode");
		try {
			String errorMsg = sHGService.validateSrlmShgGroupCode(shgGroupCode);
			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return response;
			}

			// response.setSuccessMessage("");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}
		return response;
	}

	@RequestMapping(value = "/validateSrlmShgMemberGroupCode", method = RequestMethod.GET)
	public ResponseObject validateSrlmShgMemberGroupCode(HttpServletRequest request) {
		ResponseObject response = new ResponseObject();
		String shgMemberGroupCode = request.getParameter("shgMemberGroupCode");
		try {
			String errorMsg = sHGService.validateSrlmShgMemberGroupCode(shgMemberGroupCode);
			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return response;
			}

			// response.setSuccessMessage("");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}
		return response;
	}

	@RequestMapping(value = "/viewSrlmPG", method = RequestMethod.GET)
	public ModelAndView viewPG(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying View PG Shg User Form", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/d");
		ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		String isPermissionToModify = "N";
		String isPermissionAddSrlmPG = "N";
		if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
				.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
			modelAndView = new ModelAndView("department/viewSrlmPG");

			if (userProfileBean != null
					&& userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					&& parentDemography != null && (parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
				isPermissionToModify = "Y";
			}

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
					&& (parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)))) {
				isPermissionAddSrlmPG = "Y";
			}

			modelAndView.addObject("isPermissionToModify", isPermissionToModify);
			modelAndView.addObject("isPermissionAddSrlmPG", isPermissionAddSrlmPG);
		}

		return modelAndView;
	}

	@RequestMapping(value = "/fetchSRLMPGsInformation", method = RequestMethod.GET)
	@ResponseBody
	public String fetchSRLMPGsInformation(HttpServletRequest request) throws Exception {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Fetching My Department User List", user.getUsername(),
				user.getAuthorities());
		SRLMPGsJson jsonResponse = new SRLMPGsJson();

		try {

			String searchBoxVal = request.getParameter("searchBoxVal");
			String isStitchingUniform = request.getParameter("isStitchingUniform");
			String isApproved = request.getParameter("isApproved");
			String district = request.getParameter("district");
			String localbody = request.getParameter("localbody");
			String block = request.getParameter("block");
			int rowCounts = 0;

			Map<String, String> requestMap = new LinkedHashMap<String, String>();
			requestMap.put("searchBoxVal", searchBoxVal);
			requestMap.put("isStitchingUniform", isStitchingUniform);
			requestMap.put("isApproved", isApproved);
			requestMap.put("district", district);
			requestMap.put("localbody", localbody);
			requestMap.put("block", block);

			String sSortCol = request.getParameter("iSortCol_0");
			String sSortDir = request.getParameter("sSortDir_0");
			String sColName = request.getParameter("mDataProp_" + sSortCol);

			// Fetch the page number from client
			Integer pageNumber = 0;

			// Fetch Page display length
			Integer pageDisplayLength = Integer.valueOf(request.getParameter("iDisplayLength"));

			if (null != request.getParameter("iDisplayStart")) {
				pageNumber = (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
			}

			Sort sort = null;
			if (sColName != null) {
				if (StringUtils.equals("asc", sSortDir)) {
					sort = Sort.by(Direction.ASC, sColName);
				} else {
					sort = Sort.by(Direction.DESC, sColName);
				}
			} else {
				sort = Sort.by(Direction.DESC, "id"); // default sorting
			}
			Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
			List<SrlmPgBean> bean = new ArrayList<>();
			if (user != null) {
				ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
				rowCounts = sHGService.getSRLMPGsInformationCounts(pageable, userProfileBean, requestMap);
				if (rowCounts > 0) {
					bean = sHGService.getSRLMPGsInformation(pageable, userProfileBean, requestMap);
				}
			}
			jsonResponse.setiTotalDisplayRecords(rowCounts);
			jsonResponse.setiTotalRecords(rowCounts);
			jsonResponse.setAaData(bean);
		} catch (Exception e) {
			String errorMsg = e.getMessage();
			logger.error("User - " + user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
		}
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String responseJson = gson.toJson(jsonResponse);
		return responseJson;
	}

	@RequestMapping(value = "/initSrlmPg", method = RequestMethod.GET)
	public SrlmPgBean initSrlmPg(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying initSrlm PG User Form", user.getUsername(),
				user.getAuthorities());
		SrlmPgBean bean = new SrlmPgBean();
		return bean;
	}

	@RequestMapping(value = "/validateSrlmPgGroupCode", method = RequestMethod.GET)
	public ResponseObject validateSrlmPgGroupCode(HttpServletRequest request) {
		ResponseObject response = new ResponseObject();
		String pgGroupCode = request.getParameter("pgGroupCode");
		try {
			String errorMsg = sHGService.validateSrlmPgGroupCode(pgGroupCode);
			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return response;
			}

			// response.setSuccessMessage("");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}
		return response;
	}

	@RequestMapping(value = "/addSrlmPG", method = RequestMethod.GET)
	public ModelAndView addSrlmPG(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Add Srlm PG User Form", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/addSrlmPG");
		return modelAndView;
	}

	@RequestMapping(value = "/addSrlmPG", method = RequestMethod.POST)
	public ResponseObject addSrlmPG(@RequestBody SrlmPgBean bean, HttpServletRequest request) throws Exception {
		// logger.info("----------------------addSrlmPG
		// ShgOwnerName-----------------"+bean.getShgOwnerName());
		User user = SUPUtil.getUserDetail();
		ResponseObject response = new ResponseObject();
		try {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			String errorMsg = sHGService.addSrlmPg(bean, userProfileBean);

			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return response;
			}

			response.setSuccessMessage("Your request to register SRLM PG has been processed successfully");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}
		return response;
	}

	@RequestMapping(value = "/editSrlmPG/{id}", method = RequestMethod.GET)
	public ModelAndView editSRLMPgDetails(@PathVariable String id, HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying edit page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/editSrlmPG");
		return modelAndView;
	}

	@RequestMapping(value = "/fetchSRLMPGsInformationForEdit/{pgCode}", method = RequestMethod.GET)
	public SrlmPgBean fetchSRLMPGsInformationForEdit(@PathVariable String pgCode, HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		String SRLMpgCode = SUPUtil.decryptParam(pgCode);
		SrlmPgBean bean = null;

		try {
			if (user != null) {
				bean = sHGService.getSrlmPgBean(SRLMpgCode);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping(value = "/viewSrlmFPO", method = RequestMethod.GET)
	public ModelAndView viewFPO(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying View FPO Shg User Form", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/dashboard");
		ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		String isPermissionToModify = "N";
		String isPermissionAddSrlmFPO = "N";
		if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
				.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
			modelAndView = new ModelAndView("department/viewSrlmFPO");

			if (userProfileBean != null
					&& userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					&& parentDemography != null && (parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
				isPermissionToModify = "Y";
			}

			if (parentDemography != null && (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
					&& (parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)))) {
				isPermissionAddSrlmFPO = "Y";
			}

			modelAndView.addObject("isPermissionToModify", isPermissionToModify);
			modelAndView.addObject("isPermissionAddSrlmFPO", isPermissionAddSrlmFPO);
		}

		return modelAndView;
	}

	@RequestMapping(value = "/fetchSRLMFPOsInformation", method = RequestMethod.GET)
	@ResponseBody
	public String fetchSRLMFPOsInformation(HttpServletRequest request) throws Exception {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Fetching My Department User List", user.getUsername(),
				user.getAuthorities());
		SRLMFPOsJson jsonResponse = new SRLMFPOsJson();

		try {

			String searchBoxVal = request.getParameter("searchBoxVal");
			String isStitchingUniform = request.getParameter("isStitchingUniform");
			String isApproved = request.getParameter("isApproved");
			String district = request.getParameter("district");
			String localbody = request.getParameter("localbody");
			String block = request.getParameter("block");
			int rowCounts = 0;

			Map<String, String> requestMap = new LinkedHashMap<String, String>();
			requestMap.put("searchBoxVal", searchBoxVal);
			requestMap.put("isStitchingUniform", isStitchingUniform);
			requestMap.put("isApproved", isApproved);
			requestMap.put("district", district);
			requestMap.put("localbody", localbody);
			requestMap.put("block", block);

			String sSortCol = request.getParameter("iSortCol_0");
			String sSortDir = request.getParameter("sSortDir_0");
			String sColName = request.getParameter("mDataProp_" + sSortCol);

			// Fetch the page number from client
			Integer pageNumber = 0;

			// Fetch Page display length
			Integer pageDisplayLength = Integer.valueOf(request.getParameter("iDisplayLength"));

			if (null != request.getParameter("iDisplayStart")) {
				pageNumber = (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
			}

			Sort sort = null;
			if (sColName != null) {
				if (StringUtils.equals("asc", sSortDir)) {
					sort = Sort.by(Direction.ASC, sColName);
				} else {
					sort = Sort.by(Direction.DESC, sColName);
				}
			} else {
				sort = Sort.by(Direction.DESC, "id"); // default sorting
			}
			Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
			List<SrlmFpoBean> bean = new ArrayList<>();
			if (user != null) {
				ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
				rowCounts = sHGService.getSRLMFPOsInformationCounts(pageable, userProfileBean, requestMap);
				if (rowCounts > 0) {
					bean = sHGService.getSRLMFPOsInformation(pageable, userProfileBean, requestMap);
				}
			}
			jsonResponse.setiTotalDisplayRecords(rowCounts);
			jsonResponse.setiTotalRecords(rowCounts);
			jsonResponse.setAaData(bean);
		} catch (Exception e) {
			String errorMsg = e.getMessage();
			logger.error("User - " + user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
		}
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String responseJson = gson.toJson(jsonResponse);
		return responseJson;
	}

	@RequestMapping(value = "/initSrlmFpo", method = RequestMethod.GET)
	public SrlmFpoBean initSrlmFPO(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying initSrlm FPO User Form", user.getUsername(),
				user.getAuthorities());
		SrlmFpoBean bean = new SrlmFpoBean();
		return bean;
	}

	@RequestMapping(value = "/validateSrlmFpoGroupCode", method = RequestMethod.GET)
	public ResponseObject validateSrlmFpoGroupCode(HttpServletRequest request) {
		ResponseObject response = new ResponseObject();
		String fpoGroupCode = request.getParameter("fpoGroupCode");
		try {
			String errorMsg = sHGService.validateSrlmFpoGroupCode(fpoGroupCode);
			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return response;
			}

			// response.setSuccessMessage("");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}
		return response;
	}

	@RequestMapping(value = "/addSrlmFPO", method = RequestMethod.GET)
	public ModelAndView addSrlmFPO(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Add Srlm FPO User Form", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/addSrlmFPO");
		return modelAndView;
	}

	@RequestMapping(value = "/addSrlmFPO", method = RequestMethod.POST)
	public ResponseObject addSrlmFPO(@RequestBody SrlmFpoBean bean, HttpServletRequest request) throws Exception {
		// logger.info("----------------------addSrlmFPO
		// ShgOwnerName-----------------"+bean.getShgOwnerName());
		User user = SUPUtil.getUserDetail();
		ResponseObject response = new ResponseObject();
		try {
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			String errorMsg = sHGService.addSrlmFpo(bean, userProfileBean);

			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return response;
			}

			response.setSuccessMessage("Your request to register SRLM Fpo has been processed successfully");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}
		return response;
	}

	@RequestMapping(value = "/editSrlmFPO/{id}", method = RequestMethod.GET)
	public ModelAndView editSRLMFpoDetails(@PathVariable String id, HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying edit page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/editSrlmFPO");
		return modelAndView;
	}

	@RequestMapping(value = "/fetchSRLMFPOsInformationForEdit/{fpoCode}", method = RequestMethod.GET)
	public SrlmFpoBean fetchSRLMFPOsInformationForEdit(@PathVariable String fpoCode, HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		String SRLMfpoCode = SUPUtil.decryptParam(fpoCode);
		SrlmFpoBean bean = null;

		try {
			if (user != null) {
				bean = sHGService.getSrlmFpoBean(SRLMfpoCode);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
//************************************removing uniformOrderDetails reference*******************
/*	@RequestMapping(value = "/classWiseUniformOrderDetails", method = RequestMethod.GET)
	public ModelAndView orderReport(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying view order report Page", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/classWiseUniformOrderDetails");
		return modelAndView;
	}  */
//*********************************************************************************************
	
//******************removing references for classWiseUniformOrderDetails ************************
/*	@RequestMapping(value = "/fetchOrderReportDetails", method = RequestMethod.GET)
	@ResponseBody
	public String fetchOrderReportDetails(HttpServletRequest request) throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Fetching Fetch fetchOrderReportDetails ", user.getUsername(),
				user.getAuthorities());
		ResponseDataTableJson json = new ResponseDataTableJson();

		try {
			String searchBoxVal = request.getParameter("searchBoxVal");
			String district = request.getParameter("district");
			String block = request.getParameter("block");
			String sessionId = request.getParameter("sessionId");

			Map<String, String> requestMap = new LinkedHashMap<String, String>();
			requestMap.put("searchBoxVal", searchBoxVal);
			requestMap.put("district", district);
			requestMap.put("block", block);
			requestMap.put("sessionId", sessionId);

			String sSortCol = request.getParameter("iSortCol_0");
			String sSortDir = request.getParameter("sSortDir_0");
			String sColName = request.getParameter("mDataProp_" + sSortCol);

			// Fetch the page number from client
			Integer pageNumber = 0;

			// Fetch Page display length
			Integer pageDisplayLength = Integer.valueOf(request.getParameter("iDisplayLength"));

			if (null != request.getParameter("iDisplayStart")) {
				pageNumber = (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
			}

			Sort sort = null;
			if (sColName != null) {
				if (StringUtils.equals("asc", sSortDir)) {
					sort = Sort.by(Direction.ASC, sColName);
				} else {
					sort = Sort.by(Direction.DESC, sColName);
				}
			} else {
				sort = Sort.by(Direction.DESC, "id"); // default sorting
			}

			Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
			if (user != null) {
				ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
				json = dashBordService.orderReportDetails(pageable, userProfileBean, requestMap);
			}

		} catch (Exception e) {
			String errorMsg = e.getMessage();
			logger.error("User - " + user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
		}
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonResponse = gson.toJson(json);
		return jsonResponse;
	}
*/
	//*************************************************************************************************
	@RequestMapping(value = "/uniformPaymentOrderDetails", method = RequestMethod.GET)
	public ModelAndView PaymentOrderReport(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying view payment order report Page", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/uniformPaymentOrderDetails");
		return modelAndView;
	}

	/*
	 * @RequestMapping(value = "/fetchPaymentOrderReportDetails", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchPaymentOrderReportDetails(HttpServletRequest
	 * request) throws Exception {
	 * 
	 * User user = SUPUtil.getUserDetail(); logger.
	 * info("User - {}, Role - {} - Fetching Fetch fetchPaymentOrderReportDetails ",
	 * user.getUsername(), user.getAuthorities()); ResponseDataTableJson json = new
	 * ResponseDataTableJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * district = request.getParameter("district"); String block =
	 * request.getParameter("block"); String filestatus =
	 * request.getParameter("filestatus");
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("district",
	 * district); requestMap.put("block", block); requestMap.put("filestatus",
	 * filestatus);
	 * 
	 * String sSortCol = request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort); if
	 * (user != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); json =
	 * dashBordService.paymentOrderReportDetails(pageable, userProfileBean,
	 * requestMap); }
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	/*
	 * @RequestMapping(value = "uniformDeliveryStatus", method = RequestMethod.POST,
	 * consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	 * 
	 * @ResponseBody public ResponseObject
	 * uniformDeliveryStatus(@RequestPart("orderId") String orderId,
	 * 
	 * @RequestPart("file") MultipartFile file, HttpServletRequest request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * 
	 * logger.info("User - {}, Role - {} - fetch fetchSchoolShgBucketData",
	 * user.getUsername(), user.getAuthorities()); ResponseObject response = new
	 * ResponseObject(); try { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); String errorMsg =
	 * uniformOrderService.uniformDeliveryStatus(orderId, file, userProfileBean);
	 * 
	 * if (errorMsg != null) { logger.error(errorMsg);
	 * response.setErrorMessage(errorMsg); // Map<String,String> responseMap= new
	 * HashMap<String, String>(); // responseMap.put("error", errorMsg); return
	 * response; }
	 * 
	 * Map<String, String> responseMap = new HashMap<String, String>();
	 * response.setResponseMap(responseMap);
	 * 
	 * response.setSuccessMessage(
	 * "प्रदाय किये गए गणवेश एवं गणवेश की संख्या पूर्ण रूप से आर्डर में निर्धारित स्कूल को प्रदाय कर दिये गए हैं सफलतापूर्वक सुनिश्चित कर दिये गए हैं |"
	 * ); } catch (Exception e) { response.setErrorMessage(e.getMessage()); }
	 * 
	 * return response; }
	 */

	/*
	 * @RequestMapping(value = "/downloadDeliveredFile/{orderId}", method =
	 * RequestMethod.GET) public void downloadDeliveredFile(@PathVariable String
	 * orderId, HttpServletRequest request, HttpServletResponse response) throws
	 * Exception { try { String fileName =
	 * uniformOrderService.downloadDeliveredFile(SUPUtil.decryptParam(orderId)); //
	 * String fileName = uniformOrderService.downloadDeliveredFile(orderId); if
	 * (fileName != null) { File file = new File(fileName); if (file.exists()) {
	 * InputStream is = new FileInputStream(file); // MIME type of the file
	 * response.setContentType("application/octet-stream"); // Response header
	 * response.setHeader("Content-Disposition", "attachment; filename=\"" +
	 * file.getName() + "\""); // Read from the file and write into the response
	 * OutputStream os = response.getOutputStream(); byte[] buffer = new byte[1024];
	 * int len; while ((len = is.read(buffer)) != -1) { os.write(buffer, 0, len); }
	 * os.flush(); os.close(); is.close(); } } } catch (Exception e) {
	 * e.printStackTrace(); }
	 * 
	 * }
	 */
	/*
	 * @RequestMapping(value = "/initiateOrderApprove", method = RequestMethod.POST)
	 * public ResponseObject initiateOrderApprove(@RequestParam(value = "workids",
	 * required = true) String orderIds, HttpServletRequest httpServletRequest) {
	 * 
	 * User user = SUPUtil.getUserDetail(); logger.info("User - " + user.getUsername() +
	 * ", Role - " + user.getAuthorities() + " - Unlock Work");
	 * 
	 * ResponseObject response = new ResponseObject();
	 * 
	 * try { if (user != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, httpServletRequest); String[]
	 * orderIdArr = orderIds.split(","); String errorMsg = null; response =
	 * uniformOrderService.initiateOrderApprove(userProfileBean, orderIdArr); if
	 * (response.getErrorMessage() != null) { response.setErrorMessage(errorMsg);
	 * logger.error( "User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } else {
	 * response.setSuccessMessage("Initiate Draft Order Approved successfully!");
	 * logger.info("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - Initiate Order Approved successfully!"); } } }
	 * catch (Exception e) { String errorMsg = e.getMessage();
	 * response.setErrorMessage(errorMsg);
	 * logger.error("An Exception Occured inside initiateOrderApprove Method"); }
	 * return response; }
	 */

	/*
	 * @RequestMapping(value = "/orderApprove", method = RequestMethod.POST) public
	 * ResponseObject draftOrderApprove(@RequestParam(value = "workids", required =
	 * true) String orderIds, HttpServletRequest httpServletRequest) {
	 *
	 * User user = SUPUtil.getUserDetail(); logger.info("User - " + user.getUsername() +
	 * ", Role - " + user.getAuthorities() + " - Unlock Work");
	 *
	 * ResponseObject response = new ResponseObject();
	 *
	 * try { if(user!=null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user,httpServletRequest); String[]
	 * orderIdArr = orderIds.split(","); String errorMsg = null; response =
	 * uniformOrderService.draftOrderApprove(userProfileBean,orderIdArr); if
	 * (response.getErrorMessage() != null) { response.setErrorMessage(errorMsg);
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } else {
	 * response.setSuccessMessage("Order Approved successfully!");
	 * logger.info("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - Order Approved successfully!"); } } }catch
	 * (Exception e) { String errorMsg = e.getMessage();
	 * response.setErrorMessage(errorMsg);
	 * logger.error("An Exception Occured inside draftOrderApprove Method"); }
	 * return response; }
	 */

	@RequestMapping(value = "/draftOrderFileDetail", method = RequestMethod.GET)
	public ModelAndView draftOrderFileDetail(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying vdraftOrderFileDetail Page", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/draftOrderFileDetail");
		return modelAndView;

	}

	/*
	 * @RequestMapping(value = "/fetchDraftOrderFileInformation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String fetchDraftOrderFileInformation(HttpServletRequest
	 * request) throws Exception { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching fetchDraftOrderFileInformation",
	 * user.getUsername(), user.getAuthorities()); InitiateDraftOrderFileJson json =
	 * new InitiateDraftOrderFileJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * status = request.getParameter("status"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String educationBlock =
	 * request.getParameter("educationblock"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("status",
	 * status); requestMap.put("district", district); requestMap.put("localbody",
	 * localbody); requestMap.put("block", block); requestMap.put("educationBlock",
	 * educationBlock); String sSortCol = request.getParameter("iSortCol_0"); String
	 * sSortDir = request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<InitiateDraftOrderFileBean> bean = new ArrayList<>(); if (user != null)
	 * { ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); if (userProfileBean != null &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) ||
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM) ||
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) &&
	 * (userProfileBean.getOffice().getDemography().getDemographyTypeBean().
	 * getDemographyTypeName() .equalsIgnoreCase(Constants.DISTRICT))) { rowCounts =
	 * uniformOrderService.getDraftOrderFileInformationCounts(pageable,
	 * userProfileBean, requestMap); if (rowCounts > 0) { bean =
	 * uniformOrderService.getDraftOrderFileInformation(pageable, userProfileBean,
	 * requestMap); } }
	 * 
	 * } json.setiTotalDisplayRecords(rowCounts); json.setiTotalRecords(rowCounts);
	 * json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	/*
	 * @RequestMapping(value = "/initiateDraftOrderFile/{id}", method =
	 * RequestMethod.GET) public ModelAndView initiateDraftOrderFile(@PathVariable
	 * String id, HttpServletRequest request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Displaying initiateDraftOrderFile Page",
	 * user.getUsername(), user.getAuthorities()); ModelAndView modelAndView = new
	 * ModelAndView("department/initiateDraftOrderFile"); // String reqParam =
	 * (!StringUtils.isEmpty(request.getParameter("reqParam")) //
	 * )?request.getParameter("reqParam") :null; // if(reqParam!=null)reqParam =
	 * SUPUtil.decryptParam(reqParam); String isPermissionApprovePaymentFile = "N";
	 * if (user != null) {
	 * 
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request);
	 * 
	 * if (userProfileBean != null &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) ||
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM) ||
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) &&
	 * (userProfileBean.getOffice().getDemography().getDemographyTypeBean().
	 * getDemographyTypeName() .equalsIgnoreCase(Constants.DISTRICT))) {
	 * 
	 * String fileId = SUPUtil.decryptParam(id); if (null != fileId &&
	 * NumberUtils.isNumber(fileId)) { InitiateDraftOrderFileBean
	 * initiateDraftOrderFileBean = commonService
	 * .fetchInitiateDraftOrderFileByFileId(Long.valueOf(fileId)); if
	 * (initiateDraftOrderFileBean != null &&
	 * initiateDraftOrderFileBean.getFile_status()
	 * .equals(Constants.DRAFT_FILE_ORDER_STATUS_PENDING)) {
	 * isPermissionApprovePaymentFile = "Y"; } }
	 * 
	 * } } modelAndView.addObject("isPermissionApprovePaymentFile",
	 * isPermissionApprovePaymentFile); return modelAndView; }
	 */
	/*
	 * @RequestMapping(value = "/fetchDraftOrderFileDetailByFileId/{id}", method =
	 * RequestMethod.GET, produces = "application/json;charset=UTF-8") public String
	 * fetchDraftOrderFileDetailByFileId(@PathVariable String id, HttpServletRequest
	 * request) { User user = SUPUtil.getUserDetail(); logger.
	 * info("User - {}, Role - {} - Displaying getInitiateOrderDraftInformation Page"
	 * , user.getUsername(), user.getAuthorities());
	 * 
	 * String fileId = SUPUtil.decryptParam(id); Map<String, String> requestMap =
	 * new LinkedHashMap<String, String>();
	 * 
	 * List<SchoolUniformOrderBean> json = null; if (user != null && fileId != null)
	 * { requestMap.put("fileId", fileId); ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); json =
	 * uniformOrderService.getInitiateOrderDraftInformation(userProfileBean,
	 * requestMap); }
	 * 
	 * Gson gson = new GsonBuilder().setPrettyPrinting().create(); String
	 * jsonResponse = gson.toJson(json); return jsonResponse;
	 * 
	 * }
	 */

	/*
	 * @RequestMapping(value = "approveDraftOrdderStatus", method =
	 * RequestMethod.POST, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
	 * 
	 * @ResponseBody public ResponseObject
	 * approveDraftOrdderStatus(@RequestPart("fileId") String fileId,
	 * 
	 * @RequestPart("decision") String decision, @RequestPart("remark") String
	 * remarks,
	 * 
	 * @RequestPart("date") String date, @RequestPart("file") MultipartFile file,
	 * HttpServletRequest request) {
	 * 
	 * User user = SUPUtil.getUserDetail();
	 * 
	 * logger.info("User - {}, Role - {} - fetch approveDraftOrdderStatus",
	 * user.getUsername(), user.getAuthorities()); ResponseObject response = new
	 * ResponseObject(); try {
	 * 
	 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
	 * request); Date newDate = new SimpleDateFormat("yyyy-MM-dd").parse(date);
	 * response = uniformOrderService.draftOrderApprove(userProfileBean, fileId,
	 * decision, remarks, file, newDate); if (response.getErrorMessage() != null) {
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + response.getErrorMessage()); } else {
	 * response.setSuccessMessage("Draft Order Approved successfully!");
	 * logger.info("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " -Draft Order Approved successfully!"); }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); logger.error("User - " +
	 * user.getUsername() + ", Role - " + user.getAuthorities() + " - " +
	 * e.getMessage()); response.setErrorMessage(e.getMessage()); }
	 * 
	 * return response; }
	 */

	/*
	 * @RequestMapping(value = "/deletebyorderid", method = RequestMethod.POST)
	 * 
	 * public Response unmappedOrder(@RequestBody OrderIdDetailBean
	 * orderIdDetailBean) {
	 * 
	 * logger.info("Inside unmappedOrder Controller...."); Response response = new
	 * Response(); String res = null;
	 * 
	 * try { res =
	 * orderdeleteDetailsService.deleteAndUpdateDataByOrderId(orderIdDetailBean);
	 * 
	 * if (res.equals("Data unmapped successfully")) {
	 * 
	 * logger.info("Data unmapped successfully....");
	 * response.setMessage("Data unmapped successfully"); response.setCode("200"); }
	 * else { logger.info("Order ID & School Code not found.....");
	 * response.setMessage(res); response.setCode("404"); } } catch
	 * (DataNotFoundException e) { logger.error(e.getMessage());
	 * e.printStackTrace();
	 * 
	 * } return response; }
	 */
// Functionality for uploading respone file
	/*
	 * Ashish Tiwari Pdf File Upload Code strat
	 */

//**********************removing upload response file**********************************
/*	@RequestMapping(value = "/uploadResponseFile", method = RequestMethod.GET)
	public ModelAndView uploadResponseFile() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/uploadResponseFile");
		System.out.println("responseFile");

		return modelAndView;
	} */
//*************************************************************************************
	// Upload Vendor ID

	@RequestMapping(value = "/bulkUploadVendorId", method = RequestMethod.GET)
	public ModelAndView bulkUploadVendorId(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/bulkUploadVendorId");
		/*
		 * String isPermissionGenerateBulkFile = "N"; if (user != null) {
		 *
		 * ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user,
		 * request); DemographyBean parentDemography =
		 * CommonData.getInstance().demography
		 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId()); if
		 * (parentDemography != null &&
		 * (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
		 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
		 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
		 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))))) {
		 * isPermissionGenerateBulkFile = "Y"; }
		 *
		 * if (parentDemography != null &&
		 * (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
		 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
		 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
		 * Constants.DEMOGRAPHY_TYPEID_STATE || parentDemography.getDemographyTypeBean()
		 * .getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT))))) {
		 * isPermissionGenerateBulkFile = "Y"; }
		 *
		 * String errormsg =
		 * SUPUtil.isPermissionToCreateAndApproveWorkOrder(userProfileBean);
		 *
		 * } modelAndView.addObject("isPermissionGenerateBulkFile",
		 * isPermissionGenerateBulkFile);
		 */
		return modelAndView;
	}

	//*****************removing uploadPDF reference******************************
/*	@RequestMapping(value = "/uploadPdfFile", method = RequestMethod.GET)
	public ModelAndView uploadPdfFile() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/uploadPdfFile");

		return modelAndView;
	} */
//**********************************************************************************
	@RequestMapping(value = "/uploadVendorId", method = RequestMethod.GET)
	public ModelAndView uploadVendorId() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/uploadVendorId");

		return modelAndView;
	}

	 

	/*
	 * @PostMapping("/uploadPdfFile") public ResponseEntity<Response>
	 * uploadPdfFile(@RequestParam("file") MultipartFile file,
	 * 
	 * @RequestParam("filename") String filename) throws Exception {
	 * logger.info("UploadPDFResponseAdvancePaymentController Controller....");
	 * 
	 * Response response = new Response();
	 * 
	 * if (file.isEmpty()) { logger.info("Upload file was empty....");
	 * response.setCode("400"); response.setMessage("Upload file was empty");
	 * response.setObject(null); return ResponseEntity.ok().body(response); } else {
	 * // Check if the filename already exists in the database boolean isDuplicate =
	 * uploadPDFResponseAdvancePaymentService.isFileNameDuplicate(filename);
	 * 
	 * if (isDuplicate) {
	 * logger.info("File with the same filename already exists in the database....."
	 * ); response.setCode("409"); response.
	 * setMessage("File with the same filename already exists in the database.");
	 * response.setObject(null); return ResponseEntity.ok().body(response); } else {
	 * try { // Create the upload directory if it doesn't exist File uploadDir = new
	 * File(digiGovPdfFilePath); if (!uploadDir.exists()) { uploadDir.mkdirs(); }
	 * 
	 * // Save the file in the upload directory String filePath =
	 * saveUploadedFile(file, digiGovPdfFilePath);
	 * 
	 * // Save the file information in the database LocalDateTime uploadDate =
	 * LocalDateTime.now();
	 * uploadPDFResponseAdvancePaymentService.saveFileRecord(filename, filePath,
	 * uploadDate);
	 * 
	 * logger.info("File upload successfully...."); response.setCode("200");
	 * response.setMessage("File upload successfully");
	 * response.setObject(filePath); return ResponseEntity.ok().body(response); }
	 * catch (IOException e) { response.setCode("500");
	 * response.setMessage("File upload failed: " + e.getMessage());
	 * response.setObject(null); return ResponseEntity.ok().body(response); } } } }
	 */

	private String saveUploadedFile(MultipartFile file, String uploadDir) throws IOException {
		String fileName = file.getOriginalFilename();
		String filePath = Paths.get(uploadDir, fileName).toString();
		File dest = new File(filePath);
		file.transferTo(dest);
		return filePath;
	}

	/*
	 * Ashish Tiwari Pdf File Download Code strat
	 */

	@GetMapping("/downloadpdf")
	public ResponseEntity<byte[]> uploadFileForGallery(@RequestParam("path") String filePath) {
		byte[] readAllBytes = null;
		HttpHeaders headers = null;
		try {
			String file = filePath.replace("\\", "/");
			ArrayList<Object> arrList = new ArrayList();
			double random1 = Math.random();
			String random = String.valueOf(random1);
			System.out.println(random);
			random = random.substring(random.indexOf(".") + 1);
			Path path = Paths.get(file);
			readAllBytes = Files.readAllBytes(path);
			headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_PDF);
			headers.set("Content-Disposition", String.format("attachment; filename=response-file-23" + ".pdf"));
		} catch (Exception e) {

//			return new ResponseEntity<>(null, null, HttpStatus.NOT_FOUND);
			// Catch block mein aise likhein:
			return new ResponseEntity<byte[]>(null, new HttpHeaders(), HttpStatus.NOT_FOUND);

		}

		ResponseEntity<byte[]> responseEntity = new ResponseEntity<>(readAllBytes, headers, HttpStatus.OK);

		return responseEntity;
	}

	/*
	 * @PostMapping(value = "/uploadResponseFile", produces = "application/json")
	 * public Response uploadExcelFile(HttpServletRequest req, HttpServletResponse
	 * res,
	 * 
	 * @RequestParam("file") MultipartFile file, @RequestParam("sessionId") Long
	 * sessionId,
	 * 
	 * @RequestParam("paymentType") String paymentType) throws Exception {
	 * 
	 * logger.info("Inside FinalPaymentResponseFile Controller...."); Response
	 * response = new Response(); // File destinationFile = null; try { if
	 * (file.isEmpty()) { response.setCode("400");
	 * response.setMessage("Uploaded file is empty"); return response; } String
	 * destinationPath = responseFilePath; File destinationDir = new
	 * File(destinationPath); if (!destinationDir.exists()) {
	 * destinationDir.mkdirs(); }
	 * 
	 * File destinationFile = new File(destinationDir, file.getOriginalFilename());
	 * file.transferTo(destinationFile);
	 * 
	 * return convertExcel.uploadExcelData(destinationFile.getAbsolutePath(),
	 * sessionId, paymentType); } catch (IOException e) { e.printStackTrace();
	 * response.setCode("500"); response.setMessage("Error uploading file: " +
	 * e.getMessage()); return response; } }
	 */
	// This method is responsible for update payment status flag

	/*
	 * @PostMapping(value = "uploadPDFFileFlag", consumes =
	 * MediaType.APPLICATION_JSON_VALUE) public @ResponseBody String
	 * uploadPDFAdvancePaymentFlag(@RequestBody UploadResponseDTO[]
	 * uploadResponseDTOs) { Gson gson1 = new
	 * GsonBuilder().setPrettyPrinting().create(); User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Displaying viewSchool Page",
	 * user.getUsername(), user.getAuthorities()); response =
	 * service.saveResponse(uploadResponseDTOs);
	 * 
	 * String jsonResponse = gson1.toJson(response); return jsonResponse; }
	 */

//*****************removing ConfirmPaymentStatus reference****************************
	// This method is responsible for fetch uniformOrder district wise.
/*
	@RequestMapping(value = "/ConfirmPaymentStatus", method = RequestMethod.GET)
	public ModelAndView ConfirmPaymentStatus() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/ConfirmPaymentStatus");

		return modelAndView;
	}

	@RequestMapping(value = "/confirmPaymentStatus", method = RequestMethod.GET)
	public ModelAndView confirmPaymentStatus() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/confirmPaymentStatus");

		return modelAndView;
	} */
//****************************************************************************************
	@RequestMapping(value = "/bankMaster", method = RequestMethod.GET)
	public ModelAndView bankMaster() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/bankMaster");

		return modelAndView;
	}

	/* Fetch Data Approval Status for payment */
	/*
	 * @RequestMapping(value = "/fetchPaymentStatusCheckerInformation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String
	 * fetchPaymentStatusCheckerInformation(HttpServletRequest request) throws
	 * Exception { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities());
	 * UploadPDFResponseAdvancePaymentFlagJson json = new
	 * UploadPDFResponseAdvancePaymentFlagJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * status = request.getParameter("status"); String ruralurban =
	 * request.getParameter("ruralurban"); String orderStatus2020 =
	 * request.getParameter("orderStatus2020"); String schoolDataFinalized =
	 * request.getParameter("schoolDataFinalized"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String educationBlock =
	 * request.getParameter("educationblock"); String sessionId =
	 * request.getParameter("sessionId"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("status",
	 * status); requestMap.put("ruralurban", ruralurban);
	 * requestMap.put("orderStatus2020", orderStatus2020);
	 * requestMap.put("schoolDataFinalized", schoolDataFinalized);
	 * requestMap.put("district", district); requestMap.put("localbody", localbody);
	 * requestMap.put("block", block); requestMap.put("educationBlock",
	 * educationBlock); requestMap.put("sessionId", sessionId); String sSortCol =
	 * request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<UploadPDFResponseAdvancePaymentFlagBean> bean = new ArrayList<>(); if
	 * (user != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); rowCounts =
	 * service.getUpdatedPaymentStatusCount(pageable, userProfileBean, requestMap);
	 * if (rowCounts > 0) { bean =
	 * service.getUpdatedPaymentStatusInformation(pageable, userProfileBean,
	 * requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */

	//*****************removing payment status reference*********************************
/*	@RequestMapping(value = "/PaymentStatus", method = RequestMethod.GET)
	public ModelAndView PaymentStatus() {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying viewSchool Page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/PaymentStatus");

		return modelAndView;
	} */
//******************************************************************************************
	/*
	 * @PostMapping(value = "/finalPaymentStatus", consumes =
	 * MediaType.APPLICATION_JSON_VALUE)
	 * 
	 * @ResponseBody public Response updatePaymentstatus(@RequestBody
	 * List<FinalSubmitPaymentStatusDto> finalSubmitPaymentStatusDto) { Response
	 * response = new Response(); List<UploadPDFResponseAdvancePaymentFlag> list =
	 * service.updatestatus(finalSubmitPaymentStatusDto); if (!list.isEmpty()) {
	 * response.setCode("200"); response.setMessage("success");
	 * response.setObject(list); } else { response.setCode("204");
	 * response.setMessage("Data not found"); response.setObject(list); } return
	 * response; }
	 */

	/* fetch Approval Status for payment */

//******************************removing approvalPaymentStatus reference***********************
/*	@RequestMapping(value = "/approvalPaymentStatus", method = RequestMethod.GET)
	public ModelAndView approvalPaymentStatus() {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying approvalPaymentStatus Page", user.getUsername(),
				user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("department/approvalPaymentStatus");

		return modelAndView;
	} */
//***********************************************************************************
	
	/* Fetch Data Approval Status for payment */
	/*
	 * @RequestMapping(value = "/fetchPaymentStatusApprovalInformation", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public String
	 * fetchPaymentStatusApprovalInformation(HttpServletRequest request) throws
	 * Exception { User user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Fetching My School Information",
	 * user.getUsername(), user.getAuthorities());
	 * UploadPDFResponseAdvancePaymentFlagJson json = new
	 * UploadPDFResponseAdvancePaymentFlagJson();
	 * 
	 * try { String searchBoxVal = request.getParameter("searchBoxVal"); String
	 * status = request.getParameter("status"); String ruralurban =
	 * request.getParameter("ruralurban"); String orderStatus2020 =
	 * request.getParameter("orderStatus2020"); String schoolDataFinalized =
	 * request.getParameter("schoolDataFinalized"); String district =
	 * request.getParameter("district"); String localbody =
	 * request.getParameter("localbody"); String block =
	 * request.getParameter("block"); String educationBlock =
	 * request.getParameter("educationblock"); String sessionId =
	 * request.getParameter("sessionId"); String approverFlag =
	 * request.getParameter("approverFlag"); int rowCounts = 0;
	 * 
	 * Map<String, String> requestMap = new LinkedHashMap<String, String>();
	 * requestMap.put("searchBoxVal", searchBoxVal); requestMap.put("status",
	 * status); requestMap.put("ruralurban", ruralurban);
	 * requestMap.put("orderStatus2020", orderStatus2020);
	 * requestMap.put("schoolDataFinalized", schoolDataFinalized);
	 * requestMap.put("district", district); requestMap.put("localbody", localbody);
	 * requestMap.put("block", block); requestMap.put("educationBlock",
	 * educationBlock); requestMap.put("sessionId", sessionId);
	 * requestMap.put("approverFlag", approverFlag); String sSortCol =
	 * request.getParameter("iSortCol_0"); String sSortDir =
	 * request.getParameter("sSortDir_0"); String sColName =
	 * request.getParameter("mDataProp_" + sSortCol);
	 * 
	 * // Fetch the page number from client Integer pageNumber = 0;
	 * 
	 * // Fetch Page display length Integer pageDisplayLength =
	 * Integer.valueOf(request.getParameter("iDisplayLength"));
	 * 
	 * if (null != request.getParameter("iDisplayStart")) { pageNumber =
	 * (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
	 * }
	 * 
	 * Sort sort = null; if (sColName != null) { if (StringUtils.equals("asc",
	 * sSortDir)) { sort = Sort.by(Direction.ASC, sColName); } else
	 * { sort = Sort.by(Direction.DESC, sColName); } } else { sort
	 * = Sort.by(Direction.DESC, "id"); // default sorting }
	 * 
	 * Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
	 * List<UploadPDFResponseAdvancePaymentFlagBean> bean = new ArrayList<>(); if
	 * (user != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user, request); rowCounts =
	 * service.getUpdatedPaymentStatusCountForApproval(pageable, userProfileBean,
	 * requestMap); if (rowCounts > 0) { bean =
	 * service.getUpdatedPaymentStatusInformationForApproval(pageable,
	 * userProfileBean, requestMap); } } json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(bean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage();
	 * logger.error("User - " + user.getUsername() + ", Role - " +
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */
	/* Save Approval Status for payment */

	/*
	 * @PostMapping(value = "/finalPaymentApprovalStatus", consumes =
	 * MediaType.APPLICATION_JSON_VALUE)
	 * 
	 * @ResponseBody public Response updateApprovalPaymentstatus(@RequestBody
	 * List<ApprovedPaymentStatusDto> approvedPaymentStatusDto) { Response response
	 * = new Response(); List<UploadPDFResponseAdvancePaymentFlag> list =
	 * service.approvedPaymentStatus(approvedPaymentStatusDto); if (!list.isEmpty())
	 * { response.setCode("200"); response.setMessage("success");
	 * response.setObject(list); } else { response.setCode("204");
	 * response.setMessage("Data not found"); response.setObject(list); } return
	 * response; }
	 */

	@PostMapping(value = "/uploadVendorIdSrlm", produces = "application/json")
	public Response uploadVendorRecord(@RequestParam("file") MultipartFile file) throws Exception {

		logger.info("Inside FinalPaymentResponseFile Controller....");

		// SchoolSessionMasterConfig
		// sessionYear=schoolSessionMasterConfigRepository.findById(sessionId);
		Response response = new Response();
		// File destinationFile = null;
		try {
			if (file.isEmpty()) {
				response.setCode("400");
				response.setMessage("Uploaded file is empty");
				return response;
			}
			String destinationPath = vendorIdPath + File.separator;
			// String destinationPath = "C:/UploadVendorIdFilesSRLM";
			File destinationDir = new File(destinationPath);
			if (!destinationDir.exists()) {
				destinationDir.mkdirs();
			}

			File destinationFile = new File(destinationDir, file.getOriginalFilename());
			file.transferTo(destinationFile);

			return srlmService.uploadVendorId(destinationFile.getAbsolutePath());
		} catch (IOException e) {
			e.printStackTrace();
			response.setCode("500");
			response.setMessage("Error uploading file: " + e.getMessage());
			return response;
		}
	}

	/*
	 * @PostMapping(value = "/uploadVendorIdSulm", produces = "application/json")
	 * public Response uploadVendorRecords(@RequestParam("file") MultipartFile file)
	 * throws Exception {
	 * 
	 * logger.info("Inside FinalPaymentResponseFile Controller....");
	 * 
	 * // SchoolSessionMasterConfig //
	 * sessionYear=schoolSessionMasterConfigRepository.findById(sessionId); Response
	 * response = new Response(); // File destinationFile = null; try { if
	 * (file.isEmpty()) { response.setCode("400");
	 * response.setMessage("Uploaded file is empty"); return response; } String
	 * destinationPath = vendorIdPath + File.separator; File destinationDir = new
	 * File(destinationPath); if (!destinationDir.exists()) {
	 * destinationDir.mkdirs(); }
	 * 
	 * File destinationFile = new File(destinationDir, file.getOriginalFilename());
	 * file.transferTo(destinationFile);
	 * 
	 * return sulmService.uploadVendorIdRecord(destinationFile.getAbsolutePath()); }
	 * catch (IOException e) { e.printStackTrace(); response.setCode("500");
	 * response.setMessage("Error uploading file: " + e.getMessage()); return
	 * response; } }
	 */

	@PostMapping(value = "/createSession", consumes = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public Response saveSession(@RequestBody SchoolSessionMasterConfig schoolSessionMasterConfig) {

		logger.info("Create Session Details Controller....");

		Response response = new Response();
		SchoolSessionMasterConfig findByName = schoolSessionMasterConfigRepository
				.findByName(schoolSessionMasterConfig.getName());
		if (findByName != null) {
			response.setCode("204");
			response.setMessage("Acadamic session already exist");
			response.setObject(null);
		} else {

			SchoolSessionMasterConfig sessionMasterCongifResponse = configService.save(schoolSessionMasterConfig);
			response.setCode("200");
			response.setMessage("Acadamic session created successfully");
			response.setObject(sessionMasterCongifResponse);
		}
		return response;
	}

	@GetMapping("/fetchSessionData")
	public Response findAllSessiondetails() {
		logger.info("Inside Fetch Session Details Controller....");
		List<SchoolSessionMasterConfig> dataResponse = configService.findAll();
		Response response = new Response();
		if (dataResponse != null) {
			response.setCode("200");
			logger.info(" Fetch Session Details Data is success.....");
			response.setMessage("success");
			response.setObject(dataResponse);
		} else {
			response.setCode("404");
			logger.info("Fetch Session Details Data not found .........");
			response.setMessage("Data Not Found");
			response.setObject(dataResponse);
		}
		return response;
	}

	@Autowired
	private SHGStitchingConsentService serviceForFetchMemCapacity;

	@GetMapping(value = "/fetchMemCapacity")
	public Response uploadVendorRecords(@RequestParam("deptType") String deptType,
			@RequestParam("sessionID") int sessionID, @RequestParam("district") int district) throws Exception {

		Response response = new Response();
		response = serviceForFetchMemCapacity.fetchMemberPerCapacity(deptType, sessionID, district);
		return response;

	}

	/*
	 * @PostMapping(value = "/addBankSulm", consumes =
	 * MediaType.APPLICATION_JSON_VALUE)
	 * 
	 * @ResponseBody public Response saveBankData(@RequestBody SULMBankMaster
	 * sulmBankData) {
	 * 
	 * logger.info("Create Bank Details Controller....");
	 * 
	 * Response response = new Response(); SULMBankMaster responseData =
	 * sulmBankDataRepository.findByBankName(sulmBankData.getBankName());
	 * 
	 * if (responseData != null) { response.setCode("204");
	 * response.setMessage("Bank Data already exist"); response.setObject(null); }
	 * else {
	 * 
	 * SULMBankMaster sulmBankResponseData = sulmBankDataService.save(sulmBankData);
	 * response.setCode("200"); response.setMessage("Bank created successfully");
	 * response.setObject(sulmBankResponseData); } return response; }
	 */

	/*
	 * @PostMapping(value = "/updateBankSulm", consumes =
	 * MediaType.APPLICATION_JSON_VALUE)
	 * 
	 * @ResponseBody public Response updateBankData(@RequestBody SULMBankMaster
	 * sulmBankData) {
	 * 
	 * logger.info("Create Bank Details Controller....");
	 * 
	 * Response response = new Response(); SULMBankMaster responseData =
	 * sulmBankDataRepository.findByBankCode(sulmBankData.getBankCode());
	 * 
	 * if (responseData != null) { SULMBankMaster sulmBankResponseData =
	 * sulmBankDataService.save(sulmBankData); response.setCode("200");
	 * response.setMessage("Bank data updated successfully");
	 * response.setObject(sulmBankResponseData);
	 * 
	 * } else { response.setCode("204");
	 * response.setMessage("Bank Data doesn't exist"); response.setObject(null);
	 * 
	 * } return response; }
	 */

	/*
	 * @GetMapping("fetchsulmbank/{bankName}") public ResponseEntity<Response>
	 * findByBankName(@PathVariable("bankName") String bankName) {
	 * 
	 * Response response = new Response(); SULMBankMaster BankdataResponse =
	 * sulmBankDataRepository.findByBankName(bankName);
	 * 
	 * if (BankdataResponse == null) { response.setCode("404");
	 * response.setMessage("Bank Data not found"); response.setObject(null);
	 * 
	 * } else {
	 * 
	 * SULMBankMaster dataResponse = sulmBankDataService.findByBankName(bankName);
	 * response.setCode("200");
	 * response.setMessage(" Fetch Bank details successfully");
	 * response.setObject(dataResponse); } return
	 * ResponseEntity.ok().body(response); }
	 */

	@PostMapping(value = "/addBankSrlm", consumes = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public Response saveSrlmBankData(@RequestBody SrlmBankData srlmBankData) {

		logger.info("Create Bank Details Controller....");

		Response response = new Response();
		SrlmBankData responseData = srlmBankDataRepository.findByBankName(srlmBankData.getBankName());

		if (responseData != null) {
			response.setCode("204");
			response.setMessage("Bank Data already exist");
			response.setObject(null);
		} else {

			SrlmBankData srlmBankResponseData = srlmBankDataService.save(srlmBankData);
			response.setCode("200");
			response.setMessage("Bank created successfully");
			response.setObject(srlmBankResponseData);
		}
		return response;
	}

	@PostMapping(value = "/updateBankSrlm", consumes = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public Response updateSrlmBankData(@RequestBody SrlmBankData srlmBankData) {

		logger.info("update Bank Details Controller....");

		Response response = new Response();
		SrlmBankData responseData = srlmBankDataRepository.findByBankName(srlmBankData.getBankName());

		if (responseData != null) {
			response.setCode("204");
			response.setMessage("Bank already exist");
			response.setObject(null);
		} else {

			SrlmBankData srlmBankResponseData = srlmBankDataService.save(srlmBankData);
			response.setCode("200");
			response.setMessage("Bank data updated successfully");
			response.setObject(srlmBankResponseData);
		}
		return response;
	}

	@GetMapping("fetchsrlmbank/{bankName}")
	public ResponseEntity<Response> BankData(@PathVariable("bankName") String bankName) {

		Response response = new Response();
		SrlmBankData BankdataResponse = srlmBankDataRepository.findByBankName(bankName);

		if (BankdataResponse != null) {
			response.setCode("404");
			response.setMessage("Bank Data not found");
			response.setObject(null);

		} else {

			SrlmBankData dataResponse = srlmBankDataService.findByBankName(bankName);
			response.setCode("200");
			response.setMessage(" Fetch Bank details successfully");
			response.setObject(dataResponse);
		}
		return ResponseEntity.ok().body(response);
	}

	@PostMapping("/saveifsccode")
	public ResponseEntity<Response> save(@RequestBody SRLMBankDetailsDto sRLMBankDetailsDto) {

		Response response = new Response();
		SRLMBankDetails dataResponse = sRLMBankDetailsSevice.saveIfscCode(sRLMBankDetailsDto);
		logger.info("SRLMBankDetailsController response" + dataResponse);
		response.setCode("200");
		response.setMessage("Data saved successfully");
		response.setObject(dataResponse);

		return ResponseEntity.ok().body(response);
	}

	@PostMapping("/updateifsccode")
	public ResponseEntity<Response> update(@RequestBody SRLMBankDetailsDto sRLMBankDetailsDto) {

		Optional<SRLMBankDetails> o = srlmBankDetailsRepository.findById(sRLMBankDetailsDto.getId());
		SRLMBankDetails responseData = null;
		if(o.isPresent()) {
			responseData = o.get();
		}
		
		Response response = new Response();

		if (responseData != null) {
			SRLMBankDetails bankResponse = sRLMBankDetailsSevice.updateIfcsCode(responseData, sRLMBankDetailsDto);
			response.setCode("200");
			response.setMessage(" Bank IFSC Code updated successfully");
			response.setObject(bankResponse);
		}

		else {

			response.setCode("404");
			response.setMessage("Bank Data not found");
			response.setObject(null);
		}
		return ResponseEntity.ok().body(response);
	}

	@GetMapping("/fetchAllSrlmBank")
	public Response findAllSrlmBankdata() {
		logger.info("Inside Fetch Srlm Bank Data Controller....");
		List<SrlmBankData> dataResponse = srlmBankDataService.findAll();
		Response response = new Response();
		if (dataResponse != null) {
			response.setCode("200");
			logger.info(" Fetch All SRLM Bank Data is success.....");
			response.setMessage(" All SRLM Bank Data Fetched is successfully");
			response.setObject(dataResponse);
		} else {
			response.setCode("404");
			logger.info("Fetch All SRLM Bank Data is not found .........");
			response.setMessage("Data Not Found");
			response.setObject(dataResponse);
		}
		return response;
	}

	/*
	 * @GetMapping("/fetchAllSulmBank") public Response findAllSulmBankdata() {
	 * logger.info("Inside Fetch Srlm Bank Data Controller....");
	 * List<SULMBankMaster> dataResponse = sulmBankDataService.findAll(); Response
	 * response = new Response(); if (dataResponse != null) {
	 * response.setCode("200");
	 * logger.info(" Fetch All SULM Bank Data is success.....");
	 * response.setMessage(" All SULM Bank Data Fetched is successfully");
	 * response.setObject(dataResponse); } else { response.setCode("404");
	 * logger.info("Fetch All SULM Bank Data is not found .........");
	 * response.setMessage("Data Not Found"); response.setObject(dataResponse); }
	 * return response; }
	 */

	@GetMapping("/fetchAllSrlmBankIfsc")
	public Response findAllSrlmBankdataIfsc() {
		logger.info("Inside Fetch Srlm Bank Data Controller....");
		List<SRLMBankDetails> dataResponse = sRLMBankDetailsSevice.findAll();
		Response response = new Response();
		if (dataResponse != null) {
			response.setCode("200");
			logger.info(" Fetch All SRLM Bank IFSC Code Data is success.....");
			response.setMessage(" All SRLM Bank IFSC Code Data Fetched is successfully");
			response.setObject(dataResponse);
		} else {
			response.setCode("404");
			logger.info("Fetch All SRLM Bank Data is not found .........");
			response.setMessage("Data Not Found");
			response.setObject(dataResponse);
		}
		return response;
	}

	/*
	 * @GetMapping("/fetchAllSulmBankIfsc") public Response
	 * findAllSulmBankdataIfsc() {
	 * logger.info("Inside Fetch Sulm Bank Data Controller....");
	 * List<SULMBankBranchDetails> dataResponse = sULMBankDetailsSevice.findAll();
	 * Response response = new Response(); if (dataResponse != null) {
	 * response.setCode("200");
	 * logger.info(" Fetch All SULM Bank IFSC Code Data is success.....");
	 * response.setMessage(" All SULM Bank IFSC Code Data Fetched is successfully");
	 * response.setObject(dataResponse); } else { response.setCode("404");
	 * logger.info("Fetch All SULM Bank Data is not found .........");
	 * response.setMessage("Data Not Found"); response.setObject(dataResponse); }
	 * return response; }
	 */

	/*
	 * @PostMapping("/saveifsccodesulm") public ResponseEntity<Response>
	 * save(@RequestBody SULMBankdetailsDto sULMBankdetailsDto) {
	 * 
	 * Response response = new Response(); SULMBankBranchDetails dataResponse =
	 * sULMBankdetailsSevice.saveIfscCode(sULMBankdetailsDto);
	 * logger.info("SULMBankDetailsController response" + dataResponse);
	 * response.setCode("200"); response.setMessage("Data saved successfully");
	 * response.setObject(dataResponse);
	 * 
	 * return ResponseEntity.ok().body(response); }
	 */

	/*
	 * @PostMapping("/saveCancelOrderData") public ResponseEntity<Response>
	 * save(@RequestBody UniformOrderCancellationData uniformOrderCancellationData)
	 * throws UnknownHostException {
	 *
	 * Response response = new Response(); UniformOrderCancellationData dataResponse
	 * = null;
	 *
	 * uniformOrderCancellationDataService .save(uniformOrderCancellationData);
	 *
	 * logger.info("UniformOrderCancellationController response" + dataResponse); if
	 * (dataResponse != null) { response.setCode("200");
	 * response.setMessage("Data saved successfully");
	 * response.setObject(dataResponse); } else { response.setCode("404");
	 * response.setMessage("Data not found"); response.setObject(null); } return
	 * ResponseEntity.ok().body(response); }
	 */

	@RequestMapping(value = "/fetchOrderDetailsForCancellation", method = RequestMethod.GET)
	@ResponseBody
	public String fetchOrderDetailsForCancellation(HttpServletRequest request) throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Fetching My School Information", user.getUsername(), user.getAuthorities());
		CancelledOrderJson json = new CancelledOrderJson();

		try {
			String searchBoxVal = request.getParameter("searchBoxVal");

			String district = request.getParameter("district");
			String sessionId = request.getParameter("sessionId");
			String ruralurban = request.getParameter("ruralurban");
			String orderstatus = request.getParameter("orderstatus");

			Map<String, String> requestMap = new LinkedHashMap<String, String>();
			requestMap.put("searchBoxVal", searchBoxVal);
			requestMap.put("orderstatus", orderstatus);
			requestMap.put("ruralurban", ruralurban);
			requestMap.put("district", district);
			requestMap.put("sessionId", sessionId);

			String sSortCol = request.getParameter("iSortCol_0");
			String sSortDir = request.getParameter("sSortDir_0");
			String sColName = request.getParameter("mDataProp_" + sSortCol);

			int rowCounts = 0;

			// Fetch the page number from client
			Integer pageNumber = 0;

			// Fetch Page display length
			Integer pageDisplayLength = Integer.valueOf(request.getParameter("iDisplayLength"));

			if (null != request.getParameter("iDisplayStart")) {
				pageNumber = (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
			}

			Sort sort = null;
			if (sColName != null) {
				if (StringUtils.equals("asc", sSortDir)) {
					sort = Sort.by(Direction.ASC, sColName);
				} else {
					sort = Sort.by(Direction.DESC, sColName);
				}
			} else {
				sort = Sort.by(Direction.DESC, "id"); // default sorting
			}

			Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);

			// List<CancelledOrdersBean> bean = new ArrayList<>();

			if (user != null) {
				ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);

				List<CancelledOrderResponseBean> bean = new ArrayList<>();

				rowCounts = uniformOrderCancelledDataStatusService.getTotalRecords(pageable, userProfileBean,
						requestMap);
				/*
				 * rowCounts = uniformOrderCancelledDataStatusService.getTotalRecords(district,
				 * sessionId, ruralurban, orderstatus);
				 */

				if (rowCounts > 0) {

					/*
					 * bean = uniformOrderCancelledDataStatusService.getOrders(district, sessionId,
					 * ruralurban, orderstatus);
					 */
					bean = uniformOrderCancelledDataStatusService.getCancellOrderInformation(pageable, userProfileBean,
							requestMap);
				}
				Map<String, CancelledOrderResponseBean> groupedData = new HashMap<>();
				json.setiTotalDisplayRecords(rowCounts);
				json.setiTotalRecords(rowCounts);
				json.setAaData(bean);

			}
		} catch (Exception e) {
			String errorMsg = e.getMessage();
			logger.error("User - " + user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
		}
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String jsonResponse = gson.toJson(json);
		return jsonResponse;
	}

	// Save data for order cancellation
	/*
	 * @PostMapping("/saveCancelOrderData") public ResponseEntity<Response>
	 * save(@RequestBody List<UniformOrderCancellationData>
	 * uniformOrderCancellationData) throws UnknownHostException { Map<Long, String>
	 * schCodeAndOrderId = new HashMap<>(); Response response = new Response();
	 * String response1 = null; schCodeAndOrderId =
	 * uniformOrderCancellationDataService.save(uniformOrderCancellationData);
	 * logger.info("UniformOrderCancellationController response" +
	 * schCodeAndOrderId);
	 * 
	 * if (schCodeAndOrderId != null) { response.setCode("200");
	 * response.setMessage("Data saved successfully");
	 * response.setObject(schCodeAndOrderId); response1 =
	 * uniformOrderCancellationDataService.BulkOrderCancellation(schCodeAndOrderId);
	 * } else { response.setCode("404"); response.setMessage("Data not found");
	 * response.setObject(null); } return ResponseEntity.ok().body(response); }
	 */

	/*
	 * @PostMapping("/cancelOrders") public ResponseEntity<Response>
	 * cancelOrders(@RequestBody Map<String, List<String>> request) { List<String>
	 * orderIds = request.get("orderIds"); Map<Long, String> schCodeAndOrderId = new
	 * HashMap<>(); Response response = new Response(); String cancelledStatus = "";
	 * if (orderIds == null || orderIds.isEmpty()) {
	 * response.setMessage("Order Id's are empty...."); response.setCode("400");
	 * return ResponseEntity.ok().body(response); } else { try { schCodeAndOrderId =
	 * uniformOrderCancellationDataService.saveOrders(orderIds); if
	 * (schCodeAndOrderId != null) { cancelledStatus =
	 * uniformOrderCancellationDataService.BulkOrderCancellation(schCodeAndOrderId);
	 * if (cancelledStatus != null) { response.setCode("200");
	 * response.setMessage("Order Cancelled successfully");
	 * response.setObject(schCodeAndOrderId);
	 * logger.info("Order Cancelled successfully"); logger.info("" +
	 * schCodeAndOrderId); } else { response.setCode("205");
	 * response.setMessage(cancelledStatus); response.setObject(schCodeAndOrderId);
	 * logger.info(cancelledStatus); logger.info("" + schCodeAndOrderId); } } else {
	 * response.setCode("404");
	 * response.setMessage("School Code and Order Id not Found");
	 * response.setObject(schCodeAndOrderId);
	 * logger.info("School Code and Order Id not Found"); logger.info("" +
	 * schCodeAndOrderId); } } catch (Exception e) {
	 * logger.info(e.getLocalizedMessage()); } } return
	 * ResponseEntity.ok().body(response); }
	 */

	
	  

	// ----------------------------------------
	//  Edit Profile SHG Details
	// ----------------------------------------
	
	@GetMapping("/getShgDetailsForEditPage")
	public ResponseEntity<ApiResponse<ShgMasterRegistrationDetailsBean>> getShgDetailsForEditPage(
			@RequestParam("shgId") String shgCode) {
	    if (shgCode == null || shgCode.trim().isEmpty()) {
	        return ResponseEntity.badRequest().body(ApiResponse.fail("SHG ID cannot be empty"));
	    }

	    try {
	        logger.info("Fetching SHG details for shgId: {}", shgCode);

	        ShgMasterRegistrationDetailsBean bean = sHGService.getShgDetailsForEditPage(shgCode);

	        if (bean == null) {
	            return ResponseEntity.ok(ApiResponse.fail("SHG details not found for ID: " + shgCode));
	        }

	        return ResponseEntity.ok(ApiResponse.ok("SHG details fetched successfully", bean));

	    } catch (Exception e) {
	        logger.error("Error fetching SHG details for shgId {}: {}", shgCode, e.getMessage(), e);
	        return ResponseEntity.ok(ApiResponse.fail("Failed to fetch SHG details"));
	    }
	}

 
	@PostMapping("/updateShgDetailsForEditPage")
	public ResponseEntity<ApiResponse<Object>> updateShgDetailsForEditPage(
	        @RequestBody ShgMasterRegistrationDetailsBean bean) {

	    if (bean == null || bean.getShgGroupCode() == null || bean.getShgGroupCode().trim().isEmpty()) {
	        return ResponseEntity.badRequest().body(ApiResponse.fail("SHG code is required"));
	    }

	    try {
	        logger.info("Updating SHG details for shgCode: {}", bean.getShgGroupCode());

	        String status = sHGService.updateShgDetailsForEditPage(bean);

	        if ("Success".equalsIgnoreCase(status)) {
	            return ResponseEntity.ok(ApiResponse.ok("Profile updated successfully", null));
	        }
	        return ResponseEntity.ok(ApiResponse.fail("Could not update SHG profile"));

	    } catch (Exception e) {
	        logger.error("Error updating SHG for shgCode {}: {}", bean.getShgGroupCode(), e.getMessage(), e);
	        return ResponseEntity.ok(ApiResponse.fail("Internal server error while updating SHG"));
	    }
	}

}
