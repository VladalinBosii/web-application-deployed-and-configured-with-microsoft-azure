package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateTechnicianDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.TechnicianMapper;
import be.kdg.integration4.evalebiketeam12.service.TechnicianService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/technicians")
public class TechniciansController {

    private final TechnicianService technicianService;
    private final TechnicianMapper technicianMapper;

    public TechniciansController(TechnicianService adminService, TechnicianMapper technicianMapper) {
        this.technicianService = adminService;
        this.technicianMapper = technicianMapper;
    }

    @GetMapping
    public ResponseEntity<List<TechnicianDTO>> getTechnicians() {
        var technicians = technicianService.getTechniciansbyAuthenticationWithBikeShop();
        if (technicians.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(technicianMapper.toTechnicianDTOList(technicians));
        }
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
