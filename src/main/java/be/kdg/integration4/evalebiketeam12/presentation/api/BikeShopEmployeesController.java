package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeShopEmployeeDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeShopEmployeeMapper;
import be.kdg.integration4.evalebiketeam12.service.ProfileService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/bike-shop-employee")
public class BikeShopEmployeesController {
    ProfileService profileService;
    BikeShopEmployeeMapper bikeShopEmployeeMapper;
    public BikeShopEmployeesController(ProfileService profileService, BikeShopEmployeeMapper bikeShopEmployeeMapper) {
        this.profileService = profileService;
        this.bikeShopEmployeeMapper = bikeShopEmployeeMapper;
    }
    @PostMapping
    public ResponseEntity<BikeShopEmployeeDto> createBikeShopEmployee(@RequestBody @Valid BikeShopEmployeeDto bikeShopEmployeeDto){
        var createdBikeShopEmployeeOptional = profileService.addBikeShopEmployee(
                bikeShopEmployeeDto.email(),
                bikeShopEmployeeDto.firstName(),
                bikeShopEmployeeDto.lastName(),
                bikeShopEmployeeDto.password(),
                bikeShopEmployeeDto.role(),
                bikeShopEmployeeDto.bikeShopId()
        );
        if (createdBikeShopEmployeeOptional.isPresent()) {
            var createdBikeShopEmployee = createdBikeShopEmployeeOptional.get();
            return new ResponseEntity<>(
                    bikeShopEmployeeMapper.toBikeShopEmployeeDto(createdBikeShopEmployee),
                    CREATED
            );
        } else {
            return ResponseEntity.badRequest().build();
        }
    }
}
