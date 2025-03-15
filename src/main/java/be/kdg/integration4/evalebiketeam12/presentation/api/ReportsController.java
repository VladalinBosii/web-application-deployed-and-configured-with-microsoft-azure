package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportSummaryDto;
import be.kdg.integration4.evalebiketeam12.service.ReportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/reports")
public class ReportsController {
    private static final Logger logger = LoggerFactory.getLogger(ReportsController.class);

    private final ReportService reportService;

    public ReportsController(ReportService reportService) {
        this.reportService = reportService;
    }


    @PostMapping(consumes = "multipart/form-data", produces = "application/json")
    public ResponseEntity<ReportDto> createReport(@RequestParam("file") MultipartFile file) {
        try {
            reportService.parseAndCacheReport(file);
            ReportDto report = reportService.getCachedReport();
            if (report == null) {
                logger.warn("Failed to parse report from uploaded file.");
                return ResponseEntity.badRequest().build();
            }
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .header("Location", "/api/reports/current")
                    .body(report);
        } catch (Exception ex) {
            logger.error("Error parsing or caching report:", ex);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }


    @GetMapping(value = "/current", produces = "application/json")
    public ResponseEntity<ReportSummaryDto> getCurrentReportSummary() {
        ReportSummaryDto summary;
        try {
            summary = reportService.generateSummaryReport();
        } catch (IllegalStateException ex) {
            logger.warn("No cached report available:", ex);
            return ResponseEntity.notFound().build();
        }
        // If generateSummaryReport returned null for some reason
        if (summary == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(summary);
    }
}



