package org.biller.modules.invoice.dto;

import java.util.List;

import org.biller.modules.invoice.model.Invoice;
import org.biller.modules.invoice.model.InvoiceItem;

public record InvoiceResponse(
    String status,
    Invoice details,
    List<InvoiceItem> products
) {
    public InvoiceResponse {
        if (products == null) {
            products = List.of();
        }
    }
}