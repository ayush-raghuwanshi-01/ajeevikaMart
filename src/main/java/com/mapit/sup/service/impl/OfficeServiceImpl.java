package com.mapit.sup.service.impl;

import com.mapit.sup.trade.dto.OfficeDropdownDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.OfficeBean;
import com.mapit.sup.entity.Office;
import com.mapit.sup.repository.OfficeRepository;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.OfficeService;

import java.util.ArrayList;
import java.util.List;

@Service
public class OfficeServiceImpl implements OfficeService {
	
	public static final Logger logger = LoggerFactory.getLogger(OfficeServiceImpl.class);
	
	@Autowired
	OfficeRepository officeRepository;
	
	@Autowired
	ConvertService convertService;

	@Override
	public OfficeBean getOfficeById(Long officeId) {
		Office entity = officeRepository.findByOfficeId(officeId);
		OfficeBean bean = convertService.convertOfficeEntityToBean(entity);
		return bean;
	}

	@Override
	public List<OfficeDropdownDto> getOfficeByOfficeTypeId() {

		List<Office> officeList=officeRepository.findByOfficeTypeId(2L);

		List<OfficeDropdownDto> officeDropdownDtoList=new ArrayList<>();

		for(Office o: officeList){
			OfficeDropdownDto officeDropdownDto =
					new OfficeDropdownDto(o.getOfficeId(),o.getOfficeNameEng());
			officeDropdownDtoList.add(officeDropdownDto);
		}

		return officeDropdownDtoList;
	}

}
