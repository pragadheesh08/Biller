package org.biller.modules.invoice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record CreateInvoiceRequest(
    String invoice_id,
    LocalDateTime invoice_date,
    Long customerId,
    BigDecimal discount,
    List<InvoiceItemRequest> products
) {}