package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.TechnicianDTO;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateTechnicianDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.TechnicianMapper;
import be.kdg.integration4.evalebiketeam12.service.TechnicianService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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
    @PreAuthorize("hasAnyRole('ROLE_SUPERADMIN', 'ROLE_ADMIN') ")
    public ResponseEntity<List<TechnicianDTO>> getTechnicians() {
        var technicians = technicianService.getTechniciansbyAuthenticationWithBikeShop();
        if (technicians.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(technicianMapper.toTechnicianDTOList(technicians));
        }
    }

    @PatchMapping("{technicianId}")
    @PreAuthorize("hasRole('ROLE_SUPERADMIN')")
    public ResponseEntity<Void> updateTechnician(@PathVariable long technicianId,
                                                          @RequestBody @Valid UpdateTechnicianDto updatedTechnician) {
        if(technicianService.changeTechnician(technicianId, updatedTechnician.email(), updatedTechnician.firstName(), updatedTechnician.lastName(), updatedTechnician.bikeShopId())){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('ROLE_SUPERADMIN')")
    public ResponseEntity<List<TechnicianDTO>> searchTechniciansByBikeShopName(@RequestParam String value) {
        var filteredTechnicians = technicianService.searchTechniciansByBikeShopName(value);
        if (filteredTechnicians.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(technicianMapper.toTechnicianDTOList(filteredTechnicians));
        }
    }
}
