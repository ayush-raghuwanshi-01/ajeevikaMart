package com.mapit.sup.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mapit.sup.service.UnipayDisbursementService;
import com.mapit.sup.trade.config.UniPayProperties;
import com.mapit.sup.trade.dto.PushSanctionOrderResponse;
import com.mapit.sup.trade.dto.UnipayBaseResponse;
import com.mapit.sup.trade.dto.UnipayBeneficiaryResponseDto;
import com.mapit.sup.trade.dto.UnipaySanctionStatusDto;
import com.mapit.sup.trade.dto.UnipaySsoRedirectResponse;
import com.mapit.sup.trade.dto.UnipaySyncStatusResponse;
import com.mapit.sup.trade.dto.UnipayTokenResult;
import com.mapit.sup.trade.entity.SanctionOrderMaster;
import com.mapit.sup.trade.entity.SanctionOrderMemberDetail;
import com.mapit.sup.trade.entity.UnipayApiLog;
import com.mapit.sup.trade.exception.UnipayIntegrationException;
import com.mapit.sup.trade.repository.SanctionOrderMasterRepository;
import com.mapit.sup.trade.repository.SanctionOrderMemberDetailRepository;
import com.mapit.sup.trade.repository.UnipayApiLogRepository;
import com.mapit.sup.trade.service.UnipayAuthService;
import com.mapit.sup.trade.service.UnipayUserKeyResolverService;

@Service
public class UnipayDisbursementServiceImpl implements UnipayDisbursementService {

    private static final Logger log = LoggerFactory.getLogger(UnipayDisbursementServiceImpl.class);
    private static final DateTimeFormatter UNIPAY_DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final Integer DEFAULT_PAYMENT_MODE = 1;
    private static final Integer DEFAULT_SO_TYPE = 1;
    private static final Integer DEFAULT_FREQUENCY_VALUE = 1;
    private static final String DEFAULT_CATEGORY_ID = "1";
    private static final String DEFAULT_SUB_CATEGORY_ID = "1";
    private static final Long DEFAULT_DEMOGRAPHY_ID = 20L;
    private static final String DEFAULT_DESCRIPTION = "Aajeevikamart Payment Disbursement";

    private final RestTemplate unipayRestTemplate;
    private final UniPayProperties properties;
    private final UnipayAuthService authService;
    private final UnipayUserKeyResolverService keyResolver;
    private final SanctionOrderMasterRepository masterRepository;
    private final SanctionOrderMemberDetailRepository detailRepository;
    private final UnipayApiLogRepository apiLogRepository;
    private final ObjectMapper objectMapper;

    public UnipayDisbursementServiceImpl(
            @Qualifier("unipayRestTemplate") RestTemplate unipayRestTemplate,
            UniPayProperties properties,
            UnipayAuthService authService,
            UnipayUserKeyResolverService keyResolver,
            SanctionOrderMasterRepository masterRepository,
            SanctionOrderMemberDetailRepository detailRepository,
            UnipayApiLogRepository apiLogRepository,
            ObjectMapper objectMapper) {
        this.unipayRestTemplate = unipayRestTemplate;
        this.properties = properties;
        this.authService = authService;
        this.keyResolver = keyResolver;
        this.masterRepository = masterRepository;
        this.detailRepository = detailRepository;
        this.apiLogRepository = apiLogRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    @Transactional
    public PushSanctionOrderResponse pushSanctionOrderToUnipay(
            Long sanctionOrderNumber, String pushedBy) {

        validatePushConfig();
        validateSanctionOrderNumber(sanctionOrderNumber);

        PushSanctionOrderResponse result = new PushSanctionOrderResponse();
        result.setSanctionOrderNumber(sanctionOrderNumber);

        String actor = keyResolver.resolveAuditUsername(pushedBy);
        String pushUserKey = keyResolver.resolvePushUserKey(actor);
        Long officeId = keyResolver.resolveOfficeId(actor);

        SanctionOrderMaster master = masterRepository
                .findBySanctionOrderNumberForUpdate(sanctionOrderNumber)
                .orElseThrow(() -> new UnipayIntegrationException(
                        "Sanction order not found: " + sanctionOrderNumber));

        List<SanctionOrderMemberDetail> details =
                detailRepository.findBySanctionOrderNumber(sanctionOrderNumber);
        if (details == null || details.isEmpty()) {
            throw new UnipayIntegrationException(
                    "No beneficiary rows found for sanction order: " + sanctionOrderNumber);
        }

        String existingStatus = safe(master.getPushStatus());
        if ("SUCCESS".equalsIgnoreCase(existingStatus)
                || "PUSHED".equalsIgnoreCase(existingStatus)) {
            result.setSuccess(true);
            result.setPushStatus(existingStatus);
            result.setMessage("Sanction order is already pushed to UniPay");
            return result;
        }

        normalizeUnipayFields(master, details);
        masterRepository.save(master);
        detailRepository.saveAll(details);

        String xmlPayload = buildSaveSanctionOrderXml(master, details, officeId);
        String accessToken = authService.getValidToken(pushUserKey);
        String url = normalizeBaseUrl(properties.getBaseUrl())
                + "/api/Payments/Save_Sanction_Orders";

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setContentType(MediaType.APPLICATION_XML);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN, MediaType.ALL));

        log.info("UniPay push started | SO={} | actor={} | officeId={} | beneficiaries={} | url={}",
                sanctionOrderNumber, actor, officeId, details.size(), url);

        try {
            ResponseEntity<String> apiResponse = unipayRestTemplate.exchange(
                    url, HttpMethod.POST, new HttpEntity<>(xmlPayload, headers), String.class);
            String rawResponse = apiResponse.getBody();

            if (isBlank(rawResponse)) {
                return buildPushFailure(result, master, xmlPayload,
                        "Empty response received from UniPay", null,
                        String.valueOf(apiResponse.getStatusCode().value()), url, actor);
            }

            UnipayBaseResponse body = objectMapper.readValue(rawResponse, UnipayBaseResponse.class);
            if (Boolean.TRUE.equals(body.getIsSuccess())) {
                LocalDateTime now = LocalDateTime.now();
                master.setRequestXml(xmlPayload);
                master.setPlainRequestXml(xmlPayload);
                master.setPushStatus("SUCCESS");
                master.setUnipayMessage(body.getMessage());
                master.setResponseJson(rawResponse);
                master.setUnipayAckJson(rawResponse);
                master.setPushedAt(now);
                master.setModifiedAt(now);
                master.setModifiedBy(actor);
                masterRepository.save(master);

                saveApiLog(sanctionOrderNumber, null, "SAVE_SANCTION_ORDER", "POST", url,
                        null, null, rawResponse,
                        String.valueOf(apiResponse.getStatusCode().value()),
                        "SUCCESS", true, body.getMessage(), actor);

                result.setSuccess(true);
                result.setPushStatus("SUCCESS");
                result.setMessage(body.getMessage());
                result.setUnipayResponse(rawResponse);
                return result;
            }

            return buildPushFailure(result, master, xmlPayload,
                    defaultString(body.getMessage(), "UniPay rejected the sanction order"),
                    rawResponse, String.valueOf(apiResponse.getStatusCode().value()), url, actor);

        } catch (HttpStatusCodeException e) {
            String responseBody = e.getResponseBodyAsString();
            String message = extractUnipayErrorMessage(responseBody, e.getMessage());
            log.error("UniPay push HTTP error | SO={} | status={} | message={}",
                    sanctionOrderNumber, e.getStatusCode().value(), message);
            return buildPushFailure(result, master, xmlPayload, message, responseBody,
                    String.valueOf(e.getStatusCode().value()), url, actor);

        } catch (Exception e) {
            String message = defaultString(e.getMessage(),
                    "Unexpected error while pushing sanction order to UniPay");
            log.error("UniPay push error | SO={} | message={}", sanctionOrderNumber, message, e);
            return buildPushFailure(result, master, xmlPayload, message, null,
                    "500", url, actor);
        }
    }

    @Override
    public UnipaySsoRedirectResponse buildUnipaySsoRedirectUrl(
            Long sanctionOrderNumber, String requestedBy) {

        validateSsoConfig();
        validateSanctionOrderNumber(sanctionOrderNumber);
        String actor = keyResolver.resolveAuditUsername(requestedBy);

        SanctionOrderMaster master = masterRepository.findBySanctionOrderNumber(sanctionOrderNumber)
                .orElseThrow(() -> new UnipayIntegrationException(
                        "Sanction order not found: " + sanctionOrderNumber));

        String pushStatus = safe(master.getPushStatus());
        if (!"SUCCESS".equalsIgnoreCase(pushStatus)
                && !"PUSHED".equalsIgnoreCase(pushStatus)) {
            throw new UnipayIntegrationException(
                    "Sanction order must be pushed successfully before redirecting to UniPay");
        }

        /* No DSC key resolution or validation is performed anywhere in the SO flow. */
        String signatoryUserKey = keyResolver.resolveSignatoryUserKey(actor);
        UnipayTokenResult tokenResult = authService.getTokenDetails(signatoryUserKey);
        if (tokenResult == null || isBlank(tokenResult.getToken())) {
            throw new UnipayIntegrationException("Unable to generate UniPay SSO token");
        }

        String ssoEndpoint = normalizeBaseUrl(properties.getSsoBaseUrl()) + "/SSOLogin.aspx";
        String redirectUrl = ssoEndpoint + "?token="
                + URLEncoder.encode(tokenResult.getToken(), StandardCharsets.UTF_8);

        /* Do not log redirectUrl because it contains the live bearer token. */
        saveApiLog(sanctionOrderNumber, null, "UNIPAY_SSO_REDIRECT", "GET", ssoEndpoint,
                null, null, null, "200", "SUCCESS", true,
                "SSO redirect URL generated", actor);

        UnipaySsoRedirectResponse response = new UnipaySsoRedirectResponse();
        response.setSuccess(true);
        response.setSanctionOrderNumber(sanctionOrderNumber);
        response.setRedirectUrl(redirectUrl);
        response.setTokenExpiresAt(tokenResult.getExpiresAt());
        response.setMessage("UniPay SSO redirect URL generated successfully");
        return response;
    }

    @Override
    @Transactional
    public UnipaySyncStatusResponse syncSanctionOrderStatusFromUnipay(
            Long sanctionOrderNumber, String syncedBy) {

        validateStatusConfig();
        validateSanctionOrderNumber(sanctionOrderNumber);

        String actor = keyResolver.resolveAuditUsername(syncedBy);
        String syncUserKey = keyResolver.resolveSyncUserKey(actor);

        SanctionOrderMaster master = masterRepository.findBySanctionOrderNumber(sanctionOrderNumber)
                .orElseThrow(() -> new UnipayIntegrationException(
                        "Sanction order not found: " + sanctionOrderNumber));
        List<SanctionOrderMemberDetail> localDetails =
                detailRepository.findBySanctionOrderNumber(sanctionOrderNumber);
        if (localDetails == null || localDetails.isEmpty()) {
            throw new UnipayIntegrationException(
                    "No sanction order beneficiary rows found for: " + sanctionOrderNumber);
        }

        String token = authService.getValidToken(syncUserKey);
        List<UnipaySanctionStatusDto> statusList =
                fetchSanctionStatusInternal(sanctionOrderNumber, token, actor);
        List<UnipayBeneficiaryResponseDto> beneficiaryList =
                fetchBeneficiaryResponseInternal(sanctionOrderNumber, token, actor);

        String sanctionStatus = statusList.stream()
                .map(UnipaySanctionStatusDto::getStatus)
                .filter(value -> !isBlank(value))
                .findFirst()
                .orElse("UNKNOWN");

        LocalDateTime now = LocalDateTime.now();

        for (UnipayBeneficiaryResponseDto dto : beneficiaryList) {
            if (isBlank(dto.getPortalReferenceNo())) {
                log.warn("UniPay response row skipped: Portal_ReferenceNo is blank | SO={}", sanctionOrderNumber);
                continue;
            }

            SanctionOrderMemberDetail detail = detailRepository
                    .findBySanctionOrderNumberAndPortalReferenceNo(
                            sanctionOrderNumber, dto.getPortalReferenceNo())
                    .orElse(null);

            if (detail == null) {
                saveApiLog(sanctionOrderNumber, dto.getPortalReferenceNo(),
                        "SANCTION_ORDER_RESPONSE_SYNC", "POST",
                        normalizeBaseUrl(properties.getBaseUrl()) + "/api/Payments/Sanction_Order_Response",
                        null, null, null, "404", "FAILED", false,
                        "Portal reference not found in local DB during sync", actor);
                continue;
            }

            applyBeneficiarySync(detail, dto, actor, now);
            detailRepository.save(detail);

        }

        int successCount = (int) localDetails.stream()
                .filter(detail -> Integer.valueOf(120).equals(detail.getPaymentStatusId()))
                .count();
        int failedCount = (int) localDetails.stream()
                .filter(detail -> Integer.valueOf(110).equals(detail.getPaymentStatusId()))
                .count();
        String aggregatePaymentStatus = resolveAggregatePaymentStatus(
                localDetails.size(), successCount, failedCount);

        String combinedJson = buildCombinedSyncResponseJson(statusList, beneficiaryList);
        master.setUnipayMessage(sanctionStatus);
        master.setUnipayStatus(sanctionStatus);
        master.setPaymentStatus(aggregatePaymentStatus);
        master.setResponseJson(combinedJson);
        master.setUnipayStatusJson(objectToJson(statusList));
        master.setUnipayResponseJson(objectToJson(beneficiaryList));
        master.setLastStatusSyncAt(now);
        master.setLastResponseSyncAt(now);
        master.setModifiedAt(now);
        master.setModifiedBy(actor);
        masterRepository.save(master);

        UnipaySyncStatusResponse result = new UnipaySyncStatusResponse();
        result.setSuccess(true);
        result.setSanctionOrderNumber(sanctionOrderNumber);
        result.setSanctionStatus(sanctionStatus);
        result.setTotalBeneficiaries(beneficiaryList.size());
        result.setSuccessCount(successCount);
        result.setFailedCount(failedCount);
        result.setRawStatusResponse(objectToJson(statusList));
        result.setRawBeneficiaryResponse(objectToJson(beneficiaryList));
        result.setMessage("UniPay status synced successfully. Payment status: " + aggregatePaymentStatus);
        return result;
    }

    @Override
    public List<UnipayBeneficiaryResponseDto> getUnipayBeneficiaryResponse(
            Long sanctionOrderNumber, String requestedBy) {
        validateStatusConfig();
        validateSanctionOrderNumber(sanctionOrderNumber);
        String actor = keyResolver.resolveAuditUsername(requestedBy);
        String syncUserKey = keyResolver.resolveSyncUserKey(actor);
        return fetchBeneficiaryResponseInternal(
                sanctionOrderNumber, authService.getValidToken(syncUserKey), actor);
    }

    private List<UnipaySanctionStatusDto> fetchSanctionStatusInternal(
            Long sanctionOrderNumber, String token, String requestedBy) {
        String url = normalizeBaseUrl(properties.getBaseUrl())
                + "/api/Payments/Sanction_Order_Status";
        Map<String, String> request = Map.of(
                "PortalID", defaultString(properties.getPortalId(), ""),
                "SanctionOrderID", String.valueOf(sanctionOrderNumber));
        String requestJson = objectToJson(request);

        try {
            ResponseEntity<UnipayBaseResponse> response = unipayRestTemplate.exchange(
                    url, HttpMethod.POST,
                    new HttpEntity<>(request, buildJsonBearerHeaders(token)),
                    UnipayBaseResponse.class);
            UnipayBaseResponse body = response.getBody();
            if (body == null) throw new UnipayIntegrationException(
                    "Empty response from Sanction_Order_Status");

            String responseJson = objectToJson(body);
            saveApiLog(sanctionOrderNumber, null, "SANCTION_ORDER_STATUS", "POST", url,
                    requestJson, null, responseJson,
                    String.valueOf(response.getStatusCode().value()),
                    Boolean.TRUE.equals(body.getIsSuccess()) ? "SUCCESS" : "FAILED",
                    Boolean.TRUE.equals(body.getIsSuccess()), body.getMessage(), requestedBy);

            if (!Boolean.TRUE.equals(body.getIsSuccess())) {
                throw new UnipayIntegrationException(
                        "Failed to fetch sanction status: " + safe(body.getMessage()));
            }
            return parseEmbeddedResponseValueList(body.getResponseValue(),
                    new TypeReference<List<UnipaySanctionStatusDto>>() { },
                    UnipaySanctionStatusDto.class);
        } catch (UnipayIntegrationException e) {
            throw e;
        } catch (Exception e) {
            saveApiLog(sanctionOrderNumber, null, "SANCTION_ORDER_STATUS", "POST", url,
                    requestJson, null, null, "500", "FAILED", false, e.getMessage(), requestedBy);
            throw new UnipayIntegrationException(
                    "Failed to fetch sanction order status from UniPay", e);
        }
    }

    private List<UnipayBeneficiaryResponseDto> fetchBeneficiaryResponseInternal(
            Long sanctionOrderNumber, String token, String requestedBy) {
        String url = normalizeBaseUrl(properties.getBaseUrl())
                + "/api/Payments/Sanction_Order_Response";
        Map<String, String> request = Map.of(
                "PortalID", defaultString(properties.getPortalId(), ""),
                "SanctionOrderID", String.valueOf(sanctionOrderNumber));
        String requestJson = objectToJson(request);

        try {
            ResponseEntity<UnipayBaseResponse> response = unipayRestTemplate.exchange(
                    url, HttpMethod.POST,
                    new HttpEntity<>(request, buildJsonBearerHeaders(token)),
                    UnipayBaseResponse.class);
            UnipayBaseResponse body = response.getBody();
            if (body == null) throw new UnipayIntegrationException(
                    "Empty response from Sanction_Order_Response");

            String responseJson = objectToJson(body);
            saveApiLog(sanctionOrderNumber, null, "SANCTION_ORDER_RESPONSE", "POST", url,
                    requestJson, null, responseJson,
                    String.valueOf(response.getStatusCode().value()),
                    Boolean.TRUE.equals(body.getIsSuccess()) ? "SUCCESS" : "FAILED",
                    Boolean.TRUE.equals(body.getIsSuccess()), body.getMessage(), requestedBy);

            if (!Boolean.TRUE.equals(body.getIsSuccess())) {
                throw new UnipayIntegrationException(
                        "Failed to fetch beneficiary response: " + safe(body.getMessage()));
            }
            return parseEmbeddedResponseValueList(body.getResponseValue(),
                    new TypeReference<List<UnipayBeneficiaryResponseDto>>() { },
                    UnipayBeneficiaryResponseDto.class);
        } catch (UnipayIntegrationException e) {
            throw e;
        } catch (Exception e) {
            saveApiLog(sanctionOrderNumber, null, "SANCTION_ORDER_RESPONSE", "POST", url,
                    requestJson, null, null, "500", "FAILED", false, e.getMessage(), requestedBy);
            throw new UnipayIntegrationException(
                    "Failed to fetch sanction order beneficiary response from UniPay", e);
        }
    }

    private void applyBeneficiarySync(
            SanctionOrderMemberDetail detail,
            UnipayBeneficiaryResponseDto dto,
            String syncedBy,
            LocalDateTime now) {

        Integer paymentStatusId = dto.getPaymentStatusId();

        /*
         * 110 = FAILED
         * 120 = SUCCESS
         */
        boolean paymentFailed;

        if (Integer.valueOf(110).equals(paymentStatusId)) {
            paymentFailed = true;
        } else if (Integer.valueOf(120).equals(paymentStatusId)) {
            paymentFailed = false;
        } else {
            paymentFailed =
                    Integer.valueOf(1).equals(dto.getIsPaymentFailed());
        }

        String failureReason = dto.getFailureReason();

        if (paymentFailed && isBlank(failureReason)) {
            failureReason = Integer.valueOf(110).equals(paymentStatusId)
                    ? "Payment failed at UniPay"
                    : "Payment failed at UniPay";
        }

        if (!paymentFailed) {
            failureReason = null;
        }

        detail.setUnipayReferenceNo(dto.getUniPayReferenceNo());
        detail.setBankTransactionNo(dto.getBankTransactionNo());
        detail.setPaymentStatusId(paymentStatusId);
        detail.setIsPaymentFailed(paymentFailed);
        detail.setFailureReason(failureReason);
        detail.setResponseDate(dto.getResponseDate());
        detail.setLastSyncAt(now);
        detail.setModifiedBy(defaultString(syncedBy, "SYSTEM"));
        detail.setModifiedAt(now);

        if (detail.getOriginalDetailId() != null) {

            if (Integer.valueOf(120).equals(paymentStatusId)) {
                detail.setRetryStatus("RETRY_SUCCESS");

            } else if (Integer.valueOf(110).equals(paymentStatusId)) {
                detail.setRetryStatus("FINAL_FAILED");
            }
        }
    }

    private PushSanctionOrderResponse buildPushFailure(
            PushSanctionOrderResponse result,
            SanctionOrderMaster master,
            String xmlPayload,
            String message,
            String rawResponse,
            String responseCode,
            String url,
            String actor) {
        markPushFailed(master, xmlPayload, message, actor);
        saveApiLog(master.getSanctionOrderNumber(), null, "SAVE_SANCTION_ORDER", "POST", url,
                null, null, rawResponse, responseCode, "FAILED", false, message, actor);
        result.setSuccess(false);
        result.setPushStatus("FAILED");
        result.setMessage(message);
        result.setUnipayResponse(rawResponse);
        return result;
    }

    private String extractUnipayErrorMessage(String rawBody, String fallback) {
        if (!isBlank(rawBody)) {
            try {
                UnipayBaseResponse body = objectMapper.readValue(rawBody, UnipayBaseResponse.class);
                if (!isBlank(body.getMessage())) return body.getMessage().trim();
            } catch (Exception ignored) {
                // Use fallback below.
            }
        }
        return defaultString(fallback, "UniPay request failed");
    }

    private String buildSaveSanctionOrderXml(
            SanctionOrderMaster master,
            List<SanctionOrderMemberDetail> details,
            Long officeId) {
        if (officeId == null || officeId <= 0) {
            throw new UnipayIntegrationException(
                    "Valid UniPay Office ID is required to build sanction order XML");
        }
        if (details == null || details.isEmpty()) {
            throw new UnipayIntegrationException("Sanction order member details are not available");
        }

        StringBuilder xml = new StringBuilder();
        xml.append("<ROOT Descriptions=\"Aajeevikamart Disbursement\">");
        String sanctionDate = LocalDate.now().format(UNIPAY_DATE_FORMAT);
        Long schemeId = resolveConfiguredSchemeId();
        String categoryId = defaultString(master.getCategoryId(), DEFAULT_CATEGORY_ID);
        String subCategoryId = defaultString(master.getSubCategoryId(), DEFAULT_SUB_CATEGORY_ID);
        Integer year = LocalDate.now().getYear();

        for (SanctionOrderMemberDetail detail : details) {
            validateDetailBeforePush(detail);
            Integer paymentMode = resolvePaymentMode(master, detail);
            Integer soType = resolveSoType(master, detail);
            Integer frequencyValue = resolveFrequencyValue(master, detail);
            Long demographyId = resolveDemographyId(detail.getPsmId());

            xml.append("<ROWS ")
                    .append("Portal_ID=\"").append(xml(properties.getPortalId())).append("\" ")
                    .append("Office_ID=\"").append(officeId).append("\" ")
                    .append("Sanction_Order_ID=\"").append(master.getSanctionOrderNumber()).append("\" ")
                    .append("Portal_ReferenceNo=\"").append(xml(detail.getPortalReferenceNo())).append("\" ")
                    .append("Status_ID=\"20\" ")
                    .append("Scheme_ID=\"").append(schemeId).append("\" ")
                    .append("Category_ID=\"").append(xml(categoryId)).append("\" ")
                    .append("Sub_Category_ID=\"").append(xml(subCategoryId)).append("\" ")
                    .append("Sanction_Date=\"").append(sanctionDate).append("\" ")
                    .append("Payment_Receiver_Name_En=\"").append(xml(detail.getShgMemberName())).append("\" ")
                    .append("Credit_Account_No=\"").append(xml(detail.getAccountNumber())).append("\" ")
                    .append("Credit_IFSC=\"").append(xml(detail.getIfscCode())).append("\" ")
                    .append("Amount=\"").append(formatAmount(detail.getIndividualAmount())).append("\" ")
                    .append("Address=\"").append(xml(defaultString(detail.getAddress(), ""))).append("\" ")
                    .append("EmailID=\"").append(xml(defaultString(detail.getEmailId(), ""))).append("\" ")
                    .append("MobileNo=\"").append(xml(defaultString(detail.getMobileNo(), ""))).append("\" ")
                    .append("PaymentMode=\"").append(paymentMode).append("\" ")
                    .append("Descriptions=\"")
                    .append(xml(defaultString(master.getRemarks(), DEFAULT_DESCRIPTION))).append("\" ");

            if (detail.getDistrictId() != null && detail.getDistrictId() > 0) {
                xml.append("District_ID=\"").append(detail.getDistrictId()).append("\" ");
            }

            xml.append("Demography_ID=\"").append(demographyId).append("\" ")
                    .append("SOType=\"").append(soType).append("\" ")
                    .append("FrequencyValue=\"").append(frequencyValue).append("\" ")
                    .append("Year=\"").append(year).append("\" ");

            if (!isBlank(detail.getBeneficiaryId())) {
                xml.append("Beneficiary_ID=\"").append(xml(detail.getBeneficiaryId())).append("\" ");
            }
            xml.append("/>");

            log.info("UniPay XML row prepared | SO={} | portalRef={} | officeId={} | amount={} | IFSC={} | account={}",
                    master.getSanctionOrderNumber(), detail.getPortalReferenceNo(), officeId,
                    detail.getIndividualAmount(), detail.getIfscCode(),
                    maskAccountNumber(detail.getAccountNumber()));
        }
        xml.append("</ROOT>");
        return xml.toString();
    }

    private void normalizeUnipayFields(
            SanctionOrderMaster master, List<SanctionOrderMemberDetail> details) {
        Long schemeId = resolveConfiguredSchemeId();
        Integer year = LocalDate.now().getYear();
        Integer masterSoType = master.getSoType() == null ? DEFAULT_SO_TYPE : master.getSoType();
        Integer masterFrequency = master.getFrequencyValue() == null
                ? DEFAULT_FREQUENCY_VALUE : master.getFrequencyValue();
        master.setSchemeId(schemeId);
        master.setPaymentMode(DEFAULT_PAYMENT_MODE);
        master.setSoType(masterSoType);
        master.setFrequencyValue(masterFrequency);
        master.setPaymentYear(year);
        master.setCategoryId(defaultString(master.getCategoryId(), DEFAULT_CATEGORY_ID));
        master.setSubCategoryId(defaultString(master.getSubCategoryId(), DEFAULT_SUB_CATEGORY_ID));
        master.setRemarks(defaultString(master.getRemarks(), DEFAULT_DESCRIPTION));

        for (SanctionOrderMemberDetail detail : details) {
            detail.setSchemeId(schemeId);
            detail.setPaymentMode(DEFAULT_PAYMENT_MODE);
            detail.setSoType(detail.getSoType() == null ? masterSoType : detail.getSoType());
            detail.setFrequencyValue(detail.getFrequencyValue() == null
                    ? masterFrequency : detail.getFrequencyValue());
            detail.setPaymentYear(year);
            detail.setPsmId(resolveDemographyId(detail.getPsmId()));
        }
    }

    private void validateDetailBeforePush(SanctionOrderMemberDetail detail) {
        if (isBlank(detail.getPortalReferenceNo()))
            throw new UnipayIntegrationException("Portal reference number missing for a beneficiary");
        if (isBlank(detail.getShgMemberName()))
            throw new UnipayIntegrationException("Beneficiary name missing for: " + detail.getPortalReferenceNo());
        if (isBlank(detail.getAccountNumber()))
            throw new UnipayIntegrationException("Account number missing for: " + detail.getPortalReferenceNo());
        if (isBlank(detail.getIfscCode()))
            throw new UnipayIntegrationException("IFSC missing for: " + detail.getPortalReferenceNo());
        if (detail.getIndividualAmount() == null
                || detail.getIndividualAmount().compareTo(BigDecimal.ZERO) <= 0)
            throw new UnipayIntegrationException("Invalid amount for: " + detail.getPortalReferenceNo());
    }

    private HttpHeaders buildJsonBearerHeaders(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setAccept(List.of(MediaType.APPLICATION_JSON, MediaType.TEXT_PLAIN, MediaType.ALL));
        return headers;
    }

    private void validatePushConfig() {
        if (Boolean.FALSE.equals(properties.getEnabled()))
            throw new UnipayIntegrationException("UniPay integration is disabled");
        validateStatusConfig();
        if (isBlank(properties.getSchemeId()))
            throw new UnipayIntegrationException("unipay.schemeId is missing");
        resolveConfiguredSchemeId();
    }

    private void validateStatusConfig() {
        if (isBlank(properties.getBaseUrl()))
            throw new UnipayIntegrationException("unipay.baseUrl is missing");
        if (isBlank(properties.getPortalId()))
            throw new UnipayIntegrationException("unipay.portalId is missing");
    }

    private void validateSsoConfig() {
        if (isBlank(properties.getSsoBaseUrl()))
            throw new UnipayIntegrationException("unipay.ssoBaseUrl is missing");
    }

    private void validateSanctionOrderNumber(Long value) {
        if (value == null || value <= 0)
            throw new UnipayIntegrationException("Valid sanction order number is required");
    }

    private void markPushFailed(
            SanctionOrderMaster master, String xmlPayload, String message, String actor) {
        master.setRequestXml(xmlPayload);
        master.setPlainRequestXml(xmlPayload);
        master.setPushStatus("FAILED");
        master.setUnipayMessage(message);
        master.setModifiedAt(LocalDateTime.now());
        master.setModifiedBy(defaultString(actor, "SYSTEM"));
        masterRepository.save(master);
    }

    private Long resolveConfiguredSchemeId() {
        try {
            Long schemeId = Long.valueOf(properties.getSchemeId());
            if (schemeId <= 0) throw new IllegalArgumentException("schemeId must be greater than zero");
            return schemeId;
        } catch (Exception e) {
            throw new UnipayIntegrationException(
                    "Invalid unipay.schemeId configured: " + properties.getSchemeId(), e);
        }
    }

    private Integer resolvePaymentMode(
            SanctionOrderMaster master, SanctionOrderMemberDetail detail) {
        return DEFAULT_PAYMENT_MODE;
    }

    private Integer resolveSoType(
            SanctionOrderMaster master, SanctionOrderMemberDetail detail) {
        if (detail.getSoType() != null && detail.getSoType() > 0) {
            return detail.getSoType();
        }
        if (master.getSoType() != null && master.getSoType() > 0) {
            return master.getSoType();
        }
        return DEFAULT_SO_TYPE;
    }

    private Integer resolveFrequencyValue(
            SanctionOrderMaster master, SanctionOrderMemberDetail detail) {
        if (detail.getFrequencyValue() != null && detail.getFrequencyValue() > 0) {
            return detail.getFrequencyValue();
        }
        if (master.getFrequencyValue() != null && master.getFrequencyValue() > 0) {
            return master.getFrequencyValue();
        }
        return DEFAULT_FREQUENCY_VALUE;
    }

    private String resolveAggregatePaymentStatus(int total, int success, int failed) {
        if (total > 0 && success == total) return "SUCCESS";
        if (total > 0 && failed == total) return "FAILED";
        if (success > 0) return "PARTIAL_SUCCESS";
        if (failed > 0) return "PARTIAL_FAILED";
        return "PENDING";
    }

    private Long resolveDemographyId(Long psmId) {
        return psmId != null && psmId > 0 ? psmId : DEFAULT_DEMOGRAPHY_ID;
    }

    private String formatAmount(BigDecimal amount) {
        return amount.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    private String buildCombinedSyncResponseJson(
            List<UnipaySanctionStatusDto> status,
            List<UnipayBeneficiaryResponseDto> beneficiaries) {
        return objectToJson(Map.of(
                "status", status == null ? Collections.emptyList() : status,
                "beneficiaries", beneficiaries == null ? Collections.emptyList() : beneficiaries));
    }

    private <T> List<T> parseEmbeddedResponseValueList(
            String responseValue,
            TypeReference<List<T>> listType,
            Class<T> singleType) {
        if (isBlank(responseValue)) return Collections.emptyList();
        try {
            String cleaned = unwrapEmbeddedJson(responseValue);
            if (isBlank(cleaned) || "null".equalsIgnoreCase(cleaned) || "[]".equals(cleaned.trim()))
                return Collections.emptyList();

            JsonNode node = objectMapper.readTree(cleaned);
            if (node == null || node.isNull() || node.isMissingNode())
                return Collections.emptyList();

            ObjectMapper responseMapper = objectMapper.copy()
                    .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
            if (node.isArray()) {
                if (node.isEmpty()) return Collections.emptyList();
                return responseMapper.convertValue(node, listType);
            }
            if (node.isObject()) {
                T value = responseMapper.treeToValue(node, singleType);
                return value == null ? Collections.emptyList() : List.of(value);
            }
            throw new UnipayIntegrationException(
                    "Unexpected UniPay responseValue type: " + node.getNodeType());
        } catch (UnipayIntegrationException e) {
            throw e;
        } catch (Exception e) {
            throw new UnipayIntegrationException(
                    "Unable to parse UniPay responseValue. Cause: "
                            + defaultString(e.getMessage(), e.getClass().getSimpleName()), e);
        }
    }

    private String unwrapEmbeddedJson(String value) {
        if (value == null) return null;
        String result = value.trim();
        if (result.startsWith("\"") && result.endsWith("\"") && result.length() >= 2) {
            try { result = objectMapper.readValue(result, String.class); }
            catch (Exception ignored) { result = result.substring(1, result.length() - 1); }
        }
        return result.replace("\\\"", "\"").trim();
    }

    private String maskAccountNumber(String accountNumber) {
        if (isBlank(accountNumber)) return "";
        String value = accountNumber.trim();
        return value.length() <= 4 ? "****" : "****" + value.substring(value.length() - 4);
    }

    private String normalizeBaseUrl(String value) {
        return value.endsWith("/") ? value.substring(0, value.length() - 1) : value;
    }

    private String objectToJson(Object value) {
        try { return objectMapper.writeValueAsString(value); }
        catch (Exception ignored) { return null; }
    }

    private String defaultString(String value, String defaultValue) {
        return isBlank(value) ? defaultValue : value.trim();
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private String safe(String value) { return value == null ? "" : value; }

    private String xml(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                .replace("\"", "&quot;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("'", "&apos;");
    }

    private void saveApiLog(
            Long sanctionOrderNumber,
            String portalReferenceNo,
            String apiName,
            String httpMethod,
            String endpoint,
            String requestPayload,
            String encryptedRequestPayload,
            String responsePayload,
            String responseCode,
            String apiStatus,
            Boolean isSuccess,
            String remarks,
            String createdBy) {
        try {
            UnipayApiLog entity = new UnipayApiLog();
            entity.setSanctionOrderNumber(sanctionOrderNumber);
            entity.setPortalReferenceNo(portalReferenceNo);
            entity.setApiName(apiName);
            entity.setHttpMethod(httpMethod);
            entity.setEndpoint(endpoint);
            entity.setApiUrl(endpoint);
            entity.setRequestPayload(requestPayload);
            entity.setEncryptedRequestPayload(encryptedRequestPayload);
            entity.setResponsePayload(responsePayload);
            entity.setResponseCode(responseCode);
            entity.setApiStatus(apiStatus);
            entity.setIsSuccess(isSuccess);
            entity.setRemarks(remarks);
            entity.setCreatedBy(defaultString(createdBy, "SYSTEM"));
            apiLogRepository.save(entity);
        } catch (Exception ex) {
            log.warn("Unable to save UniPay API log: {}", ex.getMessage());
        }
    }
}





