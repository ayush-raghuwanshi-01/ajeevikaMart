package com.mapit.sup.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.entity.SubDepartment;
import com.mapit.sup.repository.SubDepartmentRepository;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.SubDepartmentService;

@Service
public class SubDepartmentServiceImpl implements SubDepartmentService{
	
	public static final Logger logger = LoggerFactory.getLogger(SubDepartmentServiceImpl.class);
	@Autowired
	ConvertService convertService;
	@Autowired
	SubDepartmentRepository subDepartmentRepository;
	@Override
	public List<SubDepartmentBean> getAllSubDpartment() {
		List<SubDepartment> listSubDepartment = subDepartmentRepository.findAll();
		List<SubDepartmentBean> listSubDepartmentBean = new ArrayList<SubDepartmentBean>();
		for(SubDepartment subDepartment:listSubDepartment)
		{
			listSubDepartmentBean.add(convertService.subDepartmentEntityToBean(subDepartment));
		}
		
		return listSubDepartmentBean;
		
	}
	@Override
	public List<SubDepartmentBean> fetchSubDepartmentByDepartment(Long departmentId) {		
	//	List<SubDepartment> listSubDepartment =subDepartmentRepository.findByDepartmentId(departmentId);
		List<SubDepartmentBean> listSubDepartment =CommonData.getInstance().listSubDepartmentBean;
		
	    List<SubDepartmentBean> result = listSubDepartment.stream()       
                .filter(line -> departmentId==line.getDepartment().getDepartmentId()).collect(Collectors.toList());    		
		return result;
	}

}
