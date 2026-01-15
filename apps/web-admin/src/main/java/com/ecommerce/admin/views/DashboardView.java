package com.ecommerce.admin.views;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.theme.lumo.LumoUtility;

@Route(value = "", layout = MainLayout.class)
@PageTitle("Dashboard | Admin")
public class DashboardView extends VerticalLayout {

    public DashboardView() {
        addClassName("dashboard-view");
        setSpacing(true);
        setPadding(true);

        add(new H2("Dashboard"));

        // Stats cards
        var statsLayout = new HorizontalLayout();
        statsLayout.setWidthFull();
        statsLayout.setSpacing(true);

        statsLayout.add(
                createStatCard("Orders Today", "156", "↑ 12% from yesterday"),
                createStatCard("Revenue Today", "$12,450", "↑ 8% from yesterday"),
                createStatCard("Active Users", "1,234", "Online now"),
                createStatCard("Low Stock Items", "23", "Needs attention"));

        add(statsLayout);

        // Recent activity placeholder
        add(new H2("Recent Activity"));
        add(new Span("Recent orders and activity will appear here..."));
    }

    private VerticalLayout createStatCard(String title, String value, String subtitle) {
        var card = new VerticalLayout();
        card.addClassNames(
                LumoUtility.Background.CONTRAST_5,
                LumoUtility.BorderRadius.MEDIUM,
                LumoUtility.Padding.MEDIUM);
        card.setWidth("25%");

        var titleSpan = new Span(title);
        titleSpan.addClassNames(LumoUtility.FontSize.SMALL, LumoUtility.TextColor.SECONDARY);

        var valueSpan = new Span(value);
        valueSpan.addClassNames(LumoUtility.FontSize.XXLARGE, LumoUtility.FontWeight.BOLD);

        var subtitleSpan = new Span(subtitle);
        subtitleSpan.addClassNames(LumoUtility.FontSize.XSMALL, LumoUtility.TextColor.SECONDARY);

        card.add(titleSpan, valueSpan, subtitleSpan);
        return card;
    }
}
