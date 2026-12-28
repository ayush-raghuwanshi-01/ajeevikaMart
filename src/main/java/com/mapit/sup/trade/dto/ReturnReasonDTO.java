package com.mapit.sup.trade.dto;

public class ReturnReasonDTO {

    private Long reasonId;     
    private String reasonText;
    private Boolean isOther;   

    public ReturnReasonDTO(Long reasonId, String reasonText, Boolean isOther) {
        this.reasonId = reasonId;
        this.reasonText = reasonText;
        this.isOther = isOther;
    }

    public Long getReasonId() {
        return reasonId;
    }

    public String getReasonText() {
        return reasonText;
    }

    public Boolean getIsOther() {
        return isOther;
    }
}
