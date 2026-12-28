package com.mapit.sup.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.CancelledOrderResponseBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.entity.UniformOrderCancelledDataStatus;

public interface UniformOrderCancelledDataStatusService {
	public List<CancelledOrderResponseBean> getCancellOrderInformation(Pageable pageable,
			ProfileBean userProfileBean, Map<String, String> requestMap);

	public int  getTotalRecords(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);

	public UniformOrderCancelledDataStatus findByOrderId(String orderId);
}
