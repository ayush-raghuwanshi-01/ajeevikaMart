package com.mapit.sup.mapitEkyc.ekyc;

public class BiometricData {
	private String position;
	private String type;
	private String biometricContent;

	public BiometricData(String position, String type, String biometricContent) {
		this.position = position;
		this.type = type;
		this.biometricContent = biometricContent;
	}

	public String getBiometricContent() {
		return biometricContent;
	}

	public String getPosition() {
		return position;
	}

	public String getType() {
		return type;
	}
}
