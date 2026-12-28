package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.CustomerAddress;

@Repository
public interface CustomerAddressRepository extends JpaRepository<CustomerAddress,Long>{
	
	
	public List<CustomerAddress> findByCustomerIdAndIsActive(Long customerId, Boolean isActive);


}
