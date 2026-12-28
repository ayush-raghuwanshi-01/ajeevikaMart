package com.mapit.sup.trade.dto;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.GrantedAuthority;
import java.util.Collection;

public class CustomShgDetails extends User {

    private final Long shgId;

    public CustomShgDetails(String username, String password, Collection<? extends GrantedAuthority> authorities, Long shgId) {
        super(username, password, authorities);
        this.shgId = shgId;
    }

    public Long getShgId() {
        return shgId;
    }

   
}