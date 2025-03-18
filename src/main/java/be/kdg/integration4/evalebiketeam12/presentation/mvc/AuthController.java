package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {
    private ProfileService profileService;
    @Autowired
    public AuthController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

//    @PostMapping("/register")
//    public String registerNewUser(
//            @Valid BikeShopEmployeeViewModel bikeShopEmployeeViewModel,
//            HttpServletRequest request) throws ServletException {
//        profileService.addBikeShopEmployee(
//                bikeShopEmployeeViewModel.email(),
//        bikeShopEmployeeViewModel.firstName(),
//        bikeShopEmployeeViewModel.lastName(),
//        bikeShopEmployeeViewModel.password(),
//        bikeShopEmployeeViewModel.role(),
//        bikeShopEmployeeViewModel.bikeShopId()
//        );
//        return "redirect:/";
//    }
}
