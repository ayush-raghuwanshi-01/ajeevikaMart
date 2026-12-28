package com.mapit.sup.service.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.UserDepartmentBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.entity.DepartmentFeature;
import com.mapit.sup.entity.DepartmentSubroleFeatureMapping;
import com.mapit.sup.entity.DepartmentSubroleMapping;
import com.mapit.sup.entity.UserDepartment;
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.DepartmentFeatureRepository;
import com.mapit.sup.repository.DepartmentSubRoleFeatureMappingRepository;
import com.mapit.sup.repository.DepartmentSubRoleMappingRepository;
import com.mapit.sup.repository.SubDepartmentRepository;
import com.mapit.sup.repository.UserDepartmentRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.DepartmentFeatureService;
import com.mapit.sup.trade.config.UniPayProperties;

@Service
public class DepartmentFeatureServiceImpl implements DepartmentFeatureService {

	public static final Logger logger = LoggerFactory.getLogger(DepartmentFeatureServiceImpl.class);

	@Autowired
	DepartmentFeatureRepository DepartmentFeatureRepository;

	@Autowired
	DepartmentSubRoleMappingRepository DepartmentSubRoleMappingRepository;

	@Autowired
	SubDepartmentRepository subDepartmentRepository;
	
	@Autowired
	DepartmentSubRoleFeatureMappingRepository asfmRepository;

	@Autowired
	UserDepartmentRepository userDepartmentRepository;

	@Autowired
	ConvertService convertService;

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	private CommonService commonService;

	@Autowired
	private UniPayProperties uniPayProperties;

	@Override
	public List<DepartmentFeature> findAllByDepartmentId(ProfileBean userProfileBean, Users userEntity) {
		List<DepartmentFeature> DepartmentFeatureList = new ArrayList<DepartmentFeature>();
		List<DepartmentFeature> sortedList = new ArrayList<DepartmentFeature>();
		try {
			//String role=sessionUser.getAuthorities().toString();
			Long userId = userEntity.getId();
			UserDepartment departmentUser = userDepartmentRepository.findByUserId(userId);
			UserDepartmentBean userDepartmentBean = convertService.convertUserDepartmentEntityToBean(departmentUser);
          
			// DemographyBean demographyBean=
			// userDepartmentBean.getOffice().getDemography();
			List<DepartmentSubroleFeatureMapping> asfmList = new ArrayList<>();
			
			if(userDepartmentBean.getOffice() != null
					&& userDepartmentBean.getOffice().getSubDepartment() != null
					&& userDepartmentBean.getOffice().getSubDepartment().getSubDepartmentId() != null
					&& userDepartmentBean.getOffice().getDemography().getDemographyTypeBean().getDemograpgyTypeId() != null) {
				DepartmentSubroleMapping asm = DepartmentSubRoleMappingRepository.findBySubDepartmentIdAndDemographytypeId(
						userDepartmentBean.getOffice().getSubDepartment().getSubDepartmentId(),
						userDepartmentBean.getOffice().getDemography().getDemographyTypeBean().getDemograpgyTypeId());
				
				asfmList = asfmRepository.findBySubRole(asm.getDeptSubRole());
			}
			
			List<String> type = new ArrayList<String>();
			type.add("MENU");
			type.add("SUBMENU");

			for (DepartmentSubroleFeatureMapping asfm : asfmList) {
				// DepartmentFeature DepartmentFeature=
				// DepartmentFeatureRepository.findByIdAndType(asfm.getDeptFeature(),"MENU");
				DepartmentFeature DepartmentFeature = DepartmentFeatureRepository
						.findByIdAndTypeIn(asfm.getDeptFeature(), type);
				DemographyBean parentDemography = CommonData.getInstance().demography
						.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
				if (DepartmentFeature != null) {

					if ((userProfileBean.getUserDepartment().getIsFinanceUser() != null
							&& userProfileBean.getUserDepartment().getIsFinanceUser().longValue() == 2L)
							&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
									.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
							&& parentDemography.getDemographyTypeBean()
									.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE) {

						if (DepartmentFeature.getActionUrl().equals("#OrderAndPayment")
								|| DepartmentFeature.getActionUrl().equals("#dashboard")
								|| DepartmentFeature.getActionUrl().equals("#viewUniformOrder")
								|| DepartmentFeature.getActionUrl().equals("#viewPaymentFilePFMS")
								|| DepartmentFeature.getActionUrl().equals("#initiateAdvancePaymentPFMS")
								|| DepartmentFeature.getActionUrl().equals("#unmapping")
								|| DepartmentFeature.getActionUrl().equals("#orderCancellation")
								|| DepartmentFeature.getActionUrl().equals("#cancelOrder")
								|| DepartmentFeature.getActionUrl().equals("#projectedAdvancePayment")
								|| DepartmentFeature.getActionUrl().equals("#initiateFinalPaymentPFMS")
								|| DepartmentFeature.getActionUrl().equals("#uploadResponseFile")
								|| DepartmentFeature.getActionUrl().equals("#uploadPdfFile")
								|| DepartmentFeature.getActionUrl().equals("#uploadVendorId")
								|| DepartmentFeature.getActionUrl().equals("#updatePaymentStatus")
								|| DepartmentFeature.getActionUrl().equals("#bulkUploadVendorId")
								|| DepartmentFeature.getActionUrl().equals("#sessionMaster")
								|| DepartmentFeature.getActionUrl().equals("#confirmPaymentStatus")
								|| DepartmentFeature.getActionUrl().equals("#bankMaster")
								|| DepartmentFeature.getActionUrl().equals("#approvalPaymentStatus")) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					} else if (DepartmentFeature.getActionUrl().equals("#initiateAdvancePaymentPFMS")) {

					} else if (DepartmentFeature.getActionUrl().equals("#uploadPdfFile")) {
					} else if (DepartmentFeature.getActionUrl().equals("#uploadVendorId")) {
					} else if (DepartmentFeature.getActionUrl().equals("#initiateFinalPaymentPFMS")) {
					} else if (DepartmentFeature.getActionUrl().equals("#unmapping")) {
					} else if (DepartmentFeature.getActionUrl().equals("#orderCancellation")) {
					} else if (DepartmentFeature.getActionUrl().equals("#cancelOrder")) {
					} else if (DepartmentFeature.getActionUrl().equals("#uploadResponseFile")) {
					} else if (DepartmentFeature.getActionUrl().equals("#projectedAdvancePayment")) {
					} else if (DepartmentFeature.getActionUrl().equals("#updatePaymentStatus")) {
					} else if (DepartmentFeature.getActionUrl().equals("#confirmPaymentStatus")) {
					} else if (DepartmentFeature.getActionUrl().equals("#bankMaster")) {
					} else if (DepartmentFeature.getActionUrl().equals("#approvalPaymentStatus")) {
					} else if (DepartmentFeature.getActionUrl().equals("#bulkUploadVendorId")) {
					} else if (DepartmentFeature.getActionUrl().equals("#shgSchoolMapping")) {
					} else if (DepartmentFeature.getActionUrl().equals("#sessionMaster")) {


						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
										|| userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
												.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)
										|| userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
												.equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD))
								&& ((parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT)
										|| (parentDemography.getDemographyTypeBean()
												.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK))) {
							DepartmentFeatureList.add(DepartmentFeature);
						}

					} else if (DepartmentFeature.getActionUrl().equals("#initiateAdvancePayment")
							|| DepartmentFeature.getActionUrl().equals("#initiateIntermediatePayment")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE
										|| parentDemography.getDemographyTypeBean()
												.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT)) {
							if ((userProfileBean.getUserDepartment().getIsFinanceUser() != null
									&& userProfileBean.getUserDepartment().getIsFinanceUser().longValue() == 1L)
									|| parentDemography.getDemographyTypeBean()
											.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {
								DepartmentFeatureList.add(DepartmentFeature);
							}
						}
					} else if (DepartmentFeature.getActionUrl().equals("#initiateFinalPayment")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT)) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					}
			 
					else if (DepartmentFeature.getActionUrl().equals("#initiateFinalPaymentPFMS")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED))
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT)) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					} else if (DepartmentFeature.getActionUrl().equals("#orderDescriptionDetails")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK)) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					} else if (DepartmentFeature.getActionUrl().equals("#shgProductMappingList")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK)) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					} else if (DepartmentFeature.getActionUrl().equals("#shgProductMappingApproval")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_DISTRICT
										|| parentDemography.getDemographyTypeBean()
												.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					} else if (DepartmentFeature.getActionUrl().equals("#memberActivity")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK)) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					} else if (DepartmentFeature.getActionUrl().equals("#manageCategory")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					} else if (DepartmentFeature.getActionUrl().equals("#manageProduct")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					} else if (DepartmentFeature.getActionUrl().equals("#activityCategory")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					} else if (DepartmentFeature.getActionUrl().equals("#manageActivity")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
								&& (parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE)) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					} else if (DepartmentFeature.getActionUrl().equals("#shgProductMapping")) {
						if (userProfileBean != null && userProfileBean.getOffice() != null
								&& (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM) 
										|| userProfileBean.getUser().getRole().getRoleCode().equalsIgnoreCase(Constants.ROLE_SHG))
								&& ((parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_BLOCK))) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					} 
					//--------------------------------------------------------------------------------------------------
					else if (DepartmentFeature.getActionUrl().equals("#addService")) {

					    if (userProfileBean != null
					            && userProfileBean.getOffice() != null
					            && userProfileBean.getOffice().getSubDepartment()
					                    .getSubDepartmentCode()
					                    .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					            && parentDemography.getDemographyTypeBean()
					                    .getDemograpgyTypeId()
					                    == Constants.DEMOGRAPHY_TYPEID_STATE) {

					        DepartmentFeatureList.add(DepartmentFeature);
					    }
					}
					
					else if (DepartmentFeature.getActionUrl().equals("#goToUnipayPortal")) {
						
						if (userProfileBean != null
								&& isAllowedUnipaySsoUser(userEntity)
								&& userProfileBean.getOffice() != null
								&& userProfileBean.getOffice().getSubDepartment()
								.getSubDepartmentCode()
								.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
								&& parentDemography.getDemographyTypeBean()
								.getDemograpgyTypeId()
								== Constants.DEMOGRAPHY_TYPEID_STATE) {
							
							DepartmentFeatureList.add(DepartmentFeature);
						}
					}
					
					
					else if (DepartmentFeature.getActionUrl().equals("#serviceRequestList")) {

					    if (userProfileBean != null
					            && userProfileBean.getOffice() != null
					            && userProfileBean.getOffice().getSubDepartment()
					                    .getSubDepartmentCode()
					                    .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					            && parentDemography.getDemographyTypeBean()
					                    .getDemograpgyTypeId()
					                    == Constants.DEMOGRAPHY_TYPEID_STATE) {

					        DepartmentFeatureList.add(DepartmentFeature);
					    }
					}
					
					
					else if (DepartmentFeature.getActionUrl().equals("#serviceProviderApprovalList")) {

					    if (userProfileBean != null
					            && userProfileBean.getOffice() != null
					            && userProfileBean.getOffice().getSubDepartment()
					                    .getSubDepartmentCode()
					                    .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					            && parentDemography.getDemographyTypeBean()
					                    .getDemograpgyTypeId()
					                    == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {

					        DepartmentFeatureList.add(DepartmentFeature);
					    }
					}
					
					
					else if (DepartmentFeature.getActionUrl().equals("#serviceRequest")) {

					    if (userProfileBean != null
					            && userProfileBean.getOffice() != null
					            && userProfileBean.getOffice().getSubDepartment()
					                    .getSubDepartmentCode()
					                    .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					            && parentDemography.getDemographyTypeBean()
					                    .getDemograpgyTypeId()
					                    == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {

					        DepartmentFeatureList.add(DepartmentFeature);
					    }
					}
					
					
					
					else if (DepartmentFeature.getActionUrl().equals("#servicesApprovalList")) {

					    if (userProfileBean != null
					            && userProfileBean.getOffice() != null
					            && userProfileBean.getOffice().getSubDepartment()
					                    .getSubDepartmentCode()
					                    .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
					            && parentDemography.getDemographyTypeBean()
					                    .getDemograpgyTypeId()
					                    == Constants.DEMOGRAPHY_TYPEID_DISTRICT) {

					        DepartmentFeatureList.add(DepartmentFeature);
					    }
					}

					else if (DepartmentFeature.getActionUrl().equals("#faqsmanage")) {
						// FAQ manage — State (admin) only; same pattern as #manageCategory / #addService
						if (userProfileBean != null
								&& userProfileBean.getOffice() != null
								&& userProfileBean.getOffice().getSubDepartment()
										.getSubDepartmentCode()
										.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
								&& parentDemography.getDemographyTypeBean()
										.getDemograpgyTypeId()
										== Constants.DEMOGRAPHY_TYPEID_STATE) {
							DepartmentFeatureList.add(DepartmentFeature);
						}
					}

					else if (DepartmentFeature.getActionUrl().equals("#shgPaymentDetails")
							|| DepartmentFeature.getActionUrl().equals("#sanctionOrders")
							|| DepartmentFeature.getActionUrl().equals("#retryFailedPayments")) {
						// Warehouse-only menus — WR* rebuild block below already adds these.
						// Do not expose to State/District/Block department users.
					}
					
					//--------------------------------------------------------------------------------------------------
					
					
					
					else {
						DepartmentFeatureList.add(DepartmentFeature);
					}

				}

			}

			/*
			 * if(asfmList.isEmpty()) { DepartmentFeature departmentFeature =
			 * DepartmentFeatureRepository.findByActionUrl("#shgProductMapping");//iamhere
			 * DepartmentFeatureList.add(departmentFeature); }
			 */
			
			if (asfmList.isEmpty()) {

			    DepartmentFeature df1 = DepartmentFeatureRepository
			            .findByActionUrl("#shgProductMapping");
			    if (df1 != null) {
			        DepartmentFeatureList.add(df1);
			    }

			    DepartmentFeature df2 = DepartmentFeatureRepository
			            .findByActionUrl("#shgProductMappingListSHG");
			    if (df2 != null) {
			        DepartmentFeatureList.add(df2);
			    }
			    DepartmentFeature df3 = DepartmentFeatureRepository
			    		.findByActionUrl("#viewInventorySHG");
			    if (df3 != null) {
			    	DepartmentFeatureList.add(df3);
			    }
			    DepartmentFeature df4 = DepartmentFeatureRepository
			    		.findByActionUrl("#dashboard");
			    if (df4 != null) {
			    	DepartmentFeatureList.add(df4);
			    }
			}
			
			//if ( role.contains(Constants.ROLE_WAREHOUSE)) {
			if ( userEntity.getUsername().contains("WR")) {
				DepartmentFeatureList.clear();
				DepartmentFeature df1 = DepartmentFeatureRepository
			            .findByActionUrl("#addinventory");
			    if (df1 != null) {
			        DepartmentFeatureList.add(df1);
			    }

			    DepartmentFeature df2 = DepartmentFeatureRepository
			            .findByActionUrl("#viewinventory");
			    if (df2 != null) {
			        DepartmentFeatureList.add(df2);
			    }
			    /*DepartmentFeature df3 = DepartmentFeatureRepository
			    		.findByActionUrl("#viewWarehouse");                                
			    if (df3 != null) {
			    	DepartmentFeatureList.add(df3);
			    }*/
			    DepartmentFeature df4 = DepartmentFeatureRepository
			    		.findByActionUrl("#dashboard");
			    if (df4 != null) {
			    	DepartmentFeatureList.add(df4);
			    }
			    DepartmentFeature df5 = DepartmentFeatureRepository
			    		.findByActionUrl("#viewAllReceipt");
			    if (df5 != null) {
			    	DepartmentFeatureList.add(df5);
			    }
			    DepartmentFeature df6 = DepartmentFeatureRepository
			    		.findByActionUrl("#shgPaymentDetails");
			    if (df6 != null) {
			    	DepartmentFeatureList.add(df6);
			    }
			    DepartmentFeature df7 = DepartmentFeatureRepository
			    		.findByActionUrl("#sanctionOrders");
			    if (df7 != null) {
			    	DepartmentFeatureList.add(df7);
			    }
			    DepartmentFeature df8 = DepartmentFeatureRepository
			    		.findByActionUrl("#requirementListUser");
			    if (df8 != null) {
			    	DepartmentFeatureList.add(df8);
			    }
			    DepartmentFeature df9 = DepartmentFeatureRepository
			    		.findByActionUrl("#retryFailedPayments");
			    if (df9 != null) {
			    	DepartmentFeatureList.add(df9);
			    }
			}
			
			
			sortedList = DepartmentFeatureList.stream().sorted(Comparator.comparingInt(DepartmentFeature::getOrderBy))
					.collect(Collectors.toList());
			
			
			

		} catch (Exception e) {
			logger.error("Unable to build department feature menu for user {}",
					userEntity == null ? null : userEntity.getUsername(), e);
		}
		return sortedList;
	}

	@Override
	public List<DepartmentFeature> getOptions(String userName) {

		List<DepartmentFeature> DepartmentFeatureList = new ArrayList<DepartmentFeature>();
		try {
			Users user = userRepository.findByUsernameAndStatusNot(userName, Constants.STATUS_DELETED);
			UserDepartment departmentUser = userDepartmentRepository.findByUserId(user.getId());
			UserDepartmentBean userDepartmentBean = convertService.convertUserDepartmentEntityToBean(departmentUser);
			
			List<DepartmentSubroleFeatureMapping> asfmList = new ArrayList<>();
			
			if(userDepartmentBean.getOffice() != null
					&& userDepartmentBean.getOffice().getSubDepartment() != null
					&& userDepartmentBean.getOffice().getSubDepartment().getSubDepartmentId() != null
					&& userDepartmentBean.getOffice().getDemography().getDemographyTypeBean().getDemograpgyTypeId() != null) {
				DepartmentSubroleMapping asm = DepartmentSubRoleMappingRepository.findBySubDepartmentIdAndDemographytypeId(
						userDepartmentBean.getOffice().getSubDepartment().getSubDepartmentId(),
						userDepartmentBean.getOffice().getDemography().getDemographyTypeBean().getDemograpgyTypeId());
				asfmList = asfmRepository.findBySubRole(asm.getDeptSubRole());

			}
			if(!asfmList.isEmpty()) {
				for (DepartmentSubroleFeatureMapping asfm : asfmList) {
					DepartmentFeature DepartmentFeature = DepartmentFeatureRepository.findByIdAndType(asfm.getDeptFeature(),
							"OPTION");
					if (DepartmentFeature != null && "OPTION".equals(DepartmentFeature.getType()))
						DepartmentFeatureList.add(DepartmentFeature);
				}
			}else {
				DepartmentFeature departmentFeature = DepartmentFeatureRepository.findByActionUrl("#shgProductMapping");//iamhere
				DepartmentFeatureList.add(departmentFeature);
			}
			
		} catch (Exception e) {
			logger.error("Unable to build department options for user {}", userName, e);
		}

		return DepartmentFeatureList;
	}

	@Override
	public List<DepartmentFeature> getAdditionalOptions(String userName) {

		Users user = userRepository.findByUsernameAndStatusNot(userName, Constants.STATUS_DELETED);
		UserDepartment departmentUser = userDepartmentRepository.findByUserId(user.getId());
		UserDepartmentBean userDepartmentBean = convertService.convertUserDepartmentEntityToBean(departmentUser);
		
		List<DepartmentFeature> DepartmentFeatureList = new ArrayList<DepartmentFeature>();
		
		if(userDepartmentBean.getOffice() != null
				&& userDepartmentBean.getOffice().getSubDepartment() != null
				&& userDepartmentBean.getOffice().getSubDepartment().getSubDepartmentId() != null
				&& userDepartmentBean.getOffice().getDemography().getDemographyTypeBean().getDemograpgyTypeId() != null) {
			
			DepartmentSubroleMapping asm = DepartmentSubRoleMappingRepository.findBySubDepartmentIdAndDemographytypeId(
					userDepartmentBean.getOffice().getSubDepartment().getSubDepartmentId(),
					userDepartmentBean.getOffice().getDemography().getDemographyTypeBean().getDemograpgyTypeId());

			List<DepartmentSubroleFeatureMapping> asfmList = asfmRepository.findBySubRole(asm.getDeptSubRole());
			
			for (DepartmentSubroleFeatureMapping asfm : asfmList) {
				DepartmentFeature DepartmentFeature = DepartmentFeatureRepository.findByIdAndType(asfm.getDeptFeature(),
						"ADD_OPTION");
				if (DepartmentFeature != null && "ADD_OPTION".equals(DepartmentFeature.getType()))
					DepartmentFeatureList.add(DepartmentFeature);
			}
		}else {
			DepartmentFeature departmentFeature = DepartmentFeatureRepository.findByActionUrl("#shgProductMapping");//iamhere
			DepartmentFeatureList.add(departmentFeature);
		}
		
		
		return DepartmentFeatureList;
	}
	
	@Override
	public List<DepartmentFeature> getSidebarByUsername(String userName) {
	    // Build the same context your findAllByDepartmentId() expects
	    Users user = userRepository.findByUsernameAndStatusNot(userName, Constants.STATUS_DELETED);
	    if (user == null) return java.util.Collections.emptyList();

	    UserDepartment departmentUser = userDepartmentRepository.findByUserId(user.getId());
	    if (departmentUser == null) return java.util.Collections.emptyList();

	    UserDepartmentBean userDepartmentBean = convertService.convertUserDepartmentEntityToBean(departmentUser);
       
	    // Minimal ProfileBean: set office + userDepartment (that’s what your code uses)
	    ProfileBean profile = new ProfileBean();
	    profile.setOffice(userDepartmentBean.getOffice());
	    profile.setUserDepartment(userDepartmentBean);
	    
	    // Reuse your existing heavy-lifting method (applies all those conditions)
	    return findAllByDepartmentId(profile, user);
	}

	private boolean isAllowedUnipaySsoUser(Users user) {
		String allowedUsername = uniPayProperties.getSsoAllowedUsername();
		return user != null
				&& user.getUsername() != null
				&& allowedUsername != null
				&& !allowedUsername.trim().isEmpty()
				&& allowedUsername.trim().equalsIgnoreCase(user.getUsername().trim());
	}


}




