package com.agrilink.repository;

import com.agrilink.entity.Buyer;
import com.agrilink.entity.Product;
import com.agrilink.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    List<Wishlist> findByBuyer(Buyer buyer);

    Optional<Wishlist> findByBuyerAndProduct(Buyer buyer, Product product);

    boolean existsByBuyerAndProduct(Buyer buyer, Product product);

    void deleteByBuyerAndProduct(Buyer buyer, Product product);
}
