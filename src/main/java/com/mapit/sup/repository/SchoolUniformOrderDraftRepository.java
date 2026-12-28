package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.entity.SchoolUniformOrderDraft;

public interface SchoolUniformOrderDraftRepository extends JpaRepository<SchoolUniformOrderDraft, Long> {

    SchoolUniformOrderDraft  findByOrderId(String orderId);
    
    SchoolUniformOrderDraft  findByFileId(Long fileId);
    
    List<SchoolUniformOrderDraft> findByMobileNo(String mobileNo);
    
    List<SchoolUniformOrderDraft> findBySchCode(Long schCode);
    
    List<SchoolUniformOrderDraft> findBySchCodeAndSessionId(Long schCode, Long sessionId);

	List<SchoolUniformOrderDraft> findByOrderStatusAndAdvPmtSmsSent(Long orderStatusInitialPaymentSuccess, long l);

	//List<String> findByOrderForAddDescription(ProfileBean userProfileBean, String query);
	@Query(value = "select a.orderId from SchoolUniformOrderDraft a where a.orderId like %:query%  and a.subDepartmentId =:subDepId and a.blockDemographyId=:blockDemoId ")
   	List<String> findByOrderForAddDescription(@Param("query") String query, @Param ("blockDemoId") Long blockDemoId , @Param("subDepId") Long subDepId );

	SchoolUniformOrderDraft findByOrderIdAndBlockDemographyId(String orderId, Long demoGraphyId);

	SchoolUniformOrderDraft findByOrderIdAndOrderStatus(String orderId, Long draftOrderStatusPending);

	List<SchoolUniformOrderDraft> findByFileIdAndOrderStatus(Long fileId, Long draftOrderStatusInitiate);
}
