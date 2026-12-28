package com.mapit.sup.service.impl;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.entity.SrlmSHG;
import com.mapit.sup.repository.SrlmSHGRepository;
import com.mapit.sup.response.Response;
import com.mapit.sup.service.PayVendorIdRecordSRLMService;

@Service
public class PayVendorIdRecordSRLMImpl implements PayVendorIdRecordSRLMService {

	@Autowired
	private SrlmSHGRepository srlmRepo;

	@Override
	public Response uploadVendorId(String path) throws IOException {

		Response response = new Response();

		FileInputStream fis = new FileInputStream(path);

		List<SrlmSHG> listOfSrlmSHG = new ArrayList();

		try (XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

			XSSFSheet sheet = workbook.getSheetAt(0);
			int row1 = sheet.getLastRowNum();

			for (int r = 1; r <= row1; r++) {
				XSSFRow row = sheet.getRow(r);

				String shgCode = row.getCell(1).getRawValue();
				System.out.println("shgCodeshgCodeshgCode" + shgCode);
				SrlmSHG srlmSHG = srlmRepo.findByShgGroupCode(shgCode);
				System.out.println("srlmSHG--------------------------------->" + srlmSHG);

				if (srlmSHG != null && srlmSHG.getShgGroupCode().equals(srlmSHG.getShgGroupCode())) {

					if (srlmSHG.getPayVendorId() == null || srlmSHG.getPayVendorId().isEmpty()) {
						String payVendorId = row.getCell(2).getStringCellValue();
						System.out.println("payVendorId--->" + payVendorId);
						srlmSHG.setPayVendorId(payVendorId);
						listOfSrlmSHG.add(srlmSHG);
						System.out.println("listOfSrlmSHG----------->" + listOfSrlmSHG);
						List<SrlmSHG> list = srlmRepo.saveAll(listOfSrlmSHG);

						response.setCode("200");
						response.setMessage("Vendor id update successfully");
						response.setObject(list);
					} else if (srlmSHG != null && srlmSHG.getPayVendorId() != null) {

						response.setCode("400");
						response.setMessage("Vendor id already exist");
					}
				} else {
					response.setCode("404");
					response.setMessage("ShgGroupCode does not exist");
				}

			}

			return response;

		} finally {

			fis.close();
		}

	}
}
