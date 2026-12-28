package com.mapit.sup.trade.service;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.json.Unitjson;
import com.mapit.sup.trade.bean.UnitBean;

public interface MasterService {

	ResponseObject addUnit(UnitBean bean) throws Exception;

	ResponseObject editUnit(UnitBean bean) throws Exception;

	UnitBean getUnitByById(Integer unitId);

	Unitjson getUnitList(Pageable pageable);

}
