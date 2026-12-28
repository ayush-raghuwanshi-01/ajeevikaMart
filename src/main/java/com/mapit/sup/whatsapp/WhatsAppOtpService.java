package com.mapit.sup.whatsapp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class WhatsAppOtpService {

    private static final Logger log = LoggerFactory.getLogger(WhatsAppOtpService.class);

    private final WhatsAppClient client;
    private final WhatsAppProperties props;

    public WhatsAppOtpService(WhatsAppClient client, WhatsAppProperties props) {
        this.client = client;
        this.props = props;
    }

    public void sendOtp(String mobileNo, String otp) {
        if (!props.isEnabled()) {
            log.debug("WhatsApp disabled, skipping sendOtp");
            return;
        }
        String toE164 = WhatsAppUtil.toE164(mobileNo, props.getDefaultCountryCode());
        client.sendOtpTemplate(toE164, otp);
    }
}
