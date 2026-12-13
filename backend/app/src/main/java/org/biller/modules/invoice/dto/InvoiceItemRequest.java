
package org.biller.modules.invoice.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record InvoiceItemRequest(

    @NotBlank(message = "Product name is required")
    @Size(max = 150, message = "Product name cannot exceed 150 characters")
    String product_name,

    @Size(max = 150, message = "Product description cannot exceed 150 characters")
    String product_description,

    @NotNull(message = "Subtotal is required")
    @PositiveOrZero(message = "Subtotal cannot be negative")
    BigDecimal subtotal,

    @NotNull(message = "GST rate is required")
    @DecimalMin(value = "0.0", message = "GST rate cannot be negative")
    @DecimalMax(value = "100.0", message = "GST rate cannot exceed 100")
    BigDecimal gst_rate

) {}
