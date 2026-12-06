
package org.biller.modules.purchase.repository;

import java.sql.SQLException;
import java.util.List;

import org.biller.modules.purchase.model.Purchase;

public interface PurchaseRepository {

    Purchase create(Purchase purchase)
        throws SQLException;

    List<Purchase> findAll()
        throws SQLException;

    Purchase findById(long id)
        throws SQLException;

    List<Purchase> findByYearMonth(int year, int month)
            throws SQLException;

    boolean updatePurchase(long id, Purchase purchase)
            throws SQLException;

    boolean deletePurchase(long id)
        throws SQLException;
}
