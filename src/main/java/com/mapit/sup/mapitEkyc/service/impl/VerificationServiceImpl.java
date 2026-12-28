package com.mapit.sup.mapitEkyc.service.impl;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.mapitEkyc.bean.EkycAuthenticationBean;
import com.mapit.sup.mapitEkyc.bean.ResponseObject;
import com.mapit.sup.mapitEkyc.constants.EkycConstants;
import com.mapit.sup.mapitEkyc.ekyc.EkycOtpAuthResponse;
import com.mapit.sup.mapitEkyc.ekyc.EkycOtpGenResponse;
import com.mapit.sup.mapitEkyc.ekyc.util.AadhaarEKYCUtil;
import com.mapit.sup.mapitEkyc.entity.AadharTransaction;
import com.mapit.sup.mapitEkyc.repository.AadhaarTransactionReopsitory;
import com.mapit.sup.mapitEkyc.service.VerificationService;
@Service
public class VerificationServiceImpl implements VerificationService{
@Autowired
AadhaarTransactionReopsitory aadhaarTransactionReopsitory;
	@Override
	public EkycOtpAuthResponse authenticateOtpForAadhaarEkyc(EkycAuthenticationBean ekycAuthenticationBean) {
		EkycOtpAuthResponse response = AadhaarEKYCUtil.authenticateOtp(ekycAuthenticationBean.getAadhaarNumber(),
				ekycAuthenticationBean.getOtp(), ekycAuthenticationBean.getTxn(), ekycAuthenticationBean.getUsername());
						
		///
		try {

			AadharTransaction aadharTransaction = new AadharTransaction();
//				aadharTransaction.setDisclaimerText(disclaimerText);
//				aadharTransaction.setErroeCodeAua(response.getSrdhErrorCode()+"");
			aadharTransaction.setStatus(response.getRet() + "");
			aadharTransaction.setTransactionId(response.getTransactionCode());
			aadharTransaction.setTransactionIdLocal(response.getTransactionId());
			aadharTransaction.setErroeCodeAua(response.getAuaErrorCode());
			aadharTransaction.setUidTefrence_no(response.getRefKey());
			if (null != response.getResidentDetails() && null != response.getResidentDetails().getUidToken())
				aadharTransaction.setUidToken(response.getResidentDetails().getUidToken());
			aadharTransaction.setCurrDate(new Date());
			aadharTransaction.setErrorCodeSrdh(response.getSrdhErrorCode() + "");
			saveAadharTransaction(aadharTransaction);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}
	

	@Override
	public ResponseObject generateOtpForAadhaarEkyc(String aadhaarNumber) {
		ResponseObject response = new ResponseObject();
		EkycOtpGenResponse ekycOtpGenResponse = AadhaarEKYCUtil.generateOtp(aadhaarNumber.toString());
		response.setValue(ekycOtpGenResponse.getTxn());

		///
		try {
			AadharTransaction aadharTransaction = new AadharTransaction();
//		aadharTransaction.setDisclaimerText(disclaimerText);
			aadharTransaction.setErrorCodeSrdh(ekycOtpGenResponse.getSrdhErrorCode() + "");
			aadharTransaction.setStatus(ekycOtpGenResponse.getRet() + "");
			aadharTransaction.setTransactionId(ekycOtpGenResponse.getTxn());
			aadharTransaction.setTransactionIdLocal(ekycOtpGenResponse.getTransactionId());
			aadharTransaction.setErroeCodeAua(ekycOtpGenResponse.getAuaErrorCode());
			aadharTransaction.setCurrDate(new Date());
			saveAadharTransaction(aadharTransaction);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response;
	}

	@Override
	public void saveAadharTransaction(AadharTransaction aadharTransaction) {
				aadharTransaction.setDisclaimerText(EkycConstants.DISCLAIMER_TEXT);
		aadhaarTransactionReopsitory.save(aadharTransaction);
	}

}
