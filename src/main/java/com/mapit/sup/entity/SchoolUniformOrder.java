/*
 * package com.mapit.sup.entity;
 * 
 * import java.io.Serializable; import java.math.BigDecimal; import
 * java.util.Date;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table; import
 * javax.persistence.Temporal; import jakarta.persistence.TemporalType;
 * 
 * 
 *//**
	 * The persistent class for the tbl_school_uniform_order database table.
	 * 
	 *//*
		 * @Entity
		 * 
		 * @Table(name="tbl_school_uniform_order") public class SchoolUniformOrder
		 * extends Auditable implements Serializable { private static final long
		 * serialVersionUID = 1L;
		 * 
		 * @Id
		 * 
		 * @GeneratedValue(strategy=GenerationType.AUTO) private Long id;
		 * 
		 * 
		 * @Column(name="order_date") private Date orderDate;
		 * 
		 * @Column(name="order_id") private String orderId;
		 * 
		 * @Column(name="order_status") private Long orderStatus;
		 * 
		 * @Column(name="sch_code") private Long schCode;
		 * 
		 * @Column(name="school_name") private String schoolName;
		 * 
		 * @Column(name="shg_group_code") private String shgGroupCode;
		 * 
		 * @Column(name="shg_name") private String shgName;
		 * 
		 * @Column(name="mobile_no") private String mobileNo;
		 * 
		 * @Column(name = "sub_department_id") private Long subDepartmentId;
		 * 
		 * 
		 * @Column(name="is_urban") private Long isUrban;
		 * 
		 * @Column(name="boy_student_count") private Long boyStudentCount;
		 * 
		 * @Column(name="created_by") private String createdBy;
		 * 
		 * @Column(name="created_by_userid") private Long CreatedByUserId;
		 * 
		 * @Column(name="user_id") private Long userId;
		 * 
		 * @Column(name="created_by_name") private String createdByName;
		 * 
		 * @Column(name="created_by_mobileno") private String createdByMobileno;
		 * 
		 * @Temporal(TemporalType.DATE)
		 * 
		 * @Column(name="dispatch_date") private Date dispatchDate;
		 * 
		 * @Column(name="girl_student_count") private Long girlStudentCount;
		 * 
		 * @Column(name="modified_by") private String modifiedBy;
		 * 
		 * 
		 * @Column(name="modified_date") private Date modifiedDate;
		 * 
		 * @Column(name="initial_release_amount") private BigDecimal
		 * initialReleaseAmount;
		 * 
		 * @Column(name="final_release_amount") private BigDecimal finalReleaseAmount;
		 * 
		 * @Column(name="paid_amount") private BigDecimal paidAmount;
		 * 
		 * @Column(name="file_id") private Long fileId;
		 * 
		 * @Column(name="payment_ack_date") private Date paymentAckDate;
		 * 
		 * @Column(name="payment_date") private Date paymentDate;
		 * 
		 * @Column(name="payment_initiate_date") private Date paymentInitiateDate;
		 * 
		 * @Column(name="f_payment_initiate_date") private Date fPaymentInitiateDate;
		 * 
		 * @Column(name="f_payment_date") private Date fPaymentDate;
		 * 
		 * @Column(name="f_payment_ack_date") private Date fPaymentAckDate;
		 * 
		 * 
		 * @Column(name = "demography_id") private Long demographyId ;
		 * 
		 * @Column(name = "state_demography_id") private Long stateDemographyId ;
		 * 
		 * @Column(name = "district_demography_id") private Long districtDemographyId ;
		 * 
		 * @Column(name = "block_demography_id") private Long blockDemographyId ;
		 * 
		 * @Column(name = "localbody_demography_id") private Long localbodyDemographyId
		 * ;
		 * 
		 * @Column(name = "educationblock_demography_id") private Long
		 * educationblockDemographyId;
		 * 
		 * @Column(name="total_count") private Long totalCount;
		 * 
		 * @Column(name="total_order_qty") private Long totalOrderQty;
		 * 
		 * @Column(name="unit_price") private BigDecimal unitPrice;
		 * 
		 * @Column(name="created_date") private Date createdDate;
		 * 
		 * @Column(name="delivered_by") private Long deliveredBy;
		 * 
		 * @Column(name="delivered_by_name") private String deliveredByName;
		 * 
		 * @Column(name="delivered_by_mobile") private String deliveredByMobile;
		 * 
		 * @Column(name="delivered_qty") private Long deliveredQty;
		 * 
		 * @Column(name="rejected_qty") private Long rejectedQty;
		 * 
		 * 
		 * @Column(name="delivery_date") private Date deliveryDate;
		 * 
		 * @Column(name="stitched_qty") private Long stitchedQty ;
		 * 
		 * @Column(name="ready_to_delivered_by") private Long readyToDeliveredBy;
		 * 
		 * @Column(name="ready_to_delivered_by_name") private String
		 * readyToDeliveredByName;
		 * 
		 * @Column(name="ready_to_delivered_by_mobile") private String
		 * readyToDeliveredByMobile;
		 * 
		 * @Column(name="ready_to_delivered_qty") private Long readyToDeliveredQty;
		 * 
		 * @Column(name="ready_to_rejected_qty") private Long readyToRejectedQty;
		 * 
		 * 
		 * @Column(name="ready_to_delivery_date") private Date readyToDeliveryDate;
		 * 
		 * @Column(name="adv_pmt_sms_sent") private Long advPmtSmsSent;
		 * 
		 * @Column(name="fail_counter") private Integer failCounter;
		 * 
		 * @Column(name="file_error") private String fileError;
		 * 
		 * @Column(name="advance_payment_per") private BigDecimal advancePaymentPer;
		 * 
		 * @Column(name="intermediate_payment_per") private BigDecimal
		 * intermediatePaymentPer;
		 * 
		 * @Column(name="intermediate_payment_initiate_date") private Date
		 * intermediatePaymentInitiateDate;
		 * 
		 * @Column(name="intermediate_payment_date") private Date
		 * intermediatePaymentDate;
		 * 
		 * @Column(name="intermediate_payment_ack_date") private Date
		 * intermediatePaymentAckDate;
		 * 
		 * @Column(name="intermediate_release_amount") private BigDecimal
		 * intermediateReleaseAmount;
		 * 
		 * @Column(name="adv_pmt_app_by_userid") private Long advPmtAppByUserId;
		 * 
		 * @Column(name="adv_pmt_app_by_name") private String advPmtAppByName;
		 * 
		 * @Column(name="adv_pmt_app_by_mobileno") private String advPmtAppByMobileNo;
		 * 
		 * @Column(name="pmt_ord_iss_by_userid") private Long pmtOrdIssByUserId;
		 * 
		 * @Column(name="pmt_ord_iss_by_name") private String pmtOrdIssByName;
		 * 
		 * @Column(name="pmt_ord_iss_by_mobileno") private String pmtOrdIssByMobileNo;
		 * 
		 * @Column(name="intermediate_payment_status") private Long
		 * intermediatePaymentStatus;
		 * 
		 * @Column(name="intr_pmt_app_by_userid") private Long intrPmtAppByUserId;
		 * 
		 * @Column(name="intr_pmt_app_by_name") private String intrPmtAppByName;
		 * 
		 * @Column(name="intr_pmt_app_by_mobile") private String intrPmtAppByMobile;
		 * 
		 * @Column(name="intr_pmt_ord_iss_by_userid") private Long
		 * intrPmtOrdIssByUserid;
		 * 
		 * @Column(name="intr_pmt_ord_iss_by_name") private String intrPmtOrdIssByName;
		 * 
		 * @Column(name="intr_pmt_ord_iss_by_mobile") private String
		 * intrPmtOrdIssByMobile;
		 * 
		 * @Column(name="final_pmt_app_by_userid") private Long finalPmtAppByUserId;
		 * 
		 * @Column(name="final_pmt_app_by_name") private String finalPmtAppByName;
		 * 
		 * @Column(name="final_pmt_app_by_mobile") private String finalPmtAppByMobile;
		 * 
		 * @Column(name="final_pmt_ord_iss_by_userid") private Long
		 * finalPmtOrdIssByUserId;
		 * 
		 * @Column(name="final_pmt_ord_iss_by_name") private String
		 * finalPmtOrdIssByName;
		 * 
		 * @Column(name="final_pmt_ord_iss_by_mobile") private String
		 * finalPmtOrdIssByMobile;
		 * 
		 * @Column(name="payment_process_flag") private String paymentProcessFlag;
		 * 
		 * @Column(name = "max_order_limit") private BigDecimal maxOrderLimit;
		 * 
		 * @Column(name = "min_order_limit") private BigDecimal minOrderLimit;
		 * 
		 * @Column(name = "session_id") private Long sessionId;
		 * 
		 * @Column(name = "delivered_update_id") private Long deliveredUpdateId;
		 * 
		 * @Column(name="pay_vendor_id") private String payVendorId;
		 * 
		 * public SchoolUniformOrder() { }
		 * 
		 * public Long getId() { return this.id; }
		 * 
		 * public void setId(Long id) { this.id = id; }
		 * 
		 * public Long getBoyStudentCount() { return this.boyStudentCount; }
		 * 
		 * public void setBoyStudentCount(Long boyStudentCount) { this.boyStudentCount =
		 * boyStudentCount; }
		 * 
		 * public String getCreatedBy() { return this.createdBy; }
		 * 
		 * public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
		 * 
		 * public Date getCreatedDate() { return this.createdDate; }
		 * 
		 * public void setCreatedDate(Date createdDate) { this.createdDate =
		 * createdDate; }
		 * 
		 * public Long getDeliveredBy() { return this.deliveredBy; }
		 * 
		 * public void setDeliveredBy(Long deliveredBy) { this.deliveredBy =
		 * deliveredBy; }
		 * 
		 * public Long getDeliveredQty() { return this.deliveredQty; }
		 * 
		 * public void setDeliveredQty(Long deliveredQty) { this.deliveredQty =
		 * deliveredQty; }
		 * 
		 * public Date getDeliveryDate() { return this.deliveryDate; }
		 * 
		 * public void setDeliveryDate(Date deliveryDate) { this.deliveryDate =
		 * deliveryDate; }
		 * 
		 * public Date getDispatchDate() { return this.dispatchDate; }
		 * 
		 * public void setDispatchDate(Date dispatchDate) { this.dispatchDate =
		 * dispatchDate; }
		 * 
		 * public Long getGirlStudentCount() { return this.girlStudentCount; }
		 * 
		 * public void setGirlStudentCount(Long girlStudentCount) {
		 * this.girlStudentCount = girlStudentCount; }
		 * 
		 * public String getModifiedBy() { return this.modifiedBy; }
		 * 
		 * public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy;
		 * }
		 * 
		 * public Date getModifiedDate() { return this.modifiedDate; }
		 * 
		 * public void setModifiedDate(Date modifiedDate) { this.modifiedDate =
		 * modifiedDate; }
		 * 
		 * public Date getOrderDate() { return this.orderDate; }
		 * 
		 * public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }
		 * 
		 * public String getOrderId() { return this.orderId; }
		 * 
		 * public void setOrderId(String orderId) { this.orderId = orderId; }
		 * 
		 * public Long getOrderStatus() { return this.orderStatus; }
		 * 
		 * public void setOrderStatus(Long orderStatus) { this.orderStatus =
		 * orderStatus; }
		 * 
		 * public BigDecimal getPaidAmount() { return this.paidAmount; }
		 * 
		 * public void setPaidAmount(BigDecimal paidAmount) { this.paidAmount =
		 * paidAmount; }
		 * 
		 * public Date getPaymentAckDate() { return this.paymentAckDate; }
		 * 
		 * public void setPaymentAckDate(Date paymentAckDate) { this.paymentAckDate =
		 * paymentAckDate; }
		 * 
		 * public Date getPaymentDate() { return this.paymentDate; }
		 * 
		 * public void setPaymentDate(Date paymentDate) { this.paymentDate =
		 * paymentDate; }
		 * 
		 * public Date getPaymentInitiateDate() { return this.paymentInitiateDate; }
		 * 
		 * public void setPaymentInitiateDate(Date paymentInitiateDate) {
		 * this.paymentInitiateDate = paymentInitiateDate; }
		 * 
		 * 
		 * public Long getSchCode() { return this.schCode; }
		 * 
		 * public void setSchCode(Long schCode) { this.schCode = schCode; }
		 * 
		 * 
		 * public String getShgGroupCode() { return this.shgGroupCode; }
		 * 
		 * public void setShgGroupCode(String shgGroupCode) { this.shgGroupCode =
		 * shgGroupCode; }
		 * 
		 * public Long getTotalCount() { return this.totalCount; }
		 * 
		 * public void setTotalCount(Long totalCount) { this.totalCount = totalCount; }
		 * 
		 * public BigDecimal getUnitPrice() { return this.unitPrice; }
		 * 
		 * public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice;
		 * }
		 * 
		 * public Long getUserId() { return this.userId; }
		 * 
		 * public void setUserId(Long userId) { this.userId = userId; }
		 * 
		 * public Long getDemographyId() { return demographyId; }
		 * 
		 * public void setDemographyId(Long demographyId) { this.demographyId =
		 * demographyId; }
		 * 
		 * public Long getStateDemographyId() { return stateDemographyId; }
		 * 
		 * public void setStateDemographyId(Long stateDemographyId) {
		 * this.stateDemographyId = stateDemographyId; }
		 * 
		 * public Long getDistrictDemographyId() { return districtDemographyId; }
		 * 
		 * public void setDistrictDemographyId(Long districtDemographyId) {
		 * this.districtDemographyId = districtDemographyId; }
		 * 
		 * public Long getBlockDemographyId() { return blockDemographyId; }
		 * 
		 * public void setBlockDemographyId(Long blockDemographyId) {
		 * this.blockDemographyId = blockDemographyId; }
		 * 
		 * public Long getLocalbodyDemographyId() { return localbodyDemographyId; }
		 * 
		 * public void setLocalbodyDemographyId(Long localbodyDemographyId) {
		 * this.localbodyDemographyId = localbodyDemographyId; }
		 * 
		 * public Long getSubDepartmentId() { return subDepartmentId; }
		 * 
		 * public void setSubDepartmentId(Long subDepartmentId) { this.subDepartmentId =
		 * subDepartmentId; }
		 * 
		 * public Long getIsUrban() { return isUrban; }
		 * 
		 * public void setIsUrban(Long isUrban) { this.isUrban = isUrban; }
		 * 
		 * public Long getCreatedByUserId() { return CreatedByUserId; }
		 * 
		 * public void setCreatedByUserId(Long createdByUserId) { CreatedByUserId =
		 * createdByUserId; }
		 * 
		 * public Long getTotalOrderQty() { return totalOrderQty; }
		 * 
		 * public void setTotalOrderQty(Long totalOrderQty) { this.totalOrderQty =
		 * totalOrderQty; }
		 * 
		 * public String getSchoolName() { return schoolName; }
		 * 
		 * public void setSchoolName(String schoolName) { this.schoolName = schoolName;
		 * }
		 * 
		 * public String getShgName() { return shgName; }
		 * 
		 * public void setShgName(String shgName) { this.shgName = shgName; }
		 * 
		 * public String getCreatedByName() { return createdByName; }
		 * 
		 * public void setCreatedByName(String createdByName) { this.createdByName =
		 * createdByName; }
		 * 
		 * public String getCreatedByMobileno() { return createdByMobileno; }
		 * 
		 * public void setCreatedByMobileno(String createdByMobileno) {
		 * this.createdByMobileno = createdByMobileno; }
		 * 
		 * public Date getfPaymentInitiateDate() { return fPaymentInitiateDate; }
		 * 
		 * public void setfPaymentInitiateDate(Date fPaymentInitiateDate) {
		 * this.fPaymentInitiateDate = fPaymentInitiateDate; }
		 * 
		 * public Date getfPaymentDate() { return fPaymentDate; }
		 * 
		 * public void setfPaymentDate(Date fPaymentDate) { this.fPaymentDate =
		 * fPaymentDate; }
		 * 
		 * public Date getfPaymentAckDate() { return fPaymentAckDate; }
		 * 
		 * public void setfPaymentAckDate(Date fPaymentAckDate) { this.fPaymentAckDate =
		 * fPaymentAckDate; }
		 * 
		 * public String getDeliveredByName() { return deliveredByName; }
		 * 
		 * public void setDeliveredByName(String deliveredByName) { this.deliveredByName
		 * = deliveredByName; }
		 * 
		 * public String getDeliveredByMobile() { return deliveredByMobile; }
		 * 
		 * public void setDeliveredByMobile(String deliveredByMobile) {
		 * this.deliveredByMobile = deliveredByMobile; }
		 * 
		 * public Long getRejectedQty() { return rejectedQty; }
		 * 
		 * public void setRejectedQty(Long rejectedQty) { this.rejectedQty =
		 * rejectedQty; }
		 * 
		 * public String getMobileNo() { return mobileNo; }
		 * 
		 * public void setMobileNo(String mobileNo) { this.mobileNo = mobileNo; }
		 * 
		 * public Long getEducationblockDemographyId() { return
		 * educationblockDemographyId; }
		 * 
		 * public void setEducationblockDemographyId(Long educationblockDemographyId) {
		 * this.educationblockDemographyId = educationblockDemographyId; }
		 * 
		 * public BigDecimal getInitialReleaseAmount() { return initialReleaseAmount; }
		 * 
		 * public void setInitialReleaseAmount(BigDecimal initialReleaseAmount) {
		 * this.initialReleaseAmount = initialReleaseAmount; }
		 * 
		 * public BigDecimal getFinalReleaseAmount() { return finalReleaseAmount; }
		 * 
		 * public void setFinalReleaseAmount(BigDecimal finalReleaseAmount) {
		 * this.finalReleaseAmount = finalReleaseAmount; }
		 * 
		 * public Long getFileId() { return fileId; }
		 * 
		 * public Long getAdvPmtSmsSent() { return advPmtSmsSent; }
		 * 
		 * public void setAdvPmtSmsSent(Long advPmtSmsSent) { this.advPmtSmsSent =
		 * advPmtSmsSent; }
		 * 
		 * public void setFileId(Long fileId) { this.fileId = fileId; }
		 * 
		 * public Integer getFailCounter() { return failCounter; }
		 * 
		 * public void setFailCounter(Integer failCounter) { this.failCounter =
		 * failCounter; }
		 * 
		 * public String getFileError() { return fileError; }
		 * 
		 * public void setFileError(String fileError) { this.fileError = fileError; }
		 * 
		 * public BigDecimal getAdvancePaymentPer() { return advancePaymentPer; }
		 * 
		 * public void setAdvancePaymentPer(BigDecimal advancePaymentPer) {
		 * this.advancePaymentPer = advancePaymentPer; }
		 * 
		 * public BigDecimal getIntermediatePaymentPer() { return
		 * intermediatePaymentPer; }
		 * 
		 * public void setIntermediatePaymentPer(BigDecimal intermediatePaymentPer) {
		 * this.intermediatePaymentPer = intermediatePaymentPer; }
		 * 
		 * public Date getIntermediatePaymentInitiateDate() { return
		 * intermediatePaymentInitiateDate; }
		 * 
		 * public void setIntermediatePaymentInitiateDate(Date
		 * intermediatePaymentInitiateDate) { this.intermediatePaymentInitiateDate =
		 * intermediatePaymentInitiateDate; }
		 * 
		 * public Date getIntermediatePaymentDate() { return intermediatePaymentDate; }
		 * 
		 * public void setIntermediatePaymentDate(Date intermediatePaymentDate) {
		 * this.intermediatePaymentDate = intermediatePaymentDate; }
		 * 
		 * public Date getIntermediatePaymentAckDate() { return
		 * intermediatePaymentAckDate; }
		 * 
		 * public void setIntermediatePaymentAckDate(Date intermediatePaymentAckDate) {
		 * this.intermediatePaymentAckDate = intermediatePaymentAckDate; }
		 * 
		 * public BigDecimal getIntermediateReleaseAmount() { return
		 * intermediateReleaseAmount; }
		 * 
		 * public void setIntermediateReleaseAmount(BigDecimal
		 * intermediateReleaseAmount) { this.intermediateReleaseAmount =
		 * intermediateReleaseAmount; }
		 * 
		 * public Long getAdvPmtAppByUserId() { return advPmtAppByUserId; }
		 * 
		 * public void setAdvPmtAppByUserId(Long advPmtAppByUserId) {
		 * this.advPmtAppByUserId = advPmtAppByUserId; }
		 * 
		 * public String getAdvPmtAppByName() { return advPmtAppByName; }
		 * 
		 * public void setAdvPmtAppByName(String advPmtAppByName) { this.advPmtAppByName
		 * = advPmtAppByName; }
		 * 
		 * public String getAdvPmtAppByMobileNo() { return advPmtAppByMobileNo; }
		 * 
		 * public void setAdvPmtAppByMobileNo(String advPmtAppByMobileNo) {
		 * this.advPmtAppByMobileNo = advPmtAppByMobileNo; }
		 * 
		 * public Long getPmtOrdIssByUserId() { return pmtOrdIssByUserId; }
		 * 
		 * public void setPmtOrdIssByUserId(Long pmtOrdIssByUserId) {
		 * this.pmtOrdIssByUserId = pmtOrdIssByUserId; }
		 * 
		 * public String getPmtOrdIssByName() { return pmtOrdIssByName; }
		 * 
		 * public void setPmtOrdIssByName(String pmtOrdIssByName) { this.pmtOrdIssByName
		 * = pmtOrdIssByName; }
		 * 
		 * public String getPmtOrdIssByMobileNo() { return pmtOrdIssByMobileNo; }
		 * 
		 * public void setPmtOrdIssByMobileNo(String pmtOrdIssByMobileNo) {
		 * this.pmtOrdIssByMobileNo = pmtOrdIssByMobileNo; }
		 * 
		 * public Long getIntermediatePaymentStatus() { return
		 * intermediatePaymentStatus; }
		 * 
		 * public void setIntermediatePaymentStatus(Long intermediatePaymentStatus) {
		 * this.intermediatePaymentStatus = intermediatePaymentStatus; }
		 * 
		 * public Long getIntrPmtAppByUserId() { return intrPmtAppByUserId; }
		 * 
		 * public void setIntrPmtAppByUserId(Long intrPmtAppByUserId) {
		 * this.intrPmtAppByUserId = intrPmtAppByUserId; }
		 * 
		 * public String getIntrPmtAppByName() { return intrPmtAppByName; }
		 * 
		 * public void setIntrPmtAppByName(String intrPmtAppByName) {
		 * this.intrPmtAppByName = intrPmtAppByName; }
		 * 
		 * public String getIntrPmtAppByMobile() { return intrPmtAppByMobile; }
		 * 
		 * public void setIntrPmtAppByMobile(String intrPmtAppByMobile) {
		 * this.intrPmtAppByMobile = intrPmtAppByMobile; }
		 * 
		 * public Long getIntrPmtOrdIssByUserid() { return intrPmtOrdIssByUserid; }
		 * 
		 * public void setIntrPmtOrdIssByUserid(Long intrPmtOrdIssByUserid) {
		 * this.intrPmtOrdIssByUserid = intrPmtOrdIssByUserid; }
		 * 
		 * public String getIntrPmtOrdIssByName() { return intrPmtOrdIssByName; }
		 * 
		 * public void setIntrPmtOrdIssByName(String intrPmtOrdIssByName) {
		 * this.intrPmtOrdIssByName = intrPmtOrdIssByName; }
		 * 
		 * public String getIntrPmtOrdIssByMobile() { return intrPmtOrdIssByMobile; }
		 * 
		 * public void setIntrPmtOrdIssByMobile(String intrPmtOrdIssByMobile) {
		 * this.intrPmtOrdIssByMobile = intrPmtOrdIssByMobile; }
		 * 
		 * public Long getFinalPmtAppByUserId() { return finalPmtAppByUserId; }
		 * 
		 * public void setFinalPmtAppByUserId(Long finalPmtAppByUserId) {
		 * this.finalPmtAppByUserId = finalPmtAppByUserId; }
		 * 
		 * public String getFinalPmtAppByName() { return finalPmtAppByName; }
		 * 
		 * public void setFinalPmtAppByName(String finalPmtAppByName) {
		 * this.finalPmtAppByName = finalPmtAppByName; }
		 * 
		 * public String getFinalPmtAppByMobile() { return finalPmtAppByMobile; }
		 * 
		 * public void setFinalPmtAppByMobile(String finalPmtAppByMobile) {
		 * this.finalPmtAppByMobile = finalPmtAppByMobile; }
		 * 
		 * public Long getFinalPmtOrdIssByUserId() { return finalPmtOrdIssByUserId; }
		 * 
		 * public void setFinalPmtOrdIssByUserId(Long finalPmtOrdIssByUserId) {
		 * this.finalPmtOrdIssByUserId = finalPmtOrdIssByUserId; }
		 * 
		 * public String getFinalPmtOrdIssByName() { return finalPmtOrdIssByName; }
		 * 
		 * public void setFinalPmtOrdIssByName(String finalPmtOrdIssByName) {
		 * this.finalPmtOrdIssByName = finalPmtOrdIssByName; }
		 * 
		 * public String getFinalPmtOrdIssByMobile() { return finalPmtOrdIssByMobile; }
		 * 
		 * public void setFinalPmtOrdIssByMobile(String finalPmtOrdIssByMobile) {
		 * this.finalPmtOrdIssByMobile = finalPmtOrdIssByMobile; }
		 * 
		 * public String getPaymentProcessFlag() { return paymentProcessFlag; }
		 * 
		 * public void setPaymentProcessFlag(String paymentProcessFlag) {
		 * this.paymentProcessFlag = paymentProcessFlag; }
		 * 
		 * public BigDecimal getMaxOrderLimit() { return maxOrderLimit; }
		 * 
		 * public void setMaxOrderLimit(BigDecimal maxOrderLimit) { this.maxOrderLimit =
		 * maxOrderLimit; }
		 * 
		 * public BigDecimal getMinOrderLimit() { return minOrderLimit; }
		 * 
		 * public void setMinOrderLimit(BigDecimal minOrderLimit) { this.minOrderLimit =
		 * minOrderLimit; }
		 * 
		 * public Long getSessionId() { return sessionId; }
		 * 
		 * public void setSessionId(Long sessionId) { this.sessionId = sessionId; }
		 * 
		 * public Long getReadyToDeliveredBy() { return readyToDeliveredBy; }
		 * 
		 * public void setReadyToDeliveredBy(Long readyToDeliveredBy) {
		 * this.readyToDeliveredBy = readyToDeliveredBy; }
		 * 
		 * public String getReadyToDeliveredByName() { return readyToDeliveredByName; }
		 * 
		 * public void setReadyToDeliveredByName(String readyToDeliveredByName) {
		 * this.readyToDeliveredByName = readyToDeliveredByName; }
		 * 
		 * public String getReadyToDeliveredByMobile() { return
		 * readyToDeliveredByMobile; }
		 * 
		 * public void setReadyToDeliveredByMobile(String readyToDeliveredByMobile) {
		 * this.readyToDeliveredByMobile = readyToDeliveredByMobile; }
		 * 
		 * public Long getReadyToDeliveredQty() { return readyToDeliveredQty; }
		 * 
		 * public void setReadyToDeliveredQty(Long readyToDeliveredQty) {
		 * this.readyToDeliveredQty = readyToDeliveredQty; }
		 * 
		 * public Long getReadyToRejectedQty() { return readyToRejectedQty; }
		 * 
		 * public void setReadyToRejectedQty(Long readyToRejectedQty) {
		 * this.readyToRejectedQty = readyToRejectedQty; }
		 * 
		 * public Date getReadyToDeliveryDate() { return readyToDeliveryDate; }
		 * 
		 * public void setReadyToDeliveryDate(Date readyToDeliveryDate) {
		 * this.readyToDeliveryDate = readyToDeliveryDate; }
		 * 
		 * public Long getStitchedQty() { return stitchedQty; }
		 * 
		 * public void setStitchedQty(Long stitchedQty) { this.stitchedQty =
		 * stitchedQty; }
		 * 
		 * public Long getDeliveredUpdateId() { return deliveredUpdateId; }
		 * 
		 * public void setDeliveredUpdateId(Long deliveredUpdateId) {
		 * this.deliveredUpdateId = deliveredUpdateId; }
		 * 
		 * public String getPayVendorId() { return payVendorId; }
		 * 
		 * public void setPayVendorId(String payVendorId) { this.payVendorId =
		 * payVendorId; }
		 * 
		 * }
		 */