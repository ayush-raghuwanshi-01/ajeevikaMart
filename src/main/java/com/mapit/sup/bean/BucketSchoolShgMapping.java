package com.mapit.sup.bean;

import java.util.ArrayList;
import java.util.List;

public class BucketSchoolShgMapping {
	
	private int orderNum;
	
	private SrlmShgBean bucketSrlnShgBean;
	
	private SulmShgBean bucketSulnShgBean;
	private WCDShgBean bucketWcdShgBean;
	
	private String shgGroupCode;
	
	private Long sessionId;
	
	private final List<SchoolMasterBean> BucketMappedSchoolMaster = new ArrayList<SchoolMasterBean>();

	public int getOrderNum() {
		return orderNum;
	}

	public SrlmShgBean getBucketSrlnShgBean() {
		return bucketSrlnShgBean;
	}

	public SulmShgBean getBucketSulnShgBean() {
		return bucketSulnShgBean;
	}

	public List<SchoolMasterBean> getBucketMappedSchoolMaster() {
		return BucketMappedSchoolMaster;
	}

	public void setBucketSrlnShgBean(SrlmShgBean bucketSrlnShgBean) {
		this.bucketSrlnShgBean = bucketSrlnShgBean;
	}

	public void setBucketSulnShgBean(SulmShgBean bucketSulnShgBean) {
		this.bucketSulnShgBean = bucketSulnShgBean;
	}

	public String getShgGroupCode() {
		return shgGroupCode;
	}

	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}

	public void setOrderNum(int orderNum) {
		this.orderNum = orderNum;
	}

	public WCDShgBean getBucketWcdShgBean() {
		return bucketWcdShgBean;
	}

	public void setBucketWcdShgBean(WCDShgBean bucketWcdShgBean) {
		this.bucketWcdShgBean = bucketWcdShgBean;
	}

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}

	
}
