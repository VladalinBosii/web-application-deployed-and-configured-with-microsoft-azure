package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.Bike;
import be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels.BikeViewModel;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class BikeController {
    private BikeService bikeService;

    @Autowired
    public BikeController(BikeService bikeService) {
        this.bikeService = bikeService;
    }

    public BikeViewModel mapToBikeViewModel(Bike bike) {
        return new BikeViewModel(
                bike.getId(),
                bike.getChassisNumber(),
                bike.getProductionDate(),
                bike.getMileage(),
                bike.getAccuCapacity(),
                bike.getBikeModel().getBrand(),
                bike.getBikeModel().getType(),
                bike.getBikeModel().getBikeSize(),
                bike.getBikeModel().getGearType(),
                bike.getBikeModel().getEngineType(),
                bike.getBikeModel().getPowertrain(),
                bike.getBikeModel().getMaxSupport(),
                bike.getBikeModel().getEnginePowerMax(),
                bike.getBikeModel().getEnginePowerNominal(),
                bike.getBikeModel().getEngineTorque(),
                bike.getOwner().getFirstName(),
                bike.getOwner().getLastName(),
                bike.getOwner().getEmail()
        );
    }

//    @GetMapping("/bike")
//    public ModelAndView oneBike(@RequestParam("id") long id) {
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        System.out.println(authentication.getPrincipal());
//        var mav = new ModelAndView();
//        mav.setViewName("bike");
//        mav.addObject("bike",bikeService.getBikeWithBikeModelAndOwner(id).
//                map(this::mapToBikeViewModel).orElseThrow());
//        return mav;
//    }

    @GetMapping("/bikes")
    public ModelAndView allBikes() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        var mav = new ModelAndView();
        mav.setViewName("bikes");
        mav.addObject("bike",bikeService.getBikesByAuthenthicationWithModelAndOwner(authentication)
                .stream().map(this::mapToBikeViewModel).toList());
        return mav;
    }

    @GetMapping("/bike")
    @PreAuthorize("hasRole('ROLE_SUPERADMIN') or " +
            "(@bikeServiceJpa.isOwner(authentication, #id) and hasRole('ROLE_BIKEOWNER'))")
    public ModelAndView oneBike(@RequestParam("id") long id) {
        var mav = new ModelAndView();
        mav.setViewName("bike");
        mav.addObject("bike",bikeService.getBikeWithBikeModelAndOwner(id).
                map(this::mapToBikeViewModel).orElseThrow());
        return mav;
    }

}
