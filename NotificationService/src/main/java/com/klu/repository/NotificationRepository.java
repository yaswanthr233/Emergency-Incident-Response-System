
package com.klu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
<<<<<<< HEAD
import com.klu.entity.Notification;
import java.util.List;
import java.util.Optional;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {
    List<Notification> findByRecipientIgnoreCase(String recipient);
    List<Notification> findByStatusIgnoreCase(String status);
    Optional<Notification> findFirstByResponseIdAndRecipientIgnoreCase(Long responseId, String recipient);
}
=======
import com.klu.entity.Notification;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {
}
>>>>>>> 0483c3596cb34dec881b31f57e2c367c76dd026d
