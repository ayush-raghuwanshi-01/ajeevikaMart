package com.mapit.sup.dto;

public class UserRoleResponseDto {



    private Long userId;
    private String username;
    private String role;
    private String roleCode;

    // default constructor
    public UserRoleResponseDto() {
    }

    // parameterized constructor
    public UserRoleResponseDto(Long userId, String username, String role, String roleCode) {
        this.userId = userId;
        this.username = username;
        this.role = role;
        this.roleCode = roleCode;
    }

    // getters and setters

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getRoleCode() {
        return roleCode;
    }

    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }
}