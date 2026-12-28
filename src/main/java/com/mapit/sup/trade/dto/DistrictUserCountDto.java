package com.mapit.sup.trade.dto;

public class DistrictUserCountDto {
	private String district;
	private Long totalUsers;

	public DistrictUserCountDto(String district, Long totalUsers) {
		this.district = district;
		this.totalUsers = totalUsers;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public Long getTotalUsers() {
		return totalUsers;
	}

	public void setTotalUsers(Long totalUsers) {
		this.totalUsers = totalUsers;
	}

}