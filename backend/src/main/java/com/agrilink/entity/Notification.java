package com.agrilink.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "recipient_email", nullable = false)
    private String recipientEmail;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false)
    private NotificationEvent eventType;

    @Column(nullable = false)
    private String subject;

    @Column(columnDefinition = "TEXT")
    private String body;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private DeliveryStatus deliveryStatus = DeliveryStatus.PENDING;

    @Column(name = "retry_count")
    @Builder.Default
    private Integer retryCount = 0;

    @Column(name = "error_message")
    private String errorMessage;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    public enum NotificationEvent {
        REGISTRATION, LOGIN_OTP, ORDER_CONFIRMATION, NEW_ORDER_ALERT,
        PAYMENT_SUCCESS, INVOICE_DELIVERY, PRODUCT_APPROVAL, PRODUCT_REJECTION,
        DELIVERY_STATUS_CHANGE, PASSWORD_RESET, FARMER_APPROVAL, ACCOUNT_SUSPENDED,
        PRODUCT_SUSPENDED, FRAUD_ALERT
    }

    public enum DeliveryStatus {
        PENDING, SENT, FAILED
    }
}
