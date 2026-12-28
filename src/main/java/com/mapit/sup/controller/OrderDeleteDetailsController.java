package com.mapit.sup.controller;

import java.io.File;
import java.io.IOException;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.bean.CancellationOrderDataBean;
import com.mapit.sup.entity.OrderDeleteDetails;
import com.mapit.sup.exception.DataNotFoundException;
import com.mapit.sup.response.Response;
import com.mapit.sup.service.OrderdeleteDetailsService;
import com.mapit.sup.service.PayVendorIdRecordSRLMService;
import com.mapit.sup.service.PayVendorIdRecordSULMService;
import com.mapit.sup.service.UniformOrderCancellationDataService;
import com.mapit.sup.service.UniformOrderCancelledDataStatusService;
import com.mapit.sup.service.UploadPDFResponseAdvancePaymentFlagService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/unmappedorder")
@CrossOrigin(origins = "*", maxAge = 3600)
public class OrderDeleteDetailsController {

	public static final Logger logger = LoggerFactory.getLogger(CommonController.class);
//	private User user;

	@Autowired
	UniformOrderCancellationDataService uniformOrderCancellationDataService;

	@Autowired
	private OrderdeleteDetailsService orderdeleteDetailsService;

	@Autowired
	UploadPDFResponseAdvancePaymentFlagService service;

	@Autowired
	private PayVendorIdRecordSRLMService srlmService;

	@Autowired
	UniformOrderCancelledDataStatusService uniformOrderCancelledDataStatusService;

	@Autowired
	private PayVendorIdRecordSULMService sulmService;

	/*
	 * @Autowired private UploadPDFResponseAdvancePaymentFlagRepository flagRepo;
	 */

	@PostMapping("/update")
	public ResponseEntity<OrderDeleteDetails> updateOrder(@RequestBody OrderDeleteDetails orderDeleteDetails,
			HttpServletRequest request) {

		OrderDeleteDetails orderunmapped = orderdeleteDetailsService.save(orderDeleteDetails, request);
		return new ResponseEntity<OrderDeleteDetails>(orderunmapped, HttpStatus.OK);
	}

	@PostMapping(value = "/uploadVendorIdSrlm", produces = "application/json")
	public Response uploadVendorRecord(@RequestParam("file") MultipartFile file) throws Exception {

		logger.info("Inside FinalPaymentResponseFile Controller....");

		// SchoolSessionMasterConfig
		// sessionYear=schoolSessionMasterConfigRepository.findById(sessionId);
		Response response = new Response();
		// File destinationFile = null;
		try {
			if (file.isEmpty()) {
				response.setCode("400");
				response.setMessage("Uploaded file is empty");
				return response;
			}
			String destinationPath = "D:/UploadVendorIdFilesSRLM";
			File destinationDir = new File(destinationPath);
			if (!destinationDir.exists()) {
				destinationDir.mkdirs();
			}

			File destinationFile = new File(destinationDir, file.getOriginalFilename());
			file.transferTo(destinationFile);

			return srlmService.uploadVendorId(destinationFile.getAbsolutePath());
		} catch (IOException e) {
			e.printStackTrace();
			response.setCode("500");
			response.setMessage("Error uploading file: " + e.getMessage());
			return response;
		}
	}

	/*
	 * @PostMapping(value = "/uploadVendorIdSulm", produces = "application/json")
	 * public Response uploadVendorRecords(@RequestParam("file") MultipartFile file)
	 * throws Exception {
	 * 
	 * logger.info("Inside FinalPaymentResponseFile Controller....");
	 * 
	 * // SchoolSessionMasterConfig //
	 * sessionYear=schoolSessionMasterConfigRepository.findById(sessionId); Response
	 * response = new Response(); // File destinationFile = null; try { if
	 * (file.isEmpty()) { response.setCode("400");
	 * response.setMessage("Uploaded file is empty"); return response; } String
	 * destinationPath = "D:/UploadVendorIdFilesSULM"; File destinationDir = new
	 * File(destinationPath); if (!destinationDir.exists()) {
	 * destinationDir.mkdirs(); }
	 * 
	 * File destinationFile = new File(destinationDir, file.getOriginalFilename());
	 * file.transferTo(destinationFile);
	 * 
	 * return sulmService.uploadVendorIdRecord(destinationFile.getAbsolutePath()); }
	 * catch (IOException e) { e.printStackTrace(); response.setCode("500");
	 * response.setMessage("Error uploading file: " + e.getMessage()); return
	 * response; } }
	 */
	/*
	 * // This functionality is for cancellation of Bulk orders
	 * 
	 * @RequestMapping(value = "fetchOrderDetailsForCancellation1", method =
	 * RequestMethod.GET) public Response
	 * fetchOrderDetailsForCancellation1(@RequestBody RequestOrderBean
	 * requestOrderBean) {
	 * 
	 * Response response = new Response(); List<UniformOrderCancelledDataStatus>
	 * orderCancelledData = uniformOrderCancelledDataStatusService.getOrders(
	 * requestOrderBean.getDistrict(), requestOrderBean.getSessionId(),
	 * requestOrderBean.getIsUrban(), requestOrderBean.getOrderStatus()); if
	 * (orderCancelledData != null) { response.setCode("200");
	 * response.setMessage("Success:");
	 * System.out.println("Order Id:---------------------" + orderCancelledData); }
	 * else { response.setCode("404"); response.setMessage("Order Ids not found");
	 * response.setObject(null); } return response; }
	 */

	/*
	 * @RequestMapping(value = "/fetchOrderDetailsForCancellationTest", method =
	 * RequestMethod.POST)
	 * 
	 * @ResponseBody public String fetchOrderDetailsForCancellation(@RequestBody
	 * RequestOrderBean requestOrderBean) throws Exception {
	 * 
	 * CancelledOrderJson json = new CancelledOrderJson();
	 * 
	 * try { // String searchBoxVal = request.getParameter("searchBoxVal");
	 * 
	 * int rowCounts = 0;
	 * 
	 * List<UniformOrderCancelledDataStatus> bean = new ArrayList<>();
	 * 
	 * rowCounts =
	 * uniformOrderCancelledDataStatusService.getTotalRecords(requestOrderBean.
	 * getDistrict(), requestOrderBean.getSessionId(),
	 * requestOrderBean.getIsUrban(), requestOrderBean.getOrderStatus());
	 * 
	 * if (rowCounts > 0) {
	 * 
	 * bean =
	 * uniformOrderCancelledDataStatusService.getOrders(requestOrderBean.getDistrict
	 * (), requestOrderBean.getSessionId(), requestOrderBean.getIsUrban(),
	 * requestOrderBean.getOrderStatus()); } Map<String, CancelledOrderResponseBean>
	 * groupedData = new HashMap<>();
	 * 
	 * for (UniformOrderCancelledDataStatus data : bean) {
	 * CancelledOrderResponseBean corb; if
	 * (groupedData.containsKey(data.getShgGroupCode())) { corb =
	 * groupedData.get(data.getShgGroupCode()); } else { corb = new
	 * CancelledOrderResponseBean(); corb.setShgGroupCode(data.getShgGroupCode());
	 * corb.setSessionId(data.getSessionId());
	 * corb.setLocalbodyDemographyName(data.getLocalbodyDemographyName());
	 * corb.setIsUrban(data.getIsUrban());
	 * corb.setCancelledStatus1(data.getCancelledStatus1());
	 * corb.setCancelledStatus2(data.getCancelledStatus2());
	 * corb.setEducationblockDemographyName(data.getEducationblockDemographyName());
	 * corb.setOrderIds(new ArrayList<>()); groupedData.put(data.getShgGroupCode(),
	 * corb); }
	 * 
	 * CancelledOrdersBean orderDetail = new CancelledOrdersBean();
	 * orderDetail.setOrderId(data.getOrderId());
	 * orderDetail.setSchCode(data.getSchCode());
	 * orderDetail.setTotalOrderQty(data.getTotalOrderQty());
	 * orderDetail.setTotalOrderAmount(data.getTotalOrderAmount());
	 * orderDetail.setOrderStatus(data.getOrderStatus());
	 * corb.getOrderIds().add(orderDetail); }
	 * 
	 * List<CancelledOrderResponseBean> outerBean = new
	 * ArrayList<>(groupedData.values()); json.setiTotalDisplayRecords(rowCounts);
	 * json.setiTotalRecords(rowCounts); json.setAaData(outerBean);
	 * 
	 * } catch (Exception e) { String errorMsg = e.getMessage(); //
	 * logger.error("User - " + user.getUsername() + ", Role - " + //
	 * user.getAuthorities() + " - " + errorMsg); } Gson gson = new
	 * GsonBuilder().setPrettyPrinting().create(); String jsonResponse =
	 * gson.toJson(json); return jsonResponse; }
	 */
// Save data for order cancellation
	/*
	 * @PostMapping("/saveCancelOrderData1") public ResponseEntity<Response>
	 * save(@RequestBody List<UniformOrderCancellationData>
	 * uniformOrderCancellationData) throws UnknownHostException { Map<Long, String>
	 * schCodeAndOrderId = new HashMap<>(); Response response = new Response();
	 * String response1 = null; schCodeAndOrderId =
	 * uniformOrderCancellationDataService.save(uniformOrderCancellationData);
	 * logger.info("UniformOrderCancellationController response" +
	 * schCodeAndOrderId);
	 * 
	 * if (schCodeAndOrderId != null) { response.setCode("200");
	 * response.setMessage("Data saved successfully");
	 * response.setObject(schCodeAndOrderId); response1 =
	 * uniformOrderCancellationDataService.BulkOrderCancellation(schCodeAndOrderId);
	 * } else { response.setCode("404"); response.setMessage("Data not found");
	 * response.setObject(null); } return ResponseEntity.ok().body(response); }
	 */

	@RequestMapping(value = "/bulkordercancellationTest", method = RequestMethod.POST)

	public Response BulkOrderCancellationTest(@RequestBody CancellationOrderDataBean cancellationOrderDataBean) {

		Map<Long, String> schCodeAndOrderId = cancellationOrderDataBean.getSchCodeAndOrderId();

		logger.info("Inside unmappedOrder Controller....");
		Response response = new Response();
		String res = null;

		try {
			// res =
			// uniformOrderCancellationDataService.BulkOrderCancellation(cancellationOrderDataBean);

			if (res.equals("Data unmapped successfully")) {

				logger.info("Data unmapped successfully....");
				response.setMessage("Data unmapped successfully");
				response.setCode("200");
			} else {
				logger.info("Order ID & School Code not found.....");
				response.setMessage(res);
				response.setCode("404");
			}
		} catch (DataNotFoundException e) {
			logger.error(e.getMessage());
			e.printStackTrace();

		}
		return response;
	}
}
