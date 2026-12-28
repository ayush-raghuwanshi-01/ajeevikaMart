package com.mapit.sup.trade.dto;

public class ShgActivityReport {
	private Long totalOnboardedShgs;
    private Long activeShgs;
    private Long inactiveShgs;

    // Constructor to map the result array from the repository
    public ShgActivityReport(Long[] counts) {
        if (counts != null && counts.length >= 3) {
            this.totalOnboardedShgs = counts[0];
            this.activeShgs = counts[1];
            this.inactiveShgs = counts[2];
        }
    }

    // Getters and Setters (Omitted for brevity, but should be included)
    public Long getTotalOnboardedShgs() {
        return totalOnboardedShgs;
    }

    public void setTotalOnboardedShgs(Long totalOnboardedShgs) {
        this.totalOnboardedShgs = totalOnboardedShgs;
    }

    public Long getActiveShgs() {
        return activeShgs;
    }

    public void setActiveShgs(Long activeShgs) {
        this.activeShgs = activeShgs;
    }

    public Long getInactiveShgs() {
        return inactiveShgs;
    }

    public void setInactiveShgs(Long inactiveShgs) {
        this.inactiveShgs = inactiveShgs;
    }

	@Override
	public String toString() {
		return "ShgActivityReport [totalOnboardedShgs=" + totalOnboardedShgs + ", activeShgs=" + activeShgs
				+ ", inactiveShgs=" + inactiveShgs + "]";
	}
    
    
}
