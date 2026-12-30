package io.sol.cakelightmanagementsystem.order.controller;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.service.OrderService;
import io.sol.cakelightmanagementsystem.order.web.OrderDashboardViewModel;
import io.sol.cakelightmanagementsystem.order.web.OrderForm;
import io.sol.cakelightmanagementsystem.order.web.OrderRowView;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/orders")
    @PreAuthorize("hasAuthority('ORDER_VIEW_ALL')")
    public String getOrders(@RequestParam(required = false) String result, Model model) {
        List<Order> domainOrders = orderService.getAllOrders();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        model.addAttribute("model", buildDashboard(domainOrders, authentication, resultMessage(result)));
        return "veriport/orders";
    }

    @GetMapping("/orders/new")
    @PreAuthorize("hasAuthority('ORDER_CREATE')")
    public String newOrderForm(@RequestParam(defaultValue = "false") boolean created, Model model) {
        addFormModel(model, new OrderForm("", "", LocalDate.now(), null), false, null, Map.of());
        model.addAttribute("successMessage", created ? "Order created successfully." : "");
        return "veriport/order-form";
    }

    @PostMapping("/orders")
    @PreAuthorize("hasAuthority('ORDER_CREATE')")
    public String createOrder(@Valid @ModelAttribute("form") OrderForm form,
                              BindingResult bindingResult,
                              Model model) {
        if (bindingResult.hasErrors()) {
            addFormModel(model, form, false, null, fieldErrors(bindingResult));
            model.addAttribute("successMessage", "");
            return "veriport/order-form";
        }

        orderService.createOrder(
                form.customerName(),
                form.contactPhone(),
                form.orderDate(),
                form.deliveryDate());
        return "redirect:/orders/new?created=true";
    }

    @GetMapping("/orders/{id}/edit")
    @PreAuthorize("hasAuthority('ORDER_EDIT')")
    public String editOrderForm(@PathVariable Long id, Model model) {
        Order order = getOrderOrThrow(id);
        OrderForm form = new OrderForm(
                order.getCustomerName(),
                order.getContactPhone(),
                order.getOrderDate(),
                order.getDeliveryDate());
        addFormModel(model, form, true, id, Map.of());
        model.addAttribute("successMessage", "");
        return "veriport/order-form";
    }

    @PostMapping("/orders/{id}")
    @PreAuthorize("hasAuthority('ORDER_EDIT')")
    public String updateOrder(@PathVariable Long id,
                              @Valid @ModelAttribute("form") OrderForm form,
                              BindingResult bindingResult,
                              Model model) {
        if (bindingResult.hasErrors()) {
            addFormModel(model, form, true, id, fieldErrors(bindingResult));
            model.addAttribute("successMessage", "");
            return "veriport/order-form";
        }

        orderService.updateOrder(
                id,
                form.customerName(),
                form.contactPhone(),
                form.orderDate(),
                form.deliveryDate());
        return "redirect:/orders?result=updated";
    }

    @PostMapping("/orders/{id}/delete")
    @PreAuthorize("hasAuthority('ORDER_DELETE')")
    public String softDeleteOrder(@PathVariable Long id) {
        orderService.softDeleteOrder(id);
        return "redirect:/orders?result=deleted";
    }

    @PostMapping("/orders/{id}/status")
    @PreAuthorize("hasAuthority('ORDER_PROCESS')")
    public String updateOrderStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        orderService.updateOrderStatus(id, status);
        return "redirect:/orders?result=status-updated";
    }

    private OrderDashboardViewModel buildDashboard(
            List<Order> orders, Authentication authentication, String feedbackMessage) {
        List<OrderRowView> orderRows = orders.stream()
                .map(OrderRowView::fromDomain)
                .toList();

        List<OrderDashboardViewModel.StatusStat> stats = List.of(
                new OrderDashboardViewModel.StatusStat(
                        "Pending", countByStatus(orders, OrderStatus.PENDING), "badge-review"),
                new OrderDashboardViewModel.StatusStat(
                        "Confirmed", countByStatus(orders, OrderStatus.CONFIRMED), "badge-info"),
                new OrderDashboardViewModel.StatusStat(
                        "In Production", countByStatus(orders, OrderStatus.IN_PRODUCTION), "badge-info"),
                new OrderDashboardViewModel.StatusStat(
                        "Ready", countByStatus(orders, OrderStatus.READY), "badge-active"),
                new OrderDashboardViewModel.StatusStat(
                        "Delivered", countByStatus(orders, OrderStatus.DELIVERED), "badge-active"),
                new OrderDashboardViewModel.StatusStat(
                        "Cancelled", countByStatus(orders, OrderStatus.CANCELLED), "badge-suspended")
        );

        String userName = "Staff Member";
        String userRole = "Staff";
        String userInitials = "SM";
        if (authentication != null
                && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getPrincipal())) {
            userName = authentication.getName();
            userInitials = createInitials(userName);
            userRole = authentication.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .filter(authority -> authority.startsWith("ROLE_"))
                    .map(authority -> authority.substring("ROLE_".length()))
                    .findFirst()
                    .orElse("Staff");
        }

        return new OrderDashboardViewModel(
                "CakeLight Bakery",
                "CL",
                userName,
                userRole,
                userInitials,
                "orders",
                orders.size() == 1 ? "1 order" : orders.size() + " orders",
                hasAuthority(authentication, "ORDER_CREATE"),
                hasAuthority(authentication, "ORDER_EDIT"),
                hasAuthority(authentication, "ORDER_DELETE"),
                hasAuthority(authentication, "ORDER_PROCESS"),
                feedbackMessage,
                stats,
                orderRows);
    }

    private void addFormModel(Model model, OrderForm form, boolean editing, Long orderId,
                              Map<String, String> errors) {
        model.addAttribute("form", form);
        model.addAttribute("editing", editing);
        model.addAttribute("orderId", orderId);
        model.addAttribute("formAction", editing ? "/orders/" + orderId : "/orders");
        model.addAttribute("errors", errors);
        model.addAttribute("canViewOrders", hasAuthority(
                SecurityContextHolder.getContext().getAuthentication(), "ORDER_VIEW_ALL"));
    }

    private Map<String, String> fieldErrors(BindingResult bindingResult) {
        return bindingResult.getFieldErrors().stream()
                .collect(java.util.stream.Collectors.toMap(
                        error -> error.getField(),
                        error -> error.getDefaultMessage() == null ? "Invalid value" : error.getDefaultMessage(),
                        (first, ignored) -> first));
    }

    private Order getOrderOrThrow(Long id) {
        return orderService.getOrderById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }

    private long countByStatus(List<Order> orders, OrderStatus status) {
        return orders.stream().filter(order -> order.getStatus() == status).count();
    }

    private boolean hasAuthority(Authentication authentication, String authority) {
        return authentication != null && authentication.getAuthorities().stream()
                .anyMatch(granted -> authority.equals(granted.getAuthority()));
    }

    private String createInitials(String name) {
        String trimmedName = name.trim();
        if (trimmedName.isEmpty()) {
            return "SM";
        }
        String[] parts = trimmedName.split("\\s+");
        if (parts.length == 1) {
            return parts[0].substring(0, Math.min(2, parts[0].length())).toUpperCase();
        }
        return (parts[0].substring(0, 1) + parts[1].substring(0, 1)).toUpperCase();
    }

    private String resultMessage(String result) {
        if (result == null) {
            return "";
        }
        return switch (result) {
            case "updated" -> "Order details updated.";
            case "deleted" -> "Order moved to deleted records.";
            case "status-updated" -> "Order status updated.";
            default -> "";
        };
    }
}
