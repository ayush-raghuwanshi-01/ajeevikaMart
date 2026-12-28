package com.mapit.sup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "T_DRAFT_ORDER_COUNT")
public class DraftOrderCount {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)	
	private Long id;
	
	@Column(name="LAST_COUNT")
	private Long lastCount;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getLastCount() {
		return lastCount;
	}

	public void setLastCount(Long lastCount) {
		this.lastCount = lastCount;
	}

	public DraftOrderCount(Long id, Long lastCount) {
		super();
		this.id = id;
		this.lastCount = lastCount;
	}

	public DraftOrderCount() {
		super();
	}
}