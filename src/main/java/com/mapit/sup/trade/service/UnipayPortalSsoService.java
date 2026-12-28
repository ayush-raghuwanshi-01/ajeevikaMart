package com.mapit.sup.trade.service;

import com.mapit.sup.trade.dto.UnipayPortalSsoResponse;

public interface UnipayPortalSsoService {
    UnipayPortalSsoResponse buildRedirectFor(String authenticatedUsername);
}
