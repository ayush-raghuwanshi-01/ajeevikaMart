package com.mapit.sup.entity;

import java.io.Serializable;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "tbl_shg_registration_details")
public class SHGRegistrationDetails implements Serializable {
    private static final long serialVersionUID = 1L;
	

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    @Column(name = "shg_group_code", length = 255)
	    private String shgGroupCode;

	    @Column(name = "shg_group_name", length = 255)
	    private String shgGroupName;

	    @Column(name = "mobile_no")
	    private String mobileNo;

	    @Column(name = "alt_mobile_no", length = 45)
	    private String altMobileNo;

	    @Column(name = "mobile_holder_name", length = 45)
	    private String mobileHolderName;

	    @Column(name = "mobile_holder_designation", length = 45)
	    private String mobileHolderDesignation;

	    @Column(name = "is_work_with_srlmonwheels")
	    private Boolean isWorkWithSrlmonwheels;

	    @Column(name = "bank_id")
	    private Integer bankId;

	    @Column(name = "state_id")
	    private Integer stateId;

	    @Column(name = "district_id")
	    private Integer districtId;

	    @Column(name = "block_id")
	    private Integer blockId;

	    @Column(name = "registration_date", length = 45)
	    private String registrationDate;

	    @Column(name = "is_approved_by_block")
	    private Integer isApprovedByBlock;

	    @Column(name = "is_approved_by_district")
	    private Integer isApprovedByDistrict;

	    @Column(name = "is_approved_by_state")
	    private Integer isApprovedByState;

	    @Column(name = "approved_by_block_date")
	    private Timestamp approvedByBlockDate;

	    @Column(name = "approved_by_district_date")
	    private Timestamp approvedByDistrictDate;

	    @Column(name = "approved_by_state_date")
	    private Timestamp approvedByStateDate;

	    @Column(name = "approved_by_block_user_id", length = 45)
	    private String approvedByBlockUserId;

	    @Column(name = "approved_by_district_user_id", length = 45)
	    private String approvedByDistrictUserId;

	    @Column(name = "approved_by_state_user_id", length = 45)
	    private String approvedByStateUserId;

	    @Column(name = "created_date", length = 45)
	    private Timestamp createdDate;

	    @Column(name = "created_by", length = 45)
	    private String createdBy;

	    /*@Column(name = "modified_date")
	    private LocalDateTime modifiedDate;*/
	    
	    @Column(name = "modified_date")
	    private Timestamp modifiedDate;

	    @Column(name = "modified_by", length = 45)
	    private String modifiedBy;

	    @Column(name = "fy_id")
	    private Integer fyId;

	    @Column(name = "flag_1", length = 45)
	    private String flag1;

	    @Column(name = "flag_2", length = 45)
	    private String flag2;

	    @Column(name = "flag_3", length = 45)
	    private String flag3;
	    
	    @Column(name = "remark_by_state", length = 255)
	    private String remarkByState;

	    @Column(name = "remark_by_district", length = 255)
	    private String remarkByDistrict;

	    @Column(name = "remark_by_block", length = 255)
	    private String remarkByBlock;

	    @Column(name = "gst_no", length = 15)
	    private String gstNo;

	    @Column(name = "pan_no", length = 10)
	    private String panNo;

	    
	    // Getters and Setters

	    public String getRemarkByState() {
			return remarkByState;
		}

		public void setRemarkByState(String remarkByState) {
			this.remarkByState = remarkByState;
		}

		public String getRemarkByDistrict() {
			return remarkByDistrict;
		}

		public void setRemarkByDistrict(String remarkByDistrict) {
			this.remarkByDistrict = remarkByDistrict;
		}

		public String getRemarkByBlock() {
			return remarkByBlock;
		}

		public void setRemarkByBlock(String remarkByBlock) {
			this.remarkByBlock = remarkByBlock;
		}

		public Integer getId() {
	        return id;
	    }

	    public void setId(Integer id) {
	        this.id = id;
	    }

	    public String getShgGroupCode() {
	        return shgGroupCode;
	    }

	    public void setShgGroupCode(String shgGroupCode) {
	        this.shgGroupCode = shgGroupCode;
	    }

	    public String getShgGroupName() {
	        return shgGroupName;
	    }

	    public void setShgGroupName(String shgGroupName) {
	        this.shgGroupName = shgGroupName;
	    }

	    public String getMobileNo() {
	        return mobileNo;
	    }

	    public void setMobileNo(String mobileNo) {
	        this.mobileNo = mobileNo;
	    }

	    public String getAltMobileNo() {
	        return altMobileNo;
	    }

	    public void setAltMobileNo(String altMobileNo) {
	        this.altMobileNo = altMobileNo;
	    }

	    public String getMobileHolderName() {
	        return mobileHolderName;
	    }

	    public void setMobileHolderName(String mobileHolderName) {
	        this.mobileHolderName = mobileHolderName;
	    }

	    public String getMobileHolderDesignation() {
	        return mobileHolderDesignation;
	    }

	    public void setMobileHolderDesignation(String mobileHolderDesignation) {
	        this.mobileHolderDesignation = mobileHolderDesignation;
	    }

	    public Boolean getIsWorkWithSrlmonwheels() {
	        return isWorkWithSrlmonwheels;
	    }

	    public void setIsWorkWithSrlmonwheels(Boolean isWorkWithSrlmonwheels) {
	        this.isWorkWithSrlmonwheels = isWorkWithSrlmonwheels;
	    }

	    public Integer getBankId() {
	        return bankId;
	    }

	    public void setBankId(Integer bankId) {
	        this.bankId = bankId;
	    }

	    public Integer getStateId() {
	        return stateId;
	    }

	    public void setStateId(Integer stateId) {
	        this.stateId = stateId;
	    }

	    public Integer getDistrictId() {
	        return districtId;
	    }

	    public void setDistrictId(Integer districtId) {
	        this.districtId = districtId;
	    }

	    public Integer getBlockId() {
	        return blockId;
	    }

	    public void setBlockId(Integer blockId) {
	        this.blockId = blockId;
	    }

	    public String getRegistrationDate() {
	        return registrationDate;
	    }

	    public void setRegistrationDate(String registrationDate) {
	        this.registrationDate = registrationDate;
	    }

	    public Integer getIsApprovedByBlock() {
	        return isApprovedByBlock;
	    }

	    public void setIsApprovedByBlock(Integer isApprovedByBlock) {
	        this.isApprovedByBlock = isApprovedByBlock;
	    }

	    public Integer getIsApprovedByDistrict() {
	        return isApprovedByDistrict;
	    }

	    public void setIsApprovedByDistrict(Integer isApprovedByDistrict) {
	        this.isApprovedByDistrict = isApprovedByDistrict;
	    }

	    public Integer getIsApprovedByState() {
	        return isApprovedByState;
	    }

	    public void setIsApprovedByState(Integer isApprovedByState) {
	        this.isApprovedByState = isApprovedByState;
	    }



	    public Timestamp getApprovedByBlockDate() {
			return approvedByBlockDate;
		}

		public void setApprovedByBlockDate(Timestamp approvedByBlockDate) {
			this.approvedByBlockDate = approvedByBlockDate;
		}

		public Timestamp getApprovedByDistrictDate() {
			return approvedByDistrictDate;
		}

		public void setApprovedByDistrictDate(Timestamp approvedByDistrictDate) {
			this.approvedByDistrictDate = approvedByDistrictDate;
		}

		public Timestamp getApprovedByStateDate() {
			return approvedByStateDate;
		}

		public void setApprovedByStateDate(Timestamp approvedByStateDate) {
			this.approvedByStateDate = approvedByStateDate;
		}

		public String getApprovedByBlockUserId() {
	        return approvedByBlockUserId;
	    }

	    public void setApprovedByBlockUserId(String approvedByBlockUserId) {
	        this.approvedByBlockUserId = approvedByBlockUserId;
	    }

	    public String getApprovedByDistrictUserId() {
	        return approvedByDistrictUserId;
	    }

	    public void setApprovedByDistrictUserId(String approvedByDistrictUserId) {
	        this.approvedByDistrictUserId = approvedByDistrictUserId;
	    }

	    public String getApprovedByStateUserId() {
	        return approvedByStateUserId;
	    }

	    public void setApprovedByStateUserId(String approvedByStateUserId) {
	        this.approvedByStateUserId = approvedByStateUserId;
	    }

	    public Timestamp getCreatedDate() {
			return createdDate;
		}

		public void setCreatedDate(Timestamp createdDate) {
			this.createdDate = createdDate;
		}

		public String getCreatedBy() {
	        return createdBy;
	    }

	    public void setCreatedBy(String createdBy) {
	        this.createdBy = createdBy;
	    }

	    public Timestamp getModifiedDate() {
	        return modifiedDate;
	    }

	    public void setModifiedDate(Timestamp modifiedDate) {
	        this.modifiedDate = modifiedDate;
	    }

	    public String getModifiedBy() {
	        return modifiedBy;
	    }

	    public void setModifiedBy(String modifiedBy) {
	        this.modifiedBy = modifiedBy;
	    }

	    public Integer getFyId() {
	        return fyId;
	    }

	    public void setFyId(Integer fyId) {
	        this.fyId = fyId;
	    }

	    public String getFlag1() {
	        return flag1;
	    }

	    public void setFlag1(String flag1) {
	        this.flag1 = flag1;
	    }

	    public String getFlag2() {
	        return flag2;
	    }

	    public void setFlag2(String flag2) {
	        this.flag2 = flag2;
	    }

	    public String getFlag3() {
	        return flag3;
	    }

	    public void setFlag3(String flag3) {
	        this.flag3 = flag3;
	    }

	public String getGstNo() {
		return gstNo;
	}

	public void setGstNo(String gstNo) {
		this.gstNo = gstNo;
	}

	public String getPanNo() {
		return panNo;
	}

	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}
	}

