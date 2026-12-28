package com.mapit.sup.trade.service;

import java.math.BigDecimal;
import java.util.List;

import jakarta.transaction.Transactional;

import com.mapit.sup.trade.dto.CartItemDTO;
import com.mapit.sup.trade.dto.CartItemPayload;
import com.mapit.sup.trade.entity.CartDto;
import com.mapit.sup.trade.entity.CartEntity;
import com.mapit.sup.trade.entity.Order;

/**
 * 
 * @author Manoj Sethiya
 */
public interface CartService {
	
	CartDto saveCustomerCartDetails(String inventoryId, Integer quantity, String username);

	CartEntity updateCartQuantity(Long cartId, Integer qty);

	void removeCartItem(Long cartId);

	//List<CartEntity> getCartByUser(Long id);
	public List<CartItemDTO> getCartByUser(Long userId);
	

	CartEntity incrementQuantity(Long cartId);

	void clearCart(Long userId);

	CartEntity decrementQuantity(Long cartId);

	void replaceUserCart(Long userId, List<CartItemPayload> items, String string);

	//Order createOrderFromCart(Long id);
	Order createOrderFromCart(Long id, Long paymentMethodId, Long shippingAddressId);
	CartEntity updateCartQuantityAndPrice(Long cartId, Integer quantity, BigDecimal totalPrice);

	//******************************************
	
	 @Transactional // ensures a transaction is active
	    public void removeItem (Long userId, Long inventoryId);
	
	//******************************************
	 public void validateCartInventory(Long userId);
    //******************************************
	 
	 public Order createOrderFromBuyNow(Long userId, Long paymentMode, Long inventoryId,Long quantity, Long shippingAddressId);
	 
	 public void validateBuyNowInventory(Long inventoryId, Long quantity);

}
