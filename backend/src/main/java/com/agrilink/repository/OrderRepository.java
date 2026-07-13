package com.agrilink.repository;

import com.agrilink.entity.Buyer;
import com.agrilink.entity.Farmer;
import com.agrilink.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderNumber(String orderNumber);

    Page<Order> findByBuyerOrderByCreatedAtDesc(Buyer buyer, Pageable pageable);

    Page<Order> findByFarmerOrderByCreatedAtDesc(Farmer farmer, Pageable pageable);

    List<Order> findByFarmerAndStatus(Farmer farmer, Order.OrderStatus status);

    @Query("SELECT SUM(o.totalAmount) FROM Order o WHERE o.farmer = :farmer AND " +
           "o.paymentStatus = 'PAID' AND o.createdAt BETWEEN :start AND :end")
    Double sumRevenueByFarmerAndDateRange(
        @Param("farmer") Farmer farmer,
        @Param("start") LocalDateTime start,
        @Param("end") LocalDateTime end
    );

    @Query("SELECT COUNT(o) FROM Order o WHERE o.farmer = :farmer AND " +
           "o.createdAt BETWEEN :start AND :end")
    Long countOrdersByFarmerAndDateRange(
        @Param("farmer") Farmer farmer,
        @Param("start") LocalDateTime start,
        @Param("end") LocalDateTime end
    );

    @Query("SELECT SUM(o.totalAmount) FROM Order o WHERE o.paymentStatus = 'PAID' AND " +
           "o.createdAt BETWEEN :start AND :end")
    Double sumTotalRevenueBetween(
        @Param("start") LocalDateTime start,
        @Param("end") LocalDateTime end
    );

    long countByStatus(Order.OrderStatus status);

    long countByPaymentStatus(Order.PaymentStatus status);
}
