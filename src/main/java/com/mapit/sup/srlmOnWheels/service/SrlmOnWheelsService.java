package com.mapit.sup.srlmOnWheels.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.bean.ServiceProviderRequestBean;
import com.mapit.sup.dto.VerifyShgResponseDto;
import com.mapit.sup.srlmOnWheels.dto.AssignmentActionResponseDTO;
import com.mapit.sup.srlmOnWheels.dto.CancelServiceRequestDTO;
import com.mapit.sup.srlmOnWheels.dto.ChangePasswordRequest;
import com.mapit.sup.srlmOnWheels.dto.ChangePasswordResponse;
import com.mapit.sup.srlmOnWheels.dto.CreateServiceRequestDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceFeedbackDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceMappingDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceProviderDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceProviderProfileUpdateRequest;

public interface SrlmOnWheelsService {

    VerifyShgResponseDto verifyShg(String memberCode);

    //ResponseObject registerServiceProvider(ServiceProviderRequestBean serviceProviderRequestBean);
    ResponseObject registerServiceProvider(
            ServiceProviderRequestBean bean,
            List<MultipartFile> files);
    ChangePasswordResponse changePassword(ChangePasswordRequest request);
    
    public ResponseObject getAvailableServicesListForCustomer();
    
//    public List<ServiceProviderDTO> getProviders(
//            Long serviceId,
//            String pincode);
    
    List<ServiceProviderDTO> getProviders(Long serviceId);
    
    public ResponseObject createServiceRequest(CreateServiceRequestDTO dto);
    
    ResponseObject cancelServiceRequest(
            CancelServiceRequestDTO dto);

    ResponseObject getMyServiceRequests(
            Integer page,
            Integer size,
            String status);
    
  
    public ResponseObject getSPAssignments(
            Integer page,
            Integer size,
            String status,
            Long serviceId);
    
    ResponseObject takeAssignmentAction(
            AssignmentActionResponseDTO request);
    
    ResponseObject sendStartServiceOtp(
            Long assignmentId);
    
    ResponseObject verifyStartServiceOtp(
            Long assignmentId,
            String otp);
    ResponseObject completeService(
            Long assignmentId);
    
    ResponseObject addProviderServices(
            List<ServiceMappingDto> services,
            List<MultipartFile> files);
    
    public ResponseObject submitFeedback(
            ServiceFeedbackDTO dto);
    
    ResponseObject getProviderRatings(
            Long providerId,
            Long serviceId);
    
    public ResponseObject getProfile();
    
    public ResponseObject updateProfile(
            ServiceProviderProfileUpdateRequest request);
    
    public ResponseObject getAllServiceStatuses();
    public ResponseObject getLoggedInSpServicesList();
    
    
 
}
