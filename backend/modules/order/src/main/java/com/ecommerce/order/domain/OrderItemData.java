package com.ecommerce.order.domain;

import com.ecommerce.shared.types.Money;
import com.ecommerce.shared.types.ProductId;

public record OrderItemData(
        ProductId productId,
        String productName,
        String sku,
        int quantity,
        Money price) {
}
