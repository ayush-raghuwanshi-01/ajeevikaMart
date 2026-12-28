package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.trade.enums.WhatsappEvent;


public interface SendWhatsappMessageNotifications {

    void sendWhatsappMessage(WhatsappEvent event,
                             String languageCode,
                             String mobileNumber,
                             List<String> variables);
}

