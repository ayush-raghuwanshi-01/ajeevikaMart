package com.mapit.sup.mapitEkyc.ekyc;

public class Uses {

	private String pi; // personal identity, false: no, true: yes
	private String pa; // personal address, false: no, true: yes
	private String pfa; // personal full address, false: no, true: yes
	private String bio; // false: no, true: yes
	private String bt; // FMR|FIR|IIR
	private String pin; // false: no, true: yes
	private String otp; // false: no, true: yes

	public String getPi() {
		return pi;
	}

	public void setPi(String pi) {
		this.pi = pi;
	}

	public String getPa() {
		return pa;
	}

	public void setPa(String pa) {
		this.pa = pa;
	}

	public String getPfa() {
		return pfa;
	}

	public void setPfa(String pfa) {
		this.pfa = pfa;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public String getBt() {
		return bt;
	}

	public void setBt(String bt) {
		this.bt = bt;
	}

	public String getPin() {
		return pin;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}
}