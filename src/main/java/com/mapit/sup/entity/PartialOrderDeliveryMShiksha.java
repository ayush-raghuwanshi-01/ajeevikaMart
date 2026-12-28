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
 * @Table(name="tbl_partial_order_delivery_mshiksha") public class
 * PartialOrderDeliveryMShiksha implements Serializable { private static final
 * long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY)
 * 
 * @Column(name = "id") private Long id;
 * 
 * @Column(name="order_id") private String orderId;
 * 
 * @Column(name="school_code") private Long schoolCode;
 * 
 * @Column(name="class_id") private int classId;
 * 
 * @Column(name="boys_accepted") private Long boysAccepted;
 * 
 * @Column(name="boys_rejected") private Long boysRejected;
 * 
 * @Column(name="girls_accepted") private Long girlsAccepted;
 * 
 * @Column(name="girls_rejected") private Long girlsRejected;
 * 
 * @Column(name="received_date") private Date receivedDate;
 * 
 * @Column(name = "session_id") private Long sessionId;
 * 
 * @Column(name="imei") private String imei;
 * 
 * @Column(name="ip_address") private String ipAddress;
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public String getOrderId() { return orderId; }
 * 
 * public void setOrderId(String orderId) { this.orderId = orderId; }
 * 
 * public long getSchoolCode() { return schoolCode; }
 * 
 * public void setSchoolCode(long schoolCode) { this.schoolCode = schoolCode; }
 * 
 * public int getClassId() { return classId; }
 * 
 * public void setClassId(int classId) { this.classId = classId; }
 * 
 * public Long getBoysAccepted() { return boysAccepted; }
 * 
 * public void setBoysAccepted(Long boysAccepted) { this.boysAccepted =
 * boysAccepted; }
 * 
 * public Long getBoysRejected() { return boysRejected; }
 * 
 * public void setBoysRejected(Long boysRejected) { this.boysRejected =
 * boysRejected; }
 * 
 * public Long getGirlsAccepted() { return girlsAccepted; }
 * 
 * public void setGirlsAccepted(Long girlsAccepted) { this.girlsAccepted =
 * girlsAccepted; }
 * 
 * public Long getGirlsRejected() { return girlsRejected; }
 * 
 * public void setGirlsRejected(Long girlsRejected) { this.girlsRejected =
 * girlsRejected; }
 * 
 * public Date getReceivedDate() { return receivedDate; }
 * 
 * public void setReceivedDate(Date receivedDate) { this.receivedDate =
 * receivedDate; }
 * 
 * public Long getSessionId() { return sessionId; }
 * 
 * public void setSessionId(Long sessionId) { this.sessionId = sessionId; }
 * 
 * public String getImei() { return imei; }
 * 
 * public void setImei(String imei) { this.imei = imei; }
 * 
 * public String getIpAddress() { return ipAddress; }
 * 
 * public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
 * 
 * public static long getSerialversionuid() { return serialVersionUID; }
 * 
 * public void setSchoolCode(Long schoolCode) { this.schoolCode = schoolCode; }
 * 
 * 
 * 
 * 
 * 
 * }
 */