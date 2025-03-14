package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class DashboardController {
    @GetMapping("/admin")
    public ModelAndView adminDashboard() {
        var mav = new ModelAndView();
        mav.setViewName("admin_dashboard");
        return mav;
    }

    @GetMapping("/superadmin")
    public ModelAndView superAdminDashboard() {
        var mav = new ModelAndView();
        mav.setViewName("superadmin_dashboard");
        return mav;
    }

    @GetMapping("/technician")
    public ModelAndView technicianDashboard() {
        var mav = new ModelAndView();
        mav.setViewName("technician-dashboard");
        return mav;
    }

    @GetMapping("/bikeowner")
    public ModelAndView bikeownerDashboard() {
        var mav = new ModelAndView();
        mav.setViewName("superadmin_dashboard");
        return mav;
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
}
