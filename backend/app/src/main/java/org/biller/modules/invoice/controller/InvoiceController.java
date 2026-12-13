package org.biller.modules.invoice.controller;

import org.biller.modules.invoice.dto.*;
import org.biller.modules.invoice.model.Invoice;
import org.biller.modules.invoice.model.InvoiceItem;
import org.biller.modules.invoice.repository.InvoiceRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import jakarta.validation.Valid;
import org.biller.modules.customer.repository.CustomerRepository;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

    private final InvoiceRepository invoiceRepository;
    private final CustomerRepository customerRepository;

    public InvoiceController(InvoiceRepository invoiceRepository, CustomerRepository customerRepository) {
        this.invoiceRepository = invoiceRepository;
        this.customerRepository = customerRepository;

    }

    // CALCULATE GST AND PRODUCT FINAL PRICE
    private List<InvoiceItem> calculateProducts(
            List<InvoiceItemRequest> requests
    ) {

        if (requests == null || requests.isEmpty()) {
            throw new IllegalArgumentException(
                "At least one product is required"
            );
        }

        List<InvoiceItem> products = new ArrayList<>();

        for (InvoiceItemRequest request : requests) {

            if (request.product_name() == null ||
                request.product_name().isBlank() ||
                request.subtotal() == null ||
                request.gst_rate() == null ||
                request.subtotal().compareTo(BigDecimal.ZERO) <= 0 ||
                request.gst_rate().compareTo(BigDecimal.ZERO) < 0 ||
                request.gst_rate().compareTo(new BigDecimal("100")) > 0) {

                throw new IllegalArgumentException(
                    "Invalid product details"
                );
            }

            BigDecimal tax = request.subtotal()
                .multiply(request.gst_rate())
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

            BigDecimal finalPrice = request.subtotal().add(tax);

            products.add(new InvoiceItem(
                null,
                null,
                request.product_name(),
                request.product_description(),
                request.subtotal(),
                request.gst_rate(),
                tax,
                finalPrice
            ));
        }

        return products;
    }

    // CALCULATE OVERALL BILL
    private Invoice calculateBill(
        CreateInvoiceRequest request,
        List<InvoiceItem> products,
        Long id,
        java.time.LocalDateTime createdAt
) {

    BigDecimal subtotal = BigDecimal.ZERO;
    BigDecimal taxAmount = BigDecimal.ZERO;
    BigDecimal total = BigDecimal.ZERO;

    // Calculate subtotal, GST and total of all products
    for (InvoiceItem item : products) {

        subtotal = subtotal.add(item.subtotal());

        taxAmount = taxAmount.add(item.tax_amount());

        total = total.add(item.final_price());
    }

    // Get discount from frontend
    BigDecimal discount = request.discount() == null
            ? BigDecimal.ZERO
            : request.discount();

    // Validate discount
    if (discount.compareTo(BigDecimal.ZERO) < 0 ||
        discount.compareTo(total) > 0) {

        throw new IllegalArgumentException("Invalid discount");
    }

    // Subtract discount from bill total
    total = total.subtract(discount);

    return new Invoice(
        id,
        request.invoice_id(),
        request.invoice_date(),
        request.customerId(),
        subtotal,
        taxAmount,
        discount,
        total,
        createdAt
    );
}

    // CREATE INVOICE
    @PostMapping("/")
    public ResponseEntity<InvoiceResponse> createInvoice(
            @Valid @RequestBody CreateInvoiceRequest request) {

        try {

            if (customerRepository.findById(request.customerId()).isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new InvoiceResponse(
                    "Customer not found", null, List.of()
                ));
            }

            List<InvoiceItem> products =
                calculateProducts(request.products());

            Invoice invoice =
                calculateBill(request, products, null, null);

            Invoice saved =
                invoiceRepository.create(invoice, products);

            List<InvoiceItem> savedProducts =
                invoiceRepository.findItemsByInvoiceId(saved.id());

            return ResponseEntity.status(HttpStatus.CREATED)
                .body(new InvoiceResponse(
                    "SUCCESS", saved, savedProducts
                ));

        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return ResponseEntity.badRequest()
                .body(new InvoiceResponse("FAILURE", null, List.of()));

        } catch (SQLException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new InvoiceResponse("FAILURE", null, List.of()));
        }
    }

    // GET ALL INVOICES
    @GetMapping("/")
    public ResponseEntity<ListInvoiceResponse> getAllInvoices() {

        try {
            return ResponseEntity.ok(
                new ListInvoiceResponse(
                    "SUCCESS", invoiceRepository.findAll()
                )
            );

        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ListInvoiceResponse("FAILURE", null));
        }
    }

    // GET INVOICES BY YEAR AND MONTH
    @GetMapping("/{year}/{month}")
    public ResponseEntity<ListInvoiceResponse> getInvoicesByYearAndMonth(
            @PathVariable int year,
            @PathVariable int month) {

        if (year < 1 || month < 1 || month > 12) {
            return ResponseEntity.badRequest()
                .body(new ListInvoiceResponse("FAILURE", null));
        }

        try {
            return ResponseEntity.ok(
                new ListInvoiceResponse(
                    "SUCCESS",
                    invoiceRepository.findByYearAndMonth(year, month)
                )
            );

        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ListInvoiceResponse("FAILURE", null));
        }
    }

    // GET INVOICE BY ID, INCLUDING PRODUCTS
    @GetMapping("/{id}")
    public ResponseEntity<InvoiceResponse> getInvoiceById(
            @PathVariable long id) {

        try {
            Invoice invoice = invoiceRepository.findById(id);

            if (invoice == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new InvoiceResponse("FAILURE", null, List.of()));
            }

            List<InvoiceItem> products =
                invoiceRepository.findItemsByInvoiceId(id);

            return ResponseEntity.ok(
                new InvoiceResponse("SUCCESS", invoice, products)
            );

        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new InvoiceResponse("FAILURE", null, List.of()));
        }
    }

    // UPDATE INVOICE AND ITS PRODUCTS
    @PutMapping("/{id}")
    public ResponseEntity<InvoiceResponse> updateInvoice(
            @PathVariable long id,
            @Valid @RequestBody CreateInvoiceRequest request) {

        try {

            Invoice existing = invoiceRepository.findById(id);
            
            if (existing == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new InvoiceResponse("FAILURE", null, List.of()));
            }
            
            if (customerRepository.findById(request.customerId()).isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(new InvoiceResponse(
                    "Customer not found", null, List.of()
                ));
            }
            List<InvoiceItem> products =
                calculateProducts(request.products());

            Invoice updatedInvoice = calculateBill(
                request,
                products,
                id,
                existing.created_at()
            );

            boolean updated = invoiceRepository.updateInvoice(
                id, updatedInvoice, products
            );

            if (!updated) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new InvoiceResponse("FAILURE", null, List.of()));
            }

            Invoice result = invoiceRepository.findById(id);

            List<InvoiceItem> savedProducts =
                invoiceRepository.findItemsByInvoiceId(id);

            return ResponseEntity.ok(
                new InvoiceResponse("SUCCESS", result, savedProducts)
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                .body(new InvoiceResponse("FAILURE", null, List.of()));

        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new InvoiceResponse("FAILURE", null, List.of()));
        }
    }

    // DELETE INVOICES
    @DeleteMapping("/{id}")
    public ResponseEntity<InvoiceResponse> deleteInvoice(
            @PathVariable long id) {

        try {
            boolean deleted = invoiceRepository.deleteInvoice(id);

            if (!deleted) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new InvoiceResponse("FAILURE", null, List.of()));
            }

            return ResponseEntity.ok(
                new InvoiceResponse("SUCCESS", null, List.of())
            );

        } catch (SQLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new InvoiceResponse("FAILURE", null, List.of()));
        }
    }
}