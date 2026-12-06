package org.biller.modules.invoice.dto;

import java.math.BigDecimal;

public record InvoiceItemRequest(
    String product_name,
    String product_description,
    BigDecimal subtotal,
    BigDecimal gst_rate
) {}