package com.ecommerce.order.domain;

import com.ecommerce.shared.domain.DomainEvent;
import com.ecommerce.shared.types.OrderId;
import com.ecommerce.shared.types.UserId;

public final class OrderCreatedEvent extends DomainEvent {
    private final String orderNumber;
    private final UserId userId;

    public OrderCreatedEvent(OrderId orderId, String orderNumber, UserId userId) {
        super(orderId.toString(), "Order");
        this.orderNumber = orderNumber;
        this.userId = userId;
    }

    @Override
    public String getEventType() {
        return "OrderCreated";
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public UserId getUserId() {
        return userId;
    }
}

public final class OrderPaidEvent extends DomainEvent {
    private final String orderNumber;

    public OrderPaidEvent(OrderId orderId, String orderNumber) {
        super(orderId.toString(), "Order");
        this.orderNumber = orderNumber;
    }

    @Override
    public String getEventType() {
        return "OrderPaid";
    }

    public String getOrderNumber() {
        return orderNumber;
    }
}

public final class OrderShippedEvent extends DomainEvent {
    private final String trackingNumber;

    public OrderShippedEvent(OrderId orderId, String trackingNumber) {
        super(orderId.toString(), "Order");
        this.trackingNumber = trackingNumber;
    }

    @Override
    public String getEventType() {
        return "OrderShipped";
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }
}

public final class OrderDeliveredEvent extends DomainEvent {
    public OrderDeliveredEvent(OrderId orderId) {
        super(orderId.toString(), "Order");
    }

    @Override
    public String getEventType() {
        return "OrderDelivered";
    }
}

public final class OrderCancelledEvent extends DomainEvent {
    private final String reason;

    public OrderCancelledEvent(OrderId orderId, String reason) {
        super(orderId.toString(), "Order");
        this.reason = reason;
    }

    @Override
    public String getEventType() {
        return "OrderCancelled";
    }

    public String getReason() {
        return reason;
    }
}
