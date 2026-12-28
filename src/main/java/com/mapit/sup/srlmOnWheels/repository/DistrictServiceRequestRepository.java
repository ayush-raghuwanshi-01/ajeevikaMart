package com.mapit.sup.srlmOnWheels.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.srlmOnWheels.entity.DistrictServiceRequest;

@Repository
public interface DistrictServiceRequestRepository extends JpaRepository<DistrictServiceRequest, Long> {

	boolean existsByDistrictIdAndIsActive(Integer districtId, Integer isActive);

	@Query(value = """
			SELECT
			    dsr.id AS requestId,
			    dsr.district_id AS districtId,
			    d.demography_name_eng AS districtName,
			    dsr.status_id AS statusId,
			    s.status_name AS statusName,
			    dsr.created_date AS createdOn
			FROM tbl_district_service_request dsr
			INNER JOIN demography d
			    ON d.demographyid = dsr.district_id
			INNER JOIN mst_service_status s
			    ON s.id = dsr.status_id
			WHERE dsr.user_id = :userId

			ORDER BY dsr.id DESC
			LIMIT 1
			""", nativeQuery = true)
	Map<String, Object> getMyRequest(@Param("userId") Long userId);

	@Query(value = """
			SELECT
			    dsr.id AS requestId,
			    dsr.user_id AS userId,
			    u.username,
			    dsr.district_id AS districtId,
			    d.demography_name_eng AS districtName,
			    d.demography_name_hi AS districtNameHi,
			    dsr.status_id AS statusId,
			    ss.status_name AS statusName,
			    dsr.is_active AS isActive,
			    dsr.created_date AS requestDate
			FROM tbl_district_service_request dsr
			INNER JOIN demography d
			    ON d.demographyid=dsr.district_id
			INNER JOIN mst_service_status ss
			    ON ss.id=dsr.status_id
			INNER JOIN users u
			    ON u.id=dsr.user_id
			WHERE
			(:search='' OR
			u.username LIKE CONCAT('%',:search,'%')
			OR d.demography_name_eng LIKE CONCAT('%',:search,'%'))
			ORDER BY dsr.created_date DESC
			LIMIT :start,:length
			""", nativeQuery = true)
	List<Map<String, Object>> getDistrictServiceRequests(@Param("search") String search, @Param("start") Integer start,
			@Param("length") Integer length);

	@Query(value = """
			SELECT COUNT(*)
			FROM tbl_district_service_request dsr
			INNER JOIN demography d
			ON d.demographyid=dsr.district_id
			INNER JOIN users u
			ON u.id=dsr.user_id
			WHERE
			(:search='' OR
			u.username LIKE CONCAT('%',:search,'%')
			OR d.demography_name_eng LIKE CONCAT('%',:search,'%'))
			""", nativeQuery = true)
	Long countDistrictServiceRequests(@Param("search") String search);

	boolean existsByDistrictId(Integer districtId);

}