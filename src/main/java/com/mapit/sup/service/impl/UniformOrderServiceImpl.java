package com.mapit.sup.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.dao.DashBordReportDAO;
import com.mapit.sup.dao.UniformOrderDAO;
import com.mapit.sup.repository.DemographyRepository;
import com.mapit.sup.repository.PartialOrderDeliveryRepository;
import com.mapit.sup.repository.SchoolMasterRepository;
import com.mapit.sup.repository.SchoolOrderSizeDetailRepository;
/*import com.mapit.sup.repository.SchoolUniformColorRepository;*/
import com.mapit.sup.repository.SchoolUniformOrderDraftRepository;
import com.mapit.sup.repository.SrlmSHGRepository;
import com.mapit.sup.service.BucketSchoolShgMappingService;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.NotificationService;
import com.mapit.sup.service.SHGService;
import com.mapit.sup.service.SchoolMasterService;
import com.mapit.sup.service.UniformOrderService;

@Service
public class UniformOrderServiceImpl implements UniformOrderService {

	public static final Logger logger = LoggerFactory.getLogger(UniformOrderServiceImpl.class);

	/*
	 * @Autowired private ProjectedAdvancePaymentRepository
	 * projectedAdvancePaymentRepo;
	 */

	
	@Value("${document.root}")
	private String documentsPath;

	@Value("${school.docs}")
	private String reportPath;

	@Value("${uniformOrderDeliveryUrl}")
	private String uniformOrderDeliveryUrl;

	@Value("${document.delivered.root}")
	private String documentDeliveredPath;

	@Value("${document.draft.order.root}")
	private String documentDraftOrderPath;

	/*
	 * @Autowired SchoolUniformOrderRepository schoolUniformOrderRepository;
	 */

	@Autowired
	SchoolUniformOrderDraftRepository schoolUniformOrderDraftRepository;

	@Autowired
	UniformOrderDAO uniformOrderDAO;

	/*
	 * @Autowired SchoolOrderClassDetailRepository schoolOrderClassDetailRepository;
	 */
	/*
	 * @Autowired SchoolOrderClassDetailDraftRepository
	 * schoolOrderClassDetailDraftRepository;
	 */

	/*
	 * @Autowired SchoolUniformColorRepository schoolUniformColorRepository;
	 */
	@Autowired
	CommonService commonService;

	@Autowired
	CommonDAO commonDao;

	@Autowired
	SchoolOrderSizeDetailRepository schoolOrderSizeDetailRepository;

	/*
	 * @Autowired SchoolOrderSizeDetailDraftRepository
	 * schoolOrderSizeDetailDraftRepository;
	 */

	@Autowired
	SchoolMasterRepository schoolMasterRepository;

	@Autowired
	SchoolMasterService schoolMasterService;

	@Autowired
	SHGService sHGService;

	@Autowired
	NotificationService notificationService;

	/*
	 * @Autowired SBIFileMasterRepository sbiFileMasterRepository;
	 */

	/*
	 * @Autowired SBIFileDetailsRepository sbiFileDetailsRepository;
	 */
	/*
	 * @Autowired SulmShgRepository sulmShgRepository;
	 */
	@Autowired
	SrlmSHGRepository srlmShgRepository;
	/*
	 * @Autowired WchSHGRepository wcdShgRepository;
	 */
	@Autowired
	DemographyRepository demographyRepository;
	@Autowired
	BucketSchoolShgMappingService bucketSchoolShgService;

	@Autowired
	DashBordReportDAO dashBordReportDAO;

	/*
	 * @Autowired OrderConfigurationRepository orderConfigurationRepository;
	 */

	@Autowired
	PartialOrderDeliveryRepository partialOrderDeliveryRepository;
	/*
	 * @Autowired PartialOrderReadyToDeliveryRepository
	 * partialOrderReadyToDeliveryRepository;
	 */

	/*
	 * @Autowired PartialOrderDeliveryRepositoryMShiksha
	 * partialOrderDeliveryRepositoryMShiksha;
	 */

	/*
	 * @Autowired PartialOrderDeliveryByBrcRepository
	 * partialOrderDeliveryByBrcRepository;
	 */

	/*
	 * @Autowired SchoolClassDetailsRepository schoolClassDetailsRepository;
	 */

	/*
	 * @Autowired OrderDescriptionRepository orderDescriptionRepository;
	 */

	/*
	 * @Autowired SchoolSessionDetailConfigRepository
	 * schoolSessionDetailConfigRepository;
	 */

	/*
	 * @Autowired private InitiateDraftOrderFileRepository
	 * initiateDraftOrderFileRepository;
	 */
	/*
	 * @Override
	 * 
	 * @Transactional(rollbackOn = Exception.class) public ResponseObject
	 * confirmOrder(ResponseObject response, ProfileBean userProfileBean,
	 * BucketSchoolShgMapping myBucket) { try { if (myBucket != null) {
	 * 
	 * List<SchoolMasterBean> listSchool = myBucket.getBucketMappedSchoolMaster();
	 * BigDecimal tmpTotalOrderAmount = new BigDecimal(0); Long tmpTotalOrderQty =
	 * Constants.LONG_ZERO; String tmpShgGroupCode = null; OrderConfiguration
	 * orderConfigurationSrlm = orderConfigurationRepository
	 * .findBySubDepartmentId(userProfileBean.getOffice().getSubDepartment().
	 * getSubDepartmentId()); OrderConfiguration orderConfigurationSulm =
	 * orderConfigurationRepository
	 * .findBySubDepartmentId(userProfileBean.getOffice().getSubDepartment().
	 * getSubDepartmentId()); OrderConfiguration orderConfigurationWcd =
	 * orderConfigurationRepository
	 * .findBySubDepartmentId(userProfileBean.getOffice().getSubDepartment().
	 * getSubDepartmentId());
	 * 
	 * if (null != listSchool && listSchool.size() > 0) {
	 * 
	 * for (SchoolMasterBean school : listSchool) {
	 * 
	 * if (null != myBucket.getSessionId() &&
	 * !school.getSessionId().equals(myBucket.getSessionId())) {
	 * logger.error("Selected session does not matches with school selected.!!");
	 * response.
	 * setErrorMessage("Selected session does not matches with school selected.");
	 * return response; } else if (null == myBucket.getSessionId()) {
	 * logger.error("Please Select Session ID Before Placing Order!!");
	 * response.setErrorMessage("Please Select Session ID Before Placing Order.");
	 * return response; }
	 * 
	 * Long tmpboyCount = 0L; Long tmpgirlCount = 0L; Long tmpTotalCount = 0L;
	 * SchoolMaster schMaster =
	 * schoolMasterRepository.findBySchCode(school.getSchCode());
	 * SchoolSessionDetailConfig schSession = schoolSessionDetailConfigRepository
	 * .findBySchCodeAndSessionId(school.getSchCode(), myBucket.getSessionId()); if
	 * (null != schMaster && null != schMaster.getSchoolId()) { if
	 * (StringUtils.isNotBlank(schSession.getOrderPlacedStatus())) { if
	 * (StringUtils.equalsIgnoreCase(schSession.getOrderPlacedStatus(),
	 * Constants.Y)) {
	 * logger.error("Order for selected school is already placed!!"); //
	 * response.setErrorMessage("Another order for School //
	 * "+schMaster.getSchoolName()+" (School Code : "+schMaster.getSchCode()+") is
	 * // already placed. Kindly remove this school from bucket before placing the
	 * // order.");
	 * response.setErrorMessage("Order already placed for School (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() +
	 * ". Kindly delete this school before placing the order."); return response; }
	 * 
	 * if (schSession.getSchoolDataFinalized() == 0) {
	 * logger.error("School Data Is Not Finalized!!"); response.
	 * setErrorMessage("School Data Is Not Finalized for School (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() +
	 * ". Kindly delete this school before placing the order."); return response; }
	 * 
	 * List<SchoolClassDetails> classDtlList = schoolClassDetailsRepository
	 * .findBySchoolCodeAndSessionId(schMaster.getSchCode(),
	 * myBucket.getSessionId()); for (SchoolClassDetails class1 : classDtlList) {
	 * 
	 * if (!myBucket.getSessionId().equals(class1.getSessionId())) { logger.error(
	 * "Selected session does not matches with school classes selected!!");
	 * response.setErrorMessage(
	 * "Selected session does not matches with school classes selected."); return
	 * response; }
	 * 
	 * if (StringUtils.equalsIgnoreCase(class1.getOrderStatus2020(), Constants.Y)) {
	 * for (SchoolClassDetailsBean orderClass2 : school.getSchoolClassDetails()) {
	 * if (orderClass2.getClassId().equals(class1.getClassId())) {
	 * logger.error("Order for selected school Class is already placed!!");
	 * response.setErrorMessage(
	 * "Order already placed for School Class (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() + ", " +
	 * class1.getClassTypeId() +
	 * ". Kindly delete this school or uncheck this class before placing the order."
	 * ); throw new RuntimeException(
	 * "Order already placed for School Class (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() + ", " +
	 * class1.getClassTypeId() +
	 * ". Kindly delete this school or uncheck this class before placing the order."
	 * ); } } }
	 * 
	 * }
	 * 
	 * for (SchoolClassDetailsBean orderClass : school.getSchoolClassDetails()) {
	 * 
	 * if (!myBucket.getSessionId().equals(orderClass.getSessionId())) {
	 * logger.error(
	 * "Selected session does not matches with school classes selected!!");
	 * response.setErrorMessage(
	 * "Selected session does not matches with school classes selected."); return
	 * response; }
	 * 
	 * if (StringUtils.equalsIgnoreCase(orderClass.getOrderStatus2020(),
	 * Constants.Y)) {
	 * logger.error("Order for selected school Class is already placed!!");
	 * response.
	 * setErrorMessage("Order already placed for School Class (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() + ", " +
	 * orderClass.getDisplayClass() +
	 * ". Kindly delete this school or uncheck this class before placing the order."
	 * ); return response; }
	 * 
	 * if (StringUtils.equalsIgnoreCase(orderClass.getIsChecked(), Constants.Y)) {
	 * tmpboyCount += orderClass.getMaleCount(); tmpgirlCount +=
	 * orderClass.getFemaleCount(); } }
	 * 
	 * tmpTotalCount = tmpboyCount + tmpgirlCount;
	 * System.err.println(tmpTotalCount);
	 * 
	 * if (tmpTotalCount <= 0) { throw new
	 * RuntimeException("Total Student Count  for School  (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() +
	 * ". Kindly delete this school before placing the order."); }
	 * 
	 * tmpTotalOrderQty = tmpTotalOrderQty + 2 * (tmpboyCount + tmpgirlCount);
	 * tmpTotalOrderAmount =
	 * tmpTotalOrderAmount.add(SUPUtil.calculateTotalOrderAmount(
	 * Constants.UNIFORM_UNIT_PRICE, 2 * (tmpboyCount + tmpgirlCount)));
	 * System.err.println(tmpTotalOrderAmount); } }
	 * 
	 * } }
	 * 
	 * Check for SHG Total Order Placed Capacity BigDecimal allOrderTotalAmount =
	 * new BigDecimal(0);
	 * 
	 * BigDecimal minOrderLimit = new BigDecimal(0); BigDecimal maxOrderLimit = new
	 * BigDecimal(0); Long stichingCapacity = Constants.LONG_ZERO;
	 * 
	 * Map<String, String> orderCapacity = new HashMap<String, String>(); if
	 * (userProfileBean.getOffice() != null &&
	 * userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
	 * orderCapacity = sHGService.getWCDOrderDetailByGroupCode(
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentId(),
	 * myBucket.getBucketSrlnShgBean().getShgGroupCode(), myBucket.getSessionId());
	 * tmpShgGroupCode = myBucket.getBucketSrlnShgBean().getShgGroupCode();
	 * minOrderLimit = orderConfigurationSrlm.getMinOrderLimit(); maxOrderLimit =
	 * orderConfigurationSrlm.getMaxOrderLimit(); stichingCapacity =
	 * (myBucket.getBucketSrlnShgBean().getStichingCapacity() > 2500) ? 2500 :
	 * myBucket.getBucketSrlnShgBean().getStichingCapacity(); } else if
	 * (userProfileBean.getOffice() != null &&
	 * userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
	 * orderCapacity = sHGService.getWCDOrderDetailByGroupCode(
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentId(),
	 * myBucket.getBucketSulnShgBean().getShgGroupCode(), myBucket.getSessionId());
	 * tmpShgGroupCode = myBucket.getBucketSulnShgBean().getShgGroupCode();
	 * minOrderLimit = orderConfigurationSulm.getMinOrderLimit(); maxOrderLimit =
	 * orderConfigurationSulm.getMaxOrderLimit(); stichingCapacity =
	 * myBucket.getBucketSulnShgBean().getStichingCapacity(); } else if
	 * (userProfileBean.getOffice() != null &&
	 * userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
	 * orderCapacity = sHGService.getWCDOrderDetailByGroupCode(
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentId(),
	 * myBucket.getBucketWcdShgBean().getShgGroupCode(), myBucket.getSessionId());
	 * tmpShgGroupCode = myBucket.getBucketWcdShgBean().getShgGroupCode();
	 * minOrderLimit = orderConfigurationWcd.getMinOrderLimit(); maxOrderLimit =
	 * orderConfigurationWcd.getMaxOrderLimit(); stichingCapacity =
	 * myBucket.getBucketWcdShgBean().getStichingCapacity(); }
	 * 
	 * Long oldTotalOrderQty = Long.valueOf(orderCapacity.get("TotalOrderQty"));
	 * tmpTotalOrderQty = tmpTotalOrderQty + oldTotalOrderQty; if (stichingCapacity
	 * < tmpTotalOrderQty) { response.
	 * setErrorMessage("Total order quantity cannot exceed stiching capacity(" +
	 * stichingCapacity + ") for selected SHG Group : " + tmpShgGroupCode); return
	 * response; }
	 * 
	 * allOrderTotalAmount = new BigDecimal(orderCapacity.get("TotalOrderAmount"));
	 * BigDecimal OrderTotalAmountPlunCurrent =
	 * allOrderTotalAmount.add(tmpTotalOrderAmount);
	 * 
	 * if (OrderTotalAmountPlunCurrent.compareTo(maxOrderLimit) == 1) {
	 * response.setErrorMessage("Maximum allowed order amount value(" +
	 * maxOrderLimit + ") limit exceeded for SHG Group : " + tmpShgGroupCode);
	 * return response; } else if
	 * (OrderTotalAmountPlunCurrent.compareTo(minOrderLimit) == -1) { response.
	 * setErrorMessage("Required minimum order amount should not be less than (" +
	 * minOrderLimit + ") for SHG Group : " + tmpShgGroupCode); return response; }
	 * 
	 * List<String> placedOrderList = new ArrayList<String>(); // Vishal Testing
	 * initialrelease amount; ProjectedAdvancePayment projectedAdvancePayment =
	 * null; BigDecimal projectedAdvancePaymentAmount = null; try {
	 * 
	 * projectedAdvancePayment = projectedAdvancePaymentRepo
	 * .findByShgGroupCode(myBucket.getBucketSrlnShgBean().getShgGroupCode());
	 * 
	 * if (projectedAdvancePayment != null) { projectedAdvancePaymentAmount =
	 * BigDecimal.valueOf(projectedAdvancePayment.getPaymentSuccess()); } } catch
	 * (Exception e) { e.printStackTrace(); } BigDecimal
	 * bigDecimaloldTotalOrderQtyAmount = new BigDecimal(oldTotalOrderQty * 300 *
	 * .75);
	 * 
	 * // BigDecimal // tempPAA=projectedAdvancePaymentAmount.subtract(
	 * bigDecimaloldTotalOrderQtyAmount); BigDecimal tempPAA = null;
	 * 
	 * try { tempPAA =
	 * projectedAdvancePaymentAmount.subtract(bigDecimaloldTotalOrderQtyAmount); }
	 * catch (Exception e) {
	 * System.out.println("Given SHG is not in Project Advance Payment"); }
	 * 
	 * for (SchoolMasterBean smb : listSchool) { List<SchoolOrderClassDetail>
	 * listSchoolOrderClassDetail = new ArrayList<SchoolOrderClassDetail>();
	 * List<SchoolOrderSizeDetail> listSchoolClassSizeDetails = new
	 * ArrayList<SchoolOrderSizeDetail>();
	 * 
	 * SchoolUniformOrder order = new SchoolUniformOrder(); Long boyCount = 0L; Long
	 * girlCount = 0L;
	 * 
	 * order.setSessionId(myBucket.getSessionId());
	 * 
	 * order.setOrderDate(new Date());
	 * order.setOrderId(commonService.fetchOrderCode(myBucket.getSessionId()));
	 * order.setSchCode(smb.getSchCode()); order.setSchoolName(smb.getSchoolName());
	 * order.setUserId(userProfileBean.getUser().getId());
	 * order.setCreatedByName(userProfileBean.getUser().getName());
	 * order.setCreatedByMobileno(userProfileBean.getUser().getMobileNo());
	 * 
	 * order.setCreatedBy(userProfileBean.getUser().getUsername());
	 * order.setCreatedByUserId(userProfileBean.getUser().getId());
	 * order.setCreatedDate(new Date());
	 * order.setModifiedBy(userProfileBean.getUser().getUsername());
	 * order.setModifiedDate(new Date());
	 * 
	 * order.setDeliveredBy(0L); order.setDeliveredQty(0L);
	 * order.setRejectedQty(0L); order.setPaidAmount(new BigDecimal(0));
	 * order.setIntermediateReleaseAmount(new BigDecimal(0));
	 * order.setFinalReleaseAmount(new BigDecimal(0));
	 * order.setIsUrban(smb.getIsUrban());
	 * 
	 * order.setStateDemographyId( (null != smb.getLocation().getState()) ?
	 * smb.getLocation().getState().getDemoGraphyId() : 0);
	 * order.setDistrictDemographyId((null != smb.getLocation().getDistrict()) ?
	 * smb.getLocation().getDistrict().getDemoGraphyId() : 0);
	 * order.setLocalbodyDemographyId((null != smb.getLocation().getLocalBody()) ?
	 * smb.getLocation().getLocalBody().getDemoGraphyId() : 0);
	 * order.setBlockDemographyId( (null != smb.getLocation().getBlock()) ?
	 * smb.getLocation().getBlock().getDemoGraphyId() : 0);
	 * order.setEducationblockDemographyId((null !=
	 * smb.getLocation().getEducationBlock()) ?
	 * smb.getLocation().getEducationBlock().getDemoGraphyId() : 0);
	 * 
	 * order.setSubDepartmentId(userProfileBean.getOffice().getSubDepartment().
	 * getSubDepartmentId());
	 * 
	 * order.setDemographyId((null != smb.getLocation().getEducationBlock()) ?
	 * smb.getLocation().getEducationBlock().getDemoGraphyId() : 0);
	 * order.setPaymentProcessFlag(Constants.N); order.setFailCounter(0); //
	 * =====Save in Class Table=== int classLength = 0; for (SchoolClassDetailsBean
	 * orderClass : smb.getSchoolClassDetails()) { if (null != orderClass &&
	 * StringUtils.isNotBlank(orderClass.getIsChecked()) &&
	 * StringUtils.equalsIgnoreCase(orderClass.getIsChecked(), Constants.Y)) {
	 * ++classLength; SchoolOrderClassDetail orderClassDetail = new
	 * SchoolOrderClassDetail();
	 * orderClassDetail.setSessionId(myBucket.getSessionId());
	 * orderClassDetail.setOrderId(order.getOrderId());
	 * orderClassDetail.setSchoolCode(smb.getSchCode());
	 * orderClassDetail.setClassId(orderClass.getClassId());
	 * orderClassDetail.setClassTypeId(orderClass.getClassTypeId());
	 * orderClassDetail.setCreatedBy(userProfileBean.getUser().getUsername());
	 * orderClassDetail.setCreatedDate(new Date());
	 * orderClassDetail.setModifiedBy(userProfileBean.getUser().getUsername());
	 * orderClassDetail.setModifiedDate(new Date());
	 * orderClassDetail.setMaleCount(orderClass.getMaleCount());
	 * orderClassDetail.setFemaleCount(orderClass.getFemaleCount());
	 * orderClassDetail.setTotalCount(orderClass.getTotalCount()); boyCount +=
	 * orderClass.getMaleCount(); girlCount += orderClass.getFemaleCount();
	 * listSchoolOrderClassDetail.add(orderClassDetail);
	 * schoolOrderClassDetailRepository.save(orderClassDetail); SchoolClassDetails
	 * classDetail = schoolClassDetailsRepository .findOne(orderClass.getClassId());
	 * if (null != classDetail && null != classDetail.getClassId()) {
	 * classDetail.setOrderStatus2020(Constants.Y);
	 * classDetail.setModifiedBy(userProfileBean.getUser().getUsername());
	 * classDetail.setModifiedDate(new Date());
	 * schoolClassDetailsRepository.save(classDetail); } } }
	 * 
	 * if (classLength <= 0 || smb.getSchoolClassDetails().size() <= 0) { throw new
	 * RuntimeException(
	 * "There is no class selected. you must select atleast one class before placing the order."
	 * ); }
	 * 
	 * // =========Save in Class Size Detail Table ===========
	 * 
	 * for (SchoolClassSizeDetailsBean orderSize : smb.getSchoolClassSize()) {
	 * SchoolOrderSizeDetail scsd = new SchoolOrderSizeDetail();
	 * scsd.setOrderId(order.getOrderId());
	 * scsd.setSchCode(smb.getSchCode().toString());
	 * scsd.setClassId(orderSize.getClassId()); scsd.setCount(orderSize.getCount());
	 * scsd.setCreatedBy(userProfileBean.getUser().getUsername());
	 * scsd.setModifiedBy(userProfileBean.getUser().getUsername());
	 * scsd.setModifiedDate(new Date()); scsd.setCreatedDate(new Date());
	 * scsd.setGender(orderSize.getGender()); scsd.setSizeId(orderSize.getSizeId());
	 * listSchoolClassSizeDetails.add(scsd);
	 * schoolOrderSizeDetailRepository.save(scsd); }
	 * 
	 * // ====Stitching Capacity Validation ==== // if(order.getTotalCount()>) //
	 * Save in schoolUniformOrder table
	 * order.setUnitPrice(Constants.UNIFORM_UNIT_PRICE);
	 * order.setBoyStudentCount(boyCount); order.setGirlStudentCount(girlCount);
	 * order.setTotalCount(boyCount + girlCount); order.setTotalOrderQty(2 *
	 * order.getTotalCount());
	 * 
	 * if (userProfileBean.getOffice() != null &&
	 * userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
	 * if (myBucket.getBucketSrlnShgBean().getSrlmBankDetailsBean() == null ||
	 * myBucket.getBucketSrlnShgBean().getBankAccountNo() == null ||
	 * myBucket.getBucketSrlnShgBean().getBankAccountNo() .length() <
	 * Constants.ACCOUNT_NO_MIN_LENGTH) { response.
	 * setErrorMessage("Please update proper Bank details of SHG before placing order"
	 * ); return response; } if
	 * (myBucket.getBucketSrlnShgBean().getSrlmBankDetailsBean() != null) {
	 * 
	 * char[] str =
	 * myBucket.getBucketSrlnShgBean().getSrlmBankDetailsBean().getIfscCode()
	 * .toCharArray(); int count = 0; int num = 0; for (int i = 0; i <
	 * myBucket.getBucketSrlnShgBean().getSrlmBankDetailsBean().getIfscCode()
	 * .length(); i++) { if (Character.isLetter(str[i])) { count++; } else if
	 * (Character.isDigit(str[i])) { num++; } } if (count + num <
	 * Constants.IFSC_NO_MIN_LENGTH) { response.setErrorMessage(
	 * "Please update proper Bank details of SHG before placing order"); return
	 * response;
	 * 
	 * }
	 * 
	 * } order.setShgGroupCode(myBucket.getBucketSrlnShgBean().getShgGroupCode());
	 * order.setShgName(myBucket.getBucketSrlnShgBean().getGroupName());
	 * order.setMobileNo(myBucket.getBucketSrlnShgBean().getNewMobileNo()); //
	 * order.setDemographyId((null!=smb.getLocation().getBlock())?smb.getLocation().
	 * getBlock().getDemoGraphyId():0);
	 * 
	 * BigDecimal tempInitialReleaseAmount = SUPUtil
	 * .calculateTotalOrderAmount(order.getUnitPrice(), order.getTotalOrderQty())
	 * .multiply(orderConfigurationSrlm.getAdvancePaymentPer().divide(new
	 * BigDecimal(100))); // Getting List of Order for given Shg code
	 * 
	 * BigDecimal tempIRA = SUPUtil .calculateTotalOrderAmount(order.getUnitPrice(),
	 * order.getTotalOrderQty())
	 * .multiply(orderConfigurationSrlm.getAdvancePaymentPer().divide(new
	 * BigDecimal(100)));
	 * 
	 * System.err.println(projectedAdvancePaymentAmount);
	 * System.err.println("Order Id" + order.getOrderId() + "Total Order Quantity: "
	 * + order.getTotalOrderQty() + " Initial Release Amount: " + tempIRA);
	 * 
	 * if (bigDecimaloldTotalOrderQtyAmount.compareTo(BigDecimal.ZERO) == 0) { if
	 * (projectedAdvancePayment != null && tempPAA.compareTo(BigDecimal.ZERO) > 0) {
	 * order.setInitialReleaseAmount(tempIRA.subtract(tempPAA)); tempPAA =
	 * tempPAA.subtract(tempIRA); System.err.println(tempPAA); } else {
	 * System.out.println("Initial Rel Normal..." + SUPUtil
	 * .calculateTotalOrderAmount(order.getUnitPrice(), order.getTotalOrderQty())
	 * .multiply(orderConfigurationSrlm.getAdvancePaymentPer() .divide(new
	 * BigDecimal(100)))); order.setInitialReleaseAmount(SUPUtil
	 * .calculateTotalOrderAmount(order.getUnitPrice(), order.getTotalOrderQty())
	 * .multiply(orderConfigurationSrlm.getAdvancePaymentPer() .divide(new
	 * BigDecimal(100))));
	 * 
	 * } } else { if (projectedAdvancePayment != null &&
	 * tempPAA.compareTo(BigDecimal.ZERO) > 0) {
	 * order.setInitialReleaseAmount(tempIRA.subtract(tempPAA)); tempPAA =
	 * tempPAA.subtract(tempIRA); System.err.println("Project Advance Payment " +
	 * tempPAA); System.err.println("Initial Release Amount " +
	 * tempIRA.subtract(tempPAA)); } else {
	 * System.out.println("Initial Rel Normal..." + SUPUtil
	 * .calculateTotalOrderAmount(order.getUnitPrice(), order.getTotalOrderQty())
	 * .multiply(orderConfigurationSrlm.getAdvancePaymentPer() .divide(new
	 * BigDecimal(100)))); order.setInitialReleaseAmount(SUPUtil
	 * .calculateTotalOrderAmount(order.getUnitPrice(), order.getTotalOrderQty())
	 * .multiply(orderConfigurationSrlm.getAdvancePaymentPer() .divide(new
	 * BigDecimal(100))));
	 * 
	 * } }
	 * 
	 * 
	 * order.setInitialReleaseAmount(SUPUtil
	 * .calculateTotalOrderAmount(order.getUnitPrice(), order.getTotalOrderQty())
	 * .multiply(orderConfigurationSrlm.getAdvancePaymentPer().divide(new
	 * BigDecimal(100))));
	 * 
	 * order.setAdvancePaymentPer(orderConfigurationSrlm.getAdvancePaymentPer());
	 * order.setIntermediatePaymentPer(orderConfigurationSrlm.
	 * getIntermediatePaymentPer()); } else if (userProfileBean.getOffice() != null
	 * && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
	 * if (myBucket.getBucketSulnShgBean().getShgAccountNo() == null ||
	 * myBucket.getBucketSulnShgBean().getShgAccountNo() .length() <
	 * Constants.ACCOUNT_NO_MIN_LENGTH ||
	 * myBucket.getBucketSulnShgBean().getIfscCode() == null) { response.
	 * setErrorMessage("Please update proper Bank details of SHG before placing order"
	 * ); return response; } if (myBucket.getBucketSulnShgBean().getIfscCode() !=
	 * null) { // SULMBankBranchDetails //
	 * bank=SULMBankDetailsRepository.findBySULMBankMaster_BankCodeAndBranchCode(
	 * sulm.getBankCode(), // sulm.getBranchCode());
	 * 
	 * char[] str = myBucket.getBucketSulnShgBean().getIfscCode().toCharArray(); int
	 * count = 0; int num = 0; for (int i = 0; i <
	 * myBucket.getBucketSulnShgBean().getIfscCode().length(); i++) { if
	 * (Character.isLetter(str[i])) { count++; } else if (Character.isDigit(str[i]))
	 * { num++; } } if (count + num < Constants.IFSC_NO_MIN_LENGTH) {
	 * response.setErrorMessage(
	 * "Please update proper Bank details of SHG before placing order"); return
	 * response;
	 * 
	 * } } order.setShgGroupCode(myBucket.getBucketSulnShgBean().getShgGroupCode());
	 * order.setShgName(myBucket.getBucketSulnShgBean().getShgName());
	 * order.setMobileNo(myBucket.getBucketSulnShgBean().getNewMobileNo()); //
	 * order.setDemographyId((null!=smb.getLocation().getEducationBlock())?smb.
	 * getLocation().getEducationBlock().getDemoGraphyId():0);
	 * 
	 * order.setInitialReleaseAmount(SUPUtil
	 * .calculateTotalOrderAmount(order.getUnitPrice(), order.getTotalOrderQty())
	 * .multiply(orderConfigurationSulm.getAdvancePaymentPer().divide(new
	 * BigDecimal(100))));
	 * order.setAdvancePaymentPer(orderConfigurationSulm.getAdvancePaymentPer());
	 * order.setIntermediatePaymentPer(orderConfigurationSulm.
	 * getIntermediatePaymentPer()); } else if (userProfileBean.getOffice() != null
	 * && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) { if
	 * (myBucket.getBucketWcdShgBean().getIfscCode() == null ||
	 * myBucket.getBucketWcdShgBean().getShgAccountNo() == null ||
	 * myBucket.getBucketWcdShgBean().getShgAccountNo() .length() <
	 * Constants.ACCOUNT_NO_MIN_LENGTH) { response.
	 * setErrorMessage("Please update Bank details of SHG before placing order");
	 * return response; } if (myBucket.getBucketWcdShgBean().getIfscCode() != null)
	 * { // SULMBankBranchDetails //
	 * bank=SULMBankDetailsRepository.findBySULMBankMaster_BankCodeAndBranchCode(
	 * sulm.getBankCode(), // sulm.getBranchCode());
	 * 
	 * char[] str = myBucket.getBucketWcdShgBean().getIfscCode().toCharArray(); int
	 * count = 0; int num = 0; for (int i = 0; i <
	 * myBucket.getBucketWcdShgBean().getIfscCode().length(); i++) { if
	 * (Character.isLetter(str[i])) { count++; } else if (Character.isDigit(str[i]))
	 * { num++; } } if (count + num < Constants.IFSC_NO_MIN_LENGTH) {
	 * response.setErrorMessage(
	 * "Please update proper Bank details of SHG before placing order"); return
	 * response;
	 * 
	 * } } // projectedAdvancePaymentRepo.findByShgGroupCode(null)
	 * order.setShgGroupCode(myBucket.getBucketWcdShgBean().getShgGroupCode());
	 * order.setShgName(myBucket.getBucketWcdShgBean().getShgName());
	 * order.setMobileNo(myBucket.getBucketWcdShgBean().getNewShgContactNo());
	 * order.setInitialReleaseAmount(SUPUtil
	 * .calculateTotalOrderAmount(order.getUnitPrice(), order.getTotalOrderQty())
	 * .multiply(orderConfigurationWcd.getAdvancePaymentPer().divide(new
	 * BigDecimal(100))));
	 * order.setAdvancePaymentPer(orderConfigurationWcd.getAdvancePaymentPer());
	 * order.setIntermediatePaymentPer(orderConfigurationWcd.
	 * getIntermediatePaymentPer()); } order.setMinOrderLimit(minOrderLimit);
	 * order.setMaxOrderLimit(maxOrderLimit);
	 * order.setIntermediatePaymentStatus(Constants.
	 * INTERMEDIATE_PAYMENT_NOT_INITIATED);
	 * order.setOrderStatus(Constants.ORDER_STATUS_WORK_ORDER_PLACED);
	 * schoolUniformOrderRepository.save(order); // == Update in School master that
	 * order has placed for the targeted school
	 * 
	 * if (classLength == smb.getSchoolClassDetails().size()) { SchoolMaster school
	 * = schoolMasterRepository.findBySchCode(smb.getSchCode()); //
	 * school.setOrderStatus2020(Constants.Y); schoolMasterRepository.save(school);
	 * 
	 * SchoolSessionDetailConfig schSsnDtlConfig =
	 * schoolSessionDetailConfigRepository
	 * .findBySchCodeAndSessionId(smb.getSchCode(), myBucket.getSessionId());
	 * schSsnDtlConfig.setOrderPlacedStatus(Constants.Y);
	 * schSsnDtlConfig.setModifiedBy(userProfileBean.getUser().getUsername());
	 * schSsnDtlConfig.setModifiedDate(Constants.TODAY);
	 * schoolSessionDetailConfigRepository.save(schSsnDtlConfig); } // =====End
	 * =========== String linkOrderSMS = getUniformOrderDeliveryUrl() + "" +
	 * Cypher.encryptor(order.getOrderId()) + "?lang=hi";
	 * notificationService.sendCreateUniformOrderSMS(userProfileBean, order, smb,
	 * myBucket.getBucketSrlnShgBean(), myBucket.getBucketSulnShgBean(),
	 * myBucket.getBucketWcdShgBean(), linkOrderSMS); logger.info("linkOrderSMS - "
	 * + linkOrderSMS); response.setNumber(order.getOrderId());
	 * placedOrderList.add(order.getOrderId()); //
	 * response.setSuccessMessage("Uniform order to SHG group has been placed //
	 * successfully. SHG group will be notified on SMS and initial payment for //
	 * uniform stitching will be initiated in SHG group bank account."); //
	 * response.setSuccessMessage("Uniform order to SHG group has been //
	 * created/Approved successfully. Order will be dispatched to SHG group by the
	 * // system on sucessful advance payment confirmation by bank to SHG Group bank
	 * // a/c."); response.setSuccessMessage(
	 * "Uniform order to SHG group has been dispatched successfully. The timeline for delivery of uniforms will start from the day of credit of advance payment in SHG Bank account."
	 * );
	 * 
	 * } response.setSuccessMsgList(placedOrderList); } else {
	 * logger.error("Error while saving order details try again Bucket is null !!");
	 * response.
	 * setErrorMessage("Error while saving order details,Please try again later");
	 * return response; } } catch (Exception e) {
	 * logger.error("Error while saving order details try again !!" +
	 * e.getMessage()); e.printStackTrace();
	 * response.setErrorMessage("Error while saving order details,Please try again"
	 * ); throw new
	 * RuntimeException("Error while saving order details,Please try again"); //
	 * response.setErrorMessage("Error while saving order details,Please try again
	 * // "); // return response;
	 * 
	 * }
	 * 
	 * return response; }
	 */

	/*
	 * @Override public int getOrderInformationCounts(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap) { int rowCounts = 0; try {
	 * // ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
	 * // fetch Search List // DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = uniformOrderDAO.getOrderInformationCounts(pageable,
	 * userProfileBean, DemographyBeanList, requestMap); } catch (Exception e) {
	 * e.printStackTrace();
	 * logger.error("Exception Occured while fetching getOrderInformation Counts " +
	 * e); } return rowCounts; }
	 */
	/*
	 * @Override public int getOrderCancelCounts(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap) { int rowCounts = 0; try {
	 * // ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
	 * // fetch Search List // DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = uniformOrderDAO.getOrderCancelCounts(pageable, userProfileBean,
	 * DemographyBeanList, requestMap); } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching getOrderInformation Counts " +
	 * e); } return rowCounts; }
	 */
	/*
	 * @Override public int getOrderInformationCountssMaker(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) { int rowCounts
	 * = 0; try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = uniformOrderDAO.getOrderInformationCountsForMaker(pageable,
	 * userProfileBean, DemographyBeanList, requestMap); } catch (Exception e) {
	 * e.printStackTrace();
	 * logger.error("Exception Occured while fetching getOrderInformation Counts " +
	 * e); } return rowCounts; }
	 */

	/*
	 * @Override public int getOrderDraftInformationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) { int rowCounts
	 * = 0; try { List<DemographyBean> DemographyBeanList = new
	 * ArrayList<DemographyBean>();// json.getAaData(); rowCounts =
	 * uniformOrderDAO.getOrderDraftInformationCounts(pageable, userProfileBean,
	 * DemographyBeanList, requestMap); } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching getOrderInformation Counts " +
	 * e); } return rowCounts; }
	 */
	/*
	 * @Override public List<SchoolUniformOrderBean> getOrderInformation(Pageable
	 * pageable, ProfileBean userProfileBean, Map<String, String> requestMap) {
	 * List<SchoolUniformOrderBean> beanList = new ArrayList<>();
	 * 
	 * try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * beanList = uniformOrderDAO.getOrderInformation(pageable, userProfileBean,
	 * DemographyBeanList, requestMap);
	 * 
	 * } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching SchoolUniformOrderBean List "
	 * + e); } return beanList;
	 * 
	 * }
	 */

	/*
	 * @Override public List<SchoolUniformOrderBean> getOrderCancel(Pageable
	 * pageable, ProfileBean userProfileBean, Map<String, String> requestMap) {
	 * List<SchoolUniformOrderBean> beanList = new ArrayList<>();
	 * 
	 * try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * beanList = uniformOrderDAO.getOrderCancel(pageable, userProfileBean,
	 * DemographyBeanList, requestMap);
	 * 
	 * } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching SchoolUniformOrderBean List "
	 * + e); } return beanList;
	 * 
	 * }
	 */
	/*
	 * @Override public List<SchoolUniformOrderBean>
	 * getOrderInformationnMaker(Pageable pageable, ProfileBean userProfileBean,
	 * Map<String, String> requestMap) { List<SchoolUniformOrderBean> beanList = new
	 * ArrayList<>();
	 * 
	 * try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * beanList = uniformOrderDAO.getOrderInformationForMaker(pageable,
	 * userProfileBean, DemographyBeanList, requestMap);
	 * 
	 * } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching SchoolUniformOrderBean List "
	 * + e); } return beanList;
	 * 
	 * }
	 */

	/* PROJECTED ADBANCE PAYMENT START */

	/*
	 * @Override public List<ProjectedAdvancePaymentBean>
	 * getOrderInformationProjected(Pageable pageable, ProfileBean userProfileBean,
	 * Map<String, String> requestMap) { List<ProjectedAdvancePaymentBean> beanList
	 * = new ArrayList<>();
	 * 
	 * try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * beanList = uniformOrderDAO.getProjectedAdvancePaymentPFMS(pageable,
	 * userProfileBean, DemographyBeanList, requestMap);
	 * 
	 * } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching SchoolUniformOrderBean List "
	 * + e); } return beanList;
	 * 
	 * }
	 */
	/*
	 * @Override public int getProjectedAdvancePaymentPFMSCounts(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) { int rowCounts
	 * = 0; try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = uniformOrderDAO.getProjectedAdvancePaymentPFMSCounts(pageable,
	 * userProfileBean, DemographyBeanList, requestMap); } catch (Exception e) {
	 * e.printStackTrace();
	 * logger.error("Exception Occured while fetching getOrderInformation Counts " +
	 * e); } return rowCounts; }
	 */
	/* PROJECTED ADBANCE PAYMENT END */

	/*
	 * @Override public List<SchoolUniformOrderBean>
	 * getOrderDraftInformation(Pageable pageable, ProfileBean userProfileBean,
	 * Map<String, String> requestMap) { List<SchoolUniformOrderBean> beanList = new
	 * ArrayList<>();
	 * 
	 * try { List<DemographyBean> DemographyBeanList = new
	 * ArrayList<DemographyBean>();// json.getAaData(); beanList =
	 * uniformOrderDAO.getOrderDraftInformation(pageable, userProfileBean,
	 * DemographyBeanList, requestMap);
	 * 
	 * } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching SchoolUniformOrderBean List "
	 * + e); } return beanList;
	 * 
	 * }
	 */
	/*
	 * @Override public int getPaymentFileInformationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) { int rowCounts
	 * = 0; try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = uniformOrderDAO.getPaymentFileInformationCounts(pageable,
	 * userProfileBean, DemographyBeanList, requestMap); } catch (Exception e) {
	 * e.printStackTrace();
	 * logger.error("Exception Occured while fetching getOrderInformation Counts " +
	 * e); } return rowCounts; }
	 */

	/*
	 * @Override public int getPaymentFiledetailsByIdCounts(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap, Long fileId) {
	 * int rowCounts = 0; try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = uniformOrderDAO.getPaymentFiledetailsByIdCounts(pageable,
	 * userProfileBean, DemographyBeanList, requestMap, fileId); } catch (Exception
	 * e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching getOrderInformation Counts " +
	 * e); } return rowCounts; }
	 */

	/*
	 * @Override public List<SBIFileMasterBean> getPaymentFileInformation(Pageable
	 * pageable, ProfileBean userProfileBean, Map<String, String> requestMap) {
	 * List<SBIFileMasterBean> beanList = new ArrayList<>();
	 * 
	 * try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * beanList = uniformOrderDAO.getPaymentFileInformation(pageable,
	 * userProfileBean, DemographyBeanList, requestMap);
	 * 
	 * } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching SchoolUniformOrderBean List "
	 * + e); } return beanList; }
	 */

	/*
	 * @Override public List<SbiFileDetailBean>
	 * getPaymentFiledetailsByIdList(Pageable pageable, ProfileBean userProfileBean,
	 * Map<String, String> requestMap, Long fileId) { List<SbiFileDetailBean>
	 * beanList = new ArrayList<>();
	 * 
	 * try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * beanList = uniformOrderDAO.getPaymentFiledetailsByIdList(pageable,
	 * userProfileBean, DemographyBeanList, requestMap, fileId);
	 * 
	 * } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching SchoolUniformOrderBean List "
	 * + e); } return beanList; }
	 */

	/*
	 * @Override public int getPaymentFileDetailCounts(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) { int rowCounts
	 * = 0; try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = uniformOrderDAO.getPaymentDetailsCounts(pageable,
	 * userProfileBean, DemographyBeanList, requestMap); } catch (Exception e) {
	 * e.printStackTrace();
	 * logger.error("Exception Occured while fetching Payment File Detail Counts  "
	 * + e); } return rowCounts; }
	 */

	/*
	 * @Override public List<SbiFileDetailBean> getPaymentFileDetail(Pageable
	 * pageable, ProfileBean userProfileBean, Map<String, String> requestMap) {
	 * List<SbiFileDetailBean> beanList = new ArrayList<>();
	 * 
	 * try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * beanList = uniformOrderDAO.getPaymentDetails(pageable, userProfileBean,
	 * DemographyBeanList, requestMap); } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching Payment File Detail List " +
	 * e); } return beanList; }
	 */

	/*
	 * @Override public PaymentFileDeatailJson
	 * getPFMSPaymentFileDetailByFileId(ProfileBean userProfileBean, Long fileId) {
	 * PaymentFileDeatailJson json = new PaymentFileDeatailJson();
	 * List<SbiFileDetailBean> list = new ArrayList<SbiFileDetailBean>(); long index
	 * = 0; try { SBIFileMaster sbiFileMasterEntity =
	 * sbiFileMasterRepository.findSbFileMasterByFileId(fileId); SBIFileMasterBean
	 * sbiFileMasterBean =
	 * convertService.convertSBIFileMasterEntityToBean(sbiFileMasterEntity);
	 * List<SbiFileDetails> listSbiFileDetailsEntity =
	 * sbiFileDetailsRepository.findSbiFileDetailsByFileId(fileId);
	 * 
	 * String isPermissionApprovePaymentFile = "N";
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId()); if
	 * (sbiFileMasterBean.getFile_status().longValue() ==
	 * Constants.FILE_STATUS_PAYMENT_FILE_CREATED && parentDemography != null &&
	 * (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * (userProfileBean.getUserDepartment().getIsFinanceUser() != null &&
	 * userProfileBean.getUserDepartment().getIsFinanceUser().longValue() == 2L))))
	 * { isPermissionApprovePaymentFile = "Y"; }
	 * sbiFileMasterBean.setIsPermissionApprovePaymentFile(
	 * isPermissionApprovePaymentFile);
	 * 
	 * if (listSbiFileDetailsEntity != null) { for (SbiFileDetails
	 * SbiFileDetailsEntity : listSbiFileDetailsEntity) { SbiFileDetailBean bean =
	 * convertService.convertSbiFileDetailsBeanEntityToBean(SbiFileDetailsEntity);
	 * index = index + 1; bean.setIndex(index);
	 * 
	 * list.add(bean); } } json.setiTotalDisplayRecords(list.size());
	 * json.setiTotalRecords(list.size());
	 * json.setSbiFileMasterBean(sbiFileMasterBean); json.setAaData(list);
	 * json.setUserProfileBean(userProfileBean); } catch (Exception e) {
	 * e.printStackTrace();
	 * logger.error("Exception Occured while fetching Payment File Detail List " +
	 * e); } return json; }
	 */
	/*
	 * @Override public PaymentFileDeatailJson
	 * getPaymentFileDetailByFileId(ProfileBean userProfileBean, Long fileId) {
	 * 
	 * PaymentFileDeatailJson json = new PaymentFileDeatailJson();
	 * List<SbiFileDetailBean> list = new ArrayList<SbiFileDetailBean>(); long index
	 * = 0; try { SBIFileMaster sbiFileMasterEntity =
	 * sbiFileMasterRepository.findSbFileMasterByFileId(fileId); SBIFileMasterBean
	 * sbiFileMasterBean =
	 * convertService.convertSBIFileMasterEntityToBean(sbiFileMasterEntity);
	 * List<SbiFileDetails> listSbiFileDetailsEntity =
	 * sbiFileDetailsRepository.findSbiFileDetailsByFileId(fileId);
	 * 
	 * String isPermissionApprovePaymentFile = "N";
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId()); if
	 * (sbiFileMasterBean.getFile_status().longValue() ==
	 * Constants.FILE_STATUS_PAYMENT_FILE_CREATED && parentDemography != null &&
	 * (((userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK))))) {
	 * isPermissionApprovePaymentFile = "Y"; }
	 * sbiFileMasterBean.setIsPermissionApprovePaymentFile(
	 * isPermissionApprovePaymentFile);
	 * 
	 * if (listSbiFileDetailsEntity != null) { for (SbiFileDetails
	 * SbiFileDetailsEntity : listSbiFileDetailsEntity) { SbiFileDetailBean bean =
	 * convertService.convertSbiFileDetailsBeanEntityToBean(SbiFileDetailsEntity);
	 * index = index + 1; bean.setIndex(index);
	 * 
	 * list.add(bean); } } json.setiTotalDisplayRecords(list.size());
	 * json.setiTotalRecords(list.size());
	 * json.setSbiFileMasterBean(sbiFileMasterBean); json.setAaData(list);
	 * json.setUserProfileBean(userProfileBean); } catch (Exception e) {
	 * e.printStackTrace();
	 * logger.error("Exception Occured while fetching Payment File Detail List " +
	 * e); } return json; }
	 */

	/*
	 * @Override public ResponseBean
	 * updateUniformOrderReadyToDeliveredCounts(Map<String, String> requestMap,
	 * ProfileBean userProfileBean) {
	 * 
	 * logger.info("Inside updateUniformOrder Method>>>>");
	 * 
	 * ResponseBean response = new ResponseBean(); Map<String, String> deliveryMap =
	 * new HashMap<String, String>(); String orderId = requestMap.get("orderId");
	 * response.setOrderId(orderId); String deliveredQty =
	 * requestMap.get("deliveredQty"); String rejectQty =
	 * requestMap.get("rejectQty"); String deliveryType =
	 * requestMap.get("deliveryType"); String stitchedQty =
	 * requestMap.get("stitchedQty"); try {
	 * 
	 * SchoolUniformOrder order =
	 * schoolUniformOrderRepository.findByOrderId(orderId);
	 * 
	 * if (null != order && null != order.getId()) {
	 * 
	 * if ((order.getOrderStatus() >= Constants.ORDER_STATUS_PAYMENT_FILE_SIGNED) &&
	 * (order.getOrderStatus() <= Constants.ORDER_STATUS_UNIFORM_DELIVERED_QTY_OK))
	 * {
	 * 
	 * if (Long.valueOf(stitchedQty) < 0) { response.setStatusCode("220"); response.
	 * setStatusDesc("Total stitched uniform Quantity Cannot Be Less Than Zero");
	 * return response; }
	 * 
	 * if (Long.valueOf(deliveredQty) < 0) { response.setStatusCode("211");
	 * response.setStatusDesc("Ready to Delivered Quantity Cannot Be Less Than Zero"
	 * ); return response; }
	 * 
	 * if (Long.valueOf(rejectQty) < 0) { response.setStatusCode("212");
	 * response.setStatusDesc("Rejected Quantity Cannot Be Less Than Zero"); return
	 * response; }
	 * 
	 * Long totalOrderQty = order.getTotalOrderQty();
	 * 
	 * if (Long.valueOf(deliveredQty) > totalOrderQty) {
	 * response.setStatusCode("204"); response.setStatusDesc(
	 * "Ready to Delivered Quantity Cannot Be Greater than Total Ordered Quantity");
	 * return response; }
	 * 
	 * if (Long.valueOf(rejectQty) > totalOrderQty) { response.setStatusCode("206");
	 * response.
	 * setStatusDesc("Rejected Quantity Cannot Be Greater than Total Ordered Quantity"
	 * ); return response; }
	 * 
	 * if (Long.valueOf(stitchedQty) > totalOrderQty) {
	 * response.setStatusCode("220"); response.setStatusDesc(
	 * "Total stitched uniform Quantity Cannot Be Greater than Total Ordered Quantity"
	 * ); return response; }
	 * 
	 * Long totalRcvQty = Long.valueOf(deliveredQty) + Long.valueOf(rejectQty);
	 * 
	 * if (Long.valueOf(totalRcvQty) > Long.valueOf(stitchedQty)) {
	 * response.setStatusCode("213"); response.setStatusDesc(
	 * "Sum Delivered Quantity+Rejected Quantity, can not be greater than Stitched Quantity "
	 * ); return response; }
	 * 
	 * if (Long.valueOf(totalRcvQty) < 0) { response.setStatusCode("213"); response.
	 * setStatusDesc("Total Quantity received for ready to deliver Cannot Be Less Than Zero"
	 * ); return response; }
	 * 
	 * if (totalRcvQty > totalOrderQty) { response.setStatusCode("207");
	 * response.setStatusDesc(
	 * "Sum Of Ready to Delivered Quantity and Rejected Quantity Cannot Be Greater than Total Ordered Quantity"
	 * ); return response; }
	 * 
	 * if (StringUtils.isNotBlank(deliveryType) &&
	 * StringUtils.equalsIgnoreCase(deliveryType, Constants.DELIVERY_TYPE_FINAL)) {
	 * response.setStatusCode("210"); response.
	 * setStatusDesc("Invalid delivery type. Delivery type can only be partial");
	 * return response; }
	 * 
	 * if (Long.valueOf(deliveredQty) + Long.valueOf(rejectQty) >
	 * order.getTotalOrderQty()) { response.setStatusCode("209");
	 * response.setStatusDesc(
	 * "Sum Of Delivered Quantity and Rejected Quantity Cannot Be Greater than Total Ordered Quantity"
	 * ); return response; } else if (Long.valueOf(deliveredQty) ==
	 * order.getTotalOrderQty()) { deliveryType = Constants.DELIVERY_TYPE_FINAL; }
	 * 
	 * PartialOrderReadyToDelivery delivery = new PartialOrderReadyToDelivery(); if
	 * (StringUtils.isNotBlank(order.getOrderId())) {
	 * delivery.setOrderId(order.getOrderId()); }
	 * 
	 * if (NumberUtils.isNumber(deliveredQty)) {
	 * delivery.setDeliveredQty(Long.valueOf(deliveredQty)); //
	 * order.setDeliveredQty(order.getDeliveredQty()+Long.valueOf(deliveredQty));
	 * order.setReadyToDeliveredQty(Long.valueOf(deliveredQty));
	 * deliveryMap.put("deliveredQty", order.getDeliveredQty().toString()); }
	 * 
	 * if (NumberUtils.isNumber(rejectQty)) {
	 * delivery.setRejectedQty(Long.valueOf(rejectQty));
	 * order.setReadyToRejectedQty(Long.valueOf(rejectQty));
	 * deliveryMap.put("rejectQty", rejectQty); }
	 * 
	 * if (NumberUtils.isNumber(stitchedQty)) {
	 * delivery.setStitchedQty(Long.valueOf(stitchedQty));
	 * order.setStitchedQty(Long.valueOf(stitchedQty));
	 * deliveryMap.put("stitchedQty", stitchedQty); }
	 * 
	 * if (StringUtils.isNotBlank(deliveryType)) {
	 * delivery.setDeliveryType(deliveryType); }
	 * 
	 * delivery.setDeliveredBy(userProfileBean.getUser().getId());
	 * delivery.setDeliveredByName(userProfileBean.getUser().getName());
	 * delivery.setDeliveredByMobile(userProfileBean.getUser().getMobileNo());
	 * 
	 * delivery.setCreatedBy(userProfileBean.getUser().getName());
	 * delivery.setCreatedDate(new Date());
	 * 
	 * partialOrderReadyToDeliveryRepository.save(delivery);
	 * 
	 * 
	 * if(StringUtils.isNotBlank(deliveryType) &&
	 * StringUtils.equalsIgnoreCase(deliveryType, Constants.DELIVERY_TYPE_FINAL)) {
	 *
	 * BigDecimal actualPayAmount = BigDecimal.ZERO;
	 *
	 * BigDecimal alreadyPaidAmount = BigDecimal.ZERO;
	 *
	 * actualPayAmount = order.getUnitPrice().multiply(new
	 * BigDecimal(order.getDeliveredQty()));
	 *
	 * alreadyPaidAmount =
	 * order.getInitialReleaseAmount().add(order.getIntermediateReleaseAmount());
	 *
	 * if(actualPayAmount.compareTo(alreadyPaidAmount) == Constants.GREATER) {
	 * order.setOrderStatus(Constants.ORDER_STATUS_UNIFORM_DELIVERED); } else
	 * if(actualPayAmount.compareTo(alreadyPaidAmount) == Constants.SMALLER) {
	 * order.setOrderStatus(Constants.ORDER_STATUS_UNIFORM_DELIVERED_QTY_SHORT); }
	 * else if(actualPayAmount.compareTo(alreadyPaidAmount) == Constants.EQUAL) {
	 * order.setOrderStatus(Constants.ORDER_STATUS_UNIFORM_DELIVERED_QTY_OK); }
	 *
	 * response.setOrderStatus(order.getOrderStatus().toString()); }
	 * 
	 * deliveryMap.put("orderStatusStr",
	 * CommonData.getInstance().mstOrderStatus.get(order.getOrderStatus()));
	 * response.setDeliveryData(deliveryMap);
	 * 
	 * order.setReadyToDeliveryDate(new Date());
	 * order.setReadyToDeliveredBy(userProfileBean.getUser().getId());
	 * order.setReadyToDeliveredByName(userProfileBean.getUser().getName());
	 * order.setReadyToDeliveredByMobile(userProfileBean.getUser().getMobileNo());
	 * 
	 * order.setModifiedBy(userProfileBean.getUser().getUsername());
	 * order.setModifiedDate(new Date()); schoolUniformOrderRepository.save(order);
	 * } else { response.setStatusCode("208"); response.setStatusDesc( // "Invalid
	 * Order Status. Delivery can happen only for those orders for which // initial
	 * payment is successful.");
	 * "Invalid Order Status. Delivery can happen only for those orders for which payment order issued for Advance Payment."
	 * ); return response; } } else { response.setStatusCode("201");
	 * response.setStatusDesc("Order ID is invalid"); return response; }
	 * 
	 * } catch (Exception e) { logger.error(
	 * "Exception Occured while fetching SRLM SHGs Information inside updateUniformOrder method "
	 * + e); response.setStatusCode("205");
	 * response.setStatusDesc("Other Reason Failure"); return response; }
	 * 
	 * response.setStatusCode("200");
	 * response.setStatusDesc("Uniform Delivery Details Updated Successfully !!!!");
	 * return response; }
	 */
	/*
	 * @Override public ResponseBean updateUniformOrder(Map<String, String>
	 * requestMap, ProfileBean userProfileBean) {
	 * 
	 * logger.info("Inside updateUniformOrder Method>>>>");
	 * 
	 * ResponseBean response = new ResponseBean();
	 * 
	 * Map<String, String> deliveryMap = new HashMap<String, String>();
	 * 
	 * String orderId = requestMap.get("orderId"); response.setOrderId(orderId);
	 * String deliveredQty = requestMap.get("deliveredQty"); String rejectQty =
	 * requestMap.get("rejectQty"); String deliveryType =
	 * requestMap.get("deliveryType"); try {
	 * 
	 * SchoolUniformOrder order =
	 * schoolUniformOrderRepository.findByOrderId(orderId);
	 * 
	 * if (null != order && null != order.getId()) {
	 * 
	 * if (order.getOrderStatus() == Constants.ORDER_STATUS_PAYMENT_FILE_SIGNED) {
	 * 
	 * if (Long.valueOf(deliveredQty) < 0) { response.setStatusCode("211");
	 * response.setStatusDesc("Delivered Quantity Cannot Be Less Than Zero"); return
	 * response; }
	 * 
	 * if (Long.valueOf(rejectQty) < 0) { response.setStatusCode("212");
	 * response.setStatusDesc("Rejected Quantity Cannot Be Less Than Zero"); return
	 * response; }
	 * 
	 * Long totalOrderQty = order.getTotalOrderQty(); Long totalDeliveredOrderQty =
	 * order.getReadyToDeliveredQty(); Long totalRejectedOrderQty =
	 * order.getReadyToRejectedQty();
	 * 
	 * if (totalDeliveredOrderQty != null && Long.valueOf(deliveredQty) >
	 * totalDeliveredOrderQty) { response.setStatusCode("204"); //
	 * response.setStatusDesc("Delivered Quantity Cannot Be Greater than Total //
	 * Ordered Quantity"); response.setStatusDesc(
	 * "Delivered Quantity Cannot Be Greater than Total Ready to Delivered Quantity"
	 * ); return response; }
	 * 
	 * if (Long.valueOf(deliveredQty) > totalOrderQty) {
	 * response.setStatusCode("204"); // response.setStatusDesc("Delivered Quantity
	 * Cannot Be Greater than Total // Ordered Quantity"); response.
	 * setStatusDesc("Delivered Quantity Cannot Be Greater than Total Ordered Quantity"
	 * ); return response; }
	 * 
	 * if (totalRejectedOrderQty != null && Long.valueOf(rejectQty) >
	 * totalRejectedOrderQty) { response.setStatusCode("206");
	 * response.setStatusDesc(
	 * "Rejected Quantity Cannot Be Greater than Total Ready to Delivered Quantity"
	 * ); return response; }
	 * 
	 * if (Long.valueOf(rejectQty) > totalOrderQty) { response.setStatusCode("206");
	 * response.
	 * setStatusDesc("Rejected Quantity Cannot Be Greater than Total Ordered Quantity"
	 * ); return response; }
	 * 
	 * Long totalRcvQty = Long.valueOf(deliveredQty) + Long.valueOf(rejectQty);
	 * 
	 * if (Long.valueOf(totalRcvQty) < 0) { response.setStatusCode("213");
	 * response.setStatusDesc("Total Received Quantity Cannot Be Less Than Zero");
	 * return response; }
	 * 
	 * if (totalRcvQty > totalOrderQty) { response.setStatusCode("207");
	 * response.setStatusDesc(
	 * "Sum Of Delivered Quantity and Rejected Quantity Cannot Be Greater than Total Ordered Quantity"
	 * ); return response; }
	 * 
	 * if (StringUtils.isNotBlank(deliveryType) &&
	 * StringUtils.equalsIgnoreCase(deliveryType, Constants.DELIVERY_TYPE_FINAL)) {
	 * response.setStatusCode("210"); response.
	 * setStatusDesc("Invalid delivery type. Delivery type can only be partial");
	 * return response; }
	 * 
	 * //
	 * if(Long.valueOf(deliveredQty)+Long.valueOf(rejectQty)+order.getDeliveredQty()
	 * // > order.getTotalOrderQty()) {
	 * 
	 * if (Long.valueOf(deliveredQty) + Long.valueOf(rejectQty) >
	 * order.getTotalOrderQty()) { response.setStatusCode("209");
	 * response.setStatusDesc(
	 * "Sum Of all previous Delivered Quantity till date and current delivery quantity and Rejected Quantity Cannot Be Greater than Total Ordered Quantity"
	 * ); return response; } else if (Long.valueOf(deliveredQty) ==
	 * order.getTotalOrderQty()) { deliveryType = Constants.DELIVERY_TYPE_FINAL; }
	 * 
	 * PartialOrderDelivery delivery = new PartialOrderDelivery(); if
	 * (StringUtils.isNotBlank(order.getOrderId())) {
	 * delivery.setOrderId(order.getOrderId()); }
	 * 
	 * if (NumberUtils.isNumber(deliveredQty)) {
	 * delivery.setDeliveredQty(Long.valueOf(deliveredQty)); //
	 * order.setDeliveredQty(order.getDeliveredQty()+Long.valueOf(deliveredQty));
	 * order.setDeliveredQty(Long.valueOf(deliveredQty));
	 * deliveryMap.put("deliveredQty", order.getDeliveredQty().toString()); }
	 * 
	 * if (NumberUtils.isNumber(rejectQty)) {
	 * delivery.setRejectedQty(Long.valueOf(rejectQty));
	 * order.setRejectedQty(Long.valueOf(rejectQty)); deliveryMap.put("rejectQty",
	 * rejectQty); }
	 * 
	 * if (StringUtils.isNotBlank(deliveryType)) {
	 * delivery.setDeliveryType(deliveryType); }
	 * 
	 * delivery.setDeliveredBy(userProfileBean.getUser().getId());
	 * delivery.setDeliveredByName(userProfileBean.getUser().getName());
	 * delivery.setDeliveredByMobile(userProfileBean.getUser().getMobileNo());
	 * 
	 * delivery.setCreatedBy(userProfileBean.getUser().getName());
	 * delivery.setCreatedDate(new Date());
	 * 
	 * partialOrderDeliveryRepository.save(delivery);
	 * 
	 * if (StringUtils.isNotBlank(deliveryType) &&
	 * StringUtils.equalsIgnoreCase(deliveryType, Constants.DELIVERY_TYPE_FINAL)) {
	 * 
	 * BigDecimal actualPayAmount = BigDecimal.ZERO;
	 * 
	 * BigDecimal alreadyPaidAmount = BigDecimal.ZERO;
	 * 
	 * actualPayAmount = order.getUnitPrice().multiply(new
	 * BigDecimal(order.getDeliveredQty()));
	 * 
	 * alreadyPaidAmount =
	 * order.getInitialReleaseAmount().add(order.getIntermediateReleaseAmount());
	 * 
	 * if (actualPayAmount.compareTo(alreadyPaidAmount) == Constants.GREATER) { //
	 * order.setOrderStatus(Constants.ORDER_STATUS_UNIFORM_DELIVERED); //
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS } else if
	 * (actualPayAmount.compareTo(alreadyPaidAmount) == Constants.SMALLER) {
	 * order.setOrderStatus(Constants.ORDER_STATUS_UNIFORM_DELIVERED_QTY_SHORT); }
	 * else if (actualPayAmount.compareTo(alreadyPaidAmount) == Constants.EQUAL) {
	 * order.setOrderStatus(Constants.ORDER_STATUS_UNIFORM_DELIVERED_QTY_OK); }
	 * 
	 * response.setOrderStatus(order.getOrderStatus().toString()); }
	 * deliveryMap.put("orderStatusStr",
	 * CommonData.getInstance().mstOrderStatus.get(order.getOrderStatus()));
	 * response.setDeliveryData(deliveryMap);
	 * 
	 * order.setDeliveryDate(new Date());
	 * order.setDeliveredBy(userProfileBean.getUser().getId());
	 * order.setDeliveredByName(userProfileBean.getUser().getName());
	 * order.setDeliveredByMobile(userProfileBean.getUser().getMobileNo());
	 * 
	 * order.setModifiedBy(userProfileBean.getUser().getUsername());
	 * order.setModifiedDate(new Date()); schoolUniformOrderRepository.save(order);
	 * } else { response.setStatusCode("208"); response.setStatusDesc( // "Invalid
	 * Order Status. Delivery can happen only for those orders for which // initial
	 * payment is successful.");
	 * "Invalid Order Status. Delivery can happen only for those orders for which payment order issued for Advance Payment."
	 * ); return response; } } else { response.setStatusCode("201");
	 * response.setStatusDesc("Order ID is invalid"); return response; }
	 * 
	 * } catch (Exception e) { logger.error(
	 * "Exception Occured while fetching SRLM SHGs Information inside updateUniformOrder method "
	 * + e); response.setStatusCode("205");
	 * response.setStatusDesc("Other Reason Failure"); return response; }
	 * 
	 * response.setStatusCode("200");
	 * response.setStatusDesc("Uniform Delivery Submitted Successfully !!!!");
	 * return response; }
	 */
	/*
	 * @Override public SchoolUniformOrderBean fetchOrderDetailsById(ProfileBean
	 * userProfileBean, String orderId) {
	 * 
	 * SchoolUniformOrderBean orderBean = new SchoolUniformOrderBean();
	 * 
	 * if (StringUtils.isNotBlank(orderId)) {
	 * 
	 * SchoolUniformOrder order =
	 * schoolUniformOrderRepository.findByOrderId(orderId); String
	 * isPermissionToMarkAsDelivered = "N"; String isPermissionToMarkDeliveredQtyBRC
	 * = "N"; if (null != order && null != order.getId()) { orderBean =
	 * convertService.convertSchoolUniformOrderEntityToBean(order);
	 * 
	 * if (userProfileBean != null && userProfileBean.getOffice() != null) {
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId()); if
	 * (userProfileBean != null && (orderBean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) { isPermissionToMarkAsDelivered = "Y"; }
	 * 
	 * } if (userProfileBean != null && userProfileBean.getOffice() != null) {
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId()); if
	 * (userProfileBean != null && (orderBean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_LOCALBODY)) { isPermissionToMarkDeliveredQtyBRC =
	 * "Y"; } }
	 * orderBean.setIsPermissionToMarkAsDelivered(isPermissionToMarkAsDelivered);
	 * 
	 * Map<String, String> requestMap = new HashMap<String, String>();
	 * requestMap.put("schCode", orderBean.getSchCode() + "");
	 * requestMap.put("sessionId", (orderBean.getSessionId() != null &&
	 * orderBean.getSessionId() > 0) ? orderBean.getSessionId() + "" :
	 * schoolMasterService.fetchDefaultSessionId());
	 * 
	 * orderBean.setSchoolMasterBean(
	 * schoolMasterService.getSchoolInformationBySchoolCode(userProfileBean,
	 * requestMap));
	 * 
	 * if (orderBean != null &&
	 * orderBean.getSubDepartmentBean().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
	 * orderBean.setBucketSrlnShgBean(sHGService.getSrlmSHGBeanWithOutMember(
	 * orderBean.getShgGroupCode()));
	 * orderBean.setMobileNumber(orderBean.getBucketSrlnShgBean().getNewMobileNo());
	 * orderBean.setIsUrban(Constants.LONG_ZERO);
	 * 
	 * } else if (orderBean != null &&
	 * orderBean.getSubDepartmentBean().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
	 * orderBean.setBucketSulnShgBean(sHGService.getSulmSHGBeanWithOutMember(
	 * orderBean.getShgGroupCode()));
	 * orderBean.setMobileNumber(orderBean.getBucketSulnShgBean().getNewMobileNo());
	 * orderBean.setIsUrban(Constants.LONG_ONE); } else if (orderBean != null &&
	 * orderBean.getSubDepartmentBean().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
	 * orderBean.setBucketWCDShgBean(sHGService.getWCDSHGBeanWithOutMember(orderBean
	 * .getShgGroupCode()));
	 * orderBean.setMobileNumber(orderBean.getBucketWCDShgBean().getNewShgContactNo(
	 * )); orderBean.setIsUrban(Constants.LONG_ZERO); }
	 * orderBean.setIsUrban(order.getIsUrban());
	 * orderBean.setSchoolOrderClassDetailBean(
	 * fetchSchoolOrderClassDetailBeanListByIdOrderId(orderId));
	 * orderBean.setSchoolOrderSizeDetailBean(
	 * fetchSchoolOrderSizeDetailBeanListByOrderId(orderId)); //
	 * if(order.getEducationblockDemographyId()!=null) { // List<SchoolUniformColor>
	 * sc= schoolUniformColorRepository.findByEducationBlockDemographyId(order.
	 * getEducationblockDemographyId()); // List<SchoolUniformColorBean> list = new
	 * ArrayList<SchoolUniformColorBean>(); // if(sc!=null) { // for
	 * (SchoolUniformColor SchoolUniformColor : sc) { // SchoolUniformColorBean
	 * bean=convertService.convertUniformColorBeanEntityToBean(SchoolUniformColor);
	 * // // list.add(bean); // } // orderBean.setListUniformColor(list); // // } //
	 * // } }
	 * 
	 * }
	 * 
	 * return orderBean; }
	 */

	/*
	 * @Override public SchoolUniformOrderBean
	 * fetchOrderDetailsDraftById(ProfileBean userProfileBean, String orderId) {
	 * 
	 * SchoolUniformOrderBean orderBean = new SchoolUniformOrderBean();
	 * 
	 * if (StringUtils.isNotBlank(orderId)) {
	 * 
	 * SchoolUniformOrderDraft order =
	 * schoolUniformOrderDraftRepository.findByOrderId(orderId); String
	 * isPermissionToMarkAsDelivered = "N"; if (null != order && null !=
	 * order.getId()) { // orderBean =
	 * convertService.convertSchoolUniformOrderEntityToBean(order); orderBean =
	 * convertService.convertSchoolUniformOrderDraftEntityToBean(order);
	 * 
	 * if (userProfileBean != null && userProfileBean.getOffice() != null) {
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId()); if
	 * (userProfileBean != null && (orderBean.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) &&
	 * (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&
	 * ((parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_DISTRICT) ||
	 * (parentDemography.getDemographyTypeBean() .getDemograpgyTypeId() ==
	 * Constants.DEMOGRAPHY_TYPEID_BLOCK))) { isPermissionToMarkAsDelivered = "Y"; }
	 * } orderBean.setIsPermissionToMarkAsDelivered(isPermissionToMarkAsDelivered);
	 * 
	 * Map<String, String> requestMap = new HashMap<String, String>();
	 * requestMap.put("schCode", orderBean.getSchCode() + "");
	 * requestMap.put("sessionId", (orderBean.getSessionId() != null &&
	 * orderBean.getSessionId() > 0) ? orderBean.getSessionId() + "" :
	 * schoolMasterService.fetchDefaultSessionId());
	 * 
	 * orderBean.setSchoolMasterBean(
	 * schoolMasterService.getSchoolInformationBySchoolCode(userProfileBean,
	 * requestMap));
	 * 
	 * if (orderBean != null &&
	 * orderBean.getSubDepartmentBean().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
	 * orderBean.setBucketSrlnShgBean(sHGService.getSrlmSHGBeanWithOutMember(
	 * orderBean.getShgGroupCode()));
	 * orderBean.setMobileNumber(orderBean.getBucketSrlnShgBean().getNewMobileNo());
	 * orderBean.setIsUrban(Constants.LONG_ZERO);
	 * 
	 * } else if (orderBean != null &&
	 * orderBean.getSubDepartmentBean().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
	 * orderBean.setBucketSulnShgBean(sHGService.getSulmSHGBeanWithOutMember(
	 * orderBean.getShgGroupCode()));
	 * orderBean.setMobileNumber(orderBean.getBucketSulnShgBean().getNewMobileNo());
	 * orderBean.setIsUrban(Constants.LONG_ONE); } else if (orderBean != null &&
	 * orderBean.getSubDepartmentBean().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
	 * orderBean.setBucketWCDShgBean(sHGService.getWCDSHGBeanWithOutMember(orderBean
	 * .getShgGroupCode()));
	 * orderBean.setMobileNumber(orderBean.getBucketWCDShgBean().getNewShgContactNo(
	 * )); orderBean.setIsUrban(Constants.LONG_ZERO); }
	 * orderBean.setIsUrban(order.getIsUrban());
	 * orderBean.setSchoolOrderClassDetailBean(
	 * fetchSchoolOrderClassDetailDraftBeanListByIdOrderId(orderId));
	 * orderBean.setSchoolOrderSizeDetailBean(
	 * fetchSchoolOrderSizeDetailDraftBeanListByOrderId(orderId)); //
	 * if(order.getEducationblockDemographyId()!=null) { // List<SchoolUniformColor>
	 * sc= schoolUniformColorRepository.findByEducationBlockDemographyId(order.
	 * getEducationblockDemographyId()); // List<SchoolUniformColorBean> list = new
	 * ArrayList<SchoolUniformColorBean>(); // if(sc!=null) { // for
	 * (SchoolUniformColor SchoolUniformColor : sc) { // SchoolUniformColorBean
	 * bean=convertService.convertUniformColorBeanEntityToBean(SchoolUniformColor);
	 * // // list.add(bean); // } // orderBean.setListUniformColor(list); // // } //
	 * // } }
	 * 
	 * }
	 * 
	 * return orderBean; }
	 */
	/*
	 * @Override public List<SchoolOrderClassDetailBean>
	 * fetchSchoolOrderClassDetailBeanListByIdOrderId(String orderId) {
	 * 
	 * List<SchoolOrderClassDetailBean> beanList = new ArrayList<>(); try {
	 * List<SchoolOrderClassDetail> entityList =
	 * schoolOrderClassDetailRepository.findByOrderId(orderId); for
	 * (SchoolOrderClassDetail orderClass : entityList) { SchoolOrderClassDetailBean
	 * bean = convertService.convertSchoolOrderClassDetailEntityToBean(orderClass);
	 * beanList.add(bean); } } catch (Exception e) { e.printStackTrace(); } return
	 * beanList; }
	 */

	/*
	 * @Override public List<SchoolOrderClassDetailBean>
	 * fetchSchoolOrderClassDetailDraftBeanListByIdOrderId(String orderId) {
	 * 
	 * List<SchoolOrderClassDetailBean> beanList = new ArrayList<>(); try {
	 * List<SchoolOrderClassDetailDraft> entityList =
	 * schoolOrderClassDetailDraftRepository.findByOrderId(orderId); for
	 * (SchoolOrderClassDetailDraft orderClass : entityList) {
	 * SchoolOrderClassDetailBean bean = convertService
	 * .convertSchoolOrderClassDetailDraftEntityToBean(orderClass);
	 * beanList.add(bean); } } catch (Exception e) { e.printStackTrace(); } return
	 * beanList; }
	 */

	/*
	 * @Override public List<SchoolUniformOrderBean> findOrdersByMobile(String
	 * mobile) {
	 * 
	 * List<SchoolUniformOrderBean> orderList = new
	 * ArrayList<SchoolUniformOrderBean>(); List<SchoolUniformOrder> orders =
	 * schoolUniformOrderRepository.findByMobileNo(mobile);
	 * 
	 * for (SchoolUniformOrder order : orders) {
	 * orderList.add(convertService.convertSchoolUniformOrderEntityToBean(order)); }
	 * 
	 * return orderList; }
	 */
	/*
	 * @Override public List<SchoolOrderSizeDetailBean>
	 * fetchSchoolOrderSizeDetailBeanListByOrderId(String orderId) {
	 * 
	 * List<SchoolOrderSizeDetailBean> beanList = new ArrayList<>(); try {
	 * List<SchoolOrderSizeDetail> entityList =
	 * schoolOrderSizeDetailRepository.findByOrderId(orderId); for
	 * (SchoolOrderSizeDetail orderSize : entityList) { SchoolOrderSizeDetailBean
	 * bean = convertService.convertSchoolOrderSizeDetailEntityToBean(orderSize);
	 * beanList.add(bean); } } catch (Exception e) { e.printStackTrace(); } return
	 * beanList; }
	 */

	/*
	 * @Override public List<SchoolOrderSizeDetailBean>
	 * fetchSchoolOrderSizeDetailDraftBeanListByOrderId(String orderId) {
	 * 
	 * List<SchoolOrderSizeDetailBean> beanList = new ArrayList<>(); try {
	 * List<SchoolOrderSizeDetailDraft> entityList =
	 * schoolOrderSizeDetailDraftRepository.findByOrderId(orderId); for
	 * (SchoolOrderSizeDetailDraft orderSize : entityList) {
	 * SchoolOrderSizeDetailBean bean = convertService
	 * .convertSchoolOrderSizeDetailDraftEntityToBean(orderSize);
	 * beanList.add(bean); } } catch (Exception e) { e.printStackTrace(); } return
	 * beanList; }
	 */
	public String getUniformOrderDeliveryUrl() {
		return uniformOrderDeliveryUrl;
	}

	public void setUniformOrderDeliveryUrl(String uniformOrderDeliveryUrl) {
		this.uniformOrderDeliveryUrl = uniformOrderDeliveryUrl;
	}

	/*
	 * @Override public List<SchoolUniformOrderBean>
	 * orderInitialPaymentNotification() {
	 * 
	 * try { String updateSql =
	 * "UPDATE tbl_school_uniform_order SET adv_pmt_sms_sent=0 WHERE adv_pmt_sms_sent IS NULL "
	 * ; boolean isUpdate =
	 * dashBordReportDAO.updateDashBoardMatrixReport(updateSql);
	 * 
	 * // State state = stateRepository.findOne(stateId); List<SchoolUniformOrder>
	 * list = schoolUniformOrderRepository
	 * .findByOrderStatusAndAdvPmtSmsSent(Constants.ORDER_STATUS_WORK_ORDER_PLACED,
	 * 0l);
	 * 
	 * // List<SchoolUniformOrderBean> beanList = new ArrayList<>();
	 * 
	 * for (SchoolUniformOrder bill : list) {
	 * 
	 * ProfileBean userProfileBean = null; SchoolUniformOrderBean order =
	 * fetchOrderDetailsById(userProfileBean, bill.getOrderId());
	 * 
	 * String linkOrderSMS = getUniformOrderDeliveryUrl() + "" +
	 * Cypher.encryptor(order.getOrderId()) + "?lang=hi";
	 * 
	 * String ShgGroupCode = null; String ShgGroupMobileNo = null;
	 * 
	 * if (order.getSubDepartmentBean().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) { ShgGroupCode =
	 * order.getBucketSulnShgBean().getShgGroupCode(); ShgGroupMobileNo =
	 * order.getBucketSulnShgBean().getNewMobileNo(); } else if
	 * (order.getSubDepartmentBean().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) { ShgGroupCode =
	 * order.getBucketSrlnShgBean().getShgGroupCode(); ShgGroupMobileNo =
	 * order.getBucketSrlnShgBean().getNewMobileNo();
	 * 
	 * } else if (order.getSubDepartmentBean().getSubDepartmentCode()
	 * .equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) { ShgGroupCode =
	 * order.getBucketWCDShgBean().getShgGroupCode(); ShgGroupMobileNo =
	 * order.getBucketWCDShgBean().getNewShgContactNo();
	 * 
	 * }
	 * 
	 * notificationService.sendOrderInitialPaymentSms(ShgGroupMobileNo,
	 * linkOrderSMS, ShgGroupCode, order.getOrderId(), order.getOrderDateStr(),
	 * order.getSchoolName(), order.getSchCode(),
	 * order.getSchoolMasterBean().getJskName(), order.getTotalOrderQty(),
	 * order.getSchoolMasterBean().getAuthorizedMobile(),
	 * order.getSchoolMasterBean().getLocation().getEducationBlock().
	 * getDemoGraphyNameEnglish(), order);
	 * 
	 * 
	 * SchoolMaster SM= schoolMasterRepository.findBySchCode(bill.getSchCode());
	 * //String jskName=SM.getJskName(); String
	 * schoolAuthMobNo=SM.getAuthorizedMobile();
	 *
	 * if (bill.getSubDepartmentId()==3) { SulmSHG sulm
	 * =sulmShgRepository.findByShgGroupCode(bill.getShgGroupCode()); String
	 * MobileNumberSms=sulm.getNewShgContactNo(); Demography
	 * demo=demographyRepository.findBydemoGraphyId(bill.getLocalbodyDemographyId())
	 * ; String location = demo.getDemoGraphyNameEnglish(); // String linkOrderSMS =
	 * getUniformOrderDeliveryUrl() +""+
	 * Cypher.encryptor(bill.getOrderId())+"?lang=hi";
	 * notificationService.sendOrderInitialPaymentSms(MobileNumberSms,linkOrderSMS,
	 * bill.getShgGroupCode(),bill.getOrderId(),
	 * SUPUtil.convertDateToString(bill.getOrderDate()),bill.getSchoolName(),bill.
	 * getSchCode(),jskName,bill.getTotalOrderQty(),schoolAuthMobNo,location);
	 * logger.debug(MobileNumberSms,linkOrderSMS,
	 * bill.getShgGroupCode(),bill.getOrderId(),
	 * SUPUtil.convertDateToString(bill.getOrderDate()),bill.getSchoolName(),bill.
	 * getSchCode(),jskName,bill.getTotalOrderQty(),schoolAuthMobNo,location);
	 *
	 *
	 *
	 * } if (bill.getSubDepartmentId()==2) { SrlmSHG srlm
	 * =srlmShgRepository.findByShgGroupCode(bill.getShgGroupCode()); String
	 * MobileNumberSms=srlm.getNewMobileNo(); Demography
	 * demo=demographyRepository.findBydemoGraphyId(bill.getBlockDemographyId());
	 * String location = demo.getDemoGraphyNameEnglish(); String linkOrderSMS =
	 * getUniformOrderDeliveryUrl() +""+
	 * Cypher.encryptor(bill.getOrderId())+"?lang=hi";
	 * notificationService.sendOrderInitialPaymentSms(MobileNumberSms,linkOrderSMS,
	 * bill.getShgGroupCode(),bill.getOrderId(),
	 * SUPUtil.convertDateToString(bill.getOrderDate()),bill.getSchoolName(),bill.
	 * getSchCode(),jskName,bill.getTotalOrderQty(),schoolAuthMobNo,location);
	 * logger.debug(MobileNumberSms,linkOrderSMS,
	 * bill.getShgGroupCode(),bill.getOrderId(),
	 * SUPUtil.convertDateToString(bill.getOrderDate()),bill.getSchoolName(),bill.
	 * getSchCode(),jskName,bill.getTotalOrderQty(),schoolAuthMobNo,location); } if
	 * (bill.getSubDepartmentId()==4) { WcdSHG wcd
	 * =wcdShgRepository.findByShgGroupCode(bill.getShgGroupCode()); String
	 * MobileNumberSms=wcd.getNewShgContactNo(); Demography
	 * demo=demographyRepository.findBydemoGraphyId(bill.getBlockDemographyId());
	 * String location = demo.getDemoGraphyNameEnglish(); String linkOrderSMS =
	 * getUniformOrderDeliveryUrl() +""+
	 * Cypher.encryptor(bill.getOrderId())+"?lang=hi";
	 * notificationService.sendOrderInitialPaymentSms(MobileNumberSms,linkOrderSMS,
	 * bill.getShgGroupCode(),bill.getOrderId(),
	 * SUPUtil.convertDateToString(bill.getOrderDate()),bill.getSchoolName(),bill.
	 * getSchCode(),jskName,bill.getTotalOrderQty(),schoolAuthMobNo,location);
	 * logger.debug(MobileNumberSms,linkOrderSMS,
	 * bill.getShgGroupCode(),bill.getOrderId(),
	 * SUPUtil.convertDateToString(bill.getOrderDate()),bill.getSchoolName(),bill.
	 * getSchCode(),jskName,bill.getTotalOrderQty(),schoolAuthMobNo,location); }
	 * 
	 * bill.setAdvPmtSmsSent(1l); schoolUniformOrderRepository.save(bill);
	 * 
	 * } return null; } catch (Exception e) { logger.error("An exception occurred.",
	 * e); return null; } }
	 */

	/*
	 * @Override public List<SbiFileDetailBean> getFileDetailsByOrderId(String
	 * orderId) { List<SbiFileDetailBean> beanList = new ArrayList<>();
	 * 
	 * List<SbiFileDetails> sbiFileDetails =
	 * sbiFileDetailsRepository.findSbiFileDetailsByOrderId(orderId); long index =
	 * 0; for (SbiFileDetails row : sbiFileDetails) { SbiFileDetailBean bean =
	 * convertService.convertSbiFileDetailsBeanEntityToBean(row);
	 * bean.setIndex(index); beanList.add(bean); } return beanList; }
	 */
	/*
	 * @Override public List<SchoolUniformOrderBean> fetchOrdersBySchoolCode(Long
	 * schCode, Long sessionId) { List<SchoolUniformOrder> entityList = new
	 * ArrayList<SchoolUniformOrder>();
	 * 
	 * List<SchoolUniformOrderBean> beanList = new
	 * ArrayList<SchoolUniformOrderBean>();
	 * 
	 * try { if (null != schCode) {
	 * 
	 * entityList = schoolUniformOrderRepository.findBySchCodeAndSessionId(schCode,
	 * sessionId);
	 * 
	 * if (null != entityList && entityList.size() > 0) {
	 * 
	 * for (SchoolUniformOrder order : entityList) { if (null != order && null !=
	 * order.getId()) {
	 * beanList.add(convertService.convertSchoolUniformOrderEntityToBean(order)); }
	 * } } } return beanList; } catch (Exception e) { return null; } }
	 */
	/*
	 * @Override
	 * 
	 * @Transactional(rollbackOn = Exception.class) public String
	 * retryFailedPayment(Map<String, String> requestMap, ProfileBean
	 * userProfileBean) {
	 * 
	 * String orderId = requestMap.get("orderId"); try { if
	 * (StringUtils.isNotBlank(orderId)) {
	 * 
	 * SchoolUniformOrder order =
	 * schoolUniformOrderRepository.findByOrderId(orderId); if (null != order &&
	 * null != order.getId()) { if
	 * (order.getOrderStatus().equals(Constants.ORDER_STATUS_INITIAL_PAYMENT_FAILED)
	 * ) { order.setOrderStatus(Constants.ORDER_STATUS_WORK_ORDER_PLACED); } else if
	 * (order.getOrderStatus().equals(Constants.ORDER_STATUS_FINAL_PAYMENT_FAILED))
	 * { order.setOrderStatus(Constants.ORDER_STATUS_UNIFORM_DELIVERED); } else if
	 * (order.getIntermediatePaymentStatus().equals(Constants.
	 * INTERMEDIATE_PAYMENT_FAILED) || order.getIntermediatePaymentStatus()
	 * .equals(Constants.INTERMEDIATE_PAYMENT_ACKNOWLEDGEMENT_FAILURE)) {
	 * order.setIntermediatePaymentStatus(Constants.
	 * INTERMEDIATE_PAYMENT_NOT_INITIATED); } else { throw new RuntimeException(
	 * "Invalid order status, your request to retry failed payment can not be processed."
	 * ); }
	 * 
	 * schoolUniformOrderRepository.save(order); } }
	 * 
	 * } catch (Exception e) { logger.
	 * error("Exception Occured while fetching SRLM SHGs Information inisde updateSHG method :::: "
	 * + e); return Constants.DEFAULT_ERROR_RESPONSE; } return null; }
	 */
	/*
	 * @Override public List<PartialOrderDeliveryBean>
	 * fetchPartialDeliveryDataByOrderId(String orderId) {
	 * List<PartialOrderDeliveryBean> beanList = new
	 * ArrayList<PartialOrderDeliveryBean>(); try { if
	 * (StringUtils.isNotBlank(orderId)) { List<PartialOrderDelivery> entityList =
	 * partialOrderDeliveryRepository.findByOrderId(orderId); if (null != entityList
	 * && entityList.size() > 0) { int index = 0; for (PartialOrderDelivery
	 * partialOrder : entityList) { PartialOrderDeliveryBean partialOrderBean =
	 * convertService .convertPartialOrderDeliveryEntityToBean(partialOrder);
	 * partialOrderBean.setIndex(index++);
	 * beanList.add(convertService.convertPartialOrderDeliveryEntityToBean(
	 * partialOrder)); } } } } catch (Exception e) { logger.error(e.getMessage()); }
	 * return beanList; }
	 */
	/*
	 * @Override public List<PartialOrderReadyToDeliveryBean>
	 * fetchPartialReadyToDeliveryDataByOrderId(String orderId) {
	 * List<PartialOrderReadyToDeliveryBean> beanList = new
	 * ArrayList<PartialOrderReadyToDeliveryBean>(); try { if
	 * (StringUtils.isNotBlank(orderId)) { List<PartialOrderReadyToDelivery>
	 * entityList = partialOrderReadyToDeliveryRepository .findByOrderId(orderId);
	 * if (null != entityList && entityList.size() > 0) { int index = 0; for
	 * (PartialOrderReadyToDelivery partialOrder : entityList) {
	 * PartialOrderReadyToDeliveryBean partialOrderBean = convertService
	 * .convertPartialOrderReadyToDeliveryEntityToBean(partialOrder);
	 * partialOrderBean.setIndex(index++); beanList.add(partialOrderBean); } } } }
	 * catch (Exception e) { logger.error(e.getMessage()); } return beanList; }
	 */

	/*
	 * @Override public List<String> getOrderIdForDescription(ProfileBean
	 * userProfileBean, String query) { Long blockId =
	 * userProfileBean.getOffice().getDemography().getDemoGraphyId(); Long subDeptId
	 * = userProfileBean.getOffice().getSubDepartmentId(); return
	 * schoolUniformOrderRepository.findByOrderForAddDescription(query, blockId,
	 * subDeptId); }
	 */
	/*
	 * @Override
	 * 
	 * @Transactional(rollbackOn = Exception.class) public String
	 * addOrderDescription(OrderDescriptionBean bean, ProfileBean userProfileBean) {
	 * try {
	 * 
	 * OrderDescription orderDescription = new OrderDescription();
	 * 
	 * if (null != bean) {
	 * 
	 * SchoolUniformOrder schlUniOrder =
	 * schoolUniformOrderRepository.findByOrderIdAndBlockDemographyId(
	 * bean.getOrderId(),
	 * userProfileBean.getOffice().getDemography().getDemoGraphyId()); if
	 * (schlUniOrder == null) { return ("Order Id Not Found"); } else {
	 * orderDescription.setOrderId(bean.getOrderId()); } OrderDescription orderD =
	 * orderDescriptionRepository.findByOrderId(bean.getOrderId()); if (orderD !=
	 * null) { return "Description to this OrderId Already Exist";
	 * 
	 * } if (bean.getReport() != null) {
	 * 
	 * String fileName = SUPUtil.saveFileUnq(documentsPath + File.separator +
	 * reportPath, bean.getOrderId() + ".pdf", bean.getReport());
	 * orderDescription.setLabReport(fileName); }
	 * orderDescription.setAgencyName(bean.getAgencyName());
	 * orderDescription.setPerMtrShirtingCost(bean.getPerMtrShirtingCost());
	 * orderDescription.setPerMtrSuitingCost(bean.getPerMtrSuitingCost());
	 * orderDescription.setSuitingQuantity(bean.getSuitingQuantity());
	 * orderDescription.setShirtingQuantity(bean.getShirtingQuantity());
	 * orderDescription.setExtraMaterialCost(bean.getExtraMaterialCost()); }
	 * 
	 * orderDescriptionRepository.save(orderDescription); //
	 * raiseIndentHistoryRepository.save(RIH);
	 * 
	 * } catch (Exception e) { logger.error("An exception occurred.", e);
	 * 
	 * } return null; }
	 */
	/*
	 * @Override public OrderDescriptionBean fetchOrderDescriptionDetailsById(String
	 * id) { OrderDescriptionBean bean = new OrderDescriptionBean();
	 * OrderDescription orderDes = orderDescriptionRepository.findByOrderId(id);
	 * bean.setId(orderDes.getId()); bean.setOrderId(orderDes.getOrderId());
	 * bean.setAgencyName(orderDes.getAgencyName());
	 * bean.setExtraMaterialCost(orderDes.getExtraMaterialCost());
	 * bean.setPerMtrShirtingCost(orderDes.getPerMtrShirtingCost());
	 * bean.setPerMtrSuitingCost(orderDes.getPerMtrSuitingCost());
	 * bean.setShirtingQuantity(orderDes.getShirtingQuantity());
	 * bean.setSuitingQuantity(orderDes.getShirtingQuantity()); return bean; }
	 */
	/*
	 * @Override public String uniformDeliveryStatus(String orderId, MultipartFile
	 * file, ProfileBean userProfileBean) {
	 * 
	 * try { if (StringUtils.isNotBlank(orderId)) {
	 * 
	 * SchoolUniformOrder order =
	 * schoolUniformOrderRepository.findByOrderId(orderId); if (null != order &&
	 * null != order.getId()) { if
	 * ((order.getOrderStatus().equals(Constants.ORDER_STATUS_PAYMENT_FILE_SIGNED))
	 * ||
	 * (order.getOrderStatus().equals(Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS
	 * ))) { order.setOrderStatus(Constants.ORDER_STATUS_UNIFORM_DELIVERED);
	 * order.setDeliveredUpdateId(userProfileBean.getUser().getId());
	 * order.setDeliveredBy(Long.valueOf(1)); String fileName =
	 * documentDeliveredPath + "delivered_" + orderId + ".pdf"; BufferedOutputStream
	 * stream = new BufferedOutputStream( new FileOutputStream(new File(fileName)));
	 * stream.write(file.getBytes()); stream.close(); } else { throw new
	 * RuntimeException(
	 * "Invalid order status, your request to uniform delivery can not be processed."
	 * ); } schoolUniformOrderRepository.save(order); } }
	 * 
	 * } catch (Exception e) { logger.
	 * error("Exception Occured while fetching SRLM SHGs Information inisde updateSHG method :::: "
	 * + e); return Constants.DEFAULT_ERROR_RESPONSE; } return null; }
	 */

	/*
	 * @Override public String downloadDeliveredFile(String orderId) { String image
	 * = null; SchoolUniformOrder order =
	 * schoolUniformOrderRepository.findByOrderId(orderId); if (order != null) {
	 * image = documentDeliveredPath + "delivered_" + orderId + ".pdf"; } return
	 * image; }
	 */

	/*
	 * @Override
	 * 
	 * @Transactional(rollbackOn = Exception.class) public ResponseObject
	 * confirmOrderDraft(ResponseObject response, ProfileBean userProfileBean,
	 * BucketSchoolShgMapping myBucket) { try { if (myBucket != null) {
	 * 
	 * List<SchoolMasterBean> listSchool = myBucket.getBucketMappedSchoolMaster();
	 * BigDecimal tmpTotalOrderAmount = new BigDecimal(0); Long tmpTotalOrderQty =
	 * Constants.LONG_ZERO; String tmpShgGroupCode = null; OrderConfiguration
	 * orderConfigurationSrlm = orderConfigurationRepository
	 * .findBySubDepartmentId(userProfileBean.getOffice().getSubDepartment().
	 * getSubDepartmentId()); OrderConfiguration orderConfigurationSulm =
	 * orderConfigurationRepository
	 * .findBySubDepartmentId(userProfileBean.getOffice().getSubDepartment().
	 * getSubDepartmentId()); OrderConfiguration orderConfigurationWcd =
	 * orderConfigurationRepository
	 * .findBySubDepartmentId(userProfileBean.getOffice().getSubDepartment().
	 * getSubDepartmentId());
	 * 
	 * if (null != listSchool && listSchool.size() > 0) {
	 * 
	 * for (SchoolMasterBean school : listSchool) {
	 * 
	 * if (null != myBucket.getSessionId() &&
	 * !school.getSessionId().equals(myBucket.getSessionId())) {
	 * logger.error("Selected session does not matches with school selected.!!");
	 * response.
	 * setErrorMessage("Selected session does not matches with school selected.");
	 * return response; } else if (null == myBucket.getSessionId()) {
	 * logger.error("Please Select Session ID Before Placing Order!!");
	 * response.setErrorMessage("Please Select Session ID Before Placing Order.");
	 * return response; }
	 * 
	 * Long tmpboyCount = 0L; Long tmpgirlCount = 0L; Long tmpTotalCount = 0L;
	 * SchoolMaster schMaster =
	 * schoolMasterRepository.findBySchCode(school.getSchCode());
	 * SchoolSessionDetailConfig schSession = schoolSessionDetailConfigRepository
	 * .findBySchCodeAndSessionId(school.getSchCode(), myBucket.getSessionId()); if
	 * (null != schMaster && null != schMaster.getSchoolId()) { if
	 * (StringUtils.isNotBlank(schSession.getOrderPlacedStatus())) { if
	 * (StringUtils.equalsIgnoreCase(schSession.getOrderPlacedStatus(),
	 * Constants.Y)) {
	 * logger.error("Order for selected school is already placed!!"); //
	 * response.setErrorMessage("Another order for School //
	 * "+schMaster.getSchoolName()+" (School Code : "+schMaster.getSchCode()+") is
	 * // already placed. Kindly remove this school from bucket before placing the
	 * // order.");
	 * response.setErrorMessage("Order already placed for School (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() +
	 * ". Kindly delete this school before placing the order."); return response; }
	 * 
	 * if (schSession.getSchoolDataFinalized() == 0) {
	 * logger.error("School Data Is Not Finalized!!"); response.
	 * setErrorMessage("School Data Is Not Finalized for School (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() +
	 * ". Kindly delete this school before placing the order."); return response; }
	 * 
	 * List<SchoolClassDetails> classDtlList = schoolClassDetailsRepository
	 * .findBySchoolCodeAndSessionId(schMaster.getSchCode(),
	 * myBucket.getSessionId()); for (SchoolClassDetails class1 : classDtlList) {
	 * 
	 * if (!myBucket.getSessionId().equals(class1.getSessionId())) { logger.error(
	 * "Selected session does not matches with school classes selected!!");
	 * response.setErrorMessage(
	 * "Selected session does not matches with school classes selected."); return
	 * response; }
	 * 
	 * if (StringUtils.equalsIgnoreCase(class1.getOrderStatus2020(), Constants.Y)) {
	 * for (SchoolClassDetailsBean orderClass2 : school.getSchoolClassDetails()) {
	 * if (orderClass2.getClassId().equals(class1.getClassId())) {
	 * logger.error("Order for selected school Class is already placed!!");
	 * response.setErrorMessage(
	 * "Order already placed for School Class (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() + ", " +
	 * class1.getClassTypeId() +
	 * ". Kindly delete this school or uncheck this class before placing the order."
	 * ); throw new RuntimeException(
	 * "Order already placed for School Class (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() + ", " +
	 * class1.getClassTypeId() +
	 * ". Kindly delete this school or uncheck this class before placing the order."
	 * ); } } }
	 * 
	 * }
	 * 
	 * for (SchoolClassDetailsBean orderClass : school.getSchoolClassDetails()) {
	 * 
	 * if (!myBucket.getSessionId().equals(orderClass.getSessionId())) {
	 * logger.error(
	 * "Selected session does not matches with school classes selected!!");
	 * response.setErrorMessage(
	 * "Selected session does not matches with school classes selected."); return
	 * response; }
	 * 
	 * if (StringUtils.equalsIgnoreCase(orderClass.getOrderStatus2020(),
	 * Constants.Y)) {
	 * logger.error("Order for selected school Class is already placed!!");
	 * response.
	 * setErrorMessage("Order already placed for School Class (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() + ", " +
	 * orderClass.getDisplayClass() +
	 * ". Kindly delete this school or uncheck this class before placing the order."
	 * ); return response; }
	 * 
	 * if (StringUtils.equalsIgnoreCase(orderClass.getIsChecked(), Constants.Y)) {
	 * tmpboyCount += orderClass.getMaleCount(); tmpgirlCount +=
	 * orderClass.getFemaleCount(); } }
	 * 
	 * tmpTotalCount = tmpboyCount + tmpgirlCount;
	 * 
	 * if (tmpTotalCount < 0) { throw new
	 * RuntimeException("Total Student Count  for School  (School Code : " +
	 * schMaster.getSchCode() + ") " + schMaster.getSchoolName() +
	 * ". Kindly delete this school before placing the order."); }
	 * 
	 * tmpTotalOrderQty = tmpTotalOrderQty + 2 * (tmpboyCount + tmpgirlCount);
	 * tmpTotalOrderAmount =
	 * tmpTotalOrderAmount.add(SUPUtil.calculateTotalOrderAmount(
	 * Constants.UNIFORM_UNIT_PRICE, 2 * (tmpboyCount + tmpgirlCount))); } } } }
	 * 
	 * Check for SHG Total Order Placed Capacity BigDecimal allOrderTotalAmount =
	 * new BigDecimal(0);
	 * 
	 * BigDecimal minOrderLimit = new BigDecimal(0); BigDecimal maxOrderLimit = new
	 * BigDecimal(0); Long stichingCapacity = Constants.LONG_ZERO;
	 * 
	 * Map<String, String> orderCapacity = new HashMap<String, String>(); if
	 * (userProfileBean.getOffice() != null &&
	 * userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
	 * orderCapacity = sHGService.getWCDOrderDetailByGroupCode(
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentId(),
	 * myBucket.getBucketSrlnShgBean().getShgGroupCode(), myBucket.getSessionId());
	 * tmpShgGroupCode = myBucket.getBucketSrlnShgBean().getShgGroupCode();
	 * minOrderLimit = orderConfigurationSrlm.getMinOrderLimit(); maxOrderLimit =
	 * orderConfigurationSrlm.getMaxOrderLimit(); stichingCapacity =
	 * (myBucket.getBucketSrlnShgBean().getStichingCapacity() > 2500) ? 2500 :
	 * myBucket.getBucketSrlnShgBean().getStichingCapacity(); } else if
	 * (userProfileBean.getOffice() != null &&
	 * userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
	 * orderCapacity = sHGService.getWCDOrderDetailByGroupCode(
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentId(),
	 * myBucket.getBucketSulnShgBean().getShgGroupCode(), myBucket.getSessionId());
	 * tmpShgGroupCode = myBucket.getBucketSulnShgBean().getShgGroupCode();
	 * minOrderLimit = orderConfigurationSulm.getMinOrderLimit(); maxOrderLimit =
	 * orderConfigurationSulm.getMaxOrderLimit(); stichingCapacity =
	 * myBucket.getBucketSulnShgBean().getStichingCapacity(); } else if
	 * (userProfileBean.getOffice() != null &&
	 * userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
	 * orderCapacity = sHGService.getWCDOrderDetailByGroupCode(
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentId(),
	 * myBucket.getBucketWcdShgBean().getShgGroupCode(), myBucket.getSessionId());
	 * tmpShgGroupCode = myBucket.getBucketWcdShgBean().getShgGroupCode();
	 * minOrderLimit = orderConfigurationWcd.getMinOrderLimit(); maxOrderLimit =
	 * orderConfigurationWcd.getMaxOrderLimit(); stichingCapacity =
	 * myBucket.getBucketWcdShgBean().getStichingCapacity(); }
	 * 
	 * Long oldTotalOrderQty = Long.valueOf(orderCapacity.get("TotalOrderQty"));
	 * tmpTotalOrderQty = tmpTotalOrderQty + oldTotalOrderQty; if (stichingCapacity
	 * < tmpTotalOrderQty) { response.
	 * setErrorMessage("Total order quantity cannot exceed stiching capacity(" +
	 * stichingCapacity + ") for selected SHG Group : " + tmpShgGroupCode); return
	 * response; }
	 * 
	 * allOrderTotalAmount = new BigDecimal(orderCapacity.get("TotalOrderAmount"));
	 * BigDecimal OrderTotalAmountPlunCurrent =
	 * allOrderTotalAmount.add(tmpTotalOrderAmount);
	 * 
	 * if (OrderTotalAmountPlunCurrent.compareTo(maxOrderLimit) == 1) {
	 * response.setErrorMessage("Maximum allowed order amount value(" +
	 * maxOrderLimit + ") limit exceeded for SHG Group : " + tmpShgGroupCode);
	 * return response; } else if
	 * (OrderTotalAmountPlunCurrent.compareTo(minOrderLimit) == -1) { response.
	 * setErrorMessage("Required minimum order amount should not be less than (" +
	 * minOrderLimit + ") for SHG Group : " + tmpShgGroupCode); return response; }
	 * 
	 * List<String> placedOrderList = new ArrayList<String>(); for (SchoolMasterBean
	 * smb : listSchool) { List<SchoolOrderClassDetailDraft>
	 * listSchoolOrderClassDetail = new ArrayList<SchoolOrderClassDetailDraft>();
	 * List<SchoolOrderSizeDetailDraft> listSchoolClassSizeDetails = new
	 * ArrayList<SchoolOrderSizeDetailDraft>();
	 * 
	 * SchoolUniformOrderDraft order = new SchoolUniformOrderDraft(); Long boyCount
	 * = 0L; Long girlCount = 0L;
	 * 
	 * order.setSessionId(myBucket.getSessionId());
	 * 
	 * order.setOrderDate(new Date()); //
	 * order.setOrderId(commonService.fetchOrderCode());
	 * order.setOrderId(commonService.fetchDraftOrderCode(myBucket.getSessionId()));
	 * order.setSchCode(smb.getSchCode()); order.setSchoolName(smb.getSchoolName());
	 * order.setUserId(userProfileBean.getUser().getId());
	 * order.setCreatedByName(userProfileBean.getUser().getName());
	 * order.setCreatedByMobileno(userProfileBean.getUser().getMobileNo());
	 * 
	 * order.setCreatedBy(userProfileBean.getUser().getUsername());
	 * order.setCreatedByUserId(userProfileBean.getUser().getId());
	 * order.setCreatedDate(new Date());
	 * order.setModifiedBy(userProfileBean.getUser().getUsername());
	 * order.setModifiedDate(new Date());
	 * 
	 * order.setDeliveredBy(0L); order.setDeliveredQty(0L);
	 * order.setRejectedQty(0L); order.setPaidAmount(new BigDecimal(0));
	 * order.setIntermediateReleaseAmount(new BigDecimal(0));
	 * order.setFinalReleaseAmount(new BigDecimal(0));
	 * order.setIsUrban(smb.getIsUrban());
	 * 
	 * order.setStateDemographyId( (null != smb.getLocation().getState()) ?
	 * smb.getLocation().getState().getDemoGraphyId() : 0);
	 * order.setDistrictDemographyId((null != smb.getLocation().getDistrict()) ?
	 * smb.getLocation().getDistrict().getDemoGraphyId() : 0);
	 * order.setLocalbodyDemographyId((null != smb.getLocation().getLocalBody()) ?
	 * smb.getLocation().getLocalBody().getDemoGraphyId() : 0);
	 * order.setBlockDemographyId( (null != smb.getLocation().getBlock()) ?
	 * smb.getLocation().getBlock().getDemoGraphyId() : 0);
	 * order.setEducationblockDemographyId((null !=
	 * smb.getLocation().getEducationBlock()) ?
	 * smb.getLocation().getEducationBlock().getDemoGraphyId() : 0);
	 * 
	 * order.setSubDepartmentId(userProfileBean.getOffice().getSubDepartment().
	 * getSubDepartmentId());
	 * 
	 * order.setDemographyId((null != smb.getLocation().getEducationBlock()) ?
	 * smb.getLocation().getEducationBlock().getDemoGraphyId() : 0);
	 * order.setPaymentProcessFlag(Constants.N); order.setFailCounter(0); //
	 * =====Save in Class Table=== int classLength = 0; for (SchoolClassDetailsBean
	 * orderClass : smb.getSchoolClassDetails()) { if (null != orderClass &&
	 * StringUtils.isNotBlank(orderClass.getIsChecked()) &&
	 * StringUtils.equalsIgnoreCase(orderClass.getIsChecked(), Constants.Y)) {
	 * ++classLength; SchoolOrderClassDetailDraft orderClassDetail = new
	 * SchoolOrderClassDetailDraft();
	 * orderClassDetail.setSessionId(myBucket.getSessionId());
	 * orderClassDetail.setOrderId(order.getOrderId());
	 * orderClassDetail.setSchoolCode(smb.getSchCode());
	 * orderClassDetail.setClassId(orderClass.getClassId());
	 * orderClassDetail.setClassTypeId(orderClass.getClassTypeId());
	 * orderClassDetail.setCreatedBy(userProfileBean.getUser().getUsername());
	 * orderClassDetail.setCreatedDate(new Date());
	 * orderClassDetail.setModifiedBy(userProfileBean.getUser().getUsername());
	 * orderClassDetail.setModifiedDate(new Date());
	 * orderClassDetail.setMaleCount(orderClass.getMaleCount());
	 * orderClassDetail.setFemaleCount(orderClass.getFemaleCount());
	 * orderClassDetail.setTotalCount(orderClass.getTotalCount()); boyCount +=
	 * orderClass.getMaleCount(); girlCount += orderClass.getFemaleCount();
	 * listSchoolOrderClassDetail.add(orderClassDetail);
	 * schoolOrderClassDetailDraftRepository.save(orderClassDetail); //
	 * SchoolClassDetails classDetail =
	 * schoolClassDetailsRepository.findOne(orderClass.getClassId()); // if(null !=
	 * classDetail && null != classDetail.getClassId()) { //
	 * classDetail.setOrderStatus2020(Constants.Y); //
	 * classDetail.setModifiedBy(userProfileBean.getUser().getUsername()); //
	 * classDetail.setModifiedDate(new Date()); //
	 * schoolClassDetailsRepository.save(classDetail); // } } }
	 * 
	 * if (classLength < 0 || smb.getSchoolClassDetails().size() < 0) { throw new
	 * RuntimeException(
	 * "There is no class selected. you must select atleast one class before placing the order."
	 * ); }
	 * 
	 * // =========Save in Class Size Detail Table ===========
	 * 
	 * for (SchoolClassSizeDetailsBean orderSize : smb.getSchoolClassSize()) {
	 * SchoolOrderSizeDetailDraft scsd = new SchoolOrderSizeDetailDraft();
	 * scsd.setOrderId(order.getOrderId());
	 * scsd.setSchCode(smb.getSchCode().toString());
	 * scsd.setClassId(orderSize.getClassId()); scsd.setCount(orderSize.getCount());
	 * scsd.setCreatedBy(userProfileBean.getUser().getUsername());
	 * scsd.setModifiedBy(userProfileBean.getUser().getUsername());
	 * scsd.setModifiedDate(new Date()); scsd.setCreatedDate(new Date());
	 * scsd.setGender(orderSize.getGender()); scsd.setSizeId(orderSize.getSizeId());
	 * listSchoolClassSizeDetails.add(scsd);
	 * schoolOrderSizeDetailDraftRepository.save(scsd); }
	 * 
	 * // ====Stitching Capacity Validation ==== // if(order.getTotalCount()>) //
	 * Save in schoolUniformOrder table
	 * order.setUnitPrice(Constants.UNIFORM_UNIT_PRICE);
	 * order.setBoyStudentCount(boyCount); order.setGirlStudentCount(girlCount);
	 * order.setTotalCount(boyCount + girlCount); order.setTotalOrderQty(2 *
	 * order.getTotalCount());
	 * 
	 * if (userProfileBean.getOffice() != null &&
	 * userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
	 * if (myBucket.getBucketSrlnShgBean().getSrlmBankDetailsBean() == null ||
	 * myBucket.getBucketSrlnShgBean().getBankAccountNo() == null ||
	 * myBucket.getBucketSrlnShgBean().getBankAccountNo() .length() <
	 * Constants.ACCOUNT_NO_MIN_LENGTH) { response.
	 * setErrorMessage("Please update proper Bank details of SHG before placing order"
	 * ); return response; } if
	 * (myBucket.getBucketSrlnShgBean().getSrlmBankDetailsBean() != null) {
	 * 
	 * char[] str =
	 * myBucket.getBucketSrlnShgBean().getSrlmBankDetailsBean().getIfscCode()
	 * .toCharArray(); int count = 0; int num = 0; for (int i = 0; i <
	 * myBucket.getBucketSrlnShgBean().getSrlmBankDetailsBean().getIfscCode()
	 * .length(); i++) { if (Character.isLetter(str[i])) { count++; } else if
	 * (Character.isDigit(str[i])) { num++; } } if (count + num <
	 * Constants.IFSC_NO_MIN_LENGTH) { response.setErrorMessage(
	 * "Please update proper Bank details of SHG before placing order"); return
	 * response;
	 * 
	 * }
	 * 
	 * } order.setShgGroupCode(myBucket.getBucketSrlnShgBean().getShgGroupCode());
	 * order.setShgName(myBucket.getBucketSrlnShgBean().getGroupName());
	 * order.setMobileNo(myBucket.getBucketSrlnShgBean().getNewMobileNo()); //
	 * order.setDemographyId((null!=smb.getLocation().getBlock())?smb.getLocation().
	 * getBlock().getDemoGraphyId():0); order.setInitialReleaseAmount(SUPUtil
	 * .calculateTotalOrderAmount(order.getUnitPrice(), order.getTotalOrderQty())
	 * .multiply(orderConfigurationSrlm.getAdvancePaymentPer().divide(new
	 * BigDecimal(100))));
	 * order.setAdvancePaymentPer(orderConfigurationSrlm.getAdvancePaymentPer());
	 * order.setIntermediatePaymentPer(orderConfigurationSrlm.
	 * getIntermediatePaymentPer()); } else if (userProfileBean.getOffice() != null
	 * && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
	 * if (myBucket.getBucketSulnShgBean().getShgAccountNo() == null ||
	 * myBucket.getBucketSulnShgBean().getShgAccountNo() .length() <
	 * Constants.ACCOUNT_NO_MIN_LENGTH ||
	 * myBucket.getBucketSulnShgBean().getIfscCode() == null) { response.
	 * setErrorMessage("Please update proper Bank details of SHG before placing order"
	 * ); return response; } if (myBucket.getBucketSulnShgBean().getIfscCode() !=
	 * null) { // SULMBankBranchDetails //
	 * bank=SULMBankDetailsRepository.findBySULMBankMaster_BankCodeAndBranchCode(
	 * sulm.getBankCode(), // sulm.getBranchCode());
	 * 
	 * char[] str = myBucket.getBucketSulnShgBean().getIfscCode().toCharArray(); int
	 * count = 0; int num = 0; for (int i = 0; i <
	 * myBucket.getBucketSulnShgBean().getIfscCode().length(); i++) { if
	 * (Character.isLetter(str[i])) { count++; } else if (Character.isDigit(str[i]))
	 * { num++; } } if (count + num < Constants.IFSC_NO_MIN_LENGTH) {
	 * response.setErrorMessage(
	 * "Please update proper Bank details of SHG before placing order"); return
	 * response;
	 * 
	 * } } order.setShgGroupCode(myBucket.getBucketSulnShgBean().getShgGroupCode());
	 * order.setShgName(myBucket.getBucketSulnShgBean().getShgName());
	 * order.setMobileNo(myBucket.getBucketSulnShgBean().getNewMobileNo()); //
	 * order.setDemographyId((null!=smb.getLocation().getEducationBlock())?smb.
	 * getLocation().getEducationBlock().getDemoGraphyId():0);
	 * 
	 * order.setInitialReleaseAmount(SUPUtil
	 * .calculateTotalOrderAmount(order.getUnitPrice(), order.getTotalOrderQty())
	 * .multiply(orderConfigurationSulm.getAdvancePaymentPer().divide(new
	 * BigDecimal(100))));
	 * order.setAdvancePaymentPer(orderConfigurationSulm.getAdvancePaymentPer());
	 * order.setIntermediatePaymentPer(orderConfigurationSulm.
	 * getIntermediatePaymentPer()); } else if (userProfileBean.getOffice() != null
	 * && userProfileBean.getOffice().getSubDepartment()
	 * .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) { if
	 * (myBucket.getBucketWcdShgBean().getIfscCode() == null ||
	 * myBucket.getBucketWcdShgBean().getShgAccountNo() == null ||
	 * myBucket.getBucketWcdShgBean().getShgAccountNo() .length() <
	 * Constants.ACCOUNT_NO_MIN_LENGTH) { response.
	 * setErrorMessage("Please update Bank details of SHG before placing order");
	 * return response; } if (myBucket.getBucketWcdShgBean().getIfscCode() != null)
	 * { // SULMBankBranchDetails //
	 * bank=SULMBankDetailsRepository.findBySULMBankMaster_BankCodeAndBranchCode(
	 * sulm.getBankCode(), // sulm.getBranchCode());
	 * 
	 * char[] str = myBucket.getBucketWcdShgBean().getIfscCode().toCharArray(); int
	 * count = 0; int num = 0; for (int i = 0; i <
	 * myBucket.getBucketWcdShgBean().getIfscCode().length(); i++) { if
	 * (Character.isLetter(str[i])) { count++; } else if (Character.isDigit(str[i]))
	 * { num++; } } if (count + num < Constants.IFSC_NO_MIN_LENGTH) {
	 * response.setErrorMessage(
	 * "Please update proper Bank details of SHG before placing order"); return
	 * response;
	 * 
	 * } } order.setShgGroupCode(myBucket.getBucketWcdShgBean().getShgGroupCode());
	 * order.setShgName(myBucket.getBucketWcdShgBean().getShgName());
	 * order.setMobileNo(myBucket.getBucketWcdShgBean().getNewShgContactNo());
	 * order.setInitialReleaseAmount(SUPUtil
	 * .calculateTotalOrderAmount(order.getUnitPrice(), order.getTotalOrderQty())
	 * .multiply(orderConfigurationWcd.getAdvancePaymentPer().divide(new
	 * BigDecimal(100))));
	 * order.setAdvancePaymentPer(orderConfigurationWcd.getAdvancePaymentPer());
	 * order.setIntermediatePaymentPer(orderConfigurationWcd.
	 * getIntermediatePaymentPer()); } order.setMinOrderLimit(minOrderLimit);
	 * order.setMaxOrderLimit(maxOrderLimit);
	 * order.setIntermediatePaymentStatus(Constants.
	 * INTERMEDIATE_PAYMENT_NOT_INITIATED);
	 * order.setOrderStatus(Constants.DRAFT_ORDER_STATUS_PENDING);
	 * schoolUniformOrderDraftRepository.save(order); // == Update in School master
	 * that order has placed for the targeted school
	 * 
	 * // if(classLength==smb.getSchoolClassDetails().size()) { // SchoolMaster
	 * school = schoolMasterRepository.findBySchCode(smb.getSchCode()); //
	 * school.setOrderStatus2020(Constants.Y); //
	 * schoolMasterRepository.save(school); // // SchoolSessionDetailConfig
	 * schSsnDtlConfig =
	 * schoolSessionDetailConfigRepository.findBySchCodeAndSessionId(smb.getSchCode(
	 * ), myBucket.getSessionId()); //
	 * schSsnDtlConfig.setOrderPlacedStatus(Constants.Y); //
	 * schSsnDtlConfig.setModifiedBy(userProfileBean.getUser().getUsername()); //
	 * schSsnDtlConfig.setModifiedDate(Constants.TODAY); //
	 * schoolSessionDetailConfigRepository.save(schSsnDtlConfig); // } // =====End
	 * =========== String linkOrderSMS = getUniformOrderDeliveryUrl() + "" +
	 * Cypher.encryptor(order.getOrderId()) + "?lang=hi"; //
	 * notificationService.sendCreateUniformOrderSMS(userProfileBean,order,smb,
	 * myBucket.getBucketSrlnShgBean(),myBucket.getBucketSulnShgBean(),myBucket.
	 * getBucketWcdShgBean(),linkOrderSMS); logger.info("linkOrderSMS - " +
	 * linkOrderSMS); response.setNumber(order.getOrderId());
	 * placedOrderList.add(order.getOrderId()); //
	 * response.setSuccessMessage("Uniform order to SHG group has been placed //
	 * successfully. SHG group will be notified on SMS and initial payment for //
	 * uniform stitching will be initiated in SHG group bank account."); //
	 * response.setSuccessMessage("Uniform order to SHG group has been //
	 * created/Approved successfully. Order will be dispatched to SHG group by the
	 * // system on sucessful advance payment confirmation by bank to SHG Group bank
	 * // a/c."); response.setSuccessMessage(
	 * "Uniform order to SHG group has been dispatched successfully. The timeline for delivery of uniforms will start from the day of credit of advance payment in SHG Bank account."
	 * );
	 * 
	 * } response.setSuccessMsgList(placedOrderList); } else {
	 * logger.error("Error while saving order details try again Bucket is null !!");
	 * response.
	 * setErrorMessage("Error while saving order details,Please try again later");
	 * return response; } } catch (Exception e) {
	 * logger.error("Error while saving order details try again !!" +
	 * e.getMessage()); e.printStackTrace();
	 * response.setErrorMessage("Error while saving order details,Please try again"
	 * ); throw new
	 * RuntimeException("Error while saving order details,Please try again"); //
	 * response.setErrorMessage("Error while saving order details,Please try again
	 * // "); // return response;
	 * 
	 * }
	 * 
	 * return response; }
	 */
	/*
	 * @Override
	 * 
	 * @Transactional(rollbackOn = Exception.class) public ResponseObject
	 * draftOrderApprove(ProfileBean userProfileBean, String fileId, String
	 * decision, String remark, MultipartFile file, Date date) { ResponseObject
	 * response = new ResponseObject(); try {
	 * 
	 * if (fileId == null) { response.
	 * setErrorMessage("Error while approve draft order details,Please check file id"
	 * ); return response; } String fileName = "approved_draft_order_" + fileId +
	 * ".pdf"; String filePath = documentDraftOrderPath + fileName; if (file !=
	 * null) { BufferedOutputStream stream = new BufferedOutputStream(new
	 * FileOutputStream(new File(filePath))); stream.write(file.getBytes());
	 * stream.close(); } else { response.
	 * setErrorMessage("Error while approve draft order details, Please check file"
	 * ); return response; }
	 * 
	 * InitiateDraftOrderFile initiateDraftOrderFile =
	 * initiateDraftOrderFileRepository .findByFileId(Long.parseLong(fileId)); if
	 * (initiateDraftOrderFile != null) {
	 * initiateDraftOrderFile.setFile_name(fileName);
	 * initiateDraftOrderFile.setApproveDate(date);
	 * initiateDraftOrderFile.setApproveBy(userProfileBean.getUser().getUsername());
	 * if (decision.equals("Y")) { initiateDraftOrderFile.setFile_status(Constants.
	 * DRAFT_FILE_ORDER_STATUS_APPROVED); } else if (decision.equals("N")) {
	 * initiateDraftOrderFile.setFile_status(Constants.
	 * DRAFT_FILE_ORDER_STATUS_REJECTED); }
	 * initiateDraftOrderFileRepository.save(initiateDraftOrderFile); }
	 * 
	 * List<SchoolUniformOrderDraft> orders = schoolUniformOrderDraftRepository
	 * .findByFileIdAndOrderStatus(Long.parseLong(fileId),
	 * Constants.DRAFT_ORDER_STATUS_INITIATE);
	 * 
	 * for (SchoolUniformOrderDraft order : orders) { // SchoolUniformOrderDraft
	 * order = //
	 * schoolUniformOrderDraftRepository.findByOrderIdAndOrderStatus(orderId, //
	 * Constants.DRAFT_ORDER_STATUS_PENDING); if (order != null) {
	 * order.setOrderStatus(Constants.DRAFT_ORDER_STATUS_APPROVED);
	 * order.setModifiedBy(userProfileBean.getUser().getUsername());
	 * order.setModifiedDate(new Date()); order =
	 * schoolUniformOrderDraftRepository.save(order);
	 * 
	 * List<SchoolOrderSizeDetailDraft> scsdList =
	 * schoolOrderSizeDetailDraftRepository .findByOrderId(order.getOrderId());
	 * List<SchoolOrderClassDetailDraft> orderClassDetailList =
	 * schoolOrderClassDetailDraftRepository .findByOrderId(order.getOrderId());
	 * 
	 * SchoolUniformOrder schoolUniformOrder = new SchoolUniformOrder();
	 * List<SchoolOrderSizeDetail> scsList = new ArrayList<SchoolOrderSizeDetail>();
	 * List<SchoolOrderClassDetail> orderClassList = new
	 * ArrayList<SchoolOrderClassDetail>();
	 * 
	 * BeanUtils.copyProperties(order, schoolUniformOrder);
	 * 
	 * for (SchoolOrderSizeDetailDraft scsd : scsdList) { SchoolOrderSizeDetail
	 * schoolOrderSizeDetail = new SchoolOrderSizeDetail();
	 * BeanUtils.copyProperties(scsd, schoolOrderSizeDetail);
	 * scsList.add(schoolOrderSizeDetail); }
	 * 
	 * for (SchoolOrderClassDetailDraft orderClassDetail : orderClassDetailList) {
	 * SchoolOrderClassDetail schoolOrderClassDetail = new SchoolOrderClassDetail();
	 * BeanUtils.copyProperties(orderClassDetail, schoolOrderClassDetail);
	 * orderClassList.add(schoolOrderClassDetail); }
	 * 
	 * schoolUniformOrder.setId(null);
	 * schoolUniformOrder.setOrderId(commonService.fetchOrderCode(order.getSessionId
	 * ())); schoolUniformOrder.setOrderDate(new Date());
	 * schoolUniformOrder.setOrderStatus(Constants.ORDER_STATUS_WORK_ORDER_PLACED);
	 * 
	 * schoolUniformOrderRepository.save(schoolUniformOrder);
	 * 
	 * List<SchoolOrderSizeDetail> scsdeList = scsList.stream().map(t -> {
	 * t.setOrderId(schoolUniformOrder.getOrderId()); return t;
	 * }).collect(Collectors.toList());
	 * 
	 * schoolOrderSizeDetailRepository.save(scsdeList);
	 * 
	 * List<SchoolOrderClassDetail> orderClassEntityList =
	 * orderClassList.stream().map(t -> {
	 * t.setOrderId(schoolUniformOrder.getOrderId()); return t;
	 * }).collect(Collectors.toList());
	 * 
	 * schoolOrderClassDetailRepository.save(orderClassEntityList);
	 * 
	 * for (SchoolOrderClassDetailDraft schoolOrderClassDetailDraft :
	 * orderClassDetailList) { SchoolClassDetails classDetail =
	 * schoolClassDetailsRepository
	 * .findOne(schoolOrderClassDetailDraft.getClassId()); if (null != classDetail
	 * && null != classDetail.getClassId()) {
	 * classDetail.setOrderStatus2020(Constants.Y);
	 * classDetail.setModifiedBy(userProfileBean.getUser().getUsername());
	 * classDetail.setModifiedDate(new Date());
	 * schoolClassDetailsRepository.save(classDetail); } }
	 * 
	 * if (orderClassDetailList.size() > 0) { SchoolMaster school =
	 * schoolMasterRepository.findBySchCode(order.getSchCode());
	 * school.setOrderStatus2020(Constants.Y); schoolMasterRepository.save(school);
	 * 
	 * SchoolSessionDetailConfig schSsnDtlConfig =
	 * schoolSessionDetailConfigRepository
	 * .findBySchCodeAndSessionId(order.getSchCode(), order.getSessionId());
	 * schSsnDtlConfig.setOrderPlacedStatus(Constants.Y);
	 * schSsnDtlConfig.setModifiedBy(userProfileBean.getUser().getUsername());
	 * schSsnDtlConfig.setModifiedDate(Constants.TODAY);
	 * schoolSessionDetailConfigRepository.save(schSsnDtlConfig); } }
	 * 
	 * } } catch (Exception e) {
	 * logger.error("Error while saving order details try again !!" +
	 * e.getMessage()); e.printStackTrace();
	 * response.setErrorMessage("Error while approve order details,Please try again"
	 * ); throw new
	 * RuntimeException("Error while approve order details,Please try again"); }
	 * return response; }
	 */
	/*
	 * @Override
	 * 
	 * @Transactional(rollbackOn = Exception.class) public ResponseObject
	 * initiateOrderApprove(ProfileBean userProfileBean, String[] orderIdArr) {
	 * ResponseObject response = new ResponseObject(); try { if (orderIdArr.length >
	 * 0) { InitiateDraftOrderFile initiateDraftOrderFile = new
	 * InitiateDraftOrderFile(); initiateDraftOrderFile.setFile_status(Constants.
	 * DRAFT_FILE_ORDER_STATUS_PENDING);
	 * initiateDraftOrderFile.setNo_of_records(Long.valueOf(orderIdArr.length));
	 * initiateDraftOrderFile.setCreatedById(userProfileBean.getUser().getId());
	 * initiateDraftOrderFile
	 * .setSubDepartmentId(userProfileBean.getOffice().getSubDepartment().
	 * getSubDepartmentId());
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
	 * initiateDraftOrderFile .setStateDemographyId((null !=
	 * userProfileBean.getOffice().getLocation().getState()) ?
	 * userProfileBean.getOffice().getLocation().getState().getDemoGraphyId() : 0);
	 * initiateDraftOrderFile .setDistrictDemographyId((null !=
	 * userProfileBean.getOffice().getLocation().getDistrict()) ?
	 * userProfileBean.getOffice().getLocation().getDistrict().getDemoGraphyId() :
	 * 0); initiateDraftOrderFile .setLocalbodyDemographyId((null !=
	 * userProfileBean.getOffice().getLocation().getLocalBody()) ?
	 * userProfileBean.getOffice().getLocation().getLocalBody().getDemoGraphyId() :
	 * 0); initiateDraftOrderFile .setBlockDemographyId((null !=
	 * userProfileBean.getOffice().getLocation().getBlock()) ?
	 * userProfileBean.getOffice().getLocation().getBlock().getDemoGraphyId() : 0);
	 * initiateDraftOrderFile.setEducationblockDemographyId( (null !=
	 * userProfileBean.getOffice().getLocation().getEducationBlock()) ?
	 * userProfileBean.getOffice().getLocation().getEducationBlock().getDemoGraphyId
	 * () : 0);
	 * initiateDraftOrderFile.setDemographyId((parentDemography.getDemoGraphyId()));
	 * 
	 * initiateDraftOrderFile =
	 * initiateDraftOrderFileRepository.save(initiateDraftOrderFile); for (String
	 * orderId : orderIdArr) { SchoolUniformOrderDraft order =
	 * schoolUniformOrderDraftRepository .findByOrderIdAndOrderStatus(orderId,
	 * Constants.DRAFT_ORDER_STATUS_PENDING); if (order != null) {
	 * order.setOrderStatus(Constants.DRAFT_ORDER_STATUS_INITIATE);
	 * order.setModifiedBy(userProfileBean.getUser().getUsername());
	 * order.setModifiedDate(new Date());
	 * order.setFileId(initiateDraftOrderFile.getFileId()); order =
	 * schoolUniformOrderDraftRepository.save(order); }
	 * 
	 * } response.setId(initiateDraftOrderFile.getFileId()); } } catch (Exception e)
	 * { logger.error("Error while saving order details try again !!" +
	 * e.getMessage()); e.printStackTrace();
	 * response.setErrorMessage("Error while approve order details,Please try again"
	 * ); throw new
	 * RuntimeException("Error while approve order details,Please try again"); }
	 * return response; }
	 */

	/*
	 * @Override public int getDraftOrderFileInformationCounts(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) { int rowCounts
	 * = 0; try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = uniformOrderDAO.getDraftOrderFileInformationCounts(pageable,
	 * userProfileBean, DemographyBeanList, requestMap); } catch (Exception e) {
	 * e.printStackTrace();
	 * logger.error("Exception Occured while fetching getOrderInformation Counts " +
	 * e); } return rowCounts; }
	 */

	/*
	 * @Override public List<InitiateDraftOrderFileBean>
	 * getDraftOrderFileInformation(Pageable pageable, ProfileBean userProfileBean,
	 * Map<String, String> requestMap) { List<InitiateDraftOrderFileBean> beanList =
	 * new ArrayList<>();
	 * 
	 * try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * beanList = uniformOrderDAO.getDraftOrderFileInformation(pageable,
	 * userProfileBean, DemographyBeanList, requestMap);
	 * 
	 * } catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching SchoolUniformOrderBean List "
	 * + e); } return beanList; }
	 */

	/*
	 * @Override public List<SchoolUniformOrderBean>
	 * getInitiateOrderDraftInformation(ProfileBean userProfileBean, Map<String,
	 * String> requestMap) { List<SchoolUniformOrderBean> beanList = new
	 * ArrayList<>();
	 * 
	 * try { beanList =
	 * uniformOrderDAO.getInitiateOrderDraftInformation(userProfileBean,
	 * requestMap);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); logger.
	 * error("Exception Occured while fetching getInitiateOrderDraftInformation List "
	 * + e); } return beanList;
	 * 
	 * }
	 */
 	/*
	 * @Override public ResponseBean partialUpdateUniformOrderMShiksha(Map<String,
	 * String> requestMap) { logger.info("Inside updateUniformOrder Method>>>>");
	 * 
	 * ResponseBean response = new ResponseBean(); Map<String, String> deliveryMap =
	 * new HashMap<String, String>();
	 * 
	 * String orderId = requestMap.get("orderId"); response.setOrderId(orderId);
	 * 
	 * Long totalOrderQty; Long deliveredQtyFromOrder; Long rejectedQtyFromOrder;
	 * Long deliveredQty; Long rejectedQty; String schoolCode =
	 * requestMap.get("schoolCode"); String classId = requestMap.get("classId");
	 * String boysAccepted = requestMap.get("boysAccepted"); String girlsAccepted =
	 * requestMap.get("girlsAccepted"); String boysRejected =
	 * requestMap.get("boysRejected"); String girlsRejected =
	 * requestMap.get("girlsRejected"); // String receivedDate =
	 * requestMap.get("receivedDate"); // String sessionId =
	 * requestMap.get("sessionId"); String imei = requestMap.get("imei"); String
	 * ipAddress = requestMap.get("ipAddress");
	 * 
	 * deliveredQty = 2 * Long.valueOf(requestMap.get("boysAccepted")) + 2 *
	 * Long.valueOf(requestMap.get("girlsAccepted")); rejectedQty =
	 * Long.parseLong(requestMap.get("boysRejected")) +
	 * Long.parseLong(requestMap.get("girlsRejected")); try {
	 * 
	 * SchoolUniformOrder order =
	 * schoolUniformOrderRepository.findByOrderId(orderId);
	 * 
	 * 
	 * PartialOrderDeliveryMShiksha delivery =
	 * partialOrderDeliveryRepositoryMShiksha.
	 *
	 * findBySchoolCodeAndClassId(Long.valueOf(requestMap.get("schoolCode")),
	 * Integer.valueOf(requestMap.get("classId")));
	 * 
	 * 
	 * PartialOrderDeliveryMShiksha delivery =
	 * partialOrderDeliveryRepositoryMShiksha.
	 * 
	 * findBySchoolCodeAndClassIdAndOrderId(Long.valueOf(requestMap.get("schoolCode"
	 * )), Integer.valueOf(requestMap.get("classId")), orderId);
	 * 
	 * if (delivery == null) { delivery = new PartialOrderDeliveryMShiksha(); }
	 * 
	 * SchoolOrderClassDetail classWiseOrderDetails; try { classWiseOrderDetails =
	 * schoolOrderClassDetailRepository.findBySchoolCodeAndClassTypeIdAndOrderId(
	 * Long.valueOf(requestMap.get("schoolCode")),
	 * Long.valueOf(requestMap.get("classId")), requestMap.get("orderId"));
	 * logger.info("Class:- " + classWiseOrderDetails.getClassTypeId() + "Boys:- " +
	 * classWiseOrderDetails.getMaleCount() + " Girls: " +
	 * classWiseOrderDetails.getFemaleCount());
	 * 
	 * } catch (Exception e) { response.setStatusCode("605");
	 * response.setStatusDesc("For given School Code: " + schoolCode +
	 * " and OrderId: " + orderId + " Not Found" + " Given class " + classId);
	 * return response; }
	 * 
	 * long boysCountClassWise = classWiseOrderDetails.getMaleCount(); long
	 * girlsCountClassWise = classWiseOrderDetails.getFemaleCount();
	 * 
	 * Long boysAcceptedL = Long.valueOf(boysAccepted); Long girlsAcceptedL =
	 * Long.valueOf(girlsAccepted); Long x = boysCountClassWise * 2 - boysAcceptedL
	 * * 2; Long y = girlsCountClassWise * 2 - girlsAcceptedL * 2; if (x < 0 && y <
	 * 0) { System.err.println("Both Girls and Boys Count exceed....");
	 * response.setStatusCode("209");
	 * response.setStatusDesc("Girls Count exceeds from ." + girlsCountClassWise +
	 * " , Boys Count exceeds from. " + boysCountClassWise); return response; } else
	 * if (x < 0) { System.err.println("Boys Count exceeds....");
	 * response.setStatusCode("203");
	 * response.setStatusDesc("Boys Count exceeds from ." + boysCountClassWise);
	 * return response; }
	 * 
	 * else if (y < 0) { System.err.println("Girls Count exceeds....");
	 * response.setStatusCode("204");
	 * response.setStatusDesc("Girls Count exceeds from ." + girlsCountClassWise);
	 * return response; }
	 * 
	 * delivery.setClassId(Integer.valueOf(requestMap.get("classId")));
	 * delivery.setOrderId(orderId);
	 * delivery.setSchoolCode(Long.valueOf(requestMap.get("schoolCode")));
	 * 
	 * System.out.println(delivery.getClassId());
	 * 
	 * if (null != order && null != order.getId()) { if (order.getOrderStatus() ==
	 * Constants.ORDER_STATUS_PAYMENT_FILE_SIGNED || order.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS) { if
	 * (Long.valueOf(deliveredQty) < 0) { response.setStatusCode("211");
	 * response.setStatusDesc("Delivered Quantity Cannot Be Less Than Zero"); return
	 * response; } if (rejectedQty < 0) { response.setStatusCode("212");
	 * response.setStatusDesc("Rejected Quantity Cannot Be Less Than Zero"); return
	 * response; }
	 * 
	 * totalOrderQty = order.getTotalOrderQty(); deliveredQtyFromOrder =
	 * order.getDeliveredQty(); rejectedQtyFromOrder = order.getRejectedQty(); //
	 * order.setDeliveredBy(1l); order.getSessionId();
	 * 
	 * if (StringUtils.isNotBlank(order.getOrderId())) {
	 * delivery.setOrderId(order.getOrderId()); }
	 * delivery.setSchoolCode(order.getSchCode()); deliveryMap.put("schoolCode",
	 * schoolCode); //
	 * delivery.setClassId(Integer.valueOf(requestMap.get("classId")));
	 * deliveryMap.put("classId", classId); // if (order.getBoyStudentCount() <=
	 * (delivery.getBoysAccepted())) { Long boysCountsMShiksha =
	 * delivery.getBoysAccepted(); Long boysCountFromAPI = 2 *
	 * Long.valueOf(requestMap.get("boysAccepted"));
	 * 
	 * Long girlsCountMShiksha = delivery.getGirlsAccepted(); Long girlsCountFromAPI
	 * = 2 * Long.valueOf(requestMap.get("girlsAccepted"));
	 * 
	 * if (NumberUtils.isNumber(requestMap.get("boysAccepted"))) { if
	 * (delivery.getBoysAccepted() != null) { if (boysCountsMShiksha +
	 * boysCountFromAPI > 2 * boysCountClassWise && girlsCountMShiksha +
	 * girlsCountFromAPI > 2 * girlsCountClassWise) {
	 * System.err.println("Both Girls and Boys Count exceed....");
	 * response.setStatusCode("209");
	 * response.setStatusDesc("Girls Count exceeds from ." + girlsCountClassWise +
	 * " , Boys Count exceeds from. " + boysCountClassWise); return response; } else
	 * if (boysCountsMShiksha + boysCountFromAPI > 2 * boysCountClassWise) {
	 * System.err.println(" Boys Count exceed...."); response.setStatusCode("209");
	 * response.setStatusDesc("Boys Count exceeds from. " + boysCountClassWise);
	 * return response; } else { delivery.setBoysAccepted(delivery.getBoysAccepted()
	 * + (2 * Long.valueOf(requestMap.get("boysAccepted")))); }
	 * 
	 * } else { delivery.setBoysAccepted(2 *
	 * Long.valueOf(requestMap.get("boysAccepted"))); }
	 * deliveryMap.put("boysAccepted", boysAccepted); }
	 * 
	 * if (NumberUtils.isNumber(requestMap.get("boysAccepted"))) { if
	 * (delivery.getBoysAccepted() != null) { if
	 * (boysCountsMShiksha+boysCountFromAPI <= 2 * boysCountClassWise) {
	 * delivery.setBoysAccepted(delivery.getBoysAccepted() + (2 *
	 * Long.valueOf(requestMap.get("boysAccepted")))); } else {
	 * response.setStatusCode("203");
	 * response.setStatusDesc("Boys Count exceeds from ." + boysCountClassWise);
	 * return response; } } else { delivery.setBoysAccepted(2 *
	 * Long.valueOf(requestMap.get("boysAccepted"))); }
	 * deliveryMap.put("boysAccepted", boysAccepted); }
	 * 
	 * 
	 * if (NumberUtils.isNumber(requestMap.get("girlsAccepted"))) { if
	 * (delivery.getGirlsAccepted() != null) { if (boysCountsMShiksha +
	 * boysCountFromAPI > 2 * boysCountClassWise && girlsCountMShiksha +
	 * girlsCountFromAPI > 2 * girlsCountClassWise) {
	 * System.err.println("Both Girls and Boys Count exceed....");
	 * response.setStatusCode("209");
	 * response.setStatusDesc("Girls Count exceeds from ." + girlsCountClassWise +
	 * " , Boys Count exceeds from. " + boysCountClassWise); return response; } else
	 * if (girlsCountMShiksha + girlsCountFromAPI > 2 * girlsCountClassWise) {
	 * response.setStatusCode("204");
	 * response.setStatusDesc("Girls Count exceeds from ." + girlsCountClassWise);
	 * return response; } else {
	 * delivery.setGirlsAccepted(delivery.getGirlsAccepted() + (2 *
	 * Long.valueOf(requestMap.get("girlsAccepted")))); } } else {
	 * delivery.setGirlsAccepted(2 * Long.valueOf(requestMap.get("girlsAccepted")));
	 * } deliveryMap.put("girlsAccepted", girlsAccepted); }
	 * 
	 * if (NumberUtils.isNumber(requestMap.get("girlsAccepted"))) { if
	 * (delivery.getGirlsAccepted() != null) { if (girlsCountMShiksha +
	 * girlsCountFromAPI <= 2 * girlsCountClassWise) {
	 * delivery.setGirlsAccepted(delivery.getGirlsAccepted() + (2 *
	 * Long.valueOf(requestMap.get("girlsAccepted")))); } else {
	 * response.setStatusCode("204");
	 * response.setStatusDesc("Girls Count exceeds from ." + girlsCountClassWise);
	 * return response; } } else { delivery.setGirlsAccepted(2 *
	 * Long.valueOf(requestMap.get("girlsAccepted"))); }
	 * deliveryMap.put("girlsAccepted", girlsAccepted); }
	 * 
	 * if (NumberUtils.isNumber(requestMap.get("boysRejected"))) {
	 * delivery.setBoysRejected(Long.valueOf(requestMap.get("boysRejected")));
	 * deliveryMap.put("boysRejected", boysRejected); } if
	 * (NumberUtils.isNumber(requestMap.get("girlsRejected"))) {
	 * delivery.setGirlsRejected(Long.valueOf(requestMap.get("girlsRejected")));
	 * deliveryMap.put("girlsRejected", girlsRejected); }
	 * 
	 * delivery.setReceivedDate(new Date());
	 * delivery.setSessionId(order.getSessionId()); delivery.setImei(imei);
	 * delivery.setIpAddress(ipAddress);
	 * partialOrderDeliveryRepositoryMShiksha.save(delivery);
	 * 
	 * deliveryMap.put("orderStatusStr",
	 * CommonData.getInstance().mstOrderStatus.get(order.getOrderStatus()));
	 * response.setDeliveryData(deliveryMap);
	 * 
	 * order.setDeliveryDate(new Date()); if (order.getDeliveredQty() + deliveredQty
	 * <= order.getTotalOrderQty()) {
	 * 
	 * order.setDeliveredQty(order.getDeliveredQty() + deliveredQty); } else {
	 * response.setStatusCode("207"); response.setStatusDesc(
	 * "Total Order quantity of School : " + schoolCode + " with given Order ID: " +
	 * orderId + " cannot be excced from " + order.getTotalOrderQty()); return
	 * response; } order.setRejectedQty(rejectedQty); order.setModifiedDate(new
	 * Date());
	 * 
	 * //
	 * order.setPaidAmount(BigDecimal.valueOf((order.getDeliveredQty()+deliveredQty)
	 * *150)); // BigDecimal temp = BigDecimal.valueOf((order.getDeliveredQty() + //
	 * deliveredQty)*300);
	 * 
	 * order.setPaidAmount(BigDecimal.valueOf((deliveredQtyFromOrder + deliveredQty)
	 * * .75 * 300)); if (order.getTotalOrderQty().equals(order.getDeliveredQty()))
	 * { // BigDecimal amount = BigDecimal.valueOf(order.getTotalOrderQty() * 300 -
	 * // order.getInitialReleaseAmount()); BigDecimal totalAmount =
	 * BigDecimal.valueOf(order.getTotalOrderQty() * 300); BigDecimal
	 * initialReleaseAmount = order.getInitialReleaseAmount();
	 * 
	 * if (initialReleaseAmount.compareTo(BigDecimal.ZERO) > 0) {
	 * order.setFinalReleaseAmount(totalAmount.subtract(initialReleaseAmount));
	 * System.out.println(totalAmount.subtract(initialReleaseAmount)); } else {
	 * order.setFinalReleaseAmount(BigDecimal.ZERO);
	 * System.out.println(totalAmount.subtract(initialReleaseAmount));
	 * 
	 * } } schoolUniformOrderRepository.save(order); } else {
	 * response.setStatusCode("208"); response.setStatusDesc( // "Invalid Order
	 * Status. Delivery can happen only for those orders for which // initial
	 * payment is successful.");
	 * "Invalid Order Status.Delivery can happen only for those orders for which payment order issued for Advance Payment Or Advance Payment is Success."
	 * ); return response; } } else { response.setStatusCode("201");
	 * response.setStatusDesc("Order ID is invalid"); return response; }
	 * 
	 * } catch (
	 * 
	 * Exception e) { e.printStackTrace(); logger.error(
	 * "Exception Occured while fetching SRLM SHGs Information inside updateUniformOrder method "
	 * + e); response.setStatusCode("205");
	 * response.setStatusDesc("Other Reason Failure"); return response; }
	 * 
	 * response.setStatusCode("200");
	 * response.setStatusDesc("Uniform Delivery Submitted Successfully !!!!");
	 * return response; }
	 */
 
	/*
	 * 1. Retrieves the class-wise uniform order for boys and girls of a specific
	 * school and session. 2. We are passing schoolCode, The unique code identifying
	 * the school. 3. We are passing sessionId The ID of the session for which the
	 * uniform order is requested. 4. It will return list of
	 * List<PartialOrderDeliveryMShiksha> object, containing the class-wise uniform
	 * order for boys and girls of the specified school and session.
	 */
	/*
	 * @Override public List<PartialOrderDeliveryBeanMShiksha>
	 * getUniformClassWiseMShiksha(Long schCode, String orderId, Long sessionId) {
	 * 
	 * List<PartialOrderDeliveryMShiksha> entityList = new
	 * ArrayList<PartialOrderDeliveryMShiksha>();
	 * 
	 * List<PartialOrderDeliveryBeanMShiksha> beanList = new
	 * ArrayList<PartialOrderDeliveryBeanMShiksha>();
	 * 
	 * SchoolUniformOrder order =
	 * schoolUniformOrderRepository.findBySchCodeAndOrderIdAndSessionId(schCode,
	 * orderId, sessionId); String schoolName = order.getSchoolName(); String
	 * shgName = order.getShgName(); Date orderDate = order.getOrderDate(); try { if
	 * (null != schCode) {
	 * 
	 * entityList =
	 * partialOrderDeliveryRepositoryMShiksha.findBySchoolCodeAndSessionId(schCode,
	 * sessionId);
	 * 
	 * if (null != entityList && entityList.size() > 0) {
	 * 
	 * for (PartialOrderDeliveryMShiksha entity : entityList) { if (null != entity
	 * && null != entity.getId()) {
	 * beanList.add(convertService.convertPartialSchoolUniformOrderEntityToBean(
	 * entity, schoolName, shgName, orderDate)); } } } } return beanList; } catch
	 * (Exception e) { return null; } }
	 */
	/*
	 * @Override public List<PartialOrderDeliveryBeanMShiksha>
	 * getUniformClassWiseMShikshaDistibution(Long schCode, Long sessionId) {
	 * 
	 * List<PartialOrderDeliveryMShiksha> entityList = new
	 * ArrayList<PartialOrderDeliveryMShiksha>();
	 * 
	 * List<PartialOrderDeliveryBeanMShiksha> beanList = new
	 * ArrayList<PartialOrderDeliveryBeanMShiksha>(); List<SchoolUniformOrder> order
	 * = null; try { order =
	 * schoolUniformOrderRepository.findBySchCodeAndSessionId(schCode, sessionId); }
	 * catch (Exception e) { } String schoolName = null; String shgName = null; for
	 * (SchoolUniformOrder schoolUniformOrder : order) { schoolName =
	 * schoolUniformOrder.getSchoolName(); shgName =
	 * schoolUniformOrder.getShgName(); }
	 * 
	 * // Date orderDate = order.getOrderDate(); try { if (null != schCode) {
	 * 
	 * entityList =
	 * partialOrderDeliveryRepositoryMShiksha.findBySchoolCodeAndSessionId(schCode,
	 * sessionId);
	 * 
	 * if (null != entityList && entityList.size() > 0) {
	 * 
	 * for (PartialOrderDeliveryMShiksha entity : entityList) { if (null != entity
	 * && null != entity.getId()) {
	 * beanList.add(convertService.convertPartialSchoolUniformOrderEntityToBeanDis(
	 * entity, schoolName, shgName)); } } } } return beanList; } catch (Exception e)
	 * { return null; } }
	 */
	/*********
	 * Update Uniform Delivery by BRC for Session 2020-21
	 *******/
	/*
	 * @Override public ResponseBean updateUniformDeliveryByBrc(Map<String, String>
	 * requestMap, ProfileBean userProfileBean) {
	 * logger.info("Inside updateUniformOrder Method>>>>");
	 * 
	 * ResponseBean response = new ResponseBean(); Map<String, String> deliveryMap =
	 * new HashMap<String, String>(); String orderId = requestMap.get("orderId");
	 * response.setOrderId(orderId);
	 * 
	 * String deliveredQty = requestMap.get("deliverQty"); String rejectQty =
	 * requestMap.get("rejectQty"); String totalQty = requestMap.get("totalQty");
	 * String remark = requestMap.get("remark"); String deliveryType = ""; // String
	 * stitchedQty = requestMap.get("stitchedQty"); try {
	 * 
	 * SchoolUniformOrder order =
	 * schoolUniformOrderRepository.findByOrderId(orderId);
	 * List<PartialOrderDelivery> orderPartialDelivery =
	 * partialOrderDeliveryRepository.findByOrderId(orderId); Long
	 * tempTotalPartialDeliveryQty = 0l; if (orderPartialDelivery.isEmpty()) {
	 * tempTotalPartialDeliveryQty = Long.valueOf(deliveredQty); } else { for
	 * (PartialOrderDelivery pd : orderPartialDelivery) {
	 * tempTotalPartialDeliveryQty = Long.valueOf(deliveredQty) +
	 * pd.getDeliveredQty();
	 * 
	 * } } if (null != order && null != order.getId()) {
	 * 
	 * if ((order.getOrderStatus() ==
	 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS)) {
	 * 
	 * 
	 * if (Long.valueOf(stitchedQty) < 0) { response.setStatusCode("220"); response.
	 * setStatusDesc("Total stitched uniform Quantity Cannot Be Less Than Zero");
	 * return response; }
	 * 
	 * 
	 * if (Long.valueOf(deliveredQty) < 0) { response.setStatusCode("211");
	 * response.setStatusDesc("Delivered Quantity Cannot Be Less Than Zero"); return
	 * response; }
	 * 
	 * if (Long.valueOf(rejectQty) < 0) { response.setStatusCode("212");
	 * response.setStatusDesc("Rejected Quantity Cannot Be Less Than Zero"); return
	 * response; } Long totalOrderQty = order.getTotalOrderQty(); Long
	 * deliveredQtyByOrder = order.getDeliveredQty();
	 * 
	 * Long totalDeliveredOrderQty = order.getReadyToDeliveredQty(); Long
	 * totalRejectedOrderQty = order.getReadyToRejectedQty();
	 * 
	 * 
	 * Long tempDeliveredQty = deliveredQtyByOrder + Long.valueOf(deliveredQty); if
	 * (tempDeliveredQty < totalOrderQty) { deliveryType =
	 * Constants.DELIVERY_TYPE_PARTIAL; } else { deliveryType =
	 * Constants.DELIVERY_TYPE_FINAL; } if (tempDeliveredQty == totalOrderQty &&
	 * Long.valueOf(rejectQty) > 0l) { response.setStatusCode("801");
	 * response.setStatusDesc(
	 * "Since the delivered quantity is equal to the total order quantity, you cannot enter a rejected quantity."
	 * ); return response; } if (tempDeliveredQty < totalOrderQty &&
	 * (Long.valueOf(deliveredQty) == 0 && Long.valueOf(rejectQty) > 0)) {
	 * response.setStatusCode("802"); response.setStatusDesc(
	 * "Uniform delivery details updated successfully. All received items are rejected!"
	 * ); return response; } if ((Long.valueOf(tempDeliveredQty) ==
	 * Long.valueOf(totalOrderQty)) && (Long.valueOf(rejectQty) > 0)) {
	 * response.setStatusCode("803"); response.setStatusDesc(
	 * "Since the delivered quantity is equal to the total order quantity, you cannot enter a rejected quantity."
	 * ); return response; } if (tempDeliveredQty <= totalOrderQty) {
	 * order.setDeliveredQty(tempDeliveredQty);
	 * order.setRejectedQty(Long.valueOf(rejectQty)); }
	 * 
	 * else if (tempDeliveredQty == totalOrderQty) {
	 * order.setDeliveredQty(tempDeliveredQty); order.setRejectedQty(0l);
	 * 
	 * } else { response.setStatusCode("888"); response.
	 * setStatusDesc("Delivered Quantity Cannot Be Greater than Total Order Quantity"
	 * ); return response; }
	 * 
	 * if (totalDeliveredOrderQty != null && Long.valueOf(deliveredQty) >
	 * totalDeliveredOrderQty) { response.setStatusCode("204"); //
	 * response.setStatusDesc("Delivered Quantity Cannot Be Greater than Total //
	 * Ordered Quantity"); response.setStatusDesc(
	 * "Delivered Quantity Cannot Be Greater than Total Ready to Delivered Quantity"
	 * ); return response; }
	 * 
	 * // check
	 * 
	 * if (Long.valueOf(deliveredQty) > totalOrderQty) {
	 * response.setStatusCode("204"); // response.setStatusDesc("Delivered Quantity
	 * Cannot Be Greater than Total // Ordered Quantity"); response.
	 * setStatusDesc("Delivered Quantity Cannot Be Greater than Total Ordered Quantity"
	 * ); return response; }
	 * 
	 * 
	 * 
	 * if (totalRejectedOrderQty != null && Long.valueOf(rejectQty) >
	 * totalRejectedOrderQty) { response.setStatusCode("206");
	 * response.setStatusDesc(
	 * "Rejected Quantity Cannot Be Greater than Total Ready to Delivered Quantity"
	 * ); return response; }
	 * 
	 * Long totalRcvQty = Long.valueOf(deliveredQty) + Long.valueOf(rejectQty);
	 * 
	 * if (Long.valueOf(totalRcvQty) < 0) { response.setStatusCode("213");
	 * response.setStatusDesc("Total Received Quantity Cannot Be Less Than Zero");
	 * return response; } if (totalRcvQty > totalOrderQty) {
	 * response.setStatusCode("207"); response.setStatusDesc(
	 * "Sum Of Delivered Quantity and Rejected Quantity Cannot Be Greater than Total Ordered Quantity"
	 * ); return response; }
	 * 
	 * 
	 * if (StringUtils.isNotBlank(deliveryType) &&
	 * StringUtils.equalsIgnoreCase(deliveryType, Constants.DELIVERY_TYPE_FINAL)) {
	 * response.setStatusCode("210"); response.
	 * setStatusDesc("Invalid delivery type. Delivery type can only be partial");
	 * return response; }
	 * 
	 * 
	 * if (Long.valueOf(deliveredQty) + Long.valueOf(rejectQty) >
	 * order.getTotalOrderQty()) { response.setStatusCode("209");
	 * response.setStatusDesc(
	 * "Sum Of Delivered Quantity and Rejected Quantity Cannot Be Greater than Total Ordered Quantity"
	 * ); return response; } else if (Long.valueOf(deliveredQty) ==
	 * order.getTotalOrderQty()) { deliveryType = Constants.DELIVERY_TYPE_FINAL; }
	 * else { deliveryType = Constants.DELIVERY_TYPE_PARTIAL;
	 *
	 * }
	 * 
	 * 
	 * // PartialOrderDelivery delivery = new PartialOrderDelivery();
	 * PartialOrderDeliveryByBrc brcDelivery = new PartialOrderDeliveryByBrc();
	 * 
	 * if (StringUtils.isNotBlank(order.getOrderId())) {
	 * delivery.setOrderId(order.getOrderId());
	 * brcDelivery.setOrderId(order.getOrderId()); }
	 * 
	 * if (NumberUtils.isNumber(deliveredQty)) {
	 * delivery.setDeliveredQty(tempTotalPartialDeliveryQty);
	 * brcDelivery.setDeliveredQty(tempTotalPartialDeliveryQty); //
	 * order.setReadyToDeliveredQty(Long.valueOf(deliveredQty));
	 * deliveryMap.put("deliveredQty", order.getDeliveredQty().toString()); }
	 * 
	 * if (NumberUtils.isNumber(rejectQty)) {
	 * delivery.setRejectedQty(Long.valueOf(rejectQty));
	 * brcDelivery.setRejectedQty(Long.valueOf(rejectQty)); //
	 * order.setReadyToRejectedQty(Long.valueOf(rejectQty));
	 * deliveryMap.put("rejectQty", rejectQty); }
	 * 
	 * if (StringUtils.isNotBlank(deliveryType)) {
	 * delivery.setDeliveryType(deliveryType);
	 * brcDelivery.setDeliveryType(deliveryType); }
	 * 
	 * delivery.setDeliveredBy(userProfileBean.getUser().getId());
	 * brcDelivery.setDeliveredBy(userProfileBean.getUser().getId());
	 * 
	 * delivery.setDeliveredByName(userProfileBean.getUser().getName());
	 * brcDelivery.setDeliveredByName(userProfileBean.getUser().getName());
	 * 
	 * delivery.setDeliveredByMobile(userProfileBean.getUser().getMobileNo());
	 * brcDelivery.setDeliveredByMobile(userProfileBean.getUser().getMobileNo());
	 * 
	 * delivery.setCreatedBy(userProfileBean.getUser().getName());
	 * brcDelivery.setCreatedBy(userProfileBean.getUser().getName());
	 * 
	 * delivery.setCreatedDate(new Date()); brcDelivery.setCreatedDate(new Date());
	 * 
	 * brcDelivery.setRemarks(remark);
	 * partialOrderDeliveryRepository.save(delivery);
	 * partialOrderDeliveryByBrcRepository.save(brcDelivery);
	 * 
	 * deliveryMap.put("orderStatusStr",
	 * CommonData.getInstance().mstOrderStatus.get(order.getOrderStatus()));
	 * response.setDeliveryData(deliveryMap);
	 * 
	 * order.setReadyToDeliveryDate(new Date()); //
	 * order.setReadyToDeliveredBy(userProfileBean.getUser().getId()); //
	 * order.setReadyToDeliveredByName(userProfileBean.getUser().getName()); //
	 * order.setReadyToDeliveredByMobile(userProfileBean.getUser().getMobileNo());
	 * 
	 * // order.setModifiedBy(userProfileBean.getUser().getUsername());
	 * order.setModifiedDate(new Date()); schoolUniformOrderRepository.save(order);
	 * } else { response.setStatusCode("208"); response.setStatusDesc(
	 * "Invalid Order Status. Delivery can happen only for those orders for which payment order issued for Advance Payment."
	 * ); return response; } } else { response.setStatusCode("201");
	 * response.setStatusDesc("Order ID is invalid"); return response; }
	 * 
	 * } catch (Exception e) { logger.error(
	 * "Exception Occured while fetching SRLM SHGs Information inside updateUniformOrder method "
	 * + e); response.setStatusCode("205");
	 * response.setStatusDesc("Other Reason Failure"); return response; }
	 * 
	 * response.setStatusCode("200");
	 * response.setStatusDesc("Uniform Delivery Details Updated Successfully !!!!");
	 * return response; }
	 */

}
