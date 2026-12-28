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
 * @Table(name="tbl_school_class_size_details") public class
 * SchoolClassSizeDetails extends Auditable implements Serializable { private
 * static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY)
 * 
 * @Column(name = "id") private Long id;
 * 
 * @Column(name = "sch_code") private Long schCode;
 * 
 * @Column(name = "class_id") private Long classId;
 * 
 * @Column(name = "gender") private String gender;
 * 
 * @Column(name = "count") private Long count;
 * 
 * @Column(name = "size_id") private Long sizeId;
 * 
 * public SchoolClassSizeDetails() { }
 * 
 * public SchoolClassSizeDetails(Long id) { this.id = id; }
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public Long getSchCode() { return schCode; }
 * 
 * public void setSchCode(Long schCode) { this.schCode = schCode; }
 * 
 * public Long getClassId() { return classId; }
 * 
 * public void setClassId(Long classId) { this.classId = classId; }
 * 
 * public String getGender() { return gender; }
 * 
 * public void setGender(String gender) { this.gender = gender; }
 * 
 * public Long getCount() { return count; }
 * 
 * public void setCount(Long count) { this.count = count; }
 * 
 * public Long getSizeId() { return sizeId; }
 * 
 * public void setSizeId(Long sizeId) { this.sizeId = sizeId; }
 * 
 * 
 * 
 * }
 */