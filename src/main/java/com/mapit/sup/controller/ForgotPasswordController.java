package com.mapit.sup.controller;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.mapit.sup.bean.ForgotPasswordBean;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.validator.ForgotPasswordValidator;

@Controller
@RequestMapping(value = { "/setpassword/*"})
public class ForgotPasswordController {

	public static final Logger logger = LoggerFactory.getLogger(ForgotPasswordController.class);

	@Autowired
	ForgotPasswordValidator forgotPasswordValidator;
	
	@Autowired
	UserService userService;

	@PostMapping("/resetpassword")
	public ResponseEntity<ApiResponse<Object>> resetPassword(@RequestBody ForgotPasswordBean forgotPasswordBean,
			BindingResult bindingResult, HttpServletRequest request) throws SUPBusinessException {

		logger.info("Resetting password for mobile: {}", forgotPasswordBean.getMobileNumber());

		String captchaText = forgotPasswordBean.getCaptchaText();
		logger.info("captchaText: " + captchaText);
		
		String otp = forgotPasswordBean.getOtp();
		logger.info("otp is {}", otp);

		if(otp==null) {
			return ResponseEntity.ok(ApiResponse.fail("otp is null."));
		}

		// 🔹 Validate mobile number, send OTP, etc.
		forgotPasswordValidator.validate(forgotPasswordBean, bindingResult);
		
		if (bindingResult.hasErrors() == true) {
			return ResponseEntity.badRequest()
					.body(ApiResponse.fail("Invalid mobile number or input data."));
		}

		userService.resetPassword(
			    forgotPasswordBean.getUserId(),
			    forgotPasswordBean.getMobileNumber(),
			    otp
			);
		return ResponseEntity.ok(
				ApiResponse.ok("Your password has been reset successfully as OTP!", null));
	}

}
