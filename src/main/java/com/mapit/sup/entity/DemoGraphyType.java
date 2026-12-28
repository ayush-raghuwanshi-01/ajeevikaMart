package com.mapit.sup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="demographytype")
public class DemoGraphyType {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="demographytypeid")
	private Long demographyTypeId;
	
	@Column(name="demographytype")
	private String demographyTypeName;

	public Long getDemographyTypeId() {
		return demographyTypeId;
	}

	public void setDemographyTypeId(Long demographyTypeId) {
		this.demographyTypeId = demographyTypeId;
	}

	public String getDemographyTypeName() {
		return demographyTypeName;
	}

	public void setDemographyTypeName(String demographyTypeName) {
		this.demographyTypeName = demographyTypeName;
	}
	
	

}
