package io.sol.cakelightmanagementsystem.order.controller;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.service.OrderService;
import io.sol.cakelightmanagementsystem.order.web.OrderDashboardViewModel;
import io.sol.cakelightmanagementsystem.order.web.OrderRowView;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/orders")
    public String getOrders(Model model) {
        List<Order> domainOrders = orderService.getAllOrders();

        List<OrderRowView> orderRows = domainOrders.stream()
                .map(OrderRowView::fromDomain)
                .toList();

        long pendingCount = countByStatus(domainOrders, OrderStatus.PENDING);
        long inProductionCount = countByStatus(domainOrders, OrderStatus.IN_PRODUCTION);
        long readyCount = countByStatus(domainOrders, OrderStatus.READY);
        long deliveredCount = countByStatus(domainOrders, OrderStatus.DELIVERED);

        List<OrderDashboardViewModel.StatusStat> stats = List.of(
                new OrderDashboardViewModel.StatusStat("Pending", pendingCount, "badge-review"),
                new OrderDashboardViewModel.StatusStat("In Production", inProductionCount, "badge-info"),
                new OrderDashboardViewModel.StatusStat("Ready", readyCount, "badge-active"),
                new OrderDashboardViewModel.StatusStat("Delivered", deliveredCount, "badge-active")
        );

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = "Staff Member";
        String userRole = "Staff";
        String userInitials = "SM";

        if (authentication != null
                && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getPrincipal())) {
            userName = authentication.getName();
            userInitials = createInitials(userName);
            if (!authentication.getAuthorities().isEmpty()) {
                userRole = authentication.getAuthorities().iterator().next().getAuthority();
            }
        }

        String recordCount = domainOrders.size() == 1
                ? "1 order"
                : domainOrders.size() + " orders";

        model.addAttribute("model", new OrderDashboardViewModel(
                "CakeLight Bakery",
                "CL",
                userName,
                userRole,
                userInitials,
                "orders",
                recordCount,
                stats,
                orderRows
        ));

        return "veriport/orders";
    }

    private long countByStatus(List<Order> orders, OrderStatus status) {
        return orders.stream()
                .filter(order -> order.getStatus() == status)
                .count();
    }

    private String createInitials(String name) {
        String[] parts = name.trim().split("\\s+");
        if (parts.length == 1) {
            return parts[0].substring(0, Math.min(2, parts[0].length())).toUpperCase();
        }
        return (parts[0].substring(0, 1) + parts[1].substring(0, 1)).toUpperCase();
    }
}
