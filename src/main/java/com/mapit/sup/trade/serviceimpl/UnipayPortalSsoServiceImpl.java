package com.mapit.sup.trade.serviceimpl;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.trade.config.UniPayProperties;
import com.mapit.sup.trade.dto.UnipayPortalSsoResponse;
import com.mapit.sup.trade.dto.UnipayTokenResult;
import com.mapit.sup.trade.exception.UnipayIntegrationException;
import com.mapit.sup.trade.service.UnipayAuthService;
import com.mapit.sup.trade.service.UnipayPortalSsoService;

@Service
public class UnipayPortalSsoServiceImpl implements UnipayPortalSsoService {

    private final UserRepository userRepository;
    private final UnipayAuthService unipayAuthService;
    private final UniPayProperties properties;

    public UnipayPortalSsoServiceImpl(
            UserRepository userRepository,
            UnipayAuthService unipayAuthService,
            UniPayProperties properties) {
        this.userRepository = userRepository;
        this.unipayAuthService = unipayAuthService;
        this.properties = properties;
    }

    @Override
    public UnipayPortalSsoResponse buildRedirectFor(String authenticatedUsername) {
        validateAuthenticatedUser(authenticatedUsername);
        validateConfiguration();

        if (!properties.getSsoAllowedUsername().trim()
                .equalsIgnoreCase(authenticatedUsername.trim())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You are not authorized to open the UniPay portal");
        }

        Users user = userRepository.findActiveByUsername(authenticatedUsername.trim());
        if (user == null) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Configured State Admin user was not found or is inactive");
        }

        String portalAdminUserKey = user.getUnipayUserKey();
        if (isBlank(portalAdminUserKey)) {
            throw new UnipayIntegrationException(
                    "UniPay Portal Admin user key is not mapped for portal user: "
                            + user.getUsername());
        }

        UnipayTokenResult tokenResult =
                unipayAuthService.getTokenDetails(portalAdminUserKey.trim());
        if (tokenResult == null || isBlank(tokenResult.getToken())) {
            throw new UnipayIntegrationException("Unable to generate UniPay SSO token");
        }

        String ssoEndpoint = normalizeBaseUrl(properties.getSsoBaseUrl())
                + "/SSOLogin.aspx";
        String redirectUrl = ssoEndpoint + "?token="
                + URLEncoder.encode(tokenResult.getToken(), StandardCharsets.UTF_8);

        UnipayPortalSsoResponse response = new UnipayPortalSsoResponse();
        response.setSuccess(true);
        response.setRedirectUrl(redirectUrl);
        response.setTokenExpiresAt(tokenResult.getExpiresAt());
        response.setMessage("UniPay portal redirect generated successfully");
        return response;
    }

    private void validateAuthenticatedUser(String username) {
        if (isBlank(username) || "anonymousUser".equalsIgnoreCase(username.trim())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "No active portal session");
        }
    }

    private void validateConfiguration() {
        if (Boolean.FALSE.equals(properties.getEnabled())) {
            throw new UnipayIntegrationException("UniPay integration is disabled");
        }
        if (isBlank(properties.getSsoAllowedUsername())) {
            throw new UnipayIntegrationException(
                    "unipay.ssoAllowedUsername is missing");
        }
        if (isBlank(properties.getSsoBaseUrl())) {
            throw new UnipayIntegrationException("unipay.ssoBaseUrl is missing");
        }
    }

    private String normalizeBaseUrl(String value) {
        String url = value.trim();
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
