package com.mapit.sup.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.CannotAcquireLockException;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.mapit.sup.bean.CancelledOrderResponseBean;
import com.mapit.sup.bean.CancelledOrdersBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.controller.DepartmentController;
import com.mapit.sup.dao.UniformOrderCancelledDataStatusDAO;
import com.mapit.sup.entity.UniformOrderCancelledDataStatus;
import com.mapit.sup.service.SchoolMasterService;

@Repository
public class UniformOrderCancelledDataStatusDAOImpl implements UniformOrderCancelledDataStatusDAO {
	public static final Logger logger = LoggerFactory.getLogger(DepartmentController.class);
	@Autowired
	private JdbcTemplate jdbcTemplate;
	@Autowired
	private SchoolMasterService schoolMasterService;

	@Override
	public int getCancellOrderInformationCount(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		Integer rowCounts = 0;
		String compQuery = " WHERE 1 ";

		String searchBoxVal = requestMap.get("searchBoxVal");
		if (searchBoxVal != null && !searchBoxVal.equals("")) {
			compQuery += " AND( A.order_id like  '%" + searchBoxVal.trim() + "%' OR A.sch_code like  '%"
					+ searchBoxVal.trim() + "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) ";
		}

		String orderstatus = requestMap.get("orderstatus");
		if (orderstatus != null && !orderstatus.equals("")) {
			compQuery += " AND A.order_status = " + orderstatus;
		}

		String ruralurban = requestMap.get("ruralurban");
		if (ruralurban != null && !ruralurban.equals("")) {
			int isUrban = (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0;
			compQuery += " AND A.is_urban = " + isUrban;
		}

		String district = requestMap.get("district");
		if (district != null && !district.equals("")) {
			compQuery += " AND A.district_demography_name = '" + district + "'";
		}
		String localbody = requestMap.get("localbody");
		if (localbody != null && !localbody.equals("")) {
			compQuery += " AND A.localbody_demography_id = " + localbody;
		}

		String block = requestMap.get("block");
		if (block != null && !block.equals("")) {
			compQuery += " AND A.block_demography_id = " + block;
		}

		String sessionId = requestMap.get("sessionId");
		if (sessionId != null && !sessionId.equals("")) {
			compQuery += " AND A.session_id = " + sessionId;
		} else {
			sessionId = schoolMasterService.fetchDefaultSessionId();
			compQuery += " AND A.session_id = " + sessionId;
		}

		compQuery += " AND cancelled_status_2= " + 0;

		String sql = "SELECT COUNT(1) as cnt FROM  uniform_order_cancelled_data_status_1 as A" + compQuery;

		logger.debug("Fetch order details count SQL- " + sql);

		try {
			rowCounts = jdbcTemplate.queryForObject(sql, Integer.class);
		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}
		// SELECT * FROM uniform_order_cancelled_data_status_1 where A.order_status=1
		// AND A.is_urban=0 AND A.district_demography_id=13 AND A.session_id =4;

		return rowCounts;
	}

	@Override
	public List<CancelledOrderResponseBean> getCancellOrderInformation(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {

		String compQuery = " WHERE 1 ";

		int size = pageable.getPageSize();
		int page = pageable.getPageNumber();
		int offset = (page == 0) ? page : ((size * page) - 1);
		Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

		Long innerIndex = (long) (pageable.getPageNumber() * pageable.getPageSize());

		String searchBoxVal = requestMap.get("searchBoxVal");
		if (searchBoxVal != null && !searchBoxVal.equals("")) {
			compQuery += " AND( A.order_id like  '%" + searchBoxVal.trim() + "%' OR A.sch_code like  '%"
					+ searchBoxVal.trim() + "%' OR A.shg_group_code like '%" + searchBoxVal.trim() + "%' ) ";
		}

		String orderstatus = requestMap.get("orderstatus");
		if (orderstatus != null && !orderstatus.equals("")) {
			compQuery += " AND A.order_status = " + orderstatus;
		}

		String ruralurban = requestMap.get("ruralurban");
		if (ruralurban != null && !ruralurban.equals("")) {
			int isUrban = (ruralurban.equalsIgnoreCase("urban")) ? 1 : 0;
			compQuery += " AND A.is_urban = " + isUrban;
		}

		String district = requestMap.get("district");
		if (district != null && !district.equals("")) {
			compQuery += " AND A.district_demography_name = '" + district + "'";
		}
		String localbody = requestMap.get("localbody");
		if (localbody != null && !localbody.equals("")) {
			compQuery += " AND A.localbody_demography_id = " + localbody;
		}

		String block = requestMap.get("block");
		if (block != null && !block.equals("")) {
			compQuery += " AND A.block_demography_id = " + block;
		}

		String sessionId = requestMap.get("sessionId");
		if (sessionId != null && !sessionId.equals("")) {
			compQuery += " AND A.session_id = " + sessionId;
		} else {
			sessionId = schoolMasterService.fetchDefaultSessionId();
			compQuery += " AND A.session_id = " + sessionId;
		}
		compQuery += " AND cancelled_status_2= " + 0;

		String sql = "SELECT *  FROM  uniform_order_cancelled_data_status_1 as A" + compQuery
				+ " ORDER BY A.shg_group_code   DESC LIMIT ?,? ";
		logger.debug("Fetch order details count SQL- " + sql);

		List<CancelledOrderResponseBean> list = new ArrayList<CancelledOrderResponseBean>();
		List<UniformOrderCancelledDataStatus> entityList = new ArrayList<UniformOrderCancelledDataStatus>();
		Map<String, CancelledOrderResponseBean> groupedData = new HashMap<>();

		try {
			entityList = jdbcTemplate.query(sql, new Object[] { offset, size }, UniformOrderCancelledROWMAPPER);

		} catch (CannotAcquireLockException e) {
			logger.error("Unable to acquire the lock :[" + sql + "]", e);
		} catch (DataAccessException e) {
			logger.error("Unable to access the table :[ " + sql + "] due to [" + e.getMessage() + "]", e);
		} catch (Exception e) {
			logger.error("Exception occured while fetching Record   :[ " + sql + "] due to [" + e.getMessage() + "]",
					e);
		}
		// Create a map to group by shgGroupCode
		Map<String, List<UniformOrderCancelledDataStatus>> groupedByShgGroupCode = entityList.stream()
				.collect(Collectors.groupingBy(UniformOrderCancelledDataStatus::getShgGroupCode));

		// List to hold the final CancelledOrderResponseBean objects
		List<CancelledOrderResponseBean> responseList = new ArrayList<>();

		// Iterate over the groups
		for (Map.Entry<String, List<UniformOrderCancelledDataStatus>> entry : groupedByShgGroupCode.entrySet()) {
			List<UniformOrderCancelledDataStatus> group = entry.getValue();

			// Create a CancelledOrderResponseBean and set the common fields from the first
			// element
			UniformOrderCancelledDataStatus first = group.get(0);
			CancelledOrderResponseBean responseBean = new CancelledOrderResponseBean();
			responseBean.setShgGroupCode(first.getShgGroupCode());
			responseBean.setIsUrban(first.getIsUrban());
			responseBean.setDistrictDemographyName(first.getDistrictDemographyName());
			responseBean.setBlockDemographyName(first.getBlockDemographyName());
			responseBean.setLocalbodyDemographyName(first.getLocalbodyDemographyName());
			responseBean.setEducationblockDemographyName(first.getEducationblockDemographyName());
			responseBean.setCancelledStatus1(first.getCancelledStatus1());
			responseBean.setCancelledStatus2(first.getCancelledStatus2());
			responseBean.setSessionId(first.getSessionId());

			// Create the list of CancelledOrdersBean for the current group
			List<CancelledOrdersBean> orderIds = new ArrayList<>();
			for (UniformOrderCancelledDataStatus status : group) {
				CancelledOrdersBean ordersBean = new CancelledOrdersBean();
				ordersBean.setOrderId(status.getOrderId());
				ordersBean.setSchCode(status.getSchCode());
				ordersBean.setTotalOrderQty(status.getTotalOrderQty());
				ordersBean.setTotalOrderAmount(status.getTotalOrderAmount());
				orderIds.add(ordersBean);
			}

			// Set the orderIds list in the response bean
			responseBean.setOrderIds(orderIds);

			// Add the response bean to the response list
			responseList.add(responseBean);
		}
		return responseList;
	}

	private static final RowMapper<UniformOrderCancelledDataStatus> UniformOrderCancelledROWMAPPER = new RowMapper<UniformOrderCancelledDataStatus>() {
		@Override
		public UniformOrderCancelledDataStatus mapRow(ResultSet rowSet, int rowNum) throws SQLException {
			UniformOrderCancelledDataStatus entity = new UniformOrderCancelledDataStatus();

			entity.setId(rowSet.getInt("id"));
			entity.setShgGroupCode(rowSet.getString("shg_group_code"));
			entity.setSessionId(rowSet.getLong("session_id"));
			entity.setDistrictDemographyName(rowSet.getString("district_demography_name"));
			entity.setBlockDemographyName(rowSet.getString("block_demography_name"));
			entity.setLocalbodyDemographyName(rowSet.getString("localbody_demography_name"));
			entity.setEducationblockDemographyName(rowSet.getString("educationblock_demography_name"));
			entity.setCancelledStatus1(rowSet.getString("cancelled_status_1"));
			entity.setCancelledStatus2(rowSet.getInt("cancelled_status_2"));
			entity.setIsUrban(rowSet.getInt("is_urban"));
			entity.setSchCode(rowSet.getLong("sch_code"));
			entity.setOrderId(rowSet.getString("order_id"));
			entity.setTotalOrderQty(rowSet.getInt("total_order_qty"));
			entity.setTotalOrderAmount(rowSet.getInt("total_order_amount"));
			entity.setOrderStatus(rowSet.getLong("order_status"));
			return entity;
		}
	};

}
