package com.agrilink.controller;

import com.agrilink.dto.ApiResponse;
import com.agrilink.entity.*;
import com.agrilink.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/buyer/cart")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('BUYER')")
public class CartController {

    private final CartRepository cartRepository;
    private final BuyerRepository buyerRepository;
    private final ProductRepository productRepository;
    private final WishlistRepository wishlistRepository;
    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Cart>>> getCart(Authentication auth) {
        Buyer buyer = getBuyer(auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Cart fetched", cartRepository.findByBuyer(buyer)));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<Cart>> addToCart(
            @RequestBody Map<String, Object> body, Authentication auth) {
        Buyer buyer = getBuyer(auth.getName());
        Long productId = Long.valueOf(body.get("productId").toString());
        int quantity = Integer.parseInt(body.get("quantity").toString());

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getStatus() != Product.ProductStatus.ACTIVE) {
            throw new RuntimeException("Product is not available");
        }

        int cappedQty = Math.min(quantity, product.getAvailableQuantity());
        Cart cart = cartRepository.findByBuyerAndProduct(buyer, product)
                .orElse(Cart.builder().buyer(buyer).product(product).quantity(0).build());
        cart.setQuantity(cappedQty);
        cart = cartRepository.save(cart);

        return ResponseEntity.ok(ApiResponse.success("Added to cart", cart));
    }

    @DeleteMapping("/remove/{productId}")
    public ResponseEntity<ApiResponse<Void>> removeFromCart(
            @PathVariable Long productId, Authentication auth) {
        Buyer buyer = getBuyer(auth.getName());
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        cartRepository.findByBuyerAndProduct(buyer, product).ifPresent(cartRepository::delete);
        return ResponseEntity.ok(ApiResponse.success("Removed from cart"));
    }

    @GetMapping("/wishlist")
    public ResponseEntity<ApiResponse<List<Wishlist>>> getWishlist(Authentication auth) {
        Buyer buyer = getBuyer(auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Wishlist fetched", wishlistRepository.findByBuyer(buyer)));
    }

    @PostMapping("/wishlist/add/{productId}")
    public ResponseEntity<ApiResponse<Void>> addToWishlist(
            @PathVariable Long productId, Authentication auth) {
        Buyer buyer = getBuyer(auth.getName());
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        if (!wishlistRepository.existsByBuyerAndProduct(buyer, product)) {
            wishlistRepository.save(Wishlist.builder().buyer(buyer).product(product).build());
        }
        return ResponseEntity.ok(ApiResponse.success("Added to wishlist"));
    }

    @DeleteMapping("/wishlist/remove/{productId}")
    public ResponseEntity<ApiResponse<Void>> removeFromWishlist(
            @PathVariable Long productId, Authentication auth) {
        Buyer buyer = getBuyer(auth.getName());
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        wishlistRepository.deleteByBuyerAndProduct(buyer, product);
        return ResponseEntity.ok(ApiResponse.success("Removed from wishlist"));
    }

    private Buyer getBuyer(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return buyerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Buyer profile not found"));
    }
}
