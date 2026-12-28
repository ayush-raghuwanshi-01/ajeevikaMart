package com.mapit.sup.trade.serviceimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.json.Unitjson;
import com.mapit.sup.trade.bean.UnitBean;
import com.mapit.sup.trade.entity.Unit;
import com.mapit.sup.trade.repository.UnitRepository;
import com.mapit.sup.trade.service.MasterService;

@Service
public class MasterServiceImpl implements MasterService {
	public static final Logger logger = LoggerFactory.getLogger(MasterServiceImpl.class);
	@Autowired
	UnitRepository unitRepository;

	@Override
	public ResponseObject addUnit(UnitBean bean) throws Exception {
		ResponseObject responseObject = null;
		try {
			if (bean != null) {
				responseObject = new ResponseObject();
				Unit et = new Unit();
				et.setName(bean.getName());
				et.setValue(bean.getValue());
				et.setStatus(bean.getStatus());

				Unit entity = unitRepository.save(et);
				if (entity != null) {
					responseObject.setId(entity.getId());
				}
			}
			return responseObject;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			throw new Exception(Constants.ERROR_SAVING_DATA);
		}

	}

	@Override
	public ResponseObject editUnit(UnitBean bean) throws Exception {
		ResponseObject response = new ResponseObject();
		try {
			Unit editEntity = new Unit();
			editEntity.setName(bean.getName());
			editEntity.setValue(bean.getValue());
			editEntity.setStatus(bean.getStatus());
			editEntity.setId(bean.getId());
			if (editEntity.getId() != null) {
				Optional<Unit> o = unitRepository.findById(bean.getId());
				if(o.isPresent()) {
					Unit entity = o.get();
					entity.setName(bean.getName());
					entity.setValue(bean.getValue());
					entity.setStatus(bean.getStatus());
					Unit et = unitRepository.save(entity);
					if (et != null) {
						response.setId(et.getId());
					}
				}
				
			}
			return response;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			throw new Exception(Constants.ERROR_SAVING_DATA);
		}
	}

	@Override
	public UnitBean getUnitByById(Integer unitId) {
		UnitBean bean = new UnitBean();
		Optional<Unit> o = unitRepository.findById(unitId.longValue());
		if(o.isPresent()) {
			Unit entity = o.get();
			bean.setName(entity.getName());
			bean.setValue(entity.getValue());
			bean.setStatus(entity.getStatus());
			bean.setId(entity.getId());
		}
		return bean;
	}

	@Override
	public Unitjson getUnitList(Pageable pageable) {
		// TODO Auto-generated method stub
		Unitjson unitJson = new Unitjson();
		try {
			long countRows = 0;
			// int
			// maxLimit=(pageable.getPageSize()*pageable.getPageNumber())==0?pageable.getPageSize():(pageable.getPageSize()*pageable.getPageNumber());
			Page<Unit> entity = null;
			entity = unitRepository.findAll(pageable);

			if (entity != null) {
				List<Unit> entityList = entity.getContent();
				List<UnitBean> beanList = new ArrayList<>();
				countRows = entity.getTotalElements();
				if (entityList != null) {
					int index = pageable.getPageNumber() * pageable.getPageSize();
					for (Unit ia : entityList) {
						UnitBean bean = new UnitBean();
						bean.setIndex(++index);
						bean.setName(ia.getName());
						bean.setValue(ia.getValue());
						bean.setStatus(ia.getStatus());
						bean.setId(ia.getId());
						beanList.add(bean);
					}
					unitJson.setiTotalDisplayRecords(entity.getTotalElements());
					unitJson.setiTotalRecords(entity.getTotalElements());
					unitJson.setAaData(beanList);
				}
			}

		} catch (Exception e) {
			logger.error("Error while Indent Action Records ", e);
		}

		return unitJson;
	}

}
