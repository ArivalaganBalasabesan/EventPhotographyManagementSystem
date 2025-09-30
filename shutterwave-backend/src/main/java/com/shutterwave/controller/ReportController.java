package com.shutterwave.controller;

import com.shutterwave.model.Report;
import com.shutterwave.repository.ReportRepository;
import com.shutterwave.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    @Autowired
    private ReportRepository reportRepository;

    @Autowired
    private ReportService reportService;

    @GetMapping
    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    @PostMapping
    public Report createReport(@RequestBody Report report) {
        return reportRepository.save(report);
    }

    @GetMapping("/{id}/export")
    public ResponseEntity<byte[]> exportReport(@PathVariable Long id) {
        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report not found"));
        ByteArrayInputStream bis = reportService.generateReport(report.getEventId(), report.getRevenue());
        byte[] contents = bis.readAllBytes();
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=report_" + id + ".pdf")
                .body(contents);
    }
}