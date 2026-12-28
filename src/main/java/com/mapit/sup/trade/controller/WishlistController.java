package com.mapit.sup.trade.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.entity.SrlmSHG;
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.SrlmSHGRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.trade.dto.ApiResponse;
import com.mapit.sup.trade.entity.Inventory;
import com.mapit.sup.trade.entity.ProductMaster;
import com.mapit.sup.trade.entity.WishlistEntity;
import com.mapit.sup.trade.repository.InventoryRepository;
import com.mapit.sup.trade.repository.ProductMasterRepository;
import com.mapit.sup.trade.repository.WishlistRepository;
import com.mapit.sup.util.SUPUtil;

/**
 * Customer wishlist (item #13). Login-required, keyed by inventoryId.
 * Stored in tbl_wishlist; unique (user_id, inventory_id) keeps toggle idempotent.
 */
@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

	@Autowired
	private WishlistRepository wishlistRepository;

	@Autowired
	private InventoryRepository inventoryRepository;

	@Autowired
	private ProductMasterRepository productMasterRepository;

	@Autowired
	private SrlmSHGRepository srlmSHGRepository;

	@Autowired
	private UserRepository userRepository;

	/** Logged-in DB user, or null when no/invalid token. */
	private Users currentUser() {
		User user = SUPUtil.getUserDetail();
		if (user == null || user.getUsername() == null) {
			return null;
		}
		return userRepository.findByUsername(user.getUsername());
	}

	/** Lightweight: only wishlisted inventory IDs (fills hearts on listing pages). */
	@GetMapping("/ids")
	public ResponseEntity<?> wishlistIds() {
		Users user = currentUser();
		if (user == null || user.getId() == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(new ApiResponse<>(false, "User not logged in", null));
		}
		List<Long> ids = wishlistRepository.findInventoryIdsByUserId(user.getId());
		return ResponseEntity.ok(new ApiResponse<>(true, "Wishlist ids fetched", ids));
	}

	/** Full wishlist with product-card fields so Web/App card models can be reused. */
	@GetMapping
	public ResponseEntity<?> wishlist() {
		Users user = currentUser();
		if (user == null || user.getId() == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(new ApiResponse<>(false, "User not logged in", null));
		}

		List<WishlistEntity> rows = wishlistRepository.findByUserIdOrderByIdDesc(user.getId());
		List<Inventory> inventories = new ArrayList<>();
		Map<Long, WishlistEntity> wishlistByInvId = new HashMap<>();
		for (WishlistEntity row : rows) {
			Optional<Inventory> invOpt = inventoryRepository.findById(row.getInventoryId());
			if (invOpt.isEmpty()) {
				continue; // inventory deleted after wishlisting — skip silently
			}
			Inventory inv = invOpt.get();
			inventories.add(inv);
			wishlistByInvId.put(inv.getId(), row);
		}

		Set<String> supplierIds = inventories.stream()
				.map(Inventory::getSupplierId)
				.filter(id -> id != null && !id.isEmpty())
				.collect(Collectors.toSet());
		Map<String, SrlmSHG> shgMap = new HashMap<>();
		if (!supplierIds.isEmpty()) {
			shgMap = srlmSHGRepository.findByShgGroupCodeIn(supplierIds).stream()
					.filter(s -> s.getShgGroupCode() != null)
					.collect(Collectors.toMap(SrlmSHG::getShgGroupCode, s -> s, (a, b) -> a));
		}

		List<Map<String, Object>> items = new ArrayList<>();
		for (Inventory inv : inventories) {
			WishlistEntity row = wishlistByInvId.get(inv.getId());
			String productName = null;
			String hindiName = null;
			if (inv.getProductMasterId() != null) {
				ProductMaster master = productMasterRepository.findById(inv.getProductMasterId()).orElse(null);
				if (master != null) {
					productName = master.getProductName();
					hindiName = master.getProductNameHindi();
				}
			}
			double qty = inv.getQuantityAvailable() != null ? inv.getQuantityAvailable() : 0d;
			boolean enabled = inv.getIsEnabled() == null || inv.getIsEnabled() == 1;

			Map<String, Object> item = new LinkedHashMap<>();
			item.put("wishlistId", row.getId());
			item.put("inventoryId", inv.getId());
			item.put("productMasterId", inv.getProductMasterId());
			item.put("productName", productName);
			item.put("hindiName", hindiName);
			item.put("sellingPrice", inv.getSalePrice());
			item.put("salePrice", inv.getSalePrice());
			item.put("mrp", inv.getMrp());
			item.put("discountPercent", inv.getDiscountPercent());
			item.put("quantityAvailable", inv.getQuantityAvailable());
			item.put("inStock", enabled && qty > 0);
			item.put("imageUrl1", inv.getImageUrl1());
			item.put("supplierId", inv.getSupplierId());
			SrlmSHG shg = inv.getSupplierId() != null ? shgMap.get(inv.getSupplierId()) : null;
			item.put("shgGroupName", shg != null ? shg.getGroupName() : null);
			item.put("districtName", shg != null ? shg.getDistrictName() : null);
			item.put("flipkartProductLink", inv.getFlipkartProductLink());
			item.put("amazonProductLink", inv.getAmazonProductLink());
			item.put("otherEcommerceLink", inv.getOtherEcommerceLink());
			items.add(item);
		}
		return ResponseEntity.ok(new ApiResponse<>(true, "Wishlist fetched", items));
	}

	/** Toggle: adds when absent, removes when present. Returns final state. */
	@PostMapping("/toggle")
	@Transactional
	public ResponseEntity<?> toggle(@RequestBody Map<String, Object> request) {
		Users user = currentUser();
		if (user == null || user.getId() == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(new ApiResponse<>(false, "User not logged in", null));
		}
		Long inventoryId = parseLong(request.get("inventoryId"));
		if (inventoryId == null) {
			return ResponseEntity.badRequest().body(new ApiResponse<>(false, "inventoryId missing", null));
		}
		if (inventoryRepository.findById(inventoryId).isEmpty()) {
			return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Item not found in inventory", null));
		}

		boolean wishlisted;
		Optional<WishlistEntity> existing = wishlistRepository.findByUserIdAndInventoryId(user.getId(), inventoryId);
		if (existing.isPresent()) {
			wishlistRepository.deleteByUserIdAndInventoryId(user.getId(), inventoryId);
			wishlisted = false;
		} else {
			WishlistEntity row = new WishlistEntity();
			row.setUserId(user.getId());
			row.setInventoryId(inventoryId);
			row.setCreatedDate(new Date());
			wishlistRepository.save(row);
			wishlisted = true;
		}

		Map<String, Object> data = new LinkedHashMap<>();
		data.put("inventoryId", inventoryId);
		data.put("wishlisted", wishlisted);
		return ResponseEntity.ok(new ApiResponse<>(true, wishlisted ? "Added to wishlist" : "Removed from wishlist", data));
	}

	/** Explicit remove (wishlist page). */
	@DeleteMapping("/{inventoryId}")
	@Transactional
	public ResponseEntity<?> remove(@PathVariable Long inventoryId) {
		Users user = currentUser();
		if (user == null || user.getId() == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(new ApiResponse<>(false, "User not logged in", null));
		}
		wishlistRepository.deleteByUserIdAndInventoryId(user.getId(), inventoryId);
		Map<String, Object> data = new LinkedHashMap<>();
		data.put("inventoryId", inventoryId);
		data.put("wishlisted", false);
		return ResponseEntity.ok(new ApiResponse<>(true, "Removed from wishlist", data));
	}

	private Long parseLong(Object value) {
		if (value == null) {
			return null;
		}
		try {
			return Long.valueOf(value.toString().trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}
}
