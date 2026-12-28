package com.mapit.sup.trade.bean;

public class Address {
	private AddressDetails present;
	private AddressDetails permanent;

	public AddressDetails getPresent() {
		return present;
	}

	public void setPresent(AddressDetails present) {
		this.present = present;
	}

	public AddressDetails getPermanent() {
		return permanent;
	}

	public void setPermanent(AddressDetails permanent) {
		this.permanent = permanent;
	}

}
