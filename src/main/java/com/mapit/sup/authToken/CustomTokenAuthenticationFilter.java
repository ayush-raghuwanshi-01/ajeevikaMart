package com.mapit.sup.authToken;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * 
 * @author Manoj Sethiya
 */
@Component
public class CustomTokenAuthenticationFilter extends OncePerRequestFilter {

	public static final Logger logger = LoggerFactory.getLogger(CustomTokenAuthenticationFilter.class);

	@Autowired
	private TokenService tokenService;

	@Autowired
	@Qualifier("securityUserDetailsService")
	private UserDetailsService userDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String header = request.getHeader("Authorization");

		if (header != null && header.startsWith("Bearer ")) {

			String tokenValue = header.substring(7);

			try {
				String username = tokenService.validateToken(tokenValue);

				logger.info("Token received");
				logger.info("Username from token table: {}", username);

//				if (username == null) {
//					logger.warn("Expired or invalid token");
//					response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//					return; // STOP REQUEST
//				}

				if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

//					UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(username, null,
//							new ArrayList<GrantedAuthority>() // ✔ OLD SAFE
//					);
					//
					UserDetails userDetails = userDetailsService.loadUserByUsername(username);

					UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(userDetails,
							null, userDetails.getAuthorities());

					SecurityContextHolder.getContext().setAuthentication(auth);

				}
			} catch (Exception e) {
				logger.warn("Invalid token", e);
//				response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//				return;
			}

		}
		filterChain.doFilter(request, response);
	}

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) {
		String path = request.getServletPath();

		return path.startsWith("/api/auth/user-login") || path.startsWith("/api/auth/logout")
				|| path.startsWith("/api/auth/verify-2fa") || path.startsWith("/api/auth/resend-2fa")
//			        || path.startsWith("/mpmart")
				|| path.startsWith("/captcha") || path.startsWith("/srlm-on-wheels/unipay")
				|| path.startsWith("/forgotpassword");
	}

}
