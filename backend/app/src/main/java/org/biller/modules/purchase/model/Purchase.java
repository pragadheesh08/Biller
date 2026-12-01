
package org.biller.modules.purchase.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Purchase(
    Long id,
    String purchase_id,
    LocalDateTime purchase_date,
    String supplier_name,
    String supplier_gstin,
    BigDecimal subtotal,
    BigDecimal gst_rate,
    BigDecimal tax_amount,
    BigDecimal discount,
    BigDecimal total,
    LocalDateTime created_at
) {}
