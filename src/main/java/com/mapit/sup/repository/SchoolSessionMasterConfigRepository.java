package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mapit.sup.entity.SchoolSessionMasterConfig;


public interface SchoolSessionMasterConfigRepository  extends JpaRepository<SchoolSessionMasterConfig , Long>{

	List<SchoolSessionMasterConfig> findByEnabledAndStatus(Short isEnabled, String status);

	SchoolSessionMasterConfig findByName(String name);

	@Query(value="SELECT id FROM tbl_school_session_master_config WHERE is_default_session =1 LIMIT 1",nativeQuery=true)
	String fetchDefaultSessionId();

	List<SchoolSessionMasterConfig> findByStatus(String statusActive); 

}
