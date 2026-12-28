package com.mapit.sup.service;

import com.mapit.sup.bean.OfficeBean;
import com.mapit.sup.trade.dto.OfficeDropdownDto;

import java.util.List;

public interface OfficeService {

	OfficeBean getOfficeById(Long officeId);

    List<OfficeDropdownDto> getOfficeByOfficeTypeId();
}
