package com.mapit.sup.trade.serviceimpl;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.entity.UrlEncodedFormEntity;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
//import org.apache.http.NameValuePair;
//import org.apache.http.client.config.RequestConfig;
//import org.apache.http.client.entity.UrlEncodedFormEntity;
//import org.apache.http.client.methods.CloseableHttpResponse;
//import org.apache.http.client.methods.HttpGet;
//import org.apache.http.client.methods.HttpPost;
//import org.apache.http.client.utils.URIBuilder;
//import org.apache.http.impl.client.CloseableHttpClient;
//import org.apache.http.impl.client.HttpClients;
//import org.apache.http.message.BasicNameValuePair;
import org.apache.hc.core5.http.NameValuePair;
import org.apache.hc.core5.http.message.BasicNameValuePair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.config.GupshupConfig;
import com.mapit.sup.trade.entity.WhatsappTemplateEntity;
import com.mapit.sup.trade.enums.WhatsappEvent;
import com.mapit.sup.trade.repository.WhatsappTemplateRepository;
import com.mapit.sup.trade.service.SendWhatsappMessageNotifications;
import com.mapit.sup.util.WhatsappTemplateUtil;

@Service
public class SendWhatsappMessage implements SendWhatsappMessageNotifications {

    private static final Logger log =
            LoggerFactory.getLogger(SendWhatsappMessage.class);

    private final WhatsappTemplateRepository templateRepository;
    private final GupshupConfig gupshupConfig;

    public SendWhatsappMessage(
            WhatsappTemplateRepository templateRepository,
            GupshupConfig gupshupConfig) {
        this.templateRepository = templateRepository;
        this.gupshupConfig = gupshupConfig;
    }

    
     // entry point
     
    @Override
    @Async
    public void sendWhatsappMessage(
            WhatsappEvent event,
            String languageCode,
            String mobileNumber,
            List<String> variables) {

        try {
        	mobileNumber = normalizeMobile(mobileNumber);
        	validateInput(event, languageCode, mobileNumber);


            WhatsappTemplateEntity template =
                    resolveTemplate(event, languageCode);

            String finalMessage =
                    WhatsappTemplateUtil.applyVariables(
                            template.getMessageText(),
                            variables
                    );

            callGupshup(
                    finalMessage,
                    mobileNumber,
                    event,
                    template.getTemplateId()
            );

        } catch (Exception ex) {
            log.error(
                "WhatsApp send failed | event={} | mobile={}",
                event,
                maskMobile(mobileNumber),
                ex
            );
        }
    }

  
     // Template resolver with language fallback (hi → en)
     
    private WhatsappTemplateEntity resolveTemplate(
            WhatsappEvent event,
            String languageCode) {

        Optional<WhatsappTemplateEntity> template =
                templateRepository
                        .findByEventAndLanguageCodeAndIsActive(
                                event.dbValue(),
                                languageCode,
                                true
                        );

        if (!template.isPresent() && !"en".equalsIgnoreCase(languageCode)) {
            log.warn(
                "Template not found for event={} lang={}, falling back to EN",
                event, languageCode
            );
            template =
                    templateRepository
                            .findByEventAndLanguageCodeAndIsActive(
                                    event.dbValue(),
                                    "en",
                                    true
                            );
        }

        return template.orElseThrow(() ->
                new IllegalStateException(
                        "No WhatsApp template found for event=" + event
                )
        );
    }

   
     //  Gupshup API call
     
    private void callGupshup(
            String message,
            String mobileNumber,
            WhatsappEvent event,
            String templateId) {

//        RequestConfig requestConfig = RequestConfig.custom()
//                .setConnectTimeout(5000)
//                .setSocketTimeout(5000)
//                .setConnectionRequestTimeout(5000)
//                .build();

    	RequestConfig requestConfig = RequestConfig.custom()
    		    .setConnectTimeout(5, TimeUnit.SECONDS)
    		    .setResponseTimeout(5, TimeUnit.SECONDS)
    		    .setConnectionRequestTimeout(5, TimeUnit.SECONDS)
    		    .build();
    	
        try (CloseableHttpClient httpClient =
                     HttpClients.custom()
                             .setDefaultRequestConfig(requestConfig)
                             .build()) {

            HttpPost httpPost =
                    new HttpPost(gupshupConfig.getBaseUrl());

            httpPost.setHeader(
                    "Content-Type",
                    "application/x-www-form-urlencoded"
            );

            List<NameValuePair> params = new ArrayList<>();
            params.add(new BasicNameValuePair("userid", gupshupConfig.getUserId()));
            params.add(new BasicNameValuePair("password", gupshupConfig.getPassword()));
            params.add(new BasicNameValuePair("send_to", mobileNumber));
            params.add(new BasicNameValuePair("v", gupshupConfig.getVersion()));
            params.add(new BasicNameValuePair("format", "json"));
            params.add(new BasicNameValuePair("msg_type", "TEXT"));
            params.add(new BasicNameValuePair("method", "SENDMESSAGE"));
            params.add(new BasicNameValuePair("msg", message));

            httpPost.setEntity(
                    new UrlEncodedFormEntity(params, StandardCharsets.UTF_8)
            );

            try (CloseableHttpResponse response =
                         httpClient.execute(httpPost)) {

                int statusCode = response.getCode();

                if (statusCode != 200) {
                    throw new RuntimeException(
                            "WhatsApp send failed. HTTP Status=" + statusCode
                    );
                }

                log.info(
                    "WhatsApp sent | event={} | templateId={} | mobile={}",
                    event,
                    templateId,
                    maskMobile(mobileNumber)
                );
            }

        } catch (Exception ex) {
            throw new RuntimeException("WhatsApp API error", ex);
        }
    }

    
     // Input validation
    
    private void validateInput(
            WhatsappEvent event,
            String languageCode,
            String mobileNumber) {

        if (event == null) {
            throw new IllegalArgumentException("Event is mandatory");
        }
        if (languageCode == null || languageCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Language code is mandatory");
        }
        if (mobileNumber == null || !mobileNumber.matches("^91\\d{10}$")) {
            throw new IllegalArgumentException("Invalid mobile number");
        }
    }

    private String maskMobile(String mobile) {
        if (mobile == null || mobile.length() < 4) {
            return "XXXX";
        }
        return "XXXX" + mobile.substring(mobile.length() - 4);
    }
    private String normalizeMobile(String mobileNumber) {

        if (mobileNumber == null) {
            throw new IllegalArgumentException("Mobile number is null");
        }

        mobileNumber = mobileNumber.trim();

        // If 10 digit, auto add country code
        if (mobileNumber.matches("^\\d{10}$")) {
            return "91" + mobileNumber;
        }

        // If already with country code
        if (mobileNumber.matches("^91\\d{10}$")) {
            return mobileNumber;
        }

        throw new IllegalArgumentException("Invalid mobile number format");
    }

}