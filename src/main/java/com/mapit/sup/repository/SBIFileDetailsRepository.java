/*
 * package com.mapit.sup.repository;
 * 
 * import java.util.List;
 * 
 * import org.springframework.data.jpa.repository.JpaRepository; import
 * org.springframework.stereotype.Repository;
 * 
 * import com.mapit.sup.entity.SbiFileDetails;
 * 
 * @Repository public interface SBIFileDetailsRepository extends
 * JpaRepository<SbiFileDetails, Long>{
 * 
 * List<SbiFileDetails> findSbiFileDetailsByFileId(Long fileId);
 * 
 * List<SbiFileDetails> findSbiFileDetailsByOrderId(String orderId);
 * 
 * List<SbiFileDetails> findByOrderIdAndReleasePaymentType(String orderId,
 * String paymentType); SbiFileDetails
 * findByCreditAmountAndCreditReferenceAndReleasePaymentType(String
 * creditAmount,String creditReference,String releasePaymentType); // @Modifying
 * // @Query(value =
 * "delete from  sbi_file_details where order_id=:id and sch_code=:schCode and session_id in(3,4)"
 * ,nativeQuery=true) // int deleteAllDataByOrderIdAndSchCode(@Param("id")
 * String orderId,@Param("schCode") Long schCode ); //
 * 
 * }
 */