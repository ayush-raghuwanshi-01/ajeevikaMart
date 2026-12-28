package com.mapit.sup.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.RoleBean;
import com.mapit.sup.bean.UserBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.entity.Role;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.json.UserJson;
import com.mapit.sup.repository.RoleRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.AdminService;
import com.mapit.sup.service.NotificationService;
import com.mapit.sup.util.SHAHashingUtil;





@Service
public class AdminServiceImpl implements AdminService {
	
	public static final Logger logger = LoggerFactory.getLogger(AdminServiceImpl.class);
	
	@Autowired
	public UserRepository userRepository;
	
	@Autowired
	public RoleRepository roleRepository; 
	
	@Autowired
	private NotificationService notificationService;
	
	private String []statusDeletedPendingVerification = new String []{Constants.STATUS_DELETED,
			Constants.STATUS_PENDING_VERIFICATION};
	
	@Override
	public UserJson getAllUsers(Pageable pageable, String searchParameter, String status, String username, String emailId){
		
		UserJson userJson = null;
		if("".equals(username)) {
			username = null;
		}
		if("".equals(emailId)) {
			emailId = null;
		}
		
		try{
			Page<Users> users = null;
			if(!StringUtils.isEmpty(searchParameter) && (!StringUtils.isEmpty(status) || !StringUtils.isEmpty(username) || !StringUtils.isEmpty(emailId)))
				users = userRepository.findByNameContainingAndStatusAndUsernameAndEmailId(pageable, searchParameter,  
						status, username, emailId);
			else if(!StringUtils.isEmpty(searchParameter))
				users = userRepository.findByNameContainingAndStatusNotIn(pageable, searchParameter, statusDeletedPendingVerification);
			else if(!StringUtils.isEmpty(status) || !StringUtils.isEmpty(username) || !StringUtils.isEmpty(emailId))
				users = userRepository.findByStatusAndUsernameAndEmailId(pageable,  status, username, emailId);
			else
				users = userRepository.findByStatusNotIn(pageable, statusDeletedPendingVerification);
			
			
			/*
			if(searchParameter!= null && !searchParameter.isEmpty())
				users = userRepository.findByNameContainingAndStatusNotIn(pageable, searchParameter, statusDeletedPendingVerification);
			else
				users = userRepository.findByStatusNotIn(pageable, statusDeletedPendingVerification);*/
			
			if(users!=null){
				List<Users> entityList = users.getContent();
				List<UserBean> beanList = new ArrayList<>();
				if(entityList!= null && !entityList.isEmpty()){
					
					int index = pageable.getPageNumber()*pageable.getPageSize();
					for(Users user : entityList){
						
						UserBean bean = convertUserEntityToBean(user);
						bean.setIndex(++index);
						beanList.add(bean);
					}
				}
				userJson = new UserJson();
				userJson.setiTotalDisplayRecords(users.getTotalElements());
				userJson.setiTotalRecords(userRepository.countByStatusNotIn(statusDeletedPendingVerification));
				userJson.setAaData(beanList);
			}
			return userJson;
		}
		catch (Exception e) {
			logger.error("An exception occurred.", e);
			return userJson;
		}
	}
	
	@Override
	public UserBean fetchUserDetails(Long id){
		
		try{
			Optional<Users> entity = userRepository.findById(id);//uf
			if(entity.isPresent()) {
				return convertUserEntityToBean(entity.get());
			}
			return new UserBean();
		}
		catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}
	
	@Override
	public List<RoleBean> fetchRoles(){
		
		try{
			List<Role> roles = roleRepository.findAll();
			
			List<RoleBean> beanList = new ArrayList<>();
			for(Role role : roles){
				beanList.add(convertRoleEntityToBean(role));
			}
			return beanList;
		}
		catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
		
	}
	
	@Override
	public String addUser(UserBean bean){
		
		try{
			Users entity = userRepository.findByUsernameAndStatusNot(bean.getUsername(), Constants.STATUS_DELETED);
			if(entity!= null){
				return "User Name Already exist!";
			}else{
				entity = new Users();
				convertUserBeanToEntity(entity, bean);
				
				Set<Role> roles = new HashSet<>();
				roles.add(roleRepository.findById(bean.getRole().getRoleCode()).get()); //FIXME null pointer
				entity.setRoles(roles);
				
				userRepository.save(entity);
				return null;
			}
		}catch (Exception e) {
			logger.error("An exception occurred.", e);
			return Constants.ERROR_SAVING_DATA;
		}
	}
	
	@Override
	public String editUser(UserBean bean, String websiteURL){
		
		try{
			Optional<Users> o = userRepository.findById(bean.getId());//uf
			if(o.isPresent()) {
				Users entity = o.get();
				if(!entity.getUsername().equals(bean.getUsername())){//if username has changed
					//check whether already exist
					Users user = userRepository.findByUsernameAndStatusNot(bean.getUsername(),Constants.STATUS_DELETED);
					if(user!= null){
						//already present
						return "User Name Already exist!";
					}
				}
				convertUserBeanToEntity(entity, bean);
				
				Set<Role> roles = new HashSet<>();
				Optional<Role>  r = roleRepository.findById(bean.getRole().getRoleCode());
				if(r.isPresent()) {
					roles.add(roleRepository.findById(bean.getRole().getRoleCode()).get());
				}
				entity.setRoles(roles);//FIXME - setting empty roles
				
				userRepository.save(entity);
				
				// When status change from Pending Activation to Active - User activation happens
				if(bean.getOldStatus()!= null) {
					if (bean.getOldStatus().equals(
							Constants.STATUS_PENDING_ACTIVATION)
							&& !bean.getOldStatus().equals(bean.getStatus())) {
						
						notificationService.sendAccountActivationNotification(
								entity.getEmailId(), entity.getMobileNo(), websiteURL, "");
					}
				}
			}
			
			
			return null;
			
		}catch (Exception e) {
			logger.error("An exception occurred.", e);
			return Constants.ERROR_SAVING_DATA;
		}
	}
	
	@Override
	public String deleteUser(Long id){
		
		try{
			Optional<Users> o = userRepository.findById(id);
			if(o.isPresent()){
				Users entity = o.get();
				entity.setStatus(Constants.STATUS_DELETED);
				userRepository.save(entity);
			}
			return null;
		}
		catch (Exception e) {
			logger.error("An exception occurred.", e);
			return Constants.ERROR_DELETING_DATA;
		}
	}
	@Override
	public UserBean convertUserEntityToBean(Users user){
		
		UserBean bean = new UserBean();
		
		if(user!=null){
			bean.setId(user.getId());
			bean.setName(user.getName());
			bean.setUsername(user.getUsername());
			bean.setEmailId(user.getEmailId());
			bean.setMobileNo(user.getMobileNo());
			
			bean.setStatus(user.getStatus());
			bean.setOldStatus(user.getStatus());

			Set<Role> roles = user.getRoles();
			if(roles!=null && !roles.isEmpty()){
				for (Role role : roles){
					bean.setRole(convertRoleEntityToBean(role));
				}
			}else{
				bean.setRole(new RoleBean("",""));
			}
			
		}
		return bean;
	}
	
	private Users convertUserBeanToEntity(Users entity, UserBean bean) throws SUPBusinessException{
		
		PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(); 
		
		if(entity!=null && bean!=null){
			if(bean.getId()!=null){
				entity.setId(bean.getId());
			}
			entity.setName(bean.getName());
			entity.setUsername(bean.getUsername());
			if(!StringUtils.isEmpty(bean.getPassword())){
				entity.setPassword(passwordEncoder.encode(SHAHashingUtil.encryptPassword(bean.getPassword())));
			}
			entity.setEmailId(bean.getEmailId());
			entity.setMobileNo(bean.getMobileNo());
			if(!StringUtils.isEmpty(bean.getStatus())){
				entity.setStatus(bean.getStatus());
			}else{
				entity.setStatus(Constants.STATUS_ACTIVE);
			}
		}
		return entity;
	}
	
	private RoleBean convertRoleEntityToBean(Role role){
		
		RoleBean bean = new RoleBean();
		
		if(role!=null){
			bean.setRoleCode(role.getRoleCode());
			bean.setRoleName(role.getRoleName());
		}
		return bean;
	}	
}
