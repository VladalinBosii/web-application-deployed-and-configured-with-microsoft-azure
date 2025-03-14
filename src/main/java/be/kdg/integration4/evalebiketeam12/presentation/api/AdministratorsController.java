package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateTechnicianDto;
import be.kdg.integration4.evalebiketeam12.service.TechnicianService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdministratorsController {

    private final TechnicianService technicianService;

    public AdministratorsController(TechnicianService adminService) {
        this.technicianService = adminService;
    }

    @DeleteMapping("/delete-technician/{technicianId}")
    public ResponseEntity<Void> deleteTechnician (@PathVariable long technicianId) {
        technicianService.deleteTechnicians(technicianId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/update-technician/{technicianId}")
    public ResponseEntity<UpdateTechnicianDto> updateTechnician(@PathVariable long technicianId,
                                                          @RequestBody UpdateTechnicianDto updatedTechnician) {

        UpdateTechnicianDto updateTechnicianDto = technicianService.updateTechnician(technicianId, updatedTechnician);
        return ResponseEntity.ok(updateTechnicianDto);
    }

}
