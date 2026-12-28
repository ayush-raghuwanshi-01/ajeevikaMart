package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.entity.SrlmBankData;

@Repository
public interface SrlmBankDataRepository extends JpaRepository<SrlmBankData, Long> {

    public SrlmBankData findByBankName(String bankName);

    public SrlmBankData findByBankCode(Long bankCode);


    @Query(value = "SELECT  IFSC_Code, " +
            "				Branch_name " +
            "FROM data_srlm_bank_branch_details " +
            "WHERE Branch_code = :branchCode",
            nativeQuery = true)
    List<Object[]> findBranchDetailsByCode(@Param("branchCode") Long branchCode);

    //public SrlmBankData findById(Long id);


}
