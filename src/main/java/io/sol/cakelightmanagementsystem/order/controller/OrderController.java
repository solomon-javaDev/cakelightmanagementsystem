package io.sol.cakelightmanagementsystem.order.controller;

import io.sol.cakelightmanagementsystem.notification.service.NotificationService;
import io.sol.cakelightmanagementsystem.notification.web.NotificationItemView;
import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.service.OrderService;
import io.sol.cakelightmanagementsystem.order.web.OrderDashboardViewModel;
import io.sol.cakelightmanagementsystem.order.web.OrderForm;
import io.sol.cakelightmanagementsystem.order.web.OrderRowView;
import io.sol.cakelightmanagementsystem.security.domain.User;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import jakarta.validation.Valid;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.TemporalAdjusters;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;

@Controller
public class OrderController {

    private final OrderService orderService;
    private final NotificationService notificationService;
    private final UserRepository userRepository;

    public OrderController(OrderService orderService) {
        this(orderService, null, null);
    }

    @Autowired
    public OrderController(OrderService orderService,
                           @Autowired(required = false) NotificationService notificationService,
                           @Autowired(required = false) UserRepository userRepository) {
        this.orderService = orderService;
        this.notificationService = notificationService;
        this.userRepository = userRepository;
    }

    @GetMapping("/orders")
    @PreAuthorize("hasAuthority('ORDER_VIEW_ALL')")
    public String getOrders(
            @RequestParam(required = false) String range,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String result,
            Model model,
            HttpSession session) {
        return renderOrders(range, from, to, status, result, model, session);
    }

    public String getOrders(String range, String from, String to, String status, String result, Model model) {
        return renderOrders(range, from, to, status, result, model, null);
    }

    private String renderOrders(String range, String from, String to, String status, String result,
                                Model model, HttpSession session) {
        boolean allRequested = "all".equalsIgnoreCase(range);
        if (allRequested) {
            from = null;
            to = null;
        } else if (range == null && from == null && to == null && status == null && session != null) {
            OrderFilterPreferences preferences = (OrderFilterPreferences) session.getAttribute("orderFilterPreferences");
            if (preferences != null) {
                range = preferences.range();
                from = preferences.from();
                to = preferences.to();
                status = preferences.status();
            } else {
                range = "all";
            }
        } else if (range == null) {
            range = "all";
        }
        List<Order> domainOrders = orderService.getAllOrders();
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        OrderDashboardViewModel dashboard =
                buildDashboard(domainOrders, authentication, range, from, to, status, resultMessage(result));
        if (session != null) {
            session.setAttribute("orderFilterPreferences", new OrderFilterPreferences(
                    dashboard.activeRange(),
                    "custom".equals(dashboard.activeRange()) ? dashboard.fromDate().toString() : null,
                    "custom".equals(dashboard.activeRange()) ? dashboard.toDate().toString() : null,
                    dashboard.activeStatus()));
        }
        model.addAttribute("model", dashboard);
        return "veriport/orders";
    }

    public String getOrders(String result, Model model) {
        return getOrders("all", null, null, null, result, model);
    }

    @GetMapping("/orders/{id}")
    @PreAuthorize("hasAuthority('ORDER_VIEW_ALL')")
    public String orderDetails(@PathVariable Long id, Model model, HttpSession session) {
        return showOrderDetails(id, model, session);
    }

    public String orderDetails(Long id, Model model) {
        return showOrderDetails(id, model, null);
    }

    private String showOrderDetails(Long id, Model model, HttpSession session) {
        Order order = getOrderOrThrow(id);
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        OrderFilterPreferences preferences = session == null
                ? null
                : (OrderFilterPreferences) session.getAttribute("orderFilterPreferences");
        model.addAttribute("order", OrderRowView.fromDomain(order));
        model.addAttribute("canEdit", hasAuthority(authentication, "ORDER_EDIT"));
        model.addAttribute("canProcess", hasAuthority(authentication, "ORDER_PROCESS"));
        model.addAttribute("canConfirm", canConfirm(authentication));
        model.addAttribute("canClearBalance", hasAuthority(authentication, "ORDER_PROCESS")
                && order.getStatus() == OrderStatus.DELIVERED
                && !order.isBalanceCleared()
                && order.getBalance().signum() > 0);
        model.addAttribute("nextOrderId", findNextOrderId(order.getId(), preferences));
        return "veriport/order-details";
    }

    @GetMapping("/orders/new")
    @PreAuthorize("hasAuthority('ORDER_CREATE')")
    public String newOrderForm(@RequestParam(defaultValue = "false") boolean created, Model model) {
        addFormModel(model, new OrderForm("", "", LocalDate.now(), null, "", null, null), false, null, Map.of());
        model.addAttribute("successMessage", created ? "Order created successfully." : "");
        return "veriport/order-form";
    }

    @PostMapping("/orders")
    @PreAuthorize("hasAuthority('ORDER_CREATE')")
    public String createOrder(@Valid @ModelAttribute("form") OrderForm form,
                              BindingResult bindingResult,
                              Model model) {
        validateDeposit(form, bindingResult);
        if (bindingResult.hasErrors()) {
            addFormModel(model, form, false, null, fieldErrors(bindingResult));
            model.addAttribute("successMessage", "");
            return "veriport/order-form";
        }

        orderService.createOrder(
                form.customerName(),
                form.contactPhone(),
                form.orderDate(),
                form.deliveryDate(),
                form.cakeDetails(),
                form.price(),
                form.deposit(),
                null);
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
                order.getDeliveryDate(),
                order.getCakeDetails(),
                order.getPrice(),
                order.getDeposit());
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
        validateDeposit(form, bindingResult);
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
                form.deliveryDate(),
                form.cakeDetails(),
                form.price(),
                form.deposit(),
                null);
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
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (status == OrderStatus.CONFIRMED && !canConfirm(authentication)) {
            throw new AccessDeniedException("Only Sales, Managers, and Owners can confirm orders");
        }
        orderService.updateOrderStatus(id, status);
        return "redirect:/orders?result=status-updated";
    }

    @PostMapping("/orders/{id}/undo-status")
    @PreAuthorize("hasAuthority('ORDER_PROCESS')")
    public String undoOrderStatus(@PathVariable Long id) {
        orderService.undoLastStatusChange(id);
        return "redirect:/orders?result=status-undone";
    }

    @PostMapping("/orders/{id}/balance-cleared")
    @PreAuthorize("hasAuthority('ORDER_PROCESS')")
    public String clearOrderBalance(@PathVariable Long id) {
        orderService.markBalanceCleared(id);
        return "redirect:/orders?result=balance-cleared";
    }

    @GetMapping("/orders/{id}/next")
    @PreAuthorize("hasAuthority('ORDER_VIEW_ALL')")
    public String nextOrder(@PathVariable Long id, HttpSession session) {
        OrderFilterPreferences preferences =
                (OrderFilterPreferences) session.getAttribute("orderFilterPreferences");
        Long nextId = findNextOrderId(id, preferences);
        return nextId == null ? "redirect:/orders" : "redirect:/orders/" + nextId;
    }

    private OrderDashboardViewModel buildDashboard(
            List<Order> orders,
            Authentication authentication,
            String rangeParam,
            String fromParam,
            String toParam,
            String statusParam,
            String feedbackMessage) {
        LocalDate today = LocalDate.now();

        DateRangeResult dateRange = resolveDateRange(today, rangeParam, fromParam, toParam);
        LocalDate fromDate = dateRange.fromDate();
        LocalDate toDate = dateRange.toDate();
        String activeRange = dateRange.rangeKey();
        String rangeLabel = dateRange.label();

        OrderStatus activeStatus = parseStatus(statusParam);

        // Calculate counts for each status within the selected date range
        List<OrderDashboardViewModel.StatusStat> stats = Arrays.stream(OrderStatus.values())
                .map(status -> {
                    long count = countByStatusAndRange(orders, status, fromDate, toDate);
                    boolean isActive = activeStatus == status;
                    String filterUrl = buildFilterUrl(activeRange, fromDate, toDate, status, isActive);
                    return new OrderDashboardViewModel.StatusStat(
                            formatStatus(status),
                            status,
                            count,
                            resolveBadgeClass(status),
                            isActive,
                            filterUrl
                    );
                })
                .toList();

        // Block 2: Due Orders
        // Orders whose due date is inside the selected range, soonest due first.
        // If an order is already Ready, do not repeat it here.
        // Overdue orders that are not Ready stay above the rest.
        List<Order> overdueOrders = orders.stream()
                .filter(o -> isOverdue(o, today))
                .filter(o -> activeStatus == null || o.getStatus() == activeStatus)
                .sorted(Comparator.comparing(Order::getDueDate))
                .toList();

        Set<Long> overdueIds = overdueOrders.stream().map(Order::getId).collect(java.util.stream.Collectors.toSet());

        List<Order> inRangeDueOrders = orders.stream()
                .filter(o -> !overdueIds.contains(o.getId()))
                .filter(o -> o.getStatus() != OrderStatus.READY)
                .filter(o -> isDateInRange(o.getDueDate(), fromDate, toDate))
                .filter(o -> activeStatus == null || o.getStatus() == activeStatus)
                .sorted(Comparator.comparing(Order::getDueDate))
                .toList();

        List<OrderRowView> dueRows = new ArrayList<>();
        overdueOrders.forEach(o -> dueRows.add(OrderRowView.fromDomain(o, today)));
        inRangeDueOrders.forEach(o -> dueRows.add(OrderRowView.fromDomain(o, today)));

        // Block 3: Ready Orders
        // Orders currently in Ready, newest status change first.
        // This section ignores the date range. Ready orders are waiting on the customer, not on the calendar.
        List<OrderRowView> readyRows = new ArrayList<>();
        if (activeStatus == null || activeStatus == OrderStatus.READY) {
            orders.stream()
                    .filter(o -> o.getStatus() == OrderStatus.READY)
                    .sorted(Comparator.comparing((Order o) -> o.getUpdatedAt() != null ? o.getUpdatedAt() : o.getCreatedAt(),
                            Comparator.nullsLast(Comparator.reverseOrder())))
                    .forEach(o -> readyRows.add(OrderRowView.fromDomain(o, today)));
        }

        // Notifications for current authenticated user
        long unreadCount = 0;
        List<NotificationItemView> notificationViews = List.of();
        if (notificationService != null && userRepository != null && authentication != null && authentication.isAuthenticated()) {
            Optional<User> userOpt = userRepository.findByEmail(authentication.getName());
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                unreadCount = notificationService.getUnreadCount(user);
                notificationViews = notificationService.getRecentNotifications(user, 10).stream()
                        .map(NotificationItemView::fromDomain)
                        .toList();
            }
        }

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

        List<OrderRowView> allRows = orders.stream()
                .map(o -> OrderRowView.fromDomain(o, today))
                .toList();

        int totalActive = orders.size();
        String recordCount = totalActive == 1 ? "1 order" : totalActive + " orders";

        return new OrderDashboardViewModel(
                "CakeLight Bakery",
                "CL",
                userName,
                userRole,
                userInitials,
                "orders",
                recordCount,
                hasAuthority(authentication, "ORDER_CREATE"),
                hasAuthority(authentication, "ORDER_EDIT"),
                hasAuthority(authentication, "ORDER_DELETE"),
                hasAuthority(authentication, "ORDER_PROCESS"),
                canConfirm(authentication),
                feedbackMessage,
                stats,
                dueRows,
                readyRows,
                allRows,
                activeRange,
                rangeLabel,
                fromDate,
                toDate,
                statusParam,
                unreadCount,
                notificationViews
        );
    }

    private DateRangeResult resolveDateRange(LocalDate today, String rangeParam, String fromParam, String toParam) {
        String range = rangeParam != null ? rangeParam.trim().toLowerCase() : "all";
        return switch (range) {
            case "all" -> new DateRangeResult("all", "All orders", LocalDate.MIN, LocalDate.MAX);
            case "next_3_days", "next3days" -> new DateRangeResult("next_3_days", "Next 3 days", today, today.plusDays(2));
            case "this_week", "thisweek" -> new DateRangeResult("this_week", "This week",
                    today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)),
                    today.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)));
            case "this_month", "thismonth" -> new DateRangeResult("this_month", "This month",
                    today.with(TemporalAdjusters.firstDayOfMonth()),
                    today.with(TemporalAdjusters.lastDayOfMonth()));
            case "custom" -> {
                LocalDate f = parseDate(fromParam, today);
                LocalDate t = parseDate(toParam, f);
                if (t.isBefore(f)) {
                    t = f;
                }
                yield new DateRangeResult("custom", f.toString() + " to " + t.toString(), f, t);
            }
            default -> new DateRangeResult("today", "Today", today, today);
        };
    }

    private record DateRangeResult(String rangeKey, String label, LocalDate fromDate, LocalDate toDate) {
    }

    private record OrderFilterPreferences(String range, String from, String to, String status)
            implements Serializable {
    }

    private Long findNextOrderId(Long currentId, OrderFilterPreferences preferences) {
        String range = preferences == null ? "all" : preferences.range();
        String from = preferences == null ? null : preferences.from();
        String to = preferences == null ? null : preferences.to();
        OrderStatus status = parseStatus(preferences == null ? null : preferences.status());
        DateRangeResult dates = resolveDateRange(LocalDate.now(), range, from, to);
        List<Order> filtered = orderService.getAllOrders().stream()
                .filter(order -> status == null || order.getStatus() == status)
                .toList();
        List<Order> overdue = filtered.stream()
                .filter(order -> isOverdue(order, LocalDate.now()))
                .sorted(Comparator.comparing(Order::getDueDate))
                .toList();
        Set<Long> overdueIds = overdue.stream().map(Order::getId).collect(java.util.stream.Collectors.toSet());
        List<Order> due = filtered.stream()
                .filter(order -> !overdueIds.contains(order.getId()))
                .filter(order -> order.getStatus() != OrderStatus.READY)
                .filter(order -> "all".equals(dates.rangeKey())
                        || isDateInRange(order.getDueDate(), dates.fromDate(), dates.toDate()))
                .sorted(Comparator.comparing(Order::getDueDate, Comparator.nullsLast(Comparator.naturalOrder())))
                .toList();
        List<Order> ready = filtered.stream()
                .filter(order -> order.getStatus() == OrderStatus.READY)
                .sorted(Comparator.comparing((Order order) ->
                                order.getUpdatedAt() != null ? order.getUpdatedAt() : order.getCreatedAt(),
                        Comparator.nullsLast(Comparator.reverseOrder())))
                .toList();
        List<Order> visibleOrders = new ArrayList<>(overdue);
        visibleOrders.addAll(due);
        visibleOrders.addAll(ready);
        for (int i = 0; i < visibleOrders.size() - 1; i++) {
            if (Objects.equals(visibleOrders.get(i).getId(), currentId)) {
                return visibleOrders.get(i + 1).getId();
            }
        }
        return null;
    }

    private void validateDeposit(OrderForm form, BindingResult bindingResult) {
        if (form.price() != null && form.deposit() != null
                && form.deposit().compareTo(form.price()) > 0) {
            bindingResult.rejectValue("deposit", "deposit.exceedsPrice",
                    "Deposit cannot exceed the order price");
        }
    }

    private boolean canConfirm(Authentication authentication) {
        return hasAuthority(authentication, "ROLE_SALES")
                || hasAuthority(authentication, "ROLE_MANAGER")
                || hasAuthority(authentication, "ROLE_OWNER");
    }

    private boolean isOverdue(Order order, LocalDate today) {
        if (order.getStatus() == OrderStatus.READY
                || order.getStatus() == OrderStatus.DELIVERED
                || order.getStatus() == OrderStatus.CANCELLED) {
            return false;
        }
        LocalDate dueDate = order.getDueDate();
        return dueDate != null && dueDate.isBefore(today);
    }

    private boolean isDateInRange(LocalDate date, LocalDate from, LocalDate to) {
        if (date == null) {
            return false;
        }
        return !date.isBefore(from) && !date.isAfter(to);
    }

    private long countByStatusAndRange(List<Order> orders, OrderStatus status, LocalDate from, LocalDate to) {
        return orders.stream()
                .filter(o -> o.getStatus() == status)
                .filter(o -> isDateInRange(o.getDueDate(), from, to))
                .count();
    }

    private String buildFilterUrl(String range, LocalDate from, LocalDate to, OrderStatus status, boolean isCurrentlyActive) {
        StringBuilder sb = new StringBuilder("/orders?range=").append(range);
        if ("custom".equals(range)) {
            sb.append("&from=").append(from).append("&to=").append(to);
        }
        if (!isCurrentlyActive) {
            sb.append("&status=").append(status.name());
        }
        return sb.toString();
    }

    private OrderStatus parseStatus(String statusParam) {
        if (statusParam == null || statusParam.isBlank()) {
            return null;
        }
        try {
            return OrderStatus.valueOf(statusParam.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private LocalDate parseDate(String val, LocalDate fallback) {
        if (val == null || val.isBlank()) {
            return fallback;
        }
        try {
            return LocalDate.parse(val.trim());
        } catch (DateTimeParseException e) {
            return fallback;
        }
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
            case "status-undone" -> "Last status change undone.";
            case "balance-cleared" -> "Order balance marked as cleared.";
            default -> "";
        };
    }

    private static String formatStatus(OrderStatus status) {
        if (status == null) {
            return "Unknown";
        }
        return switch (status) {
            case PENDING -> "Pending";
            case CONFIRMED -> "Confirmed";
            case IN_PRODUCTION -> "In Production";
            case READY -> "Ready";
            case DELIVERED -> "Delivered";
            case CANCELLED -> "Cancelled";
        };
    }

    private static String resolveBadgeClass(OrderStatus status) {
        if (status == null) {
            return "badge";
        }
        return switch (status) {
            case PENDING -> "badge badge-review";
            case CONFIRMED -> "badge badge-info";
            case IN_PRODUCTION -> "badge badge-review";
            case READY, DELIVERED -> "badge badge-active";
            case CANCELLED -> "badge badge-suspended";
        };
    }
}
