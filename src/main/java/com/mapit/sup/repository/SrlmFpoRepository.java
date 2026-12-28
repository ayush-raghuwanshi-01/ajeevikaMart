package com.mapit.sup.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.FPOMasterEntity;

public interface SrlmFpoRepository extends JpaRepository<FPOMasterEntity, Long>{
	FPOMasterEntity findByFpoGroupCode(String fpoGroupCode);
}
