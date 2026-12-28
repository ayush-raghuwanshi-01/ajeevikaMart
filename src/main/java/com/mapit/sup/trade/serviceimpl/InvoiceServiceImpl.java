package com.mapit.sup.trade.serviceimpl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.entity.SrlmSHG;
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.trade.dto.InvoiceItemDTO;
import com.mapit.sup.trade.entity.Customer;
import com.mapit.sup.trade.entity.CustomerAddress;
import com.mapit.sup.trade.entity.Inventory;
import com.mapit.sup.trade.entity.Invoice;
import com.mapit.sup.trade.entity.InvoiceItem;
import com.mapit.sup.trade.entity.Order;
import com.mapit.sup.trade.entity.OrderItem;
import com.mapit.sup.trade.exception.BadRequestException;
import com.mapit.sup.trade.exception.ResourceNotFoundException;
import com.mapit.sup.trade.order.dto.InvoiceResponseDTO;
import com.mapit.sup.trade.repository.CustomerAddressRepository;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.repository.InventoryRepository;
import com.mapit.sup.trade.repository.InvoiceItemRepository;
import com.mapit.sup.trade.repository.InvoiceRepository;
import com.mapit.sup.trade.repository.ProductMasterRepository;
import com.mapit.sup.trade.repository.OrderItemRepository;
import com.mapit.sup.trade.repository.OrderRepository;
import com.mapit.sup.trade.repository.SellerRepository;
import com.mapit.sup.trade.service.InvoiceService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class InvoiceServiceImpl implements InvoiceService {

	public static final Logger logger = LoggerFactory.getLogger(InvoiceServiceImpl.class);

	@Autowired
	private SellerRepository sellerRepository;

	@Autowired
	private OrderItemRepository orderItemRepository;

	@Autowired
	private InvoiceRepository invoiceRepository;

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private InventoryRepository inventoryRepository;
	
	
	@Autowired
	private InvoiceItemRepository invoiceItemRepository;

	@Autowired
	private ProductMasterRepository productMasterRepository;
	
	@Autowired
	private CustomerAddressRepository customerAddressRepository;
	
//	@Override
//	public InvoiceResponseDTO getInvoice(Long orderId) {
//		Invoice entity = invoiceRepository.findByOrderId(orderId);
//
//		if (entity == null) {
//			throw new EntityNotFoundException("Invoice not found for orderId: " + orderId);
//		}
//		InvoiceResponseDTO dto = new InvoiceResponseDTO();
//
//		dto.setInvoiceId(entity.getInvoiceId());
//		dto.setInvoiceNumber(entity.getInvoiceNumber());
//		dto.setOrderId(entity.getOrderId());
//		dto.setUserId(entity.getUserId());
//		dto.setSellerId(entity.getSellerId());
//
//		if (entity.getSellerId() != null) {
//			SrlmSHG seller = sellerRepository.findOne(entity.getSellerId());
//
//			if (seller != null) {
//				dto.setSellerName(seller.getGroupName());
//			}
////	 	    else {
////	 			throw new EntityNotFoundException("Seller not found ");
////
////	 	    }
//		}
//
//		// dto.setSellerAddress("Bhopal, Madhya Pradesh");
//
//		dto.setInvoiceDate(entity.getInvoiceDate());
//		dto.setOrderDate(entity.getOrderDate());
//
//		dto.setBillToName(entity.getBillToName());
//		dto.setBillToAddress(entity.getBillToAddress());
//		dto.setBillToCity(entity.getBillToCity());
//		dto.setBillToState(entity.getBillToState());
//		dto.setBillToPin(entity.getBillToPin());
//		dto.setBillToPhone(entity.getBillToPhone());
//
//		dto.setShipToName(entity.getShipToName());
//		dto.setShipToAddress(entity.getShipToAddress());
//		dto.setShipToCity(entity.getShipToCity());
//		dto.setShipToState(entity.getShipToState());
//		dto.setShipToPin(entity.getShipToPin());
//		dto.setShipToPhone(entity.getShipToPhone());
//
//		dto.setSellerGstin(entity.getSellerGstin());
//		dto.setBuyerGstin(entity.getBuyerGstin());
//		dto.setBuyerPan(entity.getBuyerPan());
//
//		dto.setTotalItems(entity.getTotalItems());
//		dto.setSubtotalAmount(entity.getSubtotalAmount());
//		dto.setDiscountAmount(entity.getDiscountAmount());
//		dto.setTaxAmount(entity.getTaxAmount());
//		dto.setIgstAmount(entity.getIgstAmount());
//		dto.setCgstAmount(entity.getCgstAmount());
//		dto.setSgstAmount(entity.getSgstAmount());
//		dto.setShippingCharge(entity.getShippingCharge());
//		dto.setTotalAmount(entity.getTotalAmount());
//
//		dto.setNotes(entity.getNotes());
//
//		dto.setCreatedDate(entity.getCreatedDate());
//		dto.setCreatedBy(entity.getCreatedBy());
//		dto.setUpdatedDate(entity.getUpdatedDate());
//		dto.setUpdateBy(entity.getUpdateBy());
//
//		List<OrderItem> orderItems = orderItemRepository.findByOrder_OrderId(orderId);
//
////	    if (orderItems == null || orderItems.isEmpty()) {
////	        System.out.println("No order items found for orderId: " + orderId);
////	    }
//		if (orderItems == null || orderItems.isEmpty()) {
//			throw new RuntimeException("No order items found for orderId: " + orderId);
//		}
//
//		List<OrderItemDTO> itemDTOs = new ArrayList<>();
//
//		for (OrderItem item : orderItems) {
//			if (item == null)
//				continue; // extra safety
//
//			OrderItemDTO itemDTO = new OrderItemDTO();
//
//			itemDTO.setOrderItemId(item.getOrderItemId());
//			itemDTO.setProductId(item.getProductId());
//			itemDTO.setProductName(item.getProductName());
//			itemDTO.setQuantity(item.getQuantity());
//			itemDTO.setUnitPrice(item.getUnitPrice());
//			itemDTO.setStatusName(item.getItemStatus().getStatusName());
//			// itemDTO.setTotalAmount(item.getTotalAmount());
//
//			itemDTOs.add(itemDTO);
//		}
//
//		dto.setOrderList(itemDTOs);
//
//		return dto;
//	}
	@Override
	public InvoiceResponseDTO getInvoice(Long orderId) {

	    Invoice invoice = invoiceRepository.findByOrderId(orderId);

	    if (invoice == null) {
	        throw new EntityNotFoundException(
	            "Invoice not found for orderId: " + orderId
	        );
	    }

	    InvoiceResponseDTO dto = new InvoiceResponseDTO();

	    // -------- Invoice Header ----------
	    dto.setInvoiceId(invoice.getInvoiceId());
	    dto.setInvoiceNumber(invoice.getInvoiceNumber());
	    dto.setOrderId(invoice.getOrderId());
	    dto.setUserId(invoice.getUserId());
	    dto.setSellerId(invoice.getSellerId());
	    dto.setInvoiceDate(invoice.getInvoiceDate());
	    dto.setOrderDate(invoice.getOrderDate());

	    // -------- Seller ----------
	    if (invoice.getSellerId() != null) {
	        Optional<SrlmSHG> o = sellerRepository.findById(invoice.getSellerId());
	        if (o.isPresent()) {
	            dto.setSellerName(o.get().getGroupName());
	        }
	    }

	    // -------- Billing ----------
	    dto.setBillToName(invoice.getBillToName());
	    dto.setBillToAddress(invoice.getBillToAddress());
	    dto.setBillToCity(invoice.getBillToCity());
	    dto.setBillToState(invoice.getBillToState());
	    dto.setBillToPin(invoice.getBillToPin());
	    dto.setBillToPhone(invoice.getBillToPhone());

	    dto.setShipToName(invoice.getShipToName());
	    dto.setShipToAddress(invoice.getShipToAddress());
	    dto.setShipToCity(invoice.getShipToCity());
	    dto.setShipToState(invoice.getShipToState());
	    dto.setShipToPin(invoice.getShipToPin());
	    dto.setShipToPhone(invoice.getShipToPhone());

	    // -------- GST & Amount ----------
	    dto.setSellerGstin(invoice.getSellerGstin());
	    dto.setBuyerGstin(invoice.getBuyerGstin());
	    dto.setBuyerPan(invoice.getBuyerPan());

	    dto.setSubtotalAmount(invoice.getSubtotalAmount());
	    dto.setDiscountAmount(invoice.getDiscountAmount());
	    dto.setTaxAmount(invoice.getTaxAmount());
	    dto.setIgstAmount(invoice.getIgstAmount());
	    dto.setCgstAmount(invoice.getCgstAmount());
	    dto.setSgstAmount(invoice.getSgstAmount());
	    dto.setShippingCharge(invoice.getShippingCharge());
	    dto.setTotalAmount(invoice.getTotalAmount());
	    dto.setTotalItems(invoice.getTotalItems());

	    
	    Optional<Order> o = orderRepository.findById(invoice.getOrderId());
	    if(o.isPresent()) {
	    	 String orderNumber = o.get().getOrderNumber();
	 	    dto.setOrderNumber(orderNumber);
	    }
	   
	    
	    // -------- Invoice Items (IMPORTANT PART) ----------
	    List<InvoiceItem> items =
	        invoiceItemRepository.findByInvoice_InvoiceId(invoice.getInvoiceId());

	    if (items == null || items.isEmpty()) {
	        throw new RuntimeException(
	            "Invoice items not found for invoiceId: " + invoice.getInvoiceId()
	        );
	    }

	    List<InvoiceItemDTO> itemDTOs = new ArrayList<>();
	    
	   

	    for (InvoiceItem item : items) {

	        InvoiceItemDTO itemDTO = new InvoiceItemDTO();

	        itemDTO.setInvoiceItemId(item.getInvoiceItemId());
	        itemDTO.setOrderItemId(item.getOrderItemId());
	        itemDTO.setProductId(item.getProductId());
	        itemDTO.setProductName(item.getProductName());
	        if (item.getProductId() != null) {
	        	productMasterRepository.findById(item.getProductId())
	        		.ifPresent(pm -> itemDTO.setHindiName(pm.getProductNameHindi()));
	        }
	        itemDTO.setProductSku(item.getProductSku());
	        itemDTO.setHsnCode(item.getHsnCode());

	        itemDTO.setQty(item.getQty());
	        itemDTO.setUnitPrice(item.getUnitPrice());

	        itemDTO.setGrossAmount(item.getGrossAmount());
	        itemDTO.setDiscountAmount(item.getDiscountAmount());
	        itemDTO.setTaxableValue(item.getTaxableValue());

	        itemDTO.setIgstPercent(item.getIgstPercent());
	        itemDTO.setIgstAmount(item.getIgstAmount());

	        itemDTO.setCgstPercent(item.getCgstPercent());
	        itemDTO.setCgstAmount(item.getCgstAmount());

	        itemDTO.setSgstPercent(item.getSgstPercent());
	        itemDTO.setSgstAmount(item.getSgstAmount());

	        itemDTO.setTotalAmount(item.getTotalAmount());
	        // FETCH STATUS FROM ORDER_ITEM
	        if (item.getOrderItemId() != null) {
	            Optional<OrderItem> optional=
	                orderItemRepository.findById(item.getOrderItemId());
	            
	            OrderItem orderItem = null;
	            
	            if(optional.isPresent()) {
	            	 orderItem = optional.get();
	            }
	            if (orderItem != null && orderItem.getItemStatus() != null) {
	                itemDTO.setItemStatusId(
	                    orderItem.getItemStatus().getStatusId()
	                );
	                itemDTO.setItemStatusName(
	                    orderItem.getItemStatus().getStatusName()
	                );
	            }
	        }
	        itemDTOs.add(itemDTO);
	    }

	    dto.setInvoiceItems(itemDTOs);

	    return dto;
	}

	

	@Override
	public void createInvoice(String sOrderId, BigDecimal amount) {

		if (sOrderId == null) {
			throw new IllegalArgumentException("OrderId is null");
		}

		Long orderId;
		try {
			orderId = Long.valueOf(sOrderId);
		} catch (NumberFormatException e) {
			logger.error("Invalid orderId in txn dto: {}", sOrderId, e);
			throw new BadRequestException("Invalid orderId: " + sOrderId);
		}

//		BigDecimal subtotal = dto.getAmount(); // FIXME - confirm amount value

		//hhkkk
	//	BigDecimal subtotal = amount != null ? amount : BigDecimal.ZERO;
	

		//logger.info("Generating invoice | orderId={}, amount={}", orderId, subtotal);

		// Fetch order details using orderId
		Order order = orderRepository.findByOrderId(orderId);
		if (order == null) {
			logger.error("Order not found | orderId={}", orderId);
			throw new ResourceNotFoundException("Order not found for invoice creation: " + orderId);
		}
		
		BigDecimal subtotal = order.getSubtotalAmount();
		// Fetch order-item details using orderId
		List<OrderItem> orderItems = orderItemRepository.findByOrder_OrderId(order.getOrderId());
		if (orderItems == null || orderItems.isEmpty()) {
			logger.warn("No order items found | orderId={}", orderId);
		}

		// Billing / Shipping info
		Optional<Users> o= userRepository.findById(order.getUserId());
		Users cust = null;
		if(o.isPresent()) {
			cust = o.get();
		}
		Customer user = cust != null ? customerRepository.findByUsers_Id(cust.getId()) : null;

		Invoice invoice = populateInvoice(subtotal, order, orderItems, user);

		invoiceRepository.save(invoice);
		logger.info("Invoice created successfully | invoiceNumber={}, orderId={}", invoice.getInvoiceNumber(), orderId);

	}

//	private Invoice populateInvoice(BigDecimal subtotal, Order order, List<OrderItem> orderItems, Customer user) {
//		// Calculations
//		BigDecimal tax = subtotal.multiply(BigDecimal.valueOf(0.05));
//		BigDecimal shipping = BigDecimal.ZERO;
//		BigDecimal discount = BigDecimal.ZERO;
//		BigDecimal total = subtotal.add(tax).add(shipping).subtract(discount);
//
//		Invoice invoice = new Invoice();
//		invoice.setInvoiceNumber("INV-" + System.currentTimeMillis());
//		invoice.setOrderId(Long.valueOf(order.getOrderId()));
//		invoice.setUserId(order.getUserId());
//		invoice.setSellerId(order.getSellerId());
//
//		invoice.setInvoiceDate(LocalDateTime.now());
//		invoice.setOrderDate(order.getOrderDate());
//
//		// ---------- Amount Details ----------
//		invoice.setTotalItems(orderItems.size());
//		invoice.setSubtotalAmount(subtotal);
//		invoice.setDiscountAmount(discount);
//		invoice.setTaxAmount(tax);
//
//		// Split tax if required later
//		invoice.setIgstAmount(BigDecimal.ZERO);
//		invoice.setCgstAmount(BigDecimal.ZERO);
//		invoice.setSgstAmount(BigDecimal.ZERO);
//
//		invoice.setShippingCharge(shipping);
//		invoice.setTotalAmount(total);
//
//		// ---------- Meta ----------
//		invoice.setNotes("Invoice generated automatically");
//		invoice.setCreatedDate(LocalDateTime.now());
//		invoice.setCreatedBy("system");
//
//		if (user != null) {
//			// Billing Details
//			String fullName = (user.getFirstName() != null ? user.getFirstName() : "")
//					+ (user.getLastName() != null ? " " + user.getLastName() : "");
//			invoice.setBillToName(fullName);
//			invoice.setBillToAddress(user.getPermanentFullAddress());
//			invoice.setBillToCity(user.getPresentCity());
//
//			// invoice.setBillToState("State");
//			invoice.setBillToPin(user.getPresentPinCode());
//			invoice.setBillToPhone(user.getMobileNo());
//
//			// ---------- Shipping Details ----------
//			invoice.setShipToName(fullName);
//			invoice.setShipToAddress(user.getPresentFullAddress());
//			invoice.setShipToCity(user.getPresentCity());
//			// invoice.setShipToState("State");
//			invoice.setShipToPin(user.getPresentPinCode());
//			invoice.setShipToPhone(user.getMobileNo());
//
//			// ---------- GST / PAN (optional now) ----------
//			invoice.setBuyerGstin(user.getGstinNo());
//			// SrlmSHG seller = sellerRepository.findOne(savedOrder.getSellerId());
//			// invoice.setSellerGstin("GSTIN12345"); // default should be set dynamically
//
//		} else {
//			logger.warn("Customer info not found for invoice | userId={}", order.getUserId());
//		}
//
//		// ---------- INVOICE ITEMS ----------
//		for (OrderItem orderItem : orderItems) {
//
//			InvoiceItem invItem = new InvoiceItem();
//
//			invItem.setProductId(orderItem.getProductId());
//			invItem.setOrderItemId(orderItem.getOrderItemId());// invoice.getOrderId());
//			invItem.setProductName(orderItem.getProductName());
////					invItem.setProductSku(orderItem.getSku());
//
//			invItem.setQty(BigDecimal.valueOf(orderItem.getQuantity()));
////					invItem.setUnitPrice(orderItem.getUnitPrice());
//			invItem.setUnitPrice(orderItem.getUnitPrice() != null ? orderItem.getUnitPrice() : BigDecimal.ZERO);
//
//			BigDecimal grossAmount = orderItem.getUnitPrice().multiply(BigDecimal.valueOf(orderItem.getQuantity()));
//
//			invItem.setGrossAmount(grossAmount);
//			invItem.setDiscountAmount(BigDecimal.ZERO);
//			invItem.setTaxableValue(grossAmount);
//
//			BigDecimal gstPercent = BigDecimal.valueOf(5);
//			BigDecimal gstAmount = grossAmount.multiply(gstPercent).divide(BigDecimal.valueOf(100));
//
//			invItem.setIgstPercent(gstPercent);
//			invItem.setIgstAmount(gstAmount);
//
//			invItem.setCgstPercent(BigDecimal.ZERO);
//			invItem.setCgstAmount(BigDecimal.ZERO);
//			invItem.setSgstPercent(BigDecimal.ZERO);
//			invItem.setSgstAmount(BigDecimal.ZERO);
//
//			invItem.setTotalAmount(grossAmount.add(gstAmount));
//
//			invItem.setCreatedDate(LocalDateTime.now());
//			invItem.setCreatedBy("system");
//
//			if (orderItem.getSellerId() != null) {
//				invItem.setSellerId(orderItem.getSellerId().toString());
//			}
//
//			invoice.addInvoiceItem(invItem);
//		}
//		return invoice;
//	}
	
	
//	private Invoice populateInvoice(BigDecimal subtotal, Order order,
//	        List<OrderItem> orderItems, Customer user) {
//
//	    // ---------------------------
//	    // ORDER VALUES
//	    // ---------------------------
//	    BigDecimal tax = order.getTaxAmount();
//	    BigDecimal shipping = order.getShippingAmount();
//	    BigDecimal discount = order.getDiscountAmount();
//	    BigDecimal total = order.getTotalAmount();
//
//	    Invoice invoice = new Invoice();
//	    invoice.setInvoiceNumber("INV-" + System.currentTimeMillis());
//	    invoice.setOrderId(order.getOrderId());
//	    invoice.setUserId(order.getUserId());
//	    invoice.setSellerId(order.getSellerId());
//
//	    invoice.setInvoiceDate(LocalDateTime.now());
//	    invoice.setOrderDate(order.getOrderDate());
//
//	    invoice.setTotalItems(orderItems.size());
//	    invoice.setSubtotalAmount(order.getSubtotalAmount());
//	    invoice.setDiscountAmount(discount);
//	    invoice.setTaxAmount(tax);
//	    invoice.setShippingCharge(shipping);
//	    invoice.setTotalAmount(total);
//
//	    invoice.setNotes("Invoice generated automatically");
//	    invoice.setCreatedDate(LocalDateTime.now());
//	    invoice.setCreatedBy("system");
//
//	    // ---------------------------
//	    // BILLING / SHIPPING
//	    // ---------------------------
//	    if (user != null) {
//	        String fullName =
//	                (user.getFirstName() != null ? user.getFirstName() : "") +
//	                (user.getLastName() != null ? " " + user.getLastName() : "");
//
//	        invoice.setBillToName(fullName);
//	        invoice.setBillToAddress(user.getPermanentFullAddress());
//	        invoice.setBillToCity(user.getPresentCity());
//	        invoice.setBillToPin(user.getPresentPinCode());
//	        invoice.setBillToPhone(user.getMobileNo());
//
//	        invoice.setShipToName(fullName);
//	        invoice.setShipToAddress(user.getPresentFullAddress());
//	        invoice.setShipToCity(user.getPresentCity());
//	        invoice.setShipToPin(user.getPresentPinCode());
//	        invoice.setShipToPhone(user.getMobileNo());
//
//	        invoice.setBuyerGstin(user.getGstinNo());
//	    }
//
//	    // ---------------------------
//	    // GST TOTALS (INVOICE LEVEL)
//	    // ---------------------------
//	    BigDecimal totalCgst = BigDecimal.ZERO;
//	    BigDecimal totalSgst = BigDecimal.ZERO;
//	    BigDecimal totalIgst = BigDecimal.ZERO;
//
//	    // ---------------------------
//	    // INVOICE ITEMS
//	    // ---------------------------
//	    for (OrderItem orderItem : orderItems) {
//
//	        InvoiceItem invItem = new InvoiceItem();
//
//	        invItem.setOrderItemId(orderItem.getOrderItemId());
//	        invItem.setProductId(orderItem.getProductId());
//	        invItem.setProductName(orderItem.getProductName());
//	        invItem.setProductSku(orderItem.getProductSku());
//
//	        BigDecimal qty = BigDecimal.valueOf(orderItem.getQuantity());
//
//	        Inventory inventory = inventoryRepository
//	                .findById(orderItem.getInventoryId())
//	                .orElseThrow(() -> new RuntimeException("Inventory not found"));
//
//	        invItem.setQty(qty);
//	        invItem.setUnitPrice(orderItem.getUnitPrice());
//
//	        // ---------------------------
//	        // GST FROM INVENTORY (SAFE)
//	        // ---------------------------
//	        BigDecimal cgstPercent = bd(inventory.getGstCgstPercent());
//	        BigDecimal sgstPercent = bd(inventory.getGstSgstPercent());
//	        BigDecimal igstPercent = bd(inventory.getGstIgstPercent());
//
//	        BigDecimal cgstAmt = bd(inventory.getGstCgstAmount()).multiply(qty);
//	        BigDecimal sgstAmt = bd(inventory.getGstSgstAmount()).multiply(qty);
//	        BigDecimal igstAmt = bd(inventory.getGstIgstAmount()).multiply(qty);
//	        BigDecimal totalGstAmt = bd(inventory.getGstTotalAmount()).multiply(qty);
//
//	        invItem.setCgstPercent(cgstPercent);
//	        invItem.setCgstAmount(cgstAmt);
//
//	        invItem.setSgstPercent(sgstPercent);
//	        invItem.setSgstAmount(sgstAmt);
//
//	        invItem.setIgstPercent(igstPercent);
//	        invItem.setIgstAmount(igstAmt);
//
//	        // As per your rule
//	        invItem.setTaxableValue(totalGstAmt);
//
//	        invItem.setDiscountAmount(orderItem.getDiscountAmount());
//
//	        BigDecimal grossAmount =
//	                orderItem.getUnitPrice().multiply(qty);
//
//	        invItem.setGrossAmount(grossAmount);
//	        invItem.setTotalAmount(orderItem.getTotalPrice());
//
//	        invItem.setCreatedDate(LocalDateTime.now());
//	        invItem.setCreatedBy("system");
//
//	        if (orderItem.getSellerId() != null) {
//	            invItem.setSellerId(orderItem.getSellerId().toString());
//	        }
//
//	        // ---------------------------
//	        // ✅ ADD TO GST TOTALS (AFTER SET)
//	        // ---------------------------
//	        totalCgst = totalCgst.add(cgstAmt);
//	        totalSgst = totalSgst.add(sgstAmt);
//	        totalIgst = totalIgst.add(igstAmt);
//
//	        invoice.addInvoiceItem(invItem);
//	    }
//
//	    // ---------------------------
//	    // FINAL GST TOTALS
//	    // ---------------------------
//	    invoice.setCgstAmount(totalCgst);
//	    invoice.setSgstAmount(totalSgst);
//	    invoice.setIgstAmount(totalIgst);
//
//	    return invoice;
//	}
	private Invoice populateInvoice(BigDecimal subtotal, Order order,
	        List<OrderItem> orderItems, Customer user) {

	    Invoice invoice = new Invoice();
	    invoice.setInvoiceNumber("INV-" + System.currentTimeMillis());
	    invoice.setOrderId(order.getOrderId());
	    invoice.setUserId(order.getUserId());
	    invoice.setSellerId(order.getSellerId());

	    invoice.setInvoiceDate(LocalDateTime.now());
	    invoice.setOrderDate(order.getOrderDate());

	    // -------- Amounts from ORDER --------
	    invoice.setTotalItems(orderItems.size());
	    invoice.setSubtotalAmount(order.getSubtotalAmount());
	    invoice.setDiscountAmount(order.getDiscountAmount());
	    invoice.setTaxAmount(order.getTaxAmount());
	    invoice.setShippingCharge(order.getShippingAmount());
	    invoice.setTotalAmount(order.getTotalAmount());

	    invoice.setNotes("Invoice generated automatically");
	    invoice.setCreatedDate(LocalDateTime.now());
	    invoice.setCreatedBy("system");

	    // -------- Billing / Shipping --------
	    if (user != null) {
	        String fullName =
	                (user.getFirstName() != null ? user.getFirstName() : "") +
	                (user.getLastName() != null ? " " + user.getLastName() : "");

	        invoice.setBillToName(fullName);
	        invoice.setBillToAddress(user.getPermanentFullAddress());
	        invoice.setBillToCity(user.getPresentCity());
	        invoice.setBillToPin(user.getPresentPinCode());
	        invoice.setBillToPhone(user.getMobileNo());
	        invoice.setBillToState(user.getPermanentStateName());

	        invoice.setShipToName(fullName);
	        
	        Long shippingAddressId = order.getShippingAddressId();
	        
	        if(shippingAddressId != null) { //user selected address
	        	CustomerAddress ca = customerAddressRepository.findById(shippingAddressId).orElse(null);
	        	
	        	if( ca != null) {
	        		invoice.setShipToAddress(ca.getFullAddress());
	        		invoice.setShipToPin(ca.getPinCode());
	        		invoice.setShipToState(ca.getStateName());
	        		invoice.setShipToCity(ca.getCity());
	        		
	        	}
 	
	        	
	        } else {  //default user address
	        	invoice.setShipToAddress(user.getPresentFullAddress());
		        invoice.setShipToCity(user.getPresentCity());
		        invoice.setShipToPin(user.getPresentPinCode());
		        invoice.setShipToPhone(user.getMobileNo());
		        invoice.setShipToState(user.getPresentStateName());
	        }

	        invoice.setBuyerGstin(user.getGstinNo());
	    }

	    // -------- GST TOTALS --------
	    BigDecimal totalCgst = BigDecimal.ZERO;
	    BigDecimal totalSgst = BigDecimal.ZERO;
	    BigDecimal totalIgst = BigDecimal.ZERO;

	    // ----------------------------------
	    // INVOICE ITEMS
	    // ----------------------------------
	    for (OrderItem orderItem : orderItems) {

	        InvoiceItem invItem = new InvoiceItem();

	        Inventory inventory = inventoryRepository
	                .findById(orderItem.getInventoryId())
	                .orElseThrow(() -> new RuntimeException("Inventory not found"));

	        BigDecimal qty = BigDecimal.valueOf(orderItem.getQuantity());

	        // -------- GST % --------
	        BigDecimal cgstPercent = bd(inventory.getGstCgstPercent());
	        BigDecimal sgstPercent = bd(inventory.getGstSgstPercent());
	        BigDecimal igstPercent = bd(inventory.getGstIgstPercent());

	        // -------- GST AMOUNT (PER ITEM * QTY) --------
	        BigDecimal cgstAmt = bd(inventory.getGstCgstAmount()).multiply(qty);
	        BigDecimal sgstAmt = bd(inventory.getGstSgstAmount()).multiply(qty);
	        BigDecimal igstAmt = bd(inventory.getGstIgstAmount()).multiply(qty);
	        BigDecimal totalGstAmt = bd(inventory.getGstTotalAmount()).multiply(qty);

	        // -------- BASIC ITEM DATA --------
	        invItem.setOrderItemId(orderItem.getOrderItemId());
	        invItem.setProductId(orderItem.getProductId());
	        invItem.setProductName(orderItem.getProductName());
	        invItem.setProductSku(orderItem.getProductSku());
	        invItem.setQty(qty);
	        invItem.setUnitPrice(orderItem.getUnitPrice());

	        // -------- GST MAPPING (AS PER YOUR RULE) --------
	        invItem.setTaxableValue(totalGstAmt);
	        invItem.setCgstPercent(cgstPercent);
	        invItem.setCgstAmount(cgstAmt);
	        invItem.setSgstPercent(sgstPercent);
	        invItem.setSgstAmount(sgstAmt);
	        invItem.setIgstPercent(igstPercent);
	        invItem.setIgstAmount(igstAmt);

	        invItem.setDiscountAmount(orderItem.getDiscountAmount());

	        BigDecimal grossAmount =
	                orderItem.getUnitPrice().multiply(qty);

	        invItem.setGrossAmount(grossAmount);
	        invItem.setTotalAmount(orderItem.getTotalPrice());

	        invItem.setCreatedDate(LocalDateTime.now());
	        invItem.setCreatedBy("system");

	        if (orderItem.getSellerId() != null) {
	            invItem.setSellerId(orderItem.getSellerId().toString());
	        }

	        // ✅ ADD TO TOTALS (AFTER SETTING)
	        totalCgst = totalCgst.add(cgstAmt);
	        totalSgst = totalSgst.add(sgstAmt);
	        totalIgst = totalIgst.add(igstAmt);

	        invoice.addInvoiceItem(invItem);
	    }

	    // -------- FINAL GST ON INVOICE --------
	    invoice.setCgstAmount(totalCgst);
	    invoice.setSgstAmount(totalSgst);
	    invoice.setIgstAmount(totalIgst);

	    return invoice;
	}

	
	
	// ---------------------------
	// NULL SAFE BigDecimal
	// ---------------------------
	
	private BigDecimal bd(Double val) {
	    return val == null ? BigDecimal.ZERO : BigDecimal.valueOf(val);
	}

}
