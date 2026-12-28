package com.mapit.sup.srlmOnWheels.repository;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.srlmOnWheels.entity.ServiceProviderSamagra;

@Repository
public interface ServiceProviderSamagraRepository extends JpaRepository<ServiceProviderSamagra, Long> {

	ServiceProviderSamagra findBySamagraId(String samagraId);

    //List<ServiceProviderSamagra> findByServiceProviderId(Long serviceProviderId);
	
	   Optional<ServiceProviderSamagra>
       findByServiceProviderId(Long serviceProviderId);

	   List<ServiceProviderSamagra>
	   findByServiceProviderIdIn(
	           List<Long> providerIds);
}