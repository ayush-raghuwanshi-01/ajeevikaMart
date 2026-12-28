package com.mapit.sup.srlmOnWheels.dto;



public class ApprovalRequestDto {
	
	    private Long id;
	    private String decision; // APPROVE / REJECT
	    private String remark;
		
	    public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getDecision() {
			return decision;
		}
		public void setDecision(String decision) {
			this.decision = decision;
		}
		public String getRemark() {
			return remark;
		}
		public void setRemark(String remark) {
			this.remark = remark;
		}
	
	    
	    
}

