package com.ecommerce.order.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record ShippingAddress(
        @Column(nullable = false) String street,
        @Column(nullable = false) String city,
        String state,
        @Column(name = "postal_code", nullable = false) String postalCode,
        @Column(nullable = false) String country) {
    public ShippingAddress() {
        this("", "", null, "", "");
    }
}
