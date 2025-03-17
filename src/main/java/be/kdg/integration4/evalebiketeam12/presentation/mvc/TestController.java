package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller

@RequestMapping("/technician")

public class TestController {

    @GetMapping("/safety-check")
    public ModelAndView technicianSafetyCheck() {
        var mav = new ModelAndView();
        mav.setViewName("safety-check");
        return mav;
    }
    @GetMapping("/test-run")
    public ModelAndView testRun() {
        var mav = new ModelAndView();
        mav.setViewName("test-portal");
        return mav;
    }

    }
