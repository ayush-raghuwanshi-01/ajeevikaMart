package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.Requirement;

@Repository
public interface RequirementryRepository extends JpaRepository<Requirement, Long> {

	List<Requirement> findByProductSupplierMapping(Long productId);

//	Requirement findById(Long shgCode);//uf
	
}

