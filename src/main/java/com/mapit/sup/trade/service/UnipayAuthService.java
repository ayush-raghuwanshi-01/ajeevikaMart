package com.mapit.sup.trade.service;

import com.mapit.sup.trade.dto.UnipayTokenResult;

public interface UnipayAuthService {
    String getValidToken(String userKey);
    String refreshToken(String userKey);
    UnipayTokenResult getTokenDetails(String userKey);
}
