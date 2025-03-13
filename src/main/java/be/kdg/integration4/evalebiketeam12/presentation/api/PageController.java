package be.kdg.integration4.evalebiketeam12.presentation.api;



import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/report")
    public String report() {
        return "report";
    }
}

