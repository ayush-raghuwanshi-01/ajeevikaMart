package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.trade.enums.SmsEvent;

public interface SendSmsMessageNotifications {

    void sendSmsMessage(SmsEvent event,
                        String languageCode,
                        String mobileNumber,
                        List<String> variables);
}
