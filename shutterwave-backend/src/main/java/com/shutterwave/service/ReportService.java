package com.shutterwave.service;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Service
public class ReportService {
    public ByteArrayInputStream generateReport(Long eventId, double revenue) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(out);
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);
        try {
            document.add(new Paragraph("ShutterWave Financial Report"));
            document.add(new Paragraph("Event ID: " + eventId));
            document.add(new Paragraph("Revenue: $" + revenue));
            document.add(new Paragraph("Generated on: " + new java.util.Date().toString()));
        } catch (Exception e) {
            // Log the error (assuming a logger is configured, e.g., SLF4J)
            // Logger.getLogger(ReportService.class).error("Failed to generate report", e);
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