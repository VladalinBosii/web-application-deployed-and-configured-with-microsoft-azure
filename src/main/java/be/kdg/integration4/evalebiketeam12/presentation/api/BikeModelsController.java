package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeModelDto;
import be.kdg.integration4.evalebiketeam12.service.BikeModelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/bikeModel")
public class BikeModelsController {

    private final BikeModelService bikeModelService;

    public BikeModelsController(BikeModelService bikeModelService) {
        this.bikeModelService = bikeModelService;
    }

    @GetMapping
    public ResponseEntity<List<BikeModelDto>> getAllBikeModels() {
        var bikeModels = bikeModelService.getAllBikeModels();
        if (bikeModels.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(bikeModels);
        }
    }
}
