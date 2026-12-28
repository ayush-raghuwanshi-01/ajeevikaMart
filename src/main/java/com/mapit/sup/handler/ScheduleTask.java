package com.mapit.sup.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.mapit.sup.controller.DepartmentController;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.DashBordService;
import com.mapit.sup.service.UniformOrderService;
import com.mapit.sup.trade.service.ReportService;

@Component
public class ScheduleTask {

	public static final Logger logger = LoggerFactory.getLogger(ScheduleTask.class);

@Autowired
CommonService commonService;

@Autowired
DashBordService dashBordService;

@Autowired
ReportService reportService;

@Autowired
UniformOrderService uniformOrderService;
@Autowired
DepartmentController  DepartmentController;
	
@Scheduled(cron = "0 30 01 * * ?")
public void updateCache() 
{
	logger.info("Update Cache Process Started..");
	 commonService.updateCache();
	 logger.info("Update Cache Process Ended..");
}


/*
 * @Scheduled(cron = "0 0/30 * * * ?") public void UpdateDashboardData() {
 * logger.info("Report generation Started.."); //Update Matrix report
 * dashBordService.generateMatrixReport(1L);
 * dashBordService.updateSchoolStudentCounts();
 * 
 * reportService.MpMartMatrixReport();
 * logger.info("Report generation Started.. Ended.."); }
 */

//@Scheduled(fixedDelay = 100000, initialDelay = 1000)
/*
 * public void SendNotificationInitialPayment() {
 * logger.info("notification sending..");
 * uniformOrderService.orderInitialPaymentNotification();
 * logger.info("Notification sending.."); }
 */

}
