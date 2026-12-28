package com.mapit.sup.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.entity.SrlmBankData;
import com.mapit.sup.repository.SrlmBankDataRepository;
import com.mapit.sup.service.SrlmBankDataService;

@Service
public class SrlmBankDataServiceimpl implements SrlmBankDataService {

	@Autowired
	private SrlmBankDataRepository srlmBankDataRepository;
	@Override
	public SrlmBankData save(SrlmBankData srlmBankData) {
		// TODO Auto-generated method stub
		return srlmBankDataRepository.save(srlmBankData);
	}

	@Override
	public SrlmBankData findByBankName(String bankCode) {
		// TODO Auto-generated method stub
		return srlmBankDataRepository.findByBankName(bankCode);
	}

	@Override
	public SrlmBankData update(SrlmBankData srlmBankData) {
		// TODO Auto-generated method stub
		return srlmBankDataRepository.save(srlmBankData);
	}

	@Override
	public List<SrlmBankData> findAll() {
		// TODO Auto-generated method stub
		return srlmBankDataRepository.findAll();
	}

}
