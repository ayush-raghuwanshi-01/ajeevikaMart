package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mapit.sup.entity.Demography;

public interface DemographyRepository extends JpaRepository<Demography, Long>{
	
	@Query(value="SELECT od.* FROM demography od  ORDER BY od.demographytypeid,od.demography_name_eng ASC",nativeQuery=true)
	List<Demography> findAllDemography();

	Demography findBydemoGraphyId(Long demoGraphyId);
	Demography findByDemoGraphyIdAndDemoGraphyTypeId(Long demoGraphyId, Long demoGraphyTypeId);

}
