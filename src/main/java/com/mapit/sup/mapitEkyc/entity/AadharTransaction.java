package com.mapit.sup.mapitEkyc.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import org.springframework.data.annotation.CreatedDate;

@Entity
@Table(name = "tbl_aadhar_transaction")
public class AadharTransaction implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Long id;

	@Column(name = "disclaimer_text")
	private String disclaimerText;

	@Column(name = "transaction_id")
	private String transactionId;
	
	@Column(name = "transaction_id_local")
	private String transactionIdLocal;
	
	@Column(name = "response")
	private String response;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "error_code_srdh")
	private String errorCodeSrdh;
	
	@Column(name = "erroe_code_aua")
	private String erroeCodeAua;
	
	@Column(name = "uid_token")
	private String uidToken;
	
	@Column(name = "uid_refrence_no")
	private String uidTefrence_no;
	
	 @CreatedDate
	 @Temporal(TemporalType.TIMESTAMP)
	@Column(name = "curr_date")
	private Date currDate;
	

	public AadharTransaction() {
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getDisclaimerText() {
		return disclaimerText;
	}


	public void setDisclaimerText(String disclaimerText) {
		this.disclaimerText = disclaimerText;
	}


	public String getTransactionId() {
		return transactionId;
	}


	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}


	public String getTransactionIdLocal() {
		return transactionIdLocal;
	}


	public void setTransactionIdLocal(String transactionIdLocal) {
		this.transactionIdLocal = transactionIdLocal;
	}


	public String getResponse() {
		return response;
	}


	public void setResponse(String response) {
		this.response = response;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	


	public String getErrorCodeSrdh() {
		return errorCodeSrdh;
	}


	public void setErrorCodeSrdh(String errorCodeSrdh) {
		this.errorCodeSrdh = errorCodeSrdh;
	}


	public String getErroeCodeAua() {
		return erroeCodeAua;
	}


	public void setErroeCodeAua(String erroeCodeAua) {
		this.erroeCodeAua = erroeCodeAua;
	}


	public String getUidToken() {
		return uidToken;
	}


	public void setUidToken(String uidToken) {
		this.uidToken = uidToken;
	}


	public String getUidTefrence_no() {
		return uidTefrence_no;
	}


	public void setUidTefrence_no(String uidTefrence_no) {
		this.uidTefrence_no = uidTefrence_no;
	}


	public Date getCurrDate() {
		return currDate;
	}


	public void setCurrDate(Date currDate) {
		this.currDate = currDate;
	}

	

}
