package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

//    @GetMapping("register")
//    public String registerNewUser(
//            @Valid NewUserViewModel userViewModel,
//            HttpServletRequest request) throws ServletException {
//        userService.createNewUser(
//                userViewModel.getUsername(),
//                userViewModel.getPassword1());
//        request.login(
//                userViewModel.getUsername(),
//                userViewModel.getPassword1());
//        return "redirect:/";
//    }

}
