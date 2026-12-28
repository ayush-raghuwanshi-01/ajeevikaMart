package com.mapit.sup.trade.dto;

import java.util.Date;


public class InventoryHistoryDTO {
public Long id;
public Long inventoryId;
public String changeType;
public Double changeQty;
public Double prevQty;
public Double newQty;
public String referenceType;
public Long referenceId;
public String remark;
public Date createdDate;
}
