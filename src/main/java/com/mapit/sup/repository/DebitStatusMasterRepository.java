package com.mapit.sup.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.entity.DebitStatusMaster;
@Repository
public interface DebitStatusMasterRepository extends JpaRepository<DebitStatusMaster, Long>{

	DebitStatusMaster findByStatusCode(String statusCode);

}
