package com.ecommerce.coupon.domain;

import com.ecommerce.shared.types.Money;

/**
 * Sealed interface for coupon validation results using Java 25 pattern
 * matching.
 */
public sealed interface CouponValidationResult {

    record Valid(Money discount) implements CouponValidationResult {
    }

    record Invalid(String reason) implements CouponValidationResult {
    }
}
