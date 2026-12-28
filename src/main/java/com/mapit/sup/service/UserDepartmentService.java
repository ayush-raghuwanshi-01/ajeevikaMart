package com.mapit.sup.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.UserDepartmentBean;
import com.mapit.sup.exception.SUPBusinessException;


public interface UserDepartmentService {

	List<UserDepartmentBean> getMyDepartmentUser(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);

	public String addDepartmentUser(ProfileBean userProfileBean, UserDepartmentBean userDepartmentBean)  throws SUPBusinessException ;

	int getMyDepartmentUserRowCount(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	
	UserDepartmentBean getCertificateDetailsByUserId(Long userId);
}
