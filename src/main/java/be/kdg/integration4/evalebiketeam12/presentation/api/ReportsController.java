package be.kdg.integration4.evalebiketeam12.presentation.api;
import be.kdg.integration4.evalebiketeam12.service.ReportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportSummaryDto;



@RestController
@RequestMapping("/api/reports")
@PreAuthorize("hasRole('ROLE_TECHNICIAN')")
public class ReportsController {

    private static final Logger logger = LoggerFactory.getLogger(ReportsController.class);
    private final ReportService reportService;


    public ReportsController(ReportService reportService) {
        this.reportService = reportService;
    }

    // Upload CSV => parse => cache
    @PostMapping(value = "/visualize", consumes = "multipart/form-data", produces = "application/json")
    public ResponseEntity<ReportDto> visualizeReport(@RequestParam("file") MultipartFile file) {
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
    @GetMapping("/current")
    public ResponseEntity<ReportSummaryDto> getCurrentReportSummary() {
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

    //  DB-based path => return complete ReportDto
    @GetMapping("/db")
    @PreAuthorize("hasRole('ROLE_SUPERADMIN') or (@reportServiceImpl.isAuthorized(#testId))")
    public ReportDto getDbReport(@RequestParam("testId") String testId) {
        return reportService.loadReportFromDatabase(testId);
    }
}
