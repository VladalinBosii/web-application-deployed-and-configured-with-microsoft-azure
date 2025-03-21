package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.service.TechnicianService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class TechnicianController {
    @GetMapping("/technicians")
    public String getTechnicians() {
        return "technicians";
    }
}
