package com.mapit.sup.bean;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class UploadPDFResponseAdvancePaymentFlagBean {

	private Long index;

	private Long id;

	private String orderId;

	private Date orderDate;
	private String orderDateStr;

	private Long schCode;
	private SchoolMasterBean schoolMasterBean;
	private List<SchoolOrderClassDetailBean> schoolOrderClassDetailBean;
	private List<SchoolOrderSizeDetailBean> SchoolOrderSizeDetailBean;

	private String shgGroupCode;
	private SrlmShgBean bucketSrlnShgBean;
	private SulmShgBean bucketSulnShgBean;
	private WCDShgBean bucketWCDShgBean;

	private String mobileNo;

	private Long subDepartmentId;
	private SubDepartmentBean subDepartmentBean;

	private Long boyStudentCount;
	private Long girlStudentCount;
	private Long totalCount;
	private BigDecimal unitPrice;

	private Long orderStatus;
	private String orderStatusStr;

	private BigDecimal initialReleaseAmount;
	private BigDecimal finalReleaseAmount;

	private BigDecimal paidAmount;
	private Date paymentAckDate;
	private String paymentAckDateStr;

	private Date paymentDate;
	private String paymentDateStr;

	private Date paymentInitiateDate;
	private String paymentInitiateDateStr;

	private LocationBean location;
	private ProfileBean deliveredByProfileBean;
	private Long deliveredBy;
	private Long deliveredQty;

	private Long totalOrderQty;
	private BigDecimal totalOrderAmount;
	private Date deliveryDate;
	private String deliveryDateStr;

	private Date dispatchDate;
	private String dispatchDateStr;

	private Long userId;

	private ProfileBean createdByProfileBean;

	private String createdBy;

	private Date createdDate;
	private String createdDateStr;

	private String modifiedBy;

	private Date modifiedDate;
	private String modifiedDateStr;

	private Long isUrban;

	private String schoolName;
	private String shgName;
	private String createdByName;
	private String createdByMobileno;
	private Long rejectedQty;
	private Date fPaymentInitiateDate;
	private String fPaymentInitiateDateStr;
	private Date fPaymentDate;
	private String fPaymentDateStr;
	private Date fPaymentAckDate;
	private String fPaymentAckDateStr;
	private String deliveredByName;
	private String deliveredByMobile;

	private String mobileNumber;

	private String isPermissionToMarkAsDelivered;
	private String isPermissionToGenerateFile;
	private Long uniformColorCode;
	private String uniformColorName;

	private String boysColorDescription;
	private String girlsColorDescription;
	private String boysPrimaryColorDescription;
	private String girlsPrimaryColorDescription;
	private Long fileId;
	private Long primaryUniformColorCode;
	private List<SchoolUniformColorBean> listUniformColor;

	private Long advPmtSmsSent;

	private Integer failCounter;

	private String fileError;

	private BigDecimal advancePaymentPer;

	private BigDecimal intermediatePaymentPer;

	private Date intermediatePaymentInitiateDate;
	private String intermediatePaymentInitiateDateStr;

	private Date intermediatePaymentDate;
	private String intermediatePaymentDateStr;

	private Date intermediatePaymentAckDate;
	private String intermediatePaymentAckDateStr;

	private BigDecimal intermediateReleaseAmount;

	private Long advPmtAppByUserId;

	private String advPmtAppByName;

	private String advPmtAppByMobileNo;

	private Long pmtOrdIssByUserId;

	private String pmtOrdIssByName;

	private String pmtOrdIssByMobileNo;

	private Long intermediatePaymentStatus;

	private String intermediatePaymentStatusStr;

	private List<MstColorBean> primarylistMstUniformColor;

	private Long intrPmtAppByUserId;

	private String intrPmtAppByName;

	private String intrPmtAppByMobile;

	private Long intrPmtOrdIssByUserid;

	private String intrPmtOrdIssByName;

	private String intrPmtOrdIssByMobile;

	private Long finalPmtAppByUserId;

	private String finalPmtAppByName;

	private String finalPmtAppByMobile;

	private Long finalPmtOrdIssByUserId;

	private String finalPmtOrdIssByName;

	private String finalPmtOrdIssByMobile;

	private String isPermissionToRetryFailedPayment;
	private String isSRLM;

	private Long sessionId;
	private String sessionName;
	private SchoolSessionMasterConfigBean schoolSessionMasterConfigBean;

	private Long stitchedQty;
	private Long readyToDeliveredBy;
	private String readyToDeliveredByName;
	private String readyToDeliveredByMobile;
	private Long readyToDeliveredQty;
	private Long readyToRejectedQty;
	private String readyToDeliveryDate;
	private String payVendorId;

	private String paymentStatus;
	private String fileName;
	private String advancePaymentStatus;
	private int isPaymentByDistrict;
	private String controllerFinanceStatus;
	private String approveRemark;
	private String checkerRemark;
	
	private Boolean approverFlag;
	
	public Boolean getApproverFlag() {
		return approverFlag;
	}

	public void setApproverFlag(Boolean approverFlag) {
		this.approverFlag = approverFlag;
	}

	public String getApproveRemark() {
		return approveRemark;
	}

	public void setApproveRemark(String approveRemark) {
		this.approveRemark = approveRemark;
	}

	public String getCheckerRemark() {
		return checkerRemark;
	}

	public void setCheckerRemark(String checkerRemark) {
		this.checkerRemark = checkerRemark;
	}

	public String getControllerFinanceStatus() {
		return controllerFinanceStatus;
	}

	public void setControllerFinanceStatus(String controllerFinanceStatus) {
		this.controllerFinanceStatus = controllerFinanceStatus;
	}

	private String isApprovedByFinance;

	
	public String getIsApprovedByFinance() {
		return isApprovedByFinance;
	}

	public void setIsApprovedByFinance(String isApprovedByFinance) {
		this.isApprovedByFinance = isApprovedByFinance;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getAdvancePaymentStatus() {
		return advancePaymentStatus;
	}

	public void setAdvancePaymentStatus(String advancePaymentStatus) {
		this.advancePaymentStatus = advancePaymentStatus;
	}

	public int getIsPaymentByDistrict() {
		return isPaymentByDistrict;
	}

	public void setIsPaymentByDistrict(int isPaymentByDistrict) {
		this.isPaymentByDistrict = isPaymentByDistrict;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public Long getId() {
		return id;
	}

	public List<SchoolUniformColorBean> getListUniformColor() {
		return listUniformColor;
	}

	public void setListUniformColor(List<SchoolUniformColorBean> listUniformColor) {
		this.listUniformColor = listUniformColor;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getBoyStudentCount() {
		return boyStudentCount;
	}

	public void setBoyStudentCount(Long boyStudentCount) {
		this.boyStudentCount = boyStudentCount;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getCreatedDateStr() {
		return createdDateStr;
	}

	public void setCreatedDateStr(String createdDateStr) {
		this.createdDateStr = createdDateStr;
	}

	public Long getDeliveredBy() {
		return deliveredBy;
	}

	public void setDeliveredBy(Long deliveredBy) {
		this.deliveredBy = deliveredBy;
	}

	public Long getDeliveredQty() {
		return deliveredQty;
	}

	public void setDeliveredQty(Long deliveredQty) {
		this.deliveredQty = deliveredQty;
	}

	public Date getDeliveryDate() {
		return deliveryDate;
	}

	public void setDeliveryDate(Date deliveryDate) {
		this.deliveryDate = deliveryDate;
	}

	public String getDeliveryDateStr() {
		return deliveryDateStr;
	}

	public void setDeliveryDateStr(String deliveryDateStr) {
		this.deliveryDateStr = deliveryDateStr;
	}

	public Date getDispatchDate() {
		return dispatchDate;
	}

	public void setDispatchDate(Date dispatchDate) {
		this.dispatchDate = dispatchDate;
	}

	public String getDispatchDateStr() {
		return dispatchDateStr;
	}

	public void setDispatchDateStr(String dispatchDateStr) {
		this.dispatchDateStr = dispatchDateStr;
	}

	public Long getGirlStudentCount() {
		return girlStudentCount;
	}

	public void setGirlStudentCount(Long girlStudentCount) {
		this.girlStudentCount = girlStudentCount;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public String getBoysPrimaryColorDescription() {
		return boysPrimaryColorDescription;
	}

	public void setBoysPrimaryColorDescription(String boysPrimaryColorDescription) {
		this.boysPrimaryColorDescription = boysPrimaryColorDescription;
	}

	public String getGirlsPrimaryColorDescription() {
		return girlsPrimaryColorDescription;
	}

	public void setGirlsPrimaryColorDescription(String girlsPrimaryColorDescription) {
		this.girlsPrimaryColorDescription = girlsPrimaryColorDescription;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public Date getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public Long getPrimaryUniformColorCode() {
		return primaryUniformColorCode;
	}

	public List<MstColorBean> getPrimarylistMstUniformColor() {
		return primarylistMstUniformColor;
	}

	public void setPrimarylistMstUniformColor(List<MstColorBean> primarylistMstUniformColor) {
		this.primarylistMstUniformColor = primarylistMstUniformColor;
	}

	public void setPrimaryUniformColorCode(Long primaryUniformColorCode) {
		this.primaryUniformColorCode = primaryUniformColorCode;
	}

	public String getModifiedDateStr() {
		return modifiedDateStr;
	}

	public String getUniformColorName() {
		return uniformColorName;
	}

	public void setUniformColorName(String uniformColorName) {
		this.uniformColorName = uniformColorName;
	}

	public void setModifiedDateStr(String modifiedDateStr) {
		this.modifiedDateStr = modifiedDateStr;
	}

	public Date getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	public String getOrderDateStr() {
		return orderDateStr;
	}

	public void setOrderDateStr(String orderDateStr) {
		this.orderDateStr = orderDateStr;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public Long getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(Long orderStatus) {
		this.orderStatus = orderStatus;
	}

	public BigDecimal getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(BigDecimal paidAmount) {
		this.paidAmount = paidAmount;
	}

	public Date getPaymentAckDate() {
		return paymentAckDate;
	}

	public void setPaymentAckDate(Date paymentAckDate) {
		this.paymentAckDate = paymentAckDate;
	}

	public String getPaymentAckDateStr() {
		return paymentAckDateStr;
	}

	public void setPaymentAckDateStr(String paymentAckDateStr) {
		this.paymentAckDateStr = paymentAckDateStr;
	}

	public Date getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(Date paymentDate) {
		this.paymentDate = paymentDate;
	}

	public String getPaymentDateStr() {
		return paymentDateStr;
	}

	public void setPaymentDateStr(String paymentDateStr) {
		this.paymentDateStr = paymentDateStr;
	}

	public Date getPaymentInitiateDate() {
		return paymentInitiateDate;
	}

	public void setPaymentInitiateDate(Date paymentInitiateDate) {
		this.paymentInitiateDate = paymentInitiateDate;
	}

	public String getPaymentInitiateDateStr() {
		return paymentInitiateDateStr;
	}

	public void setPaymentInitiateDateStr(String paymentInitiateDateStr) {
		this.paymentInitiateDateStr = paymentInitiateDateStr;
	}

	public Long getSchCode() {
		return schCode;
	}

	public void setSchCode(Long schCode) {
		this.schCode = schCode;
	}

	public String getShgGroupCode() {
		return shgGroupCode;
	}

	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}

	public Long getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}

	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public LocationBean getLocation() {
		return location;
	}

	public void setLocation(LocationBean location) {
		this.location = location;
	}

	public Long getSubDepartmentId() {
		return subDepartmentId;
	}

	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
	}

	public Long getIndex() {
		return index;
	}

	public void setIndex(Long index) {
		this.index = index;
	}

	public SchoolMasterBean getSchoolMasterBean() {
		return schoolMasterBean;
	}

	public void setSchoolMasterBean(SchoolMasterBean schoolMasterBean) {
		this.schoolMasterBean = schoolMasterBean;
	}

	public SubDepartmentBean getSubDepartmentBean() {
		return subDepartmentBean;
	}

	public void setSubDepartmentBean(SubDepartmentBean subDepartmentBean) {
		this.subDepartmentBean = subDepartmentBean;
	}

	public SrlmShgBean getBucketSrlnShgBean() {
		return bucketSrlnShgBean;
	}

	public void setBucketSrlnShgBean(SrlmShgBean bucketSrlnShgBean) {
		this.bucketSrlnShgBean = bucketSrlnShgBean;
	}

	public SulmShgBean getBucketSulnShgBean() {
		return bucketSulnShgBean;
	}

	public void setBucketSulnShgBean(SulmShgBean bucketSulnShgBean) {
		this.bucketSulnShgBean = bucketSulnShgBean;
	}

	public ProfileBean getDeliveredByProfileBean() {
		return deliveredByProfileBean;
	}

	public void setDeliveredByProfileBean(ProfileBean deliveredByProfileBean) {
		this.deliveredByProfileBean = deliveredByProfileBean;
	}

	public ProfileBean getCreatedByProfileBean() {
		return createdByProfileBean;
	}

	public void setCreatedByProfileBean(ProfileBean createdByProfileBean) {
		this.createdByProfileBean = createdByProfileBean;
	}

	public List<SchoolOrderClassDetailBean> getSchoolOrderClassDetailBean() {
		return schoolOrderClassDetailBean;
	}

	public void setSchoolOrderClassDetailBean(List<SchoolOrderClassDetailBean> schoolOrderClassDetailBean) {
		this.schoolOrderClassDetailBean = schoolOrderClassDetailBean;
	}

	public List<SchoolOrderSizeDetailBean> getSchoolOrderSizeDetailBean() {
		return SchoolOrderSizeDetailBean;
	}

	public void setSchoolOrderSizeDetailBean(List<SchoolOrderSizeDetailBean> schoolOrderSizeDetailBean) {
		SchoolOrderSizeDetailBean = schoolOrderSizeDetailBean;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Long getIsUrban() {
		return isUrban;
	}

	public void setIsUrban(Long isUrban) {
		this.isUrban = isUrban;
	}

	public String getSchoolName() {
		return schoolName;
	}

	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}

	public String getShgName() {
		return shgName;
	}

	public void setShgName(String shgName) {
		this.shgName = shgName;
	}

	public String getCreatedByName() {
		return createdByName;
	}

	public void setCreatedByName(String createdByName) {
		this.createdByName = createdByName;
	}

	public String getCreatedByMobileno() {
		return createdByMobileno;
	}

	public void setCreatedByMobileno(String createdByMobileno) {
		this.createdByMobileno = createdByMobileno;
	}

	public Long getRejectedQty() {
		return rejectedQty;
	}

	public void setRejectedQty(Long rejectedQty) {
		this.rejectedQty = rejectedQty;
	}

	public Date getfPaymentInitiateDate() {
		return fPaymentInitiateDate;
	}

	public void setfPaymentInitiateDate(Date fPaymentInitiateDate) {
		this.fPaymentInitiateDate = fPaymentInitiateDate;
	}

	public Date getfPaymentDate() {
		return fPaymentDate;
	}

	public void setfPaymentDate(Date fPaymentDate) {
		this.fPaymentDate = fPaymentDate;
	}

	public Date getfPaymentAckDate() {
		return fPaymentAckDate;
	}

	public void setfPaymentAckDate(Date fPaymentAckDate) {
		this.fPaymentAckDate = fPaymentAckDate;
	}

	public String getDeliveredByName() {
		return deliveredByName;
	}

	public void setDeliveredByName(String deliveredByName) {
		this.deliveredByName = deliveredByName;
	}

	public String getDeliveredByMobile() {
		return deliveredByMobile;
	}

	public void setDeliveredByMobile(String deliveredByMobile) {
		this.deliveredByMobile = deliveredByMobile;
	}

	public String getOrderStatusStr() {
		return orderStatusStr;
	}

	public void setOrderStatusStr(String orderStatusStr) {
		this.orderStatusStr = orderStatusStr;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public Long getTotalOrderQty() {
		return totalOrderQty;
	}

	public void setTotalOrderQty(Long totalOrderQty) {
		this.totalOrderQty = totalOrderQty;
	}

	public String getIsPermissionToMarkAsDelivered() {
		return isPermissionToMarkAsDelivered;
	}

	public void setIsPermissionToMarkAsDelivered(String isPermissionToMarkAsDelivered) {
		this.isPermissionToMarkAsDelivered = isPermissionToMarkAsDelivered;
	}

	public String getfPaymentInitiateDateStr() {
		return fPaymentInitiateDateStr;
	}

	public void setfPaymentInitiateDateStr(String fPaymentInitiateDateStr) {
		this.fPaymentInitiateDateStr = fPaymentInitiateDateStr;
	}

	public String getfPaymentAckDateStr() {
		return fPaymentAckDateStr;
	}

	public void setfPaymentAckDateStr(String fPaymentAckDateStr) {
		this.fPaymentAckDateStr = fPaymentAckDateStr;
	}

	public String getfPaymentDateStr() {
		return fPaymentDateStr;
	}

	public void setfPaymentDateStr(String fPaymentDateStr) {
		this.fPaymentDateStr = fPaymentDateStr;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public BigDecimal getInitialReleaseAmount() {
		return initialReleaseAmount;
	}

	public void setInitialReleaseAmount(BigDecimal initialReleaseAmount) {
		this.initialReleaseAmount = initialReleaseAmount;
	}

	public BigDecimal getFinalReleaseAmount() {
		return finalReleaseAmount;
	}

	public void setFinalReleaseAmount(BigDecimal finalReleaseAmount) {
		this.finalReleaseAmount = finalReleaseAmount;
	}

	public Long getFileId() {
		return fileId;
	}

	public void setFileId(Long fileId) {
		this.fileId = fileId;
	}

	public WCDShgBean getBucketWCDShgBean() {
		return bucketWCDShgBean;
	}

	public void setBucketWCDShgBean(WCDShgBean bucketWCDShgBean) {
		this.bucketWCDShgBean = bucketWCDShgBean;
	}

	public String getIsPermissionToGenerateFile() {
		return isPermissionToGenerateFile;
	}

	public void setIsPermissionToGenerateFile(String isPermissionToGenerateFile) {
		this.isPermissionToGenerateFile = isPermissionToGenerateFile;
	}

	public Long getUniformColorCode() {
		return uniformColorCode;
	}

	public void setUniformColorCode(Long uniformColorCode) {
		this.uniformColorCode = uniformColorCode;
	}

	public String getBoysColorDescription() {
		return boysColorDescription;
	}

	public void setBoysColorDescription(String boysColorDescription) {
		this.boysColorDescription = boysColorDescription;
	}

	public String getGirlsColorDescription() {
		return girlsColorDescription;
	}

	public void setGirlsColorDescription(String girlsColorDescription) {
		this.girlsColorDescription = girlsColorDescription;
	}

	public BigDecimal getTotalOrderAmount() {
		return totalOrderAmount;
	}

	public void setTotalOrderAmount(BigDecimal totalOrderAmount) {
		this.totalOrderAmount = totalOrderAmount;
	}

	public Long getAdvPmtSmsSent() {
		return advPmtSmsSent;
	}

	public void setAdvPmtSmsSent(Long advPmtSmsSent) {
		this.advPmtSmsSent = advPmtSmsSent;
	}

	public Integer getFailCounter() {
		return failCounter;
	}

	public void setFailCounter(Integer failCounter) {
		this.failCounter = failCounter;
	}

	public String getFileError() {
		return fileError;
	}

	public void setFileError(String fileError) {
		this.fileError = fileError;
	}

	public BigDecimal getAdvancePaymentPer() {
		return advancePaymentPer;
	}

	public void setAdvancePaymentPer(BigDecimal advancePaymentPer) {
		this.advancePaymentPer = advancePaymentPer;
	}

	public BigDecimal getIntermediatePaymentPer() {
		return intermediatePaymentPer;
	}

	public void setIntermediatePaymentPer(BigDecimal intermediatePaymentPer) {
		this.intermediatePaymentPer = intermediatePaymentPer;
	}

	public Date getIntermediatePaymentInitiateDate() {
		return intermediatePaymentInitiateDate;
	}

	public void setIntermediatePaymentInitiateDate(Date intermediatePaymentInitiateDate) {
		this.intermediatePaymentInitiateDate = intermediatePaymentInitiateDate;
	}

	public Date getIntermediatePaymentDate() {
		return intermediatePaymentDate;
	}

	public void setIntermediatePaymentDate(Date intermediatePaymentDate) {
		this.intermediatePaymentDate = intermediatePaymentDate;
	}

	public Date getIntermediatePaymentAckDate() {
		return intermediatePaymentAckDate;
	}

	public void setIntermediatePaymentAckDate(Date intermediatePaymentAckDate) {
		this.intermediatePaymentAckDate = intermediatePaymentAckDate;
	}

	public BigDecimal getIntermediateReleaseAmount() {
		return intermediateReleaseAmount;
	}

	public void setIntermediateReleaseAmount(BigDecimal intermediateReleaseAmount) {
		this.intermediateReleaseAmount = intermediateReleaseAmount;
	}

	public Long getAdvPmtAppByUserId() {
		return advPmtAppByUserId;
	}

	public void setAdvPmtAppByUserId(Long advPmtAppByUserId) {
		this.advPmtAppByUserId = advPmtAppByUserId;
	}

	public String getAdvPmtAppByName() {
		return advPmtAppByName;
	}

	public void setAdvPmtAppByName(String advPmtAppByName) {
		this.advPmtAppByName = advPmtAppByName;
	}

	public String getAdvPmtAppByMobileNo() {
		return advPmtAppByMobileNo;
	}

	public void setAdvPmtAppByMobileNo(String advPmtAppByMobileNo) {
		this.advPmtAppByMobileNo = advPmtAppByMobileNo;
	}

	public Long getPmtOrdIssByUserId() {
		return pmtOrdIssByUserId;
	}

	public void setPmtOrdIssByUserId(Long pmtOrdIssByUserId) {
		this.pmtOrdIssByUserId = pmtOrdIssByUserId;
	}

	public String getPmtOrdIssByName() {
		return pmtOrdIssByName;
	}

	public void setPmtOrdIssByName(String pmtOrdIssByName) {
		this.pmtOrdIssByName = pmtOrdIssByName;
	}

	public String getPmtOrdIssByMobileNo() {
		return pmtOrdIssByMobileNo;
	}

	public void setPmtOrdIssByMobileNo(String pmtOrdIssByMobileNo) {
		this.pmtOrdIssByMobileNo = pmtOrdIssByMobileNo;
	}

	public Long getIntermediatePaymentStatus() {
		return intermediatePaymentStatus;
	}

	public void setIntermediatePaymentStatus(Long intermediatePaymentStatus) {
		this.intermediatePaymentStatus = intermediatePaymentStatus;
	}

	public Long getIntrPmtAppByUserId() {
		return intrPmtAppByUserId;
	}

	public void setIntrPmtAppByUserId(Long intrPmtAppByUserId) {
		this.intrPmtAppByUserId = intrPmtAppByUserId;
	}

	public String getIntrPmtAppByName() {
		return intrPmtAppByName;
	}

	public void setIntrPmtAppByName(String intrPmtAppByName) {
		this.intrPmtAppByName = intrPmtAppByName;
	}

	public String getIntrPmtAppByMobile() {
		return intrPmtAppByMobile;
	}

	public void setIntrPmtAppByMobile(String intrPmtAppByMobile) {
		this.intrPmtAppByMobile = intrPmtAppByMobile;
	}

	public Long getIntrPmtOrdIssByUserid() {
		return intrPmtOrdIssByUserid;
	}

	public void setIntrPmtOrdIssByUserid(Long intrPmtOrdIssByUserid) {
		this.intrPmtOrdIssByUserid = intrPmtOrdIssByUserid;
	}

	public String getIntrPmtOrdIssByName() {
		return intrPmtOrdIssByName;
	}

	public void setIntrPmtOrdIssByName(String intrPmtOrdIssByName) {
		this.intrPmtOrdIssByName = intrPmtOrdIssByName;
	}

	public String getIntrPmtOrdIssByMobile() {
		return intrPmtOrdIssByMobile;
	}

	public void setIntrPmtOrdIssByMobile(String intrPmtOrdIssByMobile) {
		this.intrPmtOrdIssByMobile = intrPmtOrdIssByMobile;
	}

	public Long getFinalPmtAppByUserId() {
		return finalPmtAppByUserId;
	}

	public void setFinalPmtAppByUserId(Long finalPmtAppByUserId) {
		this.finalPmtAppByUserId = finalPmtAppByUserId;
	}

	public String getFinalPmtAppByName() {
		return finalPmtAppByName;
	}

	public void setFinalPmtAppByName(String finalPmtAppByName) {
		this.finalPmtAppByName = finalPmtAppByName;
	}

	public String getFinalPmtAppByMobile() {
		return finalPmtAppByMobile;
	}

	public void setFinalPmtAppByMobile(String finalPmtAppByMobile) {
		this.finalPmtAppByMobile = finalPmtAppByMobile;
	}

	public Long getFinalPmtOrdIssByUserId() {
		return finalPmtOrdIssByUserId;
	}

	public void setFinalPmtOrdIssByUserId(Long finalPmtOrdIssByUserId) {
		this.finalPmtOrdIssByUserId = finalPmtOrdIssByUserId;
	}

	public String getFinalPmtOrdIssByName() {
		return finalPmtOrdIssByName;
	}

	public void setFinalPmtOrdIssByName(String finalPmtOrdIssByName) {
		this.finalPmtOrdIssByName = finalPmtOrdIssByName;
	}

	public String getFinalPmtOrdIssByMobile() {
		return finalPmtOrdIssByMobile;
	}

	public void setFinalPmtOrdIssByMobile(String finalPmtOrdIssByMobile) {
		this.finalPmtOrdIssByMobile = finalPmtOrdIssByMobile;
	}

	public String getIntermediatePaymentInitiateDateStr() {
		return intermediatePaymentInitiateDateStr;
	}

	public void setIntermediatePaymentInitiateDateStr(String intermediatePaymentInitiateDateStr) {
		this.intermediatePaymentInitiateDateStr = intermediatePaymentInitiateDateStr;
	}

	public String getIntermediatePaymentAckDateStr() {
		return intermediatePaymentAckDateStr;
	}

	public void setIntermediatePaymentAckDateStr(String intermediatePaymentAckDateStr) {
		this.intermediatePaymentAckDateStr = intermediatePaymentAckDateStr;
	}

	public String getIntermediatePaymentStatusStr() {
		return intermediatePaymentStatusStr;
	}

	public void setIntermediatePaymentStatusStr(String intermediatePaymentStatusStr) {
		this.intermediatePaymentStatusStr = intermediatePaymentStatusStr;
	}

	public String getIntermediatePaymentDateStr() {
		return intermediatePaymentDateStr;
	}

	public void setIntermediatePaymentDateStr(String intermediatePaymentDateStr) {
		this.intermediatePaymentDateStr = intermediatePaymentDateStr;
	}

	public String getIsPermissionToRetryFailedPayment() {
		return isPermissionToRetryFailedPayment;
	}

	public void setIsPermissionToRetryFailedPayment(String isPermissionToRetryFailedPayment) {
		this.isPermissionToRetryFailedPayment = isPermissionToRetryFailedPayment;
	}

	public String getIsSRLM() {
		return isSRLM;
	}

	public void setIsSRLM(String isSRLM) {
		this.isSRLM = isSRLM;
	}

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}

	public SchoolSessionMasterConfigBean getSchoolSessionMasterConfigBean() {
		return schoolSessionMasterConfigBean;
	}

	public void setSchoolSessionMasterConfigBean(SchoolSessionMasterConfigBean schoolSessionMasterConfigBean) {
		this.schoolSessionMasterConfigBean = schoolSessionMasterConfigBean;
	}

	public String getSessionName() {
		return sessionName;
	}

	public void setSessionName(String sessionName) {
		this.sessionName = sessionName;
	}

	public Long getReadyToDeliveredBy() {
		return readyToDeliveredBy;
	}

	public void setReadyToDeliveredBy(Long readyToDeliveredBy) {
		this.readyToDeliveredBy = readyToDeliveredBy;
	}

	public String getReadyToDeliveredByName() {
		return readyToDeliveredByName;
	}

	public void setReadyToDeliveredByName(String readyToDeliveredByName) {
		this.readyToDeliveredByName = readyToDeliveredByName;
	}

	public String getReadyToDeliveredByMobile() {
		return readyToDeliveredByMobile;
	}

	public void setReadyToDeliveredByMobile(String readyToDeliveredByMobile) {
		this.readyToDeliveredByMobile = readyToDeliveredByMobile;
	}

	public Long getReadyToDeliveredQty() {
		return readyToDeliveredQty;
	}

	public void setReadyToDeliveredQty(Long readyToDeliveredQty) {
		this.readyToDeliveredQty = readyToDeliveredQty;
	}

	public Long getReadyToRejectedQty() {
		return readyToRejectedQty;
	}

	public void setReadyToRejectedQty(Long readyToRejectedQty) {
		this.readyToRejectedQty = readyToRejectedQty;
	}

	public String getReadyToDeliveryDate() {
		return readyToDeliveryDate;
	}

	public void setReadyToDeliveryDate(String readyToDeliveryDate) {
		this.readyToDeliveryDate = readyToDeliveryDate;
	}

	public Long getStitchedQty() {
		return stitchedQty;
	}

	public void setStitchedQty(Long stitchedQty) {
		this.stitchedQty = stitchedQty;
	}

	public String getPayVendorId() {
		return payVendorId;
	}

	public void setPayVendorId(String payVendorId) {
		this.payVendorId = payVendorId;
	}

	 

}
