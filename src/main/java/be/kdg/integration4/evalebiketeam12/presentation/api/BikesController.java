package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.NewBikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateBikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/bikes")
public class BikesController {
    private final BikeService bikeService;
    private final BikeMapper bikeMapper;

    @Autowired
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

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_SUPERADMIN') or (@bikeServiceJpa.isAuthorized(#id))")
    public ResponseEntity<BikeDto> getBikeById(@PathVariable long id) {
        return bikeService.getBikeWithBikeModelAndOwner(id)
                .map(bikeMapper::toBikeDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_TECHNICIAN')")
    public ResponseEntity<BikeDto> createBike(@RequestBody @Valid NewBikeDto newBikeDto) {
        var newBikeOptional = bikeService.addBike(newBikeDto.chassisNumber(), newBikeDto.productionDate(),
                newBikeDto.mileage(), newBikeDto.accuCapacity(), newBikeDto.modelId(), newBikeDto.ownerId());
        if (newBikeOptional.isPresent()) {
            var newBike = newBikeOptional.get();
            return new ResponseEntity<>(
                    bikeMapper.toBikeDto(newBike),
                    CREATED // 201
            );
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<BikeDto>> searchBikesByBrandAndType(
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String type) {
        var filteredBikes = bikeService.getBikesByBrandAndType(brand, type);
        if (filteredBikes.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(bikeMapper.toBikeDtoList(filteredBikes));
        }
    }

    @PatchMapping("{bikeId}")
    @PreAuthorize("hasRole('ROLE_TECHNICIAN')")
    public ResponseEntity<Void> updateBike(@PathVariable long bikeId, @RequestBody @Valid UpdateBikeDto updateBikeDto) {
        if (bikeService.updateBike(bikeId, updateBikeDto.chassisNumber(), updateBikeDto.productionDate(), updateBikeDto.mileage(), updateBikeDto.accuCapacity(), updateBikeDto.modelId(), updateBikeDto.ownerId())) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
