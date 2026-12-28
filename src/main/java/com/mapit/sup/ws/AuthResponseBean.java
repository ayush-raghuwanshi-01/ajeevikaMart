package com.mapit.sup.ws;

public class AuthResponseBean {

	String userId;
    String statusCode;
    String statusDesc;
    String loggedInUserRole;
    String tokenId;
    String tokenGeneratedOn;
    
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getStatusDesc() {
		return statusDesc;
	}

	public void setStatusDesc(String statusDesc) {
		this.statusDesc = statusDesc;
	}

	public String getLoggedInUserRole() {
		return loggedInUserRole;
	}

	public void setLoggedInUserRole(String loggedInUserRole) {
		this.loggedInUserRole = loggedInUserRole;
	}

	public String getTokenId() {
		return tokenId;
	}

	public void setTokenId(String tokenId) {
		this.tokenId = tokenId;
	}

	public String getTokenGeneratedOn() {
		return tokenGeneratedOn;
	}

	public void setTokenGeneratedOn(String tokenGeneratedOn) {
		this.tokenGeneratedOn = tokenGeneratedOn;
	}

	@Override
	public String toString() {
		return "AuthResponseBean [userId=" + userId + ", statusCode=" + statusCode + ", statusDesc=" + statusDesc
				+ ", loggedInUserRole=" + loggedInUserRole + ", tokenId=" + tokenId + ", tokenGeneratedOn="
				+ tokenGeneratedOn + "]";
	}

}
