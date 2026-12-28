package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.entity.SrlmShgMember;

public interface SrlmShgMemberRepository extends JpaRepository<SrlmShgMember, Long> {

    List<SrlmShgMember> findByShgGroupCode(String shgGroupCode);

    SrlmShgMember findByShgMemberCode(String shgMemberCode);

    @Query(value =
            "SELECT " +
                    "ssm.shg_group_code AS shgGroupCode, " +
                    "ssm.shg_member_code AS shgMemberCode, " +
                    "ssm.member_name AS memberName, " +
                    "ssm.belonging_name AS belongingName, " +
                    "ssm.gender AS gender, " +
                    "ssm.ac_no AS accountNumber, " +
                    "bank.Bank_Name AS bankName, " +
                    "branch.Branch_Name AS branchName, " +
                    "branch.IFSC_Code AS ifscCode " +
                    "FROM srlm_shg_member ssm " +
                    "LEFT JOIN data_srlm_bank_master bank ON ssm.mem_bank_code = bank.Bank_Code " +
                    "LEFT JOIN data_srlm_bank_branch_details branch ON ssm.mem_branch_code = branch.Branch_Code " +
                    "WHERE ssm.shg_member_code = :memberCode ",
            nativeQuery = true)
    List<Object[]> fetchMemberBankDetailsByMemberCode(@Param("memberCode") String memberCode);
}