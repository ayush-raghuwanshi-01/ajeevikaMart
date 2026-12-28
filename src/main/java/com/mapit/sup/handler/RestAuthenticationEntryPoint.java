package com.mapit.sup.handler;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mapit.sup.config.ApiMessageTranslator;
import com.mapit.sup.trade.dto.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RestAuthenticationEntryPoint implements AuthenticationEntryPoint {

	private static final Logger logger = LoggerFactory.getLogger(RestAuthenticationEntryPoint.class);
	private final ObjectMapper mapper = new ObjectMapper();
	private final ApiMessageTranslator messageTranslator;

	public RestAuthenticationEntryPoint(ApiMessageTranslator messageTranslator) {
		this.messageTranslator = messageTranslator;
	}

	@Override
	public void commence(HttpServletRequest req, HttpServletResponse res, AuthenticationException ex)
			throws IOException {
		logger.warn("[AUTH] ENTRYPOINT 401 for URI='{}' type='{}'", req.getRequestURI(),
				ex.getClass().getSimpleName());

		res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		res.setCharacterEncoding("UTF-8");
		res.setContentType("application/json;charset=UTF-8");
		res.setHeader("Cache-Control", "no-store");
		res.setHeader("Pragma", "no-cache");

		mapper.writeValue(res.getWriter(), ApiResponse.fail(messageTranslator.translate("User is not logged in")));
	}
}
