package com.mapit.sup.trade.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="trade_product_supplier_mapping_status_master")
public class ProductSupplierMappingStatus {

   @Id
   private String id ;

   private String statusLabel;

   //getter and setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStatusLabel() {
        return statusLabel;
    }

    public void setStatusLabel(String statusLabel) {
        this.statusLabel = statusLabel;
    }

    public ProductSupplierMappingStatus() {
    }
}
