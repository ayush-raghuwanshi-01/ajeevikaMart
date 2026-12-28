
package com.mapit.sup.trade.serviceimpl;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.mapit.sup.entity.Office;
import com.mapit.sup.exception.EntityNotFoundException;
import com.mapit.sup.repository.OfficeRepository;
import com.mapit.sup.trade.dto.ApiPage;
import com.mapit.sup.trade.dto.PincodeLookupResponse;
import com.mapit.sup.trade.dto.WarehouseDTO;
import com.mapit.sup.trade.dto.WarehouseRequestDto;
import com.mapit.sup.trade.dto.WarehouseSaleReportDto;
import com.mapit.sup.trade.entity.Warehouse;
import com.mapit.sup.trade.mapper.WarehouseMapper;
import com.mapit.sup.trade.repository.WarehouseRepository;
import com.mapit.sup.trade.service.WarehouseService;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Autowired
    private OfficeRepository officeRepository;

    @Autowired
    private PincodeDbLookupService pincodeDbLookupService;

    @Override
    public WarehouseDTO create(WarehouseDTO dto) {
        Warehouse e = new Warehouse();
        e.setCode(dto.code);
        e.setName(dto.name);
        e.setAddress(dto.address);
        e.setPincode(dto.pincode);
        e.setCity(dto.city);
        e.setContactPerson(dto.contactPerson);
        e.setContactMobile(dto.contactMobile);
        e.setStateDemographyId(dto.stateDemographyId);
        e.setDistrictDemographyId(dto.districtDemographyId);
        e.setBlockDemographyId(dto.blockDemographyId);
        e.setLocalbodyDemographyId(dto.localbodyDemographyId);
        e.setIsEnabled(1L);
        e.setCreatedBy("system");
        e.setCreatedDate(new Date());

        if (dto.officeId != null) {
        	Office off = officeRepository.findByOfficeId(dto.officeId);
            e.setOffice(off);
        }

        e = warehouseRepository.save(e);
        return WarehouseMapper.toDTO(e);
    }

    @Override
    public WarehouseDTO get(Long id) {
        Warehouse e = warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found: " + id));
        return WarehouseMapper.toDTO(e);
    }
/*
    @Override
    public ApiPage<WarehouseDTO> list(final Integer districtId, final Integer blockId, int page, int size) {
        
        Sort sort = Sort.by(Direction.DESC, "id"); 
        Pageable pageable = PageRequest.of(page, size, sort);

         
        Specification<Warehouse> spec = new Specification<Warehouse>() {
            @Override
            public Predicate toPredicate(Root<Warehouse> root, CriteriaQuery<?> q, CriteriaBuilder cb) {
                Predicate pred = cb.conjunction();
                if (districtId != null) {
                    pred = cb.and(pred, cb.equal(root.get("districtDemographyId"), districtId));
                }
                if (blockId != null) {
                    pred = cb.and(pred, cb.equal(root.get("blockDemographyId"), blockId));
                }
                return pred;
            }
        };

        Page<Warehouse> data = warehouseRepository.findAll(spec, pageable);

        ApiPage<WarehouseDTO> out = new ApiPage<WarehouseDTO>();
        out.content = data.getContent().stream().map(WarehouseMapper::toDTO).collect(Collectors.toList());
        out.totalElements = data.getTotalElements();
        out.totalPages = data.getTotalPages();
        out.page = page;
        out.size = size;
        return out;
    }
  */  
    
    @Override
    public ApiPage<WarehouseDTO> list(final Integer districtId, final Integer blockId, 
                                       int page, int size, final Long warehouseId) {

        Sort sort = Sort.by(Direction.DESC, "id");
        Pageable pageable = PageRequest.of(page, size, sort);

        Specification<Warehouse> spec = new Specification<Warehouse>() {
            @Override
            public Predicate toPredicate(Root<Warehouse> root, CriteriaQuery<?> q, CriteriaBuilder cb) {
                Predicate pred = cb.conjunction();

                if (districtId != null) {
                    pred = cb.and(pred, cb.equal(root.get("districtDemographyId"), districtId));
                }
                if (blockId != null) {
                    pred = cb.and(pred, cb.equal(root.get("blockDemographyId"), blockId));
                }
                //  Restrict to logged-in warehouse user's warehouse only
                if (warehouseId != null) {
                    pred = cb.and(pred, cb.equal(root.get("id"), warehouseId));
                }

                return pred;
            }
        };

        Page<Warehouse> data = warehouseRepository.findAll(spec, pageable);
        ApiPage<WarehouseDTO> out = new ApiPage<>();
        out.content = data.getContent().stream().map(WarehouseMapper::toDTO).collect(Collectors.toList());
        out.totalElements = data.getTotalElements();
        out.totalPages = data.getTotalPages();
        out.page = page;
        out.size = size;
        return out;
    }
    //***********************rakesh********************************
    public List<WarehouseSaleReportDto> getWarehouseWiseSaleReport() {
            
            
            List<Object[]> rawData = warehouseRepository.getWarehouseWiseSalesReport();
            
            
            List<WarehouseSaleReportDto> reportList = rawData.stream()
                .map(row -> {
                    try {
                        
                        return new WarehouseSaleReportDto(row);
                    } catch (Exception e) {
                        System.err.println("Error mapping warehouse report row: " + e.getMessage());
                        
                        return null;
                    }
                })
               
                .filter(report -> report != null)
                .collect(Collectors.toList());

            return reportList;
        }

    @Override
    public Warehouse addWarehouse(WarehouseRequestDto warehouseRequestDto) {

        // Validate before any DB write so bad requests never leave orphan Office rows.
        if (warehouseRequestDto.getWarehouseNameEnglish()==null
                ||warehouseRequestDto.getWarehouseNameEnglish().isEmpty()
                ||warehouseRequestDto.getAddress()==null
                ||warehouseRequestDto.getAddress().isEmpty()
                ||warehouseRequestDto.getContactMobile()==null
                ||warehouseRequestDto.getContactMobile().isEmpty()
                ||warehouseRequestDto.getContactPerson()==null
                ||warehouseRequestDto.getContactPerson().isEmpty()
                ||warehouseRequestDto.getCreatedBy()==null
                ||warehouseRequestDto.getCreatedBy().isEmpty()
                ||warehouseRequestDto.getPincode()==null
                ||warehouseRequestDto.getPincode().isEmpty()
                ||warehouseRequestDto.getCity()==null
                ||warehouseRequestDto.getCity().isEmpty()
        ){
            throw new EntityNotFoundException ("Null field not allowed");
        }

        String pincode = warehouseRequestDto.getPincode().trim();
        if (!pincode.matches("\\d{6}")) {
            throw new EntityNotFoundException("Pincode must be 6 digits");
        }
        PincodeLookupResponse pinLookup = pincodeDbLookupService.fetchPinCode(Long.valueOf(pincode));
        if (pinLookup == null || !"Success".equalsIgnoreCase(pinLookup.getStatus())) {
            String msg = pinLookup != null && pinLookup.getMessage() != null
                    ? pinLookup.getMessage()
                    : "Invalid pincode";
            throw new EntityNotFoundException(msg);
        }

        if (pinLookup.getDistrictId() == null) {
            throw new EntityNotFoundException("District not found for pincode");
        }
        Long districtDemoId = pinLookup.getDistrictId().longValue();

        Office o = new Office();
        o.setOfficeTypeId(2L); //Default 2 for warehouse
        o.setSubDepartmentId(2L);
        o.setOfficeNameEng(warehouseRequestDto.getWarehouseNameEnglish());
        o.setOfficeNameHi(warehouseRequestDto.getWarehouseNameHindi());
        o.setStateDemographyId(15L);
        o.setBlockDemographyId(null);
        o.setDemographyId(districtDemoId);
        o.setDistrictDemographyId(districtDemoId);
        o.setEducationblockDemographyId(null);
        o.setLocalbodyDemographyId(null);
        o.setIsActive(1L);

        officeRepository.save(o);

        Warehouse warehouse=new Warehouse();
        warehouse.setName(warehouseRequestDto.getWarehouseNameEnglish());
        warehouse.setAddress(warehouseRequestDto.getAddress());
        warehouse.setPincode(pincode);
        warehouse.setCity(warehouseRequestDto.getCity().trim());
        warehouse.setContactPerson(warehouseRequestDto.getContactPerson());
        warehouse.setContactMobile(warehouseRequestDto.getContactMobile());
        warehouse.setCreatedBy(warehouseRequestDto.getCreatedBy());

        warehouse.setOffice(o);
        warehouse.setCode(String.valueOf(o.getOfficeId() != null ? o.getOfficeId() : 1L));
        warehouse.setStateDemographyId(15L);
        warehouse.setDistrictDemographyId(districtDemoId);
        warehouse.setBlockDemographyId(null);
        warehouse.setLocalbodyDemographyId(null);
        warehouse.setCreatedDate(new Date());

        return warehouseRepository.save(warehouse);
    }
}