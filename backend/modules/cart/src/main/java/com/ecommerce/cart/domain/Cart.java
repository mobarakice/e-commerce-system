package com.ecommerce.cart.domain;

import com.ecommerce.shared.types.CartId;
import com.ecommerce.shared.types.Money;
import com.ecommerce.shared.types.ProductId;
import com.ecommerce.shared.types.UserId;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

/**
 * Shopping cart stored in Redis.
 * Not a JPA entity - serialized to JSON for Redis storage.
 */
public class Cart implements Serializable {

    private String id;
    private String userId;
    private List<CartItem> items = new ArrayList<>();
    private String currencyCode = "USD";
    private String couponCode;
    private BigDecimal couponDiscount;
    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    public Cart() {
    } // For serialization

    private Cart(String id, String userId) {
        this.id = id;
        this.userId = userId;
    }

    public static Cart createForUser(UserId userId) {
        return new Cart(CartId.generate().toString(), userId.toString());
    }

    public static Cart createAnonymous() {
        return new Cart(CartId.generate().toString(), null);
    }

    public void addItem(ProductId productId, String productName, String sku,
            int quantity, Money unitPrice, String imageUrl) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        var existingItem = items.stream()
                .filter(item -> item.getProductId().equals(productId.toString()))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().addQuantity(quantity);
        } else {
            items.add(new CartItem(
                    productId.toString(),
                    productName,
                    sku,
                    quantity,
                    unitPrice.amount(),
                    unitPrice.currency().getCurrencyCode(),
                    imageUrl));
        }
        updatedAt = Instant.now();
    }

    public void updateItemQuantity(ProductId productId, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }

        if (quantity == 0) {
            removeItem(productId);
            return;
        }

        var item = items.stream()
                .filter(i -> i.getProductId().equals(productId.toString()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item not in cart: " + productId));

        item.setQuantity(quantity);
        updatedAt = Instant.now();
    }

    public void removeItem(ProductId productId) {
        items.removeIf(item -> item.getProductId().equals(productId.toString()));
        updatedAt = Instant.now();
    }

    public void clear() {
        items.clear();
        couponCode = null;
        couponDiscount = null;
        updatedAt = Instant.now();
    }

    public void applyCoupon(String code, BigDecimal discountAmount) {
        couponCode = code;
        couponDiscount = discountAmount;
        updatedAt = Instant.now();
    }

    public void removeCoupon() {
        couponCode = null;
        couponDiscount = null;
        updatedAt = Instant.now();
    }

    public BigDecimal getSubtotal() {
        return items.stream()
                .map(CartItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getDiscount() {
        return couponDiscount != null ? couponDiscount : BigDecimal.ZERO;
    }

    public BigDecimal getTotal() {
        return getSubtotal().subtract(getDiscount()).max(BigDecimal.ZERO);
    }

    public int getItemCount() {
        return items.stream().mapToInt(CartItem::getQuantity).sum();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    // Getters and setters for serialization
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public void setCouponCode(String couponCode) {
        this.couponCode = couponCode;
    }

    public BigDecimal getCouponDiscount() {
        return couponDiscount;
    }

    public void setCouponDiscount(BigDecimal couponDiscount) {
        this.couponDiscount = couponDiscount;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
