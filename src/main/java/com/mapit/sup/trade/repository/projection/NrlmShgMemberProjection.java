package com.mapit.sup.trade.repository.projection;

public interface NrlmShgMemberProjection {
    Long getMemberRecordId();
    String getShgCode();
    String getGuid();
    String getMemberCode();
    String getMemberName();
    String getFatherHusband();
    String getGender();
    String getSocialCategory();
    String getReligion();
    String getDesignation();
    String getDob();
    String getBankCode();
    String getBankName();
    String getFullAddress();
    String getPhoneNo();
    String getBranchName();
    String getIfscCode();
    String getBankBranchCode();
    String getAccountNo();
    String getJoiningDate();
    String getEducation();
    String getIsAdhar();
    Long getDistrictId();
    Long getBlockId();
    Integer getFlag();
}