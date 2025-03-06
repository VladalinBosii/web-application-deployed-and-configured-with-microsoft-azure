package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Technician;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;
import be.kdg.integration4.evalebiketeam12.service.AdminService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.List;

@Controller
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/technicians")
    public String viewAllTechniciansForAdmin(Model model, Principal principal) {
        List<TechnicianDTO> technicians = adminService.getAllTechniciansForAdmin(principal.getName());
        model.addAttribute("technicians", technicians);
        return "technicians";
    }
}
