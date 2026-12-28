package com.mapit.sup.json;

import java.util.List;
import java.util.Map;

public class DashBoardDataJson {
	long iTotalRecords;

    long iTotalDisplayRecords;

    List<String> aaColumn;
    Map<String,String> aaDataTotal;
    Map<String,String> OrderSummery;
    Map<String,String> sulmDataTotal;
    Map<String,String> srlmDataTotal;
    Map<String,String> wcdDataTotal;
    Map<String,String> schoolDataTotal;
    
    Map<String,String> sulmOrderTotal;
    Map<String,String> srlmOrderTotal;
    Map<String,String> wcdOrderTotal;
    
     String sessionId;
    
     Map<String,String>  sulmOrderApprovedChild;
	 Map<String,String>  sulmAdvancePaymentApprovedChild;
	 Map<String,String>  sulmAdvancePaymentIssueChild;
	 Map<String,String>  sulmAdvancePaymentStatusChild;
	 
	 Map<String,String>  sulmIntermediatePaymentApprovedChild;
	 Map<String,String>  sulmIntermediatePaymentIssueChild;
	 Map<String,String>  sulmIntermediatePaymentStatusChild;
	 
	 Map<String,String>  sulmFinalPaymentApprovedChild;
	 Map<String,String>  sulmFinalPaymentIssueChild;
	 Map<String,String>  sulmFinalPaymentStatusChild;
	 
	 
	 Map<String,String>  srlmOrderApprovedChild;
	 Map<String,String>  srlmAdvancePaymentApprovedChild;
	 Map<String,String>  srlmAdvancePaymentIssueChild;
	 Map<String,String>  srlmAdvancePaymentStatusChild;
	 
	 Map<String,String>  srlmIntermediatePaymentApprovedChild;
	 Map<String,String>  srlmIntermediatePaymentIssueChild;
	 Map<String,String>  srlmIntermediatePaymentStatusChild;

	 Map<String,String>  srlmFinalPaymentApprovedChild;
	 Map<String,String>  srlmFinalPaymentIssueChild;
	 Map<String,String>  srlmFinalPaymentStatusChild;

	 
	 
	 Map<String,String>  wcdOrderApprovedChild;
	 Map<String,String>  wcdAdvancePaymentApprovedChild;
	 Map<String,String>  wcdAdvancePaymentIssueChild;
	 Map<String,String>  wcdAdvancePaymentStatusChild;

	 Map<String,String>  wcdIntermediatePaymentApprovedChild;
	 Map<String,String>  wcdIntermediatePaymentIssueChild;
	 Map<String,String>  wcdIntermediatePaymentStatusChild;

	 Map<String,String>  wcdFinalPaymentApprovedChild;
	 Map<String,String>  wcdFinalPaymentIssueChild;
	 Map<String,String>  wcdFinalPaymentStatusChild;

	 Map<String,String>  sulmDeliveryData;
	 Map<String,String>  srlmDeliveryData;
	 Map<String,String>  wcdDeliveryData;
	 
	 Map<String,String>  totalDeliveryData;
	 Map<String,String>  totalDeliveryDataAsPerShg;
	 Map<String,String>  sulmDeliveryDataAsPerShg;
	 Map<String,String>  srlmDeliveryDataAsPerShg;
	 Map<String,String>  wcdDeliveryDataAsPerShg;
	 
    List<Map<String,String>> aaData;

    public long getiTotalRecords() {
		return iTotalRecords;
	}

	public void setiTotalRecords(long iTotalRecords) {
		this.iTotalRecords = iTotalRecords;
	}

	public long getiTotalDisplayRecords() {
		return iTotalDisplayRecords;
	}

	public void setiTotalDisplayRecords(long iTotalDisplayRecords) {
		this.iTotalDisplayRecords = iTotalDisplayRecords;
	}

	public List<Map<String, String>> getAaData() {
		return aaData;
	}

	public void setAaData(List<Map<String, String>> aaData) {
		this.aaData = aaData;
	}

	public List<String> getAaColumn() {
		return aaColumn;
	}

	public void setAaColumn(List<String> aaColumn) {
		this.aaColumn = aaColumn;
	}

	public Map<String, String> getAaDataTotal() {
		return aaDataTotal;
	}

	public void setAaDataTotal(Map<String, String> aaDataTotal) {
		this.aaDataTotal = aaDataTotal;
	}

	public Map<String, String> getSulmDataTotal() {
		return sulmDataTotal;
	}

	public void setSulmDataTotal(Map<String, String> sulmDataTotal) {
		this.sulmDataTotal = sulmDataTotal;
	}

	public Map<String, String> getSrlmDataTotal() {
		return srlmDataTotal;
	}

	public void setSrlmDataTotal(Map<String, String> srlmDataTotal) {
		this.srlmDataTotal = srlmDataTotal;
	}

	public Map<String, String> getWcdDataTotal() {
		return wcdDataTotal;
	}

	public void setWcdDataTotal(Map<String, String> wcdDataTotal) {
		this.wcdDataTotal = wcdDataTotal;
	}

	public Map<String, String> getSchoolDataTotal() {
		return schoolDataTotal;
	}

	public void setSchoolDataTotal(Map<String, String> schoolDataTotal) {
		this.schoolDataTotal = schoolDataTotal;
	}

	public Map<String, String> getSulmOrderTotal() {
		return sulmOrderTotal;
	}

	public void setSulmOrderTotal(Map<String, String> sulmOrderTotal) {
		this.sulmOrderTotal = sulmOrderTotal;
	}

	public Map<String, String> getSrlmOrderTotal() {
		return srlmOrderTotal;
	}

	public void setSrlmOrderTotal(Map<String, String> srlmOrderTotal) {
		this.srlmOrderTotal = srlmOrderTotal;
	}

	public Map<String, String> getWcdOrderTotal() {
		return wcdOrderTotal;
	}

	public void setWcdOrderTotal(Map<String, String> wcdOrderTotal) {
		this.wcdOrderTotal = wcdOrderTotal;
	}

	public Map<String, String> getSulmOrderApprovedChild() {
		return sulmOrderApprovedChild;
	}

	public void setSulmOrderApprovedChild(Map<String, String> sulmOrderApprovedChild) {
		this.sulmOrderApprovedChild = sulmOrderApprovedChild;
	}

	public Map<String, String> getSulmAdvancePaymentApprovedChild() {
		return sulmAdvancePaymentApprovedChild;
	}

	public void setSulmAdvancePaymentApprovedChild(Map<String, String> sulmAdvancePaymentApprovedChild) {
		this.sulmAdvancePaymentApprovedChild = sulmAdvancePaymentApprovedChild;
	}

	public Map<String, String> getSulmAdvancePaymentIssueChild() {
		return sulmAdvancePaymentIssueChild;
	}

	public void setSulmAdvancePaymentIssueChild(Map<String, String> sulmAdvancePaymentIssueChild) {
		this.sulmAdvancePaymentIssueChild = sulmAdvancePaymentIssueChild;
	}

	public Map<String, String> getSulmAdvancePaymentStatusChild() {
		return sulmAdvancePaymentStatusChild;
	}

	public void setSulmAdvancePaymentStatusChild(Map<String, String> sulmAdvancePaymentStatusChild) {
		this.sulmAdvancePaymentStatusChild = sulmAdvancePaymentStatusChild;
	}

	public Map<String, String> getSulmIntermediatePaymentApprovedChild() {
		return sulmIntermediatePaymentApprovedChild;
	}

	public void setSulmIntermediatePaymentApprovedChild(Map<String, String> sulmIntermediatePaymentApprovedChild) {
		this.sulmIntermediatePaymentApprovedChild = sulmIntermediatePaymentApprovedChild;
	}

	public Map<String, String> getSulmIntermediatePaymentIssueChild() {
		return sulmIntermediatePaymentIssueChild;
	}

	public void setSulmIntermediatePaymentIssueChild(Map<String, String> sulmIntermediatePaymentIssueChild) {
		this.sulmIntermediatePaymentIssueChild = sulmIntermediatePaymentIssueChild;
	}

	public Map<String, String> getSulmIntermediatePaymentStatusChild() {
		return sulmIntermediatePaymentStatusChild;
	}

	public void setSulmIntermediatePaymentStatusChild(Map<String, String> sulmIntermediatePaymentStatusChild) {
		this.sulmIntermediatePaymentStatusChild = sulmIntermediatePaymentStatusChild;
	}

	public Map<String, String> getSulmFinalPaymentApprovedChild() {
		return sulmFinalPaymentApprovedChild;
	}

	public void setSulmFinalPaymentApprovedChild(Map<String, String> sulmFinalPaymentApprovedChild) {
		this.sulmFinalPaymentApprovedChild = sulmFinalPaymentApprovedChild;
	}

	public Map<String, String> getSulmFinalPaymentIssueChild() {
		return sulmFinalPaymentIssueChild;
	}

	public void setSulmFinalPaymentIssueChild(Map<String, String> sulmFinalPaymentIssueChild) {
		this.sulmFinalPaymentIssueChild = sulmFinalPaymentIssueChild;
	}

	public Map<String, String> getSulmFinalPaymentStatusChild() {
		return sulmFinalPaymentStatusChild;
	}

	public void setSulmFinalPaymentStatusChild(Map<String, String> sulmFinalPaymentStatusChild) {
		this.sulmFinalPaymentStatusChild = sulmFinalPaymentStatusChild;
	}

	public Map<String, String> getSrlmOrderApprovedChild() {
		return srlmOrderApprovedChild;
	}

	public void setSrlmOrderApprovedChild(Map<String, String> srlmOrderApprovedChild) {
		this.srlmOrderApprovedChild = srlmOrderApprovedChild;
	}

	public Map<String, String> getSrlmAdvancePaymentApprovedChild() {
		return srlmAdvancePaymentApprovedChild;
	}

	public void setSrlmAdvancePaymentApprovedChild(Map<String, String> srlmAdvancePaymentApprovedChild) {
		this.srlmAdvancePaymentApprovedChild = srlmAdvancePaymentApprovedChild;
	}

	public Map<String, String> getSrlmAdvancePaymentIssueChild() {
		return srlmAdvancePaymentIssueChild;
	}

	public void setSrlmAdvancePaymentIssueChild(Map<String, String> srlmAdvancePaymentIssueChild) {
		this.srlmAdvancePaymentIssueChild = srlmAdvancePaymentIssueChild;
	}

	public Map<String, String> getSrlmAdvancePaymentStatusChild() {
		return srlmAdvancePaymentStatusChild;
	}

	public void setSrlmAdvancePaymentStatusChild(Map<String, String> srlmAdvancePaymentStatusChild) {
		this.srlmAdvancePaymentStatusChild = srlmAdvancePaymentStatusChild;
	}

	public Map<String, String> getSrlmIntermediatePaymentApprovedChild() {
		return srlmIntermediatePaymentApprovedChild;
	}

	public void setSrlmIntermediatePaymentApprovedChild(Map<String, String> srlmIntermediatePaymentApprovedChild) {
		this.srlmIntermediatePaymentApprovedChild = srlmIntermediatePaymentApprovedChild;
	}

	public Map<String, String> getSrlmIntermediatePaymentIssueChild() {
		return srlmIntermediatePaymentIssueChild;
	}

	public void setSrlmIntermediatePaymentIssueChild(Map<String, String> srlmIntermediatePaymentIssueChild) {
		this.srlmIntermediatePaymentIssueChild = srlmIntermediatePaymentIssueChild;
	}

	public Map<String, String> getSrlmIntermediatePaymentStatusChild() {
		return srlmIntermediatePaymentStatusChild;
	}

	public void setSrlmIntermediatePaymentStatusChild(Map<String, String> srlmIntermediatePaymentStatusChild) {
		this.srlmIntermediatePaymentStatusChild = srlmIntermediatePaymentStatusChild;
	}

	public Map<String, String> getSrlmFinalPaymentApprovedChild() {
		return srlmFinalPaymentApprovedChild;
	}

	public void setSrlmFinalPaymentApprovedChild(Map<String, String> srlmFinalPaymentApprovedChild) {
		this.srlmFinalPaymentApprovedChild = srlmFinalPaymentApprovedChild;
	}

	public Map<String, String> getSrlmFinalPaymentIssueChild() {
		return srlmFinalPaymentIssueChild;
	}

	public void setSrlmFinalPaymentIssueChild(Map<String, String> srlmFinalPaymentIssueChild) {
		this.srlmFinalPaymentIssueChild = srlmFinalPaymentIssueChild;
	}

	public Map<String, String> getSrlmFinalPaymentStatusChild() {
		return srlmFinalPaymentStatusChild;
	}

	public void setSrlmFinalPaymentStatusChild(Map<String, String> srlmFinalPaymentStatusChild) {
		this.srlmFinalPaymentStatusChild = srlmFinalPaymentStatusChild;
	}

	public Map<String, String> getWcdOrderApprovedChild() {
		return wcdOrderApprovedChild;
	}

	public void setWcdOrderApprovedChild(Map<String, String> wcdOrderApprovedChild) {
		this.wcdOrderApprovedChild = wcdOrderApprovedChild;
	}

	public Map<String, String> getWcdAdvancePaymentApprovedChild() {
		return wcdAdvancePaymentApprovedChild;
	}

	public void setWcdAdvancePaymentApprovedChild(Map<String, String> wcdAdvancePaymentApprovedChild) {
		this.wcdAdvancePaymentApprovedChild = wcdAdvancePaymentApprovedChild;
	}

	public Map<String, String> getWcdAdvancePaymentIssueChild() {
		return wcdAdvancePaymentIssueChild;
	}

	public void setWcdAdvancePaymentIssueChild(Map<String, String> wcdAdvancePaymentIssueChild) {
		this.wcdAdvancePaymentIssueChild = wcdAdvancePaymentIssueChild;
	}

	public Map<String, String> getWcdAdvancePaymentStatusChild() {
		return wcdAdvancePaymentStatusChild;
	}

	public void setWcdAdvancePaymentStatusChild(Map<String, String> wcdAdvancePaymentStatusChild) {
		this.wcdAdvancePaymentStatusChild = wcdAdvancePaymentStatusChild;
	}

	public Map<String, String> getWcdIntermediatePaymentApprovedChild() {
		return wcdIntermediatePaymentApprovedChild;
	}

	public void setWcdIntermediatePaymentApprovedChild(Map<String, String> wcdIntermediatePaymentApprovedChild) {
		this.wcdIntermediatePaymentApprovedChild = wcdIntermediatePaymentApprovedChild;
	}

	public Map<String, String> getWcdIntermediatePaymentIssueChild() {
		return wcdIntermediatePaymentIssueChild;
	}

	public void setWcdIntermediatePaymentIssueChild(Map<String, String> wcdIntermediatePaymentIssueChild) {
		this.wcdIntermediatePaymentIssueChild = wcdIntermediatePaymentIssueChild;
	}

	public Map<String, String> getWcdIntermediatePaymentStatusChild() {
		return wcdIntermediatePaymentStatusChild;
	}

	public void setWcdIntermediatePaymentStatusChild(Map<String, String> wcdIntermediatePaymentStatusChild) {
		this.wcdIntermediatePaymentStatusChild = wcdIntermediatePaymentStatusChild;
	}

	public Map<String, String> getWcdFinalPaymentApprovedChild() {
		return wcdFinalPaymentApprovedChild;
	}

	public void setWcdFinalPaymentApprovedChild(Map<String, String> wcdFinalPaymentApprovedChild) {
		this.wcdFinalPaymentApprovedChild = wcdFinalPaymentApprovedChild;
	}

	public Map<String, String> getWcdFinalPaymentIssueChild() {
		return wcdFinalPaymentIssueChild;
	}

	public void setWcdFinalPaymentIssueChild(Map<String, String> wcdFinalPaymentIssueChild) {
		this.wcdFinalPaymentIssueChild = wcdFinalPaymentIssueChild;
	}

	public Map<String, String> getWcdFinalPaymentStatusChild() {
		return wcdFinalPaymentStatusChild;
	}

	public void setWcdFinalPaymentStatusChild(Map<String, String> wcdFinalPaymentStatusChild) {
		this.wcdFinalPaymentStatusChild = wcdFinalPaymentStatusChild;
	}

	public Map<String, String> getOrderSummery() {
		return OrderSummery;
	}

	public void setOrderSummery(Map<String, String> orderSummery) {
		OrderSummery = orderSummery;
	}

	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	public Map<String, String> getSulmDeliveryData() {
		return sulmDeliveryData;
	}

	public void setSulmDeliveryData(Map<String, String> sulmDeliveryData) {
		this.sulmDeliveryData = sulmDeliveryData;
	}

	public Map<String, String> getSrlmDeliveryData() {
		return srlmDeliveryData;
	}

	public void setSrlmDeliveryData(Map<String, String> srlmDeliveryData) {
		this.srlmDeliveryData = srlmDeliveryData;
	}

	public Map<String, String> getWcdDeliveryData() {
		return wcdDeliveryData;
	}

	public void setWcdDeliveryData(Map<String, String> wcdDeliveryData) {
		this.wcdDeliveryData = wcdDeliveryData;
	}

	public Map<String, String> getTotalDeliveryData() {
		return totalDeliveryData;
	}

	public void setTotalDeliveryData(Map<String, String> totalDeliveryData) {
		this.totalDeliveryData = totalDeliveryData;
	}

	public Map<String, String> getTotalDeliveryDataAsPerShg() {
		return totalDeliveryDataAsPerShg;
	}

	public void setTotalDeliveryDataAsPerShg(Map<String, String> totalDeliveryDataAsPerShg) {
		this.totalDeliveryDataAsPerShg = totalDeliveryDataAsPerShg;
	}

	public Map<String, String> getSulmDeliveryDataAsPerShg() {
		return sulmDeliveryDataAsPerShg;
	}

	public void setSulmDeliveryDataAsPerShg(Map<String, String> sulmDeliveryDataAsPerShg) {
		this.sulmDeliveryDataAsPerShg = sulmDeliveryDataAsPerShg;
	}

	public Map<String, String> getSrlmDeliveryDataAsPerShg() {
		return srlmDeliveryDataAsPerShg;
	}

	public void setSrlmDeliveryDataAsPerShg(Map<String, String> srlmDeliveryDataAsPerShg) {
		this.srlmDeliveryDataAsPerShg = srlmDeliveryDataAsPerShg;
	}

	public Map<String, String> getWcdDeliveryDataAsPerShg() {
		return wcdDeliveryDataAsPerShg;
	}

	public void setWcdDeliveryDataAsPerShg(Map<String, String> wcdDeliveryDataAsPerShg) {
		this.wcdDeliveryDataAsPerShg = wcdDeliveryDataAsPerShg;
	}

   
}