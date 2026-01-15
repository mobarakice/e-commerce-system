package com.ecommerce.product.domain;

import com.ecommerce.shared.domain.AggregateRoot;
import com.ecommerce.shared.types.Money;
import com.ecommerce.shared.types.ProductId;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Entity
@Table(name = "products", schema = "product_module")
public class Product extends AggregateRoot<ProductId> {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(name = "price_amount", nullable = false)
    private BigDecimal priceAmount;

    @Column(name = "price_currency", nullable = false)
    private String priceCurrency;

    @Column(name = "sale_price_amount")
    private BigDecimal salePriceAmount;

    @Column(name = "sale_price_currency")
    private String salePriceCurrency;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ProductStatus status = ProductStatus.DRAFT;

    @ElementCollection
    @CollectionTable(name = "product_images", schema = "product_module", joinColumns = @JoinColumn(name = "product_id"))
    @OrderColumn(name = "display_order")
    private List<ProductImage> images = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "product_attributes", schema = "product_module", joinColumns = @JoinColumn(name = "product_id"))
    @MapKeyColumn(name = "attribute_key")
    @Column(name = "attribute_value")
    private Map<String, String> attributes = new HashMap<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    protected Product() {
    } // JPA

    private Product(UUID id, String name, String description, String sku, Money price, Category category) {
        this.id = id;
        this.name = name.trim();
        this.description = description;
        this.sku = sku.toUpperCase().trim();
        this.priceAmount = price.amount();
        this.priceCurrency = price.currency().getCurrencyCode();
        this.category = category;
    }

    public static Product create(String name, String description, String sku, Money price, Category category) {
        var product = new Product(UUID.randomUUID(), name, description, sku, price, category);
        product.registerEvent(new ProductCreatedEvent(product.getProductId(), name, sku));
        return product;
    }

    @Override
    public ProductId getId() {
        return new ProductId(id);
    }

    public ProductId getProductId() {
        return new ProductId(id);
    }

    public void publish() {
        if (status != ProductStatus.DRAFT) {
            throw new IllegalStateException("Only draft products can be published");
        }
        if (images.isEmpty()) {
            throw new IllegalStateException("Product must have at least one image");
        }
        status = ProductStatus.ACTIVE;
        updatedAt = Instant.now();
        registerEvent(new ProductPublishedEvent(getProductId()));
    }

    public void archive() {
        status = ProductStatus.ARCHIVED;
        updatedAt = Instant.now();
        registerEvent(new ProductArchivedEvent(getProductId()));
    }

    public void updatePrice(Money newPrice) {
        priceAmount = newPrice.amount();
        priceCurrency = newPrice.currency().getCurrencyCode();
        updatedAt = Instant.now();
        registerEvent(new ProductPriceChangedEvent(getProductId(), newPrice.amount()));
    }

    public void setSalePrice(Money salePrice) {
        if (salePrice != null) {
            salePriceAmount = salePrice.amount();
            salePriceCurrency = salePrice.currency().getCurrencyCode();
        } else {
            salePriceAmount = null;
            salePriceCurrency = null;
        }
        updatedAt = Instant.now();
    }

    public void addImage(String imageUrl, String altText) {
        images.add(new ProductImage(imageUrl, altText));
        updatedAt = Instant.now();
    }

    public Money getPrice() {
        return Money.of(priceAmount, priceCurrency);
    }

    public Money getSalePrice() {
        return salePriceAmount != null ? Money.of(salePriceAmount, salePriceCurrency) : null;
    }

    public Money getEffectivePrice() {
        return getSalePrice() != null ? getSalePrice() : getPrice();
    }

    public boolean isOnSale() {
        return salePriceAmount != null;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getSku() {
        return sku;
    }

    public Category getCategory() {
        return category;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public List<ProductImage> getImages() {
        return List.copyOf(images);
    }

    public Map<String, String> getAttributes() {
        return Map.copyOf(attributes);
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
        this.updatedAt = Instant.now();
    }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = Instant.now();
    }

    public void setCategory(Category category) {
        this.category = category;
        this.updatedAt = Instant.now();
    }
}
