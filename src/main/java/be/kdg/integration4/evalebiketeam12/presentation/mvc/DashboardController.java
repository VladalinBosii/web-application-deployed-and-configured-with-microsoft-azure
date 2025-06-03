package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.security.Principal;
import java.util.Optional;

@Controller
public class DashboardController {

    @Autowired
    private final ProfileService profileService;

    public DashboardController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
        String email = principal.getName();
        Optional<Profile> profileOpt = profileService.getProfileByEmail(email);
        if (profileOpt.isPresent()) {
            model.addAttribute("isDashboard", true);
            model.addAttribute("profileId", profileOpt.get().getId());
        } else {
            // Handle not found (optional)
            model.addAttribute("profileId", -1);
        }
        return "dashboard";
    }

}
