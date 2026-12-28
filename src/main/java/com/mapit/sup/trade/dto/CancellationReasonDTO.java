package com.mapit.sup.trade.dto;
public class CancellationReasonDTO {

    private Long reasonId;
    private String reasonText;
    private Boolean isOther;
    private Boolean isActive;

   
    public CancellationReasonDTO(Long reasonId, String reasonText,
                                 Boolean isOther, Boolean isActive) {
        this.reasonId = reasonId;
        this.reasonText = reasonText;
        this.isOther = isOther;
        this.isActive = isActive;
    }


    public CancellationReasonDTO() {
    }

  
    public Long getReasonId() {
        return reasonId;
    }

    public void setReasonId(Long reasonId) {
        this.reasonId = reasonId;
    }

    public String getReasonText() {
        return reasonText;
    }

    public void setReasonText(String reasonText) {
        this.reasonText = reasonText;
    }

    public Boolean getIsOther() {
        return isOther;
    }

    public void setIsOther(Boolean isOther) {
        this.isOther = isOther;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}
