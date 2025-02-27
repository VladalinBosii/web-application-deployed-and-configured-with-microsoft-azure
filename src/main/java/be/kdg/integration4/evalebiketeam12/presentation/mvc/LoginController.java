package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.web.bind.annotation.GetMapping;

public class LoginController {
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
}
