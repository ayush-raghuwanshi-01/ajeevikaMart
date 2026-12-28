/*
 * package com.mapit.sup.entity;
 * 
 * import java.io.Serializable;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table;
 * 
 * 
 * 
 * 
 * 
 * @Entity
 * 
 * @Table(name="school_uniform_color") public class SchoolUniformColor extends
 * Auditable implements Serializable {
 * 
 * private static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy=GenerationType.AUTO)
 * 
 * @Column(name="id") private Long id;
 * 
 * @Column(name="state_demography_id") private Long stateDemographyId;
 * 
 * @Column(name="district_demography_id") private Long districtDemographyId;
 * 
 * @Column(name="block_demography_id") private Long blockDemographyId;
 * 
 * @Column(name="educationblock_demography_id") private Long
 * educationBlockDemographyId;
 * 
 * @Column(name="color_code") private Long colorCode;
 * 
 * @Column(name="district_demography_name") private String districtName;
 * 
 * @Column(name="block_demography_name") private String blockName;
 * 
 * @Column(name="color_desc") private String colorDesc;
 * 
 * 
 * @Column(name="color_type") private Long colorType; public Long getId() {
 * return id; }
 * 
 * public void setId(Long id) { this.id = id; }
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
 * public Long getEducationBlockDemographyId() { return
 * educationBlockDemographyId; }
 * 
 * public void setEducationBlockDemographyId(Long educationBlockDemographyId) {
 * this.educationBlockDemographyId = educationBlockDemographyId; }
 * 
 * public Long getColorCode() { return colorCode; }
 * 
 * public void setColorCode(Long colorCode) { this.colorCode = colorCode; }
 * 
 * public String getDistrictName() { return districtName; }
 * 
 * public void setDistrictName(String districtName) { this.districtName =
 * districtName; }
 * 
 * public String getBlockName() { return blockName; }
 * 
 * public String getColorDesc() { return colorDesc; }
 * 
 * public void setColorDesc(String colorDesc) { this.colorDesc = colorDesc; }
 * 
 * public Long getColorType() { return colorType; }
 * 
 * public void setColorType(Long colorType) { this.colorType = colorType; }
 * 
 * public void setBlockName(String blockName) { this.blockName = blockName; }
 * 
 * 
 * }
 */