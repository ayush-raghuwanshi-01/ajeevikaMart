package com.mapit.sup.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.ValidIpAddress;

public interface ValidIpAddressRepository extends JpaRepository<ValidIpAddress, Long>{

	
}
