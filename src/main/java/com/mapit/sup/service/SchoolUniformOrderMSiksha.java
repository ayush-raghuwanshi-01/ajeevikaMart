package com.mapit.sup.service;

import java.util.Map;

import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.SchoolUniformOrderMSikshaBean;

public interface SchoolUniformOrderMSiksha {
	SchoolUniformOrderMSikshaBean getSchoolInformationBySchoolCode(ProfileBean userProfileBean,
			Map<String, String> requestMap);

}
