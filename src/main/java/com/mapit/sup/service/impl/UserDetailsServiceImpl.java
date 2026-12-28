package com.mapit.sup.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.constants.Constants;
import com.mapit.sup.entity.Role;
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.UserRepository;



@Service
@Primary
public class UserDetailsServiceImpl implements UserDetailsService{
    
	private boolean isCaptchaSuccess;
	
	@Autowired
    private UserRepository userRepository;
	
	@Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
	        Users user = userRepository.findByUsernameAndStatusNot(username, Constants.STATUS_DELETED);
        
        if (user == null) {
        	throw new UsernameNotFoundException("Invalid user name or password!");
        }else if(!Constants.STATUS_ACTIVE.equals(user.getStatus())){
        	throw new AuthenticationServiceException("User is not activated. Please contact admin!");
        }

        List<GrantedAuthority> grantedAuthorities = buildUserAuthority(user
				.getRoles());

        return buildUserForAuthentication(user, grantedAuthorities);
    }
	
		private List<GrantedAuthority> buildUserAuthority(Set<Role> userRoles) {

		Set<GrantedAuthority> setAuths = new HashSet<GrantedAuthority>();

		for (Role userRole : userRoles) {
			setAuths.add(new SimpleGrantedAuthority(userRole.getRoleCode()));
		}

		List<GrantedAuthority> result = new ArrayList<GrantedAuthority>(
				setAuths);

		return result;
	}
	
		private User buildUserForAuthentication(Users user,
			List<GrantedAuthority> authorities) {
		return new User(user.getUsername(), user.getPassword(), true, true, true,
				true, authorities);
	}
	
	public boolean isCaptchaSuccess() {
		return isCaptchaSuccess;
	}

	public void setCaptchaSuccess(boolean isCaptchaSuccess) {
		this.isCaptchaSuccess = isCaptchaSuccess;
	}

}
