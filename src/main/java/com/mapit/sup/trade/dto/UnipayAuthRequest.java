package com.mapit.sup.trade.dto;

public class UnipayAuthRequest {

    private String PortalKey;
    private String SecurityKey;
    private String UserKey;

    public UnipayAuthRequest() {
    }

    public UnipayAuthRequest(String portalKey, String securityKey, String userKey) {
        this.PortalKey = portalKey;
        this.SecurityKey = securityKey;
        this.UserKey = userKey;
    }

    public String getPortalKey() {
        return PortalKey;
    }

    public void setPortalKey(String portalKey) {
        PortalKey = portalKey;
    }

    public String getSecurityKey() {
        return SecurityKey;
    }

    public void setSecurityKey(String securityKey) {
        SecurityKey = securityKey;
    }

    public String getUserKey() {
        return UserKey;
    }

    public void setUserKey(String userKey) {
        UserKey = userKey;
    }
}
