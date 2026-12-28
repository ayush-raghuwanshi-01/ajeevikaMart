package com.mapit.sup.srlmOnWheels.serviceImpl;

import java.math.BigDecimal;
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
import com.mapit.sup.srlmOnWheels.dto.UniPayIWheelsInitiateResponse;
import com.mapit.sup.srlmOnWheels.dto.UniPayIWheelsPaymentResponseDTO;
import com.mapit.sup.srlmOnWheels.entity.ServiceProvider;
import com.mapit.sup.srlmOnWheels.entity.ServiceProviderSamagra;
import com.mapit.sup.srlmOnWheels.entity.ServiceProviderServices;
import com.mapit.sup.srlmOnWheels.entity.WheelsUniPayRequest;
import com.mapit.sup.srlmOnWheels.entity.WheelsUniPayTxn;
import com.mapit.sup.srlmOnWheels.repository.ServiceProviderRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceProviderSamagraRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceProviderServicesRepository;
import com.mapit.sup.srlmOnWheels.repository.WheelsUniPayRequestRepository;
import com.mapit.sup.srlmOnWheels.repository.WheelsUniPayTxnRepository;
import com.mapit.sup.srlmOnWheels.service.UnipayWheelsPaymentService;
import com.mapit.sup.trade.config.UniPayProperties;
import com.mapit.sup.util.UniPayAesUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class UnipayWheelsPaymentServiceImpl implements UnipayWheelsPaymentService {

    private static final Logger log = LoggerFactory.getLogger(UnipayWheelsPaymentServiceImpl.class);

    @Autowired
    private UniPayProperties props; 

    @Autowired
    private ServiceProviderServicesRepository spServicesRepo;

    @Autowired
    private WheelsUniPayRequestRepository reqRepo;

    @Autowired
    private WheelsUniPayTxnRepository txnRepo;
    
    @Autowired
    private ServiceProviderSamagraRepository spSamagraRepository;
        
    @Autowired
    private ServiceProviderRepository serviceProviderRepository;
    
    @Autowired
    private UserRepository userRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    private volatile UniPayAesUtil aes;
    private volatile String aesKeyCache;
    private volatile String aesIvCache;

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
    public UniPayIWheelsInitiateResponse initiatePayment(Long spServiceId, String createdBy, HttpServletRequest request) throws Exception {

        // 1. Fetch SP Service Record
        ServiceProviderServices serviceRecord = spServicesRepo.findById(spServiceId)
                .orElseThrow(() -> new RuntimeException("SP Service not found: " + spServiceId));

        if (serviceRecord.getServiceProvider() == null) {
            throw new RuntimeException("Service Provider details not found for service: " + spServiceId);
        }

        // 2. Generate Unique Tokens
        String applicationNumber = String.valueOf(spServiceId);
        String applicationRef = "WHL" + System.currentTimeMillis();

    
        ServiceProvider sp = serviceRecord.getServiceProvider();
        String spId = String.valueOf(sp.getId());
        
        Optional<Users> o = userRepository.findById(sp.getUserId());
        Users user = null;
        if(o.isPresent()) {
            user = o.get();
        }   
        if (user == null) throw new RuntimeException("User not found for id: " + sp.getUserId());
       
        String spName = user.getName();

        String spEmail = "";
        Optional<ServiceProviderSamagra> spSamagra = spSamagraRepository.findByServiceProviderId(sp.getId());
        if (spSamagra.isPresent() && spSamagra.get().getEmailId() != null) {
            spEmail = spSamagra.get().getEmailId();
        }
        if (spEmail == null || spEmail.trim().isEmpty()) {
            spEmail = nz(user.getEmailId());
        }

        String spMobile = sp.getMobileNo();
        if (spMobile == null || spMobile.trim().isEmpty()) {
            spMobile = nz(user.getMobileNo());
        }

        if (serviceRecord.getSubscriptionAmount() == null || serviceRecord.getSubscriptionAmount() <= 0) {
            throw new RuntimeException("Invalid subscription amount for spServiceId: " + spServiceId);
        }
        BigDecimal amount = BigDecimal.valueOf(serviceRecord.getSubscriptionAmount());

        // UniPay expects registered user id here (same as ecommerce), not service-provider entity id.
        String unipayCustomerId = String.valueOf(user.getId());

        String plain =
                trim(props.getServiceKey()) + "|" +
                nz(spName) + "|" +
                unipayCustomerId + "|" +
                nz(props.getCountry()) + "|" +
                nz(props.getDefaultState()) + "|" +
                nz(props.getDefaultCity()) + "|" +
                nz(props.getDefaultAddress()) + "|" +
                nz(props.getDefaultPincode()) + "|" +
                nz(spEmail) + "|" +
                nz(spMobile) + "|" +
                (amount != null ? amount.toPlainString() : "0") + "|" +
                applicationNumber + "|" +
                applicationRef + "|" +
                nz(props.getPaymentForCode()) + "|" +
                nz(props.getWheelsReturnUrl()) + "|" +
                nz(props.getOtherParameters()) + "|" +
                nz(props.getPaymentType()) + "|" +
                nz(props.getActionId()) + "|" +
                nz(props.getSocietyCode()) + "|" +
                nz(props.getOfficeName()) +
                "|||||";

        String encRequest = aes().encrypt(plain);

        // 5. Save Request Log to DB
        WheelsUniPayRequest req = new WheelsUniPayRequest();
        req.setSpServiceId(spServiceId);
        req.setApplicationNumber(applicationNumber);
        req.setApplicationRefNumber(applicationRef);
        
        req.setSpId(spId);
        req.setSpName(spName);
        req.setEmail(spEmail);
        req.setMobile(spMobile);
        req.setAmount(amount);

        req.setEncRequest(encRequest);
        req.setPlainRequest(plain);                  
        req.setServiceKey(trim(props.getServiceKey()));
        req.setSocietyCode(nz(props.getSocietyCode()));
        req.setStatus("INITIATED");
        req.setResponseStatus("PENDING");            
        req.setFinancialYear(finYearNow());          
        req.setCreatedBy(createdBy);

        reqRepo.save(req);

        log.info("WHEELS UNIPAY initiate saved: reqId={}, spServiceId={}, appRef={}, amount={}",
                req.getId(), spServiceId, applicationRef, amount);

        // 6. Return response to Frontend
        UniPayIWheelsInitiateResponse resp = new UniPayIWheelsInitiateResponse();
        resp.setActionUrl(props.getActionUrl());
        resp.setEncRequest(encRequest);
        resp.setServiceKey(trim(props.getServiceKey()));
        resp.setServiceProviderServiceId(String.valueOf(spServiceId)); 
        resp.setApplicationRefNumber(applicationRef);
        resp.setStatus(true);
        resp.setMessage("Payment initiated successfully.");
        return resp;
    }

    @Override
    public UniPayIWheelsPaymentResponseDTO parseResponse(String encrypted) throws Exception {
        String decrypted = aes().decrypt(encrypted);
        String[] parts = decrypted.split("\\|", -1);

        UniPayIWheelsPaymentResponseDTO dto = new UniPayIWheelsPaymentResponseDTO();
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
    public WheelsUniPayTxn updateTxnFromResponse(UniPayIWheelsPaymentResponseDTO dto, String updatedBy) {

        WheelsUniPayRequest req = reqRepo.findByApplicationRefNumber(dto.getApplicationRefNumber())
                .orElseThrow(() -> new RuntimeException(
                        "Wheels payment request not found for appRef=" + dto.getApplicationRefNumber()));

        String mapped = mapStatus(dto.getStatus());

        req.setResponseStatus(mapped);
        req.setResponseReceivedOn(new Date());
        req.setUpdatedBy(updatedBy);
        reqRepo.save(req);

        if (txnRepo.existsByApplicationRefNumber(req.getApplicationRefNumber())) {
            log.warn("WHEELS UNIPAY txn already exists for appRef={}. skipping insert.", req.getApplicationRefNumber());
            return null;
        }

        WheelsUniPayTxn txn = new WheelsUniPayTxn();
        txn.setRequestId(req.getId());
        txn.setSpServiceId(req.getSpServiceId());
        txn.setApplicationNumber(req.getApplicationNumber());
        txn.setApplicationRefNumber(req.getApplicationRefNumber());
        txn.setAppCode(dto.getAppCode());

        txn.setSpId(req.getSpId());
        txn.setSpName(req.getSpName());
        txn.setEmail(req.getEmail());
        txn.setMobile(req.getMobile());

        txn.setAmount(req.getAmount());
        txn.setEncRequest(req.getEncRequest());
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

        if ("SUCCESS".equalsIgnoreCase(mapped)) {
            markSpServicePaymentSuccess(req.getSpServiceId(), txn.getId());
        }

        log.info("WHEELS UNIPAY txn saved: spServiceId={}, status={}, txnId={}",
                req.getSpServiceId(), txn.getStatus(), txn.getId());
        return txn;
    }

    // =================== STATUS QUERY (DOUBLE VERIFICATION) ===================

    public void runStatusQueryForPendingRequests(int minutesOld) {
        Date cutoff = minutesAgo(minutesOld);
        List<WheelsUniPayRequest> pending = reqRepo.findPendingOlderThan(cutoff);

        if (pending.isEmpty()) {
            log.info("WHEELS UNIPAY statusQuery: no pending requests older than {} mins", minutesOld);
            return;
        }

        for (WheelsUniPayRequest req : pending) {
            try {
                String appRef = req.getApplicationRefNumber();
                String serviceKey = trim(props.getServiceKey());

                String url = UriComponentsBuilder.fromUriString(props.getStatusQueryUrl())
                        .queryParam("appuniqueref", appRef)
                        .queryParam("servicekey", serviceKey)
                        .toUriString();

                log.info("WHEELS UNIPAY statusQuery calling: reqId={}, appRef={}", req.getId(), appRef);

                String raw = null;
                try {
                    raw = restTemplate.postForObject(url, null, String.class);
                } catch (org.springframework.web.client.HttpServerErrorException.ServiceUnavailable ex) {
                    log.warn("WHEELS UNIPAY Server Down (503) for appRef={}. Skipping...", appRef);
                    continue;
                } catch (Exception ex) {
                    log.error("WHEELS UNIPAY network error for appRef={}: {}", appRef, ex.getMessage());
                    continue;
                }

                if (raw != null && raw.toLowerCase().contains("<html")) {
                    log.error("WHEELS UNIPAY returned HTML Error instead of Data for appRef={}", appRef);
                    continue;
                }

                if (raw == null || raw.trim().isEmpty()) {
                    log.warn("WHEELS UNIPAY empty response for appRef={}", appRef);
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
                        WheelsUniPayTxn txn = new WheelsUniPayTxn();
                        txn.setRequestId(req.getId());
                        txn.setSpServiceId(req.getSpServiceId());
                        txn.setApplicationNumber(req.getApplicationNumber());
                        txn.setApplicationRefNumber(req.getApplicationRefNumber());

                        txn.setSpId(req.getSpId());
                        txn.setSpName(req.getSpName());
                        txn.setEmail(req.getEmail());
                        txn.setMobile(req.getMobile());

                        txn.setAmount(req.getAmount());
                        txn.setEncRequest(req.getEncRequest());
                        txn.setStatus(mapped);
                        txn.setStatusDesc("Updated via Double Verification (Status Query)");
                        txn.setRawResponse(raw);
                        txn.setFinancialYear(req.getFinancialYear());
                        txn.setCreatedBy("SYSTEM");
                        txn.setUpdatedBy("SYSTEM_STATUS_QUERY");

                        txnRepo.save(txn);

                        if ("SUCCESS".equalsIgnoreCase(mapped)) {
                            markSpServicePaymentSuccess(req.getSpServiceId(), txn.getId());
                        }
                    }

                } else {
                    reqRepo.save(req);
                }

            } catch (Exception ex) {
                log.error("WHEELS UNIPAY statusQuery failed: reqId={}, appRef={}",
                        req.getId(), req.getApplicationRefNumber(), ex);
            }
        }
    }

    /**
     * Activates SP subscription for 1 year after successful payment.
     */
    private void markSpServicePaymentSuccess(Long spServiceId, Long txnId) {
        Optional<ServiceProviderServices> opt = spServicesRepo.findById(spServiceId);
        if (opt.isEmpty()) {
            log.warn("WHEELS UNIPAY: SP service not found for spServiceId={}", spServiceId);
            return;
        }

        Date activationStartDate = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(activationStartDate);
        cal.add(Calendar.YEAR, 1);
        Date activationEndDate = cal.getTime();

        ServiceProviderServices spService = opt.get();
        spService.setIsEnable(true);
        spService.setActivationStartDate(activationStartDate);
        spService.setActivationEndDate(activationEndDate);
        spServicesRepo.save(spService);

        log.info("WHEELS UNIPAY: SP service activated for 1 year: spServiceId={}, txnId={}, start={}, end={}",
                spServiceId, txnId, activationStartDate, activationEndDate);
    }

    // =================== RULES AS PER UNIPAY ===================

    private String mapStatus(String s) {
        if (s == null) return "FAILED";
        String v = s.trim().toUpperCase();

        if (v.equals("SUCCESS") || v.equals("S")) return "SUCCESS";
        if (v.equals("PENDING") || v.equals("P") || v.equals("BOOKED")) return "PENDING";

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
        if (u.contains("PENDING") || u.contains("BOOKED") || u.contains(":\"P\"") || u.contains("\"STATUS\":\"P\""))
            return "PENDING";
        if (u.contains("FAIL") || u.contains("TRANSACTION ID NOT FOUND") || u.contains("SOMETHING WENT WRONG")
                || u.contains("PLEASE TRY AGAIN"))
            return "FAILED";

        return null;
    }

    private BigDecimal toBD(String s) {
        try {
            return (s == null || s.trim().isEmpty()) ? null : new BigDecimal(s.trim());
        } catch (Exception e) {
            return null;
        }
    }

    private static Date minutesAgo(int minutes) {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.MINUTE, -minutes);
        return c.getTime();
    }

    // ================= UTILS =================
    private static String trim(String s) { return s == null ? null : s.trim(); }
    private static String nz(Object o) { return o == null ? "" : String.valueOf(o).trim(); }
    private static boolean safeEq(String a, String b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.equals(b);
    }
    
    private static String finYearNow() {
        Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH) + 1;
        int fyStart = (month >= 4) ? year : year - 1;
        int fyEnd = fyStart + 1;
        return fyStart + "-" + String.valueOf(fyEnd).substring(2);
    }
}