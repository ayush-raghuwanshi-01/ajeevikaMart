package com.mapit.sup.trade.serviceimpl;


import java.util.ArrayList;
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
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.entity.SrlmSHG;
import com.mapit.sup.repository.SrlmSHGRepository;
import com.mapit.sup.trade.bean.CartInfoBean;
import com.mapit.sup.trade.bean.CustomerBean;
import com.mapit.sup.trade.bean.ProductMasterBean;
import com.mapit.sup.trade.bean.ProductSupplierMappingBean;
import com.mapit.sup.trade.bean.RequirementBean;
import com.mapit.sup.trade.bean.UnitBean;
import com.mapit.sup.trade.entity.CartInfoEntity;
import com.mapit.sup.trade.entity.Customer;
import com.mapit.sup.trade.entity.ProductMaster;
import com.mapit.sup.trade.entity.ProductSupplierMapping;
import com.mapit.sup.trade.entity.Requirement;
import com.mapit.sup.trade.entity.RequirementStatus;
import com.mapit.sup.trade.repository.CartInfoRepository;
import com.mapit.sup.trade.repository.RequirementStatusRepository;
import com.mapit.sup.trade.repository.RequirementryRepository;
import com.mapit.sup.trade.repository.SupplierProductMappingRepository;
import com.mapit.sup.trade.repository.UnitRepository;
import com.mapit.sup.trade.service.CartInfoService;
import com.mapit.sup.trade.service.CustomerService;
import com.mapit.sup.trade.service.ProductMasterService;
import com.mapit.sup.trade.service.ProductSupplierService;
import com.mapit.sup.util.SUPUtil;


@Service
public class CartInfoServiceImpl implements CartInfoService {

	public static final Logger logger = LoggerFactory.getLogger(CartInfoServiceImpl.class);

	@Autowired
	CartInfoRepository cartInfoRepository;
	@Autowired
	ProductMasterService productMasterService;
	@Autowired
	CustomerService customerService;
	@Autowired
	SupplierProductMappingRepository supplierProductRepository;
	@Autowired
	SrlmSHGRepository srlmSHGRepository;
	@Autowired
	ProductSupplierService productSupplierService;
	@Autowired
	ModelMapper modelMapper;
	@Autowired
	UnitRepository unitRepository;
	@Autowired
	RequirementryRepository requirementryRepository;
	@Autowired
	RequirementStatusRepository requirementStatusRepository;
	
	@Override
	public List<CartInfoBean> fetchCartByCustomerOnlyInProcess(Long customerId) {
		List<CartInfoEntity> cartInfoEntities = cartInfoRepository.findByCustomer_Id(customerId);
		if(cartInfoEntities!=null && cartInfoEntities.size()>0) {
			List<CartInfoBean> cartInfoBeans = new ArrayList<CartInfoBean>();
			for(CartInfoEntity entity:cartInfoEntities) {
				if(entity.getTxnStatus().equals("INPROCESS")) {
					cartInfoBeans.add(convertEntityToBean(entity));
				}
			}
			return cartInfoBeans;
		}
		return null;
	}
	
	@Override
	public List<CartInfoBean> fetchCartByCustomer(Long customerId) {
		List<CartInfoEntity> cartInfoEntities = cartInfoRepository.findByCustomer_Id(customerId);
		if(cartInfoEntities!=null && cartInfoEntities.size()>0) {
			List<CartInfoBean> cartInfoBeans = new ArrayList<CartInfoBean>();
			for(CartInfoEntity entity:cartInfoEntities) {
				cartInfoBeans.add(convertEntityToBean(entity));
			}
			return cartInfoBeans;
		}
		return null;
	}

	@Override
	public CartInfoBean getCustomerCart(Long cartId) {
		return convertEntityToBean(cartInfoRepository.findByCartId(cartId));
	}
	
	@Override
	public CartInfoEntity saveCustomerCart(String productId, String pId) {
		try {
			User user = SUPUtil.getUserDetail();
			CartInfoBean bean = new CartInfoBean();
			
			ProductMasterBean productBean = productMasterService.getProductDetails(Long.parseLong(productId));
			if(productBean!=null) {
				bean.setProduct(productBean);
			}
		
			CustomerBean customer = customerService.findByMobileNo(user.getUsername());
			if(customer!=null) {
				bean.setCustomer(customer);
			}
		
			Optional<ProductSupplierMapping> psmEntity = supplierProductRepository.findById(Long.parseLong(pId));
			if(psmEntity.isPresent()) {
				ProductSupplierMappingBean mappingBean = modelMapper.map(psmEntity.get(), ProductSupplierMappingBean.class);
				if(mappingBean!=null) {
					bean.setProductMappingBean(mappingBean);
				}
			}
			
			bean.setUpdateDate(new Date());
			bean.setTxnStatus("INPROCESS");
			
			CartInfoEntity entity = convertBeanToEntity(bean);
			CartInfoEntity entityDB = cartInfoRepository.findByCustomer_IdAndProduct_IdAndProductMapping_IdAndTxnStatusNot(entity.getCustomer().getId(), entity.getProduct().getId(), entity.getProductMapping().getId(), "COMPLETE");
			if(entityDB!=null) {
				entityDB.setQuantity(entityDB.getQuantity() + entity.getQuantity());
				logger.info("Same Item Found Updating quantity in cart");
				return cartInfoRepository.save(entityDB);
			}else {
				logger.info("New Item Found Inserting new record in cart");
				return cartInfoRepository.save(entity);
			}
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	@Override
	public CartInfoEntity convertBeanToEntity(CartInfoBean bean) {
		CartInfoEntity entity = new CartInfoEntity();
		if(bean.getId()!=null) {
			entity.setCartId(bean.getId());
		}
		if(bean.getCustomer()!=null) {
			Customer customerEntity = new Customer();
			customerEntity.setId(bean.getCustomer().getId());
			customerEntity.setFirstName(bean.getCustomer().getFirstName());
			customerEntity.setMobileNo(bean.getCustomer().getMobileNo());
			entity.setCustomer(customerEntity);
		}
		if(bean.getProduct()!=null) {
			ProductMaster productMasterEntity = new ProductMaster();
			productMasterEntity.setId(bean.getProduct().getId());
			productMasterEntity.setProductCode(bean.getProduct().getProductCode());
			productMasterEntity.setProductName(bean.getProduct().getProductName());
			entity.setProduct(productMasterEntity);
		}
		if(bean.getProductMappingBean()!=null) {
			ProductSupplierMapping mapping = new ProductSupplierMapping();
			mapping.setId(bean.getProductMappingBean().getId());
			mapping.setSupplierId(bean.getProductMappingBean().getSupplierId());
			entity.setProductMapping(mapping);
		}
		
		entity.setQuantity((bean.getQuantity()!=null && bean.getQuantity()>0)?bean.getQuantity():1);
		entity.setDescription((bean.getDescription()!=null && bean.getDescription()!="")?bean.getDescription():"NA");
		entity.setUpdateDate(bean.getUpdateDate()!=null?bean.getUpdateDate():new Date());
		entity.setTxnStatus(bean.getTxnStatus());
		if(bean.getTradeRequirement()!=null) {
			entity.setTradeRequirementId(bean.getTradeRequirement().getId());
		}
		
		return entity;
	}
	
	@Override
	public CartInfoBean convertEntityToBean(CartInfoEntity entity) {
		CartInfoBean bean = new CartInfoBean();
		bean.setId(entity.getCartId());
		if(entity.getCustomer()!=null) {
			bean.setCustomer(customerService.findByCustomerId(entity.getCustomer().getId()));
		}
		if(entity.getProduct()!=null) {
			Long productId = entity.getProduct().getId();
			bean.setProduct(productMasterService.getProductDetails(productId));
			
			
			Optional<ProductSupplierMapping> o = supplierProductRepository.findById(entity.getProductMapping().getId());
//			ProductSupplierMapping sm = entity.getProductMapping();
			if (o.isPresent()) {
				ProductSupplierMapping sm = o.get();
				SrlmSHG srlmSHG = srlmSHGRepository.findByShgGroupCode(sm.getSupplierId());
				if (srlmSHG != null) {
					bean.setShgCode(srlmSHG.getShgGroupCode());
					bean.setShgName(srlmSHG.getGroupName());

					if (sm.getNotificationMobileNo() != null && !StringUtils.isEmpty(sm.getNotificationMobileNo())) {
						bean.setShgMobile(sm.getNotificationMobileNo());
					} else {
						bean.setShgMobile(srlmSHG.getNewMobileNo() != null ? srlmSHG.getNewMobileNo() : srlmSHG.getMobileNo());
					}

					DemographyBean blockDemo = CommonData.getInstance().demography.get(srlmSHG.getBlockDemographyId());
					DemographyBean districtDemo = CommonData.getInstance().demography.get(srlmSHG.getDistrictDemographyId());
					bean.setShgLocation(blockDemo.getDemoGraphyNameEnglish().concat(", ").concat(districtDemo.getDemoGraphyNameEnglish()));

				} else {
					logger.info("--------------------SHG for "+sm.getSupplierId()+" Not Found-------------------");
				}
				
				bean.setProduct(modelMapper.map(sm.getProductMaster(), ProductMasterBean.class));
				bean.setUnitBean(modelMapper.map(unitRepository.findById(sm.getUnit().getId()).get(), UnitBean.class));
				
				ProductSupplierMappingBean mappingBean = new ProductSupplierMappingBean();
				mappingBean.setId(sm.getId());
				mappingBean.setSupplierId(sm.getSupplierId());
				mappingBean.setPriceMRP(sm.getPriceMRP());
				mappingBean.setPriceMSP(sm.getPriceMSP());
				bean.setProductMappingBean(mappingBean);
				
				String baseUrl = SUPUtil.imageBaseUrl + "/mpmart/downloadImg" + "/" + sm.getId();
				
				if (sm.getImage1() != null) {
					bean.setImg1(baseUrl + "/1");
				}
				
			} else {
				logger.info("--------------------Product Supplier Mapping for "+productId+" Not Found-------------------");
			}
			
			
			
		}
		bean.setQuantity(entity.getQuantity());
		bean.setDescription(entity.getDescription());
		bean.setUpdateDate(entity.getUpdateDate());
		bean.setTxnStatus(entity.getTxnStatus());
		
		if(entity.getTradeRequirementId()!=null) {
			Optional<Requirement> req = requirementryRepository.findById(entity.getTradeRequirementId());
			if(req.isPresent()) {
				RequirementBean requirementBean = modelMapper.map(req.get(), RequirementBean.class);
				if(requirementBean.getStatus()!=null) {
					Optional<RequirementStatus> reqStatus = requirementStatusRepository.findById(Long.parseLong(requirementBean.getStatus()));
					if(reqStatus.isPresent()) {
						requirementBean.setStatus(reqStatus.get().getStatus());
					}
				}
				bean.setTradeRequirement(requirementBean);
			}
		}
		
		
		return bean;
	}
	
	@Override
	public ResponseObject updateItemQuantity(String cID, String qT, String desc) {
		
		ResponseObject response = new ResponseObject();
		try {
			 Long cartInfoId = Long.parseLong(cID);
		     Integer qty = Integer.parseInt(qT);		
		     
		     CartInfoEntity entity = cartInfoRepository.findByCartId(cartInfoId);
		     if(entity!=null) {
		    	 String change = null;
		    	 if(qty>0 && qty != entity.getQuantity()) {
		    		 entity.setQuantity(qty);
		    		 change="Quantity, ";
		    	 }
		    	 if(!desc.equals("") && !desc.equals(entity.getDescription())) {
		    		 entity.setDescription(desc);
		    		 change+="Description ";
		    	 }
		    	 if(change!=null) {
		    		 change+="Updated";
		    		 cartInfoRepository.save(entity);
			    	 response.setSuccessMessage(change+" Successfully!!!");
		    	 } else {
		    		 response.setSuccessMessage("No Changes Found!!!");
		    	 }
		    		 
		    	 
		     } else {
		    	 response.setErrorMessage("Error Processing your request, No Record Found, please try again later.!!!");
		     }
		
		}catch (Exception e) {
			response.setErrorMessage("Error Processing your request, please try again later.!!!");
		}
		return response;
	}
	
	@Override
	public ResponseObject deleteItemQuantity(String cID) {
		
		ResponseObject response = new ResponseObject();
		try {
			 Long cartInfoId = Long.parseLong(cID);		
		     
		     CartInfoEntity entity = cartInfoRepository.findByCartId(cartInfoId);
		     if(entity!=null) {
		    	 cartInfoRepository.delete(entity);
		    	 response.setSuccessMessage("Record Deleted Successfully!!!");
		     } else {
		    	 response.setErrorMessage("Error Processing your request, No Record Found, please try again later.!!!");
		     }
		
		}catch (Exception e) {
			response.setErrorMessage("Error Processing your request, please try again later.!!!");
		}
		return response;
	}

	
}
