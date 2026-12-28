package com.mapit.sup.trade.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.trade.config.UniPayProperties;
import com.mapit.sup.trade.dto.UnipayPortalSsoResponse;
import com.mapit.sup.trade.service.UnipayPortalSsoService;

@RestController
@RequestMapping("/api/unipay/portal")
public class UnipayPortalSsoController {

    private final UnipayPortalSsoService unipayPortalSsoService;
    private final UniPayProperties properties;

    public UnipayPortalSsoController(
            UnipayPortalSsoService unipayPortalSsoService,
            UniPayProperties properties) {
        this.unipayPortalSsoService = unipayPortalSsoService;
        this.properties = properties;
    }

    @GetMapping("/sso-redirect")
    public ResponseEntity<UnipayPortalSsoResponse> getSsoRedirect(
            Authentication authentication) {
        if (authentication == null
                || !authentication.isAuthenticated()
                || "anonymousUser".equalsIgnoreCase(authentication.getName())) {
            return failure(HttpStatus.UNAUTHORIZED, "No active portal session");
        }

        String allowedUsername = properties.getSsoAllowedUsername();
        if (allowedUsername == null
                || !allowedUsername.trim().equalsIgnoreCase(authentication.getName().trim())) {
            return failure(
                    HttpStatus.FORBIDDEN,
                    "You are not authorized to open the UniPay portal");
        }

        return ResponseEntity.ok(
                unipayPortalSsoService.buildRedirectFor(authentication.getName()));
    }

    private ResponseEntity<UnipayPortalSsoResponse> failure(
            HttpStatus status, String message) {
        UnipayPortalSsoResponse response = new UnipayPortalSsoResponse();
        response.setSuccess(false);
        response.setMessage(message);
        return ResponseEntity.status(status).body(response);
    }
}
