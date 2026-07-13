package com.agrilink.repository;

import com.agrilink.entity.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface OtpVerificationRepository extends JpaRepository<OtpVerification, Long> {

    Optional<OtpVerification> findByUserEmailAndTypeAndIsUsedFalse(
        String userEmail, OtpVerification.OtpType type);

    Optional<OtpVerification> findByOrderIdAndTypeAndIsUsedFalse(
        Long orderId, OtpVerification.OtpType type);

    @Modifying
    @Transactional
    @Query("UPDATE OtpVerification o SET o.isUsed = true WHERE o.userEmail = :email AND o.type = :type")
    void invalidateAllOtpsForUser(@Param("email") String email, @Param("type") OtpVerification.OtpType type);
}
