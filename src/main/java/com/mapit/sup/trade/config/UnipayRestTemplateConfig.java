package com.mapit.sup.trade.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class UnipayRestTemplateConfig {

    @Bean
    @Qualifier("unipayRestTemplate")
    public RestTemplate unipayRestTemplate() {
        return new RestTemplate();
    }
}