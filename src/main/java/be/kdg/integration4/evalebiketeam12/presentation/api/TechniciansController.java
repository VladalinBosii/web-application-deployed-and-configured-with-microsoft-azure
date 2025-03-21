package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateTechnicianDto;
import be.kdg.integration4.evalebiketeam12.service.TechnicianService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/technicians")
public class TechniciansController {

    private final TechnicianService technicianService;

    public TechniciansController(TechnicianService adminService) {
        this.technicianService = adminService;
    }

    @DeleteMapping("{technicianId}")
    public ResponseEntity<Void> deleteTechnician (@PathVariable long technicianId) {
        var technician=technicianService.getTechnicianById(technicianId);
        if (technician.isEmpty()) {
            return ResponseEntity.notFound().build();
        }else{
            technicianService.deleteTechnician(technicianId);
            return ResponseEntity.noContent().build();
        }
    }

    @PatchMapping("{technicianId}")
    public ResponseEntity<Void> updateTechnician(@PathVariable long technicianId,
                                                          @RequestBody UpdateTechnicianDto updatedTechnician) {
        if(technicianService.changeTechnician(technicianId, updatedTechnician.email(), updatedTechnician.firstName(), updatedTechnician.lastName(), updatedTechnician.bikeShopId())){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }

    }

}
