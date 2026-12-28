package com.mapit.sup.trade.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.trade.dto.CustomerAddressDto;
import com.mapit.sup.trade.dto.CustomerAddressResponseDto;
import com.mapit.sup.trade.entity.Customer;
import com.mapit.sup.trade.entity.CustomerAddress;
import com.mapit.sup.trade.repository.CustomerAddressRepository;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.service.CustomerAddressService;

@Service
public class CustomerAddressServiceImpl implements CustomerAddressService {
	
	@Autowired
	CustomerAddressRepository customerAddressRepository;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	CustomerRepository customerRepository;
	
	public List<CustomerAddress> getAddresses(Long customerId) {
	    return customerAddressRepository.findByCustomerIdAndIsActive(customerId, true);
	}

	@Override
	public List<CustomerAddressResponseDto> getAddressesByUserId(Long userId) {
		List<CustomerAddressResponseDto> result = new ArrayList<>();
		if (userId == null) {
			return result;
		}

		Customer customer = customerRepository.findByUsers_Id(userId);
		if (customer == null) {
			return result;
		}

		List<CustomerAddress> saved = customerAddressRepository
				.findByCustomerIdAndIsActive(customer.getId(), true);
		if (saved != null) {
			for (CustomerAddress addr : saved) {
				result.add(toDto(addr, false));
			}
		}

		CustomerAddressResponseDto present = buildPresentAddressDto(customer, userId);
		if (present != null) {
			result.add(0, present);
		}
		return result;
	}

	private CustomerAddressResponseDto toDto(CustomerAddress addr, boolean isCustomerPresentAddress) {
		CustomerAddressResponseDto dto = new CustomerAddressResponseDto();
		dto.setId(addr.getId());
		dto.setUserId(addr.getUserId());
		dto.setCustomerId(addr.getCustomerId());
		dto.setStateId(addr.getStateId());
		dto.setStateName(addr.getStateName());
		dto.setDistrictId(addr.getDistrictId());
		dto.setDistrictName(addr.getDistrictName());
		dto.setCity(addr.getCity());
		dto.setPinCode(addr.getPinCode());
		dto.setPostOfficeName(addr.getPostOfficeName());
		dto.setFullAddress(addr.getFullAddress());
		dto.setIsActive(addr.getIsActive());
		dto.setIsCustomerPresentAddress(isCustomerPresentAddress);
		return dto;
	}

	private CustomerAddressResponseDto buildPresentAddressDto(Customer customer, Long userId) {
		String pin = customer.getPresentPinCode();
		String full = customer.getPresentFullAddress();
		if (StringUtils.isBlank(pin) && StringUtils.isBlank(full)) {
			return null;
		}

		CustomerAddressResponseDto present = new CustomerAddressResponseDto();
		present.setId(null);
		present.setCustomerId(customer.getId());
		present.setUserId(userId);
		present.setStateId(customer.getPresentStateId());
		present.setStateName(customer.getPresentStateName());
		present.setDistrictId(customer.getPresentDistrictId());
		present.setDistrictName(customer.getPresentDistrictName());
		present.setCity(customer.getPresentCity());
		present.setPinCode(pin);
		present.setPostOfficeName(customer.getPresentPostofficeName());
		present.setFullAddress(full);
		present.setIsActive(true);
		present.setIsCustomerPresentAddress(true);
		return present;
	}


	@Override
	public CustomerAddressDto saveNewAddress(CustomerAddressDto cutoAddress) {
		 try {
		        CustomerAddress newAddress = new CustomerAddress();

		      
		        newAddress.setUserId(cutoAddress.getUserId());
		       
		        Customer customer = customerRepository.findByUsers_Id(cutoAddress.getUserId());

		        newAddress.setCustomerId(customer.getId());
		        newAddress.setDistrictId(cutoAddress.getDistrictId());
		        newAddress.setPinCode(cutoAddress.getPinCode());
		        newAddress.setDistrictName(cutoAddress.getDistrictName());
		        newAddress.setFullAddress(cutoAddress.getFullAddress());
		        newAddress.setPostOfficeName(cutoAddress.getPostofficeName());
		        newAddress.setStateName(cutoAddress.getStateName());
		        newAddress.setIsActive(true);
		        
		        

		        customerAddressRepository.save(newAddress);
		        
		        cutoAddress.setCustomerId(newAddress.getCustomerId()); //mapping for response
		     
		        

		        return cutoAddress;

		    } catch (Exception e) {
		        throw new RuntimeException("Failed to save address", e);
		    }
	}


	@Override
	public String deleteCustomerAddress(Long id) {
			CustomerAddress ca = customerAddressRepository.findById(id).orElse(null);
			
			if(ca != null) {
				ca.setIsActive(false);
				customerAddressRepository.save(ca);
				return "address inactivated successfully"; 	
			}
			
			 return "Address not found";
	}
}
