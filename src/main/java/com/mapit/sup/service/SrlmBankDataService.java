package com.mapit.sup.service;

import java.util.List;

import com.mapit.sup.entity.SrlmBankData;

public interface SrlmBankDataService {
	
	public SrlmBankData save(SrlmBankData srlmBankData);
	
	public SrlmBankData findByBankName(String bankName);
	
	public SrlmBankData update(SrlmBankData srlmBankData);
	
	public List<SrlmBankData> findAll();

}
