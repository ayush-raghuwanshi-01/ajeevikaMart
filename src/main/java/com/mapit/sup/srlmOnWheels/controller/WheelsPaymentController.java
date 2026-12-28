package com.mapit.sup.srlmOnWheels.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mapit.sup.srlmOnWheels.dto.UniPayIWheelsInitiateResponse;
import com.mapit.sup.srlmOnWheels.dto.UniPayIWheelsPaymentResponseDTO;
import com.mapit.sup.srlmOnWheels.entity.WheelsUniPayTxn;
import com.mapit.sup.srlmOnWheels.service.UnipayWheelsPaymentService;
import com.mapit.sup.srlmOnWheels.serviceImpl.UnipayWheelsPaymentServiceImpl;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/srlm-on-wheels/unipay")
public class WheelsPaymentController {

    private static final Logger log = LoggerFactory.getLogger(WheelsPaymentController.class);

    private final UnipayWheelsPaymentService wheelsPaymentService;
    private final UnipayWheelsPaymentServiceImpl wheelsPaymentServiceImpl;

    @Value("${frontend.base.url}")
    private String frontendBaseUrl;

    @Autowired
    public WheelsPaymentController(UnipayWheelsPaymentService wheelsPaymentService,
            UnipayWheelsPaymentServiceImpl wheelsPaymentServiceImpl) {
        this.wheelsPaymentService = wheelsPaymentService;
        this.wheelsPaymentServiceImpl = wheelsPaymentServiceImpl;
    }

    @PostMapping("/initiate/{spServiceId}")
    @ResponseBody
    public ResponseEntity<UniPayIWheelsInitiateResponse> initiateByPath(
            @PathVariable("spServiceId") Long spServiceId,
            HttpServletRequest request) throws Exception {

        log.info("WHEELS UNIPAY initiate called: spServiceId={}", spServiceId);

        String createdBy = "SP_SYSTEM";
        UniPayIWheelsInitiateResponse resp = wheelsPaymentService.initiatePayment(spServiceId, createdBy, request);

        return ResponseEntity.ok(resp);
    }

    @RequestMapping(value = "/response", method = { RequestMethod.POST, RequestMethod.GET })
    public String response(@RequestParam(value = "EncTransaction", required = false) String EncTransaction,
            @RequestParam(value = "encData", required = false) String encData,
            @RequestParam(value = "enc_data", required = false) String enc_data,
            @RequestParam(value = "ServiceKey", required = false) String serviceKeyFromGateway,
            HttpServletRequest request) {

        try {
        	
            String encrypted = firstNonBlank(EncTransaction, encData, enc_data);
            if (encrypted == null || encrypted.trim().isEmpty()) {
                return "redirect:" + frontendBaseUrl + "/sp-payment/result?status=FAILED&reason=EMPTY_RESPONSE";
            }

            UniPayIWheelsPaymentResponseDTO dto = wheelsPaymentService.parseResponse(encrypted);
            
            System.out.println("unipay response controller called ->"+dto);
            WheelsUniPayTxn txn = wheelsPaymentService.updateTxnFromResponse(dto, "UNIPAY_CALLBACK");

            if (txn == null) {
                log.warn("WHEELS UNIPAY callback processed but txn already existed. Redirecting with status from dto.");
                String mappedStatus = dto.getStatus() != null ? mapStatusForRedirect(dto.getStatus()) : "FAILED";
                return "redirect:" + frontendBaseUrl + "/sp-payment/result?status=" + mappedStatus
                        + "&spServiceId=" + dto.getApplicationNumber();
            }

            return "redirect:" + frontendBaseUrl + "/sp-payment/result?spServiceId=" + txn.getSpServiceId()
                    + "&status=" + txn.getStatus();

        } catch (Exception e) {
            log.error("WHEELS UNIPAY callback error", e);
            return "redirect:" + frontendBaseUrl + "/sp-payment/result?status=FAILED&reason=SERVER_ERROR";
        }
    }

    @GetMapping("/statusQuery")
    @ResponseBody
    public ResponseEntity<String> statusQueryManual(
            @RequestParam(value = "minutesOld", defaultValue = "30") int minutesOld) {
        try {
            wheelsPaymentServiceImpl.runStatusQueryForPendingRequests(minutesOld);
            return ResponseEntity.ok("OK");
        } catch (Exception e) {
            log.error("WHEELS UNIPAY manual statusQuery error", e);
            return ResponseEntity.status(500).body("FAILED");
        }
    }

    private static String firstNonBlank(String... vals) {
        if (vals == null) {
            return null;
        }
        for (String v : vals) {
            if (v != null && !v.trim().isEmpty()) {
                return v.trim();
            }
        }
        return null;
    }

    private static String mapStatusForRedirect(String status) {
        if (status == null) {
            return "FAILED";
        }
        String v = status.trim().toUpperCase();
        if (v.equals("SUCCESS") || v.equals("S")) {
            return "SUCCESS";
        }
        if (v.equals("PENDING") || v.equals("P") || v.equals("BOOKED")) {
            return "PENDING";
        }
        return "FAILED";
    }
}
