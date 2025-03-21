package be.kdg.integration4.evalebiketeam12.presentation.api;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeOwnerDto;
import be.kdg.integration4.evalebiketeam12.service.BikeOwnerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bikeOwners")
public class BikeOwnersController {

    private static final Logger logger = LoggerFactory.getLogger(BikeOwnersController.class);
    private final BikeOwnerService bikeOwnerService;

    public BikeOwnersController(BikeOwnerService bikeOwnerService) {
        this.bikeOwnerService = bikeOwnerService;
    }

    @GetMapping
    public ResponseEntity<List<BikeOwnerDto>> getAllBikeOwners() {
        var bikeOwners = bikeOwnerService.getAllBikeOwners();
        if (bikeOwners.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
           return ResponseEntity.ok(bikeOwners);
        }

    }

    @PostMapping()
    @PreAuthorize("hasRole('ROLE_TECHNICIAN')")
    public ResponseEntity<BikeOwnerDto> createBikeOwner(@RequestBody BikeOwnerDto bikeOwnerDto) {
        var bikeOwner = bikeOwnerService.createBikeOwner(, bikeOwnerDto, , );
        logger.info("created ownerId: {}",bikeOwner.id());
        return new ResponseEntity<>(bikeOwner,HttpStatus.CREATED);
    }
}
