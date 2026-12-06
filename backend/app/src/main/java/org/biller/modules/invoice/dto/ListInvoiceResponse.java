package org.biller.modules.invoice.dto;

import java.util.List;

import org.biller.modules.invoice.model.Invoice;

public record ListInvoiceResponse(
    String status,
    List<Invoice> invoice
) {
    public ListInvoiceResponse {
        if (invoice == null) {
            invoice = List.of();
        }
    }
}