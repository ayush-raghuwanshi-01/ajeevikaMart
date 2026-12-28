package com.mapit.sup.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="report_general_counts")
public class DashBoardMatrixReport implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name="id")
	private Long id;
	
	@Column(name="last_update_date")
	private Date lastUpdateDate;
	
	@Column(name="state_demography_id")
	private Long stateDemographyId;
	
	@Column(name="state")
	private String state;
	
	@Column(name="district_demography_id")
	private Long  districtDemographyId;
	
	@Column(name="district")
	private String  district;

	
	@Column(name="block_demography_id")
	private Long blockDemographyId;
	
	@Column(name="block")
	private String block;
	
	@Column(name="localbody_demography_id")
	private Long localbodyDemographyId;
	
	@Column(name="localbody")
	private String localbody;
	
	@Column(name="educationblock_demography_id")
	private Long educationblockDemographyId;
	
	@Column(name="educationblock")
	private String educationblock;
	
	@Column(name="is_urban")
	private Long isUrban;
	
	@Column(name="srlm_total_shg")
	private Long srlmTotalShg;
	
	@Column(name="srlm_approved_shg")
	private Long srlmApprovedShg;
	
	@Column(name="srlm_is_interested_for_stiching")
	private Long srlmIsInterestedForStiching;
	
	@Column(name="srlm_stiching_capacity")
	private Long srlmStichingCapacity;
	
	@Column(name="wcd_total_shg")
	private Long wcdTotalShg;
	
	@Column(name="wcd_approved_shg")
	private Long wcdApprovedShg;
	
	@Column(name="wcd_is_interested_for_stiching")
	private Long wcdIsInterestedForStiching;
	
	@Column(name="wcd_stiching_capacity")
	private Long wcdStichingCapacity;
	
	@Column(name="sulm_total_shg")
	private Long sulmTotalShg;
	
	@Column(name="sulm_approved_shg")
	private Long sulmApprovedShg;
	
	@Column(name="sulm_is_interested_for_stiching")
	private Long sulmIsInterestedForStiching;
	
	@Column(name="sulm_stiching_capacity")
	private Long sulmStichingCapacity;
	
	@Column(name="school_total")
	private Long schoolTotal;
	
	@Column(name="school_data_finalized")
	private Long schoolDataFinalized;
	
	@Column(name="school_total_order_2020")
	private Long schoolTotalOrder2020;
	
	@Column(name="boys")
	private Long boys;
	
	@Column(name="girls")
	private Long girls;
	/**Order Details*/

	@Column(name="sulm_work_order_created_total")
	private Long sulm_work_order_created_total;
	
	@Column(name="sulm_work_order_created_total_qty")
	private Long sulm_work_order_created_total_qty;
	
	@Column(name="sulm_work_order_created_total_amt")
	private BigDecimal sulm_work_order_created_total_amt;
	

	@Column(name="srlm_work_order_created_total")
	private Long srlm_work_order_created_total;
	
	@Column(name="srlm_work_order_created_total_qty")
	private Long srlm_work_order_created_total_qty;
	
	@Column(name="srlm_work_order_created_total_amt")
	private BigDecimal srlm_work_order_created_total_amt;
	
	
	@Column(name="wcd_work_order_created_total")
	private Long wcd_work_order_created_total;
	
	@Column(name="wcd_work_order_created_total_qty")
	private Long wcd_work_order_created_total_qty;
	
	@Column(name="wcd_work_order_created_total_amt")
	private BigDecimal wcd_work_order_created_total_amt;
	
	private Long sulm_advance_payment_approve_total;
	private Long sulm_advance_payment_approve_total_qty;
	private BigDecimal sulm_advance_payment_approve_total_amt;
	
	
	private Long sulm_advance_payment_issued_total;
	private Long sulm_advance_payment_issued_total_qty;
	private BigDecimal sulm_advance_payment_issued_total_amt;
	

	
	private Long sulm_advance_payment_inprocess;
	private BigDecimal sulm_advance_payment_inprocess_total_amt;
	private Long sulm_advance_payment_success;
	private BigDecimal sulm_advance_payment_success_total_amt;
	private Long sulm_advance_payment_failed;
	private BigDecimal sulm_advance_payment_failed_total_amt;
	
	
	private Long sulm_intermediate_payment_approve_total;
	private Long sulm_intermediate_payment_approve_total_qty;
	private BigDecimal sulm_intermediate_payment_approve_total_amt;
	private Long sulm_intermediate_payment_issued_total;
	private Long sulm_intermediate_payment_issued_total_qty;
	private BigDecimal sulm_intermediate_payment_issued_total_amt;
	
	private Long sulm_intermediate_payment_inprocess;
	private BigDecimal sulm_intermediate_payment_inprocess_total_amt;
	private Long sulm_intermediate_payment_success;
	private BigDecimal sulm_intermediate_payment_success_total_amt;
	private Long sulm_intermediate_payment_failed;
	private BigDecimal sulm_intermediate_payment_failed_total_amt;
	

	private Long sulm_final_payment_approve_total;
	private Long sulm_final_payment_approve_total_qty;
	private BigDecimal sulm_final_payment_approve_total_amt;
	private Long sulm_final_payment_issued_total;
	private Long sulm_final_payment_issued_total_qty;
	private BigDecimal sulm_final_payment_issued_total_amt;

	private Long sulm_final_payment_inprocess;
	private BigDecimal sulm_final_payment_inprocess_total_amt;
	private Long sulm_final_payment_success;
	private BigDecimal sulm_final_payment_success_total_amt;
	private Long sulm_final_payment_failed;
	private BigDecimal sulm_final_payment_failed_total_amt;
	
	
	private Long  sulm_till_advance_payment_approve_total ;
	private Long  sulm_till_advance_payment_approve_total_qty ;
	private BigDecimal sulm_till_advance_payment_approve_total_amt;
	private Long sulm_till_advance_payment_issued_total;
	private Long sulm_till_advance_payment_issued_total_qty;
	private BigDecimal sulm_till_advance_payment_issued_total_amt;

	private Long  sulm_till_intermediate_payment_approve_total ;
	private Long  sulm_till_intermediate_payment_approve_total_qty ;
	private BigDecimal sulm_till_intermediate_payment_approve_total_amt;
	private Long sulm_till_intermediate_payment_issued_total;
	private Long sulm_till_intermediate_payment_issued_total_qty;
	private BigDecimal sulm_till_intermediate_payment_issued_total_amt;

	private Long  sulm_till_final_payment_approve_total ;
	private Long  sulm_till_final_payment_approve_total_qty ;
	private BigDecimal sulm_till_final_payment_approve_total_amt;
	private Long sulm_till_final_payment_issued_total;
	private Long sulm_till_final_payment_issued_total_qty;
	private BigDecimal sulm_till_final_payment_issued_total_amt;

	
	
	
	private Long sulm_till_advance_payment_inprocess;
	private BigDecimal sulm_till_advance_payment_inprocess_total_amt;
	private Long sulm_till_advance_payment_success;
	private BigDecimal sulm_till_advance_payment_success_total_amt;
	private Long sulm_till_advance_payment_failed;
	private BigDecimal sulm_till_advance_payment_failed_total_amt;
	private Long sulm_till_intermediate_payment_inprocess;
	private BigDecimal sulm_till_intermediate_payment_inprocess_total_amt;
	private Long sulm_till_intermediate_payment_success;
	private BigDecimal sulm_till_intermediate_payment_success_total_amt;
	private Long sulm_till_intermediate_payment_failed;
	private BigDecimal sulm_till_intermediate_payment_failed_total_amt;
	private Long sulm_till_final_payment_inprocess;
	private BigDecimal sulm_till_final_payment_inprocess_total_amt;
	private Long sulm_till_final_payment_success;
	private BigDecimal sulm_till_final_payment_success_total_amt;
	private Long sulm_till_final_payment_failed;
	private BigDecimal sulm_till_final_payment_failed_total_amt;


	private Long srlm_advance_payment_approve_total;
	private Long srlm_advance_payment_approve_total_qty;
	private BigDecimal srlm_advance_payment_approve_total_amt;
	
	
	private Long srlm_advance_payment_issued_total;
	private Long srlm_advance_payment_issued_total_qty;
	private BigDecimal srlm_advance_payment_issued_total_amt;
	

	private Long srlm_advance_payment_inprocess;
	private BigDecimal srlm_advance_payment_inprocess_total_amt;
	private Long srlm_advance_payment_success;
	private BigDecimal srlm_advance_payment_success_total_amt;
	private Long srlm_advance_payment_failed;
	private BigDecimal srlm_advance_payment_failed_total_amt;


	private Long srlm_intermediate_payment_approve_total;
	private Long srlm_intermediate_payment_approve_total_qty;
	private BigDecimal srlm_intermediate_payment_approve_total_amt;
	private Long srlm_intermediate_payment_issued_total;
	private Long srlm_intermediate_payment_issued_total_qty;
	private BigDecimal srlm_intermediate_payment_issued_total_amt;
	
	private Long srlm_intermediate_payment_inprocess;
	private BigDecimal srlm_intermediate_payment_inprocess_total_amt;
	private Long srlm_intermediate_payment_success;
	private BigDecimal srlm_intermediate_payment_success_total_amt;
	private Long srlm_intermediate_payment_failed;
	private BigDecimal srlm_intermediate_payment_failed_total_amt;
	
	private Long srlm_final_payment_approve_total;
	private Long srlm_final_payment_approve_total_qty;
	private BigDecimal srlm_final_payment_approve_total_amt;
	private Long srlm_final_payment_issued_total;
	private Long srlm_final_payment_issued_total_qty;
	private BigDecimal srlm_final_payment_issued_total_amt;
	
	private Long srlm_final_payment_inprocess;
	private BigDecimal srlm_final_payment_inprocess_total_amt;
	private Long srlm_final_payment_success;
	private BigDecimal srlm_final_payment_success_total_amt;
	private Long srlm_final_payment_failed;
	private BigDecimal srlm_final_payment_failed_total_amt;

	
	private Long  srlm_till_advance_payment_approve_total ;
	private Long  srlm_till_advance_payment_approve_total_qty ;
	private BigDecimal srlm_till_advance_payment_approve_total_amt;
	private Long srlm_till_advance_payment_issued_total;
	private Long srlm_till_advance_payment_issued_total_qty;
	private BigDecimal srlm_till_advance_payment_issued_total_amt;
	
	private Long  srlm_till_intermediate_payment_approve_total ;
	private Long  srlm_till_intermediate_payment_approve_total_qty ;
	private BigDecimal srlm_till_intermediate_payment_approve_total_amt;
	private Long srlm_till_intermediate_payment_issued_total;
	private Long srlm_till_intermediate_payment_issued_total_qty;
	private BigDecimal srlm_till_intermediate_payment_issued_total_amt;

	private Long  srlm_till_final_payment_approve_total ;
	private Long  srlm_till_final_payment_approve_total_qty ;
	private BigDecimal srlm_till_final_payment_approve_total_amt;
	private Long srlm_till_final_payment_issued_total;
	private Long srlm_till_final_payment_issued_total_qty;
	private BigDecimal srlm_till_final_payment_issued_total_amt;
	
	private Long srlm_till_advance_payment_inprocess;
	private BigDecimal srlm_till_advance_payment_inprocess_total_amt;
	private Long srlm_till_advance_payment_success;
	private BigDecimal srlm_till_advance_payment_success_total_amt;
	private Long srlm_till_advance_payment_failed;
	private BigDecimal srlm_till_advance_payment_failed_total_amt;
	private Long srlm_till_intermediate_payment_inprocess;
	private BigDecimal srlm_till_intermediate_payment_inprocess_total_amt;
	private Long srlm_till_intermediate_payment_success;
	private BigDecimal srlm_till_intermediate_payment_success_total_amt;
	private Long srlm_till_intermediate_payment_failed;
	private BigDecimal srlm_till_intermediate_payment_failed_total_amt;
	private Long srlm_till_final_payment_inprocess;
	private BigDecimal srlm_till_final_payment_inprocess_total_amt;
	private Long srlm_till_final_payment_success;
	private BigDecimal srlm_till_final_payment_success_total_amt;
	private Long srlm_till_final_payment_failed;
	private BigDecimal srlm_till_final_payment_failed_total_amt;
	
	private Long wcd_advance_payment_approve_total;
	private Long wcd_advance_payment_approve_total_qty;
	private BigDecimal wcd_advance_payment_approve_total_amt;
	

	private Long wcd_advance_payment_issued_total;
	private Long wcd_advance_payment_issued_total_qty;
	private BigDecimal wcd_advance_payment_issued_total_amt;
	
	
	private Long wcd_advance_payment_inprocess;
	private BigDecimal wcd_advance_payment_inprocess_total_amt;
	private Long wcd_advance_payment_success;
	private BigDecimal wcd_advance_payment_success_total_amt;
	private Long wcd_advance_payment_failed;
	private BigDecimal wcd_advance_payment_failed_total_amt;

	private Long wcd_intermediate_payment_approve_total;
	private Long wcd_intermediate_payment_approve_total_qty;
	private BigDecimal wcd_intermediate_payment_approve_total_amt;
	private Long wcd_intermediate_payment_issued_total;
	private Long wcd_intermediate_payment_issued_total_qty;
	private BigDecimal wcd_intermediate_payment_issued_total_amt;

	private Long wcd_intermediate_payment_inprocess;
	private BigDecimal wcd_intermediate_payment_inprocess_total_amt;
	private Long wcd_intermediate_payment_success;
	private BigDecimal wcd_intermediate_payment_success_total_amt;
	private Long wcd_intermediate_payment_failed;
	private BigDecimal wcd_intermediate_payment_failed_total_amt;
	
	private Long wcd_final_payment_approve_total;
	private Long wcd_final_payment_approve_total_qty;
	private BigDecimal wcd_final_payment_approve_total_amt;
	private Long wcd_final_payment_issued_total;
	private Long wcd_final_payment_issued_total_qty;
	private BigDecimal wcd_final_payment_issued_total_amt;

	private Long wcd_final_payment_inprocess;
	private BigDecimal wcd_final_payment_inprocess_total_amt;
	private Long wcd_final_payment_success;
	private BigDecimal wcd_final_payment_success_total_amt;
	private Long wcd_final_payment_failed;
	private BigDecimal wcd_final_payment_failed_total_amt;
	
	private Long  wcd_till_advance_payment_approve_total ;
	private Long  wcd_till_advance_payment_approve_total_qty ;
	private BigDecimal wcd_till_advance_payment_approve_total_amt;
	private Long wcd_till_advance_payment_issued_total;
	private Long wcd_till_advance_payment_issued_total_qty;
	private BigDecimal wcd_till_advance_payment_issued_total_amt;
	
	
	private Long  wcd_till_intermediate_payment_approve_total ;
	private Long  wcd_till_intermediate_payment_approve_total_qty ;
	private BigDecimal wcd_till_intermediate_payment_approve_total_amt;
	private Long wcd_till_intermediate_payment_issued_total;
	private Long wcd_till_intermediate_payment_issued_total_qty;
	private BigDecimal wcd_till_intermediate_payment_issued_total_amt;

	private Long  wcd_till_final_payment_approve_total ;
	private Long  wcd_till_final_payment_approve_total_qty ;
	private BigDecimal wcd_till_final_payment_approve_total_amt;
	private Long wcd_till_final_payment_issued_total;
	private Long wcd_till_final_payment_issued_total_qty;
	private BigDecimal wcd_till_final_payment_issued_total_amt;
	
	private Long wcd_till_advance_payment_inprocess;
	private BigDecimal wcd_till_advance_payment_inprocess_total_amt;
	private Long wcd_till_advance_payment_success;
	private BigDecimal wcd_till_advance_payment_success_total_amt;
	private Long wcd_till_advance_payment_failed;
	private BigDecimal wcd_till_advance_payment_failed_total_amt;
	private Long wcd_till_intermediate_payment_inprocess;
	private BigDecimal wcd_till_intermediate_payment_inprocess_total_amt;
	private Long wcd_till_intermediate_payment_success;
	private BigDecimal wcd_till_intermediate_payment_success_total_amt;
	private Long wcd_till_intermediate_payment_failed;
	private BigDecimal wcd_till_intermediate_payment_failed_total_amt;
	private Long wcd_till_final_payment_inprocess;
	private BigDecimal wcd_till_final_payment_inprocess_total_amt;
	private Long wcd_till_final_payment_success;
	private BigDecimal wcd_till_final_payment_success_total_amt;
	private Long wcd_till_final_payment_failed;
	private BigDecimal wcd_till_final_payment_failed_total_amt;
	
	
	private Long sulm_delivered_qty;
	private Long sulm_rejected_qty;
	private Long sulm_short_sell;
	private Long sulm_delvered_order;
	private Long sulm_partial_delvered_order;

	private Long sulm_ready_to_delivered_qty;
	private Long sulm_ready_to_rejected_qty;
	private Long sulm_stitched_qty;
	private Long sulm_delvered_stitched_order;
	private Long sulm_partial_delvered_stitched_order;
	private Long sulm_ready_to_delivered_order;
	private Long sulm_partial_ready_to_delivered_order;
	
	
	private Long srlm_delivered_qty;
	private Long srlm_rejected_qty;
	private Long srlm_short_sell;
	private Long srlm_delvered_order;
	private Long srlm_partial_delvered_order;
	
	private Long srlm_ready_to_delivered_qty;
	private Long srlm_ready_to_rejected_qty;
	private Long srlm_stitched_qty;
	private Long srlm_delvered_stitched_order;
	private Long srlm_partial_delvered_stitched_order;
	private Long srlm_ready_to_delivered_order;
	private Long srlm_partial_ready_to_delivered_order;

	
	
	private Long wcd_delivered_qty;
	private Long wcd_rejected_qty;
	private Long wcd_short_sell;
	private Long wcd_delvered_order;
	private Long wcd_partial_delvered_order;
	
	private Long wcd_ready_to_delivered_qty;
	private Long wcd_ready_to_rejected_qty;
	private Long wcd_stitched_qty;
	private Long wcd_delvered_stitched_order;
	private Long wcd_partial_delvered_stitched_order;
	private Long wcd_ready_to_delivered_order;
	private Long wcd_partial_ready_to_delivered_order;


	
	@Column(name="session_id")
	private Long sessionId;
	
	
	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getLastUpdateDate() {
		return lastUpdateDate;
	}

	public void setLastUpdateDate(Date lastUpdateDate) {
		this.lastUpdateDate = lastUpdateDate;
	}

	public Long getStateDemographyId() {
		return stateDemographyId;
	}

	public void setStateDemographyId(Long stateDemographyId) {
		this.stateDemographyId = stateDemographyId;
	}

	public Long getDistrictDemographyId() {
		return districtDemographyId;
	}

	public void setDistrictDemographyId(Long districtDemographyId) {
		this.districtDemographyId = districtDemographyId;
	}

	public Long getBlockDemographyId() {
		return blockDemographyId;
	}

	public void setBlockDemographyId(Long blockDemographyId) {
		this.blockDemographyId = blockDemographyId;
	}

	public Long getLocalbodyDemographyId() {
		return localbodyDemographyId;
	}

	public void setLocalbodyDemographyId(Long localbodyDemographyId) {
		this.localbodyDemographyId = localbodyDemographyId;
	}

	public Long getEducationblockDemographyId() {
		return educationblockDemographyId;
	}

	public void setEducationblockDemographyId(Long educationblockDemographyId) {
		this.educationblockDemographyId = educationblockDemographyId;
	}

	public Long getIsUrban() {
		return isUrban;
	}

	public void setIsUrban(Long isUrban) {
		this.isUrban = isUrban;
	}

	public Long getSrlmTotalShg() {
		return srlmTotalShg;
	}

	public void setSrlmTotalShg(Long srlmTotalShg) {
		this.srlmTotalShg = srlmTotalShg;
	}

	public Long getSrlmApprovedShg() {
		return srlmApprovedShg;
	}

	public void setSrlmApprovedShg(Long srlmApprovedShg) {
		this.srlmApprovedShg = srlmApprovedShg;
	}

	public Long getSrlmIsInterestedForStiching() {
		return srlmIsInterestedForStiching;
	}

	public void setSrlmIsInterestedForStiching(Long srlmIsInterestedForStiching) {
		this.srlmIsInterestedForStiching = srlmIsInterestedForStiching;
	}

	public Long getSulmTotalShg() {
		return sulmTotalShg;
	}

	public void setSulmTotalShg(Long sulmTotalShg) {
		this.sulmTotalShg = sulmTotalShg;
	}

	public Long getSulmApprovedShg() {
		return sulmApprovedShg;
	}

	public void setSulmApprovedShg(Long sulmApprovedShg) {
		this.sulmApprovedShg = sulmApprovedShg;
	}

	public Long getSulmIsInterestedForStiching() {
		return sulmIsInterestedForStiching;
	}

	public void setSulmIsInterestedForStiching(Long sulmIsInterestedForStiching) {
		this.sulmIsInterestedForStiching = sulmIsInterestedForStiching;
	}

	public Long getSchoolTotal() {
		return schoolTotal;
	}

	public void setSchoolTotal(Long schoolTotal) {
		this.schoolTotal = schoolTotal;
	}

	public Long getSchoolDataFinalized() {
		return schoolDataFinalized;
	}

	public void setSchoolDataFinalized(Long schoolDataFinalized) {
		this.schoolDataFinalized = schoolDataFinalized;
	}

	public Long getSchoolTotalOrder2020() {
		return schoolTotalOrder2020;
	}

	public void setSchoolTotalOrder2020(Long schoolTotalOrder2020) {
		this.schoolTotalOrder2020 = schoolTotalOrder2020;
	}

	public Long getBoys() {
		return boys;
	}

	public void setBoys(Long boys) {
		this.boys = boys;
	}

	public Long getGirls() {
		return girls;
	}

	public void setGirls(Long girls) {
		this.girls = girls;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getBlock() {
		return block;
	}

	public void setBlock(String block) {
		this.block = block;
	}

	public String getLocalbody() {
		return localbody;
	}

	public void setLocalbody(String localbody) {
		this.localbody = localbody;
	}

	public String getEducationblock() {
		return educationblock;
	}

	public void setEducationblock(String educationblock) {
		this.educationblock = educationblock;
	}

	public Long getWcdTotalShg() {
		return wcdTotalShg;
	}

	public void setWcdTotalShg(Long wcdTotalShg) {
		this.wcdTotalShg = wcdTotalShg;
	}

	public Long getWcdApprovedShg() {
		return wcdApprovedShg;
	}

	public void setWcdApprovedShg(Long wcdApprovedShg) {
		this.wcdApprovedShg = wcdApprovedShg;
	}

	public Long getWcdIsInterestedForStiching() {
		return wcdIsInterestedForStiching;
	}

	public void setWcdIsInterestedForStiching(Long wcdIsInterestedForStiching) {
		this.wcdIsInterestedForStiching = wcdIsInterestedForStiching;
	}

	public Long getSulm_work_order_created_total() {
		return sulm_work_order_created_total;
	}

	public void setSulm_work_order_created_total(Long sulm_work_order_created_total) {
		this.sulm_work_order_created_total = sulm_work_order_created_total;
	}

	public Long getSulm_work_order_created_total_qty() {
		return sulm_work_order_created_total_qty;
	}

	public void setSulm_work_order_created_total_qty(Long sulm_work_order_created_total_qty) {
		this.sulm_work_order_created_total_qty = sulm_work_order_created_total_qty;
	}

	public BigDecimal getSulm_work_order_created_total_amt() {
		return sulm_work_order_created_total_amt;
	}

	public void setSulm_work_order_created_total_amt(BigDecimal sulm_work_order_created_total_amt) {
		this.sulm_work_order_created_total_amt = sulm_work_order_created_total_amt;
	}

	public Long getSrlm_work_order_created_total() {
		return srlm_work_order_created_total;
	}

	public void setSrlm_work_order_created_total(Long srlm_work_order_created_total) {
		this.srlm_work_order_created_total = srlm_work_order_created_total;
	}

	public Long getSrlm_work_order_created_total_qty() {
		return srlm_work_order_created_total_qty;
	}

	public void setSrlm_work_order_created_total_qty(Long srlm_work_order_created_total_qty) {
		this.srlm_work_order_created_total_qty = srlm_work_order_created_total_qty;
	}

	public BigDecimal getSrlm_work_order_created_total_amt() {
		return srlm_work_order_created_total_amt;
	}

	public void setSrlm_work_order_created_total_amt(BigDecimal srlm_work_order_created_total_amt) {
		this.srlm_work_order_created_total_amt = srlm_work_order_created_total_amt;
	}

	public Long getWcd_work_order_created_total() {
		return wcd_work_order_created_total;
	}

	public void setWcd_work_order_created_total(Long wcd_work_order_created_total) {
		this.wcd_work_order_created_total = wcd_work_order_created_total;
	}

	public Long getWcd_work_order_created_total_qty() {
		return wcd_work_order_created_total_qty;
	}

	public void setWcd_work_order_created_total_qty(Long wcd_work_order_created_total_qty) {
		this.wcd_work_order_created_total_qty = wcd_work_order_created_total_qty;
	}

	public BigDecimal getWcd_work_order_created_total_amt() {
		return wcd_work_order_created_total_amt;
	}

	public void setWcd_work_order_created_total_amt(BigDecimal wcd_work_order_created_total_amt) {
		this.wcd_work_order_created_total_amt = wcd_work_order_created_total_amt;
	}

	public Long getSulm_advance_payment_approve_total() {
		return sulm_advance_payment_approve_total;
	}

	public void setSulm_advance_payment_approve_total(Long sulm_advance_payment_approve_total) {
		this.sulm_advance_payment_approve_total = sulm_advance_payment_approve_total;
	}

	public Long getSulm_advance_payment_approve_total_qty() {
		return sulm_advance_payment_approve_total_qty;
	}

	public void setSulm_advance_payment_approve_total_qty(Long sulm_advance_payment_approve_total_qty) {
		this.sulm_advance_payment_approve_total_qty = sulm_advance_payment_approve_total_qty;
	}

	public Long getSulm_advance_payment_issued_total() {
		return sulm_advance_payment_issued_total;
	}

	public void setSulm_advance_payment_issued_total(Long sulm_advance_payment_issued_total) {
		this.sulm_advance_payment_issued_total = sulm_advance_payment_issued_total;
	}

	public Long getSulm_advance_payment_issued_total_qty() {
		return sulm_advance_payment_issued_total_qty;
	}

	public void setSulm_advance_payment_issued_total_qty(Long sulm_advance_payment_issued_total_qty) {
		this.sulm_advance_payment_issued_total_qty = sulm_advance_payment_issued_total_qty;
	}

	public Long getSulm_advance_payment_inprocess() {
		return sulm_advance_payment_inprocess;
	}

	public void setSulm_advance_payment_inprocess(Long sulm_advance_payment_inprocess) {
		this.sulm_advance_payment_inprocess = sulm_advance_payment_inprocess;
	}

	

	public Long getSulm_advance_payment_success() {
		return sulm_advance_payment_success;
	}

	public void setSulm_advance_payment_success(Long sulm_advance_payment_success) {
		this.sulm_advance_payment_success = sulm_advance_payment_success;
	}

	public BigDecimal getSulm_advance_payment_success_total_amt() {
		return sulm_advance_payment_success_total_amt;
	}

	public void setSulm_advance_payment_success_total_amt(BigDecimal sulm_advance_payment_success_total_amt) {
		this.sulm_advance_payment_success_total_amt = sulm_advance_payment_success_total_amt;
	}

	public Long getSulm_advance_payment_failed() {
		return sulm_advance_payment_failed;
	}

	public void setSulm_advance_payment_failed(Long sulm_advance_payment_failed) {
		this.sulm_advance_payment_failed = sulm_advance_payment_failed;
	}

	public BigDecimal getSulm_advance_payment_failed_total_amt() {
		return sulm_advance_payment_failed_total_amt;
	}

	public void setSulm_advance_payment_failed_total_amt(BigDecimal sulm_advance_payment_failed_total_amt) {
		this.sulm_advance_payment_failed_total_amt = sulm_advance_payment_failed_total_amt;
	}

	public Long getSrlm_advance_payment_approve_total() {
		return srlm_advance_payment_approve_total;
	}

	public void setSrlm_advance_payment_approve_total(Long srlm_advance_payment_approve_total) {
		this.srlm_advance_payment_approve_total = srlm_advance_payment_approve_total;
	}

	public Long getSrlm_advance_payment_approve_total_qty() {
		return srlm_advance_payment_approve_total_qty;
	}

	public void setSrlm_advance_payment_approve_total_qty(Long srlm_advance_payment_approve_total_qty) {
		this.srlm_advance_payment_approve_total_qty = srlm_advance_payment_approve_total_qty;
	}

	public Long getSrlm_advance_payment_issued_total() {
		return srlm_advance_payment_issued_total;
	}

	public void setSrlm_advance_payment_issued_total(Long srlm_advance_payment_issued_total) {
		this.srlm_advance_payment_issued_total = srlm_advance_payment_issued_total;
	}

	public Long getSrlm_advance_payment_issued_total_qty() {
		return srlm_advance_payment_issued_total_qty;
	}

	public void setSrlm_advance_payment_issued_total_qty(Long srlm_advance_payment_issued_total_qty) {
		this.srlm_advance_payment_issued_total_qty = srlm_advance_payment_issued_total_qty;
	}

	public Long getSrlm_advance_payment_inprocess() {
		return srlm_advance_payment_inprocess;
	}

	public void setSrlm_advance_payment_inprocess(Long srlm_advance_payment_inprocess) {
		this.srlm_advance_payment_inprocess = srlm_advance_payment_inprocess;
	}

	

	public Long getSrlm_advance_payment_success() {
		return srlm_advance_payment_success;
	}

	public void setSrlm_advance_payment_success(Long srlm_advance_payment_success) {
		this.srlm_advance_payment_success = srlm_advance_payment_success;
	}

	public BigDecimal getSrlm_advance_payment_success_total_amt() {
		return srlm_advance_payment_success_total_amt;
	}

	public void setSrlm_advance_payment_success_total_amt(BigDecimal srlm_advance_payment_success_total_amt) {
		this.srlm_advance_payment_success_total_amt = srlm_advance_payment_success_total_amt;
	}

	public Long getSrlm_advance_payment_failed() {
		return srlm_advance_payment_failed;
	}

	public void setSrlm_advance_payment_failed(Long srlm_advance_payment_failed) {
		this.srlm_advance_payment_failed = srlm_advance_payment_failed;
	}

	public BigDecimal getSrlm_advance_payment_failed_total_amt() {
		return srlm_advance_payment_failed_total_amt;
	}

	public void setSrlm_advance_payment_failed_total_amt(BigDecimal srlm_advance_payment_failed_total_amt) {
		this.srlm_advance_payment_failed_total_amt = srlm_advance_payment_failed_total_amt;
	}

	public Long getWcd_advance_payment_approve_total() {
		return wcd_advance_payment_approve_total;
	}

	public void setWcd_advance_payment_approve_total(Long wcd_advance_payment_approve_total) {
		this.wcd_advance_payment_approve_total = wcd_advance_payment_approve_total;
	}

	public Long getWcd_advance_payment_approve_total_qty() {
		return wcd_advance_payment_approve_total_qty;
	}

	public void setWcd_advance_payment_approve_total_qty(Long wcd_advance_payment_approve_total_qty) {
		this.wcd_advance_payment_approve_total_qty = wcd_advance_payment_approve_total_qty;
	}

	public Long getWcd_advance_payment_issued_total() {
		return wcd_advance_payment_issued_total;
	}

	public void setWcd_advance_payment_issued_total(Long wcd_advance_payment_issued_total) {
		this.wcd_advance_payment_issued_total = wcd_advance_payment_issued_total;
	}

	public Long getWcd_advance_payment_issued_total_qty() {
		return wcd_advance_payment_issued_total_qty;
	}

	public void setWcd_advance_payment_issued_total_qty(Long wcd_advance_payment_issued_total_qty) {
		this.wcd_advance_payment_issued_total_qty = wcd_advance_payment_issued_total_qty;
	}

	public Long getWcd_advance_payment_inprocess() {
		return wcd_advance_payment_inprocess;
	}

	public void setWcd_advance_payment_inprocess(Long wcd_advance_payment_inprocess) {
		this.wcd_advance_payment_inprocess = wcd_advance_payment_inprocess;
	}

	

	public Long getWcd_advance_payment_success() {
		return wcd_advance_payment_success;
	}

	public void setWcd_advance_payment_success(Long wcd_advance_payment_success) {
		this.wcd_advance_payment_success = wcd_advance_payment_success;
	}

	public BigDecimal getWcd_advance_payment_success_total_amt() {
		return wcd_advance_payment_success_total_amt;
	}

	public void setWcd_advance_payment_success_total_amt(BigDecimal wcd_advance_payment_success_total_amt) {
		this.wcd_advance_payment_success_total_amt = wcd_advance_payment_success_total_amt;
	}

	public Long getWcd_advance_payment_failed() {
		return wcd_advance_payment_failed;
	}

	public void setWcd_advance_payment_failed(Long wcd_advance_payment_failed) {
		this.wcd_advance_payment_failed = wcd_advance_payment_failed;
	}

	public BigDecimal getWcd_advance_payment_failed_total_amt() {
		return wcd_advance_payment_failed_total_amt;
	}

	public void setWcd_advance_payment_failed_total_amt(BigDecimal wcd_advance_payment_failed_total_amt) {
		this.wcd_advance_payment_failed_total_amt = wcd_advance_payment_failed_total_amt;
	}

	public BigDecimal getSulm_advance_payment_approve_total_amt() {
		return sulm_advance_payment_approve_total_amt;
	}

	public void setSulm_advance_payment_approve_total_amt(BigDecimal sulm_advance_payment_approve_total_amt) {
		this.sulm_advance_payment_approve_total_amt = sulm_advance_payment_approve_total_amt;
	}

	public BigDecimal getSulm_advance_payment_issued_total_amt() {
		return sulm_advance_payment_issued_total_amt;
	}

	public void setSulm_advance_payment_issued_total_amt(BigDecimal sulm_advance_payment_issued_total_amt) {
		this.sulm_advance_payment_issued_total_amt = sulm_advance_payment_issued_total_amt;
	}


	public BigDecimal getSrlm_advance_payment_approve_total_amt() {
		return srlm_advance_payment_approve_total_amt;
	}

	public void setSrlm_advance_payment_approve_total_amt(BigDecimal srlm_advance_payment_approve_total_amt) {
		this.srlm_advance_payment_approve_total_amt = srlm_advance_payment_approve_total_amt;
	}


	public BigDecimal getSrlm_advance_payment_issued_total_amt() {
		return srlm_advance_payment_issued_total_amt;
	}

	public void setSrlm_advance_payment_issued_total_amt(BigDecimal srlm_advance_payment_issued_total_amt) {
		this.srlm_advance_payment_issued_total_amt = srlm_advance_payment_issued_total_amt;
	}

	public BigDecimal getWcd_advance_payment_approve_total_amt() {
		return wcd_advance_payment_approve_total_amt;
	}

	public void setWcd_advance_payment_approve_total_amt(BigDecimal wcd_advance_payment_approve_total_amt) {
		this.wcd_advance_payment_approve_total_amt = wcd_advance_payment_approve_total_amt;
	}


	public BigDecimal getWcd_advance_payment_issued_total_amt() {
		return wcd_advance_payment_issued_total_amt;
	}

	public void setWcd_advance_payment_issued_total_amt(BigDecimal wcd_advance_payment_issued_total_amt) {
		this.wcd_advance_payment_issued_total_amt = wcd_advance_payment_issued_total_amt;
	}


	public BigDecimal getSrlm_advance_payment_inprocess_total_amt() {
		return srlm_advance_payment_inprocess_total_amt;
	}

	public void setSrlm_advance_payment_inprocess_total_amt(BigDecimal srlm_advance_payment_inprocess_total_amt) {
		this.srlm_advance_payment_inprocess_total_amt = srlm_advance_payment_inprocess_total_amt;
	}

	public BigDecimal getSulm_advance_payment_inprocess_total_amt() {
		return sulm_advance_payment_inprocess_total_amt;
	}

	public void setSulm_advance_payment_inprocess_total_amt(BigDecimal sulm_advance_payment_inprocess_total_amt) {
		this.sulm_advance_payment_inprocess_total_amt = sulm_advance_payment_inprocess_total_amt;
	}

	public BigDecimal getWcd_advance_payment_inprocess_total_amt() {
		return wcd_advance_payment_inprocess_total_amt;
	}

	public void setWcd_advance_payment_inprocess_total_amt(BigDecimal wcd_advance_payment_inprocess_total_amt) {
		this.wcd_advance_payment_inprocess_total_amt = wcd_advance_payment_inprocess_total_amt;
	}

	public Long getSrlmStichingCapacity() {
		return srlmStichingCapacity;
	}

	public void setSrlmStichingCapacity(Long srlmStichingCapacity) {
		this.srlmStichingCapacity = srlmStichingCapacity;
	}

	public Long getWcdStichingCapacity() {
		return wcdStichingCapacity;
	}

	public void setWcdStichingCapacity(Long wcdStichingCapacity) {
		this.wcdStichingCapacity = wcdStichingCapacity;
	}

	public Long getSulmStichingCapacity() {
		return sulmStichingCapacity;
	}

	public void setSulmStichingCapacity(Long sulmStichingCapacity) {
		this.sulmStichingCapacity = sulmStichingCapacity;
	}

	public Long getSulm_intermediate_payment_inprocess() {
		return sulm_intermediate_payment_inprocess;
	}

	public void setSulm_intermediate_payment_inprocess(Long sulm_intermediate_payment_inprocess) {
		this.sulm_intermediate_payment_inprocess = sulm_intermediate_payment_inprocess;
	}

	public BigDecimal getSulm_intermediate_payment_inprocess_total_amt() {
		return sulm_intermediate_payment_inprocess_total_amt;
	}

	public void setSulm_intermediate_payment_inprocess_total_amt(BigDecimal sulm_intermediate_payment_inprocess_total_amt) {
		this.sulm_intermediate_payment_inprocess_total_amt = sulm_intermediate_payment_inprocess_total_amt;
	}

	public Long getSulm_intermediate_payment_success() {
		return sulm_intermediate_payment_success;
	}

	public void setSulm_intermediate_payment_success(Long sulm_intermediate_payment_success) {
		this.sulm_intermediate_payment_success = sulm_intermediate_payment_success;
	}

	public BigDecimal getSulm_intermediate_payment_success_total_amt() {
		return sulm_intermediate_payment_success_total_amt;
	}

	public void setSulm_intermediate_payment_success_total_amt(BigDecimal sulm_intermediate_payment_success_total_amt) {
		this.sulm_intermediate_payment_success_total_amt = sulm_intermediate_payment_success_total_amt;
	}

	public Long getSulm_intermediate_payment_failed() {
		return sulm_intermediate_payment_failed;
	}

	public void setSulm_intermediate_payment_failed(Long sulm_intermediate_payment_failed) {
		this.sulm_intermediate_payment_failed = sulm_intermediate_payment_failed;
	}

	public BigDecimal getSulm_intermediate_payment_failed_total_amt() {
		return sulm_intermediate_payment_failed_total_amt;
	}

	public void setSulm_intermediate_payment_failed_total_amt(BigDecimal sulm_intermediate_payment_failed_total_amt) {
		this.sulm_intermediate_payment_failed_total_amt = sulm_intermediate_payment_failed_total_amt;
	}

	public Long getSulm_final_payment_inprocess() {
		return sulm_final_payment_inprocess;
	}

	public void setSulm_final_payment_inprocess(Long sulm_final_payment_inprocess) {
		this.sulm_final_payment_inprocess = sulm_final_payment_inprocess;
	}

	public BigDecimal getSulm_final_payment_inprocess_total_amt() {
		return sulm_final_payment_inprocess_total_amt;
	}

	public void setSulm_final_payment_inprocess_total_amt(BigDecimal sulm_final_payment_inprocess_total_amt) {
		this.sulm_final_payment_inprocess_total_amt = sulm_final_payment_inprocess_total_amt;
	}

	public Long getSulm_final_payment_success() {
		return sulm_final_payment_success;
	}

	public void setSulm_final_payment_success(Long sulm_final_payment_success) {
		this.sulm_final_payment_success = sulm_final_payment_success;
	}

	public BigDecimal getSulm_final_payment_success_total_amt() {
		return sulm_final_payment_success_total_amt;
	}

	public void setSulm_final_payment_success_total_amt(BigDecimal sulm_final_payment_success_total_amt) {
		this.sulm_final_payment_success_total_amt = sulm_final_payment_success_total_amt;
	}

	public Long getSulm_final_payment_failed() {
		return sulm_final_payment_failed;
	}

	public void setSulm_final_payment_failed(Long sulm_final_payment_failed) {
		this.sulm_final_payment_failed = sulm_final_payment_failed;
	}

	public BigDecimal getSulm_final_payment_failed_total_amt() {
		return sulm_final_payment_failed_total_amt;
	}

	public void setSulm_final_payment_failed_total_amt(BigDecimal sulm_final_payment_failed_total_amt) {
		this.sulm_final_payment_failed_total_amt = sulm_final_payment_failed_total_amt;
	}

	public Long getSrlm_intermediate_payment_inprocess() {
		return srlm_intermediate_payment_inprocess;
	}

	public void setSrlm_intermediate_payment_inprocess(Long srlm_intermediate_payment_inprocess) {
		this.srlm_intermediate_payment_inprocess = srlm_intermediate_payment_inprocess;
	}

	public BigDecimal getSrlm_intermediate_payment_inprocess_total_amt() {
		return srlm_intermediate_payment_inprocess_total_amt;
	}

	public void setSrlm_intermediate_payment_inprocess_total_amt(BigDecimal srlm_intermediate_payment_inprocess_total_amt) {
		this.srlm_intermediate_payment_inprocess_total_amt = srlm_intermediate_payment_inprocess_total_amt;
	}

	public Long getSrlm_intermediate_payment_success() {
		return srlm_intermediate_payment_success;
	}

	public void setSrlm_intermediate_payment_success(Long srlm_intermediate_payment_success) {
		this.srlm_intermediate_payment_success = srlm_intermediate_payment_success;
	}

	public BigDecimal getSrlm_intermediate_payment_success_total_amt() {
		return srlm_intermediate_payment_success_total_amt;
	}

	public void setSrlm_intermediate_payment_success_total_amt(BigDecimal srlm_intermediate_payment_success_total_amt) {
		this.srlm_intermediate_payment_success_total_amt = srlm_intermediate_payment_success_total_amt;
	}

	public Long getSrlm_intermediate_payment_failed() {
		return srlm_intermediate_payment_failed;
	}

	public void setSrlm_intermediate_payment_failed(Long srlm_intermediate_payment_failed) {
		this.srlm_intermediate_payment_failed = srlm_intermediate_payment_failed;
	}

	public BigDecimal getSrlm_intermediate_payment_failed_total_amt() {
		return srlm_intermediate_payment_failed_total_amt;
	}

	public void setSrlm_intermediate_payment_failed_total_amt(BigDecimal srlm_intermediate_payment_failed_total_amt) {
		this.srlm_intermediate_payment_failed_total_amt = srlm_intermediate_payment_failed_total_amt;
	}

	public Long getSrlm_final_payment_inprocess() {
		return srlm_final_payment_inprocess;
	}

	public void setSrlm_final_payment_inprocess(Long srlm_final_payment_inprocess) {
		this.srlm_final_payment_inprocess = srlm_final_payment_inprocess;
	}

	public BigDecimal getSrlm_final_payment_inprocess_total_amt() {
		return srlm_final_payment_inprocess_total_amt;
	}

	public void setSrlm_final_payment_inprocess_total_amt(BigDecimal srlm_final_payment_inprocess_total_amt) {
		this.srlm_final_payment_inprocess_total_amt = srlm_final_payment_inprocess_total_amt;
	}

	public Long getSrlm_final_payment_success() {
		return srlm_final_payment_success;
	}

	public void setSrlm_final_payment_success(Long srlm_final_payment_success) {
		this.srlm_final_payment_success = srlm_final_payment_success;
	}

	public BigDecimal getSrlm_final_payment_success_total_amt() {
		return srlm_final_payment_success_total_amt;
	}

	public void setSrlm_final_payment_success_total_amt(BigDecimal srlm_final_payment_success_total_amt) {
		this.srlm_final_payment_success_total_amt = srlm_final_payment_success_total_amt;
	}

	public Long getSrlm_final_payment_failed() {
		return srlm_final_payment_failed;
	}

	public void setSrlm_final_payment_failed(Long srlm_final_payment_failed) {
		this.srlm_final_payment_failed = srlm_final_payment_failed;
	}

	public BigDecimal getSrlm_final_payment_failed_total_amt() {
		return srlm_final_payment_failed_total_amt;
	}

	public void setSrlm_final_payment_failed_total_amt(BigDecimal srlm_final_payment_failed_total_amt) {
		this.srlm_final_payment_failed_total_amt = srlm_final_payment_failed_total_amt;
	}

	public Long getWcd_intermediate_payment_inprocess() {
		return wcd_intermediate_payment_inprocess;
	}

	public void setWcd_intermediate_payment_inprocess(Long wcd_intermediate_payment_inprocess) {
		this.wcd_intermediate_payment_inprocess = wcd_intermediate_payment_inprocess;
	}

	public BigDecimal getWcd_intermediate_payment_inprocess_total_amt() {
		return wcd_intermediate_payment_inprocess_total_amt;
	}

	public void setWcd_intermediate_payment_inprocess_total_amt(BigDecimal wcd_intermediate_payment_inprocess_total_amt) {
		this.wcd_intermediate_payment_inprocess_total_amt = wcd_intermediate_payment_inprocess_total_amt;
	}

	public Long getWcd_intermediate_payment_success() {
		return wcd_intermediate_payment_success;
	}

	public void setWcd_intermediate_payment_success(Long wcd_intermediate_payment_success) {
		this.wcd_intermediate_payment_success = wcd_intermediate_payment_success;
	}

	public BigDecimal getWcd_intermediate_payment_success_total_amt() {
		return wcd_intermediate_payment_success_total_amt;
	}

	public void setWcd_intermediate_payment_success_total_amt(BigDecimal wcd_intermediate_payment_success_total_amt) {
		this.wcd_intermediate_payment_success_total_amt = wcd_intermediate_payment_success_total_amt;
	}

	public Long getWcd_intermediate_payment_failed() {
		return wcd_intermediate_payment_failed;
	}

	public void setWcd_intermediate_payment_failed(Long wcd_intermediate_payment_failed) {
		this.wcd_intermediate_payment_failed = wcd_intermediate_payment_failed;
	}

	public BigDecimal getWcd_intermediate_payment_failed_total_amt() {
		return wcd_intermediate_payment_failed_total_amt;
	}

	public void setWcd_intermediate_payment_failed_total_amt(BigDecimal wcd_intermediate_payment_failed_total_amt) {
		this.wcd_intermediate_payment_failed_total_amt = wcd_intermediate_payment_failed_total_amt;
	}

	public Long getWcd_final_payment_inprocess() {
		return wcd_final_payment_inprocess;
	}

	public void setWcd_final_payment_inprocess(Long wcd_final_payment_inprocess) {
		this.wcd_final_payment_inprocess = wcd_final_payment_inprocess;
	}

	public BigDecimal getWcd_final_payment_inprocess_total_amt() {
		return wcd_final_payment_inprocess_total_amt;
	}

	public void setWcd_final_payment_inprocess_total_amt(BigDecimal wcd_final_payment_inprocess_total_amt) {
		this.wcd_final_payment_inprocess_total_amt = wcd_final_payment_inprocess_total_amt;
	}

	public Long getWcd_final_payment_success() {
		return wcd_final_payment_success;
	}

	public void setWcd_final_payment_success(Long wcd_final_payment_success) {
		this.wcd_final_payment_success = wcd_final_payment_success;
	}

	public BigDecimal getWcd_final_payment_success_total_amt() {
		return wcd_final_payment_success_total_amt;
	}

	public void setWcd_final_payment_success_total_amt(BigDecimal wcd_final_payment_success_total_amt) {
		this.wcd_final_payment_success_total_amt = wcd_final_payment_success_total_amt;
	}

	public Long getWcd_final_payment_failed() {
		return wcd_final_payment_failed;
	}

	public void setWcd_final_payment_failed(Long wcd_final_payment_failed) {
		this.wcd_final_payment_failed = wcd_final_payment_failed;
	}

	public BigDecimal getWcd_final_payment_failed_total_amt() {
		return wcd_final_payment_failed_total_amt;
	}

	public void setWcd_final_payment_failed_total_amt(BigDecimal wcd_final_payment_failed_total_amt) {
		this.wcd_final_payment_failed_total_amt = wcd_final_payment_failed_total_amt;
	}

	public Long getSulm_till_advance_payment_approve_total() {
		return sulm_till_advance_payment_approve_total;
	}

	public void setSulm_till_advance_payment_approve_total(Long sulm_till_advance_payment_approve_total) {
		this.sulm_till_advance_payment_approve_total = sulm_till_advance_payment_approve_total;
	}

	public Long getSulm_till_advance_payment_approve_total_qty() {
		return sulm_till_advance_payment_approve_total_qty;
	}

	public void setSulm_till_advance_payment_approve_total_qty(Long sulm_till_advance_payment_approve_total_qty) {
		this.sulm_till_advance_payment_approve_total_qty = sulm_till_advance_payment_approve_total_qty;
	}

	public BigDecimal getSulm_till_advance_payment_approve_total_amt() {
		return sulm_till_advance_payment_approve_total_amt;
	}

	public void setSulm_till_advance_payment_approve_total_amt(BigDecimal sulm_till_advance_payment_approve_total_amt) {
		this.sulm_till_advance_payment_approve_total_amt = sulm_till_advance_payment_approve_total_amt;
	}

	public Long getSulm_till_advance_payment_issued_total() {
		return sulm_till_advance_payment_issued_total;
	}

	public void setSulm_till_advance_payment_issued_total(Long sulm_till_advance_payment_issued_total) {
		this.sulm_till_advance_payment_issued_total = sulm_till_advance_payment_issued_total;
	}

	public Long getSulm_till_advance_payment_issued_total_qty() {
		return sulm_till_advance_payment_issued_total_qty;
	}

	public void setSulm_till_advance_payment_issued_total_qty(Long sulm_till_advance_payment_issued_total_qty) {
		this.sulm_till_advance_payment_issued_total_qty = sulm_till_advance_payment_issued_total_qty;
	}

	public BigDecimal getSulm_till_advance_payment_issued_total_amt() {
		return sulm_till_advance_payment_issued_total_amt;
	}

	public void setSulm_till_advance_payment_issued_total_amt(BigDecimal sulm_till_advance_payment_issued_total_amt) {
		this.sulm_till_advance_payment_issued_total_amt = sulm_till_advance_payment_issued_total_amt;
	}

	public Long getSulm_till_advance_payment_inprocess() {
		return sulm_till_advance_payment_inprocess;
	}

	public void setSulm_till_advance_payment_inprocess(Long sulm_till_advance_payment_inprocess) {
		this.sulm_till_advance_payment_inprocess = sulm_till_advance_payment_inprocess;
	}

	public BigDecimal getSulm_till_advance_payment_inprocess_total_amt() {
		return sulm_till_advance_payment_inprocess_total_amt;
	}

	public void setSulm_till_advance_payment_inprocess_total_amt(BigDecimal sulm_till_advance_payment_inprocess_total_amt) {
		this.sulm_till_advance_payment_inprocess_total_amt = sulm_till_advance_payment_inprocess_total_amt;
	}

	public Long getSulm_till_advance_payment_success() {
		return sulm_till_advance_payment_success;
	}

	public void setSulm_till_advance_payment_success(Long sulm_till_advance_payment_success) {
		this.sulm_till_advance_payment_success = sulm_till_advance_payment_success;
	}

	public BigDecimal getSulm_till_advance_payment_success_total_amt() {
		return sulm_till_advance_payment_success_total_amt;
	}

	public void setSulm_till_advance_payment_success_total_amt(BigDecimal sulm_till_advance_payment_success_total_amt) {
		this.sulm_till_advance_payment_success_total_amt = sulm_till_advance_payment_success_total_amt;
	}

	public Long getSulm_till_advance_payment_failed() {
		return sulm_till_advance_payment_failed;
	}

	public void setSulm_till_advance_payment_failed(Long sulm_till_advance_payment_failed) {
		this.sulm_till_advance_payment_failed = sulm_till_advance_payment_failed;
	}

	public BigDecimal getSulm_till_advance_payment_failed_total_amt() {
		return sulm_till_advance_payment_failed_total_amt;
	}

	public void setSulm_till_advance_payment_failed_total_amt(BigDecimal sulm_till_advance_payment_failed_total_amt) {
		this.sulm_till_advance_payment_failed_total_amt = sulm_till_advance_payment_failed_total_amt;
	}

	public Long getSulm_till_intermediate_payment_inprocess() {
		return sulm_till_intermediate_payment_inprocess;
	}

	public void setSulm_till_intermediate_payment_inprocess(Long sulm_till_intermediate_payment_inprocess) {
		this.sulm_till_intermediate_payment_inprocess = sulm_till_intermediate_payment_inprocess;
	}

	public BigDecimal getSulm_till_intermediate_payment_inprocess_total_amt() {
		return sulm_till_intermediate_payment_inprocess_total_amt;
	}

	public void setSulm_till_intermediate_payment_inprocess_total_amt(
			BigDecimal sulm_till_intermediate_payment_inprocess_total_amt) {
		this.sulm_till_intermediate_payment_inprocess_total_amt = sulm_till_intermediate_payment_inprocess_total_amt;
	}

	public Long getSulm_till_intermediate_payment_success() {
		return sulm_till_intermediate_payment_success;
	}

	public void setSulm_till_intermediate_payment_success(Long sulm_till_intermediate_payment_success) {
		this.sulm_till_intermediate_payment_success = sulm_till_intermediate_payment_success;
	}

	public BigDecimal getSulm_till_intermediate_payment_success_total_amt() {
		return sulm_till_intermediate_payment_success_total_amt;
	}

	public void setSulm_till_intermediate_payment_success_total_amt(
			BigDecimal sulm_till_intermediate_payment_success_total_amt) {
		this.sulm_till_intermediate_payment_success_total_amt = sulm_till_intermediate_payment_success_total_amt;
	}

	public Long getSulm_till_intermediate_payment_failed() {
		return sulm_till_intermediate_payment_failed;
	}

	public void setSulm_till_intermediate_payment_failed(Long sulm_till_intermediate_payment_failed) {
		this.sulm_till_intermediate_payment_failed = sulm_till_intermediate_payment_failed;
	}

	public BigDecimal getSulm_till_intermediate_payment_failed_total_amt() {
		return sulm_till_intermediate_payment_failed_total_amt;
	}

	public void setSulm_till_intermediate_payment_failed_total_amt(
			BigDecimal sulm_till_intermediate_payment_failed_total_amt) {
		this.sulm_till_intermediate_payment_failed_total_amt = sulm_till_intermediate_payment_failed_total_amt;
	}

	public Long getSulm_till_final_payment_inprocess() {
		return sulm_till_final_payment_inprocess;
	}

	public void setSulm_till_final_payment_inprocess(Long sulm_till_final_payment_inprocess) {
		this.sulm_till_final_payment_inprocess = sulm_till_final_payment_inprocess;
	}

	public BigDecimal getSulm_till_final_payment_inprocess_total_amt() {
		return sulm_till_final_payment_inprocess_total_amt;
	}

	public void setSulm_till_final_payment_inprocess_total_amt(BigDecimal sulm_till_final_payment_inprocess_total_amt) {
		this.sulm_till_final_payment_inprocess_total_amt = sulm_till_final_payment_inprocess_total_amt;
	}

	public Long getSulm_till_final_payment_success() {
		return sulm_till_final_payment_success;
	}

	public void setSulm_till_final_payment_success(Long sulm_till_final_payment_success) {
		this.sulm_till_final_payment_success = sulm_till_final_payment_success;
	}

	public BigDecimal getSulm_till_final_payment_success_total_amt() {
		return sulm_till_final_payment_success_total_amt;
	}

	public void setSulm_till_final_payment_success_total_amt(BigDecimal sulm_till_final_payment_success_total_amt) {
		this.sulm_till_final_payment_success_total_amt = sulm_till_final_payment_success_total_amt;
	}

	public Long getSulm_till_final_payment_failed() {
		return sulm_till_final_payment_failed;
	}

	public void setSulm_till_final_payment_failed(Long sulm_till_final_payment_failed) {
		this.sulm_till_final_payment_failed = sulm_till_final_payment_failed;
	}

	public BigDecimal getSulm_till_final_payment_failed_total_amt() {
		return sulm_till_final_payment_failed_total_amt;
	}

	public void setSulm_till_final_payment_failed_total_amt(BigDecimal sulm_till_final_payment_failed_total_amt) {
		this.sulm_till_final_payment_failed_total_amt = sulm_till_final_payment_failed_total_amt;
	}

	public Long getSrlm_till_advance_payment_approve_total() {
		return srlm_till_advance_payment_approve_total;
	}

	public void setSrlm_till_advance_payment_approve_total(Long srlm_till_advance_payment_approve_total) {
		this.srlm_till_advance_payment_approve_total = srlm_till_advance_payment_approve_total;
	}

	public Long getSrlm_till_advance_payment_approve_total_qty() {
		return srlm_till_advance_payment_approve_total_qty;
	}

	public void setSrlm_till_advance_payment_approve_total_qty(Long srlm_till_advance_payment_approve_total_qty) {
		this.srlm_till_advance_payment_approve_total_qty = srlm_till_advance_payment_approve_total_qty;
	}

	public BigDecimal getSrlm_till_advance_payment_approve_total_amt() {
		return srlm_till_advance_payment_approve_total_amt;
	}

	public void setSrlm_till_advance_payment_approve_total_amt(BigDecimal srlm_till_advance_payment_approve_total_amt) {
		this.srlm_till_advance_payment_approve_total_amt = srlm_till_advance_payment_approve_total_amt;
	}

	public Long getSrlm_till_advance_payment_issued_total() {
		return srlm_till_advance_payment_issued_total;
	}

	public void setSrlm_till_advance_payment_issued_total(Long srlm_till_advance_payment_issued_total) {
		this.srlm_till_advance_payment_issued_total = srlm_till_advance_payment_issued_total;
	}

	public Long getSrlm_till_advance_payment_issued_total_qty() {
		return srlm_till_advance_payment_issued_total_qty;
	}

	public void setSrlm_till_advance_payment_issued_total_qty(Long srlm_till_advance_payment_issued_total_qty) {
		this.srlm_till_advance_payment_issued_total_qty = srlm_till_advance_payment_issued_total_qty;
	}

	public BigDecimal getSrlm_till_advance_payment_issued_total_amt() {
		return srlm_till_advance_payment_issued_total_amt;
	}

	public void setSrlm_till_advance_payment_issued_total_amt(BigDecimal srlm_till_advance_payment_issued_total_amt) {
		this.srlm_till_advance_payment_issued_total_amt = srlm_till_advance_payment_issued_total_amt;
	}

	public Long getSrlm_till_advance_payment_inprocess() {
		return srlm_till_advance_payment_inprocess;
	}

	public void setSrlm_till_advance_payment_inprocess(Long srlm_till_advance_payment_inprocess) {
		this.srlm_till_advance_payment_inprocess = srlm_till_advance_payment_inprocess;
	}

	public BigDecimal getSrlm_till_advance_payment_inprocess_total_amt() {
		return srlm_till_advance_payment_inprocess_total_amt;
	}

	public void setSrlm_till_advance_payment_inprocess_total_amt(BigDecimal srlm_till_advance_payment_inprocess_total_amt) {
		this.srlm_till_advance_payment_inprocess_total_amt = srlm_till_advance_payment_inprocess_total_amt;
	}

	public Long getSrlm_till_advance_payment_success() {
		return srlm_till_advance_payment_success;
	}

	public void setSrlm_till_advance_payment_success(Long srlm_till_advance_payment_success) {
		this.srlm_till_advance_payment_success = srlm_till_advance_payment_success;
	}

	public BigDecimal getSrlm_till_advance_payment_success_total_amt() {
		return srlm_till_advance_payment_success_total_amt;
	}

	public void setSrlm_till_advance_payment_success_total_amt(BigDecimal srlm_till_advance_payment_success_total_amt) {
		this.srlm_till_advance_payment_success_total_amt = srlm_till_advance_payment_success_total_amt;
	}

	public Long getSrlm_till_advance_payment_failed() {
		return srlm_till_advance_payment_failed;
	}

	public void setSrlm_till_advance_payment_failed(Long srlm_till_advance_payment_failed) {
		this.srlm_till_advance_payment_failed = srlm_till_advance_payment_failed;
	}

	public BigDecimal getSrlm_till_advance_payment_failed_total_amt() {
		return srlm_till_advance_payment_failed_total_amt;
	}

	public void setSrlm_till_advance_payment_failed_total_amt(BigDecimal srlm_till_advance_payment_failed_total_amt) {
		this.srlm_till_advance_payment_failed_total_amt = srlm_till_advance_payment_failed_total_amt;
	}

	public Long getSrlm_till_intermediate_payment_inprocess() {
		return srlm_till_intermediate_payment_inprocess;
	}

	public void setSrlm_till_intermediate_payment_inprocess(Long srlm_till_intermediate_payment_inprocess) {
		this.srlm_till_intermediate_payment_inprocess = srlm_till_intermediate_payment_inprocess;
	}

	public BigDecimal getSrlm_till_intermediate_payment_inprocess_total_amt() {
		return srlm_till_intermediate_payment_inprocess_total_amt;
	}

	public void setSrlm_till_intermediate_payment_inprocess_total_amt(
			BigDecimal srlm_till_intermediate_payment_inprocess_total_amt) {
		this.srlm_till_intermediate_payment_inprocess_total_amt = srlm_till_intermediate_payment_inprocess_total_amt;
	}

	public Long getSrlm_till_intermediate_payment_success() {
		return srlm_till_intermediate_payment_success;
	}

	public void setSrlm_till_intermediate_payment_success(Long srlm_till_intermediate_payment_success) {
		this.srlm_till_intermediate_payment_success = srlm_till_intermediate_payment_success;
	}

	public BigDecimal getSrlm_till_intermediate_payment_success_total_amt() {
		return srlm_till_intermediate_payment_success_total_amt;
	}

	public void setSrlm_till_intermediate_payment_success_total_amt(
			BigDecimal srlm_till_intermediate_payment_success_total_amt) {
		this.srlm_till_intermediate_payment_success_total_amt = srlm_till_intermediate_payment_success_total_amt;
	}

	public Long getSrlm_till_intermediate_payment_failed() {
		return srlm_till_intermediate_payment_failed;
	}

	public void setSrlm_till_intermediate_payment_failed(Long srlm_till_intermediate_payment_failed) {
		this.srlm_till_intermediate_payment_failed = srlm_till_intermediate_payment_failed;
	}

	public BigDecimal getSrlm_till_intermediate_payment_failed_total_amt() {
		return srlm_till_intermediate_payment_failed_total_amt;
	}

	public void setSrlm_till_intermediate_payment_failed_total_amt(
			BigDecimal srlm_till_intermediate_payment_failed_total_amt) {
		this.srlm_till_intermediate_payment_failed_total_amt = srlm_till_intermediate_payment_failed_total_amt;
	}

	public Long getSrlm_till_final_payment_inprocess() {
		return srlm_till_final_payment_inprocess;
	}

	public void setSrlm_till_final_payment_inprocess(Long srlm_till_final_payment_inprocess) {
		this.srlm_till_final_payment_inprocess = srlm_till_final_payment_inprocess;
	}

	public BigDecimal getSrlm_till_final_payment_inprocess_total_amt() {
		return srlm_till_final_payment_inprocess_total_amt;
	}

	public void setSrlm_till_final_payment_inprocess_total_amt(BigDecimal srlm_till_final_payment_inprocess_total_amt) {
		this.srlm_till_final_payment_inprocess_total_amt = srlm_till_final_payment_inprocess_total_amt;
	}

	public Long getSrlm_till_final_payment_success() {
		return srlm_till_final_payment_success;
	}

	public void setSrlm_till_final_payment_success(Long srlm_till_final_payment_success) {
		this.srlm_till_final_payment_success = srlm_till_final_payment_success;
	}

	public BigDecimal getSrlm_till_final_payment_success_total_amt() {
		return srlm_till_final_payment_success_total_amt;
	}

	public void setSrlm_till_final_payment_success_total_amt(BigDecimal srlm_till_final_payment_success_total_amt) {
		this.srlm_till_final_payment_success_total_amt = srlm_till_final_payment_success_total_amt;
	}

	public Long getSrlm_till_final_payment_failed() {
		return srlm_till_final_payment_failed;
	}

	public void setSrlm_till_final_payment_failed(Long srlm_till_final_payment_failed) {
		this.srlm_till_final_payment_failed = srlm_till_final_payment_failed;
	}

	public BigDecimal getSrlm_till_final_payment_failed_total_amt() {
		return srlm_till_final_payment_failed_total_amt;
	}

	public void setSrlm_till_final_payment_failed_total_amt(BigDecimal srlm_till_final_payment_failed_total_amt) {
		this.srlm_till_final_payment_failed_total_amt = srlm_till_final_payment_failed_total_amt;
	}

	public Long getWcd_till_advance_payment_approve_total() {
		return wcd_till_advance_payment_approve_total;
	}

	public void setWcd_till_advance_payment_approve_total(Long wcd_till_advance_payment_approve_total) {
		this.wcd_till_advance_payment_approve_total = wcd_till_advance_payment_approve_total;
	}

	public Long getWcd_till_advance_payment_approve_total_qty() {
		return wcd_till_advance_payment_approve_total_qty;
	}

	public void setWcd_till_advance_payment_approve_total_qty(Long wcd_till_advance_payment_approve_total_qty) {
		this.wcd_till_advance_payment_approve_total_qty = wcd_till_advance_payment_approve_total_qty;
	}

	public BigDecimal getWcd_till_advance_payment_approve_total_amt() {
		return wcd_till_advance_payment_approve_total_amt;
	}

	public void setWcd_till_advance_payment_approve_total_amt(BigDecimal wcd_till_advance_payment_approve_total_amt) {
		this.wcd_till_advance_payment_approve_total_amt = wcd_till_advance_payment_approve_total_amt;
	}

	public Long getWcd_till_advance_payment_issued_total() {
		return wcd_till_advance_payment_issued_total;
	}

	public void setWcd_till_advance_payment_issued_total(Long wcd_till_advance_payment_issued_total) {
		this.wcd_till_advance_payment_issued_total = wcd_till_advance_payment_issued_total;
	}

	public Long getWcd_till_advance_payment_issued_total_qty() {
		return wcd_till_advance_payment_issued_total_qty;
	}

	public void setWcd_till_advance_payment_issued_total_qty(Long wcd_till_advance_payment_issued_total_qty) {
		this.wcd_till_advance_payment_issued_total_qty = wcd_till_advance_payment_issued_total_qty;
	}

	public BigDecimal getWcd_till_advance_payment_issued_total_amt() {
		return wcd_till_advance_payment_issued_total_amt;
	}

	public void setWcd_till_advance_payment_issued_total_amt(BigDecimal wcd_till_advance_payment_issued_total_amt) {
		this.wcd_till_advance_payment_issued_total_amt = wcd_till_advance_payment_issued_total_amt;
	}

	public Long getWcd_till_advance_payment_inprocess() {
		return wcd_till_advance_payment_inprocess;
	}

	public void setWcd_till_advance_payment_inprocess(Long wcd_till_advance_payment_inprocess) {
		this.wcd_till_advance_payment_inprocess = wcd_till_advance_payment_inprocess;
	}

	public BigDecimal getWcd_till_advance_payment_inprocess_total_amt() {
		return wcd_till_advance_payment_inprocess_total_amt;
	}

	public void setWcd_till_advance_payment_inprocess_total_amt(BigDecimal wcd_till_advance_payment_inprocess_total_amt) {
		this.wcd_till_advance_payment_inprocess_total_amt = wcd_till_advance_payment_inprocess_total_amt;
	}

	public Long getWcd_till_advance_payment_success() {
		return wcd_till_advance_payment_success;
	}

	public void setWcd_till_advance_payment_success(Long wcd_till_advance_payment_success) {
		this.wcd_till_advance_payment_success = wcd_till_advance_payment_success;
	}

	public BigDecimal getWcd_till_advance_payment_success_total_amt() {
		return wcd_till_advance_payment_success_total_amt;
	}

	public void setWcd_till_advance_payment_success_total_amt(BigDecimal wcd_till_advance_payment_success_total_amt) {
		this.wcd_till_advance_payment_success_total_amt = wcd_till_advance_payment_success_total_amt;
	}

	public Long getWcd_till_advance_payment_failed() {
		return wcd_till_advance_payment_failed;
	}

	public void setWcd_till_advance_payment_failed(Long wcd_till_advance_payment_failed) {
		this.wcd_till_advance_payment_failed = wcd_till_advance_payment_failed;
	}

	public BigDecimal getWcd_till_advance_payment_failed_total_amt() {
		return wcd_till_advance_payment_failed_total_amt;
	}

	public void setWcd_till_advance_payment_failed_total_amt(BigDecimal wcd_till_advance_payment_failed_total_amt) {
		this.wcd_till_advance_payment_failed_total_amt = wcd_till_advance_payment_failed_total_amt;
	}

	public Long getWcd_till_intermediate_payment_inprocess() {
		return wcd_till_intermediate_payment_inprocess;
	}

	public void setWcd_till_intermediate_payment_inprocess(Long wcd_till_intermediate_payment_inprocess) {
		this.wcd_till_intermediate_payment_inprocess = wcd_till_intermediate_payment_inprocess;
	}

	public BigDecimal getWcd_till_intermediate_payment_inprocess_total_amt() {
		return wcd_till_intermediate_payment_inprocess_total_amt;
	}

	public void setWcd_till_intermediate_payment_inprocess_total_amt(
			BigDecimal wcd_till_intermediate_payment_inprocess_total_amt) {
		this.wcd_till_intermediate_payment_inprocess_total_amt = wcd_till_intermediate_payment_inprocess_total_amt;
	}

	public Long getWcd_till_intermediate_payment_success() {
		return wcd_till_intermediate_payment_success;
	}

	public void setWcd_till_intermediate_payment_success(Long wcd_till_intermediate_payment_success) {
		this.wcd_till_intermediate_payment_success = wcd_till_intermediate_payment_success;
	}

	public BigDecimal getWcd_till_intermediate_payment_success_total_amt() {
		return wcd_till_intermediate_payment_success_total_amt;
	}

	public void setWcd_till_intermediate_payment_success_total_amt(
			BigDecimal wcd_till_intermediate_payment_success_total_amt) {
		this.wcd_till_intermediate_payment_success_total_amt = wcd_till_intermediate_payment_success_total_amt;
	}

	public Long getWcd_till_intermediate_payment_failed() {
		return wcd_till_intermediate_payment_failed;
	}

	public void setWcd_till_intermediate_payment_failed(Long wcd_till_intermediate_payment_failed) {
		this.wcd_till_intermediate_payment_failed = wcd_till_intermediate_payment_failed;
	}

	public BigDecimal getWcd_till_intermediate_payment_failed_total_amt() {
		return wcd_till_intermediate_payment_failed_total_amt;
	}

	public void setWcd_till_intermediate_payment_failed_total_amt(
			BigDecimal wcd_till_intermediate_payment_failed_total_amt) {
		this.wcd_till_intermediate_payment_failed_total_amt = wcd_till_intermediate_payment_failed_total_amt;
	}

	public Long getWcd_till_final_payment_inprocess() {
		return wcd_till_final_payment_inprocess;
	}

	public void setWcd_till_final_payment_inprocess(Long wcd_till_final_payment_inprocess) {
		this.wcd_till_final_payment_inprocess = wcd_till_final_payment_inprocess;
	}

	public BigDecimal getWcd_till_final_payment_inprocess_total_amt() {
		return wcd_till_final_payment_inprocess_total_amt;
	}

	public void setWcd_till_final_payment_inprocess_total_amt(BigDecimal wcd_till_final_payment_inprocess_total_amt) {
		this.wcd_till_final_payment_inprocess_total_amt = wcd_till_final_payment_inprocess_total_amt;
	}

	public Long getWcd_till_final_payment_success() {
		return wcd_till_final_payment_success;
	}

	public void setWcd_till_final_payment_success(Long wcd_till_final_payment_success) {
		this.wcd_till_final_payment_success = wcd_till_final_payment_success;
	}

	public BigDecimal getWcd_till_final_payment_success_total_amt() {
		return wcd_till_final_payment_success_total_amt;
	}

	public void setWcd_till_final_payment_success_total_amt(BigDecimal wcd_till_final_payment_success_total_amt) {
		this.wcd_till_final_payment_success_total_amt = wcd_till_final_payment_success_total_amt;
	}

	public Long getWcd_till_final_payment_failed() {
		return wcd_till_final_payment_failed;
	}

	public void setWcd_till_final_payment_failed(Long wcd_till_final_payment_failed) {
		this.wcd_till_final_payment_failed = wcd_till_final_payment_failed;
	}

	public BigDecimal getWcd_till_final_payment_failed_total_amt() {
		return wcd_till_final_payment_failed_total_amt;
	}

	public void setWcd_till_final_payment_failed_total_amt(BigDecimal wcd_till_final_payment_failed_total_amt) {
		this.wcd_till_final_payment_failed_total_amt = wcd_till_final_payment_failed_total_amt;
	}

	public Long getSulm_till_intermediate_payment_approve_total() {
		return sulm_till_intermediate_payment_approve_total;
	}

	public void setSulm_till_intermediate_payment_approve_total(Long sulm_till_intermediate_payment_approve_total) {
		this.sulm_till_intermediate_payment_approve_total = sulm_till_intermediate_payment_approve_total;
	}

	public Long getSulm_till_intermediate_payment_approve_total_qty() {
		return sulm_till_intermediate_payment_approve_total_qty;
	}

	public void setSulm_till_intermediate_payment_approve_total_qty(Long sulm_till_intermediate_payment_approve_total_qty) {
		this.sulm_till_intermediate_payment_approve_total_qty = sulm_till_intermediate_payment_approve_total_qty;
	}

	public BigDecimal getSulm_till_intermediate_payment_approve_total_amt() {
		return sulm_till_intermediate_payment_approve_total_amt;
	}

	public void setSulm_till_intermediate_payment_approve_total_amt(
			BigDecimal sulm_till_intermediate_payment_approve_total_amt) {
		this.sulm_till_intermediate_payment_approve_total_amt = sulm_till_intermediate_payment_approve_total_amt;
	}

	public Long getSulm_till_intermediate_payment_issued_total() {
		return sulm_till_intermediate_payment_issued_total;
	}

	public void setSulm_till_intermediate_payment_issued_total(Long sulm_till_intermediate_payment_issued_total) {
		this.sulm_till_intermediate_payment_issued_total = sulm_till_intermediate_payment_issued_total;
	}

	public Long getSulm_till_intermediate_payment_issued_total_qty() {
		return sulm_till_intermediate_payment_issued_total_qty;
	}

	public void setSulm_till_intermediate_payment_issued_total_qty(Long sulm_till_intermediate_payment_issued_total_qty) {
		this.sulm_till_intermediate_payment_issued_total_qty = sulm_till_intermediate_payment_issued_total_qty;
	}

	public BigDecimal getSulm_till_intermediate_payment_issued_total_amt() {
		return sulm_till_intermediate_payment_issued_total_amt;
	}

	public void setSulm_till_intermediate_payment_issued_total_amt(
			BigDecimal sulm_till_intermediate_payment_issued_total_amt) {
		this.sulm_till_intermediate_payment_issued_total_amt = sulm_till_intermediate_payment_issued_total_amt;
	}

	public Long getSulm_till_final_payment_approve_total() {
		return sulm_till_final_payment_approve_total;
	}

	public void setSulm_till_final_payment_approve_total(Long sulm_till_final_payment_approve_total) {
		this.sulm_till_final_payment_approve_total = sulm_till_final_payment_approve_total;
	}

	public Long getSulm_till_final_payment_approve_total_qty() {
		return sulm_till_final_payment_approve_total_qty;
	}

	public void setSulm_till_final_payment_approve_total_qty(Long sulm_till_final_payment_approve_total_qty) {
		this.sulm_till_final_payment_approve_total_qty = sulm_till_final_payment_approve_total_qty;
	}

	public BigDecimal getSulm_till_final_payment_approve_total_amt() {
		return sulm_till_final_payment_approve_total_amt;
	}

	public void setSulm_till_final_payment_approve_total_amt(BigDecimal sulm_till_final_payment_approve_total_amt) {
		this.sulm_till_final_payment_approve_total_amt = sulm_till_final_payment_approve_total_amt;
	}

	public Long getSulm_till_final_payment_issued_total() {
		return sulm_till_final_payment_issued_total;
	}

	public void setSulm_till_final_payment_issued_total(Long sulm_till_final_payment_issued_total) {
		this.sulm_till_final_payment_issued_total = sulm_till_final_payment_issued_total;
	}

	public Long getSulm_till_final_payment_issued_total_qty() {
		return sulm_till_final_payment_issued_total_qty;
	}

	public void setSulm_till_final_payment_issued_total_qty(Long sulm_till_final_payment_issued_total_qty) {
		this.sulm_till_final_payment_issued_total_qty = sulm_till_final_payment_issued_total_qty;
	}

	public BigDecimal getSulm_till_final_payment_issued_total_amt() {
		return sulm_till_final_payment_issued_total_amt;
	}

	public void setSulm_till_final_payment_issued_total_amt(BigDecimal sulm_till_final_payment_issued_total_amt) {
		this.sulm_till_final_payment_issued_total_amt = sulm_till_final_payment_issued_total_amt;
	}

	public Long getSrlm_till_intermediate_payment_approve_total() {
		return srlm_till_intermediate_payment_approve_total;
	}

	public void setSrlm_till_intermediate_payment_approve_total(Long srlm_till_intermediate_payment_approve_total) {
		this.srlm_till_intermediate_payment_approve_total = srlm_till_intermediate_payment_approve_total;
	}

	public Long getSrlm_till_intermediate_payment_approve_total_qty() {
		return srlm_till_intermediate_payment_approve_total_qty;
	}

	public void setSrlm_till_intermediate_payment_approve_total_qty(Long srlm_till_intermediate_payment_approve_total_qty) {
		this.srlm_till_intermediate_payment_approve_total_qty = srlm_till_intermediate_payment_approve_total_qty;
	}

	public BigDecimal getSrlm_till_intermediate_payment_approve_total_amt() {
		return srlm_till_intermediate_payment_approve_total_amt;
	}

	public void setSrlm_till_intermediate_payment_approve_total_amt(
			BigDecimal srlm_till_intermediate_payment_approve_total_amt) {
		this.srlm_till_intermediate_payment_approve_total_amt = srlm_till_intermediate_payment_approve_total_amt;
	}

	public Long getSrlm_till_intermediate_payment_issued_total() {
		return srlm_till_intermediate_payment_issued_total;
	}

	public void setSrlm_till_intermediate_payment_issued_total(Long srlm_till_intermediate_payment_issued_total) {
		this.srlm_till_intermediate_payment_issued_total = srlm_till_intermediate_payment_issued_total;
	}

	public Long getSrlm_till_intermediate_payment_issued_total_qty() {
		return srlm_till_intermediate_payment_issued_total_qty;
	}

	public void setSrlm_till_intermediate_payment_issued_total_qty(Long srlm_till_intermediate_payment_issued_total_qty) {
		this.srlm_till_intermediate_payment_issued_total_qty = srlm_till_intermediate_payment_issued_total_qty;
	}

	public BigDecimal getSrlm_till_intermediate_payment_issued_total_amt() {
		return srlm_till_intermediate_payment_issued_total_amt;
	}

	public void setSrlm_till_intermediate_payment_issued_total_amt(
			BigDecimal srlm_till_intermediate_payment_issued_total_amt) {
		this.srlm_till_intermediate_payment_issued_total_amt = srlm_till_intermediate_payment_issued_total_amt;
	}

	public Long getSrlm_till_final_payment_approve_total() {
		return srlm_till_final_payment_approve_total;
	}

	public void setSrlm_till_final_payment_approve_total(Long srlm_till_final_payment_approve_total) {
		this.srlm_till_final_payment_approve_total = srlm_till_final_payment_approve_total;
	}

	public Long getSrlm_till_final_payment_approve_total_qty() {
		return srlm_till_final_payment_approve_total_qty;
	}

	public void setSrlm_till_final_payment_approve_total_qty(Long srlm_till_final_payment_approve_total_qty) {
		this.srlm_till_final_payment_approve_total_qty = srlm_till_final_payment_approve_total_qty;
	}

	public BigDecimal getSrlm_till_final_payment_approve_total_amt() {
		return srlm_till_final_payment_approve_total_amt;
	}

	public void setSrlm_till_final_payment_approve_total_amt(BigDecimal srlm_till_final_payment_approve_total_amt) {
		this.srlm_till_final_payment_approve_total_amt = srlm_till_final_payment_approve_total_amt;
	}

	public Long getSrlm_till_final_payment_issued_total() {
		return srlm_till_final_payment_issued_total;
	}

	public void setSrlm_till_final_payment_issued_total(Long srlm_till_final_payment_issued_total) {
		this.srlm_till_final_payment_issued_total = srlm_till_final_payment_issued_total;
	}

	public Long getSrlm_till_final_payment_issued_total_qty() {
		return srlm_till_final_payment_issued_total_qty;
	}

	public void setSrlm_till_final_payment_issued_total_qty(Long srlm_till_final_payment_issued_total_qty) {
		this.srlm_till_final_payment_issued_total_qty = srlm_till_final_payment_issued_total_qty;
	}

	public BigDecimal getSrlm_till_final_payment_issued_total_amt() {
		return srlm_till_final_payment_issued_total_amt;
	}

	public void setSrlm_till_final_payment_issued_total_amt(BigDecimal srlm_till_final_payment_issued_total_amt) {
		this.srlm_till_final_payment_issued_total_amt = srlm_till_final_payment_issued_total_amt;
	}

	public Long getWcd_till_intermediate_payment_approve_total() {
		return wcd_till_intermediate_payment_approve_total;
	}

	public void setWcd_till_intermediate_payment_approve_total(Long wcd_till_intermediate_payment_approve_total) {
		this.wcd_till_intermediate_payment_approve_total = wcd_till_intermediate_payment_approve_total;
	}

	public Long getWcd_till_intermediate_payment_approve_total_qty() {
		return wcd_till_intermediate_payment_approve_total_qty;
	}

	public void setWcd_till_intermediate_payment_approve_total_qty(Long wcd_till_intermediate_payment_approve_total_qty) {
		this.wcd_till_intermediate_payment_approve_total_qty = wcd_till_intermediate_payment_approve_total_qty;
	}

	public BigDecimal getWcd_till_intermediate_payment_approve_total_amt() {
		return wcd_till_intermediate_payment_approve_total_amt;
	}

	public void setWcd_till_intermediate_payment_approve_total_amt(
			BigDecimal wcd_till_intermediate_payment_approve_total_amt) {
		this.wcd_till_intermediate_payment_approve_total_amt = wcd_till_intermediate_payment_approve_total_amt;
	}

	public Long getWcd_till_intermediate_payment_issued_total() {
		return wcd_till_intermediate_payment_issued_total;
	}

	public void setWcd_till_intermediate_payment_issued_total(Long wcd_till_intermediate_payment_issued_total) {
		this.wcd_till_intermediate_payment_issued_total = wcd_till_intermediate_payment_issued_total;
	}

	public Long getWcd_till_intermediate_payment_issued_total_qty() {
		return wcd_till_intermediate_payment_issued_total_qty;
	}

	public void setWcd_till_intermediate_payment_issued_total_qty(Long wcd_till_intermediate_payment_issued_total_qty) {
		this.wcd_till_intermediate_payment_issued_total_qty = wcd_till_intermediate_payment_issued_total_qty;
	}

	public BigDecimal getWcd_till_intermediate_payment_issued_total_amt() {
		return wcd_till_intermediate_payment_issued_total_amt;
	}

	public void setWcd_till_intermediate_payment_issued_total_amt(
			BigDecimal wcd_till_intermediate_payment_issued_total_amt) {
		this.wcd_till_intermediate_payment_issued_total_amt = wcd_till_intermediate_payment_issued_total_amt;
	}

	public Long getWcd_till_final_payment_approve_total() {
		return wcd_till_final_payment_approve_total;
	}

	public void setWcd_till_final_payment_approve_total(Long wcd_till_final_payment_approve_total) {
		this.wcd_till_final_payment_approve_total = wcd_till_final_payment_approve_total;
	}

	public Long getWcd_till_final_payment_approve_total_qty() {
		return wcd_till_final_payment_approve_total_qty;
	}

	public void setWcd_till_final_payment_approve_total_qty(Long wcd_till_final_payment_approve_total_qty) {
		this.wcd_till_final_payment_approve_total_qty = wcd_till_final_payment_approve_total_qty;
	}

	public BigDecimal getWcd_till_final_payment_approve_total_amt() {
		return wcd_till_final_payment_approve_total_amt;
	}

	public void setWcd_till_final_payment_approve_total_amt(BigDecimal wcd_till_final_payment_approve_total_amt) {
		this.wcd_till_final_payment_approve_total_amt = wcd_till_final_payment_approve_total_amt;
	}

	public Long getWcd_till_final_payment_issued_total() {
		return wcd_till_final_payment_issued_total;
	}

	public void setWcd_till_final_payment_issued_total(Long wcd_till_final_payment_issued_total) {
		this.wcd_till_final_payment_issued_total = wcd_till_final_payment_issued_total;
	}

	public Long getWcd_till_final_payment_issued_total_qty() {
		return wcd_till_final_payment_issued_total_qty;
	}

	public void setWcd_till_final_payment_issued_total_qty(Long wcd_till_final_payment_issued_total_qty) {
		this.wcd_till_final_payment_issued_total_qty = wcd_till_final_payment_issued_total_qty;
	}

	public BigDecimal getWcd_till_final_payment_issued_total_amt() {
		return wcd_till_final_payment_issued_total_amt;
	}

	public void setWcd_till_final_payment_issued_total_amt(BigDecimal wcd_till_final_payment_issued_total_amt) {
		this.wcd_till_final_payment_issued_total_amt = wcd_till_final_payment_issued_total_amt;
	}

	public Long getSulm_intermediate_payment_approve_total() {
		return sulm_intermediate_payment_approve_total;
	}

	public void setSulm_intermediate_payment_approve_total(Long sulm_intermediate_payment_approve_total) {
		this.sulm_intermediate_payment_approve_total = sulm_intermediate_payment_approve_total;
	}

	public Long getSulm_intermediate_payment_approve_total_qty() {
		return sulm_intermediate_payment_approve_total_qty;
	}

	public void setSulm_intermediate_payment_approve_total_qty(Long sulm_intermediate_payment_approve_total_qty) {
		this.sulm_intermediate_payment_approve_total_qty = sulm_intermediate_payment_approve_total_qty;
	}

	public BigDecimal getSulm_intermediate_payment_approve_total_amt() {
		return sulm_intermediate_payment_approve_total_amt;
	}

	public void setSulm_intermediate_payment_approve_total_amt(BigDecimal sulm_intermediate_payment_approve_total_amt) {
		this.sulm_intermediate_payment_approve_total_amt = sulm_intermediate_payment_approve_total_amt;
	}

	public Long getSulm_intermediate_payment_issued_total() {
		return sulm_intermediate_payment_issued_total;
	}

	public void setSulm_intermediate_payment_issued_total(Long sulm_intermediate_payment_issued_total) {
		this.sulm_intermediate_payment_issued_total = sulm_intermediate_payment_issued_total;
	}

	public Long getSulm_intermediate_payment_issued_total_qty() {
		return sulm_intermediate_payment_issued_total_qty;
	}

	public void setSulm_intermediate_payment_issued_total_qty(Long sulm_intermediate_payment_issued_total_qty) {
		this.sulm_intermediate_payment_issued_total_qty = sulm_intermediate_payment_issued_total_qty;
	}

	public BigDecimal getSulm_intermediate_payment_issued_total_amt() {
		return sulm_intermediate_payment_issued_total_amt;
	}

	public void setSulm_intermediate_payment_issued_total_amt(BigDecimal sulm_intermediate_payment_issued_total_amt) {
		this.sulm_intermediate_payment_issued_total_amt = sulm_intermediate_payment_issued_total_amt;
	}

	public Long getSulm_final_payment_approve_total() {
		return sulm_final_payment_approve_total;
	}

	public void setSulm_final_payment_approve_total(Long sulm_final_payment_approve_total) {
		this.sulm_final_payment_approve_total = sulm_final_payment_approve_total;
	}

	public Long getSulm_final_payment_approve_total_qty() {
		return sulm_final_payment_approve_total_qty;
	}

	public void setSulm_final_payment_approve_total_qty(Long sulm_final_payment_approve_total_qty) {
		this.sulm_final_payment_approve_total_qty = sulm_final_payment_approve_total_qty;
	}

	public BigDecimal getSulm_final_payment_approve_total_amt() {
		return sulm_final_payment_approve_total_amt;
	}

	public void setSulm_final_payment_approve_total_amt(BigDecimal sulm_final_payment_approve_total_amt) {
		this.sulm_final_payment_approve_total_amt = sulm_final_payment_approve_total_amt;
	}

	public Long getSulm_final_payment_issued_total() {
		return sulm_final_payment_issued_total;
	}

	public void setSulm_final_payment_issued_total(Long sulm_final_payment_issued_total) {
		this.sulm_final_payment_issued_total = sulm_final_payment_issued_total;
	}

	public Long getSulm_final_payment_issued_total_qty() {
		return sulm_final_payment_issued_total_qty;
	}

	public void setSulm_final_payment_issued_total_qty(Long sulm_final_payment_issued_total_qty) {
		this.sulm_final_payment_issued_total_qty = sulm_final_payment_issued_total_qty;
	}

	public BigDecimal getSulm_final_payment_issued_total_amt() {
		return sulm_final_payment_issued_total_amt;
	}

	public void setSulm_final_payment_issued_total_amt(BigDecimal sulm_final_payment_issued_total_amt) {
		this.sulm_final_payment_issued_total_amt = sulm_final_payment_issued_total_amt;
	}

	public Long getSrlm_intermediate_payment_approve_total() {
		return srlm_intermediate_payment_approve_total;
	}

	public void setSrlm_intermediate_payment_approve_total(Long srlm_intermediate_payment_approve_total) {
		this.srlm_intermediate_payment_approve_total = srlm_intermediate_payment_approve_total;
	}

	public Long getSrlm_intermediate_payment_approve_total_qty() {
		return srlm_intermediate_payment_approve_total_qty;
	}

	public void setSrlm_intermediate_payment_approve_total_qty(Long srlm_intermediate_payment_approve_total_qty) {
		this.srlm_intermediate_payment_approve_total_qty = srlm_intermediate_payment_approve_total_qty;
	}

	public BigDecimal getSrlm_intermediate_payment_approve_total_amt() {
		return srlm_intermediate_payment_approve_total_amt;
	}

	public void setSrlm_intermediate_payment_approve_total_amt(BigDecimal srlm_intermediate_payment_approve_total_amt) {
		this.srlm_intermediate_payment_approve_total_amt = srlm_intermediate_payment_approve_total_amt;
	}

	public Long getSrlm_intermediate_payment_issued_total() {
		return srlm_intermediate_payment_issued_total;
	}

	public void setSrlm_intermediate_payment_issued_total(Long srlm_intermediate_payment_issued_total) {
		this.srlm_intermediate_payment_issued_total = srlm_intermediate_payment_issued_total;
	}

	public Long getSrlm_intermediate_payment_issued_total_qty() {
		return srlm_intermediate_payment_issued_total_qty;
	}

	public void setSrlm_intermediate_payment_issued_total_qty(Long srlm_intermediate_payment_issued_total_qty) {
		this.srlm_intermediate_payment_issued_total_qty = srlm_intermediate_payment_issued_total_qty;
	}

	public BigDecimal getSrlm_intermediate_payment_issued_total_amt() {
		return srlm_intermediate_payment_issued_total_amt;
	}

	public void setSrlm_intermediate_payment_issued_total_amt(BigDecimal srlm_intermediate_payment_issued_total_amt) {
		this.srlm_intermediate_payment_issued_total_amt = srlm_intermediate_payment_issued_total_amt;
	}

	public Long getSrlm_final_payment_approve_total() {
		return srlm_final_payment_approve_total;
	}

	public void setSrlm_final_payment_approve_total(Long srlm_final_payment_approve_total) {
		this.srlm_final_payment_approve_total = srlm_final_payment_approve_total;
	}

	public Long getSrlm_final_payment_approve_total_qty() {
		return srlm_final_payment_approve_total_qty;
	}

	public void setSrlm_final_payment_approve_total_qty(Long srlm_final_payment_approve_total_qty) {
		this.srlm_final_payment_approve_total_qty = srlm_final_payment_approve_total_qty;
	}

	public BigDecimal getSrlm_final_payment_approve_total_amt() {
		return srlm_final_payment_approve_total_amt;
	}

	public void setSrlm_final_payment_approve_total_amt(BigDecimal srlm_final_payment_approve_total_amt) {
		this.srlm_final_payment_approve_total_amt = srlm_final_payment_approve_total_amt;
	}

	public Long getSrlm_final_payment_issued_total() {
		return srlm_final_payment_issued_total;
	}

	public void setSrlm_final_payment_issued_total(Long srlm_final_payment_issued_total) {
		this.srlm_final_payment_issued_total = srlm_final_payment_issued_total;
	}

	public Long getSrlm_final_payment_issued_total_qty() {
		return srlm_final_payment_issued_total_qty;
	}

	public void setSrlm_final_payment_issued_total_qty(Long srlm_final_payment_issued_total_qty) {
		this.srlm_final_payment_issued_total_qty = srlm_final_payment_issued_total_qty;
	}

	public BigDecimal getSrlm_final_payment_issued_total_amt() {
		return srlm_final_payment_issued_total_amt;
	}

	public void setSrlm_final_payment_issued_total_amt(BigDecimal srlm_final_payment_issued_total_amt) {
		this.srlm_final_payment_issued_total_amt = srlm_final_payment_issued_total_amt;
	}

	public Long getWcd_intermediate_payment_approve_total() {
		return wcd_intermediate_payment_approve_total;
	}

	public void setWcd_intermediate_payment_approve_total(Long wcd_intermediate_payment_approve_total) {
		this.wcd_intermediate_payment_approve_total = wcd_intermediate_payment_approve_total;
	}

	public Long getWcd_intermediate_payment_approve_total_qty() {
		return wcd_intermediate_payment_approve_total_qty;
	}

	public void setWcd_intermediate_payment_approve_total_qty(Long wcd_intermediate_payment_approve_total_qty) {
		this.wcd_intermediate_payment_approve_total_qty = wcd_intermediate_payment_approve_total_qty;
	}

	public BigDecimal getWcd_intermediate_payment_approve_total_amt() {
		return wcd_intermediate_payment_approve_total_amt;
	}

	public void setWcd_intermediate_payment_approve_total_amt(BigDecimal wcd_intermediate_payment_approve_total_amt) {
		this.wcd_intermediate_payment_approve_total_amt = wcd_intermediate_payment_approve_total_amt;
	}

	public Long getWcd_intermediate_payment_issued_total() {
		return wcd_intermediate_payment_issued_total;
	}

	public void setWcd_intermediate_payment_issued_total(Long wcd_intermediate_payment_issued_total) {
		this.wcd_intermediate_payment_issued_total = wcd_intermediate_payment_issued_total;
	}

	public Long getWcd_intermediate_payment_issued_total_qty() {
		return wcd_intermediate_payment_issued_total_qty;
	}

	public void setWcd_intermediate_payment_issued_total_qty(Long wcd_intermediate_payment_issued_total_qty) {
		this.wcd_intermediate_payment_issued_total_qty = wcd_intermediate_payment_issued_total_qty;
	}

	public BigDecimal getWcd_intermediate_payment_issued_total_amt() {
		return wcd_intermediate_payment_issued_total_amt;
	}

	public void setWcd_intermediate_payment_issued_total_amt(BigDecimal wcd_intermediate_payment_issued_total_amt) {
		this.wcd_intermediate_payment_issued_total_amt = wcd_intermediate_payment_issued_total_amt;
	}

	public Long getWcd_final_payment_approve_total() {
		return wcd_final_payment_approve_total;
	}

	public void setWcd_final_payment_approve_total(Long wcd_final_payment_approve_total) {
		this.wcd_final_payment_approve_total = wcd_final_payment_approve_total;
	}

	public Long getWcd_final_payment_approve_total_qty() {
		return wcd_final_payment_approve_total_qty;
	}

	public void setWcd_final_payment_approve_total_qty(Long wcd_final_payment_approve_total_qty) {
		this.wcd_final_payment_approve_total_qty = wcd_final_payment_approve_total_qty;
	}

	public BigDecimal getWcd_final_payment_approve_total_amt() {
		return wcd_final_payment_approve_total_amt;
	}

	public void setWcd_final_payment_approve_total_amt(BigDecimal wcd_final_payment_approve_total_amt) {
		this.wcd_final_payment_approve_total_amt = wcd_final_payment_approve_total_amt;
	}

	public Long getWcd_final_payment_issued_total() {
		return wcd_final_payment_issued_total;
	}

	public void setWcd_final_payment_issued_total(Long wcd_final_payment_issued_total) {
		this.wcd_final_payment_issued_total = wcd_final_payment_issued_total;
	}

	public Long getWcd_final_payment_issued_total_qty() {
		return wcd_final_payment_issued_total_qty;
	}

	public void setWcd_final_payment_issued_total_qty(Long wcd_final_payment_issued_total_qty) {
		this.wcd_final_payment_issued_total_qty = wcd_final_payment_issued_total_qty;
	}

	public BigDecimal getWcd_final_payment_issued_total_amt() {
		return wcd_final_payment_issued_total_amt;
	}

	public void setWcd_final_payment_issued_total_amt(BigDecimal wcd_final_payment_issued_total_amt) {
		this.wcd_final_payment_issued_total_amt = wcd_final_payment_issued_total_amt;
	}

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}

	public Long getSulm_delivered_qty() {
		return sulm_delivered_qty;
	}

	public void setSulm_delivered_qty(Long sulm_delivered_qty) {
		this.sulm_delivered_qty = sulm_delivered_qty;
	}

	public Long getSulm_rejected_qty() {
		return sulm_rejected_qty;
	}

	public void setSulm_rejected_qty(Long sulm_rejected_qty) {
		this.sulm_rejected_qty = sulm_rejected_qty;
	}

	public Long getSulm_short_sell() {
		return sulm_short_sell;
	}

	public void setSulm_short_sell(Long sulm_short_sell) {
		this.sulm_short_sell = sulm_short_sell;
	}

	public Long getSulm_delvered_order() {
		return sulm_delvered_order;
	}

	public void setSulm_delvered_order(Long sulm_delvered_order) {
		this.sulm_delvered_order = sulm_delvered_order;
	}

	public Long getSulm_partial_delvered_order() {
		return sulm_partial_delvered_order;
	}

	public void setSulm_partial_delvered_order(Long sulm_partial_delvered_order) {
		this.sulm_partial_delvered_order = sulm_partial_delvered_order;
	}

	public Long getSrlm_delivered_qty() {
		return srlm_delivered_qty;
	}

	public void setSrlm_delivered_qty(Long srlm_delivered_qty) {
		this.srlm_delivered_qty = srlm_delivered_qty;
	}

	public Long getSrlm_rejected_qty() {
		return srlm_rejected_qty;
	}

	public void setSrlm_rejected_qty(Long srlm_rejected_qty) {
		this.srlm_rejected_qty = srlm_rejected_qty;
	}

	public Long getSrlm_short_sell() {
		return srlm_short_sell;
	}

	public void setSrlm_short_sell(Long srlm_short_sell) {
		this.srlm_short_sell = srlm_short_sell;
	}

	public Long getSrlm_delvered_order() {
		return srlm_delvered_order;
	}

	public void setSrlm_delvered_order(Long srlm_delvered_order) {
		this.srlm_delvered_order = srlm_delvered_order;
	}

	public Long getSrlm_partial_delvered_order() {
		return srlm_partial_delvered_order;
	}

	public void setSrlm_partial_delvered_order(Long srlm_partial_delvered_order) {
		this.srlm_partial_delvered_order = srlm_partial_delvered_order;
	}

	public Long getWcd_delivered_qty() {
		return wcd_delivered_qty;
	}

	public void setWcd_delivered_qty(Long wcd_delivered_qty) {
		this.wcd_delivered_qty = wcd_delivered_qty;
	}

	public Long getWcd_rejected_qty() {
		return wcd_rejected_qty;
	}

	public void setWcd_rejected_qty(Long wcd_rejected_qty) {
		this.wcd_rejected_qty = wcd_rejected_qty;
	}

	public Long getWcd_short_sell() {
		return wcd_short_sell;
	}

	public void setWcd_short_sell(Long wcd_short_sell) {
		this.wcd_short_sell = wcd_short_sell;
	}

	public Long getWcd_delvered_order() {
		return wcd_delvered_order;
	}

	public void setWcd_delvered_order(Long wcd_delvered_order) {
		this.wcd_delvered_order = wcd_delvered_order;
	}

	public Long getWcd_partial_delvered_order() {
		return wcd_partial_delvered_order;
	}

	public void setWcd_partial_delvered_order(Long wcd_partial_delvered_order) {
		this.wcd_partial_delvered_order = wcd_partial_delvered_order;
	}

	public Long getSulm_ready_to_delivered_qty() {
		return sulm_ready_to_delivered_qty;
	}

	public void setSulm_ready_to_delivered_qty(Long sulm_ready_to_delivered_qty) {
		this.sulm_ready_to_delivered_qty = sulm_ready_to_delivered_qty;
	}

	public Long getSulm_ready_to_rejected_qty() {
		return sulm_ready_to_rejected_qty;
	}

	public void setSulm_ready_to_rejected_qty(Long sulm_ready_to_rejected_qty) {
		this.sulm_ready_to_rejected_qty = sulm_ready_to_rejected_qty;
	}

	public Long getSrlm_ready_to_delivered_qty() {
		return srlm_ready_to_delivered_qty;
	}

	public void setSrlm_ready_to_delivered_qty(Long srlm_ready_to_delivered_qty) {
		this.srlm_ready_to_delivered_qty = srlm_ready_to_delivered_qty;
	}

	public Long getSrlm_ready_to_rejected_qty() {
		return srlm_ready_to_rejected_qty;
	}

	public void setSrlm_ready_to_rejected_qty(Long srlm_ready_to_rejected_qty) {
		this.srlm_ready_to_rejected_qty = srlm_ready_to_rejected_qty;
	}

	public Long getWcd_ready_to_delivered_qty() {
		return wcd_ready_to_delivered_qty;
	}

	public void setWcd_ready_to_delivered_qty(Long wcd_ready_to_delivered_qty) {
		this.wcd_ready_to_delivered_qty = wcd_ready_to_delivered_qty;
	}

	public Long getWcd_ready_to_rejected_qty() {
		return wcd_ready_to_rejected_qty;
	}

	public void setWcd_ready_to_rejected_qty(Long wcd_ready_to_rejected_qty) {
		this.wcd_ready_to_rejected_qty = wcd_ready_to_rejected_qty;
	}

	public Long getSulm_stitched_qty() {
		return sulm_stitched_qty;
	}

	public void setSulm_stitched_qty(Long sulm_stitched_qty) {
		this.sulm_stitched_qty = sulm_stitched_qty;
	}

	public Long getSulm_delvered_stitched_order() {
		return sulm_delvered_stitched_order;
	}

	public void setSulm_delvered_stitched_order(Long sulm_delvered_stitched_order) {
		this.sulm_delvered_stitched_order = sulm_delvered_stitched_order;
	}

	public Long getSulm_partial_delvered_stitched_order() {
		return sulm_partial_delvered_stitched_order;
	}

	public void setSulm_partial_delvered_stitched_order(Long sulm_partial_delvered_stitched_order) {
		this.sulm_partial_delvered_stitched_order = sulm_partial_delvered_stitched_order;
	}

	public Long getSulm_ready_to_delivered_order() {
		return sulm_ready_to_delivered_order;
	}

	public void setSulm_ready_to_delivered_order(Long sulm_ready_to_delivered_order) {
		this.sulm_ready_to_delivered_order = sulm_ready_to_delivered_order;
	}

	public Long getSulm_partial_ready_to_delivered_order() {
		return sulm_partial_ready_to_delivered_order;
	}

	public void setSulm_partial_ready_to_delivered_order(Long sulm_partial_ready_to_delivered_order) {
		this.sulm_partial_ready_to_delivered_order = sulm_partial_ready_to_delivered_order;
	}

	public Long getSrlm_stitched_qty() {
		return srlm_stitched_qty;
	}

	public void setSrlm_stitched_qty(Long srlm_stitched_qty) {
		this.srlm_stitched_qty = srlm_stitched_qty;
	}

	public Long getSrlm_delvered_stitched_order() {
		return srlm_delvered_stitched_order;
	}

	public void setSrlm_delvered_stitched_order(Long srlm_delvered_stitched_order) {
		this.srlm_delvered_stitched_order = srlm_delvered_stitched_order;
	}

	public Long getSrlm_partial_delvered_stitched_order() {
		return srlm_partial_delvered_stitched_order;
	}

	public void setSrlm_partial_delvered_stitched_order(Long srlm_partial_delvered_stitched_order) {
		this.srlm_partial_delvered_stitched_order = srlm_partial_delvered_stitched_order;
	}

	public Long getSrlm_ready_to_delivered_order() {
		return srlm_ready_to_delivered_order;
	}

	public void setSrlm_ready_to_delivered_order(Long srlm_ready_to_delivered_order) {
		this.srlm_ready_to_delivered_order = srlm_ready_to_delivered_order;
	}

	public Long getSrlm_partial_ready_to_delivered_order() {
		return srlm_partial_ready_to_delivered_order;
	}

	public void setSrlm_partial_ready_to_delivered_order(Long srlm_partial_ready_to_delivered_order) {
		this.srlm_partial_ready_to_delivered_order = srlm_partial_ready_to_delivered_order;
	}

	public Long getWcd_stitched_qty() {
		return wcd_stitched_qty;
	}

	public void setWcd_stitched_qty(Long wcd_stitched_qty) {
		this.wcd_stitched_qty = wcd_stitched_qty;
	}

	public Long getWcd_delvered_stitched_order() {
		return wcd_delvered_stitched_order;
	}

	public void setWcd_delvered_stitched_order(Long wcd_delvered_stitched_order) {
		this.wcd_delvered_stitched_order = wcd_delvered_stitched_order;
	}

	public Long getWcd_partial_delvered_stitched_order() {
		return wcd_partial_delvered_stitched_order;
	}

	public void setWcd_partial_delvered_stitched_order(Long wcd_partial_delvered_stitched_order) {
		this.wcd_partial_delvered_stitched_order = wcd_partial_delvered_stitched_order;
	}

	public Long getWcd_ready_to_delivered_order() {
		return wcd_ready_to_delivered_order;
	}

	public void setWcd_ready_to_delivered_order(Long wcd_ready_to_delivered_order) {
		this.wcd_ready_to_delivered_order = wcd_ready_to_delivered_order;
	}

	public Long getWcd_partial_ready_to_delivered_order() {
		return wcd_partial_ready_to_delivered_order;
	}

	public void setWcd_partial_ready_to_delivered_order(Long wcd_partial_ready_to_delivered_order) {
		this.wcd_partial_ready_to_delivered_order = wcd_partial_ready_to_delivered_order;
	}

	



}
