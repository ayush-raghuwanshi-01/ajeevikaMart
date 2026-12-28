package com.mapit.sup.trade.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import com.mapit.sup.entity.Office;

@Entity
@Table(name = "tbl_warehouse")
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100)
    private String code;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(length = 500)
    private String address;

    @Column(name = "pincode", length = 6)
    private String pincode;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "contact_person", length = 255)
    private String contactPerson;

    @Column(name = "contact_mobile", length = 50)
    private String contactMobile;

    @Column(name = "state_demography_id")
    private Long stateDemographyId;

    @Column(name = "district_demography_id")
    private Long districtDemographyId;

    @Column(name = "block_demography_id")
    private Long blockDemographyId;

    @Column(name = "localbody_demography_id")
    private Long localbodyDemographyId;

    @Column(name = "is_enabled")
    private Long isEnabled = 1L;

    @Column(name = "created_by", length = 255)
    private String createdBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_date", nullable = false)
    private Date createdDate;

    @Column(name = "modified_by", length = 255)
    private String modifiedBy;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "modified_date")
    private Date modifiedDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "office_id")
    private Office office;

    public Warehouse() {}

    // getters/setters ...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getContactPerson() { return contactPerson; }
    public void setContactPerson(String contactPerson) { this.contactPerson = contactPerson; }
    public String getContactMobile() { return contactMobile; }
    public void setContactMobile(String contactMobile) { this.contactMobile = contactMobile; }
    public Long getStateDemographyId() { return stateDemographyId; }
    public void setStateDemographyId(Long stateDemographyId) { this.stateDemographyId = stateDemographyId; }
    public Long getDistrictDemographyId() { return districtDemographyId; }
    public void setDistrictDemographyId(Long districtDemographyId) { this.districtDemographyId = districtDemographyId; }
    public Long getBlockDemographyId() { return blockDemographyId; }
    public void setBlockDemographyId(Long blockDemographyId) { this.blockDemographyId = blockDemographyId; }
    public Long getLocalbodyDemographyId() { return localbodyDemographyId; }
    public void setLocalbodyDemographyId(Long localbodyDemographyId) { this.localbodyDemographyId = localbodyDemographyId; }
    public Long getIsEnabled() { return isEnabled; }
    public void setIsEnabled(Long isEnabled) { this.isEnabled = isEnabled; }
    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
    public Date getCreatedDate() { return createdDate; }
    public void setCreatedDate(Date createdDate) { this.createdDate = createdDate; }
    public String getModifiedBy() { return modifiedBy; }
    public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy; }
    public Date getModifiedDate() { return modifiedDate; }
    public void setModifiedDate(Date modifiedDate) { this.modifiedDate = modifiedDate; }
    public Office getOffice() { return office; }
    public void setOffice(Office office) { this.office = office; }
}
