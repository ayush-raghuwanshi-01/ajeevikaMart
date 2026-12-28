package com.mapit.sup.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.CancelledOrderResponseBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.dao.UniformOrderCancelledDataStatusDAO;
import com.mapit.sup.entity.UniformOrderCancelledDataStatus;
import com.mapit.sup.repository.UniformOrderCancelledDataStatusRepository;
import com.mapit.sup.service.UniformOrderCancelledDataStatusService;

@Service
public class UniformOrderCancelledDataStatusServiceImpl implements UniformOrderCancelledDataStatusService {

	private static final Logger logger = LoggerFactory.getLogger(UniformOrderCancelledDataStatusServiceImpl.class);

	@Autowired
	private UniformOrderCancelledDataStatusRepository uniformOrderCancelledDataStatusRepository;

	@Autowired
	private UniformOrderCancelledDataStatusDAO uniformOrderCancelledDataStatusDAO;

	@Override
	public List<CancelledOrderResponseBean> getCancellOrderInformation(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<CancelledOrderResponseBean> beanList = new ArrayList<>();
		try {
			beanList = uniformOrderCancelledDataStatusDAO.getCancellOrderInformation(pageable, userProfileBean,
					requestMap);
		} catch (Exception e) {
			logger.error("Exception Occured while fetching CancelledOrderResponseBean List ", e);
		}
		return beanList;
	}

	@Override
	public int getTotalRecords(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap) {
		return uniformOrderCancelledDataStatusDAO.getCancellOrderInformationCount(pageable, userProfileBean,
				requestMap);
	}

	@Override
	public UniformOrderCancelledDataStatus findByOrderId(String orderId) {
		return uniformOrderCancelledDataStatusRepository.findByOrderId(orderId);
	}
}
