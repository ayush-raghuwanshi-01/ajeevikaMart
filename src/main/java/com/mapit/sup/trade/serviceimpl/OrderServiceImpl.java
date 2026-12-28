package com.mapit.sup.trade.serviceimpl;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.exception.InvalidOrderStatusException;
import com.mapit.sup.trade.dto.ConversionDTO;
import com.mapit.sup.trade.dto.OrderDetailDTO;
import com.mapit.sup.trade.dto.OrderItemDTO;
import com.mapit.sup.trade.dto.OrderRequestDTO;
import com.mapit.sup.trade.dto.OrderResponseDTO;
import com.mapit.sup.trade.dto.ShgDashboardSummaryCountsDto;
import com.mapit.sup.trade.entity.CartEntity;
import com.mapit.sup.trade.entity.Customer;
import com.mapit.sup.trade.entity.Inventory;
import com.mapit.sup.trade.entity.Order;
import com.mapit.sup.trade.entity.OrderItem;
import com.mapit.sup.trade.entity.OrderItemStatus;
import com.mapit.sup.trade.entity.OrderStatus;
import com.mapit.sup.trade.entity.OrderStatusHistory;
import com.mapit.sup.trade.entity.ProductMaster;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.enums.WhatsappEvent;
import com.mapit.sup.trade.exception.ResourceNotFoundException;
import com.mapit.sup.trade.repository.CartRepository;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.repository.InventoryRepository;
import com.mapit.sup.trade.repository.OrderItemRepository;
import com.mapit.sup.trade.repository.ProductMasterRepository;
import com.mapit.sup.trade.repository.OrderItemStatusRepository;
import com.mapit.sup.trade.repository.OrderRepository;
import com.mapit.sup.trade.repository.OrderStatusHistoryRepository;
import com.mapit.sup.trade.repository.OrderStatusRepository;
import com.mapit.sup.trade.service.OrderService;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.trade.service.SendWhatsappMessageNotifications;

import jakarta.persistence.EntityNotFoundException;

@Service
public class OrderServiceImpl implements OrderService {

	public static final Logger logger = LoggerFactory.getLogger(OrderServiceImpl.class);

	@Autowired
	private InventoryRepository inventoryRepository;

	@Autowired
	private ProductMasterRepository productMasterRepository;

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private OrderItemRepository orderItemRepository;

	@Autowired
	private CartRepository cartRepository;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private OrderStatusRepository orderStatusRepository;

	@Autowired
	private OrderItemStatusRepository orderItemStatusRepository;

	@Autowired
	private OrderStatusHistoryRepository orderStatusHistoryRepository;
	
	@Autowired
	private SendWhatsappMessageNotifications sendWhatsappMessageNotifications;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;

	@Autowired
	private CustomerRepository customerRepository;
	

	private static final int STATUS_CONFIRMED_ID = 2;
	private static final int STATUS_CANCELLED_ID = 6;
	private static final int STATUS_RETURNED_ID = 7;

//	public OrderServiceImpl(OrderRepository orderRepository,
////			OrderItemRepository orderItemRepository,
//			CartRepository cartRepository, OrderStatusRepository orderStatusRepository,
//			OrderItemStatusRepository orderItemStatusRepository, InventoryRepository inventoryRepository) {
//		this.orderRepository = orderRepository;
////		this.orderItemRepository = orderItemRepository;
//		this.cartRepository = cartRepository;
//		this.orderStatusRepository = orderStatusRepository;
//		this.orderItemStatusRepository = orderItemStatusRepository;
//		this.inventoryRepository = inventoryRepository;
//	}

	@Override
	@Transactional
	@Deprecated
	public OrderResponseDTO placeOrder(OrderRequestDTO request) {

		try {
			logger.info("Place order called");

			// Fetch cart items for user
			List<CartEntity> cartItems = cartRepository.findByUserId(request.getUserId()).stream()
					.filter(CartEntity::getIsActive).collect(Collectors.toList());

			if (cartItems.isEmpty()) {
				throw new IllegalStateException("Cart is empty for user: " + request.getUserId());
			}

			// Fetch default statuses
			logger.info("Fetch default status for order and order item");
			OrderStatus defaultOrderStatus = orderStatusRepository.findByStatusId(1L)
					.orElseThrow(() -> new IllegalStateException("Default order status not found"));

			OrderItemStatus defaultItemStatus = orderItemStatusRepository.findByStatusId(1L);
			// .orElseThrow(() -> new RuntimeException("Default order item status not
			// found"));

			// Create Order
			logger.info("Creating order");
			Order order = new Order();
			order.setOrderNumber("ORD-" + System.currentTimeMillis());
			order.setUserId(request.getUserId());
			order.setOrderStatus(defaultOrderStatus);
			order.setPaymentStatus("pending");
			order.setCreatedAt(LocalDateTime.now());
			order.setUpdatedAt(LocalDateTime.now());

			BigDecimal subtotal = cartItems.stream().map(CartEntity::getTotalPrice).reduce(BigDecimal.ZERO,
					BigDecimal::add);

			order.setSubtotalAmount(subtotal);
			order.setDiscountAmount(BigDecimal.ZERO);
			order.setShippingAmount(BigDecimal.ZERO);
			order.setTaxAmount(BigDecimal.ZERO);
			order.setTotalAmount(subtotal);

			// 4️ Map cart items to order items
			for (CartEntity ci : cartItems) {
				OrderItem oi = new OrderItem();
				oi.setOrder(order); // full JPA relation
				oi.setProductId(ci.getProductId());
				oi.setProductVariantId(ci.getProductVariantId());
				oi.setProductSku(ci.getSku());
				oi.setSellerId(ci.getSupplierId());
				oi.setProductName(ci.getProductName());
				oi.setQuantity(ci.getQuantity());
				oi.setUnitPrice(ci.getUnitPrice());
				oi.setDiscountAmount(BigDecimal.ZERO);
				oi.setTaxAmount(BigDecimal.ZERO);
				oi.setGstRate(BigDecimal.ZERO);
				oi.setTotalPrice(ci.getTotalPrice());
				oi.setItemStatus(defaultItemStatus);
				oi.setWarehouseId(ci.getWarehouseId());
				oi.setBatchNo(ci.getBatchNo());
//				if (ci.getExpiryDate() != null) {
//					oi.setExpiryDate(ci.getExpiryDate().toString());
//				}
				if (ci.getExpiryDate() != null) {
					oi.setExpiryDate(ci.getExpiryDate());
				}
//				oi.setCreatedAt(new Date());
//				oi.setUpdatedAt(new Date());

				order.addItem(oi); // JPA cascade will handle saving
			}

			// 5️ Save order + items
			Order savedOrder = orderRepository.save(order);

			// 6️ Clear user's cart
			cartRepository.deleteAllByUserId(request.getUserId());// FIXME

			// 7️ Build response
			OrderResponseDTO response = new OrderResponseDTO();
			response.setOrderId(savedOrder.getOrderId());
			response.setOrderNumber(savedOrder.getOrderNumber());
			response.setOrderDate(savedOrder.getOrderDate().toString());
			response.setOrderStatusId(savedOrder.getOrderStatus().getStatusId());
			response.setTotalAmount(savedOrder.getTotalAmount());
			response.setOrderId(savedOrder.getOrderId());
			response.setMessage("Order placed successfully");

			return response;
		} catch (Exception e) {
			logger.error("Order placement failed | userId: {}", request.getUserId(), e);
			throw new RuntimeException("Unable to place order", e);
		}

	}

	@Override
	@Transactional(readOnly = true)
	public OrderResponseDTO getOrder(Long orderId) {
		if (orderId == null) {
			throw new IllegalArgumentException("OrderId cannot be null");
		}
		
		Order order = orderRepository.findByOrderId(orderId);
		if (order == null) {
			throw new EntityNotFoundException("Order not found with id " + orderId);
		}

		OrderResponseDTO dto = new OrderResponseDTO();
		dto.setOrderId(order.getOrderId());
		dto.setOrderNumber(order.getOrderNumber());
		dto.setOrderDate(order.getOrderDate() != null ? order.getOrderDate().toString() : null);
		dto.setTotalAmount(order.getTotalAmount());
		dto.setPaymentMethodId(order.getPaymentMethodId() != null ? order.getPaymentMethodId().toString() : null);
		if (order.getOrderStatus() != null) {
			dto.setOrderStatusId(order.getOrderStatus().getStatusId());
			dto.setOrderStatusName(order.getOrderStatus().getStatusName());
		}

		List<OrderItem> items = order.getItems() != null ? order.getItems() : new ArrayList<>();
		Map<Long, String> hindiNames = hindiNamesByProductId(productIdsOf(items));
		dto.setItems(items.stream().map(it -> {
			OrderItemDTO d = new OrderItemDTO();
			d.setOrderItemId(it.getOrderItemId());
			d.setProductId(it.getProductId());
			d.setProductVariantId(it.getProductVariantId());
			d.setProductSku(it.getProductSku());
			d.setProductName(it.getProductName());
			d.setHindiName(hindiNames.get(it.getProductId()));
			d.setQuantity(it.getQuantity());
			d.setUnitPrice(it.getUnitPrice());
			d.setTotalPrice(it.getTotalPrice());
			d.setWarehouseId(it.getWarehouseId());
			d.setInventoryId(it.getInventoryId());
			d.setStatusName(it.getItemStatus().getStatusName());
		Long inventoryId = it.getInventoryId();
		
		Optional<Inventory>  inv = inventoryRepository.findById(inventoryId);
		 Inventory i = inv.get();
		 
		
		 d.setImage(i.getImageUrl1() != null ? i.getImageUrl1() : null);
		 d.setImageURL1(i.getImageUrl2() != null ? i.getImageUrl2() : null);
		 d.setImageURL2(i.getImageUrl3() != null ? i.getImageUrl3() : null);
		 d.setImageURL3(i.getImageUrl4() != null ? i.getImageUrl4() : null);
		 d.setImageURL4(i.getImageUrl5() != null ? i.getImageUrl5() : null);
	
			return d;
		}).collect(Collectors.toList()));
		dto.setMessage("Success");
		return dto;
	}

	@Override
	public List<Order> getAllOrders() {
		List<Order> orders = orderRepository.findAll(
				Sort.by(Sort.Order.desc("orderDate"), Sort.Order.desc("orderId")));
		if (orders != null) {
			List<OrderItem> allItems = new ArrayList<>();
			for (Order order : orders) {
				if (order.getItems() != null) {
					allItems.addAll(order.getItems());
				}
			}
			enrichOrderItemsHindi(allItems);
		}
		return orders;
	}
	@Override
	public List<OrderItem> getAllOrderItems(Long warehouseId) {
		List<OrderItem> orders = orderItemRepository.findAllByWarehouseId(warehouseId);
		enrichOrderItemsHindi(orders);
		return orders;
			}
	

	@Override
	@Transactional
	public OrderItem updateOrderItemStatus(OrderItem orderItem) {

		if (orderItem == null || orderItem.getOrderItemId() == null) {
			throw new IllegalArgumentException("OrderItem or OrderItemId is null");
		}

		OrderItem existing = orderItemRepository.findByOrderItemId(orderItem.getOrderItemId());

		if (existing == null) {
			throw new EntityNotFoundException("Order item not found: " + orderItem.getOrderItemId());
		}

		Order order = existing.getOrder();
		if (order == null || order.getOrderStatus() == null) {
			throw new InvalidOrderStatusException("Order status not available");
		}

//		if (!"CONFIRMED".equalsIgnoreCase(order.getOrderStatus().getStatusName())) {
//			throw new InvalidOrderStatusException(
//					"Order item status can be updated only when order status is CONFIRMED");
//		}
//		
		String orderStatus = order.getOrderStatus().getStatusName().toLowerCase();
		String itemStatus  = existing.getItemStatus().getStatusName().toLowerCase();

		
		/**
		 * Item-level hard stop
		 */
		if (
		    itemStatus.equals("cancelled") ||
		    itemStatus.equals("delivered")
		) {
		    throw new InvalidOrderStatusException(
		        "Cancelled or delivered item status cannot be updated"
		    );
		}
//----------------------------------------//
		
		
		if (orderItem.getItemStatus() == null) {
			throw new IllegalArgumentException("Item status cannot be null");
		}
//
//		existing.setItemStatus(orderItem.getItemStatus());
//		return orderItemRepository.save(existing);
		existing.setItemStatus(orderItem.getItemStatus());
		if (orderItem.getItemStatus().getStatusId() != null
				&& orderItem.getItemStatus().getStatusId() == 6L) {
			existing.setDeliveryDate(java.time.LocalDate.now());
		}
		OrderItem saved = orderItemRepository.save(existing);

		if (saved.getItemStatus() != null && saved.getItemStatus().getStatusId() == 6) {
		    Long itemId = saved.getOrderItemId();
		    String itemName = saved.getProductName();
		    
		    Order orderObj = saved.getOrder();
		    Long userId = orderObj.getUserId();

		    Optional<Customer> cxBean = customerRepository.findByUsersId(userId);

		    if (cxBean.isPresent()) {

		        String mobileNo = cxBean.get().getMobileNo();
		        String userName = cxBean.get().getFirstName();
		        String orderItemNameAndId = String.valueOf(itemName)+" (Order Item id -" + String.valueOf(itemId)+")";

		        logger.info(
		            "sendWhatsappMessage CALLED | event={} | mobile={} | vars={}",
		            WhatsappEvent.Order_Delivered,
		            mobileNo,
		            Arrays.asList(userName, orderItemNameAndId)
		        );

		        try {
		            sendWhatsappMessageNotifications.sendWhatsappMessage(
		                WhatsappEvent.Order_Delivered,
		                "en",
		                mobileNo,
		                Arrays.asList(userName, orderItemNameAndId)
		            );
		        } catch (Exception waEx) {
		            logger.error("Failed WhatsApp ORDER_DELIVERED for orderItemId={}", itemId, waEx);
		        }

		        try {
		            sendSmsMessageNotifications.sendSmsMessage(
		                SmsEvent.ORDER_DELIVERED,
		                "en",
		                mobileNo,
		                Arrays.asList(
		                    userName != null ? userName : "",
		                    orderItemNameAndId != null ? orderItemNameAndId : ""));
		        } catch (Exception smsEx) {
		            logger.error("Failed SMS ORDER_DELIVERED for orderItemId={}", itemId, smsEx);
		        }
		    }
		}

		return saved;
	}

	@Override
	@Transactional(readOnly = true)
	public List<OrderResponseDTO> listOrdersByUser(Long userId) {

		logger.info("listOrdersByUser called for userId=" + userId);
		List<OrderResponseDTO> responseList = new ArrayList<OrderResponseDTO>();
		List<Order> orders = orderRepository.findByUserIdOrderByOrderDateDesc(userId);

		if (orders == null || orders.isEmpty()) {
			logger.info("Orders not found for userId=" + userId);
			return responseList;
		}

		// DO NOT log entity directly
		logger.info("Total orders found=" + orders.size());

		for (Order o : orders) {

			OrderResponseDTO d = new OrderResponseDTO();
			d.setOrderId(o.getOrderId());
			d.setOrderNumber(o.getOrderNumber());

			// Order Date
			LocalDateTime dt = o.getOrderDate();
			if (dt != null) {
				d.setOrderDate(dt.toString());
			} else {
				d.setOrderDate(null);
			}

			// Order Status
			if (o.getOrderStatus() != null) {
				Long statusId = o.getOrderStatus().getStatusId();
				d.setOrderStatusId(statusId);

				Optional<OrderStatus> status = orderStatusRepository.findByStatusId(statusId);
				if (status.isPresent()) {
					d.setOrderStatusName(status.get().getStatusName());
				}
			}

			// Amount
			d.setTotalAmount(o.getTotalAmount());

			// Items
			List<OrderItemDTO> itemDtos = convertEntityToDto(o.getItems());
			d.setItems(itemDtos);

			// Payment Method
			if (o.getPaymentMethodId() != null) {
				d.setPaymentMethodId(o.getPaymentMethodId().toString());
			}

			responseList.add(d);
		}

		return responseList;
	}

	private List<OrderItemDTO> convertEntityToDto(List<OrderItem> items) {

		if (items == null || items.isEmpty()) {
			return new ArrayList<>();
		}

		List<OrderItemDTO> list = new ArrayList<>();
		Map<Long, String> hindiNames = hindiNamesByProductId(productIdsOf(items));

		for (OrderItem i : items) {
			OrderItemDTO dto = new OrderItemDTO();

			dto.setProductId(i.getProductId());
			dto.setProductName(i.getProductName());
			dto.setHindiName(hindiNames.get(i.getProductId()));
			dto.setOrderItemId(i.getOrderItemId());
			dto.setProductVariantId(i.getProductVariantId());
			dto.setWarehouseId(i.getWarehouseId());
			dto.setTotalPrice(i.getTotalPrice());
			dto.setInventoryId(i.getInventoryId());

			if (i.getInventoryId() != null) {
				inventoryRepository.findById(i.getInventoryId()).ifPresent(inv -> {
					dto.setImageURL1(inv.getImageUrl1());
					dto.setImageURL2(inv.getImageUrl2());
					dto.setImageURL3(inv.getImageUrl3());
					dto.setImage(inv.getImageUrl1());
				});
			}

			dto.setQuantity(i.getQuantity());
			dto.setUnitPrice(i.getUnitPrice());
			dto.setStatusName(i.getItemStatus() != null ? i.getItemStatus().getStatusName() : null);
			list.add(dto);
		}
		return list;
	}

	@Override
	@Transactional
	public OrderResponseDTO updateOrderStatus(Long orderId, Long toStatusId, Long changedBy) {

		if (orderId == null || toStatusId == null || changedBy == null) {
			throw new IllegalArgumentException("Order ID, status ID, and changedBy must not be null");// FIXME- changeby
																										// may be
																										// optional here
		}

		logger.info("Updating order status | orderId={}, toStatusId={}, changedBy={}", orderId, toStatusId, changedBy);

		OrderResponseDTO dto = new OrderResponseDTO();

		try {
			Order order = orderRepository.findByOrderId(orderId);// .orElseThrow(() -> new RuntimeException("Order not

			if (order == null) {
				logger.error("Order not found | orderId={}", orderId);
				throw new ResourceNotFoundException("Order not found with ID " + orderId);
			}

			Optional<OrderStatus> orderStatusOpt = orderStatusRepository.findByStatusId(toStatusId);
			if (!orderStatusOpt.isPresent()) {
				logger.error("Order status not found | statusId={}", toStatusId);
				throw new ResourceNotFoundException("Order status not found with ID " + toStatusId);
			}

			OrderStatus toStatus = orderStatusOpt.get();
			OrderStatus fromStatus = order.getOrderStatus();// 1, pending

			order.setOrderStatus(toStatus);
			order.setUpdatedAt(LocalDateTime.now());
			orderRepository.save(order);
			logger.info("Order status updated | orderId={}, fromStatus={}, toStatus={}", orderId,
					fromStatus != null ? fromStatus.getStatusName() : "null", toStatus.getStatusName());

			// Add history
			OrderStatusHistory history = new OrderStatusHistory();
			history.setOrder(order);
			history.setFromStatus(fromStatus);
			history.setToStatus(toStatus);
			history.setChangedAt(LocalDateTime.now());
			history.setChangedBy(changedBy);
			history.setSystemGenerated(false);
			orderStatusHistoryRepository.save(history);
			logger.info("Order status history saved | orderId={}", orderId);

		

			// Prepare response
			dto.setOrderId(order.getOrderId());
			dto.setOrderStatusId(toStatus.getStatusId());
			dto.setOrderDate(order.getOrderDate() != null ? order.getOrderDate().toString() : null);
			dto.setOrderNumber(order.getOrderNumber());
			dto.setTotalAmount(order.getTotalAmount());
			List<OrderItemDTO> orderitems = convertOrderItemEntityToDto(order.getItems());
			dto.setItems(orderitems);
			dto.setMessage("Order status updated");
		} catch (Exception e) {
			logger.error("Error updating order status for Order ID {}: {}", orderId, e.getMessage(), e);
			dto.setMessage("Failed to update order status: " + e.getMessage());
			throw e;
		}

		return dto;
	}

	@Transactional
	public OrderItem updateOrderItemStatus(Long orderItemId, Long statusId, Long changedBy) {
		if (orderItemId == null || statusId == null || changedBy == null) {
			throw new IllegalArgumentException("orderItemId, statusId, and changedBy must not be null");
		}

		logger.info("Updating order item status | orderItemId={}, statusId={}, changedBy={}", orderItemId, statusId,
				changedBy);

		OrderItem item = orderItemRepository.findByOrderItemId(orderItemId);
		if (item == null) {
			logger.error("OrderItem not found | orderItemId={}", orderItemId);
			throw new ResourceNotFoundException("Order item not found with ID " + orderItemId);
		}

		OrderItemStatus status = orderItemStatusRepository.findByStatusId(statusId);
		if (status == null) {
			logger.error("OrderItemStatus not found | statusId={}", statusId);
			throw new ResourceNotFoundException("Order item status not found with ID " + statusId);
		}

		item.setItemStatus(status);
		item.setUpdatedAt(LocalDateTime.now());

		OrderItem savedItem = orderItemRepository.save(item);
		logger.info("OrderItem status updated successfully | orderItemId={}, statusId={}", orderItemId, statusId);

		return savedItem;
	}

	private List<OrderItemDTO> convertOrderItemEntityToDto(List<OrderItem> items) {
		List<OrderItemDTO> list = new ArrayList<>();
		for (OrderItem oi : items) {
			OrderItemDTO dto = new OrderItemDTO();
			dto.setOrderItemId(oi.getOrderItemId());
		}
		return list;
	}

	@Override
	@Transactional
	public void cancelOrder(Long orderId, String reason, Long cancelledBy) {
		Order order = orderRepository.findByOrderId(orderId);// .orElseThrow(() -> new RuntimeException("Order not
																// found"));
		if (order == null) {
			throw new EntityNotFoundException("Order not found");
		}
		order.setIsCancelled(true);
		order.setCancelledReason(reason);
		order.setCancelledAt(LocalDateTime.now());
		orderRepository.save(order);
		// Add history if needed
	}

	@Override
	public Long countTotalConfirmedOrder(Long CONFIRMED_ORDER_STATUS_ID) {

		Long countByOrderStatusId = orderRepository.countByOrderStatus_StatusId(CONFIRMED_ORDER_STATUS_ID);
		return countByOrderStatusId;
	}

	@Override
	public BigDecimal getTotalSaleAmount(Long statusId1,Long statusId2, String compQuery) {
		logger.info("compQuery is: {}", compQuery);

	
//		String sql = "SELECT SUM(o.total_amount) AS total_sale " + "FROM tbl_orders o "
//				+ "LEFT JOIN tbl_shg_registration_details sr ON o.seller_id = sr.shg_group_code "
//				+ "LEFT JOIN demography d ON d.demographyid = sr.district_id "
//				+ "LEFT JOIN demography dm ON dm.demographyid = sr.block_id " + "WHERE o.order_status_id = " + statusId
//				+ " " + compQuery;
		
		String sql = "SELECT SUM(o.total_price) AS total_sale "
		        + "FROM tbl_order_items o "
		        + " LEFT JOIN tbl_shg_registration_details sr "
		        + " ON CAST(o.seller_id AS CHAR) = sr.shg_group_code "
		        + "LEFT JOIN demography d ON d.demographyid = sr.district_id "
		        + "LEFT JOIN demography dm ON dm.demographyid = sr.block_id "
		        + "WHERE o.item_status_id IN (" + statusId1 + ", " + statusId2 + ") "
		        + compQuery;
		
		BigDecimal totalSale = jdbcTemplate.queryForObject(sql, BigDecimal.class);
		return totalSale != null ? totalSale : BigDecimal.ZERO;
	}

	@Override
	public List<Order> getConfirmOrders(Long statusId) {

		try {
			List<Order> byStatusIdWithItems = orderRepository.findByStatusId(statusId);
			logger.info("confirm order list ...  " + byStatusIdWithItems);
			return byStatusIdWithItems;

		} catch (Exception ex) {
			logger.error("Error fetching orders for status ID {}:", statusId, ex);
			throw new RuntimeException("Failed to retrieve orders by status.", ex);
		}
	}

//	@Override
//	public List<ConversionDTO> getConversionStats(String compQuery) {
//
//		logger.info("compQuery is: {}", compQuery);
//		String sql = "SELECT action_name, total_count FROM ("
//				+ " SELECT 'Add to Cart' AS action_name, (SELECT COUNT(*) FROM tbl_cart) AS total_count "
//				+ " UNION ALL " + " SELECT 'Order Placed', (SELECT COUNT(*) FROM tbl_orders o "
//				+ " LEFT JOIN tbl_shg_registration_details sr ON o.seller_id = sr.shg_group_code "
//				+ " LEFT JOIN demography d ON d.demographyid = sr.district_id "
//				+ " LEFT JOIN demography dm ON dm.demographyid = sr.block_id " + " WHERE o.order_status_id = 2 "
//				+ compQuery + ") " + " UNION ALL " + " SELECT 'Cancel Order', (SELECT COUNT(*) FROM tbl_orders o "
//				+ " LEFT JOIN tbl_shg_registration_details sr ON o.seller_id = sr.shg_group_code "
//				+ " LEFT JOIN demography d ON d.demographyid = sr.district_id "
//				+ " LEFT JOIN demography dm ON dm.demographyid = sr.block_id " + " WHERE o.order_status_id = 6 "
//				+ compQuery + ") " + " UNION ALL " + " SELECT 'Return Order', (SELECT COUNT(*) FROM tbl_orders o "
//				+ " LEFT JOIN tbl_shg_registration_details sr ON o.seller_id = sr.shg_group_code "
//				+ " LEFT JOIN demography d ON d.demographyid = sr.district_id "
//				+ " LEFT JOIN demography dm ON dm.demographyid = sr.block_id " + " WHERE o.order_status_id = 7 "
//				+ compQuery + ") " + " UNION ALL " + " SELECT 'Pending Order', (SELECT COUNT(*) FROM tbl_orders o "
//				+ " LEFT JOIN tbl_shg_registration_details sr ON o.seller_id = sr.shg_group_code "
//				+ " LEFT JOIN demography d ON d.demographyid = sr.district_id "
//				+ " LEFT JOIN demography dm ON dm.demographyid = sr.block_id " + " WHERE o.order_status_id = 1 "
//				+ compQuery + ") " + ") AS result";
//
//		List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
//
//		return rows.stream().map(row -> new ConversionDTO(row.get("action_name").toString(),
//				((Number) row.get("total_count")).longValue())).collect(Collectors.toList());
//	}
//	
//	@Override
//	public List<ConversionDTO> getConversionStats(String compQuery) {
//
//	    logger.info("compQuery is: {}", compQuery);
//
//	    if (compQuery == null) {
//	        compQuery = "";
//	    }
//
//	    String sql = "SELECT s.status_name AS action_name, COUNT(*) AS total_count "
//	            + "FROM tbl_order_items oi "
//	            + "LEFT JOIN mst_order_item_status s ON oi.item_status_id = s.status_id "
//	            + "LEFT JOIN tbl_shg_registration_details sr "
//	            + "   ON CAST(oi.seller_id AS CHAR) = sr.shg_group_code "
//	            + "LEFT JOIN demography d ON d.demographyid = sr.district_id "
//	            + "LEFT JOIN demography dm ON dm.demographyid = sr.block_id "
//	            + "WHERE 1=1 "
//	            + compQuery
//	            + " GROUP BY s.status_name";
//
//	    logger.info("Final SQL: {}", sql);
//
//	    List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
//
//	    return rows.stream()
//	            .map(row -> new ConversionDTO(
//	                    row.get("action_name").toString(),
//	                    ((Number) row.get("total_count")).longValue()))
//	            .collect(Collectors.toList());
//	}
	@Override
	public List<ConversionDTO> getConversionStats(String compQuery) {

	    logger.info("compQuery is: {}", compQuery);

	    if (compQuery == null) {
	        compQuery = "";
	    }

	    // Warehouse filter uses alias o.*; cart subquery needs c.warehouse_id
	    String cartCompQuery = compQuery.replace("o.warehouse_id", "c.warehouse_id");

	    String sql = "SELECT action_name, total_count FROM ("

	            + " SELECT 'Add to Cart' AS action_name, "
	            + " (SELECT COUNT(*) FROM tbl_cart c "
	            + " LEFT JOIN tbl_shg_registration_details sr "
	            + "   ON CAST(c.supplier_id AS CHAR) = sr.shg_group_code "
	            + " LEFT JOIN demography d ON d.demographyid = sr.district_id "
	            + " LEFT JOIN demography dm ON dm.demographyid = sr.block_id "
	            + " WHERE COALESCE(c.is_active, 1) = 1 "
	            + cartCompQuery + ") AS total_count "

	            + " UNION ALL "

	            + " SELECT 'Order Placed', "
	            + " (SELECT COUNT(*) FROM tbl_order_items o "
	            + " LEFT JOIN tbl_shg_registration_details sr "
	            + "   ON CAST(o.seller_id AS CHAR) = sr.shg_group_code "
	            + " LEFT JOIN demography d ON d.demographyid = sr.district_id "
	            + " LEFT JOIN demography dm ON dm.demographyid = sr.block_id "
	            + " WHERE o.item_status_id in(2,6) "
	            + compQuery + ") "

	            + " UNION ALL "

	            + " SELECT 'Deliver Order', "
	            + " (SELECT COUNT(*) FROM tbl_order_items o "
	            + " LEFT JOIN tbl_shg_registration_details sr "
	            + "   ON CAST(o.seller_id AS CHAR) = sr.shg_group_code "
	            + " LEFT JOIN demography d ON d.demographyid = sr.district_id "
	            + " LEFT JOIN demography dm ON dm.demographyid = sr.block_id "
	            + " WHERE o.item_status_id = 6 "
	            + compQuery + ") "

	            + " UNION ALL "

	            + " SELECT 'Return Order', "
	            + " (SELECT COUNT(*) FROM tbl_order_items o "
	            + " LEFT JOIN tbl_shg_registration_details sr "
	            + "   ON CAST(o.seller_id AS CHAR) = sr.shg_group_code "
	            + " LEFT JOIN demography d ON d.demographyid = sr.district_id "
	            + " LEFT JOIN demography dm ON dm.demographyid = sr.block_id "
	            + " WHERE o.item_status_id = 8 "
	            + compQuery + ") "

	            + " UNION ALL "

	            + " SELECT 'Cancel Order', "
	            + " (SELECT COUNT(*) FROM tbl_order_items o "
	            + " LEFT JOIN tbl_shg_registration_details sr "
	            + "   ON CAST(o.seller_id AS CHAR) = sr.shg_group_code "
	            + " LEFT JOIN demography d ON d.demographyid = sr.district_id "
	            + " LEFT JOIN demography dm ON dm.demographyid = sr.block_id "
	            + " WHERE o.item_status_id = 9 "
	            + compQuery + ") "

	            + " UNION ALL "

	            + " SELECT 'Pending Order', "
	            + " (SELECT COUNT(*) FROM tbl_order_items o "
	            + " LEFT JOIN tbl_shg_registration_details sr "
	            + "   ON CAST(o.seller_id AS CHAR) = sr.shg_group_code "
	            + " LEFT JOIN demography d ON d.demographyid = sr.district_id "
	            + " LEFT JOIN demography dm ON dm.demographyid = sr.block_id "
	            + " WHERE o.item_status_id = 1 "
	            + compQuery + ") "

	            + ") AS result";

	    logger.info("Final SQL: {}", sql);

	    List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);

	    return rows.stream()
	            .map(row -> new ConversionDTO(
	                    row.get("action_name").toString(),
	                    ((Number) row.get("total_count")).longValue()))
	            .collect(Collectors.toList());
	}
	
	private static final RowMapper<OrderDetailDTO> ORDER_DETAIL_MAPPER = new RowMapper<OrderDetailDTO>() {
		@Override
		public OrderDetailDTO mapRow(ResultSet rs, int rowNum) throws SQLException {

			Long sNo = (long) rowNum + 1;

			String orderNumber = rs.getString("order_number");

			BigDecimal amount = rs.getBigDecimal("amount");

			String reason = rs.getString("reason");

			return new OrderDetailDTO(sNo, orderNumber, amount, reason);
		}
	};

	@Override
	public List<OrderDetailDTO> getTotalOrders(String compQuery) {
		try {
			if (compQuery == null) {
				compQuery = "";
			}
			logger.info("compQuery is: {}", compQuery);

			String sql = "SELECT or.order_number, " + "       or.total_amount AS amount, "
					+ "       CAST(NULL AS CHAR) AS reason " + "FROM tbl_orders or "
					+ "LEFT JOIN tbl_shg_registration_details sr ON or.seller_id = sr.shg_group_code "
					+ "LEFT JOIN demography d ON d.demographyid = sr.district_id "
					+ "LEFT JOIN demography dm ON dm.demographyid = sr.block_id " + "WHERE 1=1 " + compQuery + " "
					+ "AND or.order_status_id = 2 " + "ORDER BY or.created_at DESC";

			List<OrderDetailDTO> orders = jdbcTemplate.query(sql, ORDER_DETAIL_MAPPER);
			return orders != null ? orders : new ArrayList<>();

		} catch (Exception ex) {
			logger.error("Error fetching total orders with compQuery: {}", compQuery, ex);
			throw new RuntimeException("Failed to retrieve total orders.", ex);
		}
	}

	@Override
	public List<OrderDetailDTO> getCancelledOrders(String compQuery) {
		try {

			// Prevent SQL issues when compQuery is null
			if (compQuery == null) {
				compQuery = "";
			}
			logger.info("compQuery is: {}", compQuery);
			String sql = "SELECT or.order_number, " + "       or.total_amount AS amount, "
					+ "       or.cancelled_reason AS reason " + "FROM tbl_orders or "
					+ "LEFT JOIN tbl_shg_registration_details sr ON or.seller_id = sr.shg_group_code "
					+ "LEFT JOIN demography d ON d.demographyid = sr.district_id "
					+ "LEFT JOIN demography dm ON dm.demographyid = sr.block_id " + "WHERE 1=1 " + compQuery + " "
					+ "AND or.order_status_id = 6 " + "ORDER BY or.updated_at DESC";

			return jdbcTemplate.query(sql, ORDER_DETAIL_MAPPER);

		} catch (Exception ex) {
			logger.error("Error fetching cancelled orders with compQuery {}:", compQuery, ex);
			throw new RuntimeException("Failed to retrieve cancelled orders.", ex);
		}
	}

	@Override
	public List<OrderDetailDTO> getReturnedOrders(String compQuery) {
		try {
			if (compQuery == null) {
				compQuery = "";
			}
			logger.info("compQuery is: {}", compQuery);
			String sql = "SELECT or.order_number, or.total_amount AS amount, or.cancelled_reason AS reason "
					+ "FROM tbl_orders or "
					+ "LEFT JOIN tbl_shg_registration_details sr ON or.seller_id = sr.shg_group_code "
					+ "LEFT JOIN demography d ON d.demographyid = sr.district_id "
					+ "LEFT JOIN demography dm ON dm.demographyid = sr.block_id " + "WHERE or.order_status_id = 7 "
					+ compQuery + " ORDER BY or.updated_at DESC";

			return jdbcTemplate.query(sql, ORDER_DETAIL_MAPPER);

		} catch (Exception ex) {
			logger.error("Error fetching returned orders: {}", ex.getMessage(), ex);
			throw new RuntimeException("Failed to retrieve returned orders.", ex);
		}
	}

	@Override
	public List<OrderDetailDTO> getShgTotalOrders(Long sHGCODE) {
		try {
			String sql = "SELECT order_number, total_amount AS amount, CAST(NULL AS CHAR) AS reason "
					+ "FROM tbl_orders WHERE order_status_id = 2 AND seller_id = ? " + "ORDER BY created_at DESC";
			return jdbcTemplate.query(sql, ORDER_DETAIL_MAPPER, sHGCODE);

		} catch (Exception ex) {
			logger.error("Error fetching total orders for SHG {}:", sHGCODE, ex);
			throw new RuntimeException("Failed to retrieve total orders by SHG.", ex);
		}
	}

	// 2. Get Cancelled Orders Detail (Status 6)

	@Override
	public List<OrderDetailDTO> getShgCancelledOrders(Long sHGCODE) {
		try {
			String sql = "SELECT order_number, total_amount AS amount, cancelled_reason AS reason "
					+ "FROM tbl_orders  WHERE order_status_id = 6 AND seller_id = ? " + "ORDER BY updated_at DESC";
			return jdbcTemplate.query(sql, ORDER_DETAIL_MAPPER, sHGCODE);

		} catch (Exception ex) {
			logger.error("Error fetching cancelled orders for SHG {}:", sHGCODE, ex);
			throw new RuntimeException("Failed to retrieve cancelled orders by SHG.", ex);
		}
	}

	// 3. Get Returned Orders Detail (Status 7)
	@Override
	public List<OrderDetailDTO> getShgReturnedOrders(Long sHGCODE) {
		try {
			String sql = "SELECT order_number, total_amount AS amount, cancelled_reason AS reason "
					+ "FROM tbl_orders WHERE order_status_id = 7 AND seller_id = ? " + "ORDER BY updated_at DESC";
			return jdbcTemplate.query(sql, ORDER_DETAIL_MAPPER, sHGCODE);

		} catch (Exception ex) {
			logger.error("Error fetching returned orders for SHG {}:", sHGCODE, ex);
			throw new RuntimeException("Failed to retrieve returned orders by SHG.", ex);
		}
	}

	public long extractUser(String username) {
		if (username == null) {
			logger.error("Username is null");
			return 0L;
		}
		String cleanUsername = username.trim();

		if (cleanUsername.startsWith("!")) {
			cleanUsername = cleanUsername.substring(1);
		}

		String[] parts = cleanUsername.split("(?=\\d)");

		if (parts.length == 2) {
			// String prefix = parts[0];
			String numberPart = parts[1]; // 116420

			try {
				int shgId = Integer.parseInt(numberPart);
				return shgId;
			} catch (NumberFormatException e) {
				System.err.println("त्रुटि: संख्या भाग को Long में परिवर्तित नहीं किया जा सकता: " + numberPart);
				return 00;
			}

		} else {
			System.err.println("त्रुटि: स्ट्रिंग का फॉर्मेट अपेक्षित नहीं है: " + cleanUsername);
			return 00;
		}
	}

	@Override
	public ShgDashboardSummaryCountsDto getShgSpecificDashboardCounts() {

		String shgId = "SHG116420";
//						getCurrentShgId(); // SHG ID यहाँ प्राप्त की जाती है
		Long shgcode = extractUser(shgId);
		logger.info("Fetching dashboard counts for SHG={}", shgcode);
		ShgDashboardSummaryCountsDto counts = new ShgDashboardSummaryCountsDto();

		// 1. Total Sale Fetch करें (DashboardRepository का उपयोग करके)
		BigDecimal totalSale = orderRepository.getTotalSaleByShg(shgcode);
		counts.setTotalSale(totalSale != null ? totalSale : BigDecimal.ZERO);

		// 2. Order Counts Fetch करें (OrderRepository का उपयोग करके)
		counts.setTotalConfirmedCount(orderRepository.countByOrderStatusAndSellerId(STATUS_CONFIRMED_ID, shgcode));
		counts.setTotalCancelledCount(orderRepository.countByOrderStatusAndSellerId(STATUS_CANCELLED_ID, shgcode));
		counts.setTotalReturnedCount(orderRepository.countByOrderStatusAndSellerId(STATUS_RETURNED_ID, shgcode));

		return counts;
	}

	@Override
	public BigDecimal getSHGTotalSaleAmount( Long sHGCODE) {
//		BigDecimal totalSale = orderRepository.sumSHGTotalSaleAmountByStatusId( sHGCODE);
		String shgCode=sHGCODE.toString();
		BigDecimal totalSale = orderRepository.getTotalSaleAmount(shgCode);
		if (totalSale == null) {
			return BigDecimal.ZERO;
		}

		return totalSale;
	}

	@Override
	public List<ConversionDTO> getSHGConversionStats(Long sHGCODE) {
		String shgCode=sHGCODE.toString();
//		List<Object[]> data = orderRepository.getShgConversionStats(sHGCODE);
		List<Object[]> data = orderRepository.getConversionStats(shgCode);
		return data.stream().map(row -> new ConversionDTO(row[0].toString(), ((Number) row[1]).longValue()))
				.collect(Collectors.toList());
	}

	private Set<Long> productIdsOf(List<OrderItem> items) {
		Set<Long> productIds = new HashSet<>();
		if (items == null) {
			return productIds;
		}
		for (OrderItem item : items) {
			if (item != null && item.getProductId() != null) {
				productIds.add(item.getProductId());
			}
		}
		return productIds;
	}

	private Map<Long, String> hindiNamesByProductId(Collection<Long> productIds) {
		Map<Long, String> hindiNames = new HashMap<>();
		if (productIds == null || productIds.isEmpty()) {
			return hindiNames;
		}
		for (ProductMaster product : productMasterRepository.findAllById(productIds)) {
			if (product != null && product.getId() != null) {
				hindiNames.put(product.getId(), product.getProductNameHindi());
			}
		}
		return hindiNames;
	}

	private void enrichOrderItemsHindi(List<OrderItem> items) {
		if (items == null || items.isEmpty()) {
			return;
		}
		Map<Long, String> hindiNames = hindiNamesByProductId(productIdsOf(items));
		for (OrderItem item : items) {
			if (item != null) {
				item.setHindiName(hindiNames.get(item.getProductId()));
			}
		}
	}

}

//@Override
//@Transactional
//@Deprecated
//public OrderResponseDTO placeOrder(OrderRequestDTO request) {
//
//    logger.info("placeOrder called");
//
//    if (request == null || request.getUserId() == null) {
//        logger.error("Invalid order request: request or userId is null");
//        throw new IllegalArgumentException("Invalid order request");
//    }
//
//    try {
//        List<CartEntity> cartItems = cartRepository.findByUserId(request.getUserId());
//        if (cartItems == null) {
//            cartItems = new ArrayList<>();
//        }
//
//        cartItems = cartItems.stream()
//                .filter(CartEntity::getIsActive)
//                .collect(Collectors.toList());
//
//        if (cartItems.isEmpty()) {
//            throw new IllegalStateException("Cart is empty for user: " + request.getUserId());
//        }
//
//        OrderStatus defaultOrderStatus = orderStatusRepository.findByStatusId(1L)
//                .orElseThrow(() -> new IllegalStateException("Default order status not found"));
//
//        OrderItemStatus defaultItemStatus = orderItemStatusRepository.findByStatusId(1L);
//        if (defaultItemStatus == null) {
//            throw new IllegalStateException("Default order item status not found");
//        }
//
//        // 🔁 rest business logic SAME
//
//    } catch (Exception e) {
//        logger.error("Order placement failed | userId={}", request.getUserId(), e);
//        throw new RuntimeException("Unable to place order", e);
//    }
//}

