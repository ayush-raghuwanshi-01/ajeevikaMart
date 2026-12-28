/*
 * package com.mapit.sup.entity;
 * 
 * import java.io.Serializable; import java.util.Date;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table;
 * 
 * @Entity
 * 
 * @Table(name="wcd_shg_member") public class WcdSHGMember extends Auditable
 * implements Serializable{
 * 
 * private static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy=GenerationType.AUTO)
 * 
 * @Column(name = "id") private Long id;
 * 
 * @Column(name = "shg_group_code") private String shgGroupCode;
 * 
 * @Column(name = "shg_member_code") private String shgMemberCode;
 * 
 * @Column(name = "member_name") private String memberName;
 * 
 * @Column(name = "member_mobile") private String memberMobile;
 * 
 * @Column(name = "gender") private String gender;
 * 
 * @Column(name = "dob") private Date dob;
 * 
 * @Column(name = "shg_joining_date") private Date shgJoiningDate;
 * 
 * @Column(name = "education") private String education;
 * 
 * @Column(name = "is_adhar") private String isAdhar;
 * 
 * @Column(name = "is_samagra") private String isSamagra;
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public String getShgGroupCode() { return shgGroupCode; }
 * 
 * public void setShgGroupCode(String shgGroupCode) { this.shgGroupCode =
 * shgGroupCode; }
 * 
 * public String getShgMemberCode() { return shgMemberCode; }
 * 
 * public void setShgMemberCode(String shgMemberCode) { this.shgMemberCode =
 * shgMemberCode; }
 * 
 * public String getMemberName() { return memberName; }
 * 
 * public void setMemberName(String memberName) { this.memberName = memberName;
 * }
 * 
 * public String getMemberMobile() { return memberMobile; }
 * 
 * public void setMemberMobile(String memberMobile) { this.memberMobile =
 * memberMobile; }
 * 
 * public String getGender() { return gender; }
 * 
 * public void setGender(String gender) { this.gender = gender; }
 * 
 * public Date getDob() { return dob; }
 * 
 * public void setDob(Date dob) { this.dob = dob; }
 * 
 * public Date getShgJoiningDate() { return shgJoiningDate; }
 * 
 * public void setShgJoiningDate(Date shgJoiningDate) { this.shgJoiningDate =
 * shgJoiningDate; }
 * 
 * public String getEducation() { return education; }
 * 
 * public void setEducation(String education) { this.education = education; }
 * 
 * public String getIsAdhar() { return isAdhar; }
 * 
 * public void setIsAdhar(String isAdhar) { this.isAdhar = isAdhar; }
 * 
 * public String getIsSamagra() { return isSamagra; }
 * 
 * public void setIsSamagra(String isSamagra) { this.isSamagra = isSamagra; }
 * 
 * }
 */