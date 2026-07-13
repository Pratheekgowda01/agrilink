package com.agrilink.repository;

import com.agrilink.entity.Product;
import com.agrilink.entity.ProductImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImage, Long> {
    List<ProductImage> findByProduct(Product product);
    List<ProductImage> findByProductOrderByIsPrimaryDesc(Product product);
}
