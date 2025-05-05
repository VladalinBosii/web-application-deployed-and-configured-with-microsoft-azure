package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeCondition;
import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.enums.VisualCondition;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeConditionDto;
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
  //  @GetMapping("/inspection")
  //  @PreAuthorize("hasRole('ROLE_TECHNICIAN') and (@bikeServiceJpa.isAuthorized(#bikeId))")
  //  public ModelAndView inspection(@RequestParam("bikeId") long bikeId) {
  //      var mav = new ModelAndView();
  //      mav.setViewName("visual-inspection");
  //      mav.addObject("visualConditions", VisualCondition.values());
  //      mav.addObject("bikeCondition", new BikeCondition());
  //      return mav;
  //  }

}
