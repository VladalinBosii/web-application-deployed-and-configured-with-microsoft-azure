package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeModelDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeOwnerDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.NewBikeModelDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.NewBikeOwnerDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeModelMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeModelService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/bike-model")
public class BikeModelsController {

    private final BikeModelService bikeModelService;
    private final BikeModelMapper bikeModelMapper;
    public BikeModelsController(BikeModelService bikeModelService, BikeModelMapper bikeModelMapper) {
        this.bikeModelService = bikeModelService;
        this.bikeModelMapper = bikeModelMapper;
    }

    @GetMapping
    public ResponseEntity<List<BikeModelDto>> getAllBikeModels() {
        var bikeModels = bikeModelService.getAllBikeModels();
        if (bikeModels.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok(bikeModelMapper.toBikeModelDtoList(bikeModels));
        }
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_TECHNICIAN')")
    public ResponseEntity<BikeModelDto> createBikeModel (@RequestBody @Valid NewBikeModelDto newBikeModelDto) {
        var bikeModelOptional = bikeModelService.addBikeModel(
                newBikeModelDto.brand(), newBikeModelDto.type(), newBikeModelDto.bikeSize()
                , newBikeModelDto.gearType(), newBikeModelDto.engineType(), newBikeModelDto.powertrain(),
                newBikeModelDto.maxSupport(), newBikeModelDto.enginePowerMax(), newBikeModelDto.enginePowerNominal(),
                newBikeModelDto.engineTorque()
        );
        if (bikeModelOptional.isPresent()) {
            var newBikeModel=bikeModelOptional.get();
            return new ResponseEntity<>(
                    bikeModelMapper.toBikeModelDto(newBikeModel),
                    CREATED
                    );
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/filters")
    public ResponseEntity<Map<String, List<String>>> getAvailableFilters() {
        Map<String, List<String>> filters = bikeModelService.getAvailableBrandsAndTypes();
        return ResponseEntity.ok(filters);
    }
}