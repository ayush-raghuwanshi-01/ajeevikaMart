package com.mapit.sup.trade.dto;

public class OfficeDropdownDto {

    private Long officeId;
    private String officeName;

    public OfficeDropdownDto(Long officeId, String officeName) {
        this.officeId = officeId;
        this.officeName = officeName;
    }

    public Long getOfficeId() {
        return officeId;
    }

    public void setOfficeId(Long officeId) {
        this.officeId = officeId;
    }

    public String getOfficeName() {
        return officeName;
    }

    public void setOfficeName(String officeName) {
        this.officeName = officeName;
    }
}
