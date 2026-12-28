/*
 * package com.mapit.sup.service.impl;
 * 
 * import java.io.File; import java.io.FileWriter; import java.math.BigDecimal;
 * import java.text.SimpleDateFormat; import java.util.ArrayList; import
 * java.util.Date; import java.util.List;
 * 
 * import jakarta.transaction.Transactional; import
 * javax.xml.parsers.DocumentBuilder; import
 * javax.xml.parsers.DocumentBuilderFactory;
 * 
 * import org.apache.commons.lang3.StringUtils; import org.slf4j.Logger; import
 * org.slf4j.LoggerFactory; import
 * org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.beans.factory.annotation.Value; import
 * org.springframework.stereotype.Service; import org.w3c.dom.Attr; import
 * org.w3c.dom.Document; import org.w3c.dom.Element;
 * 
 * import com.mapit.sup.bean.DemographyBean; import
 * com.mapit.sup.bean.GenerateSupplyOrderBean; import
 * com.mapit.sup.bean.ProfileBean; import com.mapit.sup.bean.ResponseObject;
 * import com.mapit.sup.bean.SchoolUniformOrderBean; import
 * com.mapit.sup.constants.Constants; import com.mapit.sup.custom.CommonData;
 * import com.mapit.sup.dao.CommonDAO; import
 * com.mapit.sup.entity.SBIFileMaster; import
 * com.mapit.sup.entity.SbiFileDetails; import
 * com.mapit.sup.entity.SchoolUniformOrder; import
 * com.mapit.sup.repository.SBIFileDetailsRepository; import
 * com.mapit.sup.repository.SBIFileMasterRepository; import
 * com.mapit.sup.repository.SchoolUniformOrderRepository; import
 * com.mapit.sup.service.SBIPaymentService; import
 * com.mapit.sup.service.UniformOrderService; import com.mapit.sup.util.SUPUtil;
 * 
 * @Service public class SBIPaymentServiceImpl<S> implements SBIPaymentService {
 * 
 * public static final Logger logger =
 * LoggerFactory.getLogger(SBIPaymentServiceImpl.class);
 * 
 * @Autowired CommonDAO commonDAO;
 * 
 * @Autowired UniformOrderService uniformOrderService;
 * 
 * @Autowired SBIFileMasterRepository sbiFileMasterRepository;
 * 
 * @Autowired SBIFileDetailsRepository sbiFileDetailsRepository;
 * 
 * @Autowired SchoolUniformOrderRepository schoolUniformOrderRepository;
 * 
 * @Value("${sbi.payment.unsigned.file.path}") private String unsignedFilePath;
 * 
 * @Value("${pfms.payment.file.path}") private String pfmsFilePath;
 * 
 * 
 * @Override
 *
 * @Transactional(rollbackOn = Exception.class) public ResponseObject
 * generateSBIPaymentFile(ProfileBean userProfileBean, String[] orderIdArr) {
 *
 * ResponseObject response = new ResponseObject(); String errorMsg =null; try {
 *
 * SBIFileMaster master = new SBIFileMaster();
 *
 * master.setCreatedBy(userProfileBean.getUser().getUsername());
 * master.setCreatedById(userProfileBean.getUser().getId());
 * master.setModifiedBy(userProfileBean.getUser().getUsername());
 * master.setModifiedDate(new Date()); master.setCreatedDate(new Date());
 * master.setSubDepartmentId(userProfileBean.getOffice().getSubDepartment().
 * getSubDepartmentId());
 *
 * List<SbiFileDetails> creditFileList = new ArrayList<SbiFileDetails>();
 * DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
 * DocumentBuilder docBuilder = docFactory.newDocumentBuilder(); Document doc =
 * docBuilder.newDocument(); Element rootElement =
 * doc.createElement(Constants.STATE_GOVT_PAYMENTS);
 * doc.appendChild(rootElement); Element debitAccount =
 * doc.createElement(Constants.DEBIT_ACCOUNT);
 * rootElement.appendChild(debitAccount);
 *
 * // setting attributes to debitAccount
 *
 * Attr bankName = doc.createAttribute(Constants.BANK_NAME);
 * bankName.setValue(Constants.BANK_NAME_SBI);
 * master.setHeader_bank_name(Constants.BANK_NAME_SBI);
 * debitAccount.setAttributeNode(bankName);
 *
 * Attr debitReference = doc.createAttribute(Constants.DEBIT_REFERENCE); String
 * dbtRef = Constants.DBT + Constants.STATE_CODE + Constants.DISTRICT_CODE;
 * String today = new
 * SimpleDateFormat(Constants.DATE_FORMAT_ddMMyyyy).format(new Date());
 *
 * Integer debitCounter = commonDAO.getDebitCounter(today); String dbtCounter =
 * StringUtils.leftPad(debitCounter.toString(), 4, '0');
 *
 * dbtRef = dbtRef + today + dbtCounter; // Unique Debit Reference
 * debitReference.setValue(dbtRef); master.setHeader_debit_refrence(dbtRef);
 * debitAccount.setAttributeNode(debitReference);
 *
 * Attr creditCount = doc.createAttribute(Constants.CREDIT_COUNT); Integer
 * cdtCount = orderIdArr.length; creditCount.setValue(cdtCount.toString());
 * //Order Array Size master.setHeader_credit_count(Long.valueOf(cdtCount));
 * master.setNo_of_records(Long.valueOf(cdtCount));
 * debitAccount.setAttributeNode(creditCount);
 *
 * Attr tranDate = doc.createAttribute(Constants.TRAN_DATE);
 * tranDate.setValue(today); //Set Transaction Date to Todays Date
 * master.setHeader_trans_date(today); debitAccount.setAttributeNode(tranDate);
 *
 * Attr ifscCodeDebit = doc.createAttribute(Constants.IFSC_CODE_DEBIT);
 * ifscCodeDebit.setValue(Constants.DEBIT_IFSC_CODE);
 * master.setHeader_ifsc_code_debit(Constants.DEBIT_IFSC_CODE);
 * debitAccount.setAttributeNode(ifscCodeDebit);
 *
 * Attr accountDebit = doc.createAttribute(Constants.ACCOUNT_DEBIT);
 * accountDebit.setValue(Constants.DEBIT_ACCOUNT_NO);
 * master.setHeader_account_debit(Constants.DEBIT_ACCOUNT_NO);
 * debitAccount.setAttributeNode(accountDebit);
 *
 *
 *
 * //CREDIT ACCOUNTS Element creditAccounts =
 * doc.createElement(Constants.CREDITACCOUNTS);
 * debitAccount.appendChild(creditAccounts);
 *
 * BigDecimal totalDebitPayment = new BigDecimal(0);
 *
 * for(String orderId : orderIdArr) {
 *
 * SbiFileDetails fileDetail = new SbiFileDetails();
 *
 * fileDetail.setOrderId(orderId);
 *
 * //CREDIT ACCOUNT Element creditAccount =
 * doc.createElement(Constants.CREDIT_ACCOUNT);
 * creditAccounts.appendChild(creditAccount); // employee.appendChild(empName);
 *
 * // setting attributes to creditAccount
 *
 * SchoolUniformOrderBean orderBean =
 * uniformOrderService.fetchOrderDetailsById(userProfileBean, orderId); if(null
 * != orderBean) {
 *
 * // Beneficiary Name Attr name = doc.createAttribute(Constants.NAME); Attr
 * ifscCodeCredit = doc.createAttribute(Constants.IFSC_CODE_CREDIT); Attr
 * accountCredit = doc.createAttribute(Constants.ACCOUNT_CREDIT);
 *
 * if(CommonData.getInstance().subDepartmentBean.get(orderBean.
 * getSubDepartmentId()).getSubDepartmentCode().equalsIgnoreCase(Constants.
 * DEPARTMENT_CODE_SRLM)) { if(null != orderBean.getBucketSrlnShgBean() && null
 * != orderBean.getBucketSrlnShgBean().getShgName()) {
 * if(orderBean.getBucketSrlnShgBean().getShgName().length() > 50) {
 * name.setValue(StringUtils.substring(orderBean.getBucketSrlnShgBean().
 * getShgName(), 0, 50)); } else {
 * name.setValue(orderBean.getBucketSrlnShgBean().getShgName()); }
 * ifscCodeCredit.setValue(orderBean.getBucketSrlnShgBean().
 * getSrlmBankDetailsBean().getIfscCode());
 * accountCredit.setValue(orderBean.getBucketSrlnShgBean().getBankAccountNo());
 * } }else if(CommonData.getInstance().subDepartmentBean.get(orderBean.
 * getSubDepartmentId()).getSubDepartmentCode().equalsIgnoreCase(Constants.
 * DEPARTMENT_CODE_SULM)) {
 *
 * if(null != orderBean.getBucketSulnShgBean() && null !=
 * orderBean.getBucketSulnShgBean().getShgName()) {
 * if(orderBean.getBucketSulnShgBean().getShgName().length() > 50) {
 * name.setValue(StringUtils.substring(orderBean.getBucketSulnShgBean().
 * getShgName(), 0, 50)); } else {
 * name.setValue(orderBean.getBucketSulnShgBean().getShgName()); }
 * ifscCodeCredit.setValue(orderBean.getBucketSulnShgBean().getIfscCode());
 * accountCredit.setValue(orderBean.getBucketSulnShgBean().getShgAccountNo());
 *
 * }
 *
 * }else if(CommonData.getInstance().subDepartmentBean.get(orderBean.
 * getSubDepartmentId()).getSubDepartmentCode().equalsIgnoreCase(Constants.
 * DEPARTMENT_CODE_WCD)) { if(null != orderBean.getBucketWCDShgBean() && null !=
 * orderBean.getBucketWCDShgBean().getShgName()) {
 * if(orderBean.getBucketSulnShgBean().getShgName().length() > 50) {
 * name.setValue(StringUtils.substring(orderBean.getBucketWCDShgBean().
 * getShgName(), 0, 50)); } else {
 * name.setValue(orderBean.getBucketWCDShgBean().getShgName()); }
 * ifscCodeCredit.setValue(orderBean.getBucketWCDShgBean().getIfscCode());
 * accountCredit.setValue(orderBean.getBucketWCDShgBean().getShgAccountNo()); }
 * }
 *
 * boolean invalidChars = StringUtils.isAlphaSpace((CharSequence) name);
 * if(!invalidChars) {
 * name.setValue(CommonData.getInstance().subDepartmentBean.get(orderBean.
 * getSubDepartmentId()).getSubDepartmentCode()); }
 *
 * fileDetail.setIfscCodeCredit(ifscCodeCredit.getValue());
 * creditAccount.setAttributeNode(ifscCodeCredit);
 * fileDetail.setAccountCredit(accountCredit.getValue());
 * creditAccount.setAttributeNode(accountCredit);
 * fileDetail.setName(name.getValue()); creditAccount.setAttributeNode(name);
 *
 *
 *
 *
 *
 *
 * Attr paymentMode = doc.createAttribute(Constants.PAYMENT_MODE);
 * paymentMode.setValue(Constants.PAYMENT_MODE_ACCOUNT); // Payment Mode Account
 * fileDetail.setPaymentMode(Constants.PAYMENT_MODE_ACCOUNT);
 * creditAccount.setAttributeNode(paymentMode);
 *
 *
 * BigDecimal releasePayment = new BigDecimal(0); BigDecimal qty = new
 * BigDecimal(orderBean.getTotalOrderQty()); // Credit Amount in Paise Attr
 * creditAmount = doc.createAttribute(Constants.CREDIT_AMOUNT); if(null !=
 * orderBean.getOrderStatus()) { if(orderBean.getOrderStatus() ==
 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) { releasePayment
 * =orderBean.getUnitPrice().multiply(qty); releasePayment =
 * releasePayment.multiply(new BigDecimal(75)); totalDebitPayment =
 * totalDebitPayment.add(releasePayment);
 * fileDetail.setReleasePaymentType(Constants.RELEASE_PAYMENT_TYPE_INITIAL);
 *
 * } else if(orderBean.getOrderStatus() ==
 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) { releasePayment
 * =orderBean.getUnitPrice().multiply(qty); releasePayment =
 * releasePayment.multiply(new BigDecimal(25)); totalDebitPayment =
 * totalDebitPayment.add(releasePayment);
 * fileDetail.setReleasePaymentType(Constants.RELEASE_PAYMENT_TYPE_FINAL); }
 * Long relPayment = releasePayment.longValue();
 * fileDetail.setCreditAmount(relPayment.toString());
 * creditAmount.setValue(relPayment.toString()); }
 * creditAccount.setAttributeNode(creditAmount);
 *
 * Attr creditReference = doc.createAttribute(Constants.CREDIT_REFERENCE);
 * String creditRef = Constants.S + Constants.STATE_CODE +
 * Constants.DISTRICT_CODE; Integer creditCounter =
 * commonDAO.getCreditCounter(today); String cdtCounter =
 * StringUtils.leftPad(creditCounter.toString(), 5, '0'); creditRef = creditRef
 * + today + cdtCounter + Constants.E; // Credit Counter
 * creditReference.setValue(creditRef);
 * creditAccount.setAttributeNode(creditReference);
 *
 *
 *
 *
 * Attr npciUserId = doc.createAttribute(Constants.NPCI_USER_ID);
 * npciUserId.setValue(Constants.NPCI_USER_ID_VALUE); // User-ID as given by
 * NPCI to the agency fileDetail.setNpciUserId(Constants.NPCI_USER_ID_VALUE);
 * creditAccount.setAttributeNode(npciUserId);
 *
 * Attr npciUserName = doc.createAttribute(Constants.NPCI_USER_NAME);
 * npciUserName.setValue(Constants.NPCI_USER_NAME_VALUE); // Name as registered
 * in NPCI fileDetail.setNpciUserName(Constants.NPCI_USER_NAME_VALUE);
 * creditAccount.setAttributeNode(npciUserName);
 *
 * Attr schemeCode = doc.createAttribute(Constants.SCHEME_CODE);
 * schemeCode.setValue(Constants.SCHEME_CODE_VALUE); // Name of the Scheme
 * fileDetail.setSchemeCode(Constants.SCHEME_CODE_VALUE);
 * creditAccount.setAttributeNode(schemeCode);
 *
 * if(null != orderBean.getLocation()) {
 * fileDetail.setStateDemographyId((null!=orderBean.getLocation().getState())?
 * orderBean.getLocation().getState().getDemoGraphyId():0);
 * fileDetail.setDistrictDemographyId((null!=orderBean.getLocation().getDistrict
 * ())?orderBean.getLocation().getDistrict().getDemoGraphyId():0);
 * fileDetail.setLocalbodyDemographyId((null!=orderBean.getLocation().
 * getLocalBody())?orderBean.getLocation().getLocalBody().getDemoGraphyId():0);
 * fileDetail.setBlockDemographyId((null!=orderBean.getLocation().getBlock())?
 * orderBean.getLocation().getBlock().getDemoGraphyId():0);
 * fileDetail.setEducationblockDemographyId((null!=orderBean.getLocation().
 * getEducationBlock())?orderBean.getLocation().getEducationBlock().
 * getDemoGraphyId():0); } if( userProfileBean.getOffice()!= null &&
 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().
 * equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
 * fileDetail.setDemographyId((null!=orderBean.getLocation().getBlock())?
 * orderBean.getLocation().getBlock().getDemoGraphyId():0); }else if(
 * userProfileBean.getOffice()!= null &&
 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().
 * equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
 * fileDetail.setDemographyId((null!=orderBean.getLocation().getEducationBlock()
 * )?orderBean.getLocation().getEducationBlock().getDemoGraphyId():0); }
 * fileDetail.setSubDepartmentId(orderBean.getSubDepartmentId());
 * fileDetail.setSchcode(orderBean.getSchCode());
 * fileDetail.setSubDepartmentId(orderBean.getSubDepartmentId());
 * fileDetail.setShgGroupCode(orderBean.getShgGroupCode());
 * creditFileList.add(fileDetail); } }
 *
 * Attr debitAmount = doc.createAttribute(Constants.DEBIT_AMOUNT); if(null !=
 * totalDebitPayment) { Long finTot = totalDebitPayment.longValue();
 * debitAmount.setValue(finTot.toString()); // Sum of all Credit Account
 * Payments in Paise } master.setHeader_debit_amount(debitAmount.getValue());
 * debitAccount.setAttributeNode(debitAmount);
 *
 * TransformerFactory transformerFactory = TransformerFactory.newInstance();
 * Transformer transformer = transformerFactory.newTransformer(); DOMSource
 * source = new DOMSource(doc); Path path = Paths.get(unsignedFilePath);
 *
 * logger.info("Value of Sbi File Path >>>"+unsignedFilePath);
 *
 * if (!Files.exists(path)) {
 *
 * Files.createDirectories(path); } StreamResult result = new StreamResult(new
 * File(path+"/"+dbtRef+Constants.FILE_EXTENSION_XML));
 * transformer.transform(source, result);
 * master.setFile_name(dbtRef+Constants.FILE_EXTENSION_XML); if(null !=
 * userProfileBean && null != userProfileBean.getOffice() && null !=
 * userProfileBean.getOffice().getLocation()) {
 *
 * if(null != userProfileBean.getOffice().getLocation().getState() && null !=
 * userProfileBean.getOffice().getLocation().getState().getDemoGraphyId()) {
 * master.setStateDemographyId(userProfileBean.getOffice().getLocation().
 * getState().getDemoGraphyId()); }
 *
 * if(null != userProfileBean.getOffice().getLocation().getDistrict() && null !=
 * userProfileBean.getOffice().getLocation().getDistrict().getDemoGraphyId()) {
 * master.setDistrictDemographyId(userProfileBean.getOffice().getLocation().
 * getDistrict().getDemoGraphyId()); }
 *
 * if(null != userProfileBean.getOffice().getLocation().getBlock() && null !=
 * userProfileBean.getOffice().getLocation().getBlock().getDemoGraphyId()) {
 * master.setBlockDemographyId(userProfileBean.getOffice().getLocation().
 * getBlock().getDemoGraphyId()); }
 *
 * if(null != userProfileBean.getOffice().getLocation().getLocalBody() && null
 * !=
 * userProfileBean.getOffice().getLocation().getLocalBody().getDemoGraphyId()) {
 * master.setLocalbodyDemographyId(userProfileBean.getOffice().getLocation().
 * getLocalBody().getDemoGraphyId()); }
 *
 * if(null != userProfileBean.getOffice().getLocation().getEducationBlock() &&
 * null !=
 * userProfileBean.getOffice().getLocation().getEducationBlock().getDemoGraphyId
 * ()) {
 * master.setEducationblockDemographyId(userProfileBean.getOffice().getLocation(
 * ).getEducationBlock().getDemoGraphyId()); }
 *
 * } if(null != userProfileBean.getUserDepartment() && null !=
 * userProfileBean.getUserDepartment().getOffice() && null !=
 * userProfileBean.getUserDepartment().getOffice().getSubDepartment() && null !=
 * userProfileBean.getUserDepartment().getOffice().getSubDepartment().
 * getSubDepartmentCode()) {
 * if(StringUtils.equals(userProfileBean.getUserDepartment().getOffice().
 * getSubDepartment().getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) {
 * master.setDemographyId(master.getBlockDemographyId()); } else
 * if(StringUtils.equals(userProfileBean.getUserDepartment().getOffice().
 * getSubDepartment().getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) {
 * master.setDemographyId(master.getDistrictDemographyId()); }else
 * if(StringUtils.equals(userProfileBean.getUserDepartment().getOffice().
 * getSubDepartment().getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) {
 * master.setDemographyId(master.getDistrictDemographyId()); } }
 *
 * logger.info("Sbi Payment Unsigned XML Created Successfully!!");
 * master.setFile_status(Constants.FILE_STATUS_PAYMENT_FILE_CREATED);
 * master.setCreatedDate(new Date()); master =
 * sbiFileMasterRepository.save(master); response.setId(master.getFileId());
 * for(SbiFileDetails detail : creditFileList){
 * detail.setFileId(master.getFileId());
 * detail.setCreatedBy(userProfileBean.getUser().getUsername());
 * detail.setCreatedDate(new Date()); sbiFileDetailsRepository.save(detail);
 *
 * SchoolUniformOrder order =
 * schoolUniformOrderRepository.findByOrderId(detail.getOrderId());
 * order.setOrderStatus(Constants.ORDER_STATUS_PAYMENT_FILE_CREATED);
 * order.setFileId(detail.getFileId()); if(null !=
 * detail.getReleasePaymentType()) {
 * if(StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_INITIAL)){ BigDecimal initalAmt = new
 * BigDecimal(detail.getCreditAmount()); initalAmt = initalAmt.divide(new
 * BigDecimal(100)); order.setInitialReleaseAmount(initalAmt); } else
 * if(StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_FINAL)){ BigDecimal finalAmt = new
 * BigDecimal(detail.getCreditAmount()); finalAmt = finalAmt.divide(new
 * BigDecimal(100)); order.setInitialReleaseAmount(finalAmt); } }
 * schoolUniformOrderRepository.save(order); }
 *
 * //saveSbiFileDetails(master, creditFileList); } catch
 * (ParserConfigurationException e) { e.printStackTrace(); errorMsg =
 * Constants.DEFAULT_ERROR_RESPONSE; response.setErrorMessage(errorMsg); } catch
 * (TransformerConfigurationException e) { e.printStackTrace(); errorMsg =
 * Constants.DEFAULT_ERROR_RESPONSE; } catch (TransformerException e) {
 * e.printStackTrace(); errorMsg = Constants.DEFAULT_ERROR_RESPONSE; } catch
 * (IOException e) { // TODO Auto-generated catch block e.printStackTrace();
 * errorMsg = Constants.DEFAULT_ERROR_RESPONSE; } return response; }
 * 
 * 
 * public boolean checkFileDetails(String orderId, String paymentType) { boolean
 * flag = true; try {
 * 
 * List<SbiFileDetails> fileDetailsList =
 * sbiFileDetailsRepository.findByOrderIdAndReleasePaymentType(orderId,
 * paymentType); if (null != fileDetailsList && fileDetailsList.size() > 0) {
 * for (SbiFileDetails fileDtls : fileDetailsList) { if (null != fileDtls) { if
 * (StringUtils.isNotBlank(fileDtls.getFileDetailStatus())) { if
 * (StringUtils.equalsIgnoreCase(fileDtls.getFileDetailStatus(),
 * Constants.CREDIT_STATUS_CODE_SUCCESS)) { // throw new RuntimeException("There
 * is some error while processing your // request. Please try again later.");
 * flag = false; break; } else if (null != fileDtls.getFileDetailStatus() &&
 * StringUtils.isNotBlank(fileDtls.getFileDetailStatus()) &&
 * !StringUtils.equalsIgnoreCase(fileDtls.getFileDetailStatus(),
 * Constants.CREDIT_STATUS_CODE_SUCCESS)) { continue; } } else { flag = false;
 * break; // throw new RuntimeException("There is some error while processing
 * your // request. Please try again later."); } } } } } catch (Exception e) {
 * logger.error(e.getMessage()); flag = false; return flag; } return flag; }
 * 
 * 
 * @Override
 * 
 * @Transactional(rollbackOn = Exception.class) public ResponseObject
 * createPaymentFileData(ProfileBean userProfileBean, String[] orderIdArr,
 * String paymentType) { ResponseObject response = new ResponseObject(); String
 * errorMsg = null; boolean failFlag = false; // try { Long sessionId = 1L; //
 * Long sessionId = 4L;
 * 
 * if (!StringUtils.isNotBlank(paymentType)) { throw new
 * RuntimeException("There is some error while processing your request. Please try again later."
 * ); }
 * 
 * for (String id : orderIdArr) { // SchoolUniformOrderBean bean = //
 * uniformOrderService.fetchOrderDetailsById(userProfileBean, id);
 * SchoolUniformOrder order = schoolUniformOrderRepository.findByOrderId(id);
 * 
 * if (order.getOrderStatus().longValue() ==
 * Constants.ORDER_STATUS_WORK_ORDER_PLACED &&
 * StringUtils.equals(order.getPaymentProcessFlag(), Constants.N)) { continue; }
 * else if (order.getOrderStatus().longValue() ==
 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS &&
 * order.getIntermediatePaymentStatus().longValue() ==
 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED &&
 * order.getIntermediatePaymentPer().compareTo(BigDecimal.ZERO) == 1 &&
 * StringUtils.equals(order.getPaymentProcessFlag(), Constants.N)) { continue; }
 * else if (order.getOrderStatus().longValue() ==
 * Constants.ORDER_STATUS_UNIFORM_DELIVERED &&
 * StringUtils.equals(order.getPaymentProcessFlag(), Constants.N)) { continue; }
 * else { failFlag = true; }
 * 
 * if (failFlag) { throw new RuntimeException(
 * "There is some error while processing your request. Please try again later."
 * ); // response.setErrorMessage("There is some error while processing your
 * request. // Please try again later."); // return response; } else {
 * order.setPaymentProcessFlag(Constants.Y);
 * schoolUniformOrderRepository.save(order); }
 * 
 * }
 * 
 * SBIFileMaster master = new SBIFileMaster(); String today = new
 * SimpleDateFormat(Constants.DATE_FORMAT_ddMMyyyy).format(new Date());
 * List<SbiFileDetails> creditFileList = new ArrayList<SbiFileDetails>(); String
 * dbtRef = Constants.DBT + Constants.STATE_CODE + Constants.DISTRICT_CODE; //
 * List<SbiFileDetails> creditFileList = new ArrayList<SbiFileDetails>();
 * 
 * master.setCreatedBy(userProfileBean.getUser().getUsername());
 * master.setCreatedById(userProfileBean.getUser().getId());
 * master.setModifiedBy(userProfileBean.getUser().getUsername());
 * master.setModifiedDate(new Date()); master.setCreatedDate(new Date());
 * master.setSubDepartmentId(userProfileBean.getOffice().getSubDepartment().
 * getSubDepartmentId());
 * 
 * DemographyBean parentDemography = CommonData.getInstance().demography
 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
 * master.setStateDemographyId((null !=
 * userProfileBean.getOffice().getLocation().getState()) ?
 * userProfileBean.getOffice().getLocation().getState().getDemoGraphyId() : 0);
 * master.setDistrictDemographyId((null !=
 * userProfileBean.getOffice().getLocation().getDistrict()) ?
 * userProfileBean.getOffice().getLocation().getDistrict().getDemoGraphyId() :
 * 0); master.setLocalbodyDemographyId((null !=
 * userProfileBean.getOffice().getLocation().getLocalBody()) ?
 * userProfileBean.getOffice().getLocation().getLocalBody().getDemoGraphyId() :
 * 0); master.setBlockDemographyId((null !=
 * userProfileBean.getOffice().getLocation().getBlock()) ?
 * userProfileBean.getOffice().getLocation().getBlock().getDemoGraphyId() : 0);
 * master.setEducationblockDemographyId((null !=
 * userProfileBean.getOffice().getLocation().getEducationBlock()) ?
 * userProfileBean.getOffice().getLocation().getEducationBlock().getDemoGraphyId
 * () : 0); master.setDemographyId((parentDemography.getDemoGraphyId()));
 * 
 * 
 * if(StringUtils.equals(userProfileBean.getUserDepartment().getOffice().
 * getSubDepartment().getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) {
 * master.setDemographyId((null!=userProfileBean.getOffice().getLocation().
 * getBlock())?userProfileBean.getOffice().getLocation().getBlock().
 * getDemoGraphyId():0); } else
 * if(StringUtils.equals(userProfileBean.getUserDepartment().getOffice().
 * getSubDepartment().getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) {
 * master.setDemographyId((null!=userProfileBean.getOffice().getLocation().
 * getDistrict())?userProfileBean.getOffice().getLocation().getDistrict().
 * getDemoGraphyId():0); }else
 * if(StringUtils.equals(userProfileBean.getUserDepartment().getOffice().
 * getSubDepartment().getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) {
 * master.setDemographyId((null!=userProfileBean.getOffice().getLocation().
 * getDistrict())?userProfileBean.getOffice().getLocation().getDistrict().
 * getDemoGraphyId():0); }else
 * if(StringUtils.equals(userProfileBean.getUserDepartment().getOffice().
 * getSubDepartment().getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) {
 * master.setDemographyId((null!=userProfileBean.getOffice().getLocation().
 * getEducationBlock())?userProfileBean.getOffice().getLocation().
 * getEducationBlock().getDemoGraphyId():0); }
 * 
 * master.setFile_status(Constants.FILE_STATUS_PAYMENT_FILE_CREATED);
 * 
 * master.setHeader_bank_name(Constants.BANK_NAME_SBI); Integer cdtCount =
 * orderIdArr.length; master.setHeader_credit_count(Long.valueOf(cdtCount));
 * master.setNo_of_records(Long.valueOf(cdtCount));
 * master.setHeader_ifsc_code_debit(Constants.DEBIT_IFSC_CODE);
 * master.setHeader_account_debit(Constants.DEBIT_ACCOUNT_NO);
 * 
 * BigDecimal totalDebitPayment = new BigDecimal(0); for (String orderId :
 * orderIdArr) { SbiFileDetails fileDetail = new SbiFileDetails();
 * 
 * fileDetail.setOrderId(orderId);
 * 
 * if (!checkFileDetails(orderId, paymentType)) { throw new RuntimeException(
 * "There is some error while processing your request. Please try again later."
 * ); }
 * 
 * SchoolUniformOrderBean orderBean =
 * uniformOrderService.fetchOrderDetailsById(userProfileBean, orderId);
 * 
 * if (orderBean.getSessionId() != sessionId) { throw new RuntimeException(
 * "Only Session 2020-21 data can be processed for payment. Kindly ensure there no other session selected."
 * ); }
 * 
 * fileDetail.setSubDepartmentId(orderBean.getSubDepartmentId());
 * fileDetail.setSchcode(orderBean.getSchCode());
 * fileDetail.setShgGroupCode(orderBean.getShgGroupCode());
 * fileDetail.setName(StringUtils.substring(orderBean.getShgName(), 0, 50));
 * fileDetail.setCreatedBy(userProfileBean.getUser().getUsername());
 * fileDetail.setCreatedDate(new Date());
 * 
 * if
 * (CommonData.getInstance().subDepartmentBean.get(orderBean.getSubDepartmentId(
 * )).getSubDepartmentCode() .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
 * { fileDetail.setIfscCodeCredit(orderBean.getBucketSrlnShgBean().
 * getSrlmBankDetailsBean().getIfscCode());
 * fileDetail.setAccountCredit(orderBean.getBucketSrlnShgBean().getBankAccountNo
 * ()); } else if
 * (CommonData.getInstance().subDepartmentBean.get(orderBean.getSubDepartmentId(
 * )) .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM))
 * {
 * fileDetail.setIfscCodeCredit(orderBean.getBucketSulnShgBean().getIfscCode());
 * fileDetail.setAccountCredit(orderBean.getBucketSulnShgBean().getShgAccountNo(
 * )); } else if
 * (CommonData.getInstance().subDepartmentBean.get(orderBean.getSubDepartmentId(
 * )) .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
 * fileDetail.setIfscCodeCredit(orderBean.getBucketWCDShgBean().getIfscCode());
 * fileDetail.setAccountCredit(orderBean.getBucketWCDShgBean().getShgAccountNo()
 * ); }
 * 
 * fileDetail.setPaymentMode(Constants.PAYMENT_MODE_ACCOUNT); BigDecimal
 * releasePayment = new BigDecimal(0); BigDecimal qty = new
 * BigDecimal(orderBean.getTotalOrderQty()); if (null !=
 * orderBean.getOrderStatus()) { if (orderBean.getOrderStatus() ==
 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) { releasePayment =
 * orderBean.getInitialReleaseAmount().multiply(new BigDecimal(100));
 * totalDebitPayment = totalDebitPayment.add(releasePayment);
 * 
 * System.err.println("totalDebitPayment " + totalDebitPayment);
 * 
 * else { totalDebitPayment = BigDecimal.ZERO; }
 * 
 * fileDetail.setReleasePaymentType(Constants.RELEASE_PAYMENT_TYPE_INITIAL);
 * 
 * } else if (orderBean.getOrderStatus() ==
 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS &&
 * orderBean.getIntermediatePaymentStatus() ==
 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED) { if (null !=
 * orderBean.getIntermediatePaymentPer() &&
 * orderBean.getIntermediatePaymentPer().compareTo(BigDecimal.ZERO) == 1) {
 * releasePayment = orderBean.getUnitPrice().multiply(qty); releasePayment =
 * releasePayment.multiply(orderBean.getIntermediatePaymentPer());
 * totalDebitPayment = totalDebitPayment.add(releasePayment);
 * fileDetail.setReleasePaymentType(Constants.RELEASE_PAYMENT_TYPE_INTERMEDIATE)
 * ; } } else if (orderBean.getOrderStatus() ==
 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) { releasePayment =
 * orderBean.getUnitPrice().multiply(new
 * BigDecimal(orderBean.getDeliveredQty())); releasePayment =
 * releasePayment.subtract( orderBean.getInitialReleaseAmount().add(orderBean.
 * getIntermediateReleaseAmount())); releasePayment =
 * releasePayment.multiply(new BigDecimal(100)); totalDebitPayment =
 * totalDebitPayment.add(releasePayment);
 * fileDetail.setReleasePaymentType(Constants.RELEASE_PAYMENT_TYPE_FINAL); }
 * else { continue; } Long relPayment = releasePayment.longValue();
 * fileDetail.setCreditAmount(relPayment.toString());
 * 
 * } String creditRef = Constants.S + Constants.STATE_CODE +
 * Constants.DISTRICT_CODE; String cdtCounter =
 * StringUtils.leftPad("".toString(), 5, '0');
 * fileDetail.setNpciUserId(Constants.NPCI_USER_ID_VALUE);
 * fileDetail.setNpciUserName(Constants.NPCI_USER_NAME_VALUE);
 * fileDetail.setSchemeCode(Constants.SCHEME_CODE_VALUE);
 * 
 * if (null != orderBean.getLocation()) { fileDetail.setStateDemographyId((null
 * != orderBean.getLocation().getState()) ?
 * orderBean.getLocation().getState().getDemoGraphyId() : 0);
 * fileDetail.setDistrictDemographyId((null !=
 * orderBean.getLocation().getDistrict()) ?
 * orderBean.getLocation().getDistrict().getDemoGraphyId() : 0);
 * fileDetail.setLocalbodyDemographyId((null !=
 * orderBean.getLocation().getLocalBody()) ?
 * orderBean.getLocation().getLocalBody().getDemoGraphyId() : 0);
 * fileDetail.setBlockDemographyId((null != orderBean.getLocation().getBlock())
 * ? orderBean.getLocation().getBlock().getDemoGraphyId() : 0);
 * fileDetail.setEducationblockDemographyId((null !=
 * orderBean.getLocation().getEducationBlock()) ?
 * orderBean.getLocation().getEducationBlock().getDemoGraphyId() : 0);
 * fileDetail.setDemographyId((null !=
 * orderBean.getLocation().getEducationBlock()) ?
 * orderBean.getLocation().getEducationBlock().getDemoGraphyId() : 0); }
 * 
 * fileDetail.setFailCounter(orderBean.getFailCounter());
 * fileDetail.setIsUrban(orderBean.getIsUrban());
 * fileDetail.setTotalOrderQty(orderBean.getTotalOrderQty()); sessionId =
 * orderBean.getSessionId(); fileDetail.setSessionId(orderBean.getSessionId());
 * 
 * creditFileList.add(fileDetail); }
 * 
 * if (null != totalDebitPayment) { Long finTot = totalDebitPayment.longValue();
 * master.setHeader_debit_amount(finTot.toString()); }
 * 
 * logger.info("Value of Sbi File Path >>>" + unsignedFilePath);
 * master.setFile_status(Constants.FILE_STATUS_PAYMENT_FILE_CREATED);
 * master.setCreatedDate(new Date()); master.setSessionId(sessionId); master =
 * sbiFileMasterRepository.save(master); response.setId(master.getFileId()); for
 * (SbiFileDetails detail : creditFileList) {
 * detail.setFileId(master.getFileId()); detail =
 * sbiFileDetailsRepository.save(detail); SchoolUniformOrder order =
 * schoolUniformOrderRepository.findByOrderId(detail.getOrderId());
 * 
 * order.setFileId(detail.getFileId()); if (null !=
 * detail.getReleasePaymentType()) { if
 * (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_INITIAL)) {
 * order.setAdvPmtAppByUserId(userProfileBean.getUser().getId());
 * order.setAdvPmtAppByName(userProfileBean.getUser().getName());
 * order.setAdvPmtAppByMobileNo(userProfileBean.getUser().getMobileNo());
 * order.setOrderStatus(Constants.ORDER_STATUS_PAYMENT_FILE_CREATED);
 * order.setPaymentInitiateDate(new Date()); } else if
 * (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_INTERMEDIATE)) { BigDecimal intrAmt = new
 * BigDecimal(detail.getCreditAmount()); intrAmt = intrAmt.divide(new
 * BigDecimal(100)); order.setIntermediateReleaseAmount(intrAmt);
 * order.setIntermediatePaymentStatus(Constants.INTERMEDIATE_PAYMENT_INITIATED);
 * order.setIntermediatePaymentInitiateDate(new Date());
 * order.setIntrPmtAppByUserId(userProfileBean.getUser().getId());
 * order.setIntrPmtAppByName(userProfileBean.getUser().getName());
 * order.setIntrPmtAppByMobile(userProfileBean.getUser().getMobileNo());
 * 
 * } else if (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_FINAL)) { BigDecimal finalAmt = new
 * BigDecimal(detail.getCreditAmount()); finalAmt = finalAmt.divide(new
 * BigDecimal(100)); order.setFinalReleaseAmount(finalAmt);
 * order.setOrderStatus(Constants.ORDER_STATUS_FINAL_PAYMENT_FILE_CREATED);
 * order.setfPaymentInitiateDate(new Date());
 * order.setFinalPmtAppByUserId(userProfileBean.getUser().getId());
 * order.setFinalPmtAppByName(userProfileBean.getUser().getName());
 * order.setFinalPmtAppByMobile(userProfileBean.getUser().getMobileNo()); } }
 * order.setModifiedBy(userProfileBean.getUser().getName());
 * order.setModifiedDate(new Date()); order.setPaymentProcessFlag(Constants.N);
 * schoolUniformOrderRepository.save(order); }
 * logger.info("Sbi Payment Unsigned XML Created Successfully!!");
 * 
 * }catch (Exception e) { e.printStackTrace(); errorMsg =
 * Constants.DEFAULT_ERROR_RESPONSE; response.setErrorMessage(errorMsg); }
 * 
 * 
 * return response; }
 * 
 * 
 * @Override
 * 
 * @Transactional(rollbackOn = Exception.class) public ResponseObject
 * createPFMSPaymentFileData(ProfileBean userProfileBean, String[] orderIdArr,
 * String paymentType) { ResponseObject response = new ResponseObject(); String
 * errorMsg = null; boolean failFlag = false; // try {
 * 
 * Long sessionId = null; // Long sessionId = 4L;
 * 
 * if (!StringUtils.isNotBlank(paymentType)) { throw new
 * RuntimeException("There is some error while processing your request. Please try again later."
 * ); }
 * 
 * for (String id : orderIdArr) { // SchoolUniformOrderBean bean = //
 * uniformOrderService.fetchOrderDetailsById(userProfileBean, id);
 * SchoolUniformOrder order = schoolUniformOrderRepository.findByOrderId(id);
 * 
 * if (order.getOrderStatus().longValue() ==
 * Constants.ORDER_STATUS_WORK_ORDER_PLACED &&
 * StringUtils.equals(order.getPaymentProcessFlag(), Constants.N)) { continue; }
 * else if (order.getOrderStatus().longValue() ==
 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS &&
 * order.getIntermediatePaymentStatus().longValue() ==
 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED &&
 * order.getIntermediatePaymentPer().compareTo(BigDecimal.ZERO) == 1 &&
 * StringUtils.equals(order.getPaymentProcessFlag(), Constants.N)) { continue; }
 * else if (order.getOrderStatus().longValue() ==
 * Constants.ORDER_STATUS_UNIFORM_DELIVERED &&
 * StringUtils.equals(order.getPaymentProcessFlag(), Constants.N)) { continue; }
 * else { failFlag = true; }
 * 
 * if (failFlag) { throw new RuntimeException(
 * "There is some error while processing your request. Please try again later."
 * ); // response.setErrorMessage("There is some error while processing your
 * request. // Please try again later."); // return response; } else {
 * order.setPaymentProcessFlag(Constants.Y);
 * schoolUniformOrderRepository.save(order); }
 * 
 * }
 * 
 * SBIFileMaster master = new SBIFileMaster(); String today = new
 * SimpleDateFormat(Constants.DATE_FORMAT_ddMMyyyy).format(new Date());
 * List<SbiFileDetails> creditFileList = new ArrayList<SbiFileDetails>(); String
 * dbtRef = Constants.PFMS + Constants.STATE_CODE + Constants.DISTRICT_CODE; //
 * List<SbiFileDetails> creditFileList = new ArrayList<SbiFileDetails>();
 * 
 * master.setCreatedBy(userProfileBean.getUser().getUsername());
 * master.setCreatedById(userProfileBean.getUser().getId());
 * master.setModifiedBy(userProfileBean.getUser().getUsername());
 * master.setModifiedDate(new Date()); master.setCreatedDate(new Date());
 * master.setSubDepartmentId(userProfileBean.getOffice().getSubDepartment().
 * getSubDepartmentId());
 * 
 * DemographyBean parentDemography = CommonData.getInstance().demography
 * .get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
 * master.setStateDemographyId((null !=
 * userProfileBean.getOffice().getLocation().getState()) ?
 * userProfileBean.getOffice().getLocation().getState().getDemoGraphyId() : 0);
 * master.setDistrictDemographyId((null !=
 * userProfileBean.getOffice().getLocation().getDistrict()) ?
 * userProfileBean.getOffice().getLocation().getDistrict().getDemoGraphyId() :
 * 0); master.setLocalbodyDemographyId((null !=
 * userProfileBean.getOffice().getLocation().getLocalBody()) ?
 * userProfileBean.getOffice().getLocation().getLocalBody().getDemoGraphyId() :
 * 0); master.setBlockDemographyId((null !=
 * userProfileBean.getOffice().getLocation().getBlock()) ?
 * userProfileBean.getOffice().getLocation().getBlock().getDemoGraphyId() : 0);
 * master.setEducationblockDemographyId((null !=
 * userProfileBean.getOffice().getLocation().getEducationBlock()) ?
 * userProfileBean.getOffice().getLocation().getEducationBlock().getDemoGraphyId
 * () : 0); master.setDemographyId((parentDemography.getDemoGraphyId()));
 * 
 * 
 * if(StringUtils.equals(userProfileBean.getUserDepartment().getOffice().
 * getSubDepartment().getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SRLM)) {
 * master.setDemographyId((null!=userProfileBean.getOffice().getLocation().
 * getBlock())?userProfileBean.getOffice().getLocation().getBlock().
 * getDemoGraphyId():0); } else
 * if(StringUtils.equals(userProfileBean.getUserDepartment().getOffice().
 * getSubDepartment().getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SULM)) {
 * master.setDemographyId((null!=userProfileBean.getOffice().getLocation().
 * getDistrict())?userProfileBean.getOffice().getLocation().getDistrict().
 * getDemoGraphyId():0); }else
 * if(StringUtils.equals(userProfileBean.getUserDepartment().getOffice().
 * getSubDepartment().getSubDepartmentCode(), Constants.DEPARTMENT_CODE_WCD)) {
 * master.setDemographyId((null!=userProfileBean.getOffice().getLocation().
 * getDistrict())?userProfileBean.getOffice().getLocation().getDistrict().
 * getDemoGraphyId():0); }else
 * if(StringUtils.equals(userProfileBean.getUserDepartment().getOffice().
 * getSubDepartment().getSubDepartmentCode(), Constants.DEPARTMENT_CODE_SED)) {
 * master.setDemographyId((null!=userProfileBean.getOffice().getLocation().
 * getEducationBlock())?userProfileBean.getOffice().getLocation().
 * getEducationBlock().getDemoGraphyId():0); }
 * 
 * master.setFile_status(Constants.FILE_STATUS_PAYMENT_FILE_CREATED);
 * 
 * // master.setHeader_bank_name(Constants.BANK_NAME_SBI);
 * master.setHeader_bank_name(Constants.BANK_NAME_PFMS); Integer cdtCount =
 * orderIdArr.length; master.setHeader_credit_count(Long.valueOf(cdtCount));
 * master.setNo_of_records(Long.valueOf(cdtCount));
 * master.setHeader_ifsc_code_debit(Constants.DEBIT_IFSC_CODE_PFMS);
 * master.setHeader_account_debit(Constants.DEBIT_ACCOUNT_NO_PFMS);
 * 
 * Integer debitCounter = commonDAO.getPFMSDebitCounter(today); String
 * dbtCounter = StringUtils.leftPad(debitCounter.toString(), 4, '0'); dbtRef =
 * dbtRef + today + dbtCounter; // Unique Debit Reference
 * master.setHeader_debit_refrence(dbtRef);
 * 
 * BigDecimal totalDebitPayment = new BigDecimal(0); for (String orderId :
 * orderIdArr) { SbiFileDetails fileDetail = new SbiFileDetails();
 * 
 * fileDetail.setOrderId(orderId);
 * 
 * if (!checkFileDetails(orderId, paymentType)) { throw new RuntimeException(
 * "There is some error while processing your request. Please try again later."
 * ); }
 * 
 * SchoolUniformOrderBean orderBean =
 * uniformOrderService.fetchOrderDetailsById(userProfileBean, orderId);
 * 
 * 
 * if (orderBean.getSessionId() != sessionId) { throw new RuntimeException(
 * "Only Session 2022-23 data can be processed for payment. Kindly ensure there no other session selected."
 * ); }
 * 
 * 
 * fileDetail.setSubDepartmentId(orderBean.getSubDepartmentId());
 * fileDetail.setSchcode(orderBean.getSchCode());
 * fileDetail.setShgGroupCode(orderBean.getShgGroupCode());
 * fileDetail.setName(StringUtils.substring(orderBean.getShgName(), 0, 50));
 * fileDetail.setCreatedBy(userProfileBean.getUser().getUsername());
 * fileDetail.setCreatedDate(new Date());
 * 
 * if
 * (CommonData.getInstance().subDepartmentBean.get(orderBean.getSubDepartmentId(
 * )).getSubDepartmentCode() .equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM))
 * { if (orderBean.getBucketSrlnShgBean().getPayVendorId() == null ||
 * StringUtils.isEmpty(orderBean.getBucketSrlnShgBean().getPayVendorId())) {
 * throw new RuntimeException(
 * "Payment Vendor ID must be generated before generating payment file SHG CODE -"
 * + orderBean.getBucketWCDShgBean().getShgGroupCode() + " , ORDER ID - " +
 * orderBean.getOrderId()); }
 * fileDetail.setIfscCodeCredit(orderBean.getBucketSrlnShgBean().
 * getSrlmBankDetailsBean().getIfscCode());
 * fileDetail.setAccountCredit(orderBean.getBucketSrlnShgBean().getBankAccountNo
 * ());
 * fileDetail.setPayVendorId(orderBean.getBucketSrlnShgBean().getPayVendorId());
 * } else if
 * (CommonData.getInstance().subDepartmentBean.get(orderBean.getSubDepartmentId(
 * )) .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM))
 * { if (orderBean.getBucketSulnShgBean().getPayVendorId() == null ||
 * StringUtils.isEmpty(orderBean.getBucketSulnShgBean().getPayVendorId())) {
 * throw new RuntimeException(
 * "Payment Vendor ID must be generated before generating payment file SHG CODE -"
 * + orderBean.getBucketWCDShgBean().getShgGroupCode() + " , ORDER ID - " +
 * orderBean.getOrderId()); }
 * fileDetail.setIfscCodeCredit(orderBean.getBucketSulnShgBean().getIfscCode());
 * fileDetail.setAccountCredit(orderBean.getBucketSulnShgBean().getShgAccountNo(
 * ));
 * fileDetail.setPayVendorId(orderBean.getBucketSulnShgBean().getPayVendorId());
 * } else if
 * (CommonData.getInstance().subDepartmentBean.get(orderBean.getSubDepartmentId(
 * )) .getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
 * if (orderBean.getBucketWCDShgBean().getPayVendorId() == null ||
 * StringUtils.isEmpty(orderBean.getBucketWCDShgBean().getPayVendorId())) {
 * throw new RuntimeException(
 * " Payment Vendor ID must be generated before generating payment file SHG CODE -"
 * + orderBean.getBucketWCDShgBean().getShgGroupCode() + " , ORDER ID - " +
 * orderBean.getOrderId()); }
 * fileDetail.setIfscCodeCredit(orderBean.getBucketWCDShgBean().getIfscCode());
 * fileDetail.setAccountCredit(orderBean.getBucketWCDShgBean().getShgAccountNo()
 * );
 * fileDetail.setPayVendorId(orderBean.getBucketSrlnShgBean().getPayVendorId());
 * } fileDetail.setPaymentMode(Constants.PAYMENT_MODE_ACCOUNT_PFMS); BigDecimal
 * releasePayment = new BigDecimal(0); BigDecimal qty = new
 * BigDecimal(orderBean.getTotalOrderQty()); if (null !=
 * orderBean.getOrderStatus()) { if (orderBean.getOrderStatus() ==
 * Constants.ORDER_STATUS_WORK_ORDER_PLACED) { releasePayment =
 * orderBean.getInitialReleaseAmount().multiply(new BigDecimal(100));
 * 
 * // Vishal:- for Projected Advance Payment // This functionality will add only
 * those payments whose release payment amount // is positive if
 * (releasePayment.compareTo(BigDecimal.ZERO) > 0) { totalDebitPayment =
 * totalDebitPayment.add(releasePayment); } // totalDebitPayment =
 * totalDebitPayment.add(releasePayment);
 * fileDetail.setReleasePaymentType(Constants.RELEASE_PAYMENT_TYPE_INITIAL);
 * 
 * } else if (orderBean.getOrderStatus() ==
 * Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS &&
 * orderBean.getIntermediatePaymentStatus() ==
 * Constants.INTERMEDIATE_PAYMENT_NOT_INITIATED) { if (null !=
 * orderBean.getIntermediatePaymentPer() &&
 * orderBean.getIntermediatePaymentPer().compareTo(BigDecimal.ZERO) == 1) {
 * releasePayment = orderBean.getUnitPrice().multiply(qty); releasePayment =
 * releasePayment.multiply(orderBean.getIntermediatePaymentPer());
 * totalDebitPayment = totalDebitPayment.add(releasePayment);
 * fileDetail.setReleasePaymentType(Constants.RELEASE_PAYMENT_TYPE_INTERMEDIATE)
 * ; } } else if (orderBean.getOrderStatus() ==
 * Constants.ORDER_STATUS_UNIFORM_DELIVERED) { releasePayment =
 * orderBean.getUnitPrice().multiply(new
 * BigDecimal(orderBean.getDeliveredQty())); releasePayment =
 * orderBean.getUnitPrice().multiply(qty); releasePayment =
 * releasePayment.multiply(new BigDecimal(25)); totalDebitPayment =
 * totalDebitPayment.add(releasePayment);
 * fileDetail.setReleasePaymentType(Constants.RELEASE_PAYMENT_TYPE_FINAL);
 * System.out.println("totalDebitPayment " + totalDebitPayment);
 * fileDetail.setReleasePaymentType(Constants.RELEASE_PAYMENT_TYPE_FINAL); }
 * else { continue; } Long relPayment = releasePayment.longValue();
 * System.out.println("relPayment" + relPayment);
 * fileDetail.setCreditAmount(relPayment.toString());
 * 
 * } // String creditRef = Constants.S + Constants.STATE_CODE + //
 * Constants.DISTRICT_CODE; // String cdtCounter =
 * StringUtils.leftPad("".toString(), 5, '0'); //
 * fileDetail.setNpciUserId(Constants.NPCI_USER_ID_VALUE); //
 * fileDetail.setNpciUserName(Constants.NPCI_USER_NAME_VALUE);
 * fileDetail.setSchemeCode(Constants.SCHEME_CODE_VALUE_PFMS);
 * 
 * if (null != orderBean.getLocation()) { fileDetail.setStateDemographyId((null
 * != orderBean.getLocation().getState()) ?
 * orderBean.getLocation().getState().getDemoGraphyId() : 0);
 * fileDetail.setDistrictDemographyId((null !=
 * orderBean.getLocation().getDistrict()) ?
 * orderBean.getLocation().getDistrict().getDemoGraphyId() : 0);
 * fileDetail.setLocalbodyDemographyId((null !=
 * orderBean.getLocation().getLocalBody()) ?
 * orderBean.getLocation().getLocalBody().getDemoGraphyId() : 0);
 * fileDetail.setBlockDemographyId((null != orderBean.getLocation().getBlock())
 * ? orderBean.getLocation().getBlock().getDemoGraphyId() : 0);
 * fileDetail.setEducationblockDemographyId((null !=
 * orderBean.getLocation().getEducationBlock()) ?
 * orderBean.getLocation().getEducationBlock().getDemoGraphyId() : 0);
 * fileDetail.setDemographyId((null !=
 * orderBean.getLocation().getEducationBlock()) ?
 * orderBean.getLocation().getEducationBlock().getDemoGraphyId() : 0); }
 * 
 * fileDetail.setFailCounter(orderBean.getFailCounter());
 * fileDetail.setIsUrban(orderBean.getIsUrban());
 * fileDetail.setTotalOrderQty(orderBean.getTotalOrderQty()); sessionId =
 * orderBean.getSessionId(); fileDetail.setSessionId(orderBean.getSessionId());
 * 
 * String creditRef = Constants.P + Constants.STATE_CODE +
 * Constants.DISTRICT_CODE;
 * 
 * Integer creditCounter = commonDAO.getPFMSCreditCounter(today); String
 * cdtCounter = StringUtils.leftPad(creditCounter.toString(), 5, '0'); creditRef
 * = creditRef + today + dbtCounter + cdtCounter + Constants.E; // Credit
 * Counter fileDetail.setCreditReference(creditRef); Long tempCreditAmount =
 * Long.valueOf(fileDetail.getCreditAmount());
 * System.out.println(tempCreditAmount); // if (tempCreditAmount > 0)
 * creditFileList.add(fileDetail); }
 * 
 * if (null != totalDebitPayment) { Long finTot = totalDebitPayment.longValue();
 * master.setHeader_debit_amount(finTot.toString()); }
 * 
 * logger.info("Value of Sbi File Path >>>" + unsignedFilePath);
 * master.setFile_status(Constants.FILE_STATUS_PAYMENT_FILE_CREATED);
 * master.setCreatedDate(new Date()); master.setSessionId(sessionId); master =
 * sbiFileMasterRepository.save(master); response.setId(master.getFileId()); for
 * (SbiFileDetails detail : creditFileList) {
 * detail.setFileId(master.getFileId()); detail =
 * sbiFileDetailsRepository.save(detail); SchoolUniformOrder order =
 * schoolUniformOrderRepository.findByOrderId(detail.getOrderId());
 * 
 * order.setFileId(detail.getFileId()); if (null !=
 * detail.getReleasePaymentType()) { if
 * (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_INITIAL)) {
 * order.setAdvPmtAppByUserId(userProfileBean.getUser().getId());
 * order.setAdvPmtAppByName(userProfileBean.getUser().getName());
 * order.setAdvPmtAppByMobileNo(userProfileBean.getUser().getMobileNo());
 * order.setOrderStatus(Constants.ORDER_STATUS_PAYMENT_FILE_CREATED);
 * order.setPaymentInitiateDate(new Date()); } else if
 * (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_INTERMEDIATE)) { BigDecimal intrAmt = new
 * BigDecimal(detail.getCreditAmount()); intrAmt = intrAmt.divide(new
 * BigDecimal(100)); order.setIntermediateReleaseAmount(intrAmt);
 * order.setIntermediatePaymentStatus(Constants.INTERMEDIATE_PAYMENT_INITIATED);
 * order.setIntermediatePaymentInitiateDate(new Date());
 * order.setIntrPmtAppByUserId(userProfileBean.getUser().getId());
 * order.setIntrPmtAppByName(userProfileBean.getUser().getName());
 * order.setIntrPmtAppByMobile(userProfileBean.getUser().getMobileNo());
 * 
 * } else if (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_FINAL)) { BigDecimal finalAmt = new
 * BigDecimal(detail.getCreditAmount()); finalAmt = finalAmt.divide(new
 * BigDecimal(100)); order.setFinalReleaseAmount(finalAmt);
 * System.out.println("finalAmt" + finalAmt);
 * order.setOrderStatus(Constants.ORDER_STATUS_FINAL_PAYMENT_FILE_CREATED);
 * order.setfPaymentInitiateDate(new Date());
 * order.setFinalPmtAppByUserId(userProfileBean.getUser().getId());
 * order.setFinalPmtAppByName(userProfileBean.getUser().getName());
 * order.setFinalPmtAppByMobile(userProfileBean.getUser().getMobileNo()); } }
 * order.setModifiedBy(userProfileBean.getUser().getName());
 * order.setModifiedDate(new Date()); order.setPaymentProcessFlag(Constants.N);
 * schoolUniformOrderRepository.save(order); }
 * logger.info("PFMS Payment Unsigned XML Created Successfully!!");
 * 
 * }catch (Exception e) { e.printStackTrace(); errorMsg =
 * Constants.DEFAULT_ERROR_RESPONSE; response.setErrorMessage(errorMsg); }
 * 
 * 
 * return response; }
 * 
 * 
 * 
 * @Override
 * 
 * @Transactional(rollbackOn = Exception.class) public String
 * generatePFMSPaymentFile(ProfileBean userProfileBean, Long fileId) {
 * 
 * String dbtRef = null; try {
 * 
 * SBIFileMaster master =
 * sbiFileMasterRepository.findSbFileMasterByFileId(fileId);
 * List<SbiFileDetails> SbiFileDetails =
 * sbiFileDetailsRepository.findSbiFileDetailsByFileId(fileId);
 * 
 * List<SbiFileDetails> creditFileList = new ArrayList<SbiFileDetails>(); String
 * today = new SimpleDateFormat(Constants.DATE_FORMAT_ddMMyyyy).format(new
 * Date()); Integer cdtCount = SbiFileDetails.size();
 * 
 * if (master != null && SbiFileDetails.size() > 0) {
 * 
 * if (master.getFile_status().longValue() == 1) { // dbtRef = Constants.PFMS +
 * Constants.STATE_CODE + Constants.DISTRICT_CODE; // Integer debitCounter =
 * commonDAO.getPFMSDebitCounter(today); // String dbtCounter =
 * StringUtils.leftPad(debitCounter.toString(), 4, '0'); // dbtRef = dbtRef +
 * today + dbtCounter; // Unique Debit Reference dbtRef =
 * master.getHeader_debit_refrence(); if (SbiFileDetails != null) {
 * 
 * String path = pfmsFilePath + File.separator; String fileName = dbtRef; String
 * filePath = path + fileName + Constants.FILE_EXTENSION_CSV; File file = new
 * File(filePath);
 * 
 * File csvFile = new File(filePath); FileWriter fileWriter = new
 * FileWriter(csvFile);
 * 
 * StringBuilder line = new StringBuilder(); String header =
 * "Receiving Party Code,Receiving Party Name,Transaction Code," +
 * "Transaction Key,Component Code/FMR Code,Expense Type,\"Amount\",Remarks," +
 * "Action Type,\"Account Number/ Aadhaar No\",Payment Method "; line.append(" "
 * + header + ""); line.append("\r\n"); for (SbiFileDetails orderBean :
 * SbiFileDetails) { line.append(orderBean.getPayVendorId() + ",");
 * line.append(orderBean.getName() + ",");
 * 
 * line.append(orderBean.getCreditReference() + ",");
 * line.append(orderBean.getCreditReference() + ","); line.append(",");
 * line.append(",");
 * 
 * if (null != orderBean.getCreditAmount()) { BigDecimal cdtAmountInRs = new
 * BigDecimal(orderBean.getCreditAmount()); cdtAmountInRs =
 * cdtAmountInRs.divide(new BigDecimal(100)); if
 * (cdtAmountInRs.compareTo(BigDecimal.ZERO) > 0) { line.append("\"" +
 * cdtAmountInRs.toString() + "\","); } else { line.append("\"" +
 * BigDecimal.ZERO.toString() + "\","); } } line.append(","); line.append(",");
 * line.append("\"'" + orderBean.getAccountCredit().toString() + "\",");
 * line.append(","); line.append("\r\n"); }
 * 
 * fileWriter.write(line.toString()); fileWriter.close();
 * 
 * master.setFile_name(dbtRef);
 * master.setSigned_by(userProfileBean.getUser().getUsername());
 * master.setSigned_by_id(userProfileBean.getUser().getId());
 * master.setSigned_date(new Date());
 * 
 * master.setFile_status(Constants.FILE_STATUS_PAYMENT_FILE_APPROVED);
 * master.setModifiedBy(userProfileBean.getUser().getUsername());
 * master.setModifiedDate(new Date()); master =
 * sbiFileMasterRepository.save(master); creditFileList =
 * sbiFileDetailsRepository.save(creditFileList);
 * 
 * if (SbiFileDetails != null) { for (SbiFileDetails detail : SbiFileDetails) {
 * 
 * SchoolUniformOrder order = schoolUniformOrderRepository
 * .findByOrderId(detail.getOrderId());
 * 
 * if (null != detail.getReleasePaymentType()) { if
 * (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_INITIAL)) {
 * order.setPmtOrdIssByUserId(userProfileBean.getUser().getId());
 * order.setPmtOrdIssByName(userProfileBean.getUser().getName());
 * order.setPmtOrdIssByMobileNo(userProfileBean.getUser().getMobileNo());
 * order.setPaymentInitiateDate(new Date());
 * order.setOrderStatus(Constants.ORDER_STATUS_PAYMENT_FILE_SIGNED); } else if
 * (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_INTERMEDIATE)) {
 * order.setIntrPmtOrdIssByUserid(userProfileBean.getUser().getId());
 * order.setIntrPmtOrdIssByName(userProfileBean.getUser().getName());
 * order.setIntrPmtOrdIssByMobile(userProfileBean.getUser().getMobileNo());
 * order.setIntermediatePaymentInitiateDate(new Date());
 * 
 * } else if (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_FINAL)) { order.setOrderStatus(Constants.
 * ORDER_STATUS_FINAL_PAYMENT_FILE_DIGITALY_SIGNED);
 * order.setFinalPmtOrdIssByUserId(userProfileBean.getUser().getId());
 * order.setFinalPmtOrdIssByName(userProfileBean.getUser().getName());
 * order.setFinalPmtOrdIssByMobile(userProfileBean.getUser().getMobileNo());
 * order.setfPaymentInitiateDate(new Date()); } }
 * 
 * order.setModifiedBy(userProfileBean.getUser().getName());
 * order.setModifiedDate(new Date()); schoolUniformOrderRepository.save(order);
 * 
 * } } }
 * 
 * } }
 * 
 * } catch (Exception e) { // TODO: handle exception }
 * 
 * return dbtRef; }
 * 
 * 
 * 
 * @Override
 * 
 * @Transactional(rollbackOn = Exception.class) public GenerateSupplyOrderBean
 * generateSBIPaymentXML(ProfileBean userProfileBean, Long fileId) {
 * 
 * try { SBIFileMaster sbiFileMasterEntity =
 * sbiFileMasterRepository.findSbFileMasterByFileId(fileId);
 * 
 * List<SbiFileDetails> SbiFileDetails =
 * sbiFileDetailsRepository.findSbiFileDetailsByFileId(fileId);
 * 
 * if (SbiFileDetails != null) { for (SbiFileDetails detail : SbiFileDetails) {
 * 
 * } }
 * 
 * } catch (Exception e) { // TODO: handle exception }
 * 
 * return null; }
 * 
 * 
 * @Override
 * 
 * @Transactional(rollbackOn = Exception.class) public String
 * updatePaymentFileSignedStatus(ProfileBean userProfileBean,
 * GenerateSupplyOrderBean dataBody) { if (null != dataBody.getId()) {
 * SBIFileMaster master = sbiFileMasterRepository.findOne(dataBody.getId());
 * 
 * master.setSigned_by(userProfileBean.getUser().getUsername());
 * master.setSigned_by_id(userProfileBean.getUser().getId());
 * master.setSigned_date(new Date());
 * 
 * master.setFile_status(Constants.FILE_STATUS_PAYMENT_FILE_APPROVED);
 * master.setModifiedBy(userProfileBean.getUser().getUsername());
 * master.setModifiedDate(new Date());
 * 
 * List<SbiFileDetails> SbiFileDetails =
 * sbiFileDetailsRepository.findSbiFileDetailsByFileId(dataBody.getId());
 * 
 * if (SbiFileDetails != null) { for (SbiFileDetails detail : SbiFileDetails) {
 * 
 * SchoolUniformOrder order =
 * schoolUniformOrderRepository.findByOrderId(detail.getOrderId());
 * 
 * if (null != detail.getReleasePaymentType()) { if
 * (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_INITIAL)) {
 * order.setPmtOrdIssByUserId(userProfileBean.getUser().getId());
 * order.setPmtOrdIssByName(userProfileBean.getUser().getName());
 * order.setPmtOrdIssByMobileNo(userProfileBean.getUser().getMobileNo());
 * order.setPaymentInitiateDate(new Date());
 * order.setOrderStatus(Constants.ORDER_STATUS_PAYMENT_FILE_SIGNED); } else if
 * (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_INTERMEDIATE)) {
 * order.setIntrPmtOrdIssByUserid(userProfileBean.getUser().getId());
 * order.setIntrPmtOrdIssByName(userProfileBean.getUser().getName());
 * order.setIntrPmtOrdIssByMobile(userProfileBean.getUser().getMobileNo());
 * order.setIntermediatePaymentInitiateDate(new Date());
 * 
 * } else if (StringUtils.equals(detail.getReleasePaymentType(),
 * Constants.RELEASE_PAYMENT_TYPE_FINAL)) { order.setOrderStatus(Constants.
 * ORDER_STATUS_FINAL_PAYMENT_FILE_DIGITALY_SIGNED);
 * order.setFinalPmtOrdIssByUserId(userProfileBean.getUser().getId());
 * order.setFinalPmtOrdIssByName(userProfileBean.getUser().getName());
 * order.setFinalPmtOrdIssByMobile(userProfileBean.getUser().getMobileNo());
 * order.setfPaymentInitiateDate(new Date()); } }
 * 
 * order.setModifiedBy(userProfileBean.getUser().getName());
 * order.setModifiedDate(new Date()); schoolUniformOrderRepository.save(order);
 * 
 * } }
 * 
 * sbiFileMasterRepository.save(master); } return null; }
 * 
 * 
 * 
 * 
 * 
 * 
 * @Override
 * 
 * @Transactional(rollbackOn = Exception.class) public GenerateSupplyOrderBean
 * generatePaymentXmlUnsignedBase64(ProfileBean userProfileBean,
 * GenerateSupplyOrderBean responseObject) { try { SBIFileMaster master =
 * sbiFileMasterRepository.findSbFileMasterByFileId(responseObject.getId());
 * List<SbiFileDetails> SbiFileDetails = sbiFileDetailsRepository
 * .findSbiFileDetailsByFileId(responseObject.getId()); List<SbiFileDetails>
 * creditFileList = new ArrayList<SbiFileDetails>(); String today = new
 * SimpleDateFormat(Constants.DATE_FORMAT_ddMMyyyy).format(new Date());
 * 
 * if (master != null && SbiFileDetails.size() > 0) {
 * 
 * if (master.getFile_status().longValue() == 1) {
 * 
 * DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
 * DocumentBuilder docBuilder = docFactory.newDocumentBuilder(); Document doc =
 * docBuilder.newDocument();
 * 
 * Element rootElement = doc.createElement(Constants.STATE_GOVT_PAYMENTS);
 * doc.appendChild(rootElement);
 * 
 * Element debitAccount = doc.createElement(Constants.DEBIT_ACCOUNT);
 * rootElement.appendChild(debitAccount);
 * 
 * Attr accountDebit = doc.createAttribute(Constants.ACCOUNT_DEBIT);
 * accountDebit.setValue(Constants.DEBIT_ACCOUNT_NO);
 * debitAccount.setAttributeNode(accountDebit);
 * master.setHeader_account_debit(Constants.DEBIT_ACCOUNT_NO);
 * 
 * // setting attributes to debitAccount Attr bankName =
 * doc.createAttribute(Constants.BANK_NAME);
 * bankName.setValue(Constants.BANK_NAME_SBI);
 * debitAccount.setAttributeNode(bankName);
 * master.setHeader_bank_name(Constants.BANK_NAME_SBI);
 * 
 * Attr creditCount = doc.createAttribute(Constants.CREDIT_COUNT); Integer
 * cdtCount = SbiFileDetails.size(); creditCount.setValue(cdtCount.toString());
 * // Order Array Size debitAccount.setAttributeNode(creditCount);
 * master.setHeader_credit_count(Long.valueOf(cdtCount));
 * master.setNo_of_records(Long.valueOf(cdtCount));
 * 
 * BigDecimal totalDebitPayment = new
 * BigDecimal(master.getHeader_debit_amount()); Attr debitAmount =
 * doc.createAttribute(Constants.DEBIT_AMOUNT); totalDebitPayment.longValue();
 * if (null != totalDebitPayment) { Long finTot = totalDebitPayment.longValue();
 * debitAmount.setValue(finTot.toString()); // Sum of all Credit Account
 * Payments in Paise } debitAccount.setAttributeNode(debitAmount);
 * 
 * Attr debitReference = doc.createAttribute(Constants.DEBIT_REFERENCE); String
 * dbtRef = Constants.DBT + Constants.STATE_CODE + Constants.DISTRICT_CODE;
 * 
 * Integer debitCounter = commonDAO.getDebitCounter(today); String dbtCounter =
 * StringUtils.leftPad(debitCounter.toString(), 4, '0'); dbtRef = dbtRef + today
 * + dbtCounter; // Unique Debit Reference debitReference.setValue(dbtRef);
 * master.setHeader_debit_refrence(dbtRef);
 * debitAccount.setAttributeNode(debitReference);
 * 
 * Attr tranDate = doc.createAttribute(Constants.TRAN_DATE);
 * tranDate.setValue(today); // Set Transaction Date to Todays Date
 * debitAccount.setAttributeNode(tranDate); master.setHeader_trans_date(today);
 * 
 * Attr ifscCodeDebit = doc.createAttribute(Constants.IFSC_CODE_DEBIT);
 * ifscCodeDebit.setValue(Constants.DEBIT_IFSC_CODE);
 * debitAccount.setAttributeNode(ifscCodeDebit);
 * master.setHeader_ifsc_code_debit(Constants.DEBIT_IFSC_CODE);
 * 
 * 
 * Attr email = doc.createAttribute(Constants.EMAIL); email.setValue(""); // SHG
 * Email Contact Person debitAccount.setAttributeNode(email);
 *
 * Attr state = doc.createAttribute(Constants.STATE);
 * state.setValue(Constants.STATE_CODE); // SHG Email Contact Person
 * debitAccount.setAttributeNode(state);
 *
 * Attr district = doc.createAttribute(Constants.DISTRICT);
 * district.setValue(Constants.DISTRICT_CODE); // SHG Email Contact Person
 * debitAccount.setAttributeNode(district);
 * 
 * 
 * // CREDIT ACCOUNTS Element creditAccounts =
 * doc.createElement(Constants.CREDITACCOUNTS);
 * debitAccount.appendChild(creditAccounts);
 * 
 * if (SbiFileDetails != null) { for (SbiFileDetails orderBean : SbiFileDetails)
 * {
 * 
 * // CREDIT ACCOUNT Element creditAccount =
 * doc.createElement(Constants.CREDIT_ACCOUNT);
 * creditAccounts.appendChild(creditAccount);
 * 
 * Attr accountCredit = doc.createAttribute(Constants.ACCOUNT_CREDIT);
 * accountCredit.setValue(orderBean.getAccountCredit());
 * creditAccount.setAttributeNode(accountCredit);
 * 
 * Attr creditAmount = doc.createAttribute(Constants.CREDIT_AMOUNT);
 * creditAmount.setValue(orderBean.getCreditAmount());
 * creditAccount.setAttributeNode(creditAmount);
 * 
 * Attr creditReference = doc.createAttribute(Constants.CREDIT_REFERENCE);
 * String creditRef = Constants.S + Constants.STATE_CODE +
 * Constants.DISTRICT_CODE;
 * 
 * Integer creditCounter = commonDAO.getCreditCounter(today); String cdtCounter
 * = StringUtils.leftPad(creditCounter.toString(), 5, '0'); creditRef =
 * creditRef + today + dbtCounter + cdtCounter + Constants.E; // Credit Counter
 * creditReference.setValue(creditRef);
 * creditAccount.setAttributeNode(creditReference);
 * 
 * orderBean.setCreditReference(creditRef);
 * 
 * Attr ifscCodeCredit = doc.createAttribute(Constants.IFSC_CODE_CREDIT);
 * ifscCodeCredit.setValue(orderBean.getIfscCodeCredit());
 * creditAccount.setAttributeNode(ifscCodeCredit);
 * 
 * // Beneficiary Name Attr name = doc.createAttribute(Constants.NAME);
 * name.setValue(StringUtils.substring(orderBean.getName(), 0, 50));
 * creditAccount.setAttributeNode(name);
 * 
 * Attr npciUserId = doc.createAttribute(Constants.NPCI_USER_ID);
 * npciUserId.setValue(Constants.NPCI_USER_ID_VALUE); // User-ID as given by
 * NPCI to the agency orderBean.setNpciUserId(Constants.NPCI_USER_ID_VALUE);
 * creditAccount.setAttributeNode(npciUserId);
 * 
 * Attr npciUserName = doc.createAttribute(Constants.NPCI_USER_NAME);
 * npciUserName.setValue(Constants.NPCI_USER_NAME_VALUE); // Name as registered
 * in NPCI orderBean.setNpciUserName(Constants.NPCI_USER_NAME_VALUE);
 * creditAccount.setAttributeNode(npciUserName);
 * 
 * Attr paymentMode = doc.createAttribute(Constants.PAYMENT_MODE);
 * paymentMode.setValue(Constants.PAYMENT_MODE_ACCOUNT); // Payment Mode Account
 * creditAccount.setAttributeNode(paymentMode);
 * 
 * Attr schemeCode = doc.createAttribute(Constants.SCHEME_CODE);
 * schemeCode.setValue(Constants.SCHEME_CODE_VALUE); // Name of the Scheme
 * orderBean.setSchemeCode(Constants.SCHEME_CODE_VALUE);
 * creditAccount.setAttributeNode(schemeCode); creditFileList.add(orderBean); }
 * } // SUPUtil.documentToByte(doc); String imgString =
 * SUPUtil.getPDFString(SUPUtil.asByteArray(doc)); master.setFile_name(dbtRef);
 * responseObject.setNumber(master.getFile_name());
 * responseObject.setUnsignedBase64(imgString);
 * responseObject.setNumber(dbtRef); master =
 * sbiFileMasterRepository.save(master); creditFileList =
 * sbiFileDetailsRepository.save(creditFileList); } } else { // Invalid file
 * status responseObject.
 * setErrorMessage("Error processing your request.Please try again later."); }
 * 
 * } catch (Exception e) {
 * 
 * e.printStackTrace(); responseObject.
 * setErrorMessage("Error processing your request.Please try again later."); }
 * 
 * return responseObject; }
 * 
 * 
 * }
 */