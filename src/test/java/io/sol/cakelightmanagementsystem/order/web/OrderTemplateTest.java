package io.sol.cakelightmanagementsystem.order.web;

import gg.jte.ContentType;
import gg.jte.TemplateEngine;
import gg.jte.output.StringOutput;
import gg.jte.resolve.DirectoryCodeResolver;
import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderTemplateTest {

    @Test
    void shouldDisplayOutstandingBalanceAndClearedSettlement() {
        Order order = Order.builder()
                .id(3L)
                .customerName("Example")
                .contactPhone("0700000000")
                .orderDate(java.time.LocalDate.now())
                .status(OrderStatus.DELIVERED)
                .price(new BigDecimal("80000"))
                .deposit(new BigDecimal("50000"))
                .build();

        assertEquals("UGX 30,000", OrderRowView.fromDomain(order).balanceFormatted());

        order.setBalanceCleared(true);
        assertEquals("Cleared", OrderRowView.fromDomain(order).balanceFormatted());

        order.setBalanceCleared(false);
        order.setDeposit(new BigDecimal("80000"));
        assertEquals("Cleared", OrderRowView.fromDomain(order).balanceFormatted());
    }

    @Test
    void shouldRenderOrdersDashboardAndCreateForm() {
        TemplateEngine engine = TemplateEngine.create(
                new DirectoryCodeResolver(Path.of("src/main/jte")),
                Path.of("target/jte-test-classes"),
                ContentType.Html);
        OrderRowView order = new OrderRowView(
                17L,
                "Example customer",
                "0700000000",
                "Chocolate cake",
                "UGX 24,500",
                "UGX 20000",
                "Dec 30, 2026",
                "Not scheduled",
                "Pending",
                "badge badge-review",
                false,
                List.of(new OrderRowView.StatusOption("CONFIRMED", "Confirmed")));
        OrderDashboardViewModel dashboard = new OrderDashboardViewModel(
                "CakeLight Bakery",
                "CL",
                "Staff Member",
                "MANAGER",
                "SM",
                "orders",
                "1 order",
                true,
                true,
                true,
                true,
                "",
                List.of(new OrderDashboardViewModel.StatusStat("Pending", 1, "badge-review")),
                List.of(order));

        StringOutput dashboardOutput = new StringOutput();
        engine.render("veriport/orders.jte",
                Map.of("model", dashboard, "csrf", Map.of()),
                dashboardOutput);
        assertTrue(dashboardOutput.toString().contains("Example customer"));
        assertTrue(dashboardOutput.toString().contains("/orders/17/delete"));
        assertTrue(dashboardOutput.toString().contains("/orders/17"));
        assertTrue(dashboardOutput.toString().contains("UGX 24,500"));

        StringOutput formOutput = new StringOutput();
        engine.render("veriport/order-form.jte",
                Map.of(
                        "form", new OrderForm("Example customer", "0700000000", null, null, "", new BigDecimal("50000"), new BigDecimal("30000")),
                        "editing", false,
                        "orderId", 0L,
                        "formAction", "/orders",
                        "errors", Map.of(),
                        "successMessage", "",
                        "canViewOrders", true,
                        "csrf", Map.of()),
                formOutput);
        assertTrue(formOutput.toString().contains("Create order"));
        assertTrue(formOutput.toString().contains("name=\"customerName\""));
        assertTrue(formOutput.toString().contains("name=\"price\""));

        StringOutput detailsOutput = new StringOutput();
        engine.render("veriport/order-details.jte",
                Map.of(
                        "order", new OrderRowView(
                                17L,
                                "Example customer",
                                "0700000000",
                                "Chocolate cake",
                                "UGX 24,500",
                                "UGX 20000",
                                "30-Dec-2026",
                                "02-Jan-2027",
                                "Pending",
                                "badge badge-review",
                                false,
                                List.of()),
                        "canEdit", true,
                        "canProcess", true,
                        "canConfirm", true,
                        "canClearBalance", false,
                        "nextOrderId", 18L,
                        "csrf", Map.of()),
                detailsOutput);
        assertTrue(detailsOutput.toString().contains("Order #17"));
        assertTrue(detailsOutput.toString().contains("UGX 24,500"));

        StringOutput loginOutput = new StringOutput();
        engine.render("veriport/login.jte",
                Map.of("loginError", false, "loggedOut", true, "csrf", Map.of("_csrf", "test-token")),
                loginOutput);
        assertTrue(loginOutput.toString().contains("action=\"/login\""));
        assertTrue(loginOutput.toString().contains("name=\"email\""));
        assertTrue(loginOutput.toString().contains("test-token"));
    }
}
