package com.mapit.sup.trade.service;

import jakarta.servlet.http.HttpServletRequest;
import com.mapit.sup.trade.dto.UniPayInitiateResponse;
import com.mapit.sup.trade.dto.UniPayPaymentResponseDTO;
import com.mapit.sup.trade.entity.UniPayPaymentTxn;

public interface UniPayPaymentService {
	UniPayInitiateResponse initiatePayment(String orderId, String createdBy, HttpServletRequest request) throws Exception;
    UniPayPaymentResponseDTO parseResponse(String encrypted) throws Exception;
    UniPayPaymentTxn updateTxnFromResponse(UniPayPaymentResponseDTO dto, String updatedBy);
}
