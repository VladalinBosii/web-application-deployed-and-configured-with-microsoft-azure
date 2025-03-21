package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/create")
public class CreateFormController {

    @GetMapping("/bikeOwner")
    public ModelAndView bikeOwnerCreateForm() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("create-customer-form");
        return modelAndView;
    }
    @GetMapping("/bike")
    public ModelAndView bikeCreateForm() {
        ModelAndView mav = new ModelAndView();
        mav.setViewName("create-bike-form");
        return mav;
    }
}
