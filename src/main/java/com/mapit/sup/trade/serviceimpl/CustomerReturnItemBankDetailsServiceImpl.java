package com.mapit.sup.trade.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.trade.dto.CustomerReturnItemBankDetailsDTO;
import com.mapit.sup.trade.dto.CustomerReturnItemBankDetailsRequestDTO;
import com.mapit.sup.trade.entity.CustomerReturnItemBankDetails;
import com.mapit.sup.trade.repository.CustomerReturnItemBankDetailsRepository;
import com.mapit.sup.trade.service.CustomerReturnItemBankDetailsService;

@Service
public class CustomerReturnItemBankDetailsServiceImpl
        implements CustomerReturnItemBankDetailsService {

    @Autowired
    private CustomerReturnItemBankDetailsRepository repository;

    @Override
    @Transactional
    public CustomerReturnItemBankDetailsDTO saveBankDetails(
            CustomerReturnItemBankDetailsRequestDTO request,
            Long userId,
            Long customerId) {

        // Validate account number
        if (request.getAccountNo() == null
                || request.getConfirmAccountNo() == null
                || !request.getAccountNo()
                        .equals(request.getConfirmAccountNo())) {

            throw new RuntimeException(
                    "Account number and confirm account number do not match");
        }

        // Check duplicate account
        boolean accountExists =
                repository.existsByCustomerIdAndAccountNo(
                        customerId,
                        request.getAccountNo());

        if (accountExists) {
            throw new RuntimeException(
                    "This bank account is already added");
        }

        // Check existing active accounts
        long accountCount =
                repository.countByCustomerIdAndIsActiveTrue(customerId);

        boolean isDefault =
                Boolean.TRUE.equals(request.getIsDefault());

        /*
         * If this is customer's first account,
         * automatically make it default.
         */
        if (accountCount == 0) {
            isDefault = true;
        }

        /*
         * If new account is default,
         * make existing default account non-default.
         */
        if (isDefault) {
            repository.resetDefaultAccount(customerId);
        }

        CustomerReturnItemBankDetails bankDetails =
                new CustomerReturnItemBankDetails();

        bankDetails.setUserId(userId);
        bankDetails.setCustomerId(customerId);
        bankDetails.setBankName(request.getBankName());
        bankDetails.setIfscCode(request.getIfscCode());
        bankDetails.setBranchName(request.getBranchName());
        bankDetails.setAccountNo(request.getAccountNo());
        bankDetails.setIsDefault(isDefault);
        bankDetails.setIsActive(true);
        bankDetails.setCreatedBy(userId);

        CustomerReturnItemBankDetails saved =
                repository.save(bankDetails);

        return convertToDTO(saved);
    }
    

    @Override
    public List<CustomerReturnItemBankDetailsDTO> getBankDetails(
            Long customerId) {

        List<CustomerReturnItemBankDetails> bankDetailsList =
                repository.findByCustomerIdAndIsActiveTrue(customerId);

        return bankDetailsList.stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Override
    @Transactional
    public void setDefaultBankDetails(
            Long id,
            Long customerId) {

        CustomerReturnItemBankDetails bankDetails =
                repository.findByIdAndCustomerIdAndIsActiveTrue(
                        id, customerId);

        if (bankDetails == null) {
            throw new RuntimeException("Bank account not found");
        }

        repository.resetDefaultAccount(customerId);

        repository.setDefaultAccount(id, customerId);
    }



    private CustomerReturnItemBankDetailsDTO convertToDTO(
            CustomerReturnItemBankDetails entity) {

        CustomerReturnItemBankDetailsDTO dto =
                new CustomerReturnItemBankDetailsDTO();

        dto.setId(entity.getId());
        dto.setUserId(entity.getUserId());
        dto.setCustomerId(entity.getCustomerId());
        dto.setBankName(entity.getBankName());
        dto.setIfscCode(entity.getIfscCode());
        dto.setBranchName(entity.getBranchName());
        dto.setAccountNo(entity.getAccountNo());
        dto.setIsDefault(entity.getIsDefault());
        dto.setIsActive(entity.getIsActive());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }
}