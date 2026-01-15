package com.ecommerce.shared.types;

import java.util.UUID;

/**
 * Strongly-typed IDs for each module to prevent mixing IDs across modules.
 * Using Java 25 records for value semantics.
 */

public record UserId(UUID value) {
    public static UserId generate() {
        return new UserId(UUID.randomUUID());
    }

    public static UserId from(String value) {
        return new UserId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

public record ProductId(UUID value) {
    public static ProductId generate() {
        return new ProductId(UUID.randomUUID());
    }

    public static ProductId from(String value) {
        return new ProductId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

public record OrderId(UUID value) {
    public static OrderId generate() {
        return new OrderId(UUID.randomUUID());
    }

    public static OrderId from(String value) {
        return new OrderId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

public record CartId(UUID value) {
    public static CartId generate() {
        return new CartId(UUID.randomUUID());
    }

    public static CartId from(String value) {
        return new CartId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

public record PaymentId(UUID value) {
    public static PaymentId generate() {
        return new PaymentId(UUID.randomUUID());
    }

    public static PaymentId from(String value) {
        return new PaymentId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

public record CouponId(UUID value) {
    public static CouponId generate() {
        return new CouponId(UUID.randomUUID());
    }

    public static CouponId from(String value) {
        return new CouponId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
