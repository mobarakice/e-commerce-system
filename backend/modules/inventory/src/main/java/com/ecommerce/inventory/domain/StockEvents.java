package com.ecommerce.inventory.domain;

import com.ecommerce.shared.domain.DomainEvent;
import com.ecommerce.shared.types.ProductId;

public final class StockCreatedEvent extends DomainEvent {
    private final int initialQuantity;

    public StockCreatedEvent(ProductId productId, int initialQuantity) {
        super(productId.toString(), "StockItem");
        this.initialQuantity = initialQuantity;
    }

    @Override
    public String getEventType() {
        return "StockCreated";
    }

    public int getInitialQuantity() {
        return initialQuantity;
    }
}

public final class StockAddedEvent extends DomainEvent {
    private final int amount;
    private final int newQuantity;
    private final String reason;

    public StockAddedEvent(ProductId productId, int amount, int newQuantity, String reason) {
        super(productId.toString(), "StockItem");
        this.amount = amount;
        this.newQuantity = newQuantity;
        this.reason = reason;
    }

    @Override
    public String getEventType() {
        return "StockAdded";
    }

    public int getAmount() {
        return amount;
    }

    public int getNewQuantity() {
        return newQuantity;
    }

    public String getReason() {
        return reason;
    }
}

public final class StockReservedEvent extends DomainEvent {
    private final int amount;

    public StockReservedEvent(ProductId productId, int amount) {
        super(productId.toString(), "StockItem");
        this.amount = amount;
    }

    @Override
    public String getEventType() {
        return "StockReserved";
    }

    public int getAmount() {
        return amount;
    }
}

public final class StockReleasedEvent extends DomainEvent {
    private final int amount;

    public StockReleasedEvent(ProductId productId, int amount) {
        super(productId.toString(), "StockItem");
        this.amount = amount;
    }

    @Override
    public String getEventType() {
        return "StockReleased";
    }

    public int getAmount() {
        return amount;
    }
}

public final class StockDeductedEvent extends DomainEvent {
    private final int amount;
    private final int remainingQuantity;

    public StockDeductedEvent(ProductId productId, int amount, int remainingQuantity) {
        super(productId.toString(), "StockItem");
        this.amount = amount;
        this.remainingQuantity = remainingQuantity;
    }

    @Override
    public String getEventType() {
        return "StockDeducted";
    }

    public int getAmount() {
        return amount;
    }

    public int getRemainingQuantity() {
        return remainingQuantity;
    }
}

public final class StockAdjustedEvent extends DomainEvent {
    private final int oldQuantity;
    private final int newQuantity;
    private final String reason;

    public StockAdjustedEvent(ProductId productId, int oldQuantity, int newQuantity, String reason) {
        super(productId.toString(), "StockItem");
        this.oldQuantity = oldQuantity;
        this.newQuantity = newQuantity;
        this.reason = reason;
    }

    @Override
    public String getEventType() {
        return "StockAdjusted";
    }

    public int getOldQuantity() {
        return oldQuantity;
    }

    public int getNewQuantity() {
        return newQuantity;
    }

    public String getReason() {
        return reason;
    }
}

public final class LowStockAlertEvent extends DomainEvent {
    private final int currentQuantity;
    private final int reorderLevel;

    public LowStockAlertEvent(ProductId productId, int currentQuantity, int reorderLevel) {
        super(productId.toString(), "StockItem");
        this.currentQuantity = currentQuantity;
        this.reorderLevel = reorderLevel;
    }

    @Override
    public String getEventType() {
        return "LowStockAlert";
    }

    public int getCurrentQuantity() {
        return currentQuantity;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }
}
