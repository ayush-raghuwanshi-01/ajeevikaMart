package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.trade.dto.CustomerReturnItemBankDetailsDTO;
import com.mapit.sup.trade.dto.CustomerReturnItemBankDetailsRequestDTO;

public interface CustomerReturnItemBankDetailsService {

    CustomerReturnItemBankDetailsDTO saveBankDetails(
            CustomerReturnItemBankDetailsRequestDTO request,
            Long userId,
            Long customerId);
    
    List<CustomerReturnItemBankDetailsDTO> getBankDetails(Long customerId);

    void setDefaultBankDetails(Long id, Long customerId);
}