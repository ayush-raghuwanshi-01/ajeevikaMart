package com.mapit.sup.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.DepartmentBean;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.entity.Department;
import com.mapit.sup.repository.DepartmentRepository;
import com.mapit.sup.repository.SrlmSHGRepository;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.DepartmentService;
@Service
public class DepartmentServiceImpl implements DepartmentService{
@Autowired
DepartmentRepository departmentRepository;
@Autowired
ConvertService convertService;
@Autowired
SrlmSHGRepository srlmShgRepository;

	@Override
	public List<DepartmentBean> getAllDpartment() {
		
		List<Department> listDepartment = departmentRepository.findAll();
		List<DepartmentBean> listDepartmentBean = new ArrayList<DepartmentBean>();
		for(Department department:listDepartment)
		{
			listDepartmentBean.add(convertService.departmentEntityToBean(department));
		}
		
		return listDepartmentBean;
	}
	@Override
	public List<DepartmentBean> fetchDepartments() {
		System.out.println(CommonData.getInstance().listDemographyBean.size()+"Size In Method "+CommonData.getInstance().listDepartmentBean.size());
		return CommonData.getInstance().listDepartmentBean;
	}
	

}
