package com.ecommerce.notification.domain;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public enum NotificationChannel {
    EMAIL, SMS, PUSH
}

public enum NotificationType {
    WELCOME, EMAIL_VERIFICATION, PASSWORD_RESET,
    ORDER_CONFIRMATION, ORDER_SHIPPED, ORDER_DELIVERED, ORDER_CANCELLED,
    PAYMENT_SUCCESS, PAYMENT_FAILED, REFUND_PROCESSED,
    PROMOTIONAL, COUPON_EXPIRING,
    BACK_IN_STOCK, PRICE_DROP
}

public enum NotificationPriority {
    LOW, NORMAL, HIGH, URGENT
}

public record NotificationRequest(
        UUID id,
        String userId,
        NotificationType type,
        NotificationChannel channel,
        String recipient,
        String subject,
        String templateName,
        Map<String, Object> templateData,
        NotificationPriority priority,
        Instant scheduledAt,
        Instant createdAt) {
    public NotificationRequest {
        if (id == null)
            id = UUID.randomUUID();
        if (priority == null)
            priority = NotificationPriority.NORMAL;
        if (createdAt == null)
            createdAt = Instant.now();
    }

    public static NotificationRequest email(String userId, String email, NotificationType type,
            String subject, String templateName, Map<String, Object> data) {
        return new NotificationRequest(null, userId, type, NotificationChannel.EMAIL,
                email, subject, templateName, data, null, null, null);
    }

    public static NotificationRequest sms(String userId, String phoneNumber, NotificationType type,
            String templateName, Map<String, Object> data) {
        return new NotificationRequest(null, userId, type, NotificationChannel.SMS,
                phoneNumber, null, templateName, data, null, null, null);
    }

    public static NotificationRequest push(String userId, String deviceToken, NotificationType type,
            String title, String templateName, Map<String, Object> data) {
        return new NotificationRequest(null, userId, type, NotificationChannel.PUSH,
                deviceToken, title, templateName, data, null, null, null);
    }
}

public record NotificationResult(
        UUID requestId,
        boolean success,
        NotificationChannel channel,
        String providerId,
        String errorMessage,
        Instant sentAt) {
    public NotificationResult {
        if (sentAt == null)
            sentAt = Instant.now();
    }
}
