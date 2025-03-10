package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels.BikeViewModel;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class BikeController {
    private BikeService bikeService;

    @Autowired
    public BikeController(BikeService bikeService) {
        this.bikeService = bikeService;
    }

    @GetMapping("superadmin/bikes")
    public ModelAndView allBikes() {
        var mav = new ModelAndView();
        mav.setViewName("bikes");
        mav.addObject("bike",bikeService.getAllBikes()
        .stream().map(bike -> new BikeViewModel(

                )).toList());
        return mav;
    }
}
