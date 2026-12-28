package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.trade.dto.CustomerAddressDto;
import com.mapit.sup.trade.dto.CustomerAddressResponseDto;
import com.mapit.sup.trade.entity.CustomerAddress;

public interface CustomerAddressService {
	
	public List<CustomerAddress> getAddresses(Long customerId);

	/** Saved addresses + customer-table present address (flag true, id null) prepended when present. */
	public List<CustomerAddressResponseDto> getAddressesByUserId(Long userId);

	public CustomerAddressDto saveNewAddress(CustomerAddressDto cutoAddress);

	public String deleteCustomerAddress(Long id);
}
