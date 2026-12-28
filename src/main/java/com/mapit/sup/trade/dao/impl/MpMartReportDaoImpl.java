package com.mapit.sup.trade.dao.impl;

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

import com.mapit.sup.custom.CommonData;
import com.mapit.sup.trade.dao.MpMartReportDao;
import com.mapit.sup.trade.entity.MpMartMatrixReport;


@Repository
public class MpMartReportDaoImpl implements MpMartReportDao {

	public static final Logger logger = LoggerFactory.getLogger(MpMartReportDaoImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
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
	
	@Override
	public boolean isDataExist(MpMartMatrixReport row) {
		boolean returnCheck = false;
		
		DateFormat dateFormatMysql = new SimpleDateFormat("yyyy-MM-dd");
		//String reportDate = dateFormatMysql.format(previousDayDate);
		String compQuery = getMatrixKey(row);
		String checkQuery = "select count(1) from trade_matrix_report AS A " + compQuery + " ; ";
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
	
	public String getMatrixKey(MpMartMatrixReport row) {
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
		
		return compQuery;
	}


	@Override
	public boolean updateInsertReportData(MpMartMatrixReport row) {
		
		boolean isUpdate = false;
		String updateCompQuery = "";
		
		
		updateCompQuery += (row.getNo_of_products()!= null && row.getNo_of_products() > 0)
				? " no_of_products=" + row.getNo_of_products()+","
				: "";
		
		updateCompQuery += (row.getNo_of_purchase_requests()!= null && row.getNo_of_purchase_requests() > 0)
				? " product_purchase_request=" + row.getNo_of_purchase_requests()+","
				: "";
		
		updateCompQuery += (row.getNo_of_registered_buyers()!= null && row.getNo_of_registered_buyers() > 0)
				? " no_of_registered_buyers=" + row.getNo_of_registered_buyers()+","
				: "";
		
		updateCompQuery += (row.getProduct_purchase_amount()!= null )
				? " product_purchase_amount=" + row.getProduct_purchase_amount()+","
				: "";
		
		updateCompQuery += (row.getNo_of_products_mapped()!= null )
				? " no_of_products_mapped=" + row.getNo_of_products_mapped()+","
				: "";
		
		updateCompQuery += (row.getProduct_purchase_created_amount()!= null )
				? " product_purchase_created_amount=" + row.getProduct_purchase_created_amount()+","
				: "";
		
		updateCompQuery += (row.getNo_of_purchase_created()!= null )
				? " product_purchase_created=" + row.getNo_of_purchase_created()+","
				: "";
		
		updateCompQuery += (row.getProduct_purchase_acceptated_amount()!= null )
				? " product_purchase_acceptated_amount=" + row.getProduct_purchase_acceptated_amount()+","
				: "";
		
		updateCompQuery += (row.getProduct_purchase_inprocess_amount()!= null )
				? " product_purchase_inprocess_amount=" + row.getProduct_purchase_inprocess_amount()+","
				: "";
		
		updateCompQuery += (row.getNo_of_purchase_inprocess()!= null )
				? " product_purchase_inprocess=" + row.getNo_of_purchase_inprocess()+","
				: "";
		
		updateCompQuery += (row.getProduct_purchase_completed_amount()!= null )
				? " product_purchase_completed_amount=" + row.getProduct_purchase_completed_amount()+","
				: "";
		
		updateCompQuery += (row.getNo_of_purchase_completed()!= null )
				? " product_purchase_completed=" + row.getNo_of_purchase_completed()+","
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
		if(isDataExist(row)) {
			String updateSql = "UPDATE trade_matrix_report as A SET  last_update_date=NOW(),"+ updateCompQuery;
			String compQuery = getMatrixKey(row);
			updateSql = updateSql +compQuery;
			
			isUpdate = updateDashBoardMatrixReport(updateSql);
			System.out.println("UPDATE SQL STATUS" + isUpdate + " SQL - " + updateSql);
		}else {
			String insertSql = "INSERT INTO trade_matrix_report SET  last_update_date=NOW(),"+ updateCompQuery +",";
			String compQuery =  getInsertMatrixKey(row);
			compQuery = compQuery.substring(0, compQuery.lastIndexOf(","));
			
			insertSql = insertSql +compQuery;
			
			
			isUpdate = updateDashBoardMatrixReport(insertSql);
			System.out.println("UPDATE SQL STATUS" + isUpdate + " SQL - " + insertSql);
		}
		return false;
	}
	
	public String getInsertMatrixKey(MpMartMatrixReport row) {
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
		return compQuery;
	}


	@Override
	public List<MpMartMatrixReport> calculateNoOfProductPurchase() {
		String sql = " SELECT COUNT(1) AS product_purchase_request,SUM(price) AS  product_purchase_amount,state_demography_id,district_demography_id,block_demography_id,localbody_demography_id" + 
				" FROM trade_requirement AS A " + 
				" GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id";
		
		
		sql = "SELECT COUNT(1) AS product_purchase_request,SUM(quantity*price) AS  product_purchase_amount, " + 
			"SUM(CASE WHEN (A.status>=1 AND A.status<=8) THEN 1 ELSE 0 END) AS product_purchase_created," + 
			"SUM(CASE WHEN (A.status>=1 AND A.status<=8) THEN (quantity*price) ELSE 0 END) AS product_purchase_created_amount," + 
			"SUM(CASE WHEN (A.status>=2 AND A.status<=8) THEN 1 ELSE 0 END) AS product_purchase_acceptated," + 
			"SUM(CASE WHEN (A.status>=2 AND A.status<=8) THEN (quantity*price) ELSE 0 END) AS product_purchase_acceptated_amount," + 
			"SUM(CASE WHEN (A.status>=3 AND A.status<=8) THEN 1 ELSE 0 END) AS product_purchase_inprocess," + 
			"SUM(CASE WHEN (A.status>=3 AND A.status<=8) THEN (quantity*price) ELSE 0 END) AS product_purchase_inprocess_amount," + 
			"SUM(CASE WHEN (A.status>=4 AND A.status<=8) THEN 1 ELSE 0 END) AS product_purchase_completed," + 
			"SUM(CASE WHEN (A.status>=4 AND A.status<=8) THEN (quantity*price) ELSE 0 END) AS product_purchase_completed_amount," + 
			"state_demography_id,district_demography_id,block_demography_id,localbody_demography_id" + 
			" FROM trade_requirement AS A " + 
			" GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id ";
		

		logger.info("SQL-   :[ " + sql + "] ");
		List<MpMartMatrixReport> entityList = new ArrayList<MpMartMatrixReport>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
			while (rowSet.next()) {
				MpMartMatrixReport entity = new MpMartMatrixReport();
				
				Long state_demography_id= rowSet.getLong("state_demography_id");
				state_demography_id = (null != state_demography_id && state_demography_id>0)? state_demography_id : 0L ;
				
				Long district_demography_id= rowSet.getLong("district_demography_id");
				district_demography_id = (null != district_demography_id && district_demography_id>0)? district_demography_id : 0L ;
				
				Long localbody_demography_id= rowSet.getLong("localbody_demography_id");
				localbody_demography_id = (null != localbody_demography_id && localbody_demography_id>0)? localbody_demography_id : 0L ;
				
				Long block_demography_id= rowSet.getLong("block_demography_id");
				block_demography_id = (null != block_demography_id && block_demography_id>0)? block_demography_id : 0L ;
				
						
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

				entity.setProduct_purchase_amount(rowSet.getBigDecimal("product_purchase_amount"));		
				entity.setNo_of_purchase_requests(rowSet.getLong("product_purchase_request"));
				
				entity.setProduct_purchase_created_amount(rowSet.getBigDecimal("product_purchase_created_amount"));		
				entity.setNo_of_purchase_created(rowSet.getLong("product_purchase_created"));
				
				entity.setProduct_purchase_acceptated_amount(rowSet.getBigDecimal("product_purchase_acceptated_amount"));		
				entity.setNo_of_purchase_acceptated(rowSet.getLong("product_purchase_acceptated"));
				
				entity.setProduct_purchase_inprocess_amount(rowSet.getBigDecimal("product_purchase_inprocess_amount"));		
				entity.setNo_of_purchase_inprocess(rowSet.getLong("product_purchase_inprocess"));

				entity.setProduct_purchase_completed_amount(rowSet.getBigDecimal("product_purchase_completed_amount"));		
				entity.setNo_of_purchase_completed(rowSet.getLong("product_purchase_completed"));
				
				entityList.add(entity);
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",e);
		}
		return entityList;
	}

	@Override
	public List<MpMartMatrixReport> calculateNoOfProductOnboarded() {
		String sql = " SELECT COUNT(1) AS total_products_onboarded,0 AS state_demography_id,0 AS district_demography_id,0 AS block_demography_id,0 AS localbody_demography_id FROM trade_product_master " + 
				" WHERE is_enabled= 'Active' GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id ";

		logger.info("SQL-   :[ " + sql + "] ");
		List<MpMartMatrixReport> entityList = new ArrayList<MpMartMatrixReport>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
			while (rowSet.next()) {
				MpMartMatrixReport entity = new MpMartMatrixReport();
				
				Long state_demography_id= rowSet.getLong("state_demography_id");
				state_demography_id = (null != state_demography_id && state_demography_id>0)? state_demography_id : 0L ;
				
				Long district_demography_id= rowSet.getLong("district_demography_id");
				district_demography_id = (null != district_demography_id && district_demography_id>0)? district_demography_id : 0L ;
				
				Long localbody_demography_id= rowSet.getLong("localbody_demography_id");
				localbody_demography_id = (null != localbody_demography_id && localbody_demography_id>0)? localbody_demography_id : 0L ;
				
				Long block_demography_id= rowSet.getLong("block_demography_id");
				block_demography_id = (null != block_demography_id && block_demography_id>0)? block_demography_id : 0L ;
				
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

				entity.setNo_of_products(rowSet.getLong("total_products_onboarded"));
				entityList.add(entity);
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",e);
		}
		return entityList;
	}
	
	
	@Override
	public List<MpMartMatrixReport> calculateNoOfProductMappedWithSHG() {
		/*String sql = " SELECT COUNT(1) AS no_of_products_mapped,0 AS state_demography_id,0 AS district_demography_id,0 AS block_demography_id,0 AS localbody_demography_id FROM trade_product_master " + 
				" WHERE is_enabled= 'Active' AND id IN (SELECT DISTINCT product_master_id FROM trade_product_supplier_mapping ) GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id "; */
		String sql = "SELECT COUNT(1) AS no_of_products_mapped,0 AS state_demography_id,0 AS district_demography_id,0 AS block_demography_id,0 AS localbody_demography_id " + 
				" FROM trade_product_master AS a " + 
				" LEFT JOIN trade_product_supplier_mapping AS mapping ON mapping.product_master_id = a.id " + 
				" WHERE a.is_enabled= 'Active' AND mapping.status =2  GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id";

		
		sql = " SELECT COUNT(1) AS no_of_products_mapped,srlm.state_demography_id AS state_demography_id,srlm.district_demography_id AS district_demography_id,srlm.block_demography_id AS block_demography_id,srlm.localbody_demography_id AS localbody_demography_id " + 
				" FROM trade_product_master AS a " + 
				" LEFT JOIN trade_product_supplier_mapping AS mapping ON mapping.product_master_id = a.id " + 
				" LEFT JOIN `srlm_shg_master` AS srlm ON   srlm.shg_group_code =mapping.supplier_id " + 
				" WHERE a.is_enabled= 'Active' AND mapping.status =2  GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id ";
		
		
		logger.info("SQL-   :[ " + sql + "] ");
		List<MpMartMatrixReport> entityList = new ArrayList<MpMartMatrixReport>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
			while (rowSet.next()) {
				MpMartMatrixReport entity = new MpMartMatrixReport();
				
				Long state_demography_id= rowSet.getLong("state_demography_id");
				state_demography_id = (null != state_demography_id && state_demography_id>0)? state_demography_id : 0L ;
				
				Long district_demography_id= rowSet.getLong("district_demography_id");
				district_demography_id = (null != district_demography_id && district_demography_id>0)? district_demography_id : 0L ;
				
				Long localbody_demography_id= rowSet.getLong("localbody_demography_id");
				localbody_demography_id = (null != localbody_demography_id && localbody_demography_id>0)? localbody_demography_id : 0L ;
				
				Long block_demography_id= rowSet.getLong("block_demography_id");
				block_demography_id = (null != block_demography_id && block_demography_id>0)? block_demography_id : 0L ;
				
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

				entity.setNo_of_products_mapped(rowSet.getLong("no_of_products_mapped"));
				entityList.add(entity);
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",e);
		}
		return entityList;
	}


	@Override
	public List<MpMartMatrixReport> calculateNoOfBuyers() {
		String sql = " SELECT COUNT(1) as no_of_buyers,0 AS state_demography_id,0 AS district_demography_id,0 AS block_demography_id,0 AS localbody_demography_id " + 
				" FROM trade_customer AS c INNER JOIN users AS u ON c.user_id = u.id " + 
				" GROUP BY state_demography_id,district_demography_id,block_demography_id,localbody_demography_id ";
		logger.info("SQL-   :[ " + sql + "] ");
		List<MpMartMatrixReport> entityList = new ArrayList<MpMartMatrixReport>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
			while (rowSet.next()) {
				MpMartMatrixReport entity = new MpMartMatrixReport();
				
				Long state_demography_id= rowSet.getLong("state_demography_id");
				state_demography_id = (null != state_demography_id && state_demography_id>0)? state_demography_id : 0L ;
				
				Long district_demography_id= rowSet.getLong("district_demography_id");
				district_demography_id = (null != district_demography_id && district_demography_id>0)? district_demography_id : 0L ;
				
				Long localbody_demography_id= rowSet.getLong("localbody_demography_id");
				localbody_demography_id = (null != localbody_demography_id && localbody_demography_id>0)? localbody_demography_id : 0L ;
				
				Long block_demography_id= rowSet.getLong("block_demography_id");
				block_demography_id = (null != block_demography_id && block_demography_id>0)? block_demography_id : 0L ;
				
					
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

				entity.setNo_of_registered_buyers(rowSet.getLong("no_of_buyers"));
				entityList.add(entity);
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",e);
		}
		return entityList;
	}

	
}
