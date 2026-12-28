package com.mapit.sup.dao;

import java.util.List;

import com.mapit.sup.entity.DashBoardMatrixReport;

public interface DashBordReportDAO {

	boolean updateInsertReportData(DashBoardMatrixReport row, Long sessionId);
	public boolean isDataExist(DashBoardMatrixReport row, Long sessionId);
	public boolean updateDashBoardMatrixReport(String updateSql);
	public boolean insertDashBoardMatrixReport(String insertMap);

	/* List<DashBoardMatrixReport> calculateSulmData(Long sessionId); */

	List<DashBoardMatrixReport> calculateSrlmData(Long sessionId);

	/* List<DashBoardMatrixReport> calculateSchoolData(Long sessionId); */

	List<DashBoardMatrixReport> calculateUniformOrderData(Long sessionId);

	/* List<DashBoardMatrixReport> calculateWCDData(Long sessionId); */
	List<DashBoardMatrixReport> calculateFilePaymentdata(Long sessionId);
	
	

}
