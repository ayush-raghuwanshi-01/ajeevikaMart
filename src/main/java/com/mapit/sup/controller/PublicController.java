package com.mapit.sup.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.mapit.sup.service.DemographyService;

@Controller
public class PublicController {

	public static final Logger logger = LoggerFactory.getLogger(PublicController.class);

	@Autowired
	DemographyService demographyService;

	/*@RequestMapping(value = "registerNewAccount", method = RequestMethod.GET)
	public ModelAndView viewNewAccountRegistrationForm(HttpServletRequest request, Model model,
			HttpServletResponse response) {

		logger.info("Displaying New Account Registration Form");

		// Cache Control
		String headerValue = CacheControl.maxAge(10, TimeUnit.SECONDS).getHeaderValue();
		response.addHeader("Cache-Control", headerValue);
		 DemographyBean dd= CommonData.getInstance().demography.get(2L);
		System.out.println(dd.getDemoGraphyNameEnglish());
		ModelAndView modelAndView = new ModelAndView("registerNewAccount");
		return modelAndView;
	}
	*/
	
	

}