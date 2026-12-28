package com.mapit.sup.srlmOnWheels.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.srlmOnWheels.dto.AddServiceDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceDetailsDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceRequestResponseDto;
import com.mapit.sup.srlmOnWheels.dto.TimeSlotDTO;
import com.mapit.sup.srlmOnWheels.entity.ServiceCategoryMaster;
import com.mapit.sup.srlmOnWheels.entity.ServiceMaster;
import com.mapit.sup.srlmOnWheels.entity.ServiceSubcategoryMaster;
import com.mapit.sup.srlmOnWheels.entity.TimeSlot;
import com.mapit.sup.srlmOnWheels.repository.ServiceCategoryMasterRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceMasterRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceRequestRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceSubcategoryMasterRepository;
import com.mapit.sup.srlmOnWheels.repository.TimeSlotRepository;
import com.mapit.sup.srlmOnWheels.service.ServiceRequestService;
import com.mapit.sup.util.SUPUtil;

@Service
public class ServiceRequestServiceImpl implements ServiceRequestService {

	@Autowired
	ServiceRequestRepository serviceRequestRepository;

	@Autowired
	ServiceMasterRepository serviceMasterRepository;

	@Autowired
	ServiceCategoryMasterRepository serviceCategoryMasterRepository;

	@Autowired
	ServiceSubcategoryMasterRepository serviceSubcategoryMasterRepository;

	@Autowired
	private TimeSlotRepository timeSlotRepository;

	@Override
	public AddServiceDto addService(AddServiceDto dto) {
		AddServiceDto response = new AddServiceDto();

		if (dto.getCategoryId() == null) {
			response.setFlag(false);
			response.setMessage("Category ID is required.");
			return response;
		}

		if (dto.getSubcategoryId() == null) {
			response.setFlag(false);
			response.setMessage("Subcategory ID is required.");
			return response;
		}

		if (dto.getServiceName() == null || dto.getServiceName().trim().isEmpty()) {
			response.setFlag(false);
			response.setMessage("Service name is required.");
			return response;
		}

		// Validate Category
		if (!serviceCategoryMasterRepository.existsById(dto.getCategoryId())) {
			response.setFlag(false);
			response.setMessage("Invalid Category ID.");
			return response;
		}

		// Validate Subcategory
		boolean isValidSubcategory = serviceSubcategoryMasterRepository.existsById(dto.getSubcategoryId());

		if (!isValidSubcategory) {
			response.setFlag(false);
			response.setMessage("Invalid Subcategory ID.");
			return response;
		}

		// Validate Category-Subcategory Mapping
		boolean isMapped = serviceSubcategoryMasterRepository.existsByIdAndCategoryId(dto.getSubcategoryId(),
				dto.getCategoryId());

		if (!isMapped) {
			response.setFlag(false);
			response.setMessage("Subcategory does not belong to the selected category.");
			return response;
		}

		boolean alreadyExist = serviceMasterRepository.existsByCategoryIdAndSubcategoryId(dto.getCategoryId(),
				dto.getSubcategoryId());

		if (alreadyExist) {
			response.setFlag(false);
			response.setMessage("A service already exists for the selected category and subcategory.");
			return response;
		}

		ServiceMaster serviceMaster = new ServiceMaster();

		serviceMaster.setServiceName(dto.getServiceName());
		serviceMaster.setDescription(dto.getDescription());
		serviceMaster.setCategoryId(dto.getCategoryId());
		serviceMaster.setSubcategoryId(dto.getSubcategoryId());
		serviceMaster.setServiceGstPercent(dto.getServiceGstPercent());
		serviceMaster.setStatus("ACTIVE");

		User user = SUPUtil.getUserDetail();

		if (user != null) {
			serviceMaster.setCreatedBy(user.getUsername());
			response.setCreatedBy(user.getUsername());
			serviceMaster.setModifiedBy(user.getUsername());
		} else {
			serviceMaster.setCreatedBy("SYSTEM");
			serviceMaster.setModifiedBy("SYSTEM");
		}

		try {
			serviceMasterRepository.save(serviceMaster);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			response.setFlag(false);
			response.setMessage(e.getMessage());
			return response;
		}

		response.setServiceName(dto.getServiceName());
		response.setDescription(dto.getDescription());
		response.setCategoryId(dto.getCategoryId());
		response.setSubcategoryId(dto.getSubcategoryId());
		response.setServiceGstPercent(dto.getServiceGstPercent());
		response.setStatus("ACTIVE");
		response.setFlag(true);
		response.setMessage("Service Added Successfully.");

		return response;

	}

	@Override
	public List<ServiceCategoryMaster> getCategoriesWithChild() {

		// Fetch all active categories ordered by order_by
		List<ServiceCategoryMaster> categories = serviceCategoryMasterRepository.findByIsActiveTrue();

		// Fetch and assign subcategories to each category
		for (ServiceCategoryMaster category : categories) {
			Long categoryId = category.getId();
			List<ServiceSubcategoryMaster> subcategories = serviceSubcategoryMasterRepository.findByCategoryIdAndIsActiveTrue(categoryId);
			category.setSubcategories(subcategories);
		}
		return categories;
	}

	@Override
	public List<ServiceDetailsDto> getServiceDetails() {
		List<ServiceDetailsDto> res = serviceMasterRepository.fetchServiceDetails();
		return res;

	}

	@Override
	public Page<ServiceDetailsDto> getAllServices(int page, int size, String sortBy, String sortDir, String search,
			Long categoryId, Long subCategoryId) {

		Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(page, size, sort);
		return serviceMasterRepository.getAllServices(search, categoryId, subCategoryId, pageable);
	}

	@Override
	public ResponseObject getTimeSlots() {

		ResponseObject response = new ResponseObject();

		try {

			List<TimeSlot> slots = timeSlotRepository.findByIsActiveTrueOrderByStartTimeAsc();
			List<TimeSlotDTO> dtoList = slots.stream().map(slot -> {
				TimeSlotDTO dto = new TimeSlotDTO();
				dto.setId(slot.getId());
				dto.setSlotName(slot.getSlotName());
				dto.setStartTime(slot.getStartTime());
				dto.setEndTime(slot.getEndTime());

				return dto;

			}).toList();

			response.setStatus(true);
			response.setMessage("Time slots fetched successfully");
			response.setObject(dtoList);

		} catch (Exception e) {

			response.setStatus(false);
			response.setMessage("Something went wrong");
		}

		return response;
	}
}
