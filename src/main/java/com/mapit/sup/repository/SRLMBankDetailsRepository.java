package com.mapit.sup.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.entity.SRLMBankDetails;


@Repository
public interface SRLMBankDetailsRepository extends JpaRepository<SRLMBankDetails, Long>{
	
	SRLMBankDetails findByBranchCodeAndBankCode(String branchCode,String  bankCode);

	List<SRLMBankDetails> findByBankCode(String bankCode1);

	SRLMBankDetails findByBranchCode(String id);

	SRLMBankDetails findByBankCodeAndBranchCode(String bankCode, String bankBranchCode);
	
	@Query(value = "select a.ifscCode from SRLMBankDetails a where  lower(a.ifscCode)  like lower (concat('%',:query,'%'))  and a.bankCode =:bankCode ")
   	List<String> findByIfscCodeSrlm(@Param("query") String query, @Param("bankCode") String bankCode);
	/*lower(u.name) like lower(concat('%', :nameToFind,'%'))
	 * @Query( value = "   SELECT DISTINCT  bank_code,bank_name" +
	 * "  FROM school_education.data_srlm_bankdetails", nativeQuery = true)
	 * List<SRLMBankDetails> findByBankCode();
	 */

	List<SRLMBankDetails> findByIfscCode(String id);
	
	Optional<SRLMBankDetails> findById(Long id);
	
	//SRLMBankDetails findByIfscCodes(String ifscCode);

	

	
	
	
}
