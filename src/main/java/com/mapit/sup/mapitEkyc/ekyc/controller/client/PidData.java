package com.mapit.sup.mapitEkyc.ekyc.controller.client;

public class PidData {
	private String hmac;
	private Resp resp;
	private DeviceInfo deviceInfo;
	private Data data;
	private Skey skey;

	public String getHmac() {
		return hmac;
	}

	public void setHmac(String hmac) {
		this.hmac = hmac;
	}

	public Resp getResp() {
		return resp;
	}

	public void setResp(Resp resp) {
		this.resp = resp;
	}

	public DeviceInfo getDeviceInfo() {
		return deviceInfo;
	}

	public void setDeviceInfo(DeviceInfo deviceInfo) {
		this.deviceInfo = deviceInfo;
	}

	public Data getData() {
		return data;
	}

	public void setData(Data data) {
		this.data = data;
	}

	public Skey getSkey() {
		return skey;
	}

	public void setSkey(Skey skey) {
		this.skey = skey;
	}

}
