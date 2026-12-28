package com.mapit.sup.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DemographyDepartmentHierarchyBean;
import com.mapit.sup.bean.DemographyTypeBean;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.entity.Demography;
import com.mapit.sup.json.DemoGraphyJson;
import com.mapit.sup.repository.DemographyRepository;
import com.mapit.sup.repository.DemographyTypeRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.DemographyService;
import com.mapit.sup.util.SUPUtil;
@Service
public class DemographyServiceImpl implements DemographyService{

	@Autowired
	DemographyRepository demographyRepository;
	
	@Autowired
	DemographyTypeRepository demographyTypeRepository;
	
	@Autowired
	@Lazy
	CommonService commonService;
	
	@Autowired
	ConvertService convertService;
	
	@Autowired
	CommonDAO commonDAO;
	
	@Override
	public List<DemographyBean> getAllDemography() {
		List<DemographyBean> listDemographyBean = new ArrayList<DemographyBean>();
		try
		{
			List<Demography> listDemography =demographyRepository.findAllDemography();
			System.out.println("listDemografphy.size()j==>"+listDemography.size());
			for(Demography demography:listDemography)
			{
				DemographyBean db= getDemographyBean(demography);
				listDemographyBean.add(db);
			}
			
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return listDemographyBean;
	}

	private DemographyBean getDemographyBean(Demography demography) {
		DemographyBean demographyBean = convertService.demographyEntityToBean(demography);
//		
		
		
		
		
		//if(demography.getParentDemoGraphyTypeId()>0)
//		{
//			DemoGraphyType demoGraphyType = demographyTypeRepository.findByDemographyTypeId(demographyBean.getDemoGraphyTypeId());
//			DemographyTypeBean demographyTypeBean = new DemographyTypeBean();
//			if(demoGraphyType==null)
//			{
//				System.out.println(demographyBean.getParentDemoGraphyTypeId());
//			}
//			demographyTypeBean.setDemograpgyTypeId(demoGraphyType.getDemographyTypeId());
//			demographyTypeBean.setDemographyTypeName(demoGraphyType.getDemographyTypeName());
//			demographyBean.setDemographyTypeBean(demographyTypeBean);
//		}
		
		return demographyBean;
	}
	
	@Override
	public List<DemographyDepartmentHierarchyBean> getDemographyDepartmentHierarchyList(Long subDepartmentId) {
		return  commonDAO.getDemographyDepartmentHierarchyList(subDepartmentId);
	}
	
	@Override
	public DemoGraphyJson getDemoGraphyNextLevel(SubDepartmentBean subDepartment, DemographyBean demographyBean) {
		 
		 DemoGraphyJson json1 = new DemoGraphyJson();
		 List<DemographyBean> result = new ArrayList<>();
		 DemographyDepartmentHierarchyBean finalHierarchyBean =null;

		 try {
		 List<DemographyDepartmentHierarchyBean> demographyDepartmentHierarchyBean =  getDemographyDepartmentHierarchyList(subDepartment.getSubDepartmentId()); 
		    
		 //fetching sub department hierarchy bean for current selected demography
	     List<DemographyDepartmentHierarchyBean> bean =  demographyDepartmentHierarchyBean.stream()       
        .filter(line -> (demographyBean.getDemographyTypeBean().getDemograpgyTypeId())==line.getDemographytypeId()).collect(Collectors.toList());
	     
	     Long nextLevel = bean.get(0).getLevel() + 1;
	     
	   //  fetech  sub department hierarchy bean for next level
	     List<DemographyDepartmentHierarchyBean> bean1 =  demographyDepartmentHierarchyBean.stream()       
	             .filter(line -> nextLevel==line.getLevel()).collect(Collectors.toList());
	     if( null!=bean1 && bean1.size()>0) {
				     finalHierarchyBean = bean1.get(0);
				     Long typeId =finalHierarchyBean.getDemographytypeId();
			       // demographyBean.getDemoGraphyId()
				     
				     List<DemographyBean> resultGetTypeWiseList =CommonData.getInstance().listDemographyBean.stream()
				               .filter(line -> (typeId==line.getDemoGraphyTypeId())).collect(Collectors.toList());
			
				     
				    result =resultGetTypeWiseList.stream()
			               .filter(line -> (true==SUPUtil.isDemographyChild(demographyBean.getDemoGraphyId(),line) )).collect(Collectors.toList());
	     } 
		    
		     json1.setAaData(result);
		     json1.setDemographyDepartmentHierarchy(finalHierarchyBean);
		     
		 }catch (Exception e) {
				e.printStackTrace();
			}
		return json1;
	}
	
	@Override
	public DemoGraphyJson getDemoGraphyCurrentLevel(SubDepartmentBean subDepartment, DemographyBean demographyBean) {
		 
		 DemoGraphyJson json = new DemoGraphyJson();
		List<DemographyDepartmentHierarchyBean> DemographyDepartmentHierarchyBean =  getDemographyDepartmentHierarchyList(subDepartment.getSubDepartmentId()); 
		    
		 //fetching sub department hierarchy bean for current selected demography
	     List<DemographyDepartmentHierarchyBean> bean =  DemographyDepartmentHierarchyBean.stream()       
         .filter(line -> (demographyBean.getDemographyTypeBean().getDemograpgyTypeId())==line.getDemographytypeId()).collect(Collectors.toList());
	     
	     Long nextLevel = bean.get(0).getLevel() ;
	     
	   //  fetech  sub department hierarchy bean for next level
	     List<DemographyDepartmentHierarchyBean> bean1 =  DemographyDepartmentHierarchyBean.stream()       
	             .filter(line -> nextLevel==line.getLevel()).collect(Collectors.toList());
	     
	     DemographyDepartmentHierarchyBean finalHierarchyBean = bean1.get(0);
	     Long typeId =finalHierarchyBean.getDemographytypeId();
         
	     List<DemographyBean> result =CommonData.getInstance().listDemographyBean.stream()       
                .filter(line -> (typeId==line.getDemoGraphyTypeId() ) ).collect(Collectors.toList());
         
		     json = new DemoGraphyJson();
		     json.setAaData(result);
		     json.setDemographyDepartmentHierarchy(finalHierarchyBean);
		     return json; 
	     
	}

	@Override
	public DemoGraphyJson getDemoGraphyByTypeId(Long DemographyTypeId, DemographyBean demographyBean) {
		    
		     DemoGraphyJson json = new DemoGraphyJson();
		     Long nextLevel = DemographyTypeId ;
		     DemographyTypeBean demographyTypeBean=	 CommonData.getInstance().demographyType.get(DemographyTypeId);
		     Long typeId = demographyTypeBean.getDemograpgyTypeId() ;
	         
		     List<DemographyBean> resultGetTypeWiseList =CommonData.getInstance().listDemographyBean.stream()       
	                .filter(line -> (typeId==line.getDemoGraphyTypeId() ) ).collect(Collectors.toList());
		     
		     List<DemographyBean> result =resultGetTypeWiseList.stream()
		               .filter(line -> (true==SUPUtil.isDemographyChild(demographyBean.getDemoGraphyId(),line) )).collect(Collectors.toList());
	         
			     json = new DemoGraphyJson();
			     json.setAaData(result);
			     json.setDemographyTypeBean(demographyTypeBean);
			     
			     return json; 
	}

}
