package com.mapit.sup.service.impl;

import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import com.mapit.sup.bean.*;
import com.mapit.sup.entity.*;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

import com.mapit.sup.constants.Constants;
import com.mapit.sup.controller.CommonController;
import com.mapit.sup.custom.CommonData;
/*import com.mapit.sup.entity.InitiateDraftOrderFile;
import com.mapit.sup.entity.MstColor; */
/*import com.mapit.sup.entity.OrderConfiguration;
*/
/*import com.mapit.sup.entity.ProjectedAdvancePayment;
*/
/*import com.mapit.sup.entity.SBIFileMaster;*/
import com.mapit.sup.repository.DebitStatusMasterRepository;
import com.mapit.sup.repository.DemographyTypeRepository;
import com.mapit.sup.repository.DepartmentRepository;
import com.mapit.sup.repository.DesignationRepository;
/*import com.mapit.sup.repository.MstColorRepository;
*/import com.mapit.sup.repository.OfficeRepository;
import com.mapit.sup.repository.SRLMBankDetailsRepository;
import com.mapit.sup.repository.SchoolSessionMasterConfigRepository;
import com.mapit.sup.repository.SrlmSHGRepository;
/*import com.mapit.sup.repository.UniformSizeMasterRepository;*/
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.repository.WcdBankRepository;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.util.CertificateUtil;
import com.mapit.sup.util.SUPUtil;

@Service
public class ConvertServiceImpl implements ConvertService {
	public static final Logger logger = LoggerFactory.getLogger(CommonController.class);
	private User user;
	@Autowired
	DepartmentRepository departmentRepository;

	@Autowired
	UserRepository userRepository;

//	@Autowired
//	ConvertService convertService;

	@Autowired
	DebitStatusMasterRepository debitStatusMasterRepository;

	@Autowired
	OfficeRepository officeRepository;
	@Autowired
	DesignationRepository designationRepository;
	/*
	 * @Autowired SchoolClassDetailsRepository schoolClassDetailsRepository;
	 */
	@Autowired
	DemographyTypeRepository demographyTypeRepository;

	@Autowired
	SRLMBankDetailsRepository srlmBankDetailsRepository;

	/*
	 * @Autowired SULMBankDetailsRepository sulmBankDetailsRepository;
	 */
	/*
	 * @Autowired SULMMasterBankRepository sULMMasterBankRepository;
	 */
//	@Autowired
//	SchoolMasterService schoolMasterService;

	/*
	 * @Autowired UniformSizeMasterRepository uniformSizeMasterRepository;
	 */

	/*
	 * @Autowired SchoolClassSizeDetailsRepository schoolClassSizeDetailsRepository;
	 */

	/*
	 * @Autowired SulmShgRepository sulmShgRepository;
	 */

	@Autowired
	SrlmSHGRepository srlmShgRepository;
	/*
	 * @Autowired WcdShgCountRepository wcdShgCountRepository;
	 */
	@Autowired
	WcdBankRepository wcdBankRepository;
	/*
	 * @Autowired MstColorRepository mstColorRepository;
	 */
	/*
	 * @Autowired SchoolUniformColorRepository schoolUniformColorRepository;
	 */

//	@Autowired
//	UniformOrderService uniformOrderService;

	/*
	 * @Autowired OrderConfigurationRepository orderConfigurationRepository;
	 */
	@Autowired
	SchoolSessionMasterConfigRepository schoolSessionMasterConfigRepository;

	/*
	 * @Autowired SchoolSessionDetailConfigRepository
	 * schoolSessionDetailConfigRepository;
	 */

	@Value("${document.declaration.root}")
	private String documentsDeclarationPath;

	@Override
	public SubDepartmentBean subDepartmentEntityToBean(SubDepartment entitySubDepartment) {
		SubDepartmentBean bean = new SubDepartmentBean();
		try {
			bean.setDepartment(CommonData.getInstance().departmentBean.get(entitySubDepartment.getDepartmentId()));
			bean.setSubDepartmentId(entitySubDepartment.getSubDepartmentId());
			bean.setSubDepartmentNameEnglish(entitySubDepartment.getSubDepartmentNameEnglish());
			bean.setSubDepartmentNameHindi(entitySubDepartment.getSubDepartmentNameHindi());
			bean.setSubDepartmentCode(entitySubDepartment.getSubDepartmentCode());
			bean.setHierarchyType(entitySubDepartment.getHierarchyType());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public DepartmentBean departmentEntityToBean(Department entity) {
		DepartmentBean bean = new DepartmentBean();
		bean.setDepartmentId(entity.getDepartmentId());
		bean.setDepartmentNameEnglish(entity.getDepartmentNameEnglish());
		bean.setDepartmentNameHindi(entity.getDepartmentNameHindi());
		bean.setShortCode(entity.getShortCode());
		return bean;
	}

	@Override
	public UserBean userEntityToBean(Users user) {

		UserBean bean = new UserBean();

		if (user != null) {
			bean.setId(user.getId());
			bean.setName(user.getName());
			bean.setUsername(user.getUsername());
			bean.setEmailId(user.getEmailId());
			bean.setMobileNo(user.getMobileNo());
			bean.setStatus(user.getStatus());
			bean.setOldStatus(user.getStatus());
			bean.setDistrict(user.getDistrict());
			Set<Role> roles = null;
			try {
				roles = user.getRoles();
				if (roles != null) {
					for (Role role : roles) {
						bean.setRole(roleEntityToBean(role));
					}
				} else {
					bean.setRole(new RoleBean("", ""));
				}
			} catch (Exception e) {
				bean.setRole(new RoleBean("", ""));
			}

		}
		return bean;
	}

	@Override
	public RoleBean roleEntityToBean(Role role) {

		RoleBean bean = new RoleBean();

		if (role != null) {
			bean.setRoleCode(role.getRoleCode());
			bean.setRoleName(role.getRoleName());
		}
		return bean;
	}

	@Override
	public DemographyBean demographyEntityToBean(Demography demography) {
		DemographyBean db = new DemographyBean();
		db.setDemoGraphyId(demography.getDemoGraphyId());
		db.setDemoGraphyNameEnglish(demography.getDemoGraphyNameEnglish());
		db.setDemoGraphyNameHindi(demography.getDemoGraphyNameHindi());
		db.setDemoGraphyTypeId(demography.getDemoGraphyTypeId());
		db.setLgdCode(demography.getLgdCode());
		db.setParentDemoGraphyTypeId(demography.getParentDemoGraphyTypeId());
		db.setDemographyTypeBean(CommonData.getInstance().demographyType.get(demography.getDemoGraphyTypeId()));
		db.setLatitude(demography.getLatitude());
		db.setLongitude(demography.getLongitude());
		return db;
	}

	/*
	 * @Override public SulmShgBean sulmShgEntityToBean(SulmSHG entity) {
	 * 
	 * SulmShgBean bean = new SulmShgBean(); try { bean.setId(entity.getId());
	 * bean.setCreatedBy(entity.getCreatedBy());
	 * bean.setStrsShgDof(SUPUtil.convertDateToString(entity.getDoe()));
	 * bean.setFormedUnder(entity.getFormedUnder());
	 * bean.setShgActivityCode(entity.getShgActivityCode());
	 * bean.setShgAddress(entity.getShgAddress());
	 * bean.setShgDof(entity.getShgDof());
	 * bean.setShgGroupCode(entity.getShgGroupCode());
	 * bean.setShgNameAcUpdated(entity.getShgNameAcUpdated());
	 * bean.setShgRfEligible(entity.getShgRfEligible());
	 * bean.setShgRfReceived(entity.getShgRfReceived());
	 * bean.setShgType(entity.getShgType()); bean.setShgName(entity.getShgName());
	 * bean.setIsDeleted(entity.getIsDeleted());
	 * bean.setStrDoe(SUPUtil.convertDateToString(entity.getDoe()));
	 * bean.setStrsShgDof(SUPUtil.convertDateToString(entity.getShgDof()));
	 * bean.setShgContactNo(entity.getShgContactNo());
	 * bean.setNewMobileNo(entity.getNewShgContactNo());
	 * bean.setPayVendorId(entity.getPayVendorId());
	 * 
	 * bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyid()
	 * ));
	 * 
	 * bean.setShgOwnerName(entity.getShgOwnerName());
	 * bean.setShgOwnerDesignation(entity.getShgOwnerDesignation());
	 * bean.setBankCode(entity.getBankCode());
	 * bean.setBranchCode(entity.getBranchCode()); try { SULMBankBranchDetails
	 * sulmBankBranchDetails = sulmBankDetailsRepository
	 * .findBySULMBankMaster_BankCodeAndBranchCode(entity.getBankCode(),
	 * entity.getBranchCode()); if (null != sulmBankBranchDetails) { if (null !=
	 * sulmBankBranchDetails.getsULMBankMaster() && null !=
	 * sulmBankBranchDetails.getsULMBankMaster().getBankName()) {
	 * bean.setBankName(sulmBankBranchDetails.getsULMBankMaster().getBankName()); }
	 * if (null != sulmBankBranchDetails.getBranchName()) {
	 * bean.setBranchName(sulmBankBranchDetails.getBranchName()); } if (null !=
	 * sulmBankBranchDetails.getIfsc_Code()) {
	 * bean.setIfscCode(sulmBankBranchDetails.getIfsc_Code()); } } } catch
	 * (Exception e) { bean.setBankName(""); bean.setBranchName("");
	 * bean.setIfscCode("");
	 * 
	 * e.printStackTrace(); }
	 * 
	 * // bean.setBankName(entity.getBankName()); //
	 * bean.setBranchName(entity.getBankName()); //
	 * bean.setIfscCode(entity.getIfscCode());
	 * 
	 * // bean.setDemographyid(entity.getDemographyid()); //
	 * bean.setDemoGraphyName(CommonData.getInstance().demography.get(entity.
	 * getDemographyid()).getDemoGraphyNameEnglish()); //
	 * bean.setUlbName(bean.getLocation().getLocalBody().getDemoGraphyNameEnglish())
	 * ; // bean.setDistrictName(bean.getLocation().getDistrict().
	 * getDemoGraphyNameEnglish()); //
	 * bean.setStateName(bean.getLocation().getState().getDemoGraphyNameEnglish());
	 * // bean.setDistrictCode(entity.getDistrictCode()); //
	 * bean.setStateCode(entity.getStateCode()); //
	 * bean.setDepShortCode(Constants.DEPARTMENT_CODE_SULM); //
	 * bean.setBankCode(entity.getBankCode()); //
	 * bean.setBranchCode(entity.getBranchCode());
	 * bean.setStrAccountOpnDate(SUPUtil.convertDateToString(entity.
	 * getAccountOpnDate())); bean.setShgAccountNo(entity.getShgAccountNo());
	 * 
	 * bean.setStichingCapacity(entity.getStichingCapacity());
	 * bean.setIsInterestedForStiching(entity.getIsInterestedForStiching());
	 * bean.setPerMemberCapacity(entity.getPerMemberCapacity()); if (null !=
	 * entity.getIsApproved()) { bean.setIsApproved(entity.getIsApproved());
	 * 
	 * logger.info("SHG CODE FOr ISSUE:::::" + bean.getShgGroupCode()); if
	 * (entity.getApprovedBy() != null &&
	 * !StringUtils.isEmpty(entity.getApprovedBy().toString())) {
	 * logger.info("APPROVED BY:::::" + entity.getApprovedBy()); Users user =
	 * userRepository.findOne(entity.getApprovedBy()); if (user != null) {
	 * bean.setApprovedBy(entity.getApprovedBy());
	 * bean.setApprovedByUser(convertService.userEntityToBean(user)); if (null !=
	 * entity.getApprovedDate()) {
	 * bean.setApproveDate(SUPUtil.convertDateToString(entity.getApprovedDate())); }
	 * } } } bean.setSubDepartmentId(3L);
	 * bean.setSubDepartmentBean(CommonData.getInstance().subDepartmentBean.get(bean
	 * .getSubDepartmentId()));
	 * bean.setRequestDate(SUPUtil.convertDateToString(entity.getRequestDate()));
	 * bean.setApproveRemark(entity.getApproveRemark());
	 * bean.setSessionId(entity.getSessionId()); if (entity.getSessionId() != null)
	 * { SchoolSessionMasterConfig schSsnMstConfig =
	 * schoolSessionMasterConfigRepository .findOne(entity.getSessionId());
	 * 
	 * if (null != schSsnMstConfig &&
	 * StringUtils.isNotBlank(schSsnMstConfig.getName())) {
	 * bean.setSessionStr(schSsnMstConfig.getName()); } } OrderConfiguration config
	 * = orderConfigurationRepository
	 * .findBySubDepartmentId(Constants.SUB_DEPARTMENT_ID_SULM); if (null != config
	 * && null != config.getId()) {
	 * bean.setOrderConfigBean(convertOrderConfigEntityToBean(config)); }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); } return bean; }
	 */

	/*
	 * @Override public SulmShgMemberLinkageBean
	 * sulmShgMemberLinkageEntityToBean(SulmShgMemberLinkage entity) {
	 * SulmShgMemberLinkageBean bean = new SulmShgMemberLinkageBean(); if (entity !=
	 * null) { // bean.setAadharAckNo(entity.getAadharAckNo()); //
	 * bean.setAayushmanCardNo(entity.getAayushmanCardNo());
	 * bean.setAbEntryDate(entity.getAbEntryDate());
	 * bean.setAccOpenByRo(entity.getAccOpenByRo());
	 * bean.setBeneficiaryCode(entity.getBeneficiaryCode());
	 * bean.setCampDate(entity.getCampDate());
	 * bean.setStrDoe(SUPUtil.convertDateToString(entity.getDoe()));
	 * bean.setStrCampDAte(SUPUtil.convertDateToString(entity.getCampDate()));
	 * bean.setCardType(entity.getCardType());
	 * bean.setStrAbEntryDate(SUPUtil.convertDateToString(entity.getAbEntryDate()));
	 * bean.setNameAsPerAadhar(entity.getNameAsPerAadhar());
	 * bean.setUlbCodeName(""); bean.setStateCodeName(""); } return bean; }
	 */

	/*
	 * @Override public SulmShgMemberLinkage
	 * sulmShgMemberLinkageBeanToEntity(SulmShgMemberLinkageBean bean) {
	 * 
	 * SulmShgMemberLinkage entity = new SulmShgMemberLinkage(); if (bean != null) {
	 * // entity.setAadharAckNo(bean.getAadharAckNo()); //
	 * entity.setAayushmanCardNo(bean.getAayushmanCardNo());
	 * entity.setAbEntryDate(bean.getAbEntryDate());
	 * entity.setAccOpenByRo(bean.getAccOpenByRo());
	 * entity.setBeneficiaryCode(bean.getBeneficiaryCode());
	 * entity.setCampDate(bean.getCampDate());
	 * entity.setCardType(bean.getCardType()); entity.setDoe(bean.getDoe());
	 * entity.setDom(bean.getDom()); entity.setHealthCamp(bean.getHealthCamp()); //
	 * entity.setHhId(bean.getHhId()); entity.setImportedId(entity.getImportedId());
	 * entity.setNameAsPerAadhar(entity.getNameAsPerAadhar());
	 * entity.setNoOfmember(bean.getNoOfmember());
	 * entity.setPositionCode(bean.getPositionCode()); //
	 * entity.setRoId(bean.getRoId()); entity.setSchCode(bean.getSchCode());
	 * entity.setShCardPoshan(bean.getShCardPoshan());
	 * entity.setShcardReceived(bean.getShcardReceived());
	 * entity.setShCardValidate(bean.getShCardValidate());
	 * entity.setShgGroupCode(bean.getShgGroupCode());
	 * entity.setStateCode(bean.getStateCode());
	 * entity.setUlbCode(bean.getUlbCode()); //
	 * entity.setUniqueId(bean.getUniqueId());
	 * 
	 * } return entity;
	 * 
	 * }
	 */

	/*
	 * @Override public SulmSHG sulmShgBeanToEntity(SulmShgBean bean) { SulmSHG
	 * entity = new SulmSHG(); if (bean != null) {
	 * //entity.setAccountOpnDate(bean.getAccountOpnDate());
	 * entity.setBankCode(bean.getBankCode());
	 * entity.setBranchCode(bean.getBranchCode());
	 * entity.setDemographyid(bean.getDemographyid());
	 * entity.setDistrictCode(bean.getDistrictCode()); } return entity; }
	 */

	@Override
	public OfficeBean convertOfficeEntityToBean(Office entity) {
		OfficeBean bean = new OfficeBean();
		if (entity != null) {
			bean.setOfficeId(entity.getOfficeId());
			bean.setOfficeTypeId(entity.getOfficeTypeId());
			bean.setSubDepartmentId(entity.getSubDepartmentId());
			bean.setOfficeNameEng(entity.getOfficeNameEng());
			bean.setOfficeNameHi(entity.getOfficeNameHi());
			SubDepartmentBean subDepartment = CommonData.getInstance().subDepartmentBean
					.get(entity.getSubDepartmentId());

			bean.setSubDepartment(subDepartment);
			bean.setDemographyId(entity.getDemographyId());
			bean.setDemography(CommonData.getInstance().demography.get(entity.getDemographyId()));
			bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyId()));
			bean.setIsActive(entity.getIsActive());
		}
		return bean;
	}

	@Override
	public DesignationBean designationEntityToBean(Designation entity) {
		DesignationBean bean = new DesignationBean();
		bean.setDesignation(entity.getDesignation());
		bean.setDesignationId(entity.getDesignationId());
		bean.setSubDepartmentId(entity.getSubDepartmentId());
		return bean;
	}

	/*
	 * @Override public SulmShgBeneficiaryDetailsBean
	 * sulmShgBeneficiaryDetailsEntityToBean(SulmShgBeneficiaryDetails entity) {
	 * SulmShgBeneficiaryDetailsBean bean = new SulmShgBeneficiaryDetailsBean();
	 * 
	 * bean.setAadharnumber(entity.getAadharnumber());
	 * bean.setAadharToken(entity.getAadharToken());
	 * bean.setAccOpenedBy(entity.getAccOpenedBy());
	 * bean.setAccOpeningDate(entity.getAccOpeningDate());
	 * bean.setAccOpnByRoCoId(entity.getAccOpnByRoCoId());
	 * bean.setAccountNumber(entity.getAccountNumber());
	 * bean.setAddress(entity.getAddress());
	 * bean.setApplicationNumber(entity.getApplicationNumber());
	 * bean.setArea(entity.getArea());
	 * 
	 * bean.setBankCode(entity.getBankCode());
	 * bean.setBeneficiaryCode(entity.getBeneficiaryCode());
	 * bean.setBpl(entity.getBpl()); bean.setBplNo(entity.getBplNo());
	 * bean.setBranchCode(entity.getBranchCode());
	 * 
	 * bean.setCast(entity.getCast()); bean.setCoId(entity.getCoId());
	 * bean.setCreatedBy(entity.getCreatedBy());
	 * 
	 * bean.setDemographicId(entity.getDemographicId());
	 * bean.setDistrictCode(entity.getDistrictCode());
	 * bean.setDlNumber(entity.getDlNumber()); bean.setDob(entity.getDob());
	 * bean.setDoe(entity.getDoe());
	 * 
	 * bean.setEmailId(entity.getEmailId());
	 * 
	 * bean.setfName(entity.getfName()); bean.setId(entity.getId());
	 * bean.setInsuranceThroughId(entity.getInsuranceThroughId());
	 * bean.setIsDeleted(entity.getIsDeleted());
	 * bean.setIsHomeless(entity.getIsHomeless());
	 * bean.setIsInsurance(entity.getIsInsurance());
	 * bean.setIsStreetVendor(entity.getIsStreetVendor());
	 * bean.setIsStreetVender(entity.getIsStreetVender());
	 * 
	 * bean.setMinority(entity.getMinority());
	 * bean.setMinorityStatus(entity.getMinorityStatus());
	 * bean.setmName(entity.getmName());
	 * bean.setMobileNumber(entity.getMobileNumber());
	 * 
	 * bean.setName(entity.getName());
	 * bean.setNameAsPerAdhar(entity.getNameAsPerAdhar());
	 * bean.setNicDate(entity.getNicDate());
	 * bean.setNicStatus(entity.getNicStatus());
	 * 
	 * bean.setPanCardNumber(entity.getPanCardNumber());
	 * bean.setPassportNumber(entity.getPassportNumber());
	 * bean.setPhoneNumber(entity.getPhoneNumber());
	 * bean.setPhotoName(entity.getPhoneNumber()); bean.setPwd(entity.getPwd());
	 * bean.setPwdType(entity.getPwdType());
	 * 
	 * bean.setQualification(entity.getQualification());
	 * bean.setRationNo(entity.getRationNo());
	 * bean.setSchemeName(entity.getSchemeName()); bean.setSex(entity.getSex());
	 * bean.setStateCode(entity.getStatus()); bean.setStatus(entity.getStatus());
	 * 
	 * bean.setTradeCode(entity.getTradeCode());
	 * bean.setUlbCode(entity.getUlbCode());
	 * bean.setVoterCardNumber(entity.getVoterCardNumber());
	 * bean.setWardNo(entity.getWardNo());
	 * 
	 * if (entity.getIsSamagra() == null) bean.setIsSamagra("N"); else
	 * bean.setIsSamagra(entity.getIsSamagra()); if (entity.getIsSamagra() == null)
	 * bean.setIsAdhaar("N"); else bean.setIsAdhaar(entity.getIsAdhhar()); return
	 * bean; }
	 */
	/*
	 * @Override public WCDShgBean WCDShgEntityToBean(WcdSHG entity) { WCDShgBean
	 * bean = new WCDShgBean();
	 * 
	 * bean.setId(entity.getId()); bean.setShgGroupCode(entity.getShgGroupCode());
	 * bean.setShgName(entity.getShgName());
	 * bean.setShgAuthPersonName(entity.getShgAuthPersonName());
	 * bean.setShgAddress(entity.getShgAddress());
	 * bean.setShgContactNo(entity.getShgContactNo());
	 * bean.setNewShgContactNo(entity.getNewShgContactNo());
	 * bean.setShgType(entity.getShgType());
	 * bean.setShgAccountNo(entity.getAccountNo());
	 * bean.setBankName(entity.getBankName());
	 * bean.setBranchName(entity.getBranchName());
	 * bean.setIfscCode(entity.getIfscCode());
	 * bean.setBranchAddress(entity.getBranchAddress());
	 * bean.setIsDeleted(entity.getIsDeleted());
	 * bean.setIsInterestedForStiching(entity.getIsInterestedForStiching());
	 * bean.setStichingCapacity(entity.getStichingCapacity());
	 * bean.setPerMemberCapacity(entity.getPerMemberCapacity()); //
	 * bean.setDemographyid(rowSet.getLong("demographyid")); //
	 * bean.setPerMemberCapacity(rowSet.getLong("per_member_capacity")); //
	 * bean.setStateDemographyId(rowSet.getLong("state_demography_id")); //
	 * bean.setDistrictDemographyId(rowSet.getLong("district_demography_id")); //
	 * bean.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id")); //
	 * bean.setBlockDemographyId(rowSet.getLong("block_demography_id")); //
	 * bean.setPanchayatDemographyId(rowSet.getLong("panchayat_demography_id")); //
	 * bean.setVillageDemographyId(rowSet.getLong("village_demography_id"));
	 * bean.setUnionName(entity.getUnionName());
	 * bean.setUnionAuthMobile(entity.getUnionAuthMobile());
	 * bean.setUnionAuthPerson(entity.getUnionAuthPerson());
	 * bean.setUnionDesignation(entity.getUnionDesignation());
	 * bean.setSanghMitraContactNo(entity.getSanghMitraContactNo());
	 * bean.setSanghMitraName(entity.getSanghMitraName());
	 * bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyid()
	 * )); bean.setIsApproved(entity.getIsApproved()); if (entity.getApprovedBy() !=
	 * null && !StringUtils.isEmpty(entity.getApprovedBy().toString())) { Users user
	 * = userRepository.findById(entity.getApprovedBy()); if (user != null) {
	 * UserBean approvedUserBean = convertService.userEntityToBean(user);
	 * bean.setApprovedBy(entity.getApprovedBy());
	 * bean.setApprovedByUser(approvedUserBean);
	 * bean.setApproveDate(entity.getApprovedDate());
	 * bean.setStrApproveDate(SUPUtil.convertDateToString(entity.getApprovedDate()))
	 * ; }
	 * 
	 * }
	 * 
	 * bean.setOnboardingDate(SUPUtil.convertDateToString(entity.getOnboardingDate()
	 * ));
	 * 
	 * bean.setSubDepartmentId(4L);
	 * bean.setSubDepartmentBean(CommonData.getInstance().subDepartmentBean.get(bean
	 * .getSubDepartmentId()));
	 * bean.setRequestDate(SUPUtil.convertDateToString(entity.getRequestDate()));
	 * bean.setApproveRemark(entity.getApproveRemark());
	 * 
	 * bean.setShgOwnerName(entity.getShgOwnerName());
	 * bean.setShgOwnerDesignation(entity.getShgOwnerDesignation());
	 * bean.setSessionId(entity.getSessionId()); if (entity.getSessionId() != null)
	 * { SchoolSessionMasterConfig schSsnMstConfig =
	 * schoolSessionMasterConfigRepository .findOne(entity.getSessionId());
	 * 
	 * if (null != schSsnMstConfig &&
	 * StringUtils.isNotBlank(schSsnMstConfig.getName())) {
	 * bean.setSessionStr(schSsnMstConfig.getName()); } } OrderConfiguration config
	 * = orderConfigurationRepository.findBySubDepartmentId(Constants.
	 * SUB_DEPARTMENT_ID_WCD); if (null != config && null != config.getId()) {
	 * bean.setOrderConfigBean(convertOrderConfigEntityToBean(config)); }
	 * 
	 * bean.setPayVendorId(entity.getPayVendorId()); return bean; }
	 */

	@Override
	public SrlmShgBean srlmShgEntityToBean(SrlmSHG entity) {
		SrlmShgBean bean = new SrlmShgBean();
		bean.setId(entity.getId());
		bean.setShgGroupCode(entity.getShgGroupCode());
		bean.setGroupName(entity.getGroupName());
		bean.setEntityCode(entity.getEntityCode());
		bean.setStrgroupFormationDate(entity.getGroupFormationDate());
		bean.setCompStatus(entity.getCompStatus());
		bean.setCooptionDate(entity.getCooptionDate());
		bean.setMeetingFrequency(entity.getMeetingFrequency());
		bean.setOpDateOfAccount(entity.getOpDateOfAccount());
		bean.setShgActive(entity.getShgActive());
		bean.setShgNameAcUpdated(entity.getShgNameAcUpdated());
		bean.setUsualAmountOfSaving(entity.getUsualAmountOfSaving());
		bean.setBankAccountNo(entity.getBankAccountNo());
		bean.setBankAccountNo1(entity.getBankAccountNo());
		bean.setPayVendorId(entity.getPayVendorId());

		try {
			if (null != entity.getBankCode() && !StringUtils.isEmpty(entity.getBankCode())
					&& entity.getBankBranchCode() != null && !StringUtils.isEmpty(entity.getBankBranchCode())) {
				SRLMBankDetails sRLMBankDetails = srlmBankDetailsRepository
						.findByBranchCodeAndBankCode(entity.getBankBranchCode(), entity.getBankCode());
				bean.setSrlmBankDetailsBean(convertBankEntityToBean(sRLMBankDetails));
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("branch code::" + entity.getBankBranchCode());
			System.out.println(entity.getBankCode());

		}
		bean.setIsApproved(entity.getIsApproved());
		if (entity.getApprovedBy() != null && !StringUtils.isEmpty(entity.getApprovedBy().toString())) {
			Optional<Users> user = userRepository.findById(entity.getApprovedBy());
			if (user.isPresent()) {
				UserBean approvedUserBean = userEntityToBean(user.get());
				bean.setApprovedBy(entity.getApprovedBy());
				bean.setApprovedByUser(approvedUserBean);
				bean.setApproveDate(entity.getApprovedDate());
				bean.setStrApproveDate(SUPUtil.convertDateToString(entity.getApprovedDate()));
			}
		}
		bean.setIsInterestedForStiching(entity.getIsInterestedForStiching());
		bean.setPerMemberCapacity(entity.getPerMemberCapacity());
		bean.setStichingCapacity(entity.getStichingCapacity());
		bean.setMobileNo(entity.getMobileNo());
		bean.setNewMobileNo(entity.getNewMobileNo());
		bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyid()));
		bean.setRequestDate(SUPUtil.convertDateToString(entity.getRequestDate()));
		bean.setApproveRemark(entity.getApproveRemark());
		bean.setSubDepartmentId(2L);
		bean.setSubDepartmentBean(CommonData.getInstance().subDepartmentBean.get(bean.getSubDepartmentId()));

		// bean.setBankCode(Long.parseLong(entity.getBankCode())); //
		if (entity.getBankBranchCode() != null 
		        && !entity.getBankBranchCode().trim().isEmpty()) {

		    bean.setBranchCode(Long.parseLong(entity.getBankBranchCode()));

		} else {

		    bean.setBranchCode(null); // ya 0L
		}

		// try { // SRLMBankDetails sulmBankBranchDetails =
		srlmBankDetailsRepository.findByBankCodeAndBranchCode(entity.getBankCode(), entity.getBankBranchCode()); //

		{
			bean.setIfscCode(""); // // e.printStackTrace(); // }
			bean.setSessionId(entity.getSessionId());
			if (entity.getSessionId() != null) {
				Optional<SchoolSessionMasterConfig> schSsnMstConfig = schoolSessionMasterConfigRepository.findById(entity.getSessionId());

				if (schSsnMstConfig.isPresent() && StringUtils.isNotBlank(schSsnMstConfig.get().getName())) {
					bean.setSessionStr(schSsnMstConfig.get().getName());
				}
			}
			bean.setShgOwnerName(entity.getShgOwnerName());
			bean.setShgOwnerDesignation(entity.getShgOwnerDesignation());
			return bean;
		}

//	  return bean; 
	}

	@Override
	public SrlmSHGMemberBean srlmShgMemberEntityToBean(SrlmShgMember entity) {
		SrlmSHGMemberBean bean = new SrlmSHGMemberBean();
		bean.setAcNo(entity.getAcNo());
		bean.setBelongingName(entity.getBelongingName());
		bean.setDob(entity.getDob());
		bean.setEducation(entity.getEducation());
		bean.setEntityCode(entity.getEntityCode());
		bean.setGender(entity.getGender());
		bean.setPreviousIncome(entity.getPreviousIncome());
		bean.setId(entity.getId());
		bean.setLeader(entity.getLeader());
		bean.setMemBankCode(entity.getMemBankCode());
		bean.setMemberName(entity.getMemberName());
		bean.setMemBranchCode(entity.getMemBranchCode());
		bean.setReligion(entity.getReligion());
		bean.setShgGroupCode(entity.getShgGroupCode());
		bean.setShgJoiningDate(entity.getShgJoiningDate());
		bean.setShgMemberCode(entity.getShgMemberCode());
		bean.setSocialCategory(entity.getSocialCategory());
		bean.setIsMemberCapableOfStitching(entity.getIsMemberCapableOfStitching());
		bean.setIsTrainingCompleted(entity.getIsTrainingCompleted());
		if (entity.getIsSamagra() == null)
			bean.setIsSamagra("N");
		else
			bean.setIsSamagra(entity.getIsSamagra());
		if (entity.getIsSamagra() == null)
			bean.setIsAdhar("N");
		else
			bean.setIsAdhar(entity.getIsAdhar());

		return bean;
	}

//	@Override 
//	public SrlmSHGMemberBean srlmShgMemberEntityToBean(SrlmShgMember srlmShgMember, SrlmBankData srlmBankData , SULMBankBranchDetailsBean sulmBankBranchDetailsBean) {
//
//		SrlmSHGMemberBean bean =srlmShgMemberEntityToBean(srlmShgMember);
//		bean.setBankName(srlmBankData.getBankName());
//		bean.setBranchName(sulmBankBranchDetailsBean.getBranchName());
//		bean.setIfscCode(sulmBankBranchDetailsBean.getIfsc_Code());
//
//		return bean;
//	}
	
	
	@Override
	public SrlmSHGMemberBean srlmShgMemberEntityToBean(
	        SrlmShgMember srlmShgMember,
	        SrlmBankData srlmBankData,
	        SULMBankBranchDetailsBean sulmBankBranchDetailsBean) {

	    SrlmSHGMemberBean bean =
	            srlmShgMemberEntityToBean(srlmShgMember);

	    if (srlmBankData != null) {
	        bean.setBankName(srlmBankData.getBankName());
	    }

	    if (sulmBankBranchDetailsBean != null) {
	        bean.setBranchName(
	                sulmBankBranchDetailsBean.getBranchName());

	        bean.setIfscCode(
	                sulmBankBranchDetailsBean.getIfsc_Code());
	    }

	    return bean;
	}
	/*
	 * @Override public WcdSHGMemberBean wcdShgMemberEntityToBean(WcdSHGMember
	 * entity) { WcdSHGMemberBean bean = new WcdSHGMemberBean();
	 * 
	 * bean.setMemberName(entity.getMemberName());
	 * bean.setMemberMobile(entity.getMemberMobile());
	 * bean.setMemberdob(SUPUtil.convertDateToString(entity.getDob()));
	 * bean.setShgMemberCode(entity.getShgMemberCode());
	 * bean.setEducation(entity.getEducation()); bean.setGender(entity.getGender());
	 * bean.setShgJoiningDate(SUPUtil.convertDateToString(entity.getShgJoiningDate()
	 * )); if (entity.getIsSamagra() == null) bean.setIsSamagra("N"); else
	 * bean.setIsSamagra(entity.getIsSamagra()); if (entity.getIsSamagra() == null)
	 * bean.setIsAdhaar("N"); else bean.setIsAdhaar(entity.getIsAdhar());
	 * 
	 * return bean; }
	 */
	@Override
	public UserDepartmentBean convertUserDepartmentEntityToBean(UserDepartment departmentUser) {
		UserDepartmentBean profileData = new UserDepartmentBean();

		Optional<Users> o = userRepository.findById(departmentUser.getUserId());//uf
		Users user = null;
		if(o.isPresent()) {
			user = o.get();
		}
		
		profileData.setOffice(convertOfficeEntityToBean(officeRepository.findByOfficeId(departmentUser.getOfficeId())));

		// profileData.setDesignation(convertService.designationEntityToBean(designationRepository.findByDesignationId(departmentUser.getDesignationId()).get(0)));
		profileData.setDesignation(departmentUser.getDesignation());
		profileData.setIsFinanceUser(departmentUser.getIsFinanceUser());
		profileData.setUser(userEntityToBean(user));
		profileData.setApproveCertificate(departmentUser.getApproveCertificate());
		profileData.setCertificate(departmentUser.getCertificate());
		profileData.setSignStatus(departmentUser.getSignStatus());
		profileData.setSignStatusDesciption(
				CommonData.getInstance().MstCerificateSignStatus.get(departmentUser.getSignStatus()));
		profileData.setIsCreateOrderPermission(departmentUser.getIsCreateOrderPermission());
		profileData.setDeclaration(departmentUser.getDeclaration());
		if (departmentUser.getApproveDate() != null) {
			profileData.setApproveDate(SUPUtil.convertDateToString(departmentUser.getApproveDate()));
		}
		if (departmentUser.getDeclaration() != null && departmentUser.getDeclaration()) {
			String fileName = documentsDeclarationPath + "declaration_" + departmentUser.getUserId() + ".pdf";
			profileData.setDeclarationFilePath(fileName);
		}
		Map<String, String> certificateMap = new LinkedHashMap<String, String>();
		if (departmentUser.getCertificate() != null && !StringUtils.isEmpty(departmentUser.getCertificate())) {
			X509Certificate userCert = CertificateUtil.getX509Certificate(departmentUser.getCertificate());
			logger.debug("Issuer Name : " + userCert.getIssuerX500Principal() + "SerialNumber : "
					+ userCert.getSerialNumber() + "Certificate subject: " + userCert.getSubjectDN()
					+ "Certificate issuer: " + userCert.getIssuerDN());
			certificateMap.put("Issuer Name",
					StringUtils.substringBefore(userCert.getIssuerX500Principal().getName(), ","));
			certificateMap.put("Certificate Subject",
					StringUtils.substringBefore(userCert.getSubjectDN().getName(), ","));
			certificateMap.put("Serial Number", userCert.getSerialNumber().toString());
			certificateMap.put("Certificate Issuer", userCert.getIssuerDN().getName());
		}

		profileData.setCertificateData(certificateMap);
		return profileData;
	}

	@Override
	public DemographyTypeBean demographyTypeEntityToBean(DemoGraphyType demography) {

		DemographyTypeBean bean = new DemographyTypeBean();
		bean.setDemograpgyTypeId(demography.getDemographyTypeId());
		bean.setDemographyTypeName(demography.getDemographyTypeName());
		return bean;
	}

	@Override
	public Users userBeanToEntity(Users entity, UserBean bean) {
		if (bean != null) {
			entity.setMobileNo(bean.getMobileNo());
			entity.setName(bean.getName());
			entity.setEmailId(bean.getEmailId());
			entity.setStatus(Constants.STATUS_ACTIVE);
			entity.setUsername(bean.getMobileNo());
		}
		return entity;
	}

	@Override
	public UserDepartment convertUserDepartmentBeanToEntity(UserDepartment userDepartment,
	                                                       UserDepartmentBean userDepartmentBean) {
	    if (userDepartment == null) {
	        userDepartment = new UserDepartment();
	    }
	    if (userDepartmentBean == null) {
	        return userDepartment;
	    }

	    String selectedType = (userDepartmentBean.getSelectedUserType() == null)
	            ? ""
	            : userDepartmentBean.getSelectedUserType().trim().toLowerCase();

	    if (selectedType.isEmpty()) {
	        String username = (userDepartmentBean.getUser() != null)
	                ? userDepartmentBean.getUser().getUsername() : null;
	        if (username != null) {
	            if (username.startsWith("SHG")) selectedType = "shg";
	            else if (username.startsWith("WR")) selectedType = "warehouse";
	            //***********rural mart user*************************************
	            else if (username.startsWith("RM")) selectedType = "ruralmart";
	            //******************************************************************
	        }
	        if (selectedType.isEmpty()) selectedType = "department";
	    }

	    userDepartment.setDesignation(userDepartmentBean.getDesignation());

	    if ("warehouse".equals(selectedType)) {
	        // Warehouses belong to MP state — not demography id 1 (Andaman)
	        userDepartment.setDemographyId(Constants.MADHYA_PRADESH_STATE_DEMOGRAPHY_ID);
	        userDepartment.setSubDepartmentId(2L);
	        userDepartment.setOfficeId(2L);
	        return userDepartment;
	    }

	    if ("shg".equals(selectedType)) {
	        userDepartment.setOfficeId(null);
	        // optional: userDepartment.setDemographyId(1);
	        return userDepartment;
	    }

	    if (userDepartmentBean.getOffice() != null &&
	            userDepartmentBean.getOffice().getOfficeId() != null) {
	            userDepartment.setOfficeId(userDepartmentBean.getOffice().getOfficeId());
	        } else {
	            userDepartment.setOfficeId(null);
	        }

	    return userDepartment;
	}


	/*
	 * @Override public UserDepartment
	 * convertUserDepartmentBeanToEntity(UserDepartment userDepartment,
	 * UserDepartmentBean userDepartmentBean) {
	 * userDepartment.setOfficeId(userDepartmentBean.getOffice().getOfficeId());
	 * userDepartment.setDesignation(userDepartmentBean.getDesignation()); return
	 * userDepartment; }
	 */

	/*
	 * @Override public SchoolMasterBean
	 * convertSchoolMasterEntityToBean(SchoolMaster entity) { SchoolMasterBean bean
	 * = new SchoolMasterBean(); bean.setSchoolId(entity.getSchoolId());
	 * bean.setDataDistrictName(entity.getDataDistrictName());
	 * bean.setDataBlockName(entity.getDataBlockName());
	 * bean.setJskCode(entity.getJskCode()); bean.setJskName(entity.getJskName());
	 * bean.setSchoolName(entity.getSchoolName());
	 * bean.setSchCode(entity.getSchCode());
	 * bean.setDataLocalbody(entity.getDataLocalbody());
	 * bean.setDataZonePanchayat(entity.getDataZonePanchayat());
	 * bean.setDataVillageWard(entity.getDataVillageWard());
	 * bean.setRuralUrban(entity.getRuralUrban());
	 * bean.setCategory(entity.getCategory()); bean.setIsUrban(entity.getIsUrban());
	 * 
	 * if (null != entity.getSchCode() && null != entity.getSessionId()) {
	 * bean.setSessionId(entity.getSessionId());
	 * 
	 * SchoolSessionMasterConfig schSsnMstConfig =
	 * schoolSessionMasterConfigRepository .findOne(entity.getSessionId());
	 * 
	 * if (null != schSsnMstConfig &&
	 * StringUtils.isNotBlank(schSsnMstConfig.getName())) {
	 * bean.setSessionName(schSsnMstConfig.getName()); }
	 * 
	 * SchoolSessionDetailConfig schSsnDtlConfig =
	 * schoolSessionDetailConfigRepository
	 * .findBySchCodeAndSessionId(entity.getSchCode(), entity.getSessionId());
	 * 
	 * if (null != schSsnDtlConfig && null != schSsnDtlConfig.getId()) {
	 * SchoolSessionDetailConfigBean schSsnDtlConfigBean =
	 * convertSchoolSessionDetailConfigEntityToBean( schSsnDtlConfig); if (null !=
	 * schSsnDtlConfigBean && null != schSsnDtlConfigBean.getId()) {
	 * 
	 * bean.setOrderStatus2020(schSsnDtlConfigBean.getOrderPlacedStatus());
	 * bean.setMaleCount(schSsnDtlConfigBean.getMaleCount());
	 * bean.setFemaleCount(schSsnDtlConfigBean.getFemaleCount());
	 * bean.setTotalCount(schSsnDtlConfigBean.getTotalCount());
	 * 
	 * if (schSsnDtlConfigBean.getSchoolDataFinalized().equals(Constants.
	 * SCHOOL_DATA_FINALIZED)) { bean.setSchoolDataFinalized(Constants.TRUE); } else
	 * if (schSsnDtlConfigBean.getSchoolDataFinalized()
	 * .equals(Constants.SCHOOL_DATA_NOT_FINALIZED)) {
	 * bean.setSchoolDataFinalized(Constants.FALSE); }
	 * bean.setSchSsnDtlConfigBean(schSsnDtlConfigBean); } } }
	 * 
	 * // bean.setSchoolClassDetails(schoolMasterService.
	 * getschoolClassDetailsBySchoolCode(bean.getSchCode()));
	 * bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyId()
	 * )); if (bean.getIsUrban() != null && entity.getLocalbodyDemographyId() !=
	 * null && bean.getIsUrban() == 1) {
	 * bean.getLocation().setLocalBody(CommonData.getInstance().demography.get(
	 * entity.getLocalbodyDemographyId())); }
	 * 
	 * bean.setAuthorizedPerson(entity.getAuthorizedPerson());
	 * bean.setAuthorizedMobile(entity.getAuthorizedMobile());
	 * bean.setAuthorizedDesignation(entity.getAuthorizedDesignation()); //
	 * bean.setSchoolDataFinalized(entity.getSchoolDataFinalized());
	 * 
	 * bean.setLatitude(entity.getLatitude());
	 * bean.setLongitude(entity.getLongitude()); String mapLocationTitle = ""; try {
	 * mapLocationTitle = bean.getSchCode() + " " + bean.getSchoolName() + " " +
	 * bean.getDataVillageWard() + " ," + bean.getDataZonePanchayat() +
	 * bean.getLocation().getEducationBlock().getDemoGraphyNameEnglish(); } catch
	 * (Exception e) { // TODO: handle exception }
	 * bean.setMapLocationTitle(mapLocationTitle); //
	 * bean.setTotalCount(entity.getTotalCount()); //
	 * bean.setMaleCount(entity.getMaleCount()); //
	 * bean.setFemaleCount(entity.getFemaleCount());
	 * 
	 * if(entity.getIsUrban() !=null && entity.getIsUrban()>0) {
	 * bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyId()
	 * )); }else { bean.setLocation(SUPUtil.getLocationParentDemography(entity.
	 * getBlockDemographyId())); }
	 * bean.getLocation().setState(CommonData.getInstance().demography.get(entity.
	 * getStateDemographyId()));
	 * bean.getLocation().setDistrict(CommonData.getInstance().demography.get(entity
	 * .getDistrictDemographyId()));
	 * bean.getLocation().setBlock(CommonData.getInstance().demography.get(entity.
	 * getBlockDemographyId()));
	 * bean.getLocation().setLocalBody(CommonData.getInstance().demography.get(
	 * entity.getLocalbodyDemographyId()));
	 * bean.getLocation().setVillage(CommonData.getInstance().demography.get(entity.
	 * getDemographyId()));
	 * 
	 * 
	 * // private List<SchoolClassDetailsBean> schoolClassDetails; return bean; }
	 */
	/*
	 * @Override public SchoolClassDetailsBean
	 * convertSchoolClassDetailsEntityToBean(SchoolClassDetails entity) {
	 * SchoolClassDetailsBean bean = new SchoolClassDetailsBean();
	 * bean.setClassId(entity.getClassId());
	 * bean.setClassTypeId(entity.getClassTypeId());
	 * bean.setDisplayClass(Constants.DISPLAY_CLASS + entity.getClassTypeId());
	 * bean.setTotalCount(entity.getTotalCount());
	 * bean.setFemaleCount(entity.getFemaleCount());
	 * bean.setMaleCount(entity.getMaleCount());
	 * bean.setSchoolCode(entity.getSchoolCode());
	 * bean.setOrderStatus2020(entity.getOrderStatus2020());
	 * bean.setSessionId(entity.getSessionId()); return bean; }
	 */
	@Override
	public SRLMBankDetailsBean convertBankEntityToBean(SRLMBankDetails entity) {

		SRLMBankDetailsBean bean = new SRLMBankDetailsBean();
		if (entity != null) {
			bean.setId(entity.getId());
			bean.setAddress(entity.getAddress());
			bean.setBankCode(entity.getBankCode());
			bean.setBankName(entity.getBankName());
			bean.setBranchCode(entity.getBranchCode());
			bean.setBranchName(entity.getBranchName());
			bean.setDistrictName(entity.getDistrictName());
			bean.setIfscCode(entity.getIfscCode());

		}
		return bean;
	}

	/*
	 * @Override public UniformSizeMasterBean
	 * convertUniformSizeMasterDetailsEntityToBean(UniformSizeMaster entity) {
	 * 
	 * UniformSizeMasterBean bean = new UniformSizeMasterBean();
	 * 
	 * if (null != entity && null != entity.getId()) { bean.setId(entity.getId());
	 * bean.setSizeCode(entity.getSizeCode());
	 * bean.setSizeDesc(entity.getSizeDesc());
	 * bean.setEnabled(entity.getIsActive()); }
	 * 
	 * return bean; }
	 */
	/*
	 * @Override public SchoolClassSizeDetailsBean
	 * convertSchoolClassSizeDetailsEntityToBean(SchoolClassSizeDetails entity) {
	 * SchoolClassSizeDetailsBean bean = new SchoolClassSizeDetailsBean();
	 *
	 * if(entity!=null){ UniformSizeMasterBean uniformSizeBean=
	 * CommonData.getInstance().uniformSizeMaster.get(entity.getSize_id());
	 * bean.setGender(entity.getGender());
	 * bean.setSize(uniformSizeBean.getSizeCode()); //SchoolClassSizeDetails sch
	 * =schoolClassSizeDetailsRepository.findByClassId(entity.getClassId()); //bean
	 * } return bean; }
	 */
	/*
	 * @Override public UniformSizeMasterBean
	 * unifornSizeEntityToBean(UniformSizeMaster uniformSize) { // TODO
	 * Auto-generated method stub UniformSizeMasterBean bean =new
	 * UniformSizeMasterBean(); bean.setSizeCode(uniformSize.getSizeCode()); return
	 * bean; }
	 */
	/*
	 * @Override public SchoolClassSizeDetails
	 * convertSchoolClassSizeDetailsBeanToEntity(SchoolClassSizeDetails sizeDetails,
	 * SchoolClassSizeDetailsBean bean) {
	 * 
	 * if (null != bean) { sizeDetails.setClassId(bean.getClassId());
	 * sizeDetails.setCount(bean.getCount());
	 * sizeDetails.setGender(bean.getGender());
	 * sizeDetails.setSizeId(bean.getSizeId());
	 * sizeDetails.setSchCode(bean.getSchCode()); AuditableBean auditableBean = new
	 * AuditableBean(); boolean modifyParam = false; if (null !=
	 * sizeDetails.getId()) { modifyParam = true; }
	 * setAuditableParams(auditableBean, modifyParam);
	 * 
	 * if (!modifyParam) { sizeDetails.setCreatedBy(auditableBean.getCreatedBy());
	 * sizeDetails.setCreatedDate(auditableBean.getCreatedDate()); }
	 * 
	 * if (modifyParam) { sizeDetails.setModifiedBy(auditableBean.getModifiedBy());
	 * sizeDetails.setModifiedDate(auditableBean.getCreatedDate()); }
	 * 
	 * }
	 * 
	 * return sizeDetails; }
	 */
	public void setAuditableParams(AuditableBean auditableBean, boolean modifyParam) {

		if (null != auditableBean) {
			user = SUPUtil.getUserDetail();
			if (!modifyParam) {
				auditableBean.setCreatedBy(user.getUsername());
				auditableBean.setCreatedDate(new Date());
			}

			if (modifyParam) {
				auditableBean.setModifiedBy(user.getUsername());
				auditableBean.setModifiedDate(new Date());
			}

		}

	}

	/*
	 * @Override public SchoolClassSizeDetailsBean
	 * convertSchoolClassSizeDetailsEntityToBean(SchoolClassSizeDetails sizeDetails)
	 * {
	 * 
	 * SchoolClassSizeDetailsBean sizeDetailsBean = new
	 * SchoolClassSizeDetailsBean(); if (null != sizeDetails && null !=
	 * sizeDetails.getId()) { sizeDetailsBean.setClassId(sizeDetails.getClassId());
	 * SchoolClassDetails classDetails =
	 * schoolClassDetailsRepository.findOne(sizeDetailsBean.getClassId());
	 * sizeDetailsBean.setClassDetailsBean(convertSchoolClassDetailsEntityToBean(
	 * classDetails)); sizeDetailsBean.setCount(sizeDetails.getCount());
	 * sizeDetailsBean.setGender(sizeDetails.getGender());
	 * sizeDetailsBean.setId(sizeDetails.getId());
	 * sizeDetailsBean.setSchCode(sizeDetails.getSchCode());
	 * sizeDetailsBean.setSizeId(sizeDetails.getSizeId());
	 * 
	 * sizeDetailsBean.setSizeMasterBean(
	 * convertUniformSizeMasterDetailsEntityToBean(
	 * uniformSizeMasterRepository.findOne(sizeDetails.getSizeId())));
	 * 
	 * }
	 * 
	 * return sizeDetailsBean; }
	 */
	/*
	 * @Override public SchoolUniformOrderBean
	 * convertSchoolUniformOrderEntityToBean(SchoolUniformOrder entity) {
	 * 
	 * SchoolUniformOrderBean bean = new SchoolUniformOrderBean(); try {
	 * bean.setId(entity.getId()); bean.setOrderId(entity.getOrderId());
	 * bean.setOrderDate(entity.getOrderDate());
	 * bean.setOrderDateStr(SUPUtil.convertDateToString(entity.getOrderDate()));
	 * bean.setSchCode(entity.getSchCode()); bean.setMobileNo(entity.getMobileNo());
	 * bean.setShgGroupCode(entity.getShgGroupCode());
	 * bean.setSubDepartmentId(entity.getSubDepartmentId());
	 * bean.setBoyStudentCount(entity.getBoyStudentCount());
	 * bean.setGirlStudentCount(entity.getGirlStudentCount());
	 * bean.setTotalCount(entity.getTotalCount());
	 * bean.setUnitPrice(entity.getUnitPrice());
	 * bean.setTotalOrderQty(entity.getTotalOrderQty()); bean.setTotalOrderAmount(
	 * SUPUtil.calculateTotalOrderAmount(entity.getUnitPrice(),
	 * entity.getTotalOrderQty()));
	 * bean.setInitialReleaseAmount(entity.getInitialReleaseAmount());
	 * 
	 * bean.setDeliveredBy(entity.getDeliveredBy());
	 * bean.setDeliveredQty(entity.getDeliveredQty());
	 * bean.setRejectedQty(entity.getRejectedQty());
	 * bean.setDeliveredByName(entity.getDeliveredByName());
	 * bean.setDeliveredByMobile(entity.getDeliveredByMobile());
	 * bean.setDeliveryDate(entity.getDeliveryDate());
	 * bean.setDeliveryDateStr(SUPUtil.convertDateToString(entity.getDeliveryDate())
	 * );
	 * 
	 * bean.setReadyToDeliveredBy(entity.getReadyToDeliveredBy());
	 * bean.setStitchedQty(entity.getStitchedQty());
	 * bean.setReadyToDeliveredQty(entity.getReadyToDeliveredQty());
	 * bean.setReadyToRejectedQty(entity.getReadyToRejectedQty());
	 * bean.setReadyToDeliveredByName(entity.getReadyToDeliveredByName());
	 * bean.setReadyToDeliveredByMobile(entity.getReadyToDeliveredByMobile());
	 * bean.setReadyToDeliveryDate(SUPUtil.convertDateToString(entity.
	 * getReadyToDeliveryDate()));
	 * 
	 * bean.setDispatchDate(entity.getDispatchDate());
	 * bean.setDispatchDateStr(SUPUtil.convertDateToString(entity.getDispatchDate())
	 * );
	 * 
	 * bean.setFailCounter(entity.getFailCounter());
	 * 
	 * bean.setOrderStatus(entity.getOrderStatus());
	 * bean.setOrderStatusStr(CommonData.getInstance().mstOrderStatus.get(entity.
	 * getOrderStatus())); bean.setPaidAmount(entity.getPaidAmount());
	 * 
	 * bean.setInitialReleaseAmount(entity.getInitialReleaseAmount());
	 * 
	 * if(null != entity.getIntermediateReleaseAmount() &&
	 * entity.getIntermediateReleaseAmount().compareTo(BigDecimal.ZERO) ==
	 * Constants.GREATER) {
	 * bean.setIntermediateReleaseAmount(entity.getIntermediateReleaseAmount()); }
	 * else { if(entity.getAdvancePaymentPer().compareTo(BigDecimal.ZERO) ==
	 * Constants.SMALLER) { bean.setIntermediateReleaseAmount(new
	 * BigDecimal(entity.getTotalOrderQty()).multiply(entity.getUnitPrice().multiply
	 * (entity.getIntermediatePaymentPer().divide(new BigDecimal(100))))); } }
	 * 
	 * bean.setIntermediateReleaseAmount(entity.getIntermediateReleaseAmount()); if
	 * (null != entity.getIntermediatePaymentStatus()) {
	 * bean.setIntermediatePaymentStatus(entity.getIntermediatePaymentStatus());
	 * bean.setIntermediatePaymentStatusStr(CommonData.getInstance().
	 * mstIntermediatePaymentStatus .get(entity.getIntermediatePaymentStatus())); }
	 * 
	 * if (null != entity.getIntermediatePaymentAckDate()) {
	 * bean.setIntermediatePaymentAckDate(entity.getIntermediatePaymentAckDate());
	 * bean.setIntermediatePaymentAckDateStr(
	 * SUPUtil.convertDateToString(entity.getIntermediatePaymentAckDate())); }
	 * 
	 * if (null != entity.getIntermediatePaymentDate()) {
	 * bean.setIntermediatePaymentDate(entity.getIntermediatePaymentDate());
	 * bean.setIntermediatePaymentDateStr(SUPUtil.convertDateToString(entity.
	 * getIntermediatePaymentDate())); }
	 * 
	 * if (null != entity.getIntermediatePaymentInitiateDate()) {
	 * bean.setIntermediatePaymentInitiateDate(entity.
	 * getIntermediatePaymentInitiateDate());
	 * bean.setIntermediatePaymentInitiateDateStr(
	 * SUPUtil.convertDateToString(entity.getIntermediatePaymentInitiateDate())); }
	 * 
	 * bean.setPaymentAckDate(entity.getPaymentAckDate());
	 * bean.setPaymentAckDateStr(SUPUtil.convertDateToString(entity.
	 * getPaymentAckDate()));
	 * 
	 * bean.setPaymentDate(entity.getPaymentDate());
	 * bean.setPaymentDateStr(SUPUtil.convertDateToString(entity.getPaymentDate()));
	 * 
	 * bean.setPaymentInitiateDate(entity.getPaymentInitiateDate());
	 * bean.setPaymentInitiateDateStr(SUPUtil.convertDateToString(entity.
	 * getPaymentInitiateDate()));
	 * 
	 * 
	 * bean.setDemographyId(entity.getDemographyId());
	 * bean.setStateDemographyId(entity.getStateDemographyId());
	 * bean.setDistrictDemographyId(rowSet.getLong("district_demography_id"));
	 * bean.setBlockDemographyId(rowSet.getLong("block_demography_id"));
	 * bean.setLocalbodyDemographyId(rowSet.getLong("localbody_demography_id"));
	 * 
	 * bean.setIsUrban(entity.getIsUrban());
	 * bean.setSubDepartmentBean(CommonData.getInstance().subDepartmentBean.get(
	 * entity.getSubDepartmentId()));
	 * bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyId()
	 * )); bean.getLocation().setLocalBody(CommonData.getInstance().demography.get(
	 * entity.getLocalbodyDemographyId())); bean.setUserId(entity.getUserId());
	 * bean.setCreatedBy(entity.getCreatedBy());
	 * bean.setCreatedDate(entity.getCreatedDate());
	 * bean.setModifiedBy(entity.getModifiedBy());
	 * bean.setModifiedDate(entity.getModifiedDate());
	 * 
	 * if (bean.getSubDepartmentBean().getSubDepartmentCode().equalsIgnoreCase(
	 * Constants.DEPARTMENT_CODE_SULM)) { bean.setIsUrban(1L); }
	 * 
	 * bean.setIsUrban(entity.getIsUrban());
	 * 
	 * bean.setSchoolName(entity.getSchoolName());
	 * bean.setShgName(entity.getShgName());
	 * bean.setCreatedByName(entity.getCreatedByName());
	 * bean.setCreatedByMobileno(entity.getCreatedByMobileno());
	 * bean.setfPaymentInitiateDate(entity.getfPaymentInitiateDate());
	 * bean.setfPaymentInitiateDateStr(SUPUtil.convertDateToString(entity.
	 * getfPaymentInitiateDate())); bean.setfPaymentDate(entity.getfPaymentDate());
	 * bean.setfPaymentDateStr(SUPUtil.convertDateToString(entity.getfPaymentDate())
	 * ); bean.setfPaymentAckDate(entity.getfPaymentAckDate());
	 * bean.setfPaymentAckDateStr(SUPUtil.convertDateToString(entity.
	 * getfPaymentAckDate()));
	 * bean.setFinalReleaseAmount(entity.getFinalReleaseAmount());
	 * 
	 * bean.setIntermediatePaymentStatus(entity.getIntermediatePaymentStatus());
	 * bean.setIntermediatePaymentPer(entity.getIntermediatePaymentPer());
	 * bean.setPayVendorId(entity.getPayVendorId());
	 * 
	 * bean.setAdvancePaymentPer(entity.getAdvancePaymentPer());
	 * 
	 * if (null != entity.getSessionId()) {
	 * bean.setSessionId(entity.getSessionId()); SchoolSessionMasterConfig
	 * masterConfig = schoolSessionMasterConfigRepository
	 * .findOne(entity.getSessionId()); if (null != masterConfig && null !=
	 * masterConfig.getName()) { bean.setSessionName(masterConfig.getName()); } }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); }
	 * 
	 * return bean; }
	 */

	/*
	 * @Override public UploadPDFResponseAdvancePaymentFlagBean
	 * convertUploadPDFResponseAdvancePaymentFlagEntityToBean(
	 * UploadPDFResponseAdvancePaymentFlag entity) {
	 * 
	 * UploadPDFResponseAdvancePaymentFlagBean bean = new
	 * UploadPDFResponseAdvancePaymentFlagBean(); try { bean.setId(entity.getId());
	 * bean.setOrderId(entity.getOrderId());
	 * bean.setOrderDate(entity.getOrderDate());
	 * bean.setOrderDateStr(SUPUtil.convertDateToString(entity.getOrderDate()));
	 * bean.setSchCode(entity.getSchCode()); bean.setMobileNo(entity.getMobileNo());
	 * bean.setShgGroupCode(entity.getShgGroupCode());
	 * bean.setSubDepartmentId(entity.getSubDepartmentId());
	 * bean.setBoyStudentCount(entity.getBoyStudentCount());
	 * bean.setGirlStudentCount(entity.getGirlStudentCount());
	 * bean.setTotalCount(entity.getTotalCount());
	 * bean.setUnitPrice(entity.getUnitPrice());
	 * bean.setTotalOrderQty(entity.getTotalOrderQty()); bean.setTotalOrderAmount(
	 * SUPUtil.calculateTotalOrderAmount(entity.getUnitPrice(),
	 * entity.getTotalOrderQty()));
	 * bean.setInitialReleaseAmount(entity.getInitialReleaseAmount());
	 * 
	 * bean.setDeliveredBy(entity.getDeliveredBy());
	 * bean.setDeliveredQty(entity.getDeliveredQty());
	 * bean.setRejectedQty(entity.getRejectedQty());
	 * bean.setDeliveredByName(entity.getDeliveredByName());
	 * bean.setDeliveredByMobile(entity.getDeliveredByMobile());
	 * bean.setDeliveryDate(entity.getDeliveryDate());
	 * bean.setDeliveryDateStr(SUPUtil.convertDateToString(entity.getDeliveryDate())
	 * );
	 * 
	 * bean.setReadyToDeliveredBy(entity.getReadyToDeliveredBy());
	 * bean.setStitchedQty(entity.getStitchedQty());
	 * bean.setReadyToDeliveredQty(entity.getReadyToDeliveredQty());
	 * bean.setReadyToRejectedQty(entity.getReadyToRejectedQty());
	 * bean.setReadyToDeliveredByName(entity.getReadyToDeliveredByName());
	 * bean.setReadyToDeliveredByMobile(entity.getReadyToDeliveredByMobile());
	 * bean.setReadyToDeliveryDate(SUPUtil.convertDateToString(entity.
	 * getReadyToDeliveryDate()));
	 * 
	 * bean.setDispatchDate(entity.getDispatchDate());
	 * bean.setDispatchDateStr(SUPUtil.convertDateToString(entity.getDispatchDate())
	 * );
	 * 
	 * bean.setFailCounter(entity.getFailCounter());
	 * 
	 * bean.setOrderStatus(entity.getOrderStatus());
	 * bean.setOrderStatusStr(CommonData.getInstance().mstOrderStatus.get(entity.
	 * getOrderStatus())); bean.setPaidAmount(entity.getPaidAmount());
	 * 
	 * bean.setInitialReleaseAmount(entity.getInitialReleaseAmount());
	 * bean.setIntermediateReleaseAmount(entity.getIntermediateReleaseAmount()); if
	 * (null != entity.getIntermediatePaymentStatus()) {
	 * bean.setIntermediatePaymentStatus(entity.getIntermediatePaymentStatus());
	 * bean.setIntermediatePaymentStatusStr(CommonData.getInstance().
	 * mstIntermediatePaymentStatus .get(entity.getIntermediatePaymentStatus())); }
	 * 
	 * if (null != entity.getIntermediatePaymentAckDate()) {
	 * bean.setIntermediatePaymentAckDate(entity.getIntermediatePaymentAckDate());
	 * bean.setIntermediatePaymentAckDateStr(
	 * SUPUtil.convertDateToString(entity.getIntermediatePaymentAckDate())); }
	 * 
	 * if (null != entity.getIntermediatePaymentDate()) {
	 * bean.setIntermediatePaymentDate(entity.getIntermediatePaymentDate());
	 * bean.setIntermediatePaymentDateStr(SUPUtil.convertDateToString(entity.
	 * getIntermediatePaymentDate())); }
	 * 
	 * if (null != entity.getIntermediatePaymentInitiateDate()) {
	 * bean.setIntermediatePaymentInitiateDate(entity.
	 * getIntermediatePaymentInitiateDate());
	 * bean.setIntermediatePaymentInitiateDateStr(
	 * SUPUtil.convertDateToString(entity.getIntermediatePaymentInitiateDate())); }
	 * 
	 * bean.setPaymentAckDate(entity.getPaymentAckDate());
	 * bean.setPaymentAckDateStr(SUPUtil.convertDateToString(entity.
	 * getPaymentAckDate()));
	 * 
	 * bean.setPaymentDate(entity.getPaymentDate());
	 * bean.setPaymentDateStr(SUPUtil.convertDateToString(entity.getPaymentDate()));
	 * 
	 * bean.setPaymentInitiateDate(entity.getPaymentInitiateDate());
	 * bean.setPaymentInitiateDateStr(SUPUtil.convertDateToString(entity.
	 * getPaymentInitiateDate())); bean.setIsUrban(entity.getIsUrban());
	 * bean.setSubDepartmentBean(CommonData.getInstance().subDepartmentBean.get(
	 * entity.getSubDepartmentId()));
	 * bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyId()
	 * )); bean.getLocation().setLocalBody(CommonData.getInstance().demography.get(
	 * entity.getLocalbodyDemographyId())); bean.setUserId(entity.getUserId());
	 * bean.setCreatedBy(entity.getCreatedBy());
	 * bean.setCreatedDate(entity.getCreatedDate());
	 * bean.setModifiedBy(entity.getModifiedBy());
	 * bean.setModifiedDate(entity.getModifiedDate());
	 * 
	 * 
	 * if (bean.getSubDepartmentBean().getSubDepartmentCode().equalsIgnoreCase(
	 * Constants.DEPARTMENT_CODE_SULM)) { bean.setIsUrban(1L); }
	 * 
	 * 
	 * bean.setIsUrban(entity.getIsUrban());
	 * 
	 * bean.setSchoolName(entity.getSchoolName());
	 * bean.setShgName(entity.getShgName());
	 * bean.setCreatedByName(entity.getCreatedByName());
	 * bean.setCreatedByMobileno(entity.getCreatedByMobileno());
	 * bean.setfPaymentInitiateDate(entity.getfPaymentInitiateDate());
	 * bean.setfPaymentInitiateDateStr(SUPUtil.convertDateToString(entity.
	 * getfPaymentInitiateDate())); bean.setfPaymentDate(entity.getfPaymentDate());
	 * bean.setfPaymentDateStr(SUPUtil.convertDateToString(entity.getfPaymentDate())
	 * ); bean.setfPaymentAckDate(entity.getfPaymentAckDate());
	 * bean.setfPaymentAckDateStr(SUPUtil.convertDateToString(entity.
	 * getfPaymentAckDate()));
	 * bean.setFinalReleaseAmount(entity.getFinalReleaseAmount());
	 * 
	 * bean.setIntermediatePaymentStatus(entity.getIntermediatePaymentStatus());
	 * bean.setIntermediatePaymentPer(entity.getIntermediatePaymentPer());
	 * bean.setPayVendorId(entity.getPayVendorId());
	 * 
	 * bean.setAdvancePaymentPer(entity.getAdvancePaymentPer());
	 * bean.setFileName(entity.getFileName());
	 * bean.setAdvancePaymentStatus(entity.getAdvancePaymentStatus());
	 * bean.setIsPaymentByDistrict(entity.getIsPaymentByDistrict());
	 * bean.setControllerFinanceStatus(entity.getControllerFinanceStatus());
	 * bean.setCheckerRemark(entity.getCheckerRemark());
	 * bean.setApproveRemark(entity.getApproveRemark());
	 * bean.setApproverFlag(entity.getApproverFlag());
	 * bean.setIsApprovedByFinance(entity.getIsApprovedByFinance());
	 * 
	 * if (null != entity.getSessionId()) {
	 * bean.setSessionId(entity.getSessionId()); SchoolSessionMasterConfig
	 * masterConfig = schoolSessionMasterConfigRepository
	 * .findOne(entity.getSessionId()); if (null != masterConfig && null !=
	 * masterConfig.getName()) { bean.setSessionName(masterConfig.getName()); } }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); }
	 * 
	 * return bean; }
	 */
	@Override
	public SchoolUniformOrderBean convertSchoolUniformOrderDraftEntityToBean(SchoolUniformOrderDraft entity) {

		SchoolUniformOrderBean bean = new SchoolUniformOrderBean();
		try {
			bean.setId(entity.getId());
			bean.setOrderId(entity.getOrderId());
			bean.setOrderDate(entity.getOrderDate());
			bean.setOrderDateStr(SUPUtil.convertDateToString(entity.getOrderDate()));
			bean.setSchCode(entity.getSchCode());
			bean.setMobileNo(entity.getMobileNo());
			bean.setShgGroupCode(entity.getShgGroupCode());
			bean.setSubDepartmentId(entity.getSubDepartmentId());
			bean.setBoyStudentCount(entity.getBoyStudentCount());
			bean.setGirlStudentCount(entity.getGirlStudentCount());
			bean.setTotalCount(entity.getTotalCount());
			bean.setUnitPrice(entity.getUnitPrice());
			bean.setTotalOrderQty(entity.getTotalOrderQty());
			bean.setTotalOrderAmount(
					SUPUtil.calculateTotalOrderAmount(entity.getUnitPrice(), entity.getTotalOrderQty()));
			bean.setInitialReleaseAmount(entity.getInitialReleaseAmount());

			bean.setDeliveredBy(entity.getDeliveredBy());
			bean.setDeliveredQty(entity.getDeliveredQty());
			bean.setRejectedQty(entity.getRejectedQty());
			bean.setDeliveredByName(entity.getDeliveredByName());
			bean.setDeliveredByMobile(entity.getDeliveredByMobile());
			bean.setDeliveryDate(entity.getDeliveryDate());
			bean.setDeliveryDateStr(SUPUtil.convertDateToString(entity.getDeliveryDate()));

			bean.setReadyToDeliveredBy(entity.getReadyToDeliveredBy());
			bean.setStitchedQty(entity.getStitchedQty());
			bean.setReadyToDeliveredQty(entity.getReadyToDeliveredQty());
			bean.setReadyToRejectedQty(entity.getReadyToRejectedQty());
			bean.setReadyToDeliveredByName(entity.getReadyToDeliveredByName());
			bean.setReadyToDeliveredByMobile(entity.getReadyToDeliveredByMobile());
			bean.setReadyToDeliveryDate(SUPUtil.convertDateToString(entity.getReadyToDeliveryDate()));

			bean.setDispatchDate(entity.getDispatchDate());
			bean.setDispatchDateStr(SUPUtil.convertDateToString(entity.getDispatchDate()));

			bean.setFailCounter(entity.getFailCounter());

			bean.setOrderStatus(entity.getOrderStatus());

			if (entity.getOrderStatus() == Constants.DRAFT_ORDER_STATUS_PENDING)
				bean.setOrderStatusStr(Constants.DRAFT_ORDER_STATUS_PENDING_STR);
			if (entity.getOrderStatus() == Constants.DRAFT_ORDER_STATUS_APPROVED)
				bean.setOrderStatusStr(Constants.DRAFT_ORDER_STATUS_APPROVED_STR);
			if (entity.getOrderStatus() == Constants.DRAFT_ORDER_STATUS_REJECTED)
				bean.setOrderStatusStr(Constants.DRAFT_ORDER_STATUS_REJECTED_STR);
			if (entity.getOrderStatus() == Constants.DRAFT_ORDER_STATUS_INITIATE)
				bean.setOrderStatusStr(Constants.DRAFT_ORDER_STATUS_INITIATE_STR);
			if (entity.getOrderStatus() == Constants.DRAFT_ORDER_STATUS_PARTIAL_APPROVED)
				bean.setOrderStatusStr(Constants.DRAFT_ORDER_STATUS_PARTIAL_APPROVED_STR);

			bean.setPaidAmount(entity.getPaidAmount());

			bean.setInitialReleaseAmount(entity.getInitialReleaseAmount());
			/*
			 * if(null != entity.getIntermediateReleaseAmount() &&
			 * entity.getIntermediateReleaseAmount().compareTo(BigDecimal.ZERO) ==
			 * Constants.GREATER) {
			 * bean.setIntermediateReleaseAmount(entity.getIntermediateReleaseAmount()); }
			 * else { if(entity.getAdvancePaymentPer().compareTo(BigDecimal.ZERO) ==
			 * Constants.SMALLER) { bean.setIntermediateReleaseAmount(new
			 * BigDecimal(entity.getTotalOrderQty()).multiply(entity.getUnitPrice().multiply
			 * (entity.getIntermediatePaymentPer().divide(new BigDecimal(100))))); } }
			 */

			bean.setIsUrban(entity.getIsUrban());
			bean.setSubDepartmentBean(CommonData.getInstance().subDepartmentBean.get(entity.getSubDepartmentId()));
			bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyId()));
			bean.getLocation().setLocalBody(CommonData.getInstance().demography.get(entity.getLocalbodyDemographyId()));
			bean.setUserId(entity.getUserId());
			bean.setCreatedBy(entity.getCreatedBy());
			bean.setCreatedDate(entity.getCreatedDate());
			bean.setModifiedBy(entity.getModifiedBy());
			bean.setModifiedDate(entity.getModifiedDate());

			if (bean.getSubDepartmentBean().getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
				bean.setIsUrban(1L);
			}

			bean.setIsUrban(entity.getIsUrban());

			bean.setSchoolName(entity.getSchoolName());
			bean.setShgName(entity.getShgName());
			bean.setCreatedByName(entity.getCreatedByName());
			bean.setCreatedByMobileno(entity.getCreatedByMobileno());
			bean.setFileId(entity.getFileId());
			if (null != entity.getSessionId()) {
				bean.setSessionId(entity.getSessionId());
				Optional<SchoolSessionMasterConfig> masterConfig = schoolSessionMasterConfigRepository.findById(entity.getSessionId());
				if (masterConfig.isPresent() && null != masterConfig.get().getName()) {
					bean.setSessionName(masterConfig.get().getName());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	/*
	 * @Override public SchoolOrderClassDetailBean
	 * convertSchoolOrderClassDetailEntityToBean(SchoolOrderClassDetail order) {
	 * SchoolOrderClassDetailBean orderClassDetail = new
	 * SchoolOrderClassDetailBean(); try { orderClassDetail.setId(order.getId());
	 * orderClassDetail.setOrderId(order.getOrderId());
	 * orderClassDetail.setSchoolCode(order.getSchoolCode());
	 * orderClassDetail.setClassId(order.getClassId());
	 * orderClassDetail.setClassTypeId(order.getClassTypeId());
	 * orderClassDetail.setMaleCount(order.getMaleCount());
	 * orderClassDetail.setFemaleCount(order.getFemaleCount());
	 * orderClassDetail.setTotalCount(order.getTotalCount());
	 * orderClassDetail.setSessionId(order.getSessionId()); } catch (Exception e) {
	 * } return orderClassDetail;
	 * 
	 * }
	 */

	/*
	 * @Override public SchoolOrderClassDetailBean
	 * convertSchoolOrderClassDetailDraftEntityToBean( SchoolOrderClassDetailDraft
	 * order) { SchoolOrderClassDetailBean orderClassDetail = new
	 * SchoolOrderClassDetailBean(); try { orderClassDetail.setId(order.getId());
	 * orderClassDetail.setOrderId(order.getOrderId());
	 * orderClassDetail.setSchoolCode(order.getSchoolCode());
	 * orderClassDetail.setClassId(order.getClassId());
	 * orderClassDetail.setClassTypeId(order.getClassTypeId());
	 * orderClassDetail.setMaleCount(order.getMaleCount());
	 * orderClassDetail.setFemaleCount(order.getFemaleCount());
	 * orderClassDetail.setTotalCount(order.getTotalCount());
	 * orderClassDetail.setSessionId(order.getSessionId()); } catch (Exception e) {
	 * } return orderClassDetail;
	 * 
	 * }
	 */
	@Override
	public SchoolOrderSizeDetailBean convertSchoolOrderSizeDetailEntityToBean(SchoolOrderSizeDetail orderSize) {
		SchoolOrderSizeDetailBean scsd = new SchoolOrderSizeDetailBean();
		scsd.setSchCode(orderSize.getSchCode());
		scsd.setClassId(orderSize.getClassId());
		scsd.setCount(orderSize.getCount());
		scsd.setGender(orderSize.getGender());
		scsd.setSizeId(orderSize.getSizeId());

		return scsd;
	}

	/*
	 * @Override public SchoolOrderSizeDetailBean
	 * convertSchoolOrderSizeDetailDraftEntityToBean( SchoolOrderSizeDetailDraft
	 * orderSize) { SchoolOrderSizeDetailBean scsd = new
	 * SchoolOrderSizeDetailBean(); scsd.setSchCode(orderSize.getSchCode());
	 * scsd.setClassId(orderSize.getClassId()); scsd.setCount(orderSize.getCount());
	 * scsd.setGender(orderSize.getGender()); scsd.setSizeId(orderSize.getSizeId());
	 * 
	 * return scsd; }
	 */

	/*
	 * @Override public WcdSHG convertWcdBeanToEntity(WCDShgBean bean) { WcdSHG
	 * entity = new WcdSHG(); if (bean != null) { entity.setShgGroupCode("WCDSHG-" +
	 * fetchOrderNo()); entity.setAccountNo(bean.getShgAccountNo());
	 * entity.setShgOwnerName(bean.getShgOwnerName());
	 * entity.setShgOwnerDesignation(bean.getShgOwnerDesignation());
	 * entity.setShgName(bean.getShgName());
	 * entity.setShgContactNo(bean.getShgContactNo());
	 * entity.setNewShgContactNo(bean.getShgContactNo());
	 * entity.setShgAddress(bean.getShgAddress()); LocationBean location = SUPUtil
	 * .getLocationParentDemography(bean.getLocation().getVillage().getDemoGraphyId(
	 * )); entity.setStateDemographyId((null != location.getState()) ?
	 * location.getState().getDemoGraphyId() : 0); entity.setDistrictDemographyId(
	 * (null != location.getDistrict()) ? location.getDistrict().getDemoGraphyId() :
	 * 0); entity.setLocalbodyDemographyId( (null != location.getLocalBody()) ?
	 * location.getLocalBody().getDemoGraphyId() : 0);
	 * entity.setBlockDemographyId((null != location.getBlock()) ?
	 * location.getBlock().getDemoGraphyId() : 0); entity.setPanchayatDemographyId(
	 * (null != location.getPanchayat()) ? location.getPanchayat().getDemoGraphyId()
	 * : 0); entity.setVillageDemographyId( (null != location.getVillage()) ?
	 * location.getVillage().getDemoGraphyId() : 0); entity.setDemographyid((null !=
	 * location.getVillage()) ? location.getVillage().getDemoGraphyId() : 0); //
	 * entity.setStateDemographyId(1l); //
	 * entity.setDistrictDemographyId(bean.getLocation().getDistrict().
	 * getDemoGraphyId()); //
	 * entity.setBlockDemographyId(bean.getLocation().getBlock().getDemoGraphyId());
	 * // entity.setPanchayatDemographyId(bean.getLocation().getPanchayat().
	 * getDemoGraphyId()); //
	 * entity.setVillageDemographyId(bean.getLocation().getVillage().getDemoGraphyId
	 * ()); //
	 * entity.setDemographyid(bean.getLocation().getVillage().getDemoGraphyId());
	 * entity.setBankName(bean.getBankName());
	 * entity.setBranchName(bean.getBranchName());
	 * entity.setIfscCode(bean.getIfscCode());
	 * entity.setIsInterestedForStiching(bean.getIsInterestedForStiching());
	 * entity.setPerMemberCapacity(bean.getPerMemberCapacity());
	 * entity.setStichingCapacity(bean.getStichingCapacity());
	 * entity.setUnionName(bean.getUnionName());
	 * entity.setSanghMitraName(bean.getSanghMitraName());
	 * entity.setSanghMitraContactNo(bean.getSanghMitraContactNo());
	 * entity.setUnionDesignation(bean.getUnionDesignation());
	 * entity.setUnionAuthPerson(bean.getUnionAuthPerson());
	 * entity.setUnionAuthMobile(bean.getUnionAuthMobile()); if
	 * (bean.getPayVendorId() != null) entity.setPayVendorId(bean.getPayVendorId());
	 * } return entity; }
	 */

	/*
	 * public String fetchOrderNo() {
	 * 
	 * WcdShgCount orderCount = wcdShgCountRepository.findOne(1L);
	 * 
	 * if (orderCount == null) { orderCount = new WcdShgCount(1L, 1L);
	 * wcdShgCountRepository.save(orderCount); } long count =
	 * orderCount.getLastCount() + 1; orderCount.setLastCount(count);
	 * wcdShgCountRepository.save(orderCount); return count + ""; }
	 */

//	@Override
//	public SBIFileMasterBean convertSBIFileMasterEntityToBean(SBIFileMaster entity) {
//		SBIFileMasterBean bean = new SBIFileMasterBean();
//		bean.setFileId(entity.getFileId());
//		bean.setFileId(entity.getFileId());
//
//		bean.setFile_name(entity.getFile_name());
//		bean.setRes_file_name(entity.getRes_file_name());
//		bean.setNo_of_records(entity.getNo_of_records());
//		bean.setResp_no_of_records(entity.getResp_no_of_records());
//		bean.setFile_status(entity.getFile_status());
//		bean.setFile_status_desc(CommonData.getInstance().mstPaymentFileStatus.get(entity.getFile_status()));
//
//		bean.setFile_error(entity.getFile_error());
//		bean.setSigned_by_id(entity.getSigned_by_id());
//		bean.setSigned_by(entity.getSigned_by());
//		bean.setSigned_date(SUPUtil.convertDateToString(entity.getSigned_date()));
//		bean.setSftp_date(SUPUtil.convertDateToString(entity.getSftp_date()));
//		bean.setResp_sftp_date(SUPUtil.convertDateToString(entity.getResp_sftp_date()));
//		bean.setUnsigned_file_path(entity.getUnsigned_file_path());
//		bean.setSigned_file_path(entity.getSigned_file_path());
//		bean.setCreatedDate(SUPUtil.convertDateToString(entity.getCreatedDate()));
//		bean.setModifiedDate(SUPUtil.convertDateToString(entity.getModifiedDate()));
//		bean.setCreatedBy(entity.getCreatedBy());
//		bean.setModifiedBy(entity.getModifiedBy());
//		bean.setHeader_account_debit(entity.getHeader_account_debit());
//		bean.setHeader_bank_name(entity.getHeader_bank_name());
//		bean.setHeader_credit_count(entity.getHeader_credit_count());
//		bean.setHeader_debit_amount(entity.getHeader_debit_amount());
//		if (NumberUtils.isNumber(entity.getHeader_debit_amount())) {
//			bean.setHeaderReleaseAmountInRs(
//					new BigDecimal(entity.getHeader_debit_amount()).divide(new BigDecimal(100)));
//		}
//		bean.setHeader_debit_narration(entity.getHeader_debit_narration());
//		if (entity.getFile_status() <= Constants.FILE_STATUS_PAYMENT_FILE_CREATED) {
//
//		} else {
//			bean.setHeader_debit_refrence(entity.getHeader_debit_refrence());
//		}
//
//		bean.setHeader_district(entity.getHeader_district());
//		bean.setHeader_email(entity.getHeader_email());
//		bean.setHeader_ifsc_code_debit(entity.getHeader_ifsc_code_debit());
//		bean.setHeader_state(entity.getHeader_state());
//		bean.setHeader_trans_date(entity.getHeader_trans_date());
//
//		bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyId()));
//
//		bean.setSubDepartmentId(entity.getSubDepartmentId());
//		bean.setSubDepartmentBean(CommonData.getInstance().subDepartmentBean.get(entity.getSubDepartmentId()));
//		bean.setCreatedById(entity.getCreatedById());
//
//		bean.setTotalCountDetails(entity.getTotalCountDetails());
//
//		if (null != entity.getTotalAmountDetails() && NumberUtils.isNumber(entity.getTotalAmountDetails())) {
//			BigDecimal totAmtDtls = null;
//			totAmtDtls = new BigDecimal(entity.getTotalAmountDetails()).divide(new BigDecimal(100));
//			if (null != totAmtDtls) {
//				bean.setTotalAmountDetails(totAmtDtls.toString());
//			}
//		}
//
//		if (null != entity.getSuccessTxnAmount() && NumberUtils.isNumber(entity.getSuccessTxnAmount())) {
//			BigDecimal successTxnAmount = null;
//			successTxnAmount = new BigDecimal(entity.getSuccessTxnAmount()).divide(new BigDecimal(100));
//			if (null != successTxnAmount) {
//				bean.setSuccessTxnAmount(successTxnAmount.toString());
//			}
//		}
//
//		if (null != entity.getFailedTxnAmount() && NumberUtils.isNumber(entity.getSuccessTxnAmount())) {
//			BigDecimal failedTxnAmount = null;
//			failedTxnAmount = new BigDecimal(entity.getFailedTxnAmount()).divide(new BigDecimal(100));
//			if (null != failedTxnAmount) {
//				bean.setFailedTxnAmount(failedTxnAmount.toString());
//			}
//		}
//
//		bean.setSuccessTxnCount(entity.getSuccessTxnCount());
//		bean.setFailedTxnCount(entity.getFailedTxnCount());
//
//		return bean;
//	}

	/*
	 * @Override public SbiFileDetailBean
	 * convertSbiFileDetailsBeanEntityToBean(SbiFileDetails entity) {
	 * SbiFileDetailBean bean = new SbiFileDetailBean(); bean.setId(entity.getId());
	 * bean.setFileId(entity.getFileId()); bean.setOrderId(entity.getOrderId());
	 * bean.setCreditAmount(entity.getCreditAmount()); if (null !=
	 * entity.getCreditAmount()) { BigDecimal cdtAmountInRs = new
	 * BigDecimal(entity.getCreditAmount()); cdtAmountInRs =
	 * cdtAmountInRs.divide(new BigDecimal(100));
	 * bean.setCreditAmountInRs(cdtAmountInRs); }
	 * bean.setCreditReference(entity.getCreditReference());
	 * 
	 * bean.setAccountCredit(entity.getAccountCredit());
	 * bean.setSchemeCode(entity.getSchemeCode());
	 * bean.setCreditStatusCode(entity.getCreditStatusCode());
	 * bean.setCreditPaymentReference(entity.getCreditPaymentReference());
	 * bean.setCreditBankIin(entity.getCreditBankIin());
	 * bean.setCreditRemarks(entity.getCreditRemarks());
	 * bean.setIfscCodeCredit(entity.getIfscCodeCredit());
	 * bean.setName(entity.getName()); bean.setPaymentMode(entity.getPaymentMode());
	 * bean.setNpciUserId(entity.getNpciUserId());
	 * bean.setNpciUserName(entity.getNpciUserName()); if (null !=
	 * entity.getFileDetailStatus()) {
	 * bean.setFileDetailStatus(entity.getFileDetailStatus()); DebitStatusMaster mst
	 * = debitStatusMasterRepository.findByStatusCode(entity.getFileDetailStatus());
	 * if (null != mst && null != mst.getStatusDescription()) {
	 * bean.setFileDetailStatusDesc(mst.getStatusDescription()); } }
	 * bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyId()
	 * )); bean.setSubDepartmentId(entity.getSubDepartmentId());
	 * bean.setSubDepartmentBean(CommonData.getInstance().subDepartmentBean.get(
	 * entity.getSubDepartmentId())); bean.setSchcode(entity.getSchcode());
	 * bean.setShgGroupCode(entity.getShgGroupCode());
	 * bean.setReleasePaymentType(entity.getReleasePaymentType());
	 * 
	 * bean.setSessionId(entity.getSessionId());
	 * bean.setPayVendorId(entity.getPayVendorId());
	 * bean.setCreatedBy(entity.getCreatedBy());
	 * bean.setCreatedDate(SUPUtil.convertDateToString(entity.getCreatedDate()));
	 * bean.setModifiedBy(entity.getModifiedBy());
	 * bean.setModifiedDate(SUPUtil.convertDateToString(entity.getModifiedDate()));
	 * 
	 * if (null != entity.getCreditTranDate()) { String dt =
	 * entity.getCreditTranDate();
	 * bean.setCreditTranString(StringUtils.substring(dt, 0, 2) + "-" +
	 * StringUtils.substring(dt, 2, 4) + "-" + StringUtils.substring(dt, 4, 9)); }
	 * 
	 * return bean; }
	 */

	/*
	 * @Override public SchoolUniformColorBean
	 * convertUniformColorBeanEntityToBean(SchoolUniformColor entity) {
	 * SchoolUniformColorBean bean = new SchoolUniformColorBean();
	 * bean.setId(entity.getId()); bean.setColorCode(entity.getColorCode());
	 * MstColor sc = mstColorRepository.findById(entity.getColorCode());
	 * bean.setColorDesc(sc.getDescription());
	 * bean.setColorType(entity.getColorType()); return bean; }
	 */

	/*
	 * @Override public SchoolOrderResponseBean
	 * convertOrderBeanToOrderResponseBean(SchoolUniformOrderBean bean) {
	 * SchoolOrderResponseBean responseBean = new SchoolOrderResponseBean(); try {
	 * if (null != bean) {
	 * 
	 * if (StringUtils.isNotBlank(bean.getOrderId())) {
	 * responseBean.setOrderId(bean.getOrderId()); }
	 * 
	 * if (StringUtils.isNotBlank(bean.getOrderDateStr())) {
	 * responseBean.setOrderDate(bean.getOrderDateStr()); }
	 * 
	 * if (StringUtils.isNotBlank(bean.getShgName())) {
	 * responseBean.setShgName(bean.getShgName()); }
	 * 
	 * if (StringUtils.isNotBlank(bean.getMobileNo())) {
	 * responseBean.setShgMobile(bean.getMobileNo()); }
	 * 
	 * if (StringUtils.isNotBlank(bean.getShgGroupCode())) {
	 * responseBean.setShgGroupCode(bean.getShgGroupCode()); }
	 * 
	 * if (null != bean.getSubDepartmentBean()) {
	 * 
	 * ShgDepartmentResponseBean shgDepartment = new ShgDepartmentResponseBean();
	 * 
	 * if
	 * (StringUtils.isNotBlank(bean.getSubDepartmentBean().getSubDepartmentCode()))
	 * { shgDepartment.setSubDepartmentCode(bean.getSubDepartmentBean().
	 * getSubDepartmentCode()); }
	 * 
	 * if (StringUtils.isNotBlank(bean.getSubDepartmentBean().
	 * getSubDepartmentNameEnglish())) {
	 * shgDepartment.setSubDepartmentName(bean.getSubDepartmentBean().
	 * getSubDepartmentNameEnglish()); }
	 * 
	 * DepartmentResponseBean deptResponseBean = new DepartmentResponseBean(); if
	 * (null != bean.getSubDepartmentBean().getDepartment()) { if
	 * (StringUtils.isNotBlank(bean.getSubDepartmentBean().getDepartment().
	 * getShortCode())) { deptResponseBean
	 * .setDepartmentCode(bean.getSubDepartmentBean().getDepartment().getShortCode()
	 * ); }
	 * 
	 * 
	 * if(StringUtils.isNotBlank(bean.getSubDepartmentBean().getDepartment().
	 * getDepartmentNameEnglish())){
	 * deptResponseBean.setDepartmentName(bean.getSubDepartmentBean().getDepartment(
	 * ).getDepartmentNameEnglish()); }
	 * 
	 * 
	 * // shgDepartment.setDepartment(deptResponseBean); }
	 * 
	 * responseBean.setShgDepartment(shgDepartment);
	 * 
	 * }
	 * 
	 * if (null != bean.getSchCode()) {
	 * responseBean.setSchoolCode(bean.getSchCode()); }
	 * 
	 * if (StringUtils.isNotBlank(bean.getSchoolName())) {
	 * responseBean.setSchoolName(bean.getSchoolName()); }
	 * 
	 * if (null != bean.getIsUrban()) { responseBean.setIsUrban(bean.getIsUrban());
	 * }
	 * 
	 * if (null != bean.getBoyStudentCount()) {
	 * responseBean.setBoyStudentCount(bean.getBoyStudentCount()); }
	 * 
	 * if (null != bean.getGirlStudentCount()) {
	 * responseBean.setGirlStudentCount(bean.getGirlStudentCount()); }
	 * 
	 * if (null != bean.getTotalCount()) {
	 * responseBean.setTotalCount(bean.getTotalCount()); }
	 * 
	 * if (null != bean.getUnitPrice()) {
	 * responseBean.setUnitPrice(bean.getUnitPrice()); }
	 * 
	 * if (null != bean.getTotalOrderQty()) {
	 * responseBean.setTotalOrderQty(bean.getTotalOrderQty()); }
	 * 
	 * if (null != bean.getOrderStatus()) {
	 * responseBean.setOrderStatus(bean.getOrderStatus()); }
	 * 
	 * if (StringUtils.isNotBlank(bean.getOrderStatusStr())) {
	 * responseBean.setOrderStatusStr(bean.getOrderStatusStr()); }
	 * 
	 * LocationResponseBean schoolLocation = new LocationResponseBean();
	 * 
	 * if (null != bean.getLocation()) {
	 * 
	 * if (null != bean.getLocation().getState() &&
	 * StringUtils.isNotBlank(bean.getLocation().getState().getDemoGraphyNameEnglish
	 * ())) { schoolLocation.setState(bean.getLocation().getState().
	 * getDemoGraphyNameEnglish()); }
	 * 
	 * if (null != bean.getLocation().getBlock() &&
	 * StringUtils.isNotBlank(bean.getLocation().getBlock().getDemoGraphyNameEnglish
	 * ())) { schoolLocation.setBlock(bean.getLocation().getBlock().
	 * getDemoGraphyNameEnglish()); }
	 * 
	 * if (null != bean.getLocation().getDistrict() &&
	 * StringUtils.isNotBlank(bean.getLocation().getDistrict().
	 * getDemoGraphyNameEnglish())) {
	 * schoolLocation.setDistrict(bean.getLocation().getDistrict().
	 * getDemoGraphyNameEnglish()); }
	 * 
	 * if (null != bean.getLocation().getEducationBlock() && StringUtils
	 * .isNotBlank(bean.getLocation().getEducationBlock().getDemoGraphyNameEnglish()
	 * )) { schoolLocation
	 * .setEducationBlock(bean.getLocation().getEducationBlock().
	 * getDemoGraphyNameEnglish()); }
	 * 
	 * // Setting Educational BLock Order Uniform Color
	 * 
	 * SchoolUniformColorResponseBean colorBean = new
	 * SchoolUniformColorResponseBean();
	 * 
	 * if (null != bean.getLocation().getEducationBlock() && null !=
	 * bean.getLocation().getEducationBlock().getDemoGraphyId()) {
	 * 
	 * SchoolUniformColor uniformColorPrimary = schoolUniformColorRepository
	 * .findByEducationBlockDemographyIdAndColorType(
	 * bean.getLocation().getEducationBlock().getDemoGraphyId(),
	 * Constants.PRIMARY_SCHOOL_TYPE);
	 * 
	 * if (null != uniformColorPrimary && null !=
	 * uniformColorPrimary.getColorCode()) {
	 * 
	 * MstColor colorMasterPri =
	 * mstColorRepository.findById(uniformColorPrimary.getColorCode());
	 * 
	 * if (null != colorMasterPri) {
	 * 
	 * if (StringUtils.isNotBlank(colorMasterPri.getName())) {
	 * colorBean.setPrimary_school_color_code(colorMasterPri.getName()); }
	 * 
	 * if (StringUtils.isNotBlank(colorMasterPri.getDescription())) {
	 * colorBean.setPrimary_school_color_description(colorMasterPri.getDescription()
	 * ); } } }
	 * 
	 * SchoolUniformColor uniformColorMiddle = schoolUniformColorRepository
	 * .findByEducationBlockDemographyIdAndColorType(
	 * bean.getLocation().getEducationBlock().getDemoGraphyId(),
	 * Constants.MIDDLE_SCHOOL_TYPE); if (null != uniformColorMiddle && null !=
	 * uniformColorMiddle.getColorCode()) {
	 * 
	 * MstColor colorMasterMid =
	 * mstColorRepository.findById(uniformColorMiddle.getColorCode());
	 * 
	 * if (null != colorMasterMid) {
	 * 
	 * if (StringUtils.isNotBlank(colorMasterMid.getName())) {
	 * colorBean.setMiddle_school_color_code(colorMasterMid.getName()); }
	 * 
	 * if (StringUtils.isNotBlank(colorMasterMid.getDescription())) {
	 * colorBean.setMiddle_school_color_description(colorMasterMid.getDescription())
	 * ; } } }
	 * 
	 * responseBean.setSchoolUniformColor(colorBean); }
	 * 
	 * responseBean.setSchoolLocation(schoolLocation);
	 * 
	 * }
	 * 
	 * List<SchoolClassDetailsResponseBean> classDtlBeanList = new
	 * ArrayList<SchoolClassDetailsResponseBean>();
	 * bean.setSchoolOrderClassDetailBean(
	 * uniformOrderService.fetchSchoolOrderClassDetailBeanListByIdOrderId(bean.
	 * getOrderId())); if (null != bean.getSchoolOrderClassDetailBean() &&
	 * bean.getSchoolOrderClassDetailBean().size() > 0) {
	 * 
	 * for (SchoolOrderClassDetailBean classBean :
	 * bean.getSchoolOrderClassDetailBean()) { SchoolClassDetailsResponseBean
	 * classResponseBean = new SchoolClassDetailsResponseBean();
	 * 
	 * if (null != classBean.getMaleCount()) {
	 * classResponseBean.setBoys(classBean.getMaleCount()); }
	 * 
	 * if (null != classBean.getFemaleCount()) {
	 * classResponseBean.setGirls(classBean.getFemaleCount()); }
	 * 
	 * if (null != classBean.getTotalCount()) {
	 * classResponseBean.setTotalCount(classBean.getTotalCount()); }
	 * 
	 * if (null != classBean.getClassTypeId()) {
	 * classResponseBean.setClassTypeId(classBean.getClassTypeId());
	 * classResponseBean.setDisplayClass(Constants.DISPLAY_CLASS +
	 * classBean.getClassTypeId()); }
	 * 
	 * classDtlBeanList.add(classResponseBean); }
	 * 
	 * responseBean.setSchoolClassDetails(classDtlBeanList); }
	 * 
	 * List<PartialOrderDeliveryBean> partialDeliveryBeanList = uniformOrderService
	 * .fetchPartialDeliveryDataByOrderId(bean.getOrderId());
	 * List<PartialOrderDeliveryResponseBean> partialDeliveryResponseBeanList = new
	 * ArrayList<PartialOrderDeliveryResponseBean>(); if (null !=
	 * partialDeliveryBeanList && partialDeliveryBeanList.size() > 0) { for
	 * (PartialOrderDeliveryBean partialbean : partialDeliveryBeanList) { if (null
	 * != partialbean && null != partialbean.getId()) {
	 * PartialOrderDeliveryResponseBean partialResponseBean = new
	 * PartialOrderDeliveryResponseBean(); if (null !=
	 * partialbean.getDeliveredQty()) {
	 * partialResponseBean.setDeliveredQty(partialbean.getDeliveredQty()); } if
	 * (null != partialbean.getRejectedQty()) {
	 * partialResponseBean.setRejectedQty(partialbean.getRejectedQty()); } if
	 * (StringUtils.isNotBlank(partialbean.getDeliveryType())) {
	 * partialResponseBean.setDeliveryType(partialbean.getDeliveryType()); } if
	 * (StringUtils.isNotBlank(partialbean.getDeliveredByName())) {
	 * partialResponseBean.setDeliveredBy(partialbean.getDeliveredByName()); }
	 * partialDeliveryResponseBeanList.add(partialResponseBean); } }
	 * responseBean.setPartialDeliveryDetails(partialDeliveryResponseBeanList); }
	 * 
	 * if (null != bean.getDeliveredQty()) {
	 * responseBean.setTotalDeliveredQty(bean.getDeliveredQty()); }
	 * 
	 * if (null != bean.getRejectedQty()) {
	 * responseBean.setRejectedQty(bean.getRejectedQty()); }
	 * 
	 * if (null != bean.getPaidAmount()) {
	 * responseBean.setPaidAmount(bean.getPaidAmount()); }
	 * 
	 * }
	 * 
	 * } catch (Exception e) { return null; } return responseBean;
	 * 
	 * }
	 */

	/*
	 * @Override public PartialOrderDeliveryBean
	 * convertPartialOrderDeliveryEntityToBean(PartialOrderDelivery partialOrder) {
	 * PartialOrderDeliveryBean bean = new PartialOrderDeliveryBean(); if (null !=
	 * partialOrder) { bean.setDeliveredBy(partialOrder.getDeliveredBy());
	 * bean.setDeliveredByMobile(partialOrder.getDeliveredByMobile());
	 * bean.setDeliveredByName(partialOrder.getDeliveredByName());
	 * bean.setDeliveredQty(partialOrder.getDeliveredQty());
	 * bean.setRejectedQty(partialOrder.getRejectedQty());
	 * bean.setId(partialOrder.getId());
	 * bean.setDeliveryType(partialOrder.getDeliveryType());
	 * bean.setOrderId(partialOrder.getOrderId()); } return bean; }
	 */
	/*
	 * @Override public PartialOrderReadyToDeliveryBean
	 * convertPartialOrderReadyToDeliveryEntityToBean( PartialOrderReadyToDelivery
	 * partialOrder) { PartialOrderReadyToDeliveryBean bean = new
	 * PartialOrderReadyToDeliveryBean(); if (null != partialOrder) {
	 * bean.setDeliveredBy(partialOrder.getDeliveredBy());
	 * bean.setDeliveredByMobile(partialOrder.getDeliveredByMobile());
	 * bean.setDeliveredByName(partialOrder.getDeliveredByName());
	 * bean.setDeliveredQty(partialOrder.getDeliveredQty());
	 * bean.setRejectedQty(partialOrder.getRejectedQty());
	 * bean.setId(partialOrder.getId());
	 * bean.setDeliveryType(partialOrder.getDeliveryType());
	 * bean.setOrderId(partialOrder.getOrderId()); } return bean; }
	 */

	/*
	 * @Override public SchoolSessionMasterConfigBean
	 * convertSchoolSessionMasterConfigEntityToBean( SchoolSessionMasterConfig
	 * schSsnMstConfig) { SchoolSessionMasterConfigBean bean = new
	 * SchoolSessionMasterConfigBean(); if (null != schSsnMstConfig) {
	 * bean.setEnabled(schSsnMstConfig.getEnabled());
	 * bean.setId(schSsnMstConfig.getId());
	 * bean.setStatus(schSsnMstConfig.getStatus());
	 * bean.setName(schSsnMstConfig.getName());
	 * bean.setIsDefaultSession(schSsnMstConfig.getIsDefaultSession()); } return
	 * bean; }
	 */
	/*
	 * @Override public SchoolSessionDetailConfigBean
	 * convertSchoolSessionDetailConfigEntityToBean( SchoolSessionDetailConfig
	 * schSsnDtlConfig) { SchoolSessionDetailConfigBean bean = new
	 * SchoolSessionDetailConfigBean(); if (null != schSsnDtlConfig) {
	 * bean.setId(schSsnDtlConfig.getId());
	 * bean.setOrderPlacedStatus(schSsnDtlConfig.getOrderPlacedStatus());
	 * bean.setSchCode(schSsnDtlConfig.getSchCode());
	 * bean.setSchoolDataFinalized(schSsnDtlConfig.getSchoolDataFinalized());
	 * bean.setMaleCount(schSsnDtlConfig.getMaleCount());
	 * bean.setFemaleCount(schSsnDtlConfig.getFemaleCount());
	 * bean.setTotalCount(schSsnDtlConfig.getTotalCount());
	 * bean.setCreatedBy(schSsnDtlConfig.getCreatedBy()); if (null !=
	 * schSsnDtlConfig.getCreatedDate()) {
	 * bean.setCreatedDate(schSsnDtlConfig.getCreatedDate());
	 * bean.setCreatedDateStr(SUPUtil.convertDateToString(schSsnDtlConfig.
	 * getCreatedDate())); } bean.setModifiedBy(schSsnDtlConfig.getModifiedBy()); if
	 * (null != schSsnDtlConfig.getModifiedDate()) {
	 * bean.setModifiedDate(schSsnDtlConfig.getModifiedDate());
	 * bean.setModifiedDateStr(SUPUtil.convertDateToString(schSsnDtlConfig.
	 * getModifiedDate())); }
	 * 
	 * } return bean; }
	 */

	@Override
	public SrlmPgBean convertPgMasterEntityToSrlmPgBean(PGMasterEntity entity) {
		SrlmPgBean bean = new SrlmPgBean();
		bean.setPgGroupCode(entity.getPgGroupCode());
		bean.setPgContactNo(entity.getPgContactNo());
		bean.setPgName(entity.getPgName());
		bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyid()));
		bean.setSubDepartmentId(2L);
		bean.setSubDepartmentBean(CommonData.getInstance().subDepartmentBean.get(bean.getSubDepartmentId()));
		return bean;
	}

	@Override
	public SrlmFpoBean convertFpoMasterEntityToSrlmFpoBean(FPOMasterEntity entity) {
		SrlmFpoBean bean = new SrlmFpoBean();
		bean.setFpoGroupCode(entity.getFpoGroupCode());
		bean.setFpoContactNo(entity.getFpoContactNo());
		bean.setFpoName(entity.getFpo());
		bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyid()));
		bean.setSubDepartmentId(2L);
		bean.setSubDepartmentBean(CommonData.getInstance().subDepartmentBean.get(bean.getSubDepartmentId()));
		return bean;
	}

	/*
	 * @Override public InitiateDraftOrderFileBean
	 * convertInitiateDraftOrderFileEntityToBean(InitiateDraftOrderFile entity) {
	 * InitiateDraftOrderFileBean bean = new InitiateDraftOrderFileBean();
	 * bean.setFileId(entity.getFileId()); bean.setFileId(entity.getFileId());
	 * 
	 * bean.setFile_name(entity.getFile_name());
	 * bean.setNo_of_records(entity.getNo_of_records());
	 * bean.setFile_status(entity.getFile_status()); if
	 * (entity.getFile_status().equals(Constants.DRAFT_FILE_ORDER_STATUS_PENDING)) {
	 * bean.setFile_status_desc(Constants.DRAFT_FILE_ORDER_STATUS_PENDING_STR); }
	 * else if
	 * (entity.getFile_status().equals(Constants.DRAFT_FILE_ORDER_STATUS_APPROVED))
	 * { bean.setFile_status_desc(Constants.DRAFT_FILE_ORDER_STATUS_APPROVED_STR); }
	 * else if
	 * (entity.getFile_status().equals(Constants.DRAFT_FILE_ORDER_STATUS_REJECTED))
	 * { bean.setFile_status_desc(Constants.DRAFT_FILE_ORDER_STATUS_REJECTED_STR); }
	 * 
	 * bean.setCreatedDate(SUPUtil.convertDateToString(entity.getCreatedDate()));
	 * bean.setModifiedDate(SUPUtil.convertDateToString(entity.getModifiedDate()));
	 * bean.setCreatedBy(entity.getCreatedBy());
	 * bean.setModifiedBy(entity.getModifiedBy());
	 * 
	 * bean.setLocation(SUPUtil.getLocationParentDemography(entity.getDemographyId()
	 * ));
	 * 
	 * bean.setSubDepartmentId(entity.getSubDepartmentId());
	 * bean.setSubDepartmentBean(CommonData.getInstance().subDepartmentBean.get(
	 * entity.getSubDepartmentId())); bean.setCreatedById(entity.getCreatedById());
	 * 
	 * return bean; }
	 */
	/*
	 * @Override public PartialOrderDeliveryBeanMShiksha
	 * convertPartialSchoolUniformOrderEntityToBean( PartialOrderDeliveryMShiksha
	 * entity, String schoolName, String shgName, Date orderDate) {
	 * PartialOrderDeliveryBeanMShiksha bean = new
	 * PartialOrderDeliveryBeanMShiksha();
	 * 
	 * Long sid = entity.getSessionId(); if (sid == 1)
	 * bean.setCurrentYear("2020-21"); if (sid == 2) bean.setCurrentYear("2021-22");
	 * if (sid == 3) bean.setCurrentYear("2022-23");
	 * 
	 * bean.setSchoolDetail(schoolName); bean.setClassId(entity.getClassId());
	 * bean.setOrder_id(entity.getOrderId()); bean.setOrderDate(orderDate);
	 * bean.setOrder_ReceiveDate(entity.getReceivedDate());
	 * bean.setUCBAccepted(entity.getBoysAccepted());
	 * bean.setUCBRejected(entity.getBoysRejected());
	 * bean.setUCGAccepted(entity.getGirlsAccepted());
	 * bean.setUCGRejected(entity.getGirlsRejected());
	 * bean.setIP(entity.getIpAddress()); bean.setIMEI(entity.getImei());
	 * bean.setSHGName(shgName);
	 * 
	 * return bean; }
	 * 
	 * @Override public PartialOrderDeliveryBeanMShiksha
	 * convertPartialSchoolUniformOrderEntityToBeanDis( PartialOrderDeliveryMShiksha
	 * entity, String schoolName, String shgName) { PartialOrderDeliveryBeanMShiksha
	 * bean = new PartialOrderDeliveryBeanMShiksha();
	 * 
	 * Long sid = entity.getSessionId(); if (sid == 1)
	 * bean.setCurrentYear("2020-21"); if (sid == 2) bean.setCurrentYear("2021-22");
	 * if (sid == 3) bean.setCurrentYear("2022-23");
	 * 
	 * bean.setSchoolDetail(schoolName); bean.setClassId(entity.getClassId()); //
	 * bean.setOrder_id(entity.getOrderId()); // bean.setOrderDate(orderDate);
	 * bean.setOrder_ReceiveDate(entity.getReceivedDate());
	 * bean.setUCBAccepted(entity.getBoysAccepted());
	 * bean.setUCBRejected(entity.getBoysRejected());
	 * bean.setUCGAccepted(entity.getGirlsAccepted());
	 * bean.setUCGRejected(entity.getGirlsRejected());
	 * bean.setIP(entity.getIpAddress()); bean.setIMEI(entity.getImei());
	 * bean.setSHGName(shgName);
	 * 
	 * return bean; }
	 */

	/*
	 * @Override public ProjectedAdvancePaymentBean
	 * convertProjectedAdvancePaymentEntityToBean(ProjectedAdvancePayment entity) {
	 * ProjectedAdvancePaymentBean bean = new ProjectedAdvancePaymentBean();
	 * 
	 * bean.setBankAccount(entity.getBankAccount());
	 * bean.setBlockDemographyId(entity.getBlockDemographyId()); //
	 * bean.setCreditAmount(entity.getCreditAmount());
	 * bean.setDistrictDemographyId(entity.getDistrictDemographyId());
	 * bean.setPaymentSuccess(entity.getPaymentSuccess());
	 * bean.setDemographyId(entity.getDemographyId());
	 * bean.setEducationblockDemographyId(entity.getEducationblockDemographyId());
	 * bean.setIfscCodeCredit(entity.getIfscCodeCredit());
	 * bean.setIsUrban(entity.getIsUrban());
	 * bean.setLocalBodyDemographyId(entity.getLocalBodyDemographyId());
	 * bean.setName(entity.getName()); bean.setPayVendorId(entity.getPayVendorId());
	 * bean.setShgGroupCode(entity.getShgGroupCode());
	 * bean.setSessionId(entity.getSessionId());
	 * bean.setTransactionKey(entity.getTransactionKey()); return bean; }
	 */

}