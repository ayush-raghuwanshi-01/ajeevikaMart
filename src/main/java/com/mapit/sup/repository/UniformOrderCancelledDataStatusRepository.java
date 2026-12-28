package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.entity.UniformOrderCancelledDataStatus;

public interface UniformOrderCancelledDataStatusRepository
		extends JpaRepository<UniformOrderCancelledDataStatus, Integer> {

	List<UniformOrderCancelledDataStatus> findByDistrictDemographyNameAndSessionIdAndIsUrbanAndOrderStatus(
			String districtDemographyName, Long sessionId, int isUrban, Long orderStatus);

	@Query("SELECT COUNT(u) FROM UniformOrderCancelledDataStatus u WHERE u.districtDemographyName = :districtDemographyName AND u.sessionId = :sessionId AND u.isUrban = :isUrban AND u.orderStatus = :orderStatus")
	Long countByDistrictDemographyNameAndSessionIdAndIsUrbanAndOrderStatus(
			@Param("districtDemographyName") String districtDemographyName, @Param("sessionId") Long sessionId,
			@Param("isUrban") int isUrban, @Param("orderStatus") Long orderStatus);

	UniformOrderCancelledDataStatus findByOrderId(String orderId);
}
