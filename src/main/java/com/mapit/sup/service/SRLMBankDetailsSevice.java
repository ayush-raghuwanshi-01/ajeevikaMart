package com.mapit.sup.service;

import java.util.List;

import com.mapit.sup.dto.SRLMBankDetailsDto;
import com.mapit.sup.entity.SRLMBankDetails;

public interface SRLMBankDetailsSevice {
	
	public SRLMBankDetails saveIfscCode(SRLMBankDetailsDto sRLMBankDetailsDto);
	
	
	public SRLMBankDetails updateIfcsCode(SRLMBankDetails sRLMBankDetails,SRLMBankDetailsDto sRLMBankDetailsDto);


	public List<SRLMBankDetails> findAll();


}
