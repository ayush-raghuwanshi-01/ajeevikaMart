package com.mapit.sup.trade.order.serviceimpl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.exception.EntityNotFoundException;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.trade.dto.ProcessedBy;
import com.mapit.sup.trade.entity.CancellationReason;
import com.mapit.sup.trade.entity.Customer;
import com.mapit.sup.trade.entity.Invoice;
import com.mapit.sup.trade.entity.InvoiceItem;
import com.mapit.sup.trade.entity.Order;
import com.mapit.sup.trade.entity.OrderItem;
import com.mapit.sup.trade.entity.OrderItemStatus;
import com.mapit.sup.trade.entity.OrderStatus;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.enums.WhatsappEvent;
import com.mapit.sup.trade.order.dto.CancellationItemDto;
import com.mapit.sup.trade.order.dto.CancellationResponseDTO;
import com.mapit.sup.trade.order.dto.CreateOrderCancellationRequest;
import com.mapit.sup.trade.order.dto.ItemCancelDetail;
import com.mapit.sup.trade.order.dto.PartialCancellationRequest;
import com.mapit.sup.trade.order.entity.OrderCancellation;
import com.mapit.sup.trade.order.entity.OrderItemCancellation;
import com.mapit.sup.trade.order.service.OrderCancellationService;
import com.mapit.sup.trade.repository.CancellationReasonRepository;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.repository.InventoryRepository;
import com.mapit.sup.trade.repository.InvoiceItemRepository;
import com.mapit.sup.trade.repository.InvoiceRepository;
import com.mapit.sup.trade.repository.OrderCancellationRepository;
import com.mapit.sup.trade.repository.OrderItemCancellationRepository;
import com.mapit.sup.trade.repository.OrderItemRepository;
import com.mapit.sup.trade.repository.OrderItemStatusRepository;
import com.mapit.sup.trade.repository.OrderRepository;
import com.mapit.sup.trade.repository.OrderStatusRepository;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.trade.service.SendWhatsappMessageNotifications;

/**
 * 
 * @author Manoj Sethiya
 */
@Service
public class OrderCancellationServiceImpl implements OrderCancellationService {

	public static final Logger logger = LoggerFactory.getLogger(OrderCancellationServiceImpl.class);

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private OrderItemRepository orderItemRepository;

	@Autowired
	private OrderCancellationRepository orderCancellationRepository;

	@Autowired
	private OrderItemCancellationRepository orderItemCancelRepository;

	@Autowired
	private OrderItemStatusRepository orderItemStatusRepository;

	@Autowired
	private OrderStatusRepository orderStatusRepository;

	@Autowired
	private InventoryRepository inventoryRepository;
	
	@Autowired
	private CommonService commonService;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	@Autowired
	private	InvoiceRepository invoiceRepository;
	
	@Autowired
	private	InvoiceItemRepository invoiceItemRepository;
	
	@Autowired
	private CancellationReasonRepository cancellationReasonRepository;

	
	@Autowired
	SendWhatsappMessageNotifications sendWhatsappMessageNotifications;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;

	public static final String CANCELLED = "cancelled";
	
	private static final Logger log = LoggerFactory.getLogger(OrderCancellationServiceImpl.class);

	private CancellationResponseDTO mapToResponse(OrderCancellation cancellation) {
		return new CancellationResponseDTO(cancellation.getCancellationId(), cancellation.getCancellationStatus(),
				cancellation.getIsRefundable(), cancellation.getCreatedAt());
	}

//	public OrderCancellationServiceImpl(OrderRepository orderRepository, OrderItemRepository orderItemRepository,
//			OrderCancellationRepository cancellationRepository, OrderItemCancellationRepository itemCancelRepository,
//			OrderItemStatusRepository orderItemStatusRepository) {
//		super();
//		this.orderRepository = orderRepository;
//		this.orderItemRepository = orderItemRepository;
//		this.orderCancellationRepository = cancellationRepository;
//		this.orderItemCancelRepository = itemCancelRepository;
//		this.orderItemStatusRepository = orderItemStatusRepository;
//	}

	// ================================
	// HELPER METHOD TO GET ITEM STATUS
	// ================================
	private OrderItemStatus getStatus(String statusName) {

		if (statusName == null || statusName.trim().isEmpty()) {
			logger.error("OrderItemStatus name is null or empty");
			throw new IllegalArgumentException("OrderItemStatus name cannot be null or empty");
		}

//		try {
		OrderItemStatus status = orderItemStatusRepository.findByStatusName(statusName);

		if (status == null) {
			logger.error("OrderItemStatus '{}' not found in DB", statusName);
			throw new EntityNotFoundException("OrderItemStatus not found: " + statusName);
		}

		return status;

//		} catch (Exception ex) {
//			logger.error("Error fetching OrderItemStatus '{}'", statusName, ex);
//			throw new RuntimeException("Failed to fetch OrderItemStatus: " + statusName, ex);
//		}
	}

	// ================================
	// HELPER METHOD TO GET ORDER STATUS
	// ================================
	private OrderStatus getOrderStatus(String statusName) {

		if (statusName == null || statusName.trim().isEmpty()) {
			logger.error("OrderStatus name is null or empty");
			throw new IllegalArgumentException("OrderStatus name cannot be null or empty");
		}

//		try {
		OrderStatus status = orderStatusRepository.findByStatusName(statusName);

		if (status == null) {
			logger.error("OrderStatus '{}' not found in DB", statusName);
			throw new EntityNotFoundException("OrderStatus not found: " + statusName);
		}

		return status;

//		} catch (Exception ex) {
//			logger.error("Error fetching OrderStatus '{}'", statusName, ex);
//			throw new RuntimeException("Failed to fetch OrderStatus: " + statusName, ex);
//		}
	}

	// ================================
	// FULL ORDER CANCELLATION
	// ================================
	@Override
	@Transactional
	public CancellationResponseDTO cancelFullOrder(CreateOrderCancellationRequest req) {

		if (req == null || req.getOrderId() == null) {
			throw new IllegalArgumentException("cancelFullOrder - Cancellation request or orderId is null");
		}

		logger.info("Full order cancellation request received for orderId={}", req.getOrderId());

//		try {
		Order order = orderRepository.findByOrderId(req.getOrderId());
		if (order == null) {
			throw new EntityNotFoundException("Order not found with ID: " + req.getOrderId());
		}

		if (order.getItems() == null || order.getItems().isEmpty()) {
			throw new RuntimeException("Order has no items to cancel");
		}

		// 🚫 Block cancellation if any item shipped or delivered
		boolean shipped = order.getItems().stream().anyMatch(
				i -> i.getItemStatus() != null && ("shipped".equalsIgnoreCase(i.getItemStatus().getStatusName())
						|| "delivered".equalsIgnoreCase(i.getItemStatus().getStatusName())));

		if (shipped) {
			throw new RuntimeException("Order cannot be cancelled, items already shipped or delivered");
		}

		// Create main cancellation record
//		OrderCancellation cancellation = createOrderCancellation(order, req.getCancelledBy(), req.getReason());
		OrderCancellation cancellation = createOrderCancellation(
		        order,
		        req.getCancelledBy(),
		        req.getReasonId(),
		        req.getOtherReason()
		);


		OrderItemStatus cancelledItemStatus = getStatus(CANCELLED);
		OrderStatus cancelledOrderStatus = getOrderStatus(CANCELLED);

		List<CancellationItemDto> items = new ArrayList<>();
		for (OrderItem item : order.getItems()) {
			if (item == null || item.getItemStatus() == null) {
				continue;
			}

//				try {
			if (!cancelledOrderStatus.getStatusName().equalsIgnoreCase(item.getItemStatus().getStatusName())) {

//				createItemCancellation(item, cancellation, item.getUnitPrice(), item.getQuantity(),
//						"Full order cancellation");
				createItemCancellation(
				        item,
				        cancellation,
				        item.getUnitPrice(),
				        item.getQuantity(),
				        req.getReasonId(),
				        req.getOtherReason()
				);


				item.setItemStatus(cancelledItemStatus);
				item.setUpdatedAt(LocalDateTime.now());
				orderItemRepository.save(item);

				CancellationItemDto d = new CancellationItemDto();
				d.setInventoryId(item.getInventoryId());
				d.setQuantity(item.getQuantity());
				items.add(d);
			}

//				} catch (Exception itemEx) {
//					logger.error("Failed to cancel item {} for order {}", item.getOrderItemId(), req.getOrderId(),
//							itemEx);
//					throw itemEx; // rollback entire transaction
//				}
		}

		// Update order
		order.setOrderStatus(cancelledOrderStatus);
		order.setIsCancelled(true);
		//order.setCancelledReason(req.getReason());
		order.setCancelledAt(LocalDateTime.now());
		order.setUpdatedAt(LocalDateTime.now());
		orderRepository.save(order);
		//*************sms for order cancellation******
		Optional<Customer> cxBean = customerRepository.findByUsersId(order.getUserId());
		if(cxBean.isPresent()) {
			log.info("customer id: {}", order.getUserId());
			log.info("customer details: {}", cxBean.get());
			
			if(cxBean.get() != null && req.getOrderId() != null) {
				
				String mobileNo = cxBean.get().getMobileNo();
				String userName = cxBean.get().getFirstName();
				String orderNo = String.valueOf(order.getOrderNumber());
				log.info("mob: {}", mobileNo);
				log.info("userName: {}", userName);
				log.info("orderNo: {}", orderNo);
				
				sendSmsMessageNotifications.sendSmsMessage(
						SmsEvent.ORDER_CANCELLED, "en", mobileNo, List.of(userName, orderNo));
				//*********success whatsapp msg************************
				 log.info("sendWhatsappMessage CALLED | event={} | lang={} | mobile={} | vars={}",
						    WhatsappEvent.ORDER_CANCELLED,
						    "en",
						    mobileNo,
						    Arrays.asList(userName, orderNo)
						);
				 sendWhatsappMessageNotifications.sendWhatsappMessage(
						 
						 
					        WhatsappEvent.ORDER_CANCELLED,
					        "en", //language code
					        mobileNo,
					        Arrays.asList(userName,orderNo)
					);
			 }
			}
				
		//*********************************************

		// Increase quantity of all items of the order as order is cancelled.
		for (CancellationItemDto d : items) {
			inventoryRepository.increaseInventoryQuantity(Long.valueOf(d.getInventoryId()),
					Double.valueOf(d.getQuantity()));
		}
		logger.info("Quantity increased in inventory as order is cancelled");

		return mapToResponse(cancellation);

//		} catch (EntityNotFoundException enfe) {
//			logger.error("Order not found for full cancellation: {}", req.getOrderId(), enfe);
//			throw enfe;
//		} catch (RuntimeException rte) {
//			logger.error("Runtime error during full cancellation for order {}", req.getOrderId(), rte);
//			throw rte;
//		} catch (Exception ex) {
//			logger.error("Unexpected error during full cancellation for order {}", req.getOrderId(), ex);
//			throw new RuntimeException("Failed to cancel full order", ex);
//		}
	}

	// ================================
	// PARTIAL ITEM CANCELLATION
	// ================================
	@Override
	@Transactional
	public CancellationResponseDTO cancelOrderItems(PartialCancellationRequest req) {

		if (req == null || req.getOrderId() == null) {
			throw new IllegalArgumentException("Partial cancellation request or orderId is null");
		}

		Long orderId = req.getOrderId();
		logger.info("Partial cancellation request | orderId={}", orderId);

		// try {

		Invoice invoice = invoiceRepository.findByOrderId(orderId);


		// Fetch order
		Order order = orderRepository.findByOrderId(orderId);
		if (order == null) {
			throw new EntityNotFoundException("Order not found with ID: " + orderId);
		}

		// Create main cancellation record
//		OrderCancellation cancellation = createOrderCancellation(order, req.getCancelledBy(), req.getGeneralReason());
		OrderCancellation cancellation = createOrderCancellation(
		        order,
		        req.getCancelledBy(),
		        null,        // no master reason at header level
		        null
		);

		// Prepare cancelled status
		OrderItemStatus cancelledStatus = getStatus(CANCELLED);

		logger.info("Partial cancellation request for order {} with {} items", orderId,
				req.getItems() != null ? req.getItems().size() : 0);

		// Cancel each requested item
		List<ItemCancelDetail> items = req.getItems();
		
		String cancelledItemNameAndId = null;
		String cancelledItemName = null;
					/////harish---------
				BigDecimal subtotalDeduct = BigDecimal.ZERO;
				BigDecimal discountDeduct = BigDecimal.ZERO;
				BigDecimal taxDeduct = BigDecimal.ZERO;
				BigDecimal totalDeduct = BigDecimal.ZERO;

				
				// 🔹 GST breakup deduction
				BigDecimal cgstDeduct = BigDecimal.ZERO;
				BigDecimal sgstDeduct = BigDecimal.ZERO;
				BigDecimal igstDeduct = BigDecimal.ZERO;

		if (items != null) {
			
						for (ItemCancelDetail d : items) {
				try {
					OrderItem item = orderItemRepository.findByOrderItemId(d.getOrderItemId());
					InvoiceItem invoiceItem =
						    invoiceItemRepository.findByOrderItemId(item.getOrderItemId());

					if (item == null) {
						throw new RuntimeException("Item not found: " + d.getOrderItemId());
					}

					if (item.getItemStatus() != null
							&& "shipped".equalsIgnoreCase(item.getItemStatus().getStatusName())) {
						throw new RuntimeException("Item already shipped: " + d.getOrderItemId());
					}

					//when item cancel, update order data (amt,tax, gst....etc)
					 int cancelQty = d.getQty();
					    int totalQty = item.getQuantity();

					    // 🔹 Proportion factor
					    BigDecimal ratio = BigDecimal.valueOf(cancelQty)
					            .divide(BigDecimal.valueOf(totalQty), 4, RoundingMode.HALF_UP);

					    // 🔹 Subtotal = unit_price * qty
					    subtotalDeduct = subtotalDeduct.add(
					            item.getUnitPrice().multiply(BigDecimal.valueOf(cancelQty))
					    );

					    // 🔹 Discount (proportionate)
					    if (item.getDiscountAmount() != null) {
					        discountDeduct = discountDeduct.add(
					                item.getDiscountAmount().multiply(ratio)
					        );
					    }

					    // 🔹 Tax (proportionate)
//					    if (item.getTaxAmount() != null) {
////					        taxDeduct = taxDeduct.add(
////					                item.getTaxAmount().multiply(ratio)
////					        );
//					    	taxDeduct = cgstDeduct.add(sgstDeduct);//.add(igstDeduct);
//					    }
					    if (item.getTaxAmount() != null) {
					        taxDeduct = taxDeduct.add(
					                item.getTaxAmount().multiply(ratio)
					        );
					    }


					    // 🔹 Total price (proportionate)
					    totalDeduct = totalDeduct.add(
					            item.getTotalPrice().multiply(ratio)
					    );
						
					
					    //when item cancel, update invoice data 
					    if (invoiceItem != null) {
					
					        if (invoiceItem.getCgstAmount() != null) {
					            cgstDeduct = cgstDeduct.add(
					                invoiceItem.getCgstAmount().multiply(ratio)
					            );
					        }

					        if (invoiceItem.getSgstAmount() != null) {
					            sgstDeduct = sgstDeduct.add(
					                invoiceItem.getSgstAmount().multiply(ratio)
					            );
					        }

					        if (invoiceItem.getIgstAmount() != null) {
					            igstDeduct = igstDeduct.add(
					                invoiceItem.getIgstAmount().multiply(ratio)
					            );
					        }
					    }


					
					
					// Create cancellation record for the item
//					createItemCancellation(item, cancellation, item.getUnitPrice(), d.getQty(), d.getReason());
					    createItemCancellation(
					            item,
					            cancellation,
					            item.getUnitPrice(),
					            d.getQty(),
					            d.getReasonId(),
					            d.getOtherReason()
					    );

					// Update item status
					item.setItemStatus(cancelledStatus);
					item.setUpdatedAt(LocalDateTime.now());
					orderItemRepository.save(item);
					
					String itemName = item.getProductName();
					Long itemId = item.getOrderItemId();

					cancelledItemName = itemName;
					cancelledItemNameAndId = itemName + " (Order Item id -" + itemId + ")";

				} catch (Exception itemEx) {
					logger.error("Failed to cancel item {} in order {}: {}", d.getOrderItemId(), orderId,
							itemEx.getMessage(), itemEx);
					// Optional: decide if you want to continue with other items or abort entire
					// transaction
					throw itemEx; // currently abort whole transaction
				}
			}
		}

		// Update order status
		OrderStatus orderStatus = getOrderStatus("partially_cancelled");
		order.setPartialCancellationRequested(true);
		order.setOrderStatus(orderStatus);
		order.setUpdatedAt(LocalDateTime.now());
		
		order.setSubtotalAmount(
		        order.getSubtotalAmount().subtract(subtotalDeduct)
		);

		order.setDiscountAmount(
		        order.getDiscountAmount() != null
		                ? order.getDiscountAmount().subtract(discountDeduct)
		                : BigDecimal.ZERO
		);

		order.setTaxAmount(
		        order.getTaxAmount() != null
		                ? order.getTaxAmount().subtract(taxDeduct)
		                : BigDecimal.ZERO
		);

		order.setTotalAmount(
		        order.getTotalAmount().subtract(totalDeduct)
		);

		order.setUpdatedAt(LocalDateTime.now());
		orderRepository.save(order);
		
		/////////whatsapp sms////////// 
		if (cancelledItemNameAndId != null) {

		    Optional<Customer> cxBean = customerRepository.findByUsersId(order.getUserId());

		    if (cxBean.isPresent()) {

		        String mobileNo = cxBean.get().getMobileNo();
		        String userName = cxBean.get().getFirstName();
		        String orderNo = order.getOrderNumber() != null
		                ? String.valueOf(order.getOrderNumber())
		                : "";
		        
		        logger.info(
		            "sendWhatsappMessage CALLED | event={} | mobile={} | vars={}",
		            WhatsappEvent.ORDER_CANCELLED,
		            mobileNo,
		            Arrays.asList(userName, cancelledItemNameAndId)
		        );

		        try {
		            sendWhatsappMessageNotifications.sendWhatsappMessage(
		                WhatsappEvent.ORDER_CANCELLED,
		                "en",
		                mobileNo,
		                Arrays.asList(userName, cancelledItemNameAndId)
		            );
		        } catch (Exception waEx) {
		            logger.error("Failed WhatsApp ORDER_CANCELLED for orderId={}", orderId, waEx);
		        }

		        try {
		            sendSmsMessageNotifications.sendSmsMessage(
		                SmsEvent.ORDER_ITEM_CANCELLED,
		                "en",
		                mobileNo,
		                Arrays.asList(
		                    cancelledItemName != null ? cancelledItemName : "",
		                    orderNo));
		        } catch (Exception smsEx) {
		            logger.error("Failed SMS ORDER_ITEM_CANCELLED for orderId={}", orderId, smsEx);
		        }
		    }
		}
		
		
		// Update Invoice data 
		if (invoice != null) {

			invoice.setCgstAmount(
				    invoice.getCgstAmount().subtract(cgstDeduct)
				);

				invoice.setSgstAmount(
				    invoice.getSgstAmount().subtract(sgstDeduct)
				);

				invoice.setIgstAmount(
				    invoice.getIgstAmount().subtract(igstDeduct)
				);

				
		    invoice.setSubtotalAmount(
		        invoice.getSubtotalAmount().subtract(subtotalDeduct)
		    );

		    invoice.setDiscountAmount(
		        invoice.getDiscountAmount() != null
		            ? invoice.getDiscountAmount().subtract(discountDeduct)
		            : BigDecimal.ZERO
		    );

		    BigDecimal invoiceTaxDeduct =
		            cgstDeduct.add(sgstDeduct);//.add(igstDeduct);
		    	
		    	System.out.print("cgstDeduct "+cgstDeduct);
		    	System.out.print("sgstDeduct "+sgstDeduct);
		    	System.out.print("igstDeduct "+igstDeduct);
		    	System.out.print("invoiceTaxDeduct "+invoiceTaxDeduct);
		    	
		    invoice.setTaxAmount(
		        invoice.getTaxAmount() != null
		            ? invoice.getTaxAmount().subtract(invoiceTaxDeduct)
		            : BigDecimal.ZERO
		    );


		    invoice.setTotalAmount(
		        invoice.getTotalAmount().subtract(totalDeduct)
		    );

		    // 🔹 optional safety
		    if (invoice.getTotalAmount().compareTo(BigDecimal.ZERO) < 0) {
		        invoice.setTotalAmount(BigDecimal.ZERO);
		    }

		    invoice.setUpdatedDate(LocalDateTime.now());
		    invoiceRepository.save(invoice);
		}




		// Increase inventory again as order is cancelled
		if (items != null) {
			for (ItemCancelDetail d : items) {
				if (d != null) {
					System.out.println(d.getInventoryId() + ", " + d.getOrderItemId() + ", " + d.getQty());
					inventoryRepository.increaseInventoryQuantity(Long.valueOf(d.getInventoryId()),
							Double.valueOf(d.getQty()));
				}
			}
		}

		// Map to response
		CancellationResponseDTO response = mapToResponse(cancellation);

//		} catch (EntityNotFoundException enfe) {
//			logger.error("Order not found for cancellation: {}", req.getOrderId(), enfe);
//			throw enfe; // rethrow to controller → 404
//		} catch (RuntimeException rte) {
//			logger.error("Runtime error during partial cancellation for order {}: {}", req.getOrderId(),
//					rte.getMessage(), rte);
//			throw rte; // rethrow → controller → 400 or 500
//		} catch (Exception ex) {
//			logger.error("Unexpected error during partial cancellation for order {}: {}", req.getOrderId(),
//					ex.getMessage(), ex);
//			throw new RuntimeException("Failed to cancel order items", ex); // generic exception
//		}

		return response;
	}

//	private OrderCancellation createOrderCancellation(Order order, String cancelledBy, String reason) {
////		if (order == null) {
////			throw new IllegalArgumentException("Order cannot be null for cancellation");
////		}
//
////		try {
//		OrderCancellation cancellation = new OrderCancellation();
//		cancellation.setOrder(order);
//		cancellation.setCancelledBy(cancelledBy != null ? cancelledBy : "system");
//		cancellation.setCancellationReason(reason != null ? reason : "No reason provided");
//		cancellation.setCancellationStatus(CANCELLED); // cancellation workflow pending
//		cancellation.setIsRefundable(true);
//		cancellation.setCreatedAt(LocalDateTime.now());
//
//		return orderCancellationRepository.save(cancellation);
////
////		} catch (Exception ex) {
////			// Log the error with stack trace
////			logger.error("Failed to create OrderCancellation for order {}: {}", order.getOrderId(), ex.getMessage(),
////					ex);
////			throw new RuntimeException("Failed to create order cancellation", ex);
////		}
//	}
	private OrderCancellation createOrderCancellation(
	        Order order,
	        String cancelledBy,
	        Long reasonId,
	        String otherReason
	) {

	    OrderCancellation cancellation = new OrderCancellation();
	    cancellation.setOrder(order);
	    cancellation.setCancelledBy(cancelledBy != null ? cancelledBy : "system");
	    cancellation.setCancellationStatus(CANCELLED);
	    cancellation.setIsRefundable(true);
	    cancellation.setCreatedAt(LocalDateTime.now());

	    return orderCancellationRepository.save(cancellation);
	}


//	private void createItemCancellation(OrderItem item, OrderCancellation cancellation, BigDecimal unitPrice, int qty,
//			String reason) 
//	{
//		if (item == null) {
//			throw new IllegalArgumentException("OrderItem cannot be null");
//		}
//		if (cancellation == null) {
//			throw new IllegalArgumentException("OrderCancellation cannot be null for item cancellation");
//		}
//		if (qty <= 0) {
//			throw new IllegalArgumentException("Cancelled quantity must be greater than zero");
//		}
//
////		try {
//		OrderItemCancellation ic = new OrderItemCancellation();
//		ic.setOrderCancellation(cancellation);
//		ic.setOrderItem(item);
//		ic.setCancelledQty(qty);
//		ic.setCancellationReason(reason != null ? reason : "No reason provided");
//		ic.setStatus(CANCELLED); // still pending, workflow not complete
//		ic.setProcessedBy(ProcessedBy.system);
//		ic.setCreatedAt(LocalDateTime.now());
//
//		BigDecimal refund = (unitPrice != null) ? unitPrice.multiply(BigDecimal.valueOf(qty)) : BigDecimal.ZERO;
//		ic.setRefundAmount(refund);
//
//		orderItemCancelRepository.save(ic);
//
////		} catch (Exception ex) {
////			logger.error("Failed to create OrderItemCancellation for item {}: {}", item.getOrderItemId(),
////					ex.getMessage(), ex);
////			throw new RuntimeException("Failed to create order item cancellation", ex);
////		}
//	}

	private void createItemCancellation(
	        OrderItem item,
	        OrderCancellation cancellation,
	        BigDecimal unitPrice,
	        int qty,
	        Long reasonId,
	        String otherReason
	) {

	    if (item == null) throw new IllegalArgumentException("OrderItem cannot be null");
	    if (cancellation == null) throw new IllegalArgumentException("OrderCancellation cannot be null");
	    if (qty <= 0) throw new IllegalArgumentException("Cancelled quantity must be > 0");

	  

	    Optional<CancellationReason> o = cancellationReasonRepository.findById(reasonId);

	    if (o.isEmpty()) {
	        throw new EntityNotFoundException("Invalid cancellation reason ID: " + reasonId);
	    }


	    OrderItemCancellation ic = new OrderItemCancellation();
	    ic.setOrderCancellation(cancellation);
	    ic.setOrderItem(item);
	    ic.setCancelledQty(qty);
	    ic.setStatus(CANCELLED);
	    ic.setProcessedBy(ProcessedBy.system);
	    ic.setCreatedAt(LocalDateTime.now());

	    ic.setCancellationReasonMaster(o.get());

	    if (o.get() != null && Boolean.TRUE.equals(o.get().getIsOther())) {
	        ic.setOtherReasonText(otherReason);
	    }

	    BigDecimal refund = (unitPrice != null)
	            ? unitPrice.multiply(BigDecimal.valueOf(qty))
	            : BigDecimal.ZERO;

	    ic.setRefundAmount(refund);

	    orderItemCancelRepository.save(ic);
	}


}
