package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.TestBench;
import be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels.TestBenchViewModel;
import be.kdg.integration4.evalebiketeam12.service.TestBenchServiceJpa;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class TestBenchController {
    TestBenchServiceJpa testBenchServiceJpa;
    public TestBenchController(TestBenchServiceJpa testBenchServiceJpa) {
        this.testBenchServiceJpa = testBenchServiceJpa;
    }
    @GetMapping("/test-benches")
    public ModelAndView testBenches() {
        var mav = new ModelAndView();
        mav.setViewName("test-benches");
        mav.addObject("testBenches",testBenchServiceJpa.getTestBenchesByAuthenticationWithBikeShop().stream()
                .map(
                        testBench -> new TestBenchViewModel(
                                testBench.getId(),
                                testBench.getVersion(),
                                testBench.getProductionDate(),
                                testBench.getBikeShop().getName()
                        )
                ).toList());
        return mav;
    }
}
