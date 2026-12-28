package com.mapit.sup.trade.dto;

public class ConversionDTO {
	private String statusName;
    private Long totalCount;

    public ConversionDTO(String statusName, Long totalCount) {
        this.statusName = statusName;
        this.totalCount = totalCount;
    }

	public String getStatusName() {
		return statusName;
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}

	public Long getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}
    
    
}
