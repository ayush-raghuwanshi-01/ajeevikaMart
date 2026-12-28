package com.mapit.sup.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.CannotAcquireLockException;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ShgMasterRegistrationDetailsBean;
import com.mapit.sup.bean.SrlmFpoBean;
import com.mapit.sup.bean.SrlmPgBean;
import com.mapit.sup.bean.SrlmShgBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.dao.SHGDAO;
import com.mapit.sup.entity.FPOMasterEntity;
import com.mapit.sup.entity.PGMasterEntity;
import com.mapit.sup.entity.SrlmSHG;
/*import com.mapit.sup.entity.SulmSHG;*/
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.SchoolSessionMasterConfigRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.SHGService;
import com.mapit.sup.util.SUPUtil;

@Repository
public class SHGDAOImpl implements SHGDAO {

	public static final Logger logger = LoggerFactory.getLogger(SHGDAOImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private ConvertService convertService;

	@Autowired
	SHGService sHGService;

	@Autowired
	UserRepository userRepository;

	@Autowired
	SchoolSessionMasterConfigRepository schoolSessionMasterConfigRepository;

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	private static String TBL_COLUNM_SRLM_FPO_MASTER = "A.id,A.fpo_group_code,A.fpo_name,A.fpo_active,A.demographyid,A.fpo_contact_no,A.district_demography_id,A.is_approved,A.approved_by,A.approved_date";
	private static String TBL_COLUNM_SRLM_PG_MASTER = "A.id,A.pg_group_code,A.pg_name,A.pg_active,A.demographyid,A.pg_contact_no,A.district_demography_id,A.is_approved,A.approved_by,A.approved_date";
	private static String TBL_COLUNM_SRLM_SHG_MASTER = "A.id,A.shg_group_code,A.entity_code,A.group_name,A.group_formation_date,A.bank_code,A.bank_branch_code,A.bank_account_no,A.op_date_of_account,A.meeting_frequency,A.usual_amount_of_saving,A.cooption_date,A.shg_active,comp_status,SC.is_interested_for_stiching,SC.stiching_capacity,A.demographyid,A.per_member_capacity,SC.mobile_no,A.shg_name_ac_updated,A.district_demography_id,A.block_demography_id,A.localbody_demography_id,SC.is_approved,SC.approved_by,SC.approved_date,SC.new_mobile_no,SC.request_date,SC.approve_remark,A.shg_owner_name,A.shg_owner_designation,SC.session_id,SC.shg_group_code,A.pay_vendor_id";
	private static String TBL_COLUNM_SULM_SHG_MASTER = "A.id,A.shg_group_code,A.shg_name,A.shg_dof,A.shg_address,A.shg_contact_no,A.new_shg_contact_no,A.shg_account_no,A.shg_type,A.bank_code,A.branch_code,A.account_opn_date,A.formed_under,A.created_by,A.doe,A.ulb_code,A.state_code,A.is_deleted,A.district_code,A.shg_activity_code,A.shg_rf_received,A.shg_rf_eligible,A.shg_name_ac_updated,SC.is_interested_for_stiching,SC.stiching_capacity,A.demographyid,A.district_demography_id,A.block_demography_id,A.localbody_demography_id,A.per_member_capacity,SC.is_approved,SC.approved_by,SC.approved_date,SC.request_date,SC.approve_remark,A.shg_owner_name,A.shg_owner_designation,SC.session_id,SC.shg_group_code,A.pay_vendor_id";
	private static String TBL_COLUNM_WCD_SHG_MASTER = "A.id,A.shg_group_code, A.shg_name,A.shg_name,A.shg_address,A.shg_contact_no,A.new_shg_contact_no,A.account_no,A.shg_type,A.bank_name,A.branch_name,A.ifsc_code,A.branch_address,A.is_deleted,SC.is_interested_for_stiching,SC.stiching_capacity, A.demographyid,A.per_member_capacity,A.state_demography_id,A.district_demography_id,A.localbody_demography_id,A.block_demography_id,A.panchayat_demography_id,A.village_demography_id,SC.is_approved,SC.approved_by,SC.approved_date,A.onboarding_date,SC.request_date,SC.approve_remark,A.shg_owner_name,A.shg_owner_designation,SC.session_id,SC.shg_group_code,A.pay_vendor_id";

	private static final RowMapper<FPOMasterEntity> SrlmFPOsROWMAPPER = new RowMapper<FPOMasterEntity>() {
		@Override
		public FPOMasterEntity mapRow(ResultSet rowSet, int rowNum) throws SQLException {
			FPOMasterEntity entity = new FPOMasterEntity();
			entity.setId(rowSet.getLong("id"));
			entity.setFpoGroupCode(rowSet.getString("fpo_group_code"));
			entity.setFpo(rowSet.getString("fpo_name"));
			entity.setFpoActive(rowSet.getString("fpo_active"));
			entity.setFpoContactNo(rowSet.getString("fpo_contact_no"));
			// entity.setStateDemographyId(rowSet.getLong("state_demography_id"));
			// entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
			// entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
			// entity.setVillageDemographyId(rowSet.getLong("village_demography_id"));
			entity.setDemographyid(rowSet.getLong("demographyid"));
			entity.setIsApproved(rowSet.getString("is_approved"));
			entity.setApprovedBy(rowSet.getLong("approved_by"));
			entity.setApprovedDate(rowSet.getDate("approved_date"));
			// entity.setRequestDate(rowSet.getDate("request_date"));

			return entity;
		}
	};

	private static final RowMapper<PGMasterEntity> SrlmPGsROWMAPPER = new RowMapper<PGMasterEntity>() {
		@Override
		public PGMasterEntity mapRow(ResultSet rowSet, int rowNum) throws SQLException {
			PGMasterEntity entity = new PGMasterEntity();
			entity.setId(rowSet.getLong("id"));
			entity.setPgGroupCode(rowSet.getString("pg_group_code"));
			entity.setPgName(rowSet.getString("pg_name"));
			entity.setPgActive(rowSet.getString("pg_active"));
			entity.setPgContactNo(rowSet.getString("pg_contact_no"));
			// entity.setStateDemographyId(rowSet.getLong("state_demography_id"));
			// entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
			// entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
			// entity.setVillageDemographyId(rowSet.getLong("village_demography_id"));
			entity.setDemographyid(rowSet.getLong("demographyid"));
			entity.setIsApproved(rowSet.getString("is_approved"));
			entity.setApprovedBy(rowSet.getLong("approved_by"));
			entity.setApprovedDate(rowSet.getDate("approved_date"));
			// entity.setRequestDate(rowSet.getDate("request_date"));

			return entity;
		}
	};
//******************************viewSHG ROWMAPPER************************************************
	private static final RowMapper<SrlmSHG> SrlmSHGsROWMAPPER = new RowMapper<SrlmSHG>() {
		@Override
		public SrlmSHG mapRow(ResultSet rowSet, int rowNum) throws SQLException {
			SrlmSHG entity = new SrlmSHG();
			entity.setId(rowSet.getLong("id"));
			entity.setShgGroupCode(rowSet.getString("shg_group_code"));
			entity.setEntityCode(rowSet.getString("entity_code"));
			entity.setGroupName(rowSet.getString("group_name"));
			entity.setGroupFormationDate(rowSet.getString("group_formation_date"));
			entity.setBankCode(rowSet.getString("bank_code"));
			entity.setBankBranchCode(rowSet.getString("bank_branch_code"));
			entity.setBankAccountNo(rowSet.getString("bank_account_no"));
			entity.setOpDateOfAccount(rowSet.getString("op_date_of_account"));
			entity.setMeetingFrequency(rowSet.getString("meeting_frequency"));
			entity.setUsualAmountOfSaving(rowSet.getString("usual_amount_of_saving"));
			entity.setCooptionDate(rowSet.getString("cooption_date"));
			entity.setShgActive(rowSet.getString("shg_active"));
			entity.setCompStatus(rowSet.getString("comp_status"));
			entity.setShgNameAcUpdated(rowSet.getString("shg_name_ac_updated"));
//			entity.setIsInterestedForStiching(rowSet.getLong("is_interested_for_stiching"));
//			entity.setStichingCapacity(rowSet.getLong("stiching_capacity"));
			entity.setPerMemberCapacity(rowSet.getLong("per_member_capacity"));
			entity.setMobileNo(rowSet.getString("mobile_no"));
			entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
			entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
			entity.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
			entity.setDemographyid(rowSet.getLong("demographyid"));
//			entity.setIsApproved(rowSet.getString("is_approved"));
//			entity.setApprovedBy(rowSet.getLong("approved_by"));
//			entity.setApprovedDate(rowSet.getDate("approved_date"));
//			entity.setNewMobileNo(rowSet.getString("new_mobile_no"));
//			entity.setRequestDate(rowSet.getDate("request_date"));
//			entity.setApproveRemark(rowSet.getString("approve_remark"));
			entity.setShgOwnerName(rowSet.getString("shg_owner_name"));
			entity.setShgOwnerDesignation(rowSet.getString("shg_owner_designation"));
//			entity.setSessionId(rowSet.getLong("session_id"));
			entity.setPayVendorId(rowSet.getString("pay_vendor_id"));
			// java.util.Date uDate = res.getDate("entryDate");
			// java.sql.Date sDate = new java.sql.Date(uDate.getTime());
			return entity;
		}
	}; 

	//******************view all shg new*************************************************************
	private static final RowMapper<ShgMasterRegistrationDetailsBean> SHGMasterRegistrationROWMAPPER = new RowMapper<ShgMasterRegistrationDetailsBean>() {

    @Override
    public ShgMasterRegistrationDetailsBean mapRow(ResultSet rs, int rowNum) throws SQLException {
        ShgMasterRegistrationDetailsBean bean = new ShgMasterRegistrationDetailsBean();

        // ===================== SHG_MASTER columns =====================
        bean.setShgGroupCode(rs.getString("shg_group_code"));
        bean.setGroupName(rs.getString("group_name"));
        bean.setGroupFormationDate(rs.getString("group_formation_date"));
        bean.setBankCode(rs.getString("bank_code"));
        bean.setBankBranchCode(rs.getString("bank_branch_code"));
        bean.setBankAccountNo(rs.getString("bank_account_no"));
        bean.setOpDateOfAccount(rs.getString("op_date_of_account"));
        //bean.setMeetingFrequency(rs.getString("meeting_frequency"));
        bean.setShgActive(rs.getString("shg_active"));
        //bean.setShgNameAcUpdated(rs.getString("shg_name_ac_updated"));
        //bean.setUsualAmountOfSaving(rs.getString("usual_amount_of_saving"));
        bean.setDemographyid(rs.getLong("demographyid"));
        bean.setDistrictName(rs.getString("district_name"));
        bean.setBlockName(rs.getString("block_name"));
        bean.setDistrictDemographyId(rs.getLong("district_demography_id"));
        bean.setBlockDemographyId(rs.getLong("block_demography_id"));
        bean.setLocalbodyDemographyId(rs.getLong("localbody_demography_id"));
        bean.setShgOwnerName(rs.getString("shg_owner_name"));
        bean.setShgOwnerDesignation(rs.getString("shg_owner_designation"));
        bean.setIsApproved(rs.getString("is_approved"));
        
        //bean.setPayVendorId(rs.getString("pay_vendor_id"));

        // ===================== SHG_REGISTRATION_DETAILS columns =====================
//        ShgMasterRegistrationDetailsBean regBean = new ShgMasterRegistrationDetailsBean();
//        bean.setRegistrationId(rs.getInt("registration_id"));
        bean.setRegShgGroupCode(rs.getString("reg_shg_group_code"));
        bean.setShgGroupNameRegistration(rs.getString("shg_group_name_registration"));
        bean.setRegMobileNo(rs.getString("reg_mobile_no"));
        bean.setAltMobileNo(rs.getString("alt_mobile_no"));
        bean.setMobileHolderName(rs.getString("mobile_holder_name"));
        bean.setMobileHolderDesignation(rs.getString("mobile_holder_designation"));
        bean.setIsWorkWithSrlmonwheels(rs.getBoolean("is_work_with_srlmonwheels"));
        bean.setBankId(rs.getInt("bank_id"));
        bean.setStateId(rs.getInt("state_id"));
        bean.setDistrictId(rs.getInt("district_id"));
        bean.setBlockId(rs.getInt("block_id"));
        bean.setBankName(rs.getString("Bank"));
        bean.setRegistrationDate(rs.getString("registration_date"));
        bean.setIsApprovedByBlock(rs.getInt("is_approved_by_block"));
        bean.setIsApprovedByDistrict(rs.getInt("is_approved_by_district"));
        bean.setIsApprovedByState(rs.getInt("is_approved_by_state"));
        bean.setApprovedByBlockDate(rs.getTimestamp("approved_by_block_date"));
        bean.setApprovedByDistrictDate(rs.getTimestamp("approved_by_district_date"));
        bean.setApprovedByStateDate(rs.getTimestamp("approved_by_state_date"));
        bean.setApprovedByBlockUserId(rs.getString("approved_by_block_user_id"));
        bean.setApprovedByDistrictUserId(rs.getString("approved_by_district_user_id"));
        bean.setApprovedByStateUserId(rs.getString("approved_by_state_user_id"));
        bean.setCreatedDate(rs.getString("created_date"));
        bean.setCreatedBy(rs.getString("created_by"));
        bean.setModifiedDate(rs.getTimestamp("modified_date"));
        bean.setModifiedBy(rs.getString("modified_by"));
        bean.setFyId(rs.getInt("fy_id"));
        bean.setFlag1(rs.getString("flag_1"));
        bean.setFlag2(rs.getString("flag_2"));
        bean.setFlag3(rs.getString("flag_3"));
        bean.setRemarkByState(rs.getString("remark_by_state"));
        bean.setRemarkByDistrict(rs.getString("remark_by_district"));
        bean.setRemarkByBlock(rs.getString("remark_by_block"));

		// district and block level officer details
		bean.setBlockOfficerName(rs.getString("block_officer_name"));
		bean.setBlockOfficerContactNumber(rs.getString("block_officer_contact"));
		bean.setBlockOfficerDesignation(rs.getString("block_officer_designation"));
		bean.setDistrictOfficerName(rs.getString("district_officer_name"));
		bean.setDistrictOfficerContactNumber(rs.getString("district_officer_contact"));
		bean.setDistrictOfficerDesignation(rs.getString("district_officer_designation"));
        return bean;
    }
}; 

//************************************************************************************


	
	
//************************************************************************************
	
//**************************viewAllSHG rowmapper**************************************
//	private static final RowMapper<SrlmSHG> SrlmSHGsROWMAPPER = new RowMapper<SrlmSHG>() {
//	    @Override
//	    public SrlmSHG mapRow(ResultSet rowSet, int rowNum) throws SQLException {
//	        SrlmSHG entity = new SrlmSHG();
//	        entity.setId(rowSet.getLong("id"));
//	        entity.setShgGroupCode(rowSet.getString("shg_group_code"));
//	        entity.setEntityCode(rowSet.getString("entity_code"));
//	        entity.setGroupName(rowSet.getString("group_name"));
//	        entity.setGroupFormationDate(rowSet.getString("group_formation_date"));
//	        entity.setBankCode(rowSet.getString("bank_code"));
//	        entity.setBankBranchCode(rowSet.getString("bank_branch_code"));
//	        entity.setBankAccountNo(rowSet.getString("bank_account_no"));
//	        entity.setOpDateOfAccount(rowSet.getString("op_date_of_account"));
//	        entity.setMeetingFrequency(rowSet.getString("meeting_frequency"));
//	        entity.setUsualAmountOfSaving(rowSet.getString("usual_amount_of_saving"));
//	        entity.setCooptionDate(rowSet.getString("cooption_date"));
//	        entity.setShgActive(rowSet.getString("shg_active"));
//	        entity.setCompStatus(rowSet.getString("comp_status"));
//	        entity.setShgNameAcUpdated(rowSet.getString("shg_name_ac_updated"));
//	        entity.setPerMemberCapacity(rowSet.getLong("per_member_capacity"));
//	        entity.setMobileNo(rowSet.getString("mobile_no"));
//	        entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
//	        entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
//	        entity.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
//	        entity.setDemographyid(rowSet.getLong("demographyid"));
//	        entity.setIsApproved(rowSet.getString("is_approved"));
//	        entity.setApprovedBy(rowSet.getLong("approved_by"));
//	        entity.setApprovedDate(rowSet.getDate("approved_date"));
//	        entity.setNewMobileNo(rowSet.getString("new_mobile_no"));
//	        entity.setRequestDate(rowSet.getDate("request_date"));
//	        entity.setApproveRemark(rowSet.getString("approve_remark"));
//	        entity.setShgOwnerName(rowSet.getString("shg_owner_name"));
//	        entity.setShgOwnerDesignation(rowSet.getString("shg_owner_designation"));
//	        entity.setPayVendorId(rowSet.getString("pay_vendor_id"));
//	        return entity;
//	    }
//	};

//************************************************************************************
	/*
	 * private static final RowMapper<SulmSHG> SulmSHGsROWMAPPER = new
	 * RowMapper<SulmSHG>() {
	 * 
	 * @Override public SulmSHG mapRow(ResultSet rowSet, int rowNum) throws
	 * SQLException {
	 * 
	 * SulmSHG entity = new SulmSHG();
	 * 
	 * System.out.println("SULM ID - " + rowSet.getLong("id"));
	 * entity.setId(rowSet.getLong("id"));
	 * entity.setShgGroupCode(rowSet.getString("shg_group_code"));
	 * entity.setShgName(rowSet.getString("shg_name"));
	 * entity.setShgDof(rowSet.getDate("shg_dof"));
	 * entity.setShgAddress(rowSet.getString("shg_address"));
	 * entity.setShgAccountNo(rowSet.getString("shg_account_no"));
	 * entity.setShgContactNo(rowSet.getString("shg_contact_no"));
	 * entity.setShgType(rowSet.getString("shg_type"));
	 * entity.setBranchCode(rowSet.getLong("branch_code"));
	 * entity.setBankCode(rowSet.getLong("bank_code"));
	 * entity.setAccountOpnDate(rowSet.getDate("account_opn_date"));
	 * entity.setFormedUnder(rowSet.getString("formed_under"));
	 * entity.setCreatedBy(rowSet.getString("created_by"));
	 * entity.setDoe(rowSet.getDate("doe"));
	 * entity.setUlbCode(rowSet.getLong("ulb_code"));
	 * entity.setStateCode(rowSet.getLong("state_code"));
	 * entity.setDistrictCode(rowSet.getLong("district_code"));
	 * entity.setShgRfReceived(rowSet.getString("shg_rf_received"));
	 * entity.setIsDeleted(rowSet.getLong("is_deleted"));
	 * entity.setShgActivityCode(rowSet.getLong("shg_activity_code"));
	 * entity.setShgRfEligible(rowSet.getString("shg_rf_eligible"));
	 * entity.setShgNameAcUpdated(rowSet.getString("shg_name_ac_updated"));
	 * entity.setIsInterestedForStiching(rowSet.getLong("is_interested_for_stiching"
	 * )); entity.setStichingCapacity(rowSet.getLong("stiching_capacity"));
	 * entity.setDemographyid(rowSet.getLong("demographyid"));
	 * entity.setPerMemberCapacity(rowSet.getLong("per_member_capacity"));
	 * entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
	 * entity.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
	 * entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
	 * entity.setIsApproved(rowSet.getString("is_approved"));
	 * entity.setApprovedBy(rowSet.getLong("approved_by"));
	 * entity.setApprovedDate(rowSet.getDate("approved_date"));
	 * entity.setNewShgContactNo(rowSet.getString("new_shg_contact_no"));
	 * entity.setRequestDate(rowSet.getDate("request_date"));
	 * entity.setApproveRemark(rowSet.getString("approve_remark"));
	 * entity.setShgOwnerName(rowSet.getString("shg_owner_name"));
	 * entity.setShgOwnerDesignation(rowSet.getString("shg_owner_designation")); if
	 * (rowSet.getString("session_id") != null) {
	 * entity.setSessionId(rowSet.getLong("session_id")); }
	 * entity.setPayVendorId(rowSet.getString("pay_vendor_id"));
	 * 
	 * return entity; } };
	 */

	/*
	 * private static final RowMapper<WcdSHG> WcdSHGsROWMAPPER = new
	 * RowMapper<WcdSHG>() {
	 * 
	 * @Override public WcdSHG mapRow(ResultSet rowSet, int rowNum) throws
	 * SQLException { WcdSHG entity = new WcdSHG();
	 * entity.setId(rowSet.getLong("id"));
	 * entity.setShgGroupCode(rowSet.getString("shg_group_code"));
	 * entity.setShgName(rowSet.getString("shg_name"));
	 * entity.setShgAuthPersonName(rowSet.getString("shg_name"));
	 * entity.setShgAddress(rowSet.getString("shg_address"));
	 * entity.setShgContactNo(rowSet.getString("shg_contact_no"));
	 * entity.setNewShgContactNo(rowSet.getString("new_shg_contact_no"));
	 * entity.setShgType(rowSet.getString("shg_type"));
	 * entity.setAccountNo(rowSet.getString("account_no"));
	 * entity.setBankName(rowSet.getString("bank_name"));
	 * entity.setBranchName(rowSet.getString("branch_name"));
	 * entity.setIfscCode(rowSet.getString("ifsc_code"));
	 * entity.setBranchAddress(rowSet.getString("branch_address"));
	 * entity.setIsDeleted(rowSet.getString("is_deleted"));
	 * entity.setIsInterestedForStiching(rowSet.getLong("is_interested_for_stiching"
	 * )); entity.setStichingCapacity(rowSet.getLong("stiching_capacity"));
	 * entity.setDemographyid(rowSet.getLong("demographyid"));
	 * entity.setPerMemberCapacity(rowSet.getLong("per_member_capacity"));
	 * entity.setStateDemographyId(rowSet.getLong("state_demography_id"));
	 * entity.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
	 * entity.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
	 * entity.setBlockDemographyId(rowSet.getLong("block_demography_id"));
	 * entity.setPanchayatDemographyId(rowSet.getLong("panchayat_demography_id"));
	 * entity.setVillageDemographyId(rowSet.getLong("village_demography_id"));
	 * entity.setIsApproved(rowSet.getString("is_approved"));
	 * entity.setApprovedBy(rowSet.getLong("approved_by"));
	 * entity.setApprovedDate(rowSet.getDate("approved_date"));
	 * entity.setOnboardingDate(rowSet.getDate("onboarding_date"));
	 * entity.setRequestDate(rowSet.getDate("request_date"));
	 * entity.setApproveRemark(rowSet.getString("approve_remark"));
	 * entity.setShgOwnerName(rowSet.getString("shg_owner_name"));
	 * entity.setShgOwnerDesignation(rowSet.getString("shg_owner_designation"));
	 * entity.setSessionId(rowSet.getLong("session_id"));
	 * entity.setPayVendorId(rowSet.getString("pay_vendor_id")); return entity; } };
	 */
//*****************************viewSHG count******************************************
/*	@Override
	public int getSRLMSHGsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

		int rowCounts = 0;
		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

/*		String compQuery = " WHERE 1 ";

		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery += SUPUtil.demoGraphyQuery(parentDemography);

		String searchBoxVal = requestMap.get("searchBoxVal".trim());
		if (searchBoxVal != null && !searchBoxVal.equals("")) {
			compQuery += " AND ( A.shg_group_code like  '%" + searchBoxVal.trim() + "%' OR A.group_name like  '%"
					+ searchBoxVal.trim() + "%' OR A.pay_vendor_id like '%" + searchBoxVal.trim()
					+ "%'  OR SC.mobile_no like  '%" + searchBoxVal.trim() + "%' ) ";
		}

		String isStitchingUniform = requestMap.get("isStitchingUniform".trim());
		if (isStitchingUniform != null && !isStitchingUniform.equals("")) {
			int isStitchingUniformInt = Integer.parseInt(isStitchingUniform);
			isStitchingUniformInt = (isStitchingUniformInt > 0) ? 1 : 0;
			compQuery += " AND SC.is_interested_for_stiching =" + isStitchingUniformInt;
		}

		String isApproved = requestMap.get("isApproved".trim());
		if (isApproved != null && !isApproved.equals("")) {
			isApproved = (isApproved.equalsIgnoreCase("Y")) ? "Y" : "N";
			compQuery += " AND SC.is_approved =  '" + isApproved + "'";
		}

		String district = requestMap.get("district");
		if (district != null && !district.equals("")) {
			compQuery += " AND A.district_demography_id = " + district;
		}

		String localbody = requestMap.get("localbody");
		if (localbody != null && !localbody.equals("")) {
			compQuery += " AND A.localbody_demography_id = " + localbody;
		}

		String block = requestMap.get("block");
		if (block != null && !block.equals("")) {
			compQuery += " AND A.block_demography_id = " + block;
		}

		String sessionId = requestMap.get("sessionId");
		if (sessionId != null && !sessionId.equals("")) {
			int session = Integer.parseInt(sessionId);
			compQuery += " AND SC.session_id =" + session;
		} else {
			compQuery += " AND SC.session_id =" + schoolSessionMasterConfigRepository.fetchDefaultSessionId();
		}

		int isSPFMSVendorIdInt = 0;
		String isSPFMSVendorId = requestMap.get("isSPFMSVendorId");
		if (isSPFMSVendorId != null && !isSPFMSVendorId.equals("")) {
			isSPFMSVendorIdInt = Integer.parseInt(isSPFMSVendorId);
			if (isSPFMSVendorIdInt == 1) {
				compQuery += " AND (A.pay_vendor_id is not null AND A.pay_vendor_id !='') ";
			} else {
				compQuery += " AND (A.pay_vendor_id is null OR A.pay_vendor_id ='') ";
			}

		}

		String sql = "SELECT  count(1) as cnt FROM " + Constants.tbl_srlm_shg_master + "  AS A " + " LEFT JOIN "
				+ Constants.demography + " AS B ON B.demographyid = A.demographyid" + " LEFT JOIN "
				+ Constants.demography + " AS D ON D.demographyid = A.district_demography_id " + " LEFT JOIN "
				+ Constants.tbl_shg_stitching_consent + " AS SC ON SC.shg_group_code = A.shg_group_code " + " "
				+ compQuery + "  ORDER BY D.demography_name_eng, B.demography_name_eng ";
		logger.debug("Fetch Department User SQL- " + sql);

		try {
			// entityList = jdbcTemplate.query(sql);
			rowCounts = jdbcTemplate.queryForObject(sql, Integer.class);
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}

		return rowCounts;
	} */
//************************viewAllSHG count***********************************************
	@Override
	public int getSRLMSHGsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
	        List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

	    int rowCounts = 0;

	    String compQuery = " WHERE 1 ";

	    // Apply demography filter
	    DemographyBean parentDemography = CommonData.getInstance().demography
	            .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	    compQuery += SUPUtil.demoGraphyQuery(parentDemography);

	    // Filters from requestMap
	    String searchBoxVal = requestMap.get("searchBoxVal");
	    if (searchBoxVal != null && !searchBoxVal.isEmpty()) {
	        compQuery += " AND (A.shg_group_code LIKE '%" + searchBoxVal.trim() + "%' " +
	                     "OR A.group_name LIKE '%" + searchBoxVal.trim() + "%' " +
	                     "OR A.pay_vendor_id LIKE '%" + searchBoxVal.trim() + "%' " +
	                     "OR A.mobile_no LIKE '%" + searchBoxVal.trim() + "%')";
	    }

	    String isApproved = requestMap.get("isApproved");
	    if (isApproved != null && !isApproved.isEmpty()) {
	        isApproved = isApproved.equalsIgnoreCase("Y") ? "Y" : "N";
	        compQuery += " AND A.is_approved = '" + isApproved + "'";
	    }

	    String district = requestMap.get("district");
	    if (district != null && !district.isEmpty()) {
	        compQuery += " AND A.district_demography_id = " + district;
	    }

	    String localbody = requestMap.get("localbody");
	    if (localbody != null && !localbody.isEmpty()) {
	        compQuery += " AND A.localbody_demography_id = " + localbody;
	    }

	    String block = requestMap.get("block");
	    if (block != null && !block.isEmpty()) {
	        compQuery += " AND A.block_demography_id = " + block;
	    }

	    String sql = "SELECT COUNT(1) AS cnt FROM srlm_shg_master AS A " +
	                 "LEFT JOIN demography AS B ON B.demographyid = A.demographyid " +
	                 "LEFT JOIN demography AS D ON D.demographyid = A.district_demography_id " +
	                 compQuery;

	    try {
	        rowCounts = jdbcTemplate.queryForObject(sql, Integer.class);
	    } catch (Exception e) {
	        logger.error("Error fetching SHG count: " + sql, e);
	    }

	    return rowCounts;
	} 
//*****************************************************************************************
//*****************************viewSHG*********************************************
/*	@Override
	public List<SrlmShgBean> getSRLMSHGsInformation(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> DemographyBeanList, Map<String, String> requestMap) {

		int size = pageable.getPageSize();
		int page = pageable.getPageNumber();
		int offset = (page == 0) ? page : ((size * page) - 1);
		Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

/*		String compQuery = " WHERE 1 ";

		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery += SUPUtil.demoGraphyQuery(parentDemography);

		String searchBoxVal = requestMap.get("searchBoxVal".trim());
		if (searchBoxVal != null && !searchBoxVal.equals("")) {
			compQuery += " AND ( A.shg_group_code like  '%" + searchBoxVal.trim() + "%' OR A.group_name like  '%"
					+ searchBoxVal.trim() + "%' OR A.pay_vendor_id like '%" + searchBoxVal.trim()
					+ "%'  OR SC.mobile_no like  '%" + searchBoxVal.trim() + "%' ) ";
		}

		String isStitchingUniform = requestMap.get("isStitchingUniform".trim());
		if (isStitchingUniform != null && !isStitchingUniform.equals("")) {
			int isStitchingUniformInt = Integer.parseInt(isStitchingUniform);
			isStitchingUniformInt = (isStitchingUniformInt > 0) ? 1 : 0;
			compQuery += " AND SC.is_interested_for_stiching =" + isStitchingUniformInt;
		}

		String isApproved = requestMap.get("isApproved".trim());
		if (isApproved != null && !isApproved.equals("")) {
			isApproved = (isApproved.equalsIgnoreCase("Y")) ? "Y" : "N";
			compQuery += " AND SC.is_approved =  '" + isApproved + "'";
		}

		String district = requestMap.get("district");
		if (district != null && !district.equals("")) {
			compQuery += " AND A.district_demography_id = " + district;
		}

		String localbody = requestMap.get("localbody");
		if (localbody != null && !localbody.equals("")) {
			compQuery += " AND A.localbody_demography_id = " + localbody;
		}

		String block = requestMap.get("block");
		if (block != null && !block.equals("")) {
			compQuery += " AND A.block_demography_id = " + block;
		}
		int session = 0;
		String sessionId = requestMap.get("sessionId");
		if (sessionId != null && !sessionId.equals("")) {
			session = Integer.parseInt(sessionId);
			compQuery += " AND SC.session_id =" + session;
		} else {
			compQuery += " AND SC.session_id =" + schoolSessionMasterConfigRepository.fetchDefaultSessionId();
			session = Integer.parseInt(schoolSessionMasterConfigRepository.fetchDefaultSessionId());
		}

		int isSPFMSVendorIdInt = 0;
		String isSPFMSVendorId = requestMap.get("isSPFMSVendorId");
		if (isSPFMSVendorId != null && !isSPFMSVendorId.equals("")) {
			isSPFMSVendorIdInt = Integer.parseInt(isSPFMSVendorId);
			if (isSPFMSVendorIdInt == 1) {
				compQuery += " AND (A.pay_vendor_id is NOT null AND A.pay_vendor_id !='' ) ";
			} else {
				compQuery += " AND (A.pay_vendor_id is null OR A.pay_vendor_id ='' ) ";
			}

		}

		String sql = "SELECT  " + TBL_COLUNM_SRLM_SHG_MASTER + " FROM " + Constants.tbl_srlm_shg_master + "  AS A "
				+ " LEFT JOIN " + Constants.demography + " AS B ON B.demographyid = A.demographyid" + " LEFT JOIN "
				+ Constants.demography + " AS D ON D.demographyid = A.district_demography_id " + " LEFT JOIN "
				+ Constants.tbl_shg_stitching_consent
				+ " AS SC ON SC.shg_group_code = A.shg_group_code AND SC.session_id= " + session + " " + compQuery
				+ "  ORDER BY D.demography_name_eng, B.demography_name_eng LIMIT ?,? ";
		logger.debug("Fetch Department User SQL- " + sql);

		List<SrlmSHG> entityList = new ArrayList<SrlmSHG>();
		try {
			entityList = jdbcTemplate.query(sql, new Object[] { offset, size }, SrlmSHGsROWMAPPER);
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}

		// Converting entity to bean
		List<SrlmShgBean> list = new ArrayList<SrlmShgBean>();

		for (SrlmSHG row : entityList) {
			index = index + 1;
			SrlmShgBean bean = convertService.srlmShgEntityToBean(row);

			// Set SHG Approve Permission
			String isPermissionToApprove = "N";
			if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					&& (bean.getIsApproved() != null && !bean.getIsApproved().equalsIgnoreCase("Y"))
					&& (bean.getIsInterestedForStiching() == 1) && parentDemography != null && // (
																								// (parentDemography.getDemographyTypeBean().getDemograpgyTypeId()
																								// ==Constants.DEMOGRAPHY_TYPEID_DISTRICT
																								// )
					(parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK))

			{
				isPermissionToApprove = "Y";
			}

			bean.setIsPermissionToApprove(isPermissionToApprove);

			String isPermissionToModify = "N";
			if (userProfileBean != null
					&& userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					&& parentDemography != null && ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT)))
			// || (parentDemography.getDemographyTypeBean().getDemograpgyTypeId()
			// ==Constants.DEMOGRAPHY_TYPEID_BLOCK )
			// ||
			// (userProfileBean.getUser().getUsername().equalsIgnoreCase("srlm_controllerfinance")))
			{
				isPermissionToModify = "Y";
			}

			bean.setIsPermissionToModify(isPermissionToModify);

			// bean.setListSrlmSHGMember(sHGService.fetchSrlmSHGMemberByShgGroupCode(bean.getShgGroupCode()));
			bean.setIndex(index);
			list.add(bean);
		}
		return list;
	} */
//****************************************************************************
//*****************************viewAllSHG****************************************
	
	@Override
	public List<SrlmShgBean> getSRLMSHGsInformation(Pageable pageable, ProfileBean userProfileBean,
	        List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

	    int size = pageable.getPageSize();
	    int page = pageable.getPageNumber();
	    int offset = page * size;
	    Long index = (long) offset;

	    String compQuery = " WHERE 1 ";

	    DemographyBean parentDemography = CommonData.getInstance().demography
	            .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	    compQuery += SUPUtil.demoGraphyQuery(parentDemography);

	    // Filters from requestMap
	    String searchBoxVal = requestMap.get("searchBoxVal");
	    if (searchBoxVal != null && !searchBoxVal.isEmpty()) {
	        compQuery += " AND (A.shg_group_code LIKE '%" + searchBoxVal.trim() + "%' " +
	                     "OR A.group_name LIKE '%" + searchBoxVal.trim() + "%' " +
	                     "OR A.pay_vendor_id LIKE '%" + searchBoxVal.trim() + "%' " +
	                     "OR A.mobile_no LIKE '%" + searchBoxVal.trim() + "%')";
	    }

	    String isApproved = requestMap.get("isApproved");
	    if (isApproved != null && !isApproved.isEmpty()) {
	        isApproved = isApproved.equalsIgnoreCase("Y") ? "Y" : "N";
	        compQuery += " AND A.is_approved = '" + isApproved + "'";
	    }

	    String district = requestMap.get("district");
	    if (district != null && !district.isEmpty()) {
	        compQuery += " AND A.district_demography_id = " + district;
	    }

	    String localbody = requestMap.get("localbody");
	    if (localbody != null && !localbody.isEmpty()) {
	        compQuery += " AND A.localbody_demography_id = " + localbody;
	    }

	    String block = requestMap.get("block");
	    if (block != null && !block.isEmpty()) {
	        compQuery += " AND A.block_demography_id = " + block;
	    }

	    String sql = "SELECT " +
	                 "A.id, A.shg_group_code, A.entity_code, A.group_name, A.group_formation_date, " +
	                 "A.bank_code, A.bank_branch_code, A.bank_account_no, A.op_date_of_account, " +
	                 "A.meeting_frequency, A.usual_amount_of_saving, A.cooption_date, A.shg_active, " +
	                 "A.comp_status, A.shg_name_ac_updated, A.per_member_capacity, A.mobile_no, " +
	                 "A.district_demography_id, A.block_demography_id, A.localbody_demography_id, " +
	                 "A.demographyid, A.is_approved, A.approved_by, A.approved_date, " +
	                 "A.new_mobile_no, A.request_date, A.approve_remark, A.shg_owner_name, " +
	                 "A.shg_owner_designation, A.pay_vendor_id " +
	                 "FROM srlm_shg_master AS A " +
	                 "LEFT JOIN demography AS B ON B.demographyid = A.demographyid " +
	                 "LEFT JOIN demography AS D ON D.demographyid = A.district_demography_id " +
	                 compQuery +
	                 " ORDER BY D.demography_name_eng, B.demography_name_eng " +
	                 "LIMIT ?, ?";

	    List<SrlmSHG> entityList = jdbcTemplate.query(sql, new Object[]{offset, size}, SrlmSHGsROWMAPPER);

	    // Convert to beans
	    List<SrlmShgBean> list = new ArrayList<>();
	    for (SrlmSHG row : entityList) {
	        index++;
	        SrlmShgBean bean = convertService.srlmShgEntityToBean(row);
	        bean.setIndex(index);
	        list.add(bean);
	    }

	    return list;
	}
	
	

	//**********************************view all shg (test v2 with shr ren details tbl*************************

	@Override
	public List<ShgMasterRegistrationDetailsBean> getSRLMSHGsInformationData(Pageable pageable, ProfileBean userProfileBean,
	        List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

	    int size = pageable.getPageSize();
	    int page = pageable.getPageNumber();
	    int offset = page * size;
//	    Long index = (long) offset;
	    Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

	    String compQuery = " WHERE 1 ";

	    DemographyBean parentDemography = CommonData.getInstance().demography
	            .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	    compQuery += SUPUtil.demoGraphyQuery(parentDemography);

	    // Filters from requestMap
	    String searchBoxVal = requestMap.get("searchBoxVal");
	    if (searchBoxVal != null && !searchBoxVal.isEmpty()) {
	        compQuery += " AND (A.shg_group_code LIKE '%" + searchBoxVal.trim() + "%' " +
	                     "OR A.group_name LIKE '%" + searchBoxVal.trim() + "%' " +
	                     "OR A.pay_vendor_id LIKE '%" + searchBoxVal.trim() + "%' " +
	                     "OR A.mobile_no LIKE '%" + searchBoxVal.trim() + "%')";
	    }

	    // COMMENT IT FOR STATUS FILTER 
//	    String isApproved = requestMap.get("isApproved");
//	    if (isApproved != null && !isApproved.isEmpty()) {
//	        isApproved = isApproved.equalsIgnoreCase("Y") ? "Y" : "N";
//	        compQuery += " AND A.is_approved = '" + isApproved + "'";
//	    }
	 // ================= STATUS FILTER =================

	    String status = requestMap.get("status");

	    if (status != null && !status.trim().isEmpty()
	            && !"All".equalsIgnoreCase(status.trim())) {

	        switch (status.trim()) {

	            case "Approved":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 1 " +
	                    " AND SC.is_approved_by_state = 1 ";
	                break;

	            case "Approved by Block":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 0 " +
	                    " AND SC.is_approved_by_state = 0 ";
	                break;

	            case "Approved by District":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 1 " +
	                    " AND SC.is_approved_by_state = 0 ";
	                break;

	            case "Pending at Block":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 0 " +
	                    " AND SC.is_approved_by_district = 0 " +
	                    " AND SC.is_approved_by_state = 0 ";
	                break;

	            case "Pending at District":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 0 " +
	                    " AND SC.is_approved_by_state = 0 ";
	                break;

	            case "Pending at State":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 1 " +
	                    " AND SC.is_approved_by_state = 0 ";
	                break;

	            case "Rejected by Block":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 2 ";
	                break;

	            case "Rejected by District":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 2 ";
	                break;

	            case "Rejected by State":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 1 " +
	                    " AND SC.is_approved_by_state = 2 ";
	                break;

	            default:
	                break;
	        }
	    }

	    String district = requestMap.get("district");
	    if (district != null && !district.isEmpty()) {
	        compQuery += " AND A.district_demography_id = " + district;
	    }

	    String localbody = requestMap.get("localbody");
	    if (localbody != null && !localbody.isEmpty()) {
	        compQuery += " AND A.localbody_demography_id = " + localbody;
	    }

//	    if(requestMap.get("isBlock").equals("Y")) 
//	    	if ("Y".equalsIgnoreCase(requestMap.get("isBlock"))){
//	    	 String block = requestMap.get("block");
//	 	    if (block != null && !block.isEmpty()) {
//	 	        compQuery += " AND A.block_demography_id = " + block;
//	 	    }
//	    }
	    
	 // ================= BLOCK FILTER =================

	    String block = requestMap.get("block");

	    if (block != null && !block.trim().isEmpty()) {

	        compQuery +=
	                " AND A.block_demography_id = "
	                + block.trim();
	    }

	    
	    String sql = "SELECT " +
	    	    // ===================== SHG_MASTER selected columns =====================
	    	    "A.shg_group_code, " +
	    	    "A.group_name, " +
	    	    "A.group_formation_date, " +
	    	    "A.bank_code, " +
	    	    "A.bank_branch_code, " +
	    	    "A.bank_account_no, " +
	    	    "A.op_date_of_account, " +
	    	    "A.shg_active, " +
	    	    "A.demographyid, " +
	    	    "A.district_demography_id, " +
	    	    "A.district_name, " +
	    	    "A.block_demography_id, " +
	    	    "A.block_name, " +
	    	    "A.localbody_demography_id, " +
	    	    "A.shg_owner_name, " +
	    	    "A.shg_owner_designation, " +
	    	    "A.is_approved, " +
	    	    "C.Bank, "

				// ===================== NEW: BLOCK AND DISTRICT OFFICER DETAILS =====================
				+ "UB.name AS block_officer_name, "
				+ "UB.mobile_no AS block_officer_contact, "
				+ "UD.name AS district_officer_name, "
				+ "UD.mobile_no AS district_officer_contact, "
				// ===================== BLOCK AND DISTRICT OFFICER DESIGNATION =====================

				+ "(SELECT UDB.designation "
				+ " FROM tbl_department_user AS UDB "
				+ " WHERE UDB.user_id = SC.approved_by_block_user_id "
				+ " OR UDB.demography_id = A.block_demography_id "
				+ " ORDER BY UDB.sed_id DESC LIMIT 1"
				+ ") AS block_officer_designation, "

				+ "(SELECT UDD.designation "
				+ " FROM tbl_department_user AS UDD "
				+ " WHERE UDD.user_id = SC.approved_by_district_user_id "
				+ " OR UDD.demography_id = A.district_demography_id "
				+ " ORDER BY UDD.sed_id DESC LIMIT 1"
				+ ") AS district_officer_designation, "


		// ===================== SHG_REGISTRATION_DETAILS =====================
//	    	    "SC.registration_id, "
	    	   + "SC.shg_group_code AS reg_shg_group_code, " +
	    	    "SC.shg_group_name AS shg_group_name_registration, " +
	    	    "SC.mobile_no AS reg_mobile_no, " +
	    	    "SC.alt_mobile_no, " +
	    	    "SC.mobile_holder_name, " +
	    	    "SC.mobile_holder_designation, " +
	    	    "SC.is_work_with_srlmonwheels, " +
	    	    "SC.bank_id, " +
	    	    "SC.state_id, " +
	    	    "SC.district_id, " +
	    	    "SC.block_id, " +
	    	    "SC.registration_date, " +
	    	    "SC.is_approved_by_block, " +
	    	    "SC.is_approved_by_district, " +
	    	    "SC.is_approved_by_state, " +
	    	    "SC.approved_by_block_date, " +
	    	    "SC.approved_by_district_date, " +
	    	    "SC.approved_by_state_date, " +
	    	    "SC.approved_by_block_user_id, " +
	    	    "SC.approved_by_district_user_id, " +
	    	    "SC.approved_by_state_user_id, " +
	    	    "SC.created_date, " +
	    	    "SC.created_by, " +
	    	    "SC.modified_date, " +
	    	    "SC.modified_by, " +
	    	    "SC.fy_id, " +
	    	    "SC.flag_1, " +
	    	    "SC.flag_2, " +
	    	    "SC.flag_3, " +
	    	    "SC.remark_by_state, " +
	    	    "SC.remark_by_district, " +
	    	    "SC.remark_by_block " +
	    		"FROM srlm_shg_master AS A " +
	    		    	    "INNER JOIN tbl_shg_registration_details AS SC ON A.shg_group_code = SC.shg_group_code " +  //added
	    		            "LEFT JOIN m_bank AS C ON SC.bank_id = C.id " +
	    		    	    "LEFT JOIN demography AS B ON B.demographyid = A.demographyid " +
	    		    	    "LEFT JOIN demography AS D ON D.demographyid = A.district_demography_id "
				// ===================== NEW: OFFICER USER JOINS =====================
				+ "LEFT JOIN users AS UB "
				+ "ON UB.id = SC.approved_by_block_user_id "

				+ "LEFT JOIN users AS UD "
				+ "ON UD.id = SC.approved_by_district_user_id " +
	    		    	    compQuery +
	    		    	    " ORDER BY COALESCE(SC.created_date, SC.registration_date) DESC, SC.shg_group_code DESC " +
	    		    	    "LIMIT ?, ?";
	    

	    //List<SrlmSHG> entityList = jdbcTemplate.query(sql, new Object[]{offset, size}, SrlmSHGsROWMAPPER);
	    List<ShgMasterRegistrationDetailsBean> entityList = jdbcTemplate.query(sql, new Object[]{offset, size}, SHGMasterRegistrationROWMAPPER);
	
	    List<ShgMasterRegistrationDetailsBean> entityList2 = new ArrayList<>();
	    for (int i = 0; i < entityList.size(); i++) {
			index = index +1;
			ShgMasterRegistrationDetailsBean o = (ShgMasterRegistrationDetailsBean)entityList.get(i);
			o.setIndex(index);
			entityList2.add(o);
		}
	    
	    


	    return entityList2;
	}
	
	// add new method
	
	@Override
	public int getSRLMSHGsInformationDataCount(
	        Pageable pageable,
	        ProfileBean userProfileBean,
	        List<DemographyBean> demographyBeanList,
	        Map<String, String> requestMap) {

	    String compQuery = " WHERE 1 ";

	    DemographyBean parentDemography =
	            CommonData.getInstance().demography
	                    .get(userProfileBean.getOffice()
	                            .getDemography()
	                            .getDemoGraphyId());

	    compQuery += SUPUtil.demoGraphyQuery(parentDemography);

	    // ================= SEARCH FILTER =================

	    String searchBoxVal = requestMap.get("searchBoxVal");

	    if (searchBoxVal != null && !searchBoxVal.trim().isEmpty()) {

	        compQuery +=
	                " AND (A.shg_group_code LIKE '%"
	                + searchBoxVal.trim()
	                + "%' "
	                + "OR A.group_name LIKE '%"
	                + searchBoxVal.trim()
	                + "%' "
	                + "OR A.pay_vendor_id LIKE '%"
	                + searchBoxVal.trim()
	                + "%' "
	                + "OR A.mobile_no LIKE '%"
	                + searchBoxVal.trim()
	                + "%')";
	    }

	    // ================= APPROVAL FILTER =================

//	    String isApproved = requestMap.get("isApproved");
//
//	    if (isApproved != null && !isApproved.trim().isEmpty()) {
//
//	        isApproved = isApproved.equalsIgnoreCase("Y")
//	                ? "Y"
//	                : "N";
//
//	        compQuery +=
//	                " AND A.is_approved = '"
//	                + isApproved
//	                + "'";
//	    }
	    
	 // ================= STATUS FILTER =================

	    String status = requestMap.get("status");

	    if (status != null && !status.trim().isEmpty()
	            && !"All".equalsIgnoreCase(status.trim())) {

	        switch (status.trim()) {

	            case "Approved":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 1 " +
	                    " AND SC.is_approved_by_state = 1 ";
	                break;

	            case "Approved by Block":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 0 " +
	                    " AND SC.is_approved_by_state = 0 ";
	                break;

	            case "Approved by District":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 1 " +
	                    " AND SC.is_approved_by_state = 0 ";
	                break;

	            case "Pending at Block":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 0 " +
	                    " AND SC.is_approved_by_district = 0 " +
	                    " AND SC.is_approved_by_state = 0 ";
	                break;

	            case "Pending at District":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 0 " +
	                    " AND SC.is_approved_by_state = 0 ";
	                break;

	            case "Pending at State":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 1 " +
	                    " AND SC.is_approved_by_state = 0 ";
	                break;

	            case "Rejected by Block":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 2 ";
	                break;

	            case "Rejected by District":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 2 ";
	                break;

	            case "Rejected by State":
	                compQuery +=
	                    " AND SC.is_approved_by_block = 1 " +
	                    " AND SC.is_approved_by_district = 1 " +
	                    " AND SC.is_approved_by_state = 2 ";
	                break;

	            default:
	                break;
	        }
	    }

	    // ================= DISTRICT FILTER =================

	    String district = requestMap.get("district");

	    if (district != null && !district.trim().isEmpty()) {

	        compQuery +=
	                " AND A.district_demography_id = "
	                + district;
	    }

	    // ================= LOCAL BODY FILTER =================

	    String localbody = requestMap.get("localbody");

	    if (localbody != null && !localbody.trim().isEmpty()) {

	        compQuery +=
	                " AND A.localbody_demography_id = "
	                + localbody;
	    }

	    // ================= BLOCK FILTER =================

//	    if ("Y".equalsIgnoreCase(requestMap.get("isBlock"))) {
//
//	        String block = requestMap.get("block");
//
//	        if (block != null && !block.trim().isEmpty()) {
//
//	            compQuery +=
//	                    " AND A.block_demography_id = "
//	                    + block;
//	        }
//	    }
	    
	 // ================= BLOCK FILTER =================

	    String block = requestMap.get("block");

	    if (block != null && !block.trim().isEmpty()) {

	        compQuery +=
	                " AND A.block_demography_id = "
	                + block.trim();
	    }

	    // ================= COUNT QUERY =================

	    String sql =
	            "SELECT COUNT(1) "
	            + "FROM srlm_shg_master AS A "
	            + "INNER JOIN tbl_shg_registration_details AS SC "
	            + "ON A.shg_group_code = SC.shg_group_code "
	            + "LEFT JOIN m_bank AS C "
	            + "ON SC.bank_id = C.id "
	            + "LEFT JOIN demography AS B "
	            + "ON B.demographyid = A.demographyid "
	            + "LEFT JOIN demography AS D "
	            + "ON D.demographyid = A.district_demography_id "
	            + compQuery;

	    logger.debug("Fetch SRLM SHG Count SQL - " + sql);

	    Integer count = jdbcTemplate.queryForObject(
	            sql,
	            Integer.class
	    );

	    return count != null ? count : 0;
	}
	



//*******************************************************************************
	/*
	 * @Override public int getWCDSHGsInformationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) { int rowCounts = 0; String compQuery =
	 * " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal".trim()); if (searchBoxVal
	 * != null && !searchBoxVal.equals("")) { compQuery +=
	 * " AND ( A.shg_group_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_name like  '%" + searchBoxVal.trim() +
	 * "%'  OR A.shg_contact_no like  '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String isStitchingUniform = requestMap.get("isStitchingUniform".trim()); if
	 * (isStitchingUniform != null && !isStitchingUniform.equals("")) { int
	 * isStitchingUniformInt = Integer.parseInt(isStitchingUniform);
	 * isStitchingUniformInt = (isStitchingUniformInt > 0) ? 1 : 0; compQuery +=
	 * " AND SC.is_interested_for_stiching =  " + isStitchingUniformInt; }
	 * 
	 * String isApproved = requestMap.get("isApproved".trim()); if (isApproved !=
	 * null && !isApproved.equals("")) {
	 * 
	 * isApproved = (isApproved.equalsIgnoreCase("Y")) ? "Y" : "N"; compQuery +=
	 * " AND SC.is_approved =  '" + isApproved + "'"; } String district =
	 * requestMap.get("district"); if (district != null && !district.equals("")) {
	 * compQuery += " AND A.district_demography_id = " + district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { int session = Integer.parseInt(sessionId); compQuery
	 * += " AND SC.session_id =" + session; } else { compQuery +=
	 * " AND SC.session_id =" +
	 * schoolSessionMasterConfigRepository.fetchDefaultSessionId(); }
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " + Constants.tbl_wcd_shg_master +
	 * "  AS A " + " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demographyid" + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id "
	 * + " LEFT JOIN " + Constants.tbl_shg_stitching_consent +
	 * " AS SC ON SC.shg_group_code = A.shg_group_code " + " " + compQuery +
	 * "  ORDER BY D.demography_name_eng, B.demography_name_eng ";
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * try { // entityList = jdbcTemplate.query(sql); rowCounts =
	 * jdbcTemplate.queryForObject(sql, Integer.class); } catch
	 * (CannotAcquireLockException e) { logger.error("Unable to acquire the lock :["
	 * + sql + "]", e); } catch (DataAccessException e) {
	 * logger.error("Unable to access the table :[ " + sql + "] due to [" +
	 * e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * return rowCounts; }
	 */
	/*
	 * @Override public List<WCDShgBean> getWCDSHGsInformation(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) {
	 * 
	 * int size = pageable.getPageSize(); int page = pageable.getPageNumber(); int
	 * offset = (page == 0) ? page : ((size * page) - 1); Long index = (long)
	 * (pageable.getPageNumber() * pageable.getPageSize());
	 * 
	 * String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal".trim()); if (searchBoxVal
	 * != null && !searchBoxVal.equals("")) { compQuery +=
	 * " AND ( A.shg_group_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_name like  '%" + searchBoxVal.trim() +
	 * "%'  OR A.shg_contact_no like  '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String isStitchingUniform = requestMap.get("isStitchingUniform".trim()); if
	 * (isStitchingUniform != null && !isStitchingUniform.equals("")) { int
	 * isStitchingUniformInt = Integer.parseInt(isStitchingUniform);
	 * isStitchingUniformInt = (isStitchingUniformInt > 0) ? 1 : 0; compQuery +=
	 * " AND SC.is_interested_for_stiching =  " + isStitchingUniformInt; }
	 * 
	 * String isApproved = requestMap.get("isApproved".trim()); if (isApproved !=
	 * null && !isApproved.equals("")) { isApproved =
	 * (isApproved.equalsIgnoreCase("Y")) ? "Y" : "N"; compQuery +=
	 * " AND SC.is_approved =  '" + isApproved + "'"; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { int session = Integer.parseInt(sessionId); compQuery
	 * += " AND SC.session_id =" + session; } else { compQuery +=
	 * " AND SC.session_id =" +
	 * schoolSessionMasterConfigRepository.fetchDefaultSessionId(); }
	 * 
	 * String sql = "SELECT  " + TBL_COLUNM_WCD_SHG_MASTER + " FROM " +
	 * Constants.tbl_wcd_shg_master + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demographyid" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + " LEFT JOIN " +
	 * Constants.tbl_shg_stitching_consent +
	 * " AS SC ON SC.shg_group_code = A.shg_group_code " + " " + compQuery +
	 * "  ORDER BY D.demography_name_eng, B.demography_name_eng LIMIT ?,? ";
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * System.out.println("Fetch Department User SQL- " + sql);
	 * 
	 * List<WcdSHG> entityList = new ArrayList<WcdSHG>(); try { entityList =
	 * jdbcTemplate.query(sql, new Object[] { offset, size }, WcdSHGsROWMAPPER); }
	 * catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * // Converting entity to bean List<WCDShgBean> list = new
	 * ArrayList<WCDShgBean>();
	 * 
	 * for (WcdSHG row : entityList) { WCDShgBean bean =
	 * convertService.WCDShgEntityToBean(row); //
	 * List<SulmShgBeneficiaryDetailsBean> beanList = //
	 * sHGService.fetchSulmSHGMemberByShgGroupCode(bean.getShgGroupCode()); //
	 * bean.setSulmShgBeneficiaryDetailsBeanList(beanList);
	 * 
	 * // Set SHG Approve Permission String isPermissionToApprove = "N"; if
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD) && (bean.getIsApproved() !=
	 * null && !bean.getIsApproved().equalsIgnoreCase("Y")) &&
	 * (bean.getIsInterestedForStiching() == 1) && parentDemography != null &&
	 * ((parentDemography .getDemographyTypeBean().getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToApprove = "Y"; }
	 * 
	 * bean.setIsPermissionToApprove(isPermissionToApprove);
	 * 
	 * String isPermissionToModify = "N";
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD) && parentDemography != null
	 * && ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT))) { isPermissionToModify = "Y"; }
	 * 
	 * bean.setIsPermissionToModify(isPermissionToModify); index = index + 1;
	 * bean.setIndex(index); list.add(bean); } return list; }
	 */
	/*
	 * @Override public int getSULMSHGsInformationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> demographyBeanList,
	 * Map<String, String> requestMap) {
	 * 
	 * int rowCounts = 0; String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal".trim()); if (searchBoxVal
	 * != null && !searchBoxVal.equals("")) { compQuery +=
	 * " AND ( A.shg_group_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.pay_vendor_id like '%" + searchBoxVal.trim() +
	 * "%'  OR A.shg_contact_no like  '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String isStitchingUniform = requestMap.get("isStitchingUniform".trim()); if
	 * (isStitchingUniform != null && !isStitchingUniform.equals("")) { int
	 * isStitchingUniformInt = Integer.parseInt(isStitchingUniform);
	 * isStitchingUniformInt = (isStitchingUniformInt > 0) ? 1 : 0; compQuery +=
	 * " AND SC.is_interested_for_stiching =  " + isStitchingUniformInt; }
	 * 
	 * String isApproved = requestMap.get("isApproved".trim()); if (isApproved !=
	 * null && !isApproved.equals("")) {
	 * 
	 * isApproved = (isApproved.equalsIgnoreCase("Y")) ? "Y" : "N"; compQuery +=
	 * " AND SC.is_approved =  '" + isApproved + "'"; } String district =
	 * requestMap.get("district"); if (district != null && !district.equals("")) {
	 * compQuery += " AND A.district_demography_id = " + district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { int session = Integer.parseInt(sessionId); compQuery
	 * += " AND SC.session_id =" + session; } else { compQuery +=
	 * " AND SC.session_id =" +
	 * schoolSessionMasterConfigRepository.fetchDefaultSessionId(); }
	 * 
	 * int isSPFMSVendorIdInt = 0; String isSPFMSVendorId =
	 * requestMap.get("isSPFMSVendorId"); if (isSPFMSVendorId != null &&
	 * !isSPFMSVendorId.equals("")) { isSPFMSVendorIdInt =
	 * Integer.parseInt(isSPFMSVendorId); if (isSPFMSVendorIdInt == 1) { compQuery
	 * += " AND (A.pay_vendor_id is not null AND A.pay_vendor_id !='') "; } else {
	 * compQuery += " AND (A.pay_vendor_id is null OR A.pay_vendor_id ='') "; }
	 * 
	 * }
	 * 
	 * String sql = "SELECT COUNT(1) as cnt FROM " + Constants.tbl_sulm_shg_master +
	 * "  AS A " + " LEFT JOIN " + Constants.demography +
	 * " AS B ON B.demographyid = A.demographyid" + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.district_demography_id "
	 * + " LEFT JOIN " + Constants.tbl_shg_stitching_consent +
	 * " AS SC ON SC.shg_group_code = A.shg_group_code " + " " + compQuery +
	 * "  ORDER BY D.demography_name_eng, B.demography_name_eng ";
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * 
	 * try { // entityList = jdbcTemplate.query(sql); rowCounts =
	 * jdbcTemplate.queryForObject(sql, Integer.class); } catch
	 * (CannotAcquireLockException e) { logger.error("Unable to acquire the lock :["
	 * + sql + "]", e); } catch (DataAccessException e) {
	 * logger.error("Unable to access the table :[ " + sql + "] due to [" +
	 * e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * return rowCounts;
	 * 
	 * }
	 */
	/*
	 * @Override public List<SulmShgBean> getSULMSHGsInformation(Pageable pageable,
	 * ProfileBean userProfileBean, List<DemographyBean> DemographyBeanList,
	 * Map<String, String> requestMap) { int size = pageable.getPageSize(); int page
	 * = pageable.getPageNumber(); int offset = (page == 0) ? page : ((size * page)
	 * - 1); Long index = (long) (pageable.getPageNumber() *
	 * pageable.getPageSize());
	 * 
	 * String compQuery = " WHERE 1 ";
	 * 
	 * 
	 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
	 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
	 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
	 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
	 * 
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography);
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal".trim()); if (searchBoxVal
	 * != null && !searchBoxVal.equals("")) { compQuery +=
	 * " AND ( A.shg_group_code like  '%" + searchBoxVal.trim() +
	 * "%' OR A.shg_name like  '%" + searchBoxVal.trim() +
	 * "%' OR A.pay_vendor_id like '%" + searchBoxVal.trim() +
	 * "%'  OR A.shg_contact_no like  '%" + searchBoxVal.trim() + "%' ) "; }
	 * 
	 * String isStitchingUniform = requestMap.get("isStitchingUniform".trim()); if
	 * (isStitchingUniform != null && !isStitchingUniform.equals("")) { int
	 * isStitchingUniformInt = Integer.parseInt(isStitchingUniform);
	 * isStitchingUniformInt = (isStitchingUniformInt > 0) ? 1 : 0; compQuery +=
	 * " AND SC.is_interested_for_stiching =  " + isStitchingUniformInt; }
	 * 
	 * String isApproved = requestMap.get("isApproved".trim()); if (isApproved !=
	 * null && !isApproved.equals("")) { isApproved =
	 * (isApproved.equalsIgnoreCase("Y")) ? "Y" : "N"; compQuery +=
	 * " AND SC.is_approved =  '" + isApproved + "'"; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.equals("")) { compQuery += " AND A.district_demography_id = " +
	 * district; }
	 * 
	 * String localbody = requestMap.get("localbody"); if (localbody != null &&
	 * !localbody.equals("")) { compQuery += " AND A.localbody_demography_id = " +
	 * localbody; }
	 * 
	 * String block = requestMap.get("block"); if (block != null &&
	 * !block.equals("")) { compQuery += " AND A.block_demography_id = " + block; }
	 * 
	 * String sessionId = requestMap.get("sessionId"); if (sessionId != null &&
	 * !sessionId.equals("")) { int session = Integer.parseInt(sessionId); compQuery
	 * += " AND SC.session_id =" + session; } else { compQuery +=
	 * " AND SC.session_id =" +
	 * schoolSessionMasterConfigRepository.fetchDefaultSessionId(); }
	 * 
	 * int isSPFMSVendorIdInt = 0; String isSPFMSVendorId =
	 * requestMap.get("isSPFMSVendorId"); if (isSPFMSVendorId != null &&
	 * !isSPFMSVendorId.equals("")) { isSPFMSVendorIdInt =
	 * Integer.parseInt(isSPFMSVendorId); if (isSPFMSVendorIdInt == 1) { compQuery
	 * += " AND (A.pay_vendor_id is not null AND A.pay_vendor_id !='') "; } else {
	 * compQuery += " AND (A.pay_vendor_id is null OR A.pay_vendor_id ='') "; }
	 * 
	 * }
	 * 
	 * String sql = "SELECT  " + TBL_COLUNM_SULM_SHG_MASTER + " FROM " +
	 * Constants.tbl_sulm_shg_master + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS B ON B.demographyid = A.demographyid" +
	 * " LEFT JOIN " + Constants.demography +
	 * " AS D ON D.demographyid = A.district_demography_id " + " LEFT JOIN " +
	 * Constants.tbl_shg_stitching_consent +
	 * " AS SC ON SC.shg_group_code = A.shg_group_code " + " " + compQuery +
	 * "  ORDER BY D.demography_name_eng, B.demography_name_eng LIMIT ?,? ";
	 * logger.debug("Fetch Department User SQL- " + sql);
	 * System.out.println("Fetch Department User SQL- " + sql);
	 * 
	 * List<SulmSHG> entityList = new ArrayList<SulmSHG>(); try { entityList =
	 * jdbcTemplate.query(sql, new Object[] { offset, size }, SulmSHGsROWMAPPER); }
	 * catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); }
	 * 
	 * // Converting entity to bean List<SulmShgBean> list = new
	 * ArrayList<SulmShgBean>();
	 * 
	 * for (SulmSHG row : entityList) { SulmShgBean bean =
	 * convertService.sulmShgEntityToBean(row); //
	 * List<SulmShgBeneficiaryDetailsBean> beanList = //
	 * sHGService.fetchSulmSHGMemberByShgGroupCode(bean.getShgGroupCode()); //
	 * bean.setSulmShgBeneficiaryDetailsBeanList(beanList);
	 * 
	 * // Set SHG Approve Permission String isPermissionToApprove = "N"; if
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM) && (bean.getIsApproved() !=
	 * null && !bean.getIsApproved().equalsIgnoreCase("Y")) &&
	 * (bean.getIsInterestedForStiching() == 1) && parentDemography != null &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) { isPermissionToApprove = "Y"; }
	 * 
	 * bean.setIsPermissionToApprove(isPermissionToApprove);
	 * 
	 * String isPermissionToModify = "N";
	 * 
	 * if (userProfileBean != null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)
	 * 
	 * && parentDemography != null &&
	 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() .longValue()
	 * == Constants.DEMOGRAPHY_TYPEID_DISTRICT) // || //
	 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue()==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK) && (null !=
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission() &&
	 * userProfileBean.getUserDepartment().getIsCreateOrderPermission().
	 * equalsIgnoreCase("Y"))) // || //
	 * (userProfileBean.getUser().getUsername().equalsIgnoreCase(
	 * "srlm_controllerfinance"))) { isPermissionToModify = "Y"; }
	 * 
	 * bean.setIsPermissionToModify(isPermissionToModify); index = index + 1;
	 * bean.setIndex(index); list.add(bean); } return list; }
	 */
	@Override
	public List<String> getSRLMSHGsByNameOrCode(ProfileBean userProfileBean, List<DemographyBean> DemographyBeanList,
			String query) {

		String compQuery = " WHERE 1 ";
		if (query != null && !query.equals("")) {
			compQuery += " AND ( A.shg_group_code like  '%" + query.trim() + "%' OR A.group_name like  '%"
					+ query.trim() + "%'  OR A.mobile_no like  '%" + query.trim() + "%' ) ";
		}

		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery += SUPUtil.demoGraphyQuery(parentDemography);
		compQuery += " AND A.is_interested_for_stiching =1 ";
		compQuery += " AND A.is_approved =  'Y' ";

		String sql = "SELECT  CONCAT(' [', COALESCE(A.shg_group_code,''),']','-',COALESCE(A.group_name,'') ,'-' ,COALESCE(A.mobile_no,'') ) as resStr FROM "
				+ Constants.tbl_srlm_shg_master + "  AS A " + " " + compQuery + "   ";
		logger.debug("Fetch Department User SQL- " + sql);
		System.out.println(sql);
		List<String> entityList = new ArrayList<String>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
			while (rowSet.next()) {
				String str = rowSet.getString("resStr");
				if (str != null && !str.equals("")) {
					entityList.add(rowSet.getString("resStr"));
				}
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}
		return entityList;
	}

	/*
	 * @Override public List<String> getWCDSHGsByNameOrCode(ProfileBean
	 * userProfileBean, List<DemographyBean> DemographyBeanList, String query) {
	 * 
	 * String compQuery = " WHERE 1 "; if (query != null && !query.equals("")) {
	 * compQuery += " AND ( A.shg_group_code like  '%" + query.trim() +
	 * "%' OR A.shg_name like  '%" + query.trim() +
	 * "%'  OR A.shg_contact_no like  '%" + query.trim() + "%' ) "; }
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography); compQuery +=
	 * " AND A.is_interested_for_stiching =1 "; compQuery +=
	 * " AND A.is_approved =  'Y' ";
	 * 
	 * String sql =
	 * "SELECT  CONCAT(' [', COALESCE(A.shg_group_code,''),']','-',COALESCE(A.shg_name,'') ,'-' ,COALESCE(A.shg_contact_no,'') ) as resStr FROM "
	 * + Constants.tbl_wcd_shg_master + "  AS A " + " " + compQuery + "   ";
	 * logger.debug("Fetch Department User SQL- " + sql); System.out.println(sql);
	 * List<String> entityList = new ArrayList<String>(); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql); while (rowSet.next()) { String str =
	 * rowSet.getString("resStr"); if (str != null && !str.equals("")) {
	 * entityList.add(rowSet.getString("resStr")); } } } catch
	 * (CannotAcquireLockException e) { logger.error("Unable to acquire the lock :["
	 * + sql + "]", e); } catch (DataAccessException e) {
	 * logger.error("Unable to access the table :[ " + sql + "] due to [" +
	 * e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return entityList; }
	 */
	/*
	 * @Override public List<String> getSULMSHGsByNameOrCode(ProfileBean
	 * userProfileBean, List<DemographyBean> DemographyBeanList, String query) {
	 * 
	 * String compQuery = " WHERE 1 ";
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * compQuery += SUPUtil.demoGraphyQuery(parentDemography); // compQuery +=
	 * SUPUtil.demoGraphyQuery(parentDemography); compQuery +=
	 * " AND A.is_interested_for_stiching =1 "; compQuery +=
	 * " AND A.is_approved =  'Y' ";
	 * 
	 * if (query != null && !query.equals("")) { compQuery +=
	 * " AND ( A.shg_group_code like  '%" + query.trim() +
	 * "%' OR A.shg_name like  '%" + query.trim() +
	 * "%'  OR A.shg_contact_no like  '%" + query.trim() + "%' ) "; }
	 * 
	 * String sql =
	 * "SELECT   CONCAT(' [',COALESCE(A.shg_group_code,''),']','-',COALESCE(A.shg_name,'') ,'- ',COALESCE(A.shg_contact_no,'') ) as resStr FROM "
	 * + Constants.tbl_sulm_shg_master + "  AS A " + " LEFT JOIN " +
	 * Constants.demography + " AS D ON D.demographyid = A.demographyid " + " " +
	 * compQuery + "  ORDER BY D.demographytypeid,D.demography_name_eng  ";
	 * 
	 * logger.debug("Fetch Department User SQL- " + sql); System.out.println("SQL- "
	 * + sql); List<String> entityList = new ArrayList<String>(); try { SqlRowSet
	 * rowSet = jdbcTemplate.queryForRowSet(sql);
	 * 
	 * while (rowSet.next()) {
	 * 
	 * String str = rowSet.getString("resStr"); if (str != null && !str.equals(""))
	 * { entityList.add(rowSet.getString("resStr")); } }
	 * 
	 * } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return entityList; }
	 */
	/*
	 * @Override public Map<String, String> getWCDOrderDetailByGroupCode(Long
	 * subDepartmentId, String shgGroupCode, Long sessionId) { Map<String, String>
	 * oderDetails = new HashMap<String, String>(); oderDetails.put("TotalOrder",
	 * "0"); oderDetails.put("TotalSchool", "0"); oderDetails.put("TotalStudent",
	 * "0"); oderDetails.put("BoyCounts", "0"); oderDetails.put("GirlCounts", "0");
	 * oderDetails.put("TotalOrderAmount", "0"); oderDetails.put("TotalOrderQty",
	 * "0");
	 * 
	 * // bean.setTotalOrderAmount(SUPUtil.calculateTotalOrderAmount(entity.
	 * getUnitPrice(), // entity.getTotalOrderQty()));
	 * 
	 * String sql =
	 * "SELECT COUNT(1) AS total_order,COALESCE(SUM(total_order_qty), 0) AS total_order_qty,COALESCE(SUM(total_order_qty*unit_price), 0) AS total_order_amount,COALESCE(SUM(boy_student_count), 0)  AS boy_student_count,COALESCE(SUM(girl_student_count), 0)  AS girl_student_count,COALESCE(SUM(total_count), 0)  AS  total_count  "
	 * + " FROM " + Constants.tbl_school_uniform_order + " WHERE sub_department_id="
	 * + subDepartmentId + " and shg_group_code=? and session_id=? ";
	 * logger.debug("Fetch Department User SQL- " + sql); System.out.println("SQL- "
	 * + sql); try { SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql, new
	 * Object[] { shgGroupCode, sessionId }); while (rowSet.next()) {
	 * oderDetails.put("TotalOrder", rowSet.getString("total_order"));
	 * oderDetails.put("TotalSchool", rowSet.getString("total_order"));
	 * oderDetails.put("BoyCounts", rowSet.getString("boy_student_count"));
	 * oderDetails.put("GirlCounts", rowSet.getString("girl_student_count"));
	 * oderDetails.put("TotalStudent", rowSet.getString("total_count"));
	 * oderDetails.put("TotalOrderAmount", rowSet.getString("total_order_amount"));
	 * oderDetails.put("TotalOrderQty", rowSet.getString("total_order_qty")); } }
	 * catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return oderDetails; }
	 */
	/*
	 * @Override public Map<String, String> getSrlmOrderDetailByGroupCode(String
	 * shgGroupCode) { Map<String,String> oderDetails= new HashMap<String,
	 * String>(); oderDetails.put("TotalOrder", "0"); oderDetails.put("TotalSchool",
	 * "0"); oderDetails.put("TotalStudent","0"); oderDetails.put("BoyCounts", "0");
	 * oderDetails.put("GirlCounts", "0"); oderDetails.put("TotalOrderAmount", "0");
	 *
	 * //bean.setTotalOrderAmount(SUPUtil.calculateTotalOrderAmount(entity.
	 * getUnitPrice(), entity.getTotalOrderQty()));
	 *
	 * String sql =
	 * "SELECT COUNT(1) AS total_order,COALESCE(SUM(total_order_qty*unit_price), 0) AS total_order_amount,COALESCE(SUM(boy_student_count), 0)  AS boy_student_count,COALESCE(SUM(girl_student_count), 0)  AS girl_student_count,COALESCE(SUM(total_count), 0)  AS  total_count  "
	 * + " FROM "+Constants.
	 * tbl_school_uniform_order+" WHERE sub_department_id=2 and shg_group_code=? " ;
	 * logger.debug("Fetch Department User SQL- "+sql);
	 * System.out.println("SQL- "+sql); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql, new Object[] {shgGroupCode}); while
	 * (rowSet.next()) { oderDetails.put("TotalOrder",
	 * rowSet.getString("total_order")); oderDetails.put("TotalSchool",
	 * rowSet.getString("total_order")); oderDetails.put("BoyCounts",
	 * rowSet.getString("boy_student_count")); oderDetails.put("GirlCounts",
	 * rowSet.getString("girl_student_count")); oderDetails.put("TotalStudent",
	 * rowSet.getString("total_count")); oderDetails.put("TotalOrderAmount",
	 * rowSet.getString("total_order_amount")); } }catch (CannotAcquireLockException
	 * e) { logger.error("Unable to acquire the lock :["+ sql + "]",e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ "+ sql
	 * + "] due to ["+ e.getMessage() + "]",e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ "+ sql +
	 * "] due to ["+ e.getMessage() + "]",e); } return oderDetails; }
	 */

	/*
	 * @Override public Map<String, String> getSulmOrderDetailByGroupCode(String
	 * shgGroupCode) { Map<String,String> oderDetails= new HashMap<String,
	 * String>(); oderDetails.put("TotalOrder", "0"); oderDetails.put("TotalSchool",
	 * "0"); oderDetails.put("TotalStudent","0"); oderDetails.put("BoyCounts", "0");
	 * oderDetails.put("GirlCounts", "0"); oderDetails.put("TotalOrderAmount", "0");
	 *
	 * String sql =
	 * "SELECT COUNT(1) AS total_order,COALESCE(SUM(total_order_qty*unit_price), 0) AS total_order_amount,COALESCE(SUM(boy_student_count), 0)  AS boy_student_count,COALESCE(SUM(girl_student_count), 0)  AS girl_student_count,COALESCE(SUM(total_count), 0)  AS  total_count  "
	 * + " FROM "+Constants.
	 * tbl_school_uniform_order+" WHERE sub_department_id=3 and shg_group_code=? " ;
	 * logger.debug("Fetch Department User SQL- "+sql);
	 * System.out.println("SQL- "+sql); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql, new Object[] {shgGroupCode}); while
	 * (rowSet.next()) { oderDetails.put("TotalOrder",
	 * rowSet.getString("total_order")); oderDetails.put("TotalSchool",
	 * rowSet.getString("total_order")); oderDetails.put("BoyCounts",
	 * rowSet.getString("boy_student_count")); oderDetails.put("GirlCounts",
	 * rowSet.getString("girl_student_count")); oderDetails.put("TotalStudent",
	 * rowSet.getString("total_count")); oderDetails.put("TotalOrderAmount",
	 * rowSet.getString("total_order_amount")); } }catch (CannotAcquireLockException
	 * e) { logger.error("Unable to acquire the lock :["+ sql + "]",e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ "+ sql
	 * + "] due to ["+ e.getMessage() + "]",e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ "+ sql +
	 * "] due to ["+ e.getMessage() + "]",e); } return oderDetails; }
	 */

	@Override
	public Map<String, String> getSRLMMobileNoBySHGCode(String shgCode) {

		String sql = "SELECT COALESCE(A.mobile_no,'') as resStr FROM " + Constants.tbl_srlm_shg_master
				+ "  AS A WHERE shg_group_code=?";
		Map<String, String> responseMap = new HashMap<String, String>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql, new Object[] { shgCode });
			while (rowSet.next()) {
				String str = rowSet.getString("resStr");
				if (str != null && !str.equals("")) {
					responseMap.put("newMobileNo", str);
				}
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}
		return responseMap;
	}

	/*
	 * @Override public Map<String, String> getSULMMobileNoBySHGCode(String shgCode)
	 * { String sql = "SELECT COALESCE(A.shg_contact_no,'') as resStr FROM " +
	 * Constants.tbl_sulm_shg_master + "  AS A WHERE shg_group_code=?"; Map<String,
	 * String> responseMap = new HashMap<String, String>(); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql, new Object[] { shgCode }); while
	 * (rowSet.next()) { String str = rowSet.getString("resStr"); if (str != null &&
	 * !str.equals("")) { responseMap.put("newMobileNo", str); } } } catch
	 * (CannotAcquireLockException e) { logger.error("Unable to acquire the lock :["
	 * + sql + "]", e); } catch (DataAccessException e) {
	 * logger.error("Unable to access the table :[ " + sql + "] due to [" +
	 * e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception Occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return responseMap; }
	 */
	@Override
	public int getSRLMPGsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

		int rowCounts = 0;
		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		String compQuery = " WHERE 1 ";

		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery += SUPUtil.demoGraphyQuery(parentDemography);

		String searchBoxVal = requestMap.get("searchBoxVal".trim());
		if (searchBoxVal != null && !searchBoxVal.equals("")) {
			compQuery += " AND ( A.pg_group_code like  '%" + searchBoxVal.trim() + "%' OR A.pg_name like  '%"
					+ searchBoxVal.trim() + "%'  OR A.pg_contact_no like  '%" + searchBoxVal.trim() + "%' ) ";
		}

		String isStitchingUniform = requestMap.get("isStitchingUniform".trim());
		if (isStitchingUniform != null && !isStitchingUniform.equals("")) {
			int isStitchingUniformInt = Integer.parseInt(isStitchingUniform);
			isStitchingUniformInt = (isStitchingUniformInt > 0) ? 1 : 0;
			compQuery += " AND is_interested_for_stiching =" + isStitchingUniformInt;
		}

		String isApproved = requestMap.get("isApproved".trim());
		if (isApproved != null && !isApproved.equals("")) {
			isApproved = (isApproved.equalsIgnoreCase("Y")) ? "Y" : "N";
			compQuery += " AND A.is_approved =  '" + isApproved + "'";
		}
		String district = requestMap.get("district");
		if (district != null && !district.equals("")) {
			compQuery += " AND A.district_demography_id = " + district;
		}

		String localbody = requestMap.get("localbody");
		if (localbody != null && !localbody.equals("")) {
			compQuery += " AND A.localbody_demography_id = " + localbody;
		}

		String block = requestMap.get("block");
		if (block != null && !block.equals("")) {
			compQuery += " AND A.block_demography_id = " + block;
		}

		String sql = "SELECT  count(1) as cnt FROM " + Constants.tbl_pg_master + "  AS A " + " LEFT JOIN "
				+ Constants.demography + " AS B ON B.demographyid = A.demographyid" + " LEFT JOIN "
				+ Constants.demography + " AS D ON D.demographyid = A.district_demography_id " + " " + compQuery
				+ "  ORDER BY D.demography_name_eng, B.demography_name_eng ";
		logger.debug("Fetch Department User SQL- " + sql);

		try {
			// entityList = jdbcTemplate.query(sql);
			rowCounts = jdbcTemplate.queryForObject(sql, Integer.class);
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}

		return rowCounts;
	}

	@Override
	public List<SrlmPgBean> getSRLMPGsInformation(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> DemographyBeanList, Map<String, String> requestMap) {

		int size = pageable.getPageSize();
		int page = pageable.getPageNumber();
		int offset = (page == 0) ? page : ((size * page) - 1);
		Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		String compQuery = " WHERE 1 ";

		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery += SUPUtil.demoGraphyQuery(parentDemography);

		String searchBoxVal = requestMap.get("searchBoxVal".trim());
		if (searchBoxVal != null && !searchBoxVal.equals("")) {
			compQuery += " AND ( A.pg_group_code like  '%" + searchBoxVal.trim() + "%' OR A.pg_name like  '%"
					+ searchBoxVal.trim() + "%'  OR A.pg_contact_no like  '%" + searchBoxVal.trim() + "%' ) ";
		}

		String isApproved = requestMap.get("isApproved".trim());
		if (isApproved != null && !isApproved.equals("")) {
			isApproved = (isApproved.equalsIgnoreCase("Y")) ? "Y" : "N";
			compQuery += " AND A.is_approved =  '" + isApproved + "'";
		}
		String district = requestMap.get("district");
		if (district != null && !district.equals("")) {
			compQuery += " AND A.district_demography_id = " + district;
		}

		String localbody = requestMap.get("localbody");
		if (localbody != null && !localbody.equals("")) {
			compQuery += " AND A.localbody_demography_id = " + localbody;
		}

		String block = requestMap.get("block");
		if (block != null && !block.equals("")) {
			compQuery += " AND A.block_demography_id = " + block;
		}

		String sql = "SELECT  " + TBL_COLUNM_SRLM_PG_MASTER + " FROM " + Constants.tbl_pg_master + "  AS A "
				+ " LEFT JOIN " + Constants.demography + " AS B ON B.demographyid = A.demographyid" + " LEFT JOIN "
				+ Constants.demography + " AS D ON D.demographyid = A.district_demography_id " + " " + compQuery
				+ "  ORDER BY D.demography_name_eng, B.demography_name_eng LIMIT ?,? ";
		logger.debug("Fetch Department User SQL- " + sql);

		List<PGMasterEntity> entityList = new ArrayList<PGMasterEntity>();
		try {
			entityList = jdbcTemplate.query(sql, new Object[] { offset, size }, SrlmPGsROWMAPPER);
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}

		// Converting entity to bean
		List<SrlmPgBean> list = new ArrayList<SrlmPgBean>();

		for (PGMasterEntity rowSet : entityList) {
			index = index + 1;
			SrlmPgBean entity = new SrlmPgBean();

			entity.setId(rowSet.getId());
			entity.setPgGroupCode(rowSet.getPgGroupCode());
			entity.setPgName(rowSet.getPgName());
			entity.setPgActive(rowSet.getPgActive());
			entity.setPgContactNo(rowSet.getPgContactNo());
			entity.setLocation(SUPUtil.getLocationParentDemography(rowSet.getDemographyid()));

			entity.setDemographyId(rowSet.getDemographyid());
			entity.setIsApproved(rowSet.getIsApproved());

			if (null != rowSet.getIsApproved()) {
				if (rowSet.getApprovedBy() != null && !StringUtils.isEmpty(rowSet.getApprovedBy().toString())) {
					logger.info("APPROVED BY:::::" + rowSet.getApprovedBy());
					Optional<Users> user = userRepository.findById(rowSet.getApprovedBy());
					if (user.isPresent()) {
						entity.setApprovedBy(rowSet.getApprovedBy());
						entity.setApprovedByUser(convertService.userEntityToBean(user.get()));
						if (null != rowSet.getApprovedDate()) {
							entity.setApprovedDate(SUPUtil.convertDateToString(rowSet.getApprovedDate()));
						}
					}
				}
			}

			// Set SHG Approve Permission
			String isPermissionToApprove = "N";
			if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					&& (entity.getIsApproved() != null && !entity.getIsApproved().equalsIgnoreCase("Y"))
					&& parentDemography != null
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT)
							|| (parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK)
							|| (parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))) {
				isPermissionToApprove = "Y";
			}

			String isPermissionToModify = "N";
			if (userProfileBean != null
					&& userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					&& parentDemography != null && (parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
				isPermissionToModify = "Y";
			}

			entity.setIsPermissionToModify(isPermissionToModify);
			entity.setIsPermissionToApprove(isPermissionToApprove);
			// bean.setListSrlmSHGMember(sHGService.fetchSrlmSHGMemberByShgGroupCode(bean.getShgGroupCode()));
			entity.setIndex(index);
			list.add(entity);
		}
		return list;
	}

	@Override
	public int getSRLMFPOsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

		int rowCounts = 0;
		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		String compQuery = " WHERE 1 ";

		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery += SUPUtil.demoGraphyQuery(parentDemography);

		String searchBoxVal = requestMap.get("searchBoxVal".trim());
		if (searchBoxVal != null && !searchBoxVal.equals("")) {
			compQuery += " AND ( A.fpo_group_code like  '%" + searchBoxVal.trim() + "%' OR A.fpo_name like  '%"
					+ searchBoxVal.trim() + "%'  OR A.fpo_contact_no like  '%" + searchBoxVal.trim() + "%' ) ";
		}

		String isApproved = requestMap.get("isApproved".trim());
		if (isApproved != null && !isApproved.equals("")) {
			isApproved = (isApproved.equalsIgnoreCase("Y")) ? "Y" : "N";
			compQuery += " AND A.is_approved =  '" + isApproved + "'";
		}
		String district = requestMap.get("district");
		if (district != null && !district.equals("")) {
			compQuery += " AND A.district_demography_id = " + district;
		}

		String block = requestMap.get("block");
		if (block != null && !block.equals("")) {
			compQuery += " AND A.block_demography_id = " + block;
		}

		String sql = "SELECT  count(1) as cnt FROM " + Constants.tbl_fpo_master + "  AS A " + " LEFT JOIN "
				+ Constants.demography + " AS B ON B.demographyid = A.demographyid" + " LEFT JOIN "
				+ Constants.demography + " AS D ON D.demographyid = A.district_demography_id " + " " + compQuery
				+ "  ORDER BY D.demography_name_eng, B.demography_name_eng ";
		logger.debug("Fetch Department User SQL- " + sql);

		try {
			// entityList = jdbcTemplate.query(sql);
			rowCounts = jdbcTemplate.queryForObject(sql, Integer.class);
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}

		return rowCounts;
	}

	@Override
	public List<SrlmFpoBean> getSRLMFPOsInformation(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> DemographyBeanList, Map<String, String> requestMap) {

		int size = pageable.getPageSize();
		int page = pageable.getPageNumber();
		int offset = (page == 0) ? page : ((size * page) - 1);
		Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		String compQuery = " WHERE 1 ";

		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery += SUPUtil.demoGraphyQuery(parentDemography);

		String searchBoxVal = requestMap.get("searchBoxVal".trim());
		if (searchBoxVal != null && !searchBoxVal.equals("")) {
			compQuery += " AND ( A.fpo_group_code like  '%" + searchBoxVal.trim() + "%' OR A.fpo_name like  '%"
					+ searchBoxVal.trim() + "%'  OR A.fpo_contact_no like  '%" + searchBoxVal.trim() + "%' ) ";
		}

		String isApproved = requestMap.get("isApproved".trim());
		if (isApproved != null && !isApproved.equals("")) {
			isApproved = (isApproved.equalsIgnoreCase("Y")) ? "Y" : "N";
			compQuery += " AND A.is_approved =  '" + isApproved + "'";
		}
		String district = requestMap.get("district");
		if (district != null && !district.equals("")) {
			compQuery += " AND A.district_demography_id = " + district;
		}

		String block = requestMap.get("block");
		if (block != null && !block.equals("")) {
			compQuery += " AND A.block_demography_id = " + block;
		}

		String sql = "SELECT  " + TBL_COLUNM_SRLM_FPO_MASTER + " FROM " + Constants.tbl_fpo_master + "  AS A "
				+ " LEFT JOIN " + Constants.demography + " AS B ON B.demographyid = A.demographyid" + " LEFT JOIN "
				+ Constants.demography + " AS D ON D.demographyid = A.district_demography_id " + " " + compQuery
				+ "  ORDER BY D.demography_name_eng, B.demography_name_eng LIMIT ?,? ";
		logger.debug("Fetch Department User SQL- " + sql);

		List<FPOMasterEntity> entityList = new ArrayList<FPOMasterEntity>();
		try {
			entityList = jdbcTemplate.query(sql, new Object[] { offset, size }, SrlmFPOsROWMAPPER);
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}

		// Converting entity to bean
		List<SrlmFpoBean> list = new ArrayList<SrlmFpoBean>();

		for (FPOMasterEntity rowSet : entityList) {
			index = index + 1;
			SrlmFpoBean entity = new SrlmFpoBean();

			entity.setId(rowSet.getId());
			entity.setFpoGroupCode(rowSet.getFpoGroupCode());
			entity.setFpoName(rowSet.getFpo());
			entity.setFpoActive(rowSet.getFpoActive());
			entity.setFpoContactNo(rowSet.getFpoContactNo());
			entity.setLocation(SUPUtil.getLocationParentDemography(rowSet.getDemographyid()));

			entity.setDemographyId(rowSet.getDemographyid());
			entity.setIsApproved(rowSet.getIsApproved());

			if (null != rowSet.getIsApproved()) {
				if (rowSet.getApprovedBy() != null && !StringUtils.isEmpty(rowSet.getApprovedBy().toString())) {
					logger.info("APPROVED BY:::::" + rowSet.getApprovedBy());
					Optional<Users> user = userRepository.findById(rowSet.getApprovedBy());
					if (user.isPresent()) {
						entity.setApprovedBy(rowSet.getApprovedBy());
						entity.setApprovedByUser(convertService.userEntityToBean(user.get()));
						if (null != rowSet.getApprovedDate()) {
							entity.setApprovedDate(SUPUtil.convertDateToString(rowSet.getApprovedDate()));
						}
					}
				}
			}

			// Set SHG Approve Permission
			String isPermissionToApprove = "N";
			if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					&& (entity.getIsApproved() != null && !entity.getIsApproved().equalsIgnoreCase("Y"))
					&& parentDemography != null
					&& ((parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT)
							|| (parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK)
							|| (parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE))) {
				isPermissionToApprove = "Y";
			}

			String isPermissionToModify = "N";
			if (userProfileBean != null
					&& userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					&& parentDemography != null && (parentDemography.getDemographyTypeBean()
							.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
				isPermissionToModify = "Y";
			}

			entity.setIsPermissionToModify(isPermissionToModify);
			entity.setIsPermissionToApprove(isPermissionToApprove);
			// bean.setListSrlmSHGMember(sHGService.fetchSrlmSHGMemberByShgGroupCode(bean.getShgGroupCode()));
			entity.setIndex(index);
			list.add(entity);
		}
		return list;
	}

	@Override
	public List<String> getSHGsByNameOrCode(ProfileBean userProfileBean, List<DemographyBean> DemographyBeanList,
			String query, Long sessionId) {

		String compQuery = " WHERE 1 ";

		DemographyBean parentDemography = CommonData.getInstance().demography
				.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery += SUPUtil.demoGraphyQuery(parentDemography);
		compQuery += " AND SC.is_interested_for_stiching =1 ";
		compQuery += " AND SC.is_approved =  'Y' ";
		compQuery += " AND SC.session_id = " + sessionId;
		String sql = null;
		if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
				.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
			if (query != null && !query.equals("")) {
				compQuery += " AND ( A.shg_group_code like  '%" + query.trim() + "%' OR A.group_name like  '%"
						+ query.trim() + "%'  OR A.mobile_no like  '%" + query.trim() + "%' ) ";
			}
			sql = "SELECT  CONCAT(' [', COALESCE(A.shg_group_code,''),']','-',COALESCE(A.group_name,'') ,'-' ,COALESCE(A.mobile_no,'') ) as resStr FROM "
					+ Constants.tbl_srlm_shg_master + "  AS A " + " LEFT JOIN " + Constants.tbl_shg_stitching_consent
					+ " AS SC ON SC.shg_group_code = A.shg_group_code " + " " + compQuery + "   ";
		  } else if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment()
					.getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
			if (query != null && !query.equals("")) {
				compQuery += " AND ( A.shg_group_code like  '%" + query.trim() + "%' OR A.shg_name like  '%"
						+ query.trim() + "%'  OR A.shg_contact_no like  '%" + query.trim() + "%' ) ";
			}
			/*
			 * sql =
			 * "SELECT  CONCAT(' [', COALESCE(A.shg_group_code,''),']','-',COALESCE(A.shg_name,'') ,'-' ,COALESCE(A.shg_contact_no,'') ) as resStr FROM "
			 * + Constants.tbl_sulm_shg_master + "  AS A " + " LEFT JOIN " +
			 * Constants.tbl_shg_stitching_consent +
			 * " AS SC ON SC.shg_group_code = A.shg_group_code " + " " + compQuery + "   ";
			 */
		} else if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
				.equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
			if (query != null && !query.equals("")) {
				compQuery += " AND ( A.shg_group_code like  '%" + query.trim() + "%' OR A.shg_name like  '%"
						+ query.trim() + "%'  OR A.shg_contact_no like  '%" + query.trim() + "%' ) ";
			}
			/*
			 * sql =
			 * "SELECT  CONCAT(' [', COALESCE(A.shg_group_code,''),']','-',COALESCE(A.shg_name,'') ,'-' ,COALESCE(A.shg_contact_no,'') ) as resStr FROM "
			 * + Constants.tbl_wcd_shg_master + "  AS A " + " LEFT JOIN " +
			 * Constants.tbl_shg_stitching_consent +
			 * " AS SC ON SC.shg_group_code = A.shg_group_code " + " " + compQuery + "   ";
			 */
		}

		logger.debug("Fetch Department User SQL- " + sql);
		System.out.println(sql);
		List<String> entityList = new ArrayList<String>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
			while (rowSet.next()) {
				String str = rowSet.getString("resStr");
				if (str != null && !str.equals("")) {
					entityList.add(rowSet.getString("resStr"));
				}
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}
		return entityList;
	}
 
}