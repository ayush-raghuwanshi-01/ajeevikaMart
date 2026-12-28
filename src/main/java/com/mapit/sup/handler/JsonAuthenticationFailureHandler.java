package com.mapit.sup.handler;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import com.mapit.sup.config.ApiMessageTranslator;
import com.mapit.sup.filter.JsonUsernamePasswordAuthenticationFilter;
import com.mapit.sup.trade.dto.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class JsonAuthenticationFailureHandler implements AuthenticationFailureHandler {

    private static final Logger logger = LoggerFactory.getLogger(JsonAuthenticationFailureHandler.class);
    private final ObjectMapper mapper = new ObjectMapper();
    private final ApiMessageTranslator messageTranslator;

    public JsonAuthenticationFailureHandler(ApiMessageTranslator messageTranslator) {
        this.messageTranslator = messageTranslator;
    }

    @Override
    public void onAuthenticationFailure(HttpServletRequest req, HttpServletResponse res,
                                        org.springframework.security.core.AuthenticationException ex)
            throws IOException {

        // Never send ex.getMessage() to client
        // Log internally for debugging
        logger.warn("[AUTH] LOGIN FAILED: {}", ex.getClass().getSimpleName());

        int status = HttpServletResponse.SC_BAD_REQUEST;
        ApiResponse<Object> body;

        if (ex instanceof AuthenticationServiceException &&
                "INVALID_LOGIN_PAYLOAD".equalsIgnoreCase(ex.getMessage())) {

            body = new ApiResponse<>(false, messageTranslator.translate("Invalid login payload"), null);

        } else if (Boolean.TRUE.equals(
                req.getAttribute(JsonUsernamePasswordAuthenticationFilter.ATTR_FORGOT_PASSWORD))) {

            // Forgot-password flow: password field carries OTP
            body = new ApiResponse<>(false, messageTranslator.translate("Invalid OTP. Please try again."), null);

        } else {
            // Normal login: wrong username/password
            body = new ApiResponse<>(false, messageTranslator.translate("Invalid username or password"), null);
        }

        res.setStatus(status);
        res.setCharacterEncoding("UTF-8");
        res.setContentType("application/json;charset=UTF-8");

        mapper.writeValue(res.getWriter(), body);
    }
}
