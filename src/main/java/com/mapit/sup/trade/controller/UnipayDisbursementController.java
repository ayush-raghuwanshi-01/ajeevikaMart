package com.mapit.sup.trade.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.trade.dto.UnipayTokenResult;
import com.mapit.sup.trade.service.UnipayAuthService;
import com.mapit.sup.trade.service.UnipayUserKeyResolverService;

@RestController
@RequestMapping("/api/unipay/disbursement")
public class UnipayDisbursementController {

    private final UnipayAuthService authService;
    private final UnipayUserKeyResolverService keyResolver;

    public UnipayDisbursementController(UnipayAuthService authService,
                                        UnipayUserKeyResolverService keyResolver) {
        this.authService = authService;
        this.keyResolver = keyResolver;
    }

    @GetMapping("/auth-token")
    public ResponseEntity<UnipayTokenResult> getAuthToken(
            @RequestParam(value = "type", defaultValue = "push") String type) {
        return ResponseEntity.ok(authService.getTokenDetails(resolveUserKeyByType(type)));
    }

    @GetMapping("/refresh-auth-token")
    public ResponseEntity<String> refreshAuthToken(
            @RequestParam(value = "type", defaultValue = "push") String type) {
        return ResponseEntity.ok(authService.refreshToken(resolveUserKeyByType(type)));
    }

    private String resolveUserKeyByType(String type) {
        if ("signatory".equalsIgnoreCase(type)) {
            return keyResolver.resolveSignatoryUserKey(null);
        }
        if ("sync".equalsIgnoreCase(type)) {
            return keyResolver.resolveSyncUserKey(null);
        }
        return keyResolver.resolvePushUserKey(null);
    }
}
