/*
 * package com.mapit.sup.controller;
 * 
 * import java.io.File; import java.io.IOException; import java.util.List;
 * 
 * import org.slf4j.Logger; import org.slf4j.LoggerFactory; import
 * org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.web.bind.annotation.CrossOrigin; import
 * org.springframework.web.bind.annotation.PostMapping; import
 * org.springframework.web.bind.annotation.RequestMapping; import
 * org.springframework.web.bind.annotation.RequestParam; import
 * org.springframework.web.bind.annotation.RestController; import
 * org.springframework.web.multipart.MultipartFile;
 * 
 * import com.mapit.sup.excelCreater.ConvertExcel; import
 * com.mapit.sup.response.Response;
 * 
 * @RestController
 * 
 * @RequestMapping("/uploadExcel")
 * 
 * @CrossOrigin(origins = "*", maxAge = 3600) public class
 * FinalPaymentResponseFileController { <<<<<<< .mine
 * 
 * public static final Logger logger =
 * LoggerFactory.getLogger(FinalPaymentResponseFileController.class);
 */ 
/*
 * @Autowired private ConvertExcel convertExcel;
 * 
 * @PostMapping("/uploadResponseFile") public Response
 * uploadExcelFile(@RequestPart("file") MultipartFile file) {
 * logger.info("Inside FinalPaymentResponseFile Controller....");
 * 
 * Response response = new Response(); try { // Create a file in the desired
 * location System.err.println(file.getOriginalFilename()); String
 * destinationPath = "D:/" + file.getOriginalFilename(); File destinationFile =
 * new File(destinationPath);
 * 
 * // Transfer the file content to the destination file
 * file.transferTo(destinationFile);
 * convertExcel.uploadExcelData(destinationPath);
 * logger.info("destinationPath"+destinationPath);
 * 
 * response.setCode("200"); response.setMessage("file upload successfully");
 * 
 * } catch (IOException e) { e.printStackTrace();
 * 
 * response.setCode("404"); response.setMessage("file data not found"); } return
 * response;
 * 
 * }
 * 
 * ||||||| .r119539 public static final Logger logger =
 * LoggerFactory.getLogger(FinalPaymentResponseFileController.class);
 *//**
	 * Author Ashish Tiwari
	 */
/*
 * @Autowired private ConvertExcel convertExcel;
 * 
 * @PostMapping("/uploadResponseFile") public Response
 * uploadExcelFile(@RequestPart("file") MultipartFile file) {
 * logger.info("Inside FinalPaymentResponseFile Controller....");
 * 
 * Response response = new Response(); try { // Create a file in the desired
 * location System.err.println(file.getOriginalFilename()); String
 * destinationPath = "D:/" + file.getOriginalFilename(); File destinationFile =
 * new File(destinationPath);
 * 
 * // Transfer the file content to the destination file
 * file.transferTo(destinationFile);
 * convertExcel.uploadExcelData(destinationPath);
 * logger.info("destinationPath"+destinationPath);
 * 
 * response.setCode("200"); response.setMessage("file upload successfully");
 * 
 * } catch (IOException e) { e.printStackTrace();
 * 
 * response.setCode("404"); response.setMessage("file data not found"); } return
 * response;
 * 
 * }
 * 
 * ======= public static final Logger logger =
 * LoggerFactory.getLogger(FinalPaymentResponseFileController.class);
 *//**
	 * Author Ashish Tiwari
	 *//*
		 * @Autowired private ConvertExcel convertExcel;
		 * 
		 * @PostMapping(value = "/uploadResponseFile", produces = "application/json")
		 * public Response uploadExcelFile(@RequestParam("file") MultipartFile
		 * file,@RequestParam("sessionId") Long sessionId,@RequestParam("paymentType")
		 * String paymentType) {
		 * 
		 * logger.info("Inside FinalPaymentResponseFile Controller....");
		 * 
		 * Response response = new Response(); File destinationFile =null; try { //
		 * Create a file in the desired location
		 * System.err.println(file.getOriginalFilename()); String destinationPath =
		 * "D:/inputResponseFile" + file.getOriginalFilename(); destinationFile = new
		 * File(destinationPath);
		 * 
		 * // Transfer the file content to the destination file
		 * 
		 * file.transferTo(destinationFile); response =
		 * convertExcel.uploadExcelData(destinationPath,sessionId,paymentType);
		 * logger.info("destinationPath--------------->" + destinationPath);
		 * List<String> duplicateRecords = (List<String>) response.getObject();
		 * if(duplicateRecords.size()==0) { response.setCode("200");
		 * response.setMessage("file upload successfully");
		 * response.setObject(destinationFile); } } catch (IOException e) {
		 * e.printStackTrace(); response.setCode("500");
		 * response.setMessage("Uploaded file not found"); } catch (Exception e) {
		 * e.printStackTrace(); response.setCode("404");
		 * response.setMessage("uploaded file not found"); }
		 * 
		 * return response; } >>>>>>> .r120512 }
		 */