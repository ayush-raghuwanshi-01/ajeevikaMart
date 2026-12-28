package com.mapit.sup.service;

import java.util.List;

import com.mapit.sup.entity.SchoolSessionMasterConfig;

public interface SchoolSessionMasterConfigService {
	
	public SchoolSessionMasterConfig save(SchoolSessionMasterConfig schoolSessionMasterConfig);
	
	public List<SchoolSessionMasterConfig> findAll();

}
