package org.biller.modules.invoice.model;

import java.math.BigDecimal;

public record InvoiceItem(
    Long id,
    Long invoice_id,
    String product_name,
    String product_description,
    BigDecimal subtotal,
    BigDecimal gst_rate,
    BigDecimal tax_amount,
    BigDecimal final_price
) {}