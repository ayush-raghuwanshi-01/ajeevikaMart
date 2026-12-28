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
 * import com.mapit.sup.entity.SchoolUniformOrder;
 * 
 * public interface SchoolUniformOrderRepository extends
 * JpaRepository<SchoolUniformOrder, Long> {
 * 
 * SchoolUniformOrder findByOrderId(String orderId);
 * 
 * SchoolUniformOrder findByFileId(Long fileId);
 * 
 * List<SchoolUniformOrder> findByMobileNo(String mobileNo);
 * 
 * List<SchoolUniformOrder> findBySchCode(Long schCode);
 * 
 * List<SchoolUniformOrder> findBySchCodeAndSessionId(Long schCode, Long
 * sessionId);
 * 
 * List<SchoolUniformOrder> findByOrderStatusAndAdvPmtSmsSent(Long
 * orderStatusInitialPaymentSuccess, long l);
 * 
 * List<SchoolUniformOrder> findByShgGroupCodeAndSessionId(String shgGroupCode,
 * Long sessionId); // List<String> findByOrderForAddDescription(ProfileBean
 * userProfileBean, String // query);
 * 
 * @Query(value =
 * "select a.orderId from SchoolUniformOrder a where a.orderId like %:query%  and a.subDepartmentId =:subDepId and a.blockDemographyId=:blockDemoId "
 * ) List<String> findByOrderForAddDescription(@Param("query") String
 * query, @Param("blockDemoId") Long blockDemoId,
 * 
 * @Param("subDepId") Long subDepId);
 * 
 * SchoolUniformOrder findByOrderIdAndBlockDemographyId(String orderId, Long
 * demoGraphyId);
 * 
 * 
 * @Modifying
 * 
 * @Query(value =
 * "delete from tbl_school_uniform_order  where order_id=:id and sch_code=:schCode and session_id=:si and order_status = 1"
 * , nativeQuery = true) int deleteAllDataByOrderIdAndSchCode(@Param("id")
 * String orderId, @Param("schCode") Long schCode, @Param("si") Long si);
 * 
 * SchoolUniformOrder findBySchCodeAndOrderIdAndSessionId(Long schCode, String
 * orderId, Long sessionId);
 * 
 * @Modifying
 * 
 * @Query(value =
 * "UPDATE tbl_school_uniform_order SET order_status = 999 WHERE order_id = :id AND sch_code = :schCode AND session_id = 4 AND order_status = 1;"
 * , nativeQuery = true) int cancelBulkOrder(@Param("id") String
 * orderId, @Param("schCode") Long schCode);
 * 
 * //SchoolUniformOrder findBySchCodeAndSessionId(Long schCode, Long sessionId);
 * 
 * // Below functionality is for uploading response file
 * 
 * @Modifying
 * 
 * @Query(value = "UPDATE tbl_school_uniform_order t\r\n" +
 * "SET t.order_status= 7\r\n" +
 * "WHERE  t.session_id =:si and t.order_status in(3,4) and  order_id in(\r\n" +
 * "select s.order_id from sbi_file_details s,upload_respose_file_pfms u\r\n" +
 * "where s.credit_reference=u.transaction_key and\r\n" +
 * "s.release_payment_type=u.payment_type and s.release_payment_type =:pt\r\n" +
 * ")",nativeQuery = true) int
 * advanceUpdateAllDataBytransactionkey(@Param("si")Long sessionId
 * ,@Param("pt")String paymentType);
 * 
 * 
 * @Modifying
 * 
 * @Query(value =
 * "   UPDATE tbl_school_uniform_order t SET t.order_status=14  where t.session_id =:si and  \r\n"
 * + "   t.order_status = 10 and  order_id in(\r\n" +
 * "         select s.order_id from sbi_file_details s join upload_respose_file_pfms u\r\n"
 * +
 * "			on s.credit_reference= u.transaction_key  where u.payment_type=:pt and s.credit_amount=u.net_amount)"
 * ,nativeQuery = true) int finalUpdateAllDataBytransactionkey(@Param("si")Long
 * sessionId ,@Param("pt")String paymentType);
 * 
 * 
 * 
 * }
 */