package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.service.TechnicianService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class TechnicianController {

    private final TechnicianService adminService;

    public TechnicianController(TechnicianService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/admin/technicians")
    public ModelAndView viewAllTechniciansForAdmin() {
        String currentEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        var mav = new ModelAndView();
        mav.setViewName("technicians");
        mav.addObject("technicians", adminService.getAllTechniciansForAdmin(currentEmail));
        return mav;
    }
}
