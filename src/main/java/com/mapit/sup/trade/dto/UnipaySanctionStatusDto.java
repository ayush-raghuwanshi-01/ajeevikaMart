package com.mapit.sup.trade.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UnipaySanctionStatusDto implements Serializable {

    private static final long serialVersionUID = 1L;

    @JsonProperty("ResponseCode")
    @JsonAlias({"responseCode", "Response_Code", "response_code"})
    private String responseCode;

    @JsonProperty("ResponseMessage")
    @JsonAlias({"responseMessage", "Response_Message", "response_message", "Message", "message"})
    private String responseMessage;

    @JsonProperty("Sanction_Order_ID")
    @JsonAlias({"sanctionOrderId", "SanctionOrderID", "SanctionOrderId", "sanction_order_id"})
    private String sanctionOrderId;

    @JsonProperty("Sanction_Date")
    @JsonAlias({"sanctionDate", "SanctionDate", "sanction_date"})
    private String sanctionDate;

    @JsonProperty("Status")
    @JsonAlias({"status", "Status_Name", "status_name"})
    private String status;

    @JsonProperty("Status_ID")
    @JsonAlias({"statusId", "StatusID", "StatusId", "status_id"})
    private String statusId;

    public String getResponseCode() { return responseCode; }
    public void setResponseCode(String responseCode) { this.responseCode = responseCode; }
    public String getResponseMessage() { return responseMessage; }
    public void setResponseMessage(String responseMessage) { this.responseMessage = responseMessage; }
    public String getSanctionOrderId() { return sanctionOrderId; }
    public void setSanctionOrderId(String sanctionOrderId) { this.sanctionOrderId = sanctionOrderId; }
    public String getSanctionDate() { return sanctionDate; }
    public void setSanctionDate(String sanctionDate) { this.sanctionDate = sanctionDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getStatusId() { return statusId; }
    public void setStatusId(String statusId) { this.statusId = statusId; }
}
