package com.mapit.sup.trade.dto;

public class DistrictActiveUserStats {
	private final String districtName;
    private final Long districtActiveUsers; // active_users_count
    private final Long grandTotalActiveUsers; // grand_total_active_users
    private final Double contributionPercentage; // contribution_percentage

    public DistrictActiveUserStats(String districtName, Long districtActiveUsers, Long grandTotalActiveUsers, Double contributionPercentage) {
        this.districtName = districtName;
        this.districtActiveUsers = districtActiveUsers;
        this.grandTotalActiveUsers = grandTotalActiveUsers;
        this.contributionPercentage = contributionPercentage;
    }
    
    // Getters 
    public String getDistrictName() { return districtName; }
    public Long getDistrictActiveUsers() { return districtActiveUsers; }
    public Long getGrandTotalActiveUsers() { return grandTotalActiveUsers; }
    public Double getContributionPercentage() { return contributionPercentage; }
}