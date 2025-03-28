package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BikeShopController {
    @GetMapping("/bike-shops")
    public String showBikeShops() {
        return "bike-shops";
    }
}
