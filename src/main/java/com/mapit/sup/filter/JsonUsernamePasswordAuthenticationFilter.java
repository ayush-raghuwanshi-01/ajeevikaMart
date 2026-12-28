package com.mapit.sup.filter;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

public class JsonUsernamePasswordAuthenticationFilter extends UsernamePasswordAuthenticationFilter {

   
    /**
     * Request attribute — set to true when body contains forgotPassword = "true".
     * Success handler reads this to skip 2FA on Forgot Password flow.
     */
    public static final String ATTR_FORGOT_PASSWORD = "forgotPasswordFlow";

    private static final Logger logger = LoggerFactory.getLogger(JsonUsernamePasswordAuthenticationFilter.class);

    private final ObjectMapper mapper = new ObjectMapper();

    public JsonUsernamePasswordAuthenticationFilter(
            org.springframework.security.authentication.AuthenticationManager authenticationManager) {
        super.setAuthenticationManager(authenticationManager);
        setFilterProcessesUrl("/api/auth/user-login");
        setUsernameParameter("username");
        setPasswordParameter("password");
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
            throws AuthenticationException {

        logger.info("[AUTH] JSON LOGIN HIT: {}", request.getRequestURI());

        String username;
        String password;
        boolean isForgotPasswordFlow = false;

        if (isJson(request)) {
            try {
                Map<String, Object> body = mapper.readValue(
                        request.getInputStream(),
                        new TypeReference<Map<String, Object>>() {}
                );

                username = body.get(getUsernameParameter()) == null ? "" : String.valueOf(body.get(getUsernameParameter()));
                password = body.get(getPasswordParameter()) == null ? "" : String.valueOf(body.get(getPasswordParameter()));
                isForgotPasswordFlow = isTrue(body.get("forgotPasswordFlow"));

            } catch (IOException e) {
                logger.warn("[AUTH] Invalid JSON payload for login");
                throw new AuthenticationServiceException("INVALID_LOGIN_PAYLOAD", e);
            }
        } else {
            username = obtainUsername(request);
            password = obtainPassword(request);
            if (username == null) username = "";
            if (password == null) password = "";
            //isForgotPasswordLogin = isTrue(request.getParameter());
        }

        username = username.trim();

        if (username.isEmpty() || password.isEmpty()) {
            throw new BadCredentialsException("Invalid username or password");
        }

        // Pass flag to success handler (Forgot Password flow skips 2FA)
        if (isForgotPasswordFlow) {
            request.setAttribute(ATTR_FORGOT_PASSWORD, Boolean.TRUE);
        }
			else{
 			request.setAttribute(ATTR_FORGOT_PASSWORD, Boolean.FALSE);
			}

        UsernamePasswordAuthenticationToken authRequest =
                new UsernamePasswordAuthenticationToken(username, password);

        setDetails(request, authRequest);
        logger.info("[AUTH] Authenticating user forgotPassword={}", isForgotPasswordFlow);
        return this.getAuthenticationManager().authenticate(authRequest);
    }

    /** Returns true when value is boolean true or string "true" (case-insensitive). */
    private boolean isTrue(Object value) {
        if (value == null) {
            return false;
        }
        if (value instanceof Boolean) {
            return (Boolean) value;
        }
        return "true".equalsIgnoreCase(String.valueOf(value).trim());
    }

    private boolean isJson(HttpServletRequest request) {
        String ct = request.getContentType();
        return ct != null && ct.toLowerCase().contains("application/json");
    }
}
