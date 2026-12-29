package io.sol.cakelightmanagementsystem.order.controller;

import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.repository.OrderRepository;
import io.sol.cakelightmanagementsystem.order.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@Controller
public class OrderController {
    private final OrderService orderService;

    public  OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/orders")
    public String getOrders(Model model) {
        List<Order> orders = orderService.getAllOrders();
        model.addAttribute("orders", orders);
        return "orders";
    }

    public String getOrderById(long id, Model model) {

        Optional<Order> orderById = orderService.getOrderById(id);
        if (orderById.isPresent()) {
            model.addAttribute("orderById", orderById.get());
            return "orders";
        }

        model.addAttribute("error", "Order Not Found");
        return "error";
    }
}
