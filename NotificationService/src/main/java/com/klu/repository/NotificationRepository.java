
package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.entity.Notification;
import java.util.List;
import java.util.Optional;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {
    List<Notification> findByRecipientIgnoreCase(String recipient);
    List<Notification> findByStatusIgnoreCase(String status);
    Optional<Notification> findFirstByResponseIdAndRecipientIgnoreCase(Long responseId, String recipient);
}
