package com.mapit.sup.trade.serviceimpl;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.entity.SrlmSHG;
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.SrlmSHGRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.NotificationService;
import com.mapit.sup.trade.bean.CartInfoBean;
import com.mapit.sup.trade.bean.RequirementBean;
import com.mapit.sup.trade.entity.CartInfoEntity;
import com.mapit.sup.trade.entity.Customer;
import com.mapit.sup.trade.entity.ProductSupplierMapping;
import com.mapit.sup.trade.entity.Requirement;
import com.mapit.sup.trade.entity.Unit;
import com.mapit.sup.trade.repository.CartInfoRepository;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.repository.RequirementryRepository;
import com.mapit.sup.trade.repository.SupplierProductMappingRepository;
import com.mapit.sup.trade.repository.UnitRepository;
import com.mapit.sup.trade.service.CartInfoService;
import com.mapit.sup.trade.service.RequirementService;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@Service
public class RequirementServiceImpl implements RequirementService {

	public static final Logger logger = LoggerFactory.getLogger(RequirementServiceImpl.class);
	
	private User user;

	@Autowired
	private RequirementryRepository requirementryRepository;
	@Autowired
	UnitRepository unitRepository;
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	CommonService commonService;
	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private SrlmSHGRepository srlmSHGRepository;
	
	@Autowired
	private SupplierProductMappingRepository supplierProductMappingRepository;
	
	@Autowired
	NotificationService notificationService;
	
	@Autowired
	CartInfoService cartInfoService;
	
	@Autowired
	CartInfoRepository cartInfoRepository;

	@Override
	public ResponseObject placeOrder(String customerId, HttpServletRequest request) {
		//find and grab the customer cart
		ResponseObject respObject = new ResponseObject();
		List<CartInfoBean> beans = cartInfoService.fetchCartByCustomerOnlyInProcess(Long.parseLong(customerId));
		int size = 0, i=0;
		if(beans!=null && beans.size()>0) {
			size=beans.size();
			for(CartInfoBean bean:beans) {
				RequirementBean requirementBean= new RequirementBean();
				requirementBean.setCustomerBean(bean.getCustomer());
				requirementBean.setProductSupplierMappingBean(bean.getProductMappingBean());
				
				requirementBean.setDescription(bean.getDescription());
				requirementBean.setPrice(bean.getProductMappingBean().getPriceMSP());
				requirementBean.setProductMrp(bean.getProductMappingBean().getPriceMRP());
				requirementBean.setProductName(bean.getProduct().getProductName());
				requirementBean.setQuantity(bean.getQuantity().doubleValue());
				requirementBean.setRequestDate(SUPUtil.convertDateToString(new Date(), Constants.DATE_FORMAT_SQL));
				requirementBean.setShgGroupCode(bean.getShgCode());
				requirementBean.setShgName(bean.getShgName());
				requirementBean.setUnit(bean.getUnitBean().getName());
				requirementBean.setUnitBean(bean.getUnitBean());
				
				try {
					ResponseObject object = addRequirement(request, requirementBean);
					if(object.getErrorMessage()==null) {
						i++;
						bean.setTxnStatus("COMPLETE");
						bean.setUpdateDate(new Date());
						if(object.getObject() != null) {
							//RequirementBean requirementBean1 = new RequirementBean();
							requirementBean.setId(((Requirement)object.getObject()).getId());
							bean.setTradeRequirement(requirementBean);
						}
						CartInfoEntity entity = cartInfoService.convertBeanToEntity(bean);
						cartInfoRepository.save(entity);
					} else {
						logger.info("Error occured while placing cart item with id: "+bean.getId());
					}
					logger.info("PlaceOrder Requirement Submitted: "+(object.getSuccessMessage()!=null?object.getSuccessMessage():object.getErrorMessage()));
				}catch(Exception e) {
					logger.error(e.getMessage());
					continue;
				}
			}
			if(i==0) {
				respObject.setErrorMessage("No Record Updated!!!");
			}else {
				respObject.setSuccessMessage("Total "+i+" out of "+size+" Records Updated Successfully!!!");
			}
		}else {
			respObject.setErrorMessage("No Record Found!!!");
		}
		
		return respObject;
	}

	@Override
	@Transactional(rollbackOn = Exception.class)
	public ResponseObject addRequirement(HttpServletRequest request, RequirementBean bean) throws Exception {
		ResponseObject responseObject = new ResponseObject();
		boolean valid = true;
		try {
			user = SUPUtil.getUserDetail();
			ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user, request);
			if (userProfileBean.getUser().getRole().getRoleCode().equals(Constants.ROLE_CUSTOMER)) {

//				Requirement requirement = modelMapper.map(bean, Requirement.class);
				
				Requirement requirement = new Requirement();
				
				Optional<Customer> customer = customerRepository.findById(bean.getId());
				requirement.setStatus(0L);
				requirement.setCustomer(customer.isPresent() ? customer.get() : null);
				requirement.setDescription(bean.getDescription());
				requirement.setQuantity(bean.getQuantity().doubleValue());
				requirement.setShgGroupCode(bean.getShgGroupCode());
				
				Optional<ProductSupplierMapping> o = supplierProductMappingRepository.findById(bean.getProductSupplierMappingBean().getId());
				if (o.isPresent()) {
					ProductSupplierMapping suMap = o.get();
					requirement.setProductSupplierMapping(suMap.getId());
					
					SrlmSHG srlmShg = srlmSHGRepository.findByShgGroupCode(suMap.getSupplierId().toString());
					if (bean.getProductSupplierMappingBean().getUnitBean()!=null && bean.getProductSupplierMappingBean().getUnitBean().getId() != null) {
						Optional<Unit> unit = unitRepository.findById(bean.getProductSupplierMappingBean().getUnitBean().getId());
						requirement.setUnit(unit.isPresent() ? unit.get() : null);
					} else {
						Optional<Unit> unit = unitRepository.findById(bean.getUnitBean().getId());
						requirement.setUnit(unit.isPresent() ? unit.get() : null);
					}

					requirement.setProductSupplierMapping(bean.getProductSupplierMappingBean().getId());
					if (suMap.getPriceMSP() != null) {
						requirement.setPrice(suMap.getPriceMSP());
					}
					if (suMap.getPriceMRP() != null) {
						requirement.setProductMrp(suMap.getPriceMRP());
					}
					requirement.setShgGroupCode(srlmShg.getShgGroupCode());
					requirement.setShgGroupName(srlmShg.getGroupName());
					requirement.setDemographyid(srlmShg.getDemographyid());
					requirement.setStateDemographyId(1L);

					DemographyBean districtDemo = CommonData.getInstance().demography.get(srlmShg.getDistrictDemographyId());
					requirement.setDistrictDemographyId(srlmShg.getDistrictDemographyId());
					requirement.setDistrictLgdCode(districtDemo.getLgdCode());
					requirement.setDistrictName(districtDemo.getDemoGraphyNameEnglish());

					DemographyBean blockDemo = CommonData.getInstance().demography.get(srlmShg.getBlockDemographyId());
					requirement.setBlockDemographyId(srlmShg.getBlockDemographyId());
					requirement.setBlockLgdCode(blockDemo.getLgdCode());
					requirement.setBlockName(blockDemo.getDemoGraphyNameEnglish());
					requirement.setLocalbodyDemographyId(srlmShg.getLocalbodyDemographyId() != null ? srlmShg.getLocalbodyDemographyId() : null);
					Users user = new Users();
					user.setId(userProfileBean.getUser().getId());

					requirement.setCustomer(customerRepository.findByUsers(user).get(0));
					Requirement rr = requirementryRepository.save(requirement);
					if(rr!=null) {
						responseObject.setObject(rr);
					}

					String mobileNo = "";
					if (suMap.getNotificationMobileNo() != null
							&& !StringUtils.isEmpty(suMap.getNotificationMobileNo())) {
						mobileNo = suMap.getNotificationMobileNo();
					} else {
						mobileNo = srlmShg.getNewMobileNo() != null ? srlmShg.getNewMobileNo() : srlmShg.getMobileNo();

					}
					if (mobileNo != null && !StringUtils.isEmpty(mobileNo)) {
						String smsText = "प्रिय विक्रेता,\\nआपके द्वारा तैयार उत्पाद को खरीदने हेतु क्रेता श्री "
								+ userProfileBean.getUser().getName() + ", मोबाइल नं. "
								+ userProfileBean.getUser().getMobileNo()
								+ " इच्छुक हैं। कृपया क्रेता के मोबाइल पर संपर्क करें। धन्यवाद। आजीविका मार्ट";
						notificationService.sendUnicodePurchaseRequirementSMS(mobileNo, smsText, "1007464288681492091");
					}
				}
				responseObject.setSuccessMessage("आवश्यकता के लिए धन्यवाद, आपूर्तिकर्ता जल्द ही आपसे संपर्क करेगा।");
//				responseObject.setId(bean.getProductSupplierMappingBean().getProductMasterBean().getId());
				logger.info("Requirement added successfully {}", requirement.getId());

			} else {
				valid = false;
				responseObject.setErrorMessage(
						"आपके अनुरोध को संसाधित करते समय कुछ त्रुटि है, कृपया बाद में पुन: प्रयास करें");
				throw new RuntimeException(
						"There is some problem while processing your request, please try again later.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Error in add requirement {}", e);
			responseObject.setErrorMessage("आपके अनुरोध को संसाधित करते समय कुछ त्रुटि है, कृपया बाद में पुन: प्रयास करें");
			throw new RuntimeException("There is some problem while processing your request, please try again later.");
		}

		return responseObject;

	}

}
