package com.mapit.sup.bean;
 
public class SchoolSessionMasterConfigBean {

	    private Long id;
	    
	    private String status;

	    private String name;

	    private Short enabled;
	    
	    private Long isDefaultSession;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Short getEnabled() {
			return enabled;
		}

		public void setEnabled(Short enabled) {
			this.enabled = enabled;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public Long getIsDefaultSession() {
			return isDefaultSession;
		}

		public void setIsDefaultSession(Long isDefaultSession) {
			this.isDefaultSession = isDefaultSession;
		}
		

}
