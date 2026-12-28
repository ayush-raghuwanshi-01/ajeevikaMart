package com.mapit.sup.trade.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import org.apache.commons.lang3.StringUtils;
import org.apache.hc.core5.http.HttpStatus;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mapit.sup.bean.ChangePasswordBean;
import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.entity.OtpGeneration;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.json.DemoGraphyJson;
import com.mapit.sup.mapitEkyc.bean.AuthenticationBean;
import com.mapit.sup.repository.OtpGenerationRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.DemographyService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.bean.Cart;
import com.mapit.sup.trade.bean.CartInfoBean;
import com.mapit.sup.trade.bean.CategoryBean;
import com.mapit.sup.trade.bean.CategoryWiseProductBean;
import com.mapit.sup.trade.bean.CustomerBean;
import com.mapit.sup.trade.bean.IndexDataMpMart;
import com.mapit.sup.trade.bean.ProductMappingBean;
import com.mapit.sup.trade.bean.ProductMasterBean;
import com.mapit.sup.trade.bean.RequirementBean;
import com.mapit.sup.trade.bean.UnitBean;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.PageData;
import com.mapit.sup.trade.dto.CategoryWiseInventoryProductsDto;
import com.mapit.sup.trade.dto.CategoryWiseProductsDto;
import com.mapit.sup.trade.dto.OdopDTO;
import com.mapit.sup.trade.dto.OrderCustomerReportDTO;
import com.mapit.sup.trade.dto.ProductCatlogReportDTO;
import com.mapit.sup.trade.dto.ProductMasterDTO;
import com.mapit.sup.trade.dto.SHGProductDetailDTO;
import com.mapit.sup.trade.dto.shgUserReportDTO;
import com.mapit.sup.trade.entity.Category;
import com.mapit.sup.trade.exception.BadRequestException;
import com.mapit.sup.trade.json.OrderCustomerReportJson;
import com.mapit.sup.trade.json.ProductCatlogReportJson;
import com.mapit.sup.trade.json.SHGProducListJson;
import com.mapit.sup.trade.json.SHGProductDetailListJson;
import com.mapit.sup.trade.json.shgUserReportJson;
import com.mapit.sup.trade.service.CartInfoService;
import com.mapit.sup.trade.service.CartService;
import com.mapit.sup.trade.service.CategoryService;
import com.mapit.sup.trade.service.CustomerService;
import com.mapit.sup.trade.service.MpMartService;
import com.mapit.sup.trade.service.OdopService;
import com.mapit.sup.trade.service.ProductMasterService;
import com.mapit.sup.trade.service.ProductSupplierService;
import com.mapit.sup.trade.service.ReportService;
import com.mapit.sup.trade.service.RequirementService;
import com.mapit.sup.trade.service.UnitService;
import com.mapit.sup.util.LoggedInUserDetailsUtill;
import com.mapit.sup.util.SUPUtil;

@Validated
@RestController
@RequestMapping("/mpmart")
public class MpMartController {

	public static final Logger logger = LoggerFactory.getLogger(MpMartController.class);

	@Autowired
	private CategoryService categoryService;

	@Autowired
	UserService userService;

	@Autowired
	private CustomerService customerService;

	@Autowired
	DemographyService demographyService;

	@Autowired
	MpMartService mpMartService;

	@Autowired
	CartInfoService cartInfoService;

	@Autowired
	private CartService cartService;

	@Autowired
	private RequirementService requirementService;

	@Autowired
	private ProductMasterService productMasterService;

	@Autowired
	private ProductSupplierService productSupplierService;

	@Autowired
	private OtpGenerationRepository otpGenerationRepository;

	@Autowired
	private CommonService commonService;

	@Autowired
	private UnitService unitService;

	@Autowired
	private ReportService reportService;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private OdopService odopService;

	@Autowired
	@Qualifier("userDetailsServiceImpl") // ADD THIS
	private UserDetailsService uds;

	@Value("${applicationDeploymentServerName}")
	private String applicationDeploymentServerName;

	public String getApplicationDeploymentServerName() {
		return applicationDeploymentServerName;
	}

	public void setApplicationDeploymentServerName(String applicationDeploymentServerName) {
		this.applicationDeploymentServerName = applicationDeploymentServerName;
	}

	@GetMapping(value = "/index")
	public ModelAndView index(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("mpmart/index");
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
		modelAndView.addObject("user", user);
		model.addAttribute("key", "1234567891234567");

		// IndexData indexData = commonService.fechIndexData();

		return modelAndView;
	}

	@GetMapping(value = "/")
	public ModelAndView indexDefault(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("mpmart/index");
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
		modelAndView.addObject("user", user);
		model.addAttribute("key", "1234567891234567");
		return modelAndView;
	}

	@GetMapping(value = "/home")
	public ModelAndView viewHome(HttpServletRequest request, Model model) {
		ModelAndView modelAndView = new ModelAndView("mpmart/home");
		User user = SUPUtil.getUserDetail();
		List<CategoryBean> categoryList = categoryService.getAllCategoriesWithChild();
		List<CategoryBean> featureCategoryList = new ArrayList<>();
		for (CategoryBean categoryParent : categoryList) {
			for (Object categoryChild : categoryParent.getChildList()) {
				Category cb = (Category) categoryChild;
				if (cb.getIsFeatured() != null && cb.getIsFeatured().equals(1)) {
					featureCategoryList.add(modelMapper.map(cb, CategoryBean.class));
				}
			}
		}
		modelAndView.addObject("featuredcategoryList", featureCategoryList);
		return modelAndView;
	}

	@GetMapping(value = "fetchCategories")
	public ResponseEntity<ApiResponse<List<CategoryBean>>> fetchCategories(HttpServletRequest request) {
		List<CategoryBean> categoryList = categoryService.getAllCategoriesWithChild().stream()
				.filter(c -> c.getIsFeatured() != null && c.getIsFeatured().equals(1)).collect(Collectors.toList());
		return ResponseEntity.ok(ApiResponse.ok("Categories fetched successfully",
				categoryList != null ? categoryList : List.of()));
	}

	@GetMapping(value = "fetchIndexData")
	public ResponseEntity<ApiResponse<IndexDataMpMart>> fetchIndexData(HttpServletRequest request) {
		IndexDataMpMart indexData = reportService.fechIndexData();
		return ResponseEntity.ok(ApiResponse.ok("Index data fetched successfully", indexData));
	}

	@GetMapping(value = "fetchCategoriesWithChild")
	public ResponseEntity<ApiResponse<List<CategoryBean>>> fetchCategoriesWithChild(HttpServletRequest request) {
		List<CategoryBean> categories = categoryService.getAllCategoriesWithChild();
		return ResponseEntity.ok(ApiResponse.ok("Categories fetched successfully", categories));
	}

	@GetMapping(value = "fetchProductWithCategoryStr/{categoryStr}")
	public ResponseEntity<ApiResponse<List<ProductMasterBean>>> fetchProductWithCategoryStr(
			@PathVariable String categoryStr, HttpServletRequest request) {
		List<ProductMasterBean> list = productMasterService.getProductMasterUsingCategoryStr(categoryStr);
		return ResponseEntity.ok(ApiResponse.ok("Products fetched successfully", list != null ? list : List.of()));
	}

	@GetMapping(value = "/categoryWiseSHGProducts/{categoryIdEnc}")
	public ModelAndView categoryWiseSHGProducts(@PathVariable String categoryIdEnc, HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("mpmart/categoryWiseSHGProducts");
		return modelAndView;
	}

	@GetMapping(value = "/categoryWiseSHGProducts")
	public ModelAndView categoryWiseSHGProducts(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("mpmart/categoryWiseSHGProducts");
		return modelAndView;
	}

	@GetMapping(value = "fetchSHGProductWithCategoryId/{categoryId}")
	public ResponseEntity<ApiResponse<List<CategoryWiseProductBean>>> fetchSHGProductWithCategoryId(
			@PathVariable Long categoryId, HttpServletRequest request) {
		List<CategoryWiseProductBean> list = productSupplierService.fetchSupplierProducts(categoryId, request);
		return ResponseEntity.ok(ApiResponse.ok("SHG products fetched successfully", list != null ? list : List.of()));
	}

	@GetMapping(value = "fetchSHGProductWithCategoryStr/{categoryStr}")
	public ResponseEntity<ApiResponse<List<CategoryWiseProductBean>>> fetchSHGProductWithCategoryStr(
			@PathVariable String categoryStr, HttpServletRequest request) {
		List<CategoryWiseProductBean> allList = new ArrayList<>();
		String[] categoryIds = categoryStr.split(",");
		for (String categoryId : categoryIds) {
			allList.addAll(productSupplierService.fetchSupplierProducts(Long.parseLong(categoryId), request));
		}
		return ResponseEntity.ok(ApiResponse.ok("SHG products fetched successfully", allList));
	}

	@GetMapping(value = "/shgProductDetails/{productIdEnc}")
	public ModelAndView shgProductDetails(@PathVariable String productIdEnc, HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("mpmart/shgProductDetails");

//		String QueryString = (request.getQueryString()!=null) ?request.getQueryString():"";

		// String url = request.getScheme() + "://" + request.getServerName() + ":" +
		// request.getServerPort()+ request.getRequestURI() + "?" +QueryString;

		String url = applicationDeploymentServerName + request.getRequestURI();
//		+ "?" + QueryString;
//		String contextPath = "";
//		
//		if (!StringUtils.isEmpty(request.getContextPath())) {
//			contextPath = request.getContextPath();
//		}
//		String fullPath = request.getScheme() + "://"
//				+ getApplicationDeploymentServerName() + ":"
//				+ request.getServerPort() + contextPath;

//		String[] arrOfStr = url.split("/", 0);
//		url = "/mpmart/index#/" + arrOfStr[5] + "/" + arrOfStr[6];
		url = applicationDeploymentServerName + "/mpmart/index#/shgProductDetails/" + productIdEnc;
		logger.info("url : " + url);
		request.getSession().setAttribute("requestedUrl", url);
		modelAndView.addObject("user", user);
		return modelAndView;
	}

	@GetMapping(value = "/fetchSHGProductDetails/{productIdEnc}")
	public ResponseEntity<ApiResponse<CategoryWiseProductBean>> fetchSHGProductDetails(
			@PathVariable String productIdEnc, HttpServletRequest request, Model model) {
		CategoryWiseProductBean bean = productSupplierService.fetchSupplierProduct(Long.parseLong(productIdEnc),
				request);
		return ResponseEntity.ok(ApiResponse.ok("SHG product fetched successfully", bean));
	}

	// palak
	@GetMapping(value = "fetchCategoryWiseProducts/{categoryId}")
	public ResponseEntity<ApiResponse<CategoryWiseProductsDto>> fetchAllCategoryProducts(
			@PathVariable String categoryId) {
		CategoryWiseProductsDto dto = productMasterService.getAllProductsOfCategory(categoryId);
		return ResponseEntity.ok(ApiResponse.ok("Category products fetched successfully", dto));
	}

	@GetMapping("/fetchSHGProductDetailsValue/{id}")
	public ResponseEntity<ApiResponse<ProductMasterDTO>> getProductMasterValue(@PathVariable Long id) {
		ProductMasterDTO dto = productMasterService.get(id);
		return ResponseEntity.ok(ApiResponse.ok("Product details fetched successfully", dto));
	}

	@GetMapping(value = "/fetchSellerDetails/{productIdEnc}")
	public ResponseEntity<ApiResponse<CategoryWiseProductBean>> fetchSellerDetails(@PathVariable String productIdEnc,
			HttpServletRequest request, Model model) {
		CategoryWiseProductBean bean = productSupplierService.fetchSupplierProduct(Long.parseLong(productIdEnc),
				request);
		return ResponseEntity.ok(ApiResponse.ok("Seller details fetched successfully", bean));
	}

	@PostMapping(value = "/addRequirment")
	public ResponseEntity<ApiResponse<Object>> addRequirment(@RequestBody RequirementBean requirementBean,
			HttpServletRequest request) throws Exception {
		User user = SUPUtil.getUserDetail();
		ResponseObject response = new ResponseObject();

		try {
			response = requirementService.addRequirement(request, requirementBean);
		} catch (Exception e) {
			response.setErrorMessage(response.getErrorMessage());
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(),
					response.getErrorMessage());
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	@RequestMapping(value = "/downloadImg/{supplierProductId}/{imageNo}", method = RequestMethod.GET)
	public void downloadImg1(@PathVariable Long supplierProductId, @PathVariable String imageNo,
			HttpServletRequest request, HttpServletResponse response) throws Exception {

		try {
			String fileName = commonService.downloadImg(supplierProductId, imageNo);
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
		} catch (Exception e) {
			e.printStackTrace();
			logger.info("Exception in image processing: " + e.getMessage());
			// TODO: handle exception
		}
	}

	@RequestMapping(value = "/downloadCatImg/{categoryId}", method = RequestMethod.GET)
	public void downloadImg1(@PathVariable Long categoryId, HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		try {
			String fileName = commonService.downloadImg(categoryId);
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
		} catch (Exception e) {
			// TODO: handle exception
		}

	}

	/* ------------------ Customer Registration ------------------ */

	@GetMapping(value = "/customerLogin")
	public ModelAndView sellerLogin(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("mpmart/customerLogin");
		return modelAndView;
	}

	@GetMapping(value = "/changepassword")
	public ModelAndView changepassword(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		if (user == null) {
			ModelAndView modelAndView = new ModelAndView("mpmart/home");
			return modelAndView;
		}
		ModelAndView modelAndView = new ModelAndView("mpmart/changepassword");
		return modelAndView;
	}

	@PostMapping(value = "/addSession")
	public String addSession(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
				+ request.getRequestURI();
		logger.info("addSession url : " + url);
		request.getSession().setAttribute("loginUrl", url);
		return "success";
	}

	@GetMapping(value = "/customerRegistrationPart1")
	public ModelAndView sellerRegistrationPart1(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("mpmart/customerRegistrationPart1");
		return modelAndView;
	}

	@PostMapping(value = "/sendCustomerOtp")
	public ResponseEntity<ApiResponse<Object>> sendSellerOtp(@RequestBody CustomerBean sellerBean,
			HttpServletRequest httpServletRequest) throws SUPBusinessException {
		User user = SUPUtil.getUserDetail();
		ResponseObject responseObject = new ResponseObject();
		// check already registered
		try {
			if (customerService.checkCutomerMobileNo(sellerBean.getMobileNo())) {
				responseObject.setErrorMessage("Error Customer already registered");
				return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
			}
		} catch (Exception e) {
			e.printStackTrace();
			// TODO Auto-generated catch block
			responseObject.setErrorMessage("Exception Customer already registered");
			return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));

		}
		Integer otpFromDb = commonService.getOtpForSeller(sellerBean);
		if (otpFromDb.equals(1)) {
			responseObject.setSuccessMessage("Message sent successfully.");
		} else {
			responseObject.setErrorMessage("Error in sending successfully.");
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
	}

	// vikas
	@PostMapping(value = "/sendCustomerOtpRegister")
	public ResponseEntity<ApiResponse<Object>> sendCustomerOtpRegister(@RequestBody CustomerBean sellerBean,
			HttpServletRequest httpServletRequest) throws SUPBusinessException {
		User user = SUPUtil.getUserDetail();
		ResponseObject responseObject = new ResponseObject();
		try {
//		if(!customerService.checkCutomerMobileNo(sellerBean.getMobileNo()))
//		{
			Integer otpFromDb = commonService.getOtpForSeller(sellerBean);
			if (otpFromDb.equals(1)) {
				responseObject.setSuccessMessage("Message sent successfully.");
			} else {
				responseObject.setErrorMessage("Error in sending successfully.");
			}
//			}else
//			{
//				responseObject.setErrorMessage("Error in sending successfully.");	
//			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
	}

	@GetMapping(value = "/customerRegistrationPart2/{mobileNoEnc}")
	public ModelAndView sellerRegistrationPart2(@PathVariable String mobileNoEnc, HttpServletRequest request)
			throws Exception {
		// customerRegistrationPart2
		// customerRegistrationPart2
		// customerRegistrationPart2
		// customerRegistrationPart2
		// user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("mpmart/customerRegistrationPart2");
		String sellerMobileNo = SUPUtil.decryptParam(mobileNoEnc);
		CustomerBean customerBean = new CustomerBean();
		customerBean.setMobileNo(sellerMobileNo);
		modelAndView.addObject("sellerBean", customerBean);
		return modelAndView;
	}

	@GetMapping(value = "/fetchRegistrationDetails/{mobileNoEnc}")
	public ResponseEntity<ApiResponse<CustomerBean>> fetchRegistrationDetails(@PathVariable String mobileNoEnc,
			HttpServletRequest request) throws Exception {
		User user = SUPUtil.getUserDetail();
		String mobileNo = SUPUtil.decryptParam(mobileNoEnc);
		CustomerBean bean = new CustomerBean();
		bean.setMobileNo(mobileNo);
		bean.setCustomerType("Buyer");
		return ResponseEntity.ok(ApiResponse.ok("Registration details fetched successfully", bean));
		// return customerService.findByMobileNo(mobileNo);
	}

	@PostMapping(value = "/validateCustomerOtp")
	public ResponseEntity<ApiResponse<Object>> validateCustomerOtp(AuthenticationBean authonticationBean,
			HttpServletRequest httpServletRequest) throws SUPBusinessException {
		User user = SUPUtil.getUserDetail();
		ResponseObject responseObject = new ResponseObject();
		OtpGeneration otpFromDb = otpGenerationRepository.findByEmailIdMobileNo(authonticationBean.getMobileNo());
		if (otpFromDb != null && otpFromDb.getOtp().toString().equals(authonticationBean.getOtp())) {
			responseObject.setSuccessMessage("Y");
			responseObject.setNumber(authonticationBean.getOtp());
		} else {
			responseObject.setErrorMessage("N");
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
	}

	/*
	 * @PostMapping(value = "/addCustomer") public ResponseObject
	 * addCustomer(@RequestBody CustomerBean sellerBean, HttpServletRequest
	 * request,HttpServletResponse response) throws Exception { ResponseObject
	 * responseObject = new ResponseObject(); user = SUPUtil.getUserDetail();
	 * responseObject = customerService.addSeller(request, sellerBean); UserDetails
	 * users = uds.loadUserByUsername(sellerBean.getMobileNo()); if(users!=null) {
	 * 
	 * SUPAuthenticationSuccessHandler authenticationSuccessHandler=new
	 * SUPAuthenticationSuccessHandler();
	 * 
	 * UsernamePasswordAuthenticationToken auth = new
	 * UsernamePasswordAuthenticationToken(users, null, users.getAuthorities());
	 * 
	 * SecurityContextHolder.getContext().setAuthentication( auth); try {
	 * 
	 * //Authentication auth = new UsernamePasswordAuthenticationToken(user, null,
	 * user.getAuthorities());
	 * SecurityContextHolder.getContext().setAuthentication(auth);
	 * request.setAttribute("isSSO", "yes"); request.setAttribute("redirectUrl",
	 * "#home"); authenticationSuccessHandler.onAuthenticationSuccess(request,
	 * response, auth); user = SUPUtil.getUserDetail(); // RedirectStrategy
	 * redirectStrategy = new DefaultRedirectStrategy(); //
	 * redirectStrategy.sendRedirect(request, response, "#home");
	 * //authenticationSuccessHandler.onAuthenticationSuccess(request, response,
	 * auth); } catch (IOException | ServletException e) {
	 * 
	 * e.printStackTrace(); } } return responseObject; }
	 * 
	 */

	@PostMapping(value = "/addCustomer")
	public ResponseEntity<ApiResponse<Object>> addCustomer(@RequestBody CustomerBean sellerBean,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		ResponseObject responseObject = customerService.addBuyer(request, sellerBean);

		// return responseObject;
		if (responseObject != null && responseObject.isStatus()) {
			String msg = StringUtils.isNotBlank(responseObject.getMessage())
					? responseObject.getMessage()
					: responseObject.getSuccessMessage();
			return ResponseEntity.ok(new ApiResponse<>(true, msg, null));
		}

		String err = null;
		if (responseObject != null) {
			err = StringUtils.isNotBlank(responseObject.getErrorMessage())
					? responseObject.getErrorMessage()
					: responseObject.getMessage();
		}
		if (StringUtils.isBlank(err)) {
			err = "There is some error while processing your request, please try again later.";
		}
		return ResponseEntity.badRequest().body(new ApiResponse<>(false, err, null));
	}

	@GetMapping(value = "/getAllUnits")
	public ResponseEntity<ApiResponse<List<UnitBean>>> getAllUnits(HttpServletRequest request) throws Exception {
		List<UnitBean> units = unitService.getAllUnits();
		return ResponseEntity.ok(ApiResponse.ok("Units fetched successfully", units != null ? units : List.of()));
	}

	@GetMapping(value = "/checkExistingMobileNumber", produces = "application/json;charset=UTF-8")
	public ResponseEntity<ApiResponse<Boolean>> checkExistingMobile(HttpServletRequest request) throws Exception {
		String newMobileNumber = request.getParameter("newMobileNumber");
		boolean exists = customerService.checkCutomerMobileNo(newMobileNumber);
		return ResponseEntity.ok(ApiResponse.ok(exists ? "Mobile number exists" : "Mobile number available", exists));
	}

	@PostMapping(value = "/reSendCustomerOtp")
	public ResponseEntity<ApiResponse<Object>> reSendCustomerOtp(@RequestBody CustomerBean sellerBean,
			HttpServletRequest httpServletRequest) throws SUPBusinessException {
		User user = SUPUtil.getUserDetail();
		ResponseObject responseObject = new ResponseObject();
		Integer otpFromDb = commonService.resendOtpForSeller(sellerBean);
		if (otpFromDb.equals(1)) {
			responseObject.setSuccessMessage("Message sent successfully.");
		} else {
			responseObject.setErrorMessage("Error in sending successfully.");
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(responseObject));
	}

	@GetMapping(value = "/productList")
	public ModelAndView viewProducts(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("mpmart/productList");
		return modelAndView;
	}

	@PostMapping("/checkIfProductExist")
	public ResponseEntity<ApiResponse<Long>> checkIfProductExist(@RequestBody ProductMappingBean pb) {
		Long exists = mpMartService.checkIfProductExist(pb);
		return ResponseEntity.ok(ApiResponse.ok("Product existence checked", exists));
	}

	@RequestMapping(value = "/fetchProductList", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
	public ResponseEntity<ApiResponse<List<ProductMasterBean>>> fetchProductList(HttpServletRequest request) {
		List<Map<String, String>> searchMap = new ArrayList<>();
		List<ProductMasterBean> list = productMasterService.getProductList(searchMap);
		return ResponseEntity.ok(ApiResponse.ok("Products fetched successfully", list));
	}

	// ******************************************

	@RequestMapping(value = "/fetchProductListByCategoryId", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
	public ResponseEntity<ApiResponse<List<ProductMasterBean>>> fetchProductListByCategoryId(
			@RequestParam Long categoryId) {
		List<ProductMasterBean> list = productMasterService.getProductListByCategory(categoryId);
		return ResponseEntity.ok(ApiResponse.ok("Products fetched successfully", list));
	}

	// ***********************************************

	@RequestMapping(value = "/SHGProducts", method = RequestMethod.GET)

	// @GetMapping(value = "/SHGProducts")
	public ModelAndView sHGProducts(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();

		ModelAndView modelAndView = new ModelAndView("mpmart/SHGProducts");

		modelAndView.addObject("user", user);
		return modelAndView;
	}

	@RequestMapping(value = "fetchSHGProducts", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<PageData<CategoryWiseProductBean>>> fetchSHGProducts(
			HttpServletRequest request) {
		List<CategoryWiseProductBean> allList = new ArrayList<>();
		Map<String, String> requestMap = new HashMap<>();
		Pageable pageable = null;
		String valueStr = request.getParameter("category");
		String search = request.getParameter("search");
		String shg = request.getParameter("shg");
		String district = request.getParameter("district");
		String minLimit = request.getParameter("minLimit");
		String maxLimit = request.getParameter("maxLimit");
		int min = 0;
		int max = 100;
		int counter = 0;
		int totalRecords = 0;
		if (minLimit != null) {
			pageable = PageRequest.of(Integer.parseInt(minLimit), max, null);
			min = Integer.parseInt(minLimit);
		} else {
			pageable = PageRequest.of(0, max, null);

		}
		if (maxLimit != null) {
			try {
				max = Integer.parseInt(maxLimit);
			} catch (NumberFormatException ignored) {
			}
		}

		if (district != null && !"".equals(district)) {
			allList = new ArrayList<>();
			requestMap.put("district", district);
			allList.addAll(productSupplierService.fetchSupplierProducts(min, max, pageable, requestMap, request));
			totalRecords = productSupplierService.fetchSupplierProductsCount(min, max, pageable, requestMap, request);
			int page = max > 0 ? min / max : 0;
			return ResponseEntity.ok(ApiResponse.ok("SHG products fetched successfully",
					PageData.of(allList, totalRecords, page, max)));
		} else {
			counter++;
		}
		if (search != null && !"".equals(search)) {

			requestMap.put("searchBoxVal", search);
			allList.addAll(productSupplierService.fetchSupplierProducts(min, max, pageable, requestMap, request));
		} else {
			counter++;
		}
		if (shg != null && !"".equals(shg)) {

			// String groupCode = SUPUtil.getBetweenStrings(shg, "[","]");
			String groupCode = shg;

			requestMap.put("shg", groupCode);
			allList.addAll(productSupplierService.fetchSupplierProducts(min, max, pageable, requestMap, request));
			valueStr = null;
		} else {
			counter++;
		}
		if (valueStr != null) {
			String[] categoryIds = valueStr.split(",");
			for (String categoryId : categoryIds) {
				requestMap.put("category", categoryId);
				allList.addAll(productSupplierService.fetchSupplierProducts(min, max, pageable, requestMap, request));
			}
		} else {
			counter++;
		}
		if (counter >= 4) {
			allList.addAll(productSupplierService.fetchSupplierProducts(min, max, pageable, requestMap, request));
		}
		totalRecords = productSupplierService.fetchSupplierProductsCount(min, max, pageable, requestMap, request);
		int page = max > 0 ? min / max : 0;
		return ResponseEntity.ok(ApiResponse.ok("SHG products fetched successfully",
				PageData.of(allList, totalRecords, page, max)));
	}

	@RequestMapping(value = "fetchSHGByNameOrCodeForProductMapping", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<String>>> fetchSupplierByNameOrCode(
			@RequestParam(value = "query") String query, HttpServletRequest request) {
		List<String> shgList = mpMartService.getAllSHGByNameOrCodeForProductMapping(query);
		return ResponseEntity.ok(ApiResponse.ok("SHG suggestions fetched successfully",
				shgList != null ? shgList : List.of()));
	}

	@RequestMapping(value = "fetchDepartmentDemoGraphyNextLevel", method = RequestMethod.GET)
	@ResponseBody
	public ResponseEntity<ApiResponse<List<DemographyBean>>> fetchDepartmentDemoGraphyNextLevel(
			HttpServletRequest request) {
		DemoGraphyJson json = null;
		try {
			Long demographyId = 1L;
			Long subDepartmentId = 2L;

			SubDepartmentBean subDepartment = CommonData.getInstance().subDepartmentBean.get(subDepartmentId);
			DemographyBean demographyBean = CommonData.getInstance().demography.get(demographyId);
			json = demographyService.getDemoGraphyNextLevel(subDepartment, demographyBean);
		} catch (Exception e) {
			String errorMsg = e.getMessage();
			User user = SUPUtil.getUserDetail();
			if (user != null) {
				logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
			} else {
				logger.error("{}", errorMsg);
			}
			return ResponseEntity.ok(ApiResponse.fail("Error while fetching demography"));
		}
		List<DemographyBean> rows = json != null && json.getAaData() != null ? json.getAaData() : List.of();
		String msg = json != null && json.getMessage() != null && !json.getMessage().isBlank()
				? json.getMessage()
				: "Demography fetched successfully";
		return ResponseEntity.ok(ApiResponse.ok(msg, rows));
	}

	@RequestMapping(value = "/dochangepassword", method = RequestMethod.POST)
	public ResponseEntity<ApiResponse<Object>> changePassword(@RequestBody ChangePasswordBean changePassword,
			HttpServletRequest request) throws Exception {
		ResponseObject response = new ResponseObject();
		User user = SUPUtil.getUserDetail();
		if (user == null) {
			response.setErrorMessage("No User Available");
			return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
		}
		logger.info("User - {}, Role - {} - Changing password from Common Controller", user.getUsername(),
				user.getAuthorities());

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

	@GetMapping(value = "/editProfile")
	public ModelAndView editProfile(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		if (user == null) {
			ModelAndView modelAndView = new ModelAndView("mpmart/home");
			return modelAndView;
		}
		ModelAndView modelAndView = new ModelAndView("mpmart/editProfileMpMart");
		return modelAndView;
	}

	@RequestMapping(value = "/fetchUserDetail", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<ProfileBean>> fetchUserDetail(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetching User Details for Edit Profile", user.getUsername(),
				user.getAuthorities());
		ProfileBean profile = commonService.getLoggedInUserDetails(user, request);
		return ResponseEntity.ok(ApiResponse.ok("User details fetched successfully", profile));
	}

	@RequestMapping(value = "/editProfileMpMart", method = RequestMethod.POST)
	public ResponseEntity<ApiResponse<Object>> editProfileMpMart(@RequestBody ProfileBean profileBean,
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

//	@RequestMapping(value = "/addToCart", method = RequestMethod.POST)
//	public ResponseObject addToCartFromInventory(@RequestBody CartBeanDto cart, HttpServletRequest request)
//			throws Exception {
//	
//		ResponseObject response = new ResponseObject();
//		
//		String inventoryId = cart.getInventoryId();
//		Integer quantity = cart.getQuantity();
//		
//		logger.info("Inventory id: " + inventoryId + ", quantity: " + quantity);
//		
//		if (inventoryId != null && quantity != null) {
//			try {
//				user = SUPUtil.getUserDetail();
//				cartService.saveCustomerCartDetails(inventoryId, quantity, user.getUsername());
//				response.setSuccessMessage("Cart Updated! Item Added In Cart!!");
//			} catch (Exception e) {
//				response.setErrorMessage("Error processing your request, Please try again later.");
//				logger.error("Error adding product in cart: ", e);
//				e.printStackTrace();
//			}
//		} else {
//			response.setErrorMessage("Error processing your request, Some Data is Missing, Please try again later.");
//		}
//		return response;
//	}

	@RequestMapping(value = "/addToCart/{productId}/{pId}", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<Object>> addToCart(@PathVariable String productId, @PathVariable String pId,
			HttpServletRequest request, Model model) {

		User user = SUPUtil.getUserDetail();
		ResponseObject response = new ResponseObject();
		if (user == null) {
			response.setErrorMessage("You Have to Login First!!");
			return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
		}
		logger.info("User - {}, Role - {} - addToCart ", user.getUsername(), user.getAuthorities());

		if (productId != null) {
			try {
				cartInfoService.saveCustomerCart(productId, pId);
				response.setSuccessMessage("Cart Updated! Item Added In Cart!!");
			} catch (Exception e) {
				response.setErrorMessage("Error processing your request, Please try again later.");
				logger.error("Error adding product in cart: ", e);
				e.printStackTrace();
			}
		} else {
			response.setErrorMessage("Error processing your request, Some Data is Missing, Please try again later.");
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	@RequestMapping(value = "/fetchCartDataHistory", method = RequestMethod.GET)
	public String fetchCartDataHistory(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetchCartDataHistory ", user.getUsername(), user.getAuthorities());
		try {
			CustomerBean customer = customerService.findByMobileNo(user.getUsername());
			if (customer != null) {
				SUPUtil.imageBaseUrl = productSupplierService.getURLBase(request);
				List<CartInfoBean> myCart = cartInfoService.fetchCartByCustomer(customer.getId());
				Cart cart = new Cart();
				Integer p = 0;
				if (myCart != null) {
					cart.setCartBeanList(myCart);
					for (CartInfoBean bean : myCart) {
						if (bean.getTxnStatus().equals("INPROCESS")) {
							p++;
						}
					}
				}
				cart.setProcessQuantity(p);
				cart.setCustomerBean(customer);
				cart.setTotalQuantity((myCart != null && myCart.size() > 0) ? myCart.size() : 0);
				return SUPUtil.getJsonString(cart);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return "";
		}

		return "";
	}

	@RequestMapping(value = "/fetchCartData", method = RequestMethod.GET)
	public String fetchCartData(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetchCartData ", user.getUsername(), user.getAuthorities());
		try {
			CustomerBean customer = customerService.findByMobileNo(user.getUsername());
			if (customer != null) {
				SUPUtil.imageBaseUrl = productSupplierService.getURLBase(request);
				List<CartInfoBean> myCart = cartInfoService.fetchCartByCustomerOnlyInProcess(customer.getId());
				Cart cart = new Cart();
				if (myCart != null) {
					cart.setCartBeanList(myCart);
				}
				cart.setCustomerBean(customer);
				cart.setTotalQuantity((myCart != null && myCart.size() > 0) ? myCart.size() : 0);
				return SUPUtil.getJsonString(cart);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return "";
		}

		return "";
	}

	@RequestMapping(value = "/shoppingCart", method = RequestMethod.GET)
	public ModelAndView shoppingCartHandler(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("mpmart/shoppingCart");
		modelAndView.addObject("user", user);
		return modelAndView;
	}

	@RequestMapping(value = "/shoppingCartHistory", method = RequestMethod.GET)
	public ModelAndView shoppingCartHistoryHandler(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("mpmart/shoppingCartHistory");
		modelAndView.addObject("user", user);
		return modelAndView;
	}

	@RequestMapping(value = "/updateCartQuantity/{cartInfoId}/{qty}/{desciption}", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<Object>> updateCartQuaintityUpdated(@PathVariable String cartInfoId,
			@PathVariable String qty, @PathVariable String desciption, HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying updateCartQuaintity ", user.getUsername(),
				user.getAuthorities());
		return ResponseEntity.ok(ApiResponse.fromResponseObject(
				cartInfoService.updateItemQuantity(cartInfoId, qty, desciption)));
	}

	@RequestMapping(value = "/deleteCartQuantity/{cartInfoId}", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<Object>> deleteCartQuaintityUpdated(@PathVariable String cartInfoId,
			HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying deleteCartQuaintity ", user.getUsername(),
				user.getAuthorities());
		return ResponseEntity.ok(ApiResponse.fromResponseObject(cartInfoService.deleteItemQuantity(cartInfoId)));
	}

	@RequestMapping(value = "/placeOrder/{customerId}", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<Object>> placeOrder(@PathVariable String customerId,
			HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - placeOrder ", user.getUsername(), user.getAuthorities());
		return ResponseEntity.ok(ApiResponse.fromResponseObject(requirementService.placeOrder(customerId, request)));
	}

	@GetMapping(value = "fetchNewArrivalProduct")
	public ResponseEntity<ApiResponse<List<CategoryWiseProductBean>>> fetchNewArrivalProduct(
			HttpServletRequest request) {
		List<CategoryWiseProductBean> list = productSupplierService.getAllNewArrivalProduct(request);
		return ResponseEntity.ok(
				ApiResponse.ok("New arrival products fetched successfully", list != null ? list : List.of()));
	}

	@GetMapping("/fetchOdopData")
	public ResponseEntity<ApiResponse<List<OdopDTO>>> fetchAll() {
		return ResponseEntity.ok(ApiResponse.ok("ODOP data fetched successfully", odopService.getAllOdop()));
	}

	@GetMapping(value = "/fetchOdopData/district", produces = "application/json")
	public ResponseEntity<ApiResponse<OdopDTO>> getDistrictDetails(
			@RequestParam @Size(min = 2, max = 50, message = "Invalid district") @Pattern(regexp = "^[A-Za-z .-]+$", message = "Invalid district") String district) {

		String normalized = district.trim();

		OdopDTO dto = odopService.getByDistrict(normalized);

		if (dto == null) {
			return ResponseEntity.status(HttpStatus.SC_INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "District not found", null));
		}

		return ResponseEntity.ok(new ApiResponse<>(true, "Data fetched successfully", dto));
	}

	/*
	 * @GetMapping("/fetchOdopData/district") public ResponseEntity<?>
	 * getDistrictDetails(@RequestParam String district) { try { OdopDTO dto =
	 * odopService.getByDistrict(district); if (dto == null) {
	 * 
	 * return ResponseEntity.status(HttpStatus.SC_NOT_FOUND).body("District '" +
	 * district + "' not found"); } return ResponseEntity.ok(dto); } catch
	 * (Exception e) {
	 * 
	 * e.printStackTrace(); return
	 * ResponseEntity.status(HttpStatus.SC_INTERNAL_SERVER_ERROR)
	 * .body("An error occurred while fetching data"); } }
	 */

	@PostMapping(value = "/updateOdopData/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<ApiResponse<Object>> updateOdop(@PathVariable Long id, @ModelAttribute OdopDTO dto) {

		try {
			odopService.updateOdop(id, dto);
			return ResponseEntity.ok(ApiResponse.ok("Saved Successfully", null));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.SC_INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail(e.getMessage() != null ? e.getMessage() : "Failed to save ODOP data"));
		}
	}

	// SHG and user Management Report 3(SHG Registartion,onboarding,Performance
	// reports) reports merged to one

	@GetMapping("/SHGUserManagementReport")
	public shgUserReportJson fetchSellerDashboardDetails(HttpServletRequest request,
			@RequestParam(value = "search", required = false) String search,
			@RequestParam(value = "district", required = false) String district,
			@RequestParam(value = "block", required = false) String block,
			@RequestParam(value = "fromDate", required = false) String fromDate,
			@RequestParam(value = "toDate", required = false) String toDate,
			@RequestParam(value = "minLimit", required = false, defaultValue = "0") Integer minLimit,
			@RequestParam(value = "maxLimit", required = false, defaultValue = "100") Integer maxLimit) {

		shgUserReportJson resp = new shgUserReportJson();
		List<shgUserReportDTO> list = new ArrayList<>();

		Pageable pageable = PageRequest.of(0, maxLimit, null);

		int min = (minLimit == null ? 0 : minLimit.intValue());
		int max = (maxLimit == null || maxLimit.intValue() <= 0) ? 100 : maxLimit.intValue();

		Map<String, String> filterMap = new HashMap<>();

		if (search != null && !search.trim().isEmpty()) {
			filterMap.put("searchBoxVal", search.trim());
		}

		if (district != null && !district.trim().isEmpty()) {
			filterMap.put("district", district.trim());
		}

		if (block != null && !block.trim().isEmpty()) {
			filterMap.put("block", block.trim());
		}

		if (fromDate != null && !fromDate.trim().isEmpty() && toDate != null && !toDate.trim().isEmpty()) {

			filterMap.put("fromDate", fromDate.trim());
			filterMap.put("toDate", toDate.trim());
		}

		list.addAll(productSupplierService.fetchshgUserReportData(min, max, pageable, filterMap, request));

		int totalRecords = productSupplierService.fetchshgUserReportDataCount(min, max, pageable, filterMap, request);

		resp.setAaData(list);
		resp.setITotalDisplayRecords(list.size() < max ? totalRecords : (min + max));
		resp.setITotalRecords(totalRecords);
		return resp;
	}

	// Order Customer Report
	// Order summery,order fullfillment ,cancel,return orders merged to 1 report

	@GetMapping("/fetchOrderReportDetails")
	public OrderCustomerReportJson fetchOrderReportDetails(HttpServletRequest request,
			@RequestParam(value = "search", required = false) String search,
			@RequestParam(value = "fromDate", required = false) String fromDate,
			@RequestParam(value = "toDate", required = false) String toDate,
			@RequestParam(value = "minLimit", required = false, defaultValue = "0") Integer minLimit,
			@RequestParam(value = "maxLimit", required = false, defaultValue = "100") Integer maxLimit) {

		OrderCustomerReportJson resp = new OrderCustomerReportJson();
		List<OrderCustomerReportDTO> list = new ArrayList<>();
		Pageable pageable = PageRequest.of(0, maxLimit, null);

		int min = minLimit != null ? minLimit : 0;
		int max = maxLimit != null && maxLimit > 0 ? maxLimit : 100;

		Map<String, String> filterMap = new HashMap<>();

		if (search != null && !search.trim().isEmpty()) {
			filterMap.put("searchBoxVal", search.trim());
		}

		if (fromDate != null && !fromDate.trim().isEmpty() && toDate != null && !toDate.trim().isEmpty()) {
			filterMap.put("fromDate", fromDate.trim());
			filterMap.put("toDate", toDate.trim());
		}

		list.addAll(customerService.fetchOrderReportData(min, max, pageable, filterMap, request));

		int totalRecords = customerService.fetchOrderReportDataCount(min, max, pageable, filterMap, request);

		resp.setAaData(list);
		resp.setITotalDisplayRecords(list.size() < max ? totalRecords : (min + max));
		resp.setITotalRecords(totalRecords);

		return resp;
	}

	// customer purchase Report

	@GetMapping("/fetchCustomerOrderDetailsReport")
	public OrderCustomerReportJson fetchCustomerOrderDetailsReport(HttpServletRequest request,
			@RequestParam(value = "search", required = false) String search,
			@RequestParam(value = "fromDate", required = false) String fromDate,
			@RequestParam(value = "toDate", required = false) String toDate,
			@RequestParam(value = "minLimit", required = false, defaultValue = "0") Integer minLimit,
			@RequestParam(value = "maxLimit", required = false, defaultValue = "100") Integer maxLimit) {

		OrderCustomerReportJson resp = new OrderCustomerReportJson();
		List<OrderCustomerReportDTO> list = new ArrayList<>();
		Pageable pageable = PageRequest.of(0, maxLimit, null);
		int min = minLimit != null ? minLimit : 0;
		int max = maxLimit != null && maxLimit > 0 ? maxLimit : 100;

		Map<String, String> filterMap = new HashMap<>();

		if (search != null && !search.trim().isEmpty()) {
			filterMap.put("searchBoxVal", search.trim());
		}

		if (fromDate != null && !fromDate.trim().isEmpty() && toDate != null && !toDate.trim().isEmpty()) {
			filterMap.put("fromDate", fromDate.trim());
			filterMap.put("toDate", toDate.trim());
		}

		// ---------------- SERVICE CALL ----------------
		list.addAll(customerService.fetchCustomerOrderReport(min, max, pageable, filterMap, request));

		int totalRecords = customerService.fetchCustomerOrderReportCount(min, max, pageable, filterMap, request);

		resp.setAaData(list);
		resp.setITotalDisplayRecords(list.size() < max ? totalRecords : (min + max));
		resp.setITotalRecords(totalRecords);

		return resp;
	}

	// product&Catelog Reports

	@GetMapping("/ProductSupplierReport")
	public ProductCatlogReportJson fetchProductSupplierReport(HttpServletRequest request,
			@RequestParam(value = "search", required = false) String search,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "district", required = false) String district,
			@RequestParam(value = "fromDate", required = false) String fromDate,
			@RequestParam(value = "toDate", required = false) String toDate,
			@RequestParam(value = "minLimit", required = false, defaultValue = "0") Integer minLimit,
			@RequestParam(value = "maxLimit", required = false, defaultValue = "100") Integer maxLimit) {

		ProductCatlogReportJson resp = new ProductCatlogReportJson();
		List<ProductCatlogReportDTO> list = new ArrayList<>();
		Pageable pageable = PageRequest.of(0, maxLimit, null);
		int min = minLimit != null ? minLimit : 0;
		int max = maxLimit != null && maxLimit > 0 ? maxLimit : 100;

		Map<String, String> filterMap = new HashMap<>();

		if (search != null && !search.trim().isEmpty())
			filterMap.put("searchBoxVal", search.trim());
		if (status != null && !status.trim().isEmpty())
			filterMap.put("status", status.trim());
		if (district != null && !district.trim().isEmpty())
			filterMap.put("district", district.trim());
		if (fromDate != null && !fromDate.trim().isEmpty() && toDate != null && !toDate.trim().isEmpty()) {
			filterMap.put("fromDate", fromDate.trim());
			filterMap.put("toDate", toDate.trim());
		}

		list.addAll(productSupplierService.fetchProductSupplierReportData(min, max, pageable, filterMap, request));
		int totalRecords = productSupplierService.fetchProductSupplierReportDataCount(min, max, pageable, filterMap,
				request);

		resp.setAaData(list);
		resp.setITotalDisplayRecords(list.size() < max ? totalRecords : (min + max));
		resp.setITotalRecords(totalRecords);

		return resp;
	}

	// new
	@GetMapping({ "/fetchSHGproductdetails", "/fetchSHGProductDetails" })
	public ResponseEntity<ApiResponse<PageData<SHGProductDetailDTO>>> fetchSHGProductDetails(
			HttpServletRequest request,
			@RequestParam(value = "category", required = false) String categoryCsv,
			@RequestParam(value = "search", required = false) String search,
			@RequestParam(value = "shg", required = false) String shg,
			@RequestParam(value = "district", required = false) String district,
			@RequestParam(value = "minLimit", required = false, defaultValue = "0") Integer minLimit,
			@RequestParam(value = "maxLimit", required = false, defaultValue = "100") Integer maxLimit) {

		List<SHGProductDetailDTO> list = new ArrayList<SHGProductDetailDTO>();

		Pageable pageable = PageRequest.of(0, maxLimit);

		int min = (minLimit == null ? 0 : minLimit.intValue());
		int max = (maxLimit == null || maxLimit.intValue() <= 0) ? 100 : maxLimit.intValue();

		Map<String, String> filterMap = new HashMap<String, String>();

		if (search != null && !search.trim().isEmpty()) {
			filterMap.put("searchBoxVal", search.trim());
		}

		if (district != null && !district.trim().isEmpty()) {
			filterMap.put("district", district.trim());
		}
		if (shg != null && !shg.trim().isEmpty()) {
			filterMap.put("shg", shg.trim());
		}
		String categoryCsvParam = (categoryCsv != null ? categoryCsv.trim() : null);

		if (categoryCsvParam != null && !categoryCsvParam.isEmpty()) {
			filterMap.put("categoryCsv", categoryCsvParam);
		}

		list.addAll(productSupplierService.fetchSupplierProductsDetailed(min, max, pageable, filterMap, request));

		int totalRecords = productSupplierService.fetchSupplierProductsDetailedCount(min, max, pageable, filterMap,
				request);

		int page = max > 0 ? min / max : 0;
		return ResponseEntity.ok(ApiResponse.ok("SHG product details fetched successfully",
				PageData.of(list, totalRecords, page, max)));
	}

	@GetMapping("/fetchSHGProductDetailById/{pmsId}")
	public ResponseEntity<ApiResponse<SHGProductDetailDTO>> fetchSHGProductDetailById(
	        @PathVariable Long pmsId) {

	    if (pmsId == null || pmsId <= 0) {
	        return ResponseEntity.badRequest().body(ApiResponse.fail("Invalid PMS ID"));
	    }

	    SHGProductDetailDTO product =
	            productSupplierService.fetchSupplierProductDetailByPmsId(pmsId);

	    if (product == null) {
	        return ResponseEntity.status(HttpStatus.SC_NOT_FOUND)
	                .body(ApiResponse.fail("Product details not found for PMS ID: " + pmsId));
	    }

	    return ResponseEntity.ok(ApiResponse.ok("Product details fetched successfully", product));
	}
	 @GetMapping(value = "/fetchCategoryWiseInventoryProducts.do/{categoryId}", produces = "application/json")
	    public ResponseEntity<ApiResponse<CategoryWiseInventoryProductsDto>> fetchCategoryWiseInventoryProductsDo(
	            @PathVariable @Min(1) Long categoryId,
	            @RequestParam(required = false) String subCategoryIds,
	            @RequestParam(required = false) String productMasterIds,
	            @RequestParam(defaultValue = "0") @Min(0) Integer page,
	            @RequestParam(defaultValue = "500") @Min(1) @Max(500) Integer size
	    ) {

	        List<Long> subIds = parseCsvLongs(subCategoryIds, "subCategoryIds", 200);
	        List<Long> pmIds  = parseCsvLongs(productMasterIds, "productMasterIds", 500);

	        CategoryWiseInventoryProductsDto dto =
	        		productMasterService.getInventoryProductsOfCategory(categoryId, subIds, pmIds, page, size);
	        return ResponseEntity.ok(ApiResponse.ok("Products fetched successfully", dto));
	    }

	    private List<Long> parseCsvLongs(String csv, String paramName, int maxItems) {
	        List<Long> out = new ArrayList<>();
	        if (csv == null) return out;

	        String trimmed = csv.trim();
	        if (trimmed.isEmpty()) return out;

	        // length guard (scanner payloads / huge strings)
	        if (trimmed.length() > 2000) {
	            throw new BadRequestException("Invalid " + paramName);
	        }

	        // allow ONLY digits and commas: "1,2,3"
	        if (!trimmed.matches("^\\d+(,\\d+)*$")) {
	            throw new BadRequestException("Invalid " + paramName);
	        }

	        String[] arr = trimmed.split(",");
	        if (arr.length > maxItems) {
	            throw new BadRequestException("Too many values in " + paramName);
	        }

	        for (String s : arr) {
	            out.add(Long.parseLong(s));
	        }
	        return out;
	    }

	private List<Long> parseSubCategoryIds(String subCategoryIds) {
		List<Long> subIds = new ArrayList<>();

		if (subCategoryIds == null)
			return subIds;

		String trimmed = subCategoryIds.trim();
		if (trimmed.isEmpty())
			return subIds;
		if (!trimmed.matches("^\\d+(,\\d+)*$")) {
			throw new BadRequestException("Invalid subCategoryIds");
		}

		String[] arr = trimmed.split(",");
		for (String s : arr) {
			subIds.add(Long.parseLong(s));
		}

		return subIds;
	}
	/*
	 * @GetMapping(value = "/fetchCategoryWiseInventoryProducts.do/{categoryId}",
	 * produces = "application/json") public CategoryWiseInventoryProductsDto
	 * fetchCategoryWiseInventoryProductsDo(
	 * 
	 * @PathVariable Long categoryId,
	 * 
	 * @RequestParam(required = false) String subCategoryIds, // "1,2,3"
	 * 
	 * @RequestParam(defaultValue = "0") int page,
	 * 
	 * @RequestParam(defaultValue = "500") int size ) { List<Long> subIds = new
	 * ArrayList<Long>();
	 * 
	 * if (subCategoryIds != null && !subCategoryIds.trim().isEmpty()) { String[]
	 * arr = subCategoryIds.split(","); for (int i = 0; i < arr.length; i++) {
	 * String s = arr[i]; if (s != null && !s.trim().isEmpty()) {
	 * subIds.add(Long.parseLong(s.trim())); } } }
	 * 
	 * return productMasterService.getInventoryProductsOfCategory(categoryId,
	 * subIds, page, size); }
	 */

	private Long toLongOrNull(Object val) {
		if (val == null)
			return null;
		String s = String.valueOf(val).trim();
		if (s.isEmpty())
			return null;
		try {
			return Long.valueOf(s);
		} catch (NumberFormatException e) {
			return null;
		}
	}

}
