/*
 * package com.mapit.sup.repository;
 * 
 * import org.springframework.data.jpa.repository.JpaRepository; import
 * org.springframework.data.jpa.repository.Modifying; import
 * org.springframework.data.jpa.repository.Query; import
 * org.springframework.data.repository.query.Param;
 * 
 * import com.mapit.sup.entity.SchoolSessionDetailConfig;
 * 
 * 
 * public interface SchoolSessionDetailConfigRepository extends
 * JpaRepository<SchoolSessionDetailConfig , Long>{
 * 
 * SchoolSessionDetailConfig findBySchCodeAndSessionId(Long schCode, Long
 * sessionId);
 * 
 * @Modifying
 * 
 * @Query(value =
 * "update tbl_school_session_detail_config set order_placed_status='N' where sch_code=:schCode and session_id=:si"
 * ,nativeQuery = true) int updateAllDataBySchCode(@Param("schCode") Long
 * schCode,@Param("si") Long si);
 * 
 * @Modifying
 * 
 * @Query(value =
 * "update tbl_school_session_detail_config set order_placed_status='N' where sch_code=:schCode and session_id=4"
 * ,nativeQuery = true) int updateBulkOrderData(@Param("schCode") Long schCode);
 * }
 */