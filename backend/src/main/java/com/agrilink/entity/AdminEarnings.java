package com.agrilink.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

/**
 * Records every payment that is confirmed at delivery (OTP verified).
 * This is the source of truth for admin revenue — money is only counted
 * after the buyer physically receives the order and confirms via OTP.
 */
@Entity
@Table(name = "admin_earnings")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminEarnings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "order_id", nullable = false, unique = true)
    private Order order;

    @Column(name = "order_number", nullable = false)
    private String orderNumber;

    @Column(name = "amount", nullable = false)
    private Double amount;

    @Column(name = "buyer_email", nullable = false)
    private String buyerEmail;

    @Column(name = "farmer_name")
    private String farmerName;

    @Column(name = "payment_id")
    private String paymentId;

    @Column(name = "confirmed_at", nullable = false)
    private LocalDateTime confirmedAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
