package be.kdg.integration4.evalebiketeam12.presentation.api;

import be.kdg.integration4.evalebiketeam12.domain.Bikemanagement.BikeShop;
import be.kdg.integration4.evalebiketeam12.presentation.api.dto.*;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeShopListMapper;
import be.kdg.integration4.evalebiketeam12.presentation.api.mapper.BikeShopMapper;
import be.kdg.integration4.evalebiketeam12.service.BikeShopService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("/api/bike-shops")
@PreAuthorize(" hasRole('ROLE_SUPERADMIN')")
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
    @PreAuthorize(" hasRole('ROLE_SUPERADMIN')")
    public ResponseEntity<List<BikeShopListDto>> findAll() {
        var bikeShops = bikeShopService.getAllBikeShops();
        if(bikeShops.isEmpty()) {
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(bikeShopListMapper.toBikeShopDtoList(bikeShops));
        }
    }

    @GetMapping
    @PreAuthorize(" hasAnyRole('ROLE_SUPERADMIN','ROLE_BIKEOWNER')")
    public ResponseEntity<List<BikeShopDto>> findShops(@AuthenticationPrincipal User user, HttpServletRequest request) {
        var bikeShops = bikeShopService.getAllBikeShops();
        if(bikeShops.isEmpty()) {
            return ResponseEntity.noContent().build();
        }else{
            List<BikeShopDto> result = toBikeShopDtoList(bikeShops,request.isUserInRole("ROLE_SUPERADMIN"),user.getUsername());

            return ResponseEntity.ok(result);
        }
    }

    @PatchMapping("{id}")
    @PreAuthorize(" hasRole('ROLE_SUPERADMIN')")
    public ResponseEntity<Void> updateBikeShop(@PathVariable long id, @RequestBody @Valid UpdateBikeShopDto updateBikeShopDto){
        if(bikeShopService.changeBikeShop(id,updateBikeShopDto.name() ,updateBikeShopDto.city(),updateBikeShopDto.country())){
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.ok().build();
        }
    }


    @PostMapping
    @PreAuthorize(" hasRole('ROLE_SUPERADMIN')")
    public ResponseEntity<BikeShopDto> createBikeShop (@RequestBody @Valid UpdateBikeShopDto newBikeShopDto){
        var bikeShopOptional = bikeShopService.addBikeShop(
                newBikeShopDto.name(), newBikeShopDto.city(), newBikeShopDto.country()
        );
        if(bikeShopOptional.isPresent()) {
            var newBikeShop = bikeShopOptional.get();
            return new ResponseEntity<>(
                    bikeShopMapper.toBikeShopDto(newBikeShop),
                    CREATED
            );
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/names")
    @PreAuthorize(" hasRole('ROLE_SUPERADMIN')")
    public ResponseEntity<List<String>> getAvailableShopNames(){
        var availableShopNames = bikeShopService.getAllBikeShopsByName();
        return ResponseEntity.ok(availableShopNames);
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ROLE_SUPERADMIN','ROLE_BIKEOWNER')")
    public ResponseEntity<List<BikeShopDto>> searchBikeShops(@RequestParam String value, @AuthenticationPrincipal User user, HttpServletRequest request) {
        List<BikeShop> bikeShops = bikeShopService.searchBikeShopsByCountryOrCity(value);
        if (bikeShops.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        List<BikeShopDto> result = toBikeShopDtoList(bikeShops,request.isUserInRole("ROLE_SUPERADMIN"),user.getUsername());
        return ResponseEntity.ok(result);
    }

    private List<BikeShopDto> toBikeShopDtoList(List<BikeShop> bikeShops,boolean isAdmin, String email) {
        return bikeShops.stream().map(shop -> new BikeShopDto(
                shop.getId(),
                shop.getName(),
                shop.getCity(),
                shop.getCountry(),
                isAdmin,
                bikeShopService.isBikeOwnerLinked(email,shop.getId())
        )).toList();
    }
 }
