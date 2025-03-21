package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels.TechnicianViewModel;
import be.kdg.integration4.evalebiketeam12.service.TechnicianService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class TechnicianController {

    private final TechnicianService technicianService;

    public TechnicianController(TechnicianService adminService) {
        this.technicianService = adminService;
    }

    @GetMapping("/technicians")
    public ModelAndView viewAllTechniciansForAdminByBikeShop() {
        var mav = new ModelAndView();
        mav.setViewName("technicians");
        mav.addObject("technicians", technicianService.getTechniciansbyAuthenticationWithBikeShop().stream()
                .map(technician -> new TechnicianViewModel(
                        technician.getId(),
                        technician.getEmail(),
                        technician.getFirstName(),
                        technician.getLastName(),
                        technician.getBikeShop().getName()
                )).toList());
        return mav;
    }
}
