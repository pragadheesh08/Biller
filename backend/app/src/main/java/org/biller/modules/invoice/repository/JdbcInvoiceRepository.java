package org.biller.modules.invoice.repository;

import org.biller.modules.invoice.model.Invoice;
import org.biller.modules.invoice.model.InvoiceItem;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class JdbcInvoiceRepository implements InvoiceRepository {

    private final DataSource dataSource;

    public JdbcInvoiceRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // CREATE INVOICE AND ITS PRODUCTS
    @Override
    public Invoice create(
            Invoice invoice,
            List<InvoiceItem> products
    ) throws SQLException {

        try (Connection con = dataSource.getConnection()) {

            con.setAutoCommit(false);

            try {
                String sql = """
                    INSERT INTO invoices
                    (invoice_id, invoice_date, customer_id,
                     subtotal, tax_amount, discount, total)
                    VALUES (?, ?, ?, ?, ?, ?, ?)
                    RETURNING *
                    """;

                Invoice savedInvoice;

                try (PreparedStatement ps =
                        con.prepareStatement(sql)) {

                    ps.setString(1, invoice.invoice_id());
                    ps.setTimestamp(2,
                        Timestamp.valueOf(invoice.invoice_date()));
                    ps.setLong(3, invoice.customer_id());
                    ps.setBigDecimal(4, invoice.subtotal());
                    ps.setBigDecimal(5, invoice.tax_amount());
                    ps.setBigDecimal(6, invoice.discount());
                    ps.setBigDecimal(7, invoice.total());

                    try (ResultSet rs = ps.executeQuery()) {
                        rs.next();
                        savedInvoice = mapInvoice(rs);
                    }
                }

                insertProducts(con, savedInvoice.id(), products);

                con.commit();
                return savedInvoice;

            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // INSERT ALL PRODUCTS
    private void insertProducts(
            Connection con,
            long invoiceId,
            List<InvoiceItem> products
    ) throws SQLException {

        String sql = """
            INSERT INTO invoice_items
            (invoice_id, product_name, product_description, subtotal,
             gst_rate, tax_amount, final_price)
            VALUES (?, ?, ?, ?, ?,?, ?)
            """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            for (InvoiceItem item : products) {

                ps.setLong(1, invoiceId);
                ps.setString(2, item.product_name());
                ps.setString(3, item.product_description());
                ps.setBigDecimal(4, item.subtotal());
                ps.setBigDecimal(5, item.gst_rate());
                ps.setBigDecimal(6, item.tax_amount());
                ps.setBigDecimal(7, item.final_price());

                ps.addBatch();
            }

            ps.executeBatch();
        }
    }

    // GET ALL INVOICES
    @Override
    public List<Invoice> findAll() throws SQLException {

        List<Invoice> invoices = new ArrayList<>();

        String sql = "SELECT * FROM invoices ORDER BY id";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                invoices.add(mapInvoice(rs));
            }
        }

        return invoices;
    }

    // GET INVOICES BY YEAR AND MONTH
    @Override
    public List<Invoice> findByYearAndMonth(
            int year,
            int month
    ) throws SQLException {

        List<Invoice> invoices = new ArrayList<>();

        String sql = """
            SELECT * FROM invoices
            WHERE invoice_date >= ?
            AND invoice_date < ?
            ORDER BY invoice_date
            """;

        Timestamp start = Timestamp.valueOf(
            java.time.LocalDate.of(year, month, 1).atStartOfDay()
        );

        Timestamp end = Timestamp.valueOf(
            java.time.LocalDate.of(year, month, 1)
                .plusMonths(1).atStartOfDay()
        );

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setTimestamp(1, start);
            ps.setTimestamp(2, end);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    invoices.add(mapInvoice(rs));
                }
            }
        }

        return invoices;
    }

    // GET INVOICE BY ID
    @Override
    public Invoice findById(long id) throws SQLException {

        String sql = "SELECT * FROM invoices WHERE id = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapInvoice(rs);
                }
            }
        }

        return null;
    }

    // GET PRODUCTS BELONGING TO A INVOICE
    @Override
    public List<InvoiceItem> findItemsByInvoiceId(
            long invoiceId
    ) throws SQLException {

        List<InvoiceItem> products = new ArrayList<>();

        String sql = """
            SELECT * FROM invoice_items
            WHERE invoice_id = ?
            ORDER BY id
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, invoiceId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    products.add(new InvoiceItem(
                        rs.getLong("id"),
                        rs.getLong("invoice_id"),
                        rs.getString("product_name"),
                        rs.getString("product_description"),
                        rs.getBigDecimal("subtotal"),
                        rs.getBigDecimal("gst_rate"),
                        rs.getBigDecimal("tax_amount"),
                        rs.getBigDecimal("final_price")
                    ));
                }
            }
        }

        return products;
    }

    // UPDATE INVOICE AND REPLACE ITS PRODUCTS
    @Override
    public boolean updateInvoice(
            long id,
            Invoice invoice,
            List<InvoiceItem> products
    ) throws SQLException {

        try (Connection con = dataSource.getConnection()) {

            con.setAutoCommit(false);

            try {
                String sql = """
                    UPDATE invoices
                    SET invoice_id = ?,
                        invoice_date = ?,
                        customer_id = ?,
                        subtotal = ?,
                        tax_amount = ?,
                        discount = ?,
                        total = ?
                    WHERE id = ?
                    """;

                int rows;

                try (PreparedStatement ps =
                        con.prepareStatement(sql)) {

                    ps.setString(1, invoice.invoice_id());
                    ps.setTimestamp(2,
                        Timestamp.valueOf(invoice.invoice_date()));
                    
                    ps.setLong(3, invoice.customer_id());
                    ps.setBigDecimal(4, invoice.subtotal());
                    ps.setBigDecimal(5, invoice.tax_amount());
                    ps.setBigDecimal(6, invoice.discount());
                    ps.setBigDecimal(7, invoice.total());
                    ps.setLong(8, id);

                    rows = ps.executeUpdate();
                }

                if (rows == 0) {
                    con.rollback();
                    return false;
                }

                try (PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM invoice_items WHERE invoice_id = ?")) {
                    ps.setLong(1, id);
                    ps.executeUpdate();
                }

                insertProducts(con, id, products);

                con.commit();
                return true;

            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // DELETE INVOICE
    @Override
    public boolean deleteInvoice(long id) throws SQLException {

        String sql = "DELETE FROM invoices WHERE id = ?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // MAP DATABASE ROW TO INVOICE MODEL
    private Invoice mapInvoice(ResultSet rs) throws SQLException {

        Timestamp invoiceDate = rs.getTimestamp("invoice_date");
        Timestamp createdAt = rs.getTimestamp("created_at");

        return new Invoice(
            rs.getLong("id"),
            rs.getString("invoice_id"),
            invoiceDate == null ? null : invoiceDate.toLocalDateTime(),
            rs.getLong("customer_id"),
            rs.getBigDecimal("subtotal"),
            rs.getBigDecimal("tax_amount"),
            rs.getBigDecimal("discount"),
            rs.getBigDecimal("total"),
            createdAt == null ? null : createdAt.toLocalDateTime()
        );
    }
}