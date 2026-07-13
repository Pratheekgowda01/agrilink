package com.agrilink.repository;

import com.agrilink.entity.DeliveryTracking;
import com.agrilink.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeliveryTrackingRepository extends JpaRepository<DeliveryTracking, Long> {
    List<DeliveryTracking> findByOrderOrderByCreatedAtAsc(Order order);
}
