package com.mapit.sup.excelCreater;

import org.springframework.stereotype.Service;

@Service
public class ConvertExcel {
	/*
	 * @Autowired private FinalPaymentResponseFileRepository
	 * finalPaymentPFMSRepository;
	 */
	/*
	 * @Autowired private SchoolUniformOrderRepository schoolUniformOrderRepository;
	 */

	/*
	 * @Autowired private SBIFileDetailsRepository sBIFileDetailsRepository;
	 */
	/*
	 * @Transactional public Response uploadExcelData(String path, Long sessionId,
	 * String paymentType) throws Exception { Response response = new Response();
	 * try {
	 * 
	 * if (sessionId == null || paymentType == null) {
	 * response.setMessage("Session id  and Payment type should not be null"); } if
	 * (paymentType.equalsIgnoreCase("final")) { Response ecxcelGenerate =
	 * ecxcelGenerate(path, sessionId, paymentType); String code =
	 * ecxcelGenerate.getCode(); if (code.equals("200")) { DuplicateRecordList
	 * duplicateRecordList = (DuplicateRecordList) ecxcelGenerate.getObject();
	 * List<FinalPaymentResponseFile> saveFinalPaymentResponseFile =
	 * finalPaymentPFMSRepository .save(duplicateRecordList.getRecords());
	 * schoolUniformOrderRepository.finalUpdateAllDataBytransactionkey(sessionId,
	 * paymentType); response.setCode("200");
	 * response.setObject(duplicateRecordList);
	 * response.setMessage("file upload successfully"); return response; } else {
	 * return ecxcelGenerate; } }
	 * 
	 * if (paymentType.equalsIgnoreCase("advance")) { Response ecxcelGenerate =
	 * ecxcelGenerate(path, sessionId, paymentType); String code =
	 * ecxcelGenerate.getCode(); if (code.equals("200")) { DuplicateRecordList
	 * duplicateRecordList = (DuplicateRecordList) ecxcelGenerate.getObject();
	 * List<FinalPaymentResponseFile> saveFinalPaymentResponseFile =
	 * finalPaymentPFMSRepository .save(duplicateRecordList.getRecords());
	 * schoolUniformOrderRepository.advanceUpdateAllDataBytransactionkey(sessionId,
	 * paymentType); response.setCode("200");
	 * response.setObject(duplicateRecordList);
	 * response.setMessage("file upload successfully"); return response; } else {
	 * return ecxcelGenerate; } }
	 * 
	 * } catch (Exception e) {
	 * 
	 * throw e; } response.setCode("400");
	 * response.setMessage("payment type not valid"); return response;
	 * 
	 * }
	 */

	/*
	 * Response ecxcelGenerate(String path, Long sessionId, String paymentType)
	 * throws Exception {
	 * 
	 * Response response = new Response();
	 * 
	 * FileInputStream fis = new FileInputStream(path);
	 * 
	 * List<String> keys = new ArrayList<String>();
	 * 
	 * List<String> wrongData = new ArrayList<String>();
	 * 
	 * // SimpleDateFormat transactionCreditDate = new
	 * SimpleDateFormat("dd-MM-yyyy");
	 * 
	 * DataFormatter dataFormatter = new DataFormatter();
	 * 
	 * try (HSSFWorkbook workbook = new HSSFWorkbook(fis)) {
	 * 
	 * HSSFSheet sheet = workbook.getSheetAt(0); int row1 = sheet.getLastRowNum();
	 * 
	 * FinalPaymentResponseFile finalPaymentResponseFile;
	 * List<FinalPaymentResponseFile> records = new ArrayList<>();
	 * 
	 * for (int r = 1; r <= row1; r++) {
	 * 
	 * HSSFRow row = sheet.getRow(r);
	 * 
	 * if (row == null || row.getCell(0) == null) { continue; }
	 * System.out.println("row.getCell(14).getStringCellValue()--->" +
	 * row.getCell(14).getStringCellValue()); if
	 * (row.getCell(14).getStringCellValue() != null &&
	 * row.getCell(14).getStringCellValue().equalsIgnoreCase(paymentType)) { //
	 * response.setCode("400"); //
	 * response.setMessage("Wrong payment type did not match from excel"); // return
	 * response;
	 * 
	 * Long srNo = (long) row.getCell(0).getNumericCellValue();
	 * 
	 * String uniqueCode = dataFormatter.formatCellValue(row.getCell(1)); String
	 * vendorName = row.getCell(2).getStringCellValue(); String transactionKey =
	 * dataFormatter.formatCellValue(row.getCell(3)); String vendorNameAsPerBank =
	 * row.getCell(4).getStringCellValue(); String bankName =
	 * row.getCell(5).getStringCellValue(); String accountNo =
	 * dataFormatter.formatCellValue(row.getCell(6)); String ifscCode =
	 * dataFormatter.formatCellValue(row.getCell(7)); String grossAmount =
	 * dataFormatter.formatCellValue(row.getCell(8)); String totalDeductions =
	 * dataFormatter.formatCellValue(row.getCell(9)); String netAmount =
	 * dataFormatter.formatCellValue(row.getCell(10)); String utrNo =
	 * dataFormatter.formatCellValue(row.getCell(11)); String date1 =
	 * dataFormatter.formatCellValue(row.getCell(12)); String paymentStatus =
	 * dataFormatter.formatCellValue(row.getCell(13)); String paymentTypeFromExcel =
	 * row.getCell(14).getStringCellValue(); finalPaymentResponseFile =
	 * finalPaymentPFMSRepository.findByTransactionKey(transactionKey);
	 * SbiFileDetails amountAndFileNumber = null; try { amountAndFileNumber =
	 * sBIFileDetailsRepository
	 * .findByCreditAmountAndCreditReferenceAndReleasePaymentType(netAmount,
	 * transactionKey, paymentTypeFromExcel);
	 * 
	 * } catch (Exception e) {
	 * 
	 * }
	 * 
	 * 
	 * if (amountAndFileNumber != null &&
	 * amountAndFileNumber.getCreditAmount()!=netAmount &&
	 * amountAndFileNumber.getCreditReference()!=transactionKey) {
	 * 
	 * }
	 * 
	 * if (amountAndFileNumber == null) { String msg = "Given Tranasaction Key " +
	 * transactionKey + " and Credit Amount " + netAmount +
	 * " is not matched with Stored Transaction Key " + netAmount +
	 * " and Credit Amount " + transactionKey;
	 * wrongData.add("Record mis-matched for Tranasaction Key " + transactionKey +
	 * " Amount- " + netAmount); continue; }
	 * 
	 * if (finalPaymentResponseFile != null &&
	 * finalPaymentResponseFile.getTransactionKey().equals(transactionKey)) {
	 * 
	 * keys.add(transactionKey);
	 * 
	 * continue;
	 * 
	 * } FinalPaymentResponseFile finalPaymentPFMS = new FinalPaymentResponseFile();
	 * finalPaymentPFMS.setUniqueCode(uniqueCode);
	 * finalPaymentPFMS.setVendorName(vendorName);
	 * finalPaymentPFMS.setTransactionKey(transactionKey);
	 * finalPaymentPFMS.setVendorNameAsPerBank(vendorNameAsPerBank);
	 * finalPaymentPFMS.setBankName(bankName);
	 * finalPaymentPFMS.setAccountNo(accountNo);
	 * finalPaymentPFMS.setIfscCode(ifscCode);
	 * finalPaymentPFMS.setGrossAmount(grossAmount);
	 * finalPaymentPFMS.setTotalDeductions(totalDeductions);
	 * finalPaymentPFMS.setNetAmount(netAmount); finalPaymentPFMS.setUtrNo(utrNo);
	 * finalPaymentPFMS.setTransactionCreditDate(date1);
	 * finalPaymentPFMS.setPaymentStatus(paymentStatus);
	 * finalPaymentPFMS.setPaymentType(paymentTypeFromExcel);
	 * finalPaymentPFMS.setUploadedDate(new Date()); InetAddress localhost =
	 * InetAddress.getLocalHost(); String systemipaddress =
	 * localhost.getHostAddress().trim();
	 * System.out.println("systemipaddress------------------>" + systemipaddress);
	 * finalPaymentPFMS.setClientIp(systemipaddress); records.add(finalPaymentPFMS);
	 * if (records.size() > 500) { // break; response.setCode("705"); response.
	 * setMessage("File Size is Too Larg, Maximum 500 record can be inserted");
	 * return response; }
	 * System.out.println("=================Final done.....======================="
	 * ); System.out.println(keys); } } DuplicateRecordList duplicateRecordList =
	 * new DuplicateRecordList(); duplicateRecordList.setRecords(records);
	 * duplicateRecordList.setDuplicateRecords(keys);
	 * duplicateRecordList.setWrongRecords(wrongData);
	 * response.setObject(duplicateRecordList); response.setCode("200"); return
	 * response; } finally { fis.close(); }
	 * 
	 * }
	 */

}