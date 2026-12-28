package com.mapit.sup.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.mapit.sup.trade.dto.ApiResponse;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mapit.sup.bean.ChangePasswordBean;
import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DemographyDetailsBean;
import com.mapit.sup.bean.DepartmentBean;
import com.mapit.sup.bean.OfficeBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.bean.RoleBean;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.entity.Users;
import com.mapit.sup.json.DemoGraphyJson;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.DemographyService;
import com.mapit.sup.service.DepartmentService;
import com.mapit.sup.service.SubDepartmentService;
import com.mapit.sup.service.UniformOrderService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.repository.WarehouseRepository;
import com.mapit.sup.util.CertificateUtil;
import com.mapit.sup.util.LoggedInUserDetailsUtill;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@RestController
@RequestMapping(value = { "/admin/*", "/department/*" })
public class CommonController {

	public static final Logger logger = LoggerFactory.getLogger(CommonController.class);
	@Autowired
	private UserService userService;

	@Autowired
	CommonService commonService;

	@Autowired
	DepartmentService departmentService;
	@Autowired
	SubDepartmentService subDepartmentService;

	@Autowired
	DemographyService demographyService;

	@Autowired
    UniformOrderService uniformOrderService;

	@Autowired
	private WarehouseRepository warehouseRepository;


	@Value("${document.root}")
	private String documentsPath;

	@Value("${document.signeddeclaration.root}")
	private String documentsSignedDeclarationPath;

	@RequestMapping(value = "/viewEditProfile", method = RequestMethod.GET)
	public ModelAndView viewEditProfile(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Edit profile page ", user.getUsername(), user.getAuthorities());

		String isPermissionToRegisterDSC = "N";
		ModelAndView modelAndView = new ModelAndView("common/editProfile");
		if(user!=null){
			ProfileBean userProfileBean =  commonService.getLoggedInUserDetails(user,request);
			   DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			     if(   parentDemography!=null
						 &&
						 (
							 (
									 (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
									 ( (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_DISTRICT || parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_STATE ) )
							 )
						)
					)
						{
			    	 isPermissionToRegisterDSC= "Y";
						}
			   }
			   modelAndView.addObject("isPermissionToRegisterDSC",isPermissionToRegisterDSC);


		return modelAndView;
	}

//************************removing viewpending order reference****************************
/*	@RequestMapping(value = "/viewPendingOrder", method = RequestMethod.GET)
	public ModelAndView viewPendingOrder(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Edit profile page ", user.getUsername(), user.getAuthorities());

		String isPermissionToRegisterDSC = "Y";
		ModelAndView modelAndView = new ModelAndView("common/viewPendingOrder");
		if(user!=null){
			ProfileBean userProfileBean =  commonService.getLoggedInUserDetails(user,request);
			   DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			     if(   parentDemography!=null
						 &&
						 (
							 (
									 (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) &&
									 ( (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_DISTRICT || parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_STATE  || parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_BLOCK ) )
							 )
						)
					)
						{
			    	 isPermissionToRegisterDSC= "Y";
						}
			   }
			   modelAndView.addObject("isPermissionToRegisterDSC",isPermissionToRegisterDSC);


		return modelAndView;
	} */
//****************************************************************************************************


	@RequestMapping(value = "/changepassword", method = RequestMethod.GET)
	public ModelAndView viewChangePasswordForm(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Change password page from Common Controller", user.getUsername(),
				user.getAuthorities());

		ModelAndView modelAndView = new ModelAndView("common/changepassword");
		return modelAndView;

	}

	@RequestMapping(value = "/fetchDemographyTypeDetails", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<DemographyDetailsBean>> fetchUserTypeVal(HttpServletRequest request) {
	
		User user = SUPUtil.getUserDetail();
		logger.info("user: " + user);
	
		if(user != null && user.getUsername() != null) {
			ProfileBean bean =  commonService.getLoggedInUserDetails(user,request);
			String roleName = user.getAuthorities() != null ? user.getAuthorities().toString() : "";

			if(bean != null && bean.getOffice() != null && bean.getOffice().getDemography() != null
					&& bean.getOffice().getDemography().getDemographyTypeBean() != null
					&& bean.getOffice().getDemography().getDemographyTypeBean().getDemographyTypeName() != null
					&& bean.getOffice().getDemography().getDemoGraphyTypeId() != 0L) {
				
				Long demographyTypeId = bean.getOffice().getDemography().getDemoGraphyTypeId();
				String demographyTypeName = bean.getOffice().getDemography().getDemographyTypeBean().getDemographyTypeName();
				
				String districtName = null;
				if(bean.getOffice().getDemography() != null) {
					districtName = bean.getOffice().getDemography().getDemoGraphyNameEnglish();
				}
				
				DemographyDetailsBean b = new DemographyDetailsBean();
				b.setDemograpgyTypeId(demographyTypeId);
				b.setDemographyTypeName(demographyTypeName);
				
				if(districtName != null) {
					b.setDistrictName(districtName);
				}

				// Warehouse: sidebar shows warehouse name; keep demography fields for menu filters
				if (roleName.contains(Constants.ROLE_WAREHOUSE)
						&& bean.getOffice().getOfficeId() != null) {
					try {
						String warehouseName = warehouseRepository.findNameByOfficeId(bean.getOffice().getOfficeId());
						if (StringUtils.isNotBlank(warehouseName)) {
							b.setOrgDisplayName(warehouseName);
						} else if (districtName != null) {
							b.setOrgDisplayName(districtName);
						}
					} catch (Exception e) {
						logger.warn("fetchDemographyTypeDetails warehouse name lookup failed: {}", e.getMessage());
						if (districtName != null) {
							b.setOrgDisplayName(districtName);
						}
					}
				} else if (districtName != null) {
					b.setOrgDisplayName(districtName);
				}
				return ResponseEntity.ok(ApiResponse.ok("Demography details fetched successfully", b));
			}

			// SHG: no office demography — use group name for sidebar branding
			if (roleName.contains(Constants.ROLE_SHG) && bean != null && bean.getShgBean() != null
					&& bean.getShgBean().getSrlm() != null
					&& StringUtils.isNotBlank(bean.getShgBean().getSrlm().getGroupName())) {
				DemographyDetailsBean b = new DemographyDetailsBean();
				b.setOrgDisplayName(bean.getShgBean().getSrlm().getGroupName());
				return ResponseEntity.ok(ApiResponse.ok("Demography details fetched successfully", b));
			}
		}
		
	
		return ResponseEntity.ok(ApiResponse.ok("Demography details fetched successfully", new DemographyDetailsBean()));
		
	}
	
	@RequestMapping(value = "/fetchUserDetail", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<ProfileBean>> fetchUserDetail(HttpServletRequest request) {

		System.out.println("Inside fetchUserDetail().........");

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetching User Details for Edit Profile", user.getUsername(),
				user.getAuthorities());
		ProfileBean profile = commonService.getLoggedInUserDetails(user, request);
		return ResponseEntity.ok(ApiResponse.ok("User details fetched successfully", profile));
	}

	@RequestMapping(value = "/dochangepassword", method = RequestMethod.POST)
	public ResponseEntity<ApiResponse<Object>> changePassword(@RequestBody ChangePasswordBean changePassword,
			HttpServletRequest request) throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Changing password from Common Controller", user.getUsername(),
				user.getAuthorities());

		ResponseObject response = new ResponseObject();

		Users userEntity = userService.findByUserName(user.getUsername());

		PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

		if (!StringUtils.isEmpty(changePassword.getCurrentPassword())
				&& !passwordEncoder.matches(changePassword.getCurrentPassword(), userEntity.getPassword())) {

			response.setErrorMessage("Current password is not valid.");
			logger.error("User - {}, Role - {} - Current password is not valid.", user.getUsername(),
					user.getAuthorities());
			return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
		}

		if ((!StringUtils.isEmpty(changePassword.getPassword())
				&& !StringUtils.isEmpty(changePassword.getConfirmPassword()))
				&& (!changePassword.getPassword().equals(changePassword.getConfirmPassword()))) {

			response.setErrorMessage("New password and confirm password not matched.");
			logger.error("User - {}, Role - {} - New password and confirm password not matched.", user.getUsername(),
					user.getAuthorities());
			return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
		}

		changePassword.setPassword(passwordEncoder.encode(changePassword.getPassword()));
		changePassword.setPasswordStr(changePassword.getCurrentPassword());
		userService.changePassword(changePassword, user.getUsername());
		response.setSuccessMessage("You have successfully changed the password.");
		logger.info("User - {}, Role - {} - You have successfully changed the password.", user.getUsername(),
				user.getAuthorities());
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	@RequestMapping(value = "/checkProfileMissingData", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<Object>> checkProfileMissingData(HttpServletRequest request) throws Exception {

		User user = SUPUtil.getUserDetail();
		String roleName = user.getAuthorities().toString();
		logger.info("User - {}, Role - {} - Checking profile for missing Information", user.getUsername(),user.getAuthorities());
		ResponseObject response = new ResponseObject();
		try {
			if (user != null) {
				ProfileBean userProfileBean =  commonService.getLoggedInUserDetails(user,request);
				if (userProfileBean.getUser().getRole().getRoleCode().contains(Constants.ROLE_DEPARTMENT)) {
					if (userProfileBean.getUser().getEmailId() == null || StringUtils.isEmpty(userProfileBean.getUser().getEmailId()) || userProfileBean.getUser().getName() == null
							|| StringUtils.isEmpty(userProfileBean.getUser().getName()) || userProfileBean.getUser().getMobileNo() == null
							|| StringUtils.isEmpty(userProfileBean.getUser().getMobileNo()) ) {

						String errorMsg = "Kindly complete your Profile information to proceed further.";
						response.setErrorMessage(errorMsg);
					} else {
						String errorMsg = "Profile details";
						response.setSuccessMessage(errorMsg);
					}
				}

			}
		} catch (Exception e) {
			String errorMsg = e.getMessage();
			response = new ResponseObject();
			response.setErrorMessage(errorMsg);
			logger.error("users - " + user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	@RequestMapping(value = "/getDemography", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<List<DemographyBean>>> getDemography() {
		logger.info("Fectching All getDemography");
		List<DemographyBean> list = commonService.getDemography();
		return ResponseEntity.ok(ApiResponse.ok("Demography fetched successfully",
				list != null ? list : List.of()));
	}

	/*
	 * @RequestMapping(value = "/fetchMstOrderList", method = RequestMethod.GET)
	 * public Map<Long,String> getMstOrder() {
	 * logger.info("Fectching All getMstOrder"); return
	 * commonService.getMstOrderList(); }
	 */

	@RequestMapping(value = "/fetchMstSBIFileStatus", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<Map<Long, String>>> getMstSBIFileStatus() {
		logger.info("Fectching All payment File Status");
		return ResponseEntity.ok(ApiResponse.ok("Payment file statuses fetched successfully",
				CommonData.getInstance().mstPaymentFileStatus));
	}

	/*
	 * @RequestMapping(value = "/request", method = RequestMethod.GET) public String
	 * requestProcessing(HttpServletRequest request) {
	 * logger.info("requestProcessing"); String process =
	 * request.getParameter("process");
	 * 
	 * String msg = commonService.updateRequestData(process); return
	 * "your request processed successfully."; }
	 */


	@RequestMapping(value = "/editProfile", method = RequestMethod.POST)
	public ResponseEntity<ApiResponse<Object>> editProfile(@RequestBody ProfileBean profileBean,
			HttpServletRequest request) throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Updating profile data ", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();

		String errorMsg = commonService.editProfile(profileBean, user.getUsername(), user.getAuthorities().toString());

		if (errorMsg != null) {
			response.setErrorMessage(errorMsg);
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
		} else {
			 LoggedInUserDetailsUtill.removeLoggedInUserSession(request);
			 LoggedInUserDetailsUtill.getLoggedInUserSession(request);
			response.setSuccessMessage("Profile updated successfully!");
			logger.info("User - {}, Role - {} - Profile updated successfully!", user.getUsername(),
					user.getAuthorities());
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}
	@RequestMapping(value = "/getAllDepartments", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<List<DepartmentBean>>> getAllDepartments() {
		logger.info("Fectching All Districts");
		List<DepartmentBean> list = departmentService.fetchDepartments();
		return ResponseEntity.ok(ApiResponse.ok("Departments fetched successfully",
				list != null ? list : List.of()));
	}

	@RequestMapping(value = "fetchDemoGraphyNextLevel", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DemographyBean>>> fetchDemoGraphyNextLevel(HttpServletRequest request)  {


		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetch DemoGraphy Next Level", user.getUsername(), user.getAuthorities());
	    DemoGraphyJson json =null;

	    try {
					String demographyStr = request.getParameter("demography");
					String subDepartmentIdStr = request.getParameter("subDepartmentId");

					ProfileBean userProfileBean =  commonService.getLoggedInUserDetails(user,request);
					Long demographyId =0L;
					Long subDepartmentId =0L;
					if(demographyStr==null || StringUtils.isEmpty(demographyStr)) {
						 demographyId = userProfileBean.getOffice().getDemography().getDemoGraphyId();
					}else {
						 demographyId = Long.parseLong(demographyStr);
					}

					if(subDepartmentIdStr==null || StringUtils.isEmpty(subDepartmentIdStr)) {
						subDepartmentId = userProfileBean.getOffice().getSubDepartment().getSubDepartmentId();
					}else {
						subDepartmentId = Long.parseLong(subDepartmentIdStr);
					}

					SubDepartmentBean subDepartment =CommonData.getInstance().subDepartmentBean.get(subDepartmentId);
					DemographyBean demographyBean = CommonData.getInstance().demography.get(demographyId);
					json = demographyService.getDemoGraphyNextLevel( subDepartment,demographyBean);

	    }catch (Exception e) {
			// TODO: handle exception
		}
		List<DemographyBean> rows = json != null && json.getAaData() != null ? json.getAaData() : List.of();
		return ResponseEntity.ok(ApiResponse.ok("Demography next level fetched successfully", rows));
	}


	@RequestMapping(value = "fetchDemoGraphyCurrentLevel", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DemographyBean>>> fetchDemoGraphyCurrentLevel(HttpServletRequest request)  {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetch DemoGraphy Next Level", user.getUsername(), user.getAuthorities());
	    DemoGraphyJson json =null;

	    try {
					String demographyStr = request.getParameter("demography");
					String subDepartmentIdStr = request.getParameter("subDepartmentId");

					ProfileBean userProfileBean =  commonService.getLoggedInUserDetails(user,request);
					Long demographyId =0L;
					Long subDepartmentId =0L;
					if(demographyStr==null || StringUtils.isEmpty(demographyStr)) {
						 demographyId = userProfileBean.getOffice().getDemography().getDemoGraphyId();
					}else {
						 demographyId = Long.parseLong(demographyStr);
					}

					if(subDepartmentIdStr==null || StringUtils.isEmpty(subDepartmentIdStr)) {
						subDepartmentId = userProfileBean.getOffice().getSubDepartment().getSubDepartmentId();
					}else {
						subDepartmentId = Long.parseLong(subDepartmentIdStr);
					}

				 SubDepartmentBean subDepartment =CommonData.getInstance().subDepartmentBean.get(subDepartmentId);
				 DemographyBean demographyBean = CommonData.getInstance().demography.get(demographyId);

				  json = demographyService.getDemoGraphyCurrentLevel(subDepartment,demographyBean);


	    }catch (Exception e) {

		}

		List<DemographyBean> rows = json != null && json.getAaData() != null ? json.getAaData() : List.of();
		return ResponseEntity.ok(ApiResponse.ok("Demography current level fetched successfully", rows));
	}



	@RequestMapping(value = "fetchOffice", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<OfficeBean>>> fetchOffice(HttpServletRequest request)  {
    	Long subDepartmentId = Long.parseLong(request.getParameter("subDepartmentId"));
		Long demographyId = Long.parseLong(request.getParameter("demography"));
	    SubDepartmentBean subDepartment =CommonData.getInstance().subDepartmentBean.get(subDepartmentId);
		DemographyBean demographyBean = CommonData.getInstance().demography.get(demographyId);
		List<OfficeBean> officeBean =  commonService.getofficeByDemographyAndDepartment(demographyBean.getDemoGraphyId(),subDepartment.getSubDepartmentId());
		return ResponseEntity.ok(ApiResponse.ok("Offices fetched successfully",
				officeBean != null ? officeBean : List.of()));
	}

	/******************************  Uniform Order Details Starts ******************************/

	//*************************removing viewUniformOrderDetail references**************************
/*	@RequestMapping(value = "/viewUniformOrderDetail/{orderId}", method = RequestMethod.GET)
	public ModelAndView viewUniformOrderDetail(@PathVariable String orderId, HttpServletRequest request) {
	    user = SUPUtil.getUserDetail();
	    logger.info("User - {}, Role - {} - Displaying viewUniformOrderDetail page", user.getUsername(), user.getAuthorities());
	    ModelAndView modelAndView = new ModelAndView("common/viewUniformOrderDetail");
	    return modelAndView;
	}

	@RequestMapping(value = "/viewUniformOrderDetailDraft/{orderId}", method = RequestMethod.GET)
	public ModelAndView viewUniformOrderDetailDraft(@PathVariable String orderId, HttpServletRequest request) {
	    user = SUPUtil.getUserDetail();
	    logger.info("User - {}, Role - {} - Displaying viewUniformOrderDetailDraft page", user.getUsername(), user.getAuthorities());
	    ModelAndView modelAndView = new ModelAndView("common/viewUniformOrderDetailDraft");
	    return modelAndView;
	}
*/
//****************************************************************************************************
	/*
	 * @RequestMapping(value = "fetchOrderDetailsById/{id}", method =
	 * RequestMethod.GET) public String fetchOrderDetailsById(
	 * 
	 * @PathVariable String id, HttpServletRequest request) {
	 * 
	 * user = SUPUtil.getUserDetail();
	 * logger.info("User - {}, Role - {} - Displaying viewUniformOrderDetail page",
	 * user.getUsername(), user.getAuthorities()); String orderId =
	 * SUPUtil.decryptParam(id); SchoolUniformOrderBean bean =null; try { if (user
	 * != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user,request); bean
	 * =uniformOrderService.fetchOrderDetailsById(userProfileBean,orderId); } }catch
	 * (Exception e) { }
	 * 
	 * Gson gson = new GsonBuilder().setPrettyPrinting().create(); String
	 * jsonResponse = gson.toJson(bean); return jsonResponse; }
	 */


	/*
	 * @RequestMapping(value = "fetchOrderDetailsDraftById/{id}", method =
	 * RequestMethod.GET) public String fetchOrderDetailsDraftById(
	 * 
	 * @PathVariable String id, HttpServletRequest request) {
	 * 
	 * user = SUPUtil.getUserDetail(); logger.
	 * info("User - {}, Role - {} - Displaying fetchOrderDetailsDraftById page",
	 * user.getUsername(), user.getAuthorities()); String orderId =
	 * SUPUtil.decryptParam(id); SchoolUniformOrderBean bean =null; try { if (user
	 * != null) { ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user,request); bean
	 * =uniformOrderService.fetchOrderDetailsDraftById(userProfileBean,orderId); }
	 * }catch (Exception e) { }
	 * 
	 * Gson gson = new GsonBuilder().setPrettyPrinting().create(); String
	 * jsonResponse = gson.toJson(bean); return jsonResponse; }
	 */


	/******************************  Uniform Order Details Ends ******************************/

	@RequestMapping(value = "fetchUserCertificateData", method = RequestMethod.GET)
	@ResponseBody
	public Map<String,String> fetchUserCertificateData(HttpServletRequest request)  {
		String certificateData = request.getParameter("certData");
		Map<String,String> profBean =  commonService.getUserDataFromCertificate(certificateData);
		return profBean;
	}
	/*
	 * @RequestMapping(value = "fetchPrimaryColor/{id}", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public SchoolUniformColorBean fetchPrimaryColor(@PathVariable
	 * Long id, HttpServletRequest request) { return
	 * commonService.fetchPrimaryColor(id); }
	 * 
	 * @RequestMapping(value = "fetchSecondaryColor/{id}", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public SchoolUniformColorBean fetchSecondaryColor(@PathVariable
	 * Long id, HttpServletRequest request) { return
	 * commonService.fetchSecondaryColor(id); }
	 */


	@RequestMapping(value = "/saveDeclaration", method = RequestMethod.POST)
	public ProfileBean saveDeclaration(@RequestBody ProfileBean profileBean, HttpServletRequest request)
			throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Updating profile data ", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();

		String errorMsg = commonService.saveDeclaration(profileBean, user.getUsername(), user.getAuthorities().toString());

		if (errorMsg != null) {
			response.setErrorMessage(errorMsg);
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
		} else {
			 LoggedInUserDetailsUtill.removeLoggedInUserSession(request);
			 LoggedInUserDetailsUtill.getLoggedInUserSession(request);
			response.setSuccessMessage("Profile declaration updated successfully!");
			logger.info("User - {}, Role - {} - Profile declaration updated successfully!", user.getUsername(),
					user.getAuthorities());
		}
		return profileBean;
	}

	@RequestMapping(value = "/uploadSignedDeclarationFile", method = RequestMethod.POST)
	public ResponseObject uploadSignedDeclarationFile(@RequestBody ProfileBean profileBean, HttpServletRequest request)
			throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Updating profile data ", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();
		boolean valid = true;
		String userCertificate = profileBean.getUserDepartment().getCertificate();//getCertificate();
		String errorMsg = null;
		 if(valid && userCertificate != null && profileBean.getUserDepartment().getSignedBase64PDF() != null ) {
			 valid = CertificateUtil.isValidDsc(userCertificate, profileBean.getUserDepartment().getSignedBase64());
			 if(!valid) {
				 response.setErrorMessage("Digital signature validation error.");
			 }
		 }else {
			 valid=false;
			 response.setErrorMessage("Your Digital signature does not matched with your profile data.");
		 }


		 if(valid) {
			 if(profileBean.getUserDepartment().getSignedBase64PDF() != null && !StringUtils.isEmpty(profileBean.getUserDepartment().getSignedBase64PDF())){

				 String fileName = documentsSignedDeclarationPath + "declaration_"+profileBean.getUser().getId()+".pdf";
				 Path path =Paths.get(documentsSignedDeclarationPath);
				 if (!Files.exists(path)) {
					 Files.createDirectories(path);
				 }
				 try ( FileOutputStream fos = new FileOutputStream(new File(fileName)); ) {
					 byte[] decoder = Base64.getDecoder().decode(profileBean.getUserDepartment().getSignedBase64PDF());
					 fos.write(decoder);
					 errorMsg = commonService.saveSinedDeclaration(profileBean, user.getUsername(), user.getAuthorities().toString());

				 }  catch (Exception e) {
					 errorMsg = e.getMessage();
					 response.setErrorMessage(errorMsg);
				 }

				 if(errorMsg != null) {
					 response.setErrorMessage("Unable to sign declaration file right now. Please try after sometime.");
				 } else {
					 response.setSuccessMessage("Declaration Signed successfully.");
				 }
			 }
		 }
		return response;
	}

	@RequestMapping(value = "/downloadDeclarationFile/{id}", method = RequestMethod.GET)
	public void downloadDeclarationFile(@PathVariable Long id,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		try {
			String fileName = commonService.downloadDeclarationFile(id);
				if (fileName != null) {
					File file = new File(fileName);
					 if (file.exists()) {
						 InputStream is = new FileInputStream(file);
							// MIME type of the file
							response.setContentType("application/octet-stream");
							// Response header
							response.setHeader("Content-Disposition", "attachment; filename=\"" + file.getName() + "\"");
							// Read from the file and write into the response
							OutputStream os = response.getOutputStream();
							byte[] buffer = new byte[1024];
							int len;
							while ((len = is.read(buffer)) != -1) {
								os.write(buffer, 0, len);
							}
							os.flush();
							os.close();
							is.close();
					 }
				}
			}catch (Exception e) {
				// TODO: handle exception
			}

		}

		/*
		 * @RequestMapping(value = "/downloadDraftOrderFile/{id}", method =
		 * RequestMethod.GET) public void downloadDraftOrderFile(@PathVariable String
		 * id, HttpServletRequest request, HttpServletResponse response) throws
		 * Exception { try { String fileId = SUPUtil.decryptParam(id); String fileName =
		 * commonService.downloadDraftOrderFile(Long.parseLong(fileId)); if (fileName !=
		 * null) { File file = new File(fileName); if (file.exists()) { InputStream is =
		 * new FileInputStream(file); // MIME type of the file
		 * response.setContentType("application/octet-stream"); // Response header
		 * response.setHeader("Content-Disposition", "attachment; filename=\"" +
		 * file.getName() + "\""); // Read from the file and write into the response
		 * OutputStream os = response.getOutputStream(); byte[] buffer = new byte[1024];
		 * int len; while ((len = is.read(buffer)) != -1) { os.write(buffer, 0, len); }
		 * os.flush(); os.close(); is.close(); } } }catch (Exception e) { // TODO:
		 * handle exception }
		 * 
		 * }
		 */
	 //****************get all roles***********************************
	    @RequestMapping(value = "/getAllRoles", method = RequestMethod.GET)
	    public List<RoleBean> fetchAllRoles() {
		logger.info("Fectching All Roles");
		return commonService.fetchAllRoles();
	}
//***************************************************************************
}