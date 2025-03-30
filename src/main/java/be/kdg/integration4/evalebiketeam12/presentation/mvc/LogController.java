package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@PreAuthorize(" hasRole('ROLE_SUPERADMIN')")
public class LogController {
    @GetMapping("/logs")
    public String showLogsPage() {
        return "logs";
    }
}
