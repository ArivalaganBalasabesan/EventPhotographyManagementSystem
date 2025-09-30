package com.shutterwave.service;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Service
public class InvoiceService {
    public ByteArrayInputStream generateInvoice(Long shootId, java.math.BigDecimal amount, String status) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(out);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);
        try {
            document.add(new Paragraph("ShutterWave Invoice"));
            document.add(new Paragraph("Invoice Details:"));
            document.add(new Paragraph("Shoot ID: " + shootId));
            document.add(new Paragraph("Amount: $" + amount.setScale(2, java.math.RoundingMode.HALF_UP)));
            document.add(new Paragraph("Status: " + status));
            document.add(new Paragraph("Generated on: " + new java.util.Date().toString()));
        } catch (Exception e) {
            // Log the error (assuming a logger is configured, e.g., SLF4J)
            return null; // Return null to indicate failure (improve with custom exception in production)
        } finally {
            document.close();
            try {
                out.close();
            } catch (Exception e) {
                // Ignore or log quietly
            }
        }
        return out.size() > 0 ? new ByteArrayInputStream(out.toByteArray()) : null;
    }
}