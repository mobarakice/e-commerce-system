package com.ecommerce.order.domain;

import com.ecommerce.shared.domain.AggregateRoot;
import com.ecommerce.shared.types.Money;
import com.ecommerce.shared.types.OrderId;
import com.ecommerce.shared.types.UserId;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Entity
@Table(name = "orders", schema = "order_module")
public class Order extends AggregateRoot<OrderId> {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "order_number", nullable = false, unique = true)
    private String orderNumber;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    @Column(name = "subtotal_amount", nullable = false)
    private BigDecimal subtotalAmount;

    @Column(name = "subtotal_currency", nullable = false)
    private String subtotalCurrency;

    @Column(name = "discount_amount")
    private BigDecimal discountAmount;

    @Column(name = "shipping_amount")
    private BigDecimal shippingAmount;

    @Column(name = "total_amount", nullable = false)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.PENDING;

    @Embedded
    private ShippingAddress shippingAddress;

    @Column(name = "coupon_code")
    private String couponCode;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    protected Order() {
    } // JPA

    private Order(UUID id, UUID userId, String orderNumber, BigDecimal subtotalAmount,
            String currency, ShippingAddress shippingAddress) {
        this.id = id;
        this.userId = userId;
        this.orderNumber = orderNumber;
        this.subtotalAmount = subtotalAmount;
        this.subtotalCurrency = currency;
        this.totalAmount = subtotalAmount;
        this.shippingAddress = shippingAddress;
    }

    public static Order create(UserId userId, List<OrderItemData> itemsData,
            ShippingAddress shippingAddress, String currencyCode) {
        if (itemsData.isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }

        var subtotal = itemsData.stream()
                .map(item -> item.price().amount().multiply(BigDecimal.valueOf(item.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        var order = new Order(
                UUID.randomUUID(),
                userId.value(),
                generateOrderNumber(),
                subtotal,
                currencyCode,
                shippingAddress);

        for (var itemData : itemsData) {
            order.addItem(itemData);
        }

        order.registerEvent(new OrderCreatedEvent(order.getOrderId(), order.orderNumber, userId));
        return order;
    }

    private static String generateOrderNumber() {
        return "ORD-%d-%04d".formatted(System.currentTimeMillis(), new Random().nextInt(10000));
    }

    private void addItem(OrderItemData data) {
        var item = new OrderItem(
                this,
                data.productId().value(),
                data.productName(),
                data.sku(),
                data.quantity(),
                data.price().amount(),
                data.price().currency().getCurrencyCode(),
                data.price().amount().multiply(BigDecimal.valueOf(data.quantity())));
        items.add(item);
    }

    @Override
    public OrderId getId() {
        return new OrderId(id);
    }

    public OrderId getOrderId() {
        return new OrderId(id);
    }

    public void applyDiscount(Money discount, String couponCode) {
        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException("Cannot apply discount to non-pending order");
        }
        this.discountAmount = discount.amount();
        this.couponCode = couponCode;
        recalculateTotal();
        updatedAt = Instant.now();
    }

    public void confirmPayment() {
        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException("Order is not pending");
        }
        status = OrderStatus.PAID;
        updatedAt = Instant.now();
        registerEvent(new OrderPaidEvent(getOrderId(), orderNumber));
    }

    public void ship(String trackingNumber) {
        if (status != OrderStatus.PAID) {
            throw new IllegalStateException("Order is not paid");
        }
        status = OrderStatus.SHIPPED;
        updatedAt = Instant.now();
        registerEvent(new OrderShippedEvent(getOrderId(), trackingNumber));
    }

    public void deliver() {
        if (status != OrderStatus.SHIPPED) {
            throw new IllegalStateException("Order is not shipped");
        }
        status = OrderStatus.DELIVERED;
        updatedAt = Instant.now();
        registerEvent(new OrderDeliveredEvent(getOrderId()));
    }

    public void cancel(String reason) {
        if (status != OrderStatus.PENDING && status != OrderStatus.PAID) {
            throw new IllegalStateException("Cannot cancel order in status: " + status);
        }
        status = OrderStatus.CANCELLED;
        notes = reason;
        updatedAt = Instant.now();
        registerEvent(new OrderCancelledEvent(getOrderId(), reason));
    }

    private void recalculateTotal() {
        var discount = discountAmount != null ? discountAmount : BigDecimal.ZERO;
        var shipping = shippingAmount != null ? shippingAmount : BigDecimal.ZERO;
        totalAmount = subtotalAmount.subtract(discount).add(shipping);
    }

    public Money getSubtotal() {
        return Money.of(subtotalAmount, subtotalCurrency);
    }

    public Money getTotal() {
        return Money.of(totalAmount, subtotalCurrency);
    }

    // Getters
    public UUID getUserId() {
        return userId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public ShippingAddress getShippingAddress() {
        return shippingAddress;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public String getNotes() {
        return notes;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
