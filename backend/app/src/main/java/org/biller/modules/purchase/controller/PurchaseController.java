
package org.biller.modules.purchase.controller;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.biller.modules.purchase.dto.CreatePurchaseRequest;
import org.biller.modules.purchase.dto.PurchaseResponse;
import org.biller.modules.purchase.dto.ListPurchaseResponse;
import org.biller.modules.purchase.model.Purchase;
import org.biller.modules.purchase.repository.PurchaseRepository;

@RestController
@RequestMapping("/api/purchase")
public class PurchaseController {

    private final PurchaseRepository purchaseRepository;

    public PurchaseController(PurchaseRepository purchaseRepository) {
        this.purchaseRepository = purchaseRepository;
    }

    // Calculate GST and final purchase amount
    private Purchase calculatePurchase(CreatePurchaseRequest request) {

        if (request == null ||
            request.purchase_id() == null ||
            request.purchase_id().isBlank() ||
            request.purchase_date() == null ||
            request.supplier_name() == null ||
            request.supplier_name().isBlank() ||
            request.supplier_gstin() == null ||
            request.supplier_gstin().isBlank() ||
            request.subtotal() == null ||
            request.gst_rate() == null) {

            throw new IllegalArgumentException(
                "Purchase details are required"
            );
        }

        BigDecimal subtotal = request.subtotal();
        BigDecimal gstRate = request.gst_rate();

        BigDecimal discount = request.discount() == null
                ? BigDecimal.ZERO
                : request.discount();

        if (subtotal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "Subtotal must be greater than zero"
            );
        }

        if (gstRate.compareTo(BigDecimal.ZERO) < 0 ||
            gstRate.compareTo(new BigDecimal("100")) > 0) {

            throw new IllegalArgumentException(
                "GST rate must be between 0 and 100"
            );
        }

        if (discount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Discount cannot be negative"
            );
        }

        // Calculate tax amount
        BigDecimal taxAmount = subtotal
                .multiply(gstRate)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

        // Calculate total amount
        BigDecimal total = subtotal
                .add(taxAmount)
                .subtract(discount)
                .setScale(2, RoundingMode.HALF_UP);

        if (total.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Discount cannot exceed subtotal plus tax"
            );
        }

        // Create Purchase object
        return new Purchase(
            null,
            request.purchase_id(),
            request.purchase_date(),
            request.supplier_name(),
            request.supplier_gstin(),
            subtotal,
            gstRate,
            taxAmount,
            discount,
            total,
            null
        );
    }

    // CREATE PURCHASE
    @PostMapping
    public ResponseEntity<?> createPurchase(
            @RequestBody CreatePurchaseRequest request) {

        try {
            Purchase purchase = calculatePurchase(request);

            Purchase saved = purchaseRepository.create(purchase);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(new PurchaseResponse("SUCCESS", saved));

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .badRequest()
                    .body(Map.of(
                        "status", "FAILED",
                        "message", e.getMessage()
                    ));

        } catch (SQLException e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                        "status", "FAILED",
                        "message", "Database error while creating purchase"
                    ));
        }
    }

    // GET ALL PURCHASES
    @GetMapping
    public ResponseEntity<?> getAllPurchases() {

        try {
            List<Purchase> purchases = purchaseRepository.findAll();

            return ResponseEntity.ok(
                new ListPurchaseResponse("SUCCESS", purchases)
            );

        } catch (SQLException e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                        "status", "FAILED",
                        "message", "Unable to retrieve purchases"
                    ));
        }
    }

    // GET PURCHASE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getPurchaseById(@PathVariable long id) {

        try {
            Purchase purchase = purchaseRepository.findById(id);

            if (purchase == null) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                            "status", "FAILED",
                            "message", "Purchase not found"
                        ));
            }

            return ResponseEntity.ok(
                new PurchaseResponse("SUCCESS", purchase)
            );

        } catch (SQLException e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                        "status", "FAILED",
                        "message", "Unable to retrieve purchase"
                    ));
        }
    }

    // GET PURCHASES BY YEAR AND MONTH
    @GetMapping("/month/{year}/{month}")
    public ResponseEntity<?> getPurchasesByYearMonth(
            @PathVariable int year,
            @PathVariable int month) {

        if (month < 1 || month > 12) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of(
                        "status", "FAILED",
                        "message", "Month must be between 1 and 12"
                    ));
        }

        try {
            List<Purchase> purchases =
                    purchaseRepository.findByYearMonth(year, month);

            return ResponseEntity.ok(
                new ListPurchaseResponse("SUCCESS", purchases)
            );

        } catch (SQLException e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                        "status", "FAILED",
                        "message", "Unable to retrieve purchases"
                    ));
        }
    }

    // UPDATE PURCHASE
    @PutMapping("/{id}")
    public ResponseEntity<?> updatePurchase(
            @PathVariable long id,
            @RequestBody CreatePurchaseRequest request) {

        try {
            Purchase existing = purchaseRepository.findById(id);

            if (existing == null) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                            "status", "FAILED",
                            "message", "Purchase not found"
                        ));
            }

            Purchase updatedPurchase = calculatePurchase(request);

            boolean updated = purchaseRepository.updatePurchase(
                    id, updatedPurchase
            );

            if (!updated) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                            "status", "FAILED",
                            "message", "Purchase not found"
                        ));
            }

            Purchase saved = purchaseRepository.findById(id);

            return ResponseEntity.ok(
                new PurchaseResponse("SUCCESS", saved)
            );

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .badRequest()
                    .body(Map.of(
                        "status", "FAILED",
                        "message", e.getMessage()
                    ));

        } catch (SQLException e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                        "status", "FAILED",
                        "message", "Unable to update purchase"
                    ));
        }
    }

    // DELETE PURCHASE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePurchase(@PathVariable long id) {

        try {
            boolean deleted = purchaseRepository.deletePurchase(id);

            if (!deleted) {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(Map.of(
                            "status", "FAILED",
                            "message", "Purchase not found"
                        ));
            }

            return ResponseEntity.ok(
                Map.of(
                    "status", "SUCCESS",
                    "message", "Purchase deleted successfully"
                )
            );

        } catch (SQLException e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                        "status", "FAILED",
                        "message", "Unable to delete purchase"
                    ));
        }
    }
}
