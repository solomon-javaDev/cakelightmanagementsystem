package io.sol.cakelightmanagementsystem.order.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record OrderForm(
        @NotBlank(message = "Customer name is required")
        String customerName,

        @NotBlank(message = "Contact phone number is required")
        String contactPhone,

        @NotNull(message = "Order date is required")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate orderDate,

        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate deliveryDate,

        String cakeDetails
) {
    public OrderForm(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate) {
        this(customerName, contactPhone, orderDate, deliveryDate, "");
    }
}
