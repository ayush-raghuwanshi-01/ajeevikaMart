package com.mapit.sup.trade.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.entity.SrlmSHG;


@Repository
public interface SellerRepository extends JpaRepository<SrlmSHG, Long> {
	//List<SrlmSHG> findByShgGroupCode(Users user);
    //List<SrlmSHG> findByShgGroupCode(String shgGroupCode);
	SrlmSHG findByShgGroupCode(String shgGroupCode);
}