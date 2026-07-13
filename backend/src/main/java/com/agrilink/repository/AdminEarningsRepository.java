package com.agrilink.repository;

import com.agrilink.entity.AdminEarnings;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface AdminEarningsRepository extends JpaRepository<AdminEarnings, Long> {

    boolean existsByOrderId(Long orderId);

    Page<AdminEarnings> findAllByOrderByConfirmedAtDesc(Pageable pageable);

    @Query("SELECT SUM(e.amount) FROM AdminEarnings e")
    Double sumTotalEarnings();

    @Query("SELECT SUM(e.amount) FROM AdminEarnings e WHERE e.confirmedAt BETWEEN :start AND :end")
    Double sumEarningsBetween(
        @Param("start") LocalDateTime start,
        @Param("end") LocalDateTime end
    );

    @Query("SELECT COUNT(e) FROM AdminEarnings e WHERE e.confirmedAt BETWEEN :start AND :end")
    Long countDeliveriesBetween(
        @Param("start") LocalDateTime start,
        @Param("end") LocalDateTime end
    );
}
