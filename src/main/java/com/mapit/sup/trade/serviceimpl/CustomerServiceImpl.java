package com.mapit.sup.trade.serviceimpl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.bean.UserBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.entity.Demography;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.repository.DemographyRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.bean.Address;
import com.mapit.sup.trade.bean.AddressDetails;
import com.mapit.sup.trade.bean.CustomerBean;
import com.mapit.sup.trade.dao.MpMartDAO;
import com.mapit.sup.trade.dto.OrderCustomerReportDTO;
import com.mapit.sup.trade.entity.Customer;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.enums.WhatsappEvent;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.service.CustomerService;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.trade.service.SendWhatsappMessageNotifications;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class CustomerServiceImpl implements CustomerService {

	public static final Logger logger = LoggerFactory.getLogger(CustomerServiceImpl.class);

	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private CommonService commonService;

	@Autowired
	private UserService userService;
	@Autowired
	private MpMartDAO mpMartDAO;

	@Autowired
	private CustomerService customerService;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	CommonDAO commonDAO;
	
	@Autowired
	private DemographyRepository demographyRepository;

	@Autowired
	private SendWhatsappMessageNotifications sendWhatsappMessageNotifications;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;



	@Override
	public CustomerBean findByMobileNo(String mobileNo) throws Exception {
		CustomerBean bean = new CustomerBean();
		try {
			Customer seller = customerRepository.findByMobileNo(mobileNo);
			if (seller != null) {
				bean = modelMapper.map(seller, CustomerBean.class);
				bean.setIsMobileFound(Boolean.TRUE);
			} else {
				bean.setIsMobileFound(Boolean.FALSE);
			}
		} catch (Exception e) {
			logger.error("Error in add category {}", e);
		}
		return bean;
	}

	@Override
	public CustomerBean findByCustomerId(Long id) {
		CustomerBean bean = new CustomerBean();
		try {
			Optional<Customer> seller = customerRepository.findById(id);
			if (seller.isPresent()) {
				bean = modelMapper.map(seller.get(), CustomerBean.class);
				bean.setIsMobileFound(Boolean.TRUE);
			} else {
				bean.setIsMobileFound(Boolean.FALSE);
			}
		} catch (Exception e) {
			logger.error("Error in add category {}", e);
		}
		return bean;
	}
 

	@Override
	@Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRES_NEW)
	public ResponseObject addBuyer(HttpServletRequest request, CustomerBean bean) throws Exception {
		ResponseObject responseObject = new ResponseObject();

		try {
			// 1️ Check if customer already exists by mobile
			CustomerBean existingCustomer = customerService.findByMobileNo(bean.getMobileNo());
			if (existingCustomer.getIsMobileFound()) {
				String err = "Your Mobile No. is already registered in the system. Kindly contact the administrator or try with another mobile no.";
				responseObject.setErrorMessage(err);
				responseObject.setMessage(err);
				responseObject.setStatus(false);
				responseObject.setFlag(false);
				// responseObject.setSuccessMessage("Registration failed!!");
				return responseObject;
			}

			// 2️ Map Bean → Entity
			Customer buyer = modelMapper.map(bean, Customer.class);
			buyer.setIsMobileVerified(true);
			buyer.setIsEmailVerified(false);
			buyer.setIsApproved(false);
			buyer.setStatus(Constants.STATUS_ACTIVE);
			buyer.setCreatedDate(new Date());
			buyer.setCreatedBy("SYSTEM");

			Address address = bean.getAddress();

			if (address != null) {

			    // ===== PERMANENT =====
			    if (address.getPermanent() != null) {
			        AddressDetails pa = address.getPermanent();

			        buyer.setPermanentCity(pa.getCity());
			        buyer.setPermanentPinCode(pa.getPinCode());
			        buyer.setPermanentFullAddress(pa.getFullAddress());

			  //      if (pa.getState() != null) buyer.setPermanentStateId(Long.valueOf(pa.getState()));
			  //      if (pa.getDistrict() != null) buyer.setPermanentDistrictId(Long.valueOf(pa.getDistrict()));
			        Long perStateId = toLongOrNull(pa.getState());
			        Long perDistrictId = toLongOrNull(pa.getDistrict());

			        if (perStateId != null) buyer.setPermanentStateId(perStateId);
			        if (perDistrictId != null) buyer.setPermanentDistrictId(perDistrictId);
			        buyer.setPermanentStateName(pa.getStateName());
			        buyer.setPermanentDistrictName(pa.getDistrictName());
			        buyer.setPermanentPostofficeName(pa.getPostOfficeName());
			        
			    }

			    // ===== PRESENT =====
			    if (address.getPresent() != null) {
			        AddressDetails pr = address.getPresent();

			        buyer.setPresentCity(pr.getCity());
			        buyer.setPresentPinCode(pr.getPinCode());
			        buyer.setPresentFullAddress(pr.getFullAddress());

			   //     if (pr.getState() != null) buyer.setPresentStateId(Long.valueOf(pr.getState()));
			   //     if (pr.getDistrict() != null) buyer.setPresentDistrictId(Long.valueOf(pr.getDistrict()));
			        Long preStateId = toLongOrNull(pr.getState());
			        Long preDistrictId = toLongOrNull(pr.getDistrict());

			        if (preStateId != null) buyer.setPresentStateId(preStateId);
			        if (preDistrictId != null) buyer.setPresentDistrictId(preDistrictId);

			        buyer.setPresentStateName(pr.getStateName());
			        buyer.setPresentDistrictName(pr.getDistrictName());
			        buyer.setPresentPostofficeName(pr.getPostOfficeName());
			     
			    }
			 // 🔹 Set state_demography_id ONLY for Madhya Pradesh
			    System.out.println(" buyer.getPresentStateName() --->"+ buyer.getPresentStateName());
			    if (buyer.getPresentStateName() != null &&
			    	    buyer.getPresentStateName().trim().equalsIgnoreCase("MadhyaPradesh")) {

			    	    Demography mpState = demographyRepository.findBydemoGraphyId(1L);

			    	    if (mpState != null) {
			    	        buyer.setStateDemography(mpState);
			    	    }
			    	}



			}
			
			/*
			 * // Address Address address = bean.getAddress(); if (address.getPermanent() !=
			 * null) { AddressDetails permanentAddress = address.getPermanent(); String city
			 * = permanentAddress.getCity(); Integer district =
			 * permanentAddress.getDistrict(); String fullAddress =
			 * permanentAddress.getFullAddress(); String pincode =
			 * permanentAddress.getPinCode(); String state = permanentAddress.getState();
			 * 
			 * buyer.setPermanentCity(city);
			 * buyer.setPermanentDistrictId(Long.valueOf(district));
			 * buyer.setPermanentFullAddress(fullAddress);
			 * buyer.setPermanentPinCode(pincode);
			 * 
			 * buyer.setPermanentStateId(Long.valueOf(state));
			 * 
			 * AddressDetails presentAddress = address.getPresent(); String pcity =
			 * presentAddress.getCity(); Integer pdistrict = presentAddress.getDistrict();
			 * String pfullAddress = presentAddress.getFullAddress(); String ppincode =
			 * presentAddress.getPinCode(); String pstate = presentAddress.getState();
			 * 
			 * buyer.setPresentCity(pcity);
			 * buyer.setPresentDistrictId(Long.valueOf(pdistrict));
			 * buyer.setPresentFullAddress(pfullAddress); buyer.setPresentPinCode(ppincode);
			 * buyer.setPresentStateId(Long.valueOf(pstate)); }
			 */

//            	Demography d = new Demography();
//            	d.setDemoGraphyId(bean.getDistrictDemographyId());
//	            seller.setDistrictDemography(d);
//				seller.setStateDemography(d);
			// seller.setPermanentStateId(Long.valueOf(state));

//	            // 3️ Map present & permanent address from Bean (if present)
//	            if (bean.getPresentStateId() != null) seller.setPresentStateId(bean.getPresentStateId());
//	            if (bean.getPresentDistrictId() != null) seller.setPresentDistrictId(bean.getPresentDistrictId());
//	            seller.setPresentCity(bean.getPresentCity());
//	            seller.setPresentPinCode(bean.getPresentPinCode());
//	            seller.setPresentFullAddress(bean.getPresentFullAddress());
//
//	            if (bean.getPermanentStateId() != null) seller.setPermanentStateId(bean.getPermanentStateId());
//	            if (bean.getPermanentDistrictId() != null) seller.setPermanentDistrictId(bean.getPermanentDistrictId());
//	            seller.setPermanentCity(bean.getPermanentCity());
//	            seller.setPermanentPinCode(bean.getPermanentPinCode());
//	            seller.setPermanentFullAddress(bean.getPermanentFullAddress());

			// 4️ Create linked User
			if (userService.findByUserName(bean.getUsername()) == null) {
				UserBean userBean = new UserBean();
				userBean.setUsername(bean.getMobileNo());
				userBean.setName(bean.getFirstName() + " " + bean.getLastName());
				userBean.setMobileNo(bean.getMobileNo());
				userBean.setEmailId(bean.getEmailId());
				userBean.setPassword(bean.getPassword());
				userBean.setStatus(Constants.STATUS_ACTIVE);

				Users user = userService.addSeller(userBean);
				buyer.setUsers(user);
			}

			// 5️ Save Customer
			customerRepository.save(buyer);
		

//			// 🔹 WhatsApp notification for registration
//			String mobileNum = buyer.getMobileNo();
//			String username = buyer.getFirstName();
//
//			logger.info(
//			    "sendWhatsappMessage CALLED | event={} | mobile={} | vars={}",
//			    WhatsappEvent.CUSTOMER_REGISTRATION_COMPLETE,
//			    mobileNum,
//			    Arrays.asList(username)
//			);
//
//			sendWhatsappMessageNotifications.sendWhatsappMessage(
//			    WhatsappEvent.CUSTOMER_REGISTRATION_COMPLETE,
//			    "hi",
//			    mobileNum,
//			    Arrays.asList(username)
//			);

			// 6️ Prepare success response
			String msg = "Your registration has been successfully completed, Please login.";
			responseObject.setSuccessMessage(msg);
			responseObject.setFlag(true);
			responseObject.setStatus(true);
			responseObject.setMessage(msg);
			
			//**********success sms**********************
			String mobileNo=bean.getMobileNo();
			String userName=bean.getFirstName();
			commonService.customerRegistrationSuccessSMS( mobileNo, userName);

		} catch (SUPBusinessException e) {
			responseObject.setFlag(false);
			responseObject.setSuccessMessage("");
			String o = "Exception caught! Your Mobile No. is already registered in the system. Kindly contact the administrator or try with another mobile no.";
			responseObject.setMessage(o);
			responseObject.setErrorMessage(
					o);
			logger.error("Business Exception in addSeller: {}", e.getMessage());

		} catch (Exception e) {
			responseObject.setFlag(false);
			responseObject.setSuccessMessage("");
			String o = "There is some error while processing your request, please try again later.";
			responseObject.setMessage(o);
			responseObject
					.setErrorMessage(o);
			logger.error("Error in addSeller method", e);
		}

		return responseObject;
	}

	@Override
	public Boolean checkCutomerMobileNo(String mobileNo) throws Exception {
		try {
			// long count = customerRepository.countByMobileNoAndIsMobileVerified(mobileNo,
			// true);
			Users users = userService.findByUserNameOrMobileNo(mobileNo, mobileNo);
			// System.out.println("mobile count : "+count);
			// return count > 0 ? false : true;
			if (users != null)
				return false;
			else
				return true;
		} catch (Exception e) {
			logger.error("Error in checking mobile {}", e);
			return false;
		}
	}

	@Override
	public int getCustomerListCount(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap) {
		int rowCounts = 0;
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json =
			// demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
			rowCounts = mpMartDAO.getCustomerListCount(pageable, userProfileBean, DemographyBeanList, requestMap);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching Merchant List " + e);
		}
		return rowCounts;
	}

	@Override
	public List<CustomerBean> getCustomerList(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<CustomerBean> beanList = new ArrayList<>();
		try {
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);
			// fetch Search List
			// DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
			// userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<>();// json.getAaData();
			beanList = mpMartDAO.getCustomerList(pageable, userProfileBean, DemographyBeanList, requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching SRLM SHGs Information " + e);
		}
		return beanList;
	}

	// customer edit profile changes

	/* ------------------- Update Customer ------------------- */
	
	public String updateCustomerDetailsForEditPage(CustomerBean bean) {
	    if (bean == null || bean.getId() == null) {
	        return "Invalid request: Missing customer ID";
	    }

	    Optional<Customer> customer = customerRepository.findById(bean.getId());
	    if (customer.isEmpty()) {
	        return "Customer not found with ID: " + bean.getId();
	    }

	    updateCustomerEntityWithBeanData(bean, customer.get());

	    try {
	    	Customer savedCustomer = customerRepository.save(customer.get());
	        
	        // 🔹 WhatsApp notification
	        String mobileNo = savedCustomer.getMobileNo();
	        String userName = savedCustomer.getFirstName();

	        logger.info(
	            "sendWhatsappMessage CALLED | event={} | mobile={} | vars={}",
	            WhatsappEvent.Change_Profile,
	            mobileNo,
	            Arrays.asList(userName)
	        );

	        sendWhatsappMessageNotifications.sendWhatsappMessage(
	            WhatsappEvent.Change_Profile,
	            "en",
	            mobileNo,
	            Arrays.asList(userName)
	        );

	        sendSmsMessageNotifications.sendSmsMessage(
	            SmsEvent.CHANGE_PROFILE,
	            "en",
	            mobileNo,
	            Arrays.asList(userName != null ? userName : "")
	        );
	        
	        return "Success";
	    } catch (Exception e) {
	        e.printStackTrace();
	        return "Error updating customer: " + e.getMessage();
	    }
	}
	/*
	 * public String updateCustomerDetailsForEditPage(CustomerBean bean) { if (bean
	 * == null || bean.getId() == null) { return
	 * "Invalid request: Missing customer ID"; }
	 * 
	 * Optional<Customer> customerOpt =
	 * Optional.ofNullable(customerRepository.findById(bean.getId())); if
	 * (!customerOpt.isPresent()) { return "Customer not found with ID: " +
	 * bean.getId(); }
	 * 
	 * Customer customer = customerOpt.get();
	 * 
	 * updateCustomerEntityWithBeanData(bean, customer);
	 * 
	 * try { customerRepository.save(customer); return "Success"; } catch (Exception
	 * e) { e.printStackTrace(); return "Error updating customer: " +
	 * e.getMessage(); } }
	 */

	/* ------------------- Update Entity Helper ------------------- */
	
	private void updateCustomerEntityWithBeanData(CustomerBean bean, Customer customer) {
	    customer.setFirstName(defaultIfNull(bean.getFirstName(), customer.getFirstName()));
	    customer.setLastName(defaultIfNull(bean.getLastName(), customer.getLastName()));
	    customer.setMobileNo(defaultIfNull(bean.getMobileNo(), customer.getMobileNo()));
	    customer.setEmailId(defaultIfNull(bean.getEmailId(), customer.getEmailId()));

	    if (customer.getUsers() != null) {
	        customer.getUsers().setEmailId(defaultIfNull(bean.getEmailId(), customer.getEmailId()));
	    }

	    if (bean.getAddress() != null) {

	        // PERMANENT
	        updateAddressDetailsV2(
	            bean.getAddress().getPermanent(),
	            customer::setPermanentStateId,
	            customer::setPermanentDistrictId,
	            customer::setPermanentPinCode,
	            customer::setPermanentFullAddress,
	            customer::setPermanentStateName,
	            customer::setPermanentDistrictName,
	            customer::setPermanentPostofficeName
	        );

	        // PRESENT
	        updateAddressDetailsV2(
	            bean.getAddress().getPresent(),
	            customer::setPresentStateId,
	            customer::setPresentDistrictId,
	            customer::setPresentPinCode,
	            customer::setPresentFullAddress,
	            customer::setPresentStateName,
	            customer::setPresentDistrictName,
	            customer::setPresentPostofficeName
	        );
	    }
	}

	
	private void updateAddressDetailsV2(
	        AddressDetails details,
	        java.util.function.Consumer<Long> setStateId,
	        java.util.function.Consumer<Long> setDistrictId,
	        java.util.function.Consumer<String> setPin,
	        java.util.function.Consumer<String> setFullAddress,
	        java.util.function.Consumer<String> setStateName,
	        java.util.function.Consumer<String> setDistrictName,
	        java.util.function.Consumer<String> setPostOfficeName
	) {
	    if (details == null) return;

	    Long stateId = toLongOrNull(details.getState());
	    Long districtId = toLongOrNull(details.getDistrict());

	    if (stateId != null) setStateId.accept(stateId);
	    if (districtId != null) setDistrictId.accept(districtId);

	    setPin.accept(Optional.ofNullable(details.getPinCode()).orElse(""));
	    setFullAddress.accept(Optional.ofNullable(details.getFullAddress()).orElse(""));

	    // ✅ NEW fields from pincode lookup
	    setStateName.accept(Optional.ofNullable(details.getStateName()).orElse(""));
	    setDistrictName.accept(Optional.ofNullable(details.getDistrictName()).orElse(""));
	    setPostOfficeName.accept(Optional.ofNullable(details.getPostOfficeName()).orElse(""));
	}

	private Long toLongOrNull(Object val) {
	    if (val == null) return null;
	    String s = String.valueOf(val).trim();
	    if (s.isEmpty()) return null;
	    try { return Long.valueOf(s); } catch (Exception e) { return null; }
	}

	private String defaultIfNull(String newVal, String existingVal) {
	    return newVal != null ? newVal : existingVal;
	}
	/*
	 * private void updateCustomerEntityWithBeanData(CustomerBean bean, Customer
	 * customer) { customer.setFirstName(defaultIfNull(bean.getFirstName(),
	 * customer.getFirstName()));
	 * customer.setLastName(defaultIfNull(bean.getLastName(),
	 * customer.getLastName()));
	 * customer.setMobileNo(defaultIfNull(bean.getMobileNo(),
	 * customer.getMobileNo()));
	 * customer.setEmailId(defaultIfNull(bean.getEmailId(), customer.getEmailId()));
	 * 
	 * if (customer.getUsers() != null) { String newEmail =
	 * defaultIfNull(bean.getEmailId(), "");
	 * customer.getUsers().setEmailId(newEmail); }
	 * 
	 * if (bean.getAddress() != null) {
	 * updateAddressDetails(bean.getAddress().getPermanent(),
	 * customer::setPermanentStateId, customer::setPermanentDistrictId,
	 * customer::setPermanentCity, customer::setPermanentPinCode,
	 * customer::setPermanentFullAddress);
	 * 
	 * updateAddressDetails(bean.getAddress().getPresent(),
	 * customer::setPresentStateId, customer::setPresentDistrictId,
	 * customer::setPresentCity, customer::setPresentPinCode,
	 * customer::setPresentFullAddress); } }
	 */
	/* ------------------- Address Helper ------------------- */
	private void updateAddressDetails(AddressDetails details, java.util.function.Consumer<Long> setState,
			java.util.function.Consumer<Long> setDistrict, java.util.function.Consumer<String> setCity,
			java.util.function.Consumer<String> setPin, java.util.function.Consumer<String> setFullAddress) {
		if (details != null) {
			if (details.getState() != null) {
				try {
					setState.accept(Long.parseLong(details.getState()));
				} catch (NumberFormatException e) {
					// log warning
				}
			}
			if (details.getDistrict() != null) {
				setDistrict.accept(details.getDistrict().longValue());
			}
			setCity.accept(Optional.ofNullable(details.getCity()).orElse(""));
			setPin.accept(Optional.ofNullable(details.getPinCode()).orElse(""));
			setFullAddress.accept(Optional.ofNullable(details.getFullAddress()).orElse(""));
		}
	}

	 
	/* ------------------- Get Customer Bean ------------------- */
	public CustomerBean getCustomerDetailsForEditPage(String userId) {
	    CustomerBean bean = new CustomerBean();

	    if (userId == null || userId.trim().isEmpty()) return bean;

	    Long uid;
	    try { uid = Long.parseLong(userId); }
	    catch (NumberFormatException ex) { return bean; }

	    Optional<Users> o = userRepository.findById(uid);
	    Users user = null;
	    if(o.isPresent()) {
	    	user= o.get();
	    }
	    if (user == null) return bean;

	    Optional<Customer> customerOpt = customerRepository.findByUsersId(user.getId());
	    return customerOpt.map(customer -> updateCustomerBeanWithEntity(customer, bean)).orElse(bean);
	}

	private CustomerBean updateCustomerBeanWithEntity(Customer customer, CustomerBean bean) {
	    bean.setId(customer.getId());
	    bean.setFirstName(customer.getFirstName());
	    bean.setLastName(customer.getLastName());
	    bean.setMobileNo(customer.getMobileNo());
	    bean.setEmailId(customer.getEmailId());

	   
	    bean.setGender(customer.getGender());
	    bean.setDob(customer.getDob());
	    
	    if (bean.getAddress() == null) bean.setAddress(new Address());
	    if (bean.getAddress().getPermanent() == null) bean.getAddress().setPermanent(new AddressDetails());
	    if (bean.getAddress().getPresent() == null) bean.getAddress().setPresent(new AddressDetails());

	    updateBeanAddressV2(bean.getAddress().getPermanent(),
	            customer.getPermanentStateId(),
	            customer.getPermanentDistrictId(),
	            customer.getPermanentPinCode(),
	            customer.getPermanentFullAddress(),
	            customer.getPermanentStateName(),
	            customer.getPermanentDistrictName(),
	            customer.getPermanentPostofficeName()
	    );

	    updateBeanAddressV2(bean.getAddress().getPresent(),
	            customer.getPresentStateId(),
	            customer.getPresentDistrictId(),
	            customer.getPresentPinCode(),
	            customer.getPresentFullAddress(),
	            customer.getPresentStateName(),
	            customer.getPresentDistrictName(),
	            customer.getPresentPostofficeName()
	    );

	    return bean;
	}
	
	private void updateBeanAddressV2(
	        AddressDetails details,
	        Long stateId, Long districtId,
	        String pinCode, String fullAddress,
	        String stateName, String districtName, String postOfficeName
	) {
	    details.setState(stateId != null ? String.valueOf(stateId) : "");
	    details.setDistrict(districtId != null ? districtId.intValue() : null);
	    details.setPinCode(Optional.ofNullable(pinCode).orElse(""));
	    details.setFullAddress(Optional.ofNullable(fullAddress).orElse(""));

	    // ✅ NEW
	    details.setStateName(Optional.ofNullable(stateName).orElse(""));
	    details.setDistrictName(Optional.ofNullable(districtName).orElse(""));
	    details.setPostOfficeName(Optional.ofNullable(postOfficeName).orElse(""));

	    // details.setCity(""); // city not available
	}

	private void updateBeanAddress(AddressDetails details, Long stateId, Long districtId,
	                               String city, String pinCode, String fullAddress) {
		details.setState(stateId != null ? String.valueOf(stateId) : null);
		details.setDistrict(districtId != null ? districtId.intValue() : null);
		details.setCity(Optional.ofNullable(city).orElse(""));
		details.setPinCode(Optional.ofNullable(pinCode).orElse(""));
		details.setFullAddress(Optional.ofNullable(fullAddress).orElse(""));
	}

	@Override
	public List<OrderCustomerReportDTO> fetchOrderReportData(int minLimit, int maxLimit, Pageable pageable,
			Map<String, String> requestMap, HttpServletRequest request) {

		try {
			StringBuilder comp = new StringBuilder(" WHERE 1=1 ");

			// ===== SEARCH =====
			String search = requestMap.get("searchBoxVal");
			if (search != null && !search.trim().isEmpty()) {
				search = search.trim();
				comp.append(" AND (u.name LIKE '%").append(search).append("%' OR toi.product_name LIKE '%")
						.append(search).append("%' OR tor.order_id LIKE '%").append(search).append("%') ");
			}

			// ===== FILTER BY ORDER STATUS =====
			String statusId = requestMap.get("statusId");
			if (statusId != null && !statusId.trim().isEmpty()) {
				comp.append(" AND tor.order_status_id = ").append(statusId.trim()).append(" ");
			}

			// ===== DATE RANGE =====
			String fromDate = requestMap.get("fromDate");
			String toDate = requestMap.get("toDate");
			if (fromDate != null && toDate != null && !fromDate.isEmpty() && !toDate.isEmpty()) {
				comp.append(" AND tor.order_date BETWEEN '").append(fromDate.trim()).append("' AND '")
						.append(toDate.trim()).append("' ");
			}

			// ===== MAIN SQL =====
			String sql = "SELECT tor.order_id, u.name AS customer_name, toi.product_name, "
					+ "tor.order_date, mos.status_name, tor.payment_method_id, " + "tosh.changed_at AS dispatch_time, "
					+ "TIMESTAMPDIFF(HOUR, tor.order_date, tosh.changed_at) AS hours_diff, "
					+ "tosh1.changed_at AS delivered_time, " + "tor.cancelled_reason AS cancellation_reason, "
					+ "tr.refund_status AS refund_status, "
					+ "toir.returned_qty, torr.return_reason AS reason_for_return, "
					+ "torr.return_status AS return_approval_status " + "FROM tbl_orders tor "
					+ "INNER JOIN users u ON u.id = tor.user_id "
					+ "INNER JOIN tbl_order_items toi ON tor.order_id = toi.order_id "
					+ "LEFT JOIN mst_order_status mos ON mos.status_id = tor.order_status_id "
					+ "LEFT JOIN tbl_order_status_history tosh ON tosh.order_id = toi.order_id AND tosh.to_status_id = 4 "
					+ "LEFT JOIN tbl_order_status_history tosh1 ON tosh1.order_id = toi.order_id AND tosh1.to_status_id = 5 "
					+ "LEFT JOIN tbl_refunds tr ON tr.order_id = tor.order_id "
					+ "LEFT JOIN tbl_order_returns torr ON torr.order_id = tor.order_id "
					+ "LEFT JOIN tbl_order_item_returns toir ON toir.order_item_id = toi.order_item_id "
					+ comp.toString() + " ORDER BY tor.order_date DESC " + " LIMIT " + minLimit + "," + maxLimit;

			String columns = "order_id,customer_name,product_name,order_date,status_name,payment_method_id,"
					+ "dispatch_time,hours_diff,delivered_time,cancellation_reason,refund_status,"
					+ "returned_qty,reason_for_return,return_approval_status";

			List<Map<String, String>> rows = commonDAO.getTableDataBySqlAndColumnNames(sql, columns);
			List<OrderCustomerReportDTO> out = new ArrayList<>();

			if (rows != null) {
				for (Map<String, String> m : rows) {
					OrderCustomerReportDTO d = new OrderCustomerReportDTO();
					d.setOrderId(m.getOrDefault("order_id", "").trim());
					d.setCustomerName(m.getOrDefault("customer_name", "").trim());
					d.setProductName(m.getOrDefault("product_name", "").trim());
					d.setOrderDate(m.getOrDefault("order_date", "").trim());
					d.setStatusName(m.getOrDefault("status_name", "").trim());
					d.setPaymentMethodId(m.getOrDefault("payment_method_id", "").trim());
					d.setDispatchTime(m.getOrDefault("dispatch_time", "").trim());
					d.setHoursDiff(m.getOrDefault("hours_diff", "").trim());
					d.setCancellationReason(m.getOrDefault("cancellation_reason", "").trim());
					d.setRefundStatus(m.getOrDefault("refund_status", "").trim());
					d.setReturnedQty(m.get("returned_qty") == null || m.get("returned_qty").trim().isEmpty() ? 0
							: Integer.parseInt(m.get("returned_qty").trim()));
					d.setReturnReason(m.getOrDefault("reason_for_return", "").trim());
					d.setReturnApprovalStatus(m.getOrDefault("return_approval_status", "").trim());
					out.add(d);
				}
			}

			return out;

		} catch (Exception e) {
			logger.error("Error in fetchOrderReportData", e);
			return Collections.emptyList();
		}
	}

	@Override
	public int fetchOrderReportDataCount(int min, int max, Pageable pageable, Map<String, String> filterMap,
			HttpServletRequest request) {
		// TODO Auto-generated method stub

		try {
			StringBuilder comp = new StringBuilder(" WHERE 1=1 ");

			// ===== SEARCH =====
			String search = request.getParameter("searchBoxVal");
			if (search != null && !search.trim().isEmpty()) {
				search = search.trim();
				comp.append(" AND (u.name LIKE '%").append(search).append("%' OR toi.product_name LIKE '%")
						.append(search).append("%' OR tor.order_id LIKE '%").append(search).append("%') ");
			}

			// ===== FILTER =====
			String statusId = filterMap.get("statusId");
			if (statusId != null && !statusId.trim().isEmpty()) {
				comp.append(" AND tor.order_status_id = ").append(statusId.trim()).append(" ");
			}

			// ===== DATE RANGE =====
			String from = filterMap.get("fromDate");
			String to = filterMap.get("toDate");
			if (from != null && to != null && !from.isEmpty() && !to.isEmpty()) {
				comp.append(" AND tor.order_date BETWEEN '").append(from.trim()).append("' AND '").append(to.trim())
						.append("' ");
			}

			// ===== COUNT SQL =====
			String countSql = "SELECT COUNT(*) AS cnt " + "FROM tbl_orders tor "
					+ "INNER JOIN tbl_order_items toi ON tor.order_id = toi.order_id "
					+ "INNER JOIN users u ON u.id = tor.user_id "
					+ "LEFT JOIN mst_order_status mos ON mos.status_id = tor.order_status_id " + comp.toString();

			List<Map<String, String>> rs = commonDAO.getTableDataBySqlAndColumnNames(countSql, "cnt");

			if (rs != null && !rs.isEmpty()) {
				String val = rs.get(0).get("cnt");
				if (val != null && !val.trim().isEmpty()) {
					return Integer.parseInt(val.trim());
				}
			}

			return 0;

		} catch (Exception e) {
			logger.error("Error in fetchOrderReportDataCount", e);
			return 0;
		}
	}

	@Override
	public  List<OrderCustomerReportDTO> fetchCustomerOrderReport(int min, int max, Pageable pageable,
			Map<String, String> filterMap, HttpServletRequest request) {
		// TODO Auto-generated method stub
		 try {
	            String compQuery = " WHERE 1=1 ";

	            // ----- SEARCH FILTER -----
	            String searchBoxVal = filterMap.get("searchBoxVal");
	            if (searchBoxVal != null && !searchBoxVal.trim().isEmpty()) {
	                String s = searchBoxVal.trim();
	                compQuery += " AND u.username LIKE '%" + s + "%' ";
	            }

	            // ----- DATE FILTER -----
	            String fromDate = filterMap.get("fromDate");
	            String toDate = filterMap.get("toDate");
	            if (fromDate != null && toDate != null && !fromDate.isEmpty() && !toDate.isEmpty()) {
	                compQuery += " AND o.order_date BETWEEN '" + fromDate.trim() + "' AND '" + toDate.trim() + "' ";
	            }

	            String sql = "SELECT " +
	                    "    u.username AS customer_name, " +
	                    "    COUNT(o.order_id) AS number_of_orders, " +
	                    "    SUM(o.total_amount) AS total_amount_spent, " +
	                    "    (COUNT(o.order_id) - 1) AS repeat_purchase_count, " +
	                    "    ROUND( " +
	                    "        ( " +
	                    "            SELECT COUNT(*) " +
	                    "            FROM ( " +
	                    "                SELECT oi.product_id, COUNT(DISTINCT o2.order_id) AS times_ordered " +
	                    "                FROM tbl_orders o2 " +
	                    "                JOIN tbl_order_items oi ON oi.order_id = o2.order_id " +
	                    "                WHERE o2.user_id = u.id " +
	                    "                GROUP BY oi.product_id " +
	                    "                HAVING times_ordered > 1 " +
	                    "            ) AS repeated_products " +
	                    "        ) / " +
	                    "        (SELECT COUNT(DISTINCT oi2.product_id) " +
	                    "         FROM tbl_orders o3 " +
	                    "         JOIN tbl_order_items oi2 ON oi2.order_id = o3.order_id " +
	                    "         WHERE o3.user_id = u.id) * 100, 2" +
	                    "    ) AS repeat_purchase_percentage " +
	                    "FROM tbl_orders o " +
	                    "INNER JOIN users u ON u.id = o.user_id " + compQuery +
	                    "GROUP BY u.id, u.username " +
	                    "ORDER BY repeat_purchase_percentage DESC " +
	                    "LIMIT " + min + "," + max;

	            List<Map<String, String>> rows = commonDAO.getTableDataBySqlAndColumnNames(
	                    sql, "customer_name,number_of_orders,total_amount_spent,repeat_purchase_count,repeat_purchase_percentage");

	            List<OrderCustomerReportDTO> out = new ArrayList<>();
	            if (rows != null) {
	                for (Map<String, String> m : rows) {
	                	OrderCustomerReportDTO dto = new OrderCustomerReportDTO();
	                    dto.setCustomerName(m.get("customer_name") == null ? "" : m.get("customer_name").trim());
	                    dto.setNumberOfOrders(m.get("number_of_orders") == null ? 0 : Integer.parseInt(m.get("number_of_orders")));
	                    dto.setTotalAmountSpent(m.get("total_amount_spent") == null ? 0.0 : Double.parseDouble(m.get("total_amount_spent")));
	                    dto.setRepeatPurchaseCount(m.get("repeat_purchase_count") == null ? 0 : Integer.parseInt(m.get("repeat_purchase_count")));
	                    dto.setRepeatPurchasePercentage(m.get("repeat_purchase_percentage") == null ? 0.0 : Double.parseDouble(m.get("repeat_purchase_percentage")));
	                    out.add(dto);
	                }
	            }

	            return out;

	        } catch (Exception e) {
	            e.printStackTrace();
	            return Collections.emptyList();
	        }
	}

	@Override
	public int fetchCustomerOrderReportCount(int min, int max, Pageable pageable, Map<String, String> filterMap,
			HttpServletRequest request) {
		// TODO Auto-generated method stub
		try {
            String compQuery = " WHERE 1=1 ";

            String searchBoxVal = filterMap.get("searchBoxVal");
            if (searchBoxVal != null && !searchBoxVal.trim().isEmpty()) {
                compQuery += " AND u.username LIKE '%" + searchBoxVal.trim() + "%' ";
            }

            String fromDate = filterMap.get("fromDate");
            String toDate = filterMap.get("toDate");
            if (fromDate != null && toDate != null && !fromDate.isEmpty() && !toDate.isEmpty()) {
                compQuery += " AND o.order_date BETWEEN '" + fromDate.trim() + "' AND '" + toDate.trim() + "' ";
            }

            String countSql = "SELECT COUNT(DISTINCT u.id) AS cnt " +
                    "FROM tbl_orders o " +
                    "INNER JOIN users u ON u.id = o.user_id " + compQuery;

            List<Map<String, String>> rs = commonDAO.getTableDataBySqlAndColumnNames(countSql, "cnt");
            if (rs != null && !rs.isEmpty()) {
                String v = rs.get(0).get("cnt");
                if (v != null && !v.trim().isEmpty()) {
                    return Integer.parseInt(v.trim());
                }
            }
            return 0;

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
	}

	@Override
	public Page<Customer> getCustomers(String search, int start, int length) {
		Pageable pageable = PageRequest.of(start / length, length);

		if (search != null && !search.trim().isEmpty()) {
			return customerRepository
					.findBySearchVal(search,pageable);
		}

		return customerRepository.findAll(pageable);
	}

}
