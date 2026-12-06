
package org.biller.modules.purchase.dto;

import org.biller.modules.purchase.model.Purchase;

public record PurchaseResponse(
    String status,
    Purchase details
) {}
