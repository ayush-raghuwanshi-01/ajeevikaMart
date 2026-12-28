package com.mapit.sup.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.entity.UniformOrderCancellationData;

@Repository
public interface UniformOrderCancellationDataRepository extends JpaRepository<UniformOrderCancellationData, Long> {

	public UniformOrderCancellationData findByOrderId(String orderId);

}
