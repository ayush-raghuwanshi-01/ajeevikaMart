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
 * @Table(name = "initiate_draft_order_file") public class
 * InitiateDraftOrderFile extends Auditable implements Serializable {
 * 
 * private static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy=GenerationType.AUTO)
 * 
 * @Column(name = "id") private Long fileId ;
 * 
 * @Column(name = "file_name") private String file_name;
 * 
 * @Column(name = "no_of_records") private Long no_of_records;
 * 
 * @Column(name = "file_status") private Long file_status;
 * 
 * @Column(name = "state_demography_id") private Long stateDemographyId;
 * 
 * @Column(name = "district_demography_id") private Long districtDemographyId;
 * 
 * @Column(name = "block_demography_id") private Long blockDemographyId;
 * 
 * @Column(name = "localbody_demography_id") private Long localbodyDemographyId;
 * 
 * @Column(name = "educationblock_demography_id") private Long
 * educationblockDemographyId;
 * 
 * @Column(name = "sub_department_id") private Long subDepartmentId;
 * 
 * @Column(name = "created_by_id") private Long createdById;
 * 
 * @Column(name = "demography_id") private Long demographyId;
 * 
 * @Column(name = "remark") private String remark;
 * 
 * @Column(name = "approve_by") private String approveBy;
 * 
 * @Column(name = "approve_date") private Date approveDate;
 * 
 * 
 * public Long getFileId() { return fileId; }
 * 
 * public void setFileId(Long fileId) { this.fileId = fileId; }
 * 
 * public String getFile_name() { return file_name; }
 * 
 * public void setFile_name(String file_name) { this.file_name = file_name; }
 * 
 * public Long getNo_of_records() { return no_of_records; }
 * 
 * public void setNo_of_records(Long no_of_records) { this.no_of_records =
 * no_of_records; }
 * 
 * public Long getFile_status() { return file_status; }
 * 
 * public void setFile_status(Long file_status) { this.file_status =
 * file_status; }
 * 
 * public Long getStateDemographyId() { return stateDemographyId; }
 * 
 * public void setStateDemographyId(Long stateDemographyId) {
 * this.stateDemographyId = stateDemographyId; }
 * 
 * public Long getDistrictDemographyId() { return districtDemographyId; }
 * 
 * public void setDistrictDemographyId(Long districtDemographyId) {
 * this.districtDemographyId = districtDemographyId; }
 * 
 * public Long getBlockDemographyId() { return blockDemographyId; }
 * 
 * public void setBlockDemographyId(Long blockDemographyId) {
 * this.blockDemographyId = blockDemographyId; }
 * 
 * public Long getLocalbodyDemographyId() { return localbodyDemographyId; }
 * 
 * public void setLocalbodyDemographyId(Long localbodyDemographyId) {
 * this.localbodyDemographyId = localbodyDemographyId; }
 * 
 * public Long getEducationblockDemographyId() { return
 * educationblockDemographyId; }
 * 
 * public void setEducationblockDemographyId(Long educationblockDemographyId) {
 * this.educationblockDemographyId = educationblockDemographyId; }
 * 
 * public Long getSubDepartmentId() { return subDepartmentId; }
 * 
 * public void setSubDepartmentId(Long subDepartmentId) { this.subDepartmentId =
 * subDepartmentId; }
 * 
 * public Long getCreatedById() { return createdById; }
 * 
 * public void setCreatedById(Long createdById) { this.createdById =
 * createdById; }
 * 
 * public Long getDemographyId() { return demographyId; }
 * 
 * public void setDemographyId(Long demographyId) { this.demographyId =
 * demographyId; }
 * 
 * public String getRemark() { return remark; }
 * 
 * public void setRemark(String remark) { this.remark = remark; }
 * 
 * public String getApproveBy() { return approveBy; }
 * 
 * public void setApproveBy(String approveBy) { this.approveBy = approveBy; }
 * 
 * public Date getApproveDate() { return approveDate; }
 * 
 * public void setApproveDate(Date approveDate) { this.approveDate =
 * approveDate; }
 * 
 * 
 * }
 */