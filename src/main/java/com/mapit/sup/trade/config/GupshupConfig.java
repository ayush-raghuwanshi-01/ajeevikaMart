package com.mapit.sup.trade.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GupshupConfig {

    @Value("${gupshup.base-url}")
    private String baseUrl;

    @Value("${gupshup.userid}")
    private String userId;

    @Value("${gupshup.password}")
    private String password;

    @Value("${gupshup.version}")
    private String version;

    public String getBaseUrl() { return baseUrl; }
    public String getUserId() { return userId; }
    public String getPassword() { return password; }
    public String getVersion() { return version; }

}
