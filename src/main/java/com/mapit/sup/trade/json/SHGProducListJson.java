package com.mapit.sup.trade.json;

import java.util.List;

import com.mapit.sup.trade.bean.CategoryWiseProductBean;


public class SHGProducListJson {
	
	long minLimit;

    long maxLimit;
    
    long totalRecords;
    
    List<CategoryWiseProductBean> aaData;

	public long getMinLimit() {
		return minLimit;
	}

	public void setMinLimit(long minLimit) {
		this.minLimit = minLimit;
	}

	public long getMaxLimit() {
		return maxLimit;
	}

	public void setMaxLimit(long maxLimit) {
		this.maxLimit = maxLimit;
	}

	public List<CategoryWiseProductBean> getAaData() {
		return aaData;
	}

	public void setAaData(List<CategoryWiseProductBean> aaData) {
		this.aaData = aaData;
	}

	public long getTotalRecords() {
		return totalRecords;
	}

	public void setTotalRecords(long totalRecords) {
		this.totalRecords = totalRecords;
	}


}
