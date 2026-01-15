package com.ecommerce.coupon.domain;

import com.ecommerce.shared.domain.DomainEvent;
import com.ecommerce.shared.types.CouponId;

public final class CouponCreatedEvent extends DomainEvent {
    private final String code;

    public CouponCreatedEvent(CouponId couponId, String code) {
        super(couponId.toString(), "Coupon");
        this.code = code;
    }

    @Override
    public String getEventType() {
        return "CouponCreated";
    }

    public String getCode() {
        return code;
    }
}

public final class CouponUsedEvent extends DomainEvent {
    private final String code;

    public CouponUsedEvent(CouponId couponId, String code) {
        super(couponId.toString(), "Coupon");
        this.code = code;
    }

    @Override
    public String getEventType() {
        return "CouponUsed";
    }

    public String getCode() {
        return code;
    }
}

public final class CouponDeactivatedEvent extends DomainEvent {
    private final String code;

    public CouponDeactivatedEvent(CouponId couponId, String code) {
        super(couponId.toString(), "Coupon");
        this.code = code;
    }

    @Override
    public String getEventType() {
        return "CouponDeactivated";
    }

    public String getCode() {
        return code;
    }
}
