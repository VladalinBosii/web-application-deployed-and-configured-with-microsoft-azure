package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.service.TechnicianService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@PreAuthorize("hasAnyRole('ROLE_SUPERADMIN', 'ROLE_ADMIN') ")
public class TechnicianController {
    @GetMapping("/technicians")
    public String getTechnicians() {
        return "technicians";
    }
}
