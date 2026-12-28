package com.mapit.sup.trade.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import jakarta.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mapit.sup.service.CommonService;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.OrderResponseDTO;
import com.mapit.sup.trade.dto.UniPayInitiateResponse;
import com.mapit.sup.trade.dto.UniPayPaymentResponseDTO;
import com.mapit.sup.trade.entity.Customer;
import com.mapit.sup.trade.entity.Order;
import com.mapit.sup.trade.entity.OrderItem;
import com.mapit.sup.trade.entity.UniPayPaymentTxn;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.enums.WhatsappEvent;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.repository.OrderRepository;
import com.mapit.sup.trade.service.CartService;
import com.mapit.sup.trade.service.InventoryService;
import com.mapit.sup.trade.service.InvoiceService;
import com.mapit.sup.trade.service.OrderService;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.trade.service.SendWhatsappMessageNotifications;
import com.mapit.sup.trade.service.UniPayPaymentService;
import com.mapit.sup.trade.serviceimpl.UniPayPaymentServiceImpl;

@Controller
@RequestMapping("/api/payments/unipay")
public class UniPayPaymentController {

    private final OrderRepository orderRepository;
     
    
	@Value("${app.host}")
    private String host;
	
    private static final Logger log = LoggerFactory.getLogger(UniPayPaymentController.class);
    
//    private final RestTemplate restTemplate = new RestTemplate();

    private final UniPayPaymentService uniPayPaymentService;

    // ✅ OPTIONAL: for statusQuery manual endpoint (debug/admin)
    private final UniPayPaymentServiceImpl uniPayPaymentServiceImpl;

    // ✅ React base (keep default but allow override from properties)
    @Value("${frontend.base.url}")
     //@Value("${frontend.base.url:http://localhost:3000/aajiveekamart}")
    //@Value("${frontend.base.url:http://http://raman-coe.mapit.gov.in:8080/aajiveekamart}")
    private String frontendBaseUrl;

    @Autowired
	private InventoryService inventoryService;
    
    @Autowired
    private CartService cartService;

    @Autowired
	private OrderService orderService;

    @Autowired
	private InvoiceService invoiceService;
    
    @Autowired
    private CommonService commonService;
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    SendWhatsappMessageNotifications sendWhatsappMessageNotifications;

    @Autowired
    private SendSmsMessageNotifications sendSmsMessageNotifications;
    
    public UniPayPaymentController(UniPayPaymentService uniPayPaymentService,
			UniPayPaymentServiceImpl uniPayPaymentServiceImpl, OrderRepository orderRepository) {
        this.uniPayPaymentService = uniPayPaymentService;
        this.uniPayPaymentServiceImpl = uniPayPaymentServiceImpl;
        this.orderRepository = orderRepository;
    }

    // ✅ PATH VARIABLE VERSION
    @PostMapping("/initiate/{orderId}")
    @ResponseBody
	public ResponseEntity<ApiResponse<UniPayInitiateResponse>> initiateByPath(
			@PathVariable("orderId") String orderId, HttpServletRequest request) throws Exception {

        log.info("UNIPAY initiate called: orderId={}", orderId);
        
        String createdBy = "SYSTEM";
		UniPayInitiateResponse resp = uniPayPaymentService.initiatePayment(orderId, createdBy, request);
		return toUniPayApiResponse(resp);
    }

    // ✅ Query-param version (optional)
    @RequestMapping(value = "/initiate", method = {RequestMethod.GET, RequestMethod.POST})
    @ResponseBody
	public ResponseEntity<ApiResponse<UniPayInitiateResponse>> initiateByParam(
			@RequestParam("orderId") String orderId, HttpServletRequest request) throws Exception {

        log.info("UNIPAY initiate called(param): orderId={}", orderId);

        String createdBy = "SYSTEM";
		UniPayInitiateResponse resp = uniPayPaymentService.initiatePayment(orderId, createdBy, request);
		return toUniPayApiResponse(resp);
    }

	private static ResponseEntity<ApiResponse<UniPayInitiateResponse>> toUniPayApiResponse(
			UniPayInitiateResponse resp) {
		if (resp == null) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail("Payment initiate failed"));
		}
		if (!resp.isStatus()) {
			return ResponseEntity.badRequest()
					.body(ApiResponse.fail(resp.getMessage() != null ? resp.getMessage() : "Payment initiate failed"));
		}
		return ResponseEntity.ok(ApiResponse.ok(
				resp.getMessage() != null ? resp.getMessage() : "Payment initiated", resp));
	}

    @RequestMapping(value = "/response", method = {RequestMethod.POST, RequestMethod.GET})
	public String response(@RequestParam(value = "EncTransaction", required = false) String EncTransaction,
            @RequestParam(value = "encData", required = false) String encData,
            @RequestParam(value = "enc_data", required = false) String enc_data,
            @RequestParam(value = "ServiceKey", required = false) String serviceKeyFromGateway,
			HttpServletRequest request) {
    	
        try {
        	
            String encrypted = firstNonBlank(EncTransaction, encData, enc_data);
			if (encrypted == null || encrypted.trim() == null || encrypted.trim().isEmpty()) {
                return "redirect:" + frontendBaseUrl + "/payment/result?status=FAILED&reason=EMPTY_RESPONSE";
            }

            UniPayPaymentResponseDTO dto = uniPayPaymentService.parseResponse(encrypted);

			UniPayPaymentTxn txn = uniPayPaymentService.updateTxnFromResponse(dto, "UNIPAY_CALLBACK");

            // ✅ If service prevents duplicate txn insert, it may return null
            if (txn == null) {
                log.warn("UNIPAY callback processed but txn already existed. Redirecting with status from dto.");
                String mappedStatus = dto.getStatus() != null ? dto.getStatus() : "FAILED";
				return "redirect:" + frontendBaseUrl + "/payment/result?status=" + mappedStatus;
            }

			if (txn != null) {

				// Step0- parse orderid, custid and check for order and orderitems
				Long orderId = null;
				Long customerId = null;
				try {
					orderId = Long.valueOf(txn.getOrderId());
				} catch (NumberFormatException e) {
					log.error("Invalid orderId in txn: {}", txn.getOrderId(), e);
					return "redirect:" + frontendBaseUrl + "/payment/result?status=ERROR";
				}
				try {
					customerId = Long.valueOf(txn.getCustomerId());
					log.info("customer id: {}", customerId);
				} catch (NumberFormatException e) {
					log.error("Invalid customerId in txn: {}", txn.getCustomerId(), e);
					return "redirect:" + frontendBaseUrl + "/payment/result?status=ERROR";
				}

				// Get order
    			Order order = orderRepository.findByOrderIdWithItems(Long.valueOf(txn.getOrderId()));
				if (order == null) {
					log.error("Order not found for orderId={}", orderId);
					return "redirect:" + frontendBaseUrl + "/payment/result?status=ERROR";
				}

				// Get order items
				List<OrderItem> items = order.getItems();
				if (items == null || items.isEmpty()) {
					log.warn("No order items found for orderId={}", orderId);
					return "redirect:" + frontendBaseUrl + "/payment/result?status=ERROR";
				}
    			
				if (txn.getStatus() != null && txn.getStatus().equals("SUCCESS")) {

					log.info("Payment successful response");
    			
					// 1 - Reduce inventory ONLY after successful payment
					inventoryService.reduceInventoryAfterOrder2(order.getItems());
					log.info("Inventory reduced successfully on success response");
    			
					// 2 - Update order status as 2 (CONFIRMED) on successful payment
					OrderResponseDTO res = orderService.updateOrderStatus(Long.valueOf(txn.getOrderId()), 2L,
							customerId);
					log.info("Order status updated successfully: {}", res);
					
					//********success sms***********************
					 Optional<Customer> cxBean = customerRepository.findByUsersId(customerId);
					 if(cxBean.isPresent()) {
						 
						 log.info("customer id: {}", customerId);
						 log.info("customer details: {}", cxBean.get());
						 
						 if(cxBean.get() != null && orderId!= null) {
							 
							 String mobileNo = cxBean.get().getMobileNo();
							 String userName = cxBean.get().getFirstName();
							 String orderNo = String.valueOf(order.getOrderNumber());
							 log.info("mob: {}", mobileNo);
							 log.info("userName: {}", userName);
							 log.info("orderNo: {}", orderNo);
							 
							 sendSmsMessageNotifications.sendSmsMessage(
										SmsEvent.ORDER_PLACED, "en", mobileNo, List.of(userName, orderNo));
                        //*********success whatsapp msg************************
							 log.info(
									    "sendWhatsappMessage CALLED | event={} | lang={} | mobile={} | vars={}",
									    WhatsappEvent.ORDER_PLACED,
									    "en",
									    mobileNo,
									    Arrays.asList(userName, orderNo)
									);
							 try {
								 sendWhatsappMessageNotifications.sendWhatsappMessage(
								        WhatsappEvent.ORDER_PLACED,
								        "en", //language code
								        mobileNo,
								        Arrays.asList(userName,orderNo)
								);
							 } catch (Exception waEx) {
								 log.error("Failed WhatsApp ORDER_PLACED for orderId={}", orderId, waEx);
							 }

							 try {
								 sendSmsMessageNotifications.sendSmsMessage(
										 SmsEvent.PAYMENT_SUCCESSFUL,
										 "en",
										 mobileNo,
										 Arrays.asList(
												 userName != null ? userName : "",
												 orderNo != null ? orderNo : ""));
							 } catch (Exception smsEx) {
								 log.error("Failed SMS PAYMENT_SUCCESSFUL for orderId={}", orderId, smsEx);
							 }
						 }
					 }
					//******************************************
    			
					// 3 - Update order-item status AS 2 (CONFIRMED) on successful payment
    			for (OrderItem item : items) {
						orderService.updateOrderItemStatus(item.getOrderItemId(), 2L, customerId);
    			}
					log.info("Order item status updated successfully");
    			
					// 4 - Generate Invoice
					invoiceService.createInvoice(txn.getOrderId(), txn.getAmount());
					log.info("Invoice generated");
    			
					// 5 - clear cart
    			String userId = txn.getCustomerId();
    			cartService.clearCart(Long.valueOf(userId));
					log.info("Cart cleared");

    		} else {
					// Failure transaction response case - update order and order items status
//					{"errorCode":400,"errorMessage":"Requested Data Error","errorDetails":null,"orderId":null,"timeStamp":"11-01-2026 09:02:42"}

					log.info("Payment failed response for txnId={}, customerId={}, txn details={}",
							txn != null ? txn.getId() : "null", txn != null ? txn.getCustomerId() : "null", txn);

					// 1 - Update order status as 10 (PAYMENT FAILED)
					OrderResponseDTO res = orderService.updateOrderStatus(Long.valueOf(txn.getOrderId()), 10L,
							customerId);
    			log.info("Order status updated successfully: {}", res);

					// 2 - Update order-item status AS 2 (PAYMENT FAILED)
    			for (OrderItem item : items) {
						orderService.updateOrderItemStatus(item.getOrderItemId(), 10L, customerId);
    			}
					log.info("Order item status updated successfully");

					try {
						Optional<Customer> failCx = customerRepository.findByUsersId(customerId);
						if (failCx.isPresent() && order != null) {
							String mobileNo = failCx.get().getMobileNo();
							String userName = failCx.get().getFirstName();
							String orderNo = order.getOrderNumber() != null
									? String.valueOf(order.getOrderNumber())
									: "";
							sendSmsMessageNotifications.sendSmsMessage(
									SmsEvent.PAYMENT_FAILED,
									"en",
									mobileNo,
									Arrays.asList(
											userName != null ? userName : "",
											orderNo));
						}
					} catch (Exception smsEx) {
						log.error("Failed SMS PAYMENT_FAILED for orderId={}", orderId, smsEx);
					}
				}
    			
    		}

			return "redirect:" + frontendBaseUrl + "/payment/result?orderId=" + txn.getOrderId() + "&status="
					+ txn.getStatus();

        } catch (Exception e) {
            log.error("UNIPAY callback error", e);
            return "redirect:" + frontendBaseUrl + "/payment/result?status=FAILED&reason=SERVER_ERROR";
        }
    }
    
   public String getUserName() {
	   Authentication authentication =  SecurityContextHolder.getContext().getAuthentication();

		System.out.println("Principal class = {}"+ authentication.getPrincipal().getClass());

		if (authentication == null || !authentication.isAuthenticated()) {
			UserDetails userDetails = (UserDetails) authentication.getPrincipal();
			if(userDetails != null) {
				return userDetails.getUsername();
			}
		}
		return null;
		
   }

//	public OrderResponseDTO callUpdateOrderStatusInternal(String orderId, Long statusId) {
//
//    	String url = host + "/api/orders/internal/" + orderId + "/status/" + statusId;
//    	
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);
//
//        return restTemplate.exchange(
//                url,
//                HttpMethod.PUT,
//                requestEntity,
//                OrderResponseDTO.class
//        ).getBody();
//    }
//
//	
//	public OrderItem callUpdateOrderItemStatusInternal(
//	        Long orderItemId,
//	        Long statusId
//	) {
//	    String url = host
//	            + "/api/orders/internal/order-item/"
//	            + orderItemId
//	            + "/status/"
//	            + statusId;
//
//	    HttpHeaders headers = new HttpHeaders();
//	    headers.setContentType(MediaType.APPLICATION_JSON);
//
//	    HttpEntity<Void> requestEntity = new HttpEntity<>(headers);
//
//	    return restTemplate.exchange(
//	            url,
//	            HttpMethod.PUT,
//	            requestEntity,
//	            OrderItem.class
//	    ).getBody();
//	}

	@GetMapping("/statusQuery")
    @ResponseBody
    public ResponseEntity<String> statusQueryManual(
			@RequestParam(value = "minutesOld", defaultValue = "30") int minutesOld) {
        try {
            uniPayPaymentServiceImpl.runStatusQueryForPendingRequests(minutesOld);
            return ResponseEntity.ok("OK");
        } catch (Exception e) {
            log.error("UNIPAY manual statusQuery error", e);
            return ResponseEntity.status(500).body("FAILED");
        }
    }

    private static String firstNonBlank(String... vals) {
		if (vals == null)
			return null;
        for (String v : vals) {
			if (v != null && !v.trim().isEmpty())
				return v.trim();
        }
        return null;
    }
    
		}
