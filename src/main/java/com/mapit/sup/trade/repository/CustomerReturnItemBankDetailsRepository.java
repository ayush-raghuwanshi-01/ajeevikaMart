package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.CustomerReturnItemBankDetails;

@Repository
public interface CustomerReturnItemBankDetailsRepository
        extends JpaRepository<CustomerReturnItemBankDetails, Long> {

    boolean existsByCustomerIdAndAccountNo(
            Long customerId,
            String accountNo);

    long countByCustomerIdAndIsActiveTrue(
            Long customerId);

    @Modifying
    @Query("""
        UPDATE CustomerReturnItemBankDetails
        SET isDefault = false
        WHERE customerId = :customerId
        AND isActive = true
        """)
    void resetDefaultAccount(
            @Param("customerId") Long customerId);

    List<CustomerReturnItemBankDetails>
    findByCustomerIdAndIsActiveTrue(Long customerId);

    CustomerReturnItemBankDetails
    findByIdAndCustomerIdAndIsActiveTrue(
            Long id,
            Long customerId);

//    @Modifying
//    @Query("""
//        UPDATE CustomerReturnItemBankDetails
//        SET isDefault = false
//        WHERE customerId = :customerId
//        AND isActive = true
//        """)
//    void resetDefaultAccount(
//            @Param("customerId") Long customerId);

    @Modifying
    @Query("""
        UPDATE CustomerReturnItemBankDetails
        SET isDefault = true
        WHERE id = :id
        AND customerId = :customerId
        AND isActive = true
        """)
    void setDefaultAccount(
            @Param("id") Long id,
            @Param("customerId") Long customerId);
}
