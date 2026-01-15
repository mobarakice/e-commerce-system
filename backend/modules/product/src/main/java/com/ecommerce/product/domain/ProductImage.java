package com.ecommerce.product.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record ProductImage(
    @Column(name = "image_url", nullable = false) String imageUrl,
    @Column(name = "alt_text") String altText
) {
    public ProductImage() {
        this("", null);
    }
}
