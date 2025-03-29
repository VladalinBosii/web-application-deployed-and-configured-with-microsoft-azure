package be.kdg.integration4.evalebiketeam12.presentation.mvc;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@PreAuthorize("hasAnyRole('ROLE_TECHNICIAN','ROLE_ADMIN','ROLE_SUPERADMIN')")
public class BikeOwnerController {
    @RequestMapping("/bike-owners")
    public String getBikeOwners(){
        return "bike-owners";
    }
}
