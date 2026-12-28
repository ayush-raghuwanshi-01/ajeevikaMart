package com.mapit.sup.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.DemographyTypeBean;
import com.mapit.sup.entity.DemoGraphyType;
import com.mapit.sup.repository.DemographyTypeRepository;
import com.mapit.sup.service.DemographyTypeService;
@Service
public class DemographyTypeServiceImpl implements DemographyTypeService{

	@Autowired
	DemographyTypeRepository demographyTypeRepository;
	@Override
	public List<DemographyTypeBean> getAllDemographyType() {
		List<DemographyTypeBean> listDemographyBean = new ArrayList<DemographyTypeBean>();
		try
		{
			
			List<DemoGraphyType> listDemographyType =demographyTypeRepository.findAll();
			
			for(DemoGraphyType DemoGraphyType:listDemographyType)
			{
				DemographyTypeBean dtb= new DemographyTypeBean();
				dtb.setDemograpgyTypeId(DemoGraphyType.getDemographyTypeId());
				dtb.setDemographyTypeName(DemoGraphyType.getDemographyTypeName());
				listDemographyBean.add(dtb);
			}
			
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return listDemographyBean;
	}

}
