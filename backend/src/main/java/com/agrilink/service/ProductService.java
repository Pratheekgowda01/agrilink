package com.agrilink.service;

import com.agrilink.dto.ProductRequest;
import com.agrilink.entity.*;
import com.agrilink.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final FarmerRepository farmerRepository;
    private final ProductImageRepository productImageRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;

    @Transactional
    public Product addProduct(ProductRequest request, List<MultipartFile> images, String farmerEmail) {
        Farmer farmer = getFarmerByEmail(farmerEmail);

        if (farmer.getApprovalStatus() != Farmer.ApprovalStatus.APPROVED) {
            throw new RuntimeException("Your farmer account is not approved yet");
        }

        Product product = Product.builder()
                .farmer(farmer)
                .name(request.getName())
                .category(request.getCategory())
                .description(request.getDescription())
                .price(request.getPrice())
                .unitOfMeasure(request.getUnitOfMeasure())
                .availableQuantity(request.getAvailableQuantity())
                .status(Product.ProductStatus.ACTIVE)
                .build();

        product = productRepository.save(product);

        if (images != null && !images.isEmpty()) {
            int count = Math.min(images.size(), 5);
            for (int i = 0; i < count; i++) {
                try {
                    String url = fileStorageService.storeFile(images.get(i));
                    ProductImage img = ProductImage.builder()
                            .product(product)
                            .imageUrl(url)
                            .isPrimary(i == 0)
                            .build();
                    productImageRepository.save(img);
                } catch (Exception e) {
                    log.warn("Failed to save image {}: {}", i, e.getMessage());
                }
            }
        }

        return product;
    }

    @Transactional
    public Product updateProduct(Long productId, ProductRequest request, String farmerEmail) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (!product.getFarmer().getUser().getEmail().equals(farmerEmail)) {
            throw new RuntimeException("You don't have permission to modify this product");
        }

        product.setName(request.getName());
        product.setCategory(request.getCategory());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setUnitOfMeasure(request.getUnitOfMeasure());
        product.setAvailableQuantity(request.getAvailableQuantity());
        product.setStatus(request.getAvailableQuantity() == 0
                ? Product.ProductStatus.OUT_OF_STOCK
                : Product.ProductStatus.ACTIVE);

        return productRepository.save(product);
    }

    @Transactional
    public void deleteProduct(Long productId, String farmerEmail) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (!product.getFarmer().getUser().getEmail().equals(farmerEmail)) {
            throw new RuntimeException("You don't have permission to delete this product");
        }

        product.setStatus(Product.ProductStatus.DELETED);
        productRepository.save(product);
    }

    public Page<Product> getAllActiveProducts(int page, int size, String sortBy) {
        Sort sort = Sort.by(Sort.Direction.DESC, sortBy != null ? sortBy : "createdAt");
        Pageable pageable = PageRequest.of(page, size, sort);
        return productRepository.findByStatus(Product.ProductStatus.ACTIVE, pageable);
    }

    public Page<Product> filterProducts(String query, String category, Double minPrice,
                                         Double maxPrice, Double minRating, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        Product.Category cat = null;
        if (category != null && !category.isBlank()) {
            try { cat = Product.Category.valueOf(category.toUpperCase()); } catch (Exception ignored) {}
        }
        return productRepository.filterProducts(query, cat, minPrice, maxPrice, minRating, pageable);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public List<Product> getFarmerProducts(String farmerEmail) {
        Farmer farmer = getFarmerByEmail(farmerEmail);
        // Return all non-deleted products so the farmer can see and manage out-of-stock items
        return productRepository.findByFarmerAndStatusNot(farmer, Product.ProductStatus.DELETED);
    }

    private Farmer getFarmerByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found: " + email));
        return farmerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Farmer profile not found for: " + email));
    }
}
