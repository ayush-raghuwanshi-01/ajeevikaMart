package com.mapit.sup.mapitEkyc.ekyc;

import java.util.List;

public class Auth {

	private String uid;
	private String tid; // terminalid
	private String sa;
	private String domainId;
	private String lk;
	private String sKey;
	private byte[] encsalt;
	private byte[] enciv;
	private String usesBio; // false:no, true: yes
	private String isoImage;
	private List<BiometricData> bioCaptures;
	private String authType; // 1.BioMetric, 2.Demographic
	private String name;
	private String phone;
	private String email;
	private String gender;
	private String dobYear;
	private String dobDate;
	private String dobMonth;
	private String careOf;
	private String building;
	private String landmark;
	private String street;
	private String locality;
	private String vtc;
	private String district;
	private String state;
	private String pincode;
	private Uses uses;
	private Meta meta;
	private String consent;

	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public String getTid() {
		return tid;
	}

	public void setTid(String tid) {
		this.tid = tid;
	}

	public String getSa() {
		return sa;
	}

	public void setSa(String sa) {
		this.sa = sa;
	}

	public String getDomainId() {
		return domainId;
	}

	public void setDomainId(String domainId) {
		this.domainId = domainId;
	}

	public String getLk() {
		return lk;
	}

	public void setLk(String lk) {
		this.lk = lk;
	}

	public String getsKey() {
		return sKey;
	}

	public void setsKey(String sKey) {
		this.sKey = sKey;
	}

	public byte[] getEncsalt() {
		return encsalt;
	}

	public void setEncsalt(byte[] encsalt) {
		this.encsalt = encsalt;
	}

	public byte[] getEnciv() {
		return enciv;
	}

	public void setEnciv(byte[] enciv) {
		this.enciv = enciv;
	}

	public String getUsesBio() {
		return usesBio;
	}

	public void setUsesBio(String usesBio) {
		this.usesBio = usesBio;
	}

	public String getIsoImage() {
		return isoImage;
	}

	public void setIsoImage(String isoImage) {
		this.isoImage = isoImage;
	}

	public List<BiometricData> getBioCaptures() {
		return bioCaptures;
	}

	public void setBioCaptures(List<BiometricData> bioCaptures) {
		this.bioCaptures = bioCaptures;
	}

	public void addBioCaptures(BiometricData biometricData) {
		bioCaptures.add(biometricData);
	}

	public String getAuthType() {
		return authType;
	}

	public void setAuthType(String authType) {
		this.authType = authType;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDobYear() {
		return dobYear;
	}

	public void setDobYear(String dobYear) {
		this.dobYear = dobYear;
	}

	public String getDobDate() {
		return dobDate;
	}

	public void setDobDate(String dobDate) {
		this.dobDate = dobDate;
	}

	public String getDobMonth() {
		return dobMonth;
	}

	public void setDobMonth(String dobMonth) {
		this.dobMonth = dobMonth;
	}

	public String getCareOf() {
		return careOf;
	}

	public void setCareOf(String careOf) {
		this.careOf = careOf;
	}

	public String getBuilding() {
		return building;
	}

	public void setBuilding(String building) {
		this.building = building;
	}

	public String getLandmark() {
		return landmark;
	}

	public void setLandmark(String landmark) {
		this.landmark = landmark;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getLocality() {
		return locality;
	}

	public void setLocality(String locality) {
		this.locality = locality;
	}

	public String getVtc() {
		return vtc;
	}

	public void setVtc(String vtc) {
		this.vtc = vtc;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public Uses getUses() {
		return uses;
	}

	public void setUses(Uses uses) {
		this.uses = uses;
	}

	public Meta getMeta() {
		return meta;
	}

	public void setMeta(Meta meta) {
		this.meta = meta;
	}

	public String getConsent() {
		return consent;
	}

	public void setConsent(String consent) {
		this.consent = consent;
	}

}
