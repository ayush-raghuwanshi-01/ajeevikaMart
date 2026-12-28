package com.mapit.sup.trade.enums;

public enum WhatsappEvent {
    LOGIN_OTP("Login_OTP"),
    ORDER_PLACED("Order_Placed"),
    ORDER_CANCELLED("Order_Cancelled"),
	ORDER_RETURNED("Order_Returned"),
	SHG_REGISTRATION_SUCCESSFUL("SHG_Registration_Successful"),
	PASSWORD_CHANGE_SUCCESSFUL("Password_Change_successful"),
	SHG_PRODUCT_PUBLISHED("SHG_Product_Published"),
	Order_Delivered("Order_Delivered"),
	//CUSTOMER_REGISTRATION_COMPLETE("Customer_Registration_Complete"),
	Change_Profile("Change_profile");
    private final String dbValue;

    WhatsappEvent(String dbValue) {
        this.dbValue = dbValue;
    }

    public String dbValue() {
        return dbValue;
    }
}
