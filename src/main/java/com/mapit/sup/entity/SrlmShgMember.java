package com.mapit.sup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "srlm_shg_member")
public class SrlmShgMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, updatable = false)
    private Long id;

    @Column(name = "shg_group_code")
    private String shgGroupCode;

    @Column(name = "entity_code")
    private String entityCode;

    @Column(name = "shg_member_code")
    private String shgMemberCode;

    @Column(name = "member_name")
    private String memberName;

    @Column(name = "belonging_name")
    private String belongingName;

    @Column(name = "gender")
    private String gender;

    @Column(name = "social_category")
    private String socialCategory;

    @Column(name = "religion")
    private String religion;

    @Column(name = "leader")
    private String leader;

    @Column(name = "dob")
    private String dob;

    @Column(name = "mem_bank_code")
    private String memBankCode;

    @Column(name = "mem_branch_code")
    private String memBranchCode;

    @Column(name = "ac_no")
    private String acNo;

    @Column(name = "shg_joining_date")
    private String shgJoiningDate;

    @Column(name = "education")
    private String education;

    @Column(name = "shg_name_ac_updated")
    private String shgNameAcUpdated;

    @Column(name = "is_adhar")
    private String isAdhar;

    @Column(name = "is_samagra")
    private String isSamagra;

    @Column(name = "demographyid")
    private Long demographyid;

    @Column(name = "state_demography_id")
    private Long stateDemographyId;

    @Column(name = "district_demography_id")
    private Long districtDemographyId;

    @Column(name = "block_demography_id")
    private Long blockDemographyId;

    @Column(name = "localbody_demography_id")
    private Long localbodyDemographyId;

    @Column(name = "is_mem_capable_stitching")
    private String isMemberCapableOfStitching;

    @Column(name = "is_training_completed")
    private String isTrainingCompleted;

    @Column(name = "previous_income")
    private Long previousIncome;

    @Column(name = "mem_activation_status")
    private Integer memActivationStatus;

    @Column(name = "flag")
    private Integer flag;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getShgGroupCode() { return shgGroupCode; }
    public void setShgGroupCode(String shgGroupCode) { this.shgGroupCode = shgGroupCode; }

    public String getEntityCode() { return entityCode; }
    public void setEntityCode(String entityCode) { this.entityCode = entityCode; }

    public String getShgMemberCode() { return shgMemberCode; }
    public void setShgMemberCode(String shgMemberCode) { this.shgMemberCode = shgMemberCode; }

    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }

    public String getBelongingName() { return belongingName; }
    public void setBelongingName(String belongingName) { this.belongingName = belongingName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getSocialCategory() { return socialCategory; }
    public void setSocialCategory(String socialCategory) { this.socialCategory = socialCategory; }

    public String getReligion() { return religion; }
    public void setReligion(String religion) { this.religion = religion; }

    public String getLeader() { return leader; }
    public void setLeader(String leader) { this.leader = leader; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getMemBankCode() { return memBankCode; }
    public void setMemBankCode(String memBankCode) { this.memBankCode = memBankCode; }

    public String getMemBranchCode() { return memBranchCode; }
    public void setMemBranchCode(String memBranchCode) { this.memBranchCode = memBranchCode; }

    public String getAcNo() { return acNo; }
    public void setAcNo(String acNo) { this.acNo = acNo; }

    public String getShgJoiningDate() { return shgJoiningDate; }
    public void setShgJoiningDate(String shgJoiningDate) { this.shgJoiningDate = shgJoiningDate; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getShgNameAcUpdated() { return shgNameAcUpdated; }
    public void setShgNameAcUpdated(String shgNameAcUpdated) { this.shgNameAcUpdated = shgNameAcUpdated; }

    public String getIsAdhar() { return isAdhar; }
    public void setIsAdhar(String isAdhar) { this.isAdhar = isAdhar; }

    public String getIsSamagra() { return isSamagra; }
    public void setIsSamagra(String isSamagra) { this.isSamagra = isSamagra; }

    public Long getDemographyid() { return demographyid; }
    public void setDemographyid(Long demographyid) { this.demographyid = demographyid; }

    public Long getStateDemographyId() { return stateDemographyId; }
    public void setStateDemographyId(Long stateDemographyId) { this.stateDemographyId = stateDemographyId; }

    public Long getDistrictDemographyId() { return districtDemographyId; }
    public void setDistrictDemographyId(Long districtDemographyId) { this.districtDemographyId = districtDemographyId; }

    public Long getBlockDemographyId() { return blockDemographyId; }
    public void setBlockDemographyId(Long blockDemographyId) { this.blockDemographyId = blockDemographyId; }

    public Long getLocalbodyDemographyId() { return localbodyDemographyId; }
    public void setLocalbodyDemographyId(Long localbodyDemographyId) { this.localbodyDemographyId = localbodyDemographyId; }

    public String getIsMemberCapableOfStitching() { return isMemberCapableOfStitching; }
    public void setIsMemberCapableOfStitching(String isMemberCapableOfStitching) { this.isMemberCapableOfStitching = isMemberCapableOfStitching; }

    public String getIsTrainingCompleted() { return isTrainingCompleted; }
    public void setIsTrainingCompleted(String isTrainingCompleted) { this.isTrainingCompleted = isTrainingCompleted; }

    public Long getPreviousIncome() { return previousIncome; }
    public void setPreviousIncome(Long previousIncome) { this.previousIncome = previousIncome; }

    public Integer getMemActivationStatus() { return memActivationStatus; }
    public void setMemActivationStatus(Integer memActivationStatus) { this.memActivationStatus = memActivationStatus; }

    public Integer getFlag() { return flag; }
    public void setFlag(Integer flag) { this.flag = flag; }
}