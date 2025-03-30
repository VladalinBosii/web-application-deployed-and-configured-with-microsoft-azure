package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller

public class TestController {
    @GetMapping("/safety-check")
    @PreAuthorize("hasRole('ROLE_TECHNICIAN') and (@bikeServiceJpa.isAuthorized(#bikeId))")
    public ModelAndView technicianDashboard(@RequestParam("bikeId") long bikeId) {
        var mav = new ModelAndView();
        mav.setViewName("safety-check");
        return mav;
    }
    @GetMapping("/test-run")
    @PreAuthorize("hasRole('ROLE_TECHNICIAN') and (@bikeServiceJpa.isAuthorized(#bikeId))")
    public ModelAndView testRun(@RequestParam("bikeId") long bikeId) {
        var mav = new ModelAndView();
        mav.setViewName("test-portal");
        return mav;
    }
}
