
package org.biller.modules.purchase.dto;

import java.util.List;
import org.biller.modules.purchase.model.Purchase;

public record ListPurchaseResponse(
    String status,
    List<Purchase> purchases
) {}
