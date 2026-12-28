package com.mapit.sup.srlmOnWheels.dto;

import java.util.List;
import java.util.Map;

public class DistrictServiceRequestListDto {


	    private boolean status;
	    private String message;

	    private Long iTotalRecords;
	    private Long iTotalDisplayRecords;

	    private List<Map<String, Object>> aaData;

	    public boolean isStatus() {
	        return status;
	    }

	    public void setStatus(boolean status) {
	        this.status = status;
	    }

	    public String getMessage() {
	        return message;
	    }

	    public void setMessage(String message) {
	        this.message = message;
	    }

	    public Long getiTotalRecords() {
	        return iTotalRecords;
	    }

	    public void setiTotalRecords(Long iTotalRecords) {
	        this.iTotalRecords = iTotalRecords;
	    }

	    public Long getiTotalDisplayRecords() {
	        return iTotalDisplayRecords;
	    }

	    public void setiTotalDisplayRecords(Long iTotalDisplayRecords) {
	        this.iTotalDisplayRecords = iTotalDisplayRecords;
	    }

	    public List<Map<String, Object>> getAaData() {
	        return aaData;
	    }

	    public void setAaData(List<Map<String, Object>> aaData) {
	        this.aaData = aaData;
	    }
}
	
