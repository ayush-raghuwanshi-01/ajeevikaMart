package com.mapit.sup.srlmOnWheels.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.srlmOnWheels.entity.WheelsUniPayRequest;

public interface WheelsUniPayRequestRepository extends JpaRepository<WheelsUniPayRequest, Long> {

    Optional<WheelsUniPayRequest> findByApplicationRefNumber(String applicationRefNumber);

    @Query("select r from WheelsUniPayRequest r " +
            "where (r.responseStatus is null or upper(r.responseStatus) in ('PENDING','P','BOOKED')) " +
            "and r.createdOn <= :cutoff")
    List<WheelsUniPayRequest> findPendingOlderThan(@Param("cutoff") Date cutoff);
}