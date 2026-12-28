package com.mapit.sup.handler;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mapit.sup.authToken.AuthTokenEntity;
import com.mapit.sup.authToken.AuthTokenRepository;
import com.mapit.sup.authToken.TokenService;
import com.mapit.sup.config.ApiMessageTranslator;
import com.mapit.sup.dto.LoginSessionData;
import com.mapit.sup.entity.Users;
import com.mapit.sup.filter.JsonUsernamePasswordAuthenticationFilter;
import com.mapit.sup.service.Login2faService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.dto.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JsonAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private static final Logger logger = LoggerFactory.getLogger(JsonAuthenticationSuccessHandler.class);
    private final ObjectMapper mapper = new ObjectMapper();

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UserService userService;

    @Autowired
    private Login2faService login2faService;
    
    @Autowired
	private AuthTokenRepository tokenRepository;

    @Autowired
    private ApiMessageTranslator messageTranslator;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest req,
                                        HttpServletResponse res,
                                        Authentication auth) throws IOException {

        Users u = null;
        try {
            u = userService.findByUserName(auth.getName());
        } catch (Exception e) {
            logger.warn("[AUTH] User fetch failed after login success for username='{}'", auth.getName());
        }

        org.springframework.security.core.userdetails.UserDetails userDetails =
                new org.springframework.security.core.userdetails.User(
                        auth.getName(),
                        "",
                        auth.getAuthorities()
                );

        UsernamePasswordAuthenticationToken securityAuth =
                new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );

        SecurityContextHolder.getContext().setAuthentication(securityAuth);

        String roles = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(authority -> authority.startsWith("ROLE_"))
                .collect(Collectors.joining(","));

        // --- Decide login type ---
        // Normal login: forgotPassword not, sent → apply 2FA (OTP after password)
        // Forgot Password screen: forgotPassword=true → skip 2FA (OTP already used as password)
        boolean isForgotPasswordLogin = Boolean.TRUE.equals(
                req.getAttribute(JsonUsernamePasswordAuthenticationFilter.ATTR_FORGOT_PASSWORD));

        res.setStatus(HttpServletResponse.SC_OK);
        res.setCharacterEncoding("UTF-8");
        res.setContentType("application/json;charset=UTF-8");

        Long userId = (u != null ? u.getId() : null);
        String demography = (u != null ? u.getDistrict() : null);
        boolean forceChange = shouldForcePasswordChange(u);


        if (!isForgotPasswordLogin) {
        // Normal login → send 2FA OTP, return PENDING_2FA (no session token yet)
            try {
                if (u == null || StringUtils.isBlank(u.getMobileNo())) {
                    
                    mapper.writeValue(res.getWriter(), new ApiResponse<>(false,
                            messageTranslator.translate("Mobile number not registered. Cannot complete 2FA login."), null));
                    logger.warn("[AUTH] 2FA blocked — no mobile for username='{}'", auth.getName());
                    return;
                }

                login2faService.createAndSendOtp(u);

                SecurityContextHolder.clearContext();

                LoginSessionData pending = new LoginSessionData();
                pending.setLoginStep("PENDING_2FA");
                pending.setUsername(auth.getName());
                pending.setUserId(userId);
                pending.setRole(roles);
                pending.setDemography(demography);
                String apiOtp = login2faService.getOtpForApiResponse();
                if (StringUtils.isNotBlank(apiOtp)) {
                    pending.setOtp(apiOtp);
                }
                mapper.writeValue(res.getWriter(), new ApiResponse<>(true,
                        messageTranslator.translate("OTP sent to registered mobile number. Please verify to complete login."), pending));

                logger.info("[AUTH] LOGIN PENDING_2FA username='{}' roles='{}'", auth.getName(), roles);
                return;
            } catch (Exception e) {
                logger.error("[AUTH] Failed to start 2FA for username='{}'", auth.getName(), e);
                // LoginResponse fail = new LoginResponse(); fail.setStatus("FAIL");
                mapper.writeValue(res.getWriter(), new ApiResponse<>(false,
                        messageTranslator.translate("Unable to send login OTP. Please try again."), null));
                return;
            }
        }

        // Forgot Password login → issue token directly (no second OTP)
        String token = tokenService.createToken(securityAuth);
        res.setHeader("Authorization", "Bearer " + token);
        
        AuthTokenEntity tokenEntity = tokenRepository.findByTokenAndActive(token, true);
        LocalDateTime expiryTime = tokenEntity != null ? tokenEntity.getExpiryTime() : null;

        LoginSessionData body = new LoginSessionData();
        body.setLoginStep("SUCCESS");
        body.setUsername(auth.getName());
        body.setUserId(userId);
        body.setRole(roles);
        logger.info("role is : {}", roles);
        body.setToken(token);
        body.setDemography(demography);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        body.setExpiryTime(expiryTime != null ? expiryTime.format(formatter) : null);

        mapper.writeValue(res.getWriter(), new ApiResponse<>(true, messageTranslator.translate("Login Successful"), body));

        logger.info("[AUTH] LOGIN SUCCESS username='{}' roles='{}' forceChange={} forgotPassword={}",
                auth.getName(), roles, forceChange, isForgotPasswordLogin);
    }

    private boolean shouldForcePasswordChange(Users u) {
        if (u == null) return false;

        boolean forceChange = false;

        Date lastChanged = u.getPasswordLastChanged();
        if (lastChanged == null) {
            forceChange = true;
        } else {
            long diffMillis = new Date().getTime() - lastChanged.getTime();
            long diffDays = diffMillis / (1000L * 60 * 60 * 24);
            if (diffDays >= 30) {
                forceChange = true;
            }
        }

        if ("Y".equalsIgnoreCase(u.getForcePasswordChange())) {
            forceChange = true;
        }

        return forceChange;
    }
}
