package be.kdg.integration4.evalebiketeam12.presentation.api;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TestOverviewDto;
import be.kdg.integration4.evalebiketeam12.service.TestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/test-overview")
public class TestOverviewController {

    private final TestService testService;

    public TestOverviewController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping
    public List<TestOverviewDto> getAllTests() {
        return testService.getAllTests();
    }
}

