package com.mapit.sup.trade.dao.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.CannotAcquireLockException;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.LocationBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.srlmOnWheels.dto.ServiceProviderDTO;
import com.mapit.sup.trade.bean.CustomerBean;
import com.mapit.sup.trade.bean.ProductSupplierMappingBean;
import com.mapit.sup.trade.bean.RequirementBean;
import com.mapit.sup.trade.bean.ShgSrlmMemberActivityBean;
import com.mapit.sup.trade.dao.MpMartDAO;
import com.mapit.sup.util.SUPUtil;
@Service
public class MpMartDAOImpl implements MpMartDAO{
	public static final Logger logger = LoggerFactory.getLogger(MpMartDAOImpl.class);
	@Autowired
	private JdbcTemplate jdbcTemplate;
	private static String TBL_COLUNM_SRLM_SHG_PRODUCT_LIST = "A.id,A.supplier_id,A.sub_department_id,A.qunatity,A.price,A.description,A.keywords";

	@Override
	public List<String> getSRLMSHGsByNameOrCode(ProfileBean userProfileBean, List<DemographyBean> DemographyBeanList, String query, String entityType) {

		String compQuery = " WHERE 1 ";
		if (query != null && !query.equals("")) {
			if(entityType.equals("3")) {
				compQuery += " AND ( A.shg_group_code like  '%" + query.trim() + "%' OR A.group_name like  '%" + query.trim() + "%'  OR A.mobile_no like  '%" + query.trim() + "%' ) ";
			}else if(entityType.equals("2")) {
				compQuery += " AND ( A.fpo_group_code like  '%" + query.trim() + "%' OR A.fpo_name like  '%" + query.trim() + "%'  OR A.fpo_contact_no like  '%" + query.trim() + "%' ) ";
			}else if(entityType.equals("1")) {
				compQuery += " AND ( A.pg_group_code like  '%" + query.trim() + "%' OR A.pg_name like  '%" + query.trim() + "%'  OR A.pg_contact_no like  '%" + query.trim() + "%' ) ";
			}

		}

		DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery += SUPUtil.demoGraphyQuery(parentDemography);

		String sql = "" ;
		if(entityType.equals("3")) {
			sql = "SELECT  CONCAT(' [', COALESCE(A.shg_group_code,''),']','-',COALESCE(A.group_name,'') ,'-' ,COALESCE(A.mobile_no,'') ) as resStr FROM "+ Constants.tbl_srlm_shg_master + "  AS A " + compQuery ;
		}else if(entityType.equals("2")) {
			sql = "SELECT  CONCAT(' [', COALESCE(A.fpo_group_code,''),']','-',COALESCE(A.fpo_name,'') ,'-' ,COALESCE(A.fpo_contact_no,'') ) as resStr FROM "+ Constants.tbl_fpo_master + "  AS A " + compQuery ;
		}else if(entityType.equals("1")) {
			sql = "SELECT  CONCAT(' [', COALESCE(A.pg_group_code,''),']','-',COALESCE(A.pg_name,'') ,'-' ,COALESCE(A.pg_contact_no,'') ) as resStr FROM "+ Constants.tbl_pg_master + "  AS A " + compQuery ;
		}
		System.out.println("SQL: "+sql);
		logger.debug("Fetch Department User SQL- " + sql);
		List<String> entityList = new ArrayList<String>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
			while (rowSet.next()) {
				String str = rowSet.getString("resStr");
				if (str != null && !str.equals("")) {
					entityList.add(rowSet.getString("resStr"));
				}
			}
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}
		return entityList;
	}
	@Override
	public List<String> getSRLMSHGsByNameOrCode(String query) {

		String compQuery 		= " WHERE 1 " ;
		if ( query != null && !query.equals("")) {
			compQuery 	+=  " AND ( A.shg_group_code like  '%"+ query.trim() +"%' OR A.group_name like  '%"+ query.trim() +"%'  OR A.mobile_no like  '%"+ query.trim() +"%' ) ";
		}
		String sql = "SELECT  CONCAT(' [', COALESCE(A.shg_group_code,''),']','-',COALESCE(A.group_name,'') ,'-' ,COALESCE(A.mobile_no,'') ) as resStr FROM " + Constants.tbl_srlm_shg_master + "  AS A " +
				" "+ compQuery + "   " ;
		logger.debug("Fetch Department User SQL- "+sql);
		System.out.println(sql);
		List<String> entityList = new ArrayList<String>();
		try {
			SqlRowSet rowSet = jdbcTemplate.queryForRowSet(sql);
			while (rowSet.next()) {
				String str = rowSet.getString("resStr");
				if(str!=null && !str.equals("")) {
					entityList.add(rowSet.getString("resStr"));
				}
			}
		}catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :["+ sql + "]",e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching Record   :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		}
		return entityList;
	}

	@Override
	public int getSRLMSHGsInformationCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

		int rowCounts =0;
		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		    String compQuery 		= " WHERE 1 " ;

			DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		    compQuery 	+=  SUPUtil.demoGraphyQueryProductList(parentDemography);

			String searchBoxVal = requestMap.get("searchBoxVal".trim());
			if ( searchBoxVal != null && !searchBoxVal.equals("")) {
				String s = searchBoxVal.trim().replace("'", "''");
				compQuery 	+=  " AND (( shg.shg_group_code like  '%"+ s +"%' OR shg.group_name like  '%"+ s +"%' OR pm.product_name like  '%"+ s +"%')" +
								" OR ( pg.pg_group_code like  '%"+ s +"%' OR pg.pg_name like  '%"+ s +"%') "+
								" OR ( fpo.fpo_group_code like  '%"+ s +"%' OR fpo.fpo_name like  '%"+ s +"%') "+
								" OR shg.district_name like '%"+ s +"%' OR shg.block_name like '%"+ s +"%' "+
								" OR st.demography_name_eng like '%"+ s +"%' OR st.demography_name_hi like '%"+ s +"%' "+
								" OR dst.demography_name_eng like '%"+ s +"%' OR dst.demography_name_hi like '%"+ s +"%' "+
								" OR blk.demography_name_eng like '%"+ s +"%' OR blk.demography_name_hi like '%"+ s +"%' )";

			}


			String dispStatus = requestMap.get("dispStatus".trim());
			if ( dispStatus != null && !dispStatus.equals("")) {

				compQuery 	+=  " AND A.status =  '"+dispStatus+"'" ;
			}


			String district = requestMap.get("district".trim());
			if ( district != null && !district.equals("")) {

				//compQuery 	+=  " AND shg.district_demography_id =  "+district+" " ;
				compQuery 	+=  " AND ( shg.district_demography_id =  "+district+" " +
								" OR pg.district_demography_id =  "+district+" "+
								" OR fpo.district_demography_id =  "+district+" )";
			}


			String localbody = requestMap.get("localbody".trim());
			if ( localbody != null && !localbody.equals("")) {

				compQuery 	+=  " AND shg.localbody_demography_id =  '"+localbody	+"'" ;
			}

			String block = requestMap.get("block".trim());
			if ( block != null && !block.equals("")) {

				//compQuery 	+=  " AND shg.block_demography_id =  '"+block	+"'" ;
				compQuery 	+=  " AND ( shg.block_demography_id =  '"+block+"' "+
								" OR pg.block_demography_id =  '"+block+"' "+
								" OR fpo.block_demography_id =  '"+block+"' )";
			}

	      String sql = "SELECT  count(1) as cnt FROM " +Constants.trade_product_supplier_mapping + " AS A "+
	    			" LEFT JOIN trade_product_master pm on pm.id=A.product_master_id"+
		      		" LEFT JOIN  trade_category ctr on ctr.id = pm.category_id"+
		      		" LEFT JOIN  srlm_shg_master shg on shg.shg_group_code =A.supplier_id"+
		      		" LEFT JOIN  pg_master pg on pg.pg_group_code =A.supplier_id " +
		      		" LEFT JOIN  fpo_master fpo on fpo.fpo_group_code =A.supplier_id "+
		      		" LEFT JOIN demography st on st.demographyid = COALESCE(shg.state_demography_id, pg.state_demography_id, fpo.state_demography_id)"+
		      		" LEFT JOIN demography dst on dst.demographyid = COALESCE(shg.district_demography_id, pg.district_demography_id, fpo.district_demography_id)"+
		      		" LEFT JOIN demography blk on blk.demographyid = COALESCE(shg.block_demography_id, pg.block_demography_id, fpo.block_demography_id) "+compQuery;
		    logger.debug("Fetch Department User SQL- "+sql);


		try {
			//entityList = jdbcTemplate.query(sql);
			rowCounts = jdbcTemplate.queryForObject(sql, Integer.class);
		}catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :["+ sql + "]",e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		}

		return rowCounts;
	}
	@Override
	public int getSRLMSHGsReqCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

		int rowCounts =0;
		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		    String compQuery 		= " WHERE 1 " ;

			DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		    compQuery 	+=  SUPUtil.demoGraphyQuery(parentDemography);

			String searchBoxVal = requestMap.get("searchBoxVal".trim());
			if ( searchBoxVal != null && !searchBoxVal.equals("")) {
				compQuery 	+=  " AND ( A.shg_group_code like  '%"+ searchBoxVal.trim() +"%' OR A.shg_group_name like  '%"+ searchBoxVal.trim() +"%' OR tpm.product_name like  '%"+ searchBoxVal.trim() +"%') ";
			}

			String status = requestMap.get("status".trim());
			if ( status != null && !status.equals("")) {

				compQuery 	+=  " AND A.status =  '"+status+"'" ;
			}


			String district = requestMap.get("district");
			if ( district != null && !district.equals("")) {
				compQuery 	+=  " AND A.district_demography_id = " +district ;
			}

			String localbody = requestMap.get("localbody");
			if ( localbody != null && !localbody.equals("")) {
				compQuery 	+=  " AND A.localbody_demography_id = " +localbody ;
			}

			String block = requestMap.get("block");
			if ( block != null && !block.equals("")) {
				compQuery 	+=  " AND A.block_demography_id = " +block ;
			}
			  String sql = "SELECT COUNT(1) as cnt "
			  		+ "   FROM " +Constants.trade_requirement + " AS A "+
		    			" LEFT JOIN " + Constants.trade_customer + " ts on ts.id=A.customer_id"+
			      		" LEFT JOIN  trade_product_supplier_mapping psm on psm.id = A.supplier_mapping_id"+
			      		" LEFT JOIN  trade_product_master tpm on tpm.id = psm.product_master_id"+
			      		" LEFT JOIN  trade_mst_unit mu on mu.id =A.unit_id "+compQuery+ " ORDER BY A.id DESC " ;

		try {
			//entityList = jdbcTemplate.query(sql);
			rowCounts = jdbcTemplate.queryForObject(sql, Integer.class);
		}catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :["+ sql + "]",e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		}

		return rowCounts;

	}
	@Override
	public int getSRLMSHGsPendingReqCounts(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

		int rowCounts =0;
		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		String compQuery 		= " WHERE 1 " ;

		DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery 	+=  SUPUtil.demoGraphyQuery(parentDemography);

		String searchBoxVal = requestMap.get("searchBoxVal".trim());
		if ( searchBoxVal != null && !searchBoxVal.equals("")) {
			compQuery 	+=  " AND ( A.shg_group_code like  '%"+ searchBoxVal.trim() +"%' OR A.shg_group_name like  '%"+ searchBoxVal.trim() +"%' OR tpm.product_name like  '%"+ searchBoxVal.trim() +"%') ";
		}

		String status = requestMap.get("status".trim());
		if ( status != null && !status.equals("")) {

			compQuery 	+=  " AND A.status =  '"+status+"'" ;
		}


		String district = requestMap.get("district");
		if ( district != null && !district.equals("")) {
			compQuery 	+=  " AND A.district_demography_id = " +district ;
		}

		String localbody = requestMap.get("localbody");
		if ( localbody != null && !localbody.equals("")) {
			compQuery 	+=  " AND A.localbody_demography_id = " +localbody ;
		}

		String block = requestMap.get("block");
		if ( block != null && !block.equals("")) {
			compQuery 	+=  " AND A.block_demography_id = " +block ;
		}

		/*String sql = "SELECT COUNT(1) as cnt "
				+ "   FROM " +Constants.trade_requirement + " AS A "+
				" LEFT JOIN trade_customer ts on ts.id=A.customer_id"+
				" LEFT JOIN cart_info ci ON ci.trade_customer_id = ts.id"+
				" LEFT JOIN  trade_product_supplier_mapping psm on psm.id = A.supplier_mapping_id"+
				" LEFT JOIN  trade_product_master tpm on tpm.id = psm.product_master_id"+
				" LEFT JOIN  trade_mst_unit mu on mu.id =A.unit_id "+compQuery+ " AND  A.status = 0 ORDER BY A.id DESC " ;

		*/
		String sql =	" SELECT COUNT(*) AS total_count FROM trade_requirement AS A " +compQuery+ " AND status = 0 ORDER BY A.id DESC ";

		logger.debug("Fetch Department User Count SQL- "+sql);
		System.out.println("Fetch Pending Orders Count SQL- "+sql);
		try {
			//entityList = jdbcTemplate.query(sql);
			rowCounts = jdbcTemplate.queryForObject(sql, Integer.class);
		}catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :["+ sql + "]",e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		}

		return rowCounts;

	}
	@Override
	public int getSrlmMemberActivityListCount(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

		int rowCounts =0;
		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		    String compQuery 		= " WHERE 1 " ;

			DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		    compQuery 	+=  SUPUtil.demoGraphyQuery(parentDemography);

			String searchBoxVal = requestMap.get("searchBoxVal".trim());
			if ( searchBoxVal != null && !searchBoxVal.equals("")) {
				compQuery 	+=  " AND ( S.shg_group_code like  '%"+ searchBoxVal.trim() +"%' OR S.shg_member_code like  '%"+ searchBoxVal.trim() +"%' OR S.shg_member_name like  '%"+ searchBoxVal.trim() +"%') ";

			}


			String isApproved = requestMap.get("isApproved".trim());
			if ( isApproved != null && !isApproved.equals("")) {

				compQuery 	+=  " AND A.status =  '"+isApproved+"'" ;
			}
			String district = requestMap.get("district".trim());
			if ( district != null && !district.equals("")) {

				compQuery 	+=  " AND A.district_demography_id =  '"+district+"'" ;
			}
			String block = requestMap.get("block".trim());
			if ( block != null && !block.equals("")) {

				compQuery 	+=  " AND A.block_demography_id =  '"+block+"'" ;
			}


	      String sql = "SELECT  count(1) as cnt FROM " +Constants.srlm_shg_member_activity + " AS S "+
	    			" LEFT JOIN activity_master am on am.id=S.activity_id"+
		      		" LEFT JOIN  mst_activity_category mac on mac.id = S.sub_category_id"+
				" LEFT JOIN  srlm_shg_master A on A.shg_group_code = S.shg_group_code "+compQuery;
		    logger.debug("Fetch Department User SQL- "+sql);


		try {
			//entityList = jdbcTemplate.query(sql);
			rowCounts = jdbcTemplate.queryForObject(sql, Integer.class);
		}catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :["+ sql + "]",e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		}

		return rowCounts;

	}
 
//	@Override
//	public List<ProductSupplierMappingBean> getSRLMSHGsProductInformation(Pageable pageable,ProfileBean userProfileBean, List<DemographyBean> DemographyBeanList, Map<String, String> requestMap) {
//
//		int size = pageable.getPageSize();
//		int page = pageable.getPageNumber();
//		int offset =  pageable.getOffset();
//		Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());
//
//		/*
//		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
//		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
//		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
//		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
//		 */
//
//		    String compQuery 		= " WHERE 1 " ;
//
//			DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
//		    compQuery 	+=  SUPUtil.demoGraphyQueryProductList(parentDemography);
//
//			String searchBoxVal = requestMap.get("searchBoxVal".trim());
//			if ( searchBoxVal != null && !searchBoxVal.equals("")) {
//				//compQuery 	+=  " AND ( shg.shg_group_code like  '%"+ searchBoxVal.trim() +"%' OR shg.group_name like  '%"+ searchBoxVal.trim() +"%') ";
//				compQuery 	+=  " AND (( shg.shg_group_code like  '%"+ searchBoxVal.trim() +"%' OR shg.group_name like  '%"+ searchBoxVal.trim() +"%' OR pm.product_name like  '%"+ searchBoxVal.trim()+"%')" +
//						" OR ( pg.pg_group_code like  '%"+ searchBoxVal.trim() +"%' OR pg.pg_name like  '%"+ searchBoxVal.trim() +"%') "+
//						" OR ( fpo.fpo_group_code like  '%"+ searchBoxVal.trim() +"%' OR fpo.fpo_name like  '%"+ searchBoxVal.trim() +"%') )";
//			}
//
//
//
//			String dispStatus = requestMap.get("dispStatus".trim());
//			if ( dispStatus != null && !dispStatus.equals("")) {
//
//				compQuery 	+=  " AND A.status =  '"+dispStatus	+"'" ;
//			}
//
//			String district = requestMap.get("district".trim());
//			if ( district != null && !district.equals("")) {
//
//				//compQuery 	+=  " AND shg.district_demography_id =  "+district+" " ;
//				compQuery 	+=  " AND ( shg.district_demography_id =  "+district+" OR pg.district_demography_id =  "+district+" OR fpo.district_demography_id =  "+district+" )";
//			}
//
//
//			String localbody = requestMap.get("localbody".trim());
//			if ( localbody != null && !localbody.equals("")) {
//
//				compQuery 	+=  " AND shg.localbody_demography_id =  '"+localbody	+"'" ;
//			}
//
//			String block = requestMap.get("block".trim());
//			if ( block != null && !block.equals("")) {
//
//				//compQuery 	+=  " AND shg.block_demography_id =  '"+block	+"'" ;
//				compQuery 	+=  " AND ( shg.block_demography_id =  '"+block+"' OR pg.block_demography_id =  '"+block+"' OR fpo.block_demography_id =  '"+block+"' )";
//			}
//
//
//
//			  String sql = "SELECT pm.product_name as product_name,ctr.name as category_name,shg.shg_group_code as shg_group_code, shg.group_name as shg_name,"
//			  		+ "shg.district_name as shg_district,A.status as status,shg.block_name as shg_block,A.is_enabled as is_enabled,A.id as id,A.created_by as created_by,"
//			  		+ " A.created_date as created_date,A.sub_department_id as sub_department_id ,A.qunatity as qunatity,A.price_mrp as price_mrp,A.price_msp as price_msp,"
//			  		+ "A.description as description,A.keywords as keywords,shg.new_mobile_no as new_mobile_no,A.notification_mobile_no as notification_mobile_no,shg.demographyid as demographyid, "
//			  		+ "A.supplier_entity_type AS supplier_entity_type, pg.pg_group_code as pg_group_code, pg.pg_name as pg_name, pg.pg_contact_no as pg_mobile_no, pg.demographyid as pg_demographyid, "
//			  		+ "fpo.fpo_group_code as fpo_group_code, fpo.fpo_name as fpo_name, fpo.fpo_contact_no as fpo_mobile_no, fpo.demographyid as fpo_demographyid "
//			  		+ " FROM " +Constants.trade_product_supplier_mapping + " AS A "+
//			      		//" LEFT JOIN "+ Constants.demography + " AS B ON B.demographyid = (select X.demographyid  FROM " + Constants.tbl_srlm_shg_master + " AS X where X.shg_group_code=A.supplier_id)" +
//			      		//" LEFT JOIN demography AS D ON D.demographyid = (select X.district_demography_id as Z From " + Constants.tbl_srlm_shg_master + " AS X where X.shg_group_code=A.supplier_id)" +
//			      		" LEFT JOIN trade_product_master pm on pm.id=A.product_master_id"+
//			      		" LEFT JOIN  trade_category ctr on ctr.id = pm.category_id"+
//			      		" LEFT JOIN  srlm_shg_master shg on shg.shg_group_code =A.supplier_id "+
//			      		" LEFT JOIN  pg_master pg on pg.pg_group_code =A.supplier_id " +
//			      		" LEFT JOIN  fpo_master fpo on fpo.fpo_group_code =A.supplier_id "+compQuery+ " ORDER BY pm.id LIMIT " +offset+ " , " +size ;
//
//			      		//   " ORDER BY D.demography_name_eng, B.demography_name_eng " ;
//				    logger.debug("Fetch Department User SQL- "+sql);
//				    String columns ="product_name,status,category_name,shg_group_code,shg_name,shg_district,shg_block,is_enabled,id,created_by,created_date,sub_department_id,qunatity,price_mrp,price_msp,description,keywords,new_mobile_no,notification_mobile_no,demographyid,"
//				    		+"supplier_entity_type,pg_group_code,pg_name,pg_mobile_no,pg_demographyid,fpo_group_code,fpo_name,fpo_mobile_no,fpo_demographyid";
//				    List<Map> list = getTableDataBySqlAndColumnNames(sql,columns);
//				List<ProductSupplierMappingBean> mappingList = new ArrayList<ProductSupplierMappingBean>();
//
//				    for (Map row : list) {
//						index = index+1;
//						ProductSupplierMappingBean bean=new ProductSupplierMappingBean();
//						bean.setIndex(index);
//						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 3) {
//							LocationBean location = SUPUtil.getLocationParentDemography(Long.parseLong(row.get("demographyid").toString()));
//							bean.setShgDistrict(location.getDistrict().getDemoGraphyNameEnglish());
//
//
//							//bean.setShgblock(row.get("shg_block").toString());
//							bean.setShgblock(location.getBlock().getDemoGraphyNameEnglish());
//						}
//						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 1) {
//							LocationBean location = SUPUtil.getLocationParentDemography(Long.parseLong(row.get("pg_demographyid").toString()));
//							bean.setShgDistrict(location.getDistrict().getDemoGraphyNameEnglish());
//
//
//							//bean.setShgblock(row.get("shg_block").toString());
//							bean.setShgblock(location.getBlock().getDemoGraphyNameEnglish());
//						}
//						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 2) {
//							LocationBean location = SUPUtil.getLocationParentDemography(Long.parseLong(row.get("fpo_demographyid").toString()));
//							bean.setShgDistrict(location.getDistrict().getDemoGraphyNameEnglish());
//
//
//							//bean.setShgblock(row.get("shg_block").toString());
//							bean.setShgblock(location.getBlock().getDemoGraphyNameEnglish());
//						}
//						if(row.get("id")!=null)
//						bean.setId(Long.parseLong(row.get("id").toString()));
//						if(row.get("description")!=null)
//						bean.setDescription(row.get("description").toString());
//						//bean.setSupplierId(Double.parseDouble(row.get("supplier_id").toString()));
//						if(row.get("sub_department_id")!=null)
//						bean.setSubDepartmentId(Long.parseLong(row.get("sub_department_id").toString()));
//						if(row.get("qunatity").toString()!=null && row.get("qunatity").toString()!="" ) {
//							try {
//						bean.setQunatity(Double.parseDouble(row.get("qunatity").toString()));
//							}
//							catch (Exception e) {
//								bean.setQunatity(0.0d);
//							}
//						}
//						if(row.get("price_mrp")!=null && row.get("price_mrp").toString()!="") {
//							try {
//						bean.setPriceMRP(Double.parseDouble(row.get("price_mrp").toString()));
//							}
//							catch (Exception e) {
//								bean.setPriceMRP(0.0d);
//							}
//						}
//						if(row.get("price_msp")!=null && row.get("price_msp").toString()!="") {
//							try {
//								bean.setPriceMSP(Double.parseDouble(row.get("price_msp").toString()));
//							}
//							catch (Exception e) {
//								bean.setPriceMSP(0.0d);
//							}
//						}
//						if(row.get("keywords")!=null)
//						bean.setKeywords(row.get("keywords").toString());
//						bean.setAddedBy(row.get("created_by").toString());
//						bean.setCreatedDate(row.get("created_date").toString());
//						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 3) {
//							bean.setShgCode(row.get("shg_group_code").toString());
//							bean.setShgname(row.get("shg_name").toString());
//						}
//						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 1) {
//							bean.setShgCode(row.get("pg_group_code").toString());
//							bean.setShgname(row.get("pg_name").toString());
//						}
//						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 2) {
//							bean.setShgCode(row.get("fpo_group_code").toString());
//							bean.setShgname(row.get("fpo_name").toString());
//						}
//						//bean.setShgDistrict(row.get("shg_district").toString());
//						//bean.setShgDistrict(location.getDistrict().getDemoGraphyNameEnglish());
//
//
//						//bean.setShgblock(row.get("shg_block").toString());
//						//bean.setShgblock(location.getBlock().getDemoGraphyNameEnglish());
//
//						bean.setCategoryName(row.get("category_name").toString());
//						bean.setProductName(row.get("product_name").toString());
//						bean.setIsEnable(row.get("is_enabled").toString());
//						bean.setStatus(row.get("status").toString());
//						String notification_mobile_no = row.get("notification_mobile_no").toString();
//
//						if(notification_mobile_no!=null && !StringUtils.isEmpty(notification_mobile_no)) {
//							bean.setNotificationMobileNo(notification_mobile_no);
//						}else {
//
//							if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 3) {
//								bean.setNotificationMobileNo(row.get("new_mobile_no").toString());
//							}
//							if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 1) {
//								bean.setNotificationMobileNo(row.get("pg_mobile_no").toString());
//							}
//							if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 2) {
//								bean.setNotificationMobileNo(row.get("fpo_mobile_no").toString());
//							}
//						}
//
//						bean.setSupplierEntityType(Long.parseLong(row.get("supplier_entity_type").toString()));
//
//						String sql1="select count(1) from trade_product_shg_member_mapping where product_id="+bean.getId();
//						Integer count=jdbcTemplate.queryForObject(sql1, Integer.class);
//						bean.setTotalMember(count.longValue());
//						mappingList.add(bean);
//				    }
//					return mappingList;
//	}

 
	@Override
	public List<ProductSupplierMappingBean> getMySHGProductInformation(
	        Pageable pageable,
	        ProfileBean userProfileBean,
	        List<DemographyBean> DemographyBeanList,
	        Map<String, String> requestMap) {

	    int size = pageable.getPageSize();
	    long offset = pageable.getOffset();
	    Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

	    String compQuery = " WHERE 1 ";

	    // ✅ strict SHG filter (logged-in SHG only)
	    String shgGroupCode = requestMap.get("shgGroupCode");
	    if (shgGroupCode != null) {
	        shgGroupCode = shgGroupCode.trim();
	    }

	    if (shgGroupCode != null && !shgGroupCode.isEmpty()) {
	        String safeShg = shgGroupCode.replace("'", "''");
	        // ✅ handle both formats in DB: 116407 OR SHG116407
	        compQuery += " AND A.supplier_entity_type = 3 " +
	                     " AND (A.supplier_id = '" + safeShg + "' OR A.supplier_id = 'SHG" + safeShg + "') ";
	    } else {
	        return new ArrayList<>();
	    }

	    String searchBoxVal = requestMap.get("searchBoxVal");
	    if (searchBoxVal != null && !searchBoxVal.trim().isEmpty()) {
	        String s = searchBoxVal.trim().replace("'", "''");
	        compQuery += " AND ( pm.product_name like '%" + s + "%' " +
	                     " OR ctr.name like '%" + s + "%' " +
	                     " OR A.description like '%" + s + "%' " +
	                     " OR shg.district_name like '%" + s + "%' " +
	                     " OR shg.block_name like '%" + s + "%' " +
	                     " OR st.demography_name_eng like '%" + s + "%' " +
	                     " OR st.demography_name_hi like '%" + s + "%' " +
	                     " OR dst.demography_name_eng like '%" + s + "%' " +
	                     " OR dst.demography_name_hi like '%" + s + "%' " +
	                     " OR blk.demography_name_eng like '%" + s + "%' " +
	                     " OR blk.demography_name_hi like '%" + s + "%' ) ";
	    }

	    String dispStatus = requestMap.get("dispStatus");
	    if (dispStatus != null && !dispStatus.trim().isEmpty()) {
	        compQuery += " AND A.status = '" + dispStatus.replace("'", "''") + "' ";
	    }

	    // ✅ join also supports both formats
	    String sql = "SELECT pm.product_name as product_name, pm.hindi_name as product_hindi_name, ctr.name as category_name, ctr.name_hindi as category_hindi_name, " +
	            "shg.shg_group_code as shg_group_code, shg.group_name as shg_name, " +
	            "shg.district_name as shg_district, shg.block_name as shg_block, " +
	            "A.status as status, A.is_enabled as is_enabled, A.id as id, A.created_by as created_by, " +
	            "A.created_date as created_date, A.sub_department_id as sub_department_id, " +
	            "A.qunatity as qunatity, A.price_mrp as price_mrp, A.price_msp as price_msp, " +
	            "A.description as description, A.keywords as keywords, shg.new_mobile_no as new_mobile_no, " +
	            "A.notification_mobile_no as notification_mobile_no, shg.demographyid as demographyid, " +
	            "A.supplier_entity_type AS supplier_entity_type, " +
	            "A.remark_by_block as remark_by_block, A.remark_by_district as remark_by_district, " +
	            "A.remark_by_state as remark_by_state, A.modified_by as modified_by, " +
	            "u.name as modified_by_name " +
	            "FROM " + Constants.trade_product_supplier_mapping + " AS A " +
	            "LEFT JOIN trade_product_master pm on pm.id=A.product_master_id " +
	            "LEFT JOIN trade_category ctr on ctr.id = pm.category_id " +
	            "LEFT JOIN srlm_shg_master shg on (shg.shg_group_code = A.supplier_id OR CONCAT('SHG', shg.shg_group_code) = A.supplier_id) " +
	            "LEFT JOIN demography st on st.demographyid = shg.state_demography_id " +
	            "LEFT JOIN demography dst on dst.demographyid = shg.district_demography_id " +
	            "LEFT JOIN demography blk on blk.demographyid = shg.block_demography_id " +
	            "LEFT JOIN users u on u.username COLLATE utf8mb3_general_ci = A.modified_by COLLATE utf8mb3_general_ci " +
	            compQuery +
	            " ORDER BY A.id DESC LIMIT " + offset + " , " + size;

	    logger.debug("Fetch MY SHG Product Mapping SQL- " + sql);

	    String columns = "product_name,product_hindi_name,status,category_name,category_hindi_name,shg_group_code,shg_name,shg_district,shg_block,is_enabled,id," +
	            "created_by,created_date,sub_department_id,qunatity,price_mrp,price_msp,description,keywords,new_mobile_no," +
	            "notification_mobile_no,demographyid,supplier_entity_type," +
	            "remark_by_block,remark_by_district,remark_by_state,modified_by,modified_by_name";

	    List<Map> list = getTableDataBySqlAndColumnNames(sql, columns);
	    List<ProductSupplierMappingBean> mappingList = new ArrayList<>();

	    for (Map row : list) {
	        index = index + 1;
	        ProductSupplierMappingBean bean = new ProductSupplierMappingBean();
	        bean.setIndex(index);

	        if (row.get("id") != null) bean.setId(Long.parseLong(row.get("id").toString()));
	        if (row.get("description") != null) bean.setDescription(row.get("description").toString());
	        if (row.get("sub_department_id") != null) bean.setSubDepartmentId(Long.parseLong(row.get("sub_department_id").toString()));

	        try { bean.setQunatity(Double.parseDouble(String.valueOf(row.get("qunatity")))); } catch (Exception e) { bean.setQunatity(0.0d); }
	        try { bean.setPriceMRP(Double.parseDouble(String.valueOf(row.get("price_mrp")))); } catch (Exception e) { bean.setPriceMRP(0.0d); }
	        try { bean.setPriceMSP(Double.parseDouble(String.valueOf(row.get("price_msp")))); } catch (Exception e) { bean.setPriceMSP(0.0d); }

	        bean.setKeywords(row.get("keywords") != null ? row.get("keywords").toString() : "");
	        bean.setAddedBy(row.get("created_by") != null ? row.get("created_by").toString() : "");
	        bean.setCreatedDate(row.get("created_date") != null ? row.get("created_date").toString() : "");
	        bean.setCategoryName(row.get("category_name") != null ? row.get("category_name").toString() : "");
	        bean.setCategoryNameHindi(row.get("category_hindi_name") != null ? row.get("category_hindi_name").toString() : "");
	        bean.setProductName(row.get("product_name") != null ? row.get("product_name").toString() : "");
	        bean.setProductNameHindi(row.get("product_hindi_name") != null ? row.get("product_hindi_name").toString() : "");
	        bean.setIsEnable(row.get("is_enabled") != null ? row.get("is_enabled").toString() : "");
	        bean.setStatusCode(row.get("status") != null ? row.get("status").toString() : "0");

	        bean.setShgCode(row.get("shg_group_code") != null ? row.get("shg_group_code").toString() : "");
	        bean.setShgname(row.get("shg_name") != null ? row.get("shg_name").toString() : "");
	        bean.setShgDistrict(row.get("shg_district") != null ? row.get("shg_district").toString() : "");
	        bean.setShgblock(row.get("shg_block") != null ? row.get("shg_block").toString() : "");

	        String notification_mobile_no = row.get("notification_mobile_no") != null ? row.get("notification_mobile_no").toString() : "";
	        if (!StringUtils.isEmpty(notification_mobile_no)) {
	            bean.setNotificationMobileNo(notification_mobile_no);
	        } else {
	            bean.setNotificationMobileNo(row.get("new_mobile_no") != null ? row.get("new_mobile_no").toString() : "");
	        }

	        bean.setSupplierEntityType(3L);

	        String remarkBlock = row.get("remark_by_block") != null ? row.get("remark_by_block").toString() : "";
	        String remarkDistrict = row.get("remark_by_district") != null ? row.get("remark_by_district").toString() : "";
	        String remarkState = row.get("remark_by_state") != null ? row.get("remark_by_state").toString() : "";
	        bean.setRemarkByBlock(remarkBlock);
	        bean.setRemarkByDistrict(remarkDistrict);
	        bean.setRemarkByState(remarkState);

	        String statusCode = bean.getStatusCode();
	        boolean isRejected = "1".equals(statusCode) || "3".equals(statusCode) || "5".equals(statusCode);
	        if (isRejected) {
	            String modifiedByName = row.get("modified_by_name") != null ? row.get("modified_by_name").toString().trim() : "";
	            String modifiedBy = row.get("modified_by") != null ? row.get("modified_by").toString().trim() : "";
	            bean.setRejectedBy(!StringUtils.isEmpty(modifiedByName) ? modifiedByName : modifiedBy);
	            if ("1".equals(statusCode)) {
	                bean.setRejectRemark(remarkBlock);
	            } else if ("3".equals(statusCode)) {
	                bean.setRejectRemark(remarkDistrict);
	            } else {
	                bean.setRejectRemark(remarkState);
	            }
	        } else {
	            bean.setRejectedBy("");
	            bean.setRejectRemark("");
	        }

	        String sql1 = "select count(1) from trade_product_shg_member_mapping where product_id=" + bean.getId();
	        Integer count = jdbcTemplate.queryForObject(sql1, Integer.class);
	        bean.setTotalMember(count != null ? count.longValue() : 0L);

	        mappingList.add(bean);
	    }

	    return mappingList;
	}

	@Override
	public int getMySHGInformationCounts(
	        Pageable pageable,
	        ProfileBean userProfileBean,
	        List<DemographyBean> demographyBeanList,
	        Map<String, String> requestMap) {

	    int rowCounts = 0;
	    String compQuery = " WHERE 1 ";

	    String shgGroupCode = requestMap.get("shgGroupCode");
	    if (shgGroupCode != null) {
	        shgGroupCode = shgGroupCode.trim();
	    }

	    if (shgGroupCode != null && !shgGroupCode.isEmpty()) {
	        String safeShg = shgGroupCode.replace("'", "''");
	        // ✅ handle both formats in DB: 116407 OR SHG116407
	        compQuery += " AND A.supplier_entity_type = 3 " +
	                     " AND (A.supplier_id = '" + safeShg + "' OR A.supplier_id = 'SHG" + safeShg + "') ";
	    } else {
	        return 0;
	    }

	    String searchBoxVal = requestMap.get("searchBoxVal");
	    if (searchBoxVal != null && !searchBoxVal.trim().isEmpty()) {
	        String s = searchBoxVal.trim().replace("'", "''");
	        compQuery += " AND ( pm.product_name like '%" + s + "%' " +
	                     " OR ctr.name like '%" + s + "%' " +
	                     " OR A.description like '%" + s + "%' " +
	                     " OR shg.district_name like '%" + s + "%' " +
	                     " OR shg.block_name like '%" + s + "%' " +
	                     " OR st.demography_name_eng like '%" + s + "%' " +
	                     " OR st.demography_name_hi like '%" + s + "%' " +
	                     " OR dst.demography_name_eng like '%" + s + "%' " +
	                     " OR dst.demography_name_hi like '%" + s + "%' " +
	                     " OR blk.demography_name_eng like '%" + s + "%' " +
	                     " OR blk.demography_name_hi like '%" + s + "%' ) ";
	    }

	    String dispStatus = requestMap.get("dispStatus");
	    if (dispStatus != null && !dispStatus.trim().isEmpty()) {
	        compQuery += " AND A.status = '" + dispStatus.replace("'", "''") + "' ";
	    }

	    String sql = "SELECT count(1) as cnt FROM " + Constants.trade_product_supplier_mapping + " AS A " +
	            "LEFT JOIN trade_product_master pm on pm.id=A.product_master_id " +
	            "LEFT JOIN trade_category ctr on ctr.id = pm.category_id " +
	            "LEFT JOIN srlm_shg_master shg on (shg.shg_group_code = A.supplier_id OR CONCAT('SHG', shg.shg_group_code) = A.supplier_id) " +
	            "LEFT JOIN demography st on st.demographyid = shg.state_demography_id " +
	            "LEFT JOIN demography dst on dst.demographyid = shg.district_demography_id " +
	            "LEFT JOIN demography blk on blk.demographyid = shg.block_demography_id " +
	            compQuery;

	    try {
	        rowCounts = jdbcTemplate.queryForObject(sql, Integer.class);
	    } catch (Exception e) {
	        logger.error("Exception occured while fetching MY SHG Product Count :[ " + sql + " ]", e);
	    }

	    return rowCounts;
	}

		//Utility method for removing illegal characters for excel export
		private String sanitizeForExcel(Object input) {
		    if (input == null) return null;
		    String str = input.toString();
		    // remove illegal XML chars
		    return str.replaceAll("[^\\u0009\\u000A\\u000D\\u0020-\\uD7FF\\uE000-\\uFFFD]", "");
		}
		
		// Utility methods for safe parsing
			private Long parseLongSafe(Object obj) {
			    if (obj == null) return 0L;
			    String s = obj.toString().trim();
			    if (s.isEmpty()) return 0L;
			    try {
			        return Long.parseLong(s);
			    } catch (NumberFormatException e) {
			        return 0L;
			    }
			}
	
			private Integer parseIntSafe(Object obj) {
			    if (obj == null) return 0;
			    String s = obj.toString().trim();
			    if (s.isEmpty()) return 0;
			    try {
			        return Integer.parseInt(s);
			    } catch (NumberFormatException e) {
			        return 0;
			    }
			}
	
			private Double parseDoubleSafe(Object obj) {
			    if (obj == null) return 0.0;
			    String s = obj.toString().trim();
			    if (s.isEmpty()) return 0.0;
			    try {
			        return Double.parseDouble(s);
			    } catch (NumberFormatException e) {
			        return 0.0;
			    }
			}
	
	


	@Override
	public List<ProductSupplierMappingBean> getSRLMSHGsProductInformation(Pageable pageable,ProfileBean userProfileBean, List<DemographyBean> DemographyBeanList, Map<String, String> requestMap) {

		int size = pageable.getPageSize();
		int page = pageable.getPageNumber();
		long offset =  pageable.getOffset();
		Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		    String compQuery 		= " WHERE 1 " ;

			DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		    compQuery 	+=  SUPUtil.demoGraphyQueryProductList(parentDemography);

			String searchBoxVal = requestMap.get("searchBoxVal".trim());
			if ( searchBoxVal != null && !searchBoxVal.equals("")) {
				String s = searchBoxVal.trim().replace("'", "''");
				compQuery 	+=  " AND (( shg.shg_group_code like  '%"+ s +"%' OR shg.group_name like  '%"+ s +"%' OR pm.product_name like  '%"+ s +"%')" +
						" OR ( pg.pg_group_code like  '%"+ s +"%' OR pg.pg_name like  '%"+ s +"%') "+
						" OR ( fpo.fpo_group_code like  '%"+ s +"%' OR fpo.fpo_name like  '%"+ s +"%') "+
						" OR shg.district_name like '%"+ s +"%' OR shg.block_name like '%"+ s +"%' "+
						" OR st.demography_name_eng like '%"+ s +"%' OR st.demography_name_hi like '%"+ s +"%' "+
						" OR dst.demography_name_eng like '%"+ s +"%' OR dst.demography_name_hi like '%"+ s +"%' "+
						" OR blk.demography_name_eng like '%"+ s +"%' OR blk.demography_name_hi like '%"+ s +"%' )";
			}



			String dispStatus = requestMap.get("dispStatus".trim());
			if ( dispStatus != null && !dispStatus.equals("")) {

				compQuery 	+=  " AND A.status =  '"+dispStatus	+"'" ;
			}

			String district = requestMap.get("district".trim());
			if ( district != null && !district.equals("")) {

				//compQuery 	+=  " AND shg.district_demography_id =  "+district+" " ;
				compQuery 	+=  " AND ( shg.district_demography_id =  "+district+" OR pg.district_demography_id =  "+district+" OR fpo.district_demography_id =  "+district+" )";
			}


			String localbody = requestMap.get("localbody".trim());
			if ( localbody != null && !localbody.equals("")) {

				compQuery 	+=  " AND shg.localbody_demography_id =  '"+localbody	+"'" ;
			}

			String block = requestMap.get("block".trim());
			if ( block != null && !block.equals("")) {

				//compQuery 	+=  " AND shg.block_demography_id =  '"+block	+"'" ;
				compQuery 	+=  " AND ( shg.block_demography_id =  '"+block+"' OR pg.block_demography_id =  '"+block+"' OR fpo.block_demography_id =  '"+block+"' )";
			}



			  String sql = "SELECT pm.product_name as product_name,pm.hindi_name as product_hindi_name,ctr.name as category_name,ctr.name_hindi as category_hindi_name,shg.shg_group_code as shg_group_code, shg.group_name as shg_name,"
			  		+ "shg.district_name as shg_district,A.status as status,sm.status_label as status_label,shg.block_name as shg_block,A.is_enabled as is_enabled,A.id as id,A.created_by as created_by,"
			  		+ " A.created_date as created_date,A.sub_department_id as sub_department_id ,A.qunatity as qunatity,A.price_mrp as price_mrp,A.price_msp as price_msp,"
			  		+ "A.description as description,A.keywords as keywords,"
			  		+ "A.image1 as image1,A.image2 as image2,A.image3 as image3,A.image4 as image4,A.image5 as image5,"
			  		+ "A.remark_by_block ,A.remark_by_district,A.remark_by_State,"
			  		+ "shg.new_mobile_no as new_mobile_no,A.notification_mobile_no as notification_mobile_no,shg.demographyid as demographyid, "
			  		+ "A.supplier_entity_type AS supplier_entity_type, pg.pg_group_code as pg_group_code, pg.pg_name as pg_name, pg.pg_contact_no as pg_mobile_no, pg.demographyid as pg_demographyid, "
			  		+ "fpo.fpo_group_code as fpo_group_code, fpo.fpo_name as fpo_name, fpo.fpo_contact_no as fpo_mobile_no, fpo.demographyid as fpo_demographyid "
			  		+ " FROM " +Constants.trade_product_supplier_mapping + " AS A "+
			      		//" LEFT JOIN "+ Constants.demography + " AS B ON B.demographyid = (select X.demographyid  FROM " + Constants.tbl_srlm_shg_master + " AS X where X.shg_group_code=A.supplier_id)" +
			      		//" LEFT JOIN demography AS D ON D.demographyid = (select X.district_demography_id as Z From " + Constants.tbl_srlm_shg_master + " AS X where X.shg_group_code=A.supplier_id)" +
					  " LEFT JOIN trade_product_supplier_mapping_status_master sm ON sm.id=A.status"+
					  " LEFT JOIN trade_product_master pm on pm.id=A.product_master_id"+
			      		" LEFT JOIN  trade_category ctr on ctr.id = pm.category_id"+
			      		" LEFT JOIN  srlm_shg_master shg on shg.shg_group_code =A.supplier_id "+
			      		" LEFT JOIN  pg_master pg on pg.pg_group_code =A.supplier_id " +
			      		" LEFT JOIN  fpo_master fpo on fpo.fpo_group_code =A.supplier_id "+
			      		" LEFT JOIN demography st on st.demographyid = COALESCE(shg.state_demography_id, pg.state_demography_id, fpo.state_demography_id) "+
			      		" LEFT JOIN demography dst on dst.demographyid = COALESCE(shg.district_demography_id, pg.district_demography_id, fpo.district_demography_id) "+
			      		" LEFT JOIN demography blk on blk.demographyid = COALESCE(shg.block_demography_id, pg.block_demography_id, fpo.block_demography_id) "+compQuery+ " ORDER BY A.created_date desc LIMIT " +offset+ " , " +size ;

			      		//   " ORDER BY D.demography_name_eng, B.demography_name_eng " ;
				    logger.debug("Fetch Department User SQL- "+sql);
				    String columns ="product_name,product_hindi_name,status,status_label,category_name,category_hindi_name,shg_group_code,shg_name,shg_district,shg_block,is_enabled,id,created_by,created_date,sub_department_id,qunatity,price_mrp,price_msp,description,keywords,image1,image2,image3,image4,image5,"
				    		+ "remark_by_block,remark_by_district,remark_by_state,"
				    		+ "new_mobile_no,notification_mobile_no,demographyid,"
				    		+"supplier_entity_type,pg_group_code,pg_name,pg_mobile_no,pg_demographyid,fpo_group_code,fpo_name,fpo_mobile_no,fpo_demographyid";
				    List<Map> list = getTableDataBySqlAndColumnNames(sql,columns);
				List<ProductSupplierMappingBean> mappingList = new ArrayList<ProductSupplierMappingBean>();

/*				    for (Map row : list) {
						index = index+1;
						ProductSupplierMappingBean bean=new ProductSupplierMappingBean();
						bean.setIndex(index);
						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 3) {
							LocationBean location = SUPUtil.getLocationParentDemography(Long.parseLong(row.get("demographyid").toString()));
							bean.setShgDistrict(location.getDistrict().getDemoGraphyNameEnglish());


							//bean.setShgblock(row.get("shg_block").toString());
							bean.setShgblock(location.getBlock().getDemoGraphyNameEnglish());
						}
						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 1) {
							LocationBean location = SUPUtil.getLocationParentDemography(Long.parseLong(row.get("pg_demographyid").toString()));
							bean.setShgDistrict(location.getDistrict().getDemoGraphyNameEnglish());


							//bean.setShgblock(row.get("shg_block").toString());
							bean.setShgblock(location.getBlock().getDemoGraphyNameEnglish());
						}
						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 2) {
							LocationBean location = SUPUtil.getLocationParentDemography(Long.parseLong(row.get("fpo_demographyid").toString()));
							bean.setShgDistrict(location.getDistrict().getDemoGraphyNameEnglish());


							//bean.setShgblock(row.get("shg_block").toString());
							bean.setShgblock(location.getBlock().getDemoGraphyNameEnglish());
						}
						if(row.get("id")!=null)
						bean.setId(Long.parseLong(row.get("id").toString()));
						if(row.get("description")!=null)
						bean.setDescription(row.get("description").toString());
						//bean.setSupplierId(Double.parseDouble(row.get("supplier_id").toString()));
						if(row.get("sub_department_id")!=null)
						bean.setSubDepartmentId(Long.parseLong(row.get("sub_department_id").toString()));
						if(row.get("qunatity").toString()!=null && row.get("qunatity").toString()!="" ) {
							try {
						bean.setQunatity(Double.parseDouble(row.get("qunatity").toString()));
							}
							catch (Exception e) {
								bean.setQunatity(0.0d);
							}
						}
						if(row.get("price_mrp")!=null && row.get("price_mrp").toString()!="") {
							try {
						bean.setPriceMRP(Double.parseDouble(row.get("price_mrp").toString()));
							}
							catch (Exception e) {
								bean.setPriceMRP(0.0d);
							}
						}
						if(row.get("price_msp")!=null && row.get("price_msp").toString()!="") {
							try {
								bean.setPriceMSP(Double.parseDouble(row.get("price_msp").toString()));
							}
							catch (Exception e) {
								bean.setPriceMSP(0.0d);
							}
						}
						if(row.get("keywords")!=null)
						bean.setKeywords(row.get("keywords").toString());
						bean.setAddedBy(row.get("created_by").toString());
						bean.setCreatedDate(row.get("created_date").toString());
						
						String image1 =row.get("image1").toString();
						String image2 =row.get("image2").toString();
						String image3 =row.get("image3").toString();
						String image4 =row.get("image4").toString();
						String image5 =row.get("image5").toString();
						
						bean.setImage1(row.get("image1") != null ? makeImageUrl(image1) : null);
						bean.setImage2(row.get("image2") != null ? makeImageUrl(image2) : null);
						bean.setImage3(row.get("image3") != null ? makeImageUrl(image3) : null);
						bean.setImage4(row.get("image4") != null ? makeImageUrl(image4) : null);
						bean.setImage5(row.get("image5") != null ? makeImageUrl(image5): null);
						
						System.out.println("test called "+bean.getImage1());
						
						    bean.setRemarkByBlock(row.get("remark_by_block").toString());

						    bean.setRemarkByDistrict(row.get("remark_by_district").toString());

						    bean.setRemarkByState(row.get("remark_by_state").toString());
						
						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 3) {
							bean.setShgCode(row.get("shg_group_code").toString());
							bean.setShgname(row.get("shg_name").toString());
						}
						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 1) {
							bean.setShgCode(row.get("pg_group_code").toString());
							bean.setShgname(row.get("pg_name").toString());
						}
						if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 2) {
							bean.setShgCode(row.get("fpo_group_code").toString());
							bean.setShgname(row.get("fpo_name").toString());
						}
						//bean.setShgDistrict(row.get("shg_district").toString());
						//bean.setShgDistrict(location.getDistrict().getDemoGraphyNameEnglish());


						//bean.setShgblock(row.get("shg_block").toString());
						//bean.setShgblock(location.getBlock().getDemoGraphyNameEnglish());

						bean.setCategoryName(row.get("category_name") != null ? row.get("category_name").toString() : "");
						bean.setCategoryNameHindi(row.get("category_hindi_name") != null ? row.get("category_hindi_name").toString() : "");
						bean.setProductName(row.get("product_name") != null ? row.get("product_name").toString() : "");
						bean.setProductNameHindi(row.get("product_hindi_name") != null ? row.get("product_hindi_name").toString() : "");
						bean.setIsEnable(row.get("is_enabled").toString());
						bean.setStatusCode(row.get("status").toString());
						bean.setStatusLabel(row.get("status_label")!=null
											?row.get("status_label").toString():null);
						String notification_mobile_no = row.get("notification_mobile_no").toString();

						if(notification_mobile_no!=null && !StringUtils.isEmpty(notification_mobile_no)) {
							bean.setNotificationMobileNo(notification_mobile_no);
						}else {

							if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 3) {
								bean.setNotificationMobileNo(row.get("new_mobile_no").toString());
							}
							if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 1) {
								bean.setNotificationMobileNo(row.get("pg_mobile_no").toString());
							}
							if(Integer.parseInt(row.get("supplier_entity_type").toString()) == 2) {
								bean.setNotificationMobileNo(row.get("fpo_mobile_no").toString());
							}
						}

						bean.setSupplierEntityType(Long.parseLong(row.get("supplier_entity_type").toString()));

						String sql1="select count(1) from trade_product_shg_member_mapping where product_id="+bean.getId();
						Integer count=jdbcTemplate.queryForObject(sql1, Integer.class);
						bean.setTotalMember(count.longValue());
						mappingList.add(bean);
				    }
			*/
				
				String sql1 =
				        "SELECT product_id, COUNT(1) AS cnt " +
				        "FROM trade_product_shg_member_mapping " +
				        "GROUP BY product_id";

				Map<Long, Long> memberCountMap = jdbcTemplate.query(
					    sql1,
					    rs -> {
					        Map<Long, Long> map = new HashMap<>();
					        while (rs.next()) {
					            map.put(rs.getLong("product_id"), rs.getLong("cnt"));
					        }
					        return map;
					    }
					);

				
				for (Map row : list) {

				    index++;
				    ProductSupplierMappingBean bean = new ProductSupplierMappingBean();
				    bean.setIndex(index);

				    int supplierEntityType = parseIntSafe(row.get("supplier_entity_type"));
				    bean.setSupplierEntityType(supplierEntityType+0L);

				    // ---------- LOCATION LOGIC ----------
				    LocationBean location = null;
				    if (supplierEntityType == 3) {
				        location = SUPUtil.getLocationParentDemography(parseLongSafe(row.get("demographyid")));
				    } else if (supplierEntityType == 1) {
				        location = SUPUtil.getLocationParentDemography(parseLongSafe(row.get("pg_demographyid")));
				    } else if (supplierEntityType == 2) {
				        location = SUPUtil.getLocationParentDemography(parseLongSafe(row.get("fpo_demographyid")));
				    }

				    if (location != null) {
				        if (location.getDistrict() != null) {
				            bean.setShgDistrict(location.getDistrict().getDemoGraphyNameEnglish());
				        }
				        if (location.getBlock() != null) {
				            bean.setShgblock(location.getBlock().getDemoGraphyNameEnglish());
				        }
				    }

				    // ---------- BASIC FIELDS ----------
				    bean.setId(parseLongSafe(row.get("id")));
				    bean.setSubDepartmentId(parseLongSafe(row.get("sub_department_id")));

				    bean.setDescription(sanitizeForExcel(row.get("description")));
				    bean.setKeywords(sanitizeForExcel(row.get("keywords")));

				    bean.setAddedBy(sanitizeForExcel(row.get("created_by")));
				    bean.setCreatedDate(row.get("created_date").toString());

				    // ---------- NUMERIC FIELDS ----------
				    bean.setQunatity(parseDoubleSafe(row.get("qunatity")));
				    bean.setPriceMRP(parseDoubleSafe(row.get("price_mrp")));
				    bean.setPriceMSP(parseDoubleSafe(row.get("price_msp")));

				    // ---------- IMAGES ----------
				    bean.setImage1(row.get("image1") != null ? makeImageUrl(row.get("image1").toString()) : null);
				    bean.setImage2(row.get("image2") != null ? makeImageUrl(row.get("image2").toString()) : null);
				    bean.setImage3(row.get("image3") != null ? makeImageUrl(row.get("image3").toString()) : null);
				    bean.setImage4(row.get("image4") != null ? makeImageUrl(row.get("image4").toString()) : null);
				    bean.setImage5(row.get("image5") != null ? makeImageUrl(row.get("image5").toString()) : null);

				    // ---------- REMARKS ----------
				    bean.setRemarkByBlock(sanitizeForExcel(row.get("remark_by_block")));
				    bean.setRemarkByDistrict(sanitizeForExcel(row.get("remark_by_district")));
				    bean.setRemarkByState(sanitizeForExcel(row.get("remark_by_state")));

				    // ---------- SHG / PG / FPO ----------
				    if (supplierEntityType == 3) {
				        bean.setShgCode(sanitizeForExcel(row.get("shg_group_code")));
				        bean.setShgname(sanitizeForExcel(row.get("shg_name")));
				    } else if (supplierEntityType == 1) {
				        bean.setShgCode(sanitizeForExcel(row.get("pg_group_code")));
				        bean.setShgname(sanitizeForExcel(row.get("pg_name")));
				    } else if (supplierEntityType == 2) {
				        bean.setShgCode(sanitizeForExcel(row.get("fpo_group_code")));
				        bean.setShgname(sanitizeForExcel(row.get("fpo_name")));
				    }

				    // ---------- PRODUCT ----------
				    bean.setCategoryName(sanitizeForExcel(row.get("category_name")));
				    bean.setCategoryNameHindi(row.get("category_hindi_name") != null ? row.get("category_hindi_name").toString() : "");
				    bean.setProductName(sanitizeForExcel(row.get("product_name")));
				    bean.setProductNameHindi(row.get("product_hindi_name") != null ? row.get("product_hindi_name").toString() : "");

				    bean.setIsEnable(sanitizeForExcel(row.get("is_enabled")));
				    bean.setStatusCode(sanitizeForExcel(row.get("status")));
				    bean.setStatusLabel(row.get("status_label") != null
				            ? row.get("status_label").toString()
				            : null);

				    // ---------- NOTIFICATION MOBILE ----------
				    String notificationMobile = sanitizeForExcel(row.get("notification_mobile_no"));

				    if (!StringUtils.isEmpty(notificationMobile)) {
				        bean.setNotificationMobileNo(notificationMobile);
				    } else {
				        if (supplierEntityType == 3) {
				            bean.setNotificationMobileNo(sanitizeForExcel(row.get("new_mobile_no")));
				        } else if (supplierEntityType == 1) {
				            bean.setNotificationMobileNo(sanitizeForExcel(row.get("pg_mobile_no")));
				        } else if (supplierEntityType == 2) {
				            bean.setNotificationMobileNo(sanitizeForExcel(row.get("fpo_mobile_no")));
				        }
				    }
				    
				    
				    
				   
					bean.setTotalMember(memberCountMap.getOrDefault(bean.getId(), 0L));
				    mappingList.add(bean);
				}

					return mappingList;
	}
	
	
	
	// helper method 
		private String makeImageUrl(String filename) {
		    if (filename == null || filename.trim().isEmpty()) return null;
		    return "/product-images/" + filename;
		}
	
	
	
	
	
	@Override
	public List<RequirementBean> getSRLMSHGsRequirementInformation(Pageable pageable,ProfileBean userProfileBean, List<DemographyBean> DemographyBeanList, Map<String, String> requestMap) {

		int size = pageable.getPageSize();
		int page = pageable.getPageNumber();
		long offset =  pageable.getOffset();
		Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		   String compQuery 		= " WHERE 1 " ;

			DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		    compQuery 	+=  SUPUtil.demoGraphyQuery(parentDemography);

			String searchBoxVal = requestMap.get("searchBoxVal".trim());
			if ( searchBoxVal != null && !searchBoxVal.equals("")) {
				compQuery 	+=  " AND ( A.shg_group_code like  '%"+ searchBoxVal.trim() +"%' OR A.shg_group_name like  '%"+ searchBoxVal.trim() +"%' OR tpm.product_name like  '%"+ searchBoxVal.trim() +"%') ";
			}



			String status = requestMap.get("status");
			if ( status != null && !status.equals("")) {

				compQuery 	+=  " AND A.status =  '"+status+"'" ;
			}


			String district = requestMap.get("district");
			if ( district != null && !district.equals("")) {
				compQuery 	+=  " AND A.district_demography_id = " +district ;
			}

			String localbody = requestMap.get("localbody");
			if ( localbody != null && !localbody.equals("")) {
				compQuery 	+=  " AND A.localbody_demography_id = " +localbody ;
			}

			String block = requestMap.get("block");
			if ( block != null && !block.equals("")) {
				compQuery 	+=  " AND A.block_demography_id = " +block ;
			}


			  String sql = "SELECT A.id as id,rs.status as status,A.created_date as created_date,A.district_name AS district,A.block_name AS block,price,product_mrp as productMrp,A.description as description,A.quantity as quantity,"
			  		+ "TRIM(CONCAT(COALESCE(ts.first_name,''),' ',COALESCE(ts.last_name,''))) as name,ts.mobile_no as mobile_no,ts.email_id as email_id,A.shg_group_code as shg_group_code,A.shg_group_name as shg_group_name,"
			  		+ "mu.name as unitName,tpm.product_name as product_name "
			  		+ "   FROM " +Constants.trade_requirement + " AS A "+
		    			" LEFT JOIN " + Constants.trade_customer + " ts on ts.id=A.customer_id"+
			      		" LEFT JOIN  trade_product_supplier_mapping psm on psm.id = A.supplier_mapping_id"+
			      		" LEFT JOIN  trade_product_master tpm on tpm.id = psm.product_master_id"+
			      		" LEFT JOIN  trade_mst_unit mu on mu.id =A.unit_id "+
			      		" LEFT JOIN requirement_status_mst rs on rs.id=A.status"
			      		+compQuery+ " ORDER BY A.id DESC LIMIT " +offset+ " , " +size ;

			      		//   " ORDER BY D.demography_name_eng, B.demography_name_eng " ;
				    logger.debug("Fetch Department User SQL- "+sql);
				    String columns ="id,status,created_date,district,block,price,productMrp,description,quantity,name,mobile_no,email_id,shg_group_code,shg_group_name,unitName,product_name";
				    List<Map> list = getTableDataBySqlAndColumnNames(sql,columns);
				List<RequirementBean> mappingList = new ArrayList<RequirementBean>();

				    for (Map row : list) {
						index = index+1;
						RequirementBean bean=new RequirementBean();
						try {


						bean.setIndex(index);
						if(row.get("id")!=null && row.get("id")!="" ) {
							try {
								bean.setId(Long.parseLong(row.get("id").toString()));
							}
							catch (Exception e) {
								bean.setId(0l);
							}
						}
						if(row.get("description")!=null)
						bean.setDescription(row.get("description").toString());
						if(row.get("status")!=null)
							bean.setStatus(row.get("status").toString());

						if(row.get("price")!=null && row.get("price")!="" ) {
						   bean.setPrice(Double.parseDouble(row.get("price").toString()));
						}
						if(row.get("productMrp")!=null && row.get("productMrp")!="" ) {
							   bean.setProductMrp(Double.parseDouble(row.get("productMrp").toString()));
							}


						if(row.get("quantity")!=null && row.get("quantity")!="" ) {
							try {
								bean.setQuantity(Double.parseDouble(row.get("quantity").toString()));
							}
							catch (Exception e) {
								bean.setQuantity(0.0D);
							}
						}

						bean.setRequestDate(SUPUtil.convertMysqlDateStringTOString(row.get("created_date").toString()));
						bean.setDistrict(row.get("district").toString());
						bean.setBlock(row.get("block").toString());
						if(row.get("name")!=null)
						bean.setCustomerName(row.get("name").toString());
						bean.setCustomerMob(row.get("mobile_no").toString());
						bean.setCustomerEmail(row.get("email_id").toString());
						bean.setShgGroupCode(row.get("shg_group_code").toString());
						bean.setShgName(row.get("shg_group_name").toString());
						bean.setUnit(row.get("unitName").toString());
						bean.setProductName(row.get("product_name").toString());
						bean.setDemoType(userProfileBean.getOffice().getDemography().getDemoGraphyTypeId());
						//String sql1="select count(1) from "+Constants.trade_requirement ;
						//Integer count=jdbcTemplate.queryForObject(sql1, Integer.class);
						//bean.setTotalMember(count.longValue());
						}catch (Exception e) {
							e.printStackTrace();
						}
						mappingList.add(bean);
				    }
					return mappingList;


	}
	@Override
	public List<RequirementBean> getSRLMSHGsPendingInformation(Pageable pageable,ProfileBean userProfileBean, List<DemographyBean> DemographyBeanList, Map<String, String> requestMap) {

		int size = pageable.getPageSize();
		int page = pageable.getPageNumber();
		long offset =  pageable.getOffset();
		Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		String compQuery 		= " WHERE 1 " ;

		DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		compQuery 	+=  SUPUtil.demoGraphyQuery(parentDemography);

		String searchBoxVal = requestMap.get("searchBoxVal".trim());
		if ( searchBoxVal != null && !searchBoxVal.equals("")) {
			compQuery 	+=  " AND ( A.shg_group_code like  '%"+ searchBoxVal.trim() +"%' OR A.shg_group_name like  '%"+ searchBoxVal.trim() +"%' OR tpm.product_name like  '%"+ searchBoxVal.trim() +"%') ";
		}



		String status = requestMap.get("status");
		if ( status != null && !status.equals("")) {

			compQuery 	+=  " AND A.status =  '"+status+"'" ;
		}


		String district = requestMap.get("district");
		if ( district != null && !district.equals("")) {
			compQuery 	+=  " AND A.district_demography_id = " +district ;
		}

		String localbody = requestMap.get("localbody");
		if ( localbody != null && !localbody.equals("")) {
			compQuery 	+=  " AND A.localbody_demography_id = " +localbody ;
		}

		String block = requestMap.get("block");
		if ( block != null && !block.equals("")) {
			compQuery 	+=  " AND A.block_demography_id = " +block ;
		}

		String sql = "SELECT A.id as id,rs.status as status,A.created_date as created_date,A.district_name AS district,A.block_name AS block,price,product_mrp as productMrp,A.description as description,A.quantity as quantity,"
				+ "ts.name as name,ts.mobile_no as mobile_no,ts.email_id as email_id,A.shg_group_code as shg_group_code,A.shg_group_name as shg_group_name,"
				+ "mu.name as unitName,tpm.product_name as product_name ,ci.cart_info_id "
				+ "   FROM " +Constants.trade_requirement + " AS A "+
				" LEFT JOIN trade_customer ts on ts.id=A.customer_id"+
				" LEFT JOIN cart_info as ci on ci.trade_customer_id = ts.id"+
				" LEFT JOIN  trade_product_supplier_mapping psm on psm.id = A.supplier_mapping_id"+
				" LEFT JOIN  trade_product_master tpm on tpm.id = psm.product_master_id"+
				" LEFT JOIN  trade_mst_unit mu on mu.id =A.unit_id "+
				" LEFT JOIN requirement_status_mst rs on rs.id=A.status"
				+compQuery+ " AND a.status=0  group by A.id ORDER BY A.id DESC LIMIT " +offset+ " , " +size ;

		//   " ORDER BY D.demography_name_eng, B.demography_name_eng " ;
		System.out.println("Fetch Pending Orders SQL- "+sql);
		logger.debug("Fetch Department User SQL- "+sql);
		String columns ="id,status,created_date,district,block,price,productMrp,description,quantity,name,mobile_no,email_id,shg_group_code,shg_group_name,unitName,product_name,cart_info_id";
		List<Map> list = getTableDataBySqlAndColumnNames(sql,columns);
		List<RequirementBean> mappingList = new ArrayList<RequirementBean>();

		for (Map row : list) {
			index = index+1;
			RequirementBean bean=new RequirementBean();
			try {


				bean.setIndex(index);
				if(row.get("id")!=null && row.get("id")!="" ) {
					try {
						bean.setId(Long.parseLong(row.get("id").toString()));
					}
					catch (Exception e) {
						bean.setId(0l);
					}
				}
				if(row.get("description")!=null)
					bean.setDescription(row.get("description").toString());
				if(row.get("status")!=null)
					bean.setStatus(row.get("status").toString());

				if(row.get("price")!=null && row.get("price")!="" ) {
					bean.setPrice(Double.parseDouble(row.get("price").toString()));
				}
				if(row.get("productMrp")!=null && row.get("productMrp")!="" ) {
					bean.setProductMrp(Double.parseDouble(row.get("productMrp").toString()));
				}


				if(row.get("quantity")!=null && row.get("quantity")!="" ) {
					try {
						bean.setQuantity(Double.parseDouble(row.get("quantity").toString()));
					}
					catch (Exception e) {
						bean.setQuantity(0.0D);
					}
				}

				bean.setRequestDate(SUPUtil.convertMysqlDateStringTOString(row.get("created_date").toString()));
				bean.setDistrict(row.get("district").toString());
				bean.setBlock(row.get("block").toString());
				if(row.get("name")!=null)
					bean.setCustomerName(row.get("name").toString());
				bean.setCustomerMob(row.get("mobile_no").toString());
				bean.setCustomerEmail(row.get("email_id").toString());
				bean.setShgGroupCode(row.get("shg_group_code").toString());
				bean.setShgName(row.get("shg_group_name").toString());
				bean.setUnit(row.get("unitName").toString());
				bean.setProductName(row.get("product_name").toString());
				bean.setDemoType(userProfileBean.getOffice().getDemography().getDemoGraphyTypeId());
				//String sql1="select count(1) from "+Constants.trade_requirement ;
				//Integer count=jdbcTemplate.queryForObject(sql1, Integer.class);
				//bean.setTotalMember(count.longValue());
				 if (row.get("cart_info_id") != null && !row.get("cart_info_id").toString().isEmpty()) {
		                try {
		                    bean.setCartInfoId(Long.parseLong(row.get("cart_info_id").toString()));
		                } catch (Exception e) {
		                    bean.setCartInfoId(0L);
		                }
				 }
			}catch (Exception e) {
				e.printStackTrace();
			}
			mappingList.add(bean);
		}
		return mappingList;


	}
	@Override
	public List<ShgSrlmMemberActivityBean> getSrlmMemberActivityList(Pageable pageable,ProfileBean userProfileBean, List<DemographyBean> DemographyBeanList, Map<String, String> requestMap) {

		int size = pageable.getPageSize();
		int page = pageable.getPageNumber();
		long offset =  pageable.getOffset();
		Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		   String compQuery 		= " WHERE 1 " ;

			DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		    compQuery 	+=  SUPUtil.demoGraphyQuery(parentDemography);

		    String searchBoxVal = requestMap.get("searchBoxVal".trim());
			if ( searchBoxVal != null && !searchBoxVal.equals("")) {
				compQuery 	+=  " AND ( S.shg_group_code like  '%"+ searchBoxVal.trim() +"%' OR S.shg_member_code like  '%"+ searchBoxVal.trim() +"%' OR S.shg_member_name like  '%"+ searchBoxVal.trim() +"%') ";

			}



			String isApproved = requestMap.get("isApproved".trim());
			if ( isApproved != null && !isApproved.equals("")) {

				compQuery 	+=  " AND A.status =  '"+isApproved+"'" ;
			}

			String district = requestMap.get("district".trim());
			if ( district != null && !district.equals("")) {

				compQuery 	+=  " AND A.district_demography_id =  '"+district+"'" ;
			}
			String block = requestMap.get("block".trim());
			if ( block != null && !block.equals("")) {

				compQuery 	+=  " AND A.block_demography_id =  '"+block+"'" ;
			}

			  String sql = "SELECT S.shg_group_code as shg_group_code,S.shg_member_code as shg_member_code,S.shg_member_name as shg_member_name,am.activity_name as activity_name,masc.sub_category_name as sub_category_name,mac.category_name as category_name,A.demographyid as demographyid FROM " +Constants.srlm_shg_member_activity + " AS S "+
						" LEFT JOIN activity_master am on am.id=S.activity_id"+
				      	" LEFT JOIN  mst_activity_category mac on mac.id = S.category_id"+
				      	" LEFT JOIN  mst_activity_sub_category masc on masc.id = S.sub_category_id"+
						" LEFT JOIN  srlm_shg_master A on A.shg_group_code = S.shg_group_code "+compQuery+ " ORDER BY S.id LIMIT " +offset+ " , " +size ;
			      		//   " ORDER BY D.demography_name_eng, B.demography_name_eng " ;
				    logger.debug("Fetch Department User SQL- "+sql);
				    String columns ="shg_group_code,shg_member_code,shg_member_name,activity_name,sub_category_name,category_name,demographyid";
				    List<Map> list = getTableDataBySqlAndColumnNames(sql,columns);
				List<ShgSrlmMemberActivityBean> mappingList = new ArrayList<ShgSrlmMemberActivityBean>();

				    for (Map row : list) {
						index = index+1;
						ShgSrlmMemberActivityBean bean=new ShgSrlmMemberActivityBean();
						bean.setIndex(index);

						//if(row.get("id")!=null)
						//bean.setId(Long.parseLong(row.get("id").toString()));
//						String demoid=row.get("demographyid").toString();
//						bean.setLocation(SUPUtil.getLocationParentDemography(Long.parseLong(demoid)));
//						if(row.get("shg_group_code")!=null)
//						bean.setShgGroupCode(row.get("shg_group_code").toString());
						//bean.setSupplierId(Double.parseDouble(row.get("supplier_id").toString()));
						//if(row.get("price")!=null)
						//bean.setPrice(Double.parseDouble(row.get("price").toString()));
						//if(row.get("quantity").toString()!=null && row.get("quantity").toString()!="" ) {
							//try {
					//	bean.setQuantity(Double.parseDouble(row.get("quantity").toString()));
							//}
							//catch (Exception e) {
							//	bean.setQuantity(0.0d);
						//	}
						//}
//						if(row.get("price_mrp")!=null && row.get("price_mrp").toString()!="") {
//							try {
//						bean.setPriceMRP(Double.parseDouble(row.get("price_mrp").toString()));
//							}
//							catch (Exception e) {
//								bean.setPriceMRP(0.0d);
//							}
//						}
//						if(row.get("price_msp")!=null && row.get("price_msp").toString()!="") {
//							try {
//								bean.setPriceMSP(Double.parseDouble(row.get("price_msp").toString()));
//							}
//							catch (Exception e) {
//								bean.setPriceMSP(0.0d);
//							}
//						}
						//if(row.get("name")!=null)
//						bean.setMemberCode(Long.parseLong(row.get("shg_member_code").toString()));
//						bean.setMemberName(row.get("shg_member_name").toString());
//						bean.setActivityName(row.get("activity_name").toString());
//						bean.setCategoryName(row.get("category_name").toString());
//						bean.setSubCategoryName(row.get("sub_category_name").toString());
//						bean.setUnit(row.get("unitName").toString());
//						bean.setProductName(row.get("product_name").toString());
						//String sql1="select count(1) from "+Constants.trade_requirement ;
						//Integer count=jdbcTemplate.queryForObject(sql1, Integer.class);
						//bean.setTotalMember(count.longValue());
						
						

					    String demoid = row.get("demographyid") != null ? row.get("demographyid").toString() : "";
					    if (!demoid.isEmpty()) {
					        bean.setLocation(SUPUtil.getLocationParentDemography(Long.parseLong(demoid)));
					    }

					    bean.setShgGroupCode(row.get("shg_group_code") != null ? row.get("shg_group_code").toString() : "");

					    String memberCodeStr = row.get("shg_member_code") != null ? row.get("shg_member_code").toString() : "";
					    if (!memberCodeStr.isEmpty()) {
					        bean.setMemberCode(Long.parseLong(memberCodeStr));
					    }

					    bean.setMemberName(row.get("shg_member_name") != null ? row.get("shg_member_name").toString() : "");
					    bean.setActivityName(row.get("activity_name") != null ? row.get("activity_name").toString() : "");
					    bean.setCategoryName(row.get("category_name") != null ? row.get("category_name").toString() : "");
					    bean.setSubCategoryName(row.get("sub_category_name") != null ? row.get("sub_category_name").toString() : "");

						mappingList.add(bean);
				    }
					return mappingList;


	}


	public List<Map> getTableDataBySqlAndColumnNames(String sqlStatement, String columnNames) {

		String[] selectColumnsArr = columnNames.split(",");
		List<String> selectColumnsList = Arrays.asList(selectColumnsArr);

		List<Map> base = new ArrayList();

		logger.info("Sql Statement for getTableDataBySqlAndColumnNames :[" + sqlStatement + "]");

		String keyColumn = "";
		try {

			SqlRowSet rowset = jdbcTemplate.queryForRowSet(sqlStatement);
			int i=1;
			while (rowset.next()) {
				Map map = new LinkedHashMap();
				for (String column : selectColumnsList) {
					keyColumn = column;
					if(keyColumn.contains("amount"))
					{
						BigDecimal amountVal= new BigDecimal(rowset.getString(column.trim())!=null?rowset.getString(column.trim()):"");
						map.put(keyColumn, amountVal);

					}else
					{
					map.put(keyColumn, rowset.getString(column.trim())!=null?rowset.getString(column.trim()):"");
					}
				}
				map.put("index",""+i);
				base.add(map);
				i++;
			}
		} catch (CannotAcquireLockException e) {
			logger.info("Unable to acquire the lock :[" + e.getMessage() + "]");
		} catch (DataAccessException e) {
			logger.info("Unable to access the table :[" + e.getMessage() + "]", e);
		}
		return base;
	}

	@Override
	public int getCustomerListCount(Pageable pageable, ProfileBean userProfileBean,
			List<DemographyBean> demographyBeanList, Map<String, String> requestMap) {

		int rowCounts =0;
		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		    String compQuery 		= " WHERE 1 " ;

			//DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		    //compQuery 	+=  SUPUtil.demoGraphyQuery(parentDemography);

		    String searchBoxVal = requestMap.get("searchBoxVal".trim());
			if ( searchBoxVal != null && !searchBoxVal.equals("")) {
				compQuery 	+=  " AND ( c.email_id like  '%"+ searchBoxVal.trim() +"%' OR c.mobile_no like  '%"+ searchBoxVal.trim() +"%' OR c.first_name like  '%"+ searchBoxVal.trim() +"%' OR c.last_name like  '%"+ searchBoxVal.trim() +"%') ";
			}


			String isApproved = requestMap.get("isApproved".trim());
			if ( isApproved != null && !isApproved.equals("")) {

				compQuery 	+=  " AND c.status =  '"+isApproved+"'" ;
			}


	      String sql = "SELECT  count(1) as cnt FROM " +Constants.trade_customer + " AS c "+
	      "INNER JOIN users AS u ON c.user_id = u.id"
	    	 +compQuery;
		    logger.debug("Fetch Department User SQL- "+sql);


		try {
			//entityList = jdbcTemplate.query(sql);
			rowCounts = jdbcTemplate.queryForObject(sql, Integer.class);
		}catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :["+ sql + "]",e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ "+ sql + "] due to ["+ e.getMessage() + "]",e);
		}

		return rowCounts;

	}
	@Override
	public List<CustomerBean> getCustomerList(Pageable pageable,ProfileBean userProfileBean, List<DemographyBean> DemographyBeanList, Map<String, String> requestMap) {

		int size = pageable.getPageSize();
		int page = pageable.getPageNumber();
		long offset =  pageable.getOffset();
		Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

		/*
		 * String demoGraphyInString = DemographyBeanList.stream().map(a ->
		 * String.valueOf(a.getDemoGraphyId())).collect(Collectors.joining(",")); if
		 * (demoGraphyInString != null && !demoGraphyInString.equals("")) { //compQuery
		 * += " AND A.demography_id IN ("+ demoGraphyInString +") "; }
		 */

		   String compQuery 		= " WHERE 1 " ;

			///DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());
		   // compQuery 	+=  SUPUtil.demoGraphyQuery(parentDemography);

			String searchBoxVal = requestMap.get("searchBoxVal".trim());
			if ( searchBoxVal != null && !searchBoxVal.equals("")) {
				compQuery 	+=  " AND ( c.email_id like  '%"+ searchBoxVal.trim() +"%' OR c.mobile_no like  '%"+ searchBoxVal.trim() +"%' OR c.first_name like  '%"+ searchBoxVal.trim() +"%' OR c.last_name like  '%"+ searchBoxVal.trim() +"%') ";
			}



			String isApproved = requestMap.get("isApproved".trim());
			if ( isApproved != null && !isApproved.equals("")) {

				compQuery 	+=  " AND c.status =  '"+isApproved+"'" ;
			}


			  String sql = "SELECT u.username as username,TRIM(CONCAT(COALESCE(c.first_name,''),' ',COALESCE(c.last_name,''))) as name,NULL as organization_name,c.user_id as user_id,c.email_id as email_id, u.email_id as uemail_id,c.mobile_no as mobile_no ,u.mobile_no as umobile_no,c.customer_type as customer_type,c.status as status FROM " +Constants.trade_customer + " AS c "+
			               "INNER JOIN users AS u ON c.user_id = u.id"
			      		   +compQuery+ " ORDER BY c.id LIMIT " +offset+ " , " +size ;
			      		//   " ORDER BY D.demography_name_eng, B.demography_name_eng " ;
				    logger.debug("Fetch Department User SQL- "+sql);
				    String columns ="username,name,organization_name,user_id,email_id,uemail_id,mobile_no,umobile_no,customer_type,status";
				    List<Map> list = getTableDataBySqlAndColumnNames(sql,columns);
				List<CustomerBean> mappingList = new ArrayList<CustomerBean>();

				    for (Map row : list) {
						index = index+1;
						CustomerBean bean=new CustomerBean();
						bean.setIndex(index);
						//if(row.get("id")!=null)
						//bean.setId(Long.parseLong(row.get("id").toString()));
						bean.setCustomerType(row.get("customer_type") != null ? row.get("customer_type").toString() : null);
						bean.setUsername(row.get("username") != null ? row.get("username").toString() : null);
						bean.setFirstName(row.get("name") != null ? row.get("name").toString() : null);
						bean.setMobileNo(row.get("mobile_no") != null ? row.get("mobile_no").toString() : null);
						bean.setEmailId(row.get("email_id") != null ? row.get("email_id").toString() : null);

						mappingList.add(bean);
				    }
					return mappingList;


	}
//	public ProductSupplierMappingBean srlmShgProductListEntityToBean(ProductSupplierMapping entity) {
//		ProductSupplierMappingBean bean = new ProductSupplierMappingBean();
//		bean.setId(entity.getId());
//		bean.setDescription(entity.getDescription());
//		bean.setPriceMRP(entity.getPriceMRP()+"");
//		bean.setQunatity(entity.getQunatity());
//
//
//
//		return bean;
//	}
		
	
	public List<ServiceProviderDTO> getServiceProviderList(
            Pageable pageable,
            String search,
            ProfileBean userProfileBean) {

        int size = pageable.getPageSize();
        long offset = pageable.getOffset();

        String query = " WHERE 1=1 ";
        Long districtId = userProfileBean.getOffice()
                .getDemography()
                .getDemoGraphyId();

        query += " AND sp.present_district_id = " + districtId;

        // ================= SEARCH =================
        if (search != null && !search.trim().isEmpty()) {
            query += " AND ( " +
                    " LOWER(sps.first_name) LIKE LOWER('%" + search + "%') " +
                    " OR LOWER(sps.last_name) LIKE LOWER('%" + search + "%') " +
                    " OR sp.mobile_no LIKE '%" + search + "%' " +
                    " OR LOWER(ss.status_name) LIKE LOWER('%" + search + "%') " +
                    " ) ";
        }

        String sql =
                " SELECT " +
                " sp.id, " +
                " sp.user_id, " +
                " sp.mobile_no, " +
                " sp.status, " +
                " sp.beneficiary, " +
                " sp.shg_member_code, " +
                " sp.pincode, " +
                " sp.post_office_name, " +
                " sp.present_state_id, " +
                " sp.present_state_name, " +
                " sp.present_district_id, " +
                " sp.present_district_name, " +
                " sp.full_address, " +
                " sp.created_by, " +
                " sp.created_date, " +
                " sp.modified_date, " +
                " sp.is_mobile_verified, " +
                " sp.is_email_verified, " +
                " sp.is_shg, " +
                " sp.is_available, " +
                " sp.is_approved, " +
                " sp.approve_by, " +
                " sp.approve_date, " +
                " sp.reject_remark, " +
                
             
                " ss.status_name AS approval_status, " + 

                " fy.id as fy_id, " +
                " fy.financial_year, " +

                " sps.samagra_id, " +
                " sps.first_name, " +
                " sps.middle_name, " +
                " sps.last_name, " +
                " sps.gender, " +
                " sps.dob, " +
                " sps.email_id, " +
                " sps.education, " +
                " sps.ekyc_status ," +
                " sps.permanent_home_address, " +
                " sps.permanent_district_name, " +
                " sps.permanent_pincode, " +
                " sps.permanent_state_name " +

                " FROM tbl_service_providers sp " +
                " LEFT JOIN tbl_service_provider_samagra sps ON sps.service_provider_id = sp.id " +
                " LEFT JOIN mst_financial_year fy ON fy.id = sp.financial_year_id " +
               
                " LEFT JOIN mst_service_status ss ON ss.id = sp.approval_status_id " + 

                query +

                " ORDER BY sp.created_date DESC " +
                " LIMIT " + offset + "," + size;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            ServiceProviderDTO dto = new ServiceProviderDTO();

            dto.setId(rs.getLong("id"));
            dto.setUserId(rs.getLong("user_id"));
            dto.setMobileNo(rs.getString("mobile_no"));
            dto.setStatus(rs.getString("status"));
            dto.setBeneficiary(rs.getString("beneficiary"));
            dto.setShgMemberCode(rs.getString("shg_member_code"));
            dto.setPincode(rs.getString("pincode"));
            dto.setPostOfficeName(rs.getString("post_office_name"));
            dto.setPresentStateId(rs.getLong("present_state_id"));
            dto.setPresentStateName(rs.getString("present_state_name"));
            dto.setPresentDistrictId(rs.getLong("present_district_id"));
            dto.setPresentDistrictName(rs.getString("present_district_name"));
            dto.setFullAddress(rs.getString("full_address"));
            dto.setCreatedBy(rs.getString("created_by"));

            dto.setCreatedDate(rs.getTimestamp("created_date") != null ? rs.getTimestamp("created_date").toString() : null);
            dto.setModifiedDate(rs.getTimestamp("modified_date") != null ? rs.getTimestamp("modified_date").toString() : null);
            dto.setIsMobileVerified(rs.getBoolean("is_mobile_verified"));
            dto.setIsEmailVerified(rs.getBoolean("is_email_verified"));
            dto.setIsShg(rs.getBoolean("is_shg"));
            dto.setIsAvailable(rs.getBoolean("is_available"));
            dto.setIsApproved(rs.getBoolean("is_approved"));
            dto.setApproveBy(rs.getString("approve_by"));
            dto.setApproveDate(rs.getTimestamp("approve_date") != null ? rs.getTimestamp("approve_date").toString() : null);
            
           
            dto.setApprovalStatus(rs.getString("approval_status"));
            
            dto.setRejectRemark(rs.getString("reject_remark"));

            // FINANCIAL YEAR
            dto.setFinancialYearId(rs.getLong("fy_id"));
            dto.setFinancialYear(rs.getString("financial_year"));

            // SAMAGRA
            dto.setSamagraId(rs.getString("samagra_id"));
            dto.setFirstName(rs.getString("first_name"));
            dto.setMiddleName(rs.getString("middle_name"));
            dto.setLastName(rs.getString("last_name"));
            dto.setGender(rs.getString("gender"));
            dto.setDob(rs.getString("dob"));
            dto.setEmailId(rs.getString("email_id"));
            dto.setEducation(rs.getString("education"));
            dto.setEkycStatus(rs.getString("ekyc_status"));
            dto.setPermanentHomeAddress(rs.getString("permanent_home_address"));
            dto.setPermanentDistrictName(rs.getString("permanent_district_name"));
            dto.setPermanentPincode(rs.getString("permanent_pincode"));
            dto.setPermanentStateName(rs.getString("permanent_state_name"));

            return dto;
        });
    }

	public int getServiceProviderCount(
            String search,
            ProfileBean userProfileBean) {

        String query = " WHERE 1=1 ";
        Long districtId = userProfileBean.getOffice()
                .getDemography()
                .getDemoGraphyId();
       

        query += " AND sp.present_district_id = " + districtId;

        if (search != null && !search.trim().isEmpty()) {
            query += " AND ( " +
                    " LOWER(sps.first_name) LIKE LOWER('%" + search + "%') " +
                    " OR LOWER(sps.last_name) LIKE LOWER('%" + search + "%') " +
                    " OR sp.mobile_no LIKE '%" + search + "%' " +
                    " OR LOWER(ss.status_name) LIKE LOWER('%" + search + "%') " + 
                    " ) ";
        }

        String sql =
                " SELECT COUNT(*) " +
                " FROM tbl_service_providers sp " +
                " LEFT JOIN tbl_service_provider_samagra sps ON sps.service_provider_id = sp.id " +
               
                " LEFT JOIN mst_service_status ss ON ss.id = sp.approval_status_id " + 
                query;

        return jdbcTemplate.queryForObject(
                sql,
                Integer.class);
    }
}
