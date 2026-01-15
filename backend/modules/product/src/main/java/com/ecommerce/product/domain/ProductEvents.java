package com.ecommerce.product.domain;

import com.ecommerce.shared.domain.DomainEvent;
import com.ecommerce.shared.types.ProductId;
import java.math.BigDecimal;

public sealed class ProductEvents {

    public static final class ProductCreatedEvent extends DomainEvent {
        private final String name;
        private final String sku;

        public ProductCreatedEvent(ProductId productId, String name, String sku) {
            super(productId.toString(), "Product");
            this.name = name;
            this.sku = sku;
        }

        @Override
        public String getEventType() {
            return "ProductCreated";
        }

        public String getName() {
            return name;
        }

        public String getSku() {
            return sku;
        }
    }

    public static final class ProductPublishedEvent extends DomainEvent {
        public ProductPublishedEvent(ProductId productId) {
            super(productId.toString(), "Product");
        }

        @Override
        public String getEventType() {
            return "ProductPublished";
        }
    }

    public static final class ProductArchivedEvent extends DomainEvent {
        public ProductArchivedEvent(ProductId productId) {
            super(productId.toString(), "Product");
        }

        @Override
        public String getEventType() {
            return "ProductArchived";
        }
    }

    public static final class ProductPriceChangedEvent extends DomainEvent {
        private final BigDecimal newPrice;

        public ProductPriceChangedEvent(ProductId productId, BigDecimal newPrice) {
            super(productId.toString(), "Product");
            this.newPrice = newPrice;
        }

        @Override
        public String getEventType() {
            return "ProductPriceChanged";
        }

        public BigDecimal getNewPrice() {
            return newPrice;
        }
    }
}
