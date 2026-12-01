package org.biller.modules.invoice.repository;

import java.sql.SQLException;
import java.util.List;

import org.biller.modules.invoice.model.Invoice;
import org.biller.modules.invoice.model.InvoiceItem;

public interface InvoiceRepository {

    Invoice create(
        Invoice invoice,
        List<InvoiceItem> products
    ) throws SQLException;

    List<Invoice> findAll()
        throws SQLException;

    List<Invoice> findByYearAndMonth(
        int year,
        int month
    ) throws SQLException;

    Invoice findById(long id)
        throws SQLException;

    List<InvoiceItem> findItemsByInvoiceId(
        long invoiceId
    ) throws SQLException;

    boolean updateInvoice(
        long id,
        Invoice invoice,
        List<InvoiceItem> products
    ) throws SQLException;

    boolean deleteInvoice(long id)
        throws SQLException;
}