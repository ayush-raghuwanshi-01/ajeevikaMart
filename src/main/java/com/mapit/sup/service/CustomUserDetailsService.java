package com.mapit.sup.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;   // IMPORTANT: Spring's annotation

import com.mapit.sup.entity.Users;

@Service("securityUserDetailsService")
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserService userService;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("[AUTH] Loading user from DB: '" + username + "'");
        Users u = userService.findByUserName(username);
        if (u == null) {
            System.out.println("[AUTH] User not found: '" + username + "'");
            throw new UsernameNotFoundException("User not found");
        }

        // initialize roles while session is open
        Set<?> rolesSet = u.getRoles();
        if (rolesSet != null) rolesSet.size();

        String dbUsername = (u.getUsername() != null ? u.getUsername() : username);
        String dbPasswordHash = (u.getPassword() != null ? u.getPassword() : "");

        boolean enabled = isEnabledFromStatus(u.getStatus());
        Collection<? extends GrantedAuthority> authorities = toAuthorities(rolesSet);
        return new org.springframework.security.core.userdetails.User(
                dbUsername,
                dbPasswordHash,     // already hashed; DO NOT re-encode
                enabled,
                true, true, true,
                authorities
        );
    }

    private boolean isEnabledFromStatus(String status) {
        if (status == null) return true;
        String s = status.trim().toUpperCase();
        return s.equals("ACTIVE") || s.equals("ENABLED") || s.equals("1") || s.equals("TRUE") || s.equals("Y");
    }

    private Collection<? extends GrantedAuthority> toAuthorities(Set<?> roles) {
        List<GrantedAuthority> list = new ArrayList<>();
        if (roles == null || roles.isEmpty()) {
            list.add(new SimpleGrantedAuthority("ROLE_USER"));
            return list;
        }
        for (Object r : roles) {
            String name = resolveRoleName(r);
            if (name == null || name.trim().isEmpty()) continue;
            list.add(new SimpleGrantedAuthority(name.startsWith("ROLE_") ? name : "ROLE_" + name));
        }
        if (list.isEmpty()) list.add(new SimpleGrantedAuthority("ROLE_USER"));
        return list;
    }

    private String resolveRoleName(Object roleObj) {
        try { return (String) roleObj.getClass().getMethod("getRoleCode").invoke(roleObj); } catch (Exception ignore) {}
        try { return (String) roleObj.getClass().getMethod("getCode").invoke(roleObj); }     catch (Exception ignore) {}
        try { return (String) roleObj.getClass().getMethod("getName").invoke(roleObj); }     catch (Exception ignore) {}
        try { return (String) roleObj.getClass().getMethod("getRoleName").invoke(roleObj);}  catch (Exception ignore) {}
        return roleObj == null ? null : roleObj.toString();
    }
}
