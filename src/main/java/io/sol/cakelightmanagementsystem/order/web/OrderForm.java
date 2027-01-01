package io.sol.cakelightmanagementsystem.order.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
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

        String cakeDetails,

        @DecimalMin(value = "0", message = "Price cannot be negative")
        BigDecimal price,

        BigDecimal deposit
) {
    public OrderForm(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate) {
        this(customerName, contactPhone, orderDate, deliveryDate, "", null, null);
    }

    public OrderForm(String customerName, String contactPhone, LocalDate orderDate, LocalDate deliveryDate,
                     String cakeDetails) {
        this(customerName, contactPhone, orderDate, deliveryDate, cakeDetails, null, null);
    }
}
