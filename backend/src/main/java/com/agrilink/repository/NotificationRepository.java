package com.agrilink.repository;

import com.agrilink.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByDeliveryStatusAndRetryCountLessThan(
        Notification.DeliveryStatus status, int maxRetries);
}
