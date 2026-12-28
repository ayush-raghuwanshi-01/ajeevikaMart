package com.mapit.sup.service;

import com.mapit.sup.bean.BucketSchoolShgMapping;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.SrlmShgBean;

import jakarta.servlet.http.HttpServletRequest;

public interface BucketSchoolShgMappingService {
	
	/*
	 * public String addSchool(HttpServletRequest request,ProfileBean
	 * userProfileBean,SchoolMasterBean schoolMaster); public String
	 * removeSchool(HttpServletRequest request,SchoolMasterBean schoolMaster);
	 public SchoolMasterBean findSchoolBySchCode(HttpServletRequest request,SchoolMasterBean schoolMaster);*/
	 public String updateSrlmShg(HttpServletRequest request,ProfileBean userProfileBean,SrlmShgBean srlmShgBean);
//	 public String updateSulmShg(HttpServletRequest request,ProfileBean userProfileBean,SulmShgBean sulmShgBean);
//	 public String updateWCDShg(HttpServletRequest request,ProfileBean userProfileBean,WCDShgBean sulmShgBean);
	 public BucketSchoolShgMapping fetchBucketSchoolShgMapping(HttpServletRequest request);
	 public String removeBucketInSession(HttpServletRequest request);
	 public String checkUncheckSchoolOrderClass(Long classId, String chkFlag, HttpServletRequest httpServletRequest);
     // Multi Session Ends
	 public String setSessionInBucket(HttpServletRequest httpServletRequest,ProfileBean userProfileBean, Long sessionId);
	 // Multi Session Ends
}