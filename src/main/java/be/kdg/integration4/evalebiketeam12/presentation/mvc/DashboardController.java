package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class DashboardController {
    @GetMapping("/admin")
    public String adminDashboard() {
        return "admin_dashboard";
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
