package com.mapit.sup.validator;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.mapit.sup.bean.ForgotPasswordBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.entity.Users;
import com.mapit.sup.service.UserService;

@Component
public class ForgotPasswordValidator implements Validator {
	
	public static final Logger logger = LoggerFactory.getLogger(ForgotPasswordValidator.class);

	@Autowired
	private UserService userService;

	@Override
	public boolean supports(Class<?> clazz) {
		return ForgotPasswordBean.class.equals(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {

		ForgotPasswordBean forgotpasswordBean = (ForgotPasswordBean) target;

		if (!StringUtils.isEmpty(forgotpasswordBean.getMobileNumber())) {

			Users user = userService.findByMobileNoAndStatus(forgotpasswordBean.getMobileNumber(),
					Constants.STATUS_ACTIVE);
			
			if (user == null) {
				errors.rejectValue("mobileNumber", "Pattern.forgotPasswordBean.mobileNumber");
			} else {
				try {
					String otp = forgotpasswordBean.getOtp();
					logger.info("otp is {}", otp);
					
					//userService.resetPassword(user.getMobileNo(),otp);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}
}
