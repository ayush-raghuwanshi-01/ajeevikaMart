package com.mapit.sup.service;

import java.util.List;
import java.util.Map;

import org.springframework.security.core.userdetails.User;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.IndexData;
import com.mapit.sup.bean.OfficeBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.RoleBean;
import com.mapit.sup.bean.SRLMBankDetailsBean;
import com.mapit.sup.bean.SchoolSessionMasterMshikshaBean;
import com.mapit.sup.bean.WcdBankBean;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.json.DemoGraphyJson;
import com.mapit.sup.trade.bean.ActivityCategoryBean;
import com.mapit.sup.trade.bean.ActivityListBean;
import com.mapit.sup.trade.bean.ActivitySubCategorybean;
import com.mapit.sup.trade.bean.CustomerBean;
import com.mapit.sup.trade.enums.SmsEvent;

import jakarta.servlet.http.HttpServletRequest;

public interface CommonService {

	void updateDemography();

	IndexData fechIndexData();

//	List<MstUniformColorBean> fetchUniformColor();
	List<SRLMBankDetailsBean> fetchSRLMBank();

	/*
	 * List<SRLMBankDetailsBean> fetchBranchByBank(Long id); SRLMBankDetailsBean
	 *
	 */

	/*
	 * public String addUniformColor(ProfileBean userProfileBean,
	 * SchoolUniformColorBean bean) throws SUPBusinessException ;
	 */ public ProfileBean getLoggedInUserDetails(User user, HttpServletRequest request);

	public ProfileBean getuserProfile(Long Id);

	public String editProfile(ProfileBean profileBean, String username, String string);

	public void updateDemographyType();

	public List<DemographyBean> getDemography();

	public Integer getOtpBySHGCode(String shgCode);

	/**
	 * Validates OTP in {@code otp_generation} for mobile (10-minute expiry).
	 * @return {@code null} if valid; otherwise an error message
	 */
	String validateMobileOtp(String mobileNo, String otp);

	public void updateDepartmentBean();

	public void updateSubDepartmentBean();

	public void updateCache();
	
	//*************get all roles*********************
	
	public List<RoleBean> fetchAllRoles();
	
    //***********************************************
	
	
	/* public void updateMstCerificateSignStatus(); */

	/*
	 * public void updateMstOrderStatus(); public void updateMstUniformColor(String
	 * id); public void updateMstFileStatus(); public void
	 * updateIntermediatePaymentStatus();
	 */

	Map<Long, String> getMstOrderList();

	// Map<Long,String> fetchUniformColor(String id);
	// Map<Long,String> fetchPrimaryUniformColor();
	// SRLMBankDetailsBean fetchUniformColor(String id);
	/*
	 * public List<MstColorBean>fetchUniformColor(String id); public MstColorBean
	 * fetchUniformImageDesc(String id);
	 */
	public void generateAndSendOTPMobile(String mobileNo) throws SUPBusinessException;

	public void generateAndSendOTPMobile(String mobileNo, SmsEvent event) throws SUPBusinessException;
	
	public String generateAndSendOTPMobileNumber(String mobileNo) throws SUPBusinessException;

	public String generateAndSendOTPMobileNumber(String mobileNo, SmsEvent event) throws SUPBusinessException;

	public List<OfficeBean> getofficeByDemographyAndDepartment(Long demoGraphyId, Long subDepartmentId);

	/* public long isUserByEmailIdExists(String accNo); */
	/* public long isUserAccountNOExists(String accNo,String ifscNo); */

	/* public long ismobileNoExists(String mbNo); */
	/* public long ismobileNoExistsInWCD(String mbNo); */

	public long ismobileNoExistsSRLM(String mbNo);

	public long isUserByEmailIdExistsSRLM(String accNo);

	public long isAccountNoExistsForSRLM(String shgCode, String accNo, String ifscCode) throws Exception;

	/*
	 * public long isAccountNoExistsForWCD(String shgCode, String accNo, String
	 * ifscCode);
	 */

	/* String updateRequestData(String process); */

	/*
	 * void updateUniformSize();
	 * 
	 * OrderDetailsTestBean fetchOrderDetails(OrderDetailsTestBean bean);
	 */

	// String fetchOrderCode();
	String fetchUserNameCount();

	/* List<SULMBankMasterBean> fetchBanks(); */
	List<String> fetchWcdBanks();

	List<String> fetchBranchesByIfsc(String ifsc);
	// List<DemographyBean> fetchDistrictDemography();
	/* List<SULMBankBranchDetailsBean> fetchBranchByBank(Long bankCode); */
	List<WcdBankBean> fetchIfscByBank(String bankCode);

	List<SRLMBankDetailsBean> fetchSRLMBranchByBank(String bankCode);

	/* SULMBankBranchDetailsBean fetchIfscByBranch(Long id); */
	SRLMBankDetailsBean fetchSRLMIfscByBranch(String id);

	Map<String, String> fetchBranchByIfscWcd(String id);

	Map<String, String> fetchBranchByIfscSRLM(String id);

	// Map<Long,String> fetchBranchByIfscSULM(String id);
	public DemoGraphyJson getDemoGraphyByTypeId(Long DemographyTypeId, DemographyBean demographyBean);

	public DemoGraphyJson getLocalBodyByTypeIdDistrict(Long DemographyTypeId, DemographyBean demographyBean,
			Long districtId);

	public DemoGraphyJson getBlockByTypeIdDistrict(Long DemographyTypeId, DemographyBean demographyBean,
			Long districtId);

	public DemoGraphyJson getPanchayatByTypeIdBlock(Long DemographyTypeId, DemographyBean demographyBean, Long blockId);

	public DemoGraphyJson getVillageByTypeIdPanchayat(Long DemographyTypeId, DemographyBean demographyBean,
			Long blockId);

	List<String> getIfscByBankName(String searchBoxVal, String bankname);

	List<String> getIfscByBankNameSRLM(String searchBoxVal, String bankname);

	/* List<String> getIfscByBankNameSULM(String searchBoxVal,String bankname); */
	boolean checkIfscWithBank(String ifsc, String bankName);

	/*
	 * public String fetchFileNameByFileId(String fileName, Long fileId);
	 */ public Map<String, String> getUserDataFromCertificate(String certificateData);

	Map<Long, String> getMstSBIFileStatus();

	/*
	 * int getUniformColorRowCount(Pageable pageable, ProfileBean userProfileBean,
	 * Map<String, String> requestMap);
	 */
	/*
	 * List<Map> getUniformColorRow(Pageable pageable, ProfileBean userProfileBean,
	 * Map<String, String> requestMap);
	 */
	String approveCertificate(Map<String, String> requestMap, ProfileBean userProfileBean);

	String activeInactiveStatus(Map<String, String> requestMap, ProfileBean userProfileBean);

	/* public SchoolUniformColorBean fetchPrimaryColor(Long id); */
	/* public SchoolUniformColorBean fetchSecondaryColor(Long id); */
	// public void updatePrimaryMstUniformColor();
	/* public SBIFileMasterBean fetchFileMasterByFileId(Long id); */
	long isUsermobileNoExists(String mbNo);

	// Multi Session Starts

	/* public List<SchoolSessionMasterConfigBean> fetchSessionDetails(); */

	 public List<SchoolSessionMasterMshikshaBean> fetchSessionDetailsMsiksha(); 

	// Multi Session Ends

	// For Seller verification
	public Integer getOtpForSeller(CustomerBean sellerBean) throws SUPBusinessException;

	public Integer resendOtpForSeller(CustomerBean sellerBean) throws SUPBusinessException;

	String downloadImg(Long productSupplierId, String imageNo);

	String downloadImg(Long categoryId);

	List<ActivityCategoryBean> fetchActivityCategories();

	List<ActivitySubCategorybean> fetchSubCategoryByCategory(Long categoryId);

	List<ActivityListBean> fetchActivityBySubCategory(Long subCategoryId);

	//void generateAndSendOTPMobile(Users user);
	
	//****************************************************
	String generateAndSendOTPMobile(Users user);

	String generateAndSendOTPMobile(Users user, SmsEvent event);
	//*******************************************************

	String saveDeclaration(ProfileBean profileBean, String username, String string);

	String downloadDeclarationFile(Long id);

	String saveSinedDeclaration(ProfileBean profileBean, String username, String string);

	String fetchDraftOrderCode(Long sessionId);

	String fetchOrderCode(Long sessionId);
	//****************************sms*********************************************************
	public void customerRegistrationSuccessSMS(String  mobileNo,String userName);
	
	public void customerOrderConfirmationSuccessSMS(String mobileNo, String userName, String orderId);
	
	public void customerOrderFullCancellationSMS(String mobileNo, String userName, String orderId);
   //*********************************************************************************************
	/*
	 * InitiateDraftOrderFileBean fetchInitiateDraftOrderFileByFileId(Long fileId);
	 */

	/* String downloadDraftOrderFile(Long id); */
}
