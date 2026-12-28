/*
 * package com.mapit.sup.entity;
 * 
 * import java.io.Serializable; import java.math.BigDecimal;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table;
 * 
 * 
 * @Entity
 * 
 * @Table(name="tbl_order_description") public class OrderDescription extends
 * Auditable implements Serializable {
 * 
 * 
 * private static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY)
 * 
 * @Column(name = "id") private Long id;
 * 
 * @Column(name = "order_id") private String orderId;
 * 
 * @Column(name = "agency_name") private String agencyName;
 * 
 * @Column(name = "per_mtr_suiting_cost") private BigDecimal perMtrSuitingCost;
 * 
 * @Column(name = "per_mtr_shirting_cost") private BigDecimal
 * perMtrShirtingCost;
 * 
 * @Column(name = "suiting_quantity") private BigDecimal suitingQuantity;
 * 
 * @Column(name = "shirting_quantity") private BigDecimal shirtingQuantity;
 * 
 * @Column(name = "lab_report") private String labReport;
 * 
 * @Column(name = "extra_material_cost") private BigDecimal extraMaterialCost;
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * 
 * 
 * public String getOrderId() { return orderId; }
 * 
 * public void setOrderId(String orderId) { this.orderId = orderId; }
 * 
 * public String getAgencyName() { return agencyName; }
 * 
 * public void setAgencyName(String agencyName) { this.agencyName = agencyName;
 * }
 * 
 * public BigDecimal getPerMtrSuitingCost() { return perMtrSuitingCost; }
 * 
 * public void setPerMtrSuitingCost(BigDecimal perMtrSuitingCost) {
 * this.perMtrSuitingCost = perMtrSuitingCost; }
 * 
 * public BigDecimal getPerMtrShirtingCost() { return perMtrShirtingCost; }
 * 
 * public void setPerMtrShirtingCost(BigDecimal perMtrShirtingCost) {
 * this.perMtrShirtingCost = perMtrShirtingCost; }
 * 
 * public BigDecimal getSuitingQuantity() { return suitingQuantity; }
 * 
 * public void setSuitingQuantity(BigDecimal suitingQuantity) {
 * this.suitingQuantity = suitingQuantity; }
 * 
 * public BigDecimal getShirtingQuantity() { return shirtingQuantity; }
 * 
 * public void setShirtingQuantity(BigDecimal shirtingQuantity) {
 * this.shirtingQuantity = shirtingQuantity; }
 * 
 * public String getLabReport() { return labReport; }
 * 
 * public void setLabReport(String labReport) { this.labReport = labReport; }
 * public BigDecimal getExtraMaterialCost() { return extraMaterialCost; }
 * 
 * public void setExtraMaterialCost(BigDecimal extraMaterialCost) {
 * this.extraMaterialCost = extraMaterialCost; }
 * 
 * }
 */