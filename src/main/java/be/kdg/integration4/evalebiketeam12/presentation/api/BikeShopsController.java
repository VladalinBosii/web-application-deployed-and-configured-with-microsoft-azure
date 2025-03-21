package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeShopDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.BikeShopListDto;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeShopListMapper;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeShopMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeShopService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/bike-shops")
public class BikeShopsController {
    private final BikeShopService bikeShopService;
    private final BikeShopListMapper bikeShopListMapper;
    private final BikeShopMapper bikeShopMapper;
    public BikeShopsController(BikeShopService bikeShopService, BikeShopListMapper bikeShopListMapper, BikeShopMapper bikeShopMapper) {
        this.bikeShopService = bikeShopService;
        this.bikeShopListMapper = bikeShopListMapper;
        this.bikeShopMapper = bikeShopMapper;
    }

    @GetMapping("/list")
    public ResponseEntity<List<BikeShopListDto>> findAll() {
        var bikeShops = bikeShopService.getAllBikeShops();
        if(bikeShops.isEmpty()) {
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(bikeShopListMapper.toBikeShopDtoList(bikeShops));
        }

    }

    @GetMapping
    public ResponseEntity<List<BikeShopDto>> findAllShops() {
        var bikeShops = bikeShopService.getAllBikeShops();
        if(bikeShops.isEmpty()) {
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(bikeShopMapper.toBikeShopDtoList(bikeShops));
        }
    }

    @GetMapping("{/id}")
    public ResponseEntity<BikeShopDto> showDetailsBikeShop(@PathVariable int id) {
        /*
        var boardGameOptional = boardGameService
                .getBoardGame(boardGameId);

        if (boardGameOptional.isEmpty()) {
            return ResponseEntity.notFound().build(); // 404
        } else {
            return ResponseEntity.ok(
                    boardGameMapper.toBoardGameDto(
                            boardGameOptional.orElseThrow()));
        }
         */
    }
}
