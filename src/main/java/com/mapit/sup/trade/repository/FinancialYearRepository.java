package com.mapit.sup.trade.repository;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.FinancialYear;

@Repository
public interface FinancialYearRepository extends JpaRepository<FinancialYear, Long> {


	@Query("SELECT fy FROM FinancialYear fy WHERE :currentDate BETWEEN fy.fromDate AND fy.toDate")
	FinancialYear findByDate(@Param("currentDate") Date currentDate);

}
