package com.mapit.sup.service;

import java.util.List;

import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.entity.DepartmentFeature;
import com.mapit.sup.entity.Users;

public interface DepartmentFeatureService {

	List<DepartmentFeature> findAllByDepartmentId(ProfileBean userProfileBean,Users userEntity);

	List<DepartmentFeature> getOptions(String userName);

	List<DepartmentFeature> getAdditionalOptions(String userName);
	
	List<DepartmentFeature> getSidebarByUsername(String userName);

}
