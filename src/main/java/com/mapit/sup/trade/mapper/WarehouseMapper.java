package com.mapit.sup.trade.mapper;

import com.mapit.sup.trade.dto.WarehouseDTO;
import com.mapit.sup.trade.entity.Warehouse;

public class WarehouseMapper {
	public static WarehouseDTO toDTO(Warehouse e) {
		WarehouseDTO d = new WarehouseDTO();
		d.id = e.getId();
		d.code = e.getCode();
		d.name = e.getName();
		d.nameHindi = e.getOffice() != null ? e.getOffice().getOfficeNameHi() : null;
		d.address = e.getAddress();
		d.pincode = e.getPincode();
		d.city = e.getCity();
		d.contactPerson = e.getContactPerson();
		d.contactMobile = e.getContactMobile();
		d.stateDemographyId = e.getStateDemographyId();
		d.districtDemographyId = e.getDistrictDemographyId();
		d.blockDemographyId = e.getBlockDemographyId();
		d.localbodyDemographyId = e.getLocalbodyDemographyId();
		d.officeId = e.getOffice() != null ? e.getOffice().getOfficeId() : null;
		return d;
		}
}
