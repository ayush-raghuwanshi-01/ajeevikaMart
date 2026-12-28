/*
 * package com.mapit.sup.repository;
 * 
 * import java.util.List;
 * 
 * import org.springframework.data.jpa.repository.JpaRepository; import
 * org.springframework.data.jpa.repository.Query; import
 * org.springframework.data.repository.query.Param;
 * 
 * import com.mapit.sup.entity.SULMBankBranchDetails; import
 * com.mapit.sup.entity.SULMBankMaster;
 * 
 * public interface SULMBankDetailsRepository extends
 * JpaRepository<SULMBankBranchDetails, Long> {
 * 
 * SULMBankBranchDetails findBySULMBankMaster_BankCodeAndBranchCode(Long
 * bankCode,Long branchCode);
 * 
 * List<SULMBankBranchDetails>
 * findBySULMBankMasterOrderByBranchNameAsc(SULMBankMaster bankCode1);
 * 
 * SULMBankBranchDetails findByBranchCode(Long id);
 * 
 * @Query(value =
 * "select a.ifscCode from SULMBankBranchDetails a inner join a.sULMBankMaster as b  where   a.ifscCode like %:query%  and b.bankCode =:bankCode "
 * ) List<String> findByifsc_CodeSulm(@Param("query") String
 * query, @Param("bankCode") Long bankCode); // @Query(value =
 * "select a.branchName from SULMBankBranchDetails a   where   a.ifsc_Code =:id  "
 * ) // List<SULMBankBranchDetails> findByIfsc__Code( @Param("id") String id);
 * 
 * //@Query(value =
 * "select b.Branch_Name from data_sulm_bank_branch_details b where b.IFSC_Code=:id"
 * , nativeQuery = true) List<SULMBankBranchDetails> findByIfscCode( String id);
 * }
 */