package com.mapit.sup.dto;

public class ShgDetailsResponseDto {

     private String memberCode;
     private String memberName;
     private String gender;
     private String dob;
     private String shgJoiningDate;

     // and more

     //getter and setters


     public String getMemberCode() {
          return memberCode;
     }

     public void setMemberCode(String memberCode) {
          this.memberCode = memberCode;
     }

     public String getMemberName() {
          return memberName;
     }

     public void setMemberName(String memberName) {
          this.memberName = memberName;
     }

     public String getGender() {
          return gender;
     }

     public void setGender(String gender) {
          this.gender = gender;
     }

     public String getDob() {
          return dob;
     }

     public void setDob(String dob) {
          this.dob = dob;
     }

     public String getShgJoiningDate() {
          return shgJoiningDate;
     }

     public void setShgJoiningDate(String shgJoiningDate) {
          this.shgJoiningDate = shgJoiningDate;
     }
}
