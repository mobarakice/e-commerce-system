package com.ecommerce.admin.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.math.BigDecimal;
import java.util.List;

@Route(value = "products", layout = MainLayout.class)
@PageTitle("Products | Admin")
public class ProductsView extends VerticalLayout {

    private final Grid<ProductDto> grid = new Grid<>(ProductDto.class, false);
    private final TextField filterText = new TextField();

    public ProductsView() {
        addClassName("products-view");
        setSizeFull();

        configureGrid();
        add(getToolbar(), grid);

        // Load sample data
        grid.setItems(getSampleProducts());
    }

    private void configureGrid() {
        grid.addClassName("products-grid");
        grid.setSizeFull();

        grid.addColumn(ProductDto::sku).setHeader("SKU").setSortable(true).setWidth("100px");
        grid.addColumn(ProductDto::name).setHeader("Name").setSortable(true);
        grid.addColumn(ProductDto::category).setHeader("Category").setSortable(true);
        grid.addColumn(p -> "$" + p.price()).setHeader("Price").setSortable(true);
        grid.addColumn(ProductDto::stock).setHeader("Stock").setSortable(true);
        grid.addColumn(ProductDto::status).setHeader("Status").setSortable(true);

        grid.addComponentColumn(product -> {
            var editBtn = new Button(VaadinIcon.EDIT.create());
            editBtn.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
            editBtn.addClickListener(e -> editProduct(product));
            return editBtn;
        }).setWidth("80px").setFlexGrow(0);

        grid.getColumns().forEach(col -> col.setAutoWidth(true));
    }

    private HorizontalLayout getToolbar() {
        filterText.setPlaceholder("Search products...");
        filterText.setClearButtonVisible(true);
        filterText.setValueChangeMode(ValueChangeMode.LAZY);
        filterText.setPrefixComponent(VaadinIcon.SEARCH.create());

        var addButton = new Button("Add Product", VaadinIcon.PLUS.create());
        addButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        addButton.addClickListener(e -> addProduct());

        var toolbar = new HorizontalLayout(filterText, addButton);
        toolbar.setWidthFull();
        toolbar.setJustifyContentMode(JustifyContentMode.BETWEEN);
        return toolbar;
    }

    private void editProduct(ProductDto product) {
        // TODO: Open edit dialog
    }

    private void addProduct() {
        // TODO: Open add dialog
    }

    private List<ProductDto> getSampleProducts() {
        return List.of(
                new ProductDto("SKU001", "Wireless Mouse", "Electronics", new BigDecimal("29.99"), 150, "Active"),
                new ProductDto("SKU002", "Mechanical Keyboard", "Electronics", new BigDecimal("89.99"), 45, "Active"),
                new ProductDto("SKU003", "USB-C Hub", "Electronics", new BigDecimal("49.99"), 200, "Active"),
                new ProductDto("SKU004", "Monitor Stand", "Accessories", new BigDecimal("39.99"), 0, "Out of Stock"),
                new ProductDto("SKU005", "Webcam HD", "Electronics", new BigDecimal("79.99"), 30, "Active"));
    }

    public record ProductDto(String sku, String name, String category, BigDecimal price, int stock, String status) {
    }
}
