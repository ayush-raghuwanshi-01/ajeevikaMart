package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.Role;


public interface RoleRepository  extends JpaRepository<Role, String> {
	
	//************get all roles****************************
	
	    List<Role> findAllByOrderByRoleNameAsc();
	
	//*****************************************************
    
}
