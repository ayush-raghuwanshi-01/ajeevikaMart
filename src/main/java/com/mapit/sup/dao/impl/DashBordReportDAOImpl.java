package com.mapit.sup.dao.impl;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.CannotAcquireLockException;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Repository;

import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.dao.DashBordReportDAO;
import com.mapit.sup.entity.DashBoardMatrixReport;




@Repository
public class DashBordReportDAOImpl implements DashBordReportDAO {
	
	public static final Logger logger = LoggerFactory.getLogger(DashBordReportDAOImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public boolean updateInsertReportData(DashBoardMatrixReport row, Long sessionId) {
		
		boolean isUpdate = false;
		String updateCompQuery = "";
        
		//Sulm data change
		updateCompQuery += (row.getSulmTotalShg()!= null && row.getSulmTotalShg() > 0)
				? " sulm_total_shg=" + row.getSulmTotalShg() +",": "";
		updateCompQuery += (row.getSulmIsInterestedForStiching()!= null && row.getSulmIsInterestedForStiching() > 0)
		? " sulm_is_interested_for_stiching=" + row.getSulmIsInterestedForStiching()+","
		: "";
		
		updateCompQuery += (row.getSulmApprovedShg()!= null && row.getSulmApprovedShg() > 0)
				? " sulm_approved_shg=" + row.getSulmApprovedShg()+","
				: "";

		updateCompQuery += (row.getSulmStichingCapacity()!= null && row.getSulmStichingCapacity() > 0)
				? " sulm_stiching_capacity=" + row.getSulmStichingCapacity()+","
				: "";
		
	    //School Data Modification
		updateCompQuery += (row.getSchoolTotal()!= null && row.getSchoolTotal() > 0)
				? " school_total=" + row.getSchoolTotal()+","
				: "";
		
		updateCompQuery += (row.getSchoolDataFinalized()!= null && row.getSchoolDataFinalized() > 0)
				? " school_data_finalized=" + row.getSchoolDataFinalized()+","
				: "";
				
		updateCompQuery += (row.getSchoolTotalOrder2020()!= null && row.getSchoolTotalOrder2020() > 0)
			? " school_total_order_2020=" + row.getSchoolTotalOrder2020()+","
			: "";
		updateCompQuery += (row.getBoys()!= null && row.getBoys() > 0)
				? " boys=" + row.getBoys()+","
				: "";
		updateCompQuery += (row.getGirls()!= null && row.getGirls() > 0)
				? " girls=" + row.getGirls()+","
				: "";
	
		
        //SRLM Data
		updateCompQuery += (row.getSrlmTotalShg()!= null && row.getSrlmTotalShg() > 0)
				? " srlm_total_shg=" + row.getSrlmTotalShg()+","
				: "";
		
		updateCompQuery += (row.getSrlmIsInterestedForStiching()!= null && row.getSrlmIsInterestedForStiching() > 0)
				? " srlm_is_interested_for_stiching=" + row.getSrlmIsInterestedForStiching()+","
				: "";
		updateCompQuery += (row.getSrlmApprovedShg()!= null && row.getSrlmApprovedShg() > 0)
				? " srlm_approved_shg=" + row.getSrlmApprovedShg()+","
				: "";
		
		updateCompQuery += (row.getSrlmStichingCapacity()!= null && row.getSrlmStichingCapacity() > 0)
				? " srlm_stiching_capacity=" + row.getSrlmStichingCapacity()+","
				: "";
		
		 //WCD Data
		updateCompQuery += (row.getWcdTotalShg()!= null && row.getWcdTotalShg() > 0)
				? " wcd_total_shg=" + row.getWcdTotalShg()+","
				: "";
		
		updateCompQuery += (row.getWcdIsInterestedForStiching()!= null && row.getWcdIsInterestedForStiching() > 0)
				? " wcd_is_interested_for_stiching=" + row.getWcdIsInterestedForStiching()+","
				: "";
		updateCompQuery += (row.getWcdApprovedShg()!= null && row.getWcdApprovedShg() > 0)
				? " wcd_approved_shg=" + row.getWcdApprovedShg()+","
				: "";
		
		updateCompQuery += (row.getWcdStichingCapacity()!= null && row.getWcdStichingCapacity() > 0)
				? " wcd_stiching_capacity=" + row.getWcdStichingCapacity()+","
				: "";

		updateCompQuery += (row.getSulm_work_order_created_total()!= null && row.getSulm_work_order_created_total() > 0)
				? " sulm_work_order_created_total=" + row.getSulm_work_order_created_total()+","
				: "";

		updateCompQuery += (row.getSulm_work_order_created_total_qty()!= null && row.getSulm_work_order_created_total_qty() > 0)
				? " sulm_work_order_created_total_qty=" + row.getSulm_work_order_created_total_qty()+","
				: "";
		
		updateCompQuery +=(row.getSulm_work_order_created_total_amt()!=null && (row.getSulm_work_order_created_total_amt().compareTo(BigDecimal.ZERO)==1))
				? " sulm_work_order_created_total_amt=" + row.getSulm_work_order_created_total_amt()+","
				: "";
	
		
		
		updateCompQuery += (row.getSrlm_work_order_created_total()!= null && row.getSrlm_work_order_created_total() > 0)
				? " srlm_work_order_created_total=" + row.getSrlm_work_order_created_total()+","
				: "";

		updateCompQuery += (row.getSrlm_work_order_created_total_qty()!= null && row.getSrlm_work_order_created_total_qty() > 0)
				? " srlm_work_order_created_total_qty=" + row.getSrlm_work_order_created_total_qty()+","
				: "";
		
		updateCompQuery += (row.getSrlm_work_order_created_total_amt()!=null && (row.getSrlm_work_order_created_total_amt().compareTo(BigDecimal.ZERO)==1))
				? " srlm_work_order_created_total_amt=" + row.getSrlm_work_order_created_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_work_order_created_total()!= null && row.getWcd_work_order_created_total() > 0)
				? " wcd_work_order_created_total=" + row.getWcd_work_order_created_total()+","
				: "";

		updateCompQuery += (row.getWcd_work_order_created_total_qty()!= null && row.getWcd_work_order_created_total_qty() > 0)
				? " wcd_work_order_created_total_qty=" + row.getWcd_work_order_created_total_qty()+","
				: "";
		
		updateCompQuery += (row.getWcd_work_order_created_total_amt()!=null && (row.getWcd_work_order_created_total_amt().compareTo(BigDecimal.ZERO)==1))
				? " wcd_work_order_created_total_amt=" + row.getWcd_work_order_created_total_amt()+","
				: "";
		
		updateCompQuery += (row.getSulm_advance_payment_approve_total()!= null && row.getSulm_advance_payment_approve_total()>0)
				? "sulm_advance_payment_approve_total=" + row.getSulm_advance_payment_approve_total()+","
				: "";

		updateCompQuery += (row.getSulm_advance_payment_approve_total_qty()!= null && row.getSulm_advance_payment_approve_total_qty()>0)
				? "sulm_advance_payment_approve_total_qty=" + row.getSulm_advance_payment_approve_total_qty()+","
				: "";
		
		updateCompQuery += (row.getSulm_advance_payment_approve_total_amt()!=null && (row.getSulm_advance_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_advance_payment_approve_total_amt=" + row.getSulm_advance_payment_approve_total_amt()+","
				: "";
		
		updateCompQuery += (row.getSulm_advance_payment_issued_total()!= null && row.getSulm_advance_payment_issued_total()>0)
				? "sulm_advance_payment_issued_total=" + row.getSulm_advance_payment_issued_total()+","
				: "";


		updateCompQuery += (row.getSulm_advance_payment_issued_total_qty()!= null && row.getSulm_advance_payment_issued_total_qty()>0)
				? "sulm_advance_payment_issued_total_qty=" + row.getSulm_advance_payment_issued_total_qty()+","
				: "";

		updateCompQuery += (row.getSulm_advance_payment_issued_total_amt()!=null && (row.getSulm_advance_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_advance_payment_issued_total_amt=" + row.getSulm_advance_payment_issued_total_amt()+","
				: "";
		
		updateCompQuery += (row.getSulm_advance_payment_inprocess()!= null && row.getSulm_advance_payment_inprocess()>0)
				? "sulm_advance_payment_inprocess=" + row.getSulm_advance_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getSulm_advance_payment_inprocess_total_amt()!=null &&(row.getSulm_advance_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_advance_payment_inprocess_total_amt=" + row.getSulm_advance_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_advance_payment_success()!= null && row.getSulm_advance_payment_success()>0)
				? "sulm_advance_payment_success=" + row.getSulm_advance_payment_success()+","
				: "";

		updateCompQuery += (row.getSulm_advance_payment_success_total_amt() !=null && (row.getSulm_advance_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_advance_payment_success_total_amt=" + row.getSulm_advance_payment_success_total_amt()+","
				: "";
		
		updateCompQuery += (row.getSulm_advance_payment_failed()!= null && row.getSulm_advance_payment_failed()>0)
				? "sulm_advance_payment_failed=" + row.getSulm_advance_payment_failed()+","
				: "";

		updateCompQuery += (row.getSulm_advance_payment_failed_total_amt()!=null && (row.getSulm_advance_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_advance_payment_failed_total_amt=" + row.getSulm_advance_payment_failed_total_amt()+","
				: "";
		updateCompQuery += (row.getSulm_intermediate_payment_approve_total()!= null && row.getSulm_intermediate_payment_approve_total()>0)
				? "sulm_intermediate_payment_approve_total=" + row.getSulm_intermediate_payment_approve_total()+","
				: "";

		updateCompQuery += (row.getSulm_intermediate_payment_approve_total_qty()!= null && row.getSulm_intermediate_payment_approve_total_qty()>0)
				? "sulm_intermediate_payment_approve_total_qty=" + row.getSulm_intermediate_payment_approve_total_qty()+","
				: "";
		
		updateCompQuery += (row.getSulm_intermediate_payment_approve_total_amt()!=null && (row.getSulm_intermediate_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_intermediate_payment_approve_total_amt=" + row.getSulm_intermediate_payment_approve_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_intermediate_payment_issued_total()!= null && row.getSulm_intermediate_payment_issued_total()>0)
				? "sulm_intermediate_payment_issued_total=" + row.getSulm_intermediate_payment_issued_total()+","
				: "";


		updateCompQuery += (row.getSulm_intermediate_payment_issued_total_qty()!= null && row.getSulm_intermediate_payment_issued_total_qty()>0)
				? "sulm_intermediate_payment_issued_total_qty=" + row.getSulm_intermediate_payment_issued_total_qty()+","
				: "";

		updateCompQuery += (row.getSulm_intermediate_payment_issued_total_amt()!=null && (row.getSulm_intermediate_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_intermediate_payment_issued_total_amt=" + row.getSulm_intermediate_payment_issued_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_intermediate_payment_inprocess()!= null && row.getSulm_intermediate_payment_inprocess()>0)
				? "sulm_intermediate_payment_inprocess=" + row.getSulm_intermediate_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getSulm_intermediate_payment_inprocess_total_amt()!=null &&(row.getSulm_intermediate_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_intermediate_payment_inprocess_total_amt=" + row.getSulm_intermediate_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_intermediate_payment_success()!= null && row.getSulm_intermediate_payment_success()>0)
				? "sulm_intermediate_payment_success=" + row.getSulm_intermediate_payment_success()+","
				: "";

		updateCompQuery += (row.getSulm_intermediate_payment_success_total_amt() !=null && (row.getSulm_intermediate_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_intermediate_payment_success_total_amt=" + row.getSulm_intermediate_payment_success_total_amt()+","
				: "";
		
		updateCompQuery += (row.getSulm_intermediate_payment_failed()!= null && row.getSulm_intermediate_payment_failed()>0)
				? "sulm_intermediate_payment_failed=" + row.getSulm_intermediate_payment_failed()+","
				: "";

		updateCompQuery += (row.getSulm_intermediate_payment_failed_total_amt()!=null && (row.getSulm_intermediate_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_intermediate_payment_failed_total_amt=" + row.getSulm_intermediate_payment_failed_total_amt()+","
				: "";
		
		
		       updateCompQuery += (row.getSulm_final_payment_approve_total()!= null && row.getSulm_final_payment_approve_total()>0)
				? "sulm_final_payment_approve_total=" + row.getSulm_final_payment_approve_total()+","
				: "";

				updateCompQuery += (row.getSulm_final_payment_approve_total_qty()!= null && row.getSulm_final_payment_approve_total_qty()>0)
				? "sulm_final_payment_approve_total_qty=" + row.getSulm_final_payment_approve_total_qty()+","
				: "";

				updateCompQuery += (row.getSulm_final_payment_approve_total_amt()!=null && (row.getSulm_final_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_final_payment_approve_total_amt=" + row.getSulm_final_payment_approve_total_amt()+","
				: "";


				updateCompQuery += (row.getSulm_final_payment_issued_total()!= null && row.getSulm_final_payment_issued_total()>0)
				? "sulm_final_payment_issued_total=" + row.getSulm_final_payment_issued_total()+","
				: "";


				updateCompQuery += (row.getSulm_final_payment_issued_total_qty()!= null && row.getSulm_final_payment_issued_total_qty()>0)
				? "sulm_final_payment_issued_total_qty=" + row.getSulm_final_payment_issued_total_qty()+","
				: "";

				updateCompQuery += (row.getSulm_final_payment_issued_total_amt()!=null && (row.getSulm_final_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_final_payment_issued_total_amt=" + row.getSulm_final_payment_issued_total_amt()+","
				: "";

		
		updateCompQuery += (row.getSulm_final_payment_inprocess()!= null && row.getSulm_final_payment_inprocess()>0)
				? "sulm_final_payment_inprocess=" + row.getSulm_final_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getSulm_final_payment_inprocess_total_amt()!=null &&(row.getSulm_final_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_final_payment_inprocess_total_amt=" + row.getSulm_final_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_final_payment_success()!= null && row.getSulm_final_payment_success()>0)
				? "sulm_final_payment_success=" + row.getSulm_final_payment_success()+","
				: "";

		updateCompQuery += (row.getSulm_final_payment_success_total_amt() !=null && (row.getSulm_final_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_final_payment_success_total_amt=" + row.getSulm_final_payment_success_total_amt()+","
				: "";
		
		updateCompQuery += (row.getSulm_final_payment_failed()!= null && row.getSulm_final_payment_failed()>0)
				? "sulm_final_payment_failed=" + row.getSulm_final_payment_failed()+","
				: "";

		updateCompQuery += (row.getSulm_final_payment_failed_total_amt()!=null && (row.getSulm_final_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_final_payment_failed_total_amt=" + row.getSulm_final_payment_failed_total_amt()+","
				: "";


		updateCompQuery += (row.getSrlm_advance_payment_approve_total()!= null && row.getSrlm_advance_payment_approve_total()>0)
				? "srlm_advance_payment_approve_total=" + row.getSrlm_advance_payment_approve_total()+","
				: "";

		updateCompQuery += (row.getSrlm_advance_payment_approve_total_qty()!= null && row.getSrlm_advance_payment_approve_total_qty()>0)
				? "srlm_advance_payment_approve_total_qty=" + row.getSrlm_advance_payment_approve_total_qty()+","
				: "";
		
		updateCompQuery += (row.getSrlm_advance_payment_approve_total_amt() !=null && (row.getSrlm_advance_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_advance_payment_approve_total_amt=" + row.getSrlm_advance_payment_approve_total_amt()+","
				: "";
		

		updateCompQuery += (row.getSrlm_advance_payment_issued_total()!= null && row.getSrlm_advance_payment_issued_total()>0)
				? "srlm_advance_payment_issued_total=" + row.getSrlm_advance_payment_issued_total()+","
				: "";


		updateCompQuery += (row.getSrlm_advance_payment_issued_total_qty()!= null && row.getSrlm_advance_payment_issued_total_qty()>0)
				? "srlm_advance_payment_issued_total_qty=" + row.getSrlm_advance_payment_issued_total_qty()+","
				: "";

		updateCompQuery += (row.getSrlm_advance_payment_issued_total_amt() !=null && (row.getSrlm_advance_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_advance_payment_issued_total_amt=" + row.getSrlm_advance_payment_issued_total_amt()+","
				: "";
		

		updateCompQuery += (row.getSrlm_advance_payment_inprocess()!= null && row.getSrlm_advance_payment_inprocess()>0)
				? "srlm_advance_payment_inprocess=" + row.getSrlm_advance_payment_inprocess()+","
				: "";


		updateCompQuery += (row.getSrlm_advance_payment_inprocess_total_amt()!=null && (row.getSrlm_advance_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_advance_payment_inprocess_total_amt=" + row.getSrlm_advance_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSrlm_advance_payment_success()!= null && row.getSrlm_advance_payment_success()>0)
				? "srlm_advance_payment_success=" + row.getSrlm_advance_payment_success()+","
				: "";

		updateCompQuery += (row.getSrlm_advance_payment_success_total_amt()!=null && (row.getSrlm_advance_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_advance_payment_success_total_amt=" + row.getSrlm_advance_payment_success_total_amt()+","
				: "";
		
		updateCompQuery += (row.getSrlm_advance_payment_failed()!= null && row.getSrlm_advance_payment_failed()>0)
				? "srlm_advance_payment_failed=" + row.getSrlm_advance_payment_failed()+","
				: "";

		updateCompQuery += (row.getSrlm_advance_payment_failed_total_amt()!=null && (row.getSrlm_advance_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1)) 
				? "srlm_advance_payment_failed_total_amt=" + row.getSrlm_advance_payment_failed_total_amt()+","
				: "";


		updateCompQuery += (row.getSrlm_intermediate_payment_approve_total()!= null && row.getSrlm_intermediate_payment_approve_total()>0)
				? "srlm_intermediate_payment_approve_total=" + row.getSrlm_intermediate_payment_approve_total()+","
				: "";

		updateCompQuery += (row.getSrlm_intermediate_payment_approve_total_qty()!= null && row.getSrlm_intermediate_payment_approve_total_qty()>0)
				? "srlm_intermediate_payment_approve_total_qty=" + row.getSrlm_intermediate_payment_approve_total_qty()+","
				: "";
		
		updateCompQuery += (row.getSrlm_intermediate_payment_approve_total_amt()!=null && (row.getSrlm_intermediate_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_intermediate_payment_approve_total_amt=" + row.getSrlm_intermediate_payment_approve_total_amt()+","
				: "";

		updateCompQuery += (row.getSrlm_intermediate_payment_issued_total()!= null && row.getSrlm_intermediate_payment_issued_total()>0)
				? "srlm_intermediate_payment_issued_total=" + row.getSrlm_intermediate_payment_issued_total()+","
				: "";


		updateCompQuery += (row.getSrlm_intermediate_payment_issued_total_qty()!= null && row.getSrlm_intermediate_payment_issued_total_qty()>0)
				? "srlm_intermediate_payment_issued_total_qty=" + row.getSrlm_intermediate_payment_issued_total_qty()+","
				: "";

		updateCompQuery += (row.getSrlm_intermediate_payment_issued_total_amt()!=null && (row.getSrlm_intermediate_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_intermediate_payment_issued_total_amt=" + row.getSrlm_intermediate_payment_issued_total_amt()+","
				: "";
		
		
		updateCompQuery += (row.getSrlm_intermediate_payment_inprocess()!= null && row.getSrlm_intermediate_payment_inprocess()>0)
				? "srlm_intermediate_payment_inprocess=" + row.getSrlm_intermediate_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getSrlm_intermediate_payment_inprocess_total_amt()!=null &&(row.getSrlm_intermediate_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_intermediate_payment_inprocess_total_amt=" + row.getSrlm_intermediate_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSrlm_intermediate_payment_success()!= null && row.getSrlm_intermediate_payment_success()>0)
				? "srlm_intermediate_payment_success=" + row.getSrlm_intermediate_payment_success()+","
				: "";

		updateCompQuery += (row.getSrlm_intermediate_payment_success_total_amt() !=null && (row.getSrlm_intermediate_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_intermediate_payment_success_total_amt=" + row.getSrlm_intermediate_payment_success_total_amt()+","
				: "";
		
		updateCompQuery += (row.getSrlm_intermediate_payment_failed()!= null && row.getSrlm_intermediate_payment_failed()>0)
				? "srlm_intermediate_payment_failed=" + row.getSrlm_intermediate_payment_failed()+","
				: "";

		updateCompQuery += (row.getSrlm_intermediate_payment_failed_total_amt()!=null && (row.getSrlm_intermediate_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_intermediate_payment_failed_total_amt=" + row.getSrlm_intermediate_payment_failed_total_amt()+","
				: "";
		
        updateCompQuery += (row.getSrlm_final_payment_approve_total()!= null && row.getSrlm_final_payment_approve_total()>0)
		? "srlm_final_payment_approve_total=" + row.getSrlm_final_payment_approve_total()+","
		: "";

		updateCompQuery += (row.getSrlm_final_payment_approve_total_qty()!= null && row.getSrlm_final_payment_approve_total_qty()>0)
		? "srlm_final_payment_approve_total_qty=" + row.getSrlm_final_payment_approve_total_qty()+","
		: "";

		updateCompQuery += (row.getSrlm_final_payment_approve_total_amt()!=null && (row.getSrlm_final_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
		? "srlm_final_payment_approve_total_amt=" + row.getSrlm_final_payment_approve_total_amt()+","
		: "";


		updateCompQuery += (row.getSrlm_final_payment_issued_total()!= null && row.getSrlm_final_payment_issued_total()>0)
		? "srlm_final_payment_issued_total=" + row.getSrlm_final_payment_issued_total()+","
		: "";


		updateCompQuery += (row.getSrlm_final_payment_issued_total_qty()!= null && row.getSrlm_final_payment_issued_total_qty()>0)
		? "srlm_final_payment_issued_total_qty=" + row.getSrlm_final_payment_issued_total_qty()+","
		: "";

		updateCompQuery += (row.getSrlm_final_payment_issued_total_amt()!=null && (row.getSrlm_final_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
		? "srlm_final_payment_issued_total_amt=" + row.getSrlm_final_payment_issued_total_amt()+","
		: "";

		updateCompQuery += (row.getSrlm_final_payment_inprocess()!= null && row.getSrlm_final_payment_inprocess()>0)
				? "srlm_final_payment_inprocess=" + row.getSrlm_final_payment_inprocess()+","
				: "";

		updateCompQuery +=  (row.getSrlm_final_payment_inprocess_total_amt()!=null &&(row.getSrlm_final_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_final_payment_inprocess_total_amt=" + row.getSrlm_final_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSrlm_final_payment_success()!= null && row.getSrlm_final_payment_success()>0)
				? "srlm_final_payment_success=" + row.getSrlm_final_payment_success()+","
				: "";

		updateCompQuery += (row.getSrlm_final_payment_success_total_amt() !=null && (row.getSrlm_final_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_final_payment_success_total_amt=" + row.getSrlm_final_payment_success_total_amt()+","
				: "";
		
		updateCompQuery += (row.getSrlm_final_payment_failed()!= null && row.getSrlm_final_payment_failed()>0)
				? "srlm_final_payment_failed=" + row.getSrlm_final_payment_failed()+","
				: "";

		updateCompQuery += (row.getSrlm_final_payment_failed_total_amt()!=null && (row.getSrlm_final_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_final_payment_failed_total_amt=" + row.getSrlm_final_payment_failed_total_amt()+","
				: "";
		
		updateCompQuery += (row.getWcd_advance_payment_approve_total()!= null && row.getWcd_advance_payment_approve_total()>0)
				? "wcd_advance_payment_approve_total=" + row.getWcd_advance_payment_approve_total()+","
				: "";

		updateCompQuery += (row.getWcd_advance_payment_approve_total_qty()!= null && row.getWcd_advance_payment_approve_total_qty()>0)
				? "wcd_advance_payment_approve_total_qty=" + row.getWcd_advance_payment_approve_total_qty()+","
				: "";
		
		updateCompQuery += (row.getWcd_advance_payment_approve_total_amt()!=null && (row.getWcd_advance_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1)) 
				? "wcd_advance_payment_approve_total_amt=" + row.getWcd_advance_payment_approve_total_amt()+","
				: "";
		
		updateCompQuery += (row.getWcd_advance_payment_issued_total()!= null && row.getWcd_advance_payment_issued_total()>0)
				? "wcd_advance_payment_issued_total=" + row.getWcd_advance_payment_issued_total()+","
				: "";


		updateCompQuery += (row.getWcd_advance_payment_issued_total_qty()!= null && row.getWcd_advance_payment_issued_total_qty()>0)
				? "wcd_advance_payment_issued_total_qty=" + row.getWcd_advance_payment_issued_total_qty()+","
				: "";

		updateCompQuery += (row.getWcd_advance_payment_issued_total_amt()!=null && (row.getWcd_advance_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_advance_payment_issued_total_amt=" + row.getWcd_advance_payment_issued_total_amt()+","
				: "";
		
		updateCompQuery += (row.getWcd_advance_payment_inprocess()!= null && row.getWcd_advance_payment_inprocess()>0)
				? "wcd_advance_payment_inprocess=" + row.getWcd_advance_payment_inprocess()+","
				: "";


		updateCompQuery += (row.getWcd_advance_payment_inprocess_total_amt()!=null && (row.getWcd_advance_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_advance_payment_inprocess_total_amt=" + row.getWcd_advance_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_advance_payment_success()!= null && row.getWcd_advance_payment_success()>0)
				? "wcd_advance_payment_success=" + row.getWcd_advance_payment_success()+","
				: "";

		updateCompQuery += (row.getWcd_advance_payment_success_total_amt()!=null && (row.getWcd_advance_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_advance_payment_success_total_amt=" + row.getWcd_advance_payment_success_total_amt()+","
				: "";
		
		updateCompQuery += (row.getWcd_advance_payment_failed()!= null && row.getWcd_advance_payment_failed()>0)
				? "wcd_advance_payment_failed=" + row.getWcd_advance_payment_failed()+","
				: "";

		updateCompQuery += (row.getWcd_advance_payment_failed_total_amt()!=null && (row.getWcd_advance_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_advance_payment_failed_total_amt=" + row.getWcd_advance_payment_failed_total_amt()+","
				: "";


		updateCompQuery += (row.getWcd_intermediate_payment_approve_total()!= null && row.getWcd_intermediate_payment_approve_total()>0)
				? "wcd_intermediate_payment_approve_total=" + row.getWcd_intermediate_payment_approve_total()+","
				: "";

		updateCompQuery += (row.getWcd_intermediate_payment_approve_total_qty()!= null && row.getWcd_intermediate_payment_approve_total_qty()>0)
				? "wcd_intermediate_payment_approve_total_qty=" + row.getWcd_intermediate_payment_approve_total_qty()+","
				: "";
		
		updateCompQuery += (row.getWcd_intermediate_payment_approve_total_amt()!=null && (row.getWcd_intermediate_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_intermediate_payment_approve_total_amt=" + row.getWcd_intermediate_payment_approve_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_intermediate_payment_issued_total()!= null && row.getWcd_intermediate_payment_issued_total()>0)
				? "wcd_intermediate_payment_issued_total=" + row.getWcd_intermediate_payment_issued_total()+","
				: "";


		updateCompQuery += (row.getWcd_intermediate_payment_issued_total_qty()!= null && row.getWcd_intermediate_payment_issued_total_qty()>0)
				? "wcd_intermediate_payment_issued_total_qty=" + row.getWcd_intermediate_payment_issued_total_qty()+","
				: "";

		updateCompQuery += (row.getWcd_intermediate_payment_issued_total_amt()!=null && (row.getWcd_intermediate_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_intermediate_payment_issued_total_amt=" + row.getWcd_intermediate_payment_issued_total_amt()+","
				: "";
		
		
		updateCompQuery += (row.getWcd_intermediate_payment_inprocess()!= null && row.getWcd_intermediate_payment_inprocess()>0)
				? "wcd_intermediate_payment_inprocess=" + row.getWcd_intermediate_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getWcd_intermediate_payment_inprocess_total_amt()!=null &&(row.getWcd_intermediate_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_intermediate_payment_inprocess_total_amt=" + row.getWcd_intermediate_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_intermediate_payment_success()!= null && row.getWcd_intermediate_payment_success()>0)
				? "wcd_intermediate_payment_success=" + row.getWcd_intermediate_payment_success()+","
				: "";

		updateCompQuery += (row.getWcd_intermediate_payment_success_total_amt() !=null && (row.getWcd_intermediate_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_intermediate_payment_success_total_amt=" + row.getWcd_intermediate_payment_success_total_amt()+","
				: "";
		
		updateCompQuery += (row.getWcd_intermediate_payment_failed()!= null && row.getWcd_intermediate_payment_failed()>0)
				? "wcd_intermediate_payment_failed=" + row.getWcd_intermediate_payment_failed()+","
				: "";

		updateCompQuery += (row.getWcd_intermediate_payment_failed_total_amt()!=null && (row.getWcd_intermediate_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_intermediate_payment_failed_total_amt=" + row.getWcd_intermediate_payment_failed_total_amt()+","
				: "";

		
		
		updateCompQuery += (row.getWcd_final_payment_approve_total()!= null && row.getWcd_final_payment_approve_total()>0)
				? "wcd_final_payment_approve_total=" + row.getWcd_final_payment_approve_total()+","
				: "";

				updateCompQuery += (row.getWcd_final_payment_approve_total_qty()!= null && row.getWcd_final_payment_approve_total_qty()>0)
				? "wcd_final_payment_approve_total_qty=" + row.getWcd_final_payment_approve_total_qty()+","
				: "";

				updateCompQuery += (row.getWcd_final_payment_approve_total_amt()!=null && (row.getWcd_final_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_final_payment_approve_total_amt=" + row.getWcd_final_payment_approve_total_amt()+","
				: "";


				updateCompQuery += (row.getWcd_final_payment_issued_total()!= null && row.getWcd_final_payment_issued_total()>0)
				? "wcd_final_payment_issued_total=" + row.getWcd_final_payment_issued_total()+","
				: "";


				updateCompQuery += (row.getWcd_final_payment_issued_total_qty()!= null && row.getWcd_final_payment_issued_total_qty()>0)
				? "wcd_final_payment_issued_total_qty=" + row.getWcd_final_payment_issued_total_qty()+","
				: "";

				updateCompQuery += (row.getWcd_final_payment_issued_total_amt()!=null && (row.getWcd_final_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_final_payment_issued_total_amt=" + row.getWcd_final_payment_issued_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_final_payment_inprocess()!= null && row.getWcd_final_payment_inprocess()>0)
				? "wcd_final_payment_inprocess=" + row.getWcd_final_payment_inprocess()+","
				: "";

		updateCompQuery +=  (row.getWcd_final_payment_inprocess_total_amt()!=null &&(row.getWcd_final_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_final_payment_inprocess_total_amt=" + row.getWcd_final_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_final_payment_success()!= null && row.getWcd_final_payment_success()>0)
				? "wcd_final_payment_success=" + row.getWcd_final_payment_success()+","
				: "";

		updateCompQuery += (row.getWcd_final_payment_success_total_amt() !=null && (row.getWcd_final_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_final_payment_success_total_amt=" + row.getWcd_final_payment_success_total_amt()+","
				: "";
		
		updateCompQuery += (row.getWcd_final_payment_failed()!= null && row.getWcd_final_payment_failed()>0)
				? "wcd_final_payment_failed=" + row.getWcd_final_payment_failed()+","
				: "";

		updateCompQuery += (row.getWcd_final_payment_failed_total_amt()!=null && (row.getWcd_final_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_final_payment_failed_total_amt=" + row.getWcd_final_payment_failed_total_amt()+","
				: "";
		
		/**********************Till Total calculated from file******************/
		updateCompQuery += (row.getSulm_till_advance_payment_approve_total()!= null && row.getSulm_till_advance_payment_approve_total()>0)
				? "sulm_till_advance_payment_approve_total=" + row.getSulm_till_advance_payment_approve_total()+","
				: "";

		updateCompQuery += (row.getSulm_till_advance_payment_approve_total_qty()!= null && row.getSulm_till_advance_payment_approve_total_qty()>0)
				? "sulm_till_advance_payment_approve_total_qty=" + row.getSulm_till_advance_payment_approve_total_qty()+","
				: "";

		updateCompQuery += (row.getSulm_till_advance_payment_approve_total_amt()!=null && (row.getSulm_till_advance_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_advance_payment_approve_total_amt=" + row.getSulm_till_advance_payment_approve_total_amt()+","
				: "";


		updateCompQuery += (row.getSulm_till_advance_payment_issued_total()!= null && row.getSulm_till_advance_payment_issued_total()>0)
				? "sulm_till_advance_payment_issued_total=" + row.getSulm_till_advance_payment_issued_total()+","
				: "";


		updateCompQuery += (row.getSulm_till_advance_payment_issued_total_qty()!= null && row.getSulm_till_advance_payment_issued_total_qty()>0)
				? "sulm_till_advance_payment_issued_total_qty=" + row.getSulm_till_advance_payment_issued_total_qty()+","
				: "";

		updateCompQuery += (row.getSulm_till_advance_payment_issued_total_amt()!=null && (row.getSulm_till_advance_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_advance_payment_issued_total_amt=" + row.getSulm_till_advance_payment_issued_total_amt()+","
				: "";

		
		updateCompQuery += (row.getSulm_till_intermediate_payment_approve_total()!= null && row.getSulm_till_intermediate_payment_approve_total()>0)
				? "sulm_till_intermediate_payment_approve_total=" + row.getSulm_till_intermediate_payment_approve_total()+","
				: "";

				updateCompQuery += (row.getSulm_till_intermediate_payment_approve_total_qty()!= null && row.getSulm_till_intermediate_payment_approve_total_qty()>0)
				? "sulm_till_intermediate_payment_approve_total_qty=" + row.getSulm_till_intermediate_payment_approve_total_qty()+","
				: "";

				updateCompQuery += (row.getSulm_till_intermediate_payment_approve_total_amt()!=null && (row.getSulm_till_intermediate_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_intermediate_payment_approve_total_amt=" + row.getSulm_till_intermediate_payment_approve_total_amt()+","
				: "";


				updateCompQuery += (row.getSulm_till_intermediate_payment_issued_total()!= null && row.getSulm_till_intermediate_payment_issued_total()>0)
				? "sulm_till_intermediate_payment_issued_total=" + row.getSulm_till_intermediate_payment_issued_total()+","
				: "";


				updateCompQuery += (row.getSulm_till_intermediate_payment_issued_total_qty()!= null && row.getSulm_till_intermediate_payment_issued_total_qty()>0)
				? "sulm_till_intermediate_payment_issued_total_qty=" + row.getSulm_till_intermediate_payment_issued_total_qty()+","
				: "";

				updateCompQuery += (row.getSulm_till_intermediate_payment_issued_total_amt()!=null && (row.getSulm_till_intermediate_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_intermediate_payment_issued_total_amt=" + row.getSulm_till_intermediate_payment_issued_total_amt()+","
				: "";


				updateCompQuery += (row.getSulm_till_final_payment_approve_total()!= null && row.getSulm_till_final_payment_approve_total()>0)
						? "sulm_till_final_payment_approve_total=" + row.getSulm_till_final_payment_approve_total()+","
						: "";

						updateCompQuery += (row.getSulm_till_final_payment_approve_total_qty()!= null && row.getSulm_till_final_payment_approve_total_qty()>0)
						? "sulm_till_final_payment_approve_total_qty=" + row.getSulm_till_final_payment_approve_total_qty()+","
						: "";

						updateCompQuery += (row.getSulm_till_final_payment_approve_total_amt()!=null && (row.getSulm_till_final_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
						? "sulm_till_final_payment_approve_total_amt=" + row.getSulm_till_final_payment_approve_total_amt()+","
						: "";


						updateCompQuery += (row.getSulm_till_final_payment_issued_total()!= null && row.getSulm_till_final_payment_issued_total()>0)
						? "sulm_till_final_payment_issued_total=" + row.getSulm_till_final_payment_issued_total()+","
						: "";


						updateCompQuery += (row.getSulm_till_final_payment_issued_total_qty()!= null && row.getSulm_till_final_payment_issued_total_qty()>0)
						? "sulm_till_final_payment_issued_total_qty=" + row.getSulm_till_final_payment_issued_total_qty()+","
						: "";

						updateCompQuery += (row.getSulm_till_final_payment_issued_total_amt()!=null && (row.getSulm_till_final_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
						? "sulm_till_final_payment_issued_total_amt=" + row.getSulm_till_final_payment_issued_total_amt()+","
						: "";


				
				
				
				
				
		updateCompQuery += (row.getSulm_till_advance_payment_inprocess()!= null && row.getSulm_till_advance_payment_inprocess()>0)
				? "sulm_till_advance_payment_inprocess=" + row.getSulm_till_advance_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getSulm_till_advance_payment_inprocess_total_amt()!=null &&(row.getSulm_till_advance_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_advance_payment_inprocess_total_amt=" + row.getSulm_till_advance_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_till_advance_payment_success()!= null && row.getSulm_till_advance_payment_success()>0)
				? "sulm_till_advance_payment_success=" + row.getSulm_till_advance_payment_success()+","
				: "";

		updateCompQuery += (row.getSulm_till_advance_payment_success_total_amt() !=null && (row.getSulm_till_advance_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_advance_payment_success_total_amt=" + row.getSulm_till_advance_payment_success_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_till_advance_payment_failed()!= null && row.getSulm_till_advance_payment_failed()>0)
				? "sulm_till_advance_payment_failed=" + row.getSulm_till_advance_payment_failed()+","
				: "";

		updateCompQuery += (row.getSulm_till_advance_payment_failed_total_amt()!=null && (row.getSulm_till_advance_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_advance_payment_failed_total_amt=" + row.getSulm_till_advance_payment_failed_total_amt()+","
				: "";
		updateCompQuery += (row.getSulm_till_intermediate_payment_inprocess()!= null && row.getSulm_till_intermediate_payment_inprocess()>0)
				? "sulm_till_intermediate_payment_inprocess=" + row.getSulm_till_intermediate_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getSulm_till_intermediate_payment_inprocess_total_amt()!=null &&(row.getSulm_till_intermediate_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_intermediate_payment_inprocess_total_amt=" + row.getSulm_till_intermediate_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_till_intermediate_payment_success()!= null && row.getSulm_till_intermediate_payment_success()>0)
				? "sulm_till_intermediate_payment_success=" + row.getSulm_till_intermediate_payment_success()+","
				: "";

		updateCompQuery += (row.getSulm_till_intermediate_payment_success_total_amt() !=null && (row.getSulm_till_intermediate_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_intermediate_payment_success_total_amt=" + row.getSulm_till_intermediate_payment_success_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_till_intermediate_payment_failed()!= null && row.getSulm_till_intermediate_payment_failed()>0)
				? "sulm_till_intermediate_payment_failed=" + row.getSulm_till_intermediate_payment_failed()+","
				: "";

		updateCompQuery += (row.getSulm_till_intermediate_payment_failed_total_amt()!=null && (row.getSulm_till_intermediate_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_intermediate_payment_failed_total_amt=" + row.getSulm_till_intermediate_payment_failed_total_amt()+","
				: "";
		updateCompQuery += (row.getSulm_till_final_payment_inprocess()!= null && row.getSulm_till_final_payment_inprocess()>0)
				? "sulm_till_final_payment_inprocess=" + row.getSulm_till_final_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getSulm_till_final_payment_inprocess_total_amt()!=null &&(row.getSulm_till_final_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_final_payment_inprocess_total_amt=" + row.getSulm_till_final_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_till_final_payment_success()!= null && row.getSulm_till_final_payment_success()>0)
				? "sulm_till_final_payment_success=" + row.getSulm_final_payment_success()+","
				: "";

		updateCompQuery += (row.getSulm_till_final_payment_success_total_amt() !=null && (row.getSulm_till_final_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_final_payment_success_total_amt=" + row.getSulm_till_final_payment_success_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_till_final_payment_failed()!= null && row.getSulm_till_final_payment_failed()>0)
				? "sulm_till_final_payment_failed=" + row.getSulm_final_payment_failed()+","
				: "";

		updateCompQuery += (row.getSulm_till_final_payment_failed_total_amt()!=null && (row.getSulm_till_final_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "sulm_till_final_payment_failed_total_amt=" + row.getSulm_till_final_payment_failed_total_amt()+","
				: "";

		
		
		
		
		updateCompQuery += (row.getSrlm_till_advance_payment_approve_total()!= null && row.getSrlm_till_advance_payment_approve_total()>0)
				? "srlm_till_advance_payment_approve_total=" + row.getSrlm_till_advance_payment_approve_total()+","
				: "";

		updateCompQuery += (row.getSrlm_till_advance_payment_approve_total_qty()!= null && row.getSrlm_till_advance_payment_approve_total_qty()>0)
				? "srlm_till_advance_payment_approve_total_qty=" + row.getSrlm_till_advance_payment_approve_total_qty()+","
				: "";

		updateCompQuery += (row.getSrlm_till_advance_payment_approve_total_amt()!=null && (row.getSrlm_till_advance_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_advance_payment_approve_total_amt=" + row.getSrlm_till_advance_payment_approve_total_amt()+","
				: "";


		updateCompQuery += (row.getSrlm_till_advance_payment_issued_total()!= null && row.getSrlm_till_advance_payment_issued_total()>0)
				? "srlm_till_advance_payment_issued_total=" + row.getSrlm_till_advance_payment_issued_total()+","
				: "";


		       updateCompQuery += (row.getSrlm_till_advance_payment_issued_total_qty()!= null && row.getSrlm_till_advance_payment_issued_total_qty()>0)
				? "srlm_till_advance_payment_issued_total_qty=" + row.getSrlm_till_advance_payment_issued_total_qty()+","
				: "";

		        updateCompQuery += (row.getSrlm_till_advance_payment_issued_total_amt()!=null && (row.getSrlm_till_advance_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_advance_payment_issued_total_amt=" + row.getSrlm_till_advance_payment_issued_total_amt()+","
				: "";


		       updateCompQuery += (row.getSrlm_till_intermediate_payment_approve_total()!= null && row.getSrlm_till_intermediate_payment_approve_total()>0)
				? "srlm_till_intermediate_payment_approve_total=" + row.getSrlm_till_intermediate_payment_approve_total()+","
				: "";

				updateCompQuery += (row.getSrlm_till_intermediate_payment_approve_total_qty()!= null && row.getSrlm_till_intermediate_payment_approve_total_qty()>0)
				? "srlm_till_intermediate_payment_approve_total_qty=" + row.getSrlm_till_intermediate_payment_approve_total_qty()+","
				: "";

				updateCompQuery += (row.getSrlm_till_intermediate_payment_approve_total_amt()!=null && (row.getSrlm_till_intermediate_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_intermediate_payment_approve_total_amt=" + row.getSrlm_till_intermediate_payment_approve_total_amt()+","
				: "";


				updateCompQuery += (row.getSrlm_till_intermediate_payment_issued_total()!= null && row.getSrlm_till_intermediate_payment_issued_total()>0)
				? "srlm_till_intermediate_payment_issued_total=" + row.getSrlm_till_intermediate_payment_issued_total()+","
				: "";


				updateCompQuery += (row.getSrlm_till_intermediate_payment_issued_total_qty()!= null && row.getSrlm_till_intermediate_payment_issued_total_qty()>0)
				? "srlm_till_intermediate_payment_issued_total_qty=" + row.getSrlm_till_intermediate_payment_issued_total_qty()+","
				: "";

				updateCompQuery += (row.getSrlm_till_intermediate_payment_issued_total_amt()!=null && (row.getSrlm_till_intermediate_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_intermediate_payment_issued_total_amt=" + row.getSrlm_till_intermediate_payment_issued_total_amt()+","
				: "";

				
				updateCompQuery += (row.getSrlm_till_final_payment_approve_total()!= null && row.getSrlm_till_final_payment_approve_total()>0)
						? "srlm_till_final_payment_approve_total=" + row.getSrlm_till_final_payment_approve_total()+","
						: "";

						updateCompQuery += (row.getSrlm_till_final_payment_approve_total_qty()!= null && row.getSrlm_till_final_payment_approve_total_qty()>0)
						? "srlm_till_final_payment_approve_total_qty=" + row.getSrlm_till_final_payment_approve_total_qty()+","
						: "";

						updateCompQuery += (row.getSrlm_till_final_payment_approve_total_amt()!=null && (row.getSrlm_till_final_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
						? "srlm_till_final_payment_approve_total_amt=" + row.getSrlm_till_final_payment_approve_total_amt()+","
						: "";


						updateCompQuery += (row.getSrlm_till_final_payment_issued_total()!= null && row.getSrlm_till_final_payment_issued_total()>0)
						? "srlm_till_final_payment_issued_total=" + row.getSrlm_till_final_payment_issued_total()+","
						: "";


						updateCompQuery += (row.getSrlm_till_final_payment_issued_total_qty()!= null && row.getSrlm_till_final_payment_issued_total_qty()>0)
						? "srlm_till_final_payment_issued_total_qty=" + row.getSrlm_till_final_payment_issued_total_qty()+","
						: "";

						updateCompQuery += (row.getSrlm_till_final_payment_issued_total_amt()!=null && (row.getSrlm_till_final_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
						? "srlm_till_final_payment_issued_total_amt=" + row.getSrlm_till_final_payment_issued_total_amt()+","
						: "";


		
		
		updateCompQuery += (row.getSrlm_till_advance_payment_inprocess()!= null && row.getSrlm_till_advance_payment_inprocess()>0)
				? "srlm_till_advance_payment_inprocess=" + row.getSrlm_till_advance_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getSrlm_till_advance_payment_inprocess_total_amt()!=null &&(row.getSrlm_till_advance_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_advance_payment_inprocess_total_amt=" + row.getSrlm_till_advance_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSrlm_till_advance_payment_success()!= null && row.getSrlm_till_advance_payment_success()>0)
				? "srlm_till_advance_payment_success=" + row.getSrlm_till_advance_payment_success()+","
				: "";

		updateCompQuery += (row.getSrlm_till_advance_payment_success_total_amt() !=null && (row.getSrlm_till_advance_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_advance_payment_success_total_amt=" + row.getSrlm_till_advance_payment_success_total_amt()+","
				: "";

		updateCompQuery += (row.getSrlm_till_advance_payment_failed()!= null && row.getSrlm_till_advance_payment_failed()>0)
				? "srlm_till_advance_payment_failed=" + row.getSrlm_till_advance_payment_failed()+","
				: "";

		updateCompQuery += (row.getSrlm_till_advance_payment_failed_total_amt()!=null && (row.getSrlm_till_advance_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_advance_payment_failed_total_amt=" + row.getSrlm_till_advance_payment_failed_total_amt()+","
				: "";
		updateCompQuery += (row.getSrlm_till_intermediate_payment_inprocess()!= null && row.getSrlm_till_intermediate_payment_inprocess()>0)
				? "srlm_till_intermediate_payment_inprocess=" + row.getSrlm_till_intermediate_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getSrlm_till_intermediate_payment_inprocess_total_amt()!=null &&(row.getSrlm_till_intermediate_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_intermediate_payment_inprocess_total_amt=" + row.getSrlm_till_intermediate_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSrlm_till_intermediate_payment_success()!= null && row.getSrlm_till_intermediate_payment_success()>0)
				? "srlm_till_intermediate_payment_success=" + row.getSrlm_till_intermediate_payment_success()+","
				: "";

		updateCompQuery += (row.getSrlm_till_intermediate_payment_success_total_amt() !=null && (row.getSrlm_till_intermediate_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_intermediate_payment_success_total_amt=" + row.getSrlm_till_intermediate_payment_success_total_amt()+","
				: "";

		updateCompQuery += (row.getSrlm_till_intermediate_payment_failed()!= null && row.getSrlm_till_intermediate_payment_failed()>0)
				? "srlm_till_intermediate_payment_failed=" + row.getSrlm_till_intermediate_payment_failed()+","
				: "";

		updateCompQuery += (row.getSrlm_till_intermediate_payment_failed_total_amt()!=null && (row.getSrlm_till_intermediate_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_intermediate_payment_failed_total_amt=" + row.getSrlm_till_intermediate_payment_failed_total_amt()+","
				: "";
		updateCompQuery += (row.getSrlm_till_final_payment_inprocess()!= null && row.getSrlm_till_final_payment_inprocess()>0)
				? "srlm_till_final_payment_inprocess=" + row.getSrlm_till_final_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getSrlm_till_final_payment_inprocess_total_amt()!=null &&(row.getSrlm_till_final_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_final_payment_inprocess_total_amt=" + row.getSrlm_till_final_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getSrlm_till_final_payment_success()!= null && row.getSrlm_till_final_payment_success()>0)
				? "srlm_till_final_payment_success=" + row.getSrlm_final_payment_success()+","
				: "";

		updateCompQuery += (row.getSrlm_till_final_payment_success_total_amt() !=null && (row.getSrlm_till_final_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_final_payment_success_total_amt=" + row.getSrlm_till_final_payment_success_total_amt()+","
				: "";

		updateCompQuery += (row.getSrlm_till_final_payment_failed()!= null && row.getSrlm_till_final_payment_failed()>0)
				? "srlm_till_final_payment_failed=" + row.getSrlm_final_payment_failed()+","
				: "";

		updateCompQuery += (row.getSrlm_till_final_payment_failed_total_amt()!=null && (row.getSrlm_till_final_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "srlm_till_final_payment_failed_total_amt=" + row.getSrlm_till_final_payment_failed_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_till_advance_payment_approve_total()!= null && row.getWcd_till_advance_payment_approve_total()>0)
				? "wcd_till_advance_payment_approve_total=" + row.getWcd_till_advance_payment_approve_total()+","
				: "";

		updateCompQuery += (row.getWcd_till_advance_payment_approve_total_qty()!= null && row.getWcd_till_advance_payment_approve_total_qty()>0)
				? "wcd_till_advance_payment_approve_total_qty=" + row.getWcd_till_advance_payment_approve_total_qty()+","
				: "";

		updateCompQuery += (row.getWcd_till_advance_payment_approve_total_amt()!=null && (row.getWcd_till_advance_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_advance_payment_approve_total_amt=" + row.getWcd_till_advance_payment_approve_total_amt()+","
				: "";


		updateCompQuery += (row.getWcd_till_advance_payment_issued_total()!= null && row.getWcd_till_advance_payment_issued_total()>0)
				? "wcd_till_advance_payment_issued_total=" + row.getWcd_till_advance_payment_issued_total()+","
				: "";


		updateCompQuery += (row.getWcd_till_advance_payment_issued_total_qty()!= null && row.getWcd_till_advance_payment_issued_total_qty()>0)
				? "wcd_till_advance_payment_issued_total_qty=" + row.getWcd_till_advance_payment_issued_total_qty()+","
				: "";

		updateCompQuery += (row.getWcd_till_advance_payment_issued_total_amt()!=null && (row.getWcd_till_advance_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_advance_payment_issued_total_amt=" + row.getWcd_till_advance_payment_issued_total_amt()+","
				: "";
		updateCompQuery += (row.getWcd_till_intermediate_payment_approve_total()!= null && row.getWcd_till_intermediate_payment_approve_total()>0)
				? "wcd_till_intermediate_payment_approve_total=" + row.getWcd_till_intermediate_payment_approve_total()+","
				: "";

				updateCompQuery += (row.getWcd_till_intermediate_payment_approve_total_qty()!= null && row.getWcd_till_intermediate_payment_approve_total_qty()>0)
				? "wcd_till_intermediate_payment_approve_total_qty=" + row.getWcd_till_intermediate_payment_approve_total_qty()+","
				: "";

				updateCompQuery += (row.getWcd_till_intermediate_payment_approve_total_amt()!=null && (row.getWcd_till_intermediate_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_intermediate_payment_approve_total_amt=" + row.getWcd_till_intermediate_payment_approve_total_amt()+","
				: "";


				updateCompQuery += (row.getWcd_till_intermediate_payment_issued_total()!= null && row.getWcd_till_intermediate_payment_issued_total()>0)
				? "wcd_till_intermediate_payment_issued_total=" + row.getWcd_till_intermediate_payment_issued_total()+","
				: "";


				updateCompQuery += (row.getWcd_till_intermediate_payment_issued_total_qty()!= null && row.getWcd_till_intermediate_payment_issued_total_qty()>0)
				? "wcd_till_intermediate_payment_issued_total_qty=" + row.getWcd_till_intermediate_payment_issued_total_qty()+","
				: "";

				updateCompQuery += (row.getWcd_till_intermediate_payment_issued_total_amt()!=null && (row.getWcd_till_intermediate_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_intermediate_payment_issued_total_amt=" + row.getWcd_till_intermediate_payment_issued_total_amt()+","
				: "";

				updateCompQuery += (row.getWcd_till_final_payment_approve_total()!= null && row.getWcd_till_final_payment_approve_total()>0)
						? "wcd_till_final_payment_approve_total=" + row.getWcd_till_final_payment_approve_total()+","
						: "";

						updateCompQuery += (row.getWcd_till_final_payment_approve_total_qty()!= null && row.getWcd_till_final_payment_approve_total_qty()>0)
						? "wcd_till_final_payment_approve_total_qty=" + row.getWcd_till_final_payment_approve_total_qty()+","
						: "";

						updateCompQuery += (row.getWcd_till_final_payment_approve_total_amt()!=null && (row.getWcd_till_final_payment_approve_total_amt().compareTo(BigDecimal.ZERO)==1))
						? "wcd_till_final_payment_approve_total_amt=" + row.getWcd_till_final_payment_approve_total_amt()+","
						: "";


						updateCompQuery += (row.getWcd_till_final_payment_issued_total()!= null && row.getWcd_till_final_payment_issued_total()>0)
						? "wcd_till_final_payment_issued_total=" + row.getWcd_till_final_payment_issued_total()+","
						: "";


						updateCompQuery += (row.getWcd_till_final_payment_issued_total_qty()!= null && row.getWcd_till_final_payment_issued_total_qty()>0)
						? "wcd_till_final_payment_issued_total_qty=" + row.getWcd_till_final_payment_issued_total_qty()+","
						: "";

						updateCompQuery += (row.getWcd_till_final_payment_issued_total_amt()!=null && (row.getWcd_till_final_payment_issued_total_amt().compareTo(BigDecimal.ZERO)==1))
						? "wcd_till_final_payment_issued_total_amt=" + row.getWcd_till_final_payment_issued_total_amt()+","
						: "";



				
				
				
				updateCompQuery += (row.getWcd_till_advance_payment_inprocess()!= null && row.getWcd_till_advance_payment_inprocess()>0)
				? "wcd_till_advance_payment_inprocess=" + row.getWcd_till_advance_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getWcd_till_advance_payment_inprocess_total_amt()!=null &&(row.getWcd_till_advance_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_advance_payment_inprocess_total_amt=" + row.getWcd_till_advance_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_till_advance_payment_success()!= null && row.getWcd_till_advance_payment_success()>0)
				? "wcd_till_advance_payment_success=" + row.getWcd_till_advance_payment_success()+","
				: "";

		updateCompQuery += (row.getWcd_till_advance_payment_success_total_amt() !=null && (row.getWcd_till_advance_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_advance_payment_success_total_amt=" + row.getWcd_till_advance_payment_success_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_till_advance_payment_failed()!= null && row.getWcd_till_advance_payment_failed()>0)
				? "wcd_till_advance_payment_failed=" + row.getWcd_till_advance_payment_failed()+","
				: "";

		updateCompQuery += (row.getWcd_till_advance_payment_failed_total_amt()!=null && (row.getWcd_till_advance_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_advance_payment_failed_total_amt=" + row.getWcd_till_advance_payment_failed_total_amt()+","
				: "";
		updateCompQuery += (row.getWcd_till_intermediate_payment_inprocess()!= null && row.getWcd_till_intermediate_payment_inprocess()>0)
				? "wcd_till_intermediate_payment_inprocess=" + row.getWcd_till_intermediate_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getWcd_till_intermediate_payment_inprocess_total_amt()!=null &&(row.getWcd_till_intermediate_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_intermediate_payment_inprocess_total_amt=" + row.getWcd_till_intermediate_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_till_intermediate_payment_success()!= null && row.getWcd_till_intermediate_payment_success()>0)
				? "wcd_till_intermediate_payment_success=" + row.getWcd_till_intermediate_payment_success()+","
				: "";

		updateCompQuery += (row.getWcd_till_intermediate_payment_success_total_amt() !=null && (row.getWcd_till_intermediate_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_intermediate_payment_success_total_amt=" + row.getWcd_till_intermediate_payment_success_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_till_intermediate_payment_failed()!= null && row.getWcd_till_intermediate_payment_failed()>0)
				? "wcd_till_intermediate_payment_failed=" + row.getWcd_till_intermediate_payment_failed()+","
				: "";

		updateCompQuery += (row.getWcd_till_intermediate_payment_failed_total_amt()!=null && (row.getWcd_till_intermediate_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_intermediate_payment_failed_total_amt=" + row.getWcd_till_intermediate_payment_failed_total_amt()+","
				: "";
		updateCompQuery += (row.getWcd_till_final_payment_inprocess()!= null && row.getWcd_till_final_payment_inprocess()>0)
				? "wcd_till_final_payment_inprocess=" + row.getWcd_till_final_payment_inprocess()+","
				: "";


		updateCompQuery +=  (row.getWcd_till_final_payment_inprocess_total_amt()!=null &&(row.getWcd_till_final_payment_inprocess_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_final_payment_inprocess_total_amt=" + row.getWcd_till_final_payment_inprocess_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_till_final_payment_success()!= null && row.getWcd_till_final_payment_success()>0)
				? "wcd_till_final_payment_success=" + row.getWcd_final_payment_success()+","
				: "";

		updateCompQuery += (row.getWcd_till_final_payment_success_total_amt() !=null && (row.getWcd_till_final_payment_success_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_final_payment_success_total_amt=" + row.getWcd_till_final_payment_success_total_amt()+","
				: "";

		updateCompQuery += (row.getWcd_till_final_payment_failed()!= null && row.getWcd_till_final_payment_failed()>0)
				? "wcd_till_final_payment_failed=" + row.getWcd_final_payment_failed()+","
				: "";

		updateCompQuery += (row.getWcd_till_final_payment_failed_total_amt()!=null && (row.getWcd_till_final_payment_failed_total_amt().compareTo(BigDecimal.ZERO)==1))
				? "wcd_till_final_payment_failed_total_amt=" + row.getWcd_till_final_payment_failed_total_amt()+","
				: "";

		updateCompQuery += (row.getSulm_delivered_qty()!= null && row.getSulm_delivered_qty() > 0)
				? " sulm_delivered_qty=" + row.getSulm_delivered_qty()+","
				: "";
		
		updateCompQuery += (row.getSulm_rejected_qty()!= null && row.getSulm_rejected_qty() > 0)
				? " sulm_rejected_qty=" + row.getSulm_rejected_qty()+","
				: "";
		updateCompQuery += (row.getSulm_short_sell()!= null && row.getSulm_short_sell() > 0)
				? " sulm_short_sell=" + row.getSulm_short_sell()+","
				: "";
		
		updateCompQuery += (row.getSulm_delvered_order()!= null && row.getSulm_delvered_order() > 0)
				? " sulm_delvered_order=" + row.getSulm_delvered_order()+","
				: "";
		
		updateCompQuery += (row.getSulm_partial_delvered_order()!= null && row.getSulm_partial_delvered_order() > 0)
				? " sulm_partial_delvered_order=" + row.getSulm_partial_delvered_order()+","
				: "";
		

		
		updateCompQuery += (row.getSulm_ready_to_delivered_qty()!= null && row.getSulm_ready_to_delivered_qty() > 0)
				? " sulm_ready_to_delivered_qty=" + row.getSulm_ready_to_delivered_qty()+","
				: "";
		
		updateCompQuery += (row.getSulm_ready_to_rejected_qty()!= null && row.getSulm_ready_to_rejected_qty() > 0)
				? " sulm_ready_to_rejected_qty=" + row.getSulm_ready_to_rejected_qty()+","
				: "";

		
		updateCompQuery += (row.getSulm_stitched_qty()!= null && row.getSulm_stitched_qty() > 0)
				? " sulm_stitched_qty=" + row.getSulm_stitched_qty()+","
				: "";
		updateCompQuery += (row.getSulm_delvered_stitched_order()!= null && row.getSulm_delvered_stitched_order() > 0)
				? " sulm_delvered_stitched_order=" + row.getSulm_delvered_stitched_order()+","
				: "";
		updateCompQuery += (row.getSulm_partial_delvered_stitched_order()!= null && row.getSulm_partial_delvered_stitched_order() > 0)
				? " sulm_partial_delvered_stitched_order=" + row.getSulm_partial_delvered_stitched_order()+","
				: "";
		updateCompQuery += (row.getSulm_ready_to_delivered_order()!= null && row.getSulm_ready_to_delivered_order() > 0)
				? " sulm_ready_to_delivered_order=" + row.getSulm_ready_to_delivered_order()+","
				: "";
		updateCompQuery += (row.getSulm_partial_ready_to_delivered_order()!= null && row.getSulm_partial_ready_to_delivered_order() > 0)
				? " sulm_partial_ready_to_delivered_order=" + row.getSulm_partial_ready_to_delivered_order()+","
				: "";


		updateCompQuery += (row.getSrlm_delivered_qty()!= null && row.getSrlm_delivered_qty() > 0)
				? " srlm_delivered_qty=" + row.getSrlm_delivered_qty()+","
				: "";
		
		updateCompQuery += (row.getSrlm_rejected_qty()!= null && row.getSrlm_rejected_qty() > 0)
				? " srlm_rejected_qty=" + row.getSrlm_rejected_qty()+","
				: "";
		updateCompQuery += (row.getSrlm_short_sell()!= null && row.getSrlm_short_sell() > 0)
				? " srlm_short_sell=" + row.getSrlm_short_sell()+","
				: "";
		
		updateCompQuery += (row.getSrlm_delvered_order()!= null && row.getSrlm_delvered_order() > 0)
				? " srlm_delvered_order=" + row.getSrlm_delvered_order()+","
				: "";
		
		updateCompQuery += (row.getSrlm_partial_delvered_order()!= null && row.getSrlm_partial_delvered_order() > 0)
				? " srlm_partial_delvered_order=" + row.getSrlm_partial_delvered_order()+","
				: "";

		updateCompQuery += (row.getSrlm_ready_to_delivered_qty()!= null && row.getSrlm_ready_to_delivered_qty() > 0)
				? " srlm_ready_to_delivered_qty=" + row.getSrlm_ready_to_delivered_qty()+","
				: "";
		
		updateCompQuery += (row.getSrlm_ready_to_rejected_qty()!= null && row.getSrlm_ready_to_rejected_qty() > 0)
				? " srlm_ready_to_rejected_qty=" + row.getSrlm_ready_to_rejected_qty()+","
				: "";
		updateCompQuery += (row.getSrlm_stitched_qty()!= null && row.getSrlm_stitched_qty() > 0)
				? " srlm_stitched_qty=" + row.getSrlm_stitched_qty()+","
				: "";
		updateCompQuery += (row.getSrlm_delvered_stitched_order()!= null && row.getSrlm_delvered_stitched_order() > 0)
				? " srlm_delvered_stitched_order=" + row.getSrlm_delvered_stitched_order()+","
				: "";
		updateCompQuery += (row.getSrlm_partial_delvered_stitched_order()!= null && row.getSrlm_partial_delvered_stitched_order() > 0)
				? " srlm_partial_delvered_stitched_order=" + row.getSrlm_partial_delvered_stitched_order()+","
				: "";
		updateCompQuery += (row.getSrlm_ready_to_delivered_order()!= null && row.getSrlm_ready_to_delivered_order() > 0)
				? " srlm_ready_to_delivered_order=" + row.getSrlm_ready_to_delivered_order()+","
				: "";
		updateCompQuery += (row.getSrlm_partial_ready_to_delivered_order()!= null && row.getSrlm_partial_ready_to_delivered_order() > 0)
				? " srlm_partial_ready_to_delivered_order=" + row.getSrlm_partial_ready_to_delivered_order()+","
				: "";

		
		
		
		
		updateCompQuery += (row.getWcd_delivered_qty()!= null && row.getWcd_delivered_qty() > 0)
				? " wcd_delivered_qty=" + row.getWcd_delivered_qty()+","
				: "";
		
		updateCompQuery += (row.getWcd_rejected_qty()!= null && row.getWcd_rejected_qty() > 0)
				? " wcd_rejected_qty=" + row.getWcd_rejected_qty()+","
				: "";
		updateCompQuery += (row.getWcd_short_sell()!= null && row.getWcd_short_sell() > 0)
				? " wcd_short_sell=" + row.getWcd_short_sell()+","
				: "";
		
		updateCompQuery += (row.getWcd_delvered_order()!= null && row.getWcd_delvered_order() > 0)
				? " wcd_delvered_order=" + row.getWcd_delvered_order()+","
				: "";
		
		updateCompQuery += (row.getWcd_partial_delvered_order()!= null && row.getWcd_partial_delvered_order() > 0)
				? " wcd_partial_delvered_order=" + row.getWcd_partial_delvered_order()+","
				: "";
		
		updateCompQuery += (row.getWcd_ready_to_delivered_qty()!= null && row.getWcd_ready_to_delivered_qty() > 0)
				? " wcd_ready_to_delivered_qty=" + row.getWcd_ready_to_delivered_qty()+","
				: "";
		
		updateCompQuery += (row.getWcd_ready_to_rejected_qty()!= null && row.getWcd_ready_to_rejected_qty() > 0)
				? " wcd_ready_to_rejected_qty=" + row.getWcd_ready_to_rejected_qty()+","
				: "";
	
		updateCompQuery += (row.getWcd_stitched_qty()!= null && row.getWcd_stitched_qty() > 0)
				? " wcd_stitched_qty=" + row.getWcd_stitched_qty()+","
				: "";
		updateCompQuery += (row.getWcd_delvered_stitched_order()!= null && row.getWcd_delvered_stitched_order() > 0)
				? " wcd_delvered_stitched_order=" + row.getWcd_delvered_stitched_order()+","
				: "";
		updateCompQuery += (row.getWcd_partial_delvered_stitched_order()!= null && row.getWcd_partial_delvered_stitched_order() > 0)
				? " wcd_partial_delvered_stitched_order=" + row.getWcd_partial_delvered_stitched_order()+","
				: "";
		updateCompQuery += (row.getWcd_ready_to_delivered_order()!= null && row.getWcd_ready_to_delivered_order() > 0)
				? " wcd_ready_to_delivered_order=" + row.getWcd_ready_to_delivered_order()+","
				: "";
		updateCompQuery += (row.getWcd_partial_ready_to_delivered_order()!= null && row.getWcd_partial_ready_to_delivered_order() > 0)
				? " wcd_partial_ready_to_delivered_order=" + row.getWcd_partial_ready_to_delivered_order()+","
				: "";

		/********************End till Total Calculated from file****************/

		if(updateCompQuery.equalsIgnoreCase("") ) {
			
			System.out.println("update SQL exception track"+row.toString());
			System.out.println("update SQL exception track"+updateCompQuery);	
		}
		
try {
	System.out.println("update SQL exception track"+updateCompQuery);	
	updateCompQuery = updateCompQuery.substring(0, updateCompQuery.lastIndexOf(","));
		
}catch (Exception e) {
	e.printStackTrace();
	System.out.println(updateCompQuery);
}	
		if(isDataExist(row , sessionId)) {
			String updateSql = "UPDATE " + Constants.report_table + " as A SET session_id = "+sessionId+" ,  last_update_date=NOW(),"+ updateCompQuery;
			String compQuery = getMatrixKey(row, sessionId);
			updateSql = updateSql +compQuery;
			
			isUpdate = updateDashBoardMatrixReport(updateSql);
			System.out.println("UPDATE SQL STATUS" + isUpdate + " SQL - " + updateSql);
		}else {
			String insertSql = "INSERT INTO " + Constants.report_table + " SET  session_id = "+sessionId+" ,  last_update_date=NOW(),"+ updateCompQuery +",";
			String compQuery =  getInsertMatrixKey(row);
			compQuery = compQuery.substring(0, compQuery.lastIndexOf(","));
			
			insertSql = insertSql +compQuery;
			
			
			isUpdate = updateDashBoardMatrixReport(insertSql);
			System.out.println("UPDATE SQL STATUS" + isUpdate + " SQL - " + insertSql);
		}
		return false;
	}

	/*
	 * @Override public List<DashBoardMatrixReport> calculateSulmData(Long
	 * sessionId) { String sql =
	 * "SELECT COUNT(1) as sulm_shg_count,SUM(stiching_capacity) AS stiching_capacity,SUM(CASE WHEN A.is_interested_for_stiching='1' THEN 1 ELSE 0 END) AS is_interested_for_stiching,"
	 * +
	 * "SUM(CASE WHEN A.is_approved='Y' THEN 1 ELSE 0 END) AS is_approved,1 AS is_urban,"
	 * +
	 * "state_demography_id,district_demography_id,0 AS block_demography_id,localbody_demography_id,0 AS educationblock_demography_id "
	 * +  " FROM "+Constants.tbl_sulm_shg_master+" AS A " +
	 * "GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,is_urban;"
	 * ;
	 * 
	 * sql =
	 * "	SELECT COUNT(1) AS sulm_shg_count,SUM(B.stiching_capacity) AS stiching_capacity,SUM(CASE WHEN B.is_interested_for_stiching='1' THEN 1 ELSE 0 END) AS is_interested_for_stiching,"
	 * +
	 * " SUM(CASE WHEN B.is_approved='Y' THEN 1 ELSE 0 END) AS is_approved,1 AS is_urban,"
	 * +
	 * " A.state_demography_id AS state_demography_id,A.district_demography_id AS district_demography_id,0 AS block_demography_id,A.localbody_demography_id AS localbody_demography_id,0 AS educationblock_demography_id "
	 * + " FROM sulm_shg_master AS A " +
	 * " INNER JOIN shg_stitching_consent AS B ON A.shg_group_code=B.shg_group_code "
	 * + " WHERE B.`session_id`=" + sessionId +
	 * " GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,is_urban"
	 * ;
	 * 
	 * 
	 * List<DashBoardMatrixReport> entityList = new
	 * ArrayList<DashBoardMatrixReport>(); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql); while (rowSet.next()) {
	 * DashBoardMatrixReport entity = new DashBoardMatrixReport();
	 * 
	 * Long state_demography_id= rowSet.getLong("state_demography_id");
	 * state_demography_id = (null != state_demography_id && state_demography_id>0)?
	 * state_demography_id : 0L ;
	 * 
	 * Long district_demography_id= rowSet.getLong("district_demography_id");
	 * district_demography_id = (null != district_demography_id &&
	 * district_demography_id>0)? district_demography_id : 0L ;
	 * 
	 * Long localbody_demography_id= rowSet.getLong("localbody_demography_id");
	 * localbody_demography_id = (null != localbody_demography_id &&
	 * localbody_demography_id>0)? localbody_demography_id : 0L ;
	 * 
	 * Long block_demography_id= rowSet.getLong("block_demography_id");
	 * block_demography_id = (null != block_demography_id && block_demography_id>0)?
	 * block_demography_id : 0L ;
	 * 
	 * Long educationblock_demography_id=
	 * rowSet.getLong("educationblock_demography_id"); educationblock_demography_id
	 * = (null != educationblock_demography_id && educationblock_demography_id>0)?
	 * educationblock_demography_id : 0L ;
	 * 
	 * entity.setStateDemographyId(state_demography_id); try {
	 * entity.setState(CommonData.getInstance().demography.get(state_demography_id).
	 * getDemoGraphyNameEnglish()); }catch (Exception e) {
	 * 
	 * }
	 * 
	 * entity.setDistrictDemographyId(district_demography_id);
	 * 
	 * try { entity.setDistrict(CommonData.getInstance().demography.get(
	 * district_demography_id).getDemoGraphyNameEnglish()); }catch (Exception e) {
	 * entity.setDistrict(""); }
	 * 
	 * entity.setLocalbodyDemographyId(localbody_demography_id);
	 * 
	 * try { entity.setLocalbody(CommonData.getInstance().demography.get(
	 * localbody_demography_id).getDemoGraphyNameEnglish()); }catch (Exception e) {
	 * entity.setLocalbody(""); }
	 * 
	 * entity.setBlockDemographyId(block_demography_id);
	 * 
	 * try {
	 * entity.setBlock(CommonData.getInstance().demography.get(block_demography_id).
	 * getDemoGraphyNameEnglish()); }catch (Exception e) { entity.setBlock(""); }
	 * 
	 * 
	 * entity.setEducationblockDemographyId(educationblock_demography_id);
	 * 
	 * try { entity.setEducationblock(CommonData.getInstance().demography.get(
	 * educationblock_demography_id).getDemoGraphyNameEnglish()); }catch (Exception
	 * e) { entity.setEducationblock(""); }
	 * 
	 * 
	 * 
	 * entity.setIsUrban(rowSet.getLong("is_urban"));
	 * entity.setSulmStichingCapacity(rowSet.getLong("stiching_capacity"));
	 * 
	 * entity.setSulmTotalShg(rowSet.getLong("sulm_shg_count"));
	 * entity.setSulmIsInterestedForStiching(rowSet.getLong(
	 * "is_interested_for_stiching"));
	 * entity.setSulmApprovedShg(rowSet.getLong("is_approved"));
	 * 
	 * entityList.add(entity); } } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return entityList; }
	 */
	
	/*
	 * @Override public List<DashBoardMatrixReport> calculateWCDData(Long sessionId)
	 * { String sql =
	 * "SELECT COUNT(1) AS wcd_shg_count,SUM(stiching_capacity) AS stiching_capacity,SUM(CASE WHEN A.is_interested_for_stiching='1' THEN 1 ELSE 0 END) AS wcd_is_interested_for_stiching,"
	 * +
	 * " SUM(CASE WHEN A.is_approved='Y' THEN 1 ELSE 0 END) AS wcd_is_approved,0 AS is_urban,"
	 * +
	 * " state_demography_id,district_demography_id,block_demography_id,0 AS localbody_demography_id,0 AS educationblock_demography_id "
	 * + " FROM "+Constants.tbl_wcd_shg_master+" AS A " +
	 * " GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,is_urban"
	 * ;
	 * 
	 * 
	 * sql =
	 * " SELECT COUNT(1) AS wcd_shg_count,SUM(B.stiching_capacity) AS stiching_capacity,SUM(CASE WHEN B.is_interested_for_stiching='1' THEN 1 ELSE 0 END) AS wcd_is_interested_for_stiching,"
	 * +
	 * " SUM(CASE WHEN B.is_approved='Y' THEN 1 ELSE 0 END) AS wcd_is_approved,0 AS is_urban,"
	 * +
	 * " A.state_demography_id AS state_demography_id,A.district_demography_id AS district_deography_id,A.block_demography_id AS block_demography_id,0 AS localbody_demography_id,0 AS educationblock_demography_id "
	 * + " FROM wcd_shg_master AS A " +
	 * " INNER JOIN shg_stitching_consent AS B ON A.shg_group_code=B.shg_group_code "
	 * + " WHERE B.`session_id`= " + sessionId +
	 * " GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,is_urban"
	 * ;
	 * 
	 * List<DashBoardMatrixReport> entityList = new
	 * ArrayList<DashBoardMatrixReport>(); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql); while (rowSet.next()) {
	 * DashBoardMatrixReport entity = new DashBoardMatrixReport(); Long
	 * state_demography_id= rowSet.getLong("state_demography_id");
	 * state_demography_id = (null != state_demography_id && state_demography_id>0)?
	 * state_demography_id : 0L ;
	 * 
	 * Long district_demography_id= rowSet.getLong("district_demography_id");
	 * district_demography_id = (null != district_demography_id &&
	 * district_demography_id>0)? district_demography_id : 0L ;
	 * 
	 * Long localbody_demography_id= rowSet.getLong("localbody_demography_id");
	 * localbody_demography_id = (null != localbody_demography_id &&
	 * localbody_demography_id>0)? localbody_demography_id : 0L ;
	 * 
	 * Long block_demography_id= rowSet.getLong("block_demography_id");
	 * block_demography_id = (null != block_demography_id && block_demography_id>0)?
	 * block_demography_id : 0L ;
	 * 
	 * Long educationblock_demography_id=
	 * rowSet.getLong("educationblock_demography_id"); educationblock_demography_id
	 * = (null != educationblock_demography_id && educationblock_demography_id>0)?
	 * educationblock_demography_id : 0L ;
	 * 
	 * entity.setStateDemographyId(state_demography_id); try {
	 * entity.setState(CommonData.getInstance().demography.get(state_demography_id).
	 * getDemoGraphyNameEnglish()); }catch (Exception e) {
	 * 
	 * }
	 * 
	 * entity.setDistrictDemographyId(district_demography_id);
	 * 
	 * try { entity.setDistrict(CommonData.getInstance().demography.get(
	 * district_demography_id).getDemoGraphyNameEnglish()); }catch (Exception e) {
	 * entity.setDistrict(""); }
	 * 
	 * entity.setLocalbodyDemographyId(localbody_demography_id);
	 * 
	 * try { entity.setLocalbody(CommonData.getInstance().demography.get(
	 * localbody_demography_id).getDemoGraphyNameEnglish()); }catch (Exception e) {
	 * entity.setLocalbody(""); }
	 * 
	 * entity.setBlockDemographyId(block_demography_id);
	 * 
	 * try {
	 * entity.setBlock(CommonData.getInstance().demography.get(block_demography_id).
	 * getDemoGraphyNameEnglish()); }catch (Exception e) { entity.setBlock(""); }
	 * 
	 * 
	 * entity.setEducationblockDemographyId(educationblock_demography_id);
	 * 
	 * try { entity.setEducationblock(CommonData.getInstance().demography.get(
	 * educationblock_demography_id).getDemoGraphyNameEnglish()); }catch (Exception
	 * e) { entity.setEducationblock(""); }
	 * entity.setIsUrban(rowSet.getLong("is_urban"));
	 * entity.setWcdStichingCapacity(rowSet.getLong("stiching_capacity"));
	 * 
	 * entity.setWcdTotalShg(rowSet.getLong("wcd_shg_count"));
	 * entity.setWcdIsInterestedForStiching(rowSet.getLong(
	 * "wcd_is_interested_for_stiching"));
	 * entity.setWcdApprovedShg(rowSet.getLong("wcd_is_approved"));
	 * 
	 * entityList.add(entity); } } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return entityList; }
	 */

	@Override
	public List<DashBoardMatrixReport> calculateSrlmData(Long sessionId) {
		String sql = "SELECT COUNT(1) AS srlm_shg_count,SUM(stiching_capacity) AS stiching_capacity,SUM(CASE WHEN A.is_interested_for_stiching='1' THEN 1 ELSE 0 END) AS srlm_is_interested_for_stiching," + 
				" SUM(CASE WHEN A.is_approved='Y' THEN 1 ELSE 0 END) AS srlm_is_approved,0 AS is_urban," + 
				" state_demography_id,district_demography_id,block_demography_id,0 AS localbody_demography_id,0 AS educationblock_demography_id " + 
				" FROM "+Constants.tbl_srlm_shg_master+" AS A " + 
				" GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,is_urban";
		
		sql = "SELECT COUNT(1) AS srlm_shg_count,SUM(B.stiching_capacity) AS stiching_capacity,SUM(CASE WHEN B.is_interested_for_stiching='1' THEN 1 ELSE 0 END) AS srlm_is_interested_for_stiching," + 
				"	SUM(CASE WHEN B.is_approved='Y' THEN 1 ELSE 0 END) AS srlm_is_approved,0 AS is_urban," + 
				"	A.state_demography_id as state_demography_id,A.district_demography_id as district_demography_id,A.block_demography_id,0 AS localbody_demography_id,0 AS educationblock_demography_id " + 
				"	FROM srlm_shg_master AS A " + 
				"	INNER JOIN shg_stitching_consent AS B ON A.shg_group_code=B.shg_group_code " + 
				"	WHERE B.`session_id`=" + sessionId + 
				"	GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,is_urban" ;

		List<DashBoardMatrixReport> entityList = new ArrayList<DashBoardMatrixReport>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
			while (rowSet.next()) {
				DashBoardMatrixReport entity = new DashBoardMatrixReport();
				Long state_demography_id= rowSet.getLong("state_demography_id");
				state_demography_id = (null != state_demography_id && state_demography_id>0)? state_demography_id : 0L ;
				
				Long district_demography_id= rowSet.getLong("district_demography_id");
				district_demography_id = (null != district_demography_id && district_demography_id>0)? district_demography_id : 0L ;
				
				Long localbody_demography_id= rowSet.getLong("localbody_demography_id");
				localbody_demography_id = (null != localbody_demography_id && localbody_demography_id>0)? localbody_demography_id : 0L ;
				
				Long block_demography_id= rowSet.getLong("block_demography_id");
				block_demography_id = (null != block_demography_id && block_demography_id>0)? block_demography_id : 0L ;
				
				Long educationblock_demography_id= rowSet.getLong("educationblock_demography_id");
				educationblock_demography_id = (null != educationblock_demography_id && educationblock_demography_id>0)? educationblock_demography_id : 0L ;
				
				entity.setStateDemographyId(state_demography_id);
				try {
					entity.setState(CommonData.getInstance().demography.get(state_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
				
				}
				
				entity.setDistrictDemographyId(district_demography_id);
				
				try {
					entity.setDistrict(CommonData.getInstance().demography.get(district_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setDistrict("");
				}
				
				entity.setLocalbodyDemographyId(localbody_demography_id);
			
				try {
					entity.setLocalbody(CommonData.getInstance().demography.get(localbody_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setLocalbody("");
				}
				
				entity.setBlockDemographyId(block_demography_id);
				
				try {
					entity.setBlock(CommonData.getInstance().demography.get(block_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setBlock("");
				}

				
				entity.setEducationblockDemographyId(educationblock_demography_id);
				
				try {
					entity.setEducationblock(CommonData.getInstance().demography.get(educationblock_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setEducationblock("");
				}				
				entity.setIsUrban(rowSet.getLong("is_urban"));
				
				entity.setSrlmTotalShg(rowSet.getLong("srlm_shg_count"));
				entity.setSrlmIsInterestedForStiching(rowSet.getLong("srlm_is_interested_for_stiching"));
				entity.setSrlmApprovedShg(rowSet.getLong("srlm_is_approved"));
				entity.setSrlmStichingCapacity(rowSet.getLong("stiching_capacity"));
				entityList.add(entity);
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}
		return entityList;
	}

	/*
	 * @Override public List<DashBoardMatrixReport> calculateSchoolData(Long
	 * sessionId) { String sql
	 * ="SELECT  COUNT(1) AS school_count,SUM(CASE WHEN A.school_data_finalized=1 THEN 1 ELSE 0 END) AS school_data_finalized, "
	 * +
	 * " SUM(CASE WHEN A.order_status_2020='Y' THEN 1 ELSE 0 END) AS order_status_2020,"
	 * +
	 * " state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,is_urban"
	 * + " FROM  tbl_school_master AS A " +
	 * " GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,is_urban"
	 * ;
	 * 
	 * sql =
	 * " SELECT  COUNT(1) AS school_count,SUM(CASE WHEN SD.school_data_finalized=1 THEN 1 ELSE 0 END) AS school_data_finalized, "
	 * +
	 * " SUM(CASE WHEN SD.order_placed_status='Y' THEN 1 ELSE 0 END) AS order_status_2020,sum(boys) as boys,sum(girls) as girls,"
	 * +
	 * " state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,is_urban"
	 * +
	 * " FROM  (SELECT  school_code,SUM(male_count) AS boys,SUM(female_count) AS girls FROM "
	 * + Constants.tbl_school_class_details+
	 * " WHERE 1 AND session_id = "+sessionId+"  GROUP BY school_code) AS class " +
	 * " LEFT JOIN tbl_school_master AS A  ON A.sch_code =class.school_code " +
	 * " LEFT JOIN " + Constants.tbl_school_session_detail_config +
	 * " AS SD ON SD.sch_code = A.sch_code WHERE SD.session_id = "+sessionId+" " +
	 * " GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,is_urban;"
	 * ;
	 * 
	 * List<DashBoardMatrixReport> entityList = new
	 * ArrayList<DashBoardMatrixReport>(); try { SqlRowSet rowSet =
	 * jdbcTemplate.queryForRowSet(sql); while (rowSet.next()) {
	 * DashBoardMatrixReport entity = new DashBoardMatrixReport(); Long
	 * state_demography_id= rowSet.getLong("state_demography_id");
	 * state_demography_id = (null != state_demography_id && state_demography_id>0)?
	 * state_demography_id : 0L ;
	 * 
	 * Long district_demography_id= rowSet.getLong("district_demography_id");
	 * district_demography_id = (null != district_demography_id &&
	 * district_demography_id>0)? district_demography_id : 0L ;
	 * 
	 * Long localbody_demography_id= rowSet.getLong("localbody_demography_id");
	 * localbody_demography_id = (null != localbody_demography_id &&
	 * localbody_demography_id>0)? localbody_demography_id : 0L ;
	 * 
	 * Long block_demography_id= rowSet.getLong("block_demography_id");
	 * block_demography_id = (null != block_demography_id && block_demography_id>0)?
	 * block_demography_id : 0L ;
	 * 
	 * Long educationblock_demography_id=
	 * rowSet.getLong("educationblock_demography_id"); educationblock_demography_id
	 * = (null != educationblock_demography_id && educationblock_demography_id>0)?
	 * educationblock_demography_id : 0L ;
	 * 
	 * entity.setStateDemographyId(state_demography_id); try {
	 * entity.setState(CommonData.getInstance().demography.get(state_demography_id).
	 * getDemoGraphyNameEnglish()); }catch (Exception e) {
	 * 
	 * }
	 * 
	 * entity.setDistrictDemographyId(district_demography_id);
	 * 
	 * try { entity.setDistrict(CommonData.getInstance().demography.get(
	 * district_demography_id).getDemoGraphyNameEnglish()); }catch (Exception e) {
	 * entity.setDistrict(""); }
	 * 
	 * entity.setLocalbodyDemographyId(localbody_demography_id);
	 * 
	 * try { entity.setLocalbody(CommonData.getInstance().demography.get(
	 * localbody_demography_id).getDemoGraphyNameEnglish()); }catch (Exception e) {
	 * entity.setLocalbody(""); }
	 * 
	 * entity.setBlockDemographyId(block_demography_id);
	 * 
	 * try {
	 * entity.setBlock(CommonData.getInstance().demography.get(block_demography_id).
	 * getDemoGraphyNameEnglish()); }catch (Exception e) { entity.setBlock(""); }
	 * 
	 * 
	 * entity.setEducationblockDemographyId(educationblock_demography_id);
	 * 
	 * try { entity.setEducationblock(CommonData.getInstance().demography.get(
	 * educationblock_demography_id).getDemoGraphyNameEnglish()); }catch (Exception
	 * e) { entity.setEducationblock(""); }
	 * 
	 * entity.setIsUrban(rowSet.getLong("is_urban"));
	 * 
	 * entity.setSchoolTotal(rowSet.getLong("school_count"));
	 * entity.setSchoolDataFinalized(rowSet.getLong("school_data_finalized"));
	 * entity.setSchoolTotalOrder2020(rowSet.getLong("order_status_2020"));
	 * entity.setBoys(rowSet.getLong("boys"));
	 * entity.setGirls(rowSet.getLong("girls"));
	 * 
	 * entityList.add(entity); } } catch (CannotAcquireLockException e) {
	 * logger.error("Unable to acquire the lock :[" + sql + "]", e); } catch
	 * (DataAccessException e) { logger.error("Unable to access the table :[ " + sql
	 * + "] due to [" + e.getMessage() + "]", e); } catch (Exception e) {
	 * logger.error("Exception occured while fetching Record   :[ " + sql +
	 * "] due to [" + e.getMessage() + "]", e); } return entityList; }
	 */
	
	@Override
	public List<DashBoardMatrixReport> calculateFilePaymentdata(Long sessionId) {
		String sql ="SELECT " + 
"fd.sub_department_id,fd.state_demography_id,fd.district_demography_id,fd.block_demography_id,fd.localbody_demography_id,fd.educationblock_demography_id,fd.is_urban as is_urban," + 

"SUM(CASE WHEN (fm.file_status>=1 AND fd.release_payment_type='Advance' AND fd.fail_counter=0 ) THEN 1 ELSE 0 END) AS advance_payment_approve_total," + 
"SUM(CASE WHEN (fm.file_status>=1 AND fd.release_payment_type='Advance' AND fd.fail_counter=0) THEN fd.total_order_qty ELSE 0 END ) AS advance_payment_approve_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=1 AND fd.release_payment_type='Advance' AND fd.fail_counter=0) THEN (fd.credit_amount/100) ELSE 0 END ) AS advance_payment_approve_total_amt," + 
"SUM(CASE WHEN (fm.file_status>=2 AND fd.release_payment_type='Advance' AND fd.fail_counter=0) THEN 1 ELSE 0 END) AS advance_payment_issued_total," + 
"SUM(CASE WHEN (fm.file_status>=2 AND fd.release_payment_type='Advance' AND fd.fail_counter=0) THEN fd.total_order_qty ELSE 0 END ) AS advance_payment_issued_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=2 AND fd.release_payment_type='Advance' AND fd.fail_counter=0) THEN (fd.credit_amount/100) ELSE 0 END ) AS advance_payment_issued_total_amt," + 

//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance' AND fd.fail_counter=0 AND fd.file_detail_status='S00') THEN 1 ELSE 0 END) AS advance_payment_success," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance' AND fd.fail_counter=0 AND fd.file_detail_status='S00') THEN (fd.credit_amount/100) ELSE 0 END) AS advance_payment_success_total_amt," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance' AND fd.fail_counter=0 AND fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN 1 ELSE 0 END) AS advance_payment_failed," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance' AND fd.fail_counter=0 AND fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN (fd.credit_amount/100) ELSE 0 END) AS advance_payment_failed_total_amt," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance' AND fd.fail_counter=0 AND fd.file_detail_status IS NULL) THEN 1 ELSE 0 END) AS advance_payment_inprocess," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance' AND fd.fail_counter=0 AND fd.file_detail_status IS NULL) THEN (fd.credit_amount/100) ELSE 0 END) AS advance_payment_inprocess_total_amt," + 


"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Advance' AND fd.fail_counter>=1) THEN 1 ELSE 0 END) AS till_advance_payment_approve_total," + 
"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Advance' AND fd.fail_counter>=1) THEN fd.total_order_qty ELSE 0 END ) AS till_advance_payment_approve_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Advance' AND fd.fail_counter>=1) THEN (fd.credit_amount/100) ELSE 0 END ) AS till_advance_payment_approve_total_amt," + 
"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Advance' AND fd.fail_counter>=1) THEN 1 ELSE 0 END) AS till_advance_payment_issued_total," + 
"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Advance' AND fd.fail_counter>=1) THEN fd.total_order_qty ELSE 0 END ) AS till_advance_payment_issued_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Advance' AND fd.fail_counter>=1) THEN (fd.credit_amount/100) ELSE 0 END ) AS till_advance_payment_issued_total_amt," + 

"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance'  AND fd.file_detail_status='S00') THEN 1 ELSE 0 END) AS till_advance_payment_success," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance' AND fd.file_detail_status='S00') THEN (fd.credit_amount/100) ELSE 0 END) AS till_advance_payment_success_total_amt," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance'  AND fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN 1 ELSE 0 END) AS till_advance_payment_failed," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance'  AND fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN (fd.credit_amount/100) ELSE 0 END) AS till_advance_payment_failed_total_amt," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance'  AND fd.file_detail_status IS NULL) THEN 1 ELSE 0 END) AS till_advance_payment_inprocess," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Advance'  AND fd.file_detail_status IS NULL) THEN (fd.credit_amount/100) ELSE 0 END) AS till_advance_payment_inprocess_total_amt," + 


"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Intermediate' AND fd.fail_counter=0) THEN 1 ELSE 0 END) AS intermediate_payment_approve_total," + 
"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Intermediate' AND fd.fail_counter=0) THEN 1 ELSE 0 END ) AS intermediate_payment_approve_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Intermediate' AND fd.fail_counter=0) THEN (fd.credit_amount/100) ELSE 0 END ) AS intermediate_payment_approve_total_amt," + 

"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Intermediate' AND fd.fail_counter=0) THEN 1 ELSE 0 END) AS intermediate_payment_issued_total," + 
"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Intermediate' AND fd.fail_counter=0) THEN 1 ELSE 0 END ) AS intermediate_payment_issued_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Intermediate' AND fd.fail_counter=0) THEN (fd.credit_amount/100) ELSE 0 END ) AS intermediate_payment_issued_total_amt," +

//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND fd.fail_counter=0 AND fd.file_detail_status='S00') THEN 1 ELSE 0 END) AS intermediate_payment_success," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND fd.fail_counter=0 AND fd.file_detail_status='S00') THEN (fd.credit_amount/100) ELSE 0 END) AS intermediate_payment_success_total_amt," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND fd.fail_counter=0 AND fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN 1 ELSE 0 END) AS intermediate_payment_failed," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND fd.fail_counter=0 AND fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN (fd.credit_amount/100) ELSE 0 END) AS intermediate_payment_failed_total_amt," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND fd.fail_counter=0 AND fd.file_detail_status IS NULL) THEN 1 ELSE 0 END) AS intermediate_payment_inprocess," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND fd.fail_counter=0 AND fd.file_detail_status IS NULL) THEN (fd.credit_amount/100) ELSE 0 END) AS intermediate_payment_inprocess_total_amt," + 

"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Intermediate' AND fd.fail_counter>=1) THEN 1 ELSE 0 END) AS till_intermediate_payment_approve_total," + 
"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Intermediate' AND fd.fail_counter>=1) THEN 1 ELSE 0 END ) AS till_intermediate_payment_approve_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Intermediate' AND fd.fail_counter>=1) THEN (fd.credit_amount/100) ELSE 0 END ) AS till_intermediate_payment_approve_total_amt," + 

"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Intermediate' AND fd.fail_counter>=1) THEN 1 ELSE 0 END) AS till_intermediate_payment_issued_total," + 
"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Intermediate' AND fd.fail_counter>=1) THEN 1 ELSE 0 END ) AS till_intermediate_payment_issued_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Intermediate' AND fd.fail_counter>=1) THEN (fd.credit_amount/100) ELSE 0 END ) AS till_intermediate_payment_issued_total_amt," + 

"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND  fd.file_detail_status='S00') THEN 1 ELSE 0 END) AS till_intermediate_payment_success," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND  fd.file_detail_status='S00') THEN (fd.credit_amount/100) ELSE 0 END) AS till_intermediate_payment_success_total_amt," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND  fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN 1 ELSE 0 END) AS till_intermediate_payment_failed," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND  fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN (fd.credit_amount/100) ELSE 0 END) AS till_intermediate_payment_failed_total_amt," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND  fd.file_detail_status IS NULL) THEN 1 ELSE 0 END) AS till_intermediate_payment_inprocess," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Intermediate' AND  fd.file_detail_status IS NULL) THEN (fd.credit_amount/100) ELSE 0 END) AS till_intermediate_payment_inprocess_total_amt," + 

"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Final' AND fd.fail_counter=0) THEN 1 ELSE 0 END) AS final_payment_approve_total," + 
"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Final' AND fd.fail_counter=0) THEN 1 ELSE 0 END ) AS final_payment_approve_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Final' AND fd.fail_counter=0) THEN (fd.credit_amount/100) ELSE 0 END ) AS final_payment_approve_total_amt," + 

"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Final' AND fd.fail_counter=0) THEN 1 ELSE 0 END) AS final_payment_issued_total," + 
"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Final' AND fd.fail_counter=0) THEN 1 ELSE 0 END ) AS final_payment_issued_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Final' AND fd.fail_counter=0) THEN (fd.credit_amount/100) ELSE 0 END ) AS final_payment_issued_total_amt," + 

//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.fail_counter=0 AND fd.file_detail_status='S00') THEN 1 ELSE 0 END) AS final_payment_success," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.fail_counter=0 AND fd.file_detail_status='S00') THEN (fd.credit_amount/100) ELSE 0 END) AS final_payment_success_total_amt," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.fail_counter=0 AND fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN 1 ELSE 0 END) AS final_payment_failed," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.fail_counter=0 AND fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN (fd.credit_amount/100) ELSE 0 END) AS final_payment_failed_total_amt," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.fail_counter=0 AND fd.file_detail_status IS NULL) THEN 1 ELSE 0 END) AS final_payment_inprocess," + 
//"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.fail_counter=0 AND fd.file_detail_status IS NULL) THEN (fd.credit_amount/100) ELSE 0 END) AS final_payment_inprocess_total_amt, " + 


"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Final' AND fd.fail_counter>=1) THEN 1 ELSE 0 END) AS till_final_payment_approve_total," + 
"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Final' AND fd.fail_counter>=1) THEN 1 ELSE 0 END ) AS till_final_payment_approve_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=1 AND release_payment_type='Final' AND fd.fail_counter>=1) THEN (fd.credit_amount/100) ELSE 0 END ) AS till_final_payment_approve_total_amt," + 

"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Final' AND fd.fail_counter>=1) THEN 1 ELSE 0 END) AS till_final_payment_issued_total," + 
"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Final' AND fd.fail_counter>=1) THEN 1 ELSE 0 END ) AS till_final_payment_issued_total_qty," + 
"SUM(CASE WHEN (fm.file_status>=2 AND release_payment_type='Final' AND fd.fail_counter>=1) THEN (fd.credit_amount/100) ELSE 0 END ) AS till_final_payment_issued_total_amt," + 

"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.file_detail_status='S00') THEN 1 ELSE 0 END) AS till_final_payment_success," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.file_detail_status='S00') THEN (fd.credit_amount/100) ELSE 0 END) AS till_final_payment_success_total_amt," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN 1 ELSE 0 END) AS till_final_payment_failed," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.file_detail_status IS NOT NULL AND fd.file_detail_status<>'S00') THEN (fd.credit_amount/100) ELSE 0 END) AS till_final_payment_failed_total_amt," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.file_detail_status IS NULL) THEN 1 ELSE 0 END) AS till_final_payment_inprocess," + 
"SUM(CASE WHEN (fm.file_status>=3 AND release_payment_type='Final' AND fd.file_detail_status IS NULL) THEN (fd.credit_amount/100) ELSE 0 END) AS till_final_payment_inprocess_total_amt " + 
				
			//	" FROM  sbi_file_details AS fd,sbi_file_master AS fm WHERE fm.id= fd.file_id AND fd.session_id= "+sessionId+"  " + 
				" GROUP BY fd.sub_department_id,fd.state_demography_id,fd.district_demography_id,fd.block_demography_id,fd.localbody_demography_id,fd.educationblock_demography_id,fd.is_urban " + 
				" ";
		
	System.out.println(sql);
		
		List<DashBoardMatrixReport> entityList = new ArrayList<DashBoardMatrixReport>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
			while (rowSet.next()) {
				DashBoardMatrixReport entity = new DashBoardMatrixReport();
				Long state_demography_id= rowSet.getLong("state_demography_id");
				state_demography_id = (null != state_demography_id && state_demography_id>0)? state_demography_id : 0L ;
				
				Long district_demography_id= rowSet.getLong("district_demography_id");
				district_demography_id = (null != district_demography_id && district_demography_id>0)? district_demography_id : 0L ;
				
				Long localbody_demography_id= rowSet.getLong("localbody_demography_id");
				localbody_demography_id = (null != localbody_demography_id && localbody_demography_id>0)? localbody_demography_id : 0L ;
				
				Long block_demography_id= rowSet.getLong("block_demography_id");
				block_demography_id = (null != block_demography_id && block_demography_id>0)? block_demography_id : 0L ;
				
				Long educationblock_demography_id= rowSet.getLong("educationblock_demography_id");
				educationblock_demography_id = (null != educationblock_demography_id && educationblock_demography_id>0)? educationblock_demography_id : 0L ;
				
				entity.setStateDemographyId(state_demography_id);
				try {
					entity.setState(CommonData.getInstance().demography.get(state_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
				
				}
				
				entity.setDistrictDemographyId(district_demography_id);
				
				try {
					entity.setDistrict(CommonData.getInstance().demography.get(district_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setDistrict("");
				}
				
				entity.setLocalbodyDemographyId(localbody_demography_id);
			
				try {
					entity.setLocalbody(CommonData.getInstance().demography.get(localbody_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setLocalbody("");
				}
				
				entity.setBlockDemographyId(block_demography_id);
				
				try {
					entity.setBlock(CommonData.getInstance().demography.get(block_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setBlock("");
				}
				entity.setEducationblockDemographyId(educationblock_demography_id);
				try {
					entity.setEducationblock(CommonData.getInstance().demography.get(educationblock_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setEducationblock("");
				}
				   entity.setIsUrban(rowSet.getLong("is_urban"));
				   SubDepartmentBean subDepartmentBean =CommonData.getInstance().subDepartmentBean.get(rowSet.getLong("sub_department_id"));
	             
				   if(subDepartmentBean.getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {

						entity.setSulm_advance_payment_approve_total(rowSet.getLong("advance_payment_approve_total"));
						entity.setSulm_advance_payment_approve_total_qty(rowSet.getLong("advance_payment_approve_total_qty"));
						entity.setSulm_advance_payment_approve_total_amt(rowSet.getBigDecimal("advance_payment_approve_total_amt"));
						entity.setSulm_advance_payment_issued_total(rowSet.getLong("advance_payment_issued_total"));
						entity.setSulm_advance_payment_issued_total_qty(rowSet.getLong("advance_payment_issued_total_qty"));
						entity.setSulm_advance_payment_issued_total_amt(rowSet.getBigDecimal("advance_payment_issued_total_amt"));

					    entity.setSulm_till_advance_payment_approve_total(rowSet.getLong("till_advance_payment_approve_total"));
						entity.setSulm_till_advance_payment_approve_total_qty(rowSet.getLong("till_advance_payment_approve_total_qty"));
						entity.setSulm_till_advance_payment_approve_total_amt(rowSet.getBigDecimal("till_advance_payment_approve_total_amt"));
						entity.setSulm_till_advance_payment_issued_total(rowSet.getLong("till_advance_payment_issued_total"));
						entity.setSulm_till_advance_payment_issued_total_qty(rowSet.getLong("till_advance_payment_issued_total_qty"));
						entity.setSulm_till_advance_payment_issued_total_amt(rowSet.getBigDecimal("till_advance_payment_issued_total_amt"));

						entity.setSulm_intermediate_payment_approve_total(rowSet.getLong("intermediate_payment_approve_total"));
						entity.setSulm_intermediate_payment_approve_total_qty(rowSet.getLong("intermediate_payment_approve_total_qty"));
						entity.setSulm_intermediate_payment_approve_total_amt(rowSet.getBigDecimal("intermediate_payment_approve_total_amt"));
						entity.setSulm_intermediate_payment_issued_total(rowSet.getLong("intermediate_payment_issued_total"));
						entity.setSulm_intermediate_payment_issued_total_qty(rowSet.getLong("intermediate_payment_issued_total_qty"));
						entity.setSulm_intermediate_payment_issued_total_amt(rowSet.getBigDecimal("intermediate_payment_issued_total_amt"));
						
						entity.setSulm_till_intermediate_payment_approve_total(rowSet.getLong("till_intermediate_payment_approve_total"));
						entity.setSulm_till_intermediate_payment_approve_total_qty(rowSet.getLong("till_intermediate_payment_approve_total_qty"));
						entity.setSulm_till_intermediate_payment_approve_total_amt(rowSet.getBigDecimal("till_intermediate_payment_approve_total_amt"));
						entity.setSulm_till_intermediate_payment_issued_total(rowSet.getLong("till_intermediate_payment_issued_total"));
						entity.setSulm_till_intermediate_payment_issued_total_qty(rowSet.getLong("till_intermediate_payment_issued_total_qty"));
						entity.setSulm_till_intermediate_payment_issued_total_amt(rowSet.getBigDecimal("till_intermediate_payment_issued_total_amt"));

						entity.setSulm_final_payment_approve_total(rowSet.getLong("final_payment_approve_total"));
						entity.setSulm_final_payment_approve_total_qty(rowSet.getLong("final_payment_approve_total_qty"));
						entity.setSulm_final_payment_approve_total_amt(rowSet.getBigDecimal("final_payment_approve_total_amt"));
						entity.setSulm_final_payment_issued_total(rowSet.getLong("final_payment_issued_total"));
						entity.setSulm_final_payment_issued_total_qty(rowSet.getLong("final_payment_issued_total_qty"));
						entity.setSulm_final_payment_issued_total_amt(rowSet.getBigDecimal("final_payment_issued_total_amt"));

						
						entity.setSulm_till_final_payment_approve_total(rowSet.getLong("till_final_payment_approve_total"));
						entity.setSulm_till_final_payment_approve_total_qty(rowSet.getLong("till_final_payment_approve_total_qty"));
						entity.setSulm_till_final_payment_approve_total_amt(rowSet.getBigDecimal("till_final_payment_approve_total_amt"));
						entity.setSulm_till_final_payment_issued_total(rowSet.getLong("till_final_payment_issued_total"));
						entity.setSulm_till_final_payment_issued_total_qty(rowSet.getLong("till_final_payment_issued_total_qty"));
						entity.setSulm_till_final_payment_issued_total_amt(rowSet.getBigDecimal("till_final_payment_issued_total_amt"));

						
						
						/*entity.setSulm_advance_payment_inprocess(rowSet.getLong("advance_payment_inprocess"));
						entity.setSulm_advance_payment_inprocess_total_amt(rowSet.getBigDecimal("advance_payment_inprocess_total_amt"));
						
						entity.setSulm_advance_payment_failed(rowSet.getLong("advance_payment_failed"));
						entity.setSulm_advance_payment_failed_total_amt(rowSet.getBigDecimal("advance_payment_failed_total_amt"));
						
						entity.setSulm_advance_payment_success(rowSet.getLong("advance_payment_success"));
						entity.setSulm_advance_payment_success_total_amt(rowSet.getBigDecimal("advance_payment_success_total_amt"));
						 */
						
						
						entity.setSulm_till_advance_payment_inprocess(rowSet.getLong("till_advance_payment_inprocess"));
						entity.setSulm_till_advance_payment_inprocess_total_amt(rowSet.getBigDecimal("till_advance_payment_inprocess_total_amt"));
						
						entity.setSulm_till_advance_payment_failed(rowSet.getLong("till_advance_payment_failed"));
						entity.setSulm_till_advance_payment_failed_total_amt(rowSet.getBigDecimal("till_advance_payment_failed_total_amt"));
						
						entity.setSulm_till_advance_payment_success(rowSet.getLong("till_advance_payment_success"));
						entity.setSulm_till_advance_payment_success_total_amt(rowSet.getBigDecimal("till_advance_payment_success_total_amt"));
						
						
						/*entity.setSulm_intermediate_payment_inprocess(rowSet.getLong("intermediate_payment_inprocess"));
						entity.setSulm_intermediate_payment_inprocess_total_amt(rowSet.getBigDecimal("intermediate_payment_inprocess_total_amt"));
						
						entity.setSulm_intermediate_payment_failed(rowSet.getLong("intermediate_payment_failed"));
						entity.setSulm_intermediate_payment_failed_total_amt(rowSet.getBigDecimal("intermediate_payment_failed_total_amt"));
						
						entity.setSulm_intermediate_payment_success(rowSet.getLong("intermediate_payment_success"));
						entity.setSulm_intermediate_payment_success_total_amt(rowSet.getBigDecimal("intermediate_payment_success_total_amt"));
						*/
						
						entity.setSulm_till_intermediate_payment_inprocess(rowSet.getLong("till_intermediate_payment_inprocess"));
						entity.setSulm_till_intermediate_payment_inprocess_total_amt(rowSet.getBigDecimal("till_intermediate_payment_inprocess_total_amt"));
						
						entity.setSulm_till_intermediate_payment_failed(rowSet.getLong("till_intermediate_payment_failed"));
						entity.setSulm_till_intermediate_payment_failed_total_amt(rowSet.getBigDecimal("till_intermediate_payment_failed_total_amt"));
						
						entity.setSulm_till_intermediate_payment_success(rowSet.getLong("till_intermediate_payment_success"));
						entity.setSulm_till_intermediate_payment_success_total_amt(rowSet.getBigDecimal("till_intermediate_payment_success_total_amt"));
						
						/*entity.setSulm_final_payment_inprocess(rowSet.getLong("final_payment_inprocess"));
						entity.setSulm_final_payment_inprocess_total_amt(rowSet.getBigDecimal("final_payment_inprocess_total_amt"));
						
						entity.setSulm_final_payment_failed(rowSet.getLong("final_payment_failed"));
						entity.setSulm_final_payment_failed_total_amt(rowSet.getBigDecimal("final_payment_failed_total_amt"));
						
						entity.setSulm_final_payment_success(rowSet.getLong("final_payment_success"));
						entity.setSulm_final_payment_success_total_amt(rowSet.getBigDecimal("final_payment_success_total_amt"));
	            	   */
						
						entity.setSulm_till_final_payment_inprocess(rowSet.getLong("till_final_payment_inprocess"));
						entity.setSulm_till_final_payment_inprocess_total_amt(rowSet.getBigDecimal("till_final_payment_inprocess_total_amt"));
						
						entity.setSulm_till_final_payment_failed(rowSet.getLong("till_final_payment_failed"));
						entity.setSulm_till_final_payment_failed_total_amt(rowSet.getBigDecimal("till_final_payment_failed_total_amt"));
						
						entity.setSulm_till_final_payment_success(rowSet.getLong("till_final_payment_success"));
						entity.setSulm_till_final_payment_success_total_amt(rowSet.getBigDecimal("till_final_payment_success_total_amt"));
	            	   
	            	   
	               }else if(subDepartmentBean.getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {


						entity.setSrlm_advance_payment_approve_total(rowSet.getLong("advance_payment_approve_total"));
						entity.setSrlm_advance_payment_approve_total_qty(rowSet.getLong("advance_payment_approve_total_qty"));
						entity.setSrlm_advance_payment_approve_total_amt(rowSet.getBigDecimal("advance_payment_approve_total_amt"));
						entity.setSrlm_advance_payment_issued_total(rowSet.getLong("advance_payment_issued_total"));
						entity.setSrlm_advance_payment_issued_total_qty(rowSet.getLong("advance_payment_issued_total_qty"));
						entity.setSrlm_advance_payment_issued_total_amt(rowSet.getBigDecimal("advance_payment_issued_total_amt"));

	            	   
	            	   
	            	        entity.setSrlm_till_advance_payment_approve_total(rowSet.getLong("till_advance_payment_approve_total"));
							entity.setSrlm_till_advance_payment_approve_total_qty(rowSet.getLong("till_advance_payment_approve_total_qty"));
							entity.setSrlm_till_advance_payment_approve_total_amt(rowSet.getBigDecimal("till_advance_payment_approve_total_amt"));
							
							entity.setSrlm_till_advance_payment_issued_total(rowSet.getLong("till_advance_payment_issued_total"));
							entity.setSrlm_till_advance_payment_issued_total_qty(rowSet.getLong("till_advance_payment_issued_total_qty"));
							entity.setSrlm_till_advance_payment_issued_total_amt(rowSet.getBigDecimal("till_advance_payment_issued_total_amt"));
							

							entity.setSrlm_intermediate_payment_approve_total(rowSet.getLong("intermediate_payment_approve_total"));
							entity.setSrlm_intermediate_payment_approve_total_qty(rowSet.getLong("intermediate_payment_approve_total_qty"));
							entity.setSrlm_intermediate_payment_approve_total_amt(rowSet.getBigDecimal("intermediate_payment_approve_total_amt"));
							entity.setSrlm_intermediate_payment_issued_total(rowSet.getLong("intermediate_payment_issued_total"));
							entity.setSrlm_intermediate_payment_issued_total_qty(rowSet.getLong("intermediate_payment_issued_total_qty"));
							entity.setSrlm_intermediate_payment_issued_total_amt(rowSet.getBigDecimal("intermediate_payment_issued_total_amt"));

							
							entity.setSrlm_till_intermediate_payment_approve_total(rowSet.getLong("till_intermediate_payment_approve_total"));
							entity.setSrlm_till_intermediate_payment_approve_total_qty(rowSet.getLong("till_intermediate_payment_approve_total_qty"));
							entity.setSrlm_till_intermediate_payment_approve_total_amt(rowSet.getBigDecimal("till_intermediate_payment_approve_total_amt"));
							entity.setSrlm_till_intermediate_payment_issued_total(rowSet.getLong("till_intermediate_payment_issued_total"));
							entity.setSrlm_till_intermediate_payment_issued_total_qty(rowSet.getLong("till_intermediate_payment_issued_total_qty"));
							entity.setSrlm_till_intermediate_payment_issued_total_amt(rowSet.getBigDecimal("till_intermediate_payment_issued_total_amt"));

							entity.setSrlm_final_payment_approve_total(rowSet.getLong("final_payment_approve_total"));
							entity.setSrlm_final_payment_approve_total_qty(rowSet.getLong("final_payment_approve_total_qty"));
							entity.setSrlm_final_payment_approve_total_amt(rowSet.getBigDecimal("final_payment_approve_total_amt"));
							entity.setSrlm_final_payment_issued_total(rowSet.getLong("final_payment_issued_total"));
							entity.setSrlm_final_payment_issued_total_qty(rowSet.getLong("final_payment_issued_total_qty"));
							entity.setSrlm_final_payment_issued_total_amt(rowSet.getBigDecimal("final_payment_issued_total_amt"));

							
							entity.setSrlm_till_final_payment_approve_total(rowSet.getLong("till_final_payment_approve_total"));
							entity.setSrlm_till_final_payment_approve_total_qty(rowSet.getLong("till_final_payment_approve_total_qty"));
							entity.setSrlm_till_final_payment_approve_total_amt(rowSet.getBigDecimal("till_final_payment_approve_total_amt"));
							entity.setSrlm_till_final_payment_issued_total(rowSet.getLong("till_final_payment_issued_total"));
							entity.setSrlm_till_final_payment_issued_total_qty(rowSet.getLong("till_final_payment_issued_total_qty"));
							entity.setSrlm_till_final_payment_issued_total_amt(rowSet.getBigDecimal("till_final_payment_issued_total_amt"));

							
						
						/*	entity.setSrlm_advance_payment_inprocess(rowSet.getLong("advance_payment_inprocess"));
							entity.setSrlm_advance_payment_inprocess_total_amt(rowSet.getBigDecimal("advance_payment_inprocess_total_amt"));
							
							entity.setSrlm_advance_payment_failed(rowSet.getLong("advance_payment_failed"));
							entity.setSrlm_advance_payment_failed_total_amt(rowSet.getBigDecimal("advance_payment_failed_total_amt"));
							
							entity.setSrlm_advance_payment_success(rowSet.getLong("advance_payment_success"));
							entity.setSrlm_advance_payment_success_total_amt(rowSet.getBigDecimal("advance_payment_success_total_amt"));
						 */
							
							
							entity.setSrlm_till_advance_payment_inprocess(rowSet.getLong("till_advance_payment_inprocess"));
							entity.setSrlm_till_advance_payment_inprocess_total_amt(rowSet.getBigDecimal("till_advance_payment_inprocess_total_amt"));
							
							entity.setSrlm_till_advance_payment_failed(rowSet.getLong("till_advance_payment_failed"));
							entity.setSrlm_till_advance_payment_failed_total_amt(rowSet.getBigDecimal("till_advance_payment_failed_total_amt"));
							
							entity.setSrlm_till_advance_payment_success(rowSet.getLong("till_advance_payment_success"));
							entity.setSrlm_till_advance_payment_success_total_amt(rowSet.getBigDecimal("till_advance_payment_success_total_amt"));
							
							
						/*	entity.setSrlm_intermediate_payment_inprocess(rowSet.getLong("intermediate_payment_inprocess"));
							entity.setSrlm_intermediate_payment_inprocess_total_amt(rowSet.getBigDecimal("intermediate_payment_inprocess_total_amt"));
							
							entity.setSrlm_intermediate_payment_failed(rowSet.getLong("intermediate_payment_failed"));
							entity.setSrlm_intermediate_payment_failed_total_amt(rowSet.getBigDecimal("intermediate_payment_failed_total_amt"));
							
							entity.setSrlm_intermediate_payment_success(rowSet.getLong("intermediate_payment_success"));
							entity.setSrlm_intermediate_payment_success_total_amt(rowSet.getBigDecimal("intermediate_payment_success_total_amt"));
							*/
							
							
							entity.setSrlm_till_intermediate_payment_inprocess(rowSet.getLong("till_intermediate_payment_inprocess"));
							entity.setSrlm_till_intermediate_payment_inprocess_total_amt(rowSet.getBigDecimal("till_intermediate_payment_inprocess_total_amt"));
							
							entity.setSrlm_till_intermediate_payment_failed(rowSet.getLong("till_intermediate_payment_failed"));
							entity.setSrlm_till_intermediate_payment_failed_total_amt(rowSet.getBigDecimal("till_intermediate_payment_failed_total_amt"));
							
							entity.setSrlm_till_intermediate_payment_success(rowSet.getLong("till_intermediate_payment_success"));
							entity.setSrlm_till_intermediate_payment_success_total_amt(rowSet.getBigDecimal("till_intermediate_payment_success_total_amt"));
							
							/*
							entity.setSrlm_final_payment_inprocess(rowSet.getLong("final_payment_inprocess"));
							entity.setSrlm_final_payment_inprocess_total_amt(rowSet.getBigDecimal("final_payment_inprocess_total_amt"));
							
							entity.setSrlm_final_payment_failed(rowSet.getLong("final_payment_failed"));
							entity.setSrlm_final_payment_failed_total_amt(rowSet.getBigDecimal("final_payment_failed_total_amt"));
							
							entity.setSrlm_final_payment_success(rowSet.getLong("final_payment_success"));
							entity.setSrlm_final_payment_success_total_amt(rowSet.getBigDecimal("final_payment_success_total_amt"));
							 */
							
							
							entity.setSrlm_till_final_payment_inprocess(rowSet.getLong("till_final_payment_inprocess"));
							entity.setSrlm_till_final_payment_inprocess_total_amt(rowSet.getBigDecimal("till_final_payment_inprocess_total_amt"));
							
							entity.setSrlm_till_final_payment_failed(rowSet.getLong("till_final_payment_failed"));
							entity.setSrlm_till_final_payment_failed_total_amt(rowSet.getBigDecimal("till_final_payment_failed_total_amt"));
							
							entity.setSrlm_till_final_payment_success(rowSet.getLong("till_final_payment_success"));
							entity.setSrlm_till_final_payment_success_total_amt(rowSet.getBigDecimal("till_final_payment_success_total_amt"));

	               }else if(subDepartmentBean.getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {   

	            	    entity.setWcd_advance_payment_approve_total(rowSet.getLong("advance_payment_approve_total"));
						entity.setWcd_advance_payment_approve_total_qty(rowSet.getLong("advance_payment_approve_total_qty"));
						entity.setWcd_advance_payment_approve_total_amt(rowSet.getBigDecimal("advance_payment_approve_total_amt"));
						entity.setWcd_advance_payment_issued_total(rowSet.getLong("advance_payment_issued_total"));
						entity.setWcd_advance_payment_issued_total_qty(rowSet.getLong("advance_payment_issued_total_qty"));
						entity.setWcd_advance_payment_issued_total_amt(rowSet.getBigDecimal("advance_payment_issued_total_amt"));
	            	   
	            	    entity.setWcd_till_advance_payment_approve_total(rowSet.getLong("till_advance_payment_approve_total"));
						entity.setWcd_till_advance_payment_approve_total_qty(rowSet.getLong("till_advance_payment_approve_total_qty"));
						entity.setWcd_till_advance_payment_approve_total_amt(rowSet.getBigDecimal("till_advance_payment_approve_total_amt"));
						
						entity.setWcd_till_advance_payment_issued_total(rowSet.getLong("till_advance_payment_issued_total"));
						entity.setWcd_till_advance_payment_issued_total_qty(rowSet.getLong("till_advance_payment_issued_total_qty"));
						entity.setWcd_till_advance_payment_issued_total_amt(rowSet.getBigDecimal("till_advance_payment_issued_total_amt"));
						
					
						entity.setWcd_intermediate_payment_approve_total(rowSet.getLong("intermediate_payment_approve_total"));
						entity.setWcd_intermediate_payment_approve_total_qty(rowSet.getLong("intermediate_payment_approve_total_qty"));
						entity.setWcd_intermediate_payment_approve_total_amt(rowSet.getBigDecimal("intermediate_payment_approve_total_amt"));
						entity.setWcd_intermediate_payment_issued_total(rowSet.getLong("intermediate_payment_issued_total"));
						entity.setWcd_intermediate_payment_issued_total_qty(rowSet.getLong("intermediate_payment_issued_total_qty"));
						entity.setWcd_intermediate_payment_issued_total_amt(rowSet.getBigDecimal("intermediate_payment_issued_total_amt"));

						
						entity.setWcd_till_intermediate_payment_approve_total(rowSet.getLong("till_intermediate_payment_approve_total"));
						entity.setWcd_till_intermediate_payment_approve_total_qty(rowSet.getLong("till_intermediate_payment_approve_total_qty"));
						entity.setWcd_till_intermediate_payment_approve_total_amt(rowSet.getBigDecimal("till_intermediate_payment_approve_total_amt"));
						entity.setWcd_till_intermediate_payment_issued_total(rowSet.getLong("till_intermediate_payment_issued_total"));
						entity.setWcd_till_intermediate_payment_issued_total_qty(rowSet.getLong("till_intermediate_payment_issued_total_qty"));
						entity.setWcd_till_intermediate_payment_issued_total_amt(rowSet.getBigDecimal("till_intermediate_payment_issued_total_amt"));

						entity.setWcd_final_payment_approve_total(rowSet.getLong("final_payment_approve_total"));
						entity.setWcd_final_payment_approve_total_qty(rowSet.getLong("final_payment_approve_total_qty"));
						entity.setWcd_final_payment_approve_total_amt(rowSet.getBigDecimal("final_payment_approve_total_amt"));
						entity.setWcd_final_payment_issued_total(rowSet.getLong("final_payment_issued_total"));
						entity.setWcd_final_payment_issued_total_qty(rowSet.getLong("final_payment_issued_total_qty"));
						entity.setWcd_final_payment_issued_total_amt(rowSet.getBigDecimal("final_payment_issued_total_amt"));
						
						
						entity.setWcd_till_final_payment_approve_total(rowSet.getLong("till_final_payment_approve_total"));
						entity.setWcd_till_final_payment_approve_total_qty(rowSet.getLong("till_final_payment_approve_total_qty"));
						entity.setWcd_till_final_payment_approve_total_amt(rowSet.getBigDecimal("till_final_payment_approve_total_amt"));
						entity.setWcd_till_final_payment_issued_total(rowSet.getLong("till_final_payment_issued_total"));
						entity.setWcd_till_final_payment_issued_total_qty(rowSet.getLong("till_final_payment_issued_total_qty"));
						entity.setWcd_till_final_payment_issued_total_amt(rowSet.getBigDecimal("till_final_payment_issued_total_amt"));
						
						/*
						entity.setWcd_advance_payment_inprocess(rowSet.getLong("advance_payment_inprocess"));
						entity.setWcd_advance_payment_inprocess_total_amt(rowSet.getBigDecimal("advance_payment_inprocess_total_amt"));
						
						entity.setWcd_advance_payment_failed(rowSet.getLong("advance_payment_failed"));
						entity.setWcd_advance_payment_failed_total_amt(rowSet.getBigDecimal("advance_payment_failed_total_amt"));
						
						entity.setWcd_advance_payment_success(rowSet.getLong("advance_payment_success"));
						entity.setWcd_advance_payment_success_total_amt(rowSet.getBigDecimal("advance_payment_success_total_amt"));
						 */
						
						entity.setWcd_till_advance_payment_inprocess(rowSet.getLong("till_advance_payment_inprocess"));
						entity.setWcd_till_advance_payment_inprocess_total_amt(rowSet.getBigDecimal("till_advance_payment_inprocess_total_amt"));
						
						entity.setWcd_till_advance_payment_failed(rowSet.getLong("till_advance_payment_failed"));
						entity.setWcd_till_advance_payment_failed_total_amt(rowSet.getBigDecimal("till_advance_payment_failed_total_amt"));
						
						entity.setWcd_till_advance_payment_success(rowSet.getLong("till_advance_payment_success"));
						entity.setWcd_till_advance_payment_success_total_amt(rowSet.getBigDecimal("till_advance_payment_success_total_amt"));
						
						/*
						entity.setWcd_intermediate_payment_inprocess(rowSet.getLong("intermediate_payment_inprocess"));
						entity.setWcd_intermediate_payment_inprocess_total_amt(rowSet.getBigDecimal("intermediate_payment_inprocess_total_amt"));
						
						entity.setWcd_intermediate_payment_failed(rowSet.getLong("intermediate_payment_failed"));
						entity.setWcd_intermediate_payment_failed_total_amt(rowSet.getBigDecimal("intermediate_payment_failed_total_amt"));
						
						entity.setWcd_intermediate_payment_success(rowSet.getLong("intermediate_payment_success"));
						entity.setWcd_intermediate_payment_success_total_amt(rowSet.getBigDecimal("intermediate_payment_success_total_amt"));

						*/
						entity.setWcd_till_intermediate_payment_inprocess(rowSet.getLong("till_intermediate_payment_inprocess"));
						entity.setWcd_till_intermediate_payment_inprocess_total_amt(rowSet.getBigDecimal("till_intermediate_payment_inprocess_total_amt"));
						
						entity.setWcd_till_intermediate_payment_failed(rowSet.getLong("till_intermediate_payment_failed"));
						entity.setWcd_till_intermediate_payment_failed_total_amt(rowSet.getBigDecimal("till_intermediate_payment_failed_total_amt"));
						
						entity.setWcd_till_intermediate_payment_success(rowSet.getLong("till_intermediate_payment_success"));
						entity.setWcd_till_intermediate_payment_success_total_amt(rowSet.getBigDecimal("till_intermediate_payment_success_total_amt"));
						
						/*
						entity.setWcd_final_payment_inprocess(rowSet.getLong("final_payment_inprocess"));
						entity.setWcd_final_payment_inprocess_total_amt(rowSet.getBigDecimal("final_payment_inprocess_total_amt"));
						
						entity.setWcd_final_payment_failed(rowSet.getLong("final_payment_failed"));
						entity.setWcd_final_payment_failed_total_amt(rowSet.getBigDecimal("final_payment_failed_total_amt"));
						
						entity.setWcd_final_payment_success(rowSet.getLong("final_payment_success"));
						entity.setWcd_final_payment_success_total_amt(rowSet.getBigDecimal("final_payment_success_total_amt"));

						*/					
						entity.setWcd_till_final_payment_inprocess(rowSet.getLong("till_final_payment_inprocess"));
						entity.setWcd_till_final_payment_inprocess_total_amt(rowSet.getBigDecimal("till_final_payment_inprocess_total_amt"));
						
						entity.setWcd_till_final_payment_failed(rowSet.getLong("till_final_payment_failed"));
						entity.setWcd_till_final_payment_failed_total_amt(rowSet.getBigDecimal("till_final_payment_failed_total_amt"));
						
						entity.setWcd_till_final_payment_success(rowSet.getLong("till_final_payment_success"));
						entity.setWcd_till_final_payment_success_total_amt(rowSet.getBigDecimal("till_final_payment_success_total_amt"));

	               }
				
				entityList.add(entity);
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}
		return entityList;
	}

	
	@Override
	public List<DashBoardMatrixReport> calculateUniformOrderData(Long sessionId) {
		String sql ="SELECT sub_department_id, " + 
				" COUNT(order_id) AS work_order_created_total, " + 
				" SUM(total_order_qty) AS work_order_created_total_qty," + 
				" SUM(total_order_qty*unit_price) AS work_order_created_total_amt," + 
				//" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_PAYMENT_FILE_CREATED +") THEN 1 ELSE 0 END) AS advance_payment_approve_total," + 
				//" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_PAYMENT_FILE_CREATED +") THEN total_order_qty ELSE 0 END) AS advance_payment_approve_total_qty," + 
				//" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_PAYMENT_FILE_CREATED +") THEN (total_order_qty*unit_price) ELSE 0 END) AS advance_payment_approve_total_amt," +
				//" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_PAYMENT_FILE_CREATED +") THEN (initial_release_amount) ELSE 0 END) AS advance_payment_approve_total_release_amt," +
				//" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_PAYMENT_FILE_SIGNED +") THEN 1 ELSE 0 END) AS advance_payment_issued_total," + 
				//" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_PAYMENT_FILE_SIGNED +") THEN total_order_qty ELSE 0 END) AS advance_payment_issued_total_qty," + 
				//" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_PAYMENT_FILE_SIGNED +") THEN (total_order_qty*unit_price) ELSE 0 END) AS advance_payment_issued_total_amt," +
				//" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_PAYMENT_FILE_SIGNED +") THEN (initial_release_amount) ELSE 0 END) AS advance_payment_issued_total_release_amt," +

				" SUM(CASE WHEN ((A.order_status="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_INITIATED +" ) OR (A.order_status="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_INPROCESS +")) THEN 1 ELSE 0 END) AS advance_payment_inprocess," +
				" SUM(CASE WHEN ((A.order_status="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_INITIATED +") OR (A.order_status="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_INPROCESS +")) THEN initial_release_amount ELSE 0 END) AS advance_payment_inprocess_total_amt," +
				" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +" AND A.order_status<=16) THEN 1 ELSE 0 END) AS advance_payment_success," + 
				" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +" AND A.order_status<=16) THEN (initial_release_amount) ELSE 0 END) AS advance_payment_success_total_amt," + 
				" SUM(CASE WHEN (A.order_status="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_FAILED +") THEN 1 ELSE 0 END) AS advance_payment_failed," + 
				" SUM(CASE WHEN (A.order_status="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_FAILED +") THEN (initial_release_amount) ELSE 0 END) AS advance_payment_failed_total_amt," + 
				
				" SUM(CASE WHEN ((A.order_status>="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +" AND A.order_status<=16) AND (A.intermediate_payment_status="+ Constants.INTERMEDIATE_PAYMENT_INITIATED +" OR A.intermediate_payment_status="+ Constants.INTERMEDIATE_PAYMENT_INPROCESS +")) THEN 1 ELSE 0 END) AS intermediate_payment_inprocess," +
			    " SUM(CASE WHEN ((A.order_status>="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +" AND A.order_status<=16) AND (A.intermediate_payment_status="+ Constants.INTERMEDIATE_PAYMENT_INITIATED +" OR A.intermediate_payment_status="+ Constants.INTERMEDIATE_PAYMENT_INPROCESS +")) THEN A.intermediate_release_amount ELSE 0 END) AS intermediate_payment_inprocess_total_amt," +
				" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +" AND A.order_status<=16 AND A.intermediate_payment_status="+ Constants.INTERMEDIATE_PAYMENT_SUCCESS +") THEN 1 ELSE 0 END) AS intermediate_payment_success," + 
				" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +" AND A.order_status<=16 AND A.intermediate_payment_status="+ Constants.INTERMEDIATE_PAYMENT_SUCCESS +" ) THEN (A.intermediate_release_amount) ELSE 0 END) AS intermediate_payment_success_total_amt," + 
				" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +" AND A.order_status<=16 AND A.intermediate_payment_status="+ Constants.INTERMEDIATE_PAYMENT_FAILED +") THEN 1 ELSE 0 END) AS intermediate_payment_failed," + 
				" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_INITIAL_PAYMENT_SUCCESS +" AND A.order_status<=16 AND A.intermediate_payment_status="+ Constants.INTERMEDIATE_PAYMENT_FAILED +" ) THEN (A.intermediate_release_amount) ELSE 0 END) AS intermediate_payment_failed_total_amt," + 

				" SUM(CASE WHEN ((A.order_status="+ Constants.ORDER_STATUS_FINAL_PAYMENT_INITIATED +") OR (A.order_status="+ Constants.ORDER_STATUS_FINAL_PAYMENT_INPROCESS +")) THEN 1 ELSE 0 END) AS final_payment_inprocess," +
				" SUM(CASE WHEN ((A.order_status="+ Constants.ORDER_STATUS_FINAL_PAYMENT_INITIATED +") OR (A.order_status="+ Constants.ORDER_STATUS_FINAL_PAYMENT_INPROCESS +")) THEN A.final_release_amount ELSE 0 END) AS final_payment_inprocess_total_amt," +
				" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_FINAL_PAYMENT_SUCCESS +" AND A.order_status<=16) THEN 1 ELSE 0 END) AS final_payment_success," + 
				" SUM(CASE WHEN (A.order_status>="+ Constants.ORDER_STATUS_FINAL_PAYMENT_SUCCESS +" AND A.order_status<=16 ) THEN (A.final_release_amount) ELSE 0 END) AS final_payment_success_total_amt," + 
				" SUM(CASE WHEN (A.order_status="+ Constants.ORDER_STATUS_FINAL_PAYMENT_FAILED +") THEN 1 ELSE 0 END) AS final_payment_failed," + 
				" SUM(CASE WHEN (A.order_status="+ Constants.ORDER_STATUS_FINAL_PAYMENT_FAILED +") THEN (A.final_release_amount) ELSE 0 END) AS final_payment_failed_total_amt," + 
				
				"SUM(A.delivered_qty) AS delivered_qty ," + 
				"SUM(CASE WHEN (A.order_status>=8 AND A.order_status<=16) THEN A.rejected_qty ELSE 0 END) AS rejected_qty, " + 
				"SUM(CASE WHEN (A.order_status>=8 AND A.order_status<=16) THEN (total_order_qty-(A.delivered_qty+A.rejected_qty)) ELSE 0 END) AS short_sell, " + 
				"SUM(CASE WHEN (A.order_status>=8 AND A.order_status<=16) THEN 1 ELSE 0 END) AS delvered_order," + 
				"SUM(CASE WHEN (A.delivered_qty>0 AND A.order_status<8) THEN 1 ELSE 0 END) AS partial_delvered_order,"+
				
				"SUM(A.ready_to_delivered_qty) AS ready_to_delivered_qty ," +
				"SUM(A.ready_to_rejected_qty) AS ready_to_rejected_qty ," +
				"SUM(A.stitched_qty) AS stitched_qty ," +
				
				"SUM(CASE WHEN (A.stitched_qty>=A.total_order_qty) THEN 1 ELSE 0 END) AS delvered_stitched_order, " +
				"SUM(CASE WHEN (A.stitched_qty>0 and (A.stitched_qty<A.total_order_qty) ) THEN 1 ELSE 0 END) AS partial_delvered_stitched_order, " +
				
				"SUM(CASE WHEN (A.ready_to_delivered_qty>= A.total_order_qty) THEN 1 ELSE 0 END) AS ready_to_delivered_order, " +
				"SUM(CASE WHEN (A.ready_to_delivered_qty>0 and A.ready_to_delivered_qty<A.total_order_qty) THEN 1 ELSE 0 END) AS partial_ready_to_delivered_order, " +

				
				" is_urban,order_status,state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id " + 
				" FROM tbl_school_uniform_order AS A WHERE 1 AND A.session_id = "+sessionId+" "
				+ " GROUP BY sub_department_id,state_demography_id,district_demography_id,block_demography_id,localbody_demography_id,educationblock_demography_id,is_urban ";
		
	
		
		List<DashBoardMatrixReport> entityList = new ArrayList<DashBoardMatrixReport>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
			while (rowSet.next()) {
				DashBoardMatrixReport entity = new DashBoardMatrixReport();
				Long state_demography_id= rowSet.getLong("state_demography_id");
				state_demography_id = (null != state_demography_id && state_demography_id>0)? state_demography_id : 0L ;
				
				Long district_demography_id= rowSet.getLong("district_demography_id");
				district_demography_id = (null != district_demography_id && district_demography_id>0)? district_demography_id : 0L ;
				
				Long localbody_demography_id= rowSet.getLong("localbody_demography_id");
				localbody_demography_id = (null != localbody_demography_id && localbody_demography_id>0)? localbody_demography_id : 0L ;
				
				Long block_demography_id= rowSet.getLong("block_demography_id");
				block_demography_id = (null != block_demography_id && block_demography_id>0)? block_demography_id : 0L ;
				
				Long educationblock_demography_id= rowSet.getLong("educationblock_demography_id");
				educationblock_demography_id = (null != educationblock_demography_id && educationblock_demography_id>0)? educationblock_demography_id : 0L ;
				
				entity.setStateDemographyId(state_demography_id);
				try {
					entity.setState(CommonData.getInstance().demography.get(state_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
				
				}
				
				entity.setDistrictDemographyId(district_demography_id);
				
				try {
					entity.setDistrict(CommonData.getInstance().demography.get(district_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setDistrict("");
				}
				
				entity.setLocalbodyDemographyId(localbody_demography_id);
			
				try {
					entity.setLocalbody(CommonData.getInstance().demography.get(localbody_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setLocalbody("");
				}
				
				entity.setBlockDemographyId(block_demography_id);
				
				try {
					entity.setBlock(CommonData.getInstance().demography.get(block_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setBlock("");
				}
				entity.setEducationblockDemographyId(educationblock_demography_id);
				try {
					entity.setEducationblock(CommonData.getInstance().demography.get(educationblock_demography_id).getDemoGraphyNameEnglish());
				}catch (Exception e) {
					entity.setEducationblock("");
				}
				   entity.setIsUrban(rowSet.getLong("is_urban"));
				   SubDepartmentBean subDepartmentBean =CommonData.getInstance().subDepartmentBean.get(rowSet.getLong("sub_department_id"));
				
				  // entity.setDelivered_qty(rowSet.getLong("delivered_qty"));
				   //entity.setRejected_qty(rowSet.getLong("rejected_qty"));
				   //entity.setShort_sell(rowSet.getLong("short_sell"));
				   //entity.setDelvered_order(rowSet.getLong("delvered_order"));
				   //entity.setPartial_delvered_order(rowSet.getLong("partial_delvered_order"));

				   if(subDepartmentBean.getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
	            	   entity.setSulm_work_order_created_total(rowSet.getLong("work_order_created_total"));
	            	   entity.setSulm_work_order_created_total_qty(rowSet.getLong("work_order_created_total_qty"));
	            	   entity.setSulm_work_order_created_total_amt(rowSet.getBigDecimal("work_order_created_total_amt"));
	            	   
	            	//   entity.setSulm_advance_payment_approve_total(rowSet.getLong("advance_payment_approve_total"));
	            	 //  entity.setSulm_advance_payment_approve_total_qty(rowSet.getLong("advance_payment_approve_total_qty"));
	            	 //  entity.setSulm_advance_payment_approve_total_amt(rowSet.getBigDecimal("advance_payment_approve_total_amt"));
	            	 //  entity.setSulm_advance_payment_approve_total_release_amt(rowSet.getBigDecimal("advance_payment_approve_total_release_amt"));
	            	   
	            	 //  entity.setSulm_advance_payment_issued_total(rowSet.getLong("advance_payment_issued_total"));
	            	 //  entity.setSulm_advance_payment_issued_total_qty(rowSet.getLong("advance_payment_issued_total_qty"));
	            	 //  entity.setSulm_advance_payment_issued_total_amt(rowSet.getBigDecimal("advance_payment_issued_total_amt"));
	            	 //  entity.setSulm_advance_payment_issued_total_release_amt(rowSet.getBigDecimal("advance_payment_issued_total_release_amt"));
	            	   
	            	   entity.setSulm_advance_payment_inprocess(rowSet.getLong("advance_payment_inprocess"));
	            	   entity.setSulm_advance_payment_inprocess_total_amt(rowSet.getBigDecimal("advance_payment_inprocess_total_amt"));
	            	   
	            	   entity.setSulm_advance_payment_failed(rowSet.getLong("advance_payment_failed"));
	            	   entity.setSulm_advance_payment_failed_total_amt(rowSet.getBigDecimal("advance_payment_failed_total_amt"));
	            	   
	            	   entity.setSulm_advance_payment_success(rowSet.getLong("advance_payment_success"));
	            	   entity.setSulm_advance_payment_success_total_amt(rowSet.getBigDecimal("advance_payment_success_total_amt"));
	            	   

	            	   
	            	   entity.setSulm_intermediate_payment_inprocess(rowSet.getLong("intermediate_payment_inprocess"));
	            	   entity.setSulm_intermediate_payment_inprocess_total_amt(rowSet.getBigDecimal("intermediate_payment_inprocess_total_amt"));
	            	   
	            	   entity.setSulm_intermediate_payment_failed(rowSet.getLong("intermediate_payment_failed"));
	            	   entity.setSulm_intermediate_payment_failed_total_amt(rowSet.getBigDecimal("intermediate_payment_failed_total_amt"));
	            	   
	            	   entity.setSulm_intermediate_payment_success(rowSet.getLong("intermediate_payment_success"));
	            	   entity.setSulm_intermediate_payment_success_total_amt(rowSet.getBigDecimal("intermediate_payment_success_total_amt"));

	            	   entity.setSulm_final_payment_inprocess(rowSet.getLong("final_payment_inprocess"));
	            	   entity.setSulm_final_payment_inprocess_total_amt(rowSet.getBigDecimal("final_payment_inprocess_total_amt"));
	            	   
	            	   entity.setSulm_final_payment_failed(rowSet.getLong("final_payment_failed"));
	            	   entity.setSulm_final_payment_failed_total_amt(rowSet.getBigDecimal("final_payment_failed_total_amt"));
	            	   
	            	   entity.setSulm_final_payment_success(rowSet.getLong("final_payment_success"));
	            	   entity.setSulm_final_payment_success_total_amt(rowSet.getBigDecimal("final_payment_success_total_amt"));
	            	   
	            	   entity.setSulm_delivered_qty(rowSet.getLong("delivered_qty"));
					   entity.setSulm_rejected_qty(rowSet.getLong("rejected_qty"));
					   entity.setSulm_short_sell(rowSet.getLong("short_sell"));
					   entity.setSulm_delvered_order(rowSet.getLong("delvered_order"));
					   entity.setSulm_partial_delvered_order(rowSet.getLong("partial_delvered_order"));
					   
					   entity.setSulm_ready_to_delivered_qty(rowSet.getLong("ready_to_delivered_qty"));
					   entity.setSulm_ready_to_rejected_qty(rowSet.getLong("ready_to_rejected_qty"));
					   
					   entity.setSulm_stitched_qty(rowSet.getLong("stitched_qty"));
					   entity.setSulm_delvered_stitched_order(rowSet.getLong("delvered_stitched_order"));
					   entity.setSulm_partial_delvered_stitched_order(rowSet.getLong("partial_delvered_stitched_order"));
					   entity.setSulm_ready_to_delivered_order(rowSet.getLong("ready_to_delivered_order"));
					   entity.setSulm_partial_ready_to_delivered_order(rowSet.getLong("partial_ready_to_delivered_order"));
	            	   
	            	   
	               }else if(subDepartmentBean.getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
	            	   entity.setSrlm_work_order_created_total(rowSet.getLong("work_order_created_total"));
	            	   entity.setSrlm_work_order_created_total_qty(rowSet.getLong("work_order_created_total_qty"));
	            	   entity.setSrlm_work_order_created_total_amt(rowSet.getBigDecimal("work_order_created_total_amt"));
	            	   
	           // 	   entity.setSrlm_advance_payment_approve_total(rowSet.getLong("advance_payment_approve_total"));
	          //  	   entity.setSrlm_advance_payment_approve_total_qty(rowSet.getLong("advance_payment_approve_total_qty"));
	          //  	   entity.setSrlm_advance_payment_approve_total_amt(rowSet.getBigDecimal("advance_payment_approve_total_amt"));
	          //  	   entity.setSrlm_advance_payment_approve_total_release_amt(rowSet.getBigDecimal("advance_payment_approve_total_release_amt"));
	            	   
	          //  	   entity.setSrlm_advance_payment_issued_total(rowSet.getLong("advance_payment_issued_total"));
	          //  	   entity.setSrlm_advance_payment_issued_total_qty(rowSet.getLong("advance_payment_issued_total_qty"));
	          //  	   entity.setSrlm_advance_payment_issued_total_amt(rowSet.getBigDecimal("advance_payment_issued_total_amt"));
	          //  	   entity.setSrlm_advance_payment_issued_total_release_amt(rowSet.getBigDecimal("advance_payment_issued_total_release_amt"));
	            	   
	            	   entity.setSrlm_advance_payment_inprocess(rowSet.getLong("advance_payment_inprocess"));
	            	   entity.setSrlm_advance_payment_inprocess_total_amt(rowSet.getBigDecimal("advance_payment_inprocess_total_amt"));
	            	   
	            	   entity.setSrlm_advance_payment_failed(rowSet.getLong("advance_payment_failed"));
	            	   entity.setSrlm_advance_payment_failed_total_amt(rowSet.getBigDecimal("advance_payment_failed_total_amt"));
	            	   
	            	   entity.setSrlm_advance_payment_success(rowSet.getLong("advance_payment_success"));
	            	   entity.setSrlm_advance_payment_success_total_amt(rowSet.getBigDecimal("advance_payment_success_total_amt"));
	            	   
	            	   

	            	   entity.setSrlm_intermediate_payment_inprocess(rowSet.getLong("intermediate_payment_inprocess"));
	            	   entity.setSrlm_intermediate_payment_inprocess_total_amt(rowSet.getBigDecimal("intermediate_payment_inprocess_total_amt"));
	            	   
	            	   entity.setSrlm_intermediate_payment_failed(rowSet.getLong("intermediate_payment_failed"));
	            	   entity.setSrlm_intermediate_payment_failed_total_amt(rowSet.getBigDecimal("intermediate_payment_failed_total_amt"));
	            	   
	            	   entity.setSrlm_intermediate_payment_success(rowSet.getLong("intermediate_payment_success"));
	            	   entity.setSrlm_intermediate_payment_success_total_amt(rowSet.getBigDecimal("intermediate_payment_success_total_amt"));

	            	   entity.setSrlm_final_payment_inprocess(rowSet.getLong("final_payment_inprocess"));
	            	   entity.setSrlm_final_payment_inprocess_total_amt(rowSet.getBigDecimal("final_payment_inprocess_total_amt"));
	            	   
	            	   entity.setSrlm_final_payment_failed(rowSet.getLong("final_payment_failed"));
	            	   entity.setSrlm_final_payment_failed_total_amt(rowSet.getBigDecimal("final_payment_failed_total_amt"));
	            	   
	            	   entity.setSrlm_final_payment_success(rowSet.getLong("final_payment_success"));
	            	   entity.setSrlm_final_payment_success_total_amt(rowSet.getBigDecimal("final_payment_success_total_amt"));
	            	   
	            	   entity.setSrlm_delivered_qty(rowSet.getLong("delivered_qty"));
					   entity.setSrlm_rejected_qty(rowSet.getLong("rejected_qty"));
					   entity.setSrlm_short_sell(rowSet.getLong("short_sell"));
					   entity.setSrlm_delvered_order(rowSet.getLong("delvered_order"));
					   entity.setSrlm_partial_delvered_order(rowSet.getLong("partial_delvered_order"));

					   entity.setSrlm_ready_to_delivered_qty(rowSet.getLong("ready_to_delivered_qty"));
					   entity.setSrlm_ready_to_rejected_qty(rowSet.getLong("ready_to_rejected_qty"));

					   entity.setSrlm_stitched_qty(rowSet.getLong("stitched_qty"));
					   entity.setSrlm_delvered_stitched_order(rowSet.getLong("delvered_stitched_order"));
					   entity.setSrlm_partial_delvered_stitched_order(rowSet.getLong("partial_delvered_stitched_order"));
					   entity.setSrlm_ready_to_delivered_order(rowSet.getLong("ready_to_delivered_order"));
					   entity.setSrlm_partial_ready_to_delivered_order(rowSet.getLong("partial_ready_to_delivered_order"));

					   
	               }else if(subDepartmentBean.getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {   
	            	   entity.setWcd_work_order_created_total(rowSet.getLong("work_order_created_total"));
	            	   entity.setWcd_work_order_created_total_qty(rowSet.getLong("work_order_created_total_qty"));
	            	   entity.setWcd_work_order_created_total_amt(rowSet.getBigDecimal("work_order_created_total_amt"));
	  
	          //  	   entity.setWcd_advance_payment_approve_total(rowSet.getLong("advance_payment_approve_total"));
	          //  	   entity.setWcd_advance_payment_approve_total_qty(rowSet.getLong("advance_payment_approve_total_qty"));
	          //  	   entity.setWcd_advance_payment_approve_total_amt(rowSet.getBigDecimal("advance_payment_approve_total_amt"));
	          //  	   entity.setWcd_advance_payment_approve_total_release_amt(rowSet.getBigDecimal("advance_payment_approve_total_release_amt"));
	            	   
	          //  	   entity.setWcd_advance_payment_issued_total(rowSet.getLong("advance_payment_issued_total"));
	          //  	   entity.setWcd_advance_payment_issued_total_qty(rowSet.getLong("advance_payment_issued_total_qty"));
	          //  	   entity.setWcd_advance_payment_issued_total_amt(rowSet.getBigDecimal("advance_payment_issued_total_amt"));
	          //  	   entity.setWcd_advance_payment_issued_total_release_amt(rowSet.getBigDecimal("advance_payment_issued_total_release_amt"));
	            	   
	            	   entity.setWcd_advance_payment_inprocess(rowSet.getLong("advance_payment_inprocess"));
	           	       entity.setWcd_advance_payment_inprocess_total_amt(rowSet.getBigDecimal("advance_payment_inprocess_total_amt"));
	            	   
	            	   entity.setWcd_advance_payment_failed(rowSet.getLong("advance_payment_failed"));
	            	   entity.setWcd_advance_payment_failed_total_amt(rowSet.getBigDecimal("advance_payment_failed_total_amt"));
	            	   
	            	   entity.setWcd_advance_payment_success(rowSet.getLong("advance_payment_success"));
	            	   entity.setWcd_advance_payment_success_total_amt(rowSet.getBigDecimal("advance_payment_success_total_amt"));
	            	  
	            	   entity.setWcd_intermediate_payment_inprocess(rowSet.getLong("intermediate_payment_inprocess"));
	            	   entity.setWcd_intermediate_payment_inprocess_total_amt(rowSet.getBigDecimal("intermediate_payment_inprocess_total_amt"));
	            	   
	            	   entity.setWcd_intermediate_payment_failed(rowSet.getLong("intermediate_payment_failed"));
	            	   entity.setWcd_intermediate_payment_failed_total_amt(rowSet.getBigDecimal("intermediate_payment_failed_total_amt"));
	            	   
	            	   entity.setWcd_intermediate_payment_success(rowSet.getLong("intermediate_payment_success"));
	            	   entity.setWcd_intermediate_payment_success_total_amt(rowSet.getBigDecimal("intermediate_payment_success_total_amt"));

	            	   entity.setWcd_final_payment_inprocess(rowSet.getLong("final_payment_inprocess"));
	            	   entity.setWcd_final_payment_inprocess_total_amt(rowSet.getBigDecimal("final_payment_inprocess_total_amt"));
	            	   
	            	   entity.setWcd_final_payment_failed(rowSet.getLong("final_payment_failed"));
	            	   entity.setWcd_final_payment_failed_total_amt(rowSet.getBigDecimal("final_payment_failed_total_amt"));
	            	   
	            	   entity.setWcd_final_payment_success(rowSet.getLong("final_payment_success"));
	            	   entity.setWcd_final_payment_success_total_amt(rowSet.getBigDecimal("final_payment_success_total_amt"));
	            	   
	            	   entity.setWcd_delivered_qty(rowSet.getLong("delivered_qty"));
					   entity.setWcd_rejected_qty(rowSet.getLong("rejected_qty"));
					   entity.setWcd_short_sell(rowSet.getLong("short_sell"));
					   entity.setWcd_delvered_order(rowSet.getLong("delvered_order"));
					   entity.setWcd_partial_delvered_order(rowSet.getLong("partial_delvered_order"));
					   
					   entity.setWcd_ready_to_delivered_qty(rowSet.getLong("ready_to_delivered_qty"));
					   entity.setWcd_ready_to_rejected_qty(rowSet.getLong("ready_to_rejected_qty"));
					   entity.setWcd_stitched_qty(rowSet.getLong("stitched_qty"));
					   entity.setWcd_delvered_stitched_order(rowSet.getLong("delvered_stitched_order"));
					   entity.setWcd_partial_delvered_stitched_order(rowSet.getLong("partial_delvered_stitched_order"));
					   entity.setWcd_ready_to_delivered_order(rowSet.getLong("ready_to_delivered_order"));
					   entity.setWcd_partial_ready_to_delivered_order(rowSet.getLong("partial_ready_to_delivered_order"));


	               }
				
				entityList.add(entity);
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}
		return entityList;
	}

	@Override
	public boolean isDataExist(DashBoardMatrixReport row, Long sessionId) {
		boolean returnCheck = false;
		
		DateFormat dateFormatMysql = new SimpleDateFormat("yyyy-MM-dd");
		//String reportDate = dateFormatMysql.format(previousDayDate);
		String compQuery = getMatrixKey(row, sessionId);
		String checkQuery = "select count(1) from " + Constants.report_table + " AS A " + compQuery + " ; ";
		System.out.println("isDataExits SQL-" + checkQuery);

		try {
			int check = jdbcTemplate.queryForObject(checkQuery, Integer.class);
			if (check >= 1) {
				returnCheck = true;
			}
		} catch (Exception exp) {
			logger.error("Exception while selecting date from report table:" + exp);
		}
		return returnCheck;
	}

	@Override
	public boolean updateDashBoardMatrixReport(String updateQuery) {
		boolean returnCheck = false;
		try {
			logger.info("updating report query | query:" + updateQuery);
			int check = jdbcTemplate.update(updateQuery);
			if (check >= 1) {
				returnCheck = true;
			}
		} catch (Exception exp) {
			logger.error("Exception while updating existing marker:" + exp);
		}
		return returnCheck;
	}

	@Override
	public boolean insertDashBoardMatrixReport(String insertQuery) {
		boolean returnCheck = false;
		try {
			logger.info("Insert report query | query:" + insertQuery);
			int check = jdbcTemplate.update(insertQuery);
			if (check >= 1) {
				returnCheck = true;
			}
		} catch (Exception exp) {
			logger.error("Exception while updating existing marker:" + exp);
		}
		return returnCheck;
	}
	
	public String getMatrixKey(DashBoardMatrixReport row, Long sessionId) {
		String compQuery = " WHERE ";
		
		if (row.getStateDemographyId() != null) {
			compQuery += " A.state_demography_id= " + row.getStateDemographyId();
		}

		
		if (row.getDistrictDemographyId() != null) {
			compQuery += " AND A.district_demography_id= " + row.getDistrictDemographyId();
		}

		
		if (row.getLocalbodyDemographyId() != null) {
			compQuery += " AND A.localbody_demography_id= " + row.getLocalbodyDemographyId();
		}

		
		if (row.getBlockDemographyId() != null) {
			compQuery += " AND A.block_demography_id= " + row.getBlockDemographyId();
		}

		if (row.getEducationblockDemographyId() != null) {
			compQuery += " AND A.educationblock_demography_id= " + row.getEducationblockDemographyId();
		}
		
		if (row.getIsUrban() != null) {
			compQuery += " AND A.is_urban= " + row.getIsUrban();
		}
		
		if (sessionId != null) {
			compQuery += " AND A.session_id= " + sessionId;
		}
		
		return compQuery;
	}
	
	public String getInsertMatrixKey(DashBoardMatrixReport row) {
		String compQuery = " ";
		
		if (row.getStateDemographyId() != null) {
			compQuery += " state_demography_id= " + row.getStateDemographyId() +",";
			compQuery += " state= '" + row.getState() +"',";
		}

		
		if (row.getDistrictDemographyId() != null) {
			compQuery += " district_demography_id= " + row.getDistrictDemographyId() +",";
			compQuery += " district= '" + row.getDistrict() +"',";
		}

		
		if (row.getLocalbodyDemographyId() != null) {
			compQuery += " localbody_demography_id= " + row.getLocalbodyDemographyId() +",";
			compQuery += " localbody= '" + row.getLocalbody() +"',";
		}

		
		if (row.getBlockDemographyId() != null) {
			compQuery += " block_demography_id= " + row.getBlockDemographyId() +",";
			compQuery += " block= '" + row.getBlock() +"',";
		}

		if (row.getEducationblockDemographyId() != null) {
			compQuery += " educationblock_demography_id= " + row.getEducationblockDemographyId() +",";
			compQuery += " educationblock= '" + row.getEducationblock() +"',";
		}
		
		if (row.getIsUrban() != null) {
			compQuery += " is_urban= " + row.getIsUrban() +",";
		}
		
		return compQuery;
	}
 
}
