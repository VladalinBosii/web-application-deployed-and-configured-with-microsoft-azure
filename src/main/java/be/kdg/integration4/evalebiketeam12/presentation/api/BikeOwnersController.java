package be.kdg.integration4.evalebiketeam12.presentation.api;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeOwnerDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.NewBikeOwnerDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateBikeOwnerDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.UpdateProfileBikeShopDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeOwnerMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeOwnerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/bikeOwners")
public class BikeOwnersController {
    private final BikeOwnerService bikeOwnerService;
    private final BikeOwnerMapper bikeOwnerMapper;
    public BikeOwnersController(BikeOwnerService bikeOwnerService, BikeOwnerMapper bikeOwnerMapper) {
        this.bikeOwnerService = bikeOwnerService;
        this.bikeOwnerMapper = bikeOwnerMapper;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ROLE_TECHNICIAN','ROLE_ADMIN','ROLE_SUPERADMIN')")
    public ResponseEntity<List<BikeOwnerDto>> getBikeOwners() {
        var bikeOwners = bikeOwnerService.getAllBikeOwnersByAuthenthication();
        if (bikeOwners.isEmpty()) {
            return ResponseEntity.noContent().build();
        } else {
           return ResponseEntity.ok(bikeOwnerMapper.toBikeOwnerDtos(bikeOwners));
        }
    }

    @PatchMapping("{id}")
    @PreAuthorize("(@profileServiceJpa.isAuthorized(#id))")
    public ResponseEntity<Void> updateBikeOwner(@PathVariable long id, @RequestBody UpdateProfileBikeShopDto updateProfileBikeShopDto){
        if(bikeOwnerService.changeBikeOwner(id,updateProfileBikeShopDto.bikeShopId(),updateProfileBikeShopDto.addBikeShop())){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok().build();
        }
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_TECHNICIAN')")
    public ResponseEntity<BikeOwnerDto> createBikeOwner(@RequestBody @Valid NewBikeOwnerDto newBikeOwnerDto) {
        var bikeOwnerOptional = bikeOwnerService.createBikeOwner(
                newBikeOwnerDto.firstName(),newBikeOwnerDto.lastName(),newBikeOwnerDto.email()
        );
        if(bikeOwnerOptional.isPresent()) {
            var newBikeOwner = bikeOwnerOptional.get();
            return new ResponseEntity<>(
                    bikeOwnerMapper.toBikeOwnerDto(newBikeOwner),
                    CREATED // 201
            );
        } else {
            return ResponseEntity.badRequest().build();
        }
    }
}
