package com.mapit.sup.service;

import java.util.List;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DemographyDepartmentHierarchyBean;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.json.DemoGraphyJson;

public interface DemographyService {
	
	public List<DemographyBean>  getAllDemography();
	public List<DemographyDepartmentHierarchyBean> getDemographyDepartmentHierarchyList(Long subDepartmentId);
	public DemoGraphyJson getDemoGraphyNextLevel(SubDepartmentBean subDepartment, DemographyBean demographyBean);
	public DemoGraphyJson getDemoGraphyCurrentLevel(SubDepartmentBean subDepartment, DemographyBean demographyBean);
	public DemoGraphyJson getDemoGraphyByTypeId(Long DemographyTypeId, DemographyBean demographyBean);

}
