package com.ecommerce.payment.domain;

import com.ecommerce.shared.domain.AggregateRoot;
import com.ecommerce.shared.types.Money;
import com.ecommerce.shared.types.OrderId;
import com.ecommerce.shared.types.PaymentId;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payments", schema = "payment_module")
public class Payment extends AggregateRoot<PaymentId> {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "order_id", nullable = false)
    private UUID orderId;

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "currency", nullable = false)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", nullable = false)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status = PaymentStatus.PENDING;

    @Column(name = "gateway_transaction_id")
    private String gatewayTransactionId;

    @Column(name = "gateway_response", columnDefinition = "TEXT")
    private String gatewayResponse;

    @Column(name = "failure_reason")
    private String failureReason;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    protected Payment() {
    } // JPA

    private Payment(UUID id, UUID orderId, BigDecimal amount, String currency, PaymentMethod paymentMethod) {
        this.id = id;
        this.orderId = orderId;
        this.amount = amount;
        this.currency = currency;
        this.paymentMethod = paymentMethod;
    }

    public static Payment create(OrderId orderId, Money amountMoney, PaymentMethod paymentMethod) {
        var payment = new Payment(
                UUID.randomUUID(),
                orderId.value(),
                amountMoney.amount(),
                amountMoney.currency().getCurrencyCode(),
                paymentMethod);
        payment.registerEvent(new PaymentInitiatedEvent(payment.getPaymentId(), orderId, amountMoney));
        return payment;
    }

    @Override
    public PaymentId getId() {
        return new PaymentId(id);
    }

    public PaymentId getPaymentId() {
        return new PaymentId(id);
    }

    public void markAsProcessing(String gatewayTransactionId) {
        if (status != PaymentStatus.PENDING) {
            throw new IllegalStateException("Payment is not pending");
        }
        this.status = PaymentStatus.PROCESSING;
        this.gatewayTransactionId = gatewayTransactionId;
        this.updatedAt = Instant.now();
    }

    public void complete(String gatewayResponse) {
        if (status != PaymentStatus.PROCESSING) {
            throw new IllegalStateException("Payment is not processing");
        }
        this.status = PaymentStatus.COMPLETED;
        this.gatewayResponse = gatewayResponse;
        this.updatedAt = Instant.now();
        registerEvent(new PaymentCompletedEvent(getPaymentId(), new OrderId(orderId), gatewayTransactionId));
    }

    public void fail(String reason, String gatewayResponse) {
        this.status = PaymentStatus.FAILED;
        this.failureReason = reason;
        this.gatewayResponse = gatewayResponse;
        this.updatedAt = Instant.now();
        registerEvent(new PaymentFailedEvent(getPaymentId(), new OrderId(orderId), reason));
    }

    public Refund refund(String reason) {
        if (status != PaymentStatus.COMPLETED) {
            throw new IllegalStateException("Can only refund completed payments");
        }
        this.status = PaymentStatus.REFUNDED;
        this.updatedAt = Instant.now();

        var refund = Refund.create(getPaymentId(), Money.of(amount, currency), reason);
        registerEvent(new PaymentRefundedEvent(getPaymentId(), new OrderId(orderId), refund.getId()));
        return refund;
    }

    public Money getAmount() {
        return Money.of(amount, currency);
    }

    // Getters
    public UUID getOrderId() {
        return orderId;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public String getGatewayTransactionId() {
        return gatewayTransactionId;
    }

    public String getGatewayResponse() {
        return gatewayResponse;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
