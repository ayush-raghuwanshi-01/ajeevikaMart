package com.mapit.sup.srlmOnWheels.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mapit.sup.srlmOnWheels.entity.ServiceFeedback;

public interface ServiceFeedbackRepository extends JpaRepository<ServiceFeedback, Long> {

	boolean existsByRequestId(Long requestId);

	@Query("""
			SELECT f
			FROM ServiceFeedback f
			WHERE f.providerId = :providerId
			AND (:serviceId IS NULL OR f.serviceId = :serviceId)
			ORDER BY f.createdDate DESC
			""")
	List<ServiceFeedback> getFeedbacks(Long providerId, Long serviceId);
}