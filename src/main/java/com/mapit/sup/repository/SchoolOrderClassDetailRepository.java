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
 * import com.mapit.sup.entity.SchoolOrderClassDetail;
 * 
 * public interface SchoolOrderClassDetailRepository extends
 * JpaRepository<SchoolOrderClassDetail, Long> {
 * 
 * List<SchoolOrderClassDetail> findByOrderId(String orderId);
 * 
 * @Modifying
 * 
 * @Query(value =
 * "delete from  tbl_school_order_class_details where order_id=:id and school_code=:schCode and session_id=:si"
 * ,nativeQuery=true) int deleteAllDataByOrderIdAndSchCode(@Param("id") String
 * orderId,@Param("schCode") Long schCode, @Param("si") Long si );
 * 
 * @Modifying
 * 
 * @Query(value =
 * "delete from  tbl_school_order_class_details where order_id=:id and school_code=:schCode and session_id =4"
 * ,nativeQuery=true) int cancelBulkOrder(@Param("id") String
 * orderId,@Param("schCode") Long schCode);
 * 
 * SchoolOrderClassDetail findBySchoolCodeAndClassTypeIdAndOrderId (Long
 * schoolCode,Long classId,String OrderId);
 * 
 * }
 */