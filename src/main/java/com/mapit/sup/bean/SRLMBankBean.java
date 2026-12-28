package com.mapit.sup.bean;

import java.util.List;

public class SRLMBankBean {
	List<SRLMBankDetailsBean> bankList;
	List<SRLMBankDetailsBean> branchList;
	public List<SRLMBankDetailsBean> getBankList() {
		return bankList;
	}
	public void setBankList(List<SRLMBankDetailsBean> bankList) {
		this.bankList = bankList;
	}
	public List<SRLMBankDetailsBean> getBranchList() {
		return branchList;
	}
	public void setBranchList(List<SRLMBankDetailsBean> branchList) {
		this.branchList = branchList;
	}
	

}
