package be.kdg.integration4.evalebiketeam12.presentation.mvc;



import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {
    @GetMapping("/csv-report")
    @PreAuthorize("hasRole('ROLE_TECHNICIAN')")
    public String showCsvReport() {
        return "csv-report";
    }

    @GetMapping("/report")
    public String showReport() {
        return "report";
    }

    @GetMapping("/reports")
    public String showReports() {
        return "reports";
    }

    @GetMapping("/visual-report")
    public String showVisualReport() {return "visual-report";}

    @GetMapping("/compare-reports")
    public String compareReports() {return "compare-reports";}

}
