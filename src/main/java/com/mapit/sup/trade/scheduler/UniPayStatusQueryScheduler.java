package com.mapit.sup.trade.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.mapit.sup.trade.serviceimpl.UniPayPaymentServiceImpl;

@Component
public class UniPayStatusQueryScheduler {

    private final UniPayPaymentServiceImpl service;

    public UniPayStatusQueryScheduler(UniPayPaymentServiceImpl service) {
        this.service = service;
    }

    // ✅ Every 5 minutes: check pending older than 30 mins
    @Scheduled(fixedDelay = 5 * 60 * 1000 , initialDelay = 5 * 60 * 1000)
    public void run() {
        service.runStatusQueryForPendingRequests(30);
    }
}
