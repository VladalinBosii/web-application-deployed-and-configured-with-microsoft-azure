package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;
import be.kdg.integration4.evalebiketeam12.service.AdminService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdministratorsController {

    private final AdminService adminService;

    public AdministratorsController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/technicians")
    public ResponseEntity<List<TechnicianDTO>> getAllTechniciansForAdmin(@RequestParam String adminEmail) {
        List<TechnicianDTO> technicians = adminService.getAllTechniciansForAdmin(adminEmail);
        return ResponseEntity.ok(technicians);
    }
}
