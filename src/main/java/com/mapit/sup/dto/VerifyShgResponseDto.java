package com.mapit.sup.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class VerifyShgResponseDto {

    private Boolean status;

    private Boolean isShgMember;

    private String message ;

    private ShgDetailsResponseDto shgData;

    public VerifyShgResponseDto(String message){
        this.message=message;
    }

    public VerifyShgResponseDto() {
    }

    //getter and setters


    public Boolean getIsShgMember() {
        return isShgMember;
    }

    public void setIsShgMember(Boolean shgMember) {
        isShgMember = shgMember;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ShgDetailsResponseDto getShgData() {
        return shgData;
    }

    public void setShgData(ShgDetailsResponseDto shgData) {
        this.shgData = shgData;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}
