package com.ecommerce.payment.domain;

import com.ecommerce.shared.types.Money;
import com.ecommerce.shared.types.PaymentId;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "refunds", schema = "payment_module")
public class Refund {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "payment_id", nullable = false)
    private UUID paymentId;

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "currency", nullable = false)
    private String currency;

    @Column(nullable = false)
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RefundStatus status = RefundStatus.PENDING;

    @Column(name = "gateway_refund_id")
    private String gatewayRefundId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected Refund() {
    } // JPA

    private Refund(UUID paymentId, BigDecimal amount, String currency, String reason) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.currency = currency;
        this.reason = reason;
    }

    public static Refund create(PaymentId paymentId, Money amount, String reason) {
        return new Refund(paymentId.value(), amount.amount(), amount.currency().getCurrencyCode(), reason);
    }

    public void complete(String gatewayRefundId) {
        this.status = RefundStatus.COMPLETED;
        this.gatewayRefundId = gatewayRefundId;
    }

    public void fail() {
        this.status = RefundStatus.FAILED;
    }

    // Getters
    public UUID getId() {
        return id;
    }

    public UUID getPaymentId() {
        return paymentId;
    }

    public Money getAmount() {
        return Money.of(amount, currency);
    }

    public String getReason() {
        return reason;
    }

    public RefundStatus getStatus() {
        return status;
    }

    public String getGatewayRefundId() {
        return gatewayRefundId;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}

enum RefundStatus {
    PENDING,
    COMPLETED,
    FAILED
}
