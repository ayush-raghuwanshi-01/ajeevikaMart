package com.mapit.sup.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.SchoolMaster;



public interface SchoolMasterRepository extends JpaRepository<SchoolMaster, Long>{

	/*
	 * @Query(value =
	 * "select CONCAT(' [', mainItemCode, ']',' -  ' ,mainItemName ,' - ' ,id ) from MainItem where ( mainItemName like %:query% or "
	 * + " mainItemCode like %:query%  or  id like %:query% ) " +
	 * " and mainItemStatus = 'Active'") List<String>
	 * findByMainItemCodeContainingOrMainItemNameContainingAndMainItemStatus(@Param(
	 * "query") String query);
	 */

	SchoolMaster findBySchCode(Long schCode);



}
