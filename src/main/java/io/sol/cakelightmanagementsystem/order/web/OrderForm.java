package io.sol.cakelightmanagementsystem.order.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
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

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.00", inclusive = false, message = "Price must be greater than zero")
        BigDecimal price,

        @DecimalMin(value = "0.00", message = "Deposit cannot be negative")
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
