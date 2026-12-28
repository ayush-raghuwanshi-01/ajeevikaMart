package com.mapit.sup.handler;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mapit.sup.config.ApiMessageTranslator;
import com.mapit.sup.trade.dto.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Returns the standard storefront envelope for 403 Forbidden.
 */
@Component
public class RestAccessDeniedHandler implements AccessDeniedHandler {

	private static final Logger logger = LoggerFactory.getLogger(RestAccessDeniedHandler.class);
	private final ObjectMapper mapper = new ObjectMapper();
	private final ApiMessageTranslator messageTranslator;

	public RestAccessDeniedHandler(ApiMessageTranslator messageTranslator) {
		this.messageTranslator = messageTranslator;
	}

	@Override
	public void handle(HttpServletRequest request, HttpServletResponse response,
			AccessDeniedException accessDeniedException) throws IOException {
		logger.warn("[AUTH] ACCESS_DENIED 403 for URI='{}'", request.getRequestURI());
		response.setStatus(HttpServletResponse.SC_FORBIDDEN);
		response.setCharacterEncoding("UTF-8");
		response.setContentType("application/json;charset=UTF-8");
		response.setHeader("Cache-Control", "no-store");
		mapper.writeValue(response.getWriter(),
				ApiResponse.fail(messageTranslator.translate("Access denied")));
	}
}
