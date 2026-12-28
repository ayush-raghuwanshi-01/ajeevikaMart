package com.mapit.sup.service.impl;

import java.util.Date;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.entity.OrderDeleteDetails;
import com.mapit.sup.repository.OrderDeleteDetailsRepository;
import com.mapit.sup.service.OrderdeleteDetailsService;

@Service
public class OrderDeleteDetailsServiceImpl implements OrderdeleteDetailsService {
	
	public static final Logger logger = LoggerFactory.getLogger(OrderDeleteDetailsServiceImpl.class);

	@Autowired 
	private OrderDeleteDetailsRepository orderDeleteDetailsRepository;
	
//	@Autowired
//	SBIFileDetailsRepository sBIFileDetailsRepository;
	
	/*
	 * @Autowired SchoolUniformOrderRepository schoolUniformOrderRepository;
	 */
	
	/*
	 * @Autowired SchoolOrderClassDetailRepository schoolOrderClassDetailRepository;
	 */
	
	/*
	 * @Autowired SchoolSessionDetailConfigRepository
	 * schoolSessionDetailConfigRepository;
	 */
	
	/*
	 * @Autowired SchoolClassDetailsRepository schoolClassDetailsRepository;
	 */
	
	@Override
	public OrderDeleteDetails save(OrderDeleteDetails orderDeleteDetails,HttpServletRequest request) {
		OrderDeleteDetails deleteDetails = new OrderDeleteDetails();
		//deleteDetails.setFileId(orderDeleteDetails.getFileId());
		deleteDetails.setIsDeleted(new Date());
		deleteDetails.setPaymentStatus(orderDeleteDetails.getPaymentStatus());
		deleteDetails.setRemark(orderDeleteDetails.getRemark());
		deleteDetails.setDeletedBy(orderDeleteDetails.getDeletedBy());
		deleteDetails.setIpAddress(request.getRemoteAddr());
		deleteDetails.setOrderId(orderDeleteDetails.getOrderId());
		return orderDeleteDetailsRepository.save(deleteDetails);
				
	}
 	/*
	 * @Override
	 * 
	 * @org.springframework.transaction.annotation.Transactional public String
	 * deleteAndUpdateDataByOrderId(OrderIdDetailBean orderIdDetailBean) {
	 * logger.info("Inside deleteAndUpdateDataByOrderId.."); Response respose =new
	 * Response(); String orderId = orderIdDetailBean.getOrderId(); Long schCode =
	 * orderIdDetailBean.getSchCode(); Long si = orderIdDetailBean.getSi();
	 * logger.info("orderId==" + orderId); logger.info("schCode==" + schCode);
	 * String res=""; if(orderId!=null && schCode!=null && si!=null &&
	 * !orderId.isEmpty()) { int deleteAllDataByOrderIdAndSchCode =
	 * schoolUniformOrderRepository.deleteAllDataByOrderIdAndSchCode(orderId,
	 * schCode,si);
	 * 
	 * logger.info("deleteAllDataByOrderIdAndSchCode==="
	 * +deleteAllDataByOrderIdAndSchCode);
	 * 
	 * if(deleteAllDataByOrderIdAndSchCode<=0) { //throw new
	 * DataNotFoundException("school uniform data not found");
	 * logger.info("school uniform data not found"); return
	 * "school uniform data not found"; }
	 * 
	 * // int deleteAllDataByOrderIdAndSchCode2 =
	 * sBIFileDetailsRepository.deleteAllDataByOrderIdAndSchCode(orderId,schCode);
	 * // if(deleteAllDataByOrderIdAndSchCode2<=0) { // throw new
	 * DataNotFoundException("sbi file detail data not found"); // } int
	 * deleteAllDataByOrderIdAndSchCode3 =
	 * schoolOrderClassDetailRepository.deleteAllDataByOrderIdAndSchCode(orderId,
	 * schCode,si);
	 * 
	 * logger.info("deleteAllDataByOrderIdAndSchCode=="
	 * +deleteAllDataByOrderIdAndSchCode);
	 * 
	 * 
	 * if(deleteAllDataByOrderIdAndSchCode3<=0) {
	 * logger.info("order id data not found"); return "order id data not found"; }
	 * 
	 * int updateAllDataBySchCode =
	 * schoolSessionDetailConfigRepository.updateAllDataBySchCode(schCode,si);
	 * 
	 * logger.info("updateAllDataBySchCode===" +updateAllDataBySchCode);
	 * 
	 * if(updateAllDataBySchCode<=0) {
	 * 
	 * logger.info("school session detail config data not updated"); return
	 * "school session detail config data not updated"; } int
	 * updateAllDataBySchCode2 =
	 * schoolClassDetailsRepository.updateAllDataBySchCode(schCode,si);
	 * 
	 * logger.info("updateAllDataBySchCode2====" +updateAllDataBySchCode2);
	 * 
	 * if(updateAllDataBySchCode2<=0) {
	 * logger.info("school class details data not updated");
	 * 
	 * return "school class details data not updated";
	 * 
	 * }
	 * 
	 * if (deleteAllDataByOrderIdAndSchCode==1) {
	 * logger.info("Data unmapped successfully"); res= "Data unmapped successfully";
	 * }
	 * 
	 * return res;
	 * 
	 * } else { return "Order id , school code and session id should not be null"; }
	 * 
	 * }
	 */
}
