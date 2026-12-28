
package com.mapit.sup.service.impl;

import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

import com.mapit.sup.entity.UniformOrderCancellationData;
import com.mapit.sup.repository.DemographyRepository;
import com.mapit.sup.repository.UniformOrderCancellationDataRepository;
import com.mapit.sup.repository.UniformOrderCancelledDataStatusRepository;
import com.mapit.sup.service.UniformOrderCancellationDataService;

@Service
public class UniformOrderCancellationDataServiceImpl implements UniformOrderCancellationDataService {

	public static final Logger logger = LoggerFactory.getLogger(OrderDeleteDetailsServiceImpl.class);

	private User user;

	@Autowired
	private UniformOrderCancellationDataRepository uniformOrderCancellationDataRepository;

	/*
	 * @Autowired private SchoolUniformOrderRepository schoolUniformOrderRepository;
	 * 
	 * @Autowired private SchoolOrderClassDetailRepository
	 * schoolOrderClassDetailRepository;
	 * 
	 * @Autowired private SchoolSessionDetailConfigRepository
	 * schoolSessionDetailConfigRepository;
	 * 
	 * @Autowired private SchoolClassDetailsRepository schoolClassDetailsRepository;
	 */

	@Autowired
	UniformOrderCancelledDataStatusRepository uniformOrderCancelledDataStatusRepository;

	@Autowired
	DemographyRepository demographyRepository;

	@Override
	public Map<Long, String> save(List<UniformOrderCancellationData> uniformOrderCancellationData)
			throws UnknownHostException {
		// TODO Auto-generated method stub
		return null;
	}

 
	/*
	 * @Override public Map<Long, String> save(List<UniformOrderCancellationData>
	 * uniformOrderCancellationData) throws UnknownHostException {
	 * 
	 * // Get User's System IP InetAddress localhost = InetAddress.getLocalHost();
	 * String systemipaddress = localhost.getHostAddress().trim(); user =
	 * SUPUtil.getUserDetail(); // String userName = user.getUsername();
	 * 
	 * // Get Today Date LocalDateTime now = LocalDateTime.now(); Timestamp
	 * timestamp = Timestamp.valueOf(now);
	 * 
	 * // Create a map to store school codes and order IDs Map<Long, String>
	 * schoolCodeOrderIdMap = new HashMap<>();
	 * 
	 * for (UniformOrderCancellationData data : uniformOrderCancellationData) {
	 * UniformOrderCancellationData responseData = new
	 * UniformOrderCancellationData(); responseData.setOrderId(data.getOrderId());
	 * responseData.setSchCode(data.getSchCode());
	 * responseData.setShgGroupCode(data.getShgGroupCode());
	 * responseData.setTotalOrderQty(data.getTotalOrderQty());
	 * responseData.setTotalOrderamount(data.getTotalOrderamount());
	 * responseData.setOrderStatus(data.getOrderStatus());
	 * responseData.setIsUrban(data.getIsUrban());
	 * responseData.setDistrictDemographyName(data.getDistrictDemographyName());
	 * responseData.setLocalBodyDemographyName(data.getLocalBodyDemographyName());
	 * responseData.setEducationBlockDemographyName(data.
	 * getEducationBlockDemographyName());
	 * responseData.setCancelledStatus1(data.getCancelledStatus1());
	 * responseData.setCancelledStatus2(data.getCancelledStatus2());
	 * responseData.setSessionId(data.getSessionId());
	 * responseData.setIp(systemipaddress); // responseData.setModifiedBy(userName);
	 * responseData.setModifiedDate(timestamp); // Save each responseData object
	 * uniformOrderCancellationDataRepository.save(uniformOrderCancellationData); //
	 * Add school code and order ID to the map
	 * schoolCodeOrderIdMap.put(data.getSchCode(), data.getOrderId()); } return
	 * schoolCodeOrderIdMap;
	 * 
	 * }
	 * 
	 * @Transactional public String BulkOrderCancellation(CancellationOrderDataBean
	 * cancellationOrderDataBean) {
	 * logger.info("Inside Bulk Order Cancelaation .."); String result = "";
	 * 
	 * Map<Long, String> schCodeAndOrderId =
	 * cancellationOrderDataBean.getSchCodeAndOrderId();
	 * 
	 * for (Map.Entry<Long, String> entry : schCodeAndOrderId.entrySet()) {
	 * 
	 * Long schCode = entry.getKey(); String orderId = entry.getValue();
	 * logger.info("orderId==" + orderId); logger.info("schCode==" + schCode);
	 * 
	 * if ((orderId != null && schCode != null) && (!orderId.isEmpty())) { int
	 * deleteAllDataByOrderIdAndSchCode =
	 * schoolUniformOrderRepository.cancelBulkOrder(orderId, schCode);
	 * logger.info("deleteAllDataByOrderIdAndSchCode===" +
	 * deleteAllDataByOrderIdAndSchCode);
	 * 
	 * if (deleteAllDataByOrderIdAndSchCode <= 0) {
	 * logger.info("school uniform data not found"); return
	 * "school uniform data not found for orderId: " + orderId + ", schCode: " +
	 * schCode; }
	 * 
	 * int deleteAllDataByOrderIdAndSchCode3 =
	 * schoolOrderClassDetailRepository.cancelBulkOrder(orderId, schCode);
	 * logger.info("deleteAllDataByOrderIdAndSchCode3===" +
	 * deleteAllDataByOrderIdAndSchCode3);
	 * 
	 * if (deleteAllDataByOrderIdAndSchCode3 <= 0) {
	 * logger.info("order id data not found"); return
	 * "order id data not found for orderId: " + orderId + ", schCode: " + schCode;
	 * }
	 * 
	 * int updateAllDataBySchCode =
	 * schoolSessionDetailConfigRepository.updateBulkOrderData(schCode);
	 * logger.info("updateAllDataBySchCode===" + updateAllDataBySchCode);
	 * 
	 * if (updateAllDataBySchCode <= 0) {
	 * logger.info("school session detail config data not updated"); return
	 * "school session detail config data not updated for schCode: " + schCode; }
	 * 
	 * int updateAllDataBySchCode2 =
	 * schoolClassDetailsRepository.updateBulkOrderData(schCode);
	 * logger.info("updateAllDataBySchCode2====" + updateAllDataBySchCode2);
	 * 
	 * if (updateAllDataBySchCode2 <= 0) {
	 * logger.info("school class details data not updated"); return
	 * "school class details data not updated for schCode: " + schCode; }
	 * 
	 * logger.info("Data unmapped successfully for orderId: " + orderId +
	 * ", schCode: " + schCode); result =
	 * "Data unmapped successfully for all entries"; } }
	 * 
	 * return result;
	 * 
	 * }
	 */

	/*
	 * @Override
	 * 
	 * @Transactional public String BulkOrderCancellation(Map<Long, String>
	 * schCodeAndOrderId) { logger.info("Inside Bulk Order Cancelaation .."); String
	 * result = ""; for (Map.Entry<Long, String> entry :
	 * schCodeAndOrderId.entrySet()) {
	 * 
	 * Long schCode = entry.getKey(); String orderId = entry.getValue();
	 * logger.info("orderId==" + orderId); logger.info("schCode==" + schCode);
	 * 
	 * if ((orderId != null && schCode != null) && (!orderId.isEmpty())) { int
	 * deleteAllDataByOrderIdAndSchCode =
	 * schoolUniformOrderRepository.cancelBulkOrder(orderId, schCode);
	 * logger.info("deleteAllDataByOrderIdAndSchCode===" +
	 * deleteAllDataByOrderIdAndSchCode);
	 * 
	 * if (deleteAllDataByOrderIdAndSchCode <= 0) {
	 * logger.info("school uniform data not found"); return
	 * "school uniform data not found for orderId: " + orderId + ", schCode: " +
	 * schCode; }
	 * 
	 * int deleteAllDataByOrderIdAndSchCode3 =
	 * schoolOrderClassDetailRepository.cancelBulkOrder(orderId, schCode);
	 * logger.info("deleteAllDataByOrderIdAndSchCode3===" +
	 * deleteAllDataByOrderIdAndSchCode3);
	 * 
	 * if (deleteAllDataByOrderIdAndSchCode3 <= 0) {
	 * logger.info("order id data not found"); return
	 * "order id data not found for orderId: " + orderId + ", schCode: " + schCode;
	 * }
	 * 
	 * int updateAllDataBySchCode =
	 * schoolSessionDetailConfigRepository.updateBulkOrderData(schCode);
	 * logger.info("updateAllDataBySchCode===" + updateAllDataBySchCode);
	 * 
	 * if (updateAllDataBySchCode <= 0) {
	 * logger.info("school session detail config data not updated"); return
	 * "school session detail config data not updated for schCode: " + schCode; }
	 * 
	 * int updateAllDataBySchCode2 =
	 * schoolClassDetailsRepository.updateBulkOrderData(schCode);
	 * logger.info("updateAllDataBySchCode2====" + updateAllDataBySchCode2);
	 * 
	 * if (updateAllDataBySchCode2 <= 0) {
	 * logger.info("school class details data not updated"); return
	 * "school class details data not updated for schCode: " + schCode; }
	 * 
	 * logger.info("Data unmapped successfully for orderId: " + orderId +
	 * ", schCode: " + schCode); result =
	 * "Data unmapped successfully for all entries"; } } return result; }
	 */
	/*
	 * private UniformOrderCancellationData
	 * convertSchoolUniformOrderToUniformOrderCancelledData(SchoolUniformOrder data)
	 * throws UnknownHostException { // TODO Auto-generated method stub // Get
	 * User's System IP InetAddress localhost = InetAddress.getLocalHost(); String
	 * systemipaddress = localhost.getHostAddress().trim(); user =
	 * SUPUtil.getUserDetail(); // String userName = user.getUsername();
	 * 
	 * // Get Today Date LocalDateTime now = LocalDateTime.now(); Timestamp
	 * timestamp = Timestamp.valueOf(now);
	 * 
	 * user = SUPUtil.getUserDetail();
	 * 
	 * String userName = user.getUsername(); Demography district =
	 * demographyRepository.findByDemoGraphyIdAndDemoGraphyTypeId(data.
	 * getDistrictDemographyId(), 3l); Demography block =
	 * demographyRepository.findByDemoGraphyIdAndDemoGraphyTypeId(data.
	 * getBlockDemographyId(), 6l); Demography educationalBlock =
	 * demographyRepository.findByDemoGraphyIdAndDemoGraphyTypeId(data.
	 * getEducationblockDemographyId(), 13l); UniformOrderCancellationData entity =
	 * new UniformOrderCancellationData(); entity.setId(Long.valueOf(data.getId()));
	 * entity.setBlockDemographyName(district.getDemoGraphyNameEnglish());
	 * entity.setEducationBlockDemographyName(educationalBlock.
	 * getDemoGraphyNameEnglish());
	 * entity.setDistrictDemographyName(block.getDemoGraphyNameEnglish());
	 * entity.setIp(systemipaddress); entity.setModifiedDate(timestamp);
	 * entity.setModifiedBy(userName);
	 * entity.setIsUrban(Long.valueOf(data.getIsUrban()));
	 * entity.setOrderId(data.getOrderId());
	 * entity.setOrderStatus(data.getOrderStatus());
	 * entity.setTotalOrderQty(Long.valueOf(data.getTotalOrderQty()));
	 * entity.setTotalOrderamount(data.getTotalOrderQty() * 300);
	 * entity.setShgGroupCode(data.getShgGroupCode());
	 * entity.setSchCode(data.getSchCode());
	 * entity.setSessionId(data.getSessionId()); entity.setCancelledStatus2(1);
	 * entity.setCancelledStatus1("YES"); return entity; }
	 * 
	 * @Override public Map<Long, String> saveOrders(List<String> orderIds) {
	 * List<UniformOrderCancellationData> dataList = new ArrayList<>();
	 * 
	 * // Create a map to store school codes and order IDs Map<Long, String>
	 * schoolCodeOrderIdMap = new HashMap<>();
	 * 
	 * for (String orderId : orderIds) { SchoolUniformOrder schoolUniformOrder =
	 * schoolUniformOrderRepository.findByOrderId(orderId);
	 * UniformOrderCancellationData uniformOrderCancellationData = null; try {
	 * uniformOrderCancellationData =
	 * convertSchoolUniformOrderToUniformOrderCancelledData(schoolUniformOrder);
	 * System.err.println(uniformOrderCancellationData.getOrderId());
	 * System.err.println(uniformOrderCancellationData.getSchCode());
	 * schoolCodeOrderIdMap.put(schoolUniformOrder.getSchCode(),
	 * schoolUniformOrder.getOrderId()); // Save each responseData object
	 * uniformOrderCancellationDataRepository.save(uniformOrderCancellationData);
	 * 
	 * } catch (Exception e) { // TODO: handle exception } } return
	 * schoolCodeOrderIdMap; }
	 */
  
  
  }
