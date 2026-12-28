/*
 * package com.mapit.sup.entity;
 * 
 * import java.util.Date;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table;
 * 
 * import org.hibernate.annotations.Where;
 * 
 * @Where(clause = "is_deleted=0")
 * 
 * @Entity
 * 
 * @Table(name = "sulm_shg_member_linkage") public class SulmShgMemberLinkage {
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.AUTO)
 * 
 * @Column(name = "id") private Long id;
 * 
 * @Column(name = "imported_id") private String importedId;
 * 
 * @Column(name = "shg_group_code") private String shgGroupCode;
 * 
 * @Column(name = "beneficiary_code") private String beneficiaryCode;
 * 
 * @Column(name = "position_code") private String positionCode;
 * 
 * @Column(name = "acc_open_by_ro") private String accOpenByRo;
 * 
 * @Column(name = "ro_id") private String roId;
 * 
 * @Column(name = "doe") private Date doe;
 * 
 * @Column(name = "created_by") private String createdBy;
 * 
 * @Column(name = "ulb_code") private String ulbCode;
 * 
 * @Column(name = "state_code") private String stateCode;
 * 
 * @Column(name = "is_seleted") private String isSelected;
 * 
 * @Column(name = "aadhaar_ack_no") private String aadharAckNo;
 * 
 * @Column(name = "name_as_per_aadhar") private String nameAsPerAadhar;
 * 
 * @Column(name = "aayushman_card_no") private String aayushmanCardNo;
 * 
 * @Column(name = "is_deleted") private String isDeleted;
 * 
 * @Column(name = "SHcard_validate") private String shCardValidate;
 * 
 * @Column(name = "SHcard_received") private String shcardReceived;
 * 
 * @Column(name = "SHcard_poshan") private String shCardPoshan;
 * 
 * @Column(name = "HHID") private String hhId;
 * 
 * @Column(name = "health_camp") private String healthCamp;
 * 
 * @Column(name = "no_of_member") private String noOfmember;
 * 
 * @Column(name = "camp_date") private Date campDate;
 * 
 * @Column(name = "unique_id") private String uniqueId;
 * 
 * @Column(name = "AB_entry_date") private Date abEntryDate;
 * 
 * @Column(name = "card_type") private String cardType;
 * 
 * @Column(name = "sch_code") private String schCode;
 * 
 * @Column(name = "DOM") private String dom;
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public String getImportedId() { return importedId; }
 * 
 * public void setImportedId(String importedId) { this.importedId = importedId;
 * }
 * 
 * public String getShgGroupCode() { return shgGroupCode; }
 * 
 * public void setShgGroupCode(String shgGroupCode) { this.shgGroupCode =
 * shgGroupCode; }
 * 
 * public String getBeneficiaryCode() { return beneficiaryCode; }
 * 
 * public void setBeneficiaryCode(String beneficiaryCode) { this.beneficiaryCode
 * = beneficiaryCode; }
 * 
 * public String getPositionCode() { return positionCode; }
 * 
 * public void setPositionCode(String positionCode) { this.positionCode =
 * positionCode; }
 * 
 * public String getAccOpenByRo() { return accOpenByRo; }
 * 
 * public void setAccOpenByRo(String accOpenByRo) { this.accOpenByRo =
 * accOpenByRo; }
 * 
 * 
 * public String getRoId() { return roId; }
 * 
 * public void setRoId(String roId) { this.roId = roId; }
 * 
 * 
 * public Date getDoe() { return doe; }
 * 
 * public void setDoe(Date doe) { this.doe = doe; }
 * 
 * public String getCreatedBy() { return createdBy; }
 * 
 * public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
 * 
 * public String getUlbCode() { return ulbCode; }
 * 
 * public void setUlbCode(String ulbCode) { this.ulbCode = ulbCode; }
 * 
 * public String getStateCode() { return stateCode; }
 * 
 * public void setStateCode(String stateCode) { this.stateCode = stateCode; }
 * 
 * public String getIsSelected() { return isSelected; }
 * 
 * public void setIsSelected(String isSelected) { this.isSelected = isSelected;
 * }
 * 
 * public String getAadharAckNo() { return aadharAckNo; }
 * 
 * public void setAadharAckNo(String aadharAckNo) { this.aadharAckNo =
 * aadharAckNo; }
 * 
 * 
 * public String getNameAsPerAadhar() { return nameAsPerAadhar; }
 * 
 * public void setNameAsPerAadhar(String nameAsPerAadhar) { this.nameAsPerAadhar
 * = nameAsPerAadhar; }
 * 
 * 
 * public String getAayushmanCardNo() { return aayushmanCardNo; }
 * 
 * public void setAayushmanCardNo(String aayushmanCardNo) { this.aayushmanCardNo
 * = aayushmanCardNo; }
 * 
 * 
 * public String getIsDeleted() { return isDeleted; }
 * 
 * public void setIsDeleted(String isDeleted) { this.isDeleted = isDeleted; }
 * 
 * public String getShCardValidate() { return shCardValidate; }
 * 
 * public void setShCardValidate(String shCardValidate) { this.shCardValidate =
 * shCardValidate; }
 * 
 * public String getShcardReceived() { return shcardReceived; }
 * 
 * public void setShcardReceived(String shcardReceived) { this.shcardReceived =
 * shcardReceived; }
 * 
 * public String getShCardPoshan() { return shCardPoshan; }
 * 
 * public void setShCardPoshan(String shCardPoshan) { this.shCardPoshan =
 * shCardPoshan; }
 * 
 * 
 * public String getHhId() { return hhId; }
 * 
 * public void setHhId(String hhId) { this.hhId = hhId; }
 * 
 * 
 * public String getHealthCamp() { return healthCamp; }
 * 
 * public void setHealthCamp(String healthCamp) { this.healthCamp = healthCamp;
 * }
 * 
 * public String getNoOfmember() { return noOfmember; }
 * 
 * public void setNoOfmember(String noOfmember) { this.noOfmember = noOfmember;
 * }
 * 
 * public Date getCampDate() { return campDate; }
 * 
 * public void setCampDate(Date campDate) { this.campDate = campDate; }
 * 
 * 
 * public String getUniqueId() { return uniqueId; }
 * 
 * public void setUniqueId(String uniqueId) { this.uniqueId = uniqueId; }
 * 
 * 
 * public Date getAbEntryDate() { return abEntryDate; }
 * 
 * public void setAbEntryDate(Date abEntryDate) { this.abEntryDate =
 * abEntryDate; }
 * 
 * public String getCardType() { return cardType; }
 * 
 * public void setCardType(String cardType) { this.cardType = cardType; }
 * 
 * public String getSchCode() { return schCode; }
 * 
 * public void setSchCode(String schCode) { this.schCode = schCode; }
 * 
 * public String getDom() { return dom; }
 * 
 * public void setDom(String dom) { this.dom = dom; }
 * 
 * }
 */