
package org.biller.modules.purchase.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreatePurchaseRequest(
    String purchase_id,
    LocalDateTime purchase_date,
    String supplier_name,
    String supplier_gstin,
    BigDecimal subtotal,
    BigDecimal gst_rate,
    BigDecimal discount
) {}
