package com.mapit.sup.trade.service;

public interface UnipayUserKeyResolverService {
    String resolveCurrentPortalUsername();
    String resolveAuditUsername(String providedUsername);
    String resolvePushUserKey(String providedUsername);
    String resolveSignatoryUserKey(String providedUsername);
    String resolveSyncUserKey(String providedUsername);
    Long resolveOfficeId(String providedUsername);
    String resolveDscReferenceKey(String providedUsername);
}
