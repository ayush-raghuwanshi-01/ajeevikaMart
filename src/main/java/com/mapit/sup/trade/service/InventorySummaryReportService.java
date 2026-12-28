package com.mapit.sup.trade.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.dto.InventorySummaryReportDTO;
import com.mapit.sup.trade.repository.InventorySummaryReportRepository;

@Service
public class InventorySummaryReportService {
	
	 @Autowired
	    private InventorySummaryReportRepository repository;

	    public Page<InventorySummaryReportDTO> getInventorySummaryReport(
	            String shgName,
	            String warehouseFilter,
	            Integer warehouseId,
	            Integer fyId ,
	            Pageable pageable,
	            String compQuery
	    ) {
	        return repository.fetchInventorySummaryReport(shgName, warehouseFilter, warehouseId,fyId , pageable, compQuery);
	    }

}
