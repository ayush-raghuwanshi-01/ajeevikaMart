package com.mapit.sup.trade.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FaqRequestDTO {
	private Long id;

	private String questionEn;
	private String answerEn;
	private String questionHi;
	private String answerHi;
	private Boolean isActive;

	// getters & setters
}
