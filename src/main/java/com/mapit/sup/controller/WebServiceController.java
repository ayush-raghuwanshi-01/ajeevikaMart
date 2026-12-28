package com.mapit.sup.controller;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.Formatter;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.dao.SchoolMasterDAO;
import com.mapit.sup.entity.Users;
import com.mapit.sup.entity.ValidIpAddress;
import com.mapit.sup.repository.SchoolMasterRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.repository.ValidIpAddressRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.SchoolMasterService;
import com.mapit.sup.service.UniformOrderService;
import com.mapit.sup.util.SUPUtil;
import com.mapit.sup.ws.AuthResponseBean;
import com.mapit.sup.ws.LoginJson;
import com.mapit.sup.ws.RequestBean;
import com.mapit.sup.ws.ResponseBean;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping(value = { "/mob-app-ws/*" })
public class WebServiceController {

	public static final Logger logger = LoggerFactory.getLogger(WebServiceController.class);

	private Users mainUser;
	public final static long MILLIS_PER_DAY = 1 * 60 * 60 * 1000L;

	// public final static long MILLIS_HALF_HOUR = 1 * 20 * 60 * 1000L; // 20
	// minutes

	public final static long MILLIS_HALF_HOUR = 1 * 10 * 60 * 1000L; // 10 minutes

	@Autowired
	UserRepository userRepository;

	@Autowired
	SchoolMasterDAO schoolOrderDao;

	@Autowired
	private SchoolMasterRepository schoolMasterRepository;

	@Autowired
	private ValidIpAddressRepository validIpAddressRepository;

	@Autowired
	private SchoolMasterService schoolMasterService;

	@Autowired
	private UniformOrderService uniformOrderService;

	@Autowired
	CommonService commonService;

	@Autowired
	ConvertService convertService;

	@RequestMapping(value = "/get_detail", method = RequestMethod.POST, consumes = "application/json", produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody ResponseBean getDetail(@RequestBody RequestBean requestBean, HttpServletRequest request) {
		ResponseBean bean = new ResponseBean();

		if (validateToken(requestBean.getTokenId())) {
			// bean.setData("Data Found Successfully");
			bean.setStatusCode("200");
			bean.setStatusDesc("OK");
		} else {
			bean.setStatusCode("303");
			bean.setStatusDesc("Invalid Token");
			bean.setData(null);
		}

		return bean;
	}

	/*
	 * @RequestMapping(value = { "/fetchSchoolDtlsBySchCode/{schCode}" }, method =
	 * RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
	 * public @ResponseBody SchoolMasterBean
	 * fetchSchoolDtlsBySchCode(@PathVariable(required = true) String schCode,
	 * 
	 * @PathVariable String sessionId, @RequestParam String tokenId,
	 * HttpServletRequest request) { SchoolMasterBean bean = new SchoolMasterBean();
	 * try { if (StringUtils.isNotBlank(tokenId)) { if (validateToken(tokenId)) { if
	 * (StringUtils.isNotBlank(schCode) && NumberUtils.isNumber(schCode)) {
	 * Map<String, String> requestMap = new HashMap<String, String>();
	 * requestMap.put("schCode", schCode); requestMap.put("sessionId", sessionId !=
	 * null ? sessionId + "" : schoolMasterService.fetchDefaultSessionId()); bean =
	 * schoolMasterService.getSchoolInformationBySchoolCode(null, requestMap); }
	 * 
	 * } } return bean; } catch (Exception e) { e.printStackTrace(); } return bean;
	 * 
	 * }
	 */
// Temporary Block

	/*
	 * @RequestMapping(value = "/updateUniformDelivery", method =
	 * RequestMethod.POST, consumes = "application/json") public @ResponseBody
	 * Map<String, String> updateUniformDelivery(@RequestBody Map<String, String>
	 * requestMap, HttpServletRequest request) throws IOException {
	 * 
	 * Map<String, String> map = new HashMap<String, String>(); ResponseBean
	 * response = new ResponseBean();
	 * 
	 * long starttime = System.currentTimeMillis(); long endtime = 0; double
	 * timetaken = 0.0; SimpleDateFormat sdf = new
	 * SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); Date date = new Date();
	 * 
	 * boolean isValidIp = false; String ipAddress = SUPUtil.getIPAddress(request);
	 * List<ValidIpAddress> ipEntityList = validIpAddressRepository.findAll(); if
	 * (null != ipEntityList && ipEntityList.size() > 0) { for (ValidIpAddress
	 * ipEntity : ipEntityList) {
	 * 
	 * if (null != ipEntity && StringUtils.isNotBlank(ipEntity.getIpAddress())) { if
	 * (StringUtils.equalsIgnoreCase(ipAddress, ipEntity.getIpAddress())) {
	 * isValidIp = true; } }
	 * 
	 * } if (!isValidIp) { map.put("statusCode", "203");
	 * map.put("statusDescription", "IP is not whitelisted"); map.put("data", null);
	 * map.put("orderStatus", null); return map; } } else { map.put("statusCode",
	 * "203"); map.put("statusDescription", "IP is not whitelisted");
	 * map.put("data", null); map.put("orderStatus", null); return map; }
	 * 
	 * String tokenId = requestMap.get("tokenId"); if
	 * (StringUtils.isNotBlank(tokenId)) { if (validateToken(tokenId)) {
	 * 
	 * try { if (null != mainUser && null != mainUser.getId()) { ProfileBean
	 * userProfileBean = commonService.getuserProfile(mainUser.getId()); response =
	 * uniformOrderService.updateUniformOrder(requestMap, userProfileBean); if
	 * (response != null) { map.put("statusCode", response.getStatusCode());
	 * map.put("statusDescription", response.getStatusDesc()); map.put("orderId",
	 * response.getOrderId()); if (null != response.getDeliveryData() && null !=
	 * response.getDeliveryData().get("orderStatusStr")) { map.put("orderStatus",
	 * response.getDeliveryData().get("orderStatusStr")); Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(response.getDeliveryData()); map.put("deliveryData",
	 * jsonResponse); } endtime = System.currentTimeMillis(); timetaken = (double)
	 * (endtime - starttime) / 1000; Gson gson1 = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonRequest =
	 * gson1.toJson(requestMap); String jsonResponse = gson1.toJson(map); String
	 * logText = "updateUniformDelivery:transaction logs||IP- " + ipAddress +
	 * "||Request Time-" + sdf.format(date) + "||Time Taken" + timetaken +
	 * "||Request- " + jsonRequest + "||Response - " + jsonResponse;
	 * logger.info(logText); return map; } }
	 * 
	 * } catch (Exception e) {
	 * 
	 * map.put("statusCode", "205"); map.put("statusDescription",
	 * "Other Reason Failure"); map.put("data", null); map.put("orderStatus", null);
	 * 
	 * endtime = System.currentTimeMillis(); timetaken = (double) (endtime -
	 * starttime) / 1000; Gson gson1 = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonRequest =
	 * gson1.toJson(requestMap); String jsonResponse = gson1.toJson(map); String
	 * logText = "updateUniformDelivery:transaction logs||IP- " + ipAddress +
	 * "||Request Time-" + sdf.format(date) + "||Time Taken" + timetaken +
	 * "||Request- " + jsonRequest + "||Response - " + jsonResponse;
	 * logger.info(logText); return map; }
	 * 
	 * System.out.println("Delivery Information saved..");
	 * 
	 * } else { map.put("statusCode", "202"); map.put("statusDescription",
	 * "Request token is not valid"); map.put("data", null); map.put("orderStatus",
	 * null); } } else { map.put("statusCode", "202"); map.put("statusDescription",
	 * "Request token is not valid"); map.put("data", null); map.put("orderStatus",
	 * null); }
	 * 
	 * endtime = System.currentTimeMillis(); timetaken = (double) (endtime -
	 * starttime) / 1000; Gson gson1 = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonRequest =
	 * gson1.toJson(requestMap); String jsonResponse = gson1.toJson(map); String
	 * logText = "updateUniformDelivery:transaction logs||IP- " + ipAddress +
	 * "||Request Time-" + sdf.format(date) + "||Time Taken" + timetaken +
	 * "||Request- " + jsonRequest.replaceAll("\\s+", "") + "||Response - " +
	 * jsonResponse.replaceAll("\\s+", ""); logger.info(logText); return map; }
	 */

	private boolean validateToken(String tokenId) {
		if (tokenId == null || "".equals(tokenId))
			return false;
		// Users user = userRepository.findByTokenIdAndTokenGeneratedOn(tokenId,new
		// Date());
		Users user = userRepository.findByTokenId(tokenId);

		if (user != null) {
			mainUser = user;
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date date1 = user.getTokenGeneratedOn();
			Date date2 = new Date();
			Long diffInMill = date2.getTime() - date1.getTime();
			boolean halfHourFlag = true;

			if (diffInMill > MILLIS_HALF_HOUR) {
				halfHourFlag = false;
			}
			return halfHourFlag;

		} else {
			return false;
		}
	}

	@RequestMapping(value = "/authenticate", method = RequestMethod.POST, consumes = "application/json", produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody AuthResponseBean authenticateUserByMobileApp(@RequestBody LoginJson loginJson,
			HttpServletRequest request) {
		AuthResponseBean responseBean = new AuthResponseBean();
		long starttime = System.currentTimeMillis();
		long endtime = 0;
		double timetaken = 0.0;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		boolean isValidIp = true;
		String ipAddress = SUPUtil.getIPAddress(request);
		List<ValidIpAddress> ipEntityList = validIpAddressRepository.findAll();
		if (null != ipEntityList && ipEntityList.size() > 0) {
			for (ValidIpAddress ipEntity : ipEntityList) {

				if (null != ipEntity && StringUtils.isNotBlank(ipEntity.getIpAddress())) {
					if (StringUtils.equalsIgnoreCase(ipAddress, ipEntity.getIpAddress())) {
						isValidIp = true;
					}
				}

			}
			if (!isValidIp) {
				responseBean.setStatusCode("203");
				responseBean.setStatusDesc("IP is not whitelisted");
				String logText = "authenticate:transaction logs||IP- " + ipAddress + "||Request Time-"
						+ sdf.format(date) + "||Time Taken" + timetaken + "||Request- "
						+ "203:IP is not whitelisted".replaceAll("\\s+", "") + "||Response - "
						+ "203:IP is not whitelisted".replaceAll("\\s+", "");
				logger.info(logText);
				return responseBean;
			}
		} else {
			responseBean.setStatusCode("203");
			responseBean.setStatusDesc("IP is not whitelisted");
			String logText = "authenticate:transaction logs||IP- " + ipAddress + "||Request Time-" + sdf.format(date)
					+ "||Time Taken" + timetaken + "||Request- " + "203:IP is not whitelisted".replaceAll("\\s+", "")
					+ "||Response - " + "203:IP is not whitelisted".replaceAll("\\s+", "");
			logger.info(logText);
			return responseBean;
		}

		String userName = loginJson.getUserName();
		Base64.Decoder decoder = Base64.getDecoder();
		String pwd = new String(decoder.decode(loginJson.getPassword()));
		String sha1 = "";
		try {
			MessageDigest crypt = MessageDigest.getInstance("SHA-256");
			crypt.reset();
			crypt.update(pwd.getBytes("UTF-8"));
			sha1 = byteToHex(crypt.digest());
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}

		String password = sha1;
		PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

		responseBean.setUserId(userName);

		Users user = userRepository.findByUsernameAndStatus(userName, "Active");

		if (null != user && null != user.getUsername()) {
			String encodedPassword = passwordEncoder.encode(password);

			if (passwordEncoder.matches(password, user.getPassword())) {
				responseBean.setStatusCode("200");
				responseBean.setStatusDesc("Success");
				responseBean.setLoggedInUserRole("ADMIN");

				responseBean.setTokenId(encodedPassword);
				responseBean.setTokenGeneratedOn(new Date().toString());
				user.setTokenId(responseBean.getTokenId());
				user.setTokenGeneratedOn(new Date());
				userRepository.save(user);
			} else {
				responseBean.setStatusCode("302");
				responseBean.setStatusDesc("Invalid Password");
				String logText = "authenticate:transaction logs||IP- " + ipAddress + "||Request Time-"
						+ sdf.format(date) + "||Time Taken" + timetaken + "||Request- "
						+ "302:Invalid Password".replaceAll("\\s+", "") + "||Response - "
						+ "302:Invalid Password".replaceAll("\\s+", "");
				logger.info(logText);
			}
		} else {
			responseBean.setStatusCode("301");
			responseBean.setStatusDesc("Invalid User Id");
			String logText = "authenticate:transaction logs||IP- " + ipAddress + "||Request Time-" + sdf.format(date)
					+ "||Time Taken" + timetaken + "||Request- " + "301:Invalid User Id".replaceAll("\\s+", "")
					+ "||Response - " + "301:Invalid User Id".replaceAll("\\s+", "");
			logger.info(logText);

		}

		return responseBean;

	}

	private static String byteToHex(final byte[] hash) {
		Formatter formatter = new Formatter();
		for (byte b : hash) {
			formatter.format("%02x", b);
		}
		String result = formatter.toString();
		formatter.close();
		return result;
	}

	/*
	 * @RequestMapping(value = "/fetchUniformOrder", method = RequestMethod.POST,
	 * consumes = "application/json", produces = MediaType.APPLICATION_JSON_VALUE)
	 * public @ResponseBody String fetchUniformOrder(@RequestBody RequestBean
	 * requestBean, HttpServletRequest request) {
	 * 
	 * ResponseBean bean = new ResponseBean();
	 * 
	 * long starttime = System.currentTimeMillis(); long endtime = 0; double
	 * timetaken = 0.0; SimpleDateFormat sdf = new
	 * SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); Date date = new Date();
	 * 
	 * List<SchoolUniformOrderBean> beanList = new
	 * ArrayList<SchoolUniformOrderBean>(); List<SchoolOrderResponseBean>
	 * responseList = new ArrayList<SchoolOrderResponseBean>(); String ipAddress =
	 * "";
	 * 
	 * try { boolean isValidIp = false; ipAddress = SUPUtil.getIPAddress(request);
	 * List<ValidIpAddress> ipEntityList = validIpAddressRepository.findAll(); if
	 * (null != ipEntityList && ipEntityList.size() > 0) { for (ValidIpAddress
	 * ipEntity : ipEntityList) {
	 * 
	 * if (null != ipEntity && StringUtils.isNotBlank(ipEntity.getIpAddress())) { if
	 * (StringUtils.equalsIgnoreCase(ipAddress, ipEntity.getIpAddress())) {
	 * isValidIp = true; } }
	 * 
	 * } if (!isValidIp) { bean.setStatusCode("203");
	 * bean.setStatusDesc("IP is not whitelisted"); bean.setData(null); Gson gson1 =
	 * new GsonBuilder().setPrettyPrinting().create(); String jsonResponse1 =
	 * gson1.toJson(bean);
	 * 
	 * return jsonResponse1;
	 * 
	 * } } else { bean.setStatusCode("203");
	 * bean.setStatusDesc("IP is not whitelisted"); Gson gson1 = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse1 =
	 * gson1.toJson(bean); return jsonResponse1; } if
	 * (StringUtils.isNotBlank(requestBean.getTokenId())) { if
	 * (validateToken(requestBean.getTokenId())) {
	 * 
	 * if (null == requestBean.getSessionId()) {
	 * requestBean.setSessionId(schoolMasterService.fetchDefaultSessionId()); }
	 * 
	 * if (StringUtils.isNotBlank(requestBean.getSchoolCode()) &&
	 * NumberUtils.isNumber(requestBean.getSchoolCode())) { Long schCode =
	 * Long.valueOf(requestBean.getSchoolCode()); Long sessionId =
	 * Long.valueOf(requestBean.getSessionId()); SchoolMaster schoolMaster =
	 * schoolMasterRepository.findBySchCode(schCode); if (null != schoolMaster &&
	 * null != schoolMaster.getSchoolId()) { beanList =
	 * uniformOrderService.fetchOrdersBySchoolCode(schCode, sessionId); if (null !=
	 * beanList && beanList.size() > 0) {
	 * 
	 * for (SchoolUniformOrderBean orderBean : beanList) { //
	 * responseList.add(convertService.convertOrderBeanToOrderResponseBean(orderBean
	 * )); }
	 * 
	 * // Gson gson = new GsonBuilder().setPrettyPrinting().create(); // String
	 * jsonResponse = gson.toJson(responseList); // jsonResponse =
	 * StringUtils.replace(jsonResponse, "\n", ""); // jsonResponse =
	 * StringUtils.replace(jsonResponse, "\\", ""); bean.setStatusCode("200");
	 * bean.setStatusDesc("Success"); bean.setData(responseList);
	 * 
	 * } else { bean.setStatusCode("206");
	 * bean.setStatusDesc("No Order Found by given School Code");
	 * bean.setData(null); } } else { bean.setStatusCode("201");
	 * bean.setStatusDesc("School Code is invalid"); bean.setData(null); } }
	 * 
	 * } else {
	 * 
	 * bean.setStatusCode("202"); bean.setStatusDesc("Request token is not valid");
	 * bean.setData(null); } } } catch (Exception e) { bean.setStatusCode("205");
	 * bean.setStatusDesc("Other Reason Failure"); bean.setData(null); }
	 * 
	 * Gson gson1 = new GsonBuilder().setPrettyPrinting().create(); String
	 * jsonResponse = gson1.toJson(bean); String jsonRequest =
	 * gson1.toJson(requestBean); endtime = System.currentTimeMillis(); timetaken =
	 * (double) (endtime - starttime) / 1000; // String logText =
	 * "fetchUniformOrder:transaction logs||"+ sdf.format(date) + // "||"+ timetaken
	 * + "||"+jsonRequest+"||"+jsonResponse1 ; String logText =
	 * "fetchUniformOrder:transaction logs||IP- " + ipAddress + "||Request Time-" +
	 * sdf.format(date) + "||Time Taken" + timetaken + "||Request- " +
	 * jsonRequest.replaceAll("\\s+", "") + "||Response - " +
	 * jsonResponse.replaceAll("\\s+", ""); logger.info(logText); return
	 * jsonResponse; }
	 */

	// ===============for mshiksha school total count end===========

	/*
	 * @RequestMapping(value = "/fetchSchoolTotalCountMSiksha", method =
	 * RequestMethod.POST, consumes = "application/json", produces =
	 * MediaType.APPLICATION_JSON_VALUE) public @ResponseBody String
	 * fetchSchoolTotalCountMSiksha(@RequestBody RequestBean requestBean,
	 * HttpServletRequest request) {
	 * 
	 * MshikshaSchoolCountResponseBean bean = new MshikshaSchoolCountResponseBean();
	 * 
	 * long starttime = System.currentTimeMillis(); long endtime = 0; double
	 * timetaken = 0.0; SimpleDateFormat sdf = new
	 * SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); Date date = new Date();
	 * 
	 * List<SchoolCountForMshikshaBean> beanList = new
	 * ArrayList<SchoolCountForMshikshaBean>(); // List<SchoolOrderResponseBean>
	 * responseList = new // ArrayList<SchoolOrderResponseBean>(); String ipAddress
	 * = "";
	 * 
	 * try { boolean isValidIp = false; ipAddress = SUPUtil.getIPAddress(request);
	 * List<ValidIpAddress> ipEntityList = validIpAddressRepository.findAll();
	 * 
	 * if (null == requestBean.getSessionId()) { //
	 * requestBean.setSessionId(schoolMasterService.fetchDefaultSessionId());
	 * requestBean.setSessionId("1"); }
	 * 
	 * if (StringUtils.isNotBlank(requestBean.getSchoolCode()) &&
	 * NumberUtils.isNumber(requestBean.getSchoolCode())) { Long schCode =
	 * Long.valueOf(requestBean.getSchoolCode()); Long sessionId =
	 * Long.valueOf(requestBean.getSessionId()); SchoolMaster schoolMaster =
	 * schoolMasterRepository.findBySchCode(schCode); if (null != schoolMaster &&
	 * null != schoolMaster.getSchoolId()) { // beanList =
	 * uniformOrderService.fetchOrdersBySchoolCode(schCode, sessionId); // Pageable
	 * pageable = new PageRequest(pageNumber, pageDisplayLength, sort);
	 * 
	 * beanList = schoolOrderDao.getSchoolCountMShiksha(schCode, sessionId); if
	 * (null != beanList && beanList.size() > 0) {
	 * 
	 * bean.setStatusCode("200"); bean.setStatusDesc("Success");
	 * bean.setData(beanList);
	 * 
	 * } else { bean.setStatusCode("206");
	 * bean.setStatusDesc("No Order Found by given School Code");
	 * bean.setData(null); } } else {
	 * 
	 * bean.setStatusCode("201"); bean.setStatusDesc("School Code is invalid");
	 * bean.setData(null); } } if (StringUtils.isNotBlank(requestBean.getTokenId()))
	 * { if (validateToken(requestBean.getTokenId())) {
	 * 
	 * } else {
	 * 
	 * bean.setStatusCode("202"); bean.setStatusDesc("Request token is not valid");
	 * bean.setData(null); } } } catch (Exception e) { e.printStackTrace();
	 * bean.setStatusCode("205"); bean.setStatusDesc("Other Reason Failure");
	 * bean.setData(null); }
	 * 
	 * Gson gson1 = new GsonBuilder().setPrettyPrinting().create(); String
	 * jsonResponse = gson1.toJson(bean); String jsonRequest =
	 * gson1.toJson(requestBean); endtime = System.currentTimeMillis(); timetaken =
	 * (double) (endtime - starttime) / 1000; String logText =
	 * "fetchUniformOrderMSiksha:transaction logs||IP- " + ipAddress +
	 * "||Request Time-" + sdf.format(date) + "||Time Taken" + timetaken +
	 * "||Request- " + jsonRequest.replaceAll("\\s+", "") + "||Response - " +
	 * jsonResponse.replaceAll("\\s+", ""); logger.info(logText); return
	 * jsonResponse; }
	 */
	// ===============for mshiksha school total count end===========

	/*
	 * @RequestMapping(value = "/fetchUniformOrderMSiksha", method =
	 * RequestMethod.POST, consumes = "application/json", produces =
	 * MediaType.APPLICATION_JSON_VALUE) public @ResponseBody String
	 * fetchUniformOrderMSiksha(@RequestBody RequestBean requestBean,
	 * HttpServletRequest request) {
	 * 
	 * MShikshaResponseBean bean = new MShikshaResponseBean();
	 * 
	 * long starttime = System.currentTimeMillis(); long endtime = 0; double
	 * timetaken = 0.0; SimpleDateFormat sdf = new
	 * SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); Date date = new Date();
	 * 
	 * List<SchoolOrderMShikshaBean> beanList = new
	 * ArrayList<SchoolOrderMShikshaBean>(); // List<SchoolOrderResponseBean>
	 * responseList = new // ArrayList<SchoolOrderResponseBean>(); String ipAddress
	 * = "";
	 * 
	 * try { boolean isValidIp = false; ipAddress = SUPUtil.getIPAddress(request);
	 * List<ValidIpAddress> ipEntityList = validIpAddressRepository.findAll();
	 * 
	 * if (null != ipEntityList && ipEntityList.size() > 0) { for (ValidIpAddress
	 * ipEntity : ipEntityList) {
	 *
	 * if (null != ipEntity && StringUtils.isNotBlank(ipEntity.getIpAddress())) { if
	 * (StringUtils.equalsIgnoreCase(ipAddress, ipEntity.getIpAddress())) {
	 * isValidIp = true; } }
	 *
	 * } if (!isValidIp) { bean.setStatusCode("203");
	 * bean.setStatusDesc("IP is not whitelisted"); bean.setData(null); Gson gson1 =
	 * new GsonBuilder().setPrettyPrinting().create(); String jsonResponse1 =
	 * gson1.toJson(bean);
	 *
	 * return jsonResponse1;
	 *
	 * } } else { bean.setStatusCode("203");
	 * bean.setStatusDesc("IP is not whitelisted"); Gson gson1 = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse1 =
	 * gson1.toJson(bean); return jsonResponse1; }
	 * 
	 * if (null == requestBean.getSessionId()) { //
	 * requestBean.setSessionId(schoolMasterService.fetchDefaultSessionId());
	 * requestBean.setSessionId("1"); }
	 * 
	 * if (StringUtils.isNotBlank(requestBean.getSchoolCode()) &&
	 * NumberUtils.isNumber(requestBean.getSchoolCode())) { Long schCode =
	 * Long.valueOf(requestBean.getSchoolCode()); Long sessionId =
	 * Long.valueOf(requestBean.getSessionId()); SchoolMaster schoolMaster =
	 * schoolMasterRepository.findBySchCode(schCode); if (null != schoolMaster &&
	 * null != schoolMaster.getSchoolId()) { // beanList =
	 * uniformOrderService.fetchOrdersBySchoolCode(schCode, sessionId); // Pageable
	 * pageable = new PageRequest(pageNumber, pageDisplayLength, sort);
	 * 
	 * beanList = schoolOrderDao.getSchoolOrderMShiksha(schCode, sessionId); if
	 * (null != beanList && beanList.size() > 0) {
	 * 
	 * 
	 * for (SchoolUniformOrderBean orderBean : beanList) {
	 * responseList.add(convertService.convertOrderBeanToOrderResponseBean(orderBean
	 * )); }
	 * 
	 * 
	 * // Gson gson = new GsonBuilder().setPrettyPrinting().create(); // String
	 * jsonResponse = gson.toJson(responseList); // jsonResponse =
	 * StringUtils.replace(jsonResponse, "\n", ""); // jsonResponse =
	 * StringUtils.replace(jsonResponse, "\\", ""); bean.setStatusCode("200");
	 * bean.setStatusDesc("Success"); bean.setData(beanList);
	 * 
	 * } else { bean.setStatusCode("206");
	 * bean.setStatusDesc("No Order Found by given School Code");
	 * bean.setData(null); } } else {
	 * 
	 * bean.setStatusCode("201"); bean.setStatusDesc("School Code is invalid");
	 * bean.setData(null); } } if (StringUtils.isNotBlank(requestBean.getTokenId()))
	 * { if (validateToken(requestBean.getTokenId())) {
	 * 
	 * } else {
	 * 
	 * bean.setStatusCode("202"); bean.setStatusDesc("Request token is not valid");
	 * bean.setData(null); } } } catch (Exception e) { e.printStackTrace();
	 * bean.setStatusCode("205"); bean.setStatusDesc("Other Reason Failure");
	 * bean.setData(null); }
	 * 
	 * Gson gson1 = new GsonBuilder().setPrettyPrinting().create(); String
	 * jsonResponse = gson1.toJson(bean); String jsonRequest =
	 * gson1.toJson(requestBean); endtime = System.currentTimeMillis(); timetaken =
	 * (double) (endtime - starttime) / 1000; String logText =
	 * "fetchUniformOrderMSiksha:transaction logs||IP- " + ipAddress +
	 * "||Request Time-" + sdf.format(date) + "||Time Taken" + timetaken +
	 * "||Request- " + jsonRequest.replaceAll("\\s+", "") + "||Response - " +
	 * jsonResponse.replaceAll("\\s+", ""); logger.info(logText); return
	 * jsonResponse; }
	 */
	/*
	 * @RequestMapping(value = "/fetchSessionDetailsMsiksha", method =
	 * RequestMethod.GET)
	 * 
	 * @ResponseBody public List<SchoolSessionMasterMshikshaBean>
	 * fetchSessionDetails(HttpServletRequest request) { return
	 * commonService.fetchSessionDetailsMsiksha(); }
	 */

	/*
	 * @RequestMapping(value = "/updateUniformDeliveryMShiksha", method =
	 * RequestMethod.POST, consumes = "application/json") public @ResponseBody
	 * Map<String, String> updateUniformDeliveryMShiksha(@RequestBody Map<String,
	 * String> requestMap, HttpServletRequest request) throws IOException {
	 * 
	 * Map<String, String> map = new HashMap<String, String>(); ResponseBean
	 * response = new ResponseBean();
	 * 
	 * long starttime = System.currentTimeMillis(); long endtime = 0; double
	 * timetaken = 0.0; SimpleDateFormat sdf = new
	 * SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); Date date = new Date();
	 * 
	 * //String tokenId = requestMap.get("tokenId"); //if
	 * (StringUtils.isNotBlank(tokenId)) { //if (validateToken(tokenId)) {
	 * 
	 * try {
	 * 
	 * // ProfileBean userProfileBean =
	 * commonService.getuserProfile(mainUser.getId()); // response =
	 * uniformOrderService.updateUniformOrder(requestMap, // userProfileBean);
	 * response = uniformOrderService.partialUpdateUniformOrderMShiksha(requestMap);
	 * if (response != null) { map.put("statusCode", response.getStatusCode());
	 * map.put("statusDescription", response.getStatusDesc()); map.put("orderId",
	 * response.getOrderId()); if (null != response.getDeliveryData() && null !=
	 * response.getDeliveryData().get("orderStatusStr")) { map.put("orderStatus",
	 * response.getDeliveryData().get("orderStatusStr")); Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(response.getDeliveryData()); map.put("deliveryData",
	 * jsonResponse); } endtime = System.currentTimeMillis(); timetaken = (double)
	 * (endtime - starttime) / 1000; Gson gson1 = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonRequest =
	 * gson1.toJson(requestMap); String jsonResponse = gson1.toJson(map); String
	 * logText = "updateUniformDeliveryMShiksha:transaction logs||IP- " +
	 * "||Request Time-" + sdf.format(date) + "||Time Taken" + timetaken +
	 * "||Request- " + jsonRequest + "||Response - " + jsonResponse;
	 * logger.info(logText); return map; }
	 * 
	 * } catch (Exception e) {
	 * 
	 * map.put("statusCode", "205"); map.put("statusDescription",
	 * "Other Reason Failure"); map.put("data", null); map.put("orderStatus", null);
	 * 
	 * endtime = System.currentTimeMillis(); timetaken = (double) (endtime -
	 * starttime) / 1000; Gson gson1 = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonRequest =
	 * gson1.toJson(requestMap); String jsonResponse = gson1.toJson(map); String
	 * logText = "updateUniformDeliveryMShiksha:transaction logs||IP- " +
	 * "||Request Time-" + sdf.format(date) + "||Time Taken" + timetaken +
	 * "||Request- " + jsonRequest + "||Response - " + jsonResponse;
	 * logger.info(logText); return map; }
	 * 
	 * System.out.println("Delivery Information saved..");
	 * 
	 * 
	 * else { map.put("statusCode", "202"); map.put("statusDescription",
	 * "Request token is not valid"); map.put("data", null); map.put("orderStatus",
	 * null); } else { map.put("statusCode", "202"); map.put("statusDescription",
	 * "Request token is not valid"); map.put("data", null); map.put("orderStatus",
	 * null); }
	 * 
	 * 
	 * endtime = System.currentTimeMillis(); timetaken = (double) (endtime -
	 * starttime) / 1000; Gson gson1 = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonRequest =
	 * gson1.toJson(requestMap); String jsonResponse = gson1.toJson(map); String
	 * logText = "updateUniformDeliveryMShiksha:transaction logs||IP- " +
	 * "||Request Time-" + sdf.format(date) + "||Time Taken" + timetaken +
	 * "||Request- " + jsonRequest.replaceAll("\\s+", "") + "||Response - " +
	 * jsonResponse.replaceAll("\\s+", ""); logger.info(logText); return map; }
	 */

	@RequestMapping(value = "/authenticateMShiksha", method = RequestMethod.POST, consumes = "application/json", produces = MediaType.APPLICATION_JSON_VALUE)
	public @ResponseBody AuthResponseBean authenticateUserByMobileAppMShiksha(@RequestBody LoginJson loginJson,
			HttpServletRequest request) {
		AuthResponseBean responseBean = new AuthResponseBean();
		long starttime = System.currentTimeMillis();
		long endtime = 0;
		double timetaken = 0.0;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();

		String userName = loginJson.getUserName();
		Base64.Decoder decoder = Base64.getDecoder();
		String pwd = new String(decoder.decode(loginJson.getPassword()));
		String sha1 = "";
		try {
			MessageDigest crypt = MessageDigest.getInstance("SHA-256");
			crypt.reset();
			crypt.update(pwd.getBytes("UTF-8"));
			sha1 = byteToHex(crypt.digest());
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}

		String password = sha1;
		PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

		responseBean.setUserId(userName);

		Users user = userRepository.findByUsernameAndStatus(userName, "Active");

		if (null != user && null != user.getUsername()) {
			String encodedPassword = passwordEncoder.encode(password);

			if (passwordEncoder.matches(password, user.getPassword())) {
				responseBean.setStatusCode("200");
				responseBean.setStatusDesc("Success");
				responseBean.setLoggedInUserRole("ADMIN");

				responseBean.setTokenId(encodedPassword);
				responseBean.setTokenGeneratedOn(new Date().toString());
				user.setTokenId(responseBean.getTokenId());
				user.setTokenGeneratedOn(new Date());
				userRepository.save(user);
			} else {
				responseBean.setStatusCode("302");
				responseBean.setStatusDesc("Invalid Password");
				String logText = "authenticateMShiksha:transaction logs||IP- " + "||Request Time-" + sdf.format(date)
						+ "||Time Taken" + timetaken + "||Request- " + "302:Invalid Password".replaceAll("\\s+", "")
						+ "||Response - " + "302:Invalid Password".replaceAll("\\s+", "");
				logger.info(logText);
			}
		} else {
			responseBean.setStatusCode("301");
			responseBean.setStatusDesc("Invalid User Id");
			String logText = "authenticateMShiksha:transaction logs||IP- " + "||Request Time-" + sdf.format(date)
					+ "||Time Taken" + timetaken + "||Request- " + "301:Invalid User Id".replaceAll("\\s+", "")
					+ "||Response - " + "301:Invalid User Id".replaceAll("\\s+", "");
			logger.info(logText);

		}

		return responseBean;

	}

	/**
	 * 1. Retrieves the uniform details of students based on the school code,
	 * session ID, and valid tokenId. 2. Input JSON contains schoolCode. The unique
	 * code identifying the school. 3. Input JSON contains sessionId.The ID of the
	 * session for which the uniform details are requested. 4. Input JSON contains
	 * tokenId. A valid token ID for authentication and authorization purposes. 5. A
	 * response containing the uniform details of students belonging to the
	 * specified school and session. 6. It throws @throws AuthenticationException,If
	 * the provided token ID is invalid or expired. 7. It throws @throws
	 * SchoolNotFoundException,If the specified school code does not exist. 8.
	 * It @throws SessionNotFoundException, If the specified session ID is not
	 * found. 9. It throws UnauthorizedAccessException If the user does not have
	 * permission to access the uniform details.
	 */

	/*
	 * @RequestMapping(value = "/fetchUniformOrderClassWiseMShiksha", method =
	 * RequestMethod.POST, consumes = "application/json") public @ResponseBody
	 * String fetchUniformOrderClassWiseMShiksha(@RequestBody RequestBeanMShiksha
	 * requestBean, HttpServletRequest request) throws IOException {
	 * 
	 * ResponseBean bean = new ResponseBean();
	 * List<PartialOrderDeliveryBeanMShiksha> beanList = new
	 * ArrayList<PartialOrderDeliveryBeanMShiksha>();
	 * 
	 * long starttime = System.currentTimeMillis(); long endtime = 0; double
	 * timetaken = 0.0; SimpleDateFormat sdf = new
	 * SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); Date date = new Date();
	 * 
	 * try {
	 * 
	 * if (null == requestBean.getSessionId()) {
	 * requestBean.setSessionId(schoolMasterService.fetchDefaultSessionId()); } if
	 * (StringUtils.isNotBlank(requestBean.getSchoolCode()) &&
	 * NumberUtils.isNumber(requestBean.getSchoolCode())) {
	 * 
	 * Long schCode = Long.valueOf(requestBean.getSchoolCode()); Long sessionId =
	 * Long.valueOf(requestBean.getSessionId()); String orderId =
	 * requestBean.getOrderId();
	 * 
	 * SchoolMaster schoolMaster = schoolMasterRepository.findBySchCode(schCode);
	 * 
	 * if (null != schoolMaster && null != schoolMaster.getSchoolId()) { beanList =
	 * uniformOrderService.getUniformClassWiseMShiksha(schCode, orderId, sessionId);
	 * if (null != beanList && beanList.size() > 0) { bean.setStatusCode("200");
	 * bean.setStatusDesc("Success"); bean.setResponseData(beanList); } else {
	 * bean.setStatusCode("206");
	 * bean.setStatusDesc("No Uniform received by School");
	 * bean.setResponseData(beanList); } } else { bean.setStatusCode("201");
	 * bean.setStatusDesc("School Code is invalid"); bean.setData(null); } } else {
	 * bean.setStatusCode("202"); bean.setStatusDesc("Request token is not valid");
	 * bean.setData(null);
	 * 
	 * } } catch (Exception e) { bean.setStatusCode("205");
	 * bean.setStatusDesc("Other Reason Failure"); bean.setData(null); }
	 * 
	 * Gson gson1 = new GsonBuilder().setPrettyPrinting().create(); String
	 * jsonResponse = gson1.toJson(bean); String jsonRequest =
	 * gson1.toJson(requestBean); endtime = System.currentTimeMillis(); timetaken =
	 * (double) (endtime - starttime) / 1000; // String logText =
	 * "fetchUniformOrder:transaction logs||"+ sdf.format(date) + // "||"+ timetaken
	 * + "||"+jsonRequest+"||"+jsonResponse1 ; String logText =
	 * "fetchUniformOrderClassWiseMShiksha:transaction logs||IP- " +
	 * "||Request Time-" + sdf.format(date) + "||Time Taken" + timetaken +
	 * "||Request- " + jsonRequest.replaceAll("\\s+", "") + "||Response - " +
	 * jsonResponse.replaceAll("\\s+", ""); logger.info(logText); return
	 * jsonResponse;
	 * 
	 * }
	 */

	// 51 dec m-shiksha wants partial details for uniform distributoin

	/*
	 * @RequestMapping(value = "/fetchUniformOrderClassWiseDistributionMShiksha",
	 * method = RequestMethod.POST, consumes = "application/json")
	 * public @ResponseBody String
	 * fetchUniformOrderClassWiseDistributionMShiksha(@RequestBody
	 * RequestbeanMShikshaDistrbution requestBean, HttpServletRequest request)
	 * throws IOException {
	 * 
	 * ResponseBean bean = new ResponseBean();
	 * List<PartialOrderDeliveryBeanMShiksha> beanList = new
	 * ArrayList<PartialOrderDeliveryBeanMShiksha>();
	 * 
	 * long starttime = System.currentTimeMillis(); long endtime = 0; double
	 * timetaken = 0.0; SimpleDateFormat sdf = new
	 * SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); Date date = new Date();
	 * 
	 * try { if (null == requestBean.getSessionId()) {
	 * requestBean.setSessionId(schoolMasterService.fetchDefaultSessionId()); } if
	 * (StringUtils.isNotBlank(requestBean.getSchoolCode()) &&
	 * NumberUtils.isNumber(requestBean.getSchoolCode())) {
	 * 
	 * Long schCode = Long.valueOf(requestBean.getSchoolCode()); Long sessionId =
	 * Long.valueOf(requestBean.getSessionId()); //String orderId =
	 * requestBean.getOrderId();
	 * 
	 * SchoolMaster schoolMaster = schoolMasterRepository.findBySchCode(schCode);
	 * 
	 * if (null != schoolMaster && null != schoolMaster.getSchoolId()) { beanList =
	 * uniformOrderService.getUniformClassWiseMShikshaDistibution(schCode,
	 * sessionId); if (null != beanList && beanList.size() > 0) {
	 * bean.setStatusCode("200"); bean.setStatusDesc("Success");
	 * bean.setResponseData(beanList); } else { bean.setStatusCode("206");
	 * bean.setStatusDesc("No Uniform received by School");
	 * bean.setResponseData(beanList); } } else { bean.setStatusCode("201");
	 * bean.setStatusDesc("School Code is invalid"); bean.setData(null); } } else {
	 * bean.setStatusCode("202"); bean.setStatusDesc("Request token is not valid");
	 * bean.setData(null); }
	 * 
	 * } catch (Exception e) { bean.setStatusCode("205");
	 * bean.setStatusDesc("Other Reason Failure"); bean.setData(null); }
	 * 
	 * Gson gson1 = new GsonBuilder().setPrettyPrinting().create(); String
	 * jsonResponse = gson1.toJson(bean); String jsonRequest =
	 * gson1.toJson(requestBean); endtime = System.currentTimeMillis(); timetaken =
	 * (double) (endtime - starttime) / 1000; // String logText =
	 * "fetchUniformOrder:transaction logs||"+ sdf.format(date) + // "||"+ timetaken
	 * + "||"+jsonRequest+"||"+jsonResponse1 ; String logText =
	 * "fetchUniformOrderClassWiseDistributionMShiksha:transaction logs||IP- " +
	 * "||Request Time-" + sdf.format(date) + "||Time Taken" + timetaken +
	 * "||Request- " + jsonRequest.replaceAll("\\s+", "") + "||Response - " +
	 * jsonResponse.replaceAll("\\s+", ""); logger.info(logText); return
	 * jsonResponse;
	 * 
	 * }
	 */
}
