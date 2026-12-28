package com.mapit.sup.trade.serviceimpl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.trade.dto.CartItemDTO;
import com.mapit.sup.trade.dto.CartItemPayload;
import com.mapit.sup.trade.entity.CartDto;
import com.mapit.sup.trade.entity.CartEntity;
import com.mapit.sup.trade.entity.Inventory;
import com.mapit.sup.trade.entity.Order;
import com.mapit.sup.trade.entity.OrderItem;
import com.mapit.sup.trade.entity.OrderItemStatus;
import com.mapit.sup.trade.entity.OrderStatus;
import com.mapit.sup.trade.entity.ProductMaster;
import com.mapit.sup.trade.entity.ProductSupplierMapping;
import com.mapit.sup.trade.exception.BadRequestException;
import com.mapit.sup.trade.exception.ResourceNotFoundException;
import com.mapit.sup.trade.repository.CartRepository;
import com.mapit.sup.trade.repository.InventoryRepository;
import com.mapit.sup.trade.repository.OrderItemStatusRepository;
import com.mapit.sup.trade.repository.OrderRepository;
import com.mapit.sup.trade.repository.OrderStatusRepository;
import com.mapit.sup.trade.repository.ProductMasterRepository;
import com.mapit.sup.trade.repository.SupplierProductMappingRepository;
import com.mapit.sup.trade.service.CartService;

/**
 * 
 * @author Manoj Sethiya
 */
@Service
public class CartServiceImpl implements CartService {

	public static final Logger logger = LoggerFactory.getLogger(CartServiceImpl.class);

	@Autowired
	private ProductMasterRepository productMasterRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private InventoryRepository inventoryRepo;

	@Autowired
	private CartRepository cartRepository;

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private OrderStatusRepository orderStatusRepository;

	@Autowired
	private OrderItemStatusRepository orderItemStatusRepository;

	@Autowired
	private SupplierProductMappingRepository productSupplierMappingRepository;
	

	@Autowired
	private InventoryRepository inventoryRepository;

	CartServiceImpl(ProductMasterRepository productMasterRepository) {
		this.productMasterRepository = productMasterRepository;
	}

	// --------------------------------------------------------
	// ADD ITEM TO CART (MAIN METHOD)
	// --------------------------------------------------------
	@Override
	@Transactional
	public CartDto saveCustomerCartDetails(String inventoryId, Integer quantity, String username) {

		logger.info("saveCustomerCartDetails called | inventoryId: {}, quantity: {}, username: {}", inventoryId,
				quantity, username);

		CartDto bean = null;

		try {
			Long.valueOf(inventoryId.trim());
		} catch (NumberFormatException e) {
			logger.warn("Invalid inventoryId format: {}", inventoryId, e);
			throw new BadRequestException("Invalid inventoryId format");
		}

		try {

			if (inventoryId == null || username == null) {
				logger.warn("inventoryId or username is null");
				throw new BadRequestException("inventoryId and username are required");
			}

			Optional<Inventory> oinventory = inventoryRepo.findById(Long.valueOf(inventoryId));
			if (oinventory.isEmpty()) {
				logger.warn("Inventory not found for id: {}", inventoryId);
				throw new ResourceNotFoundException("Inventory not found for id " + inventoryId);
			}

			Users dbuser = userRepository.findByUsername(username);
			if (dbuser == null) {
				logger.warn("User not found with username: {}", username);
				throw new ResourceNotFoundException("User not found: " + username);
			}
			Long userId = dbuser.getId();
			
			Inventory inventory = oinventory.get();
			CartEntity existingItem = cartRepository.findByUserIdAndInventoryId(userId, inventory.getId());
			logger.info("Existing item found for user {}: {}", userId, existingItem != null);

			if (existingItem != null) {
				logger.info("Existing item : ", existingItem.getId());
//					int newQty = (quantity != null && quantity > 0) ? quantity : 1;//FIXME - why setting quantity to 1

				if (existingItem.getQuantity() != null && existingItem.getUnitPrice() != null) {

					existingItem.setQuantity(existingItem.getQuantity() + quantity);
					existingItem.setTotalPrice(
							existingItem.getUnitPrice().multiply(BigDecimal.valueOf(existingItem.getQuantity())));
				}
//				if (existingItem.getQuantity() != null) {
////						existingItem.setQuantity(existingItem.getQuantity() + newQty);
//					existingItem.setQuantity(existingItem.getQuantity() + quantity);
//				}
//
//				if (existingItem.getUnitPrice() != null) {
//					existingItem.setTotalPrice(
//							existingItem.getUnitPrice().multiply(BigDecimal.valueOf(existingItem.getQuantity())));
//				}

				existingItem.setModifiedDate(new Date());

				CartEntity obj = cartRepository.save(existingItem);

				logger.info("Updated existing cart item | inventoryId: {}, userId: {}, newQty: {}", inventory.getId(),
						userId, existingItem.getQuantity());

				return convertCartEntityToBean(obj);
			}

			// Create cart as no existing item exists
			if (inventory.getSalePrice() == null) {
				logger.error("Sale price not found for inventory item ", inventory.getId());
				return null;
			}

			CartEntity cart = new CartEntity();
			cart.setUserId(userId);
			cart.setProductId(inventory.getProductMasterId());
			cart.setProductVariantId(inventory.getId());
			cart.setSupplierId(Long.valueOf(inventory.getSupplierId()));
			cart.setProductMappingId(inventory.getProductMappingId());

			/*
			 * if(inventory.getProductMasterId() != null) { ProductMaster pmRecord =
			 * productMasterRepository.findOne(inventory.getProductMasterId()); if(pmRecord
			 * != null) {
			 * 
			 * } }
			 */
//			String productName = productMasterRepository.findOne(inventory.getProductMasterId()) != null
//					? productMasterRepository.findOne(inventory.getProductMasterId()).getProductName()
//					: "Unknown Product";
			String productName = "Unknown Product";

			if (inventory != null && inventory.getProductMasterId() != null) {
				Optional<ProductMaster> pm = productMasterRepository.findById(inventory.getProductMasterId());

				if (pm.isPresent() && pm.get().getProductName() != null) {
					productName = pm.get().getProductName();
				} else {
					logger.warn("ProductMaster not found or productName null for productMasterId={}",
							inventory.getProductMasterId());
				}
			} else {
				logger.warn("Inventory or productMasterId is null while resolving product name");
			}

			cart.setProductName(productName);
			cart.setInventoryId(inventory.getId());
			cart.setWarehouseId(inventory.getWarehouseId());
			cart.setBatchNo(inventory.getBatchNo());
			cart.setInventoryId(inventory.getId());
//			cart.setQuantity(quantity);

//			int finalQty = (quantity != null && quantity > 0) ? quantity : 1;// FIXME- why one quantity
			int finalQty = quantity;
//			BigDecimal mrp = inventory.getMrp() != null ? new BigDecimal(inventory.getMrp()) : BigDecimal.ZERO;

			BigDecimal salePrice = new BigDecimal(inventory.getSalePrice());
			// inventory.getSalePrice() != null ? new BigDecimal(inventory.getSalePrice())
			// : BigDecimal.ZERO;
			cart.setQuantity(finalQty);
			cart.setUnitPrice(salePrice);
			cart.setTotalPrice(salePrice.multiply(BigDecimal.valueOf(finalQty)));
			cart.setIsActive(true);
			cart.setCreatedDate(new Date());
			cart.setModifiedDate(null);

			CartEntity entity = cartRepository.save(cart);
			bean = convertCartEntityToBean(entity);

			logger.info("New item added to cart | inventoryId: {}, userId: {}, quantity: {}", inventory.getId(), userId,
					finalQty);
			return bean;
		} catch (Exception e) {
			logger.error("Error saving in cart | inventoryId: {}, username: {}", inventoryId, username, e);
			throw new RuntimeException(e);
		}
	}

	public CartDto convertCartEntityToBean(CartEntity cart) {
		// Handle null input to prevent NullPointerException
		if (cart == null) {
			return null;
		}

		CartDto cartDto = new CartDto();

		// Map fields from Entity to DTO
		cartDto.setId(cart.getId());
		cartDto.setUserId(cart.getUserId());
		cartDto.setProductId(cart.getProductId());
		cartDto.setProductVariantId(cart.getProductVariantId());
		cartDto.setSupplierId(Long.toString(cart.getSupplierId()));
//	    cartDto.setSku(cart.getSku());
		cartDto.setProductName(cart.getProductName());
		if (cart.getProductId() != null) {
			productMasterRepository.findById(cart.getProductId()).ifPresent(product -> {
				cartDto.setHindiName(product.getProductNameHindi());
			});
		}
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
	// UPDATE QTY DIRECTLY
	// --------------------------------------------------------
	@Override
	@Deprecated
	public CartEntity updateCartQuantity(Long cartId, Integer qty) {

		logger.info("updateCartQuantity called | cartId: {}, qty: {}", cartId, qty);

		Optional<CartEntity> cartOpt = cartRepository.findById(cartId);
		if (!cartOpt.isPresent()) {
			logger.warn("Cart item not found | cartId: {}", cartId);
			throw new RuntimeException("Cart item not found");
		}

		CartEntity cart = cartOpt.get();
		if (cart.getUnitPrice() == null) {
			throw new RuntimeException("Unit price not found for cart item");
		}
		int finalQty = (qty != null && qty > 0) ? qty : 1;
		cart.setQuantity(finalQty);
		cart.setTotalPrice(cart.getUnitPrice().multiply(BigDecimal.valueOf(finalQty)));
		cart.setModifiedDate(new Date());

		CartEntity updated = cartRepository.save(cart);
		logger.info("Cart quantity updated | cartId: {}, newQty: {}", cartId, finalQty);
		return updated;
	}

	// --------------------------------------------------------
	// REMOVE A SINGLE ITEM
	// --------------------------------------------------------
	@Override
	public void removeCartItem(Long cartId) {
		logger.info("removeCartItem called | cartId: {}", cartId);
		cartRepository.deleteById(cartId);
		logger.info("Cart item removed | cartId: {}", cartId);
	}

	// --------------------------------------------------------
	// CLEAR CART FOR A USER
	// --------------------------------------------------------
	@Override
	@Transactional
	public void clearCart(Long userId) {
		if (userId == null) {
			logger.warn("clearCart called with null userId → guest cart? Skipping delete");
			return;
		}
		try {
			logger.info("Clearing cart | userId={}", userId);
			cartRepository.deleteByUserId(userId);
			logger.info("Cart cleared successfully | userId={}", userId);
		} catch (Exception e) {
			logger.error("Error clearing cart | userId={}: {}", userId, e.getMessage(), e);
			throw new RuntimeException("Failed to clear cart for userId " + userId, e);
	}
	}

	// --------------------------------------------------------
	// FETCH CART ITEMS FOR USER
	// --------------------------------------------------------
//	@Override
//	public List<CartEntity> getCartByUser(Long userId) {
//		logger.info("getCartByUser called | userId: {}", userId);
//		return cartRepository.findAllByUserId(userId);
//	}


	@Override
	public List<CartItemDTO> getCartByUser(Long userId) {

	    List<CartEntity> cartItems = cartRepository.findAllByUserId(userId);
	    List<CartItemDTO> out = new ArrayList<>();

	    for (CartEntity c : cartItems) {

	        CartItemDTO d = new CartItemDTO();

	        // ===== CART DATA =====
	        d.id = c.getId();
	        d.userId = c.getUserId();
	        
	        d.inventoryId = c.getInventoryId();
	        d.productId = c.getProductId();
	        d.productVariantId = c.getProductVariantId();
	        d.supplierId = c.getSupplierId();

	        d.sku = c.getSku();
	        d.productName = c.getProductName();
	        if (c.getProductId() != null) {
	            productMasterRepository.findById(c.getProductId()).ifPresent(product -> {
	                d.hindiName = product.getProductNameHindi();
	            });
	        }
	        d.warehouseId = c.getWarehouseId();
	        d.productMappingId =c.getProductMappingId();
	        d.batchNo = c.getBatchNo();
	        d.expiryDate = c.getExpiryDate();
	        

	        d.quantity = c.getQuantity();
	        d.unitPrice = c.getUnitPrice();
	        d.totalPrice = c.getTotalPrice();
	        d.isActive = c.getIsActive();
	        d.status = c.getStatus();
	        d.createdDate = c.getCreatedDate();
	        d.modifiedDate = c.getModifiedDate();
	        
	        
	        
	        // ===== INVENTORY DATA =====
	        if (c.getInventoryId() != null) {
	            Optional<Inventory> o = inventoryRepository.findById(c.getInventoryId());

	            if (o.isPresent()) {
	            	Inventory inv = o.get();
	                d.mrp = inv.getMrp();
	                d.discountAmount = inv.getDiscountAmount();
	                d.gstCgstAmount = inv.getGstCgstAmount();
	                d.gstSgstAmount = inv.getGstSgstAmount();
	                d.gstIgstAmount = inv.getGstIgstAmount();
	                d.gstTotalAmount = inv.getGstTotalAmount();
	                d.salePrice=inv.getSalePrice();
	                
	                String imagePath = inv.getImageUrl1();
	                d.imagePath = imagePath != null ? imagePath : "images/products/" + "Product1.jpg";
	            }
	        }

	        out.add(d);
	    }

	    return out;
	}

	
	
	// --------------------------------------------------------
	// INCREMENT QUANTITY
	// --------------------------------------------------------
	@Override
	@Deprecated
	public CartEntity incrementQuantity(Long cartId) {
		logger.info("incrementQuantity called | cartId: {}", cartId);
		CartEntity cart = cartRepository.findById(cartId).orElseThrow(() -> new RuntimeException("Cart not found"));
		cart.setQuantity(cart.getQuantity() + 1);
		cart.setTotalPrice(cart.getUnitPrice().multiply(BigDecimal.valueOf(cart.getQuantity())));
		cart.setModifiedDate(new Date());
		CartEntity updated = cartRepository.save(cart);
		logger.info("Quantity incremented | cartId: {}, newQty: {}", cartId, updated.getQuantity());
		return updated;
	}

	// --------------------------------------------------------
	// DECREMENT QUANTITY (MIN 1)
	// --------------------------------------------------------
	@Override
	@Deprecated
	public CartEntity decrementQuantity(Long cartId) {
		logger.info("decrementQuantity called | cartId: {}", cartId);
		CartEntity cart = cartRepository.findById(cartId).orElseThrow(() -> new RuntimeException("Cart not found"));
		if (cart.getQuantity() > 1)
			cart.setQuantity(cart.getQuantity() - 1);
		cart.setTotalPrice(cart.getUnitPrice().multiply(BigDecimal.valueOf(cart.getQuantity())));
		cart.setModifiedDate(new Date());
		CartEntity updated = cartRepository.save(cart);
		logger.info("Quantity decremented | cartId: {}, newQty: {}", cartId, updated.getQuantity());
		return updated;
	}

	@Transactional
	@Override
	public void replaceUserCart(Long userId, List<CartItemPayload> items, String status) {

		// 1️⃣ Delete existing cart items for the user
		cartRepository.deleteByUserId(userId);

		// 2️⃣ Save new cart items with status
		for (CartItemPayload item : items) {

			// Validate inventoryId
			if (item.getInventoryId() == null) {
				throw new IllegalArgumentException("InventoryId is required for all cart items");
			}

			// Load inventory
			Optional<Inventory> o = inventoryRepo.findById(item.getInventoryId());
			if (o.isEmpty()) {
				throw new IllegalStateException("Item is out of stock or invalid");
			}
			Inventory inventory = o.get();
			
			Optional<ProductMaster> opm = productMasterRepository.findById(inventory.getProductMasterId());
			if (opm.isEmpty()) {
				throw new IllegalStateException("ProductMaster not found for inventoryId=" + inventory.getId());
			}

			Optional<ProductSupplierMapping> opsm = productSupplierMappingRepository.findById(inventory.getProductMappingId());
			if (opsm.isEmpty()) {
				throw new IllegalStateException(
						"ProductSupplierMapping not found for inventoryId=" + inventory.getId());
			}

			// Optional: handle supplierId safely
			Long supplierId = null;
			try {
				if (inventory.getSupplierId() != null) {
					supplierId = Long.valueOf(inventory.getSupplierId());
				}
			} catch (NumberFormatException e) {
				throw new IllegalStateException("Invalid supplierId for inventoryId=" + inventory.getId());
			}

			// Create cart entity
			CartEntity cartEntity = new CartEntity();
			cartEntity.setUserId(userId);
			cartEntity.setProductId(inventory.getProductMasterId());
			cartEntity.setInventoryId(inventory.getId());
			cartEntity.setProductVariantId(inventory.getId()); // same as inventoryId

			// Safe conversion of supplierId (String to Long)
			if (inventory.getSupplierId() != null) {
				try {
					cartEntity.setSupplierId(Long.valueOf(inventory.getSupplierId()));
				} catch (NumberFormatException e) {
					logger.warn("Invalid supplierId '{}' for inventoryId={}", inventory.getSupplierId(),
							inventory.getId());
					cartEntity.setSupplierId(null);
				}
			}

			cartEntity.setProductMappingId(opsm.get().getId());
			cartEntity.setProductName(opm.get().getProductName());
			cartEntity.setWarehouseId(inventory.getWarehouseId());
			cartEntity.setBatchNo(inventory.getBatchNo());

			cartEntity.setQuantity(item.getQuantity());
			cartEntity.setUnitPrice(BigDecimal.valueOf(item.getPrice()));
			cartEntity.setTotalPrice(BigDecimal.valueOf(item.getPrice() * item.getQuantity()));

			cartEntity.setIsActive(true);
			cartEntity.setCreatedDate(new Date());
			cartEntity.setModifiedDate(null);
			cartEntity.setStatus(status);

			cartRepository.save(cartEntity);

			logger.info("Saved cart item for user {}: inventoryId={}", userId, inventory.getId());
		}
	}

	@Override
	@Transactional
	public Order createOrderFromCart(Long userId,Long paymentMethodId, Long shippingAddressId) {

		logger.info("Starting order creation for userId={}", userId);

		List<CartEntity> cartItems = cartRepository.findAllByUserId(userId);

		if (cartItems == null || cartItems.isEmpty()) {
			throw new BadRequestException("Cart is empty. Cannot create order.");
		}

		try {
//			List<InventoryReservationRequest> reserveList = cartItems.stream().map(
//					c -> new InventoryReservationRequest(c.getProductMappingId(), c.getWarehouseId(), c.getQuantity(), c.getInventoryId()))
//					.collect(Collectors.toList());
//			System.out.println("Reserve list: " + reserveList);
//			Long inventoryReservationId = inventoryService.reserveInventory(reserveList);
//			logger.info("AFTER SAVE reserved qty = {}", inventoryReservationId);

			// ----------------------------------------
			// 3️ Create Order + Items
			// ----------------------------------------
			
//			BigDecimal subtotal = BigDecimal.ZERO;
//
//			for (CartEntity item : cartItems) {
//				if (item.getTotalPrice() == null) {
//					throw new IllegalStateException("Cart item totalPrice is null for cartId " + item.getId());
//				}
//				subtotal = subtotal.add(item.getTotalPrice());
//			}

			BigDecimal subtotal = BigDecimal.ZERO;       // MRP total
			BigDecimal discountTotal = BigDecimal.ZERO; // Discount total
			BigDecimal taxTotal = BigDecimal.ZERO;      // GST total
			BigDecimal saleTotal = BigDecimal.ZERO;     // Sale price total
			BigDecimal shipping = BigDecimal.ZERO;

			for (CartEntity cart : cartItems) {

			    Inventory inventory = inventoryRepository
			            .findById(cart.getInventoryId())
			            .orElseThrow(() -> new RuntimeException(
			                    "Inventory not found for id " + cart.getInventoryId()));

			    int qty = cart.getQuantity();

			    subtotal = subtotal.add(
			            BigDecimal.valueOf(inventory.getMrp())
			                    .multiply(BigDecimal.valueOf(qty)));

			    discountTotal = discountTotal.add(
			            BigDecimal.valueOf(inventory.getDiscountAmount())
			                    .multiply(BigDecimal.valueOf(qty)));

			    taxTotal = taxTotal.add(
			            BigDecimal.valueOf(inventory.getGstTotalAmount())
			                    .multiply(BigDecimal.valueOf(qty)));

			    saleTotal = saleTotal.add(
			            BigDecimal.valueOf(inventory.getSalePrice())
			                    .multiply(BigDecimal.valueOf(qty)));
			}

			
			OrderStatus status = orderStatusRepository.findByStatusId(1L)
					.orElseThrow(() -> new IllegalStateException("Order status not found"));

			OrderItemStatus defaultStatus = orderItemStatusRepository.findByStatusId(1L);
			if (defaultStatus == null) {
				throw new IllegalStateException("Order item status not found");
			}

//			BigDecimal tax = subtotal.multiply(BigDecimal.valueOf(0.05));
//			BigDecimal shipping = BigDecimal.ZERO;
//			BigDecimal discount = BigDecimal.ZERO;
//			BigDecimal total = subtotal.add(tax).add(shipping).subtract(discount);

			Order order = new Order();
			order.setOrderNumber("ORD-" + System.currentTimeMillis());
			order.setUserId(userId);
//			order.setSellerId(cartItems.get(0).getSupplierId());	//FIXME- Remove supplier id from order table

//			OrderStatus status = orderStatusRepository.findByStatusId(1L) // pending or initiated status
//					.orElseThrow(() -> new RuntimeException("Order status not found"));

			order.setOrderStatus(status);
//			order.setWarehouseId(cartItems.get(0).getWarehouseId());	//FIXME- Remove warehouse id from order table
			order.setSubtotalAmount(subtotal);
			order.setTaxAmount(taxTotal);
			order.setShippingAmount(shipping);
			order.setDiscountAmount(discountTotal);
			//order.setTotalAmount(total);
			order.setTotalAmount(
			        saleTotal.add(shipping)
			);
			
			if(shippingAddressId != null) {
				order.setShippingAddressId(shippingAddressId);
				
			}
			
			order.setCreatedBy("system");
			order.setFinancialYearId(1L);
			order.setOrderDate(LocalDateTime.now());
			order.setPaymentStatus("Initiated");
			//order.setPaymentMethodId(1L);// FIXME - fetch it from mst_payment_master
			order.setPaymentMethodId(paymentMethodId);// FIXME - fetch it from mst_payment_master

//			OrderItemStatus defaultStatus = orderItemStatusRepository.findByStatusId(1L);
			// .orElseThrow(() -> new RuntimeException("Item status not found"));

			for (CartEntity cart : cartItems) {
				OrderItem item = new OrderItem();

				item.setOrder(order);
				item.setProductId(cart.getProductId());
				item.setProductVariantId(cart.getProductVariantId());
				item.setProductSku(cart.getSku());
				item.setSellerId(cart.getSupplierId());
				item.setProductName(cart.getProductName());

				item.setQuantity(cart.getQuantity());
//				item.setUnitPrice(cart.getUnitPrice());
//				item.setTotalPrice(cart.getTotalPrice());
//
//				item.setDiscountAmount(BigDecimal.ZERO);
//				item.setTaxAmount(BigDecimal.ZERO);
//				item.setGstRate(BigDecimal.ZERO);
				
				Inventory inventory = inventoryRepository
				        .findById(cart.getInventoryId())
				        .orElseThrow(() -> new RuntimeException("Inventory not found"));

				int qty = cart.getQuantity();

				item.setUnitPrice(BigDecimal.valueOf(inventory.getMrp()));

				item.setTotalPrice(
				        BigDecimal.valueOf(inventory.getSalePrice())
				                .multiply(BigDecimal.valueOf(qty))
				);

				item.setDiscountAmount(
				        BigDecimal.valueOf(inventory.getDiscountAmount())
				                .multiply(BigDecimal.valueOf(qty))
				);

				item.setTaxAmount(
				        BigDecimal.valueOf(inventory.getGstTotalAmount())
				                .multiply(BigDecimal.valueOf(qty))
				);

				item.setGstRate(
				        bd(inventory.getGstCgstPercent())
				                .add(bd(inventory.getGstSgstPercent()))
				                .add(bd(inventory.getGstIgstPercent()))
				);


				item.setItemStatus(defaultStatus);

				item.setWarehouseId(cart.getWarehouseId());
				item.setInventoryId(cart.getInventoryId());
//				item.setInventoryReservationId(inventoryReservationId);

				item.setBatchNo(cart.getBatchNo());
				item.setExpiryDate(cart.getExpiryDate());
				item.setDeliveryDate(null);
				item.setProductMappingId(cart.getProductMappingId());

				order.addItem(item);
			}

			// ----------------------------------------
			// 4️ Save Order
			// ----------------------------------------
			Order savedOrder = orderRepository.save(order);
			logger.info("Order created successfully. orderId={}, userId={}", savedOrder.getOrderId(), userId);

			return savedOrder;
		} catch (Exception e) {
			logger.error("Error in createOrderFromCart");
			e.printStackTrace();
			throw new RuntimeException("Order creation failed: " + e.getMessage(), e);
		}

	}
//**********************create order buy now**************************************
	@Override
	@Transactional
	public Order createOrderFromBuyNow(Long userId, Long paymentMode, Long inventoryId,Long quantity, Long shippingAddressId) {

		logger.info("Starting order creation for userId={}", userId);


		try {

			BigDecimal subtotal = BigDecimal.ZERO;       // MRP total
			BigDecimal discountTotal = BigDecimal.ZERO; // Discount total
			BigDecimal taxTotal = BigDecimal.ZERO;      // GST total
			BigDecimal saleTotal = BigDecimal.ZERO;     // Sale price total
			BigDecimal shipping = BigDecimal.ZERO;

			

			    Inventory inventory = inventoryRepository
			            .findById(inventoryId)
			            .orElseThrow(() -> new RuntimeException(
			                    "Inventory not found for id " + inventoryId));


			    subtotal = subtotal.add(
			            BigDecimal.valueOf(inventory.getMrp())
			                    .multiply(BigDecimal.valueOf(quantity)));

			    discountTotal = discountTotal.add(
			            BigDecimal.valueOf(inventory.getDiscountAmount())
			                    .multiply(BigDecimal.valueOf(quantity)));

			    taxTotal = taxTotal.add(
			            BigDecimal.valueOf(inventory.getGstTotalAmount())
			                    .multiply(BigDecimal.valueOf(quantity)));

			    saleTotal = saleTotal.add(
			            BigDecimal.valueOf(inventory.getSalePrice())
			                    .multiply(BigDecimal.valueOf(quantity)));
			

			
			OrderStatus status = orderStatusRepository.findByStatusId(1L)
					.orElseThrow(() -> new IllegalStateException("Order status not found"));

			OrderItemStatus defaultStatus = orderItemStatusRepository.findByStatusId(1L);
			if (defaultStatus == null) {
				throw new IllegalStateException("Order item status not found");
			}


			Order order = new Order();
			order.setOrderNumber("ORD-" + System.currentTimeMillis());
			order.setUserId(userId);
//			order.setSellerId(cartItems.get(0).getSupplierId());	//FIXME- Remove supplier id from order table

//			OrderStatus status = orderStatusRepository.findByStatusId(1L) // pending or initiated status
//					.orElseThrow(() -> new RuntimeException("Order status not found"));

			order.setOrderStatus(status);
//			order.setWarehouseId(cartItems.get(0).getWarehouseId());	//FIXME- Remove warehouse id from order table
			order.setSubtotalAmount(subtotal);
			order.setTaxAmount(taxTotal);
			order.setShippingAmount(shipping);
			order.setDiscountAmount(discountTotal);
			//order.setTotalAmount(total);
			order.setTotalAmount(
			        saleTotal.add(shipping)
			);
			
			if(shippingAddressId != null) {
				order.setShippingAddressId(shippingAddressId);
				
			}
			
			order.setCreatedBy("system");
			order.setFinancialYearId(1L);
			order.setOrderDate(LocalDateTime.now());
			order.setPaymentStatus("Initiated");
			//order.setPaymentMethodId(1L);// FIXME - fetch it from mst_payment_master
			order.setPaymentMethodId(paymentMode);// FIXME - fetch it from mst_payment_master

//			OrderItemStatus defaultStatus = orderItemStatusRepository.findByStatusId(1L);
			// .orElseThrow(() -> new RuntimeException("Item status not found"));

			
				OrderItem item = new OrderItem();

				item.setOrder(order);
				item.setProductId(inventory.getProductMasterId());
				item.setProductVariantId(inventory.getProductMappingId());
				//item.setProductSku(cart.getSku());
				//item.setSellerId(inventory.getSupplierId());
				item.setSellerId(Long.parseLong(inventory.getSupplierId()));
			
				String productName="unknown Product";
				Optional<ProductMaster> pm = productMasterRepository.findById(inventory.getProductMasterId());

				if (pm.isPresent() && pm.get().getProductName() != null) {
					productName = pm.get().getProductName();
				} else {
					logger.warn("ProductMaster not found or productName null for productMasterId={}",
							inventory.getProductMasterId());
				}
				item.setProductName(productName);

				//item.setQuantity(quantity);
				item.setQuantity(quantity.intValue());

				

				item.setUnitPrice(BigDecimal.valueOf(inventory.getMrp()));

				item.setTotalPrice(
				        BigDecimal.valueOf(inventory.getSalePrice())
				                .multiply(BigDecimal.valueOf(quantity))
				);

				item.setDiscountAmount(
				        BigDecimal.valueOf(inventory.getDiscountAmount())
				                .multiply(BigDecimal.valueOf(quantity))
				);

				item.setTaxAmount(
				        BigDecimal.valueOf(inventory.getGstTotalAmount())
				                .multiply(BigDecimal.valueOf(quantity))
				);

				item.setGstRate(
				        bd(inventory.getGstCgstPercent())
				                .add(bd(inventory.getGstSgstPercent()))
				                .add(bd(inventory.getGstIgstPercent()))
				);


				item.setItemStatus(defaultStatus);

				item.setWarehouseId(inventory.getWarehouseId());
				item.setInventoryId(inventoryId);
//				item.setInventoryReservationId(inventoryReservationId);

				item.setBatchNo(inventory.getBatchNo());
				//item.setExpiryDate(cart.getExpiryDate());
				item.setDeliveryDate(null);
				item.setProductMappingId(inventory.getProductMappingId());

				order.addItem(item);
			

			// ----------------------------------------
			// 4️ Save Order
			// ----------------------------------------
			Order savedOrder = orderRepository.save(order);
			logger.info("Order created successfully. orderId={}, userId={}", savedOrder.getOrderId(), userId);

			return savedOrder;
		} catch (Exception e) {
			logger.error("Error in createOrderFromCart");
			e.printStackTrace();
			throw new RuntimeException("Order creation failed: " + e.getMessage(), e);
		}

	}
	
	
//********************************************************************************

	@Override
	@Transactional
	public CartEntity updateCartQuantityAndPrice(Long cartId, Integer quantity, BigDecimal totalPrice) {

		logger.info("Updating cart quantity and price for cartId={}", cartId);
		CartEntity cart = cartRepository.findById(cartId)
				.orElseThrow(() -> new ResourceNotFoundException("Cart not found with id " + cartId));

		if (quantity == null || quantity <= 0) {
			throw new BadRequestException("Quantity must be greater than zero");
		}

//		int finalQty = (quantity != null && quantity > 0) ? quantity : 1;
		cart.setQuantity(quantity);

		if (totalPrice != null) {
			cart.setTotalPrice(totalPrice);
		} else {
			if (cart.getUnitPrice() == null) {
				throw new IllegalStateException("Unit price is missing for cartId " + cartId);
		}
			cart.setTotalPrice(cart.getUnitPrice().multiply(BigDecimal.valueOf(quantity)));
		}

		cart.setModifiedDate(new Date());

		CartEntity savedCart = cartRepository.save(cart);

		logger.info("Cart updated successfully for cartId={}", cartId);

		return savedCart;

	}

	@Transactional(rollbackOn = Exception.class) // Rollback on any exception
	public void removeItem(Long userId, Long inventoryId) {
		if (userId == null || inventoryId == null) {
			throw new IllegalArgumentException("userId and inventoryId must not be null");
		}
		logger.info("Removing cart item | userId={}, inventoryId={}", userId, inventoryId);
			cartRepository.deleteByUserIdAndInventoryId(userId, inventoryId);
		logger.info("Cart item removed successfully | userId={}, inventoryId={}", userId, inventoryId);

		}
	
	
	//****************************************************************************
	public void validateCartInventory(Long userId) {
        // Fetch cart items of the logged-in user
        List<CartEntity> cartItems = cartRepository.findAllByUserId(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // Loop through each item
        for (CartEntity item : cartItems) {
            Long inventoryId = item.getInventoryId();
            Integer cartQty = item.getQuantity();
            String productName = item.getProductName();
            
            // Check available quantity in inventory
           // Long availableQty = inventoryRepo.findTotalQuantityById(inventoryId);
            Long availableQty = inventoryRepo.findTotalQuantityById(inventoryId) != null
                    ? inventoryRepo.findTotalQuantityById(inventoryId).longValue()
                    : 0L;
            //****************
            Long maxQty = inventoryRepo.findmaxQuantityById(inventoryId);
            Long minQty = inventoryRepo.findminQuantityById(inventoryId);
            //*******************
            if (availableQty == 0) {
                throw new RuntimeException(
                        "Product '" + productName + "' is currently out of stock."
                );
            }
            // ****************************************************
           
            
            if (minQty != null && availableQty < minQty) {
                throw new RuntimeException(
                        "Product '" + productName +
                                "' is temporarily unavailable. Minimum order quantity is "
                                + minQty + " but only " + availableQty + " left in stock."
                );
            }
            
            if (minQty != null && cartQty < minQty) {
                throw new RuntimeException(
                        "Product '" + productName +
                                "' requires minimum quantity of " + minQty +
                                ". Please update your cart."
                );
            }


            if (maxQty != null && cartQty > maxQty) {
                throw new RuntimeException(
                        "Product '" + productName +
                                "' allows maximum quantity of " + maxQty +
                                ". Please reduce quantity."
                );
            }

            // ****************************************************

            if (cartQty > availableQty) {
                throw new RuntimeException(
                        "Only " + availableQty +
                                " item(s) available for '" + productName +
                                "', but you have " + cartQty + " in cart."
                );
            }
        }
    }
	//*************************************************************************************
	
	private BigDecimal bd(Number val) {
	    return val == null ? BigDecimal.ZERO : BigDecimal.valueOf(val.doubleValue());
	}
//********************validate buy now cart inventory**********************************
	
	public void validateBuyNowInventory(Long inventoryId,Long quantity) {
	    Inventory inventory = inventoryRepo.findById(inventoryId)
	        .orElseThrow(() -> new RuntimeException("Inventory not found"));
	    String productName="unknown Product";
		Optional<ProductMaster> pm = productMasterRepository.findById(inventory.getProductMasterId());

		if (pm.isPresent() && pm.get().getProductName() != null) {
			productName = pm.get().getProductName();
		} else {
			logger.warn("ProductMaster not found or productName null for productMasterId={}",
					inventory.getProductMasterId());
		}
	    validateSingleInventoryItem(inventory, quantity, productName);
	}
	
	private void validateSingleInventoryItem(Inventory inventory, Long cartQty, String productName) {
	    Long availableQty = inventory.getQuantityAvailable() != null
	            ? inventory.getQuantityAvailable().longValue() : 0L;
	    Long maxQty = inventory.getMaxQuantity();   // assuming getter exists
	    Long minQty = inventory.getMinQuantity();   // assuming getter exists

	    if (availableQty == 0)
	        throw new RuntimeException("Product '" + productName + "' is currently out of stock.");

	    if (minQty != null && availableQty < minQty)
	        throw new RuntimeException("Product '" + productName + "' is temporarily unavailable. Only " + availableQty + " left.");

	    if (minQty != null && cartQty < minQty)
	        throw new RuntimeException("Product '" + productName + "' requires minimum quantity of " + minQty + ".");

	    if (maxQty != null && cartQty > maxQty)
	        throw new RuntimeException("Product '" + productName + "' allows maximum quantity of " + maxQty + ".");

	    if (cartQty > availableQty)
	        throw new RuntimeException("Only " + availableQty + " item(s) available for '" + productName + "'.");
	}
//*************************************************************************************
}