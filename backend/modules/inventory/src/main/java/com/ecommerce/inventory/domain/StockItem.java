package com.ecommerce.inventory.domain;

import com.ecommerce.shared.domain.AggregateRoot;
import com.ecommerce.shared.types.ProductId;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "stock_items", schema = "inventory_module")
public class StockItem extends AggregateRoot<ProductId> {

    @Id
    @Column(name = "product_id")
    private UUID productId;

    @Column(nullable = false)
    private int quantity = 0;

    @Column(name = "reserved_quantity", nullable = false)
    private int reservedQuantity = 0;

    @Column(name = "reorder_level")
    private int reorderLevel = 10;

    @Column(name = "reorder_quantity")
    private int reorderQuantity = 50;

    @Column(name = "warehouse_location")
    private String warehouseLocation;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    protected StockItem() {
    } // JPA

    private StockItem(UUID productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public static StockItem create(ProductId productId, int initialQuantity) {
        if (initialQuantity < 0) {
            throw new IllegalArgumentException("Initial quantity cannot be negative");
        }
        var stockItem = new StockItem(productId.value(), initialQuantity);
        stockItem.registerEvent(new StockCreatedEvent(productId, initialQuantity));
        return stockItem;
    }

    @Override
    public ProductId getId() {
        return new ProductId(productId);
    }

    public int getAvailableQuantity() {
        return quantity - reservedQuantity;
    }

    public boolean isInStock() {
        return getAvailableQuantity() > 0;
    }

    public boolean needsReorder() {
        return getAvailableQuantity() <= reorderLevel;
    }

    public void addStock(int amount, String reason) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        quantity += amount;
        updatedAt = Instant.now();
        registerEvent(new StockAddedEvent(getId(), amount, quantity, reason));
    }

    public boolean reserve(int amount) {
        if (getAvailableQuantity() < amount) {
            return false;
        }
        reservedQuantity += amount;
        updatedAt = Instant.now();
        registerEvent(new StockReservedEvent(getId(), amount));
        return true;
    }

    public void releaseReservation(int amount) {
        if (amount > reservedQuantity) {
            throw new IllegalArgumentException("Cannot release more than reserved");
        }
        reservedQuantity -= amount;
        updatedAt = Instant.now();
        registerEvent(new StockReleasedEvent(getId(), amount));
    }

    public void confirmReservation(int amount) {
        if (amount > reservedQuantity) {
            throw new IllegalArgumentException("Cannot confirm more than reserved");
        }
        reservedQuantity -= amount;
        quantity -= amount;
        updatedAt = Instant.now();
        registerEvent(new StockDeductedEvent(getId(), amount, quantity));

        if (needsReorder()) {
            registerEvent(new LowStockAlertEvent(getId(), getAvailableQuantity(), reorderLevel));
        }
    }

    public void adjustStock(int newQuantity, String reason) {
        if (newQuantity < reservedQuantity) {
            throw new IllegalArgumentException("Cannot set quantity below reserved amount");
        }
        int oldQuantity = quantity;
        quantity = newQuantity;
        updatedAt = Instant.now();
        registerEvent(new StockAdjustedEvent(getId(), oldQuantity, newQuantity, reason));
    }

    // Getters
    public int getQuantity() {
        return quantity;
    }

    public int getReservedQuantity() {
        return reservedQuantity;
    }

    public int getReorderLevel() {
        return reorderLevel;
    }

    public int getReorderQuantity() {
        return reorderQuantity;
    }

    public String getWarehouseLocation() {
        return warehouseLocation;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    // Setters
    public void setReorderLevel(int reorderLevel) {
        this.reorderLevel = reorderLevel;
    }

    public void setReorderQuantity(int reorderQuantity) {
        this.reorderQuantity = reorderQuantity;
    }

    public void setWarehouseLocation(String warehouseLocation) {
        this.warehouseLocation = warehouseLocation;
    }
}
