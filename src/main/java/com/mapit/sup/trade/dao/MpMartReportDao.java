package com.mapit.sup.trade.dao;

import java.util.List;

import com.mapit.sup.trade.entity.MpMartMatrixReport;



public interface MpMartReportDao {
	
	boolean updateInsertReportData(MpMartMatrixReport row);

	List<MpMartMatrixReport> calculateNoOfProductPurchase();

	List<MpMartMatrixReport> calculateNoOfProductOnboarded();
	
	List<MpMartMatrixReport> calculateNoOfProductMappedWithSHG();

	List<MpMartMatrixReport> calculateNoOfBuyers();

	boolean isDataExist(MpMartMatrixReport row);

	boolean insertDashBoardMatrixReport(String insertQuery);

	boolean updateDashBoardMatrixReport(String updateQuery);

}
