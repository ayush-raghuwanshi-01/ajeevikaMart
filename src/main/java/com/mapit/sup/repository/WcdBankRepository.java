package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.entity.WcdBank;




public interface WcdBankRepository  extends JpaRepository<WcdBank, Long> {

	List<WcdBank> findByIfsc(String id);
	//List<WcdBank> findByOrderByBankAsc();FROM Order o where o.districtCode=:districtCode
	@Query(value = "select * from m_bank b where b.BANK=:BANK", nativeQuery = true)
	List<WcdBank> findByBank( @Param("BANK") String BANK);
    
    @Query(value = "select distinct(bank) from m_bank order by bank", nativeQuery = true)
    List<String> findDistinctBankNames();
//
//    List<WcdBank> findByIfsc(String ifsc);
//    
//    @Query(value = "select count(1) from m_bank where ifsc=?1 and bank=?2", nativeQuery = true)
//    Long checkBankAndIfsc(@Param("ifsc") String ifsc, @Param("bank") String bank);
    @Query(value = "select a.ifsc from WcdBank a where  a.ifsc like %:query% and a.bank =:bank ")
	List<String> findByIfscCode(@Param("query") String query, @Param("bank") String bank);
    
    @Query(value = "select count(1) from m_bank where ifsc=?1 and bank=?2", nativeQuery = true)
    Long checkBankAndIfsc(@Param("ifsc") String ifsc, @Param("bank") String bank);
    
    @Query(value = "SELECT DISTINCT b.BRANCH FROM m_bank b WHERE b.IFSC = :ifsc ORDER BY b.BRANCH", nativeQuery = true)
    List<String> findBranchNamesByIfsc(@Param("ifsc") String ifsc);
   
}
