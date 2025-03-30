package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@PreAuthorize(" hasAnyRole('ROLE_SUPERADMIN', 'ROLE_ADMIN')")
public class ErrorsPageController {

    @GetMapping("/errors")
    public String showErrorsPage() {
        return "errors";
    }
}
