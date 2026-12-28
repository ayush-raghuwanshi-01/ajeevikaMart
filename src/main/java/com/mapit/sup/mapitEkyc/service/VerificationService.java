package com.mapit.sup.mapitEkyc.service;

import com.mapit.sup.mapitEkyc.bean.EkycAuthenticationBean;
import com.mapit.sup.mapitEkyc.bean.ResponseObject;
import com.mapit.sup.mapitEkyc.ekyc.EkycOtpAuthResponse;
import com.mapit.sup.mapitEkyc.entity.AadharTransaction;

public interface VerificationService {
	public EkycOtpAuthResponse authenticateOtpForAadhaarEkyc(EkycAuthenticationBean ekycAuthenticationBean);
	public ResponseObject generateOtpForAadhaarEkyc(String aadhaarNumber);
	public void saveAadharTransaction(AadharTransaction aadharTransaction);

}
