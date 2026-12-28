package com.mapit.sup.trade.json;

import java.util.List;


import com.mapit.sup.trade.dto.ProductCatlogReportDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductCatlogReportJson {
	
	
	    private int iTotalRecords;
	    private int iTotalDisplayRecords;
	    private List<ProductCatlogReportDTO> aaData;

	   

}
