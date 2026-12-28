package com.mapit.sup.trade.order.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.mapit.sup.trade.entity.Order;

/**
 * 
     * @author Manoj Sethiya
 */
@Entity
@Table(name = "tbl_order_cancellation")
public class OrderCancellation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "cancellation_id")
	private Long cancellationId;

	@ManyToOne
	@JoinColumn(name = "order_id", nullable = false)
	private Order order;

//	@Enumerated(EnumType.STRING)
	@Column(name = "cancelled_by")
	private String cancelledBy; // buyer, seller, admin, system

	@Column(name = "cancellation_reason")
	private String cancellationReason;

//	@Enumerated(EnumType.STRING)
	@Column(name = "cancellation_status")
	private String cancellationStatus; // pending, approved, rejected

	@Column(name = "is_refundable")
	private Boolean isRefundable;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@OneToMany(mappedBy = "orderCancellation", cascade = CascadeType.ALL)
	private List<OrderItemCancellation> itemCancellations = new ArrayList<>();

	public Long getCancellationId() {
		return cancellationId;
	}

	public void setCancellationId(Long cancellationId) {
		this.cancellationId = cancellationId;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public String getCancelledBy() {
		return cancelledBy;
	}

	public void setCancelledBy(String cancelledBy) {
		this.cancelledBy = cancelledBy;
	}

	public String getCancellationReason() {
		return cancellationReason;
	}

	public void setCancellationReason(String cancellationReason) {
		this.cancellationReason = cancellationReason;
	}

	public String getCancellationStatus() {
		return cancellationStatus;
	}

	public void setCancellationStatus(String cancellationStatus) {
		this.cancellationStatus = cancellationStatus;
	}

	public Boolean getIsRefundable() {
		return isRefundable;
	}

	public void setIsRefundable(Boolean isRefundable) {
		this.isRefundable = isRefundable;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public List<OrderItemCancellation> getItemCancellations() {
		return itemCancellations;
	}

	public void setItemCancellations(List<OrderItemCancellation> itemCancellations) {
		this.itemCancellations = itemCancellations;
	}

	@Override
	public String toString() {
		return "OrderCancellation [cancellationId=" + cancellationId + ", order=" + order + ", cancelledBy="
				+ cancelledBy + ", cancellationReason=" + cancellationReason + ", cancellationStatus="
				+ cancellationStatus + ", isRefundable=" + isRefundable + ", createdAt=" + createdAt + ", updatedAt="
				+ updatedAt + ", itemCancellations=" + itemCancellations + "]";
	}

	// Getter–Setters
}
