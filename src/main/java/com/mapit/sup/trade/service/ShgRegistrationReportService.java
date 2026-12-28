package com.mapit.sup.trade.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.dto.ShgRegistrationReportDTO;
import com.mapit.sup.trade.repository.ShgRegistrationReportRepository;

@Service
public class ShgRegistrationReportService {

    @Autowired
    private ShgRegistrationReportRepository repository;

/*    public Page<ShgRegistrationReportDTO> getShgReport(
            Integer fyId,
            String shgName,
            Integer districtId,
            Integer blockId,
            String status,
            Pageable pageable
    ) {
        return repository.fetchShgRegistrationReport(fyId, shgName, districtId, blockId, status, pageable);
    }*/
    
    public Page<ShgRegistrationReportDTO> getShgReport(
            Integer fyId,
            String shgName,
            Integer districtId,
            Integer blockId,
            String status,
            Pageable pageable,
            String compQuery
    ) {
        return repository.fetchShgRegistrationReport(
                fyId, shgName, districtId, blockId, status, pageable,compQuery
        );
    }

}


