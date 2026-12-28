//package com.mapit.sup.controller;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Controller;
//
//@Controller
//public class LoginController {
//
//	public static final Logger logger = LoggerFactory.getLogger(LoginController.class);
///*
//	@RequestMapping(value = "/login", method = RequestMethod.GET)
//	public String viewLogin(@RequestParam(value = "error", required = false) String error,
//			@RequestParam(value = "logout", required = false) String logout,
//			@RequestParam(value = "timeout", required = false) String timeout,
//			@RequestParam(value = "resetPassword", required = false) String resetPassword,
//			@RequestParam(value = "register", required = false) String register,
//			@RequestParam(value = "alreadyVerified", required = false) String alreadyVerified,
//			@RequestParam(value = "verificationSuccess", required = false) String verificationSuccess,
//			@RequestParam(value = "verificationError", required = false) String verificationError,
//			HttpServletRequest request, Model model) {
//		
//		if (error != null)
//			// model.addAttribute("error", "Your username and password is invalid.");
//			model.addAttribute("error", getErrorMessage(request, "SPRING_SECURITY_LAST_EXCEPTION"));
//
//		if (logout != null) {
//			LoggedInUserDetailsUtill.removeLoggedInUserSession(request);
//			model.addAttribute("message", "You've been logged out successfully.");
//		}
//
//		if (timeout != null) {
//			LoggedInUserDetailsUtill.removeLoggedInUserSession(request);
//			model.addAttribute("error", "Session expired. Please login again.");
//		}
//		if (resetPassword != null) {
//			model.addAttribute("message", "New password has been sent to your registered Email Address!");
//		}
//		if (register != null) {
//			model.addAttribute("message",
//					"Your account has been created. Please verify your email by following instructions sent to you in an email.");
//		}
//		if (alreadyVerified != null) {
//			model.addAttribute("error", "Email Already Verified.");
//		}
//		if (verificationSuccess != null) {
//			model.addAttribute("message",
//					"Email Verification Successful. Once Admin approves your account, You will get email notification.");
//		}
//		if (verificationError != null) {
//			model.addAttribute("error", "Invalid URL.");
//		}
//
////		String url = (String) request.getSession().getAttribute("loginUrl");
////		logger.info("loginUrl : " + url);
////		if (url != null && url.contains("mpmart")) {
////			return new ModelAndView("redirect:/mpmart/index#/customerLogin");
////		} else {
////			return new ModelAndView("login");
////		}
//		
//		return "login";
//	}
//
//	// customize the error message
//	private String getErrorMessage(HttpServletRequest request, String key) {
//
//		Exception exception = (Exception) request.getSession().getAttribute(key);
//
//		String error = "";
//
//		if (exception instanceof AuthenticationServiceException) {
//			error = exception.getMessage();
//		} else if (exception instanceof BadCredentialsException) {
//			error = "Invalid user name or password!";
//		} else if (exception instanceof LockedException) {
//			error = exception.getMessage();
//		} else {
//			error = exception.getMessage();
//		}
//
//		return error;
//	}
//
//	@RequestMapping(value = "/403", method = RequestMethod.GET)
//	public ModelAndView viewErrorPage(HttpServletRequest request) {
//
//		ModelAndView modelAndView = new ModelAndView("error/403");
//		return modelAndView;
//
//	}
//	
//	@PostMapping(value = "/removeSession")
//	@ResponseBody
//	public String removeSession(HttpServletRequest request) {
//		request.getSession().setAttribute("loginUrl", null); 
//		request.getSession().invalidate();
//		logger.info("after : " + (String) request.getSession().getAttribute("loginUrl"));
//		return "success";
//	}*/
//}
