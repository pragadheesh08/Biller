package org.biller.modules.invoice.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Invoice(
    Long id,
    String invoice_id,
    LocalDateTime invoice_date,
    Long customer_id,
    BigDecimal subtotal,
    BigDecimal tax_amount,
    BigDecimal discount,
    BigDecimal total,
    LocalDateTime created_at
) {}
