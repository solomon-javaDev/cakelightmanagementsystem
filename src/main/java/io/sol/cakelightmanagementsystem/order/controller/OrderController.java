package io.sol.cakelightmanagementsystem.order.controller;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/orders")
    public String getOrders(Model model) {
        List<Order> domainOrders = orderService.getAllOrders();

        List<OrderDashboardViewModel.OrderRowView> orderRows = domainOrders.stream()
                .map(OrderDashboardViewModel.OrderRowView::fromDomain)
                .toList();

        long pendingCount = domainOrders.stream().filter(o -> o.getStatus() == OrderStatus.PENDING).count();
        long inProdCount = domainOrders.stream().filter(o -> o.getStatus() == OrderStatus.IN_PRODUCTION).count();
        long readyCount = domainOrders.stream().filter(o -> o.getStatus() == OrderStatus.READY).count();
        long deliveredCount = domainOrders.stream().filter(o -> o.getStatus() == OrderStatus.DELIVERED).count();

        List<OrderDashboardViewModel.StatusStat> stats = List.of(
                new OrderDashboardViewModel.StatusStat("Pending", pendingCount, "badge-neutral"),
                new OrderDashboardViewModel.StatusStat("In Production", inProdCount, "badge-accent"),
                new OrderDashboardViewModel.StatusStat("Ready for Pickup", readyCount, "badge-success"),
                new OrderDashboardViewModel.StatusStat("Delivered", deliveredCount, "badge-success")
        );

        String userName = "Staff Member";
        String userRole = "Staff";
        String userInitials = "SM";

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            userName = auth.getName();
            userInitials = userName.substring(0, Math.min(2, userName.length())).toUpperCase();
            if (!auth.getAuthorities().isEmpty()) {
                userRole = auth.getAuthorities().iterator().next().getAuthority();
            }
        }

        String recordCountText = domainOrders.size() == 1 ? "1 order" : domainOrders.size() + " orders";

        OrderDashboardViewModel viewModel = new OrderDashboardViewModel(
                "CakeLight Bakery",
                "🍰",
                userName,
                userRole,
                userInitials,
                "orders",
                recordCountText,
                stats,
                orderRows
        );

        model.addAttribute("model", viewModel);
        return "veriport/orders";
    }

    @GetMapping("/orders/{id}")
    public String getOrderById(@PathVariable("id") long id, Model model) {
        Optional<Order> orderById = orderService.getOrderById(id);
        if (orderById.isPresent()) {
            model.addAttribute("orderById", orderById.get());
            return "veriport/orders";
        }

        model.addAttribute("error", "Order Not Found");
        return "error";
    }


}
