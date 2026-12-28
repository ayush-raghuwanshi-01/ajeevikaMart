package com.mapit.sup.whatsapp;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WhatsAppClient {

    private static final Logger log = LoggerFactory.getLogger(WhatsAppClient.class);

    private final RestTemplate restTemplate;
    private final WhatsAppProperties props;

    public WhatsAppClient(RestTemplate whatsappRestTemplate, WhatsAppProperties props) {
        this.restTemplate = whatsappRestTemplate;
        this.props = props;
    }

    public void sendOtpTemplate(String toE164, String otp) {
        if (!props.isEnabled()) return;

        if (props.getPhoneNumberId() == null || props.getAccessToken() == null) {
            throw new IllegalStateException("WhatsApp phoneNumberId/accessToken not configured");
        }

        String url = props.getBaseUrl() + "/" + props.getPhoneNumberId() + "/messages";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // ✅ Java 8 / old Spring compatible (instead of setBearerAuth)
        headers.set("Authorization", "Bearer " + props.getAccessToken());

        // ===== Build Template Payload (Java 8 compatible, no List.of / Map.of) =====

        Map<String, Object> bodyParam = new HashMap<String, Object>();
        bodyParam.put("type", "text");
        bodyParam.put("text", otp);

        Map<String, Object> bodyComponent = new HashMap<String, Object>();
        bodyComponent.put("type", "body");
        bodyComponent.put("parameters", Collections.singletonList(bodyParam));

        Map<String, Object> language = new HashMap<String, Object>();
        language.put("code", props.getLanguageCode());

        Map<String, Object> template = new HashMap<String, Object>();
        template.put("name", props.getOtpTemplateName());
        template.put("language", language);
        template.put("components", Collections.singletonList(bodyComponent));

        Map<String, Object> payload = new HashMap<String, Object>();
        payload.put("messaging_product", "whatsapp");
        payload.put("to", toE164);
        payload.put("type", "template");
        payload.put("template", template);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<Map<String, Object>>(payload, headers);

        try {
            ResponseEntity<String> resp = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
            log.info("WhatsApp OTP sent to {}, status={}, body={}", toE164, resp.getStatusCode(), resp.getBody());
        } catch (Exception ex) {
            log.error("WhatsApp OTP failed for {} : {}", toE164, ex.getMessage(), ex);
        }
    }
}
