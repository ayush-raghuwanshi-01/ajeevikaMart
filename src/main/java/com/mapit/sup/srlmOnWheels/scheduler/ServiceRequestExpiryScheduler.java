package com.mapit.sup.srlmOnWheels.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.srlmOnWheels.repository.ServiceRequestAssignmentRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceRequestRepository;

@Component
public class ServiceRequestExpiryScheduler {

    private static final Logger logger =
            LoggerFactory.getLogger(ServiceRequestExpiryScheduler.class);

    private final ServiceRequestRepository serviceRequestRepository;

    private final ServiceRequestAssignmentRepository
            serviceRequestAssignmentRepository;

    public ServiceRequestExpiryScheduler(
            ServiceRequestRepository serviceRequestRepository,
            ServiceRequestAssignmentRepository serviceRequestAssignmentRepository) {

        this.serviceRequestRepository =
                serviceRequestRepository;

        this.serviceRequestAssignmentRepository =
                serviceRequestAssignmentRepository;
    }

    @Transactional
    @Scheduled(cron = "0 0 10-18 * * *")
    public void expireRequests() {

        try {

            logger.info("SR Expiry Scheduler Started");

            int expiredRequests =
                    serviceRequestRepository
                            .expireServiceRequests();

            int expiredAssignments =
                    serviceRequestAssignmentRepository
                            .expireAssignments();

            logger.info(
                    "Expired Requests Count : {}",
                    expiredRequests);

            logger.info(
                    "Expired Assignments Count : {}",
                    expiredAssignments);

            logger.info("SR Expiry Scheduler Completed");

        } catch (Exception e) {

            logger.error(
                    "Error while expiring SR",
                    e);
        }
    }
}