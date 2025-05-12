package be.kdg.integration4.evalebiketeam12.presentation.api;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestOverviewDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TimeSeriesDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.TestMapper;
import be.kdg.integration4.evalebiketeam12.service.TestService;
import be.kdg.integration4.evalebiketeam12.service.VisualReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.List;

@RestController
@RequestMapping("/api/tests")
public class TestsController {

    private final TestService testService;
    private final VisualReportService visualReportService;
    private final TestMapper testMapper;

    public TestsController(TestService testService, VisualReportService visualReportService, TestMapper testMapper) {
        this.testService = testService;
        this.visualReportService = visualReportService;
        this.testMapper = testMapper;
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<TestOverviewDto>> getAllTests() {
        var tests = testService.getAllTests();
        if (tests.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(testMapper.toTestOverviewDtoList(tests));
    }

    @GetMapping("/{testId}")
    @PreAuthorize("hasRole('ROLE_SUPERADMIN') or (@testServiceImpl.isAuthorized(#testId))")
    public ResponseEntity<ReportDto> getReport(@PathVariable String testId) {
        System.out.println("testId: " + testId);

        return testService.getTest(testId).map(testMapper::toReportDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{testId}/visuals")
    @PreAuthorize("hasRole('ROLE_SUPERADMIN') or (@testServiceImpl.isAuthorized(#testId))")
    public  ResponseEntity<List<TimeSeriesDto>> getVisualReport(
            @PathVariable String testId,
            @RequestParam List<String> metrics,
            @RequestParam(defaultValue = "raw") String mode,
            @RequestParam(defaultValue = "1min") int interval
    ) {
        Duration duration = parseInterval(interval);
        List<TimeSeriesDto> results = visualReportService.getTimeSeriesData(testId,metrics,mode,duration);
        return ResponseEntity.ok(results);
    }

    private Duration parseInterval(int interval) {
        return switch (interval) {
            case 1 -> Duration.ofSeconds(1);
            case 10 -> Duration.ofSeconds(10);
            case 60 -> Duration.ofMinutes(1);
            case 300 -> Duration.ofMinutes(5);
            default -> throw new IllegalArgumentException("Invalid interval: " + interval);
        };
    }
}

