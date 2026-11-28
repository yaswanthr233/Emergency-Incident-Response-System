
package com.klu.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.klu.entity.Notification;
import com.klu.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    // Create a notification
    public Notification createNotification(Notification notification) {
        return repository.save(notification);
    }

    // Get all notifications
    public List<Notification> getAllNotifications() {
        return repository.findAll();
    }

    // Get notification by ID
    public Notification getNotificationById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update a notification
    public Notification updateNotification(Long id, Notification notification) {
        Notification existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setIncidentId(notification.getIncidentId());
        existing.setMessage(notification.getMessage());
        existing.setRecipient(notification.getRecipient());
        existing.setType(notification.getType());
        existing.setStatus(notification.getStatus());

        return repository.save(existing);
    }

    // Delete a notification
    public boolean deleteNotification(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
