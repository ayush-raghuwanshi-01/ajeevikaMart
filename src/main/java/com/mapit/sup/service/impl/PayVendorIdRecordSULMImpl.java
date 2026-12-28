package com.mapit.sup.service.impl;

import org.springframework.stereotype.Service;

import com.mapit.sup.service.PayVendorIdRecordSULMService;

@Service
public class PayVendorIdRecordSULMImpl implements PayVendorIdRecordSULMService {

	/*
	 * @Autowired private SulmShgRepository sulmRepo;
	 */

	/*
	 * @Override public Response uploadVendorIdRecord(String path) throws
	 * IOException {
	 * 
	 * Response response = new Response();
	 * 
	 * FileInputStream fis = new FileInputStream(path);
	 * 
	 * List<SulmSHG> listOfSulmSHG = new ArrayList();
	 * 
	 * try (XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
	 * 
	 * XSSFSheet sheet = workbook.getSheetAt(0); int row1 = sheet.getLastRowNum();
	 * 
	 * for (int r = 1; r <= row1; r++) { XSSFRow row = sheet.getRow(r);
	 * 
	 * String shgCode = row.getCell(1).getStringCellValue();
	 * 
	 * SulmSHG sulmSHG = sulmRepo.findByShgGroupCode(shgCode);
	 * System.out.println("sulmSHG:---------->" + sulmSHG);
	 * 
	 * if (sulmSHG != null &&
	 * sulmSHG.getShgGroupCode().equals(sulmSHG.getShgGroupCode())) {
	 * 
	 * if (sulmSHG.getPayVendorId() == null || sulmSHG.getPayVendorId().isEmpty()) {
	 * String payVendorId = row.getCell(2).getStringCellValue();
	 * sulmSHG.setPayVendorId(payVendorId); listOfSulmSHG.add(sulmSHG);
	 * System.out.println("listOfSulmSHG ----------->: " + listOfSulmSHG);
	 * List<SulmSHG> list = sulmRepo.save(listOfSulmSHG); response.setCode("200");
	 * response.setMessage("Vendor id update successfully");
	 * response.setObject(list); } else if (sulmSHG != null &&
	 * sulmSHG.getPayVendorId() != null) { response.setCode("400");
	 * response.setMessage("Vendor id already exist"); }
	 * 
	 * } else { response.setCode("404");
	 * response.setMessage("ShgGroupCode does not exist"); }
	 * 
	 * }
	 * 
	 * return response;
	 * 
	 * } finally
	 * 
	 * {
	 * 
	 * fis.close(); }
	 * 
	 * }
	 */
}
