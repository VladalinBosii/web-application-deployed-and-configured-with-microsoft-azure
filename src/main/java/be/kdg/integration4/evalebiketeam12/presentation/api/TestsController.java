package be.kdg.integration4.evalebiketeam12.presentation.api;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestOverviewDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.TestMapper;
import be.kdg.integration4.evalebiketeam12.service.TestService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tests")
public class TestsController {

    private final TestService testService;
    private final TestMapper testMapper;

    public TestsController(TestService testService, TestMapper testMapper) {
        this.testService = testService;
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
}

