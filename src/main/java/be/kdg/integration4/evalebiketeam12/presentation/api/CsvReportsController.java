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
@RequestMapping("/api/csv-reports")
public class CsvReportsController {
    private static final Logger logger = LoggerFactory.getLogger(CsvReportsController.class);
    private final ReportService reportService;

    public CsvReportsController(ReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping(consumes = "multipart/form-data", produces = "application/json")
    public ResponseEntity<ReportDto> visualizeCsvReport(@RequestParam("file") MultipartFile file) {
        try {
            reportService.parseAndCacheReport(file);
            ReportDto report = reportService.getCachedReport();
            if (report == null) {
                logger.warn("Failed to parse report from uploaded file.");
                return ResponseEntity.badRequest().build();
            }
            return ResponseEntity.ok(report);
        } catch (Exception ex) {
            logger.error("Error parsing or caching report:", ex);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // Summaries for the manual CSV path
    @GetMapping
    public ResponseEntity<ReportSummaryDto> getCurrentCsvReportSummary() {
        try {
            ReportSummaryDto summary = reportService.generateSummaryReport();
            if (summary == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(summary);
        } catch (IllegalStateException ex) {
            logger.warn("No cached report available:", ex);
            return ResponseEntity.notFound().build();
        }
    }
}
