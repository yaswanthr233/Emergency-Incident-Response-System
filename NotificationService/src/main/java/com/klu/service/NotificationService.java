
package com.klu.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.klu.entity.Notification;
import com.klu.repository.NotificationRepository;

@Service
public class NotificationService {

    private static final Pattern EMAIL =
            Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    private final NotificationRepository repository;
    private final JavaMailSender mailSender;
    private final String from;
    private final String defaultRecipient;

    public NotificationService(
            NotificationRepository repository,
            JavaMailSender mailSender,
            @Value("${notification.mail.from:}") String from,
            @Value("${notification.default-recipient:}") String defaultRecipient) {

        this.repository = repository;
        this.mailSender = mailSender;
        this.from = from;
        this.defaultRecipient = defaultRecipient;
    }

    // Create and send notification
    public Notification createNotification(Notification notification) {
        return deliver(repository.save(notification));
    }

    // Get all notifications
    public List<Notification> getAllNotifications() {
        return repository.findAll();
    }

    // Get notification by ID
    public Notification getNotificationById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update notification
    public Notification updateNotification(
            Long id, Notification notification) {

        Notification existing = repository.findById(id).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setIncidentId(notification.getIncidentId());
        existing.setResponseId(notification.getResponseId());
        existing.setMessage(notification.getMessage());
        existing.setSubject(notification.getSubject());
        existing.setRecipient(notification.getRecipient());
        existing.setType(notification.getType());
        existing.setStatus(notification.getStatus());

        return repository.save(existing);
    }

    // Create at most one notification for a response and recipient
    public Notification createAssignmentNotification(
            Notification notification) {

        String recipient = notification.getRecipient();

        if (recipient == null || recipient.isBlank()) {
            recipient = defaultRecipient;
        }

        recipient = normalizeRecipient(recipient, notification);
        notification.setRecipient(recipient);

        if (notification.getResponseId() != null) {
            return repository.findFirstByResponseIdAndRecipientIgnoreCase(
                    notification.getResponseId(), recipient)
                    .orElseGet(() -> deliver(repository.save(notification)));
        }

        return deliver(repository.save(notification));
    }

    // Resend failed notification
    public Notification resend(Long id) {

        Notification notification =
                repository.findById(id).orElse(null);

        if (notification == null) {
            return null;
        }

        if (!"FAILED".equalsIgnoreCase(notification.getStatus())) {
            throw new IllegalStateException(
                    "Only FAILED notifications can be resent");
        }

        notification.setRecipient(
                normalizeRecipient(notification.getRecipient(), notification));

        notification.setRetryCount(
                (notification.getRetryCount() == null
                        ? 0 : notification.getRetryCount()) + 1);

        return deliver(notification);
    }

    // Get notifications for a recipient
    public List<Notification> getNotificationsForRecipient(
            String recipient) {

        return repository.findByRecipientIgnoreCase(recipient);
    }

    // Get failed notifications
    public List<Notification> getFailedNotifications() {
        return repository.findByStatusIgnoreCase("FAILED");
    }

    // Send email
    private Notification deliver(Notification notification) {

        if (notification.getRecipient() == null
                || notification.getRecipient().isBlank()) {

            notification.setStatus("FAILED");
            notification.setErrorMessage("No recipient configured");

            return repository.save(notification);
        }

        if (from == null || from.isBlank()) {

            notification.setStatus("FAILED");
            notification.setErrorMessage("MAIL_FROM is not configured");

            return repository.save(notification);
        }

        try {
            SimpleMailMessage email = new SimpleMailMessage();

            email.setFrom(from);
            email.setTo(notification.getRecipient());

            email.setSubject(
                    notification.getSubject() == null
                            ? "Emergency Response Update"
                            : notification.getSubject());

            email.setText(notification.getMessage());

            mailSender.send(email);

            notification.setStatus("SENT");
            notification.setErrorMessage(null);
            notification.setSentAt(LocalDateTime.now());

        } catch (Exception ex) {

            notification.setStatus("FAILED");
            notification.setErrorMessage(
                    ex.getMessage() == null
                            ? "Email delivery failed"
                            : ex.getMessage());
        }

        return repository.save(notification);
    }

    // Validate and normalize recipient email
    private String normalizeRecipient(
            String recipient, Notification notification) {

        String normalized = recipient == null
                ? ""
                : recipient.trim().toLowerCase(Locale.ROOT);

        if (!EMAIL.matcher(normalized).matches()) {

            notification.setRecipient(normalized);
            notification.setStatus("FAILED");
            notification.setErrorMessage(
                    "Recipient email address is invalid");

            repository.save(notification);

            throw new IllegalArgumentException(
                    "Recipient email address is invalid");
        }

        return normalized;
    }

    // Delete notification
    public boolean deleteNotification(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }
}
