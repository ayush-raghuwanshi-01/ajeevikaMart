/*
 * package com.mapit.sup.entity;
 * 
 * import java.io.Serializable;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table;
 * 
 * @Entity
 * 
 * @Table(name="tbl_school_session_detail_config") public class
 * SchoolSessionDetailConfig extends Auditable implements Serializable { private
 * static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
 * 
 * @Column(name = "sch_code") private Long schCode;
 * 
 * @Column(name = "session_id") private Long sessionId;
 * 
 * @Column(name = "order_placed_status") private String orderPlacedStatus;
 * 
 * @Column(name = "school_data_finalized") private Long schoolDataFinalized;
 * 
 * @Column(name = "total_count") private Long totalCount;
 * 
 * @Column(name = "male_count") private Long maleCount;
 * 
 * @Column(name = "female_count") private Long femaleCount;
 * 
 * public SchoolSessionDetailConfig() { }
 * 
 * public SchoolSessionDetailConfig(Long id) { this.id = id; }
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public Long getSchCode() { return schCode; }
 * 
 * public void setSchCode(Long schCode) { this.schCode = schCode; }
 * 
 * public Long getSessionId() { return sessionId; }
 * 
 * public void setSessionId(Long sessionId) { this.sessionId = sessionId; }
 * 
 * public String getOrderPlacedStatus() { return orderPlacedStatus; }
 * 
 * public void setOrderPlacedStatus(String orderPlacedStatus) {
 * this.orderPlacedStatus = orderPlacedStatus; }
 * 
 * public Long getSchoolDataFinalized() { return schoolDataFinalized; }
 * 
 * public void setSchoolDataFinalized(Long schoolDataFinalized) {
 * this.schoolDataFinalized = schoolDataFinalized; }
 * 
 * public Long getTotalCount() { return totalCount; }
 * 
 * public void setTotalCount(Long totalCount) { this.totalCount = totalCount; }
 * 
 * public Long getMaleCount() { return maleCount; }
 * 
 * public void setMaleCount(Long maleCount) { this.maleCount = maleCount; }
 * 
 * public Long getFemaleCount() { return femaleCount; }
 * 
 * public void setFemaleCount(Long femaleCount) { this.femaleCount =
 * femaleCount; }
 * 
 * 
 * }
 */