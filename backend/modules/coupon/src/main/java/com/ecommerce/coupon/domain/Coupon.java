package com.ecommerce.coupon.domain;

import com.ecommerce.shared.domain.AggregateRoot;
import com.ecommerce.shared.types.CouponId;
import com.ecommerce.shared.types.Money;
import com.ecommerce.shared.types.UserId;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "coupons", schema = "coupon_module")
public class Coupon extends AggregateRoot<CouponId> {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "discount_type", nullable = false)
    private DiscountType discountType;

    @Column(name = "discount_value", nullable = false)
    private BigDecimal discountValue;

    @Column(name = "min_order_amount")
    private BigDecimal minOrderAmount;

    @Column(name = "max_discount_amount")
    private BigDecimal maxDiscountAmount;

    @Column(name = "currency_code", nullable = false)
    private String currencyCode = "USD";

    @Column(name = "usage_limit")
    private Integer usageLimit;

    @Column(name = "usage_count", nullable = false)
    private int usageCount = 0;

    @Column(name = "per_user_limit")
    private int perUserLimit = 1;

    @Column(name = "valid_from", nullable = false)
    private Instant validFrom;

    @Column(name = "valid_until")
    private Instant validUntil;

    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected Coupon() {
    } // JPA

    private Coupon(UUID id, String code, String description, DiscountType discountType,
            BigDecimal discountValue, String currencyCode, Instant validFrom, Instant validUntil) {
        this.id = id;
        this.code = code.toUpperCase().trim();
        this.description = description;
        this.discountType = discountType;
        this.discountValue = discountValue;
        this.currencyCode = currencyCode;
        this.validFrom = validFrom;
        this.validUntil = validUntil;
    }

    public static Coupon createPercentage(String code, String description, BigDecimal percentage,
            Instant validFrom, Instant validUntil, BigDecimal maxDiscount) {
        if (percentage.compareTo(BigDecimal.ZERO) <= 0 || percentage.compareTo(BigDecimal.valueOf(100)) > 0) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100");
        }
        var coupon = new Coupon(UUID.randomUUID(), code, description, DiscountType.PERCENTAGE,
                percentage, "USD", validFrom, validUntil);
        coupon.maxDiscountAmount = maxDiscount;
        coupon.registerEvent(new CouponCreatedEvent(coupon.getCouponId(), code));
        return coupon;
    }

    public static Coupon createFixedAmount(String code, String description, Money amount,
            Instant validFrom, Instant validUntil, BigDecimal minOrderAmount) {
        if (!amount.isPositive()) {
            throw new IllegalArgumentException("Discount amount must be positive");
        }
        var coupon = new Coupon(UUID.randomUUID(), code, description, DiscountType.FIXED_AMOUNT,
                amount.amount(), amount.currency().getCurrencyCode(), validFrom, validUntil);
        coupon.minOrderAmount = minOrderAmount;
        coupon.registerEvent(new CouponCreatedEvent(coupon.getCouponId(), code));
        return coupon;
    }

    @Override
    public CouponId getId() {
        return new CouponId(id);
    }

    public CouponId getCouponId() {
        return new CouponId(id);
    }

    public CouponValidationResult validate(Money orderAmount, UserId userId, int userUsageCount) {
        if (!active) {
            return new CouponValidationResult.Invalid("Coupon is not active");
        }

        var now = Instant.now();
        if (now.isBefore(validFrom)) {
            return new CouponValidationResult.Invalid("Coupon is not yet valid");
        }

        if (validUntil != null && now.isAfter(validUntil)) {
            return new CouponValidationResult.Invalid("Coupon has expired");
        }

        if (usageLimit != null && usageCount >= usageLimit) {
            return new CouponValidationResult.Invalid("Coupon usage limit reached");
        }

        if (userUsageCount >= perUserLimit) {
            return new CouponValidationResult.Invalid("You have already used this coupon");
        }

        if (minOrderAmount != null && orderAmount.amount().compareTo(minOrderAmount) < 0) {
            return new CouponValidationResult.Invalid(
                    "Minimum order amount is " + Money.of(minOrderAmount, currencyCode));
        }

        var discount = calculateDiscount(orderAmount);
        return new CouponValidationResult.Valid(discount);
    }

    public Money calculateDiscount(Money orderAmount) {
        Money discount;
        if (discountType == DiscountType.PERCENTAGE) {
            var percentDiscount = orderAmount.percentage(discountValue);
            if (maxDiscountAmount != null) {
                var maxDiscount = Money.of(maxDiscountAmount, currencyCode);
                discount = percentDiscount.amount().compareTo(maxDiscount.amount()) > 0
                        ? maxDiscount
                        : percentDiscount;
            } else {
                discount = percentDiscount;
            }
        } else {
            discount = Money.of(discountValue, currencyCode);
        }

        return discount.amount().compareTo(orderAmount.amount()) > 0 ? orderAmount : discount;
    }

    public void use() {
        usageCount++;
        registerEvent(new CouponUsedEvent(getCouponId(), code));
    }

    public void deactivate() {
        active = false;
        registerEvent(new CouponDeactivatedEvent(getCouponId(), code));
    }

    // Getters
    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public DiscountType getDiscountType() {
        return discountType;
    }

    public BigDecimal getDiscountValue() {
        return discountValue;
    }

    public BigDecimal getMinOrderAmount() {
        return minOrderAmount;
    }

    public BigDecimal getMaxDiscountAmount() {
        return maxDiscountAmount;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public Integer getUsageLimit() {
        return usageLimit;
    }

    public int getUsageCount() {
        return usageCount;
    }

    public int getPerUserLimit() {
        return perUserLimit;
    }

    public Instant getValidFrom() {
        return validFrom;
    }

    public Instant getValidUntil() {
        return validUntil;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    // Setters
    public void setUsageLimit(Integer usageLimit) {
        this.usageLimit = usageLimit;
    }

    public void setPerUserLimit(int perUserLimit) {
        this.perUserLimit = perUserLimit;
    }
}
