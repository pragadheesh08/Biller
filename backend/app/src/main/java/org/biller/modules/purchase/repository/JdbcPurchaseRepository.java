
package org.biller.modules.purchase.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.biller.modules.purchase.model.Purchase;
import org.springframework.stereotype.Repository;

@Repository 
public class JdbcPurchaseRepository implements PurchaseRepository {

    private final DataSource dataSource;

    public JdbcPurchaseRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // Convert ResultSet into Purchase object
    private Purchase mapRow(ResultSet rs) throws SQLException {

        Timestamp purchaseDate = rs.getTimestamp("purchase_date");
        Timestamp createdAt = rs.getTimestamp("created_at");

        return new Purchase(
            rs.getLong("id"),
            rs.getString("purchase_id"),
            purchaseDate == null ? null : purchaseDate.toLocalDateTime(),
            rs.getString("supplier_name"),
            rs.getString("supplier_gstin"),
            rs.getBigDecimal("subtotal"),
            rs.getBigDecimal("gst_rate"),
            rs.getBigDecimal("tax_amount"),
            rs.getBigDecimal("discount"),
            rs.getBigDecimal("total"),
            createdAt == null ? null : createdAt.toLocalDateTime()
        );
    }

    // Insert a new purchase
    @Override
    public Purchase create(Purchase purchase) throws SQLException {

        String sql = """
            INSERT INTO purchases
            (purchase_id, purchase_date, supplier_name, supplier_gstin,
             subtotal, gst_rate, tax_amount, discount, total)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            RETURNING *
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, purchase.purchase_id());

            if (purchase.purchase_date() == null) {
                ps.setNull(2, Types.TIMESTAMP);
            } else {
                ps.setTimestamp(2,
                    Timestamp.valueOf(purchase.purchase_date()));
            }

            ps.setString(3, purchase.supplier_name());
            ps.setString(4, purchase.supplier_gstin());
            ps.setBigDecimal(5, purchase.subtotal());
            ps.setBigDecimal(6, purchase.gst_rate());
            ps.setBigDecimal(7, purchase.tax_amount());
            ps.setBigDecimal(8, purchase.discount());
            ps.setBigDecimal(9, purchase.total());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }

        throw new SQLException("Failed to create purchase");
    }

    // Retrieve all purchases
    @Override
    public List<Purchase> findAll() throws SQLException {

        String sql = """
            SELECT * FROM purchases
            ORDER BY id DESC
            """;

        List<Purchase> purchases = new ArrayList<>();

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                purchases.add(mapRow(rs));
            }
        }

        return purchases;
    }

    // Retrieve purchase using database ID
    @Override
    public Purchase findById(long id) throws SQLException {

        String sql = """
            SELECT * FROM purchases
            WHERE id = ?
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }

        return null;
    }

    // Retrieve purchases for a particular year and month
    @Override
    public List<Purchase> findByYearMonth(int year, int month)
            throws SQLException {

        LocalDateTime start =
            LocalDateTime.of(year, month, 1, 0, 0);

        LocalDateTime end = start.plusMonths(1);

        String sql = """
            SELECT * FROM purchases
            WHERE purchase_date >= ?
              AND purchase_date < ?
            ORDER BY purchase_date DESC
            """;

        List<Purchase> purchases = new ArrayList<>();

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setTimestamp(1, Timestamp.valueOf(start));
            ps.setTimestamp(2, Timestamp.valueOf(end));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    purchases.add(mapRow(rs));
                }
            }
        }

        return purchases;
    }

    // Update purchase using database ID
    @Override
    public boolean updatePurchase(long id, Purchase purchase)
            throws SQLException {

        String sql = """
            UPDATE purchases
            SET purchase_id = ?,
                purchase_date = ?,
                supplier_name = ?,
                supplier_gstin = ?,
                subtotal = ?,
                gst_rate = ?,
                tax_amount = ?,
                discount = ?,
                total = ?
            WHERE id = ?
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, purchase.purchase_id());

            if (purchase.purchase_date() == null) {
                ps.setNull(2, Types.TIMESTAMP);
            } else {
                ps.setTimestamp(2,
                    Timestamp.valueOf(purchase.purchase_date()));
            }

            ps.setString(3, purchase.supplier_name());
            ps.setString(4, purchase.supplier_gstin());
            ps.setBigDecimal(5, purchase.subtotal());
            ps.setBigDecimal(6, purchase.gst_rate());
            ps.setBigDecimal(7, purchase.tax_amount());
            ps.setBigDecimal(8, purchase.discount());
            ps.setBigDecimal(9, purchase.total());
            ps.setLong(10, id);

            return ps.executeUpdate() > 0;
        }
    }

    // Delete purchase using database ID
    @Override
    public boolean deletePurchase(long id) throws SQLException {

        String sql = """
            DELETE FROM purchases
            WHERE id = ?
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}
