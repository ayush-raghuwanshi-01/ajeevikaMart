package com.mapit.sup.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.PGMasterEntity;

public interface SrlmPgRepository extends JpaRepository<PGMasterEntity, Long>{
	PGMasterEntity findByPgGroupCode(String pgGroupCode);
}
