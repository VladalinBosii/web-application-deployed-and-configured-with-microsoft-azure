package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeShopDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeShopMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeShopService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/bike-shops")
public class BikeShopsController {
    private final BikeShopService bikeShopService;
    private final BikeShopMapper bikeShopMapper;
    public BikeShopsController(BikeShopService bikeShopService, BikeShopMapper bikeShopMapper) {
        this.bikeShopService = bikeShopService;
        this.bikeShopMapper = bikeShopMapper;
    }

    @GetMapping
    public ResponseEntity<List<BikeShopDto>> findAll() {
        var bikeShops = bikeShopService.getAllBikeShops();
        if(bikeShops.isEmpty()) {
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(bikeShopMapper.toBikeShopDtoList(bikeShops));
        }

    }
}
