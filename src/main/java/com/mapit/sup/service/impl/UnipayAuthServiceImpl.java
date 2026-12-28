package com.mapit.sup.service.impl;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mapit.sup.trade.config.UniPayProperties;
import com.mapit.sup.trade.dto.UnipayAuthRequest;
import com.mapit.sup.trade.dto.UnipayBaseResponse;
import com.mapit.sup.trade.dto.UnipayTokenResult;
import com.mapit.sup.trade.entity.UnipayApiLog;
import com.mapit.sup.trade.exception.UnipayIntegrationException;
import com.mapit.sup.trade.repository.UnipayApiLogRepository;
import com.mapit.sup.trade.service.UnipayAuthService;

@Service
public class UnipayAuthServiceImpl implements UnipayAuthService {

    private static final Logger log = LoggerFactory.getLogger(UnipayAuthServiceImpl.class);

    private final RestTemplate unipayRestTemplate;
    private final UniPayProperties properties;
    private final ObjectMapper objectMapper;
    private final UnipayApiLogRepository apiLogRepository;
    private final Map<String, TokenCacheEntry> tokenCache = new ConcurrentHashMap<>();
    private final Map<String, Object> tokenLocks = new ConcurrentHashMap<>();

    public UnipayAuthServiceImpl(
            @Qualifier("unipayRestTemplate") RestTemplate unipayRestTemplate,
            UniPayProperties properties,
            ObjectMapper objectMapper,
            UnipayApiLogRepository apiLogRepository) {
        this.unipayRestTemplate = unipayRestTemplate;
        this.properties = properties;
        this.objectMapper = objectMapper;
        this.apiLogRepository = apiLogRepository;
    }

    @Override
    public String getValidToken(String userKey) {
        validateRequiredConfig(userKey);
        TokenCacheEntry cached = tokenCache.get(userKey);
        if (isTokenUsable(cached)) return cached.token;

        Object lock = tokenLocks.computeIfAbsent(userKey, ignored -> new Object());
        synchronized (lock) {
            cached = tokenCache.get(userKey);
            if (isTokenUsable(cached)) return cached.token;
            return refreshToken(userKey);
        }
    }

    @Override
    public String refreshToken(String userKey) {
        if (Boolean.FALSE.equals(properties.getEnabled())) {
            throw new UnipayIntegrationException("UniPay disbursement integration is disabled");
        }
        validateRequiredConfig(userKey);

        String url = normalizeUrl(properties.getBaseUrl()) + "/api/auth";
        UnipayAuthRequest request = new UnipayAuthRequest(
                properties.getPortalKey(), properties.getSecretKey(), userKey);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        String safeRequest = buildSafeAuthRequestJson(userKey);
        try {
            ResponseEntity<UnipayBaseResponse> response = unipayRestTemplate.exchange(
                    url, HttpMethod.POST, new HttpEntity<>(request, headers), UnipayBaseResponse.class);

            UnipayBaseResponse body = response.getBody();
            if (body == null) {
                saveApiLog(url, safeRequest, null, "FAILED", "Empty response from UniPay auth");
                throw new UnipayIntegrationException("Empty response received from UniPay auth");
            }

            String safeResponse = buildSafeAuthResponseJson(body);
            if (!Boolean.TRUE.equals(body.getIsSuccess())) {
                saveApiLog(url, safeRequest, safeResponse, "FAILED", body.getMessage());
                throw new UnipayIntegrationException("UniPay auth failed: " + nullSafe(body.getMessage()));
            }

            String token = sanitizeToken(body.getResponseValue());
            if (isBlank(token)) {
                saveApiLog(url, safeRequest, safeResponse, "FAILED", "Token missing in auth response");
                throw new UnipayIntegrationException("Token missing in UniPay auth response");
            }

            LocalDateTime expiry = extractExpiryFromJwt(token);
            if (expiry == null) expiry = LocalDateTime.now().plusMinutes(4);
            tokenCache.put(userKey, new TokenCacheEntry(token, expiry));

            saveApiLog(url, safeRequest, safeResponse, "SUCCESS", body.getMessage());
            log.info("UniPay auth token generated | userKey={} | expiresAt={}", mask(userKey), expiry);
            return token;
        } catch (UnipayIntegrationException e) {
            throw e;
        } catch (Exception e) {
            saveApiLog(url, safeRequest, null, "FAILED", e.getMessage());
            throw new UnipayIntegrationException("Failed to authenticate with UniPay", e);
        }
    }

    @Override
    public UnipayTokenResult getTokenDetails(String userKey) {
        String token = getValidToken(userKey);
        TokenCacheEntry entry = tokenCache.get(userKey);
        return new UnipayTokenResult(token, entry == null ? null : entry.expiresAt,
                "UniPay token fetched successfully");
    }

    private boolean isTokenUsable(TokenCacheEntry entry) {
        return entry != null && !isBlank(entry.token) && entry.expiresAt != null
                && LocalDateTime.now().isBefore(entry.expiresAt.minusSeconds(30));
    }

    private void validateRequiredConfig(String userKey) {
        if (isBlank(properties.getBaseUrl())) throw new UnipayIntegrationException("unipay.baseUrl is missing");
        if (isBlank(properties.getPortalKey())) throw new UnipayIntegrationException("unipay.portalKey is missing");
        if (isBlank(properties.getSecretKey())) throw new UnipayIntegrationException("unipay.secretKey is missing");
        if (isBlank(userKey)) throw new UnipayIntegrationException("UniPay user key is missing");
    }

    private String sanitizeToken(String value) {
        if (value == null) return null;
        String token = value.trim();
        if (token.startsWith("\"") && token.endsWith("\"") && token.length() >= 2) {
            token = token.substring(1, token.length() - 1);
        }
        return token.replace("\\\"", "\"").trim();
    }

    private LocalDateTime extractExpiryFromJwt(String jwt) {
        try {
            String[] parts = jwt.split("\\.");
            if (parts.length < 2) return null;
            byte[] bytes = Base64.getUrlDecoder().decode(parts[1]);
            JsonNode payload = objectMapper.readTree(new String(bytes, StandardCharsets.UTF_8));
            if (!payload.has("exp")) return null;
            return LocalDateTime.ofInstant(
                    Instant.ofEpochSecond(payload.get("exp").asLong()), ZoneId.systemDefault());
        } catch (Exception ignored) {
            return null;
        }
    }

    private String buildSafeAuthRequestJson(String userKey) {
        Map<String, String> safe = new LinkedHashMap<>();
        safe.put("PortalKey", mask(properties.getPortalKey()));
        safe.put("SecurityKey", mask(properties.getSecretKey()));
        safe.put("UserKey", mask(userKey));
        return toJson(safe);
    }

    private String buildSafeAuthResponseJson(UnipayBaseResponse body) {
        Map<String, Object> safe = new LinkedHashMap<>();
        safe.put("isSuccess", body.getIsSuccess());
        safe.put("message", body.getMessage());
        safe.put("responseValue", isBlank(body.getResponseValue()) ? null : "***TOKEN_REDACTED***");
        return toJson(safe);
    }

    private String toJson(Object value) {
        try { return objectMapper.writeValueAsString(value); }
        catch (Exception ignored) { return "{}"; }
    }

    private String normalizeUrl(String url) {
        if (isBlank(url)) throw new UnipayIntegrationException("UniPay base URL is not configured");
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    private String mask(String value) {
        if (value == null || value.length() < 8) return "****";
        return value.substring(0, 4) + "****" + value.substring(value.length() - 4);
    }

    private String nullSafe(String value) { return value == null ? "" : value; }
    private boolean isBlank(String value) { return value == null || value.trim().isEmpty(); }

    private void saveApiLog(String url, String requestPayload, String responsePayload,
                            String status, String message) {
        try {
            UnipayApiLog entity = new UnipayApiLog();
            entity.setApiName("AUTH");
            entity.setHttpMethod("POST");
            entity.setEndpoint(url);
            entity.setApiUrl(url);
            entity.setRequestPayload(requestPayload);
            entity.setResponsePayload(responsePayload);
            entity.setApiStatus(status);
            entity.setIsSuccess("SUCCESS".equalsIgnoreCase(status));
            entity.setResponseCode("SUCCESS".equalsIgnoreCase(status) ? "200" : "500");
            entity.setRemarks(message);
            entity.setCreatedBy("SYSTEM");
            apiLogRepository.save(entity);
        } catch (Exception ex) {
            log.warn("Unable to save UniPay auth log: {}", ex.getMessage());
        }
    }

    private static final class TokenCacheEntry {
        private final String token;
        private final LocalDateTime expiresAt;
        private TokenCacheEntry(String token, LocalDateTime expiresAt) {
            this.token = token;
            this.expiresAt = expiresAt;
        }
    }
}
