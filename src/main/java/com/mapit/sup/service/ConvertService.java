package com.mapit.sup.service;

import com.mapit.sup.bean.*;
import com.mapit.sup.entity.*;
/*import com.mapit.sup.entity.InitiateDraftOrderFile;
*/
/*import com.mapit.sup.entity.ProjectedAdvancePayment;
*/
/*import com.mapit.sup.entity.SBIFileMaster;*/

public interface ConvertService {
    public SubDepartmentBean subDepartmentEntityToBean(SubDepartment entitySubDepartment);

    DepartmentBean departmentEntityToBean(Department entity);

    UserBean userEntityToBean(Users user);

    Users userBeanToEntity(Users user,UserBean bean);

    RoleBean roleEntityToBean(Role role);

    DemographyBean demographyEntityToBean(Demography demography);

    DemographyTypeBean demographyTypeEntityToBean(DemoGraphyType demography);

	/* public SulmShgBean sulmShgEntityToBean(SulmSHG sulmShg); */


	/*
	 * public SulmShgMemberLinkageBean
	 * sulmShgMemberLinkageEntityToBean(SulmShgMemberLinkage entity);
	 * 
	 * public SulmShgMemberLinkage
	 * sulmShgMemberLinkageBeanToEntity(SulmShgMemberLinkageBean bean);
	 */

   // public SulmSHG sulmShgBeanToEntity(SulmShgBean bean);


    public OfficeBean convertOfficeEntityToBean(Office entity);

    public DesignationBean designationEntityToBean(Designation designation);

	/*
	 * public SulmShgBeneficiaryDetailsBean
	 * sulmShgBeneficiaryDetailsEntityToBean(SulmShgBeneficiaryDetails
	 * findByBeneficiaryCode);
	 */

    public UserDepartmentBean convertUserDepartmentEntityToBean(UserDepartment userDepartmentEntity);


	  public SrlmShgBean srlmShgEntityToBean(SrlmSHG srlmShg);  

    public SrlmSHGMemberBean srlmShgMemberEntityToBean(SrlmShgMember srlmShgMember);
    public SrlmSHGMemberBean srlmShgMemberEntityToBean(SrlmShgMember srlmShgMember , SrlmBankData srlmBankData , SULMBankBranchDetailsBean sulmBankBranchDetailsBean);
	/*
	 * public WcdSHGMemberBean wcdShgMemberEntityToBean(WcdSHGMember wcdShgMember);
	 */

    public UserDepartment convertUserDepartmentBeanToEntity(UserDepartment userDepartment,
            UserDepartmentBean userDepartmentBean);

	/*
	 * public SchoolMasterBean convertSchoolMasterEntityToBean(SchoolMaster
	 * schoolMaster);
	 */

    public SRLMBankDetailsBean convertBankEntityToBean(SRLMBankDetails bank);
	/*
	 * public SchoolClassDetailsBean
	 * convertSchoolClassDetailsEntityToBean(SchoolClassDetails schoolClassDetails);
	 */

    //Uniform Size Details Starts

	/*
	 * public UniformSizeMasterBean
	 * convertUniformSizeMasterDetailsEntityToBean(UniformSizeMaster entity);
	 */

	/*
	 * public SchoolClassSizeDetails
	 * convertSchoolClassSizeDetailsBeanToEntity(SchoolClassSizeDetails sizeDetails,
	 * SchoolClassSizeDetailsBean bean);
	 */
	/*
	 * public SchoolClassSizeDetailsBean
	 * convertSchoolClassSizeDetailsEntityToBean(SchoolClassSizeDetails
	 * sizeDetails);
	 */


	/*
	 * public SchoolOrderResponseBean
	 * convertOrderBeanToOrderResponseBean(SchoolUniformOrderBean bean);
	 */

	//public UniformSizeMasterBean unifornSizeEntityToBean(UniformSizeMaster uniformSize);
    //Uniform Size Details Starts

	//public SchoolUniformOrderBean convertSchoolUniformOrderEntityToBean(SchoolUniformOrder entity);

	/*
	 * public SchoolOrderClassDetailBean
	 * convertSchoolOrderClassDetailEntityToBean(SchoolOrderClassDetail orderClass);
	 */

	public SchoolOrderSizeDetailBean convertSchoolOrderSizeDetailEntityToBean(SchoolOrderSizeDetail orderSize);

	/* public WCDShgBean WCDShgEntityToBean(WcdSHG entity); */

	/* public WcdSHG convertWcdBeanToEntity( WCDShgBean bean); */

	/*
	 * public SBIFileMasterBean convertSBIFileMasterEntityToBean(SBIFileMaster
	 * entity);
	 */

	/*
	 * public SbiFileDetailBean convertSbiFileDetailsBeanEntityToBean(SbiFileDetails
	 * entity);
	 */

	/*
	 * public SchoolUniformColorBean
	 * convertUniformColorBeanEntityToBean(SchoolUniformColor entity);
	 */

	/*
	 * public PartialOrderDeliveryBean
	 * convertPartialOrderDeliveryEntityToBean(PartialOrderDelivery partialOrder);
	 */

	/*
	 * public SchoolSessionMasterConfigBean
	 * convertSchoolSessionMasterConfigEntityToBean(SchoolSessionMasterConfig
	 * schoolSessionMasterConfig);
	 * 
	 * public SchoolSessionDetailConfigBean
	 * convertSchoolSessionDetailConfigEntityToBean(SchoolSessionDetailConfig
	 * schoolSessionDetailConfig);
	 * 
	 */
	/*
	 * public PartialOrderReadyToDeliveryBean
	 * convertPartialOrderReadyToDeliveryEntityToBean( PartialOrderReadyToDelivery
	 * partialOrder);
	 */

	public SrlmPgBean convertPgMasterEntityToSrlmPgBean(PGMasterEntity entity);

	public SrlmFpoBean convertFpoMasterEntityToSrlmFpoBean(FPOMasterEntity entity);

	public SchoolUniformOrderBean convertSchoolUniformOrderDraftEntityToBean(SchoolUniformOrderDraft order);

	/*
	 * public SchoolOrderClassDetailBean
	 * convertSchoolOrderClassDetailDraftEntityToBean( SchoolOrderClassDetailDraft
	 * orderClass);
	 */

	/*
	 * public SchoolOrderSizeDetailBean
	 * convertSchoolOrderSizeDetailDraftEntityToBean( SchoolOrderSizeDetailDraft
	 * orderSize);
	 */
	/*
	 * public InitiateDraftOrderFileBean
	 * convertInitiateDraftOrderFileEntityToBean(InitiateDraftOrderFile entity);
	 */
	
	/*
	 * public ProjectedAdvancePaymentBean
	 * convertProjectedAdvancePaymentEntityToBean(ProjectedAdvancePayment entity);
	 */
	// This bean is responsible for converting entity to bean

	/*
	 * public PartialOrderDeliveryBeanMShiksha
	 * convertPartialSchoolUniformOrderEntityToBean(PartialOrderDeliveryMShiksha
	 * entity ,String schoolName, String shgName,Date orderDate);
	 * 
	 * public PartialOrderDeliveryBeanMShiksha
	 * convertPartialSchoolUniformOrderEntityToBeanDis(PartialOrderDeliveryMShiksha
	 * entity ,String schoolName, String shgName);
	 */
	
	/*
	 * UploadPDFResponseAdvancePaymentFlagBean
	 * convertUploadPDFResponseAdvancePaymentFlagEntityToBean(
	 * UploadPDFResponseAdvancePaymentFlag entity);
	 */

}
