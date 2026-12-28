package com.mapit.sup.trade.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.OdopMaster;

@Repository
public interface OdopRepository extends JpaRepository<OdopMaster, Long> {

	
		 Optional<OdopMaster> findByDemographyNameEng(String name);
}