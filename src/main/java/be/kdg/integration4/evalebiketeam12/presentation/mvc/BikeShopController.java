package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels.BikeShopViewModel;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import be.kdg.integration4.evalebiketeam12.service.BikeShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class BikeShopController {

    private final BikeShopService bikeService;
    @Autowired
    public BikeShopController(BikeShopService bikeService) {
        this.bikeService = bikeService;
    }

    @GetMapping("/bike-shops")
    public String showBikeShops() {
        return "bikeshops";
    }
}
