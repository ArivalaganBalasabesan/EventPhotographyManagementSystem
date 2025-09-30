package com.shutterwave.controller;

import com.shutterwave.model.Invoice;
import com.shutterwave.repository.InvoiceRepository;
import com.shutterwave.service.InvoiceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {
    private static final Logger logger = LoggerFactory.getLogger(InvoiceController.class);

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private InvoiceService invoiceService;

    @GetMapping
    public List<Invoice> getAllInvoices() {
        try {
            return invoiceRepository.findAll();
        } catch (Exception e) {
            logger.error("Failed to fetch all invoices", e);
            throw new RuntimeException("Unable to retrieve invoices", e);
        }
    }

    @PostMapping
    public ResponseEntity<Invoice> createInvoice(@RequestBody Invoice invoice) {
        try {
            if (invoice.getShootId() == null || invoice.getAmount() == null || invoice.getStatus() == null) {
                return ResponseEntity.badRequest().build();
            }
            Invoice savedInvoice = invoiceRepository.save(invoice);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedInvoice);
        } catch (Exception e) {
            logger.error("Failed to create invoice: {}", invoice, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> generateInvoicePdf(@PathVariable Long id) {
        try {
            Invoice invoice = invoiceRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Invoice not found with id: " + id));
            try (ByteArrayInputStream bis = invoiceService.generateInvoice(invoice.getShootId(), invoice.getAmount(), invoice.getStatus())) {
                if (bis == null) {
                    throw new RuntimeException("Failed to generate PDF: Invoice service returned null stream");
                }
                byte[] contents = bis.readAllBytes();
                return ResponseEntity.ok()
                        .header("Content-Disposition", "attachment; filename=invoice_" + id + ".pdf")
                        .body(contents);
            }
        } catch (IOException e) {
            logger.error("IOException while generating PDF for invoice id: {}", id, e);
            throw new RuntimeException("Failed to generate PDF: " + e.getMessage(), e);
        } catch (RuntimeException e) {
            logger.error("Error processing invoice PDF for id: {}", id, e);
            throw e; // Re-throw to be handled by global exception handler
        }
    }
}