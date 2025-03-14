package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/bikes")
public class BikesController {
    private BikeService bikeService;
    private BikeMapper bikeMapper;

    @Autowired
    public BikesController(BikeService bikeService, BikeMapper bikeMapper) {
        this.bikeService = bikeService;
        this.bikeMapper = bikeMapper;
    }

    @GetMapping
    public ResponseEntity<List<BikeDto>> getAllBikes() {
        var bikes = bikeService.getBikesByAuthenthicationWithModelAndOwner(SecurityContextHolder.getContext().getAuthentication());
        if (bikes.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204
        } else {
            return ResponseEntity.ok(bikeMapper.toBikeDtoList(bikes));
        }
    }
}
