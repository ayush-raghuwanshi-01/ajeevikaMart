package com.mapit.sup.trade.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import jakarta.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.security.core.userdetails.User;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.entity.Role;
import com.mapit.sup.entity.Users;
import com.mapit.sup.json.Unitjson;
import com.mapit.sup.service.AdminService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.bean.CategoryBean;
import com.mapit.sup.trade.bean.ListBean;
import com.mapit.sup.trade.bean.UnitBean;
import com.mapit.sup.trade.service.CategoryService;
import com.mapit.sup.trade.service.MasterService;
import com.mapit.sup.util.SUPUtil;


@RestController
@RequestMapping("/admin/*")
public class MasterController {

	public static final Logger logger = LoggerFactory.getLogger(MasterController.class);

	@Autowired
	private UserService userService;
	
	@Autowired
	AdminService adminService;

	@Autowired
	MasterService masterService;	
	
	@Autowired
	private CategoryService categoryService;
	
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
		ModelAndView modelAndView = new ModelAndView("admin/adminHome");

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

	/*
	 * @RequestMapping(value = "/manageCategory", method = RequestMethod.GET) public
	 * ModelAndView manageCategory(HttpServletRequest request, Model model) { user =
	 * SUPUtil.getUserDetail(); ModelAndView modelAndView = new
	 * ModelAndView("trade/manageCategory"); return modelAndView; }
	 */
	
	
	@GetMapping(value = "fetchParentCategories")
	public List<CategoryBean> fetchParentCategories(HttpServletRequest request) {
		return categoryService.fetchParentCategories();
	}
	
	@RequestMapping(value = "/addCategory", method = RequestMethod.GET)
	public ModelAndView addCategory(HttpServletRequest request, Model model) {
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("trade/addCategoryForm");
		return modelAndView;
	}
	
	@RequestMapping(value = "/saveCategory", method = RequestMethod.POST)
	public ResponseObject saveCategory( CategoryBean assetBean, HttpServletRequest request) throws Exception {
		User user = SUPUtil.getUserDetail();
		ResponseObject response = null;
		response = categoryService.addCategory(request, assetBean);
		if (response != null) {
			response.setSuccessMessage("Category saved successfully!");
		} else {
			response = new ResponseObject();
			response.setSuccessMessage("Error in save category!");
		}
		return response;
	}
	
	@GetMapping(value = "/fetchcategoryList", produces = "application/json;charset=UTF-8")
	public String fetchUserList(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		String searchBoxVal = request.getParameter("searchBoxVal");
		String status = request.getParameter("status");
		String parentId = request.getParameter("emailId");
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
				sort =  Sort.by(Direction.ASC, sColName);
			} else {
				sort =  Sort.by(Direction.DESC, sColName);
			}
		} else {
			sort = Sort.by(Direction.DESC, "modifiedDate");// default sorting
		}
		Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
		ListBean listBean = categoryService.getAllCategories(pageable, searchBoxVal, status);
		return new Gson().toJson(listBean);
	}

	@RequestMapping(value = "/manageUnit", method = RequestMethod.GET)
	public ModelAndView manageUnit(HttpServletRequest request, Model model) {
		
		User user = SUPUtil.getUserDetail();
		ModelAndView modelAndView = new ModelAndView("trade/manageUnit");
		return modelAndView;
	}
	@RequestMapping(value = "/addUnitForm", method = RequestMethod.GET)
	public ModelAndView addUnitForm(HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying addUnitForm Form", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("trade/addUnitForm");
		return modelAndView;
	}
	
	@RequestMapping(value = "/addUnit", method = RequestMethod.POST)
	public ResponseObject addUnit(@RequestBody UnitBean bean,HttpServletRequest request) throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Adding Unit data", user.getUsername(), user.getAuthorities());
		ResponseObject response = null;
		try{
			response = masterService.addUnit(bean);
			if(response!=null){
				response.setSuccessMessage("Unit saved successfully!");
				logger.info("User - {}, Role - {} - Unit Action successfully!", user.getUsername(), user.getAuthorities());
			}else{
				response = new ResponseObject();
				String errorMsg = Constants.ERROR_SAVING_DATA;
				response.setErrorMessage(errorMsg);
				logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
			}
		}
		catch (Exception e) {
			String errorMsg = e.getMessage();
			response = new ResponseObject();
			response.setErrorMessage(errorMsg);
			logger.error("User - " + user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
		}
		return response;
	}
	
	@RequestMapping(value = "/editUnitForm/{id}", method = RequestMethod.GET)
	public ModelAndView editUnitForm(
			@PathVariable String id, HttpServletRequest request) {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Displaying Edit Unit Form", user.getUsername(), user.getAuthorities());
		ModelAndView modelAndView = new ModelAndView("trade/editUnit");
		modelAndView.addObject("loggedInUserName", user.getUsername());
		return modelAndView;
	}
	
	@RequestMapping(value = "/editUnit", method = RequestMethod.POST)
	public ResponseObject editUnit(UnitBean bean,
			HttpServletRequest request) throws Exception {

		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - Updating Unit", user.getUsername(), user.getAuthorities());
		ResponseObject response = new ResponseObject();
		
		try{
			response = masterService.editUnit(bean); 
			if(response!=null){
				response.setSuccessMessage("Unit saved successfully!");
				logger.info("User - {}, Role - {} - Unit  saved successfully!", user.getUsername(), user.getAuthorities());
			}else{
				response = new ResponseObject();
				String errorMsg = Constants.ERROR_SAVING_DATA;
				response.setErrorMessage(errorMsg);
				logger.error("User - {}, Role - {} - {}", user.getUsername(), user.getAuthorities(), errorMsg);
			}
		}
		catch (Exception e) {
			String errorMsg = e.getMessage();
			response = new ResponseObject();
			response.setErrorMessage(errorMsg);
			logger.error("User - " + user.getUsername() + ", Role - " + user.getAuthorities() + " - " + errorMsg);
		}
		return response;
	}
	
	@RequestMapping(value = "/fetchUnit/{id}", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
	public UnitBean fetchUnit(@PathVariable String id,HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - get Unit ", user.getUsername(), user.getAuthorities());
		String requestParam = SUPUtil.decryptParam(id);
		Integer unitId = Integer.parseInt(requestParam);
		UnitBean unitBean = masterService.getUnitByById(unitId);
		
		return unitBean;
	}
	
	
	@RequestMapping(value = "/fetchUnitList", method = RequestMethod.GET, produces = "application/json;charset=UTF-8")
	public String fetchUnitList(HttpServletRequest request) {
		
		User user = SUPUtil.getUserDetail();
		logger.info("User - {}, Role - {} - fetchUnitList", user.getUsername(), user.getAuthorities());
		/*String roleCode = request.getParameter("roleCode");*/
		String sSortCol = request.getParameter("iSortCol_0");
		String sSortDir = request.getParameter("sSortDir_0");
		String sColName = request.getParameter("mDataProp_" + sSortCol);
		
		// Fetch the page number from client
		Integer pageNumber = 0;

		/*// Fetch search parameter
		String searchParameter = request.getParameter("sSearch");*/

		// Fetch Page display length
		Integer pageDisplayLength = Integer.valueOf(request.getParameter("iDisplayLength"));

		if (null != request.getParameter("iDisplayStart")) {
			pageNumber = (Integer.valueOf(request.getParameter("iDisplayStart")) / pageDisplayLength);
		}
		
		Sort sort = null;
		if(sColName!=null){
			if(StringUtils.equals("asc", sSortDir)){
				sort =  Sort.by(Direction.ASC, sColName);
			}else{
				sort =  Sort.by(Direction.DESC, sColName);
			}
		}else{
			sort = Sort.by(Direction.DESC, "id"); //default sorting
		}
		try {
			Pageable pageable = PageRequest.of(pageNumber, pageDisplayLength, sort);
			Unitjson unitJson =new Unitjson();		
			unitJson = masterService.getUnitList(pageable);
			Gson gson = new GsonBuilder().setPrettyPrinting().create();
			String json = gson.toJson(unitJson);
			
			return json;
		}catch (Exception e) {
			logger.error("error while fetching records  fetchUnitList ",e);				
		}
		return null;
	}
	
	


}
