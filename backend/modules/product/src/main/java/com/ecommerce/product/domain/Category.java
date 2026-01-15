package com.ecommerce.product.domain;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "categories", schema = "product_module")
public class Category {

    @Id
    @Column(name = "id")
    private UUID id = UUID.randomUUID();

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String slug;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "image_url")
    private String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Category parent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
    private List<Category> children = new ArrayList<>();

    @Column(name = "display_order")
    private int displayOrder = 0;

    @Column(nullable = false)
    private boolean active = true;

    protected Category() {
    } // JPA

    private Category(String name, String slug, Category parent) {
        this.name = name.trim();
        this.slug = slug.toLowerCase().trim().replace(" ", "-");
        this.parent = parent;
    }

    public static Category create(String name, String slug, Category parent) {
        return new Category(name, slug, parent);
    }

    public boolean isRoot() {
        return parent == null;
    }

    public String getPath() {
        if (parent != null) {
            return parent.getPath() + "/" + slug;
        }
        return slug;
    }

    // Getters
    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSlug() {
        return slug;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Category getParent() {
        return parent;
    }

    public List<Category> getChildren() {
        return List.copyOf(children);
    }

    public int getDisplayOrder() {
        return displayOrder;
    }

    public boolean isActive() {
        return active;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setDisplayOrder(int displayOrder) {
        this.displayOrder = displayOrder;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
