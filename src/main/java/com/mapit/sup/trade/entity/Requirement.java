package com.mapit.sup.trade.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.mapit.sup.entity.Auditable;

@Entity
@Table(name="trade_requirement")
public class Requirement extends Auditable implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="id")
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "customer_id", referencedColumnName = "id")
	private Customer customer;
	
	
	@Column(name = "supplier_mapping_id")
	private Long productSupplierMapping;
	
	@Column(name="price")
	private Double price;
	@Column(name="product_mrp")
	private Double productMrp;
	
	@Column(name="quantity")
	private Double quantity;
	
	@ManyToOne
	@JoinColumn(name = "unit_id", referencedColumnName = "id")
	private Unit unit;
	
	@Column(name="description")
	private String description;

	@Column(name="demographyid")
	private Long demographyid;
	
	@Column(name="district_demography_id")
	private Long districtDemographyId;
	
	@Column(name="state_demography_id")
	private Long stateDemographyId;
	
	@Column(name="block_demography_id")
	private Long blockDemographyId;
	
	@Column(name="localbody_demography_id")
	private Long localbodyDemographyId;
	
	@Column(name="district_lgd_code")
	private String districtLgdCode;
	
	@Column(name="district_name")
	private String districtName;
	
	@Column(name="block_lgd_code")
	private String blockLgdCode;
	
	@Column(name="block_name")
	private String blockName;
	
	@Column(name="shg_group_code")
	private String shgGroupCode;
	
	@Column(name="shg_group_name")
	private String shgGroupName;
	
	@Column(name="is_enabled")
	private String isEnabled;
	
	@Column(name="status")
	private Long status;
	
	@Column(name="modified_date")
	private Date modifiedDate;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Long getProductSupplierMapping() {
		return productSupplierMapping;
	}

	public void setProductSupplierMapping(Long productSupplierMapping) {
		this.productSupplierMapping = productSupplierMapping;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Double getQuantity() {
		return quantity;
	}

	public void setQuantity(Double quantity) {
		this.quantity = quantity;
	}

	public Unit getUnit() {
		return unit;
	}

	public void setUnit(Unit unit) {
		this.unit = unit;
	}

	public String getIsEnabled() {
		return isEnabled;
	}

	public void setIsEnabled(String isEnabled) {
		this.isEnabled = isEnabled;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getDemographyid() {
		return demographyid;
	}

	public void setDemographyid(Long demographyid) {
		this.demographyid = demographyid;
	}

	public Long getDistrictDemographyId() {
		return districtDemographyId;
	}

	public void setDistrictDemographyId(Long districtDemographyId) {
		this.districtDemographyId = districtDemographyId;
	}

	public Long getStateDemographyId() {
		return stateDemographyId;
	}

	public void setStateDemographyId(Long stateDemographyId) {
		this.stateDemographyId = stateDemographyId;
	}

	public Long getBlockDemographyId() {
		return blockDemographyId;
	}

	public void setBlockDemographyId(Long blockDemographyId) {
		this.blockDemographyId = blockDemographyId;
	}

	public Long getLocalbodyDemographyId() {
		return localbodyDemographyId;
	}

	public void setLocalbodyDemographyId(Long localbodyDemographyId) {
		this.localbodyDemographyId = localbodyDemographyId;
	}

	public String getDistrictLgdCode() {
		return districtLgdCode;
	}

	public void setDistrictLgdCode(String districtLgdCode) {
		this.districtLgdCode = districtLgdCode;
	}

	public String getDistrictName() {
		return districtName;
	}

	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}

	public String getBlockLgdCode() {
		return blockLgdCode;
	}

	public void setBlockLgdCode(String blockLgdCode) {
		this.blockLgdCode = blockLgdCode;
	}

	public String getBlockName() {
		return blockName;
	}

	public void setBlockName(String blockName) {
		this.blockName = blockName;
	}

	public String getShgGroupCode() {
		return shgGroupCode;
	}

	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}

	public String getShgGroupName() {
		return shgGroupName;
	}

	public void setShgGroupName(String shgGroupName) {
		this.shgGroupName = shgGroupName;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}
	public Double getProductMrp() {
		return productMrp;
	}

	public void setProductMrp(Double productMrp) {
		this.productMrp = productMrp;
	}

	public Date getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
}
