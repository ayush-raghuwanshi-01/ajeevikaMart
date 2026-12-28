package com.mapit.sup.service;

import java.util.List;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.RoleBean;
import com.mapit.sup.bean.UserBean;
import com.mapit.sup.entity.Users;
import com.mapit.sup.json.UserJson;





public interface AdminService {


	UserBean fetchUserDetails(Long id);

	List<RoleBean> fetchRoles();

	String addUser(UserBean bean);

	String editUser(UserBean bean, String websiteURL);

	String deleteUser(Long id);
	
	UserJson getAllUsers(Pageable pageable, String searchBoxVal,  String status, String username,
			String emailId);

	UserBean convertUserEntityToBean(Users user);

}
