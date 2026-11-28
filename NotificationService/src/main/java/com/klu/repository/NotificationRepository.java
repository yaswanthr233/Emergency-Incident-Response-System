
package com.klu.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klu.entity.Notification;

@Repository
public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    // Find notifications for a specific recipient
    List<Notification> findByRecipientIgnoreCase(String recipient);

    // Find notifications by status
    List<Notification> findByStatusIgnoreCase(String status);

    // Find notification by response ID and recipient
    Optional<Notification> findFirstByResponseIdAndRecipientIgnoreCase(
            Long responseId, String recipient);
}
