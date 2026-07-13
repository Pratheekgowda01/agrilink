package com.agrilink.controller;

import com.agrilink.dto.ApiResponse;
import com.agrilink.entity.*;
import com.agrilink.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final BuyerRepository buyerRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    @GetMapping("/product/{productId}")
    public ResponseEntity<ApiResponse<Page<Review>>> getProductReviews(
            @PathVariable Long productId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        Pageable pageable = PageRequest.of(page, size);
        Page<Review> reviews = reviewRepository
                .findByProductAndIsApprovedTrueOrderByCreatedAtDesc(product, pageable);
        return ResponseEntity.ok(ApiResponse.success("Reviews fetched", reviews));
    }

    @PostMapping("/add")
    @PreAuthorize("hasRole('BUYER')")
    public ResponseEntity<ApiResponse<Review>> addReview(
            @RequestBody Map<String, Object> body,
            Authentication auth) {

        User user = userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Buyer buyer = buyerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Buyer not found"));

        Long productId = Long.valueOf(body.get("productId").toString());
        Long orderId   = Long.valueOf(body.get("orderId").toString());
        int rating     = Integer.parseInt(body.get("rating").toString());
        String comment = body.getOrDefault("comment", "").toString();

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() != Order.OrderStatus.DELIVERED) {
            throw new RuntimeException("You can only review delivered orders");
        }
        if (!order.getBuyer().getId().equals(buyer.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        if (reviewRepository.existsByBuyerAndProductAndOrder(buyer, product, order)) {
            throw new RuntimeException("You have already reviewed this product");
        }

        Review review = Review.builder()
                .buyer(buyer).product(product).order(order)
                .rating(rating).comment(comment).isApproved(true)
                .build();
        review = reviewRepository.save(review);

        // Update product average rating
        Double avg = reviewRepository.calculateAverageRating(product);
        Long count = reviewRepository.countApprovedReviews(product);
        product.setAverageRating(avg != null ? avg : 0.0);
        product.setTotalReviews(count != null ? count.intValue() : 0);
        productRepository.save(product);

        return ResponseEntity.ok(ApiResponse.success("Review added", review));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteReview(@PathVariable Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found"));
        Product product = review.getProduct();
        review.setIsApproved(false);
        reviewRepository.save(review);

        Double avg = reviewRepository.calculateAverageRating(product);
        Long count = reviewRepository.countApprovedReviews(product);
        product.setAverageRating(avg != null ? avg : 0.0);
        product.setTotalReviews(count != null ? count.intValue() : 0);
        productRepository.save(product);

        return ResponseEntity.ok(ApiResponse.success("Review removed"));
    }
}
