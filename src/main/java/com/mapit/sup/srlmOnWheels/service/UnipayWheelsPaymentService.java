package com.mapit.sup.srlmOnWheels.service;

import com.mapit.sup.srlmOnWheels.dto.UniPayIWheelsInitiateResponse;
import com.mapit.sup.srlmOnWheels.dto.UniPayIWheelsPaymentResponseDTO;
import com.mapit.sup.srlmOnWheels.entity.WheelsUniPayTxn;

import jakarta.servlet.http.HttpServletRequest;

public interface UnipayWheelsPaymentService {

    /**
     * Initiates the UniPay payment request for a specific Service Provider's Service.
     *
     * @param spServiceId The ID of the tbl_service_provider_services record (as Long)
     * @param createdBy Who initiated the request (e.g., "SP_SYSTEM")
     * @param request HttpServletRequest object
     * @return UniPayInitiateResponse containing encrypted payload and action URL
     * @throws Exception if service record is not found or encryption fails
     */
    UniPayIWheelsInitiateResponse initiatePayment(Long spServiceId, String createdBy, HttpServletRequest request)
            throws Exception;

    UniPayIWheelsPaymentResponseDTO parseResponse(String encrypted) throws Exception;

    WheelsUniPayTxn updateTxnFromResponse(UniPayIWheelsPaymentResponseDTO dto, String updatedBy);
}