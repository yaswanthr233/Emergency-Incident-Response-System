package com.klu;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;

import com.klu.entity.Notification;
import com.klu.repository.NotificationRepository;
import com.klu.service.NotificationService;

@ExtendWith(MockitoExtension.class)
class NotificationServiceUnitTest {
    @Mock private NotificationRepository repository;
    @Mock private JavaMailSender mailSender;

    @Test
    void sendsEmailUsingMockedMailSender() {
        NotificationService service = new NotificationService(repository, mailSender,
                "noreply@example.test", "");
        Notification notification = notification("team@example.test");
        when(repository.save(any(Notification.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Notification result = service.createNotification(notification);

        assertThat(result.getStatus()).isEqualTo("SENT");
        verify(mailSender).send(any(org.springframework.mail.SimpleMailMessage.class));
    }

    @Test
    void recordsDeliveryFailureWithoutSendingRealEmail() {
        NotificationService service = new NotificationService(repository, mailSender, "", "");
        when(repository.save(any(Notification.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Notification result = service.createNotification(notification("team@example.test"));

        assertThat(result.getStatus()).isEqualTo("FAILED");
        assertThat(result.getErrorMessage()).contains("MAIL_FROM");
        verifyNoInteractions(mailSender);
    }

    private Notification notification(String recipient) {
        Notification notification = new Notification();
        notification.setRecipient(recipient); notification.setSubject("Assignment");
        notification.setMessage("Respond now"); notification.setType("EMAIL");
        return notification;
    }
}
