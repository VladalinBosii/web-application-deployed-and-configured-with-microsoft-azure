package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels.BikeShopEmployeeViewModel;
import be.kdg.integration4.evalebiketeam12.service.ProfileService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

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

//    @PostMapping("/register")
//    public String registerNewUser(
//            @Valid BikeShopEmployeeViewModel bikeShopEmployeeViewModel,
//            HttpServletRequest request) throws ServletException {
//        profileService.createBikeShopEmployee(
//                bikeShopEmployeeViewModel.email(),
//        bikeShopEmployeeViewModel.firstName(),
//        bikeShopEmployeeViewModel.lastName(),
//        bikeShopEmployeeViewModel.password(),
//        bikeShopEmployeeViewModel.role(),
//        bikeShopEmployeeViewModel.bikeShopName()
//        );
//        return "redirect:/";
//    }
}
