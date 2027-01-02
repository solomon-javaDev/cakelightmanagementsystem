package io.sol.cakelightmanagementsystem.order.controller;

import io.sol.cakelightmanagementsystem.notification.service.NotificationService;
import io.sol.cakelightmanagementsystem.order.domain.Order;
import io.sol.cakelightmanagementsystem.order.domain.OrderStatus;
import io.sol.cakelightmanagementsystem.order.service.OrderService;
import io.sol.cakelightmanagementsystem.order.web.OrderDashboardViewModel;
import io.sol.cakelightmanagementsystem.order.web.OrderRowView;
import io.sol.cakelightmanagementsystem.security.config.RoleAwareAuthenticationSuccessHandler;
import io.sol.cakelightmanagementsystem.security.config.SecurityConfig;
import io.sol.cakelightmanagementsystem.security.repository.UserRepository;
import io.sol.cakelightmanagementsystem.security.service.CustomUserDetailsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(OrderController.class)
@Import({SecurityConfig.class, RoleAwareAuthenticationSuccessHandler.class})
class OrderControllerWebTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @MockitoBean
    private NotificationService notificationService;

    @MockitoBean
    private UserRepository userRepository;

    @MockitoBean
    private CustomUserDetailsService userDetailsService;

    @Test
    void shouldPersistOrderFiltersAcrossRequestsInTheSameSession() throws Exception {
        given(orderService.getAllOrders()).willReturn(List.of());
        MockHttpSession session = new MockHttpSession();

        mockMvc.perform(get("/orders")
                        .param("range", "this_month")
                        .param("status", "CONFIRMED")
                        .session(session)
                        .with(user("manager").authorities(() -> "ORDER_VIEW_ALL")))
                .andExpect(status().isOk())
                .andExpect(view().name("veriport/orders"));

        MvcResult restoredRequest = mockMvc.perform(get("/orders")
                        .session(session)
                        .with(user("manager").authorities(() -> "ORDER_VIEW_ALL")))
                .andExpect(status().isOk())
                .andExpect(view().name("veriport/orders"))
                .andReturn();

        OrderDashboardViewModel dashboard =
                (OrderDashboardViewModel) restoredRequest.getModelAndView().getModel().get("model");
        assertEquals("this_month", dashboard.activeRange());
        assertEquals("CONFIRMED", dashboard.activeStatus());
    }

    @Test
    void shouldDefaultToAllOrdersAndAllowAllToClearSavedFilters() throws Exception {
        given(orderService.getAllOrders()).willReturn(List.of());
        MockHttpSession session = new MockHttpSession();

        MvcResult defaultRequest = mockMvc.perform(get("/orders")
                        .session(session)
                        .with(user("manager").authorities(() -> "ORDER_VIEW_ALL")))
                .andExpect(status().isOk())
                .andReturn();
        OrderDashboardViewModel initial =
                (OrderDashboardViewModel) defaultRequest.getModelAndView().getModel().get("model");
        assertEquals("all", initial.activeRange());

        mockMvc.perform(get("/orders")
                        .param("range", "this_month")
                        .param("status", "CONFIRMED")
                        .session(session)
                        .with(user("manager").authorities(() -> "ORDER_VIEW_ALL")))
                .andExpect(status().isOk());

        MvcResult allRequest = mockMvc.perform(get("/orders")
                        .param("range", "all")
                        .session(session)
                        .with(user("manager").authorities(() -> "ORDER_VIEW_ALL")))
                .andExpect(status().isOk())
                .andReturn();
        OrderDashboardViewModel all =
                (OrderDashboardViewModel) allRequest.getModelAndView().getModel().get("model");
        assertEquals("all", all.activeRange());
        assertNull(all.activeStatus());
    }

    @Test
    void shouldServeOrderDetailsWithFormattedUgxPrice() throws Exception {
        Order order = Order.builder()
                .id(91L)
                .customerName("Amina K.")
                .contactPhone("+256700000000")
                .orderDate(LocalDate.of(2026, 12, 30))
                .status(OrderStatus.CONFIRMED)
                .price(new BigDecimal("125000"))
                .build();
        given(orderService.getOrderById(91L)).willReturn(Optional.of(order));
        given(orderService.getAllOrders()).willReturn(List.of(order));

        MvcResult result = mockMvc.perform(get("/orders/91")
                        .with(user("manager").authorities(() -> "ORDER_VIEW_ALL")))
                .andExpect(status().isOk())
                .andExpect(view().name("veriport/order-details"))
                .andReturn();

        OrderRowView details = (OrderRowView) result.getModelAndView().getModel().get("order");
        assertEquals("UGX 125,000", details.priceFormatted());
    }

    @Test
    void shouldRejectInitialConfirmationFromStaffWithoutAnAllowedRole() throws Exception {
        mockMvc.perform(post("/orders/91/status")
                        .param("status", "CONFIRMED")
                        .with(csrf())
                        .with(user("baker").authorities(
                                () -> "ORDER_PROCESS",
                                () -> "ROLE_BAKER")))
                .andExpect(status().isForbidden());
    }

    @Test
    void shouldAllowAQualifiedManagerToConfirmAnOrder() throws Exception {
        mockMvc.perform(post("/orders/91/status")
                        .param("status", "CONFIRMED")
                        .with(csrf())
                        .with(user("manager").authorities(
                                () -> "ORDER_PROCESS",
                                () -> "ROLE_MANAGER")))
                .andExpect(status().is3xxRedirection());

        verify(orderService).updateOrderStatus(91L, OrderStatus.CONFIRMED);
    }
}
