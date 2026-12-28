package com.mapit.sup.json;

import java.util.List;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DemographyDepartmentHierarchyBean;
import com.mapit.sup.bean.DemographyTypeBean;

public class DemoGraphyJson {

	DemographyDepartmentHierarchyBean demographyDepartmentHierarchy ;
	DemographyTypeBean demographyTypeBean;
    List<DemographyBean> aaData;
    private boolean status;
    private String message;

    public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public DemographyDepartmentHierarchyBean getDemographyDepartmentHierarchy() {
		return demographyDepartmentHierarchy;
	}
	public void setDemographyDepartmentHierarchy(DemographyDepartmentHierarchyBean demographyDepartmentHierarchy) {
		this.demographyDepartmentHierarchy = demographyDepartmentHierarchy;
	}
	public List<DemographyBean> getAaData() {
		return aaData;
	}
	public void setAaData(List<DemographyBean> aaData) {
		this.aaData = aaData;
	}
	public DemographyTypeBean getDemographyTypeBean() {
		return demographyTypeBean;
	}
	public void setDemographyTypeBean(DemographyTypeBean demographyTypeBean) {
		this.demographyTypeBean = demographyTypeBean;
	}

    
}
