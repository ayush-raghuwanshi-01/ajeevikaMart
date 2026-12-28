package com.mapit.sup.trade.serviceimpl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.trade.bean.IndexDataMpMart;
import com.mapit.sup.trade.dao.MpMartReportDao;
import com.mapit.sup.trade.entity.MpMartMatrixReport;
import com.mapit.sup.trade.service.ReportService;

@Service
public class ReportServiceImpl implements ReportService {
	
	public static final Logger logger = LoggerFactory.getLogger(ReportServiceImpl.class);
	
	@Autowired
	MpMartReportDao mpMartReportDao;
	
	@Autowired
	CommonDAO commonDAO;
	
	
	
	@Override
	public IndexDataMpMart fechIndexData() {
		IndexDataMpMart indexdata = new IndexDataMpMart();
		 String columnNames = "no_of_registered_buyers,no_of_products,no_of_products_mapped";
		 String sqlStatement = "SELECT SUM(no_of_registered_buyers) AS no_of_registered_buyers,SUM(no_of_products) AS no_of_products,SUM(no_of_products_mapped) as no_of_products_mapped FROM trade_matrix_report" ; 
		 List<Map<String, String>> rcData = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement,columnNames);
		 
		    Map<String, String> returnMapObj = rcData.get(0);
		    
		    
			if (returnMapObj.containsKey("no_of_registered_buyers")) {
				indexdata.setNoOfRegisteredBuyers(Long.parseLong(returnMapObj.get("no_of_registered_buyers")));	
			}
			if (returnMapObj.containsKey("no_of_products")) {
				indexdata.setNoOfProducts(Long.parseLong(returnMapObj.get("no_of_products")));	
			}
			
			if (returnMapObj.containsKey("no_of_products_mapped")) {
				indexdata.setNoOfProductsMapped(Long.parseLong(returnMapObj.get("no_of_products_mapped")));	
			}
			
			 columnNames = "product_purchase_request,product_purchase_amount";
			 sqlStatement = " SELECT SUM(product_purchase_request) AS product_purchase_request,SUM(product_purchase_amount) AS product_purchase_amount  FROM trade_matrix_report " + 
			 		" WHERE state_demography_id !=0 AND  district_demography_id !=0" ; 
			 List<Map<String, String>> rcData1 = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement,columnNames);
			  Map<String, String> returnMapObj2 = rcData1.get(0);
			  
			  if (returnMapObj2.containsKey("product_purchase_request")) {
					indexdata.setProductPurchaseRequest(Long.parseLong(returnMapObj2.get("product_purchase_request")));	
				}
			  
			  BigDecimal purchaseAmount = new BigDecimal(0);
			  
				if (returnMapObj2.containsKey("product_purchase_amount")) {
					purchaseAmount= purchaseAmount.add(new BigDecimal(returnMapObj2.get("product_purchase_amount")));
					indexdata.setProductPurchaseAmount(purchaseAmount);	
					
				}
			
		return indexdata;
	}
	

	@Override
	public void MpMartMatrixReport() {
		//NO of Product requirement AND its price
		List<MpMartMatrixReport> calculateNoOfProductPurchase =  mpMartReportDao.calculateNoOfProductPurchase();
		for (MpMartMatrixReport row : calculateNoOfProductPurchase) {
			mpMartReportDao.updateInsertReportData(row);
		}
		
		
		//2. Calculate NO of Product onBoarded	
		List<MpMartMatrixReport> calculateNoOfProductOnboarded =  mpMartReportDao.calculateNoOfProductOnboarded();
		for (MpMartMatrixReport row : calculateNoOfProductOnboarded) {
			mpMartReportDao.updateInsertReportData(row);
		}
		
		
		List<MpMartMatrixReport> calculateNoOfProductMappedWithSHG =  mpMartReportDao.calculateNoOfProductMappedWithSHG();
		for (MpMartMatrixReport row : calculateNoOfProductMappedWithSHG) {
			mpMartReportDao.updateInsertReportData(row);
		}
		
		//3.NO of Buyers
		List<MpMartMatrixReport> calculateNoOfBuyers =  mpMartReportDao.calculateNoOfBuyers();
		for (MpMartMatrixReport row : calculateNoOfBuyers) {
			mpMartReportDao.updateInsertReportData(row);
		}
		
	}

	

}
