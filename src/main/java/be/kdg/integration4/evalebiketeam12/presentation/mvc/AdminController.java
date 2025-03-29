package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.service.AdminService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@PreAuthorize(" hasRole('ROLE_SUPERADMIN')")
public class AdminController {
    @GetMapping("/admins")
    public String admins() {
        return "admins";
    }
}
