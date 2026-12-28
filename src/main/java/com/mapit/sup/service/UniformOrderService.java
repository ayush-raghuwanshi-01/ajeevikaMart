package com.mapit.sup.service;

public interface UniformOrderService {

	/*
	 * public ResponseObject confirmOrder(ResponseObject response,ProfileBean
	 * userProfileBean, BucketSchoolShgMapping myBucket);
	 */

	/*
	 * public int getOrderInformationCounts(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap);
	 */

	/*
	 * public int getOrderCancelCounts(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap);
	 */
	/*
	 * public int getOrderInformationCountssMaker(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap);
	 */

	/*
	 * public int getProjectedAdvancePaymentPFMSCounts(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap);
	 */

	/*
	 * public List<SchoolUniformOrderBean> getOrderInformation(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap);
	 */
	/*
	 * public List<SchoolUniformOrderBean> getOrderCancel(Pageable pageable,
	 * ProfileBean userProfileBean, Map<String, String> requestMap);
	 */

	/*
	 * public List<SchoolUniformOrderBean> getOrderInformationnMaker(Pageable
	 * pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	 */
	//projected advance payment
	/*
	 * public List<ProjectedAdvancePaymentBean>
	 * getOrderInformationProjected(Pageable pageable, ProfileBean userProfileBean,
	 * Map<String, String> requestMap);
	 */

	// Uniform order Details Start

	/*
	 * public ResponseBean updateUniformOrder(Map<String, String> requestMap,
	 * ProfileBean userProfileBean); public ResponseBean
	 * partialUpdateUniformOrderMShiksha(Map<String, String> requestMap);
	 * 
	 * public ResponseBean updateUniformOrderReadyToDeliveredCounts(Map<String,
	 * String> requestMap, ProfileBean userProfileBean);
	 */

	/*
	 * public SchoolUniformOrderBean fetchOrderDetailsById(ProfileBean
	 * userProfileBean,String orderId);
	 */
	/*
	 * public List<SchoolOrderClassDetailBean>
	 * fetchSchoolOrderClassDetailBeanListByIdOrderId(String orderId); public
	 * List<SchoolOrderSizeDetailBean>
	 * fetchSchoolOrderSizeDetailBeanListByOrderId(String orderId);
	 */

	/*
	 * public List<SchoolUniformOrderBean> findOrdersByMobile(String mobile);
	 */
	/*
	 * public int getPaymentFileInformationCounts(Pageable pageable, ProfileBean
	 * userProfileBean,Map<String, String> requestMap);
	 */	
	/*
	 * public List<SBIFileMasterBean> getPaymentFileInformation(Pageable pageable,
	 * ProfileBean userProfileBean,Map<String, String> requestMap);
	 */
	/*
	 * public int getPaymentFileDetailCounts(Pageable pageable, ProfileBean
	 * userProfileBean,Map<String, String> requestMap);
	 */	
	/*
	 * public List<SbiFileDetailBean> getPaymentFileDetail(Pageable pageable,
	 * ProfileBean userProfileBean,Map<String, String> requestMap);
	 */
	/*
	 * public PaymentFileDeatailJson getPaymentFileDetailByFileId( ProfileBean
	 * userProfileBean,Long fileId);
	 */
	/*
	 * public PaymentFileDeatailJson getPFMSPaymentFileDetailByFileId( ProfileBean
	 * userProfileBean,Long fileId);
	 */
	/* List<SchoolUniformOrderBean> orderInitialPaymentNotification(); */

	/*
	 * List<SchoolUniformOrderBean> fetchOrdersBySchoolCode(Long schCode, Long
	 * sessionId);
	 */

	/*
	 * public int getPaymentFiledetailsByIdCounts(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap, Long fileId);
	 */

	/*
	 * public List<SbiFileDetailBean> getPaymentFiledetailsByIdList(Pageable
	 * pageable, ProfileBean userProfileBean,Map<String, String> requestMap,Long
	 * fileId); List<SbiFileDetailBean> getFileDetailsByOrderId(String orderId);
	 */
	/*
	 * String retryFailedPayment(Map<String,String> requestMap, ProfileBean
	 * userProfileBean);
	 */

	/*
	 * public List<PartialOrderDeliveryBean>
	 * fetchPartialDeliveryDataByOrderId(String orderId);
	 */
	/*
	 * public List<PartialOrderReadyToDeliveryBean>
	 * fetchPartialReadyToDeliveryDataByOrderId(String orderId);
	 */

	/*
	 * List<String> getOrderIdForDescription(ProfileBean userProfileBean, String
	 * query);
	 */

		/*
		 * public String addOrderDescription(OrderDescriptionBean
		 * orderDescriptionBean,ProfileBean userProfileBean);
		 */

	/* public OrderDescriptionBean fetchOrderDescriptionDetailsById(String id); */

	/*
	 * public String uniformDeliveryStatus(String orderId, MultipartFile file,
	 * ProfileBean userProfileBean);
	 */

	/* public String downloadDeliveredFile(String orderId); */

	/*
	 * public ResponseObject confirmOrderDraft(ResponseObject response, ProfileBean
	 * userProfileBean, BucketSchoolShgMapping myBucket);
	 */
	/*
	 * public SchoolUniformOrderBean fetchOrderDetailsDraftById(ProfileBean
	 * userProfileBean, String orderId);
	 */

	/*
	 * public List<SchoolOrderClassDetailBean>
	 * fetchSchoolOrderClassDetailDraftBeanListByIdOrderId(String orderId);
	 * 
	 * public List<SchoolOrderSizeDetailBean>
	 * fetchSchoolOrderSizeDetailDraftBeanListByOrderId(String orderId);
	 */

	/*
	 * public int getOrderDraftInformationCounts(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap);
	 * 
	 * public List<SchoolUniformOrderBean> getOrderDraftInformation(Pageable
	 * pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	 */

	/*
	 * public ResponseObject draftOrderApprove(ProfileBean userProfileBean, String
	 * fileId, String decision, String remark, MultipartFile file, Date date);
	 */
	/*
	 * public ResponseObject initiateOrderApprove(ProfileBean userProfileBean,
	 * String[] orderIdArr);
	 */

	/*
	 * public int getDraftOrderFileInformationCounts(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap);
	 */

	/*
	 * public List<InitiateDraftOrderFileBean> getDraftOrderFileInformation(Pageable
	 * pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	 */

	/*
	 * public List<SchoolUniformOrderBean>
	 * getInitiateOrderDraftInformation(ProfileBean userProfileBean, Map<String,
	 * String> requestMap);
	 */

	/*
	 * public List<PartialOrderDeliveryBeanMShiksha>
	 * getUniformClassWiseMShiksha(Long schCode, String orderId, Long sessionId);
	 * 
	 * public List<PartialOrderDeliveryBeanMShiksha>
	 * getUniformClassWiseMShikshaDistibution(Long schCode,Long sessionId);
	 * 
	 * public ResponseBean updateUniformDeliveryByBrc(Map<String, String>
	 * requestMap, ProfileBean userProfileBean);
	 */
	//public ResponseBean updateUniformDeliveryByBrc(Map<String, String> requestMap);

	//public ResponseBean getUniformClassWiseMShiksha(Map<String, String> requestMap);


}
