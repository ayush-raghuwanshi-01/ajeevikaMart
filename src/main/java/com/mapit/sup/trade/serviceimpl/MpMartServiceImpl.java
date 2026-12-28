package com.mapit.sup.trade.serviceimpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.LocationBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.bean.SrlmSHGMemberBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.entity.SHGRegistrationDetails;
import com.mapit.sup.entity.SrlmSHG;
import com.mapit.sup.entity.SrlmShgMember;
import com.mapit.sup.entity.Users;
import com.mapit.sup.json.DemoGraphyJson;
import com.mapit.sup.json.ResponseDataTableJson;
import com.mapit.sup.repository.ShgRegistrationDetailsRepository;
import com.mapit.sup.repository.SrlmSHGRepository;
import com.mapit.sup.repository.SrlmShgMemberRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.DemographyService;
import com.mapit.sup.srlmOnWheels.dto.ApprovalRequestDto;
import com.mapit.sup.srlmOnWheels.dto.DistrictServiceRequestListDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceApprovalRequestDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceProviderDTO;
import com.mapit.sup.srlmOnWheels.dto.ServicesApprovalDTO;
import com.mapit.sup.srlmOnWheels.entity.DistrictServiceRequest;
import com.mapit.sup.srlmOnWheels.entity.ServiceProvider;
import com.mapit.sup.srlmOnWheels.entity.ServiceProviderServices;
import com.mapit.sup.srlmOnWheels.entity.ServiceRequestStatus;
import com.mapit.sup.srlmOnWheels.repository.DistrictServiceRequestRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceProviderRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceProviderServicesRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceRequestStatusRepository;
import com.mapit.sup.srlmOnWheels.service.SrlmOnWheelsService;
import com.mapit.sup.trade.bean.ActivityListBean;
import com.mapit.sup.trade.bean.ListBean;
import com.mapit.sup.trade.bean.ProductMappingBean;
import com.mapit.sup.trade.bean.ProductSHGMemberMappingBean;
import com.mapit.sup.trade.bean.ProductSupplierAttributeBean;
import com.mapit.sup.trade.bean.ProductSupplierMappingBean;
import com.mapit.sup.trade.bean.RequirementBean;
import com.mapit.sup.trade.bean.ShgSrlmMemberActivityBean;
import com.mapit.sup.trade.dao.MpMartDAO;
import com.mapit.sup.trade.entity.ActivityListEntity;
import com.mapit.sup.trade.entity.ActivitySubCategory;
import com.mapit.sup.trade.entity.ProductSHGMemberMapping;
import com.mapit.sup.trade.entity.ProductSupplierAttribute;
import com.mapit.sup.trade.entity.ProductSupplierMapping;
import com.mapit.sup.trade.entity.Requirement;
import com.mapit.sup.trade.entity.ShgSrlmMemberActivity;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.enums.WhatsappEvent;
import com.mapit.sup.trade.repository.ActivityCategoryRepository;
import com.mapit.sup.trade.repository.ActivityListRepository;
import com.mapit.sup.trade.repository.ActivitySubCategoryRepository;
import com.mapit.sup.trade.repository.MemberActivityRepository;
import com.mapit.sup.trade.repository.ProductSHGMemberMappingRepository;
import com.mapit.sup.trade.repository.ProductSupplierAttributeRepository;
import com.mapit.sup.trade.repository.RequirementryRepository;
import com.mapit.sup.trade.repository.SupplierProductMappingRepository;
import com.mapit.sup.trade.service.MpMartService;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.trade.service.SendWhatsappMessageNotifications;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@Service
public class MpMartServiceImpl implements MpMartService {
	public static final Logger logger = LoggerFactory.getLogger(MpMartServiceImpl.class);

	@Autowired
	MpMartDAO mpMartDAO;
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	DemographyService demographyService;

	@Autowired
	CommonDAO commonDAO;

	@Value("${document.upload.productImages}")
	private String baseUrl;

	@Autowired
	SupplierProductMappingRepository supplierProductMappingRepository;
	@Autowired
	RequirementryRepository requirementryRepository;
	@Autowired
	ProductSupplierAttributeRepository productSupplierAttributeRepository;
	@Autowired
	ConvertService cs;
	@Autowired
	SrlmSHGRepository srlmSHGRepository;
	@Autowired
	ProductSHGMemberMappingRepository psmRepository;
	@Autowired
	SrlmShgMemberRepository srlmShgMemberRepository;
	@Autowired
	MemberActivityRepository memberActivityRepository;
	@Autowired
	ActivityListRepository activityListRepository;
	@Autowired
	ActivitySubCategoryRepository activitySubCategoryRepository;
	@Autowired
	ActivityCategoryRepository activityCategoryRepository;
	@Autowired
	SendWhatsappMessageNotifications sendWhatsappMessageNotifications;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;

	@Autowired
	ShgRegistrationDetailsRepository shgRegistrationDetailsRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private SrlmOnWheelsService srlmOnWheelsService;
	
	@Autowired
	private ServiceProviderRepository serviceProviderRepository;
	
	@Autowired
	private ServiceProviderServicesRepository serviceProviderServicesRepository;
	
	
	@Autowired
	private DistrictServiceRequestRepository districtServiceRequestRepository;
	
	@Autowired
	private ServiceRequestStatusRepository serviceRequestStatusRepository;
	
	@Autowired
	private CommonService commonService;
	
	@Value("${document.upload.productImages}")
	private String baseUrl1;

	@Override
	public List<String> getAllSHGByNameOrCodeForProductMapping(ProfileBean userProfileBean, String query,
			String entityType) {

		List<String> beanList = null;
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
					userProfileBean.getOffice().getSubDepartment(), userProfileBean.getOffice().getDemography());
			List<DemographyBean> demographyBeanList = json.getAaData();

			if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
				beanList = mpMartDAO.getSRLMSHGsByNameOrCode(userProfileBean, demographyBeanList, query, entityType);
			}
//			}else if( userProfileBean!= null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
//				beanList = mpMartDAO.getSULMSHGsByNameOrCode(userProfileBean, DemographyBeanList,query) ;
//			}
//			else if( userProfileBean!= null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
//				beanList = shgDAO.getWCDSHGsByNameOrCode(userProfileBean, DemographyBeanList,query) ;
//			}
		} catch (Exception e) {
			logger.error(
					"Exception Occured while fetching SRLM SHGs Information inside getAllSHGByNameOrCode method:::: "
							+ e);
			logger.error(e.getMessage());
		}
		return beanList;
	}

	@Override
	public List<String> getAllSHGByNameOrCodeForProductMapping(String query) {

		List<String> beanList = null;
		try {
			beanList = mpMartDAO.getSRLMSHGsByNameOrCode(query);
		} catch (Exception e) {
			logger.error(
					"Exception Occured while fetching SRLM SHGs Information inside getAllSHGByNameOrCode method:::: "
							+ e);
			logger.error(e.getMessage());
		}
		return beanList;
	}

	@Override
	public int getSRLMSHGsProductListCount(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		int rowCounts = 0;
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json =
			// demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
			rowCounts = mpMartDAO.getSRLMSHGsInformationCounts(pageable, userProfileBean, DemographyBeanList,
					requestMap);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching Merchant List " + e);
		}
		return rowCounts;
	}

	@Override
	public int getSRLMSHGsProdReqListCount(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		int rowCounts = 0;
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json =
			// demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
			rowCounts = mpMartDAO.getSRLMSHGsReqCounts(pageable, userProfileBean, DemographyBeanList, requestMap);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching Merchant List " + e);
		}
		return rowCounts;
	}

	@Override
	public int getSRLMSHGsPendingReqListCount(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		int rowCounts = 0;
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json =
			// demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
			rowCounts = mpMartDAO.getSRLMSHGsPendingReqCounts(pageable, userProfileBean, DemographyBeanList,
					requestMap);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching Merchant List " + e);
		}
		return rowCounts;
	}

	@Override
	public int getSrlmMemberActivityListCount(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		int rowCounts = 0;
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json =
			// demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
			rowCounts = mpMartDAO.getSrlmMemberActivityListCount(pageable, userProfileBean, DemographyBeanList,
					requestMap);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching Merchant List " + e);
		}
		return rowCounts;
	}

	@Override
	public Long checkIfProductExist(ProductMappingBean pb) {

		ProductSupplierMapping psm = supplierProductMappingRepository
				.findActiveMapping(Long.parseLong(pb.getProductId()), pb.getShgGroupCode());
		//System.out.println("psm="+psm);
		if (psm == null) {
			return 0L;
		}

		Long existingProductId = psm.getProductMaster().getId();
		String existingShgCode = psm.getSupplierId(); // supplierId is shgGroupCode
		Long existingCategoryId = psm.getProductMaster().getCategory().getParentId();
		Long existingSubCategoryId = psm.getProductMaster().getCategory().getId();

		if (Long.parseLong(pb.getProductId()) == existingProductId && pb.getShgGroupCode().equals(existingShgCode)
				&& Long.parseLong(pb.getCategoryId()) == existingCategoryId
				&& Long.parseLong(pb.getSubCategoryId()) == existingSubCategoryId) {
			return 1L;

		}

		return 0L;

	}

	@Override
	public List<ProductSupplierMappingBean> getMySHGProductList(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<ProductSupplierMappingBean> beanList = new ArrayList<>();
		try {
			List<DemographyBean> DemographyBeanList = new ArrayList<>();
			beanList = mpMartDAO.getMySHGProductInformation(pageable, userProfileBean, DemographyBeanList, requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching MY SHG Product List " + e, e);
		}
		return beanList;
	}

	@Override
	public int getMySHGProductListCount(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		int rowCounts = 0;
		try {
			List<DemographyBean> DemographyBeanList = new ArrayList<>();
			rowCounts = mpMartDAO.getMySHGInformationCounts(pageable, userProfileBean, DemographyBeanList, requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching MY SHG Product Count " + e, e);
		}
		return rowCounts;
	}

	@Override
	public List<ProductSupplierMappingBean> getSRLMSHGsProductList(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<ProductSupplierMappingBean> beanList = new ArrayList<>();
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
			// userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<>();// json.getAaData();
			beanList = mpMartDAO.getSRLMSHGsProductInformation(pageable, userProfileBean, DemographyBeanList,
					requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM SHGs Information " + e);
		}
		return beanList;
	}

	@Override
	public List<RequirementBean> getSRLMSHGsProdReqList(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<RequirementBean> beanList = new ArrayList<>();
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
			// userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<>();// json.getAaData();
			beanList = mpMartDAO.getSRLMSHGsRequirementInformation(pageable, userProfileBean, DemographyBeanList,
					requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM SHGs Information " + e);
		}
		return beanList;
	}

	@Override
	public List<RequirementBean> getSRLMSHGsPendingReqList(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<RequirementBean> beanList = new ArrayList<>();
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
			// userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<>();// json.getAaData();
			beanList = mpMartDAO.getSRLMSHGsPendingInformation(pageable, userProfileBean, DemographyBeanList,
					requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM SHGs Information " + e);
		}
		return beanList;
	}

	@Override
	public List<ShgSrlmMemberActivityBean> getSrlmMemberActivityList(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<ShgSrlmMemberActivityBean> beanList = new ArrayList<>();
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
			// userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<>();// json.getAaData();
			beanList = mpMartDAO.getSrlmMemberActivityList(pageable, userProfileBean, DemographyBeanList, requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM SHGs Information " + e);
		}
		return beanList;
	}

	@Transactional
	@Override
	public String updateSHGProductList(Map<String, String> requestMap, ProfileBean userProfileBean) {

		Long shgCode = Long.parseLong(requestMap.get("shgCode"));
		String approveRemark = requestMap.get("approveRemark");
		String decision = requestMap.get("decision");
		try {
			if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
				// update for SRLM
				Optional<ProductSupplierMapping> o = supplierProductMappingRepository.findById(shgCode);
				if (o.isPresent()) {
					ProductSupplierMapping shg = o.get();
					shg.setStatusCode(decision);

					String role = userProfileBean.getOffice().getDemography().getDemographyTypeBean()
							.getDemographyTypeName();

					if (role.equalsIgnoreCase("BLOCK")) {
						shg.setRemarkByBlock(approveRemark);
					}

					else if (role.equalsIgnoreCase("DISTRICT")) {
						shg.setRemarkByDistrict(approveRemark);
					}

					else if (role.equalsIgnoreCase("STATE")) {
						shg.setRemarkByState(approveRemark);
						//*************SHG Product Published whatsapp + SMS******************
						if ("7".equals(shg.getStatusCode())) {
						SHGRegistrationDetails srlmshg =shgRegistrationDetailsRepository.findByShgGroupCode(shg.getSupplierId());
						String mobileNo=srlmshg != null ? srlmshg.getMobileNo() : null;
						String userName="SHG"+shg.getSupplierId();
						String productName=shg.getProductMaster() != null ? shg.getProductMaster().getProductName() : "";
						 logger.info("sendWhatsappMessage CALLED | event={} | lang={} | mobile={} | vars={}",
								    WhatsappEvent.SHG_PRODUCT_PUBLISHED,
								    "en",
								    mobileNo,
								    Arrays.asList(userName,productName)
								);
						 try {
							 sendWhatsappMessageNotifications.sendWhatsappMessage(
							        WhatsappEvent.SHG_PRODUCT_PUBLISHED,
							        "en",
							        mobileNo,
							        Arrays.asList(userName,productName)
							);
						 } catch (Exception waEx) {
							 logger.error("Failed WhatsApp SHG_PRODUCT_PUBLISHED for mappingId={}", shg.getId(), waEx);
						 }
						 try {
							 if (StringUtils.isNotBlank(mobileNo)) {
								 sendSmsMessageNotifications.sendSmsMessage(
										 SmsEvent.SHG_PRODUCT_PUBLISHED,
										 "en",
										 mobileNo,
										 Arrays.asList(userName, productName != null ? productName : ""));
							 }
						 } catch (Exception smsEx) {
							 logger.error("Failed SMS SHG_PRODUCT_PUBLISHED for mappingId={}", shg.getId(), smsEx);
						 }
						}
						//****************************************************************
					}

					supplierProductMappingRepository.save(shg);

					// Reject SMS at block / district / state
					if ("1".equals(decision) || "3".equals(decision) || "5".equals(decision)) {
						try {
							SHGRegistrationDetails srlmshg =
									shgRegistrationDetailsRepository.findByShgGroupCode(shg.getSupplierId());
							String mobileNo = srlmshg != null ? srlmshg.getMobileNo() : null;
							String productName = shg.getProductMaster() != null
									? shg.getProductMaster().getProductName()
									: "";
							String levelLabel = "Block";
							if ("3".equals(decision)) {
								levelLabel = "District";
							} else if ("5".equals(decision)) {
								levelLabel = "State";
							}
							if (StringUtils.isNotBlank(mobileNo)) {
								sendSmsMessageNotifications.sendSmsMessage(
										SmsEvent.SHG_PRODUCT_MAPPING_REJECTED,
										"en",
										mobileNo,
										Arrays.asList(
												productName != null ? productName : "",
												levelLabel));
							}
						} catch (Exception smsEx) {
							logger.error("Failed SMS SHG_PRODUCT_MAPPING_REJECTED for mappingId={}", shg.getId(), smsEx);
						}
					}
				}

			}

		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM SHGs Information inisde updateSHG method :::: " + e);
			return Constants.DEFAULT_ERROR_RESPONSE;
		}
		return null;
	}

	@Transactional
	@Override
	public String updateRequirementList(Map<String, String> requestMap, ProfileBean userProfileBean) {

		Long shgCode = Long.parseLong(requestMap.get("shgCode"));
		String approveRemark = requestMap.get("approveRemark");
		String decision = requestMap.get("decision");
		try {
			if (userProfileBean != null && userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
				// update for SRLM
				Optional<Requirement> req = requirementryRepository.findById(shgCode);
				if (req.isPresent()) {
					Requirement r = req.get();
					r.setStatus(Long.parseLong(decision));
					requirementryRepository.save(r);
				}

			}

		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM SHGs Information inisde updateSHG method :::: " + e);
			return Constants.DEFAULT_ERROR_RESPONSE;
		}
		return null;
	}
//	@Override
//	public ProductMappingBean getSHGProductDetails(Long productId) {
//		System.out.println("productId 1 "+productId);
//		ProductMappingBean bean = new ProductMappingBean();
//		ProductSupplierMapping entity =supplierProductMappingRepository.findById(productId);
//			System.out.println(supplierProductMappingRepository.findById(productId));
//		
//	
//		if(entity!=null)
//		{	System.out.println("productId 3 "+productId);
//			bean.setProductCreators(entity.getCreatedBy());
//			System.out.println("productId 4 "+productId);
//			String description = (entity.getDescription()!=null)?entity.getDescription():"";
//			System.out.println("productId 5 "+productId);
//			if(entity.getProductMaster().getMetaDescription()!=null) {
//			bean.setProductDescription( description +"  "+entity.getProductMaster().getMetaDescription());
//			}else {
//				bean.setProductDescription(description);
//			}
//
//			bean.setProductMRP(entity.getPriceMRP()+"");
//			bean.setProductMSP(entity.getPriceMSP()+"");
//			bean.setAvailableQuantity(entity.getQunatity()+"");
//			bean.setProductKeyWords(entity.getKeywords()+"");
//		/////	List<ProductSupplierAttribute> listAttribute=productSupplierAttributeRepository.findByProductSupplierMapping(entity);
//		///	bean.setProductSupplierAttribute(listAttribute);
//			bean.setImgStr1(entity.getImage1()+"");
//			bean.setImgStr2(entity.getImage2()+"");
//			bean.setImgStr3(entity.getImage3()+"");
//			bean.setImgStr4(entity.getImage4()+"");
//			bean.setImgStr5(entity.getImage5()+"");
//			bean.setUnitName(entity.getUnit().getName()+"");
//			bean.setNotificationMobileNo(entity.getNotificationMobileNo()+"");
//			if(entity.getProductMaster().getMetaTitle()!=null)
//			bean.setProductName(entity.getProductMaster().getProductName()+entity.getProductMaster().getMetaTitle()+"");
//			else
//				bean.setProductName(entity.getProductMaster().getProductName()+"");
//			bean.setCategoryName(entity.getProductMaster().getCategory().getCategoryName()+"");
//			bean.setImgStr6(entity.getImage1()+"");
//			
//			SrlmSHG ent= srlmSHGRepository.findByShgGroupCode(entity.getSupplierId()+"");
//			SrlmShgBean srlmShgBean = cs.srlmShgEntityToBean(ent) ;
//
//
//			if(srlmShgBean.getNewMobileNo()!=null && !StringUtils.isEmpty(srlmShgBean.getNewMobileNo())){
//				srlmShgBean.setMobileNo(srlmShgBean.getNewMobileNo()+"");
//			}
//
//
//			if(bean.getNotificationMobileNo()!=null && !StringUtils.isEmpty(bean.getNotificationMobileNo())) {
//				srlmShgBean.setNewMobileNo(bean.getNotificationMobileNo()+"");
//				srlmShgBean.setMobileNo(bean.getNotificationMobileNo()+"");
//			}
//			
//			
//			bean.setShgBean(srlmShgBean);
//
//			System.out.println("productId 6 "+productId);
//
//			String	baseUrl =   "/school/mpmart/downloadImg" + "/" + entity.getId();
//			//String	baseUrl =baseUrl1 + "/"+ entity.getId();
//
//			if (entity.getImage1() != null) {
//				bean.setImgStr1(baseUrl + "/1");
//				bean.setImgStr6(baseUrl + "/1");
//			}
//			if (entity.getImage2() != null) {
//				bean.setImgStr2(baseUrl + "/2");
//			}
//			if (entity.getImage3() != null) {
//				bean.setImgStr3(baseUrl + "/3");
//			}
//			if (entity.getImage4() != null) {
//				bean.setImgStr4(baseUrl + "/4");
//			}
//			if (entity.getImage5() != null) {
//				bean.setImgStr5(baseUrl + "/5");
//			}
//
//			//bean.setListSrlmSHGMember(getSHGProductMember(entity.getId(),entity.getSupplierId()));
//
//		}
//		System.out.println("productId 7 "+productId);
//		return bean;
//	}

	@Override
	public ProductMappingBean getSHGProductDetails(Long productId) {

		ProductMappingBean bean = new ProductMappingBean();
		Optional<ProductSupplierMapping> o = supplierProductMappingRepository.findById(productId);

		if (o.isPresent()) {
			ProductSupplierMapping entity = o.get();
			bean.setProductCreators(entity.getCreatedBy());

			String description = (entity.getDescription() != null) ? entity.getDescription() : "";
			if(description != null) {
			bean.setProductDescription(description);
			}
//			if (entity.getProductMaster().getMetaDescription() != null) {
//				bean.setProductDescription(description + "  " + entity.getProductMaster().getMetaDescription());
//			} else {
//				bean.setProductDescription(description);
//			}

			bean.setProductMRP(entity.getPriceMRP() + "");
			bean.setProductMSP(entity.getPriceMSP() + "");
			bean.setAvailableQuantity(entity.getQunatity() + "");
			bean.setProductKeyWords(entity.getKeywords() + "");
			bean.setFlipkartProductLink(entity.getFlipkartProductLink());
			bean.setAmazonProductLink(entity.getAmazonProductLink());
			bean.setOtherEcommerceLink(entity.getOtherEcommerceLink());
//				List<ProductSupplierAttribute> listAttribute=productSupplierAttributeRepository.findByProductSupplierMapping(entity);
//				bean.setProductSupplierAttribute(listAttribute);
			List<ProductSupplierAttribute> listAttribute = productSupplierAttributeRepository
					.findByProductSupplierMapping(entity);

			List<ProductSupplierAttributeBean> attrBeanList = new ArrayList<>();

			for (ProductSupplierAttribute attr : listAttribute) {

				ProductSupplierAttributeBean ab = new ProductSupplierAttributeBean();
				ab.setAttributeName(attr.getAttributeName());
				ab.setAttributeValue(attr.getAttributeValue());

				attrBeanList.add(ab);
			}

			bean.setProductSupplierAttributes(attrBeanList);

			bean.setImgStr1(entity.getImage1() + "");
			bean.setImgStr2(entity.getImage2() + "");
			bean.setImgStr3(entity.getImage3() + "");
			bean.setImgStr4(entity.getImage4() + "");
			bean.setImgStr5(entity.getImage5() + "");
			bean.setUnitName(entity.getUnit().getName() + "");
			bean.setNotificationMobileNo(entity.getNotificationMobileNo() + "");
			if (entity.getProductMaster().getMetaTitle() != null)
				bean.setProductName(
						//entity.getProductMaster().getProductName() + entity.getProductMaster().getMetaTitle() + "");
						entity.getProductMaster().getProductName() + "");
			else
				bean.setProductName(entity.getProductMaster().getProductName() + "");
			bean.setCategoryName(entity.getProductMaster().getCategory().getCategoryName() + "");
			bean.setCategoryNameHindi(entity.getProductMaster().getCategory().getCategoryNameHindi());
			bean.setProductNameHindi(entity.getProductMaster().getProductNameHindi());
			bean.setHindiName(entity.getProductMaster().getProductNameHindi());
			bean.setImgStr6(entity.getImage1() + "");

			SrlmSHG ent = srlmSHGRepository.findByShgGroupCode(entity.getSupplierId() + "");
//		SrlmShgBean srlmShgBean = cs.srlmShgEntityToBean(ent) ;
			//

			// ent.newMobileNo se
			if (ent.getNewMobileNo() != null && !StringUtils.isEmpty(ent.getNewMobileNo())) {
				ent.setMobileNo(ent.getNewMobileNo());
				bean.setMobileNo(ent.getMobileNo());
			}

			// notificationMobileNo se
			if (bean.getNotificationMobileNo() != null && !StringUtils.isEmpty(bean.getNotificationMobileNo())) {

				ent.setNewMobileNo(bean.getNotificationMobileNo());
				bean.setNewMobileNo(ent.getNewMobileNo());

				ent.setMobileNo(bean.getNotificationMobileNo());
				bean.setMobileNo(ent.getMobileNo());
			}

			if (ent.getGroupName() != null) {
				bean.setGroupName(ent.getGroupName());
			}
			bean.setProductCreators(description);

//				if(srlmShgBean.getNewMobileNo()!=null && !StringUtils.isEmpty(srlmShgBean.getNewMobileNo())){
//					srlmShgBean.setMobileNo(srlmShgBean.getNewMobileNo()+"");
//				}
			//
			//
//				if(bean.getNotificationMobileNo()!=null && !StringUtils.isEmpty(bean.getNotificationMobileNo())) {
//					srlmShgBean.setNewMobileNo(bean.getNotificationMobileNo()+"");
//					srlmShgBean.setMobileNo(bean.getNotificationMobileNo()+"");
//				}
//				
//				

			// String baseUrl = "/school/mpmart/downloadImg" + "/" + entity.getId();
			String baseUrl = baseUrl1 + "/" + entity.getId();

			if (entity.getImage1() != null && !entity.getImage1().trim().isEmpty()) {
				bean.setImgStr1("/product-images/" + entity.getImage1());
				bean.setImgStr6("/product-images/" + entity.getImage1());
			} else {
				bean.setImgStr1(null);
				bean.setImgStr6(null);
			}

			if (entity.getImage2() != null && !entity.getImage2().trim().isEmpty()) {
				bean.setImgStr2("/product-images/" + entity.getImage2());
			} else {
				bean.setImgStr2(null);
			}

			if (entity.getImage3() != null && !entity.getImage3().trim().isEmpty()) {
				bean.setImgStr3("/product-images/" + entity.getImage3());
			} else {
				bean.setImgStr3(null);
			}

			if (entity.getImage4() != null && !entity.getImage4().trim().isEmpty()) {
				bean.setImgStr4("/product-images/" + entity.getImage4());
			} else {
				bean.setImgStr4(null);
			}

			if (entity.getImage5() != null && !entity.getImage5().trim().isEmpty()) {
				bean.setImgStr5("/product-images/" + entity.getImage5());
			} else {
				bean.setImgStr5(null);
			}

			// bean.setListSrlmSHGMember(getSHGProductMember(entity.getId(),entity.getSupplierId()));
		}

		return bean;
	}

	@Override
	public ProductMappingBean getSHGProductDetailsForEdit(String productId) {
		ProductMappingBean bean = new ProductMappingBean();
		Optional<ProductSupplierMapping> o = supplierProductMappingRepository.findById(Long.parseLong(productId));
		
		if(o.isPresent()) {
			
		
		ProductSupplierMapping entity = o.get();
		if (entity != null) {
			bean.setProductCreators(entity.getCreatedBy());
			if (entity.getProductMaster().getMetaDescription() != null)
				bean.setProductDescription(entity.getDescription());
			else
				bean.setProductDescription(entity.getDescription());
			if (entity.getPriceMRP() == null) {
				bean.setProductMRP("0.00");
			} else {
				bean.setProductMRP(entity.getPriceMRP() + "");
			}
			if (entity.getPriceMSP() == null) {
				bean.setProductMSP("0.00");
			} else {
				bean.setProductMSP(entity.getPriceMSP() + "");
			}
			if (entity.getQunatity() == null) {
				bean.setAvailableQuantity("0.00");
			} else {
				bean.setAvailableQuantity(entity.getQunatity() + "");
			}

			bean.setProductKeyWords(entity.getKeywords());
			bean.setId(entity.getId());
			bean.setNotificationMobileNo(entity.getNotificationMobileNo());
			List<ProductSupplierAttribute> listAttribute = productSupplierAttributeRepository
					.findByProductSupplierMapping(entity);

			int i = 1;

			for (ProductSupplierAttribute attri : listAttribute) {
				if (i == 1) {
					bean.setAttribute1(attri.getAttributeName());
					bean.setAttributeValue1(attri.getAttributeValue());

				}
				if (i == 2) {
					bean.setAttribute2(attri.getAttributeName());
					bean.setAttributeValue2(attri.getAttributeValue());

				}
				if (i == 3) {
					bean.setAttribute3(attri.getAttributeName());
					bean.setAttributeValue3(attri.getAttributeValue());

				}
				if (i == 4) {
					bean.setAttribute4(attri.getAttributeName());
					bean.setAttributeValue4(attri.getAttributeValue());

				}
				if (i == 5) {
					bean.setAttribute5(attri.getAttributeName());
					bean.setAttributeValue5(attri.getAttributeValue());

				}
				if (i == 6) {
					bean.setAttribute6(attri.getAttributeName());
					bean.setAttributeValue6(attri.getAttributeValue());

				}
				if (i == 7) {
					bean.setAttribute7(attri.getAttributeName());
					bean.setAttributeValue7(attri.getAttributeValue());

				}
				if (i == 8) {
					bean.setAttribute8(attri.getAttributeName());
					bean.setAttributeValue8(attri.getAttributeValue());

				}
				if (i == 9) {
					bean.setAttribute9(attri.getAttributeName());
					bean.setAttributeValue9(attri.getAttributeValue());

				}
				if (i == 10) {
					bean.setAttribute10(attri.getAttributeName());
					bean.setAttributeValue10(attri.getAttributeValue());

				}
				i++;
			}
			bean.setImgStr1(entity.getImage1());
			bean.setImgStr2(entity.getImage2());
			bean.setImgStr3(entity.getImage3());
			bean.setImgStr4(entity.getImage4());
			bean.setImgStr5(entity.getImage5());
			bean.setUnitName(entity.getUnit().getName());
			if (entity.getProductMaster().getMetaTitle() != null)
				bean.setProductName(
						entity.getProductMaster().getProductName() + entity.getProductMaster().getMetaTitle());
			else
				bean.setProductName(entity.getProductMaster().getProductName());
			bean.setCategoryName(entity.getProductMaster().getCategory().getCategoryName());
			bean.setImgStr6(entity.getImage1());
			//// SrlmSHG ent=
			//// srlmSHGRepository.findByShgGroupCode(entity.getSupplierId()+"");
			// bean.setShgBean(cs.srlmShgEntityToBean(ent));
			bean.setUnitId(entity.getUnit().getId());

			bean.setFlipkartProductLink(entity.getFlipkartProductLink());
			bean.setAmazonProductLink(entity.getAmazonProductLink());
			bean.setOtherEcommerceLink(entity.getOtherEcommerceLink());

			bean.setProductMetaTag(entity.getProductMetaTag());
			bean.setEntityType(entity.getSupplierEntityType());
			bean.setNewArrival(entity.getIsNewArrival());
			bean.setNewArrivalFrom(entity.getFromDate());
			bean.setNewArrivalTill(entity.getToDate());
			bean.setNewArrivalFromStr(SUPUtil.convertDateToString(entity.getFromDate(), Constants.DATE_FORMAT_SQL));
			bean.setNewArrivalTillStr(SUPUtil.convertDateToString(entity.getToDate(), Constants.DATE_FORMAT_SQL));

			bean.setNewArrivalImgStr(entity.getNewArrivalImage());

//			String	baseUrl =baseUrl1 + "/"+ entity.getId();
//			//String	baseUrl =   "/school/mpmart/downloadImg" + "/" + entity.getId();
//
//			if (entity.getImage1() != null) {
//				bean.setImgStr1(baseUrl + "/1");
//				bean.setImgStr6(baseUrl + "/1");
//			}
//			if (entity.getImage2() != null) {
//				bean.setImgStr2(baseUrl + "/2");
//			}
//			if (entity.getImage3() != null) {
//				bean.setImgStr3(baseUrl + "/3");
//			}
//			if (entity.getImage4() != null) {
//				bean.setImgStr4(baseUrl + "/4");
//			}
//			if (entity.getImage5() != null) {
//				bean.setImgStr5(baseUrl + "/5");
//			}
//
//			if (entity.getNewArrivalImage() != null) {
//				bean.setNewArrivalImgStr(baseUrl + "/NA");
//			}

			String baseUrl = baseUrl1 + "/" + entity.getId();

			if (entity.getImage1() != null && !entity.getImage1().trim().isEmpty()) {
				bean.setImgStr1("/product-images/" + entity.getImage1());
				bean.setImgStr6("/product-images/" + entity.getImage1());
			} else {
				bean.setImgStr1(null);
				bean.setImgStr6(null);
			}

			if (entity.getImage2() != null && !entity.getImage2().trim().isEmpty()) {
				bean.setImgStr2("/product-images/" + entity.getImage2());
			} else {
				bean.setImgStr2(null);
			}

			if (entity.getImage3() != null && !entity.getImage3().trim().isEmpty()) {
				bean.setImgStr3("/product-images/" + entity.getImage3());
			} else {
				bean.setImgStr3(null);
			}

			if (entity.getImage4() != null && !entity.getImage4().trim().isEmpty()) {
				bean.setImgStr4("/product-images/" + entity.getImage4());
			} else {
				bean.setImgStr4(null);
			}

			if (entity.getImage5() != null && !entity.getImage5().trim().isEmpty()) {
				bean.setImgStr5("/product-images/" + entity.getImage5());
			} else {
				bean.setImgStr5(null);
			}

//			if (entity.getNewArrivalImage() != null && !entity.getNewArrivalImage().trim().isEmpty()) {
//			    bean.setNewArrivalImgStr("/product-images/" + entity.getNewArrivalImg());
//			} else {
//			    bean.setNewArrivalImgStr(null);
//			}

			// bean.setListSrlmSHGMember(getSHGProductMember(entity.getId(),entity.getSupplierId()));

		}
	}
		return bean;
	}

	@Override
	public List<RequirementBean> getRequirementDetailsProduct(Long productId) {
		List<RequirementBean> beanList = new ArrayList<RequirementBean>();

		List<Requirement> entity = requirementryRepository.findByProductSupplierMapping(productId);
		if (entity != null) {
			for (Requirement req : entity) {
				RequirementBean bean = new RequirementBean();
				bean.setDescription(req.getDescription());
				bean.setPrice(req.getPrice());
				bean.setQuantity(req.getQuantity());
				bean.setCustomerName(req.getCustomer().getFirstName());
				bean.setCustomerEmail(req.getCustomer().getEmailId());
				bean.setCustomerMob(req.getCustomer().getMobileNo());
				beanList.add(bean);
			}

		}
		return beanList;
	}

	private List<SrlmSHGMemberBean> getSHGProductMember(Long id, Long supplierId) {
		List<SrlmSHGMemberBean> beanList = new ArrayList<SrlmSHGMemberBean>();
		List<ProductSHGMemberMapping> listMember = psmRepository.findByProductIdAndShgGroupCode(id, supplierId);
		if (listMember != null) {
			for (ProductSHGMemberMapping member : listMember) {
				beanList.add(cs.srlmShgMemberEntityToBean(
						srlmShgMemberRepository.findByShgMemberCode(member.getMemberId().toString())));
			}
		}

		return beanList;
	}

	@Override
	public List<ProductSHGMemberMappingBean> fetchSrlmSHGMemberByShgGroupCodeProduct(Long shgGroupCode, Long proId) {
		List<ProductSHGMemberMappingBean> listSrlmShgMemberBean = new ArrayList<>();
		try {
			if (shgGroupCode != null) {
				List<ProductSHGMemberMapping> listSrlmShgMemberProduct = psmRepository
						.findByProductIdAndShgGroupCode(proId, shgGroupCode);
				List<SrlmShgMember> listSrlmShgMember = srlmShgMemberRepository
						.findByShgGroupCode(shgGroupCode.toString());
				if (listSrlmShgMemberBean != null) {
					for (ProductSHGMemberMapping srlmShgMember : listSrlmShgMemberProduct) {
						for (SrlmShgMember member : listSrlmShgMember) {
							if (member.getShgMemberCode().equals(srlmShgMember.getMemberId().toString())) {
								ProductSHGMemberMappingBean bean = new ProductSHGMemberMappingBean();
								bean.setId(member.getId());
								bean.setMemberId(Long.parseLong(member.getShgMemberCode()));
								bean.setMemberName(member.getMemberName());
								listSrlmShgMemberBean.add(bean);
							}
						}

					}

				}
			}
		} catch (Exception e) {
			logger.error("Exception Occured while fetching Srlm SHG Member By ShgGroupCode " + e);
		}
		return listSrlmShgMemberBean;
	}

	/*
	 * public ProductSHGMemberMappingBean
	 * srlmShgMemberEntityToBean(ProductSHGMemberMapping entity) {
	 * ProductSHGMemberMappingBean bean = new ProductSHGMemberMappingBean();
	 * bean.setId(entity.getId()); bean.setMemberId(entity.getMemberId());
	 * bean.setProductId(entity.getProductId());
	 * bean.setShgGroupCode(entity.getShgGroupCode()); SrlmShgMember memberName =
	 * srlmShgMemberRepository.findByShgMemberCode(entity.getMemberId().toString());
	 * bean.setMemberName(memberName.getMemberName()); return bean; }
	 */
	@Override
	public String deleteUser(Long activityId, Long memberCode) {

		try {
			ShgSrlmMemberActivity entity = memberActivityRepository.findByActivityIdAndMemberCodeAndIsActive(activityId,
					memberCode, "1");
			if (entity != null) {
				entity.setIsActive("0");
				memberActivityRepository.save(entity);
			}
			return null;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return Constants.ERROR_DELETING_DATA;
		}
	}

	@Override
	public String addPreviousMemberIncome(SrlmSHGMemberBean bean) {

		try {
			SrlmShgMember entity = srlmShgMemberRepository.findByShgMemberCode(bean.getShgMemberCode());
			if (entity != null) {
				entity.setPreviousIncome(bean.getPreviousIncome());
				srlmShgMemberRepository.save(entity);
			}
			return null;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return Constants.ERROR_DELETING_DATA;
		}
	}

	@Override
	public ListBean getAllActivities(Pageable pageable, String name, String status) {
		ListBean bean = null;

		if ("".equals(status)) {
			status = null;
		}
		try {
			Page<ActivityListEntity> products = null;
			if (!StringUtils.isEmpty(name)) {
				products = activityListRepository.findByActivityName(pageable, name);
			} else {
				products = activityListRepository.findAll(pageable);
			}
			if (products != null) {
				List<ActivityListEntity> entityList = products.getContent();
				bean = new ListBean();
				bean.setiTotalDisplayRecords(products.getTotalElements());
				bean.setiTotalRecords(activityListRepository.count());
				List<ActivityListBean> d = entityList.stream()
						.map(category -> modelMapper.map(category, ActivityListBean.class))
						.collect(Collectors.toList());
				List<ActivityListBean> list = new ArrayList<ActivityListBean>();
				Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());
				for (ActivityListBean bean1 : d) {
					index = index + 1;
					bean1.setIndex(index);
					list.add(bean1);
				}
				bean.setAaData(list);

			}
			return bean;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return bean;
		}
	}

	@Override
	public ResponseObject addActivity(HttpServletRequest request, ActivityListBean bean) throws Exception {
		ResponseObject responseObject = new ResponseObject();
		try {
			ActivityListEntity activity = modelMapper.map(bean, ActivityListEntity.class);
			Optional<ActivitySubCategory> category = activitySubCategoryRepository
					.findById(Long.parseLong(bean.getSubCategoryId()));
			if (category.isPresent()) {
				activity.setSubCategoryId(category.get().getId() + "");
			}

//			if (bean.getImg1() != null ) {
//				File dir = new File(productImagesPath + File.separator + bean.getProductName());
//
//				if (bean.getImg1() != null) {
//
//					if (dir.exists()) {
//						File img1 = new File(dir.getAbsolutePath() + File.separator + bean.getImg1());
//						if (img1.exists()) {
//							img1.delete();
//						}
//					}
//
//					String fileName1 = "";
//					try {
//						fileName1 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(bean.getProductName()),
//								bean.getImg1());
//					} catch (SUPBusinessException e) {
//						 //TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//					product.setDefaultImage(fileName1);
//
//
//			}
//			}
			activityListRepository.save(activity);
			responseObject.setSuccessMessage("Product added successfully");
			logger.info("Activity added successfully {}", activity.getId());
		} catch (Exception e) {
			logger.error("Error in add Activity {}", e);
		}
		return responseObject;

	}

	@Override
	public ActivityListBean getActivity(String id) {

		ActivityListBean bean = new ActivityListBean();
		Optional<ActivityListEntity> o = activityListRepository.findById(Long.parseLong(id));
		if (o.isPresent()) {
			ActivityListEntity act = o.get();
			bean.setSubCategoryId(act.getSubCategoryId());
			Optional<ActivitySubCategory> ocat = activitySubCategoryRepository.findById(Long.parseLong(act.getSubCategoryId()));
			if(ocat.isPresent()){
				ActivitySubCategory cat = ocat.get();
				bean.setCategoryId(cat.getCategoryId());
			}
			bean.setActivityName(act.getActivityName());
			
			bean.setStatus(act.getStatus());
			bean.setMetaDescription(act.getMetaDescription());
			bean.setMetaKeywords(act.getMetaKeywords());
			bean.setMetaTitle(act.getMetaTitle());
			bean.setId(act.getId());
			// size= Bean.getListSrlmSHGMember().size();
			// Bean.setSize(size);
		}
		return bean;
	}

	@Override
	public ResponseObject editActivity(HttpServletRequest request, ActivityListBean bean) throws Exception {
		ResponseObject responseObject = new ResponseObject();
		try {
			ActivityListEntity act = modelMapper.map(bean, ActivityListEntity.class);

			// if(bean.getSubCategoryId()!=null) {
			// Category cat =categoryRepository.findById(bean.getSubCategoryId());
			// product.setCategory(cat);
			// }
//			if (bean.getImg1() != null ) {
//				File dir = new File(categoryImagesPath + File.separator + bean.getCategoryName());
//
//				if (bean.getImg1() != null) {
//
//					if (dir.exists()) {
//						File img1 = new File(dir.getAbsolutePath() + File.separator + bean.getImg1());
//						if (img1.exists()) {
//							img1.delete();
//						}
//					}
//
//					String fileName1 = "";
//					try {
//						fileName1 = SUPUtil.saveFileUnq(categoryImagesPath + File.separator, String.valueOf(bean.getCategoryName()),
//								bean.getImg1());
//					} catch (SUPBusinessException e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//					category.setDefaultImage(fileName1);
//
//
//				}
//			}
			activityListRepository.save(act);
			responseObject.setSuccessMessage("Category added successfully");
			logger.info("Category edited successfully {}", act.getId());
		} catch (Exception e) {
			logger.error("Error in add category {}", e);
		}
		return responseObject;

	}

	@Override
	public ResponseDataTableJson getMpMartMis1(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		ResponseDataTableJson json = new ResponseDataTableJson();
		try {
			int rowCounts = 0;
			List<Map<String, String>> bean = new ArrayList<>();

			int size = pageable.getPageSize();
			int pagesize = pageable.getPageNumber();
			int offset = (pagesize == 0) ? pagesize : ((size * pagesize) - 1);
			Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());
			String leftJoin = "";

			String columnNames = "demography_id,district_demography_id,block_demography_id,localbody_demography_id,"
					+ "no_of_products,no_of_registered_buyers,no_of_products_mapped,"
					+ "product_purchase_request,product_purchase_amount,"
					+ "product_purchase_created,product_purchase_created_amount,"
					+ "product_purchase_inprocess,product_purchase_inprocess_amount,"
					+ "product_purchase_completed,product_purchase_completed_amount";

			String groupByColumn = " GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id ";

			String selectColumn = "SUM(no_of_products) AS no_of_products,SUM(no_of_registered_buyers) AS no_of_registered_buyers,SUM(no_of_products_mapped) AS no_of_products_mapped,"
					+ "SUM(product_purchase_request) AS product_purchase_request,SUM(product_purchase_amount) AS product_purchase_amount,"
					+ "SUM(product_purchase_created) AS product_purchase_created,SUM(product_purchase_created_amount) AS product_purchase_created_amount,"
					+ "SUM(product_purchase_inprocess) AS product_purchase_inprocess,SUM(product_purchase_inprocess_amount) AS product_purchase_inprocess_amount,"
					+ "SUM(product_purchase_completed) AS product_purchase_completed,SUM(product_purchase_completed_amount) AS product_purchase_completed_amount";

			String compQuery = " WHERE 1 ";

			DemographyBean parentDemography = CommonData.getInstance().demography
					.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
			compQuery += SUPUtil.demoGraphyQuery(parentDemography);

			String searchBoxVal = requestMap.get("searchBoxVal");
			if (searchBoxVal != null && !searchBoxVal.equals("")) {
				compQuery += " AND ( A.district like  '%" + searchBoxVal.trim() + "%' OR A.block like  '%"
						+ searchBoxVal.trim() + "%' ) ";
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

			if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
					.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {

				if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {
					selectColumn = " district_demography_id as demography_id , district_demography_id, ANY_VALUE(block_demography_id) AS block_demography_id, ANY_VALUE(localbody_demography_id) AS localbody_demography_id, "
							+ selectColumn;
					groupByColumn = " GROUP BY district_demography_id ORDER BY ANY_VALUE(A.district), ANY_VALUE(A.block)";

				} else if (parentDemography.getDemographyTypeBean()
						.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT
						|| parentDemography.getDemographyTypeBean()
								.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK) {
					selectColumn = " block_demography_id as demography_id , district_demography_id,block_demography_id, ANY_VALUE(localbody_demography_id) AS localbody_demography_id, "
							+ selectColumn;
					groupByColumn = " GROUP BY district_demography_id,block_demography_id ORDER BY ANY_VALUE(A.district), ANY_VALUE(A.block)";
				}
			}

			String sqlStatement = "SELECT " + selectColumn + "  FROM trade_matrix_report AS A " + compQuery + "  "
					+ groupByColumn;
			String sqlStatementTotal = "SELECT COUNT(1) AS cnt FROM (" + sqlStatement + " ) AS tmp ";
			sqlStatement = sqlStatement + " LIMIT " + offset + "," + size;

			System.out.println("sqlStatement>>>>" + sqlStatement);
			System.out.println("DashBoard SQL- " + sqlStatementTotal);
			rowCounts = getCounts(userProfileBean, sqlStatementTotal);
			if (rowCounts > 0) {
				bean = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames);

				for (Map<String, String> row : bean) {
					index = index + 1;
					String indexStr = index + "";
					row.put("index", indexStr);
					LocationBean location = SUPUtil
							.getLocationParentDemography(Long.parseLong(row.get("demography_id")));
					try {
						row.put("district", location.getDistrict().getDemoGraphyNameEnglish());
						row.put("districtHindi", location.getDistrict().getDemoGraphyNameHindi());
					} catch (Exception e) {
						row.put("district", "");
						row.put("districtHindi", "");
					}

					try {
						row.put("localbody", location.getLocalBody().getDemoGraphyNameEnglish());
					} catch (Exception e) {
						row.put("localbody", "");
					}
					try {
						row.put("block", location.getBlock().getDemoGraphyNameEnglish());
						row.put("blockHindi", location.getBlock().getDemoGraphyNameHindi());
					} catch (Exception e) {
						row.put("block", "");
						row.put("blockHindi", "");
					}

					try {
						row.put("educationblock", location.getEducationBlock().getDemoGraphyNameEnglish());
					} catch (Exception e) {
						row.put("educationblock", "");
					}
				}
			}
			json.setiTotalDisplayRecords(rowCounts);
			json.setiTotalRecords(rowCounts);
			json.setAaData(bean);

		} catch (Exception e) {
			String errorMsg = e.getMessage();
		}
		return json;
	}

	@Override
	public int getCounts(ProfileBean userProfileBean, String sqlStatement) {
		return commonDAO.getCountTblDataWithSqlForUpdate(sqlStatement);
	}
	
	public List<ServiceProviderDTO> getServiceProviderList(
	        Pageable pageable,
	        String search,
	        ProfileBean userProfileBean) {

	    return mpMartDAO.getServiceProviderList(
	            pageable,
	            search,
	            userProfileBean);
	}
	public int getServiceProviderCount(
	        String search,
	        ProfileBean userProfileBean) {

	    return mpMartDAO.getServiceProviderCount(
	            search,
	            userProfileBean);
	}

	@Transactional
	@Override
	public ResponseObject updateServiceProviderApproval(ApprovalRequestDto req) {

	    ResponseObject res = new ResponseObject();

	    try {
	        // =====================================================
	        // BASIC VALIDATION
	        // =====================================================
	        if (req.getId() == null) {
	            res.setStatus(false);
	            res.setMessage("Service Provider Id required");
	            return res;
	        }

	        if (req.getDecision() == null || req.getDecision().trim().isEmpty()) {
	            res.setStatus(false);
	            res.setMessage("Decision required");
	            return res;
	        }

	        ServiceProvider sp = serviceProviderRepository.findById(req.getId())
	                .orElseThrow(() -> new RuntimeException("Service Provider not found"));

	        String decisionStr = req.getDecision().trim().toUpperCase();

	        // =====================================================
	        // APPROVE FLOW (approvalStatusId = 2)
	        // =====================================================
	        if ("APPROVE".equals(decisionStr)) {

	            sp.setIsApproved(true);
	            sp.setApprovalStatusId(2); 
	            sp.setApproveDate(LocalDateTime.now());
	            sp.setRejectRemark(null);

	            // USER STATUS ACTIVE
	            Users user = userRepository.findById(sp.getUserId())
	                    .orElseThrow(() -> new RuntimeException("User not found"));

	            user.setStatus("ACTIVE");
	            userRepository.save(user);
	        }

	        // =====================================================
	        // REJECT FLOW (approvalStatusId = 3)
	        // =====================================================
	        else if ("REJECT".equals(decisionStr)) {

	            if (req.getRemark() == null || req.getRemark().trim().isEmpty()) {
	                res.setStatus(false);
	                res.setMessage("Reject remark required");
	                return res;
	            }

	            sp.setIsApproved(false);
	            sp.setApprovalStatusId(3); 
	            sp.setRejectRemark(req.getRemark().trim());
	            sp.setApproveDate(null);

	            // USER STATUS INACTIVE
	            Users user = userRepository.findById(sp.getUserId())
	                    .orElseThrow(() -> new RuntimeException("User not found"));

	            user.setStatus("INACTIVE");
	            userRepository.save(user);
	        }

	        else {
	            res.setStatus(false);
	            res.setMessage("Invalid decision. Allowed values are APPROVE or REJECT");
	            return res;
	        }

	        // ================= SAVE & RESPONSE =================
	        serviceProviderRepository.save(sp);

	        res.setStatus(true);
	        res.setFlag(true);
	        
	     
	        String finalStatusText = "APPROVE".equals(decisionStr) ? "APPROVED" : "REJECTED";
	        res.setMessage("Service Provider " + finalStatusText + " successfully");

	    } catch (Exception e) {
	        e.printStackTrace();
	        res.setStatus(false);
	        res.setFlag(false);
	        res.setMessage(e.getMessage());
	    }

	    return res;
	}
	
	
	@Override
	public Map<String, Object> fetchApprovedServices(
	        String searchBoxVal,
	        Integer iDisplayStart,
	        Integer iDisplayLength,
	        ProfileBean userProfileBean) {

	    Map<String, Object> response = new HashMap<>();
	    
	    Long districtId =
	            userProfileBean.getOffice()
	                    .getDemography()
	                    .getDemoGraphyId();

	    List<Object[]> list =
	            serviceProviderServicesRepository.fetchApprovedServices(
	                    searchBoxVal,
	                    districtId,
	                    iDisplayStart,
	                    iDisplayLength);

	    Long totalRecords =
	            serviceProviderServicesRepository.countApprovedServices(
	                    searchBoxVal,
	                    districtId);

	    List<ServicesApprovalDTO> aaData =
	            new ArrayList<>();

	    for (Object[] row : list) {

	        ServicesApprovalDTO dto =
	                new ServicesApprovalDTO();

	        int i = 0;

	        dto.setId(
	                row[i] == null ? null :
	                        ((Number) row[i]).longValue());
	        i++;

	        dto.setServiceProviderId(
	                row[i] == null ? null :
	                        ((Number) row[i]).longValue());
	        i++;

	        dto.setServiceProviderName(
	                (String) row[i++]);

	        dto.setSamagraId(
	                (String) row[i++]);

	        dto.setEmailId(
	                (String) row[i++]);

	        dto.setMobileNo(
	                (String) row[i++]);

	        dto.setServiceId(
	                row[i] == null ? null :
	                        ((Number) row[i]).longValue());
	        i++;

	        dto.setServiceName(
	                (String) row[i++]);

	        dto.setCategoryId(
	                row[i] == null ? null :
	                        ((Number) row[i]).longValue());
	        i++;

	        dto.setCategoryName(
	                (String) row[i++]);

	        dto.setSubCategoryId(
	                row[i] == null ? null :
	                        ((Number) row[i]).longValue());
	        i++;

	        dto.setSubCategoryName(
	                (String) row[i++]);

	        dto.setServiceDescription(
	                (String) row[i++]);

	        dto.setServiceCost(
	                row[i] == null ? null :
	                        ((Number) row[i]).doubleValue());
	        i++;

	        dto.setGstPercent(
	                row[i] == null ? null :
	                        ((Number) row[i]).doubleValue());
	        i++;

	        dto.setDocumentPath(
	                (String) row[i++]);

	        dto.setSubscriptionAmount(
	                row[i] == null ? null :
	                        ((Number) row[i]).doubleValue());
	        i++;

	        dto.setApprovalStatus(
	                (String) row[i++]);

	        dto.setRejectRemark(
	                row[i] == null ? "" :
	                        row[i].toString());

	        aaData.add(dto);
	    }

	    response.put("aaData", aaData);

	    response.put("iTotalRecords", totalRecords);

	    response.put("iTotalDisplayRecords", totalRecords);

	    return response;
	}

	
	@Transactional
	public void updateServiceApproval(ServiceApprovalRequestDTO request) {

	    if (request.getId() == null) {
	        throw new RuntimeException("Service Mapping Id is required");
	    }

	    ServiceProviderServices service = serviceProviderServicesRepository
	            .findById(request.getId())
	            .orElseThrow(() -> new RuntimeException("Service not found"));

	    String decisionStr = request.getDecision() != null ? request.getDecision().trim().toUpperCase() : "";

	    // =====================================================
	    // APPROVE FLOW (approvalStatusId = 2)
	    // =====================================================
	    if ("APPROVE".equals(decisionStr)) {
	        
	         service.setApprovalStatusId(2); 
	        service.setRejectRemark(null);

	    } 
	    // =====================================================
	    // REJECT FLOW (approvalStatusId = 3)
	    // =====================================================
	    else if ("REJECT".equals(decisionStr)) {

	        if (request.getRemark() == null || request.getRemark().trim().isEmpty()) {
	            throw new RuntimeException("Reject remark is required");
	        }

	        service.setApprovalStatusId(3); 
	        service.setRejectRemark(request.getRemark().trim());

	    } else {
	        throw new RuntimeException("Invalid decision. Allowed values are APPROVE or REJECT");
	    }

	    serviceProviderServicesRepository.save(service);
	}

	@Transactional
    @Override
    public ResponseObject saveDistrictServiceRequest(ProfileBean profileBean) {

        ResponseObject response = new ResponseObject();

        try {
            // =====================================================
            // OFFICE & DEMOGRAPHY VALIDATION
            // =====================================================
            if (profileBean.getOffice() == null || profileBean.getOffice().getDemography() == null) {
                response.setStatus(false);
                response.setMessage("Office or Demography details missing in user profile.");
                return response;
            }

            DemographyBean parentDemography = CommonData.getInstance().demography
                    .get(profileBean.getOffice().getDemography().getDemoGraphyId());

            if (parentDemography == null
                    || parentDemography.getDemographyTypeBean().getDemograpgyTypeId()
                    != Constants.DEMOGRAPHY_TYPEID_DISTRICT) {

                response.setStatus(false);
                response.setMessage("Only District User can submit request.");
                return response;
            }

            Integer demographyId = profileBean.getOffice().getDemographyId().intValue();
            System.out.println("Processing Demography (District) ID -> " + demographyId);

            // =====================================================
            // DUPLICATE REQUEST CHECK (IsActive = 1)
            // =====================================================
            boolean exists = districtServiceRequestRepository
                    .existsByDistrictIdAndIsActive(demographyId, 1);

            if (exists) {
                response.setStatus(false);
                response.setMessage("An active wheels system request already exists for this district.");
                return response;
            }

            // =====================================================
            // FETCH STATUS ID FROM MASTER
            // =====================================================
            Integer targetStatusId = 1; // Default PENDING = 1
            try {
                ServiceRequestStatus pendingStatus = serviceRequestStatusRepository
                        .findByStatusNameIgnoreCaseAndIsActive("Pending", 1)
                        .orElse(null);
                
                if (pendingStatus != null) {
                    targetStatusId = pendingStatus.getId();
                }
            } catch (Exception e) {
                logger.error("Error fetching status from ServiceRequestStatusRepository, falling back to default ID 1", e);
            }

            // =====================================================
            // SAVE DISTRICT SERVICE REQUEST
            // =====================================================
            DistrictServiceRequest entity = new DistrictServiceRequest();
            entity.setUserId(profileBean.getUser().getId());
            entity.setDistrictId(demographyId);
            entity.setStatusId(targetStatusId);
            entity.setIsActive(0); // Keval Admin approval ke baad active (1) hoga

            districtServiceRequestRepository.save(entity);

            response.setStatus(true);
            response.setMessage("District service request submitted successfully.");

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(false);
            response.setMessage("Something went wrong while submitting request: " + e.getMessage());
        }

        return response;
    }
	
    @Override
    public ResponseObject approveDistrictServiceRequest(Long requestId, ProfileBean profileBean) {

        ResponseObject response = new ResponseObject();

        try {
            // =====================================================
            // ADMIN ROLE VALIDATION
            // =====================================================
            if (profileBean.getOffice() == null || profileBean.getOffice().getDemography() == null) {
                response.setStatus(false);
                response.setMessage("Office or Demography details missing in user profile.");
                return response;
            }

            DemographyBean parentDemography = CommonData.getInstance().demography
                    .get(profileBean.getOffice().getDemography().getDemoGraphyId());
            
            if (parentDemography == null
                    || parentDemography.getDemographyTypeBean().getDemograpgyTypeId()
                    != Constants.DEMOGRAPHY_TYPEID_STATE) {
                
                response.setStatus(false);
                response.setMessage("Only Admin User can accept request.");
                return response;
            }

            // =====================================================
            // FETCH DISTRICT REQUEST
            // =====================================================
            DistrictServiceRequest districtReq = districtServiceRequestRepository.findById(requestId)
                    .orElse(null);

            if (districtReq == null) {
                response.setStatus(false);
                response.setMessage("District service request not found.");
                return response;
            }

            // =====================================================
            // FETCH STATUS ID FROM MASTER (With Fallback Support)
            // =====================================================
            Integer targetStatusId = 2; // Default ACCEPTED/APPROVED = 2
            try {
                ServiceRequestStatus approvedStatus = serviceRequestStatusRepository
                        .findByStatusNameIgnoreCaseAndIsActive("Accepted", 1)
                        .orElse(null);

                if (approvedStatus != null) {
                    targetStatusId = approvedStatus.getId();
                }
            } catch (Exception e) {
                logger.error("Error fetching 'Accepted' status from master table, falling back to default ID 2", e);
            }

            // =====================================================
            // UPDATE & SAVE REQUEST
            // =====================================================
            districtReq.setStatusId(targetStatusId);
            districtReq.setIsActive(1); // Approval ke baad district wheels system active (1) ho gaya

            districtServiceRequestRepository.save(districtReq);

            response.setStatus(true);
            response.setMessage("District service request approved successfully.");

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(false);
            response.setMessage("Something went wrong while approving request: " + e.getMessage());
        }

        return response;
    }

	@Override
    public ResponseObject getMyRequest(ProfileBean profileBean) {

        ResponseObject response = new ResponseObject();

        try {
            if (profileBean == null || profileBean.getUser() == null) {
                response.setStatus(false);
                response.setMessage("User profile details missing.");
                return response;
            }

            Long id = profileBean.getUser().getId();
            Map<String, Object> requestMap = districtServiceRequestRepository.getMyRequest(id);

            if (requestMap == null || requestMap.isEmpty()) {
                response.setStatus(true);
                response.setMessage("No request found.");
                response.setObject(null);
                return response;
            }

            response.setStatus(true);
            response.setMessage("Request fetched successfully.");
            response.setObject(requestMap);

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(false);
            response.setMessage("Something went wrong while fetching request: " + e.getMessage());
        }

        return response;
    }
	
	@Override
	public ResponseEntity<DistrictServiceRequestListDto> fetchDistrictServiceRequests(
	        HttpServletRequest request) {

	    User user = SUPUtil.getUserDetail();

	    ProfileBean profileBean =
	            commonService.getLoggedInUserDetails(user, request);

	    DistrictServiceRequestListDto response =
	            new DistrictServiceRequestListDto();

	    DemographyBean parentDemography =
	            CommonData.getInstance().demography
	                    .get(profileBean.getOffice()
	                    .getDemography()
	                    .getDemoGraphyId());

	    if (parentDemography == null
	            || parentDemography.getDemographyTypeBean()
	            .getDemograpgyTypeId() != Constants.DEMOGRAPHY_TYPEID_STATE) {

	        response.setStatus(false);
	        response.setMessage("Only Admin User can view requests.");
	        response.setAaData(List.of());
	        response.setiTotalRecords(0L);
	        response.setiTotalDisplayRecords(0L);

	        return ResponseEntity.ok(response);
	    }

	    String search = request.getParameter("searchBoxVal") == null
	            ? ""
	            : request.getParameter("searchBoxVal");

	    Integer start = request.getParameter("iDisplayStart") == null
	            ? 0
	            : Integer.parseInt(request.getParameter("iDisplayStart"));

	    Integer length = request.getParameter("iDisplayLength") == null
	            ? 10
	            : Integer.parseInt(request.getParameter("iDisplayLength"));

	    List<Map<String, Object>> list =
	            districtServiceRequestRepository
	                    .getDistrictServiceRequests(search, start, length);

	    Long total =
	            districtServiceRequestRepository
	                    .countDistrictServiceRequests(search);

	    response.setStatus(true);
	    response.setMessage("District service requests fetched successfully.");
	    response.setAaData(list);
	    response.setiTotalRecords(total);
	    response.setiTotalDisplayRecords(total);

	    return ResponseEntity.ok(response);
	}
	
}
