/*
 * package com.mapit.sup.entity;
 * 
 * import java.util.Date;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table; import
 * javax.persistence.Temporal; import jakarta.persistence.TemporalType;
 * 
 * @Entity
 * 
 * @Table(name = "tbl_upload_pdf_advance_payment") public class
 * UploadPDFResponseAdvancePayment {
 * 
 * 
 * private static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY)
 * 
 * @Column(name = "id") private Long id;
 * 
 * @Column(name = "file_name") private String fileName;
 * 
 * @Column(name = "file_path") private String filePath;
 * 
 * @Temporal(TemporalType.TIMESTAMP)
 * 
 * @Column(name = "file_upload_date") private Date fileUploadDate;
 * 
 * @Column(name="ip_address") private String ipAddress;
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public String getFileName() { return fileName; }
 * 
 * public void setFileName(String fileName) { this.fileName = fileName; }
 * 
 * public Date getFileUploadDate() { return fileUploadDate; }
 * 
 * public void setFileUploadDate(Date fileUploadDate) { this.fileUploadDate =
 * fileUploadDate; }
 * 
 * public static long getSerialversionuid() { return serialVersionUID; }
 * 
 * public String getFilePath() { return filePath; }
 * 
 * public void setFilePath(String filePath) { this.filePath = filePath; }
 * 
 * public String getIpAddress() { return ipAddress; }
 * 
 * public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }
 * 
 * 
 * }
 */