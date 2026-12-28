package com.mapit.sup.trade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.entity.Users;
import com.mapit.sup.trade.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

	Customer findByMobileNo(String mobile);

	Customer findByEmailId(String emailId);

//	Customer findById(Long id);

	List<Customer> findByUsers(Users user);

	long countByMobileNoAndIsMobileVerified(String mobileNo, Boolean isMobile);

	Optional<Customer> findByUsersId(Long userId);
	
	Customer findByUsers_Id(Long userId);

	@Query(" select c from Customer c where LOWER(TRIM( CONCAT(c.firstName, ' ', c.lastName))) \n" +
			"         LIKE LOWER( CONCAT('%', TRIM( :search), '%')) " +
			" OR LOWER(TRIM( c.firstName)) LIKE LOWER( CONCAT('%', TRIM( :search), '%'))" +
			" OR LOWER(TRIM(c.lastName)) LIKE LOWER( CONCAT('%', TRIM( :search), '%'))" +
			" OR TRIM( c.mobileNo) LIKE  CONCAT('%', TRIM( :search), '%') " +
			" OR TRIM(c.users.username) LIKE  CONCAT('%', TRIM( :search), '%')  " +
			" OR LOWER(TRIM( c.presentCity)) LIKE LOWER( CONCAT('%', TRIM( :search), '%'))" +
			" OR LOWER(TRIM(c.permanentCity)) LIKE LOWER( CONCAT('%', TRIM( :search), '%'))" +
			" OR LOWER(TRIM( c.presentPinCode))  LIKE LOWER( CONCAT('%', TRIM( :search), '%'))" +
			" OR LOWER(TRIM( c.permanentPinCode))  LIKE LOWER( CONCAT('%', TRIM( :search), '%'))" +
			" OR LOWER(TRIM( c.presentFullAddress))  LIKE LOWER( CONCAT('%', TRIM( :search), '%'))" +
			" OR LOWER(TRIM( c.permanentFullAddress)) LIKE LOWER( CONCAT('%', TRIM( :search), '%'))" +
			" OR LOWER(TRIM(c.gender)) = LOWER(TRIM( :search)) ")
	Page<Customer> findBySearchVal(@Param("search") String search ,Pageable pageable);
}
