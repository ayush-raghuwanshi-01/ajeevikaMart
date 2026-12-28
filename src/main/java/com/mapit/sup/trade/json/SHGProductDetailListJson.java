package com.mapit.sup.trade.json;

import java.util.List;

import com.mapit.sup.trade.dto.SHGProductDetailDTO;

public class SHGProductDetailListJson {
	  private int minLimit;
	    private int maxLimit;
	    private int totalRecords;
	    private List<SHGProductDetailDTO> aaData;

	    public int getMinLimit() { return minLimit; }
	    public void setMinLimit(int minLimit) { this.minLimit = minLimit; }
	    public int getMaxLimit() { return maxLimit; }
	    public void setMaxLimit(int maxLimit) { this.maxLimit = maxLimit; }
	    public int getTotalRecords() { return totalRecords; }
	    public void setTotalRecords(int totalRecords) { this.totalRecords = totalRecords; }
	    public List<SHGProductDetailDTO> getAaData() { return aaData; }
	    public void setAaData(List<SHGProductDetailDTO> aaData) { this.aaData = aaData; }
}
