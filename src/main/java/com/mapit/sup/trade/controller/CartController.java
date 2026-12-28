package com.mapit.sup.trade.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.InsufficientStockException;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.trade.bean.Cart;
import com.mapit.sup.trade.bean.CartBeanDto;
import com.mapit.sup.trade.bean.CartInfoBean;
import com.mapit.sup.trade.bean.CartItemRequest;
import com.mapit.sup.trade.bean.CustomerBean;
import com.mapit.sup.trade.bean.GuestCartto;
import com.mapit.sup.trade.cart.dto.UpdateCartRequest;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.dto.BuyNowRequest;
import com.mapit.sup.trade.dto.CartItemDTO;
import com.mapit.sup.trade.dto.CartPayload;
import com.mapit.sup.trade.dto.OrderResponseDTO;
import com.mapit.sup.trade.entity.CartDto;
import com.mapit.sup.trade.entity.CartEntity;
import com.mapit.sup.trade.entity.Customer;
import com.mapit.sup.trade.entity.Inventory;
import com.mapit.sup.trade.entity.Order;
import com.mapit.sup.trade.entity.OrderItem;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.enums.WhatsappEvent;
import com.mapit.sup.trade.exception.BadRequestException;
import com.mapit.sup.trade.repository.CartRepository;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.repository.InventoryRepository;
import com.mapit.sup.trade.service.CartInfoService;
import com.mapit.sup.trade.service.CartService;
import com.mapit.sup.trade.service.CustomerService;
import com.mapit.sup.trade.service.InventoryService;
import com.mapit.sup.trade.service.InvoiceService;
import com.mapit.sup.trade.service.OrderService;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.trade.service.SendWhatsappMessageNotifications;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;


/**
 * 
 * @author Manoj Sethiya
 */
@RestController
@RequestMapping("/mpmart")
public class CartController {

	@Autowired
	private CartService cartService;

	@Autowired
	private CustomerService customerService;

	@Autowired
	private CartInfoService cartInfoService;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private InventoryRepository inventoryRepository;

	@Autowired
	private InventoryService inventoryService;

	@Autowired
	private OrderService orderService;

	@Autowired
	private InvoiceService invoiceService;
	
	@Autowired
	private SendWhatsappMessageNotifications sendWhatsappMessageNotifications;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;
	
	@Autowired
    private CustomerRepository customerRepository;
	
	@Autowired 
	private CartRepository cartRepository;

	public static final Logger logger = LoggerFactory.getLogger(CartController.class);

	@PostMapping(value = "/mergeCart", consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiResponse<Object>> mergeCart(@RequestBody GuestCartto guestCart,
			HttpServletRequest request) {
		logger.info("mergeCart - start");

		try {
			if (guestCart == null || guestCart.getItems() == null || guestCart.getItems().isEmpty()) {
				logger.info("No guest cart items to merge");
				return ResponseEntity.ok(new ApiResponse<>(true, "No guest cart items to merge", null));
			}

			// Get logged-in user
			User user = SUPUtil.getUserDetail();
			if (user == null || user.getUsername() == null) {
				logger.warn("mergeCart - user not logged in");
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
						.body(new ApiResponse<>(false, "User not logged in", null));
				}

			Users dbuser = userRepository.findByUsername(user.getUsername());
			if (dbuser == null || dbuser.getUsername() == null) {
				logger.warn("mergeCart - user not found in DB for username={}", user.getUsername());
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new ApiResponse<>(false, "User not found", null));
			}

			for (CartItemRequest item : guestCart.getItems()) {

				if (item != null && item.getInventoryId() != null && item.getQuantity() != null) {
				cartService.saveCustomerCartDetails(String.valueOf(item.getInventoryId()), item.getQuantity(),
						dbuser.getUsername());
				} else {
					logger.warn("Skipping invalid guest cart item: {}", item);
			}
			}
			
			logger.info("Guest cart merged successfully for user={}", dbuser.getUsername());
			return ResponseEntity.ok(new ApiResponse<>(true, "Guest cart merged successfully", null));

		} catch (Exception e) {
			logger.error("Unexpected error in mergeCart", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Unable to merge guest cart", e.getMessage()));
		}
	}

	@RequestMapping(value = "/addToCart", method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiResponse<CartDto>> addToCartDataFromInventory(@RequestBody CartBeanDto cartDto,
			HttpServletRequest request) {
		logger.info("addToCartDataFromInventory - start");

		try {
			// 1️ Basic validation
			if (cartDto == null) {
				logger.warn("Request body is null");
				return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Request body cannot be null", null));
			}

			if (cartDto.getInventoryId() == null) {
				logger.warn("InventoryId is missing in request");
				return ResponseEntity.badRequest().body(new ApiResponse<>(false, "InventoryId is required", null));
			}

			if (cartDto.getQuantity() == null) {
				logger.warn("Quantity is missing in request");
				return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Quantity is required", null));
			}
            
			long inventoryId;
			
			try {
				inventoryId = Long.parseLong(cartDto.getInventoryId());
				logger.info("inventoty id:{}",inventoryId );
			} catch (NumberFormatException e) {
				logger.warn("Invalid inventoryId format: {}", cartDto.getInventoryId(), e);
				return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Invalid inventoryId format", null));
			}

			int quantity = cartDto.getQuantity();
			
			User user = SUPUtil.getUserDetail();
	        if (user == null || user.getUsername() == null) {
	            logger.warn("User not logged in");
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                    .body(new ApiResponse<>(false, "User not logged in", null));
	        }

	        Users dbuser = userRepository.findByUsername(user.getUsername());
	        if (dbuser == null || dbuser.getUsername() == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(new ApiResponse<>(false, "User not found", null));
	        }
			logger.info("quantity = : {}",quantity);
			//******************
			Long maxQty = inventoryRepository.findmaxQuantityById(inventoryId);
			logger.info("maxQty = : {}",maxQty);
			
			Long minQty = inventoryRepository.findminQuantityById(inventoryId);
			logger.info("minQty = : {}",minQty);
			
			/*if(minQty==null) {
				minQty=0L;
			}
			if(minQty!=null && minQty>0) {
				quantity = minQty.intValue();
			}*/
//			Long existingQty = cartRepository.findExistingQuantityById(inventoryId);
			Long existingQty = cartRepository.findExistingQuantityByInventoryAndCustomer(inventoryId, dbuser.getId());
	        
	        if (existingQty == null) {
	            existingQty = 0L;
	        }
			logger.info("existingQty = : {}",existingQty);
            //******************
			Long availableQty = inventoryRepository.findTotalQuantityById(inventoryId);

			if (availableQty == null) {
				logger.warn("Inventory not found for id={}", inventoryId);
				return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Inventory not found", null));
			}

			if (quantity > availableQty) {
				logger.warn("Requested quantity {} exceeds available {} for inventoryId={}", quantity, availableQty,
						inventoryId);
				return ResponseEntity.badRequest()
						.body(new ApiResponse<>(false, "Added quantity exceeds available stock", null));
			}
			
			if (quantity > 10) {
				logger.warn("Requested quantity {} exceeds max limit 10", quantity);
				return ResponseEntity.badRequest()
						.body(new ApiResponse<>(false, "Max 10 quantity allowed, Please reduce quantity", null));
			}
          //****************************************************
			   if (existingQty == null) {
		            existingQty = 0L;
		        }


		        if (maxQty != null && (existingQty + quantity) > maxQty) {
		            logger.warn("Max quantity exceeded. existing={}, requested={}, max={}",
		                    existingQty, quantity, maxQty);

		            return ResponseEntity.badRequest()
		                    .body(new ApiResponse<>(false,
		                            "Max quantity allowed is " + maxQty + ", Please reduce quantity",
		                            null));
		        }
               

          //****************************************************

			// 3️ Save cart
			CartDto cartDtoResponse = cartService.saveCustomerCartDetails(String.valueOf(inventoryId), quantity,
					dbuser.getUsername());
			
			return ResponseEntity.status(HttpStatus.CREATED)
					.body(new ApiResponse<>(true, "Item added to cart successfully", cartDtoResponse));

		} catch (Exception e) {
			logger.error("Unexpected error adding product to cart", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(false,
					e.getMessage() != null ? e.getMessage() : "Unexpected error occurred", null));
		}

	}

	public CartDto convertCartEntityToBean(CartEntity cart) {
		if (cart == null) {
			return null;
		}
		CartDto cartDto = new CartDto();
		cartDto.setId(cart.getId());
		cartDto.setUserId(cart.getUserId());
		cartDto.setProductId(cart.getProductId());
		cartDto.setProductVariantId(cart.getProductVariantId());
		cartDto.setSupplierId(Long.toString(cart.getSupplierId()));
//	    cartDto.setSku(cart.getSku());
		cartDto.setProductName(cart.getProductName());
		cartDto.setWarehouseId(cart.getWarehouseId());
		cartDto.setInventoryId(cart.getInventoryId());
		cartDto.setQuantity(cart.getQuantity());
		cartDto.setUnitPrice(new Double(cart.getUnitPrice().doubleValue()));
		cartDto.setTotalPrice(new Double(cart.getTotalPrice().doubleValue()));
		cartDto.setCreatedDate(cart.getCreatedDate());
		cartDto.setProductMappingId(cart.getProductMappingId());
		return cartDto;
	}

	// --------------------------------------------------------
	// GET CART FOR CURRENT USER
	// --------------------------------------------------------
//	@RequestMapping(value = "/cart", method = RequestMethod.GET)
//	public ResponseEntity<ApiResponse<List<CartEntity>>> getMyCart() {
//
//		try {
//			user = SUPUtil.getUserDetail();
//			if (user == null || user.getUsername() == null) {
//				return ResponseEntity.ok(new ApiResponse<>(false, "User not logged in", new ArrayList<>()));
//			}
//
//			Users u = userRepository.findByUsername(user.getUsername());
//			if (u == null || u.getId() == null) {
//				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//						.body(new ApiResponse<>(false, "User not found", new ArrayList<>()));
//			}
//
//			List<CartEntity> cartItems = cartService.getCartByUser(u.getId());
//			logger.info("Number of Items found in User's cart: ", cartItems != null ? cartItems.size() : 0);
//			return ResponseEntity.ok(new ApiResponse<>(true, "Cart fetched successfully", cartItems));
//
//		} catch (Exception e) {
//			logger.error("Error fetching cart", e);
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//					.body(new ApiResponse<>(false, "Failed to load cart", new ArrayList<>()));
//		}
//	}
	
	@RequestMapping(value = "/cart", method = RequestMethod.GET)
	public ResponseEntity<ApiResponse<List<CartItemDTO>>> getMyCart() {

		try {
			User user = SUPUtil.getUserDetail();
			if (user == null || user.getUsername() == null) {
				return ResponseEntity.ok(new ApiResponse<>(false, "User not logged in", new ArrayList<>()));
			}

			Users u = userRepository.findByUsername(user.getUsername());
			if (u == null || u.getId() == null) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new ApiResponse<>(false, "User not found", new ArrayList<>()));
			}

			List<CartItemDTO> cartItems = cartService.getCartByUser(u.getId());
			logger.info("Number of Items found in User's cart: ", cartItems != null ? cartItems.size() : 0);
		    return ResponseEntity.ok(new ApiResponse<>(true, "Cart fetched successfully", cartItems));

		} catch (Exception e) {
			logger.error("Error fetching cart", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Failed to load cart", new ArrayList<>()));
		}
	}
	
	

	@PostMapping("/createOrderFromCart/{isCOD}")
	public ResponseEntity<?> createOrder(@RequestParam(required = false) Long shippingAddressId , @PathVariable String isCOD) {
		
		
		try {
			
			logger.info("Starting order creation, isCOD={}", isCOD);
			
			User o = SUPUtil.getUserDetail();
			if (o == null || o.getUsername() == null) {
				logger.warn("Unauthorized access: user not logged in");
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
						.body(new ApiResponse<>(false, "User not found. Please login.", null));
			}

			Users user = userRepository.findByUsername(o.getUsername());
			logger.warn("User not found in DB for username={}", o.getUsername());
			if (user == null || user.getId() == null) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
						.body(new ApiResponse<>(false, "User not found. Please login.", null));
			}

			// Create order

           //Order order = cartService.createOrderFromCart(user.getId());
         //*****************************************************
              Long paymentMethodId = "1".equals(isCOD) ? 1L : 2L;
              Order order = cartService.createOrderFromCart(user.getId(), paymentMethodId, shippingAddressId);
         //****************************************************
			
			if (order == null || order.getOrderId() == null) {
				logger.error("Order creation failed for userId={}", user.getId());
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new ApiResponse<>(false, "Order creation failed. Try again.", null));
			}
			//*********************************
			  // Set payment method ---
	        if ("1".equals(isCOD)) {
	            order.setPaymentMethodId(1L); // COD
	        } else {
	            order.setPaymentMethodId(2L); // Online Payment
	        }

			//**********************************
			logger.info("Order created successfully. orderId={}, userId={}", order.getOrderId(), user.getId());
			
		//	if ("1".equals(isCOD)) {
			//*******************************
			if (order.getPaymentMethodId() == 1L) { // COD

			//*******************************
				logger.info("COD selected for orderId={}", order.getOrderId());
				// COD logic here - same as on getting success response from payment

				// 1 - Reduce inventory ONLY after successful payment
				inventoryService.reduceInventoryAfterOrder2(order.getItems());
				logger.info("Inventory reduced successfully on success response");

				// 2 - Update order status as 2 (CONFIRMED) on successful payment
				OrderResponseDTO res = orderService.updateOrderStatus(Long.valueOf(order.getOrderId()), 2L,
						order.getUserId());
				logger.info("Order status updated successfully: {}", res);

				// 3 - Update order-item status AS 2 (CONFIRMED) on successful payment
				for (OrderItem item : order.getItems()) {
					orderService.updateOrderItemStatus(item.getOrderItemId(), 2L, order.getUserId());
				}
				logger.info("Order item status updated successfully");
				
				//********success sms***********************
				 Optional<Customer> cxBean = customerRepository.findByUsersId(user.getId());
				 if(cxBean.isPresent()) {
					 
					 logger.info("customer id: {}", user.getId());
					 logger.info("customer details: {}", cxBean.get());
					 
					 if(cxBean.get() != null && order.getOrderId()!= null) {
						 
						 String mobileNo = cxBean.get().getMobileNo();
						 String userName = cxBean.get().getFirstName();
						 String orderNo = String.valueOf(order.getOrderNumber());
						 logger.info("mob: {}", mobileNo);
						 logger.info("userName: {}", userName);
						 logger.info("orderNo: {}", orderNo);
						 
						 try {
							 sendSmsMessageNotifications.sendSmsMessage(
									SmsEvent.ORDER_PLACED, "en", mobileNo, List.of(userName, orderNo));
						 } catch (Exception smsEx) {
							 logger.error("Failed SMS ORDER_PLACED for COD orderId={}", order.getOrderId(), smsEx);
						 }
                   //*********success whatsapp msg************************
						 logger.info(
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
							 logger.error("Failed WhatsApp ORDER_PLACED for COD orderId={}", order.getOrderId(), waEx);
						 }

						 try {
							 sendSmsMessageNotifications.sendSmsMessage(
									 SmsEvent.COD_CONFIRMATION,
									 "en",
									 mobileNo,
									 Arrays.asList(
											 userName != null ? userName : "",
											 orderNo != null ? orderNo : ""));
						 } catch (Exception smsEx) {
							 logger.error("Failed SMS COD_CONFIRMATION for orderId={}", order.getOrderId(), smsEx);
						 }
					 }
				 }

				// 4 - Generate Invoice
				invoiceService.createInvoice(order.getOrderId().toString(), order.getTotalAmount());
				logger.info("Invoice generated");

				// 5 - clear cart
				Long userId = order.getUserId();
				cartService.clearCart(userId);
				logger.info("Cart cleared");

			}

			return ResponseEntity.ok(new ApiResponse<>(true, "Order created successfully", order));

		}
		// 5️ Business exception (specific first)
		catch (InsufficientStockException e) {
			logger.warn("Insufficient stock. inventoryId={}, productMappingId={}, availableQty={}", e.getInventoryId(),
					e.getProductMappingId(), e.getAvailableQty());

			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ApiResponse<>(false, "Insufficient stock for some items", stockErrorData(e)));
		}
		// 6️ Other runtime exceptions
		catch (RuntimeException e) {
			logger.error("Runtime exception while creating order", e);
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(false, e.getMessage(), null));
		}
		// 7️ Final safety net
		catch (Exception e) {
			logger.error("Unexpected error in createOrder", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Order cannot be created. Try again later.", null));
		}
	}
	
	//**************************buy now create order************************************
	
	@PostMapping("/buyNow/createOrder")
	public ResponseEntity<?> createBuyNowOrder(@RequestBody BuyNowRequest request) {
	//public ResponseEntity<?> createOrder(@RequestParam(required = false) Long shippingAddressId , @PathVariable String isCOD) {
		
		
		try {
			
			//logger.info("Starting order creation, isCOD={}", isCOD);
			
			User o = SUPUtil.getUserDetail();
			if (o == null || o.getUsername() == null) {
				logger.warn("Unauthorized access: user not logged in");
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
						.body(new ApiResponse<>(false, "User not found. Please login.", null));
			}

			Users user = userRepository.findByUsername(o.getUsername());
			logger.warn("User not found in DB for username={}", o.getUsername());
			if (user == null || user.getId() == null) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
						.body(new ApiResponse<>(false, "User not found. Please login.", null));
			}
System.out.println("user.getId() --->"+user.getId());
			// Create order

         //*****************************************************
              Long paymentMethodId = (request.getPaymentMode() == 0) ? 2L : 1L;
              Order order = cartService.createOrderFromBuyNow(user.getId(), paymentMethodId,request.getInventoryId(),
                                                              request.getQuantity(),request.getShippingAddressId());
              logger.info("shipping address", request.getShippingAddressId());
         //****************************************************
			
			if (order == null || order.getOrderId() == null) {
				logger.error("Order creation failed for userId={}", user.getId());
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body(new ApiResponse<>(false, "Order creation failed. Try again.", null));
			}
			//*********************************
			
			//**********************************
			logger.info("Order created successfully. orderId={}, userId={}", order.getOrderId(), user.getId());
			
		//	if ("1".equals(isCOD)) {
			//*******************************
			if (order.getPaymentMethodId() == 1L) { // COD

			//*******************************
				logger.info("COD selected for orderId={}", order.getOrderId());
				// COD logic here - same as on getting success response from payment

				// 1 - Reduce inventory ONLY after successful payment
				inventoryService.reduceInventoryAfterOrder2(order.getItems());
				logger.info("Inventory reduced successfully on success response");

				// 2 - Update order status as 2 (CONFIRMED) on successful payment
				OrderResponseDTO res = orderService.updateOrderStatus(Long.valueOf(order.getOrderId()), 2L,
						order.getUserId());
				logger.info("Order status updated successfully: {}", res);

				// 3 - Update order-item status AS 2 (CONFIRMED) on successful payment
				for (OrderItem item : order.getItems()) {
					orderService.updateOrderItemStatus(item.getOrderItemId(), 2L, order.getUserId());
				}
				logger.info("Order item status updated successfully");
				
				//********success sms***********************
				 Optional<Customer> cxBean = customerRepository.findByUsersId(user.getId());
				 if(cxBean.isPresent()) {
					 
					 logger.info("customer id: {}", user.getId());
					 logger.info("customer details: {}", cxBean.get());
					 
					 if(cxBean.get() != null && order.getOrderId()!= null) {
						 
						 String mobileNo = cxBean.get().getMobileNo();
						 String userName = cxBean.get().getFirstName();
						 String orderNo = order.getOrderNumber() != null
								 ? String.valueOf(order.getOrderNumber())
								 : "";
						 logger.info("mob: {}", mobileNo);
						 logger.info("userName: {}", userName);
						 logger.info("orderNo: {}", orderNo);
						 
						 try {
							 sendSmsMessageNotifications.sendSmsMessage(
									SmsEvent.ORDER_PLACED, "en", mobileNo, List.of(
											userName != null ? userName : "",
											orderNo));
						 } catch (Exception smsEx) {
							 logger.error("Failed SMS ORDER_PLACED for buyNow orderId={}", order.getOrderId(), smsEx);
						 }
                   //*********success whatsapp msg************************
						 logger.info(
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
							        Arrays.asList(userName, orderNo)
							);
						 } catch (Exception waEx) {
							 logger.error("Failed WhatsApp ORDER_PLACED for buyNow COD orderId={}", order.getOrderId(), waEx);
						 }

						 try {
							 sendSmsMessageNotifications.sendSmsMessage(
									 SmsEvent.COD_CONFIRMATION,
									 "en",
									 mobileNo,
									 Arrays.asList(
											 userName != null ? userName : "",
											 orderNo));
						 } catch (Exception smsEx) {
							 logger.error("Failed SMS COD_CONFIRMATION for buyNow orderId={}", order.getOrderId(), smsEx);
						 }
					 }
				 }

				// 4 - Generate Invoice
				invoiceService.createInvoice(order.getOrderId().toString(), order.getTotalAmount());
				logger.info("Invoice generated");


			}

			return ResponseEntity.ok(new ApiResponse<>(true, "Order created successfully", order));

		}
		// 5️ Business exception (specific first)
		catch (InsufficientStockException e) {
			logger.warn("Insufficient stock. inventoryId={}, productMappingId={}, availableQty={}", e.getInventoryId(),
					e.getProductMappingId(), e.getAvailableQty());

			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ApiResponse<>(false, "Insufficient stock for some items", stockErrorData(e)));
		}
		// 6️ Other runtime exceptions
		catch (RuntimeException e) {
			logger.error("Runtime exception while creating order", e);
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse<>(false, e.getMessage(), null));
		}
		// 7️ Final safety net
		catch (Exception e) {
			logger.error("Unexpected error in createOrder", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Order cannot be created. Try again later.", null));
		}
	}
	
	
	//**********************************************************************************
	
	

	// --------------------------------------------------------
	// UPDATE QUANTITY
	// --------------------------------------------------------
	@RequestMapping(value = "/cart/updateQuantity", method = RequestMethod.POST)
	@Deprecated
	public ResponseEntity<ApiResponse<Object>> updateQuantity(@RequestParam Long cartId,
			@RequestParam Integer qty) {

		ResponseObject response = new ResponseObject();

		try {
			cartService.updateCartQuantity(cartId, qty);
			response.setSuccessMessage("Cart Updated");
		} catch (Exception e) {
			response.setErrorMessage("Unable to update quantity");
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	// --------------------------------------------------------
	// INCREMENT - HELPER METHODS
	// --------------------------------------------------------
	@RequestMapping(value = "/cart/increment", method = RequestMethod.POST)
	@Deprecated
	public ResponseEntity<ApiResponse<Object>> increment(@RequestParam Long cartId) {
		ResponseObject response = new ResponseObject();
		try {
			cartService.incrementQuantity(cartId);
			response.setSuccessMessage("Quantity Increased");
		} catch (Exception e) {
			response.setErrorMessage("Error updating cart");
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	// --------------------------------------------------------
	// DECREMENT- HELPER METHODS
	// --------------------------------------------------------
	@RequestMapping(value = "/cart/decrement", method = RequestMethod.POST)
	@Deprecated
	public ResponseEntity<ApiResponse<Object>> decrement(@RequestParam Long cartId) {
		ResponseObject response = new ResponseObject();
		try {
			cartService.decrementQuantity(cartId);
			response.setSuccessMessage("Quantity Decreased");
		} catch (Exception e) {
			response.setErrorMessage("Error updating cart");
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	// --------------------------------------------------------
	// REMOVE SINGLE ITEM- HELPER METHODS
	// --------------------------------------------------------
	@RequestMapping(value = "/cart/remove", method = RequestMethod.DELETE)
	public ResponseEntity<ApiResponse<Object>> remove(@RequestParam Long cartId) {
		ResponseObject response = new ResponseObject();
		try {
			cartService.removeCartItem(cartId);
			response.setSuccessMessage("Item Removed");
		} catch (Exception e) {
			response.setErrorMessage("Unable to remove item");
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	// --------------------------------------------------------
	// CLEAR CART
	// --------------------------------------------------------
	@RequestMapping(value = "/cart/clear", method = RequestMethod.DELETE)
	public ResponseEntity<ApiResponse<Object>> clearCart() {

		ResponseObject response = new ResponseObject();
		try {
			// CHANGED — block clear for guest users
			User user = SUPUtil.getUserDetail();
			if (user == null || user.getUsername() == null) {
				response.setErrorMessage("Guest users cannot clear backend cart.");
				return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
			}

			CustomerBean customer = customerService.findByMobileNo(user.getUsername());
			if (customer == null || customer.getId() == null) {
				response.setErrorMessage("User not found");
				return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
			}
			cartService.clearCart(customer.getId());
			response.setSuccessMessage("Cart Cleared");
		} catch (Exception e) {
			logger.error("An error occurred in clear cart ", e);
			response.setErrorMessage("Unable to clear cart");
		}
		return ResponseEntity.ok(ApiResponse.fromResponseObject(response));
	}

	@PostMapping("/removeFromCart")
	public ResponseEntity<?> removeFromCart(@RequestBody Map<String, Object> payload) {

		User user = SUPUtil.getUserDetail();
		if (user == null || user.getUsername() == null) {
			logger.warn("Unauthorized access attempt to removeFromCart");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
					new ApiResponse<>(false, "Unauthorized", Collections.singletonMap("errorMessage", "Unauthorized")));
		}

		try {
			Object o = payload.get("inventoryId");
			if (o == null) {
				logger.warn("inventoryId missing in request by user={}", user.getUsername());
				return ResponseEntity.badRequest().body(new ApiResponse<>(false, "InventoryId missing",
						Collections.singletonMap("errorMessage", "Item not found in inventory")));
			}

			Users u = userRepository.findByUsername(user.getUsername());
			logger.warn("User not found in DB: username={}", user.getUsername());
			if (u == null || u.getId() == null) {
				logger.warn("User not found in DB: username={}", user.getUsername());
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new ApiResponse<>(false, "User not found", Collections.emptyMap()));
			}

				Long userId = u.getId();
			Long inventoryId;
			try {
				inventoryId = Long.valueOf(o.toString());
			} catch (NumberFormatException nfe) {
				logger.warn("Invalid inventoryId format: {}", o);
				return ResponseEntity.badRequest()
						.body(new ApiResponse<>(false, "Invalid inventoryId format", Collections.emptyMap()));
			}

			cartService.removeItem(userId, inventoryId);
			logger.info("Item removed from cart for userId={}, inventoryId={}", userId, inventoryId);

			return ResponseEntity.ok(new ApiResponse<>(true, "Item removed from cart", Collections.emptyMap()));

		} catch (Exception e) {
			logger.error("Unexpected error in removeFromCart for user={}", user.getUsername(), e);

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse<>(false,
					"Unable to remove item from cart due to server error", Collections.emptyMap()));
		}
	}

	@PutMapping("/updateCartQuantityAndPrice/{cartId}/{inventoryId}")
	public ResponseEntity<?> updateCartQuantityAndPrice(@PathVariable Long cartId, @PathVariable Long inventoryId,
			@RequestBody UpdateCartRequest request) {

		
		// Get logged-in user
        User user = SUPUtil.getUserDetail();
        if (user == null || user.getUsername() == null) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse<>(false, "User not found", null));
        }

        Users dbUser = userRepository.findByUsername(user.getUsername());
        if (dbUser == null) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse<>(false, "User not found", null));
        }
        
        
		if (request == null) {
			throw new BadRequestException("Request body is missing");
		}

		if (request.getQuantity() == null || request.getQuantity() <= 0) {
			throw new BadRequestException("Quantity must be greater than zero");
		}

		if (request.getTotalPrice() == null) {
			throw new BadRequestException("Total price is required");
		}

		logger.info("Updating cartId={} with quantity={} for inventoryId={}", cartId, request.getQuantity(),
				inventoryId);

		Long userId = dbUser.getId();
			  // ****************************************************
			CartEntity cartEntity = cartRepository.findByIdAndInventoryId(cartId,inventoryId);
	        Long maxQty = inventoryRepository.findmaxQuantityById(inventoryId);
	        Long minQty = inventoryRepository.findminQuantityById(inventoryId);
	        //Long availableQty = inventoryRepository.findTotalQuantityById(inventoryId);
	        //Long existingQty = cartRepository.findExistingQuantityById(inventoryId);
	        
	        Long existingQty = cartRepository.findExistingQuantityByInventoryAndCustomer(inventoryId,userId);
			logger.info("existingQty = : {}",existingQty);
	        Integer requestedQty = request.getQuantity();
	        
	        try {

	            if (cartEntity == null) {
	                return ResponseEntity.badRequest()
	                        .body(new ApiResponse<>(false,
	                                "Cart item not found for inventoryId: " + inventoryId,
	                                null));
	            }

	            String productName = cartEntity.getProductName();

	            // 🔹 Fetch inventory ONCE
	            Inventory inventory = inventoryRepository.findById(inventoryId)
	                    .orElse(null);

	            if (inventory == null) {
	                return ResponseEntity.badRequest()
	                        .body(new ApiResponse<>(false,
	                                "Inventory not found for product '" + productName + "'",
	                                null));
	            }

	            Long availableQty = inventory.getQuantityAvailable() != null
	                    ? inventory.getQuantityAvailable().longValue()
	                    : 0L;


	            logger.info("Product={}, AvailableQty={}, MinQty={}, MaxQty={}",
	                    productName, availableQty, minQty, maxQty);

	            //  Out of stock
	            if (availableQty == 0) {
	                return ResponseEntity.badRequest()
	                        .body(new ApiResponse<>(false,
	                                "Product '" + productName + "' is currently out of stock.",
	                                null));
	            }

	            //  Requested less than minimum
	           /* if (minQty != null && requestedQty < minQty) {
	                return ResponseEntity.badRequest()
	                        .body(new ApiResponse<>(false,
	                                "Product '" + productName +
	                                        "' requires minimum quantity of " + minQty + ".",
	                                null));
	            }*/

	            //  Requested more than maximum
	            if (maxQty != null && requestedQty > maxQty) {
	                return ResponseEntity.badRequest()
	                        .body(new ApiResponse<>(false,
	                                "Product '" + productName +
	                                        "' allows maximum quantity of " + maxQty + ".",
	                                null));
	            }


	        // ****************************************************

			boolean isQtyAvailable = isQuantityAvailableInInventory(request.getQuantity(), inventoryId);
			if (!isQtyAvailable && existingQty<minQty) {
				throw new BadRequestException("Quantity not available in inventory");
			}

			logger.info("Quantity requested: {}, Is quantity available in inventory: {}", request.getQuantity(),
					isQtyAvailable);

			/*if (!isQtyAvailable) {
				// Quantity not available → status=false, message at top level
				return ResponseEntity.ok(new ApiResponse<>(false, "Quantity not available in inventory", null));
			}*/
			
	
			CartEntity updated = cartService.updateCartQuantityAndPrice(cartId, request.getQuantity(),
					request.getTotalPrice());

			if (updated == null) {
				throw new IllegalStateException("Cart update failed unexpectedly");
			}
			logger.info("Cart updated successfully for cartId={}", cartId);

			return ResponseEntity.ok(new ApiResponse<>(true, "Cart updated successfully", updated));

		} catch (Exception e) {
			logger.error("An error occurred in updateCartQuantityAndPrice", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Unable to update cart quantity", null));
		}
	}
	
	private boolean isQuantityAvailableInInventory(Integer requestedQuantity, Long inventoryId) {

		if (requestedQuantity == null || inventoryId == null) {
			return false;
		}

		try {
			Optional<Inventory> optionalInventory = inventoryRepository.findById(inventoryId);

			if (!optionalInventory.isPresent()) {
				return false;
			}

			Inventory inventory = optionalInventory.get();
			Double availableQty = inventory.getQuantityAvailable();

			if (availableQty == null) {
				return false;
			}
			return requestedQuantity.doubleValue() <= availableQty;
		} catch (Exception e) {
			logger.error("An error occurred in isQuantityAvailableInInventory ", e);
			return false;
		}

	}
	//**********************************************************************
	@PostMapping("/validateInventory")
	public ResponseEntity<ApiResponse<Map<String, Object>>> validateCartInventory(HttpServletRequest request) {
		User user = SUPUtil.getUserDetail();
		if (user == null || user.getUsername() == null) {
			return ResponseEntity.badRequest().body(ApiResponse.fail("User not found"));
		}

		Users dbUser = userRepository.findByUsername(user.getUsername());
		if (dbUser == null) {
			return ResponseEntity.badRequest().body(ApiResponse.fail("User not found"));
		}

		try {
			cartService.validateCartInventory(dbUser.getId());
			return ResponseEntity.ok(ApiResponse.ok("All cart items have sufficient stock", null));
		} catch (InsufficientStockException ise) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(ApiResponse.fail(ise.getMessage(), stockErrorData(ise)));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.fail(e.getMessage()));
		} catch (Exception e) {
			logger.error("Error validating cart inventory", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail("Unable to validate inventory. Try again later."));
		}
	}

	//**********************validate buy now inventory*********************************

	@PostMapping("/buyNow/validateInventory")
	public ResponseEntity<ApiResponse<Map<String, Object>>> validateBuyNowInventory(
			@RequestBody BuyNowRequest request) {
		User user = SUPUtil.getUserDetail();
		if (user == null || user.getUsername() == null) {
			return ResponseEntity.badRequest().body(ApiResponse.fail("User not found"));
		}

		Users dbUser = userRepository.findByUsername(user.getUsername());
		if (dbUser == null) {
			return ResponseEntity.badRequest().body(ApiResponse.fail("User not found"));
		}

		try {
			cartService.validateBuyNowInventory(request.getInventoryId(), request.getQuantity());
			return ResponseEntity.ok(ApiResponse.ok("Sufficient stock available", null));
		} catch (InsufficientStockException ise) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(ApiResponse.fail(ise.getMessage(), stockErrorData(ise)));
		} catch (RuntimeException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.fail(e.getMessage()));
		} catch (Exception e) {
			logger.error("Error validating buy-now inventory", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail("Unable to validate inventory."));
		}
	}

	private static Map<String, Object> stockErrorData(InsufficientStockException ise) {
		Map<String, Object> data = new HashMap<>();
		data.put("errorCode", "INSUFFICIENT_STOCK");
		data.put("inventoryId", ise.getInventoryId());
		data.put("productMappingId", ise.getProductMappingId());
		data.put("availableQty", ise.getAvailableQty());
		return data;
	}

	//*********************************************************************************
	
	//******************************************************************
    // --------------------------------------------------------
	// Fetch cart for UI
	// --------------------------------------------------------
	@RequestMapping(value = "/fetchCartDataVal", method = RequestMethod.GET)
	@Deprecated
	public ResponseEntity<ApiResponse<Object>> fetchCartData2(HttpServletRequest request, Model model) {

		User user = SUPUtil.getUserDetail();
		try {
			if (user == null) {
				Cart guestCart = new Cart();
				guestCart.setCartBeanList(new ArrayList<CartInfoBean>());
				guestCart.setCustomerBean(null);
				guestCart.setTotalQuantity(0);
				return ResponseEntity.ok(ApiResponse.ok("Cart fetched successfully", guestCart));
			}

			CustomerBean customer = customerService.findByMobileNo(user.getUsername());
			if (customer != null) {
				List<CartInfoBean> myCart = cartInfoService.fetchCartByCustomerOnlyInProcess(customer.getId());

				Cart cart = new Cart();
				if (myCart != null) {
					cart.setCartBeanList(myCart);
				}
				cart.setCustomerBean(customer);
				cart.setTotalQuantity((myCart != null && !myCart.isEmpty()) ? myCart.size() : 0);

				return ResponseEntity.ok(ApiResponse.ok("Cart fetched successfully", cart));
			}
		} catch (Exception e) {
			logger.error("Error in fetchCartDataVal", e);
			return ResponseEntity.ok(ApiResponse.fail("Failed to fetch cart"));
		}
		return ResponseEntity.ok(ApiResponse.ok("Cart fetched successfully", null));
	}

	@PostMapping("/saveCartBeforeCheckout")
	@Deprecated
	public ResponseEntity<?> saveCartBeforeCheckout(@RequestBody CartPayload payload, HttpServletRequest request) {

//		return ResponseEntity.ok().build();

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		logger.info("Principal class = {}", authentication.getPrincipal().getClass());

		if (authentication == null || !authentication.isAuthenticated()) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(ApiResponse.fail("Please login to continue."));
		}

		UserDetails userDetails = (UserDetails) authentication.getPrincipal();

		String username = userDetails.getUsername();

//	    User user = SUPUtil.getUserDetail();
		Long userId = null;

		if (userDetails != null && username != null) {
			Users user1 = userRepository.findByUsername(username);
			if (user1 != null)
				userId = user1.getId();
		}

		if (userId == null) {
			Map<String, Object> error = new HashMap<>();
			error.put("errorCode", "USER_NOT_LOGGED_IN");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(ApiResponse.fail("Please login to continue.", error));
		}
		try {
			cartService.replaceUserCart(userId, payload.getItems(), "order_initiated");

			Map<String, Object> payloadResp = new HashMap<>();
			payloadResp.put("items", payload.getItems());
			payloadResp.put("status", "order_initiated");

			return ResponseEntity.ok(ApiResponse.ok("Cart saved before checkout", payloadResp));
		} catch (IllegalStateException ex) {
			Map<String, Object> error = new HashMap<>();
			error.put("errorCode", "ITEM_NOT_AVAILABLE");
			return ResponseEntity.status(HttpStatus.CONFLICT).body(ApiResponse.fail(ex.getMessage(), error));
		} catch (Exception ex) {
			Map<String, Object> error = new HashMap<>();
			error.put("errorCode", "INTERNAL_ERROR");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(ApiResponse.fail("Something went wrong. Please try again.", error));
		}
	}
	//*************************validate max/min qty**************
	private void validateMaxQuantity(Integer requestedQty, Long inventoryId) {

	    if (requestedQty == null || inventoryId == null) {
	        throw new BadRequestException("Invalid request data");
	    }

	    Long maxQty = inventoryRepository.findmaxQuantityById(inventoryId);

	    if (maxQty != null && requestedQty > maxQty) {
	        throw new BadRequestException(
	            "Max quantity allowed is " + maxQty + ", Please reduce quantity"
	        );
	    }
	}
	
	private void validateMaxQuantityForAdd(Long inventoryId, Integer requestedQty) {

	    if (inventoryId == null || requestedQty == null) {
	        throw new BadRequestException("Invalid request data");
	    }

	    Long maxQty = inventoryRepository.findmaxQuantityById(inventoryId);

	    Long existingQty = cartRepository.findExistingQuantityById(inventoryId);

	    if (existingQty == null) {
	        existingQty = 0L;
	    }

	    if (maxQty != null && (existingQty + requestedQty.longValue()) > maxQty) {
	        throw new BadRequestException(
	            "Max quantity allowed is " + maxQty + ", Please reduce quantity"
	        );
	    }
	}

//*****************************************************************************
}


