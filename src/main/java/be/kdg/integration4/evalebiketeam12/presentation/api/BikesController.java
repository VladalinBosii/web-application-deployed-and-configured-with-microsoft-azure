package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.NewBikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bikes")
public class BikesController {
    private final BikeService bikeService;
    private final BikeMapper bikeMapper;

    public BikesController(BikeService bikeService, BikeMapper bikeMapper) {
        this.bikeService = bikeService;
        this.bikeMapper = bikeMapper;
    }

    @GetMapping
    public ResponseEntity<List<BikeDto>> getAllBikes() {
        var bikes = bikeService.getBikesByAuthenthicationWithModelAndOwner();
        if (bikes.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204
        } else {
            return ResponseEntity.ok(bikeMapper.toBikeDtoList(bikes));
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_TECHNICIAN')")
    public ResponseEntity<NewBikeDto> createBike(@RequestBody NewBikeDto newBikeDto) {
        var newBike = bikeService.createBike(newBikeDto);
        return new ResponseEntity<>(newBike, HttpStatus.CREATED);
    }
}
