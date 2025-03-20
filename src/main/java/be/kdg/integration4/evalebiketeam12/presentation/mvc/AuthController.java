package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.domain.Profiles.Profile;
import be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels.BikeShopEmployeeViewModel;
import be.kdg.integration4.evalebiketeam12.service.ProfileService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collection;
import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@Controller
public class AuthController {
    private final ProfileService profileService;
    private final List<Class<? extends Profile>> requestableRoles;
    @Autowired
    public AuthController(ProfileService profileService, List<Class<? extends Profile>> requestableRoles) {
        this.profileService = profileService;
        this.requestableRoles = requestableRoles;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("employee",new BikeShopEmployeeViewModel());
        model.addAttribute("roles",requestableRoles.stream().map(Class::getSimpleName).toList());
        return "register";
    }

    @PostMapping("/register")
    public String registerBikeShopEmployee(@Valid @ModelAttribute("driver") BikeShopEmployeeViewModel bikeShopEmployeeViewModel){
        profileService.addBikeShopEmployee(
                bikeShopEmployeeViewModel.getEmail(),
                bikeShopEmployeeViewModel.getFirstName(),
                bikeShopEmployeeViewModel.getLastName(),
                bikeShopEmployeeViewModel.getPassword(),
                bikeShopEmployeeViewModel.getRole(),
                bikeShopEmployeeViewModel.getBikeShopId()
        );
        return "redirect:/";
    }
}
