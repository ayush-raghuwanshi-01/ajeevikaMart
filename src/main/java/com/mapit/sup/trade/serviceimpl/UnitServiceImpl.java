package com.mapit.sup.trade.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.bean.UnitBean;
import com.mapit.sup.trade.entity.Unit;
import com.mapit.sup.trade.repository.UnitRepository;
import com.mapit.sup.trade.service.UnitService;

@Service
public class UnitServiceImpl implements UnitService {

	@Autowired
	UnitRepository unitRepository;

	@Override
	public List<UnitBean> getAllUnits() {
		List<Unit> entityList = unitRepository.findAll();
		List<UnitBean> beanList = new ArrayList<UnitBean>();
		if (entityList != null) {
			for (Unit entity : entityList) {
				if ("Active".equals(entity.getStatus())) {
					UnitBean bean = new UnitBean();
					bean.setId(entity.getId());
					bean.setName(entity.getName());
					beanList.add(bean);
				}
			}
		}
		return beanList;
	}

}
