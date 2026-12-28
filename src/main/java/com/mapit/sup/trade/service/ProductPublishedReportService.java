package com.mapit.sup.trade.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.dto.ProductPublishedReportDTO;
import com.mapit.sup.trade.repository.ProductPublishedReportRepository;

@Service
public class ProductPublishedReportService {

    @Autowired
    private ProductPublishedReportRepository repository;

    public Page<ProductPublishedReportDTO> fetchProductPublishedReport(
            String shgName,
            Integer status,
            String memberType,
            Integer fyId,
            Pageable pageable,
            String compQuery
    ) {
        return repository.fetchProductPublishedReport(shgName, status,memberType, fyId ,pageable,compQuery);
    }
}