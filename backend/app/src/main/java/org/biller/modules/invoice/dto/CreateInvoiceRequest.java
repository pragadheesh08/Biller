
package org.biller.modules.invoice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateInvoiceRequest(

    @NotBlank(message = "Invoice ID is required")
    @Size(max = 50, message = "Invoice ID cannot exceed 50 characters")
    String invoice_id,

    @NotNull(message = "Invoice date is required")
    LocalDateTime invoice_date,

    @NotNull(message = "Customer ID is required")
    @NotNull(message = "Customer ID is required")
    Long customerId,

    @NotNull(message = "Discount is required")
    @DecimalMin(value = "0.0", message = "Discount cannot be negative")
    BigDecimal discount,

    @NotNull(message = "At least one product is required")
    @Size(min = 1, message = "Invoice must contain at least one product")
    List<@Valid InvoiceItemRequest> products

) {}
