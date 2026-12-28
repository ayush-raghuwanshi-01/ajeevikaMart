package com.mapit.sup.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.entity.SchoolSessionMasterConfig;
import com.mapit.sup.repository.SchoolSessionMasterConfigRepository;
import com.mapit.sup.service.SchoolSessionMasterConfigService;

@Service
public class SchoolSessionMasterConfigServiceImpl implements SchoolSessionMasterConfigService {

	@Autowired
	private SchoolSessionMasterConfigRepository Repo;
	
	@Override
	public SchoolSessionMasterConfig save(SchoolSessionMasterConfig schoolSessionMasterConfig) {
		return Repo.save(schoolSessionMasterConfig);
	}

	@Override
	public List<SchoolSessionMasterConfig> findAll() {
		// TODO Auto-generated method stub
		return Repo.findAll();
	}

}
