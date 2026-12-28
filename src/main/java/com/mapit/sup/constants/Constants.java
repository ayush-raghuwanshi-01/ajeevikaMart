package com.mapit.sup.constants;

import java.math.BigDecimal;
import java.util.Date;

public interface Constants {

	public String LOCALE_EN = "en";

	public String LOCALE_HI = "hi";

	public static final String UTF_8 = "utf-8";

	public static final String MAIL_SMTP_HOST = "mail.smtp.host";

	public static final String MAIL_SMTP_PORT = "mail.smtp.port";

	public static final String NOTIFICATION_FILE = "notification";
	
	public static final String NOTIFICATION_NGO = "notification.ngo";

	public static final String CAPTCHA_LOGIN = "CAPTCHA_LOGIN";

	public static final String CAPTCHA_RESET = "CAPTCHA_RESET";

	public static final String CAPTCHA_SIGNUP = "CAPTCHA_SIGNUP";

	/** Shared OTP TTL for 2FA, SHG registration, legacy customer/department, login-with-OTP, forgot password */
	public static final int OTP_EXPIRY_MINUTES = 10;

	public static final String ROLE_ADMIN = "ROLE_ADMIN";

	public static final String ROLE_DEPARTMENT = "ROLE_DEPARTMENT";
	
	public static final String ROLE_WAREHOUSE = "ROLE_WAREHOUSE";
	
	public static final String ROLE_RURALMART = "ROLE_RURALMART";
	
	public static final String ROLE_SHG = "ROLE_SHG";

	public static final String ROLE_CUSTOMER = "ROLE_CUSTOMER";

    public static final String ROLE_SERVICE_PROVIDER = "ROLE_SERVICE_PROVIDER";

	public static final String SELLER = "Seller";

	public static final String BUYER = "Buyer";

	public static final String ERROR_FETCHING_DATA = "Some error occured while fetching the data";

	public static final String ERROR_SAVING_DATA = "Some error occured while saving the data";

	public static final String ERROR_DELETING_DATA = "Some error occured while deleting the data";

	public static final String DEFAULT_ERROR_RESPONSE = "There is some problem while processing your request, Please try again later.";
	
	public static final String ORDER_ERROR_RESPONSE = "Order with given order id is not found.";
	
	public static final String DUPLICATE_ENTRY = "Duplicate entry - ";

	public static final String STATUS_ACTIVE = "Active";
	public static final String YES = "Yse";
	public static final String NO = "No";

	public static final String STATUS_INACTIVE = "InActive";

	public static final String STATUS_DELETED = "Deleted";

	public static final String STATUS_PENDING = "Pending";

	public static final String STATUS_RECONCILED = "Reconciled";

	public static final String STATUS_APPROVED = "Approved";

	public static final String STATUS_BLACKLISTED = "Blacklisted";

	public static final String STATUS_REJECTED = "Rejected";

	public static final String STATUS_TRANSFERRED = "Transferred";
	
	public static final String DEPARTMENT_HIERARCHY_TYPE_BLOCK = "BLOCK";
	
	public static final String DEPARTMENT_HIERARCHY_TYPE_ULB = "ULB";
	
	public static final Long DEMOGRAPHY_TYPEID_STATE = 1L;
	/** Madhya Pradesh state row in demography (demographytypeid=1) */
	public static final Long MADHYA_PRADESH_STATE_DEMOGRAPHY_ID = 15L;
	public static final Long DEMOGRAPHY_TYPEID_DIVISION = 2L;
	public static final Long DEMOGRAPHY_TYPEID_DISTRICT = 3L;
	public static final Long DEMOGRAPHY_TYPEID_ACPC = 4L;
	public static final Long DEMOGRAPHY_TYPEID_ASSEMBLY = 5L;
	public static final Long DEMOGRAPHY_TYPEID_BLOCK = 6L;
	public static final Long DEMOGRAPHY_TYPEID_LOCALBODY = 7L;
	public static final Long DEMOGRAPHY_TYPEID_WARD = 8L;
	public static final Long DEMOGRAPHY_TYPEID_PANCHAYAT = 9L;
	public static final Long DEMOGRAPHY_TYPEID_VILLAGE = 10L;
	public static final Long DEMOGRAPHY_TYPEID_SUBDIVISION = 11L;
	public static final Long DEMOGRAPHY_TYPEID_TEHSIL = 12L;
	public static final Long DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK = 13L;
	
	public static final String DEPARTMENT_CODE_SRLM = "SRLM";
	public static final String DEPARTMENT_CODE_SULM = "SULM";
	public static final String DEPARTMENT_CODE_WCD = "WCD";
	public static final String DEPARTMENT_CODE_SED = "SED";
	public static final String uniform_helplineno="0755 2700800" ;
	

	String DATE_FORMAT = "dd/MM/yyyy";
	
	String DATE_FORMAT_SQL = "yyyy-MM-dd";
	
	String MYSQL_DATE_FORMAT = "YYYY-MM-DD HH:mm";

	String DATE_FORMAT_dd_MMM_yyyy = "dd-MMM-yyyy";

	String DATE_FORMAT_MMM_yyyy = "MMM-yyyy";
	
	String DATE_FORMAT_ddMMyyyy = "ddMMyyyy";

	String PENDING = "Pending";

	String COMPLETED = "Completed";

	String MONTH[] = { "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec" };

	String VERIFY_EMAIL_SERVICE_NAME = "verifyEmail";

	String DATE_HOUR_FORMAT = "dd/MM/yyyy HH:mm";
	
	public static final String DATE_FORMAT_UNIVERSAL = "dd-MMM-yyyy";
		
	public static final String SUCCESS = "SUCCESS";

	public String STATUS_PENDING_ACTIVATION = null;

	public String STATUS_PENDING_VERIFICATION = null;


	public static final String DISCLAIMER_TEXT = "मैं उद्योग नीति एवं निवेश प्रोत्साहन विभाग मध्य प्रदेश शासन को मेरे आधार से संबंध‍ित जानकारी MPSEDC AUA के माध्‍यम से प्राप्‍त करने एवं साझा क‍िए जाने की सहमत‍ि प्रदान करती हूँ। मुझे प्राप्‍त जानकारी अनुसार इसका उपयोग जीवन शक्ति योजना के अंतर्गत पंजीकरण एवं सम्बंधित डाटा हेतु ई-केवायसी (e-KYC) आधार‍ित सत्‍यापन करने के ल‍िए क‍िया जावेगा।";
	
	public static final String tbl_user_department = "tbl_department_user";
	public static final String tbl_school_master = "tbl_school_master";
	public static final String tbl_school_class_details ="tbl_school_class_details";
	public static final String tbl_users = "users";
	public static final String mst_office = "mst_office" ;
	public static final String demography = "demography" ;
	public static final String tbl_demography_department_hierarchy = "demography_department_hierarchy" ;
	/* public static final String tbl_sulm_shg_master = "sulm_shg_master" ; */
	public static final String tbl_srlm_shg_master = "srlm_shg_master" ;
	public static final String tbl_fpo_master = "fpo_master" ;
	public static final String tbl_pg_master= "pg_master" ;
	/*
	 * public static final String tbl_wcd_shg_master= "wcd_shg_master" ; public
	 * static final String tbl_school_uniform_order= "tbl_school_uniform_order" ;
	 * public static final String tbl_upload_pdf_advance_payment_flag=
	 * "tbl_upload_pdf_advance_payment_flag" ; public static final String
	 * tbl_school_uniform_order_draft= "tbl_school_uniform_order_draft" ; public
	 * static final String tbl_school_uniform_order_size=
	 * "tbl_school_order_size_details" ;
	 */
	/*
	 * public static final String tbl_school_uniform_order_size_draft=
	 * "tbl_school_order_size_details_draft" ;
	 */
	/*
	 * public static final String tbl_school_uniform_order_class=
	 * "tbl_school_order_class_details" ; public static final String
	 * tbl_school_uniform_order_class_draft= "tbl_school_order_class_details_draft"
	 * ;
	 */
//	public static final String mst_order_status= "mst_order_status" ;
//	public static final String mst_uniform_color= "mst_uniform_color" ;
//	public static final String school_uniform_color= "school_uniform_color" ;
	/* public static final String mst_file_status= "mst_file_status" ; */
	public String report_table = "report_general_counts" ;
	/* public String tbl_sbi_file_master = "sbi_file_master"; */
	/* public String tbl_initiate_draft_order_file = "initiate_draft_order_file"; */
	/* public String tbl_sbi_file_detail = "sbi_file_details"; */
	/*
	 * public static final String tbl_order_configuration =
	 * "tbl_order_configuration";
	 	public static final String sbi_ack_status_master = "sbi_ack_status_master"; */
	public static final String debit_status_master = "debit_status_master";
	/*
	 * public static final String mst_intermediate_payment_status=
	 * "mst_intermediate_payment_status" ;
	 */
	/*
	 * public static final String tbl_school_session_detail_config =
	 * "tbl_school_session_detail_config" ;
	 */
	/***********************Column Names ********************************/
	public static final String COLUMN_NAME_FILE_NAME= "file_name" ;


	
	// Uniform Size Master
	/* public static final String mst_uniform_size = "mst_uniform_size"; */
	public static final Short ENABLED = (short) 1;
    public static final Short DISABLED = (short) 0;
    public static final String DISPLAY_CLASS = "CLASS - ";
    
    // Storing Logged in user Session Variables
    
    public static final String LOGGED_IN_USER_DETAILS = "LoggedInUserDetails";
    
    // Uniform Order Details Constants
    

    
    public static final String VOID = null;
    public static final String EMPTY_STRING = "";
    public static final String SCHOOL_TYPE_URBAN = "U";
    public static final String SCHOOL_TYPE_RURAL = "R";
    
    public static final String ZERO = "0";
    
    public static final Long RURAL = Long.valueOf(ZERO);
    
    public static final Long LONG_ZERO = Long.valueOf(ZERO);
    public static final Long LONG_ONE = Long.valueOf(1);

    public static final Long URBAN = Long.valueOf("1");
    public String TOKEN_ID = "shgJivika876FGtT657swe34";
    
    public static final Boolean TRUE = true;
    
    public static final Boolean FALSE = false;  
    
    public static final String Y= "Y"; 
    
    public static final String N = "N";
    
    public String HYPHEN = "-";

	public static final String CREDIT_STATUS_CODE_SUCCESS = "S00";
    
	/****** SBI PAYMENT CONSTANTS STARTS ******/
    //DEBIT HEADER ATTRIBUTES
    public static final String STATE_GOVT_PAYMENTS= "STATE_GOVT_PAYMENTS"; 
    public static final String DEBIT_ACCOUNT= "DEBIT_ACCOUNT"; 
    public static final String ACCOUNT_DEBIT= "ACCOUNT_DEBIT"; 
    public static final String BANK_NAME= "BANK_NAME"; 
    public static final String CREDIT_COUNT= "CREDIT_COUNT"; 
    public static final String DEBIT_AMOUNT= "DEBIT_AMOUNT"; 
    public static final String DEBIT_NARRATION= "DEBIT_NARRATION"; 
    public static final String DEBIT_REFERENCE= "DEBIT_REFERENCE"; 
    public static final String DISTRICT= "DISTRICT"; 
    public static final String EMAIL= "EMAIL"; 
    public static final String IFSC_CODE_DEBIT= "IFSC_CODE_DEBIT"; 
    public static final String STATE= "STATE";
    public static final String TRAN_DATE= "TRAN_DATE"; 
    
    //CREDIT HEADER ATTRIBUTES
    public static final String CREDITACCOUNTS= "CREDITACCOUNTS"; 
    public static final String CREDIT_ACCOUNT= "CREDIT_ACCOUNT";
    public static final String ACCOUNT_CREDIT= "ACCOUNT_CREDIT"; 
    public static final String ADDRESS= "ADDRESS"; 
    public static final String CREDIT_AMOUNT= "CREDIT_AMOUNT"; 
    public static final String CREDIT_REFERENCE= "CREDIT_REFERENCE"; 
    public static final String IFSC_CODE_CREDIT= "IFSC_CODE_CREDIT"; 
    public static final String NAME= "NAME"; 
    public static final String NARRATION= "NARRATION"; 
    public static final String NPCI_USER_ID= "NPCI_USER_ID"; 
    public static final String NPCI_USER_NAME= "NPCI_USER_NAME"; 
    public static final String PAYMENT_MODE= "PAYMENT_MODE"; 
    public static final String SCHEME_CODE= "SCHEME_CODE";
    
    //DEFAULT HEADER VALUES
    public static final String BANK_NAME_SBI= "State Bank Of India"; 
    public static final String DBT= "DBT"; 
    public static final String STATE_CODE= "MP";
    public static final String DISTRICT_CODE= "012";
    public static final String DEBIT_IFSC_CODE= "SBIN0001056";
    public static final String DEBIT_ACCOUNT_NO= "36907290422";
    public static final String PAYMENT_MODE_ACCOUNT= "A"; 
    public static final String S= "S";
    public static final String P= "P";
    public static final String E= "E";
    public static final String NPCI_USER_ID_VALUE= "0021639"; 
    public static final String NPCI_USER_NAME_VALUE= "RAJYA SHIKSHA KENDRA"; 
    public static final String SCHEME_CODE_VALUE= "School Uniform Distribution";
    
    public static final String FILE_EXTENSION_XML= ".xml";
    public static final String FILE_EXTENSION_PDF= ".pdf";
    public static final String FILE_EXTENSION_CSV= ".csv";    
    public static final String SLASH2 = "\\";
    public static final String SLASH = "/";
    
    public static final String XML_TAG_START = "<";
    public static final String XML_TAG_END_LIMITER = "</";
    public static final String XML_TAG_END = ">";
    public static final String X509CERTIFICATE = "X509Certificate";
    
    public static final String RELEASE_PAYMENT_TYPE_INITIAL = "Advance";
    public static final String RELEASE_PAYMENT_TYPE_FINAL = "Final";
    public static final String RELEASE_PAYMENT_TYPE_INTERMEDIATE = "Intermediate";
    
    public static final Long DRAFT_ORDER_STATUS_PENDING = Long.valueOf("1");
    public static final Long DRAFT_ORDER_STATUS_INITIATE = Long.valueOf("2");
    public static final Long DRAFT_ORDER_STATUS_PARTIAL_APPROVED = Long.valueOf("3");
    public static final Long DRAFT_ORDER_STATUS_APPROVED = Long.valueOf("4");
    public static final Long DRAFT_ORDER_STATUS_REJECTED = Long.valueOf("5");
    public static final String DRAFT_ORDER_STATUS_PENDING_STR = "Pending";
    public static final String DRAFT_ORDER_STATUS_INITIATE_STR = "Initiate";
    public static final String DRAFT_ORDER_STATUS_PARTIAL_APPROVED_STR = "Partial Approved";
    public static final String DRAFT_ORDER_STATUS_APPROVED_STR = "Approved";
    public static final String DRAFT_ORDER_STATUS_REJECTED_STR = "Rejected";
    
    public static final Long DRAFT_FILE_ORDER_STATUS_PENDING = Long.valueOf("1");
    public static final Long DRAFT_FILE_ORDER_STATUS_APPROVED = Long.valueOf("2");
    public static final Long DRAFT_FILE_ORDER_STATUS_REJECTED = Long.valueOf("3");
    public static final String DRAFT_FILE_ORDER_STATUS_PENDING_STR = "Pending";
    public static final String DRAFT_FILE_ORDER_STATUS_APPROVED_STR = "Approved";
    public static final String DRAFT_FILE_ORDER_STATUS_REJECTED_STR = "Rejected";
    
    public static final Long ORDER_STATUS_WORK_ORDER_PLACED = Long.valueOf("1");
    public static final Long ORDER_STATUS_PAYMENT_FILE_CREATED = Long.valueOf("2");  
    public static final Long ORDER_STATUS_PAYMENT_FILE_SIGNED = Long.valueOf("3"); 
    public static final Long ORDER_STATUS_INITIAL_PAYMENT_INITIATED = Long.valueOf("4"); 
    public static final Long ORDER_STATUS_INITIAL_PAYMENT_INPROCESS= Long.valueOf("5");
    public static final Long ORDER_STATUS_INITIAL_PAYMENT_FAILED= Long.valueOf("6");
    public static final Long ORDER_STATUS_INITIAL_PAYMENT_SUCCESS= Long.valueOf("7");
  
    
    public static final Long ORDER_STATUS_UNIFORM_DELIVERED= Long.valueOf("8");
    public static final Long ORDER_STATUS_FINAL_PAYMENT_FILE_CREATED= Long.valueOf("9");
    public static final Long ORDER_STATUS_FINAL_PAYMENT_FILE_DIGITALY_SIGNED= Long.valueOf("10");
    public static final Long ORDER_STATUS_FINAL_PAYMENT_INITIATED= Long.valueOf("11");
    public static final Long ORDER_STATUS_FINAL_PAYMENT_INPROCESS= Long.valueOf("12");

    public static final Long ORDER_STATUS_FINAL_PAYMENT_FAILED= Long.valueOf("13");
    public static final Long ORDER_STATUS_FINAL_PAYMENT_SUCCESS= Long.valueOf("14");
    public static final Long ORDER_STATUS_UNIFORM_DELIVERED_QTY_SHORT= Long.valueOf("15");
    public static final Long ORDER_STATUS_UNIFORM_DELIVERED_QTY_OK= Long.valueOf("16");
     
    public static final String COMMA= ",";
    // PAYMENT FILE STATUS
    public static final Long FILE_STATUS_PAYMENT_FILE_CREATED = Long.valueOf("1");
    public static final Long FILE_STATUS_PAYMENT_FILE_APPROVED = Long.valueOf("2");
    public static final Long FILE_STATUS_FILE_SENT_TO_BANK = Long.valueOf("3");
    public static final Long FILE_STATUS_RESPONSE_RECEIVED_FROM_BANK = Long.valueOf("4");
    
    //INTERMEDIATE PAYMENT STATUS
    public static final Long INTERMEDIATE_PAYMENT_NOT_INITIATED = Long.valueOf("1");
    public static final Long INTERMEDIATE_PAYMENT_INITIATED = Long.valueOf("2");
    public static final Long INTERMEDIATE_PAYMENT_INPROCESS = Long.valueOf("3");
    public static final Long INTERMEDIATE_PAYMENT_ACKNOWLEDGEMENT_SUCCESS= Long.valueOf("4");
    public static final Long INTERMEDIATE_PAYMENT_ACKNOWLEDGEMENT_FAILURE= Long.valueOf("5");
    public static final Long INTERMEDIATE_PAYMENT_SUCCESS = Long.valueOf("6");
    public static final Long INTERMEDIATE_PAYMENT_FAILED = Long.valueOf("7");

    
	public static final Long CERTIFICATE_CREATION_PENDING = Long.valueOf("1");
    public static final Long SIGN_FILE_STATUS_SENT_TO_BANK = Long.valueOf("2");
    public static final Long SIGN_FILE_STATUS_RESPONSE_OK  = Long.valueOf("3");
    public static final Long SIGN_FILE_STATUS_RESPONSE_FAIL  = Long.valueOf("4");
    
 // color Description 
    public static final String BOY_COLOR_DES_CODE1= "Shirt-Light Blue,Pant-Dark Blue,Tie-Dark Blue";
    public static final String Girl_COLOR_DES_CODE1= "Tunic-Light Blue,Leggings-Dark Blue,Jacket-Dark Blue";
    public static final String BOY_COLOR_DES_CODE2= "Shirt-Light Blue,Pant-Grey,Tie-Grey";
    public static final String Girl_COLOR_DES_CODE2= "Tunic-Light Blue,Leggings-Grey,Jacket- Grey";
    public static final String BOY_COLOR_DES_CODE3= "Shirt-Red Stripes,Pant-Grey,Tie-Grey";
    public static final String Girl_COLOR_DES_CODE3= "Tunic-Red Stripes,Leggings-Grey,Jacket-Grey"; 
    public static final String BOY_COLOR_DES_CODE4= "Shirt-Yellow,Pant-Blue,Tie-Blue";
    public static final String Girl_COLOR_DES_CODE4= "Tunic-Yellow,Leggings-Grey,Jacket-Blue";
    public static final String BOY_COLOR_DES_CODE5= "Shirt-Yellow,Pant-Grey,Tie-Grey";
    public static final String Girl_COLOR_DES_CODE5= "Tunic-Yellow,Leggings-Grey,Jacket-Grey";
    public static final String BOY_PRIMARY_COLOR_DES_CODE1= "Shirt-Light Blue,Pant-Blue,Tie-Blue";
    public static final String Girl_PRIMARY_COLOR_DES_CODE1= "Tunic-Blue,Leggings-Blue,Shirt-Light Blue";
    public static final String BOY_PRIMARY_COLOR_DES_CODE2= "Shirt-Light Blue,Pant-Grey,Tie-Blue";
    public static final String Girl_PRIMARY_COLOR_DES_CODE2= "Tunic-Grey,Leggings-Light Blue,Shirt-Light Blue";
    public static final String BOY_PRIMARY_COLOR_DES_CODE3= "Shirt-Red Stripes,Pant-Grey,Tie-Grey";
    public static final String Girl_PRIMARY_COLOR_DES_CODE3= "Tunic-Red Stripes,Leggings-Grey,Shirt-Light Blue";
    
    public static final String NAME_CODE1= "Light Blue/Blue";
    public static final String NAME_CODE2= "Light Blue/Grey";
    public static final String NAME_CODE3= "Red/Grey";
    public static final String NAME_CODE4= "Yellow/Blue";
    public static final String NAME_CODE5= "Yellow/Grey";
    
    /****** SBI PAYMENT CONSTANTS ENDS ******/
    
    public static final BigDecimal UNIFORM_UNIT_PRICE =  new BigDecimal(300);
    public static final BigDecimal MAXIMUN_ALLOWED_ORDER_AMOUNT_FOR_SHG =  new BigDecimal(150000);
    public static final BigDecimal MINIMUN_ALLOWED_ORDER_AMOUNT_FOR_SHG =  new BigDecimal(50000);
    public static final Long ACCOUNT_NO_MIN_LENGTH=Long.valueOf("8");
    public static final Long IFSC_NO_MIN_LENGTH=Long.valueOf("11");
    
    public static final int EQUAL    =  0;
	public static final int SMALLER  = -1;
	public static final int GREATER  =  1;
	
	public static final String ERROR_MSG_DELIVERY_QUANTITY_GREATER = "Delivered Quantity Cannot Be Greater than Total Ordered Quantity.";
	public static final String ERROR_MSG_REJECTED_QUANTITY_GREATER = "Rejected Quantity Cannot Be Greater than Total Ordered Quantity.";
	public static final String ERROR_MSG_TOTAL_RCV_QUANTITY_GREATER = "Sum Of Delivered Quantity and Rejected Quantity Cannot Be Greater than Total Ordered Quantity.";
	
	public static final Long PRIMARY_SCHOOL_TYPE = 2L;
	public static final Long MIDDLE_SCHOOL_TYPE = 3L;
	
	public static final String CLIENT_IP_ADDRESS_HEADER = "X-Forwarded-For";
	public static final String DELIVERY_TYPE_PARTIAL = "Partial";
	public static final String DELIVERY_TYPE_FINAL = "Final";
	
	public static final Long SUB_DEPARTMENT_ID_SRLM = 2L;
	public static final Long SUB_DEPARTMENT_ID_SULM = 3L;
	public static final Long SUB_DEPARTMENT_ID_WCD = 4L;
	
	public static final Long SCHOOL_DATA_FINALIZED = LONG_ONE;
	public static final Long SCHOOL_DATA_NOT_FINALIZED = LONG_ZERO;
	public static final Date TODAY = new Date();
	//////Trade Table//////
	public static final String trade_product_supplier_mapping = "trade_product_supplier_mapping" ;
	public static final String trade_requirement = "trade_requirement" ;
	public static final String srlm_shg_member_activity = "srlm_shg_member_activity" ;
	public static final String trade_customer = "tbl_customer" ;
	
	
	public static final String STATUS_PRODUCT_PENDING = "0" ;
	public static final String STATUS_PRODUCT_APPROVED = "1" ;
	public static final String STATUS_PRODUCT_PUBLISHED = "2" ;
	
	public static final String tbl_srlm_shg_member = "srlm_shg_member";
	public static final String tbl_shg_stitching_consent = "shg_stitching_consent" ;
	
	
	//PFMS Payment Configuration
	 public static final String PFMS= "PFMS"; 
	 public static final String BANK_NAME_PFMS= "PFMS"; 
	 public static final String DEBIT_IFSC_CODE_PFMS= "";
	 public static final String DEBIT_ACCOUNT_NO_PFMS= "";
	 public static final String PAYMENT_MODE_ACCOUNT_PFMS= "A"; 
	 public static final String SCHEME_CODE_VALUE_PFMS= "School Uniform Distribution";
	
}