/*
 * package com.mapit.sup.repository;
 * 
 * import java.util.List;
 * 
 * import org.springframework.data.jpa.repository.JpaRepository; import
 * org.springframework.data.jpa.repository.Modifying; import
 * org.springframework.data.jpa.repository.Query; import
 * org.springframework.data.repository.query.Param;
 * 
 * import com.mapit.sup.constants.Constants; import
 * com.mapit.sup.entity.SchoolClassDetails;
 * 
 * public interface SchoolClassDetailsRepository extends
 * JpaRepository<SchoolClassDetails, Long>{
 * 
 * @Query(value = "SELECT s.* FROM "+ Constants.tbl_school_class_details
 * +" AS s  WHERE school_code =:schCode ",nativeQuery = true)
 * List<SchoolClassDetails> findBySchoolCode(@Param("schCode") Long schCode);
 * 
 * @Query(value = "SELECT s.* FROM "+ Constants.tbl_school_class_details
 * +" AS s  WHERE school_code =:schCode and session_id =:sessionId ",nativeQuery
 * = true) List<SchoolClassDetails>
 * findBySchoolCodeAndSessionId(@Param("schCode") Long
 * schCode, @Param("sessionId") Long sessionId);
 * 
 * @Query(value = "SELECT s.* FROM "+ Constants.tbl_school_class_details
 * +" AS s  WHERE school_code =:schCode and order_status_2020='N'",nativeQuery =
 * true) List<SchoolClassDetails> findBySchoolCodeForOrder(@Param("schCode")
 * Long schCode);
 * 
 * 
 * 
 * @Query(value = "SELECT s.* FROM "+ Constants.tbl_school_class_details
 * +" AS s  WHERE s.school_code =:schCode and s.session_Id =:sessionId "
 * ,nativeQuery = true) List<SchoolClassDetails>
 * findBySchoolCodeWithSession(@Param("schCode") Long
 * schCode, @Param("sessionId") Long sessionId);
 * 
 * @Query(value = "SELECT s.* FROM "+ Constants.tbl_school_class_details
 * +" AS s  WHERE s.school_code =:schCode and s.order_status_2020='N' and s.session_Id =:sessionId "
 * ,nativeQuery = true) List<SchoolClassDetails>
 * findBySchoolCodeForOrderWithSession(@Param("schCode") Long
 * schCode, @Param("sessionId") Long sessionId);
 * 
 * @Modifying
 * 
 * @Query(value =
 * "update tbl_school_class_details set order_status_2020='N' where school_code=:schCode and session_id=:si"
 * ,nativeQuery = true) int updateAllDataBySchCode(@Param("schCode") Long
 * schCode ,@Param("si") Long si );
 * 
 * @Modifying
 * 
 * @Query(value =
 * "update tbl_school_class_details set order_status_2020='N' where school_code=:schCode and session_id=4"
 * ,nativeQuery = true) int updateBulkOrderData(@Param("schCode") Long schCode);
 * 
 * }
 */