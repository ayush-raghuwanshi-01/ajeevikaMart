package com.mapit.sup.srlmOnWheels.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.mapit.sup.srlmOnWheels.serviceImpl.UnipayWheelsPaymentServiceImpl;

@Component
public class WheelsUniPayStatusQueryScheduler {

    private final UnipayWheelsPaymentServiceImpl service;

    public WheelsUniPayStatusQueryScheduler(UnipayWheelsPaymentServiceImpl service) {
        this.service = service;
    }

    @Scheduled(fixedDelay = 5 * 60 * 1000, initialDelay = 5 * 60 * 1000)
    public void run() {
        service.runStatusQueryForPendingRequests(30);
    }
}
