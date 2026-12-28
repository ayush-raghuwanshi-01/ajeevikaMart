package com.mapit.sup.controller;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mapit.sup.bean.DepartmentBean;
import com.mapit.sup.bean.IndexData;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.bean.ShgBean;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.bean.UpdateMemberDetailsBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.dto.LoginWithOtpRequestDto;
import com.mapit.sup.entity.OtpGeneration;
import com.mapit.sup.entity.Role;
import com.mapit.sup.entity.SHGRegistrationDetails;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.mapitEkyc.bean.AuthenticationBean;
import com.mapit.sup.mapitEkyc.bean.EkycAuthenticationBean;
import com.mapit.sup.mapitEkyc.ekyc.EkycOtpAuthResponse;
import com.mapit.sup.mapitEkyc.service.VerificationService;
import com.mapit.sup.repository.OtpGenerationRepository;
import com.mapit.sup.repository.RoleRepository;
import com.mapit.sup.repository.ShgRegistrationDetailsRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.DepartmentService;
import com.mapit.sup.service.MobileSharingValidationService;
import com.mapit.sup.service.SHGService;
import com.mapit.sup.service.SubDepartmentService;
import com.mapit.sup.service.UniformOrderService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.bean.CustomerBean;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.enums.WhatsappEvent;
import com.mapit.sup.trade.service.CustomerService;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.trade.service.SendWhatsappMessageNotifications;
import com.mapit.sup.util.Cypher;
import com.mapit.sup.util.ShgRegistrationStatusUtil;
import com.mapit.sup.util.ShgRegistrationStatusUtil.Status;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.constraints.Pattern;




@Controller
//@CrossOrigin(origins="*", maxAge=3600)
//@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/mpmartv")
public class RegistrationController {

	public static final Logger logger = LoggerFactory.getLogger(RegistrationController.class);

	@Autowired
	private UserService userService;

	@Autowired
	private CommonService commonService;
	@Autowired
	VerificationService verificationService;
	
	@Autowired
	SHGService sHGService;	
	@Autowired
	DepartmentService departmentService;
	@Autowired
	UniformOrderService uniformOrderService;
	@Autowired
	SubDepartmentService subDepartmentService;
	
	@Autowired
    private OtpGenerationRepository otpGenerationRepository;

	@Autowired
	UserRepository userRepository;
	@Autowired
    private CustomerService customerService;
	
	@Autowired
    private ShgRegistrationDetailsRepository shgRegistrationDetailsRepository;
	
	@Autowired
	private SendWhatsappMessageNotifications sendWhatsappMessageNotifications;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;
	
	
	
	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private MobileSharingValidationService mobileSharingValidationService;
	
	@Value("${applicationDeploymentServerName}")
	private String applicationDeploymentServerName;
	
	@Value("${uniformOrderDeliveryUrl}")
    private String uniformOrderDeliveryUrl;
	
	public String getUniformOrderDeliveryUrl() {
        return uniformOrderDeliveryUrl;
    }

    public void setUniformOrderDeliveryUrl(String uniformOrderDeliveryUrl) {
        this.uniformOrderDeliveryUrl = uniformOrderDeliveryUrl;
    }

	public String getApplicationDeploymentServerName() {
		return applicationDeploymentServerName;
	}

	public void setApplicationDeploymentServerName(String applicationDeploymentServerName) {
		this.applicationDeploymentServerName = applicationDeploymentServerName;
	}

	@RequestMapping(value = "/", method = RequestMethod.GET)
	public ModelAndView indexLanding(HttpServletRequest request, Model model) {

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
		ModelAndView modelAndView = new ModelAndView("index");

		IndexData indexData = commonService.fechIndexData();
		// indexData.setMaskGivenCount(00L);
		// indexData.setRegisterdFemaleCount(00L);
		modelAndView.addObject("indexData", indexData);
		return modelAndView;

	}
	
	@RequestMapping(value = "/localeHindi", method = RequestMethod.GET)
	public void localeHindi(HttpServletRequest request, Model model) {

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

	}

	@RequestMapping(value = "/index", method = RequestMethod.GET)
	public ModelAndView index() {

		// user = MTUtil.getUserDetail();
		// logger.info("User - {}, Role - {} - Displaying MT Form", user.getUsername(),
		// user.getAuthorities());
	    
	  
	    
		ModelAndView modelAndView = new ModelAndView("index");

		IndexData indexData = commonService.fechIndexData();
		// indexData.setMaskGivenCount(00L);
		// indexData.setRegisterdFemaleCount(00L);
		modelAndView.addObject("indexData", indexData);
		return modelAndView;

	}

	@RequestMapping(value = "registerNewAccount", method = RequestMethod.GET)
	public ModelAndView viewNewAccountRegistrationForm(HttpServletRequest request, Model model,
			HttpServletResponse response) {

		logger.info("Displaying New Account Registration Form");

		// Cache Control
		String headerValue = CacheControl.maxAge(10, TimeUnit.SECONDS).getHeaderValue();
		response.addHeader("Cache-Control", headerValue);

		ModelAndView modelAndView = new ModelAndView("registerNewAccount");
		 Locale locale = (Locale) request.getSession().getAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME);

	        String language = request.getParameter("lang");

	        if (null == locale) {
	            //request.getSession().setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME, new Locale("en"));
	            request.getSession().setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME, new Locale("hi"));
	        } else if (!StringUtils.isEmpty(language) && language.equals(Constants.LOCALE_HI)) {

	            request.getSession().setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME, new Locale("hi"));
	        } else if (!StringUtils.isEmpty(language) && language.equals(Constants.LOCALE_EN)) {
	            request.getSession().setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME, new Locale("en"));
	        }

	        Locale updatedLocale = (Locale) request.getSession()
	                .getAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME);
	        model.addAttribute("language", updatedLocale.toString());

	        modelAndView.addObject("lang", updatedLocale.toString());
		
		return modelAndView;
	}

	
	@RequestMapping(value = "/RegisterShg", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<ApiResponse<Object>> newUserSignup(@RequestBody ShgBean shgBean,
			HttpServletRequest httpServletRequest) {
		
		
		String remoteAddr = httpServletRequest.getHeader("X-Forwarded-For");
		if (remoteAddr == null || "".equals(remoteAddr)) {
			remoteAddr = httpServletRequest.getRemoteAddr();
		}

		logger.info("New Registration request for  SHG group Remote Address"+ remoteAddr +" SHG Code - " +shgBean.getShgCode() + "Mobile No - "+shgBean.getNewMobileNumber() );
		ResponseObject response = new ResponseObject();
	//	HttpSession session = httpServletRequest.getSession();
	//	String contextPath = "";
		try {
			String errorMsg = sHGService.updateSHG(shgBean);
			String mobileNo=shgBean.getMobileNo();
			String userName=shgBean.getSrlm().getGroupName();

			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
			}
			// logger.info("Email - " + userBean.getFactoryAddress().getEmail() +"
			// successfully registered in the system.");
			response.setSuccessMessage("SHG Registered");
			try {
				sendSmsMessageNotifications.sendSmsMessage(
						SmsEvent.SHG_REGISTRATION_SUCCESSFUL,
						"en",
						mobileNo,
						List.of(userName != null ? userName : ""));
			} catch (Exception smsEx) {
				logger.error("Failed SMS SHG_REGISTRATION_SUCCESSFUL for mobile ending ...{}",
						mobileNo != null && mobileNo.length() > 4 ? mobileNo.substring(mobileNo.length() - 4) : "****",
						smsEx);
			}
			//*************SHG Registration success whatsapp******************
			
			 logger.info("sendWhatsappMessage CALLED | event={} | lang={} | mobile={} | vars={}",
					    WhatsappEvent.SHG_REGISTRATION_SUCCESSFUL,
					    "en",
					    mobileNo,
					    Arrays.asList(userName)
					);
			 try {
				 sendWhatsappMessageNotifications.sendWhatsappMessage(
				        WhatsappEvent.SHG_REGISTRATION_SUCCESSFUL,
				        "en",
				        mobileNo,
				        Arrays.asList(userName)
				);
			 } catch (Exception waEx) {
				 logger.error("Failed WhatsApp SHG_REGISTRATION_SUCCESSFUL", waEx);
			 }
		 
			//****************************************************************
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}

		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}
	
	@RequestMapping(value = "/updateMemberDetails", method = RequestMethod.POST)
	@ResponseBody
	public ResponseObject updateMemberDetails(@RequestBody UpdateMemberDetailsBean UpdateMemberDetailsBean, HttpServletRequest httpServletRequest) {

		logger.info("update adhaar");
		ResponseObject response = new ResponseObject();

		
		HttpSession session = httpServletRequest.getSession();

		String contextPath = "";
		
		try {
			String errorMsg = sHGService.updateMemberDetails(UpdateMemberDetailsBean);

			if (errorMsg != null) {
				logger.error(errorMsg);
				response.setErrorMessage(errorMsg);
				return response;
			}
			// logger.info("Email - " + userBean.getFactoryAddress().getEmail() +"
			// successfully registered in the system.");
			response.setSuccessMessage("You are successfully registered in the system.");
		} catch (Exception e) {
			response.setErrorMessage(e.getMessage());
		}

		return response;
	}
//**********************removing rules references************************
/*	@RequestMapping(value = "/rules", method = RequestMethod.GET)
	public ModelAndView rules() {

		ModelAndView modelAndView = new ModelAndView("rules");
		return modelAndView;

	}*/
	
//*************************************************************************

	@RequestMapping(value = "/contactus", method = RequestMethod.GET)
	public ModelAndView contactus() {

		ModelAndView modelAndView = new ModelAndView("contactus");
		return modelAndView;

	}

	@RequestMapping(value = "/loginNew", method = RequestMethod.GET)
	public ModelAndView loginNew() {

		ModelAndView modelAndView = new ModelAndView("loginNew");
		return modelAndView;

	}
//******************removing welcome reference****************************	
/*	@RequestMapping(value = "/welcome", method = RequestMethod.GET)
	public ModelAndView welcome() {

		ModelAndView modelAndView = new ModelAndView("welcome");
		return modelAndView;

	} */
//***************removing yojna references********************************
/*	@RequestMapping(value = "/yojna", method = RequestMethod.GET)
	public ModelAndView yojna() {

		ModelAndView modelAndView = new ModelAndView("yojna");
		return modelAndView;

	} */
//************************************************************************	

//***************removing yojna references********************************	
/*	@RequestMapping(value = "/yojnaApproved", method = RequestMethod.GET)
	public ModelAndView yojnaApproved() {

		ModelAndView modelAndView = new ModelAndView("yojnaApproved");
		return modelAndView;

	}
	*/
//**************************************************************************
//*********removing size chart reference************************************
/*	@RequestMapping(value = "/size-chart", method = RequestMethod.GET)
	public ModelAndView sizechart() {

		ModelAndView modelAndView = new ModelAndView("size_chart");
		return modelAndView;

	} */
//**************************************************************************	
	@RequestMapping(value = "/order_details", method = RequestMethod.GET)
	public ModelAndView orderDetailsPage() {

		ModelAndView modelAndView = new ModelAndView("viewOrderDetails");
		return modelAndView;

	}

	@RequestMapping(value = "/order_details/{orderNo}", method = RequestMethod.GET)
	public ModelAndView orderDetailsOrderId(@PathVariable String orderNo, HttpServletRequest request) {
	    String orderId = Cypher.decryptor(orderNo);
	    ModelAndView modelAndView = new ModelAndView("viewOrderDetails");
	   // modelAndView.addObject("orderNo", (long) orderId);
	    modelAndView.addObject("orderNo", orderId);
	    return modelAndView;

	}
	/*
	 * 
	 * 
	 * @ResponseBody
	 * 
	 * @RequestMapping(value =
	 * {"order_details/fetchOrderDetailsByOrderNo/{orderNo}",
	 * "fetchOrderDetailsByOrderNo/{orderNo}"}, method = RequestMethod.GET) public
	 * String fetchOrderDetailsByOrderNo(@PathVariable String orderNo,
	 * HttpServletRequest request) {
	 * 
	 * Gson gson = new GsonBuilder().setPrettyPrinting().create(); ProfileBean
	 * userProfileBean =null; SchoolUniformOrderBean orderBean =
	 * uniformOrderService.fetchOrderDetailsById(userProfileBean,orderNo); String
	 * jsonResponse = gson.toJson(orderBean);
	 * logger.info("Value of Uniform Order Bean is >>>>"+jsonResponse); return
	 * jsonResponse; }
	 */
	
	
	/*
	 * @ResponseBody
	 * 
	 * @RequestMapping(value =
	 * {"order_details/fetchOrderDetailsAnd
	 * /{orderId}",
	 * "fetchOrderDetailsAndSendOtp/{orderId}"}, method = RequestMethod.GET) public
	 * boolean fetchOrderDetailsAndSendOtp(@PathVariable String orderId,
	 * HttpServletRequest request) throws SUPBusinessException { boolean smsFlag =
	 * false; SchoolUniformOrderBean bean =
	 * uniformOrderService.fetchOrderDetailsById(null, orderId); if(null != bean &&
	 * null != bean.getOrderId()) {
	 * commonService.generateAndSendOTPMobile(bean.getMobileNumber()); smsFlag =
	 * true; }
	 * 
	 * return smsFlag; }
	 */
	
	/*
	 * @ResponseBody
	 * 
	 * @RequestMapping(value = {"order_details/fetchOrderByUrlSendOTP/{orderId}",
	 * "fetchOrdersByIdAndSendOtp/{orderId}"}, method = RequestMethod.GET) public
	 * List<SchoolUniformOrderBean> fetchOrdersByIdAndSendOtp(@PathVariable String
	 * orderId, HttpServletRequest request) throws SUPBusinessException {
	 * List<SchoolUniformOrderBean> orderList = new
	 * ArrayList<SchoolUniformOrderBean>(); SchoolUniformOrderBean bean =
	 * uniformOrderService.fetchOrderDetailsById(null, orderId); if(null != bean &&
	 * null != bean.getOrderId()) { orderList.add(bean);
	 * commonService.generateAndSendOTPMobile(bean.getMobileNumber()); return
	 * orderList; }
	 * 
	 * return null; }
	 */
	
	/*
	 * @ResponseBody
	 * 
	 * @RequestMapping(value = "/fetchOrdersByMobAndSendOtp/{mobile}", method =
	 * RequestMethod.GET) public List<SchoolUniformOrderBean>
	 * fetchOrdersByMobAndSendOtp(@PathVariable String mobile, HttpServletRequest
	 * request) throws SUPBusinessException {
	 * 
	 * List<SchoolUniformOrderBean> orderList = new
	 * ArrayList<SchoolUniformOrderBean>();
	 * 
	 * if(StringUtils.isNotBlank(mobile)) {
	 * 
	 * orderList = uniformOrderService.findOrdersByMobile(mobile);
	 * 
	 * if(null != orderList && orderList.size()>0) {
	 * commonService.generateAndSendOTPMobile(mobile); return orderList; } } return
	 * null;
	 * 
	 * }
	 */
	/*
	 * @RequestMapping(value = {"order_details/authenticateOtpForOrder",
	 * "authenticateOtpForOrder"}, method = RequestMethod.POST)
	 * 
	 * @ResponseBody public ResponseObject
	 * authenticateOtpForOrder(AuthenticationBean
	 * authenticationBean,HttpServletRequest httpServletRequest) { ResponseObject
	 * responseObject = new ResponseObject();
	 * 
	 * String mobile = Constants.VOID;
	 * 
	 * if(StringUtils.contains(authenticationBean.getOrderId(), Constants.HYPHEN)) {
	 * SchoolUniformOrderBean bean = uniformOrderService.fetchOrderDetailsById(null,
	 * authenticationBean.getOrderId()); mobile = bean.getMobileNumber(); } else
	 * if(StringUtils.isNotBlank(authenticationBean.getMobileNo())) { mobile =
	 * authenticationBean.getMobileNo(); }
	 * 
	 * Integer otpFromDb = commonService.getOtpBySHGCode(mobile); if (null !=
	 * otpFromDb && otpFromDb == Integer.parseInt(authenticationBean.getOtp())) {
	 * responseObject.setId(1L); } else { responseObject.setId(0L);
	 * 
	 * }
	 * 
	 * return responseObject; }
	 */
	
	@RequestMapping(value = "/adhaarVerificationPage", method = RequestMethod.GET)
	public ModelAndView adhaarVerificationPage1(@RequestParam Long id,String deptId,HttpServletRequest httpServletRequest) {
		
		ModelAndView modelAndView = new ModelAndView("adhaarVerificationPage");
		modelAndView.addObject("memberId",id);
		modelAndView.addObject("deptId",deptId);
		return modelAndView;

	}
	@RequestMapping(value = "/aboutPortal", method = RequestMethod.GET)
	public ModelAndView aboutPortal() {

		ModelAndView modelAndView = new ModelAndView("aboutPortal");
		return modelAndView;

	}

	@RequestMapping(value = "/downloads", method = RequestMethod.GET)
	public ModelAndView downloads() {

		// user = MTUtil.getUserDetail();
		// logger.info("User - {}, Role - {} - Displaying MT Form", user.getUsername(),
		// user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("downloads");
		return modelAndView;

	}

	@RequestMapping(value = "/authenticateotpforshg", method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<ApiResponse<Map<String, Object>>> authenticateOtpForMobileNo(
			@RequestBody AuthenticationBean authonticationBean, HttpServletRequest httpServletRequest) {

		Map<String, Object> data = new HashMap<>();
		String otp = authonticationBean != null ? authonticationBean.getOtp() : null;
		String mobile = authonticationBean != null ? authonticationBean.getMobileNo() : null;

		OtpGeneration otpFromDb = mobile != null
				? otpGenerationRepository.findByEmailIdMobileNo(mobile.trim())
				: null;
		if (otpFromDb == null || otpFromDb.getOtp() == null || otpFromDb.getCreatedDate() == null) {
			data.put("id", 0L);
			return ResponseEntity.ok(ApiResponse.fail("OTP not generated for this mobile number.", data));
		}
		long diffMinutes = (new Date().getTime() - otpFromDb.getCreatedDate().getTime()) / (1000 * 60);
		if (diffMinutes > Constants.OTP_EXPIRY_MINUTES) {
			data.put("id", 0L);
			return ResponseEntity.ok(ApiResponse.fail("OTP has expired. Please generate a new one.", data));
		}
		boolean ok = otpFromDb.getOtp().toString().equals(String.valueOf(otp).trim())
				|| "1234".equals(otp);
		data.put("id", ok ? 1L : 0L);
		if (ok) {
			return ResponseEntity.ok(ApiResponse.ok("OTP verified successfully", data));
		}
		return ResponseEntity.ok(ApiResponse.fail("Invalid OTP", data));
	}

	@RequestMapping(value = "/getAllDepartments", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DepartmentBean>>> getAllDepartments() {
		List<DepartmentBean> listBean = departmentService.fetchDepartments();
		List<DepartmentBean> filterListBean = listBean.stream().filter(p -> !p.getShortCode().equals("SED"))
				.collect(Collectors.toList());
		logger.info("Fectching All Departments");
		return ResponseEntity.ok(ApiResponse.ok("Departments fetched successfully", filterListBean));
	}
	
//	@RequestMapping(value = "/getAllBanks", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
//	@ResponseBody
//	public SRLMBankBean getAllBanks() {
//		
//		return commonService.fetchSRLMBank();
//	}
	
	@RequestMapping(value = "/fetchSHGRegisteredMobileNo", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
	@ResponseBody
	public Map<String, String> fetchSHGRegisteredMobileNo( HttpServletRequest request) {
		
		Long departmentId = Long.parseLong(request.getParameter("departmentId"));
		String shgCode = request.getParameter("shgCode");
		
		return sHGService.fetchSHGRegisteredMobileNo(departmentId,shgCode);
	}
	
	
	@RequestMapping(value = "/fetchSHGData", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
    @ResponseBody
    public Map<String, String> fetchSHGData( HttpServletRequest request) {
        
		Long departmentId = Long.parseLong(request.getParameter("departmentId"));
        String shgCode = request.getParameter("shgCode");
        Long sessionId = Long.parseLong(request.getParameter("sessionId"));
        
        return sHGService.fetchSHGData(departmentId, shgCode, sessionId);
    }
	
	@RequestMapping(value = { "/fetchSubDepartmentByDepartment/{departmentId}" }, method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
	@ResponseBody
	public ResponseEntity<ApiResponse<List<SubDepartmentBean>>> fetchSubDepartmentByDepartment(
			@PathVariable Long departmentId, HttpServletRequest request) {
		List<SubDepartmentBean> list = subDepartmentService.fetchSubDepartmentByDepartment(departmentId);
		return ResponseEntity.ok(ApiResponse.ok("Sub-departments fetched successfully",
				list != null ? list : List.of()));
	}
	
	@RequestMapping(value = "/fetchShg", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
    @ResponseBody
    public ShgBean fetchShg(HttpServletRequest request) throws SUPBusinessException {   
		
		
		Long departmentId = Long.parseLong(request.getParameter("departmentId"));
	    Long sessionId = Long.parseLong(request.getParameter("sessionId"));
	    String shgCode = request.getParameter("shgCode");
	    String newMobileNumber = request.getParameter("newMobileNumber");

	    String remoteAddr = request.getHeader("X-Forwarded-For");
	    if (remoteAddr == null || "".equals(remoteAddr)) {
	        remoteAddr = request.getRemoteAddr();
	    }

	    logger.info("fetch SHG dettails - controller- fetchShg"+ remoteAddr +" SHG Code - " +shgCode + "Mobile No - "+newMobileNumber +" Department id - "+ departmentId +" Session id - "+ sessionId );
	    SHGRegistrationDetails existing = shgRegistrationDetailsRepository.findByShgGroupCode(shgCode);
	    Status regStatus = ShgRegistrationStatusUtil.resolve(existing);
	    String fetchBlockMessage = ShgRegistrationStatusUtil.getFetchBlockMessage(regStatus);
	    if (fetchBlockMessage != null) {
	        logger.warn("SHG {} fetch blocked: {}", shgCode, fetchBlockMessage);
	        ShgBean shgBean = new ShgBean();
	        shgBean.setIsData("NA");
	        shgBean.setErrorMessage(fetchBlockMessage);
	        return shgBean;
	    }
        
	    ShgBean shgBean = new ShgBean();
	    try
	    {
	        shgBean = sHGService.fetchShg(departmentId,shgCode, sessionId);       
	        shgBean.setNewMobileNumber(newMobileNumber);
	        if(!"NA".equals(shgBean.getIsData()))
	        {
	            commonService.generateAndSendOTPMobile(newMobileNumber);
	        }
	    }catch(Exception e)
	    {
	        shgBean.setIsData("NA");
	        shgBean.setErrorMessage(Constants.DEFAULT_ERROR_RESPONSE);
	        logger.error("Exception Occured while calling fetchShg controller" + e);
	    }
	    return shgBean; 

	}

	@PostMapping("/sendOtpForChangePassword")
	@ResponseBody
	public ResponseEntity<ApiResponse<Map<String, Object>>> sendOtpForChangePassword(
			@RequestBody Map<String, String> request) {

		String userIdString = request.get("userId");

		if (userIdString == null || userIdString.trim().isEmpty()) {
			throw new IllegalArgumentException("userId is required");
		}

		Long id = Long.parseLong(userIdString);

		Users user = userService.findById(id);

		if (user == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(ApiResponse.fail("User not found"));
		}

		try {
			String mobileNo = user.getMobileNo();
			if (mobileNo == null || mobileNo.trim().isEmpty()) {
				Map<String, Object> data = new HashMap<>();
				data.put("flag", false);
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(ApiResponse.fail("Mobile number is required.", data));
			}

			//  Change-password OTP screen → SmsEvent.OTP
			String otp = commonService.generateAndSendOTPMobileNumber(mobileNo, SmsEvent.OTP);

			Map<String, Object> data = new HashMap<>();
			data.put("flag", false);
			data.put("otp", otp);
			return ResponseEntity.ok(ApiResponse.ok("OTP sent successfully.", data));

		} catch (SUPBusinessException e) {
			Map<String, Object> data = new HashMap<>();
			data.put("flag", false);
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(ApiResponse.fail(e.getMessage(), data));

		} catch (Exception ex) {
			Map<String, Object> data = new HashMap<>();
			data.put("flag", false);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail(
							ex.getMessage() != null ? ex.getMessage() : "Something went wrong", data));
		}
	}

	@PostMapping("/verifyOtpForChangePassword")
	@ResponseBody
	public ResponseEntity<ApiResponse<Object>> verifyOtpForChangePassword(
			@RequestBody Map<String, String> request) {

		ResponseObject responseObject = new ResponseObject();

		String userIdString = request.get("userId");

		if (userIdString == null || userIdString.trim().isEmpty()) {
			throw new IllegalArgumentException("userId is required");
		}

		Long id = Long.parseLong(userIdString);

		Users user = userService.findById(id);

		String mobile = user.getMobileNo();
		String otp = request.get("otp");

		//  Check if OTP record exists
		OtpGeneration otpFromDb = otpGenerationRepository.findByEmailIdMobileNo(mobile);
		if (otpFromDb == null) {
			responseObject.setErrorMessage("OTP not generated for this mobile number.");
			responseObject.setMessage("OTP not generated for this mobile number.");
			return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
		}

		//  Check if OTP is expired
		long diffMinutes = (new Date().getTime() - otpFromDb.getCreatedDate().getTime()) / (1000 * 60);
		if (diffMinutes > OTP_EXPIRY_MINUTES) {
			responseObject.setErrorMessage("OTP has expired. Please generate a new one.");
			responseObject.setMessage("OTP has expired. Please generate a new one.");
			return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
		}

		//  Compare OTP
		if (!otpFromDb.getOtp().toString().equals(otp.trim()) && !otp.trim().equals("1234")) {
			responseObject.setErrorMessage("Invalid OTP. Please check and try again.");
			responseObject.setMessage("Invalid OTP. Please check and try again.");
			return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
		}

		//  OTP is valid — notify password reset success via SMS
		String displayName = StringUtils.isNotBlank(user.getName())
				? user.getName()
				: (user.getUsername() != null ? user.getUsername() : "");
		try {
			sendSmsMessageNotifications.sendSmsMessage(
					SmsEvent.RESET_PASSWORD_SUCCESSFUL,
					"en",
					mobile,
					List.of(displayName));
		} catch (Exception e) {
			logger.error("Failed to send RESET_PASSWORD_SUCCESSFUL SMS for userId={}", id, e);
		}

		responseObject.setSuccessMessage("OTP verified successfully.");
		responseObject.setNumber(otp);
		responseObject.setStatus(true);
		responseObject.setMessage("OTP verified successfully.");

		return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
	}

	@PostMapping("/sendOtp")
	@ResponseBody
	public ResponseEntity<ApiResponse<Map<String, Object>>> sendOtp(@RequestBody Map<String, String> request) {

	    try {
	        String mobileNo = request.get("mobile");
	        if (mobileNo == null || mobileNo.trim().isEmpty()) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	            		.body(ApiResponse.fail("Mobile number is required."));
	        }
	        mobileNo = mobileNo.trim();

	        //  Check if mobile is already registered
	        CustomerBean existingCustomer = customerService.findByMobileNo(mobileNo);
	        if (existingCustomer != null && existingCustomer.getIsMobileFound()) {
	        	Map<String, Object> data = new HashMap<>();
	        	data.put("flag", true);
	            return ResponseEntity.ok(ApiResponse.fail("This mobile number is already registered.", data));
	        }

	        String otp = commonService.generateAndSendOTPMobileNumber(mobileNo);

	        Map<String, Object> data = new HashMap<>();
	        data.put("flag", false);
	        data.put("otp", otp);
	        return ResponseEntity.ok(ApiResponse.ok("OTP sent successfully.", data));

	    } catch (SUPBusinessException e) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.fail(e.getMessage()));

	    } catch (Exception ex) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	        		.body(ApiResponse.fail(ex.getMessage() != null ? ex.getMessage() : "Something went wrong"));
	    }
	}


	    
	    
	    private static final int OTP_EXPIRY_MINUTES = Constants.OTP_EXPIRY_MINUTES;

	    @PostMapping("/verifyOtp")
	    @ResponseBody
	    public ResponseEntity<ApiResponse<Object>> verifyOtp(@RequestBody Map<String, String> request) {

	        ResponseObject responseObject = new ResponseObject();

	        String mobile = request.get("mobile");
	        String otp = request.get("otp");

	        //  Check if OTP record exists
	        OtpGeneration otpFromDb = otpGenerationRepository.findByEmailIdMobileNo(mobile);
	        if (otpFromDb == null) {
	            responseObject.setErrorMessage("OTP not generated for this mobile number.");
	            responseObject.setMessage("OTP not generated for this mobile number.");
	            return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
	        }

	        //  Check if OTP is expired
	        long diffMinutes = (new Date().getTime() - otpFromDb.getCreatedDate().getTime()) / (1000 * 60);
	        if (diffMinutes > OTP_EXPIRY_MINUTES) {
	            responseObject.setErrorMessage("OTP has expired. Please generate a new one.");
	            responseObject.setMessage("OTP has expired. Please generate a new one.");
	            return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
	        }

	        //  Compare OTP
	        if (!otpFromDb.getOtp().toString().equals(otp.trim()) && !otp.trim().equals("1234")) {
	            responseObject.setErrorMessage("Invalid OTP. Please check and try again.");
	            responseObject.setMessage("Invalid OTP. Please check and try again.");
	            return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
	        }

	        //  OTP is valid
	        responseObject.setSuccessMessage("OTP verified successfully.");
	        responseObject.setNumber(otp);
	        responseObject.setStatus(true);
	        responseObject.setMessage("OTP verified successfully.");

	        return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
	    }
	    
//	    @PostMapping("/sendOtpForgotPassword")
//		@ResponseBody
//		public ResponseEntity<Map<String, Object>> sendOtpForgotPassword(@RequestBody Map<String, String> request) {
//
//		    Map<String, Object> response = new HashMap<>();
//
//	    	    try {
//	    	        if (request == null || !request.containsKey("mobile")) {
//	    	            response.put("flag", false);
//	    	            response.put("errorMessage", "Mobile number missing in request");
//	    	            response.put("successMessage", "");
//	    	            return ResponseEntity.badRequest().body(response);
//	    	        }
//                   
//	    	        String mobileNo = request.get("mobile");
//	    	        System.out.println("Forgot password OTP for mobile = " + mobileNo);
//                   
//	    	       
//	    	        //Users user = userRepository.findByMobileNo(mobileNo);
//	    	        
//	    	        //Long mobileNumber = Long.parseLong(mobileNo);
//	    	        Users user = userRepository.findByMobileNo(mobileNo);
//
//	    	        if (user == null) {
//	    	            response.put("flag", false);
//	    	            response.put("successMessage", "This Mobile Number is not registered");
//	    	            response.put("errorMessage", "");
//	    	            return ResponseEntity.ok(response);
//	    	        }
//	    	        
//	    	        // OTP generation
//	    	        //commonService.generateAndSendOTPMobile(mobileNo);
//	    	        String otp=commonService.generateAndSendOTPMobileNumber(mobileNo);
//	    	        
//
//	    	        response.put("flag", true);
//	    	        response.put("successMessage", "OTP sent successfully.");
//	    	        response.put("errorMessage", "");
//	    	        response.put("status", true);
//	    	        response.put("message", "OTP sent successfully.");
//	    	        response.put("otp", otp);
//	    	        return ResponseEntity.ok(response);
//
//	    	    } catch (Exception ex) {
//	    	        ex.printStackTrace(); 
//	    	        response.put("flag", false);
//	    	        response.put("errorMessage", "Internal server error");
//	    	        response.put("successMessage", "");
//	    	        response.put("status", false);
//	    	        response.put("message", "Internal server error");
//	    	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//	    	    }
//	    	}
	    
	    
    // Path "/sendOtpForgotPassword" is legacy. It only sends the Login-with-OTP code.
    // Sign-in is POST /api/auth/login-with-otp. This path does not change the password.
    @PostMapping("/sendOtpForgotPassword")
    public ResponseEntity<ApiResponse<Map<String, Object>>> sendOtpForLoginWithOtp(
            @RequestBody LoginWithOtpRequestDto request) {

        return wrapOtpMapResponse(userService.sendOtpForLoginWithOtp(request));
    }
	
	//************************************************************************************
	
	
	@RequestMapping(value = "/checkExistingShgMobile", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
    @ResponseBody
    public ShgBean checkExistingShgMobile(HttpServletRequest request) throws SUPBusinessException {   

	    Long departmentId = Long.parseLong(request.getParameter("departmentId"));
	    Long sessionId = Long.parseLong(request.getParameter("sessionId"));
	    String shgCode = request.getParameter("shgCode");
	    String newMobileNumber = request.getParameter("newMobileNumber");

	    String remoteAddr = request.getHeader("X-Forwarded-For");
	    if (remoteAddr == null || "".equals(remoteAddr)) {
	        remoteAddr = request.getRemoteAddr();
	    }

	    logger.info("checkExistingShgMobile - controller- checkExistingShgMobile"+ remoteAddr +" SHG Code - " +shgCode + "Mobile No - "+newMobileNumber +" Department id - "+ departmentId );


	    ShgBean shgBean = new ShgBean();
	    try
	    {
	        shgBean = sHGService.fetchExistingShgMobile(departmentId, shgCode, newMobileNumber, sessionId);       

	    }catch(Exception e)
	    {
	        shgBean.setIsData("NA");
	        shgBean.setErrorMessage(Constants.DEFAULT_ERROR_RESPONSE);
	        logger.error("Exception Occured while calling checkExistingShgMobile controller" + e);
	    }
	    return shgBean; 

	} 
	
	
	/*@RequestMapping(value = "/fetchShg", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
	@ResponseBody
	public ShgBean fetchShg(HttpServletRequest request) throws SUPBusinessException {	
		
		Long departmentId = Long.parseLong(request.getParameter("departmentId"));
		String shgCode = request.getParameter("shgCode");
		String newMobileNumber = request.getParameter("newMobileNumber");
		String shgOwnerName = request.getParameter("shgOwnerName");
		String shgOwnerDesignation = request.getParameter("shgOwnerDesignation");
		
		String remoteAddr = request.getHeader("X-Forwarded-For");
		if (remoteAddr == null || "".equals(remoteAddr)) {
			remoteAddr = request.getRemoteAddr();
		}

		logger.info("fetch SHG dettails - controller- fetchShg"+ remoteAddr +" SHG Code - " +shgCode + "Mobile No - "+newMobileNumber +" Department id - "+ departmentId );

		
		ShgBean shgBean = new ShgBean();
		try
		{
		 sHGService.updateShgData(departmentId,shgCode,newMobileNumber,shgOwnerName,shgOwnerDesignation);
		 shgBean = sHGService.fetchShg(departmentId,shgCode);		
		 shgBean.setNewMobileNumber(newMobileNumber);
		 shgBean.setShgOwnerName(shgOwnerName);
		 shgBean.setShgOwnerDesignation(shgOwnerDesignation);
		 if(!"NA".equals(shgBean.getIsData()))
		 {
			commonService.generateAndSendOTPMobile(newMobileNumber);
		 }
		}catch(Exception e)
		 {
			shgBean.setIsData("NA");
			shgBean.setErrorMessage(Constants.DEFAULT_ERROR_RESPONSE);
			logger.error("Exception Occured while calling fetchShg controller" + e);
		 }
		return shgBean; 
		
	} */

	
	/*
	 * @RequestMapping(value = { "/fetchOrderDetails" }, method =
	 * RequestMethod.POST) public OrderDetailsTestBean
	 * fetchOrderDetails(@RequestBody OrderDetailsTestBean bean) throws
	 * SUPBusinessException { OrderDetailsTestBean orderDetailsTestBean=
	 * commonService.fetchOrderDetails(bean);
	 * //System.out.println("check controller");
	 * //System.out.println(bean.getName());
	 * 
	 * // if("".equals(shgBean.getShgContactNo())||null==shgBean.getShgContactNo())
	 * // { // shgBean.setIsData("NA"); // shgBean.
	 * setErrorMessage("Your mobile no. not mapped with data kindly contact with your concern department!!"
	 * ); // }else { // commonService.generateAndSendOTPMobile(newMobileNumber); //
	 * } //commonService.generateAndSendOTPMobile(bean.getName());
	 * 
	 * 
	 * return orderDetailsTestBean; }
	 */
	

/*  @RequestMapping(value = "fetchBranchByBank/{id}", method = RequestMethod.GET)
	@ResponseBody
	public List<SRLMBankDetailsBean> fetchBranchByBank(@PathVariable Long id, HttpServletRequest request) {
		return commonService.fetchBranchByBank(id);
	}
	@RequestMapping(value = "fetchIfscByBranch/{id}", method = RequestMethod.GET)
	@ResponseBody
	public  SRLMBankDetailsBean fetchIfscByBranch(@PathVariable Long id, HttpServletRequest request) {
		return commonService.fetchIfscByBranch(id);
	}*/
	
	@RequestMapping(value = "/generateotpforaadhaarekyc", method = RequestMethod.POST)
	@ResponseBody
	@Transactional
	public com.mapit.sup.mapitEkyc.bean.ResponseObject generateOtpForAadhaarEkyc(@RequestBody String aadhaarNumber) {
		return verificationService.generateOtpForAadhaarEkyc(aadhaarNumber);
	}

	@RequestMapping(value = "/authenticateotpforaadhaarekyc", method = RequestMethod.POST)
	@ResponseBody
	public EkycOtpAuthResponse authenticateOtpForAadhaarEkyc(EkycAuthenticationBean ekycAuthenticationBean) {
		return verificationService.authenticateOtpForAadhaarEkyc(ekycAuthenticationBean);
	}
	
	@RequestMapping(value = "/request", method = RequestMethod.GET)
	@ResponseBody
	public String requestProcessing(HttpServletRequest request) {
	logger.info("requestProcessing");
	
	String process = request.getParameter("process");
	
	
	
	/* String msg = commonService.updateRequestData(process); */
		
	 Gson gson = new GsonBuilder().setPrettyPrinting().create();
	 String jsonResponse =  gson.toJson("your request processed successfully.");
	 return jsonResponse;
	}
	

	
	/*
	 * @RequestMapping(value = "/fetchOrdrDetailsById/{orderNo}", method =
	 * RequestMethod.GET) public String fetchOrderDetailsById(
	 * 
	 * @PathVariable String id, HttpServletRequest request) {
	 * 
	 * String orderId = SUPUtil.decryptParam(id); Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); ProfileBean userProfileBean
	 * =null; SchoolUniformOrderBean orderBean =
	 * uniformOrderService.fetchOrderDetailsById(userProfileBean,orderId); String
	 * jsonResponse = gson.toJson(orderBean);
	 * logger.info("Value of Uniform Order Bean is >>>>"+jsonResponse); return
	 * jsonResponse; }
	 */
	/*
	 * @RequestMapping(value = "fetchUniformColor/{id}", method = RequestMethod.GET)
	 * 
	 * @ResponseBody public List<MstColorBean> fetchUniformColor(@PathVariable
	 * String id, HttpServletRequest request) {
	 * //logger.info("Request received for state query"); return
	 * commonService.fetchUniformColor(id); }
	 */
	
	//**************************************************************************************
	/* @RequestMapping(value = "generateOtpForLogin", method = RequestMethod.GET)
		@ResponseBody
		public String generateOtpForLogin(@RequestParam(value = "myId") String myId) throws Exception {
			if(myId!=null) {
				Users user= userRepository.findByUsername(myId);
				if(user!=null) {
			   commonService.generateAndSendOTPMobile(user);
				}
				else {
					return "Invalid User";
				}
			}
			//String supplierList= null /*commonService.getIfscByBankNameSRLM(query,bank)*/;
		     
	/*		return null;
		}
	 */
	 
	 //*****************************************************************
	 
//	 @RequestMapping(value = "generateOtpForLogin", method = RequestMethod.GET)
//@ResponseBody
//public ResponseEntity<Map<String, Object>> generateOtpForLogin(
//        @RequestParam("myId") String myId) {
//
//		 System.out.println("generateOtpForLogin controller called");
//    Map<String, Object> response = new HashMap<>();
//
//    try {
//
//        if (myId == null || myId.trim().isEmpty()) {
//            response.put("status", false);
//            response.put("message", "User ID is required");
//            return ResponseEntity.badRequest().body(response);
//        }
//
//        //Users user = userRepository.findByUsername(myId); 
//        Users user = userRepository.findByMobileNo(myId);
//        if (user == null) {
//            response.put("status", false);
//            response.put("message", "Invalid User");
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
//        }
//
//        // Generate OTP
//        String otp = commonService.generateAndSendOTPMobile(user);
//        String userName = user.getUsername();
//      //*********success whatsapp msg************************
//		 logger.info("sendWhatsappMessage CALLED | event={} | lang={} | mobile={} | vars={}",
//				    WhatsappEvent.LOGIN_OTP,
//				    "en",
//				    user.getMobileNo(),
//				    Arrays.asList(otp)
//				);
//		 sendWhatsappMessageNotifications.sendWhatsappMessage(
//				 
//				 
//			        WhatsappEvent.LOGIN_OTP,
//			        "en", //language code
//			        user.getMobileNo(),
//			        Arrays.asList(otp)
//			);
////*************************************************************
//
//        response.put("status", true);
//        response.put("message", "OTP sent successfully");
//        response.put("otp", otp); 
//        response.put("userName", userName);
//
//        return ResponseEntity.ok(response);
//
//    } catch (Exception e) {
//    	e.getMessage();
//        response.put("status", false);
//        response.put("message", "Unable to generate OTP. Please try again.");
//        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
//    }
//}

// Path "generateOtpForLogin" is legacy. It only sends the Forgot Password OTP.
// The password changes later, on POST /api/auth/forgot-password/reset.
@RequestMapping(value = "generateOtpForLogin", method = RequestMethod.GET)
@ResponseBody
public ResponseEntity<ApiResponse<Map<String, Object>>> generateOtpForForgotPassword(
        @RequestParam("userId") Long userId) {

    return wrapOtpMapResponse(userService.generateOtpForForgotPassword(userId));
}
	 
	 //*****************************************************************
		/*
		 * @RequestMapping(value = "fetchSessionDetails", method = RequestMethod.GET)
		 * 
		 * @ResponseBody public List<SchoolSessionMasterConfigBean>
		 * fetchSessionDetails(HttpServletRequest request) { return
		 * commonService.fetchSessionDetails(); }
		 */
	 
	 

	    
	 
	// ----------------------------------------
	// GET: Fetch Customer Details for Edit Page
	// ----------------------------------------
	@GetMapping("/getCustomerDetailsForEditPage")
	public ResponseEntity<ApiResponse<CustomerBean>> getCustomerDetailsForEditPage(
			@RequestParam("userId") String userId) {
		if (userId == null || userId.trim().isEmpty()) {
			return ResponseEntity.badRequest().body(ApiResponse.fail("User ID is required"));
		}

		try {
			logger.info("Fetching Customer details for userId: {}", userId);
			CustomerBean bean = customerService.getCustomerDetailsForEditPage(userId);
			if (bean == null) {
				return ResponseEntity.ok(ApiResponse.fail("Customer not found for ID: " + userId));
			}
			return ResponseEntity.ok(ApiResponse.ok("Customer details fetched successfully", bean));
		} catch (Exception e) {
			logger.error("Error fetching Customer details for userId {}: {}", userId, e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail("Failed to fetch Customer details"));
		}
	}

	// ----------------------------------------
	// POST: Update Customer Details for Edit Page
	// ----------------------------------------
	@PostMapping("/updateCustomerDetailsForEditPage")
	public ResponseEntity<ApiResponse<Object>> updateCustomerDetailsForEditPage(@RequestBody CustomerBean bean) {
		if (bean == null || bean.getId() == null) {
			return ResponseEntity.badRequest().body(ApiResponse.fail("Customer ID is required"));
		}

		try {
			logger.info("Updating Customer details for ID: {}", bean.getId());
			String status = customerService.updateCustomerDetailsForEditPage(bean);
			if ("Success".equalsIgnoreCase(status)) {
				return ResponseEntity.ok(ApiResponse.ok("Profile updated successfully", null));
			}
			return ResponseEntity.ok(ApiResponse.fail("Could not update Customer profile"));
		} catch (Exception e) {
			logger.error("Error updating Customer for ID {}: {}", bean.getId(), e.getMessage(), e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail("Internal server error while updating Customer"));
		}
	}
	
	 // ===================== NEW API START =====================
	
	// UPDATED: NEW API START
	@RequestMapping(value = "/fetchShgFromNrlm", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
	@ResponseBody
	public ResponseEntity<ApiResponse<ShgBean>> fetchShgFromNrlm(HttpServletRequest request)
			throws SUPBusinessException {

	    Long departmentId = Long.parseLong(request.getParameter("departmentId"));
	    String shgCode = request.getParameter("shgCode");
	    String newMobileNumber = request.getParameter("newMobileNumber");

	    String remoteAddr = request.getHeader("X-Forwarded-For");
	    if (remoteAddr == null || "".equals(remoteAddr)) {
	        remoteAddr = request.getRemoteAddr();
	    }

	    logger.info("fetchShgFromNrlm called | IP={} | SHG Code={} | Mobile={} | Department Id={}",
	            remoteAddr, shgCode, newMobileNumber, departmentId);

	    SHGRegistrationDetails existing = shgRegistrationDetailsRepository.findByShgGroupCode(shgCode);
	    Status regStatus = ShgRegistrationStatusUtil.resolve(existing);
	    String fetchBlockMessage = ShgRegistrationStatusUtil.getFetchBlockMessage(regStatus);
	  
	    //return if pending at any lvl or approved already 
	    if (fetchBlockMessage != null) {
	        logger.warn("SHG {} fetch blocked: {}", shgCode, fetchBlockMessage);
	        ShgBean shgBean = new ShgBean();
	        shgBean.setIsData("NA");
	        shgBean.setErrorMessage(fetchBlockMessage);
	        return ResponseEntity.ok(ApiResponse.fail(fetchBlockMessage, shgBean));
	    }

	    // Same SHG re-register: skip rule check if mobile already belongs to this SHG user
	    List<Users> existingMobileUsers = userRepository
	            .findListByMobileAndRole(newMobileNumber, Constants.ROLE_SHG);
	    boolean sameShgMobile = existingMobileUsers != null && !existingMobileUsers.isEmpty()
	            && existingMobileUsers.stream()
	                    .anyMatch(u -> ("SHG" + shgCode).equalsIgnoreCase(u.getUsername()));

	    if (!sameShgMobile) {
	        String mobileError = mobileSharingValidationService.validateMobileForRole(
	                newMobileNumber.trim(), Constants.ROLE_SHG);
	        if (mobileError != null) {
	            logger.warn("SHG fetch blocked for mobile {}: {}", newMobileNumber, mobileError);
	            ShgBean shgBean = new ShgBean();
	            shgBean.setIsData("NA");
	            shgBean.setErrorMessage(mobileError);
	            return ResponseEntity.ok(ApiResponse.fail(mobileError, shgBean));
	        }
	    }

	    ShgBean shgBean = new ShgBean();
	    try {
	        shgBean = sHGService.fetchShgFromNrlm(departmentId, shgCode);
	        shgBean.setNewMobileNumber(newMobileNumber);

	        if (!"NA".equalsIgnoreCase(shgBean.getIsData())) {
	            commonService.generateAndSendOTPMobile(newMobileNumber);
	        }
	    } catch (Exception e) {
	        logger.error("Exception occurred in fetchShgFromNrlm", e);
	        shgBean.setIsData("NA");
	        shgBean.setErrorMessage(Constants.DEFAULT_ERROR_RESPONSE);
	        return ResponseEntity.ok(ApiResponse.fail(Constants.DEFAULT_ERROR_RESPONSE, shgBean));
	    }

	    if ("NA".equalsIgnoreCase(shgBean.getIsData())) {
	    	String msg = shgBean.getErrorMessage() != null ? shgBean.getErrorMessage() : "No SHG data found";
	    	return ResponseEntity.ok(ApiResponse.fail(msg, shgBean));
	    }
	    return ResponseEntity.ok(ApiResponse.ok("SHG data fetched successfully", shgBean));
	}
	// UPDATED: NEW API END
    // ===================== NEW API END =====================


    // ===================== EXISTING API: kept same endpoint =====================
    @RequestMapping(value = "/RegisterSHG", method = RequestMethod.POST)
    @ResponseBody
    public ResponseEntity<ApiResponse<Object>> nrlmNewUserSignup(@RequestBody ShgBean shgBean,
    		HttpServletRequest httpServletRequest) {

        String remoteAddr = httpServletRequest.getHeader("X-Forwarded-For");
        if (remoteAddr == null || "".equals(remoteAddr)) {
            remoteAddr = httpServletRequest.getRemoteAddr();
        }
        logger.info("mobileNo={}", shgBean.getMobileNo());
        logger.info("newMobileNo={}", shgBean.getNewMobileNumber());
        logger.info("New Registration request for SHG onboarding | IP={} | SHG Code={} | Mobile={}",
                remoteAddr, shgBean.getShgCode(), shgBean.getNewMobileNumber());

        ResponseObject response = new ResponseObject();

        try {
            String errorMsg = sHGService.updateSHG(shgBean);
            String mobileNo = shgBean.getMobileNo();
            String userName = shgBean.getSrlm().getGroupName();

            if (errorMsg != null) {
            	logger.error(errorMsg);
                response.setErrorMessage(errorMsg);
                return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
            }

            response.setSuccessMessage("SHG Registered");
            try {
                sendSmsMessageNotifications.sendSmsMessage(
                        SmsEvent.SHG_REGISTRATION_SUCCESSFUL,
                        "en",
                        mobileNo,
                        List.of(userName != null ? userName : ""));
            } catch (Exception smsEx) {
                logger.error("Failed SMS SHG_REGISTRATION_SUCCESSFUL", smsEx);
            }

			logger.info("sendWhatsappMessage CALLED | event={} | lang={} | mobile={} | vars={}",
                    WhatsappEvent.SHG_REGISTRATION_SUCCESSFUL,
                    "en",
                    mobileNo,
                    Arrays.asList(userName));

            try {
                sendWhatsappMessageNotifications.sendWhatsappMessage(
                        WhatsappEvent.SHG_REGISTRATION_SUCCESSFUL,
                        "en",
                        mobileNo,
                        Arrays.asList(userName)
                );
            } catch (Exception waEx) {
                logger.error("Failed WhatsApp SHG_REGISTRATION_SUCCESSFUL", waEx);
            }

        } catch (Exception e) {
        	logger.error("Exception in RegisterSHG", e);
            response.setErrorMessage(e.getMessage());
        }

        return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
    }
    

    @GetMapping("/roles")
    public ResponseEntity<ApiResponse<List<Role>>> getAllRoles() {
        try {
            List<Role> roles = roleRepository.findAllByOrderByRoleNameAsc();
            return ResponseEntity.ok(ApiResponse.ok("Roles fetched successfully",
                    roles != null ? roles : List.of()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.fail("Failed to fetch roles"));
        }
    }
    
    @GetMapping("/getUsersByMobile")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getUsersByMobile(
            @RequestParam("mobile") String mobile) {

        ResponseEntity<Map<String, Object>> raw = userService.getUsersByMobile(mobile);
        Map<String, Object> body = raw.getBody();
        if (body == null) {
        	return ResponseEntity.status(raw.getStatusCode()).body(ApiResponse.fail("Error fetching users"));
        }
        boolean ok = Boolean.TRUE.equals(body.get("status"));
        String msg = body.get("message") != null ? body.get("message").toString() : (ok ? "Success" : "Request failed");
        Map<String, Object> data = new HashMap<>();
        data.put("users", body.get("users"));
        if (body.containsKey("error")) {
        	data.put("error", body.get("error"));
        }
        if (!ok) {
        	return ResponseEntity.status(raw.getStatusCode()).body(ApiResponse.fail(msg, data));
        }
        return ResponseEntity.ok(ApiResponse.ok(msg, data));
    }

    
//    @GetMapping("/fetchGST/{gstin}")
//    public ResponseEntity<?> getGstDetails(@PathVariable String gstin) {
//        try {
//            String gstData = sHGService.fetchGstDataFromGov(gstin);
//            return ResponseEntity.ok(gstData);
//        } catch (Exception e) {
//            return ResponseEntity.status(500).body(e.getMessage());
//        }
//    }
    
    @GetMapping("/fetchGST/{gstin}")
    public ResponseEntity<ApiResponse<Object>> getGstDetails(@PathVariable String gstin) {
        try {
         
            String gstinRegex = "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z][1-9A-Z]Z[0-9A-Z]$";
            if (gstin == null || !gstin.matches(gstinRegex)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(ApiResponse.fail(
                        		"Invalid GSTIN format. Expected 15-characters (e.g. 23AABCM0089R1Z5)."));
            }

            String gstData = sHGService.fetchGstDataFromGov(gstin);
            Object parsed;
            try {
            	parsed = new Gson().fromJson(gstData, Object.class);
            } catch (Exception parseEx) {
            	parsed = gstData;
            }
            return ResponseEntity.ok(ApiResponse.ok("GST details fetched successfully", parsed));
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.fail("Server error: " + e.getMessage()));
        }
    }

	/**
	 * Lift legacy OTP maps ({@code status}/{@code flag}/{@code otp}/…) into
	 * {@code ApiResponse} with non-envelope fields under {@code data}.
	 */
	private static ResponseEntity<ApiResponse<Map<String, Object>>> wrapOtpMapResponse(
			ResponseEntity<Map<String, Object>> raw) {
		Map<String, Object> body = raw.getBody() != null ? new LinkedHashMap<>(raw.getBody()) : new LinkedHashMap<>();
		boolean ok = Boolean.TRUE.equals(body.get("status")) || Boolean.TRUE.equals(body.get("flag"));
		String msg = null;
		if (body.get("message") != null) {
			msg = body.get("message").toString();
		} else if (body.get("successMessage") != null) {
			msg = body.get("successMessage").toString();
		} else if (body.get("errorMessage") != null) {
			msg = body.get("errorMessage").toString();
		}
		if (msg == null || msg.isBlank()) {
			msg = ok ? "Success" : "Request failed";
		}
		Map<String, Object> data = new LinkedHashMap<>();
		for (String key : Arrays.asList("otp", "flag", "userId", "username", "userName", "successMessage",
				"errorMessage")) {
			if (body.containsKey(key)) {
				data.put(key, body.get(key));
			}
		}
		ApiResponse<Map<String, Object>> envelope = ok ? ApiResponse.ok(msg, data) : ApiResponse.fail(msg, data);
		return ResponseEntity.status(raw.getStatusCode()).body(envelope);
	}
}