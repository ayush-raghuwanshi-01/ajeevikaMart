package com.mapit.sup.trade.controller;



import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.constants.Constants;
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.trade.dto.CustomerReturnItemBankDetailsDTO;
import com.mapit.sup.trade.dto.CustomerReturnItemBankDetailsRequestDTO;
import com.mapit.sup.trade.entity.Customer;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.service.CustomerReturnItemBankDetailsService;
import com.mapit.sup.util.SUPUtil;


@RestController
@RequestMapping("/customer")
public class CustomerReturnItemBankDetailsController {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private UserRepository userRepository;

    @Autowired
    private CustomerReturnItemBankDetailsService customerReturnItemBankDetailsService;


    @PostMapping("/saveCustomerBankDetails")
    public ResponseEntity<?> saveCustomerBankDetails(
            @RequestBody CustomerReturnItemBankDetailsRequestDTO request) {

        try {
            User user = SUPUtil.getUserDetail();

            if (user == null) {
                Map<String, Object> errorResponse = new LinkedHashMap<>();
                errorResponse.put("status", false);
                errorResponse.put("message", "User is not logged in");
                errorResponse.put("data", null);
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
            }

            String userName = user.getUsername();
            Users users = userRepository.findByUsernameAndStatus(userName, Constants.STATUS_ACTIVE);
            
            if (users == null) {
                Map<String, Object> errorResponse = new LinkedHashMap<>();
                errorResponse.put("status", false);
                errorResponse.put("message", "Active user profile not found");
                errorResponse.put("data", null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
            }

            Customer customer = customerRepository.findByUsers_Id(users.getId());
            
            if (customer == null) {
                Map<String, Object> errorResponse = new LinkedHashMap<>();
                errorResponse.put("status", false);
                errorResponse.put("message", "Customer details not found for the current user");
                errorResponse.put("data", null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
            }

            Long userId = users.getId();
            Long customerId = customer.getId();

            CustomerReturnItemBankDetailsDTO responseData =
                    customerReturnItemBankDetailsService.saveBankDetails(request, userId, customerId);

            Map<String, Object> successResponse = new LinkedHashMap<>();
            successResponse.put("status", true);
            successResponse.put("message", "Details saved successfully");
            successResponse.put("data", responseData);

            return ResponseEntity.ok(successResponse);

        } catch (RuntimeException e) {
            // Handle validation errors (like account mismatch or duplicate bank)
            HttpStatus status = e.getMessage() != null && e.getMessage().contains("already added") 
                    ? HttpStatus.CONFLICT : HttpStatus.BAD_REQUEST;
                    
            Map<String, Object> errorResponse = new LinkedHashMap<>();
            errorResponse.put("status", false);
            errorResponse.put("message", e.getMessage());
            errorResponse.put("data", null);
            
            return ResponseEntity.status(status).body(errorResponse);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new LinkedHashMap<>();
            errorResponse.put("status", false);
            errorResponse.put("message", e.getMessage() != null ? e.getMessage() : "Server error");
            errorResponse.put("data", null);
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping("/getCustomerBankDetails")
    public ResponseEntity<?> getCustomerBankDetails() {
        try {
            User user = SUPUtil.getUserDetail();

            if (user == null) {
                Map<String, Object> errorResponse = new LinkedHashMap<>();
                errorResponse.put("status", false);
                errorResponse.put("message", "User is not logged in");
                errorResponse.put("data", null);
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
            }

            String userName = user.getUsername();
            Users users = userRepository.findByUsernameAndStatus(userName, Constants.STATUS_ACTIVE);
            
            if (users == null) {
                Map<String, Object> errorResponse = new LinkedHashMap<>();
                errorResponse.put("status", false);
                errorResponse.put("message", "Active user profile not found");
                errorResponse.put("data", null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
            }

            Customer customer = customerRepository.findByUsers_Id(users.getId());
            
            if (customer == null) {
                Map<String, Object> errorResponse = new LinkedHashMap<>();
                errorResponse.put("status", false);
                errorResponse.put("message", "Customer details not found for the current user");
                errorResponse.put("data", null);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
            }

            Long customerId = customer.getId();
            List<CustomerReturnItemBankDetailsDTO> responseData =
                    customerReturnItemBankDetailsService.getBankDetails(customerId);

            Map<String, Object> successResponse = new LinkedHashMap<>();
            successResponse.put("status", true);
            successResponse.put("message", "Details get successfully");
            successResponse.put("data", responseData);

            return ResponseEntity.ok(successResponse);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new LinkedHashMap<>();
            errorResponse.put("status", false);
            errorResponse.put("message", e.getMessage() != null ? e.getMessage() : "Server error");
            errorResponse.put("data", null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    
    @PutMapping("/setDefaultCustomerBankDetails/{id}")
    public ResponseEntity<?> setDefaultCustomerBankDetails(
            @PathVariable Long id) {

        try {
            User user = SUPUtil.getUserDetail();

            if (user == null) {
                Map<String, Object> errorResponse = new LinkedHashMap<>();
                errorResponse.put("status", false);
                errorResponse.put("message", "User is not logged in");
                errorResponse.put("data", null);

                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(errorResponse);
            }

            String username = user.getUsername();

            Users users = userRepository.findByUsernameAndStatus(
                    username, Constants.STATUS_ACTIVE);

            if (users == null) {
                Map<String, Object> errorResponse = new LinkedHashMap<>();
                errorResponse.put("status", false);
                errorResponse.put("message", "Active user profile not found");
                errorResponse.put("data", null);

                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(errorResponse);
            }

            Customer customer = customerRepository.findByUsers_Id(
                    users.getId());

            if (customer == null) {
                Map<String, Object> errorResponse = new LinkedHashMap<>();
                errorResponse.put("status", false);
                errorResponse.put("message",
                        "Customer details not found for the current user");
                errorResponse.put("data", null);

                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(errorResponse);
            }

            Long customerId = customer.getId();

            customerReturnItemBankDetailsService
                    .setDefaultBankDetails(id, customerId);

            Map<String, Object> successResponse = new LinkedHashMap<>();
            successResponse.put("status", true);
            successResponse.put("message",
                    "Bank account set as default successfully");
            successResponse.put("data", null);

            return ResponseEntity.ok(successResponse);

        } catch (RuntimeException e) {

            Map<String, Object> errorResponse = new LinkedHashMap<>();
            errorResponse.put("status", false);
            errorResponse.put("message",
                    e.getMessage() != null
                            ? e.getMessage()
                            : "Request failed");
            errorResponse.put("data", null);

            HttpStatus status = "Bank account not found".equals(e.getMessage())
                    ? HttpStatus.NOT_FOUND
                    : HttpStatus.BAD_REQUEST;

            return ResponseEntity.status(status).body(errorResponse);

        } catch (Exception e) {

            Map<String, Object> errorResponse = new LinkedHashMap<>();
            errorResponse.put("status", false);
            errorResponse.put("message", "Internal server error");
            errorResponse.put("data", null);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResponse);
        }
    }
  

}