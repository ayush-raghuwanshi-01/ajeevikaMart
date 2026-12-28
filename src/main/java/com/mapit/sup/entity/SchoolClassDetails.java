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
 * @Table(name = "tbl_school_class_details") public class SchoolClassDetails
 * extends Auditable implements Serializable {
 * 
 * private static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy=GenerationType.AUTO)
 * 
 * @Column(name = "class_id") private Long classId ;
 * 
 * @Column(name = "school_code") private Long schoolCode ;
 * 
 * @Column(name = "class_type_id") private Long classTypeId ;
 * 
 * @Column(name = "total_count") private Long totalCount ;
 * 
 * @Column(name = "male_count") private Long maleCount ;
 * 
 * @Column(name = "female_count") private Long femaleCount ;
 * 
 * @Column(name = "order_status_2020") private String orderStatus2020;
 * 
 * @Column(name = "session_id") private Long sessionId;
 * 
 * public Long getClassId() { return classId; }
 * 
 * public void setClassId(Long classId) { this.classId = classId; }
 * 
 * public Long getSchoolCode() { return schoolCode; }
 * 
 * public void setSchoolCode(Long schoolCode) { this.schoolCode = schoolCode; }
 * 
 * public Long getClassTypeId() { return classTypeId; }
 * 
 * public void setClassTypeId(Long classTypeId) { this.classTypeId =
 * classTypeId; }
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
 * public String getOrderStatus2020() { return orderStatus2020; }
 * 
 * public void setOrderStatus2020(String orderStatus2020) { this.orderStatus2020
 * = orderStatus2020; }
 * 
 * public Long getSessionId() { return sessionId; }
 * 
 * public void setSessionId(Long sessionId) { this.sessionId = sessionId; }
 * 
 * 
 * }
 */