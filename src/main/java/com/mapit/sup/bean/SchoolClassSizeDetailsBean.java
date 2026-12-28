package com.mapit.sup.bean;

/********************************
@author: Narendra Maravi
String   : 15-JUL-2020
Class  : SchoolClassSizeDetailsBean.java
**********************************/
public class SchoolClassSizeDetailsBean  {

    private Integer index;

    private Long id;

    private Long schCode;

    private Long classId;

    private SchoolClassDetailsBean classDetailsBean;

    private String gender;

    private Long count;

    private Long sizeId;
    
    private UniformSizeMasterBean sizeMasterBean;

    public Integer getIndex() {
        return index;
    }

    public void setIndex(Integer index) {
        this.index = index;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSchCode() {
        return schCode;
    }

    public void setSchCode(Long schCode) {
        this.schCode = schCode;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }


    public Long getClassId() {
        return classId;
    }

    public void setClassId(Long classId) {
        this.classId = classId;
    }

    public SchoolClassDetailsBean getClassDetailsBean() {
        return classDetailsBean;
    }

    public void setClassDetailsBean(SchoolClassDetailsBean classDetailsBean) {
        this.classDetailsBean = classDetailsBean;
    }

    public Long getSizeId() {
        return sizeId;
    }

    public void setSizeId(Long sizeId) {
        this.sizeId = sizeId;
    }

    public UniformSizeMasterBean getSizeMasterBean() {
        return sizeMasterBean;
    }

    public void setSizeMasterBean(UniformSizeMasterBean sizeMasterBean) {
        this.sizeMasterBean = sizeMasterBean;
    }






}
