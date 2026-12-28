package com.mapit.sup.trade.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.repository.UserDepartmentRepository;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.OrderResponseDTO;
import com.mapit.sup.trade.dto.PageData;
import com.mapit.sup.trade.entity.CancellationReason;
import com.mapit.sup.trade.entity.Order;
import com.mapit.sup.trade.entity.OrderItem;
import com.mapit.sup.trade.order.entity.OrderItemCancellation;
import com.mapit.sup.trade.repository.OrderItemCancellationRepository;
import com.mapit.sup.trade.repository.WarehouseRepository;
import com.mapit.sup.trade.service.OrderService;

import jakarta.servlet.http.HttpServletRequest;

/**
 * 
 * @author Manoj Sethiya
 */
@RestController
@RequestMapping("/api/orders")
public class OrderController {

	/** Newest purchase requests first (null orderDate last). */
	private static final Comparator<OrderItem> NEWEST_ORDER_ITEM_FIRST = Comparator
			.comparing((OrderItem item) -> item.getOrder() != null ? item.getOrder().getOrderDate() : null,
					Comparator.nullsLast(Comparator.<LocalDateTime>reverseOrder()))
			.thenComparing(item -> item.getOrder() != null ? item.getOrder().getOrderId() : null,
					Comparator.nullsLast(Comparator.<Long>reverseOrder()))
			.thenComparing(OrderItem::getOrderItemId, Comparator.nullsLast(Long::compareTo));
	
	@Autowired
	UserDepartmentRepository userDepartmentRepository;
	
	@Autowired
	WarehouseRepository warehouseRepository;

	public static final Logger logger = LoggerFactory.getLogger(OrderController.class);

	private final OrderService orderService;

	public OrderController(OrderService orderService) {
		this.orderService = orderService;
	}
	
	@Autowired
	private OrderItemCancellationRepository orderItemCancellationRepository;
//
//	@PostMapping
//	public OrderResponseDTO placeOrder(@RequestBody OrderRequestDTO request) {
//		logger.info("placeOrder called with request: {}", request);
//		return orderService.placeOrder(request);
//	}

	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<OrderResponseDTO>> getOrder(@PathVariable Long id) {
		logger.info("getOrder called with id={}", id);

		if (id == null) {
			logger.error("Order ID is null");
			throw new IllegalArgumentException("Order ID is required");
		}

		OrderResponseDTO order = orderService.getOrder(id);
		return ResponseEntity.ok(ApiResponse.ok("Order fetched successfully", order));
	}

	@GetMapping("/user/{userId}")
	public ResponseEntity<ApiResponse<List<OrderResponseDTO>>> listOrders(@PathVariable Long userId) {

		logger.info("listOrders called for userId={}", userId);
		if (userId == null) {
			logger.error("User ID is null");
			throw new IllegalArgumentException("User ID is required");
		}

		List<OrderResponseDTO> list = orderService.listOrdersByUser(userId);
		if (list == null || list.isEmpty()) {
			return ResponseEntity.ok(ApiResponse.ok("No orders found for user", list));
		}
		return ResponseEntity.ok(ApiResponse.ok("Orders fetched successfully", list));
	}

	@PutMapping("/updateOrderItemStatus")
	public ResponseEntity<ApiResponse<OrderItem>> updateOrderItemStatus(@RequestBody OrderItem orderItem) {
		logger.info("updateOrderItemStatus called");

		if (orderItem == null || orderItem.getOrderItemId() == null) {
			logger.error("OrderItem or OrderItemId is null");
			throw new IllegalArgumentException("OrderItem and OrderItemId are required");
		}

		try {
			OrderItem updated = orderService.updateOrderItemStatus(orderItem);
			return ResponseEntity.ok(ApiResponse.ok("Order item status updated successfully", updated));
		} catch (Exception e) {
			logger.error("Error updating order item status for orderItemId={}", orderItem.getOrderItemId(), e);
			throw e;
		}
	}

	@GetMapping("/getAllOrders")
	public ResponseEntity<ApiResponse<PageData<Order>>> getAllOrders(
			@RequestParam Map<String, String> params) {
		logger.info("getAllOrders called");

	

	    String search = params.getOrDefault("sSearch", "").trim();
		String orderStatus = params.getOrDefault("orderStatus", "");
		String itemStatus = params.getOrDefault("itemStatus", "");
		
		int start = Integer.parseInt(params.getOrDefault("iDisplayStart", "0"));
		int length = Integer.parseInt(params.getOrDefault("iDisplayLength", "10"));

		
		System.out.println(orderStatus + "," + itemStatus);

		List<Order> allOrders = orderService.getAllOrders();
		if (allOrders == null) {
			allOrders = new ArrayList<>();
		}

//		List<Order> filteredOrders = allOrders.stream()
//				// Filter by orderStatus
//				.filter(o -> orderStatus.isEmpty() || (o.getOrderStatus() != null
//						&& String.valueOf(o.getOrderStatus().getStatusId()).equals(orderStatus)))
//				// Filter by itemStatus (any item in order matches)
//				.filter(o -> itemStatus.isEmpty() || (o.getItems() != null && o.getItems().stream()
//						.anyMatch(item -> item.getItemStatus() != null
//								&& String.valueOf(item.getItemStatus().getStatusId()).equals(itemStatus))))
//				  .filter(o -> search.isEmpty() || 
//				            o.getOrderNumber().toLowerCase().contains(search.toLowerCase()) ||
//				            String.valueOf(o.getUserId()).contains(search)
//				        )
//				.collect(Collectors.toList());
		
		// =============================
		// 1️⃣ Filter Orders First
		// =============================
		List<Order> filteredOrders = allOrders.stream()
		        .filter(o -> orderStatus.isEmpty() ||
		                (o.getOrderStatus() != null &&
		                 String.valueOf(o.getOrderStatus().getStatusId()).equals(orderStatus)))
//		        .filter(o -> search.isEmpty() ||
//		                o.getOrderNumber().toLowerCase().contains(search.toLowerCase()) ||
//		                String.valueOf(o.getUserId()).contains(search))
		        .collect(Collectors.toList());


		// =============================
		// 2️⃣ Flatten Items Item-Wise
		// =============================
		List<OrderItem> allItems = filteredOrders.stream()
		        .filter(o -> o.getItems() != null)
		        .flatMap(o -> o.getItems().stream())
		        .collect(Collectors.toList());


		// =============================
		// 3️⃣ Filter Items by itemStatus
		// =============================


		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		List<OrderItem> filteredItems = allItems.stream()
				.filter(item ->

						// Item Status Filter
						(itemStatus == null || itemStatus.isEmpty() ||
								(item.getItemStatus() != null &&
										String.valueOf(item.getItemStatus().getStatusId()).equals(itemStatus)))

						&&
								(search == null || search.isEmpty() ||

										String.valueOf(item.getOrder().getOrderId()).contains(search)

										||

										item.getOrder().getOrderNumber().toLowerCase()
												.contains(search.toLowerCase())

										||

										(item.getProductName() != null &&
												item.getProductName().toLowerCase()
														.contains(search.toLowerCase()))

										||

										item.getOrder().getOrderDate()
												.format(formatter)
												.contains(search)

										||
										 item.getBatchNo()!= null && item.getBatchNo().contains(search)
								)
				)
				.sorted(NEWEST_ORDER_ITEM_FIRST)
				.collect(Collectors.toList());



				
		 
//		int totalRecords = allOrders.size();           // before filters
//		int totalDisplayRecords = filteredOrders.size(); // after filters
		int totalDisplayRecords = filteredItems.size(); // item wise filtered

		
		int end = Math.min(start + length, filteredItems.size());

		List<OrderItem> paginatedItems =
		        start > end ? Collections.emptyList()
		                    : filteredItems.subList(start, end);
		   

		        Map<Long, Order> groupedOrders = new LinkedHashMap<>();

//		        for (OrderItem item : paginatedItems) {
//
//		            Order originalOrder = item.getOrder();
//
//		            if (!groupedOrders.containsKey(originalOrder.getOrderId())) {
//
//		                Order newOrder = new Order();
//		                BeanUtils.copyProperties(originalOrder, newOrder);
//		                newOrder.setItems(new ArrayList<>());
//
//		                groupedOrders.put(originalOrder.getOrderId(), newOrder);
//		            }
//
//		            groupedOrders.get(originalOrder.getOrderId())
//		                         .getItems()
//		                         .add(item);
//		        }
		        for (OrderItem item : paginatedItems) {

		            // =========================
		            // Cancellation Reason Logic
		            // =========================
		            if (item.getItemStatus() != null
		                    && item.getItemStatus().getStatusId() == 9) {//9 ->cancelled

		                Optional<OrderItemCancellation> optionalCancellation =
		                        orderItemCancellationRepository
		                                .findByOrderItem_OrderItemId(item.getOrderItemId());

		                if (optionalCancellation.isPresent()) {

		                    OrderItemCancellation cancellation =
		                            optionalCancellation.get();

		                    if (cancellation.getCancellationReasonMaster() != null) {

		                        CancellationReason reason =
		                                cancellation.getCancellationReasonMaster();

		                        // If reason = Other
		                        if (Boolean.TRUE.equals(reason.getIsOther())) {

		                            item.setCancellationReasonText(
		                                    cancellation.getOtherReasonText());

		                        } else {

		                            item.setCancellationReasonText(
		                                    reason.getReasonText());
		                        }
		                    }
		                }
		            }

		            Order originalOrder = item.getOrder();

		            if (!groupedOrders.containsKey(originalOrder.getOrderId())) {

		                Order newOrder = new Order();
		                BeanUtils.copyProperties(originalOrder, newOrder);
		                newOrder.setItems(new ArrayList<>());

		                groupedOrders.put(originalOrder.getOrderId(), newOrder);
		            }

		            groupedOrders.get(originalOrder.getOrderId())
		                    .getItems()
		                    .add(item);
		        }



		return ResponseEntity.ok(ApiResponse.ok("Orders fetched successfully",
				PageData.ofDisplay(new ArrayList<>(groupedOrders.values()), totalDisplayRecords, start, length)));
	}

	//****************************getallorderitems*********************************
	@GetMapping("/getAllOrderItems")
	public ResponseEntity<ApiResponse<PageData<Order>>> getAllOrderItems(
			@RequestParam Map<String, String> params, HttpServletRequest request) {
		logger.info("getAllOrders called");
		
		String userIdStr = params.getOrDefault("userId", "").trim();
	    String role = params.getOrDefault("role", "").trim();
	    
	    logger.info("user id is {}", userIdStr);
	    logger.info("user role is {}", role);
	    
	    Long userId = null;
	    if (!userIdStr.isEmpty()) {
	        userId = Long.parseLong(userIdStr);
	    }
        
	    Long officeId= userDepartmentRepository.findOfficeIdByUserId(userId);
	    logger.info("user office id is {}", officeId);
	    
	    Long warehouseId = warehouseRepository.findWarehouseIdbyOfficeId(officeId);
	    logger.info("warehouse id is {}", warehouseId);
	

	    String search = params.getOrDefault("sSearch", "").trim();
		String orderStatus = params.getOrDefault("orderStatus", "");
		String itemStatus = params.getOrDefault("itemStatus", "");
		
		int start = Integer.parseInt(params.getOrDefault("iDisplayStart", "0"));
		int length = Integer.parseInt(params.getOrDefault("iDisplayLength", "10"));

		
		System.out.println(orderStatus + "," + itemStatus);

		List<OrderItem> allOrders = orderService.getAllOrderItems(warehouseId);
		if (allOrders == null) {
			allOrders = new ArrayList<>();
		}

		
		// =============================
		// 1️⃣ Filter by orderStatus AND itemStatus AND search
		// =============================
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		List<OrderItem> filteredItems = allOrders.stream()
		    .filter(item ->
		        // Order Status Filter
		        (orderStatus == null || orderStatus.isEmpty() ||
		            (item.getOrder().getOrderStatus() != null &&
		             String.valueOf(item.getOrder().getOrderStatus().getStatusId()).equals(orderStatus)))
		        &&
		        // Item Status Filter
		        (itemStatus == null || itemStatus.isEmpty() ||
		            (item.getItemStatus() != null &&
		             String.valueOf(item.getItemStatus().getStatusId()).equals(itemStatus)))
		        &&
		        // Search Filter
		        (search == null || search.isEmpty() ||
		            String.valueOf(item.getOrder().getOrderId()).contains(search) ||
		            item.getOrder().getOrderNumber().toLowerCase().contains(search.toLowerCase()) ||
		            (item.getProductName() != null &&
		             item.getProductName().toLowerCase().contains(search.toLowerCase())) ||
		            item.getOrder().getOrderDate().format(formatter).contains(search) ||
		            (item.getBatchNo() != null && item.getBatchNo().contains(search))
		        )
		    )
		    .sorted(NEWEST_ORDER_ITEM_FIRST)
		    .collect(Collectors.toList());

		int totalDisplayRecords = filteredItems.size();
		int end = Math.min(start + length, filteredItems.size());
		List<OrderItem> paginatedItems = start > end
		    ? Collections.emptyList()
		    : filteredItems.subList(start, end);

		// Group paginated items back by order
		Map<Long, Order> groupedOrders = new LinkedHashMap<>();
		for (OrderItem item : paginatedItems) {
		    Order originalOrder = item.getOrder();
		    if (!groupedOrders.containsKey(originalOrder.getOrderId())) {
		        Order newOrder = new Order();
		        BeanUtils.copyProperties(originalOrder, newOrder);
		        newOrder.setItems(new ArrayList<>());
		        groupedOrders.put(originalOrder.getOrderId(), newOrder);
		    }
		    groupedOrders.get(originalOrder.getOrderId()).getItems().add(item);
		}

		return ResponseEntity.ok(ApiResponse.ok("Order items fetched successfully",
				PageData.ofDisplay(new ArrayList<>(groupedOrders.values()), totalDisplayRecords, start, length)));
	}

	//*****************************************************************************
	
	@PutMapping("/{orderId}/status/{statusId}")
	public ResponseEntity<ApiResponse<OrderResponseDTO>> updateStatus(@PathVariable Long orderId,
			@PathVariable Long statusId, @RequestParam Long changedBy) {
		logger.info("updateStatus called | orderId={}, statusId={}, changedBy={}", orderId, statusId, changedBy);

		if (orderId == null || statusId == null || changedBy == null) {
			logger.error("Invalid parameters for updateStatus");
			throw new IllegalArgumentException("orderId, statusId and changedBy are required");
		}

		try {
			OrderResponseDTO updated = orderService.updateOrderStatus(orderId, statusId, changedBy);
			return ResponseEntity.ok(ApiResponse.ok("Order status updated successfully", updated));
		} catch (Exception e) {
			logger.error("Error updating order status for orderId={}", orderId, e);
			throw e;
		}
	}
}
