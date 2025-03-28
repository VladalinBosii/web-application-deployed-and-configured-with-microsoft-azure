package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class BikeOwnerController {
    @RequestMapping("/bike-owners")
    public String getBikeOwners(){
        return "bike-owners";
    }
}
