package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels.ProfileViewModel;
import be.kdg.integration4.evalebiketeam12.service.ProfileService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class AuthController {
    private final ProfileService profileService;
    private final List<Class<? extends Profile>> roleOptions;
    @Autowired
    public AuthController(ProfileService profileService, List<Class<? extends Profile>> roleOptions) {
        this.profileService = profileService;
        this.roleOptions = roleOptions;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("employee",new ProfileViewModel());
        model.addAttribute("roles",roleOptions.stream() .map(r -> r.getSimpleName().replaceAll("(?<=[a-z])(?=[A-Z])", " ")).toList());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("driver") ProfileViewModel profileViewModel){
        profileService.addProfile(
                profileViewModel.getEmail(),
                profileViewModel.getFirstName(),
                profileViewModel.getLastName(),
                profileViewModel.getPassword(),
                profileViewModel.getRole().replaceAll(" ", "")
        );
        return "redirect:/";
    }


}
