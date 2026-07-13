package com.agrilink.repository;

import com.agrilink.entity.Buyer;
import com.agrilink.entity.Cart;
import com.agrilink.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    List<Cart> findByBuyer(Buyer buyer);

    Optional<Cart> findByBuyerAndProduct(Buyer buyer, Product product);

    void deleteByBuyer(Buyer buyer);

    long countByBuyer(Buyer buyer);
}
