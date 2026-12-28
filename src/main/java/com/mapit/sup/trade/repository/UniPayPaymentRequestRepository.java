package com.mapit.sup.trade.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.trade.entity.UniPayPaymentRequest;

public interface UniPayPaymentRequestRepository extends JpaRepository<UniPayPaymentRequest, Long> {
    Optional<UniPayPaymentRequest> findByApplicationRefNumber(String applicationRefNumber);
    Optional<UniPayPaymentRequest> findTopByOrderIdOrderByIdDesc(Long orderId);
    @Query("select r from UniPayPaymentRequest r " +
            "where (r.responseStatus is null or upper(r.responseStatus) in ('PENDING','P','BOOKED')) " +
            "and r.createdOn <= :cutoff")
     List<UniPayPaymentRequest> findPendingOlderThan(@Param("cutoff") Date cutoff);
}
