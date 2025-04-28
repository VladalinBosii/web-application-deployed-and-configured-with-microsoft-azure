package be.kdg.integration4.evalebiketeam12.presentation.api;
import be.kdg.integration4.evalebiketeam12.service.ReportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportDto;


@RestController
@RequestMapping("/api/reports")
@PreAuthorize("hasRole('ROLE_TECHNICIAN')")
public class ReportsController {
    private final ReportService reportService;

    public ReportsController(ReportService reportService) {
        this.reportService = reportService;
    }

    //  DB-based path => return complete ReportDto
    @GetMapping
    @PreAuthorize("hasRole('ROLE_SUPERADMIN') or (@reportServiceImpl.isAuthorized(#testId))")
    public ReportDto getReport(@RequestParam("testId") String testId) {
        return reportService.loadReportFromDatabase(testId);
    }
}
