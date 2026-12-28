package com.mapit.sup.srlmOnWheels.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.srlmOnWheels.entity.ServiceRequestStatus;

@Repository
public interface ServiceRequestStatusRepository
        extends JpaRepository<ServiceRequestStatus, Integer> {

    Optional<ServiceRequestStatus> findByStatusNameIgnoreCaseAndIsActive(String statusName,Integer isActive);
    List<ServiceRequestStatus> findByIsActiveOrderByIdAsc(Integer isActive);

}
