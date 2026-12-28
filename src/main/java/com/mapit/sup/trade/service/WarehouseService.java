package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.trade.dto.ApiPage;
import com.mapit.sup.trade.dto.WarehouseDTO;
import com.mapit.sup.trade.dto.WarehouseRequestDto;
import com.mapit.sup.trade.dto.WarehouseSaleReportDto;
import com.mapit.sup.trade.entity.Warehouse;

public interface WarehouseService {
WarehouseDTO create(WarehouseDTO dto);
WarehouseDTO get(Long id);
ApiPage<WarehouseDTO> list(Integer districtId, Integer blockId, int page, int size, Long warehouseId);

//******************************rakesh***************************
   List<WarehouseSaleReportDto> getWarehouseWiseSaleReport();

    Warehouse addWarehouse(WarehouseRequestDto warehouseRequestDto);
}
