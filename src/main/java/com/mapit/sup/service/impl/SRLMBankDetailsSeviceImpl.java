package com.mapit.sup.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.dto.SRLMBankDetailsDto;
import com.mapit.sup.entity.SRLMBankDetails;
import com.mapit.sup.exception.DataNotFoundException;
import com.mapit.sup.repository.SRLMBankDetailsRepository;
import com.mapit.sup.service.SRLMBankDetailsSevice;

@Service
public class SRLMBankDetailsSeviceImpl implements SRLMBankDetailsSevice {

	@Autowired
	private SRLMBankDetailsRepository srlmBankDetailsRepository;

	@Override
	public SRLMBankDetails saveIfscCode(SRLMBankDetailsDto sRLMBankDetailsDto) {

		SRLMBankDetails srlmBankDetails = new SRLMBankDetails();
		srlmBankDetails.setId(sRLMBankDetailsDto.getId());
		srlmBankDetails.setDistrictName(sRLMBankDetailsDto.getDistrictName());
		srlmBankDetails.setIfscCode(sRLMBankDetailsDto.getIfscCode());
		srlmBankDetails.setAddress(sRLMBankDetailsDto.getAddress());
		srlmBankDetails.setBranchName(sRLMBankDetailsDto.getBranchName());
		srlmBankDetails.setBankName(sRLMBankDetailsDto.getBankName());
		// Convert the branchCode string to an integer before setting it
		try {
			int branchCode = Integer.parseInt(sRLMBankDetailsDto.getBranchCode());
			srlmBankDetails.setBranchCode(String.valueOf(branchCode));
		} catch (DataNotFoundException e) {
			System.out.println("branchcode error");
		}
		srlmBankDetails.setBankCode(sRLMBankDetailsDto.getBankCode());

		return srlmBankDetailsRepository.save(srlmBankDetails);
	}

	@Override
	public SRLMBankDetails updateIfcsCode(SRLMBankDetails sRLMBankDetails, SRLMBankDetailsDto sRLMBankDetailsDto) {
		sRLMBankDetails.setIfscCode(sRLMBankDetailsDto.getIfscCode());
		sRLMBankDetails.setAddress(sRLMBankDetailsDto.getAddress());
		sRLMBankDetails.setBranchName(sRLMBankDetailsDto.getBranchName());
		return srlmBankDetailsRepository.save(sRLMBankDetails);
	}

	@Override
	public List<SRLMBankDetails> findAll() {
		// TODO Auto-generated method stub
		return srlmBankDetailsRepository.findAll();
	}

}
