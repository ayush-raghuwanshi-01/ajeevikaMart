package com.mapit.sup.mapitEkyc.bean;

public class AuthenticationBean {
	

		private String aadhaarNumber;
		private String otp;
		private String txn;
		private String username;
		private String shgCode;
		private String mobileNo;
		private String orderId;

		public String getAadhaarNumber() {
			return aadhaarNumber;
		}

		public void setAadhaarNumber(String aadhaarNumber) {
			this.aadhaarNumber = aadhaarNumber;
		}

		public String getOtp() {
			return otp;
		}

		public void setOtp(String otp) {
			this.otp = otp;
		}

		public String getTxn() {
			return txn;
		}

		public void setTxn(String txn) {
			this.txn = txn;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getShgCode() {
			return shgCode;
		}

		public void setShgCode(String shgCode) {
			this.shgCode = shgCode;
		}

		public String getMobileNo() {
			return mobileNo;
		}

		public void setMobileNo(String mobileNo) {
			this.mobileNo = mobileNo;
		}

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }


		
	}