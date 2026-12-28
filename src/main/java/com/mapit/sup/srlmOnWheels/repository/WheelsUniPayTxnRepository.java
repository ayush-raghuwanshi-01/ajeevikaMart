package com.mapit.sup.srlmOnWheels.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.srlmOnWheels.entity.WheelsUniPayTxn;

public interface WheelsUniPayTxnRepository extends JpaRepository<WheelsUniPayTxn, Long> {

    boolean existsByApplicationRefNumber(String applicationRefNumber);
}
