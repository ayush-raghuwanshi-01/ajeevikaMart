package com.mapit.sup.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.dao.UniformOrderDAO;
import com.mapit.sup.service.UniformOrderService;
import com.mapit.sup.service.UploadPDFResponseAdvancePaymentFlagService;

@Service
public class UploadPDFResponseAdvancePaymentFlagServiceImpl implements UploadPDFResponseAdvancePaymentFlagService {

	/*
	 * @Autowired UploadPDFResponseAdvancePaymentFlagRepository flagRepo;
	 * 
	 * @Autowired UploadPDFResponseAdvancePaymentRepository repo;
	 */

	@Autowired
	UniformOrderDAO uniformOrderDAO;

	//public static final Logger logger = LoggerFactory.getLogger(SBIPaymentServiceImpl.class);

	@Autowired
	CommonDAO commonDAO;

	@Autowired
	UniformOrderService uniformOrderService;

	/*
	 * @Autowired SchoolUniformOrderRepository schoolUniformOrderRepository;
	 */

	/*
	 * @Override public Response saveResponse(UploadResponseDTO[]
	 * uploadResponseDTOs) { Response response = new Response(); List<String> orders
	 * = new ArrayList<>(); // TODO Auto-generated method stub int flag = 0;
	 * 
	 * for (UploadResponseDTO uploadResponseDTO : uploadResponseDTOs) { try {
	 * 
	 * if (repo.existsByFileName(uploadResponseDTO.getFileName())) {
	 * SchoolUniformOrder order = schoolUniformOrderRepository
	 * .findByOrderId(uploadResponseDTO.getOrderId());
	 * UploadPDFResponseAdvancePaymentFlag entity = new
	 * UploadPDFResponseAdvancePaymentFlag();
	 * entity.setOrderDate(order.getOrderDate());
	 * entity.setOrderId(order.getOrderId());
	 * entity.setSessionId(order.getSessionId());
	 * entity.setDistrictDemographyId(order.getDistrictDemographyId());
	 * entity.setBlockDemographyId(order.getBlockDemographyId());
	 * entity.setSchCode(order.getSchCode());
	 * entity.setSchoolName(order.getSchoolName());
	 * entity.setDemographyId(order.getDemographyId());
	 * entity.setStateDemographyId(order.getStateDemographyId());
	 * entity.setLocalbodyDemographyId(order.getLocalbodyDemographyId());
	 * entity.setEducationblockDemographyId(order.getEducationblockDemographyId());
	 * entity.setIsUrban(order.getIsUrban());
	 * entity.setShgGroupCode(order.getShgGroupCode());
	 * entity.setShgName(order.getShgName());
	 * entity.setMobileNo(order.getMobileNo());
	 * entity.setPayVendorId(order.getPayVendorId());
	 * entity.setSubDepartmentId(order.getSubDepartmentId());
	 * entity.setBoyStudentCount(order.getBoyStudentCount());
	 * entity.setGirlStudentCount(order.getGirlStudentCount());
	 * entity.setTotalCount(order.getTotalCount());
	 * entity.setTotalOrderQty(order.getTotalOrderQty());
	 * entity.setUnitPrice(order.getUnitPrice());
	 * entity.setInitialReleaseAmount(order.getInitialReleaseAmount());
	 * entity.setOrderStatus(order.getOrderStatus());
	 * entity.setFinalReleaseAmount(order.getFinalReleaseAmount());
	 * entity.setPaidAmount(order.getPaidAmount());
	 * entity.setfPaymentAckDate(order.getfPaymentAckDate());
	 * entity.setDeliveryDate(order.getDeliveryDate());
	 * entity.setFileName(uploadResponseDTO.getFileName()); entity.setUploadDate(new
	 * Date());
	 * 
	 * entity.setAdvancePaymentStatus(uploadResponseDTO.getPaymentStatus());
	 * 
	 * // System.out.println(order.getOrderId());
	 * 
	 * // entity.setModifiedBy(user.getUsername()); entity.setModifiedDate(new
	 * Date());
	 * entity.setIsPaymentByDistrict(uploadResponseDTO.getIsPaymentByDistrict());
	 * System.out.println(order.getOrderId()); if
	 * (uploadResponseDTO.getPaymentStatus().equalsIgnoreCase("success"))
	 * flagRepo.save(entity); } else { flag = 1;
	 * orders.add(uploadResponseDTO.getOrderId()); response.setOrderIds(orders); }
	 * if (flag == 0) { response.setCode("200");
	 * response.setMessage(" Payment Status for given orders processed successfully"
	 * ); } if (flag == 1) { response.setCode("201");
	 * response.setMessage("File Name with given list of order not exist"); } }
	 * catch (Exception e) { flag = 3; orders.add(uploadResponseDTO.getOrderId());
	 * response.setOrderIds(orders);
	 * 
	 * } if (flag == 3) { response.setCode("203");
	 * response.setMessage("Given orderId's already updated"); }
	 * 
	 * } return response; }
	 */
	/*
	 * @Override public List<UploadPDFResponseAdvancePaymentFlag> findAll() { //
	 * TODO Auto-generated method stub return flagRepo.findAll(); }
	 * 
	 * @Override public List<UploadPDFResponseAdvancePaymentFlag>
	 * updatestatus(List<FinalSubmitPaymentStatusDto> statusDtoList) {
	 * List<UploadPDFResponseAdvancePaymentFlag> resp = new ArrayList<>();
	 * 
	 * for (FinalSubmitPaymentStatusDto req : statusDtoList) { if
	 * ("approved".equalsIgnoreCase(req.getControllerFinanceStatus())) {
	 * UploadPDFResponseAdvancePaymentFlag obj =
	 * flagRepo.findByOrderId(req.getOrderId()); if (!ObjectUtils.isEmpty(obj)) {
	 * obj.setControllerFinanceStatus(req.getControllerFinanceStatus());
	 * obj.setCheckerRemark(req.getCheckerRemark()); obj.setApproverFlag(false);
	 * resp.add(obj); } } }
	 * 
	 * if (!resp.isEmpty()) { return flagRepo.save(resp); } else { return
	 * Collections.emptyList(); } }
	 */

	/*
	 * @Override public int getUpdatedPaymentStatusCount(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap) { int rowCounts
	 * = 0; try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = uniformOrderDAO.getUpdatedPaymentStatusCounts(pageable,
	 * userProfileBean, DemographyBeanList, requestMap); } catch (Exception e) {
	 * e.printStackTrace(); //
	 * logger.error("Exception Occured while fetching getOrderInformation Counts " +
	 * e); } return rowCounts; }
	 */

	/*
	 * @Override public List<UploadPDFResponseAdvancePaymentFlagBean>
	 * getUpdatedPaymentStatusInformation(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap) {
	 * List<UploadPDFResponseAdvancePaymentFlagBean> beanList = new ArrayList<>();
	 * 
	 * try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * beanList = uniformOrderDAO.getUpdatedPaymentStatus(pageable, userProfileBean,
	 * DemographyBeanList, requestMap);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); //
	 * logger.error("Exception Occured while fetching SchoolUniformOrderBean List "
	 * + e); } return beanList; }
	 */

	/*
	 * @Override public int getUpdatedPaymentStatusCountForApproval(Pageable
	 * pageable, ProfileBean userProfileBean, Map<String, String> requestMap) { int
	 * rowCounts = 0; try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * rowCounts = uniformOrderDAO.getUpdatedPaymentStatusCountsApproval(pageable,
	 * userProfileBean, DemographyBeanList, requestMap); } catch (Exception e) {
	 * e.printStackTrace(); //
	 * logger.error("Exception Occured while fetching getOrderInformation Counts " +
	 * e); } return rowCounts; }
	 */

	/*
	 * @Override public List<UploadPDFResponseAdvancePaymentFlagBean>
	 * getUpdatedPaymentStatusInformationForApproval( Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap) {
	 * List<UploadPDFResponseAdvancePaymentFlagBean> beanList = new ArrayList<>();
	 * 
	 * try { // ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user); // fetch Search List //
	 * DemoGraphyJson json = //
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
	 * beanList = uniformOrderDAO.getUpdatedPaymentStatusApproval(pageable,
	 * userProfileBean, DemographyBeanList, requestMap);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); //
	 * logger.error("Exception Occured while fetching SchoolUniformOrderBean List "
	 * + e); } return beanList; }
	 */

	/*
	 * @Override public List<UploadPDFResponseAdvancePaymentFlag>
	 * approvedPaymentStatus( List<ApprovedPaymentStatusDto>
	 * approvedPaymentStatusDto) { List<UploadPDFResponseAdvancePaymentFlag> resp =
	 * new ArrayList<>();
	 * 
	 * for (ApprovedPaymentStatusDto req : approvedPaymentStatusDto) { if
	 * ("approved".equalsIgnoreCase(req.getIsApprovedByFinance())) {
	 * UploadPDFResponseAdvancePaymentFlag obj =
	 * flagRepo.findByOrderId(req.getOrderId()); if (!ObjectUtils.isEmpty(obj)) {
	 * obj.setIsApprovedByFinance(req.getIsApprovedByFinance());
	 * obj.setApproveRemark(req.getApproveRemark()); obj.setApproverFlag(true);
	 * 
	 * } else { obj.setApproverFlag(false); } resp.add(obj); } }
	 * 
	 * if (!resp.isEmpty()) { return flagRepo.save(resp); } else { return
	 * Collections.emptyList(); } }
	 * 
	 */
}
