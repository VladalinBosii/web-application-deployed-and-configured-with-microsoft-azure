package be.kdg.integration4.evalebiketeam12.presentation.api;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.ReportDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestOverviewDto;
import be.kdg.integration4.evalebiketeam12.service.TestService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tests")
public class TestsController {

    private final TestService testService;

    public TestsController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/all")
    public List<TestOverviewDto> getAllTests() {
        return null;
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_SUPERADMIN') or (@testServiceImpl.isAuthorized(#testId))")
    public ReportDto getReport(@RequestParam("testId") String testId) {
        return null;
    }
}

