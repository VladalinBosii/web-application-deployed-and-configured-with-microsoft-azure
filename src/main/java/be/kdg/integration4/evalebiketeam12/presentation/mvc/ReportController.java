package be.kdg.integration4.evalebiketeam12.presentation.mvc;



import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {
    @GetMapping("/report")
    @PreAuthorize("hasRole('ROLE_TECHNICIAN')")
    public String report() {
        return "report";
    }

    @GetMapping("/auto-report")
    public String showAutoReportPage() {
        return "auto-report";
    }

    @GetMapping("/reports-overview")
    public String reportsOverviewPage() {
        return "reports-overview";
    }

}
