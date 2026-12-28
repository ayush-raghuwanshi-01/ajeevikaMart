package com.mapit.sup.dao;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.CancelledOrderResponseBean;
import com.mapit.sup.bean.ProfileBean;

public interface UniformOrderCancelledDataStatusDAO {
	public int  getCancellOrderInformationCount(Pageable pageable, ProfileBean userProfileBean,
		 Map<String, String> requestMap);

	public List<CancelledOrderResponseBean> getCancellOrderInformation(Pageable pageable,
			ProfileBean userProfileBean,   Map<String, String> requestMap);
}
