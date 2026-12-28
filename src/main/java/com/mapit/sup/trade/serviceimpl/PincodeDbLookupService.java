package com.mapit.sup.trade.serviceimpl;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.srlmOnWheels.repository.DistrictServiceRequestRepository;
import com.mapit.sup.trade.dto.PincodeLookupResponse;
import com.mapit.sup.trade.dto.PostOfficeDto;
import com.mapit.sup.trade.entity.Pincode;
import com.mapit.sup.trade.repository.MstPincodeRepository;

@Service
public class PincodeDbLookupService {

    private final MstPincodeRepository repo;
    
    @Autowired
    private DistrictServiceRequestRepository districtServiceRequestRepository;
    
    public PincodeDbLookupService(MstPincodeRepository repo) {
        this.repo = repo;
    }

    private boolean hasText(String s) {
        return s != null && s.trim().length() > 0;
    }

    public PincodeLookupResponse fetchPinCode(Long pinStr) {
        PincodeLookupResponse res = new PincodeLookupResponse();
        res.setPincode(pinStr);

        if (pinStr == null || !String.valueOf(pinStr).matches("\\d{6}")) {
            res.setStatus("Error");
            res.setMessage("Invalid pincode");
            res.setCity(null);
            return res;
        }

        Long pin = Long.valueOf(pinStr);

        List<Pincode> rows = repo.findByPincode(pin);
        if (rows == null || rows.isEmpty()) {
            res.setStatus("Error");
            res.setMessage("No records found for pincode");
            res.setCity(null);
            return res;
        }

        // State + District assume same for one pincode
        Pincode first = rows.get(0);

        res.setStatus("Success");
        res.setMessage("Pincode data found");
        res.setState(first.getStateName());
        res.setDistrict(first.getDistrict());
        res.setDistrictId(first.getDistrictId());

        // City not available in table => null
        res.setCity(null);

        List<PostOfficeDto> pos = rows.stream()
            .sorted(Comparator.comparing(r -> (r.getOfficeName() == null ? "" : r.getOfficeName())))
            .map(r -> {
                PostOfficeDto dto = new PostOfficeDto();
                dto.setName(r.getOfficeName());
                dto.setBranchType(r.getOfficeType());
                dto.setDelivery(r.getDelivery());
                dto.setCircle(r.getCircleName());
                dto.setRegion(r.getRegionName());
                dto.setDivision(r.getDivisionName());
                dto.setDistrict(r.getDistrict());
                dto.setState(r.getStateName());
                dto.setPincode(String.valueOf(r.getPincode()));
                return dto;
            })
            .collect(Collectors.toList());

        res.setPostOffices(pos);
        return res;
    }
    
    
    
    public PincodeLookupResponse fetchPinCodeForWheels(Long pinStr) {

        PincodeLookupResponse res = fetchPinCode(pinStr);

       
        if (!"Success".equalsIgnoreCase(res.getStatus())) {
            return res;
        }

        Integer districtId = res.getDistrictId();

      
        if (!districtServiceRequestRepository.existsByDistrictId(districtId)) {

            res.setStatus("Error");
            res.setMessage("Services are not available in this district.");
            res.setPostOffices(null);

            return res;
        }

      
        if (!districtServiceRequestRepository.existsByDistrictIdAndIsActive(districtId, 1)) {

            res.setStatus("Error");
            res.setMessage("Services are not available in this district.");
            res.setPostOffices(null);

            return res;
        }

        
        return res;
    }
}