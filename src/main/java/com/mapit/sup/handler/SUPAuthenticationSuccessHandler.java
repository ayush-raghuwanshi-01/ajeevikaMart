package com.mapit.sup.handler;

import java.io.IOException;
import java.util.Collection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.mapit.sup.constants.Constants;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.util.LoggedInUserDetailsUtill;

@Component
public class SUPAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
	
	@Autowired
	private CustomerRepository customerRepository;

	public static final Logger logger = LoggerFactory.getLogger(SUPAuthenticationSuccessHandler.class);

	private RedirectStrategy redirectStrategy = new DefaultRedirectStrategy();

	public void onAuthenticationSuccess(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse,
			Authentication authentication) throws IOException, ServletException {

		SecurityContextHolder.getContext().setAuthentication(authentication);

		String remoteAddr = httpServletRequest.getHeader("X-Forwarded-For");
		if (remoteAddr == null || "".equals(remoteAddr)) {
			remoteAddr = httpServletRequest.getRemoteAddr();
		}
		logger.info("User - " + authentication.getName() + ", Role - " + authentication.getAuthorities().toString()
				+ " - User Logged In Successfully from System IP: " + remoteAddr);

		String targetUrl = "";
		Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

		for (GrantedAuthority authority : authorities) {

			String role = authority.getAuthority();

			if (Constants.ROLE_ADMIN.equals(role)) {
				targetUrl = "/admin/home#/welcome";
				break;
			} else if (Constants.ROLE_DEPARTMENT.equals(role)) {
				LoggedInUserDetailsUtill.removeLoggedInUserSession(httpServletRequest);
				targetUrl = "/department/home#/welcome";
				break;
			
		} else if (Constants.ROLE_WAREHOUSE.equals(role)) {
			LoggedInUserDetailsUtill.removeLoggedInUserSession(httpServletRequest);
			targetUrl = "/department/home#/welcome";
			break;
		}
			
			else if (Constants.ROLE_CUSTOMER.equals(role)) {
				LoggedInUserDetailsUtill.removeLoggedInUserSession(httpServletRequest);
				
//				Customer customer = customerRepository.findByEmailId(authentication.getName());
//				if(customer!=null && customer.getCustomerType().equals(Constants.SELLER)) {
//					targetUrl = "/seller/home#/welcome";
//				}else {
					String url = (String) httpServletRequest.getSession().getAttribute("requestedUrl");
				
				logger.info("Handler url : "+url);
					
				if(url != null && url.equals("")==false) {
					targetUrl = url;
					}else {
						targetUrl = "/mpmart/index#/home";
					}
				
				break;
		}
			/*
				 * else if (Constants.ROLE_CUSTOMER.equals(role)) {
				 * LoggedInUserDetailsUtill.removeLoggedInUserSession(httpServletRequest);
				 * 
				 * Customer customer =
				 * customerRepository.findByEmailId(authentication.getName()); if(customer!=null
				 * && customer.getCustomerType().equals(Constants.SELLER)) { targetUrl =
				 * "/seller/home#/welcome"; }else { String url = (String)
				 * httpServletRequest.getSession().getAttribute("requestedUrl");
				 * 
				 * logger.info("Handler url : "+url);
				 * 
				 * if(url != null && url.equals("")==false) { targetUrl = url; }else { targetUrl
				 * = "/mpmart/index#/home"; } } break; }
				 */ else {
				targetUrl = "/403";
			}
		}
		redirectStrategy.sendRedirect(httpServletRequest, httpServletResponse, targetUrl);
	}

	public RedirectStrategy getRedirectStrategy() {
		return redirectStrategy;
	}

	public void setRedirectStrategy(RedirectStrategy redirectStrategy) {
		this.redirectStrategy = redirectStrategy;
	}
}
