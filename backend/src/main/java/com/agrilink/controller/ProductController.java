package com.agrilink.controller;

import com.agrilink.dto.ApiResponse;
import com.agrilink.dto.ProductRequest;
import com.agrilink.entity.Product;
import com.agrilink.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;

    @PostMapping("/add")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<Product>> addProduct(
            @Valid @RequestPart("product") ProductRequest request,
            @RequestPart(value = "images", required = false) List<MultipartFile> images,
            Authentication auth) {
        Product product = productService.addProduct(request, images, auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Product added successfully", product));
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<Product>> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request,
            Authentication auth) {
        Product product = productService.updateProduct(id, request, auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Product updated successfully", product));
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(
            @PathVariable Long id,
            Authentication auth) {
        productService.deleteProduct(id, auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Product deleted successfully"));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<Page<Product>>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) String sortBy) {
        Page<Product> products = productService.getAllActiveProducts(page, size, sortBy);
        return ResponseEntity.ok(ApiResponse.success("Products fetched", products));
    }

    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<Page<Product>>> filterProducts(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Double minRating,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<Product> products = productService.filterProducts(query, category, minPrice, maxPrice, minRating, page, size);
        return ResponseEntity.ok(ApiResponse.success("Products filtered", products));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProduct(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(ApiResponse.success("Product fetched", product));
    }

    @GetMapping("/my-products")
    @PreAuthorize("hasRole('FARMER')")
    public ResponseEntity<ApiResponse<List<Product>>> getMyProducts(Authentication auth) {
        List<Product> products = productService.getFarmerProducts(auth.getName());
        return ResponseEntity.ok(ApiResponse.success("Products fetched", products));
    }
}
