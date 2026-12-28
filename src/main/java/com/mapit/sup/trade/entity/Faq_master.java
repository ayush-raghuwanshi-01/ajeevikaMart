package com.mapit.sup.trade.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Faq_master")
public class Faq_master {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "question_en", nullable = false)
	private String questionEn;

	@Column(name = "answer_en", nullable = false)
	private String answerEn;

	@Column(name = "question_hi", nullable = false)
	private String questionHi;

	@Column(name = "answer_hi", nullable = false)
	private String answerHi;

	@Column(name = "is_active")
	private Boolean isActive = true;

//	@CreationTimestamp
//	@Column(updatable = false, nullable = false)
//	private java.time.LocalDateTime createdAt;
//
//	@UpdateTimestamp
//	@Column(name = "updated_at", nullable = false)
//	private LocalDateTime updatedAt;
	// getters & setters
}
