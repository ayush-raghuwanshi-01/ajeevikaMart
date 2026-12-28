package com.mapit.sup.trade.entity;

import java.math.BigDecimal;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="trade_matrix_report")
public class MpMartMatrixReport {

	   private static final long serialVersionUID = 1L;

		@Id
		@GeneratedValue(strategy = GenerationType.AUTO)
		@Column(name="id")
		private Long id;
		
		@Column(name="last_update_date")
		private Date lastUpdateDate;
		
		@Column(name="state_demography_id")
		private Long stateDemographyId;
		
		@Column(name="state")
		private String state;
		
		@Column(name="district_demography_id")
		private Long  districtDemographyId;
		
		@Column(name="district")
		private String  district;
		
		@Column(name="block_demography_id")
		private Long blockDemographyId;
		
		@Column(name="block")
		private String block;
		
		@Column(name="localbody_demography_id")
		private Long localbodyDemographyId;
		
		@Column(name="localbody")
		private String localbody;
		
		
		@Column(name="no_of_products")
		private Long no_of_products;
		
		@Column(name="no_of_products_mapped")
		private Long no_of_products_mapped;
		
		@Column(name="no_of_registered_buyers")
		private Long no_of_registered_buyers;
		
		@Column(name="product_purchase_request")
		private Long no_of_purchase_requests;
		
		@Column(name="product_purchase_amount")
		private BigDecimal product_purchase_amount;
		
		@Column(name="product_purchase_created")
		private Long no_of_purchase_created;
		
		@Column(name="product_purchase_created_amount")
		private BigDecimal product_purchase_created_amount;
		
		@Column(name="product_purchase_acceptated")
		private Long no_of_purchase_acceptated;
		
		@Column(name="product_purchase_acceptated_amount")
		private BigDecimal product_purchase_acceptated_amount;
		
		@Column(name="product_purchase_inprocess")
		private Long no_of_purchase_inprocess;
		
		@Column(name="product_purchase_inprocess_amount")
		private BigDecimal product_purchase_inprocess_amount;

		
		@Column(name="product_purchase_completed")
		private Long no_of_purchase_completed;
		
		@Column(name="product_purchase_completed_amount")
		private BigDecimal product_purchase_completed_amount;
		
		
		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Date getLastUpdateDate() {
			return lastUpdateDate;
		}

		public void setLastUpdateDate(Date lastUpdateDate) {
			this.lastUpdateDate = lastUpdateDate;
		}

		public Long getStateDemographyId() {
			return stateDemographyId;
		}

		public void setStateDemographyId(Long stateDemographyId) {
			this.stateDemographyId = stateDemographyId;
		}

		public String getState() {
			return state;
		}

		public void setState(String state) {
			this.state = state;
		}

		public Long getDistrictDemographyId() {
			return districtDemographyId;
		}

		public void setDistrictDemographyId(Long districtDemographyId) {
			this.districtDemographyId = districtDemographyId;
		}

		public String getDistrict() {
			return district;
		}

		public void setDistrict(String district) {
			this.district = district;
		}

		public Long getBlockDemographyId() {
			return blockDemographyId;
		}

		public void setBlockDemographyId(Long blockDemographyId) {
			this.blockDemographyId = blockDemographyId;
		}

		public String getBlock() {
			return block;
		}

		public void setBlock(String block) {
			this.block = block;
		}

		public Long getLocalbodyDemographyId() {
			return localbodyDemographyId;
		}

		public void setLocalbodyDemographyId(Long localbodyDemographyId) {
			this.localbodyDemographyId = localbodyDemographyId;
		}

		public String getLocalbody() {
			return localbody;
		}

		public void setLocalbody(String localbody) {
			this.localbody = localbody;
		}

		public Long getNo_of_products() {
			return no_of_products;
		}

		public void setNo_of_products(Long no_of_products) {
			this.no_of_products = no_of_products;
		}

		public Long getNo_of_registered_buyers() {
			return no_of_registered_buyers;
		}

		public void setNo_of_registered_buyers(Long no_of_registered_buyers) {
			this.no_of_registered_buyers = no_of_registered_buyers;
		}

		
		public Long getNo_of_purchase_requests() {
			return no_of_purchase_requests;
		}

		public void setNo_of_purchase_requests(Long no_of_purchase_requests) {
			this.no_of_purchase_requests = no_of_purchase_requests;
		}

		public BigDecimal getProduct_purchase_amount() {
			return product_purchase_amount;
		}

		public void setProduct_purchase_amount(BigDecimal product_purchase_amount) {
			this.product_purchase_amount = product_purchase_amount;
		}

		public Long getNo_of_products_mapped() {
			return no_of_products_mapped;
		}

		public void setNo_of_products_mapped(Long no_of_products_mapped) {
			this.no_of_products_mapped = no_of_products_mapped;
		}

		public Long getNo_of_purchase_created() {
			return no_of_purchase_created;
		}

		public void setNo_of_purchase_created(Long no_of_purchase_created) {
			this.no_of_purchase_created = no_of_purchase_created;
		}

		public BigDecimal getProduct_purchase_created_amount() {
			return product_purchase_created_amount;
		}

		public void setProduct_purchase_created_amount(BigDecimal product_purchase_created_amount) {
			this.product_purchase_created_amount = product_purchase_created_amount;
		}

		public Long getNo_of_purchase_acceptated() {
			return no_of_purchase_acceptated;
		}

		public void setNo_of_purchase_acceptated(Long no_of_purchase_acceptated) {
			this.no_of_purchase_acceptated = no_of_purchase_acceptated;
		}

		public BigDecimal getProduct_purchase_acceptated_amount() {
			return product_purchase_acceptated_amount;
		}

		public void setProduct_purchase_acceptated_amount(BigDecimal product_purchase_acceptated_amount) {
			this.product_purchase_acceptated_amount = product_purchase_acceptated_amount;
		}

		public Long getNo_of_purchase_inprocess() {
			return no_of_purchase_inprocess;
		}

		public void setNo_of_purchase_inprocess(Long no_of_purchase_inprocess) {
			this.no_of_purchase_inprocess = no_of_purchase_inprocess;
		}

		public BigDecimal getProduct_purchase_inprocess_amount() {
			return product_purchase_inprocess_amount;
		}

		public void setProduct_purchase_inprocess_amount(BigDecimal product_purchase_inprocess_amount) {
			this.product_purchase_inprocess_amount = product_purchase_inprocess_amount;
		}

		public Long getNo_of_purchase_completed() {
			return no_of_purchase_completed;
		}

		public void setNo_of_purchase_completed(Long no_of_purchase_completed) {
			this.no_of_purchase_completed = no_of_purchase_completed;
		}

		public BigDecimal getProduct_purchase_completed_amount() {
			return product_purchase_completed_amount;
		}

		public void setProduct_purchase_completed_amount(BigDecimal product_purchase_completed_amount) {
			this.product_purchase_completed_amount = product_purchase_completed_amount;
		}
		
		
		
		

		
		
}
