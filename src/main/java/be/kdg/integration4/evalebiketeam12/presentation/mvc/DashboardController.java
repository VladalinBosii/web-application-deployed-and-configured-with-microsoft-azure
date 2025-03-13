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
/*
    @GetMapping("/superadmin")
    public String superAdminDashboard() {
        return "Welcome, SuperAdmin!";
    }

    @GetMapping("/technician")
    public String technicianDashboard() {
        return "Welcome, Technician!";
    }

    @GetMapping("/bikeowner")
    public String bikeOwnerDashboard() {
        return "Welcome, Bike Owner!";
    }*/
}
