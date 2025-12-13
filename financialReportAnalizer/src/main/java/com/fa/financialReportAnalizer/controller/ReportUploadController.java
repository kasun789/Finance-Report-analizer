package com.fa.financialReportAnalizer.controller;

import com.fa.financialReportAnalizer.dto.FinanceData;
import com.fa.financialReportAnalizer.dto.UpdateMarketPriceRequest;
import com.fa.financialReportAnalizer.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/report")
@CrossOrigin(origins = "http://localhost:5173")
public class ReportUploadController {
    private final ReportService reportService;

    /**
     * Constructor
     *
     * @param reportService
     */
    public ReportUploadController(ReportService reportService) {
        this.reportService = reportService;
    }

    /**
     * REST API for uploading document
     *
     * @param file the multipart file
     */
    @PostMapping("/upload")
    public ResponseEntity<?> uploadReport(@RequestBody MultipartFile file) throws IOException, IllegalAccessException {
        Map<String, String> response = new HashMap<>();

        try {
            reportService.uploadReport(file);
            response.put("success", "File successfully uploaded");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("failed", "File upload unsuccessful --> " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/{code}")
    public ResponseEntity<?> getReport(@PathVariable("code") String code) {
        List<FinanceData> financeDataList = new ArrayList<>();
        try {
            financeDataList = reportService.getReportByCode(code);
            return ResponseEntity.ok(financeDataList);
        } catch (Exception e) {
            Map<String, String> response = new HashMap<>();
            response.put("failed", "Failed to fetch reports --> " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @PutMapping("/update/market-price/{code}")
    public ResponseEntity<?> updateMarketPrice(@PathVariable("code") String code,
                                               @RequestBody UpdateMarketPriceRequest request) {
        Map<String, String> response = new HashMap<>();

        try {
            reportService.updateMarketPrice(code, request);
            response.put("success", "File successfully uploaded");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("failed", "File upload unsuccessful --> " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
