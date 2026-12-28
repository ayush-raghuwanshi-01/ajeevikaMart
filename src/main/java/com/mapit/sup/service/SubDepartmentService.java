package com.mapit.sup.service;

import java.util.List;

import com.mapit.sup.bean.SubDepartmentBean;

public interface SubDepartmentService {

	public List<SubDepartmentBean> getAllSubDpartment();
	public List<SubDepartmentBean> fetchSubDepartmentByDepartment(Long departmentId);
}
