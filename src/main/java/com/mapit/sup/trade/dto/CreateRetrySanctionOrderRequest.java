package com.mapit.sup.trade.dto;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CreateRetrySanctionOrderRequest {
	@NotNull(message = "Original sanction order number is required")
	@Positive(message = "Original sanction order number must be positive")
	@JsonProperty("originalSanctionOrderNumber")
	@JsonAlias("original_sanction_order_number")
	private Long originalSanctionOrderNumber;

	@NotEmpty(message = "Select at least one failed beneficiary")
	@Size(
	    max = 500,
	    message = "Maximum 500 beneficiaries can be retried at once"
	)
	@JsonProperty("detailIds")
	@JsonAlias("detail_ids")
	private List<@NotNull @Positive Long> detailIds;

    public Long getOriginalSanctionOrderNumber() { return originalSanctionOrderNumber; }
    public void setOriginalSanctionOrderNumber(Long value) { this.originalSanctionOrderNumber = value; }
    public List<Long> getDetailIds() { return detailIds; }
    public void setDetailIds(List<Long> detailIds) { this.detailIds = detailIds; }
}
