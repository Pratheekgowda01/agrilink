package com.agrilink.repository;

import com.agrilink.entity.Farmer;
import com.agrilink.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {

    Optional<Farmer> findByUser(User user);

    Optional<Farmer> findByUserId(Long userId);

    Page<Farmer> findByApprovalStatus(Farmer.ApprovalStatus status, Pageable pageable);

    long countByApprovalStatus(Farmer.ApprovalStatus status);
}
