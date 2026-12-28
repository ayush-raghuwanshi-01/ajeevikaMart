package com.mapit.sup.bean;

import java.util.ArrayList;
import java.util.List;

public class SchoolShgBean {
	ShgBean shgBean = new ShgBean();
	List<SchoolMasterBean> listSchoolBean = new ArrayList<>();
	
	public List<SchoolMasterBean> getListSchoolBean() {
		return listSchoolBean;
	}
	public void setListSchoolBean(List<SchoolMasterBean> listSchoolBean) {
		this.listSchoolBean = listSchoolBean;
	}
	public ShgBean getShgBean() {
		return shgBean;
	}
	public void setShgBean(ShgBean shgBean) {
		this.shgBean = shgBean;
	}

}
