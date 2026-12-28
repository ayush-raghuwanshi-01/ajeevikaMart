package com.mapit.sup.trade.order.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.mapit.sup.trade.dto.ProcessedBy;
import com.mapit.sup.trade.entity.CancellationReason;
import com.mapit.sup.trade.entity.OrderItem;

/**
 * 
     * @author Manoj Sethiya
 */
@Entity
@Table(name = "tbl_order_item_cancellation")
public class OrderItemCancellation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "item_cancel_id")
	private Long itemCancelId;

	@ManyToOne
	@JoinColumn(name = "cancellation_id", nullable = false)
	private OrderCancellation orderCancellation;

	@ManyToOne
	@JoinColumn(name = "order_item_id", nullable = false)
	private OrderItem orderItem;

	@Column(name = "cancelled_qty")
	private Integer cancelledQty;

	@Column(name = "cancellation_reason")
	private String cancellationReason;

//	@Enumerated(EnumType.STRING)
	@Column(name = "status")
	private String status; // pending, approved, rejected

	@Enumerated(EnumType.STRING)
	@Column(name = "processed_by")
	private ProcessedBy processedBy; // system, seller, admin

	@Column(name = "refund_amount")
	private BigDecimal refundAmount;

	@Column(name = "created_at")
	private LocalDateTime createdAt;
	
	@ManyToOne
	@JoinColumn(name = "mst_cancellation_reason_id")
	private CancellationReason cancellationReasonMaster;

	@Column(name = "other_reason_text")
	private String otherReasonText;


	public CancellationReason getCancellationReasonMaster() {
		return cancellationReasonMaster;
	}

	public void setCancellationReasonMaster(CancellationReason cancellationReasonMaster) {
		this.cancellationReasonMaster = cancellationReasonMaster;
	}

	public String getOtherReasonText() {
		return otherReasonText;
	}

	public void setOtherReasonText(String otherReasonText) {
		this.otherReasonText = otherReasonText;
	}

	public Long getItemCancelId() {
		return itemCancelId;
	}

	public void setItemCancelId(Long itemCancelId) {
		this.itemCancelId = itemCancelId;
	}

	public OrderCancellation getOrderCancellation() {
		return orderCancellation;
	}

	public void setOrderCancellation(OrderCancellation orderCancellation) {
		this.orderCancellation = orderCancellation;
	}

	public OrderItem getOrderItem() {
		return orderItem;
	}

	public void setOrderItem(OrderItem orderItem) {
		this.orderItem = orderItem;
	}

	public Integer getCancelledQty() {
		return cancelledQty;
	}

	public void setCancelledQty(Integer cancelledQty) {
		this.cancelledQty = cancelledQty;
	}

	public String getCancellationReason() {
		return cancellationReason;
	}

	public void setCancellationReason(String cancellationReason) {
		this.cancellationReason = cancellationReason;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public ProcessedBy getProcessedBy() {
		return processedBy;
	}

	public void setProcessedBy(ProcessedBy processedBy) {
		this.processedBy = processedBy;
	}

	public BigDecimal getRefundAmount() {
		return refundAmount;
	}

	public void setRefundAmount(BigDecimal refundAmount) {
		this.refundAmount = refundAmount;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	// getter–setters
}
