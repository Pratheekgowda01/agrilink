package com.agrilink.repository;

import com.agrilink.entity.Message;
import com.agrilink.entity.Product;
import com.agrilink.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    @Query("SELECT m FROM Message m WHERE " +
           "((m.sender = :user1 AND m.recipient = :user2) OR " +
           "(m.sender = :user2 AND m.recipient = :user1)) AND " +
           "m.product = :product ORDER BY m.createdAt ASC")
    List<Message> findConversation(
        @Param("user1") User user1,
        @Param("user2") User user2,
        @Param("product") Product product
    );

    @Query("SELECT COUNT(m) FROM Message m WHERE m.sender = :sender AND " +
           "m.recipient = :recipient AND m.createdAt >= :since")
    Long countMessagesSince(
        @Param("sender") User sender,
        @Param("recipient") User recipient,
        @Param("since") LocalDateTime since
    );
}
