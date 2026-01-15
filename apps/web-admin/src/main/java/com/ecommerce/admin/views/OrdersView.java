package com.ecommerce.admin.views;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "orders", layout = MainLayout.class)
@PageTitle("Orders | Admin")
public class OrdersView extends VerticalLayout {
    public OrdersView() {
        add(new H2("Orders Management"));
        add(new Span("Order management grid will be implemented here."));
    }
}

@Route(value = "users", layout = MainLayout.class)
@PageTitle("Users | Admin")
class UsersView extends VerticalLayout {
    public UsersView() {
        add(new H2("User Management"));
        add(new Span("User management grid will be implemented here."));
    }
}

@Route(value = "inventory", layout = MainLayout.class)
@PageTitle("Inventory | Admin")
class InventoryView extends VerticalLayout {
    public InventoryView() {
        add(new H2("Inventory Management"));
        add(new Span("Stock management grid will be implemented here."));
    }
}

@Route(value = "coupons", layout = MainLayout.class)
@PageTitle("Coupons | Admin")
class CouponsView extends VerticalLayout {
    public CouponsView() {
        add(new H2("Coupon Management"));
        add(new Span("Coupon management grid will be implemented here."));
    }
}

@Route(value = "reports", layout = MainLayout.class)
@PageTitle("Reports | Admin")
class ReportsView extends VerticalLayout {
    public ReportsView() {
        add(new H2("Reports"));
        add(new Span("Analytics and reports will be implemented here."));
    }
}

@Route(value = "settings", layout = MainLayout.class)
@PageTitle("Settings | Admin")
class SettingsView extends VerticalLayout {
    public SettingsView() {
        add(new H2("Settings"));
        add(new Span("Application settings will be implemented here."));
    }
}
