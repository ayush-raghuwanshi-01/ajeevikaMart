package com.mapit.sup.trade.service;

import java.io.IOException;
import java.util.List;

import com.mapit.sup.trade.dto.OdopDTO;

public interface OdopService {
	
	   public List<OdopDTO> getAllOdop();
	   public OdopDTO getByDistrict(String district);

	   public void updateOdop(Long id, OdopDTO dto) throws IOException;
}
