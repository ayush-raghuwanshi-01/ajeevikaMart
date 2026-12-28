package com.mapit.sup.trade.serviceimpl;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.trade.config.UniPayProperties;
import com.mapit.sup.trade.dto.UniPayInitiateResponse;
import com.mapit.sup.trade.dto.UniPayPaymentResponseDTO;
import com.mapit.sup.trade.entity.Order;
import com.mapit.sup.trade.entity.OrderItemStatus;
import com.mapit.sup.trade.entity.UniPayPaymentRequest;
import com.mapit.sup.trade.entity.UniPayPaymentTxn;
import com.mapit.sup.trade.repository.OrderItemRepository;
import com.mapit.sup.trade.repository.OrderItemStatusRepository;
import com.mapit.sup.trade.repository.OrderRepository;
import com.mapit.sup.trade.repository.UniPayPaymentRequestRepository;
import com.mapit.sup.trade.repository.UniPayPaymentTxnRepository;
import com.mapit.sup.trade.service.UniPayPaymentService;
import com.mapit.sup.util.UniPayAesUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class UniPayPaymentServiceImpl implements UniPayPaymentService {

    private static final Logger log = LoggerFactory.getLogger(UniPayPaymentServiceImpl.class);

    private final UniPayProperties props;
    private final UniPayPaymentRequestRepository reqRepo;
    private final UniPayPaymentTxnRepository txnRepo;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private OrderItemRepository orderItemRepository;
    
    private final RestTemplate restTemplate = new RestTemplate();
    private volatile UniPayAesUtil aes;
    private volatile String aesKeyCache;
    private volatile String aesIvCache;

    @Autowired
    private OrderItemStatusRepository orderItemStatusRepository;
    
    public UniPayPaymentServiceImpl(
            UniPayProperties props,
            UniPayPaymentRequestRepository reqRepo,
            UniPayPaymentTxnRepository txnRepo,
            OrderRepository orderRepository,
            UserRepository userRepository,
            OrderItemRepository orderItemRepository
    ) {
        this.props = props;
        this.reqRepo = reqRepo;
        this.txnRepo = txnRepo;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.orderItemRepository = orderItemRepository;
    }

    private UniPayAesUtil aes() {
        String key = trim(props.getEncryptionKey());
        String iv  = trim(props.getIv());

        if (aes == null || !safeEq(key, aesKeyCache) || !safeEq(iv, aesIvCache)) {
            aes = new UniPayAesUtil(key, iv);
            aesKeyCache = key;
            aesIvCache  = iv;
        }
        return aes;
    }

    @Override
    public UniPayInitiateResponse initiatePayment(String orderIdStr, String createdBy, HttpServletRequest request)
            throws Exception {

        Long orderId = Long.valueOf(orderIdStr);

        Order order = orderRepository.findByOrderId(orderId);
        if (order == null) throw new RuntimeException("Order not found: " + orderId);

        Optional<Users> o = userRepository.findById(order.getUserId());
        Users user = null;
        if(o.isPresent()) {
        	user = o.get();
        }
    
        if (user == null) throw new RuntimeException("User not found for id: " + order.getUserId());

        String applicationNumber = String.valueOf(orderId);
        String applicationRef = "ORD" + System.currentTimeMillis();

         
        String plain =
                trim(props.getServiceKey()) + "|" +
                nz(user.getName()) + "|" +
                String.valueOf(user.getId()) + "|" +
                nz(props.getCountry()) + "|" +
                nz(props.getDefaultState()) + "|" +
                nz(props.getDefaultCity()) + "|" +
                nz(props.getDefaultAddress()) + "|" +
                nz(props.getDefaultPincode()) + "|" +
                nz(user.getEmailId()) + "|" +
                nz(user.getMobileNo()) + "|" +
                (order.getTotalAmount() != null ? order.getTotalAmount().toPlainString() : "0") + "|" +
                applicationNumber + "|" +
                applicationRef + "|" +
                nz(props.getPaymentForCode()) + "|" +
                nz(props.getReturnUrl()) + "|" +
                nz(props.getOtherParameters()) + "|" +
                nz(props.getPaymentType()) + "|" +
                nz(props.getActionId()) + "|" +
                nz(props.getSocietyCode()) + "|" +
                nz(props.getOfficeName()) +
                "|||||";

        String encRequest = aes().encrypt(plain);

        UniPayPaymentRequest req = new UniPayPaymentRequest();
        req.setOrderId(orderId);
        req.setOrderNumber(order.getOrderNumber());
        req.setApplicationNumber(applicationNumber);
        req.setApplicationRefNumber(applicationRef);

        req.setCustomerId(String.valueOf(user.getId()));
        req.setCustomerName(user.getName());
        req.setEmail(user.getEmailId());
        req.setMobile(user.getMobileNo());
        req.setAmount(order.getTotalAmount());

        req.setEncRequest(encRequest);
        req.setPlainRequest(plain);                  
        req.setServiceKey(trim(props.getServiceKey()));
        req.setSocietyCode(nz(props.getSocietyCode()));
        req.setStatus("INITIATED");
        req.setResponseStatus("PENDING");            
        req.setFinancialYear(finYearNow());          

        req.setCreatedBy(createdBy);

        reqRepo.save(req);

        log.info("UNIPAY initiate saved: reqId={}, orderId={}, appRef={}, amount={}",
                req.getId(), orderId, applicationRef,
                (order.getTotalAmount() != null ? order.getTotalAmount().toPlainString() : "0"));

        UniPayInitiateResponse resp = new UniPayInitiateResponse();
        resp.setActionUrl(props.getActionUrl());
        resp.setEncRequest(encRequest);
        resp.setServiceKey(trim(props.getServiceKey()));
        resp.setOrderId(orderIdStr);
        resp.setApplicationRefNumber(applicationRef);
        resp.setStatus(true);
        resp.setMessage("Payment inititated successfully.");
        return resp;
    }

    @Override
    public UniPayPaymentResponseDTO parseResponse(String encrypted) throws Exception {
        String decrypted = aes().decrypt(encrypted);
        String[] parts = decrypted.split("\\|", -1);

        UniPayPaymentResponseDTO dto = new UniPayPaymentResponseDTO();
        dto.setAppCode(parts.length > 0 ? parts[0] : "");
        dto.setApplicationNumber(parts.length > 1 ? parts[1] : "");
        dto.setApplicationRefNumber(parts.length > 2 ? parts[2] : "");
        dto.setRespTxnId(parts.length > 3 ? parts[3] : "");
        dto.setRespRefTxnId(parts.length > 4 ? parts[4] : "");
        dto.setStatus(parts.length > 6 ? parts[6] : "");
        dto.setStatusDesc(parts.length > 7 ? parts[7] : "");
        dto.setAmount(parts.length > 8 ? parts[8] : "");
        dto.setTxnCharge(parts.length > 9 ? parts[9] : "");
        dto.setOtherParameters(parts.length > 11 ? parts[11] : "");
        dto.setPaymentMode(parts.length > 12 ? parts[12] : "");
        dto.setRaw(decrypted);
        return dto;
    }

    @Override
    public UniPayPaymentTxn updateTxnFromResponse(UniPayPaymentResponseDTO dto, String updatedBy) {

        UniPayPaymentRequest req = reqRepo.findByApplicationRefNumber(dto.getApplicationRefNumber())
                .orElseThrow(() -> new RuntimeException("Payment request not found for appRef=" + dto.getApplicationRefNumber()));

        String mapped = mapStatus(dto.getStatus());

        // ✅ Update request table response status
        req.setResponseStatus(mapped);
        req.setResponseReceivedOn(new Date());
        req.setUpdatedBy(updatedBy);
        reqRepo.save(req);

        // ✅ Prevent duplicate txn insert
        if (txnRepo.existsByApplicationRefNumber(req.getApplicationRefNumber())) {
            log.warn("UNIPAY txn already exists for appRef={}. skipping insert.", req.getApplicationRefNumber());
            return null;
        }

        UniPayPaymentTxn txn = new UniPayPaymentTxn();
        txn.setRequestId(req.getId());
        txn.setOrderId(String.valueOf(req.getOrderId()));
        txn.setApplicationNumber(req.getApplicationNumber());
        txn.setApplicationRefNumber(req.getApplicationRefNumber());
        txn.setAppCode(dto.getAppCode());

        txn.setCustomerId(req.getCustomerId());
        txn.setCustomerName(req.getCustomerName());
        txn.setEmail(req.getEmail());
        txn.setMobile(req.getMobile());

        txn.setAmount(req.getAmount());
        txn.setRespTxnId(dto.getRespTxnId());
        txn.setRespRefTxnId(dto.getRespRefTxnId());

        txn.setStatus(mapped);
        txn.setStatusDesc(dto.getStatusDesc());

        txn.setPgAmount(toBD(dto.getAmount()));
        txn.setPgTxnCharge(toBD(dto.getTxnCharge()));
        txn.setPaymentMode(dto.getPaymentMode());
        txn.setOtherParameters(dto.getOtherParameters());
        txn.setRawResponse(dto.getRaw());

        txn.setFinancialYear(req.getFinancialYear());
        txn.setCreatedBy("SYSTEM");
        txn.setUpdatedBy(updatedBy);

        txnRepo.save(txn);

        String orderPaymentStatus = "SUCCESS".equalsIgnoreCase(mapped) ? "completed" : "failed";
        orderRepository.updatePaymentStatus(req.getOrderId(), orderPaymentStatus, txn.getId());
        
        OrderItemStatus orderItemStatus = orderItemStatusRepository.findByStatusId(2L); //confirmed//FIXME- can be moved as doing this after sucess respose in difficult way 
        orderItemRepository.updateOrderItemsOnPaymentSuccess(req.getOrderId(), orderItemStatus);


        log.info("UNIPAY txn saved: orderId={}, status={}, txnId={}", req.getOrderId(), txn.getStatus(), txn.getId());
        return txn;
    }

    // =================== STATUS QUERY (DOUBLE VERIFICATION) ===================

    public void runStatusQueryForPendingRequests(int minutesOld) {
        Date cutoff = minutesAgo(minutesOld);
        List<UniPayPaymentRequest> pending = reqRepo.findPendingOlderThan(cutoff);

        if (pending.isEmpty()) {
            log.info("UNIPAY statusQuery: no pending requests older than {} mins", minutesOld);
            return;
        }

        for (UniPayPaymentRequest req : pending) {
            try {
                String appRef = req.getApplicationRefNumber();
                String serviceKey = trim(props.getServiceKey());

             // Alternative tarika
                String url = UriComponentsBuilder.fromUriString(props.getStatusQueryUrl())
                        .queryParam("appuniqueref", appRef)
                        .queryParam("servicekey", serviceKey)
                        .toUriString();
                
//                String url = UriComponentsBuilder.fromHttpUrl(props.getStatusQueryUrl())
//                        .queryParam("appuniqueref", appRef)
//                        .queryParam("servicekey", serviceKey)
//                        .toUriString();

                log.info("UNIPAY statusQuery calling: reqId={}, appRef={}", req.getId(), appRef);

//                String raw = restTemplate.postForObject(url, null, String.class);
                String raw = null;
                try {
                    raw = restTemplate.postForObject(url, null, String.class);
                } catch (org.springframework.web.client.HttpServerErrorException.ServiceUnavailable ex) {
                    log.warn("UNIPAY Server Down (503) for appRef={}. Skipping...", appRef);
                    continue; // Yeh line is payment ko skip karke agle par chali jayegi
                } catch (Exception ex) {
                    log.error("Network error for appRef={}: {}", appRef, ex.getMessage());
                    continue;
                }

                if (raw != null && raw.toLowerCase().contains("<html")) {
                    log.error("UNIPAY returned HTML Error instead of Data for appRef={}", appRef);
                    continue; 
                }

                if (raw == null || raw.trim().isEmpty()) {
                    log.warn("Empty response for appRef={}", appRef);
                    continue;
                }
                
                req.setLastStatusQueryOn(new Date());
                req.setLastStatusQueryRaw(raw);
                req.setUpdatedBy("SYSTEM_STATUS_QUERY");

                String mapped = mapStatusFromRaw(raw);

                if (mapped != null) {
                    req.setResponseStatus(mapped);
                    req.setResponseReceivedOn(new Date());
                    reqRepo.save(req);

                    if (!txnRepo.existsByApplicationRefNumber(appRef)) {
                        UniPayPaymentTxn txn = new UniPayPaymentTxn();
                        txn.setRequestId(req.getId());
                        txn.setOrderId(String.valueOf(req.getOrderId()));
                        txn.setApplicationNumber(req.getApplicationNumber());
                        txn.setApplicationRefNumber(req.getApplicationRefNumber());

                        txn.setCustomerId(req.getCustomerId());
                        txn.setCustomerName(req.getCustomerName());
                        txn.setEmail(req.getEmail());
                        txn.setMobile(req.getMobile());

                        txn.setAmount(req.getAmount());
                        txn.setStatus(mapped);
                        txn.setStatusDesc("Updated via Double Verification (Status Query)");
                        txn.setRawResponse(raw);
                        txn.setFinancialYear(req.getFinancialYear());
                        txn.setCreatedBy("SYSTEM");
                        txn.setUpdatedBy("SYSTEM_STATUS_QUERY");

                        txnRepo.save(txn);

                        String orderPaymentStatus = "SUCCESS".equalsIgnoreCase(mapped) ? "completed" : "failed";
                        orderRepository.updatePaymentStatus(req.getOrderId(), orderPaymentStatus, txn.getId());
                        
                        OrderItemStatus orderItemStatus = orderItemStatusRepository.findByStatusId(2L); //confirmed
                        orderItemRepository.updateOrderItemsOnPaymentSuccess(req.getOrderId(), orderItemStatus);
                    }

                } else {
                    // store raw for audit even if unknown
                    reqRepo.save(req);
                }

            } catch (Exception ex) {
                log.error("UNIPAY statusQuery failed: reqId={}, appRef={}", req.getId(), req.getApplicationRefNumber(), ex);
            }
        }
    }

    // =================== RULES AS PER UNIPAY ===================

    private String mapStatus(String s) {
        if (s == null) return "FAILED";
        String v = s.trim().toUpperCase();

        // ✅ Success
        if (v.equals("SUCCESS") || v.equals("S")) return "SUCCESS";

        // ⏳ Pending
        if (v.equals("PENDING") || v.equals("P") || v.equals("BOOKED")) return "PENDING";

        // ❌ Failed cases
        if (v.equals("FAIL") || v.equals("F")
                || v.contains("TRANSACTION ID NOT FOUND")
                || v.contains("SOMETHING WENT WRONG")
                || v.contains("PLEASE TRY AGAIN")) return "FAILED";

        return "FAILED";
    }

    private String mapStatusFromRaw(String raw) {
        if (raw == null) return null;
        String u = raw.toUpperCase();

        if (u.contains("SUCCESS") || u.contains(":\"S\"") || u.contains("\"STATUS\":\"S\"")) return "SUCCESS";
        if (u.contains("PENDING") || u.contains("BOOKED") || u.contains(":\"P\"") || u.contains("\"STATUS\":\"P\"")) return "PENDING";
        if (u.contains("FAIL") || u.contains("TRANSACTION ID NOT FOUND") || u.contains("SOMETHING WENT WRONG") || u.contains("PLEASE TRY AGAIN"))
            return "FAILED";

        return null; // unknown format
    }

    private BigDecimal toBD(String s) {
        try { return (s == null || s.trim().isEmpty()) ? null : new BigDecimal(s.trim()); }
        catch (Exception e) { return null; }
    }

    private static String trim(String s) { return s == null ? null : s.trim(); }
    private static String nz(String s) { return s == null ? "" : s.trim(); }

    private static boolean safeEq(String a, String b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.equals(b);
    }

    private static int safeLen(String s) { return s == null ? 0 : s.length(); }
    private static int safeBytesLen(String s) { return s == null ? 0 : s.getBytes(StandardCharsets.UTF_8).length; }

    private static Date minutesAgo(int minutes) {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.MINUTE, -minutes);
        return c.getTime();
    }

    // ✅ FY: Apr-Mar => "2025-26"
    private static String finYearNow() {
        Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH) + 1;
        int fyStart = (month >= 4) ? year : year - 1;
        int fyEnd = fyStart + 1;
        return fyStart + "-" + String.valueOf(fyEnd).substring(2);
    }
    private static String nz(Object o) {
        return o == null ? "" : String.valueOf(o).trim();
    }
}
