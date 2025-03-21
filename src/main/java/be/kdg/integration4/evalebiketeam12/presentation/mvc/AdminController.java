package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels.AdminViewModel;
import be.kdg.integration4.evalebiketeam12.service.AdminService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class AdminController {
    private final AdminService adminService;
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/admins")
    public ModelAndView admins() {
        var mav = new ModelAndView();
        mav.setViewName("admins");
        mav.addObject("admins",adminService.getAllAdminsWithBikeShop().stream().map(
                admin -> new AdminViewModel(
                        admin.getId(),
                        admin.getEmail(),
                        admin.getFirstName(),
                        admin.getLastName(),
                        admin.getBikeShop().getName()
                )
        ).toList());
        return mav;
    }
}
