package com.mapit.sup.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.bean.RoleBean;
import com.mapit.sup.bean.UserBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.entity.Role;
import com.mapit.sup.entity.Users;
import com.mapit.sup.json.UserJson;
import com.mapit.sup.service.AdminService;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.SHGService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.dto.AdminDashboardResponseDto;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.CategorySalesDTO;
import com.mapit.sup.trade.dto.ConversionDTO;
import com.mapit.sup.trade.dto.DistrictProductCountDto;
import com.mapit.sup.trade.dto.OrderDetailDTO;
import com.mapit.sup.trade.dto.ShgActivityReport;
import com.mapit.sup.trade.dto.ShgDashboardSummaryCountsDto;
import com.mapit.sup.trade.dto.ShgDashboardSummaryDto;
import com.mapit.sup.trade.dto.ShgProductSaleDto;
import com.mapit.sup.trade.dto.WarehouseSaleReportDto;
import com.mapit.sup.trade.repository.WarehouseRepository;
import com.mapit.sup.trade.service.OrderService;
import com.mapit.sup.trade.service.ProductMasterService;
import com.mapit.sup.trade.service.SaleService;
import com.mapit.sup.trade.service.WarehouseService;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@RestController
@RequestMapping("/admin1/*")
public class AdminController {

	public static final Logger logger = LoggerFactory.getLogger(AdminController.class);

	@Autowired
	private UserService userService;
	
	@Autowired
	private OrderService orderService;
	@Autowired
	WarehouseService warehouseService;
	
	@Autowired
    private WarehouseRepository warehouseRepository;
	
	@Autowired
	private SHGService shgReportService;
	
    @Autowired
    AdminService adminService;
    
    @Autowired
	private SaleService saleService;
    
    @Autowired
	private SHGService sHGService;
    
    @Autowired
	ProductMasterService productMasterService;
    

	@Value("${applicationDeploymentServerName}")
	private String applicationDeploymentServerName;

	

	@Autowired
	private CommonService commonService;
	

	public String getApplicationDeploymentServerName() {
		return applicationDeploymentServerName;
	}

	public void setApplicationDeploymentServerName(String applicationDeploymentServerName) {
		this.applicationDeploymentServerName = applicationDeploymentServerName;
	}

	
	@RequestMapping(value = "/home", method = RequestMethod.GET)
	public ModelAndView viewHome(HttpServletRequest request, Model model) {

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

		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("admin/adminHomehhh");

		if (user != null) {
			logger.info("User - {}, Role - {} - Displaying home page", user.getUsername(), user.getAuthorities());
			Users userEntity = userService.findByUserName(user.getUsername());
			modelAndView.addObject("loggedInUserName", userEntity.getUsername());
			if (userEntity.getUsername().contains("helpline"))
				modelAndView.addObject("isHelpline", true);
			else
				modelAndView.addObject("isHelpline", false);
			String roleName = "";
			Set<Role> roles = userEntity.getRoles();
			if (roles != null && !roles.isEmpty()) {
				List<Role> roleList = new ArrayList<Role>(roles);
				roleName = roleList.get(0).getRoleName();
			}
			modelAndView.addObject("roleName", roleName);
		}
		return modelAndView;
	}

	@RequestMapping(value = "/dashboard", method = RequestMethod.GET)
	public ModelAndView viewDashboard(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying dashboard", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("admin/dashboard");
		return modelAndView;

	}

	@RequestMapping(value = "/welcome", method = RequestMethod.GET)
	public ModelAndView viewWelcome(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying dashboard", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("admin/dashboard");
		return modelAndView;

	}
/*

	@RequestMapping(value = "/", method = RequestMethod.GET)
	public ModelAndView indexLanding() {
		ModelAndView modelAndView = new ModelAndView("index");
		return modelAndView;
	} 

	@RequestMapping(value = "/index", method = RequestMethod.GET)
	public ModelAndView index() {
		ModelAndView modelAndView = new ModelAndView("index");
		return modelAndView;
		
	}
	*/

	@RequestMapping(value = "/manageusers", method = RequestMethod.GET)
	public ModelAndView manageUsersView(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Manage Users page", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("admin/manageUsers");
		return modelAndView;
	}

	@RequestMapping(value = "/fetchUserList", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
	public ResponseEntity<ApiResponse<com.mapit.sup.trade.dto.PageData<UserBean>>> fetchUserList(
			HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Fetching User List", user.getUsername(), user.getAuthorities());
		String searchBoxVal = request.getParameter("searchBoxVal");
//		System.err.println(searchBoxVal);
		/* String roleCode = request.getParameter("roleCode"); */
		String status = request.getParameter("status");
		String username = request.getParameter("username");

		String emailId = request.getParameter("emailId");
		String sSortCol = request.getParameter("iSortCol_0");
		String sSortDir = request.getParameter("sSortDir_0");
		String sColName = request.getParameter("mDataProp_" + sSortCol);

		// Fetch the page number from client
		Integer pageNumber = 0;

		/*
		 * // Fetch search parameter String searchParameter =
		 * request.getParameter("sSearch");
		 */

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
			sort =  Sort.by(Direction.DESC, "id"); // default sorting
		}

		Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);

		UserJson userJson = adminService.getAllUsers(pageable, searchBoxVal, status, username, emailId);
		List<UserBean> rows = userJson != null && userJson.getAaData() != null ? userJson.getAaData() : List.of();
		long total = userJson != null
				? (userJson.getiTotalDisplayRecords() > 0 ? userJson.getiTotalDisplayRecords()
						: userJson.getiTotalRecords())
				: 0L;
		return ResponseEntity.ok(ApiResponse.ok("Users fetched successfully",
				com.mapit.sup.trade.dto.PageData.of(rows, total, pageNumber, pageDisplayLength)));
	}

	@RequestMapping(value = "/addUserForm", method = RequestMethod.GET)
	public ModelAndView viewAddUserForm(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Add User Form", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("admin/addUserForm");
		return modelAndView;
	}

	@RequestMapping(value = "fetchRoles", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<List<RoleBean>>> fetchRoles(HttpServletRequest request) {
		List<RoleBean> roles = adminService.fetchRoles();
		return ResponseEntity.ok(ApiResponse.ok("Roles fetched successfully",
				roles != null ? roles : List.of()));
	}

	@RequestMapping(value = "/addUser", method = RequestMethod.POST)
	public ResponseEntity<ApiResponse<Object>> addUser(@RequestBody UserBean userBean, HttpServletRequest request)
			throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Adding User data", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();

		String errorMsg = adminService.addUser(userBean);
		if (errorMsg != null) {
			response.setErrorMessage(errorMsg);
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
		} else {
			response.setSuccessMessage("User added successfully!");
			logger.info("User - {}, Role - {} - User added successfully!", user.getUsername(), user.getAuthorities());
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	@RequestMapping(value = "/editUserForm/{id}", method = RequestMethod.GET)
	public ModelAndView viewEditUserForm(@PathVariable String id, HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Edit User Form", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("admin/editUserForm");
		modelAndView.addObject("loggedInUserName", user.getUsername());
		return modelAndView;
	}

	@RequestMapping(value = "fetchUserDetails/{id}", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<UserBean>> fetchUserDetails(@PathVariable String id,
			HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Fetching User data", user.getUsername(), user.getAuthorities());
		UserBean bean = adminService.fetchUserDetails(Long.parseLong(SUPUtil.decryptParam(id)));
		if (bean == null) {
			return ResponseEntity.ok(ApiResponse.fail("User not found"));
		}
		return ResponseEntity.ok(ApiResponse.ok("User details fetched successfully", bean));
	}

	@RequestMapping(value = "/editUser", method = RequestMethod.POST)
	public ResponseEntity<ApiResponse<Object>> editUser(@RequestBody UserBean userBean, HttpServletRequest request)
			throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Updating User data", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();

		String contextPath = "";
		if (!StringUtils.isEmpty(request.getContextPath())) {
			contextPath = request.getContextPath();
		}

		String websiteURL = request.getScheme() + "://" + getApplicationDeploymentServerName() + ":"
				+ request.getServerPort() + contextPath;

		String errorMsg = adminService.editUser(userBean, websiteURL);

		if (errorMsg != null) {
			response.setErrorMessage(errorMsg);
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
		} else {
			response.setSuccessMessage("User updated successfully!");
			logger.info("User - {}, Role - {} - User updated successfully!", user.getUsername(), user.getAuthorities());
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	@RequestMapping(value = "/deleteUser/{id}", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<Object>> deleteUser(@PathVariable Long id, HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Deleting User", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();

		String errorMsg = adminService.deleteUser(id);

		if (errorMsg != null) {
			response.setErrorMessage(errorMsg);
			logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
		} else {
			response.setSuccessMessage("User deleted successfully!");
			logger.info("User - {}, Role - {} - User deleted successfully!", user.getUsername(), user.getAuthorities());
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	
	@RequestMapping(value = "registerExistingAccount", method = RequestMethod.GET)
	public ModelAndView viewExistingAccountRegistrationForm(HttpServletRequest request, Model model,
			HttpServletResponse response) {

		logger.info("Displaying Existing Account Registration Form");

		// Cache Control
		String headerValue = CacheControl.maxAge(10, TimeUnit.SECONDS).getHeaderValue();
		response.addHeader("Cache-Control", headerValue);

		ModelAndView modelAndView = new ModelAndView("registerExistingAccount");
		return modelAndView;
	}
//****************************dashboard data*****************************************************
	// ==========================================================
	
	
	private String buildCompQuery(HttpServletRequest request) {

	    User user = SUPUtil.getUserDetail();
	    if (user == null) return "";

	    ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
	    String role = userProfileBean.getUser().getRole().getRoleCode();
	    logger.info("user role is: {}" ,role);
	    Long warehouseId = warehouseRepository.findWarehouseIdbyOfficeId(userProfileBean.getOffice().getOfficeId());
	    logger.info("Warehouse id is: {}" ,warehouseId);
	    DemographyBean parentDemography = CommonData.getInstance().demography
	            .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());

	    if (parentDemography == null) return "";

	    Long demoId = parentDemography.getDemoGraphyId();
	    Long demoTypeId = parentDemography.getDemographyTypeBean().getDemograpgyTypeId();
	    //***********************************
        if(role.contains(Constants.ROLE_WAREHOUSE)) {
        	
        	
     	    return "AND o.warehouse_id = " + warehouseId;
        }
        else {
        //********************************************
	    if (demoTypeId == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
	        return " AND d.demographyid = " + demoId;
	    }
	    logger.info("DemoTypeId: {}", demoTypeId);
	    logger.info("DemoId: {}", demoId);
	    if (demoTypeId == Constants.DEMOGRAPHY_TYPEID_BLOCK) {
	        return " AND dm.demographyid = " + demoId;
	    }
	    return "";
	}
	}

	@GetMapping("/admin_dashboard")
	public ResponseEntity<ApiResponse<AdminDashboardResponseDto>> dashboard(HttpServletRequest request) {

	    User user = SUPUtil.getUserDetail();
	    if (user == null) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	        		.body(ApiResponse.fail("Unauthorized"));
	    }

	    String compQuery = buildCompQuery(request);

	    ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
	    String role = userProfileBean.getUser().getRole().getRoleCode();

	    logger.info("Dashboard compQuery: {}", compQuery);

	    if ((role.contains(Constants.ROLE_DEPARTMENT)) || (role.contains(Constants.ROLE_WAREHOUSE))
	    		|| (role.contains(Constants.ROLE_ADMIN))) {
	        AdminDashboardResponseDto response = getFullDashboardStats(compQuery, request);
	        return ResponseEntity.ok(ApiResponse.ok("Dashboard fetched successfully", response));
	    }

	    if (role.contains(Constants.ROLE_SHG)) {
	        return ResponseEntity.status(HttpStatus.FORBIDDEN)
	        		.body(ApiResponse.fail("You are not allowed to view dashboard data"));
	    }

	    return ResponseEntity.status(HttpStatus.FORBIDDEN)
	    		.body(ApiResponse.fail("Role not recognized"));
	}

	
	public AdminDashboardResponseDto getFullDashboardStats(String compQuery,HttpServletRequest request) {
		
		 User user = SUPUtil.getUserDetail();
		
		 ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);

		    DemographyBean parentDemography = CommonData.getInstance().demography
		            .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		    
		    String userType = "State"; // default
		    Long demoId = null;
		    if (parentDemography != null) {
		        demoId = parentDemography.getDemoGraphyId();
		        Long demoTypeId = parentDemography.getDemographyTypeBean().getDemograpgyTypeId();

		        if (demoTypeId == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
		            userType = "District";
		        } else if (demoTypeId == Constants.DEMOGRAPHY_TYPEID_BLOCK) {
		            userType = "Block";
		        }
		    }

	    final Long CONFIRMED_ORDER_STATUS_ID1 = 2L;
	    final Long CONFIRMED_ORDER_STATUS_ID2 = 6L;

	    List<CategorySalesDTO> topNCategories = saleService.getTopNCategories(compQuery);
	    List<ConversionDTO> conversionStats = orderService.getConversionStats(compQuery);
//	    long totalShgCount = sHGService.getTotalShgCount();
	    long totalShgCount = sHGService.getTotalShgCount(userType, demoId);
	    BigDecimal totalSale = orderService.getTotalSaleAmount(CONFIRMED_ORDER_STATUS_ID1,CONFIRMED_ORDER_STATUS_ID2, compQuery);
	    List<DistrictProductCountDto> districtCounts = productMasterService.getDistrictWiseProductCounts(userType, demoId);

	    HashMap<String, Long> conversionMap = new HashMap<>();
	    for (ConversionDTO dto : conversionStats) {
	        conversionMap.put(dto.getStatusName(), dto.getTotalCount());
	    }

	    AdminDashboardResponseDto response = new AdminDashboardResponseDto();
	    response.setTopCategories(topNCategories);
	    response.setConversionStats(conversionMap);
	    response.setTotalShg(totalShgCount);
	    response.setTotalSaleAmount(totalSale);
	    response.setDistrictProductCounts(districtCounts);

	    return response;
	}


	@GetMapping("/totalUsers")
	public ResponseEntity<ApiResponse<Long>> gettotalUsers() {
	    try {
	        Long countTotalActiveUsers = userService.countTotalActiveUsers();
	        return ResponseEntity.ok(ApiResponse.ok("Total users fetched successfully", countTotalActiveUsers));
	    } catch (Exception ex) {
	        throw new RuntimeException("Error fetching total user count.", ex);
	    }
	}

	@GetMapping("/viewconfirmed")
	public ResponseEntity<ApiResponse<List<OrderDetailDTO>>> getTotalOrders(HttpServletRequest request) {
	    String compQuery = buildCompQuery(request);
	    return ResponseEntity.ok(ApiResponse.ok("Confirmed orders fetched successfully",
	    		orderService.getTotalOrders(compQuery)));
	}

	@GetMapping("/viewcancelled")
	public ResponseEntity<ApiResponse<List<OrderDetailDTO>>> getCancelledOrders(HttpServletRequest request) {
	    String compQuery = buildCompQuery(request);
	    return ResponseEntity.ok(ApiResponse.ok("Cancelled orders fetched successfully",
	    		orderService.getCancelledOrders(compQuery)));
	}

	@GetMapping("/viewreturned")
	public ResponseEntity<ApiResponse<List<OrderDetailDTO>>> getReturnedOrders(HttpServletRequest request) {
	    String compQuery = buildCompQuery(request);
	    return ResponseEntity.ok(ApiResponse.ok("Returned orders fetched successfully",
	    		orderService.getReturnedOrders(compQuery)));
	}

	//*************************************warehouse***************************************

	// ===================================shg/warehouse dashboard==========================

	@GetMapping("/shg/activity")
	public ResponseEntity<ApiResponse<ShgActivityReport>> getShgActivityReport() {
		ShgActivityReport report = shgReportService.getShgOnboardingAndActivityReport();
		return ResponseEntity.ok(ApiResponse.ok("SHG activity report fetched successfully", report));
	}

	// ========================Distict/block filter===================
	// localhost:8080/aajiveekamart/admin1/activity_filter?districtId=45&blockId=247
	@GetMapping("/shg/activity_filter")
	public ResponseEntity<ApiResponse<ShgActivityReport>> getShgActivityReport(
			@RequestParam(name = "districtId", required = false) Long districtId,
			@RequestParam(name = "blockId", required = false) Long blockId) {
		ShgActivityReport report = shgReportService.getShgOnboardingAndActivityReport(districtId, blockId);

		return ResponseEntity.ok(ApiResponse.ok("SHG activity report fetched successfully", report));
	}

	// ======================Warehouse-wiseSaleReport======================================
	//@GetMapping("/shg/sales_report")
	@GetMapping("/warehouse/sales_report")
	public ResponseEntity<ApiResponse<List<WarehouseSaleReportDto>>> getWarehouseSales() {
		List<WarehouseSaleReportDto> report = warehouseService.getWarehouseWiseSaleReport();
		return ResponseEntity.ok(ApiResponse.ok("Warehouse sales report fetched successfully", report));
	}

	// ==============SHG-wise Product Sale
	// Report===================================================
	@GetMapping("/shg/sales_product_report")
	public ResponseEntity<ApiResponse<List<ShgProductSaleDto>>> getShgProductSales() {
		List<ShgProductSaleDto> report = shgReportService.getShgWiseProductSaleReport();
		return ResponseEntity.ok(ApiResponse.ok("SHG product sales fetched successfully", report));
	}

	// =========================Dashboard API Development===Create combined
	// localhost:8080/aajiveekamart/admin1/summary
	// l============Total sale,Active  SHGs,Total products,Category distribution====
	@GetMapping("/shg/summary")
	public ResponseEntity<ApiResponse<ShgDashboardSummaryDto>> getDashboardSummary() {

		ShgDashboardSummaryDto summary = null;

		try {
			summary = sHGService.getCombinedDashboardSummary();
		} catch (Exception e) {

			e.printStackTrace();

			summary = new ShgDashboardSummaryDto();
		}

		return ResponseEntity.ok(ApiResponse.ok("SHG summary fetched successfully", summary));
	}

	@GetMapping("/shg/counts-with-sale")
	public ResponseEntity<ApiResponse<ShgDashboardSummaryCountsDto>> getShgDashboardCounts() {

		ShgDashboardSummaryCountsDto counts = orderService.getShgSpecificDashboardCounts();

		return ResponseEntity.ok(ApiResponse.ok("SHG counts fetched successfully", counts));
	}
	
	
	
//	==============================shgdata=======================================
	
	
	@GetMapping("/shg/dashboard")
	public ResponseEntity<ApiResponse<AdminDashboardResponseDto>> shgdashboard() {
		AdminDashboardResponseDto response = getFullShgDashboardStats();
		return ResponseEntity.ok(ApiResponse.ok("SHG dashboard fetched successfully", response));
	}

	public AdminDashboardResponseDto getFullShgDashboardStats() {
		//final Long CONFIRMED_ORDER_STATUS_ID = 2L;
		final Long SHGCODE =getUserails();
		System.out.println("SHGCODE............!  "+SHGCODE);
		 HashMap<String, Long> hashMap = new HashMap<>();
//		 BigDecimal totalSale = orderService.getSHGTotalSaleAmount(CONFIRMED_ORDER_STATUS_ID,SHGCODE);
		 BigDecimal totalSale = orderService.getSHGTotalSaleAmount(SHGCODE);
		 List<ConversionDTO> conversionStats = orderService.getSHGConversionStats(SHGCODE);
		List<CategorySalesDTO> topNCategories = saleService.getSHGTopNCategories(SHGCODE);
		
		long totalShgCount =0;// sHGService.getTotalShgCount();
		
		List<DistrictProductCountDto> districtCounts = productMasterService.getSHGDistrictWiseProductCounts(SHGCODE);

		
		for (ConversionDTO dto : conversionStats) {
		    // 3. Get the key and value from the DTO
		    String key = dto.getStatusName();
		    Long value = dto.getTotalCount();
		    
		    // 4. Put the key and value pair into the HashMap
		    hashMap.put(key, value);
		}
	       
		AdminDashboardResponseDto response = new AdminDashboardResponseDto();
		
		response.setTotalSaleAmount(totalSale);
		response.setConversionStats(hashMap);
		response.setTopCategories(topNCategories);
		response.setTotalShg(totalShgCount);
		
		response.setDistrictProductCounts(districtCounts);
		return response;
	}
	
	// Endpoint for Cancelled Orders (Status 2)
	@GetMapping("/shg/viewconfirmed")
	public ResponseEntity<ApiResponse<List<OrderDetailDTO>>> getShgTotalOrders() {
		final Long SHGCODE =getUserails();
		
		List<OrderDetailDTO> details = orderService.getShgTotalOrders(SHGCODE);
		return ResponseEntity.ok(ApiResponse.ok("SHG confirmed orders fetched successfully", details));
	}

	// Endpoint for Cancelled Orders (Status 6)

	@GetMapping("/shg/viewcancelled")
	public ResponseEntity<ApiResponse<List<OrderDetailDTO>>> getShgCancelledOrders() {
		final Long SHGCODE =getUserails();
		List<OrderDetailDTO> details = orderService.getShgCancelledOrders(SHGCODE);
		return ResponseEntity.ok(ApiResponse.ok("SHG cancelled orders fetched successfully", details));
	}

	// Endpoint for Returned Orders (Status 8)

	@GetMapping("/shg/viewreturned")
	public ResponseEntity<ApiResponse<List<OrderDetailDTO>>> getShgReturnedOrders() {
		
		 
		final Long SHGCODE =getUserails();
		List<OrderDetailDTO> details = orderService.getShgReturnedOrders(SHGCODE);
		return ResponseEntity.ok(ApiResponse.ok("SHG returned orders fetched successfully", details));
	}
	
	
	@GetMapping("/getusers")
	public ResponseEntity<ApiResponse<Long>> getUsers() {

	    long username = getUserails(); // SHG116420

	    
	    return ResponseEntity.ok(ApiResponse.ok("User id fetched successfully", username));
	}


	
	private long getUserails() {
	    String username = "";
	    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	    Object principal = authentication.getPrincipal();

	    if (principal instanceof UserDetails) {
	        username = ((UserDetails) principal).getUsername();
	        System.out.println("Username: " + username);
	    }

	    // Remove all non-digits
	    String numberOnly = username.replaceAll("\\D+", "");

	    // Check if numberOnly is empty
	    if (numberOnly.isEmpty()) {
	        System.out.println("No numeric value found in username!");
	        return 0L; 
	    }

	    long SHGCODE = Long.parseLong(numberOnly);
	    System.out.println("Final SHGCODE = " + SHGCODE);

	    return SHGCODE;
	}

//*************************************************************************************************
	
}
