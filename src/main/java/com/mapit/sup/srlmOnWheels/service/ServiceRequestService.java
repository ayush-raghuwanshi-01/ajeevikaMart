package com.mapit.sup.srlmOnWheels.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.srlmOnWheels.dto.AddServiceDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceDetailsDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceRequestResponseDto;
import com.mapit.sup.srlmOnWheels.entity.ServiceCategoryMaster;

public interface ServiceRequestService {


    //List<ServiceRequestResponseDto> getServiceRequest(Long serviceId, Long pincode);

    AddServiceDto addService(AddServiceDto dto);
    List<ServiceCategoryMaster> getCategoriesWithChild();
    List<ServiceDetailsDto> getServiceDetails();
    Page<ServiceDetailsDto> getAllServices(
            int page,
            int size,
            String sortBy,
            String sortDir,
            String search,
            Long categoryId,
            Long subCategoryId
    );
    
    public ResponseObject getTimeSlots();
}
