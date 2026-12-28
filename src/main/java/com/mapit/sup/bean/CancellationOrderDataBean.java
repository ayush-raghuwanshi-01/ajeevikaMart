package com.mapit.sup.bean;

import java.util.HashMap;
import java.util.Map;

public class CancellationOrderDataBean {
	private Map<Long, String> schCodeAndOrderId = new HashMap<>();

	public Map<Long, String> getSchCodeAndOrderId() {
		return schCodeAndOrderId;
	}

	public void setSchCodeAndOrderId(Map<Long, String> schCodeAndOrderId) {
		this.schCodeAndOrderId = schCodeAndOrderId;
	}

}
