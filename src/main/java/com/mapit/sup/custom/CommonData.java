package com.mapit.sup.custom;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DemographyTypeBean;
import com.mapit.sup.bean.DepartmentBean;
import com.mapit.sup.bean.DesignationBean;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.bean.UniformSizeMasterBean;
import com.mapit.sup.service.CommonService;

@Component
public class CommonData {

	@Autowired
	CommonService commonService;

	private static CommonData commonData = null;
	public Map<Long, DemographyBean> demography = new HashMap<>();
	public Map<Long, DemographyTypeBean> demographyType = new HashMap<>();
	public Map<Long, DepartmentBean> departmentBean = new HashMap<>();
	public Map<Long, SubDepartmentBean> subDepartmentBean = new HashMap<>();
	public Map<Long, String> mstOrderStatus = new HashMap<>();
	public Map<Long, String> mstUnifromColor = new HashMap<>();
	public Map<Long, String> mstPrimaryUnifromColor = new HashMap<>();
	public Map<Long, String> mstUnifromColorDescription = new HashMap<>();
	public List<SubDepartmentBean> listSubDepartmentBean = new ArrayList<>();
	public List<DepartmentBean> listDepartmentBean = new ArrayList<>();
	public List<DemographyBean> listDemographyBean = new ArrayList<>();
	public List<DemographyTypeBean> listDemographyTypeBean = new ArrayList<>();
	public Map<Long, String> mstIntermediatePaymentStatus = new HashMap<>();
	public Map<Long, UniformSizeMasterBean> uniformSizeMaster = new HashMap<>();
	public Map<Long, DesignationBean> designationBean = new HashMap<>();
	public List<DesignationBean> listDesignationBean = new ArrayList<>();
	public Map<Long, String> mstPaymentFileStatus = new HashMap<>();

	public Map<Long, String> MstCerificateSignStatus = new HashMap<>();

	// commonService.getMstSBIFileStatus()

	private CommonData() {
		System.out.println("Inside Private " + "*******");
		demography = new HashMap<>();
	}

	public static CommonData getInstance() {
		if (commonData == null)
			commonData = new CommonData();

		return commonData;
	}

	@PostConstruct
	    public void init() {
		 try {
			  commonService.updateCache();
		 }catch(Exception e) {
			 e.printStackTrace();
			 System.out.println("Exception in CommonData init method : "+e.getMessage());
			 System.out.println("Exception in CommonData init method : "+e);
			 System.out.println("Exception in CommonData init method : "+e.getLocalizedMessage());
			 System.out.println("Exception in CommonData init method : "+e.getCause());
			 System.out.println("Exception in CommonData init method : "+e.getStackTrace());
			 System.out.println("Exception in CommonData init method : "+e.getSuppressed());
			 }
		
	    }
}
