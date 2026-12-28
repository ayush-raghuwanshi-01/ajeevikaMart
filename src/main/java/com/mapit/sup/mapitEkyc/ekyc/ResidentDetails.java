package com.mapit.sup.mapitEkyc.ekyc;

public class ResidentDetails {
	private String aadhaarId;
	private String pincode;
	private String PO;
	private String state;
	private String subdistrict;
	private String district;
	private String vtc;
	private String locality;
	private String landmark;
	private String street;
	private String building;
	private String mobile;
	private String guardianRelationType;
	private String guardianName;
	private String gender;
	private String dob;
	private String resName;
	private String emailId;
	private String residentPhoto;
//New Token
	private String uidToken;

	public ResidentDetails() {
		this.pincode = "";
		this.PO = "";
		this.state = "";
		this.subdistrict = "";
		this.district = "";
		this.vtc = "";
		this.locality = "";
		this.landmark = "";
		this.street = "";
		this.building = "";
		this.mobile = "";
		this.guardianRelationType = "";
		this.guardianName = "";
		this.gender = "";
		this.dob = "";
		this.resName = "";
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode == null ? "" : pincode;
	}

	public String getPO() {
		return PO;
	}

	public void setPO(String pO) {
		PO = pO == null ? "" : pO;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state == null ? "" : state;
	}

	public String getSubdistrict() {
		return subdistrict;
	}

	public void setSubdistrict(String subdistrict) {
		this.subdistrict = subdistrict == null ? "" : subdistrict;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district == null ? "" : district;
	}

	public String getVtc() {
		return vtc;
	}

	public void setVtc(String vtc) {
		this.vtc = vtc == null ? "" : vtc;
	}

	public String getLocality() {
		return locality;
	}

	public void setLocality(String locality) {
		this.locality = locality == null ? "" : locality;
	}

	public String getLandmark() {
		return landmark;
	}

	public void setLandmark(String landmark) {
		this.landmark = landmark == null ? "" : landmark;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street == null ? "" : street;
	}

	public String getBuilding() {
		return building;
	}

	public void setBuilding(String building) {
		this.building = building == null ? "" : building;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile == null ? "" : mobile;
	}

	public String getGuardianRelationType() {
		return guardianRelationType;
	}

	public void setGuardianRelationType(String guardianRelationType) {
		this.guardianRelationType = guardianRelationType == null ? ""
				: guardianRelationType;
	}

	public String getGuardianName() {
		return guardianName;
	}

	public void setGuardianName(String guardianName) {
		this.guardianName = guardianName == null ? "" : guardianName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender == null ? "" : gender;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob == null ? "" : dob;
	}

	public String getResName() {
		return resName;
	}

	public void setResName(String resName) {
		this.resName = resName == null ? "" : resName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	/**
	 * @return the aadhaarId
	 */
	public String getAadhaarId() {
		return aadhaarId;
	}

	/**
	 * @param aadhaarId
	 *            the aadhaarId to set
	 */
	public void setAadhaarId(String aadhaarId) {
		this.aadhaarId = aadhaarId;
	}

	/**
	 * @return the residentPhoto
	 */
	public String getResidentPhoto() {
		return residentPhoto;
	}

	/**
	 * @param residentPhoto
	 *            the residentPhoto to set
	 */
	public void setResidentPhoto(String residentPhoto) {
		this.residentPhoto = residentPhoto;
	}

	public String getUidToken() {
		return uidToken;
	}

	public void setUidToken(String uidToken) {
		this.uidToken = uidToken;
	}
	
}