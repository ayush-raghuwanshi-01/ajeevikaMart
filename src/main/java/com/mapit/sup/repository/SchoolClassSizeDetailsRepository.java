/*
 * package com.mapit.sup.repository;
 * 
 * import java.util.List;
 * 
 * import org.springframework.data.jpa.repository.JpaRepository; import
 * org.springframework.data.jpa.repository.Query; import
 * org.springframework.data.repository.query.Param;
 * 
 * import com.mapit.sup.entity.SchoolClassSizeDetails;
 * 
 * public interface SchoolClassSizeDetailsRepository extends
 * JpaRepository<SchoolClassSizeDetails, Long>{
 * 
 * List<SchoolClassSizeDetails> findBySchCode(Long schoolCode);
 * 
 * SchoolClassSizeDetails findByClassId(Long classId);
 * 
 * @Query(
 * value="select case when sum(count) > 0 then sum(count) else 0 end as count from tbl_school_class_size_details where sch_code=?1 and class_id =?2 and gender=?3"
 * ,nativeQuery=true) Long findTotalSeatCount(@Param("sch_code") Long
 * schCode, @Param("class_id") Long classId, @Param("gender") String gender);
 * 
 * }
 */