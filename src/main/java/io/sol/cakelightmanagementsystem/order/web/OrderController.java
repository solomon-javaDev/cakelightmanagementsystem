package io.sol.cakelightmanagementsystem.order.web;

import io.sol.cakelightmanagementsystem.OxbowModel;
import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/oxbow/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @GetMapping({"", "/", ".html"})
    public String listOrders(Model model, Authentication authentication) {
        String customerEmail = authentication != null ? authentication.getName() : "customer@cakelight.com";
        List<Order> orders = orderService.getAllOrders();

        List<OxbowModel.Order> orderItems = new ArrayList<>();
        for (Order o : orders) {
            String placedDate = o.getOrderDate() != null ? o.getOrderDate().format(DATE_FORMATTER) : "";
            String statusNote = o.getDeliveryDate() != null ? "Delivery: " + o.getDeliveryDate().format(DATE_FORMATTER) : "";
            
            OxbowModel.Totals totals = new OxbowModel.Totals("UGX -", "Delivery", "UGX 0", "VAT", "UGX 0", "UGX -", "UGX");
            orderItems.add(new OxbowModel.Order(
                    "#" + o.getId(),
                    "/oxbow/order.html",
                    placedDate,
                    "1 item",
                    o.getStatus().name(),
                    getStatusClass(o.getStatus().name()),
                    statusNote,
                    "",
                    List.of(),
                    List.of(),
                    totals,
                    "",
                    "",
                    new OxbowModel.Address(o.getCustomerName(), o.getContactPhone(), "", "Kyengera"),
                    "Standard Delivery",
                    ""
            ));
        }

        OxbowModel oxbowModel = OxbowModel.from(OxbowModel.sample())
                .brand("Cakelight Bakery")
                .legalName("Cakelight Bakery Kyengera")
                .address("Kyengera Masanda zone, opposite Mugwanya Summit College")
                .customerEmail(customerEmail)
                .orders(orderItems)
                .build();

        model.addAttribute("model", oxbowModel);
        return "oxbow/orders";
    }

    private String getStatusClass(String status) {
        if ("DELIVERED".equalsIgnoreCase(status) || "COMPLETED".equalsIgnoreCase(status)) {
            return "status-delivered";
        } else if ("IN_PRODUCTION".equalsIgnoreCase(status) || "CONFIRMED".equalsIgnoreCase(status)) {
            return "status-dispatched";
        } else if ("CANCELLED".equalsIgnoreCase(status)) {
            return "status-cancelled";
        }
        return "status-processing";
    }
}
