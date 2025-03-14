package be.kdg.integration4.evalebiketeam12.presentation.mvc;



import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportController {

    @GetMapping("/report")
    public String report() {
        return "report";
    }
}

