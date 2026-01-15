package com.ecommerce.payment.domain;

import com.ecommerce.shared.domain.DomainEvent;
import com.ecommerce.shared.types.Money;
import com.ecommerce.shared.types.OrderId;
import com.ecommerce.shared.types.PaymentId;
import java.util.UUID;

public final class PaymentInitiatedEvent extends DomainEvent {
    private final OrderId orderId;
    private final Money amount;

    public PaymentInitiatedEvent(PaymentId paymentId, OrderId orderId, Money amount) {
        super(paymentId.toString(), "Payment");
        this.orderId = orderId;
        this.amount = amount;
    }

    @Override
    public String getEventType() {
        return "PaymentInitiated";
    }

    public OrderId getOrderId() {
        return orderId;
    }

    public Money getAmount() {
        return amount;
    }
}

public final class PaymentCompletedEvent extends DomainEvent {
    private final OrderId orderId;
    private final String transactionId;

    public PaymentCompletedEvent(PaymentId paymentId, OrderId orderId, String transactionId) {
        super(paymentId.toString(), "Payment");
        this.orderId = orderId;
        this.transactionId = transactionId;
    }

    @Override
    public String getEventType() {
        return "PaymentCompleted";
    }

    public OrderId getOrderId() {
        return orderId;
    }

    public String getTransactionId() {
        return transactionId;
    }
}

public final class PaymentFailedEvent extends DomainEvent {
    private final OrderId orderId;
    private final String reason;

    public PaymentFailedEvent(PaymentId paymentId, OrderId orderId, String reason) {
        super(paymentId.toString(), "Payment");
        this.orderId = orderId;
        this.reason = reason;
    }

    @Override
    public String getEventType() {
        return "PaymentFailed";
    }

    public OrderId getOrderId() {
        return orderId;
    }

    public String getReason() {
        return reason;
    }
}

public final class PaymentRefundedEvent extends DomainEvent {
    private final OrderId orderId;
    private final UUID refundId;

    public PaymentRefundedEvent(PaymentId paymentId, OrderId orderId, UUID refundId) {
        super(paymentId.toString(), "Payment");
        this.orderId = orderId;
        this.refundId = refundId;
    }

    @Override
    public String getEventType() {
        return "PaymentRefunded";
    }

    public OrderId getOrderId() {
        return orderId;
    }

    public UUID getRefundId() {
        return refundId;
    }
}
