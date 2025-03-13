package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller


public class TestController {

    @GetMapping("/technician/safety-check")
    public ModelAndView technicianDashboard() {
        var mav = new ModelAndView();
        mav.setViewName("safety-check");
        return mav;
    }


}
