package com.mapit.sup.trade.enums;

public enum SmsEvent {
    LOGIN_OTP("Login_with_OTP"),
    OTP("OTP"),
    FORGOT_PASSWORD_OTP("Forgot_Password_OTP_send"),
    ORDER_PLACED("Order_Placed"),
    ORDER_CANCELLED("Order_Cancelled"),
    ORDER_ITEM_CANCELLED("Order_Item_Cancelled"),
    ORDER_DELIVERED("Order_Delivered"),
    PASSWORD_CHANGE_SUCCESSFUL("Password_Change_Successful"),
    RESET_PASSWORD_SUCCESSFUL("Reset_Password_Successfully"),
    CHANGE_PROFILE("Change_profile"),
    SHG_REGISTRATION_SUCCESSFUL("SHG_Registration_Successful"),
    SHG_REGISTRATION_APPROVED_LOGIN("SHG_Registration_Approved_and_Login_Credentials"),
    SHG_REGISTRATION_REJECTED("SHG_Registration_Rejected"),
    SHG_PRODUCT_PUBLISHED("SHG_Product_Published"),
    SHG_PRODUCT_ADDED("SHG_Product_Added_Successfully"),
    SHG_PRODUCT_MAPPING_REJECTED("SHG_Product_Mapping_Rejected"),
    USER_ONBOARDING("User_Onboarding"),
    USER_REGISTRATION_SUCCESSFUL("User_Registration_Successfull"),
    RETURN_REQUEST_PROCESSED("Return_Request_Processed"),
    PAYMENT_SUCCESSFUL("Payment_successful"),
    PAYMENT_FAILED("Payment_failed"),
    COD_CONFIRMATION("COD_confirmation");

    private final String dbValue;

    SmsEvent(String dbValue) {
        this.dbValue = dbValue;
    }

    public String dbValue() {
        return dbValue;
    }
}
